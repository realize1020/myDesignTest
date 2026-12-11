package com.example.design.test;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AppsrecretTest {

    private static final String HMAC_SHA256 = "HmacSHA256";
    //private static final String appSecret = "a8r5wxtghj42yfqe4zfvhjtvhe46ph56";
    private static final String appSecret = "q42ya8v3d87wo5lva8sxwpg8the82zwf";
    //private static final String appId = "fskcsfgsaktkjey3gg";
    private static final String appId = "isayljesgltd7ufumd";
    public static void main(String[] args) throws NoSuchAlgorithmException, InvalidKeyException {

        long timestamp = new Date().getTime() / 1000;
        //long timestamp = 1780052087L;
        System.out.println(timestamp);

//        HashMap<String, Object> params = new HashMap<>();
//        params.put("appId", appId);
//        params.put("appSecret", appSecret);

        String uri="/open-api/save/PURCHASE_REQUEST";
        //String uri="/open-api/auth/oauth/token";


        String body ="{\"code\":\"JHSQ-260529-001\",\"bizDate\":1780046689807,\"principal\":\"191201\",\"department\":\"1608\",\"comment\":\"测试计划提报\",\"details\":[{\"lineKey\":\"2060280602405908481\",\"item\":\"射流器\",\"tranUnit\":\"套\",\"tranQty\":\"2.000000\",\"requiredDate\":\"1788019200000\",\"remark\":\"123\"}]}";
        PurchaseRequestDTO requestDTO = JSONUtil.toBean(body, PurchaseRequestDTO.class);

        Map<String, Object> params = BeanUtil.beanToMap(requestDTO,false,true);

        // 1. 过滤null值并排序
        Map<String, Object> sortedParams = new TreeMap<>();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            if (entry.getValue() != null) {
                sortedParams.put(entry.getKey(), entry.getValue());
            }
        }

        // 2. 转为JSON字符串
        String bodyJson = JSONUtil.toJsonStr(sortedParams);
        //String bodyJson = toJsonString(params);
        if (bodyJson == null) {
            bodyJson = "{}";
        }

        // 3. 构建签名字符串
        StringBuilder signStr = new StringBuilder();
        signStr.append("uri=").append(uri).append("&");
        signStr.append("body=").append(bodyJson).append("&");
        signStr.append("timestamp=").append(timestamp).append("&");
        signStr.append("key=").append(appSecret);



        // 4. 计算HMAC-SHA256
        Mac mac = Mac.getInstance(HMAC_SHA256);
        SecretKeySpec secretKeySpec = new SecretKeySpec(
                appSecret.getBytes(StandardCharsets.UTF_8), HMAC_SHA256);
        mac.init(secretKeySpec);
        byte[] hash = mac.doFinal(signStr.toString().getBytes(StandardCharsets.UTF_8));

        // 5. 转为大写十六进制
        System.out.println(bytesToHex(hash).toUpperCase());
    }


    /**
     * 字节数组转十六进制字符串
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }

    /**
     * 对象转JSON字符串（简化示例，实际应使用JSON库）
     */
    private static String toJsonString(Map<String, Object> params) {
        // 使用Jackson、Gson等JSON库实现
        // 示例：return new ObjectMapper().writeValueAsString(params);
        return "{}"; // 占位
    }


}
