package com.suraj.ecom;

import java.util.List;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

import com.suraj.ecom.server.ECommerceToolService;

@SpringBootApplication
public class EcommerceMcpServerApplication {
	
	
	public static void main(String[] args) {
		SpringApplication.run(EcommerceMcpServerApplication.class, args);
	}
	
	@Value("${ecommerce.api.base.url}") 
	String baseUrl;
	
	@Bean
	RestClient restClient() {
		return RestClient.builder().baseUrl(baseUrl).defaultHeader("Accept", "application/json").build();
	}

	// This bean exposes our tool service to the MCP server
	@Bean
	List<ToolCallback> tools(ECommerceToolService toolService) {
		return List.of(ToolCallbacks.from(toolService));
	}
}
