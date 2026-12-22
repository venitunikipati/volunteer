package org.sfa.volunteer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
    "spring.datasource.driver-class-name=org.h2.Driver",
    "spring.datasource.username=sa",
    "spring.datasource.password=test",
    "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.jpa.open-in-view=false",

    // S3 test configuration
    "saayam.s3.buckets.euPrivate=test-private-bucket",
    "saayam.s3.buckets.usPrivate=test-us-private-bucket",

    // CORS dot format mappings
    "cors.allowed.origin=https://test-saayam.netlify.app",
    "cors.allowed.methods=GET,POST,PUT,DELETE,OPTIONS",
    "cors.allowed.headers=Authorization,Content-Type",
    "cors.allowed.credentials=true",
    "cors.allow-credentials=true",

    // CORS dash format mappings
    "cors.allowed-origin=https://test-saayam.netlify.app",
    "cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS",
    "cors.allowed-headers=Authorization,Content-Type",
    "cors.allowed-credentials=true",
    "cors.allow-credentials=true"
})
class VolunteerApplicationTests {

    @Test
    void contextLoads() {
    }
}
