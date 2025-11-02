package com.hkmx.protobuf.util;

import cn.hutool.core.lang.Console;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.hkmx.protobuf.annotation.ProtoBuf;
import io.netty.handler.codec.CodecException;
import org.apache.commons.lang.ArrayUtils;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.*;

/**
 * @author maoxwa
 * @version 1.0
 * @date 2021/7/25 8:13
 */
public class ProtoBufCodec {

    private static final String[] IGNORE_FILED = {"Logger", "logger"};
    private static final String SET = "set";
    private static final String GET = "get";
    private static final String NEW_BUILDER = "newBuilder";
    private static final String TO_BYTE_ARRAY = "toByteArray";
    private static final String ADD_ALL = "addAll";
    private static final String PUT_ALL = "putAll";
    private static final String BUILD = "build";
    private static final String PARSE_FROM = "parseFrom";
    private static final String LIST = "List";
    private static final String MAP = "Map";

    /**
     * 编码
     *
     * @param entity
     * @return
     */
    public static byte[] encode(Object entity) {
        if (null == entity) {
            return new byte[]{};
        }
        try {
            Object protoBuf = entity2ProtoBuf(entity);
            return (byte[]) (AbstractMessageLite.class).getDeclaredMethod(TO_BYTE_ARRAY).invoke(protoBuf);
        } catch (Exception e) {
            Console.error("对类[{}]进行ProtoBuffer编码失败{}", entity.getClass().getCanonicalName(), e.getCause());
            throw new CodecException(String.format("对类[%s]进行ProtoBuffer编码失败", entity.getClass().getCanonicalName()));
        }
    }

    /**
     * 实体对象转ProtoBuf
     *
     * @param entity
     * @return
     * @throws Exception
     */
    private static Object entity2ProtoBuf(Object entity) throws Exception {
        if (Objects.isNull(entity)) {
            return entity;
        }

        Class entityClass = entity.getClass();
        boolean annotationPresent = entityClass.isAnnotationPresent(ProtoBuf.class);
        if (!annotationPresent) {
            return entity;
        }

        Class protoBufClass = entity.getClass().getAnnotation(ProtoBuf.class).target();
        Object protoBufBuiler = protoBufClass.getDeclaredMethod(NEW_BUILDER).invoke(null);
        Field[] fields = entity.getClass().getDeclaredFields();
        for (Field field : fields) {
            Class<?> fieldType = field.getType();
            String fieldName = toUpperFirstChar(field.getName());
            if (ArrayUtils.contains(IGNORE_FILED, fieldName)) {
                continue;
            }

            // byte byte[] Byte 类型
            if (fieldType == byte.class) {
                byte byt = (byte) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, ByteString.class).invoke(protoBufBuiler, ByteString.copyFrom(new byte[]{byt}));
                continue;
            }
            if (fieldType == byte[].class) {
                byte[] bytes = (byte[]) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (bytes != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, ByteString.class).invoke(protoBufBuiler, ByteString.copyFrom(bytes));
                }
                continue;
            }
            if (fieldType == Byte.class) {
                Byte byt = (Byte) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (byt != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, ByteString.class).invoke(protoBufBuiler, ByteString.copyFrom(new byte[]{byt.byteValue()}));
                }
                continue;
            }

            // String 类型
            if (fieldType == String.class) {
                String str = (String) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (str != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, String.class).invoke(protoBufBuiler, str);
                }
                continue;
            }

            //  boolean Boolean 类型
            if (fieldType == boolean.class || fieldType == Boolean.class) {
                Boolean bool = (Boolean) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (bool != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, boolean.class).invoke(protoBufBuiler, bool);
                }
                continue;
            }

            // int Integer 类型
            if (fieldType == int.class || fieldType == Integer.class) {
                Integer i = (Integer) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (i != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, int.class).invoke(protoBufBuiler, i);
                }
                continue;
            }

            // long Long 类型
            if (fieldType == long.class || fieldType == Long.class) {
                Long l = (Long) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (l != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, long.class).invoke(protoBufBuiler, l);
                }
                continue;
            }

            // float FLoat 类型
            if (fieldType == float.class || fieldType == Float.class) {
                Float f = (Float) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (null != f) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, float.class).invoke(protoBufBuiler, f);
                }
                continue;
            }

            // double Double 类型
            if (fieldType == double.class || fieldType == Double.class) {
                Double d = (Double) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (null != d) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, double.class).invoke(protoBufBuiler, d);
                }
                continue;
            }

            // List 类型
            if (fieldType == List.class) {
                List entityList = (List) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (entityList == null) {
                    continue;
                }
                List protoBufList = new ArrayList();
                for (Object obj : entityList) {
                    protoBufList.add(entity2ProtoBuf(obj));
                }
                protoBufBuiler.getClass().getDeclaredMethod(ADD_ALL + fieldName, Iterable.class).invoke(protoBufBuiler, protoBufList);
                continue;
            }

            // Set 类型
            if (fieldType == Set.class) {
                Set entitySet = (Set) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (entitySet == null) {
                    continue;
                }
                List protoBufList = new ArrayList();
                for (Object obj : entitySet) {
                    protoBufList.add(entity2ProtoBuf(obj));
                }
                protoBufBuiler.getClass().getDeclaredMethod(ADD_ALL + fieldName, Iterable.class).invoke(protoBufBuiler, protoBufList);
                continue;
            }

            // Map 类型
            if (fieldType == Map.class) {
                Map entityMap = (Map) entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
                if (entityMap != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(PUT_ALL + fieldName, Map.class).invoke(protoBufBuiler, entityMap);
                }
                continue;
            }

            // 其他自定义类对象
            Object invoke = entityClass.getDeclaredMethod(GET + fieldName).invoke(entity);
            if (invoke.getClass().isAnnotationPresent(ProtoBuf.class)) {
                Object o = entity2ProtoBuf(invoke);
                if (o != null) {
                    protoBufBuiler.getClass().getDeclaredMethod(SET + fieldName, o.getClass()).invoke(protoBufBuiler, o);
                }
            }
        }

        return protoBufBuiler.getClass().getDeclaredMethod(BUILD).invoke(protoBufBuiler);
    }

    /**
     * 解码
     *
     * @param bytes
     * @param className
     * @return
     */
    public static <T> T decode(byte[] bytes, String className) {
        try {
            Class entityClass = Class.forName(className);
            Class protoBufClass = ((ProtoBuf) entityClass.getAnnotation(ProtoBuf.class)).target();
            Object protoBuf = protoBufClass.getDeclaredMethod(PARSE_FROM, byte[].class).invoke(null, bytes);
            return (T) protoBuf2Entity(protoBuf, entityClass);
        } catch (CodecException ce) {
            throw ce;
        } catch (Exception e) {
            Console.error("对类[{}]进行ProtoBuffer解码失败", className, e);
            throw new CodecException(String.format("对类[%s]进行ProtoBuffer解码失败", className));
        }
    }

    /**
     * ProtoBuf转实体对象
     *
     * @param protoBuf
     * @return
     * @throws Exception
     */
    private static Object protoBuf2Entity(Object protoBuf, Class entityClass) throws Exception {
        if (protoBuf == null || protoBuf.getClass().isAssignableFrom(entityClass)) {
            return protoBuf;
        }

        Object entity = entityClass.newInstance();
        Field[] fields = entityClass.getDeclaredFields();
        for (Field field : fields) {
            Class<?> fieldType = field.getType();
            String fieldName = toUpperFirstChar(field.getName());
            try {
                if (ArrayUtils.contains(IGNORE_FILED, fieldName)) {
                    continue;
                }

                // byte byte[] Byte 类型
                if (fieldType == byte.class) {
                    ByteString byteString = (ByteString) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    if (byteString != null) {
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, byteString.toByteArray()[0]);
                    }
                    continue;
                }
                if (fieldType == byte[].class) {
                    ByteString byteString = (ByteString) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    if (byteString != null) {
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, byteString.toByteArray());
                    }
                    continue;
                }
                if (fieldType == Byte.class) {
                    ByteString byteString = (ByteString) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    if (byteString != null) {
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, Byte.valueOf(byteString.toByteArray()[0]));
                    }
                    continue;
                }

                // String 类型
                if (fieldType == String.class) {
                    String str = (String) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, str);
                    continue;
                }

                // boolean Boolean 类型
                if (fieldType == boolean.class || fieldType == Boolean.class) {
                    boolean b = (boolean) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, b);
                    continue;
                }

                // int Integer 类型
                if (fieldType == int.class || fieldType == Integer.class) {
                    int i = (int) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, i);
                    continue;
                }

                // long Long 类型
                if (fieldType == long.class || fieldType == Long.class) {
                    long l = (long) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, l);
                    continue;
                }

                // float Float 类型
                if (fieldType == float.class || fieldType == Float.class) {
                    float f = (float) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, f);
                    continue;
                }

                // double Double 类型
                if (fieldType == double.class || fieldType == Double.class) {
                    double d = (double) protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf);
                    entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, d);
                    continue;
                }

                // List 类型
                if (fieldType == List.class) {
                    Type genericType = field.getGenericType();
                    if (genericType instanceof ParameterizedType) {
                        ParameterizedType pt = (ParameterizedType) genericType;
                        List protoBufList = (List) protoBuf.getClass().getDeclaredMethod(GET + fieldName + LIST).invoke(protoBuf);
                        if (protoBufList == null) {
                            continue;
                        }
                        List entityList = new ArrayList();
                        for (Object obj : protoBufList) {
                            entityList.add(protoBuf2Entity(obj, (Class<?>) pt.getActualTypeArguments()[0]));
                        }
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, entityList);
                    }
                    continue;
                }

                // Set 类型
                if (fieldType == Set.class) {
                    Type genericType = field.getGenericType();
                    if (genericType instanceof ParameterizedType) {
                        ParameterizedType pt = (ParameterizedType) genericType;
                        List protoBufList = (List) protoBuf.getClass().getDeclaredMethod(GET + fieldName + LIST).invoke(protoBuf);
                        if (protoBufList == null) {
                            continue;
                        }
                        Set entitySet = new HashSet();
                        for (Object obj : protoBufList) {
                            entitySet.add(protoBuf2Entity(obj, (Class<?>) pt.getActualTypeArguments()[0]));
                        }
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, entitySet);
                    }
                    continue;
                }

                // Map 类型
                if (fieldType == Map.class) {
                    Map protoBufMap = (Map) protoBuf.getClass().getDeclaredMethod(GET + fieldName + MAP).invoke(protoBuf);
                    if (protoBufMap != null) {
                        entityClass.getDeclaredMethod(SET + fieldName, Map.class).invoke(entity, protoBufMap);
                    }
                    continue;
                }

                // 其他自定义类对象
                boolean annotationPresent = field.getDeclaringClass().isAnnotationPresent(ProtoBuf.class);
                if (annotationPresent) {
                    Object o = protoBuf2Entity(protoBuf.getClass().getDeclaredMethod(GET + fieldName).invoke(protoBuf), fieldType);
                    if (o != null) {
                        entityClass.getDeclaredMethod(SET + fieldName, fieldType).invoke(entity, o);
                    }
                }
            } catch (Exception e) {
                Console.error("属性[{}]转换异常, {}", fieldName, e.getMessage());
            }
        }
        return entity;
    }

    /**
     * 是否是简单对象类
     *
     * @param clazz
     * @return
     */
    private static boolean isSimpleClass(Class clazz) {
        Class[] clazzes = new Class[]{Integer.class, Long.class, Boolean.class, String.class, byte.class, byte[].class, int.class, long.class,
                boolean.class};
        return ArrayUtils.contains(clazzes, clazz);
    }

    /**
     * 首字母大写
     *
     * @param string
     * @return
     */
    public static String toUpperFirstChar(String string) {
        char[] charArray = string.toCharArray();
        charArray[0] -= 32;
        return String.valueOf(charArray);
    }

}
