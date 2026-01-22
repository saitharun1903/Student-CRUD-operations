package com.testing.basictesting;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final ArrayList<Student> slist = new ArrayList<>();

    // GET → Show student data (simple text)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Student Details</h2>");

        if (slist.isEmpty()) {
            out.println("<p>No student records available</p>");
        } else {	
            for (Student s : slist) {
                out.println("<p>");
                out.println("ID: " + s.getId() + "<br>");
                out.println("Name: " + s.getName() + "<br>");
                out.println("Department: " + s.getDept());
                out.println("</p><hr>");
            }
        }

        out.println("</body></html>");
    }

    // POST → Add student
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String dept = request.getParameter("dept");

        if (idParam == null || name == null || dept == null ||
            idParam.isEmpty() || name.isEmpty() || dept.isEmpty()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid input");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid ID");
            return;
        }

        slist.add(new Student(id, name, dept));
        response.getWriter().println("Student added successfully");
    }

    // PUT → Update student
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");

        String body = request.getReader()
                .lines()
                .reduce("", (acc, line) -> acc + line);

        // body looks like: id=1&name=sai&dept=aiml
        String[] params = body.split("&");

        String idParam = null, name = null, dept = null;

        for (String param : params) {
            String[] pair = param.split("=");
            if (pair.length == 2) {
                if (pair[0].equals("id")) idParam = pair[1];
                if (pair[0].equals("name")) name = pair[1];
                if (pair[0].equals("dept")) dept = pair[1];
            }
        }

        if (idParam == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("ID required");
            return;
        }

        int id = Integer.parseInt(idParam);

        for (Student s : slist) {
            if (s.getId() == id) {
                if (name != null) s.setName(name);
                if (dept != null) s.setDept(dept);
                response.getWriter().println("Student updated successfully");
                return;
            }
        }

        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        response.getWriter().println("Student not found");
    }
}