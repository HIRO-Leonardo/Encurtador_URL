package com.encurtadorlink.V1;


import com.encurtadorlink.V1.dto.ShortenUrlRequest;
import com.encurtadorlink.V1.entity.UrlEntity;
import com.encurtadorlink.V1.repository.UrlRepository;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.Map;

public class UrlCadastroStep extends StepDefsDefault{

    private final RestTestClient restTestClient;
    private RestTestClient.ResponseSpec responseTest;

    public UrlCadastroStep(RestTestClient restTestClient) {
        this.restTestClient = restTestClient;
    }

    @Autowired
    private UrlRepository urlRepository;

    private ShortenUrlRequest shortenUrlRequest;

    private ResponseEntity<UrlEntity> response1;



    @Dado("que eu possuo os seguintes dados da url")
    public void queEuPossuoOsSeguintesDadosDaUrl(DataTable dataTable){
        Map<String, String> data = dataTable.asMaps().get(0);
        shortenUrlRequest = new ShortenUrlRequest(data.get("url"));
    }

    @Quando("eu faco uma cadastro para o sistema de encurtar url")
    public void euFacoUmaCadastroParaOSistemaDeEncurtarUrl() throws URISyntaxException {
        this.responseTest = restTestClient.post()
                .uri("/shorten-url")
                .contentType(MediaType.APPLICATION_JSON)
                .body(shortenUrlRequest)
                .exchange();

    }
    @Entao("o sistema deve retornar status {int}")
    public void oSistemaDeveRetornarStatus(int status) {
        this.responseTest.expectStatus().isEqualTo(status);
    }


}
