package ia;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.Map;

@Component
public class IaClient {

    private final RestTemplate restTemplate;
    private final String iaUrl = "http://localhost:5000/api/analise"; 
    

    public IaClient() {
        this.restTemplate = new RestTemplate();
    }

    public String processarAnalise(String dadosEntrada) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> body = Map.of("dadosEntrada", dadosEntrada);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

            @SuppressWarnings("rawtypes")
			ResponseEntity<Map> response = restTemplate.postForEntity(iaUrl, request, Map.class);

            if (response.getBody() != null && response.getBody().containsKey("resultado")) {
                return response.getBody().get("resultado").toString();
            } else {
                return "Erro: resposta da IA inválida.";
            }
        } catch (Exception e) {
            return "Erro ao conectar com IA: " + e.getMessage();
        }
    }
}
