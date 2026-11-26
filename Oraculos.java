public class Oraculos {
    private String tema;
    private int codigo;
    private String infoPrincipal;

    Oraculos(String tema, String infoPrincipal){
        this.codigo = null;
        this.tema = tema;
        this.infoPrincipal = infoPrincipal;
    }
    public void cadastrarDica(String descricao, String tema, int codigo, int importancia, int[] usoIA){

    }
  public void  cadastrarMinitutorial(String url, String tema,  int nivelComplexidade, int codigo, int importancia , int[] usoIA){

  }
 public  void  cadastrarRelato(String depoimento, String nomeAutora, int idadeAutora, String naturalidadeAutora,  String tema,
                  int codigo, int importancia,int[] usoIA){

    }
 public String listarOraculo(int codigo){

    }
 public  String[] listarOraculosPorPopularidade(){

    }
 public  int importanciaVerificadaOraculo(int codigo){

    }

    @ Override
    public boolean equals(Object obj){
        if(this == obj ){
            return true;
        }
        if(obj == null ){
            return false;
        }
        if(this.getClass() != obj.getClass()){
            return false;
        }


        Dica outro = Dica (obj);
        return this.codigo == outro.codigo;
    }
}
