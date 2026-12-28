//package ir.fava.enterprisedigitalworkplace.config;
//
//import org.hibernate.dialect.SQLServer2012Dialect;
//import org.hibernate.type.StandardBasicTypes;
//
//import java.sql.Types;
//
//public class SQLServerDialect extends SQLServer2012Dialect {
//
//    public SQLServerDialect() {
//        super();
//
//        registerColumnType(Types.CHAR, "nchar(1)");
//        registerColumnType(Types.LONGVARCHAR, "nvarchar(max)");
//        registerColumnType(Types.VARCHAR, 4000, "nvarchar($l)");
//        registerColumnType(Types.VARCHAR, "nvarchar(max)");
//        registerColumnType(Types.CLOB, "nvarchar(max)");
//
//        registerColumnType(Types.NCHAR, "nchar(1)");
//        registerColumnType(Types.LONGNVARCHAR, "nvarchar(max)");
//        registerColumnType(Types.NVARCHAR, 4000, "nvarchar($l)");
//        registerColumnType(Types.NVARCHAR, "nvarchar(max)");
//        registerColumnType(Types.BLOB, "varbinary(max)");
//
//        registerHibernateType(Types.NCHAR, StandardBasicTypes.CHARACTER.getName());
//        registerHibernateType(Types.NCHAR, 1, StandardBasicTypes.CHARACTER.getName());
//        registerHibernateType(Types.NCHAR, 255, StandardBasicTypes.STRING.getName());
//        registerHibernateType(Types.NVARCHAR, StandardBasicTypes.STRING.getName());
//        registerHibernateType(Types.LONGNVARCHAR, StandardBasicTypes.TEXT.getName());
//        registerHibernateType(Types.NCLOB, StandardBasicTypes.CLOB.getName());
//        registerHibernateType(Types.BLOB, StandardBasicTypes.BLOB.getName());
//    }
//}
