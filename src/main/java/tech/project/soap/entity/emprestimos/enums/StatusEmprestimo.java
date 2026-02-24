package tech.project.soap.entity.emprestimos.enums;

public enum StatusEmprestimo {

    ATIVO,
    DEVOLVIDO,
    ATRASADO;

    private String value;

    public static StatusEmprestimo fromValue(String value){return valueOf(value);}
}
