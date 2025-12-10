package com.reward_project.music.exception;

public class UserPasswordErrorException extends  RuntimeException{
    public UserPasswordErrorException (String message) {
        super(message);
    }
}
