package todo.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import todo.dao.TaskDAO;
import todo.util.DBConnection;

public class DeleteTaskServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam == null) {
            response.getWriter().println("ID da tarefa não fornecido.");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);

            TaskDAO dao = new TaskDAO(DBConnection.getConnection());
            dao.deleteTask(id);

            // Redireciona após apagar
            response.sendRedirect("tasks");

        } catch (NumberFormatException e) {
            response.getWriter().println("ID inválido.");
        } catch (SQLException e) {
            response.getWriter().println("Erro ao deletar a tarefa: " + e.getMessage());
        }
    }
}
