interface Playable {
    void play();
}

class Football implements Playable {
    @Override
    public void play() {
        System.out.println("Playing Football!");
    }
}

class Chess implements Playable {
    @Override
    public void play() {
        System.out.println("Playing Chess!");
    }

    public void hello() {
        System.out.println("Hello");
    }
}

public class GameApp {
    public static void main(String args[]) {
        Football game1 = new Football();
        Playable game2 = new Chess();

        game1.play();
        game2.play();
        // game2.hello();
    }
}