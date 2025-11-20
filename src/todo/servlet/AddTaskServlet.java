package todo.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import todo.dao.TaskDAO;
import todo.util.DBConnection;

public class AddTaskServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Lê o parâmetro enviado pelo formulário HTML
        String version = request.getParameter("version");

        if (version == null || version.trim().isEmpty()) {
            response.setContentType("text/html; charset=UTF-8");
            response.getWriter().println("<p>Erro: a versão não pode estar vazio.</p>");
            return;
        }

        try {
            TaskDAO dao = new TaskDAO(DBConnection.getConnection());
            dao.addTask(version);  // grava no SQLite

            // Após adicionar, redireciona para a lista de tarefas
            response.sendRedirect("tasks");

        } catch (Exception e) {
            response.setContentType("text/html; charset=UTF-8");
            response.getWriter().println("<p>Erro ao adicionar tarefa: " + e.getMessage() + "</p>");
        }
    }
}