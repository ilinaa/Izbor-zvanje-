package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.User;

import java.util.List;

public interface SPCriteriaService {

    List<SPCriteria> listAllSPCriteria();
    SPCriteria findById(Long id);

    SPCriteria create(Criteria criteria, User user, String name, int points);
    SPCriteria findByCriteriaIdAndUser (Long id, User user);
}
