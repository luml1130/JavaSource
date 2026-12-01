package com.luml.test.spock;

public class UserService {

    public boolean checkName(String name){
        return name != null && !name.trim().isEmpty();
    }
}
