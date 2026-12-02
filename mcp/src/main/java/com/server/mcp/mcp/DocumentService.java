package com.server.mcp.mcp;

import com.server.mcp.dto.WikiPageContent;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {

	WikiClient wikiClient;

	public DocumentService(WikiClient wikiClient) {
		this.wikiClient = wikiClient;
	}

	public WikiPageContent buscarDocumento(String organizationUrl,
	                              String projectId,
	                              String wikiId,
	                              String pageId) {
		WikiPageContent conteudo = wikiClient.buscarConteudoPagina(organizationUrl,
				projectId,
				wikiId,
				pageId);

		System.out.println("=== RETORNO MCP ===");
		System.out.println(conteudo);
		System.out.println("Content: " + conteudo.content());
		System.out.println("Revision: " + conteudo.revision());

		return conteudo;
	}
}
