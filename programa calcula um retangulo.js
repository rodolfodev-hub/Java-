//programa calcula  um retangulo 

public class Main{
    
    private double largura;
    private double altura;
    
    public Main(double  largura, double altura){
        this.largura=largura;
        this.altura=altura;
    }
    
    public double getArea(){
        return largura * altura;
    }
    
    public double getPerimetro(){
        
        return 2* (largura* altura);
    }
	public static void main(String[] args) {
	Main obj = new Main(5.0,3.0);
	
	System.out.println("Largura"+ obj.largura);
	System.out.println("Altura"+ obj.altura);
	System.out.println("Area"+ obj.getArea());
	System.out.println("Perimetro"+ obj.getPerimetro()); //metodo get precisa de ()
	}
}

