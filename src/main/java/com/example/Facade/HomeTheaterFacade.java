package com.example.Facade;

class HomeTheaterFacade {
    private Lights lights = new Lights();
    private Tv tv = new Tv();
    private SoundSystem sound = new SoundSystem();

    void startMovie() {
        System.out.println("Get ready to watch a movie...");
        lights.off();
        tv.on();
        sound.on();
    }

    void endMovie() {
        System.out.println("Shutting down the theater...");
        lights.on();
        tv.off();
        sound.off();
    }
}
