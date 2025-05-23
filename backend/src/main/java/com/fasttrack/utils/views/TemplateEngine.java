package com.fasttrack.utils.views;

import org.apache.commons.io.IOUtils;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class TemplateEngine {
    private static final String EMAIL_TEMPLATES_PREFIX = "emailTemplates";
    private static TemplateEngine instance = new TemplateEngine();
    private static VelocityEngine engine;
    private TemplateEngine() {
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

    public static TemplateEngine getEngine() {
        return instance;
    }

    public String renderFile(String fileName,Map<String,Object> parameters) throws IOException {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        InputStream is = classloader.getResourceAsStream(fileName);
        return render(IOUtils.toString(is, StandardCharsets.UTF_8),parameters);
    }

    public String render(String templateContent, Map<String, Object> parameters) {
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
}
