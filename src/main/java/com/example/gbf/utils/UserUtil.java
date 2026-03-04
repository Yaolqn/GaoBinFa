package com.example.gbf.utils;

import com.example.gbf.entity.User;
import com.example.gbf.vo.RespBean;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//生成用户工具类
public class UserUtil {
    private static void createUser(int count) throws Exception {

        //生成count个用户
        List<User> users = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            User user = new User();
            user.setId(13000000000L + i);
            user.setSalt("1a2b3c4d");
            user.setPassword(MD5Util.inputPassToDBPass("123456", user.getSalt()));
            user.setNickname("user" + i);
            user.setLoginCount(1);
            users.add(user);
        }
        System.out.println("create user");

        //插入数据库
        Connection connection = getConn();
        String sql = "insert into t_user (login_count, nickname, salt, password, id) values (?,?,?,?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            preparedStatement.setInt(1, user.getLoginCount());
            preparedStatement.setString(2, user.getNickname());
            //preparedStatement.setObject(3, LocalDateTime.now());
            preparedStatement.setString(3, user.getSalt());
            preparedStatement.setString(4, user.getPassword());
            preparedStatement.setLong(5, user.getId());
            preparedStatement.addBatch();
        }
        preparedStatement.executeBatch();
        preparedStatement.clearParameters();
        connection.close();
        System.out.println("insert to db");

        //登录->获取令牌Cookie(userTicket)
        String urlString = "http://localhost:8080/login/doLogin";
        File file = new File("C:\\Users\\80946\\Desktop\\config.txt");
        //如果文件存在则删除
        if (file.exists()) {
            file.delete();
        }
        RandomAccessFile raf = new RandomAccessFile(file, "rw");
        raf.seek(0);
        for (int i = 0; i < users.size(); i++) {
            //请求
            User user = users.get(i);
            URL url = new URL(urlString);
            HttpURLConnection co = (HttpURLConnection) url.openConnection();
            co.setRequestMethod("POST");
            co.setDoOutput(true);
            OutputStream outs = co.getOutputStream();
            String params = "mobile=" + user.getId() + "&password=" + MD5Util.inputPassToFromPass("123456");
            outs.write(params.getBytes());
            outs.flush();
            InputStream ins = co.getInputStream();
            ByteArrayOutputStream bout = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length = 0;
            while ((length = ins.read(buffer)) >= 0 ) {
                bout.write(buffer, 0, length);
            }
            ins.close();
            bout.close();
            String response = new String(bout.toByteArray());
            System.out.println("Response: " + response); // 👈 加这行！
            ObjectMapper mapper = new ObjectMapper();
            //获得响应结果
            RespBean responseBean = mapper.readValue(response, RespBean.class);
            //从响应结果获得userTicket
            String userTicket = ((String) responseBean.getObj());
            System.out.println( "create userTicket :" + user.getId() + " " + "userTicket:" + userTicket);
            String row = user.getId() + "," + userTicket;
            raf.seek(raf.length());
            raf.write(row.getBytes());
            raf.write("\r\n".getBytes());
            System.out.println("write to file :" + user.getId());
        }
        raf.close();
        System.out.println("over");
    }

    //数据库连接
    private static Connection getConn() throws Exception {
        String url = "jdbc:mysql://localhost:3306/gbf";
        String username = "root";
        String password = "abc14250";
        String driver = "com.mysql.cj.jdbc.Driver";
        Class.forName(driver);
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) throws Exception {
        createUser(5000);
    }
}
