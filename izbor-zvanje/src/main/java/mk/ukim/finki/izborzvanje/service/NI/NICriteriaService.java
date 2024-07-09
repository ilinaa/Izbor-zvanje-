package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.Subject;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.model.exceptions.SubjectNotFoundException;

import java.util.List;

public interface NICriteriaService {
    List<NICriteria> ListAllCriteria();

    NICriteria findById(Long id);

    NICriteria create(Criteria criteria, User user, String name, int points);
    List<NICriteria> findByCriteriaIdAndUser (Long id, User user);

    NICriteria findByCriteriaAndUser(Long id, User user);

}
