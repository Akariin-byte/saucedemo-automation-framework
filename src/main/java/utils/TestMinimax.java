package utils;

import java.net.*;
import java.io.*;

public class TestMinimax {
    public static void main(String[] args) {
        try {
            // 1. 替换成你【新生成的 mm- 开头密钥】
            String apiKey = "mm-你自己的新密钥";

            URL url = new URL("https://api.minimax.chat/v1/text/chatcompletion_v2");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // 请求配置
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + "sk-api-tzRuSIwM4WsdaEKsuzLxktfV7oZN_uSsZLsgXWy7HYY3WbVPKLx_aXkyVYNbx2tvFA-nofY77e_FmoYSTpv9SeUUWHqACdgP9nY1EmHDew7BOJCU0CDKqCQ");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // 请求体
            String body = """
                {
                    "model": "abab5.5-chat",
                    "messages": [{"role":"user","content":"测试API是否可用"}]
                }
            """;

            // 发送
            try (OutputStream os = conn.getOutputStream()) {
                os.write(body.getBytes("UTF-8"));
            }

            // 获取响应
            int code = conn.getResponseCode();
            System.out.println("HTTP 状态码：" + code);

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(code == 200 ? conn.getInputStream() : conn.getErrorStream(), "UTF-8"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}