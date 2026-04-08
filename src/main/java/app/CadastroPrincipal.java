package app;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.javalin.Javalin;

public class CadastroPrincipal {
	
	private static List<CadastroAluno> lista = new ArrayList<CadastroAluno>();
	
	public static void main(String[] args) throws IOException {
		createApp().start(7000);
		ApiExternaService apiExternaService = new ApiExternaService();
		System.out.println("Questão criação: " + incluir(apiExternaService)); 
		System.out.println("Questão obter da lista: " + obterLista(apiExternaService)); 
		System.out.println("Questão obter por id: " + obterPorId(apiExternaService, 1)); 
		System.out.println("Questão status: " + obterStatus(apiExternaService)); 
	}
	
	private static String incluir(ApiExternaService apiExternaService) throws IOException{		
		String json = """
				{
				"id": 1,
				"nome": "Thiago Nogueira",
				"cpf": "02227687037",
				"curso": "Análise e Desenvolvimento de Sistemas"
				}
				""";
		
		ApiResponse response = apiExternaService.httpRequest("/alunos", "POST", json, null);
		
		return response.toString();
	}
	
	
	private static String obterLista(ApiExternaService apiExternaService) throws IOException{		
		ApiResponse response = apiExternaService.httpRequest("/alunos", "GET", null, null);
		
		return response.toString();
	}
	
	
	private static String obterPorId(ApiExternaService apiExternaService, int id) throws IOException{		
		ApiResponse response = apiExternaService.httpRequest("/alunos/"+id, "GET", null, null);
		
		return response.toString();
	}
	
	
	private static String obterStatus(ApiExternaService apiExternaService) throws IOException{		
		ApiResponse response = apiExternaService.httpRequest("/status", "GET", null, null);
		
		return response.toString();
	}
	
	public static Javalin createApp() {
		Javalin app = Javalin.create();
		
		//GET /hello
		app.get("/hello", ctx -> ctx.result("Hello, Javalin!"));
		
		//GET /status
		app.get("/status", ctx -> {
			
			Map<String, String> response = new HashMap<String, String>();
			
			response.put("status", "ok");
			response.put("timestamp", LocalDateTime.now().toString());
			
			ctx.json(response);
		});
		
		//POST /echo
		app.post("/echo", ctx -> {
			Map<String, String> response = ctx.bodyAsClass(Map.class);
			ctx.json(response);
		});
		
		
		//GET /saudacao/{nome}
		app.get("/saudacao/{nome}", ctx -> {
			
			String nome = ctx.pathParam("nome");
			
			Map<String, String> response = new HashMap<String, String>();
			
			response.put("mensagem", "Olá, "+nome+"!");
			
			ctx.json(response);
			
		});
		
		//POST - incluir um aluno - /alunos
		app.post("/alunos", ctx -> {
			
			CadastroAluno aluno = ctx.bodyAsClass(CadastroAluno.class);
			lista.add(aluno);
			ctx.status(201).json(aluno);
		}); 
		
		
		//GET - recuperar os alunos - /alunos
		app.get("/alunos", ctx -> {
			ctx.json(lista);
		}); 
		
		//GET - recuperar aluno por id - /alunos/{id}
		app.get("/alunos/{id}", ctx -> {
			
			try {
				int id = Integer.valueOf(ctx.pathParam("id"));
				
				Optional<CadastroAluno> alunoEncontrado = lista.stream().filter(i -> i.getId() == id).findFirst(); //i.id = id
				
				if(alunoEncontrado.isPresent()) {
					ctx.json(alunoEncontrado.get());
				}else {
					ctx.status(404).json(Map.of("erro", "O aluno " + id + " não foi encontrado!"));

				}
			} catch (NumberFormatException e) {
				ctx.status(400).json(Map.of("erro", "O id deve ser um número inteiro!"));
			}
		});
		return app;
	}
	
	
	public static void limparLista() {
		lista.clear();
	}
}