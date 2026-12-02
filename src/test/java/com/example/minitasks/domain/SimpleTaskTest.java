package com.example.minitasks.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class SimpleTaskTest {

    @Test
    void newTaskShouldNotBeDone() {
        var task = new SimpleTask("Comprar leche");
        assertThat(task.getId()).isNotBlank();
        assertThat(task.getTitle()).isEqualTo("Comprar leche");
        assertThat(task.isDone()).isFalse();
    }
}
