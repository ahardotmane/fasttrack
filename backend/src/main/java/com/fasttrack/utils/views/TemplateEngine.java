package com.fasttrack.utils.views;

import com.fasttrack.utils.DateUtils;
import jakarta.annotation.PostConstruct;
import org.apache.commons.io.IOUtils;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Component
public class TemplateEngine {
    private static final String EMAIL_TEMPLATES_PREFIX = "emailTemplates";
    private static VelocityEngine engine;

    @Value("${logo.url}")
    private String logo;


    @PostConstruct
    public void setEngine() {
        engine = new VelocityEngine();
        engine.setProperty("resource.loader", "class");
        engine.setProperty("class.resource.loader.class", "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");

        try {
            engine.init();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Could not init the velocity engine %s",e.getMessage()));
        }
    }

    public String getEmailTemplatesPrefix() {
        return EMAIL_TEMPLATES_PREFIX;
    }

    public String renderFile(String fileName,Map<String,Object> parameters) throws IOException {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        InputStream is = classloader.getResourceAsStream("emailTemplates/"+fileName);
        return render(IOUtils.toString(is, StandardCharsets.UTF_8),parameters);
    }

    public String render(String templateContent, Map<String, Object> parameters) {
        appendGlobalParams(parameters);
        VelocityContext context = new VelocityContext(parameters);
        StringWriter writer = new StringWriter();
        try {
            engine.evaluate(context,writer,"Template",templateContent);
            return writer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void appendGlobalParams(Map<String,Object> parameters){
        parameters.put("logo",logo);
        parameters.put("year", DateUtils.getCurrentYear());
    }
}
