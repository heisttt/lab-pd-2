package lab02;
public class patosenuelo extends pato{
    public patosenuelo(){
        cuaqueable=new cuaqueamudo();
        volable=new novuela();
    }
    @Override
    public void  mostrar(){
        System.out.println("Yo soy un pato senuelo");
}
}
