package servico_Agenda;

import dados.Tarefa;
import execoes.TarefaNaoEncontradaException;
import java.time.LocalDate;
import java.util.*;

public class Agenda {
    
    private Map tarefas = new HashMap();
    private int proximoId = 1;

    public Tarefa adicionar(String titulo, LocalDate prazo) {
        Tarefa t = new Tarefa(proximoId++, titulo, prazo);
        tarefas.put(t.getId(), t);
        System.out.println("➕ Tarefa adicionada: " + titulo);
        return t;
    }

    public Tarefa buscar(int id) {
        Tarefa t = (Tarefa) tarefas.get(id);
        if (t == null)
            throw new TarefaNaoEncontradaException(id);
        return t;
    }

    public void concluir(int id) {
        Tarefa t = buscar(id);
        t.concluir();
        System.out.println(t.getTitulo() + " concluída!");
    }

    public void remover(int id) {
        Tarefa t = buscar(id);
        tarefas.remove(id);
        System.out.println(t.getTitulo() + " removida!");
    }

    public List listarPendentes() {
        List pendentes = new ArrayList();

        for (Object obj : tarefas.values()) {
            Tarefa t = (Tarefa) obj;
            if (!t.isFeita())
                pendentes.add(t);
        }

        Collections.sort(pendentes, new Comparator() {
            public int compare(Object o1, Object o2) {
                return ((Tarefa) o1).getPrazo().compareTo(((Tarefa) o2).getPrazo());
            }
        });

        return pendentes;
    }

    public List listarTodas() {
        return new ArrayList(tarefas.values());
    }
}
