package ir.fava.enterprisedigitalworkplace.config;

//import com.vladmihalcea.hibernate.type.array.StringArrayType;
//import com.vladmihalcea.hibernate.type.json.JsonNodeBinaryType;
import org.hibernate.dialect.PostgreSQLDialect;

public class DbmsPostgreDialect extends PostgreSQLDialect {

    public DbmsPostgreDialect() {
        super();
//        this.registerHibernateType(Types.OTHER, JsonNodeBinaryType.class.getName());
//        this.registerHibernateType(Types.ARRAY, StringArrayType.class.getName());
//        this.registerHibernateType(Types.TIMESTAMP, LocalDateTime.class.getName());
    }
}
