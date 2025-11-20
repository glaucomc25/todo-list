package todo.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import todo.dao.TaskDAO;
import todo.model.Task;
import todo.util.DBConnection;

public class UpdateTaskServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        // Verifica se veio o parâmetro "version" (formulário de edição) ou só o ID (menu)
        String versionParam = request.getParameter("version");
        String idParam = request.getParameter("id");

        if (idParam == null || idParam.isEmpty()) {
            response.getWriter().println("ID da tarefa não fornecido.");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            response.getWriter().println("ID inválido.");
            return;
        }

        TaskDAO dao;
        try {
            dao = new TaskDAO(DBConnection.getConnection());

            // Se version == null, significa que só veio o ID pelo menu: exibe o formulário de edição
            if (versionParam == null) {
                Task task = dao.getTaskById(id);
                if (task == null) {
                    response.getWriter().println("Tarefa não encontrada.");
                    return;
                }

                // Exibe o formulário com os dados atuais
                response.getWriter().println(
                    "<h1>Editar Tarefa</h1>" +
                    "<form method='POST' action='updateTask'>" +
                    "<input type='hidden' name='id' value='" + task.getId() + "'>" +
                    "Versão: <input type='text' name='version' value='" + task.getVersion() + "' required>" +
                    "<button type='submit'>Atualizar</button>" +
                    "</form>"
                );
            } else {
                // Veio o formulário de edição: atualiza a tarefa
                Task taskToUpdate = new Task();
                taskToUpdate.setId(id);
                taskToUpdate.setVersion(versionParam);

                dao.updateTask(taskToUpdate);

                // Redireciona para a lista de tarefas
                response.sendRedirect("tasks");
            }

        } catch (SQLException e) {
            response.getWriter().println("Erro ao acessar o banco de dados: " + e.getMessage());
        }
    }
}
