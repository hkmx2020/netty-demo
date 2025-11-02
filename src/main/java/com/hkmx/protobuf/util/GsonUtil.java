package com.hkmx.protobuf.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang.StringUtils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GsonUtil {

    private static Gson gson = new GsonBuilder().disableHtmlEscaping().create();
    private static JsonParser parser = new JsonParser();

    public static String toJson(Object obj) {
        return gson.toJson(obj);
    }

    public static String toJson(Object obj, Type type) {
        return gson.toJson(obj, type);
    }

    public static <T> T fromJson(String str ,Class<T> clazz){
        return gson.fromJson(str, clazz);
    }

    public static Object fromJson(JsonElement reader, Type type) {
        return gson.fromJson(reader, type);
    }

    public static <T> ArrayList<T> fromJsonToList(String json, Class<T> classOfT) {
        Type type = new TypeToken<ArrayList<JsonObject>>() {
        }.getType();
        ArrayList<JsonObject> jsonObjs = new Gson().fromJson(json, type);

        ArrayList<T> listOfT = new ArrayList<>();
        for (JsonObject jsonObj : jsonObjs) {
            listOfT.add(new Gson().fromJson(jsonObj, classOfT));
        }

        return listOfT;
    }

    /**
     * 此方法只能将原始类型集合的 json 字符串转为 List. (如List<Integer>, List<String>等集合的JSON字符串)
     *
     * @param json
     * @return
     */
    public static List fromPrimitiveJsonToList(String json) {
        if (StringUtils.isBlank(json)) {
            return Collections.emptyList();
        }
        JsonArray array = fromJson(json, JsonArray.class);
        return gson.fromJson(array, ArrayList.class);
    }

    public static <T> JsonArray fromJsonToArray(String json) {
        JsonArray array = parser.parse(json).getAsJsonArray();
        return array;
    }

    public static <T> T fromJson(JsonElement json, Class<T> classOfT) {
        T t = gson.fromJson(json, classOfT);
        return t;
    }

    public static void main(String[] args) {
        // User user = new User();
        // user.setName("maoxignwen");
        // List<User> userList = new ArrayList<>();
        // userList.add(user);
        //
        // JsonParser parser = new JsonParser();
        // JsonArray jsonArray = parser.parse(toJson(userList)).getAsJsonArray();
        //
        // for (JsonElement element : jsonArray) {
        //     User user1 = fromJson(element, User.class);
        //     System.out.println(toJson(user1));
        // }

    }
}
