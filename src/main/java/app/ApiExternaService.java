package app;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;


public class ApiExternaService {
private final String URL = "http://localhost:7000";
	
	public ApiResponse httpRequest(String urlString, String method, String payload, String contentType) throws IOException{	
	String entitiesURL = URL+urlString;
	
	URL url = new URL(entitiesURL);
	HttpURLConnection connection = (HttpURLConnection)url.openConnection();
	connection.setRequestMethod(method);
	connection.setConnectTimeout(5000);
	connection.setReadTimeout(5000);
	
	if(payload != null && ("POST".equals(method) || "PUT".equals(method))) {
		connection.setDoOutput(true);	
		connection.setRequestProperty("content-type", 
					contentType != null ? contentType : "application/json;charset=utf-8"
				);
			
			try(DataOutputStream dos = new DataOutputStream(connection.getOutputStream())){
				byte[] dadosEnviados = payload.getBytes(StandardCharsets.UTF_8);
				dos.write(dadosEnviados);
				dos.flush();
			}
			
		}
	
		StringBuilder response = new StringBuilder();
		
		int respondeCode = connection.getResponseCode();
		String responseMessage = connection.getResponseMessage();
		
		BufferedReader leitura = null;
		if(respondeCode >= 200 && respondeCode < 300) { 
			leitura = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));	
		} else {
			leitura = new BufferedReader(new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
		}
		
		String linha;
		while((linha = leitura.readLine()) != null) {
			response.append(linha);
		}
		
		leitura.close();
		connection.disconnect();
		
		return new ApiResponse(respondeCode, responseMessage, response.toString());	
	}
}


