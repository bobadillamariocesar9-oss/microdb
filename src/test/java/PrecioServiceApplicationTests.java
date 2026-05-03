import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers public class PrecioServiceApplicationTests {



// ... dentro de tu clase de test ...

    @Container
    static PostgreSQLContainer<?> postgis = new PostgreSQLContainer<>(
            DockerImageName.parse("postgis/postgis:16-3.4")
                    .asCompatibleSubstituteFor("postgres") // Esta es la línea mágica
    )
            .withDatabaseName("micro_db_test")
            .withUsername("test")
            .withPassword("test");


    @Test
   public void contextLoads() {
        // Verifica que las tablas se creen y PostGIS esté activo
    }
}
