package ir.fava.enterprisedigitalworkplace.module.translation;

import ir.fava.enterprisedigitalworkplace.module.translation.annotation.TranslationField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class Translator {

    @Autowired
    Translator translator;

    boolean enabled = true;

    @Autowired
    ReloadableResourceBundleMessageSource messageSource;

    private Map<Class, List<Field>> classTranslationFieldsMap = new LinkedHashMap<>();


    public String translate(Locale locale, String key) {
        if (!enabled) return null;
        if (locale == null) {
            return key;
        }

        return messageSource.getMessage(key, null, locale);
    }

    public void addBaseNames(String baseName) {
        messageSource.addBasenames(baseName);
    }

    public void translateEntityFields(Object entity, Locale locale) {
        if (!enabled) return;

        List<Field> fields;
        if (classTranslationFieldsMap.containsKey(entity.getClass()))
            fields = classTranslationFieldsMap.get(entity.getClass());
        else {
            fields = Arrays.asList(entity.getClass().getDeclaredFields()).stream().filter(field -> field.isAnnotationPresent(TranslationField.class)).collect(Collectors.toList());
            classTranslationFieldsMap.put(entity.getClass(), fields);
        }

        for (Field field : fields) {
            try {
                TranslationField tField = field.getAnnotation(TranslationField.class);
                Field idField = entity.getClass().getDeclaredField(tField.idFieldName());
                idField.setAccessible(true);
                field.setAccessible(true);
                Object idFieldValue = idField.get(entity);
                if (idFieldValue == null) continue;
                if (!tField.messageKey().isEmpty()) {
                    field.set(entity, translate(locale, tField.messageKey() + "." + idFieldValue));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
