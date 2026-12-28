package ir.fava.enterprisedigitalworkplace.module.file.converter;

import ir.fava.enterprisedigitalworkplace.module.file.dto.AttachmentFile;
import ir.fava.enterprisedigitalworkplace.util.JSONUtil;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.List;

@Converter(autoApply = true)
public class AttachmentFileListConverter implements AttributeConverter<List<AttachmentFile>, String> {

    @Override
    public String convertToDatabaseColumn(List<AttachmentFile> attribute) {
        return attribute == null || attribute.isEmpty() ? null : JSONUtil.getJsonString(attribute);
    }

    @Override
    public List<AttachmentFile> convertToEntityAttribute(String dbData) {
        try {
            return dbData == null ? null : (List<AttachmentFile>) JSONUtil.getListFromJsonString(dbData, AttachmentFile.class);
        } catch (Exception e) {
            return null;
        }
    }
}
