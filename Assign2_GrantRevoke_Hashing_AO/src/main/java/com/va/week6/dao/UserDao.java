package com.va.week6.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.va.week6.model.UserModel;
import com.va.week6.util.DBConnection;

public class UserDao {
	
	Connection con = DBConnection.getConnection();
	/*========= HERE IS WHERE ALL MY DATABASES METHODS ARE (CRUD OPERATIONS ) =====================
	 * INSERT
	 * SELECT
	 * UPDATE
	 * DELETE
	 */
	
	// INSERT

    public int insertUser(UserModel user) {

        int status = 0;

        try {

            String sql =
                    "insert into users(username,password,mobile,email) values(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    user.getUsername());

            ps.setString(2,
                    user.getPassword());

            ps.setString(3,
                    user.getMobile());

            ps.setString(4,
                    user.getEmail());

            status = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // SELECT

    
    public List<UserModel> getAllUsers() {

        List<UserModel> list =
                new ArrayList<UserModel>();

        try {

            String sql =
                    "select * from users";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

            	UserModel u =
                        new UserModel();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));

                list.add(u);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE

    public int updateUser(UserModel user) {

        int status = 0;

        try {

            String sql =
             "update users set username=?,mobile=?,email=? where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,user.getUsername());
            ps.setString(2,user.getMobile());
            ps.setString(3,user.getEmail());
            ps.setInt(4,user.getId());

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // DELETE

    public int deleteUser(int id) {

        int status = 0;

        try {

            String sql =
                    "delete from users where id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,id);

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
	
	

}
