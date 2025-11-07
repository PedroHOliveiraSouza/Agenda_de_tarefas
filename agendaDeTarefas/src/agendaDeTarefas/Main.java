package agendaDeTarefas;

import dados.Tarefa;
import servico_Agenda.Agenda;
import execoes.TarefaNaoEncontradaException;
import java.time.LocalDate;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		System.out.println("Minha Agenda de Tarefas\n");

		Agenda agenda = new Agenda();

		agenda.adicionar("Responder e-mails", LocalDate.now());
		agenda.adicionar("Finalizar projeto Java", LocalDate.now().plusDays(3));
		agenda.adicionar("Comprar presentes", LocalDate.now().minusDays(1));

		try {
			agenda.concluir(1);

			Tarefa t2 = agenda.buscar(2);
			t2.mudarPrazo(LocalDate.now().plusWeeks(1));

			agenda.remover(3);
		} catch (TarefaNaoEncontradaException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		System.out.println("Tarefas Pendentes");
		List pendentes = agenda.listarPendentes();
		for (Object obj : pendentes) {
			System.out.println(obj);
		}

		try {
			System.out.println("\nBuscando tarefa inexistente...");
			agenda.buscar(99);
		} catch (TarefaNaoEncontradaException e) {
			System.out.println(" Exceção tratada: " + e.getMessage());
		}
	}
}
