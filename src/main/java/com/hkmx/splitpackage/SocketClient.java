package com.hkmx.splitpackage;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.net.Socket;

public class SocketClient {

    public static void main(String[] args) throws IOException, InterruptedException {
        String src = "E:\\test.txt";
        String content = FileUtils.readFileToString(new File(src), "UTF-8");
        // byte[] data = content.getBytes("UTF-8");
        // byte[] dataBytes = MessageUtil.intToBytes(data.length);

        Socket socket = new Socket("127.0.0.1", 8090);

        int dataLength = 4;
        byte[] body = null;
        // 向服务端发送数据
        for (int i = 0; i < 200; i++) {
            socket.getOutputStream().write(content.getBytes());
            socket.getOutputStream().flush();
            // System.arraycopy(dataBytes, 0, body, 0, dataLength);
            // System.arraycopy(data, 0, body, dataLength, data.length);
            // socket.getOutputStream().write(body);
            // socket.getOutputStream().flush();

            // Grade grade = new Grade();
            // grade.setName(content + i);
            // grade.setScore(28L);
            // grade.setResult(true);
            //
            // Map<String, Integer> map = new HashMap<>();
            // map.put("score", 12);
            // map.put("age", 18);
            // grade.setStatus(map);
            // grade.setStatus(map);
            //
            // byte[] dataBytes = ProtostuffUtil.serializer(grade);
            // byte[] lengthBytes = MessageUtil.intToBytes(dataBytes.length);
            // body = new byte[dataLength + dataBytes.length];
            //
            // System.arraycopy(lengthBytes, 0, body, 0, dataLength);
            // System.arraycopy(dataBytes, 0, body, dataLength, dataBytes.length);
            // socket.getOutputStream().write(body);
            // socket.getOutputStream().flush();
        }

        Thread.sleep(Integer.MAX_VALUE);

        socket.close();
    }
}