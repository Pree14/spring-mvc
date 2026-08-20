package com.tiles.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.tiles.model.User;
 
 
@Repository
public class UserDAO {
 
    @Autowired
    private JdbcTemplate jdbcTemplate;
 
    public int save(User user) throws Exception
    {
 
        String sql =
          "insert into userdata(name,mobile,email,profile_image) values(?,?,?,?)";
 
        return jdbcTemplate.update(
            sql,
            user.getName(),
            user.getMobile(),
            user.getEmail(),
            user.getProfileImage().getBytes()
        );
    }
    
    public List<User> getAllUsers() {
 
        String sql = "select * from userdata";
 
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
 
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setName(rs.getString("name"));
            u.setMobile(rs.getString("mobile"));
            u.setEmail(rs.getString("email"));
 
            u.setImageData(rs.getBytes("profile_image")); // column name
 
            return u;
        });
    }
    
    public User getUserById(int id) {
 
        String sql = "select * from userdata where id=?";
 
        return jdbcTemplate.queryForObject(
                sql,
                new RowMapper<User>() {
 
                    @Override
                    public User mapRow(ResultSet rs, int rowNum)
                            throws SQLException {
 
                        User user = new User();
 
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setMobile(rs.getString("mobile"));
                        user.setEmail(rs.getString("email"));
 
                        user.setImageData(
                                rs.getBytes("profile_image"));
 
                        return user;
                    }
                },
                id);
    }
    
    public User findByEmail(String email) {
    	 
        String sql = "select * from userdata where email=?";
 
        return jdbcTemplate.queryForObject(
                sql,
                new RowMapper<User>() {
 
                    @Override
                    public User mapRow(ResultSet rs, int rowNum)
                            throws SQLException {
 
                        User user = new User();
 
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setMobile(rs.getString("mobile"));
                        user.setEmail(rs.getString("email"));
 
                        // If image stored as BLOB
                        user.setImageData(
                                rs.getBytes("profile_image"));
 
                        return user;
                    }
                },
                email);
    }
    
 
    public int updateMobile(String email,
            String mobile) {
				
				String sql =
				"update userdata set mobile=? where email=?";
				
				return jdbcTemplate.update(
				sql,
				mobile,
				email);
				}
  
 
    
    
}
 