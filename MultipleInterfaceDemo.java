interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

interface Phone {
    void makeCall();
}

class Smartphone implements Camera, MusicPlayer, Phone {
    
    public void takePhoto() {
        System.out.println("Taking a photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }

    public void makeCall() {
        System.out.println("Making a phone call");
    }
}


public class  MultipleInterfaceDemo {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();

        phone.takePhoto();
        phone.playMusic();
        phone.makeCall();
    }
}