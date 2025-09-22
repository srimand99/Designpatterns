package com.example.Facade;

public class Client {
    public static void main(String[] args) {
        HomeTheaterFacade theater = new HomeTheaterFacade();
        theater.startMovie();
        theater.endMovie();
    }
}