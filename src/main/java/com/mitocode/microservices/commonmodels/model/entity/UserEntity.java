package com.mitocode.microservices.commonmodels.model.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@Builder
@Document(collection = "user")
public class UserEntity {

    @Id
    private String id;
    private String name;
    private String email;
    private String lastname;
    private String username;
    private String password;
    private String[] roles;

}
