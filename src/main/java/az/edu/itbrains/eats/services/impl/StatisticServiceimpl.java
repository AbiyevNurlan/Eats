package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.Statistic;
import az.edu.itbrains.eats.repositories.StatisticRepository;
import az.edu.itbrains.eats.services.StatisticService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticServiceimpl implements StatisticService {
    private final StatisticRepository repo;

    public StatisticServiceimpl(StatisticRepository repo) {
        this.repo = repo;
    }

    @Override
    public Statistic get() {
        List<Statistic> all = repo.findAll();
        if (all.isEmpty()) {
            return repo.save(new Statistic());
        }
        return all.get(0);
    }

    @Override
    public Statistic update(Statistic s) {
        Statistic e = get();
        e.setHappyConsumers(s.getHappyConsumers());
        e.setMenuItems(s.getMenuItems());
        e.setStaffCount(s.getStaffCount());
        e.setReservationsCount(s.getReservationsCount());
        return repo.save(e);
    }

}
