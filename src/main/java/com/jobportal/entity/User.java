package com.jobportal.entity;

import com.jobportal.dto.AccountTYpe;

import com.jobportal.dto.UserDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection="users")
public class User {
    @Id
    private String id;
    private String name;
    @Indexed(name = "email_1", unique = true)
    private String email;
    private String password;
    private AccountTYpe accountTYpe;

    public UserDTO toDTO(){
        return new UserDTO(this.id , this.name , this.email, this.password,this.accountTYpe);
    }
}
