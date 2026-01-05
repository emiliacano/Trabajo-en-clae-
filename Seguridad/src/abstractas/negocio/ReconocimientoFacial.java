package abstractas.negocio;

public class ReconocimientoFacial extends MetodoAutenticacion{
    private String mapaRostro;

    public ReconocimientoFacial(int nivelSeguridad, String rostro) {
        super(nivelSeguridad, "Reconocimiento Facial");
        this.mapaRostro = mapaRostro;
    }

    public String getRostro() {
        return mapaRostro;
    }

    public void setRostro(String rostro) {
        this.mapaRostro = rostro;
    }

    @Override
    public String toString() {
        return super.toString() + "\nRostro: " + mapaRostro;
    }

    @Override
    public boolean autenticar(String dato) {
        if (mapaRostro.contains(dato))
            return true;
        return false;
    }
}
