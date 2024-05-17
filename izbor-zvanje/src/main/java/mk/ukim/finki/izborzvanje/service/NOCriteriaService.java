package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;

import java.util.List;

public interface NOCriteriaService{

    List<NOCriteria> listAllNoCriteria();
    NOCriteria findById(Long id);

    NOCriteria create(Criteria criteria, User user);
    NOCriteria findByCriteriaIdAndUser (Long id, User user);
}
