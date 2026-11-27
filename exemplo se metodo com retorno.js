class Main{
	
       int soma(){ // método soma com retorno
           
         int numero =4;
         int numero2=9;
         
         return numero + numero2;
       }// os métodos devem ser separados
       
      public static void main(String [] args){
          
          Main obj = new Main();
          
          int resultado = obj.soma();
          
          System.out.println("a  soma dos valores e:"+ resultado);
      } 
      
	
}
