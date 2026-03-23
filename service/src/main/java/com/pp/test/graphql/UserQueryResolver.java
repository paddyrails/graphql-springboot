package com.pp.test.graphql;

import com.pp.test.entity.UserEntity;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class UserQueryResolver {

    public UserQueryResolver(){

    }

    @QueryMapping
    public List<User> users(){
        List<UserEntity> users = new ArrayList<>();
        users.add( new UserEntity(UUID.randomUUID().toString(), "ram", "203 jeever st", 8900.99 ));
        users.add(new UserEntity(UUID.randomUUID().toString(), "bilo", "203 micro st", 2400.99 ));
        users.add(new UserEntity(UUID.randomUUID().toString(), "cursor", "900 acre st", 2400.99 ));

        return users.stream().map(this::toUser).toList();
    }

    private User toUser(UserEntity user){
        return new User(
                user.getName(),
                user.getAddress(),
                user.getSalary()
        );
    }
}
