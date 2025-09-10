package br.com.dio.model;

public class Space {

    private Integer actual; //número que usuário irá inserir
    private final int expected; //número fixo do tabuleiro do sudoku
    private final boolean fixed; //para saber se usuario acertou ou não número

    public Space(int expected, boolean fixed) {
        this.expected = expected;
        this.fixed = fixed;
        if(fixed){
            this.actual = expected;
        }
    }

    //criando construtor(com Alt e insert)
    public Space(boolean fixed, Integer actual, int expected) {
        this.expected = expected;
        this.fixed = fixed;
        if(fixed){
            actual = expected; //está dizendo que números fixos no tabuleiro não podem ser alterados
        }
    }

    public Integer getActual() {
        return actual;
    }

    //criando um setter para o valor atual inserido pelo usuario para ele pode alterar
    public void setActual(Integer actual) {
        if (fixed) return; //se eel for fixo não dá a opção de editar
        this.actual = actual;
    }

    public void clearSpace(){
        setActual(null);
    }

    public int getExpected() {
        return expected;
    }

    public boolean isFixed() {
        return fixed;
    }
}
