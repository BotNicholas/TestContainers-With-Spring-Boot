package component;

import org.aspectj.lang.annotation.Before;
import org.botnicholas.projects.demotestcontainers.DemoTestContainersApplication;
import org.botnicholas.projects.demotestcontainers.repository.UsersRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = DemoTestContainersApplication.class)
@ActiveProfiles("tests")
@Testcontainers
public class UsersComponentTest {
//    // Variant 1 - no profile and properties file needed
//    @Container
//    static PostgreSQLContainer<?> db = new PostgreSQLContainer<>("postgres:15")
//            .withDatabaseName("test-containers")
//            .withUsername("root")
//            .withPassword("password");
//
//    @DynamicPropertySource
//    static void injectDbProps(DynamicPropertyRegistry registry) {
//        registry.add("spring.datasource.url", db::getJdbcUrl);
//        registry.add("spring.datasource.username", db::getUsername);
//        registry.add("spring.datasource.password", db::getPassword);
//    }

    // Variant 2 - with configs from TEST application properties. Here you need ActiveProfiles, because it still will use application's application properties

    @Autowired
    UsersRepository usersRepository;

    @Test
    void testUsersRepository() {
        System.out.println(usersRepository.findAll().size());
    }

//    @Autowired
//    private DataSource dataSource;
//
//    @Test
//    void testDataSourceIsLive() throws SQLException {
//        try (Connection conn = dataSource.getConnection()) {
//            assertTrue(conn.isValid(1));
//        }
//    }
}
