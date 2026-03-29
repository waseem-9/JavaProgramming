package Interfaces;


interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("Taking a photo with 108MP camera");
    }
    public void playMusic() {
        System.out.println("Playing music from Spotify");
    }
}


public class MultipleInterface {

	public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.playMusic();
    }
}
