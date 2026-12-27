package ir.fava.enterprisedigitalworkplace.module.baseinfo.dto;

import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfo;
import ir.fava.enterprisedigitalworkplace.module.baseinfo.model.BaseInfoDetail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BaseInfoOptionMapper {

    BaseInfoOptionMapper INSTANCE = Mappers.getMapper(BaseInfoOptionMapper.class);

    BaseInfoOption convert(BaseInfo baseInfo);

    BaseInfoOption convert(BaseInfoDetail baseInfoDetail);

}
