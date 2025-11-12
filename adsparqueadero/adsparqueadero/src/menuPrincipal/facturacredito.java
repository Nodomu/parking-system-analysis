/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package menuPrincipal;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author CsaVva
 */
public class facturacredito {

    facturacredito(String dato, String hora, double valorpagado, double cambio, String tipop) {

        String dest = "C:/reportes/sample.pdf";
        com.itextpdf.kernel.pdf.PdfWriter writer = null;

        if (!"".equals(hora)) {
            try {
                writer = new com.itextpdf.kernel.pdf.PdfWriter(dest);

                String placa = "nn";
                String tipo = "nn";
                String documento = "nn";
                String nombre = "nn";
                String fecha_entrada = "nn";
                String hora_entrada = "nn";
                String fecha_salida = "nn";
                String hora_salida = "nn";
                String valor = "nn";
                String documentob = "nn";

                Class.forName("com.mysql.jdbc.Driver");
                Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/sistemaparqueadero", "root", "");
                Statement stat = conexion.createStatement();
                ResultSet rs = stat.executeQuery("SELECT * FROM vehículo WHERE nicliente='" + dato + "' AND credito='si'AND hora_entrada='" + hora + "'");

                rs.first();

                placa = rs.getString(1);
                tipo = rs.getString(2);
                fecha_entrada = rs.getString(3);
                hora_entrada = rs.getString(4);
                fecha_salida = rs.getString(5);
                hora_salida = rs.getString(6);
                valor = rs.getString(8);
                documentob = rs.getString(10);

                Statement stat2 = conexion.createStatement();
                ResultSet rs2 = stat2.executeQuery("SELECT * FROM clientev WHERE nicliente='" + documentob + "'");
                rs2.first();
                documento = rs2.getString(1);
                nombre = rs2.getString(2);

                Statement stat3 = conexion.createStatement();
                ResultSet rs3 = stat3.executeQuery("SELECT * FROM parqueadero");
                rs3.first();

                int tnumero = rs3.getInt(1);
                int tnnumero = rs3.getInt(1) + 1;

                Statement stat4 = conexion.createStatement();
                stat4.executeUpdate("UPDATE parqueadero SET numeroTiket='" + tnnumero + "' WHERE numeroTiket='" + tnumero + "' ");

                com.itextpdf.kernel.pdf.PdfDocument pdfDoc = new com.itextpdf.kernel.pdf.PdfDocument(writer);
                com.itextpdf.layout.Document document = new com.itextpdf.layout.Document(pdfDoc, com.itextpdf.kernel.geom.PageSize.A5);
                pdfDoc.addNewPage();
                com.itextpdf.layout.element.Paragraph para = new com.itextpdf.layout.element.Paragraph("PROPIENTARIO" + "\n"
                        + "PARQUEADERO ACDS" + "\n"
                        + "NIT 900.997.111-2 REGIMEN COMUN" + "\n"
                        + fecha_salida + "FACT" + "\n"
                        + "HORARIO 24 HRS" + "\n"
                        + "CARRERA 27 26 D 47" + "\n"
                );
                para.setBold();
                com.itextpdf.layout.element.Paragraph para1 = new com.itextpdf.layout.element.Paragraph("Tique No: " + tnnumero);
                com.itextpdf.layout.element.Paragraph para2 = new com.itextpdf.layout.element.Paragraph("Entrada : " + fecha_entrada + " " + " " + "HORA : " + hora_entrada);
                com.itextpdf.layout.element.Paragraph para3 = new com.itextpdf.layout.element.Paragraph("Salida : " + fecha_salida + " " + " " + "HORA : " + hora_salida);
                com.itextpdf.layout.element.Paragraph para4 = new com.itextpdf.layout.element.Paragraph("Tipo Vehic. : " + tipo + " " + " " + "PLACA : " + placa);
                com.itextpdf.layout.element.Paragraph para5 = new com.itextpdf.layout.element.Paragraph(tipop);
                com.itextpdf.layout.element.Paragraph para6 = new com.itextpdf.layout.element.Paragraph("Tarifa : $" + valor);
                com.itextpdf.layout.element.Paragraph para7 = new com.itextpdf.layout.element.Paragraph("Vlr Pagado : $" + valorpagado);
                com.itextpdf.layout.element.Paragraph para8 = new com.itextpdf.layout.element.Paragraph("cambio : $" + cambio);

                document.add(para);
                document.add(para1);
                document.add(para2);
                document.add(para3);
                document.add(para4);
                document.add(para5);
                document.add(para6);
                document.add(para7);
                document.add(para8);

                document.close();
                System.out.println("PDF Created");

            } catch (FileNotFoundException ex) {
                Logger.getLogger(retirarVehiculo.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(facturacredito.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(facturacredito.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        ///////////77
        ////////////
        if ("".equals(hora)) {
            try {
                writer = new com.itextpdf.kernel.pdf.PdfWriter(dest);

                String placa = "nn";
                String tipo = "nn";
                String documento = "nn";
                String nombre = "nn";
                String fecha_entrada = "nn";
                String hora_entrada = "nn";
                String fecha_salida = "nn";
                String hora_salida = "nn";
                String valor = "nn";
                String documentob = "nn";

                Class.forName("com.mysql.jdbc.Driver");
                Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost/sistemaparqueadero", "root", "");
                Statement stat = conexion.createStatement();
                ResultSet rs = stat.executeQuery("SELECT * FROM vehículo WHERE nicliente='" + dato + "' AND credito='si'");

                rs.first();

                placa = rs.getString(1);
                tipo = rs.getString(2);
                fecha_entrada = rs.getString(3);
                hora_entrada = rs.getString(4);
                fecha_salida = rs.getString(5);
                hora_salida = rs.getString(6);
                valor = rs.getString(8);
                documentob = rs.getString(10);

                Statement stat2 = conexion.createStatement();
                ResultSet rs2 = stat2.executeQuery("SELECT * FROM clientev WHERE nicliente='" + documentob + "'");
                rs2.first();
                documento = rs2.getString(1);
                nombre = rs2.getString(2);

                Statement stat3 = conexion.createStatement();
                ResultSet rs3 = stat3.executeQuery("SELECT * FROM parqueadero");
                rs3.first();

                int tnumero = rs3.getInt(1);
                int tnnumero = rs3.getInt(1) + 1;

                // JOptionPane.showMessageDialog(null, "NUEVO tiket" + tnnumero);
                Statement stat4 = conexion.createStatement();
                stat4.executeUpdate("UPDATE parqueadero SET numeroTiket='" + tnnumero + "' WHERE numeroTiket='" + tnumero + "' ");

                com.itextpdf.kernel.pdf.PdfDocument pdfDoc = new com.itextpdf.kernel.pdf.PdfDocument(writer);
                com.itextpdf.layout.Document document = new com.itextpdf.layout.Document(pdfDoc, com.itextpdf.kernel.geom.PageSize.A5);
                pdfDoc.addNewPage();
                com.itextpdf.layout.element.Paragraph para = new com.itextpdf.layout.element.Paragraph("PROPIENTARIO" + "\n"
                        + "PARQUEADERO ACDS" + "\n"
                        + "NIT 900.997.111-2 REGIMEN COMUN" + "\n"
                        + fecha_salida + "FACT" + "\n"
                        + "HORARIO 24 HRS" + "\n"
                        + "CARRERA 27 26 D 47" + "\n"
                );
                para.setBold();
                com.itextpdf.layout.element.Paragraph para1 = new com.itextpdf.layout.element.Paragraph("Tique No: " + tnnumero);
                com.itextpdf.layout.element.Paragraph para2 = new com.itextpdf.layout.element.Paragraph("Entrada : " + fecha_entrada + " " + " " + "HORA  : " + hora_entrada);
                com.itextpdf.layout.element.Paragraph para3 = new com.itextpdf.layout.element.Paragraph("Salida  : " + fecha_salida + " " + " " + "HORA  : " + hora_salida);
                com.itextpdf.layout.element.Paragraph para4 = new com.itextpdf.layout.element.Paragraph("Tipo Vehic. : " + tipo + " " + " " + "PLACA : " + placa);
                com.itextpdf.layout.element.Paragraph para5 = new com.itextpdf.layout.element.Paragraph(tipop);
                com.itextpdf.layout.element.Paragraph para6 = new com.itextpdf.layout.element.Paragraph("Tarifa  : $" + valor);
                com.itextpdf.layout.element.Paragraph para7 = new com.itextpdf.layout.element.Paragraph("Vlr Pagado  : $" + valorpagado);
                com.itextpdf.layout.element.Paragraph para8 = new com.itextpdf.layout.element.Paragraph("cambio  : $" + cambio);

                document.add(para);
                document.add(para1);
                document.add(para2);
                document.add(para3);
                document.add(para4);
                document.add(para5);
                document.add(para6);
                document.add(para7);
                document.add(para8);

                document.close();
                System.out.println("PDF Created");

            } catch (FileNotFoundException ex) {
                Logger.getLogger(retirarVehiculo.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(facturacredito.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(facturacredito.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

}
