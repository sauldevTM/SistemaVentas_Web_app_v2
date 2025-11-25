package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.configuration.GenerateSerialNumeber;
import com.jcode.sistemaventas_web_app.model.dao.ClientDao;
import com.jcode.sistemaventas_web_app.model.dao.ProductDao;
import com.jcode.sistemaventas_web_app.model.dao.SaleDao;
import com.jcode.sistemaventas_web_app.model.dto.Client;
import com.jcode.sistemaventas_web_app.model.dto.Employee;
import com.jcode.sistemaventas_web_app.model.dto.Product;
import com.jcode.sistemaventas_web_app.model.dto.Sale;
import com.jcode.sistemaventas_web_app.model.dto.Sale_Detail;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "SaleController", urlPatterns = {"/SaleController"})
public class SaleController extends HttpServlet {

    private Client client = new Client();
    private final ClientDao clientDao = new ClientDao();
    private Product product = new Product();
    private final ProductDao productDao = new ProductDao();
    private final Employee employee = new Employee();
    private Sale sale = new Sale();
    private Sale_Detail saleDetail = new Sale_Detail();
    private final SaleDao saleDao = new SaleDao();

    private final List<Sale_Detail> listSaleDetail = new ArrayList<>();
    private int item = 1;
    private float total = 0;
    private String numberSerial;

    private final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private final String fecha = dateFormat.format(new Date());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        String menu = request.getParameter("menu");

        if ("sale".equalsIgnoreCase(menu)) {
            if (action == null) action = "";

            switch (action) {
                case "searchClient":
                    String dni = request.getParameter("clientDni");
                    client = clientDao.getByDni(dni);
                    if (client == null) {
                        client = new Client();
                        request.setAttribute("mensaje", "Cliente no encontrado.");
                    }
                    break;

                case "searchProduct":
                    try {
                        int productCode = Integer.parseInt(request.getParameter("productCode"));
                        product = productDao.listById(productCode);
                        if (product == null) {
                            product = new Product();
                            request.setAttribute("mensajeProduct", "Producto no encontrado.");
                        }
                    } catch (NumberFormatException e) {
                        product = new Product();
                        request.setAttribute("mensajeProduct", "Código inválido.");
                    }
                    break;

                case "agregar":
                    try {
                        int quantity = Integer.parseInt(request.getParameter("Quantity"));
                        total = 0;

                        saleDetail = new Sale_Detail();
                        saleDetail.setItem(item);
                        saleDetail.setProduct(product);
                        saleDetail.setQuantity(quantity);
                        saleDetail.setSubTotal(quantity * product.getPrice());
                        listSaleDetail.add(saleDetail);
                        item++;

                        for (Sale_Detail sd : listSaleDetail) {
                            total += sd.getSubTotal();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case "eliminar":
                    try {
                        int itemDelete = Integer.parseInt(request.getParameter("item"));
                        listSaleDetail.removeIf(sd -> sd.getItem() == itemDelete);
                        total = 0;
                        for (Sale_Detail sd : listSaleDetail) {
                            total += sd.getSubTotal();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case "addSale":
                    try {
                        if (listSaleDetail.isEmpty()) {
                            request.setAttribute("mensaje", "No hay productos agregados a la venta.");
                            break;
                        }

                        employee.setId_employee(1);
                        employee.setName("Juan Pérez del Carpio"); // Empleado fijo

                        sale = new Sale();
                        sale.setClient(client);
                        sale.setEmployee(employee);
                        sale.setSerial_Number(numberSerial);
                        sale.setSale_Date(fecha);
                        sale.setTotal_Price(total);
                        sale.setState("1");

                        saleDao.addSale(sale);
                        int idSale = saleDao.getLastSaleId();

                        for (Sale_Detail sd : listSaleDetail) {
                            sd.setId_Sale(idSale);
                            saleDao.addSaleDetail(sd);

                            Product p = sd.getProduct();
                            int newStock = p.getStock() - sd.getQuantity();
                            p.setStock(newStock);
                            productDao.update(p);
                        }

                        sale.setDetails(new ArrayList<>(listSaleDetail));

                        // ✅ Generar PDF directamente
                        generarPDF(request, response, sale);

                        // Limpiar datos
                        listSaleDetail.clear();
                        item = 1;
                        total = 0;
                        client = new Client();
                        product = new Product();

                        return; // 🚨 importante: evitar el forward
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case "cancelar":
                    listSaleDetail.clear();
                    item = 1;
                    total = 0;
                    client = new Client();
                    product = new Product();
                    break;
            }

            // Generar nuevo número de serie
            numberSerial = saleDao.generateSerial();
            if (numberSerial == null) {
                numberSerial = "00000001";
            } else {
                int incrementar = Integer.parseInt(numberSerial);
                numberSerial = new GenerateSerialNumeber().numberSerial(incrementar);
            }

            request.setAttribute("client", client);
            request.setAttribute("product", product);
            request.setAttribute("listSale", listSaleDetail);
            request.setAttribute("total", total);
            request.setAttribute("NoSerie", numberSerial);

            request.getRequestDispatcher("sale.jsp").forward(request, response);
        }
    }

    private void generarPDF(HttpServletRequest request, HttpServletResponse response, Sale sale) {
        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "inline; filename=factura_" + sale.getSerial_Number() + ".pdf");

            PdfWriter writer = new PdfWriter(response.getOutputStream());
            PdfDocument pdf = new PdfDocument(writer);

            try (Document document = new Document(pdf)) {

                // Logo (ruta absoluta dentro del proyecto)
                try {
                    String path = request.getServletContext().getRealPath("/img/logo.png");
                    if (path != null) {
                        Image logo = new Image(ImageDataFactory.create(path)).scaleToFit(80, 80);
                        logo.setHorizontalAlignment(HorizontalAlignment.CENTER);
                        document.add(logo);
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ No se pudo cargar el logo: " + e.getMessage());
                }

                document.add(new Paragraph("Coffee Testing")
                        .setBold()
                        .setFontSize(20)
                        .setTextAlignment(TextAlignment.CENTER));

                document.add(new Paragraph("FACTURA")
                        .setBold()
                        .setFontSize(16)
                        .setTextAlignment(TextAlignment.CENTER));

                document.add(new Paragraph("Número de Serie: " + sale.getSerial_Number()));
                document.add(new Paragraph("Cliente: " + (sale.getClient() != null ? sale.getClient().getName() : "N/A")));
                document.add(new Paragraph("Empleado: " + (sale.getEmployee() != null ? sale.getEmployee().getName() : "N/A")));
                document.add(new Paragraph("Fecha: " + sale.getSale_Date()));
                document.add(new Paragraph("\n"));

                float[] columnWidths = {50, 200, 80, 80, 80};
                Table table = new Table(columnWidths);
                table.setWidth(UnitValue.createPercentValue(100));

                table.addHeaderCell(new Cell().add(new Paragraph("Item").setBold().setTextAlignment(TextAlignment.CENTER)));
                table.addHeaderCell(new Cell().add(new Paragraph("Producto").setBold().setTextAlignment(TextAlignment.CENTER)));
                table.addHeaderCell(new Cell().add(new Paragraph("Cantidad").setBold().setTextAlignment(TextAlignment.CENTER)));
                table.addHeaderCell(new Cell().add(new Paragraph("Precio").setBold().setTextAlignment(TextAlignment.CENTER)));
                table.addHeaderCell(new Cell().add(new Paragraph("Subtotal").setBold().setTextAlignment(TextAlignment.CENTER)));

                List<Sale_Detail> detalles = sale.getDetails();
                System.out.println("🧾 Detalles en venta: " + (detalles != null ? detalles.size() : 0));

                if (detalles != null && !detalles.isEmpty()) {
                    for (Sale_Detail d : detalles) {
                        table.addCell(new Paragraph(String.valueOf(d.getItem())));
                        table.addCell(new Paragraph(d.getProduct().getName()));
                        table.addCell(new Paragraph(String.valueOf(d.getQuantity())));
                        table.addCell(new Paragraph(String.valueOf(d.getProduct().getPrice())));
                        table.addCell(new Paragraph(String.valueOf(d.getSubTotal())));
                    }
                } else {
                    document.add(new Paragraph("No hay detalles de venta para mostrar.")
                            .setTextAlignment(TextAlignment.CENTER)
                            .setFontSize(12));
                }

                document.add(table);
                document.add(new Paragraph("\nTotal: S/. " + sale.getTotal_Price())
                        .setBold()
                        .setTextAlignment(TextAlignment.RIGHT));

                document.add(new Paragraph("\nGracias por su compra.")
                        .setTextAlignment(TextAlignment.CENTER)
                        .setFontSize(10));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
