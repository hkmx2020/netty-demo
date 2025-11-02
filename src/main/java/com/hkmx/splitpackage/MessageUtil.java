package com.hkmx.splitpackage;

import java.util.Arrays;

public class MessageUtil {

    /**
     *  以整数int = 1000 为例 二进制：
     *  源码：00000000 00000000 00000011 11101000
     *  反码：00000000 00000000 00000011 11101000
     *  补码：00000000 00000000 00000011 11101000
     *  补码不右移动   00000000 00000000 00000011 11101000 最低位的字节转换成十进制为-24
     *  补码右移动8位  00000000 00000000 00000000 00000011 最低位的字节转换成十进制为3
     *  补码右移动16位 00000000 00000000 00000000 00000000 最低位的字节转换成十进制为0
     *  补码右移动24位 00000000 00000000 00000000 00000000 最低位的字节转换成十进制为0
     *  arr[0] = (byte) (value & 0xFF);          通过debug可以看到arr[0] = -24,也 就是11101000
     *  arr[1] = (byte) ((value >> 8) &  0xFF);  通过debug可以看到arr[1] = 3, 也就是00000011
     *  arr[2] = (byte) ((value >> 16) &  0xFF); 通过debug可以看到arr[2] = 0, 也就是00000000
     *  arr[3] = (byte) ((value >> 24) &  0xFF); 通过debug可以看到arr[3] = 0,  也就是000000
     */

    /**
     * @param value
     * @return
     * @throws IllegalArgumentException
     */
    public static byte[] intToBytes(int value) throws IllegalArgumentException {
        byte[] bytes = new byte[4];
        /**
         * 最低位
         */
        bytes[3] = (byte) (value & 0xFF); //
        /**
         * 次低位
         */
        bytes[2] = (byte) ((value >> 8) & 0xFF); //

        /**
         * 次高位
         */
        bytes[1] = (byte) ((value >> 16) & 0xFF);

        /**
         * 最高位,无符号右移。
         */
        bytes[0] = (byte) ((value >> 24) & 0xFF);
        return bytes;
    }

    /**
     * 4 byte 转为 int
     *
     * @param bytes
     * @return
     */
    public static int bytesToInt(byte[] bytes) {
        if (bytes.length != 4) {
            throw new IllegalArgumentException("Illegal of length");
        }
        int value = (bytes[3] & 0xFF) | ((bytes[2] << 8) & 0xFF00) | (bytes[1] << 16 & 0xFF0000) | (bytes[0] << 24 & 0xFF000000);
        return value;
    }

    public static void main(String[] args) {
        int value = -34;
        System.out.println("原始value:" + value);
        byte[] bytes = intToBytes(value);
        System.out.println("int to bytes:" + Arrays.toString(bytes));
        int i = bytesToInt(bytes);
        System.out.println("bytes to int:" + i);
    }

}
