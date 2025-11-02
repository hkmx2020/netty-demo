package com.hkmx.test;


public class HeapTest {

    public static void main(String[] args) throws InterruptedException {
        // ClassLayout classLayout = ClassLayout.parseInstance(new A());
        // System.out.println(classLayout.toPrintable());
        // String dir = "D:\\testfdir";
        // boolean success = (new File(dir)).delete();
        // if (success) {
        //     System.out.println("Successfully deleted empty directory: " + dir);
        // } else {
        //     System.out.println("Failed to delete empty directory: " + dir);
        // }
        // long now = Instant.now().toEpochMilli();
        // Instant instant = Instant.ofEpochMilli(now);
        // LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        //
        // String name = "a.txt";
        // System.out.println(LocalDateTime.now().toLocalDate());
        // System.out.println(LocalDateTime.now().toLocalTime());

        String string = "{\n" +
                "    \"message\": \"success\",\n" +
                "    \"code\": 0,\n" +
                "    \"serviceId\": \"dc-service\",\n" +
                "    \"data\": 1638026638182\n" +
                "}";
        // String regex = "\"json\":(.*?),\"message\"";// 使用非贪婪模式！
        string=string.replaceAll("\"message\":\"*\"", "\"message\":\""+"mao"+"\"");
        System.out.println(string);

    }
}

class A {
    private String name;
    private Integer age;
    private String grade;
}