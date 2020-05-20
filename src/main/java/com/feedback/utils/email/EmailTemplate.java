package com.feedback.utils.email;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.feedback.utils.CommonService;

/**
 * @author Bhanu Dec 08, 2018
 */
@Component
public class EmailTemplate {
	private static final EmailTemplate emailTemplate = new EmailTemplate();
	private static String template;

	private EmailTemplate() {
	}

	public static EmailTemplate getIncetance(String path) throws IOException, Exception {

		template = null;
		template = CommonService.fileContentByCLassLoader(path);
		return emailTemplate;
	}

	public String getTemplate(Map<String, String> replacements) {
		String cTemplate = template;
		// Replace the String
		for (Map.Entry<String, String> entry : replacements.entrySet()) {
			cTemplate = cTemplate.replace("{{" + entry.getKey() + "}}", entry.getValue());
		}
		return cTemplate;
	}
}