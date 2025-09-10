package org.medicalcentre.Models;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class WorkerFireHireTest {

    Worker worker;

    @BeforeEach
    void setup() {
        worker = new Worker("Ferdynand","Kiepski","Ćwiartki 3/4",
                "500500500",99999,"100100010001000",LocalDate.of(1999,01,01),null,true);
    }

    @Test
    void fireWorkerSetsFired() {
        LocalDate fireDate = LocalDate.of(2025, 6, 1);

        worker.fire(fireDate);

        assertTrue(worker.isFired());
        assertEquals(fireDate, worker.getFiringDate());
    }

    @Test
    void fireWorkerBeforeHire() {
        assertThrows(IllegalArgumentException.class, () -> {
            worker.fire(LocalDate.of(1990,01,01));
        });
    }


}