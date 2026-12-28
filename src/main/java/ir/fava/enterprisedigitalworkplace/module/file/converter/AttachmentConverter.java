package ir.fava.enterprisedigitalworkplace.module.file.converter;

import ir.fava.enterprisedigitalworkplace.module.file.dto.Attachment;
import ir.fava.enterprisedigitalworkplace.util.JSONUtil;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class AttachmentConverter implements AttributeConverter<Attachment, String> {

    @Override
    public String convertToDatabaseColumn(Attachment attribute) {
        return JSONUtil.getJsonString(attribute);
    }

    @Override
    public Attachment convertToEntityAttribute(String dbData) {
        try {
            return (Attachment) JSONUtil.getObjectFromJsonString(dbData, Attachment.class);
        } catch (Exception e) {
            return null;
        }
    }
}
