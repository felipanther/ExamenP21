package modelo;

public class AnimalExotico {
    private final String especie;

    public AnimalExotico(String especie) {
        if (especie == null || especie.trim().isEmpty()) {
            throw new IllegalArgumentException("La especie no puede estar vacía.");
        }
        this.especie = especie.trim();
    }

    public String getEspecie() {
        return especie;
    }
}
