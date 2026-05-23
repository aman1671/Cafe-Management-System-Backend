package com.inn.cafe.DTO;


public class UserDTO {

    private Long userId;
    private String userName;
    private String status;

   
    public UserDTO() {}

    public UserDTO(Long userId, String userName, String status) {
        this.userId = userId;
        this.userName = userName;
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

