package com.example.redis

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("api/boards")
class BoardController(
    private val boardService: BoardService,
) {

    @GetMapping
    fun getBoards(page:Int = 1, size:Int = 10): List<Board> = boardService.getBoards(page, size)
}
