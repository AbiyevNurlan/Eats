package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.Statistic;

public interface StatisticService {

    Statistic get();           // singleton kimi 1 qeyd qaytarır (yoxdursa yaradır)

    Statistic update(Statistic statistic);
}
