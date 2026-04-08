package app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.javalin.testtools.JavalinTest;
import okhttp3.Response;

public class CadastroPrincipalTest {
	
	@BeforeEach
	 void setup() {
		CadastroPrincipal.limparLista();
	}
	
	@Test
	public void deveRetornarHello() {
		JavalinTest.test(CadastroPrincipal.createApp(), (server, client) -> {
			Response response = client.get("/hello");
			String body = response.body().string();
			assertEquals(200, response.code());
			assertEquals("Hello, Javalin!", body);
		});
	}
	
	@Test
	public void deveCriarNovoAluno() throws Exception{
		JavalinTest.test(CadastroPrincipal.createApp(), (server, client) -> {
			String json = """
					{
					"id": 1,
					"nome": "Thiago Nogueira",
					"cpf": "02227687037",
					"curso": "Análise e Desenvolvimento de Sistemas"
					}
					""";
			Response response = client.post("/alunos", json);
			String responseBody = response.body().string();
			ObjectMapper mapper = new ObjectMapper();
			CadastroAluno aluno = mapper.readValue(responseBody, CadastroAluno.class);
			
			assertEquals(201, response.code());
			assertEquals(1, aluno.getId());
			assertEquals("Thiago Nogueira", aluno.getNome());
			assertEquals("02227687037", aluno.getCpf());
			assertEquals("Análise e Desenvolvimento de Sistemas", aluno.getCurso());

		});
	}
	
	@Test
	public void deveBuscarAlunoCadastrado() throws Exception {
		JavalinTest.test(CadastroPrincipal.createApp(), (server, client) -> {
			String json = """
					{
					"id": 2,
					"nome": "Wallace Martins",
					"cpf": "02451487456",
					"curso": "TI"
					}
					""";
			client.post("/alunos", json);
			Response response = client.get("/alunos/2");
			String responseBody = response.body().string();
			ObjectMapper mapper = new ObjectMapper();
			CadastroAluno aluno = mapper.readValue(responseBody, CadastroAluno.class);
			assertEquals(200, response.code());
			assertEquals(2, aluno.getId());
			assertEquals("Wallace Martins", aluno.getNome());
			assertEquals("02451487456", aluno.getCpf());
			assertEquals("TI", aluno.getCurso());
		});
	}
	
	@Test
	public void deveRetornarListaAlunos() throws Exception{
		JavalinTest.test(CadastroPrincipal.createApp(), (server, client) -> {
			String json = """
					{
					"id": 3,
					"nome": "João Pereira",
					"cpf": "02451144753",
					"curso": "Ciências contábeis"
					}
					""";
			Response postResponse = client.post("/alunos", json);
			assertEquals(201, postResponse.code());
			Response response = client.get("/alunos");
			String responseBody = response.body().string();
			ObjectMapper mapper = new ObjectMapper();
			CadastroAluno[] alunos = mapper.readValue(responseBody, CadastroAluno[].class);
			assertEquals(200, response.code());
			assertTrue(alunos.length > 0);
			assertEquals(3, alunos[0].getId());
		});
	}
}
