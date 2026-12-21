
package com.example.hms.entity;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.metamodel.EntityType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EntityMappingTest {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void shouldRegisterAllSixEntities() {

        Set<Class<?>> entityClasses =
                entityManagerFactory.getMetamodel()
                        .getEntities()
                        .stream()
                        .map(EntityType::getJavaType)
                        .collect(Collectors.toSet());

        assertTrue(entityClasses.contains(Role.class));
        assertTrue(entityClasses.contains(User.class));
        assertTrue(entityClasses.contains(Department.class));
        assertTrue(entityClasses.contains(Patient.class));
        assertTrue(entityClasses.contains(Appointment.class));
        assertTrue(entityClasses.contains(AuditLog.class));
    }

    @Test
    void shouldMapAppointmentRelationships() {

        EntityType<Appointment> appointment =
                entityManagerFactory.getMetamodel()
                        .entity(Appointment.class);

        assertNotNull(appointment.getAttribute("patient"));
        assertNotNull(appointment.getAttribute("doctor"));
        assertNotNull(appointment.getAttribute("department"));
    }

    @Test
    void shouldMapUserRoles() {

        EntityType<User> user =
                entityManagerFactory.getMetamodel()
                        .entity(User.class);

        assertNotNull(user.getAttribute("roles"));
        assertTrue(user.getAttribute("roles").isCollection());
    }
}
