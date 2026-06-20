package progetto.finale.final_project.repos;

import java.util.List;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import progetto.finale.final_project.entities.Brand;

public interface brandRepo extends JpaRepository<Brand,Long>{
    
    @Query(value = "select name from brands", nativeQuery = true)
    List<String> findOnlyName();


    //errore con mysql
    // @Query(value="select name from brands limit :test" , nativeQuery = true)
    // List<String> findTop7(@Param("test") int num);
    @Query( value = "select name from brands limit 7" , nativeQuery = true)
    List<String> findTop7();
}
