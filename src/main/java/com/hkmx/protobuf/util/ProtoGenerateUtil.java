package com.hkmx.protobuf.util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author maoxwa
 * @version 1.0
 * @date 2021/7/25 7:40
 */
public class ProtoGenerateUtil {

    /**
     * protoc文件路径
     */
    private static final String PROTOC_FILE = "src/main/resources/protoc.exe";
    /**
     * proto文件导入目录
     */
    private static final String IMPOR_TPROTO = "./src/main/java/com/hkmx/protobuf/proto";
    /**
     * 生成java类输出目录
     */
    private static final String JAVA_OUT = "./src/main/java";
    /**
     * 指定proto文件
     */
    private static final String PROTOS = "./src/main/java/com/hkmx/protobuf/proto/";

    public static void main(String[] args) throws IOException {
        File root = new File(PROTOS);
        File[] files = root.listFiles();
        for (File file : files) {
//            if (file.getName().endsWith("proto") && file.getName().startsWith("Grade")) {
                generateProtobufJava(file.getName());
//            }
        }
    }

    /**
     * 对指定proto文件生成Java类
     *
     * @param file
     */
    private static void generateProtobufJava(String file) {
        List<String> lCommand = new ArrayList<String>();
        lCommand.add(PROTOC_FILE);
        lCommand.add("-I=" + IMPOR_TPROTO);
        lCommand.add("--java_out=" + JAVA_OUT);
        lCommand.add(PROTOS + file);
        CmdUtil cmd = new CmdUtil();
        cmd.execute(lCommand);
    }

}
