// package com.hkmx.splitpackage;
//
// import cn.hutool.json.JSONUtil;
// import com.hkmx.protobuf.util.ProtostuffUtil;
// import com.hkmx.protobuf.entity.Grade;
//
// import java.io.IOException;
// import java.io.InputStream;
// import java.net.ServerSocket;
// import java.net.Socket;
//
// public class SocketServer {
//     public static void main(String[] args) throws IOException {
//         ServerSocket serverSocket = new ServerSocket(9000);
//         while (true) {
//             System.out.println("等待连接。。");
//             //阻塞方法
//             Socket clientSocket = serverSocket.accept();
//             System.out.println("有客户端连接了。。");
//             // handler(clientSocket);
//
//             new Thread(new Runnable() {
//                 @Override
//                 public void run() {
//                     try {
//                         handler2(clientSocket);
//                     } catch (IOException e) {
//                         e.printStackTrace();
//                     }
//                 }
//             }).start();
//         }
//     }
//
//     private static void handler1(Socket clientSocket) throws IOException {
//         byte[] bytes = new byte[1024];
//         System.out.println("准备read。。");
//         // 接收客户端的数据，阻塞方法，没有数据可读时就阻塞
//         InputStream inputStream = clientSocket.getInputStream();
//         while (true) {
//             int read = inputStream.read(bytes);
//             System.out.println("read完毕。。");
//             if (read != -1) {
//                 System.out.println("接收到客户端的数据：" + new String(bytes, 0, read));
//             }
//             clientSocket.getOutputStream().write("HelloClient".getBytes());
//             clientSocket.getOutputStream().flush();
//         }
//     }
//
//
//     private static void handler2(Socket clientSocket) throws IOException {
//         InputStream inputStream = clientSocket.getInputStream();
//         while (true) {
//             byte[] lengthBytes = readBytes(inputStream, 4);
//             int dataLength = MessageUtil.bytesToInt(lengthBytes);
//             byte[] dataBytes = readBytes(inputStream, dataLength);
//
//             // System.out.println("收到客户端发送的数据:" + new String(dataBytes));
//
//             Grade deserializer = ProtostuffUtil.deserializer(dataBytes, Grade.class);
//             System.out.println("收到客户端发送的数据:" + JSONUtil.toJsonStr(deserializer));
//         }
//     }
//
//     private static byte[] readBytes(InputStream is, int length) throws IOException {
//         int read = 0, left = length;
//         byte[] bytes = new byte[length];
//         while (left > 0) {
//             try {
//                 read = is.read(bytes, 0, left);
//                 if (read == -1) {
//                     break;
//                 }
//             } finally {
//                 left -= read;
//             }
//         }
//         return bytes;
//     }
//
// }