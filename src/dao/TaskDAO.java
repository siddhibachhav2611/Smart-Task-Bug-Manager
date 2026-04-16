package dao;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Task;
public class TaskDAO {
	    public void addTask(Task task) {
	        try {
	            Connection conn = DBConnection.getConnection();

	            // ✅ Oracle insert using sequence
	            String sql = "INSERT INTO tasks VALUES (task_seq.NEXTVAL, ?, ?, ?, ?)";

	            PreparedStatement ps = conn.prepareStatement(sql);

	            ps.setString(1, task.getTitle());
	            ps.setString(2, task.getDescription());
	            ps.setString(3, task.getPriority());
	            ps.setString(4, task.getStatus());

	            ps.executeUpdate();

	            System.out.println("Task Added Successfully ✅");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    public void viewTasks() {
	        try {
	            Connection conn = DBConnection.getConnection();

	            String sql = "SELECT * FROM tasks";

	            PreparedStatement ps = conn.prepareStatement(sql);
	            ResultSet rs = ps.executeQuery();

	            System.out.println("\n--- TASK LIST ---");

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("title") + " | " +
	                    rs.getString("priority") + " | " +
	                    rs.getString("status")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    public void deleteTask(int id) {
	        try {
	            Connection conn = DBConnection.getConnection();

	            String sql = "DELETE FROM tasks WHERE id = ?";

	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setInt(1, id);

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Task Deleted Successfully ✅");
	            } else {
	                System.out.println("Task Not Found ❌");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    public void updateTask(int id, String status) {
	        try {
	            Connection conn = DBConnection.getConnection();

	            String sql = "UPDATE tasks SET status = ? WHERE id = ?";

	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setString(1, status);
	            ps.setInt(2, id);

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Task Updated Successfully ✅");
	            } else {
	                System.out.println("Task Not Found ❌");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


