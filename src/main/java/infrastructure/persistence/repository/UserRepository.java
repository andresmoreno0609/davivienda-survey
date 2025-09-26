package infrastructure.persistence.repository;

import infrastructure.persistence.entity.UserEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheRepositoryBase<UserEntity, Long> {
    public Optional<UserEntity> findByEmail(String email) { return find("email", email).firstResultOptional(); }
    public Optional<UserEntity> findByDocument(String doc) { return find("document", doc).firstResultOptional(); }
}
