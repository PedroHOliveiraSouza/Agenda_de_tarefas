package dados;

import java.time.LocalDate;

public class Tarefa {
	private final int id;
	private String titulo;
	private boolean feita;
	private LocalDate prazo;

	public Tarefa(int id, String titulo, LocalDate prazo) {
		this.id = id;
		this.titulo = titulo;
		this.prazo = prazo;
		this.feita = false;
	}

	public void concluir() {
		feita = true;
	}

	public void mudarPrazo(LocalDate novoPrazo) {
		this.prazo = novoPrazo;
		System.out.println("Prazo da tarefa '" + titulo + "' atualizado para " + novoPrazo);
	}

	public int getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public LocalDate getPrazo() {
		return prazo;
	}

	public boolean isFeita() {
		return feita;
	}

	public String toString() {
		String status = feita ? "Concluída" : " Pendente";
		return "ID " + id + " | " + titulo + " | " + status + " | Prazo: " + prazo;
	}
}
