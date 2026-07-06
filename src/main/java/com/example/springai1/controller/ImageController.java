package com.example.springai1.controller;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImageOptionsBuilder;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class ImageController {

    private final ObjectProvider<ImageModel> imageModelProvider;

    public ImageController(ObjectProvider<ImageModel> imageModelProvider) {
        this.imageModelProvider = imageModelProvider;
    }

    // 이미지 생성은 현재 예제에서 OpenAI ImageModel을 사용합니다.
    // Chat은 openai/gemini/ollama를 선택할 수 있지만, 이미지 생성은 provider 선택 대상이 아닙니다.
    @GetMapping("/imgGen")
    public String generateImage(@RequestParam String request) {
        ImageModel imageModel = imageModelProvider.getIfAvailable();
        if (imageModel == null) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "사용 가능한 ImageModel이 없습니다. OpenAI 설정을 확인하세요.");
        }

        ImageOptions options = ImageOptionsBuilder.builder()
                .model("dall-e-3")
                .width(1024)
                .height(1024)
                .build();

        ImagePrompt prompt = new ImagePrompt(request, options);
        ImageResponse response = imageModel.call(prompt);
        String imageUrl = response.getResult().getOutput().getUrl();
        return "redirect:" + imageUrl;
    }
}
