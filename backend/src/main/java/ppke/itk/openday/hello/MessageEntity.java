package ppke.itk.openday.hello;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name = "app_message")
public class MessageEntity {

    @Id
    private Long id;

    @Setter
    @Column(nullable = false)
    private String message;

    protected MessageEntity() {}

    public MessageEntity(Long id, String message) {
        this.id = id;
        this.message = message;
    }

}
