package testSpringboottest.testing.Transaction_temp;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionTempRepository extends JpaRepository<TransactionTemp, Long> {
    void deleteBySessionId(String sessionId);}
