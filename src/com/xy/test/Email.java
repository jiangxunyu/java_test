package com.xy.test;

/**
 * @Author: jxy
 * @DATE: 2020/12/24
 * @Description:
 **/
public enum Email {

    //常量  需要有对应的构造函数
    CONSTANT1,
    CONSTANT2,
    MODEL1("jxy","wul"),
    MODEL2("jxy","lingx","xxx"),
    MODEL3("jxy","zhang","xxx");

    //成员变量
    private String send;
    private String receiver;
    private String message;

    //构造函数
    Email() {
    }

    Email(String send,String receiver){
        this.send = send;
        this.receiver = receiver;
    };

    Email(String send,String receiver,String message){
        this.send = send;
        this.receiver = receiver;
        this.message = message;
    };

    //定义方法
    public String getSend(){
        return send;
    }

}
