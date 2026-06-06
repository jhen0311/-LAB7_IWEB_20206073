package org.example.lab7_iweb_20206073.Servlet;


import java.io.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.example.lab7_iweb_20206073.Dao.MascotaDao;

@WebServlet(name = "MascotaServlet", value = "/mascota-servlet")

public class MascotaServlet extends HttpServlet {
    private String message;



    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {





    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }



}

