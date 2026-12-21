package com.example.run_api_spring.controller

import com.example.run_api_spring.model.Run
import com.example.run_api_spring.service.RunService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/runs")
class RunController(private val runService: RunService) {
    @GetMapping
    fun getAll(): List<Run>{
        return runService.getAll()
    }
    @GetMapping("/long")
    fun getLongRuns(): List<Run>{
        return runService.getLongRuns()
    }
    @GetMapping("/total")
    fun getTotal(): String{
        return "Total: ${runService.totalKm()} km"
    }

}