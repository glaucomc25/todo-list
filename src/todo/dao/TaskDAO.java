/*
 * Classe resposavel por interagir com o banco de dados para a entidade Task.
 * Ela implementa o CRUD (Create, Read, Update, Delete) e separa a lógica de persistência 
 * da lógica do servlet. 
 * Isso segue o padrão DAO – Data Access Object
 */
package todo.dao;

import todo.model.Task;
import todo.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class TaskDAO {
    private Connection conn;

    public TaskDAO(Connection conn) {
        this.conn = conn;
    }

    public void addTask(String version) throws SQLException {
        String sql = "INSERT INTO tasks (version) VALUES (?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, version);
            stmt.executeUpdate();
        }
    }

    public List<Task> getAllTasks() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Task t = new Task(rs.getInt("id"), rs.getString("version"));
                tasks.add(t);
            }
        }
        return tasks;
    }

    public Task getTaskById(int id) throws SQLException {
        String sql = "SELECT id, version FROM tasks WHERE id = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);                    // substitui o ? pelo valor do id
            ResultSet rs = stmt.executeQuery();    // executa SELECT

            if (rs.next()) {  //se houver um registro
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setVersion(rs.getString("version"));
                return task;                       // retorna a tarefa encontrada
            }
        }

        return null;   // se não encontrar registro
    }    

    public void updateTask(Task task) throws SQLException {
        String sql = "UPDATE tasks SET version=? WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, task.getVersion());
            stmt.setInt(2, task.getId());
            stmt.executeUpdate();
        }
    }

    public void deleteTask(int id) throws SQLException {
        String sql = "DELETE FROM tasks WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

