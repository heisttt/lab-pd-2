package lab02;
public class patocabezaroja extends pato{
    public patocabezaroja(){
        cuaqueable=new cuaqueo();
        volable=new vuelaconalas();
    }
    @Override
    public void  mostrar(){
        System.out.println("Yo soy un real PATO CABEZA ROJA");
    }
}
