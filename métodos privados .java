public class Main{
    
    
    private String nome;
    private int idade;
    
    Main(String nome, int idade){
        
        this.nome=nome;
        this.idade=idade;
        
    }
    
    void mensagem(){
        
        System.out.println("nome:"+ nome);
                System.out.println("idade"+ idade);

    }
    
    boolean Idadec(){
        
        return idade>=18;
    }
    
    public static void  main(String []args){
        
        Main obj1 = new Main("Clara",  13);
        Main obj2 = new Main("Xico",  67);
        
        
        obj1.mensagem();
        
        System.out.println("E adulto "+ obj1.Idadec());
                System.out.println("E adulto "+ obj2.Idadec());

    }
    
}
// aula sobre criação  de métodos.
// checagem   de  idade com  método  de retorno booleano.

