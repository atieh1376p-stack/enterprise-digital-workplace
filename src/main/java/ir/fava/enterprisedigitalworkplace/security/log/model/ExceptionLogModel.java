package ir.fava.enterprisedigitalworkplace.security.log.model;

import ir.fava.enterprisedigitalworkplace.util.DateUtil;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "ExceptionLogModel")
@Data
@Accessors(chain = true)
public class ExceptionLogModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int id;

    @Column(name = "UserId")
    private Long userId;

    @Column(name = "Level", length = 150)
    private String level;

    @Column(name = "LoggerName", length = 400)
    private String loggerName;

    @Column(name = "Message", length = 2000)
    private String message;

    @Column(name = "Trace", columnDefinition = "text")
    private String trace;

    @Column(name = "ExceptionClass", length = 400)
    private String exceptionClass;

    @Column(name = "Ip", length = 25)
    private String ip;

    @Column(name = "UserAgentString", columnDefinition = "text")
    private String userAgentString;

    @Column(name = "BrowserName", length = 200)
    private String browserName;

    @Column(name = "BrowserType", length = 200)
    private String browserType;

    @Column(name = "BrowserVersion", length = 200)
    private String browserVersion;

    @Column(name = "OperatingSystemName", length = 200)
    private String operatingSystemName;

    @Column(name = "DeviceType", length = 200)
    private String deviceType;

    @Column(name = "RequestURL", columnDefinition = "text")
    private String requestURL;

    @Column(name = "Date")
    @CreatedDate
    private Date date;

    @Transient
    private String persianDate;

    @Transient
    private String time;

    @Transient
    private String userInfo;

    @Transient
    public String getPersianDate() {
        if (getDate() != null)
            persianDate = DateUtil.getPersianDateString("yyyy/MM/dd", getDate());
        return persianDate;
    }

    @Transient
    public String getTime() {
        if (getDate() != null)
            time = DateUtil.getPersianDateString(" HH:mm:SS", getDate());
        return time;
    }
}
