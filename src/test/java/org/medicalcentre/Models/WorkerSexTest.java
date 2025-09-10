package org.medicalcentre.Models;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WorkerSexTest {



    LocalDate start = LocalDate.of(2025, 6, 1);
    LocalDate end = LocalDate.of(2025, 6, 15);

    @Test
    void maleCanSetMilitaryLeaveProperly() {
        Worker male = new Worker("John", "Doe", "ul. A", "123", 4000,
                "1111222233334444", LocalDate.now(), null, true);
        male.setMilitaryTrainingLeaveStart(start);
        male.setMilitaryTrainingLeaveEnd(end);

        assertEquals(start, male.getMilitaryTrainingLeaveStart());
        assertEquals(end, male.getMilitaryTrainingLeaveEnd());
    }

    @Test
    void femaleCannotSetMilitaryLeave() {
        Worker female = new Worker("Anna", "Nowak", "ul. B", "321", 3500,
                "9999888877776666", LocalDate.now(), null, false);

        assertThrows(IllegalArgumentException.class, () -> female.setMilitaryTrainingLeaveStart(start));
        assertThrows(IllegalArgumentException.class, () -> female.setMilitaryTrainingLeaveEnd(end));
    }

    @Test
    void maleMilitaryLeaveStartAfterEnd() {
        Worker male = new Worker("Tom", "Smith", "ul. C", "789", 4200,
                "5555666677778888", LocalDate.now(), null, true);
        male.setMilitaryTrainingLeaveEnd(start);

        assertThrows(IllegalArgumentException.class, () -> male.setMilitaryTrainingLeaveStart(end));
    }

    @Test
    void maleMilitaryLeaveEndBeforeStart() {
        Worker male = new Worker("Mark", "Brown", "ul. D", "456", 4100,
                "4444333322221111", LocalDate.now(), null, true);
        male.setMilitaryTrainingLeaveStart(end);

        assertThrows(IllegalArgumentException.class, () -> male.setMilitaryTrainingLeaveEnd(start));
    }

    @Test
    void femaleCanSetMaternityLeaveProperly() {
        Worker female = new Worker("Kasia", "Zielinska", "ul. E", "654", 3900,
                "1234567890123456", LocalDate.now(), null, false);
        female.setMaternityLeaveStart(start);
        female.setMaternityLeaveEnd(end);

        assertEquals(start, female.getMaternityLeaveStart());
        assertEquals(end, female.getMaternityLeaveEnd());
    }

    @Test
    void maleCannotSetMaternityLeave() {
        Worker male = new Worker("Piotr", "Wójcik", "ul. F", "987", 3600,
                "6543210987654321", LocalDate.now(), null, true);

        assertThrows(IllegalArgumentException.class, () -> male.setMaternityLeaveStart(start));
        assertThrows(IllegalArgumentException.class, () -> male.setMaternityLeaveEnd(end));
    }

    @Test
    void maternityLeaveStartAfterEnd() {
        Worker female = new Worker("Ewa", "Nowicka", "ul. G", "111", 3900,
                "1212121212121212", LocalDate.now(), null, false);

        assertThrows(IllegalArgumentException.class, () -> female.setMaternityLeaveEnd(end));
    }

    @Test
    void maternityLeaveEndBeforeStart() {
        Worker female = new Worker("Magda", "Lewandowska", "ul. H", "222", 3900,
                "3434343434343434", LocalDate.now(), null, false);
        female.setMaternityLeaveStart(start);

        LocalDate invalidEnd = start.minusDays(1);
        assertThrows(IllegalArgumentException.class, () -> female.setMaternityLeaveEnd(invalidEnd));
    }
}
