package lab02;
public class patodegoma extends pato{
    public patodegoma(){
        cuaqueable=new chirreo();
        volable=new novuela();
    }
    @Override
        public void mostrar(){
            System.out.println("Yo soy un patito de goma");
      
    }
}
