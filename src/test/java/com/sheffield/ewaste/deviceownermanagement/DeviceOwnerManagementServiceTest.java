package com.sheffield.ewaste.deviceownermanagement;

import com.sheffield.ewaste.deviceowner.DeviceOwnerEntity;
import com.sheffield.ewaste.deviceowner.DeviceOwnerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceOwnerManagementServiceTest {

    @Mock private DeviceOwnerRepository repository;
    @InjectMocks private DeviceOwnerManagementService service;

    private DeviceOwnerEntity e1, e2;

    @BeforeEach
    void setUp() {
        e1 = DeviceOwnerEntity.builder()
                .deviceOwnerId(1)
                .firstName("Alice")
                .lastName("Smith")
                .username("user1")
                .email("alice@example.com")
                .password("password1")
                .state(true)
                .createdUserAt(LocalDateTime.now())
                .devices(Collections.emptyList())
                .build();

        e2 = DeviceOwnerEntity.builder()
                .deviceOwnerId(2)
                .firstName("Bob")
                .lastName("Jones")
                .username("user2")
                .email("bob@example.com")
                .password("password2")
                .state(false)
                .createdUserAt(LocalDateTime.now())
                .devices(Collections.emptyList())
                .build();
    }

    @Test @DisplayName("getAllDeviceOwners returns all")
    void getAllDeviceOwners() {
        when(repository.findAll()).thenReturn(List.of(e1, e2));
        assertThat(service.getAllDeviceOwners()).containsExactly(e1, e2);
    }

    @Nested @DisplayName("getDeviceOwnerById")
    class GetById {
        @Test @DisplayName("found")
        void found() {
            when(repository.findById(1)).thenReturn(Optional.of(e1));
            assertThat(service.getDeviceOwnerById(1)).contains(e1);
        }
        @Test @DisplayName("not found")
        void notFound() {
            when(repository.findById(99)).thenReturn(Optional.empty());
            assertThat(service.getDeviceOwnerById(99)).isEmpty();
        }
    }

    @Nested @DisplayName("deleteDeviceOwner")
    class DeleteOne {
        @Test @DisplayName("exists -> true")
        void exists() {
            when(repository.existsById(1)).thenReturn(true);
            assertThat(service.deleteDeviceOwner(1)).isTrue();
            verify(repository).deleteById(1);
        }
        @Test @DisplayName("not exists -> false")
        void notExists() {
            when(repository.existsById(1)).thenReturn(false);
            assertThat(service.deleteDeviceOwner(1)).isFalse();
            verify(repository, never()).deleteById(anyInt());
        }
    }

    @Nested @DisplayName("banDeviceOwner / unbanDeviceOwner")
    class BanUnbanOne {
        @Test @DisplayName("ban success")
        void banSuccess() {
            when(repository.findById(1)).thenReturn(Optional.of(e1));
            assertThat(service.banDeviceOwner(1)).isTrue();
            assertThat(e1.getState()).isFalse();
            verify(repository).save(e1);
        }
        @Test @DisplayName("ban missing -> false")
        void banMissing() {
            when(repository.findById(3)).thenReturn(Optional.empty());
            assertThat(service.banDeviceOwner(3)).isFalse();
        }
        @Test @DisplayName("unban success")
        void unbanSuccess() {
            when(repository.findById(2)).thenReturn(Optional.of(e2));
            assertThat(service.unbanDeviceOwner(2)).isTrue();
            assertThat(e2.getState()).isTrue();
            verify(repository).save(e2);
        }
        @Test @DisplayName("unban missing -> false")
        void unbanMissing() {
            when(repository.findById(99)).thenReturn(Optional.empty());
            assertThat(service.unbanDeviceOwner(99)).isFalse();
        }
    }

    @Nested @DisplayName("batch operations")
    class BatchOps {
        @Test @DisplayName("deleteDeviceOwners")
        void deleteBatch() {
            when(repository.findAllById(List.of(1,2,3))).thenReturn(List.of(e1, e2));
            var ids = service.deleteDeviceOwners(List.of(1,2,3));
            assertThat(ids).containsExactly(1,2);
            verify(repository).deleteAll(List.of(e1, e2));
        }
        @Test @DisplayName("banDeviceOwners")
        void banBatch() {
            when(repository.findAllById(List.of(1,2))).thenReturn(List.of(e1, e2));
            var ids = service.banDeviceOwners(List.of(1,2));
            assertThat(ids).containsExactly(1,2);
            assertThat(e1.getState()).isFalse();
            assertThat(e2.getState()).isFalse();
            verify(repository).saveAll(List.of(e1, e2));
        }
        @Test @DisplayName("unbanDeviceOwners")
        void unbanBatch() {
            when(repository.findAllById(List.of(1,2))).thenReturn(List.of(e1, e2));
            var ids = service.unbanDeviceOwners(List.of(1,2));
            assertThat(ids).containsExactly(1,2);
            assertThat(e1.getState()).isTrue();
            assertThat(e2.getState()).isTrue();
            verify(repository).saveAll(List.of(e1, e2));
        }
    }

    @Nested @DisplayName("searchDeviceOwners")
    class Search {
        @Test @DisplayName("by id")
        void byId() {
            when(repository.findByDeviceOwnerId(1)).thenReturn(Optional.of(e1));
            assertThat(service.searchDeviceOwners(1,null,null,null,null)).containsExactly(e1);
        }
        @Test @DisplayName("by username")
        void byUsername() {
            when(repository.findByUsernameContainingIgnoreCase("user"))
                    .thenReturn(List.of(e1));
            assertThat(service.searchDeviceOwners(null,"user",null,null,null)).containsExactly(e1);
        }
        @Test @DisplayName("by firstName")
        void byFirstName() {
            when(repository.findByFirstNameContainingIgnoreCase("Alice"))
                    .thenReturn(List.of(e1));
            assertThat(service.searchDeviceOwners(null,null,"Alice",null,null)).containsExactly(e1);
        }
        @Test @DisplayName("by lastName")
        void byLastName() {
            when(repository.findByLastNameContainingIgnoreCase("Smith"))
                    .thenReturn(List.of(e1));
            assertThat(service.searchDeviceOwners(null,null,null,"Smith",null)).containsExactly(e1);
        }
        @Test @DisplayName("by state")
        void byState() {
            when(repository.findByState(false)).thenReturn(List.of(e2));
            assertThat(service.searchDeviceOwners(null,null,null,null,false)).containsExactly(e2);
        }
        @Test @DisplayName("all null -> findAll")
        void allNull() {
            when(repository.findAll()).thenReturn(List.of(e1, e2));
            assertThat(service.searchDeviceOwners(null,null,null,null,null)).containsExactly(e1, e2);
        }
    }
}
