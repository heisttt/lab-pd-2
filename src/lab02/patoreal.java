package lab02;
public class patoreal extends pato{
    public patoreal(){
        cuaqueable=new cuaqueo();
        volable=new vuelaconalas();
    }
    @Override
    public void  mostrar(){
        System.out.println("Yo soy un verdadero pato real");
}
}
