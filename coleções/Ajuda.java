import coleções.MensagemDeApoio;

import java.util.ArrayList;
package coleções;

public class Ajuda {
    private String descricao;
    private String autor;
    private int apoio;
    private int id;
    private int contadorMensagens;
    ArrayList<String> MensagemDeApoio;

    public Ajuda(String descricao, String nome, int id) {
        this.descricao = descricao;
        autor = nome;
        this.id = id;
        MensagemDeApoio = new ArrayList<>();
    }

    public void incrementaApoio(){
        apoio++;
    }

    @Override
    public String toString() {
        return descricao + " - " + autor + " - " + apoio;
    }

    public String exibirMensagens() {
        return Arrays.toString(mensagens);
    }

    public void adicionaMensagem(String descricao, String autor){
        MensagemApoio m = new MensagemApoio(descricao, autor);
        mensagens[contadorMensagens++] = m;//atencao para o controle do array
    }
}
