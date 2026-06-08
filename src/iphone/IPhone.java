package iphone;

public class IPhone {
    public static void main(String[] args) {
        // Exemplo de uso das funcionalidades do IPhone
        
        // Reprodutor Musical
        iphone.music.ReprodutorDeMusica.selecionarMusica("Hello");
        iphone.music.ReprodutorDeMusica.tocar();
        iphone.music.ReprodutorDeMusica.pausar();

        // Aparelho Telefônico
        iphone.phone.AparelhoTelefonico.ligar("123456789");
        iphone.phone.AparelhoTelefonico.atender();
        iphone.phone.AparelhoTelefonico.iniciarCorreioVoz();

        // Navegador na Internet
        iphone.browser.NavegadorInternet.exibirPagina("www.dio.me");
        iphone.browser.NavegadorInternet.adicionarNovaAba();
        iphone.browser.NavegadorInternet.atualizarPagina();
    }

}
