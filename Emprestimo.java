import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class Emprestimo {

    Date dataEmprestimo = new Date();

    /* Método para obter a variável dataEmprestimo */
    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    /* Método para setar a variável dataEmprestimo */
    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    Date dataPrevista = new Date();
    Date data_aux = new Date();
    String nome;

    /* Cada Empréstimo é composto de vários itens */
    List<Item> i = new ArrayList<Item>();

    /*
     * Passo 1 – Para cada livro, calcula a data de devolução individual.
     * Passo 2 – Fluxo alternativo (3.a): se houver 3 ou mais livros, adiciona
     *           +2 dias extras para cada livro a partir do 3º (índice >= 2).
     * Passo 3 – Determina o maior prazo (data mais distante) entre todos os itens.
     * Passo 4 – Atribui essa data de devolução a todos os itens do empréstimo.
     * Passo 5 – Retorna a data prevista de devolução.
     */
    public Date CalculaDataDevolucao() {

        Date date = new Date(); // data atual = data do empréstimo

        // Passo 1: calcula a data de devolução de cada item individualmente
        for (int j = 0; j < i.size(); j++) {
            i.get(j).calculaDataDevolucao(date);
        }

        // Passo 2 – Fluxo alternativo 3.a: 3 ou mais livros
        // A partir do 3º livro (índice 2 em diante), adiciona +2 dias extras
        if (i.size() >= 3) {
            for (int j = 2; j < i.size(); j++) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(i.get(j).getDataDevolucao());
                calendar.add(Calendar.DATE, 2);
                i.get(j).setDataDevolucao(calendar.getTime());
            }
        }

        // Passo 3: determina o maior prazo (data mais distante) entre todos os itens
        dataPrevista = i.get(0).getDataDevolucao();
        for (int j = 1; j < i.size(); j++) {
            if (i.get(j).getDataDevolucao().after(dataPrevista)) {
                dataPrevista = i.get(j).getDataDevolucao();
            }
        }

        // Passo 4: atribui a maior data de devolução a todos os itens
        for (int j = 0; j < i.size(); j++) {
            i.get(j).setDataDevolucao(dataPrevista);
        }

        // Passo 5: retorna a data prevista
        return dataPrevista;
    }
}
