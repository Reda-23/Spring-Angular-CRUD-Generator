package org.generator.utils;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.ClassPathTemplateLoader;
import com.github.jknack.handlebars.io.TemplateLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Component
public class HandleBarsProcessorUtil {

        private final Handlebars handlebars;

    /**
     * this constructor locates to Handlebars the package in which he will load the files
     * and the file extension he will be looking for, and register the capitalize Helper
     */

    public HandleBarsProcessorUtil(){
        TemplateLoader loader = new ClassPathTemplateLoader("/templates/", ".hbs");
        this.handlebars = new Handlebars(loader);
        capitalizationHelper();
    }

    /**
     *
     * @param templateName
     * @param context
     * @return
     * @throws IOException
     *
     * this method takes data and merge it with the template blueprint
     * to return the final source code file
     */
    public String processTemplate(String templateName , Object context) throws IOException {
        Template template = handlebars.compile(templateName);
        return template.apply(context);
    }




    private void capitalizationHelper(){
        this.handlebars.registerHelper("capitalize",(value , options)->{
            if (value == null){
                return "";
            }
                String name = value.toString();
                if (!name.isEmpty()){
                    return name.substring(0,1).toUpperCase() + name.substring(1);
                }
                return name;
        });
    }
}
