package lab02;
public abstract class pato {
    volable volable;
    cuaqueable cuaqueable;
    
    public pato(){
        
    }
    abstract void mostrar();
       
    public void realizarcuaqueo(){
        cuaqueable.cuaquear();
    }
    public void realizarvuelo(){
    volable.volar();
    }
    public void nadar(){
        System.out.println("TODOS LOS PATOS NADAN");
    }
}
