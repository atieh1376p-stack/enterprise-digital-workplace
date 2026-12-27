package ir.fava.enterprisedigitalworkplace.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DBConfig {

//    static {
//        System.loadLibrary("jdpapi64");
//    }

    @Value("${spring.datasource.driverClassName}")
    String driverClassName;
    @Value("${spring.datasource.username}")
    private String dataSourceUsername;
    @Value("${spring.datasource.password}")
    private String dataSourcePassword;
    @Value("${spring.datasource.url}")
    private String dataSourceUrl;

//    @Value("${jcms.jdpapi.enabled}")
//    private Boolean jdpapiEnabled;
//    private boolean decoded = false;

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(getDriverClassName());
        dataSource.setUsername(getDataSourceUsername());
        dataSource.setPassword(getDataSourcePassword());
        dataSource.setUrl(getDataSourceUrl());
        return dataSource;
    }

    private String getDriverClassName() {
//        decode();
        return driverClassName;
    }

    public String getDataSourceUsername() {
//        decode();
        return dataSourceUsername;
    }

    public String getDataSourcePassword() {
//        decode();
        return dataSourcePassword;
    }

    public String getDataSourceUrl() {
//        decode();
        return dataSourceUrl;
    }

//    private void decode() {
//
//            dataSourceUrl =dataSourceUrl;//protector.unprotect(Base64.getDecoder().decode(dataSourceUrl.getBytes()));
//            dataSourceUsername =dataSourceUsername; //protector.unprotect(Base64.getDecoder().decode(dataSourceUsername.getBytes()));
//            dataSourcePassword =dataSourcePassword;// protector.unprotect(Base64.getDecoder().decode(dataSourcePassword.getBytes()));
//
//    }
}