package ir.fava.enterprisedigitalworkplace.security.jwt.service.impl;

import com.github.cage.Cage;
import com.github.cage.YCage;
import ir.fava.enterprisedigitalworkplace.security.jwt.model.CaptchaResponse;
import ir.fava.enterprisedigitalworkplace.util.DateUtil;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class CaptchaService {

    private Map<String, CaptchaResponse> captchaMap = new HashMap<>();

    public CaptchaResponse newCaptcha() {
        Cage cage = new YCage();
        String text = RandomStringUtils.random(6, 49, 57, false, true);
        CaptchaResponse response = new CaptchaResponse().setCreatedDate(new Date()).setGuid(UUID.randomUUID().toString()).setText(text).setImg(new String(Base64.getEncoder().encode(cage.draw(text))));
        captchaMap.put(response.getGuid(), response);
        return response;
    }

    public CaptchaResponse getCaptcha(String guid) {
        return captchaMap.get(guid);
    }

    @Scheduled(fixedRate = 2, timeUnit = TimeUnit.MINUTES)
    public void clearCaptchaMap() {
        List<String> toRemove = captchaMap.values().stream().filter(re -> DateUtil.getMinuteDiff(re.getCreatedDate(), new Date()) > 2).map(CaptchaResponse::getGuid).collect(Collectors.toList());
        toRemove.forEach(s -> captchaMap.remove(s));
    }

}
