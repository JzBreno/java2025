package colecoes;

public class Deraldo {

   //var classe
   private static final String cpf = "08786762383-10";

   //variavel de instancia
   private String nome;

   public String meEncontre = "teste";

   public Deraldo(String nome) {
      this.nome = nome;
   }

   public Deraldo() {
   }

   @Override
   public String toString() {
      return "DeraldoGay{" +
              "nome='" + nome + '\'' +
              '}';
   }

   public static String getCpf() {
      return cpf;
   }

   public String getNome() {
      return nome;
   }

   public void setNome(String nome) {
      if(nome.length() > 5){
         System.out.println("impossivel adicionar esse nome");
      }else{
         this.nome = nome;
      }

   }

}
