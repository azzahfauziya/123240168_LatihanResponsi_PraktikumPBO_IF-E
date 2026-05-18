/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.model;

import com.pbo.latres.dto.InsertTodoDTO;
import java.util.ArrayList;
import com.pbo.latres.utils.DbConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author ACER
 */
public class TodoRepoMySQL implements TodoRepository{
    private final DbConnection conn;
    
    public TodoRepoMySQL(){
        this.conn = DbConnection.getInstance();
    }
    
    @Override
    public List<TodoTask> getAll() {
        List<TodoTask> todoList = new ArrayList<>();
    
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String sql = "SELECT * FROM todo";
            Connection connection = this.conn.getConnection();

            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                TodoTask todo = new TodoTask(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("status")
                );
                todoList.add(todo);
            }
        } catch (Exception e) {
            System.out.println("Error saat mengambil data: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        }

        return todoList;

    }

    @Override
    public TodoTask getById(int id) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
        String sql = "SELECT * FROM todo WHERE id = ?";
        Connection connection = this.conn.getConnection();
        
        stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        
        rs = stmt.executeQuery();
        
            if (rs.next()) {
                TodoTask todo = new TodoTask(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("status")
                );
                return todo;
            } else {
                return null;
            }
        
        } catch (Exception e) {
        System.out.println("Error saat mencari data: " + e.getMessage());
        return null;
        }finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        }
    }

    @Override
    public Boolean insert(InsertTodoDTO insertTodoDTO) {
            PreparedStatement stmt = null;
            
        try {
            String sql = "INSERT INTO todo(title, status) VALUES(?,?)";
            Connection connection = this.conn.getConnection();
            
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, insertTodoDTO.getTitle());
            stmt.setString(2, insertTodoDTO.getStatus());
            
            int affectedRow = stmt.executeUpdate();
            return affectedRow > 0;
        } catch (Exception e) {
            System.out.println("Error saat insert data: " + e.getMessage());
            return false;
        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        }
    }

    @Override
    public Boolean update(TodoTask todoTask) {
        PreparedStatement stmt = null;
        
        try {
            String sql = "UPDATE todo SET title = ?, status = ? WHERE id = ?";
            Connection connection = this.conn.getConnection();
            
            stmt = connection.prepareStatement(sql);
            stmt.setString(1, todoTask.getTitle());
            stmt.setString(2, todoTask.getStatus());
            stmt.setInt(3, todoTask.getId());

            
            int affectedRow = stmt.executeUpdate();
            return affectedRow > 0;
        } catch (Exception e) {
            System.out.println("Error saat update data: " + e.getMessage());
            return false;
        } finally {
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        }
    }

    @Override
    public Boolean deleteById(int id) {
        PreparedStatement stmt = null;
        
        try {
        String sql = "DELETE FROM todo WHERE id = ?";
        Connection connection = this.conn.getConnection();
        
        stmt = connection.prepareStatement(sql);
        stmt.setInt(1, id);
        
        int affectedRow = stmt.executeUpdate();
        
        return affectedRow > 0;
        
        } catch (Exception e) {
            System.out.println("Error saat menghapus data: " + e.getMessage());
            return false;
        } finally {
                try { if (stmt != null) stmt.close(); } catch (Exception e) {}
        }
    }
    
}
