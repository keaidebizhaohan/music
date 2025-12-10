package com.reward_project.music.exception;

public class UserNotExistException extends  RuntimeException{
    public UserNotExistException(String message) {
        super(message);
    }
}
