package br.com.dio.model;

import java.util.Collection;
import java.util.List;

import static br.com.dio.model.GameStatusEnum.COMPLETE;
import static br.com.dio.model.GameStatusEnum.INCOMPLETE;
import static br.com.dio.model.GameStatusEnum.NON_STARTED;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;


public class Board {
    //um dos lists representa coluna, e outro representa a linha
    private final List<List<Space>> spaces;

    public Board(List<List<Space>> spaces) {
        this.spaces = spaces;
    }

    //liberando acesso para leitura

    public List<List<Space>> getSpaces() {
        return spaces;
    }

    //acompanhando staus do jogo
    public GameStatusEnum getStatus(){
        if (spaces.stream().flatMap(Collection::stream).noneMatch(s -> !s.isFixed() && nonNull(s.getActual()))){
            return NON_STARTED;
        }

        return spaces.stream().flatMap(Collection::stream).anyMatch(s -> isNull(s.getActual())) ? INCOMPLETE : COMPLETE;
    }

    //verificando se números inseridos estão diferentes do gabarito
    public boolean hasErrors(){
        if(getStatus() == NON_STARTED){
            return false;
        }

        return spaces.stream().flatMap(Collection::stream)
                .anyMatch(s -> nonNull(s.getActual()) && !s.getActual().equals(s.getExpected()));
    }

    //nesse metodo clearValue estamos permitindo que o usuário possa apagar um número inserido por ele mesmo
    //exceto os números fixos do tabuleiro
    public boolean changeValue(final int col, final int row, final int value){
        var space = spaces.get(col).get(row);
        if (space.isFixed()){
            return false; //bloqueando edição de um número fixo
        }

        space.setActual(value);
        return true; //permitindo edição para colocar ou mudar o número em uma célula
    }


    public boolean clearValue(final int col, final int row){
        var space = spaces.get(col).get(row); //isso indica qual célula do tabuleiro queremos acessar
        if (space.isFixed()){
            return false; //se número for fixo, não permite apagar
        }

        space.clearSpace();
        return true; //se número foi inserido pelo uusário, permite apagar
    }

    public void reset(){
        spaces.forEach(c -> c.forEach(Space::clearSpace));
    }

    //se tabuleiro esta td preenchiso e sem erros, o jogo terminou
    public boolean gameIsFinished(){
        return !hasErrors() && getStatus().equals(COMPLETE);
    }

}
