package com.server.mcp;


import com.server.mcp.dto.WikiPageContent;
import com.server.mcp.mcp.WikiClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

//@SpringBootTest
class WikiClientTest {

	//@Autowired
	private WikiClient wikiClient;

	//@Test
	void deveBuscarConteudoDaWiki(String organizationUrl,
	                              String projectId,
	                              String wikiId,
	                              String pageId) {
		WikiPageContent conteudo = wikiClient.buscarConteudoPagina(organizationUrl,
				projectId,
				wikiId,
				pageId);

		assertNotNull(conteudo);
		assertFalse(conteudo.content().isBlank());

		System.out.println("Conteúdo recuperado com sucesso!");
		System.out.println(
				conteudo.content().substring(0, Math.min(conteudo.content().length(), 300))
		);
	}
}

