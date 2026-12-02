package com.server.mcp.mcp;

import java.util.Map;

import com.server.mcp.dto.WikiPageContent;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class DocumentTools {

	private final DocumentService documentService;

	public DocumentTools(DocumentService documentService) {
		this.documentService = documentService;
	}

	@McpTool(description = "Busca o conteúdo de um documento de teste pelo seu identificador.")
	public WikiPageContent buscarDocumento(String organizationUrl,
	                                       String projectId,
	                                       String wikiId,
	                                       String pageId) {
		return documentService.buscarDocumento(organizationUrl,
				projectId,
				wikiId,
				pageId);
	}
}
