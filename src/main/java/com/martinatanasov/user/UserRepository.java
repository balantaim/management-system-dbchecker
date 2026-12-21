package com.martinatanasov.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;
    private static final String query = """
            SELECT id, user_id, email, full_name, enabled, version, created_date, modified_date
             FROM users ORDER BY id LIMIT ?""";

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get up to `limit` users from the database via JDBC driver
    List<UserDto> findAllUsers(int limit) {
        return jdbcTemplate.query(
                query,
                (rs, rowNum) -> new UserDto(
                        rs.getLong("id"),
                        rs.getString("user_id"),
                        rs.getString("email"),
                        rs.getString("full_name"),
                        rs.getBoolean("enabled"),
                        rs.getLong("version"),
                        rs.getTimestamp("created_date").toInstant(),
                        rs.getTimestamp("modified_date").toInstant()
                ),
                limit
        );
    }

}
