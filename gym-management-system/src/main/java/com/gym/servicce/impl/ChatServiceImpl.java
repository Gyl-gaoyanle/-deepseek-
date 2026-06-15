package com.gym.servicce.impl;

import com.gym.servicce.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService {
    @Value("${deepseek.api.key}")
    private String apiKeyFromConfig;

    @Value("${deepseek.api.url:https://api.deepseek.com/v1/chat/completions}")
    private String apiUrl;

    @Value("${deepseek.model:deepseek-chat}")
    private String defaultModel;

    @Override
    public String queryChat(String content, String model) {
        String userContent = content == null ? "":content.trim();
        if (userContent.isEmpty()){
            return "我还没有收到你的问题,请重新提问";
        }
        String resolvedModel = (model == null || model.trim().isEmpty()) ? defaultModel : model.trim();
        String apiKey = apiKeyFromConfig;
        if (apiKey==null||apiKey.trim().isEmpty()){
            apiKey = System.getenv("DEEPSEEK_API_KEY");
        }
        if (apiKey == null || apiKey.trim().isEmpty()){
            throw new IllegalStateException("未配置DeepSeeek Api KEY");
        }

        try {

            ObjectMapper objectMapper = new ObjectMapper();
            HashMap<String, Object> payload = new HashMap<>();
            payload.put("model", resolvedModel);
            payload.put("stream",false);

            ArrayList<Map<String,String>> messages = new ArrayList<>();
            //回答问题人设
            messages.add(new HashMap<String,String>(){{
                put("role","system");
                put("content","你是健身房专业顾问，请根据用户问题给出科学、实用的训练与饮食建议，回答简洁清晰。");
            }});
            messages.add(new HashMap<String,String>(){{
                put("role","user");
                put("content",userContent);
            }});
            payload.put("messages",messages);
            //请求体
            String requestBody = objectMapper.writeValueAsString(payload);
            //请求头
            HttpURLConnection connection = (HttpURLConnection)new URL(apiUrl).openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setRequestProperty("Authorization","Bearer "+apiKey);
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            //发送请求
            OutputStream os = connection.getOutputStream();
            os.write(requestBody.getBytes(StandardCharsets.UTF_8));
            os.flush();
            os.close();

            // 获取响应
            int statusCode = connection.getResponseCode();
            InputStream is;
            if (statusCode >= 200 && statusCode < 300) {
                is = connection.getInputStream();
            } else {
                is = connection.getErrorStream();
            }

            //读取响应
            String responseBody = readAll(is);

            if (statusCode < 200 || statusCode >= 300){
                throw new RuntimeException("DeepSeeek API 请求失败,status"+statusCode+",body = "+responseBody);
            }

            JsonNode root = objectMapper.readTree(responseBody);
            JsonNode choices = root.path("choices");
            if (choices.isArray() && choices.size()>0){
                JsonNode message = choices.get(0).path("message");
                String reply = message.path("content").asText(null);
                if (reply != null && !reply.trim().isEmpty()){
                    return reply;
                }
            }
            throw new RuntimeException("deep seek返回无法解析:choices[0].message.content为空");
        } catch (IOException e) {
            throw new RuntimeException("DEEPSEEK 调用失败");
        }

    }

    
    private String readAll(InputStream is) throws IOException {
        if (is ==null) return "";
        StringBuilder sb = new StringBuilder();
        BufferedReader br = new BufferedReader(new InputStreamReader(is,StandardCharsets.UTF_8));
        String line;
        while ((line = br.readLine()) != null){
            sb.append(line);

        }
        br.close();
        return sb.toString();
    }
}
