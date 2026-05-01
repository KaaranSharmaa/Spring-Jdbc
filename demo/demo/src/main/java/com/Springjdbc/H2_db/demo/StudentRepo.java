package com.Springjdbc.H2_db.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;



@Repository
public class StudentRepo {
    public JdbcTemplate jdbc;
    String sql="insert into student(id,name,Marks) values(?,?,?)";

        public JdbcTemplate getGetjdbc() {
            return jdbc;
        }
      @Autowired
        public void setGetjdbc(JdbcTemplate jdbc) {
            this.jdbc = jdbc;
        }
   
    public void save(student s){
        jdbc.update(sql,s.getId(),s.getMarks(),s.getName());
        System.out.println( "added");
    }
    public List<student> FindAll(){
        List<student> student =new ArrayList<>();
        return student;
    }
    
}
