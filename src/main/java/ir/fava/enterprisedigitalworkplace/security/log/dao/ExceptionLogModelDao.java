package ir.fava.enterprisedigitalworkplace.security.log.dao;

import ir.fava.enterprisedigitalworkplace.security.log.model.ExceptionLogModel;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExceptionLogModelDao extends CrudRepository<ExceptionLogModel, Integer> {

    @Query(nativeQuery = true, value = "select top (?1) percent * from ExceptionLogModel order by Id desc")
    List<ExceptionLogModel> getTopForAdmin(Integer percent);
}
