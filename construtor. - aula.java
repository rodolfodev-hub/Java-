class  Main{
    
    String nome;
    int idade;
    
    
    // construtor
    
    public Main(String nome, int idade){
        this.nome= nome;
        this.idade=idade;
    }
        public static  void main(String [] args){
            Main obj = new  Main("Lucas", 44);  
            
            
            System.out.println("meu  nome e:" + obj.nome);
            System.out.println("minha idade e:" + obj.idade);
    
    
    
    }  
    
    
}

// não se   pode  declarar um construtor dentro  de um método
