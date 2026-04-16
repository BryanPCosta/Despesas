package Entities;

public class Categoria {
    private String name;

    public Categoria (){

    }

    public Categoria(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "name='" + name + '\'' +
                '}';
    }
}
