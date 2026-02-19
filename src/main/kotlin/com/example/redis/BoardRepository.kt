package com.example.redis

import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.jpa.repository.JpaRepository

interface BoardRepository: JpaRepository<Board, Long> {
    fun findAllByOrderByIdDesc(pageable: PageRequest): Page<Board>
}
