class Main{
    int numero;
    String fala;
    
    Main(int numero,  String texto){ //construtor
        this.numero=numero; // this e recomendado   para evitar ambigidade  
        this.fala= texto;
        
    
    }
    void mensagem(){  // metodo void
        
        System.out.println("numero:"+ numero);
         System.out.println("String:"+ fala);
    }
    
    int getNumero(){ //metodo get
        
        return numero;
    }
    
    public static void main(String [] args){
       Main obj =  new  Main(10,"Ola mundo");
       
       obj.mensagem();
       
       int numero= obj.getNumero();
       System.out.println("numero de  get numero e "+ numero);
        
        
    }
    
    
}
