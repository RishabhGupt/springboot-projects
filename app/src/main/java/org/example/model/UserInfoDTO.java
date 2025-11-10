package org.example.model;

import lombok.Data;
import org.example.entities.UserInfo;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class UserInfoDTO {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private Long phoneNumber;

}
