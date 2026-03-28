package az.edu.itbrains.eats.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "statistics")
public class Statistic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer happyConsumers = 0;

    @Column(nullable = false)
    private Integer menuItems = 0;

    @Column(nullable = false)
    private Integer staffCount = 0;

    @Column(nullable = false)
    private Integer reservationsCount = 0;

}
