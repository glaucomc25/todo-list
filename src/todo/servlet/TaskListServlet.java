package todo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import todo.dao.TaskDAO;
import todo.model.Task;
import todo.util.DBConnection;

public class TaskListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        TaskDAO dao;

        // Tratando a conexão com o banco de dados
        try {
            dao = new TaskDAO(DBConnection.getConnection());
        } catch (SQLException e) {
            throw new ServletException("Erro ao conectar ao banco de dados", e);
        }

        String idParam = request.getParameter("id");

        out.println("<html>");
        out.println("<head><title>Lista de Tarefas</title></head>");
        out.println("<body>");
        out.println("<h1>Lista de Tarefas</h1>");

        try {
            if (idParam != null) {
                // Listar apenas a tarefa com o ID fornecido
                int id = Integer.parseInt(idParam);
                Task task = dao.getTaskById(id);

                if (task != null) {
                    out.println("<table border='1'>");
                    out.println("<tr><th>ID</th><th>Versão</th><th>Opções</th></tr>");
                    out.println("<tr>");
                    out.println("<td>" + task.getId() + "</td>");
                    out.println("<td>" + task.getVersion() + "</td>");
                    out.println("<td>");
                    out.println("<form action='updateTask' method='POST' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + task.getId() + "'>");
                    out.println("<button type='submit'>Editar</button>");
                    out.println("</form>");
                    out.println("<form action='deleteTask' method='POST' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + task.getId() + "'>");
                    out.println("<button type='submit'>Apagar</button>");
                    out.println("</form>");
                    out.println("</td>");
                    out.println("</tr>");
                    out.println("</table>");
                } else {
                    out.println("<p>Tarefa não encontrada com ID: " + id + "</p>");
                }
            } else {
                // Listar todas as tarefas
                List<Task> tasks = dao.getAllTasks();
                out.println("<table border='1'>");
                out.println("<tr><th>ID</th><th>Versão</th><th>Opções</th></tr>");

                for (Task task : tasks) {
                    out.println("<tr>");
                    out.println("<td>" + task.getId() + "</td>");
                    out.println("<td>" + task.getVersion() + "</td>");
                    out.println("<td>");
                    out.println("<a href='tasks?id=" + task.getId() + "'>Detalhes</a> | ");
                    out.println("<form action='updateTask' method='POST' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + task.getId() + "'>");
                    out.println("<button type='submit'>Editar</button>");
                    out.println("</form>");
                    out.println("<form action='deleteTask' method='POST' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + task.getId() + "'>");
                    out.println("<button type='submit'>Apagar</button>");
                    out.println("</form>");

                    out.println("</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            }
        } catch (NumberFormatException e) {
            out.println("<p>ID inválido fornecido. Por favor, forneça um número válido.</p>");
        } catch (SQLException e) {
            out.println("<p>Erro ao acessar o banco de dados: " + e.getMessage() + "</p>");
        }

        out.println("<br><a href='index.html'><button>Menu Principal</button></a>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}
