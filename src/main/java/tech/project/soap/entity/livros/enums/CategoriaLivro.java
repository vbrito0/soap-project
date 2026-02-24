package tech.project.soap.entity.livros.enums;


public enum CategoriaLivro {

    FICCAO,
    NAO_FICCAO,
    TECNICO,
    BIOGRAFIA,
    INFANTIL;

    private String value;

    public static CategoriaLivro fromValue(String value){return valueOf(value);}
}
