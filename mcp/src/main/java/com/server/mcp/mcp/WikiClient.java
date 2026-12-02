package com.server.mcp.mcp;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.server.mcp.dto.WikiPageContent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class WikiClient {

	private final HttpClient httpClient;
	private final ObjectMapper objectMapper;

	@Value("${wiki.base-url}")
	private String baseUrl;

	@Value("${wiki.project}")
	private String project;

	@Value("${wiki.identifier}")
	private String wikiIdentifier;

	@Value("${wiki.pat}")
	private String pat;

	public WikiClient(ObjectMapper objectMapper) {
		this.httpClient = HttpClient.newHttpClient();
		this.objectMapper = objectMapper;
	}

	public WikiPageContent buscarConteudoPagina(String organizationUrl,
	                                   String projectId,
	                                   String wikiId,
	                                   String pageId) {
		try {
			String url = organizationUrl + "/" + projectId
					+ "/_apis/wiki/wikis/" + wikiId
					+ "/pages/" + pageId
					+ "?includeContent=true&api-version=7.0";

			// PAT enviada usando HTTP Basic Authentication.
			String credenciais = ":" + pat;
			String autenticacao = Base64.getEncoder().encodeToString(
					credenciais.getBytes(StandardCharsets.UTF_8)
			);

			HttpRequest request = HttpRequest.newBuilder()
					.uri(URI.create(url))
					.header("Authorization", "Basic " + autenticacao)
					.header("Accept", "application/json")
					.GET()
					.build();

			HttpResponse<String> response = httpClient.send(
					request,
					HttpResponse.BodyHandlers.ofString()
			);

			if (response.statusCode() < 200
					|| response.statusCode() >= 300) {
				throw new IllegalStateException(
						"Erro ao consultar a Wiki. HTTP "
								+ response.statusCode()
				);
			}

			String revision = response.headers()
					.firstValue("ETag")
					.orElseThrow(() -> new IllegalStateException(
							"A resposta da Wiki não contém o cabeçalho ETag."
					));

			JsonNode json = objectMapper.readTree(response.body());
			JsonNode content = json.get("content");

			if (content == null || content.isNull()) {
				throw new IllegalStateException(
						"A resposta da Wiki não contém o campo 'content'."
				);
			}

			return new WikiPageContent(
					content.asText(),
					revision
			);

		} catch (Exception e) {
			throw new IllegalStateException(
					"Não foi possível consultar a página da Wiki.", e
			);
		}
	}
}

