package Model;

import java.util.ArrayList;
import java.util.Objects;

public class Nodo {

    private final int id, x, y, h;
    private final String nome;
    ArrayList<Integer> links;

    public Nodo(int id, int x, int y, int h, String nome, ArrayList<Integer> links) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.h = h;
        this.nome = nome;
        this.links = links;
    }

    public int getId() {
        return id;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getH() {
        return h;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Integer> getLinks() {
        return links;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Nodo nodo = (Nodo) o;
        return id == nodo.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
