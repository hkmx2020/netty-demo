package com.hkmx.protobuf;

import cn.hutool.json.JSONUtil;
import com.google.protobuf.InvalidProtocolBufferException;
import com.hkmx.protobuf.entity.*;
import com.hkmx.protobuf.protoentity.*;
import com.hkmx.protobuf.util.GsonUtil;
import com.hkmx.protobuf.util.ProtoBufCodec;
import com.hkmx.protobuf.util.ProtostuffUtil;
import org.apache.commons.io.FileUtils;
import org.apache.http.HttpStatus;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.util.*;

/**
 * @author maoxwa
 * @version 1.0
 * @date 2021/7/25 8:10
 */
public class MyTest {

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, IOException, InstantiationException {
        testNative();
        // testProtostuff();
        // otherDataByNativeProtoBuf();
    }

    private static void testNative() {
        User user = new User();
        user.setByte1((byte) 1);
        user.setByte2(new byte[]{2, 3});
        user.setByte3(Byte.valueOf((byte) 5));
        user.setName("maoxingwen");
        user.setBool1(false);
        user.setBool2(false);
        user.setInt1(6);
        user.setInt2(6);
        user.setLong1(8L);
        user.setLong2(8L);
        user.setFloat1(2.333333333f);
        user.setFloat2(2.445555555F);
        user.setDouble1(3.33999999D);
        user.setDouble2(3.66666666D);

        Grade grade = new Grade();
        grade.setName("mxw");
        grade.setScore(2L);
        grade.setResult(false);
        grade.setType(Byte.valueOf((byte) 2));
        grade.setAge(2);
        grade.setBooarr(Arrays.asList(false, true));
        user.setGrade(grade);

        Map<String, Integer> status = new HashMap<>();
        status.put("age", 18);
        grade.setStatus(status);
        user.setStatus(status);

        user.setLongarr(Arrays.asList(1L, 3L, 4L));
        user.setBooarr(Arrays.asList(false, true));

        List<Grade> gradearr = new ArrayList<>();
        gradearr.add(grade);
        user.setGradearr(gradearr);

        Set<Grade> gradeSet = new HashSet<>();
        gradeSet.add(grade);
        user.setGradeSet(gradeSet);

        byte[] encode = ProtoBufCodec.encode(user);
        System.out.println("字节长度:" + encode.length);

        String canonicalName = User.class.getCanonicalName();
        System.out.println("canonicalName:" + canonicalName);
        User user1 = ProtoBufCodec.decode(encode, User.class.getCanonicalName());
        System.out.println(GsonUtil.toJson(user1));
    }

    private static void otherDataByNativeProtoBuf() {
        try {
            // URI uri = new URI("http", null, "127.0.0.1", 8080, "/report/otherData", "", null);
            URI uri = new URI("http://127.0.0.1:8080/report/otherData");
            // uri = new URI("https://wm-gateway-center-dev.wm-motor.com/dc-service/report/otherData");
            // uri = new URI("https://wm-gateway-center-fat.wm-motor.com/dc-service/report/otherData");
            // uri = new URI("https://wm-gateway-center-uat.wm-motor.com/dc-service/report/otherData");
            HttpPost request = new HttpPost(uri);
            request.addHeader("sn", "1");
            request.addHeader("timestamp", "1");
            request.addHeader("sign", "1");
            request.addHeader("vin", "1");
            request.addHeader("createTime", "1");
            request.addHeader("version", "1");

            OtherDataBuf.OtherData.Builder builder = OtherDataBuf.OtherData.newBuilder();

            CellVolMsgBuf.CellVolMsg.Builder cBuilder = CellVolMsgBuf.CellVolMsg.newBuilder();
            cBuilder.setCollectTime(1L);
            cBuilder.setMaxIndex(1);
            cBuilder.addAllDetail(Arrays.asList(1, 19));

            TempProbeMsgBuf.TempProbeMsg.Builder tBuilder = TempProbeMsgBuf.TempProbeMsg.newBuilder();
            tBuilder.setCollectTime(1L);
            tBuilder.setMaxIndex(1);
            tBuilder.addAllDetail(Arrays.asList(1, 10));

            builder.addCellVolMsg(cBuilder.build());
            builder.addTempProbeMsg(tBuilder.build());

            HttpPost httpPost = new HttpPost(uri);
            httpPost.addHeader("sn", "1");
            httpPost.addHeader("timestamp", "1");
            httpPost.addHeader("sign", "1");
            httpPost.addHeader("vin", "1");
            httpPost.addHeader("createTime", "1");
            httpPost.addHeader("version", "1");
            httpPost.addHeader("datatype", "1");
            byte[] bytes = builder.build().toByteArray();
            FileUtils.writeByteArrayToFile(new File("/data/otherdata-protobuf"), builder.build().toByteArray());

            OtherDataBuf.OtherData otherData = OtherDataBuf.OtherData.parseFrom(bytes);
            System.out.println("反序列化:" + otherData);

            ReportOtherData decode = ProtoBufCodec.decode(bytes, ReportOtherData.class.getCanonicalName());
            System.out.println("原生反序列化:" + JSONUtil.toJsonStr(decode));

            httpPost.setEntity(new ByteArrayEntity(bytes));
            httpPost.addHeader("Content-type", "application/octet-stream");

            String result = null;
            CloseableHttpResponse httpResponse = null;
            try {
                httpResponse = HttpClients.createDefault().execute(httpPost);
                if (httpResponse.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                    result = EntityUtils.toString(httpResponse.getEntity());
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    httpResponse.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("返回结果:" + result);
        } catch (Exception e) {
            System.out.println("错误信息:" + e.getMessage());
        }
    }

    public static void otherDataV2ByProtoStuff() throws IOException {
        String url = "http://127.0.0.1:8080/report/otherData";
        // String url = "https://wm-gateway-center-fat.wm-motor.com/dc-service/report/otherData";

        ReportOtherData data = new ReportOtherData();
        List<CellVolMsg> cellVolMsgs = new ArrayList<>();
        CellVolMsg cellVolMsg = new CellVolMsg();
        cellVolMsg.setCollectTime(22L);
        cellVolMsg.setMaxIndex(1);
        cellVolMsg.setDetail(Arrays.asList(1, 2));
        cellVolMsgs.add(cellVolMsg);
        data.setCellVolMsg(cellVolMsgs);

        List<TempProbeMsg> tempProbeMsgs = new ArrayList<>();
        TempProbeMsg tempProbeMsg = new TempProbeMsg();
        tempProbeMsg.setCollectTime(33L);
        tempProbeMsg.setMaxIndex(65535);
        tempProbeMsg.setDetail(Arrays.asList(5, 6));
        tempProbeMsgs.add(tempProbeMsg);
        data.setTempProbeMsg(tempProbeMsgs);

        byte[] serializer = ProtostuffUtil.serializer(data);
        System.out.println(Arrays.toString(serializer));

        HttpPost httpPost = new HttpPost(url);
        httpPost.addHeader("sn", "1");
        httpPost.addHeader("timestamp", "1");
        httpPost.addHeader("sign", "1");
        httpPost.addHeader("vin", "1");
        httpPost.addHeader("createTime", "1");
        httpPost.addHeader("version", "1");
        httpPost.addHeader("datatype", "1");
        FileUtils.writeByteArrayToFile(new File("/data/otherdata-protostuff"), serializer);

        httpPost.setEntity(new ByteArrayEntity(serializer));
        httpPost.addHeader("Content-type", "application/octet-stream");

        String result = null;
        CloseableHttpResponse httpResponse = null;
        try {
            httpResponse = HttpClients.createDefault().execute(httpPost);
            if (httpResponse.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                result = EntityUtils.toString(httpResponse.getEntity());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                httpResponse.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        System.out.println("返回结果:" + result);
    }

    public static void testProtostuff() throws InvalidProtocolBufferException {
        OtherDataBuf.OtherData.Builder builder = OtherDataBuf.OtherData.newBuilder();

        CellVolMsgBuf.CellVolMsg.Builder cBuilder = CellVolMsgBuf.CellVolMsg.newBuilder();
        cBuilder.setCollectTime(1L);
        cBuilder.setMaxIndex(1);
        cBuilder.addAllDetail(Arrays.asList(1, 19));

        TempProbeMsgBuf.TempProbeMsg.Builder tBuilder = TempProbeMsgBuf.TempProbeMsg.newBuilder();
        tBuilder.setCollectTime(1L);
        tBuilder.setMaxIndex(1);
        tBuilder.addAllDetail(Arrays.asList(1, 10));

        builder.addCellVolMsg(cBuilder.build());
        builder.addTempProbeMsg(tBuilder.build());

        byte[] bytes = builder.build().toByteArray();
        OtherDataBuf.OtherData otherData = OtherDataBuf.OtherData.parseFrom(bytes);
        System.out.println(otherData);

    }

}
