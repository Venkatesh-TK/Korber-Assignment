package com.demo.inventory.service;

import com.demo.inventory.entity.InventoryBatch;
import com.demo.inventory.exception.ResourceNotFoundException;
import com.demo.inventory.reposotory.InventoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock
    private InventoryRepository repository;

    @InjectMocks
    private InventoryService service;

    @Test
    void shouldReturnSortedBatches() {
        List<InventoryBatch> list = List.of(
                new InventoryBatch(1L,1001L,"Laptop",5, LocalDate.now().plusDays(2)),
                new InventoryBatch(2L,1001L,"Laptop",5, LocalDate.now().plusDays(1))
        );

        when(repository.findByProductIdOrderByExpiryDateAsc(1001L))
                .thenReturn(list);

        List<InventoryBatch> result = service.getInventoryBatch(1001L);

        assertEquals(2,result.size());
        verify(repository).findByProductIdOrderByExpiryDateAsc(1001L);
    }

    @Test
    void shouldThrowIfNoStock() {
        when(repository.findByProductIdOrderByExpiryDateAsc(1001L))
                .thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class,
                () -> service.reserve(1001L,5));
    }
}
