package ppke.itk.openday.hello;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    private static final Long MESSAGE_ID = 1L;

    private final MessageRepository messageRepository;

    public HelloController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @GetMapping("/hello")
    public ResponseEntity<Message> getMessage() {
        return messageRepository.findById(MESSAGE_ID)
                .map(entity -> ResponseEntity.ok(
                        new Message(entity.getMessage())
                ))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/hello")
    public Message putMessage(@RequestBody MessageRequest request) {
        MessageEntity entity = messageRepository
                .findById(MESSAGE_ID)
                .orElse(new MessageEntity(MESSAGE_ID, request.message));

        entity.setMessage(request.message);

        MessageEntity saved = messageRepository.save(entity);

        return new Message(saved.getMessage());
    }

    public record Message(String message) {}

    public record MessageRequest(String message) {}

}
