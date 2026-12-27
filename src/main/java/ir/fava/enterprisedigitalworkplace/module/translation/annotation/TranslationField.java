package ir.fava.enterprisedigitalworkplace.module.translation.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface TranslationField {

    Class<?> baseTranslation() default TranslationField.class;

    String idFieldName() default "";

    String messageKey() default "";

    String sourceFieldName() default "";
}
