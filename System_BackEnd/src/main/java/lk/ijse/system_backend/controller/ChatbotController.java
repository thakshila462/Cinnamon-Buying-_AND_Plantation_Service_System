package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.ChatRequestDto;
import lk.ijse.system_backend.dto.ChatResponseDto;
import lk.ijse.system_backend.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chatbot")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ChatbotController {

    private final ChatbotService chatbotService;

    @PostMapping
    public ChatResponseDto chat(@RequestBody ChatRequestDto request) {
        String reply = chatbotService.getReply(
                request.getUserId(),
                request.getMessage()
        );
        return new ChatResponseDto(reply);
    }
}