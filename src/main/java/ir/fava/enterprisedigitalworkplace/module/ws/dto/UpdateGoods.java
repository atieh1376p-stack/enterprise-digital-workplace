package ir.fava.enterprisedigitalworkplace.module.ws.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class UpdateGoods {

    @JsonProperty("last_modified_date")
    private String lastModifiedDate;

    private List<GoodsData> goods;

    @Data
    @Accessors(chain = true)
    public static class GoodsData {

        @JsonProperty("CUD_mode")
        private String mode;

        @JsonProperty("CUD_at")
        private String date;

        @JsonProperty("GUID")
        private String guid;

        private String goodsCode;

        private GoodsType goodsType;

        private String title;

        private List<Metric> metrics;
    }

    @Data
    @Accessors(chain = true)
    public static class GoodsType {
        @JsonProperty("goodsType_ID")
        private String id;

        @JsonProperty("goodsType_Title")
        private String title;
    }

    @Data
    @Accessors(chain = true)
    public static class Metric {
        @JsonProperty("metricID")
        private String id;

        @JsonProperty("metricName")
        private String name;

        private Boolean isBase;

        private Integer metricCoefficientOfBase;

    }
}
