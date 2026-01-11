package com.techDuoBackend.TechDuoBackend;

import com.techDuoBackend.TechDuoBackend.Entites.Term;
import com.techDuoBackend.TechDuoBackend.Repositories.TermRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatabaseInit implements CommandLineRunner {

    private final TermRepo termRepo;

    public DatabaseInit(TermRepo termRepo) {
        this.termRepo = termRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (termRepo.count() == 0) {

            List<Term> terms = List.of(
                    // Frontend & JS
                    new Term(null, "Closure", "A function having access to the parent scope, even after the parent function has closed.", "Encapsulating private variables.", "function out() { let x=0; return () => x++; }"),
                    new Term(null, "Hoisting", "JavaScript's default behavior of moving declarations to the top.", "Using a variable before it is declared.", "console.log(x); var x = 5;"),
                    new Term(null, "Virtual DOM", "A lightweight copy of the real DOM used by React to improve performance.", "Updating only changed elements instead of the whole page.", "const element = <h1>Hello</h1>;"),

                    // Backend & Java
                    new Term(null, "Spring Boot", "An open-source Java-based framework used to create microservices.", "Building standalone, production-grade Spring-based Applications.", "@SpringBootApplication public class App {}"),
                    new Term(null, "Inversion of Control", "A process where objects define their dependencies instead of creating them.", "Letting Spring manage the lifecycle of your objects.", "@Autowired private GameService service;"),
                    new Term(null, "JDBC", "Java Database Connectivity; an API which executes queries with the database.", "Connecting a Java app to MySQL or PostgreSQL.", "Connection conn = DriverManager.getConnection(url);"),

                    // Databases & Architecture
                    new Term(null, "Normalization", "The process of organizing data in a database to reduce redundancy.", "Splitting a large table into smaller related tables.", "Moving address data to a separate 'Locations' table."),
                    new Term(null, "Sharding", "A database architecture pattern that partitions data into smaller, faster pieces called shards.", "Scaling a database horizontally across multiple servers.", "Distributing users A-M to Server 1 and N-Z to Server 2."),
                    new Term(null, "REST", "Representational State Transfer; an architectural style for providing standards between computer systems.", "Using standard HTTP methods to manage resources.", "GET /api/users to fetch user list."),

                    // Security & DevOps
                    new Term(null, "OAuth2", "An industry-standard protocol for authorization.", "Allowing a third-party app to access user data without sharing passwords.", "Login with Google or GitHub buttons."),
                    new Term(null, "CI/CD", "Continuous Integration and Continuous Deployment; automating the stages of app development.", "Automatically running tests and deploying code on every git push.", "GitHub Actions or Jenkins pipelines."),
                    new Term(null, "SSL/TLS", "Cryptographic protocols designed to provide communications security over a computer network.", "Securing websites with HTTPS.", "Ensuring credit card data is encrypted during checkout.")
            );

            termRepo.saveAll(terms);
            System.out.println(">> Database successfully seeded with technical terms!");
        } else {
            System.out.println(">> Database already contains data. Skipping seeding.");
        }
    }
}