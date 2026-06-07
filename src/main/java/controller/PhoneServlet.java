package controller;

import Service.ManufacturerService;
import Service.PhoneService;
import entity.manufacturer;
import entity.phone;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "PhoneServlet", value ={
        "/Phones",
        "/Phones/new",
        "/Phones/insert",
        "/Phones/edit",
        "/Phones/update",
        "/Phones/delete",

})
public class PhoneServlet extends HttpServlet {
    private PhoneService PhoneService = new PhoneService();
        private ManufacturerService ManufacturerService = new ManufacturerService();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String path = request.getServletPath();
switch (path) {
    case "/Phones":
        ListPhone(request,response);
        break;
    case "/Phones/new":
        ShowNewPhone(request,response);
        break;

    case "/Phones/edit":
        showPhoneEdit(request,response);
        break;
        case "/Phones/delete":
        deletePhone(request,response);
        break;


}
    }

    private void deletePhone(HttpServletRequest request, HttpServletResponse response) throws IOException {
    Long id = Long.parseLong(request.getParameter("id"));
    PhoneService.deletePhone(id);
    response.sendRedirect(request.getContextPath()+"/Phones");

    }

    private void showPhoneEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    Long id = Long.parseLong(request.getParameter("id"));
        phone phones = PhoneService.getFindById(id);
        List<manufacturer> manufacturers = ManufacturerService.getManufacturers();
        request.setAttribute("phones",phones);
        request.setAttribute("manufacturers",manufacturers);
        request.getRequestDispatcher("/view/PhoneEdit.jsp").forward(request,response);

    }


    private void ShowNewPhone(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
List<manufacturer> manufacturers = ManufacturerService.getManufacturers();
request.setAttribute("manufacturers",manufacturers);
request.getRequestDispatcher("/view/PhoneForm.jsp").forward(request,response);
    }

    private void ListPhone(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<phone> phones = PhoneService.getPhone();
        request.setAttribute("phones",phones);
        request.getRequestDispatcher("/view/PhoneList.jsp").forward(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        switch (path) {
            case "/Phones/insert":
                insertPhone(request,response);
                break;
            case "/Phones/update":
                updatePhone(request,response);
                break;
        }
    }

    private void updatePhone(HttpServletRequest request, HttpServletResponse response) throws IOException {
   phone phones = getPhoneForm(request);
   PhoneService.updatePhone(phones);
   response.sendRedirect(request.getContextPath()+"/Phones");
    }


    private void insertPhone(HttpServletRequest request, HttpServletResponse response) throws IOException {
    phone phones = getPhoneForm(request);
    PhoneService.InsertPhone(phones);
    response.sendRedirect(request.getContextPath()+"/Phones");
    }

    private phone getPhoneForm(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String color= request.getParameter("color");
        double price = Double.parseDouble(request.getParameter("price"));
        Long manufacturerId = Long.parseLong(request.getParameter("manufacturerId"));
        manufacturer manufacturer = ManufacturerService.getFindByID(manufacturerId);
        return new phone(id,name,color,price,manufacturer);
    }
}
