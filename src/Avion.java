public class Avion {
    //Clase siempre en mayúscula

    private int numAsientos;
    public boolean motor = false;
    private int numAsientosDefault = 100;
    private boolean luces = false;

    public Avion(int numAsientos) {
        this.numAsientos = numAsientos;
        //es el de tu clase = valor
    }

    public Avion() {
    }

    public int getNumAsientos() {
        return numAsientos;
    }

    public void setNumAsientos(int numAsientos) {
        if (numAsientos < 0) {
            this.numAsientos = numAsientosDefault;
        } else {
            this.numAsientos = numAsientos;
        }
    }

    public boolean isMotor() {
        return motor;
    }

    public void setMotor(boolean motor) {
        this.motor = motor;
    }

    public boolean isLuces() {
        return luces;
    }

    public void setLuces(boolean luces) {
        this.luces = luces;
    }



    public void despegar() {
        setMotor(true);
        setLuces(true);
        System.out.println("Estamos despegando...");
    }

    public void aterrizar() {
        setMotor(false);
        setLuces(false);
        System.out.println("Estamos aterrizando...");
    }
}
