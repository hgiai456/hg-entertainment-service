package com.giaidev.hg_entertainment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.giaidev.hg_entertainment_service.entity.InvalidatedToken;

@Repository
public interface InvalidatedTokenRepository
        extends JpaRepository<
                InvalidatedToken, String> { // Class Repository này giúp tương tác với dữ liệu <Table Name, Type Value>
}
