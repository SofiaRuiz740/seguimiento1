package EjercicioEnchufable;

public class Ventilador implements Enchufable {
    private boolean encendido;

    public Ventilador (){
        this.encendido = false;
    }
    @Override
    public void encender(){
        if (!encendido){
            encendido = true;
            System.out.println("Ventilador encendido");
        } else{
            System.out.println("El ventilador ya estaba encendido");
        }
    }
    @Override
    public void apagar(){
        if (encendido){
            encendido = false;
            System.out.println("Ventilador apagado");
        } else{
            System.out.println("El ventilador ya estaba apagado");
        }
    }
    @Override
    public boolean estaEncendido(){
        return encendido;
    }
}
