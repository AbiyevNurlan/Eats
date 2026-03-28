package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.Statistic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatisticRepository extends JpaRepository<Statistic, Long> { }