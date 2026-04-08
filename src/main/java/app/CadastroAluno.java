package app;

public class CadastroAluno {
	
	private String nome;
	private String cpf;
	private String curso;
	private int id;
	
	public CadastroAluno() {
	}
	
	public CadastroAluno(String nome, String cpf, String curso, int id) {
		super();
		this.nome = nome;
		this.cpf = cpf;
		this.curso = curso;
		this.id = id;
	}
	
	@Override
	public String toString() {
		return "Aluno " + nome;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	
}
