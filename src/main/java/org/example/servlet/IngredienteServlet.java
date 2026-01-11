package org.example.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.example.model.Ingrediente;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;
import java.util.List;

@WebServlet("/ingredientes")
public class IngredienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Ingrediente> lista =
                session.createQuery("from Ingrediente", Ingrediente.class).list();

        session.close();

        request.setAttribute("ingredientes", lista);
        request.getRequestDispatcher("ingredientes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ===== LEER FORMULARIO =====
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        double costo = Double.parseDouble(request.getParameter("costo"));
        String unidad = request.getParameter("unidad");

        // ===== CREAR OBJETO =====
        Ingrediente ingrediente = new Ingrediente();
        ingrediente.setId(id);
        ingrediente.setNombre(nombre);
        ingrediente.setCosto(costo);
        ingrediente.setUnidadMedida(unidad);

        // valores obligatorios que NO vienen del formulario
        ingrediente.setStockActual(0);
        ingrediente.setNivelMinimo(0);

        // ===== GUARDAR =====
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(ingrediente);

        tx.commit();
        session.close();

        response.sendRedirect("ingredientes");
    }
}
