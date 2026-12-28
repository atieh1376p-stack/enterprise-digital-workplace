package ir.fava.enterprisedigitalworkplace.module.file.converter;

import ir.fava.enterprisedigitalworkplace.module.file.dto.Attachment;
import ir.fava.enterprisedigitalworkplace.util.JSONUtil;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.List;

@Converter(autoApply = true)
public class AttachmentListConverter implements AttributeConverter<List<Attachment>, String> {

    @Override
    public String convertToDatabaseColumn(List<Attachment> attribute) {
        return attribute == null || attribute.isEmpty() ? null : JSONUtil.getJsonString(attribute);
    }

    @Override
    public List<Attachment> convertToEntityAttribute(String dbData) {
        try {
            return dbData == null ? null : (List<Attachment>) JSONUtil.getListFromJsonString(dbData, Attachment.class);
        } catch (Exception e) {
            return null;
        }
    }
}
