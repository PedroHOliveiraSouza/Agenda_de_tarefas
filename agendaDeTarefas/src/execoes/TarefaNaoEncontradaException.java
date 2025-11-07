package execoes;

public class TarefaNaoEncontradaException extends RuntimeException {
	public TarefaNaoEncontradaException(int id) {
		super("Tarefa com ID " + id + " não foi encontrada.");
	}
}
