package iphone.music;

public class ReprodutorDeMusica {
    public static void tocar(){
        System.out.println("Tocando musica...");
    }

    public static void pausar() {
        System.out.println("Pausando musica");
    }

    public static void selecionarMusica(String musica) {
        System.out.println("Tocando musica: " + musica);
    }
}
