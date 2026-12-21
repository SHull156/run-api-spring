package com.example.run_api_spring.service

import com.example.run_api_spring.model.Run
import com.example.run_api_spring.repository.RunRepository
import org.springframework.stereotype.Service

@Service
class RunService (private val runRepository: RunRepository) {
    fun getAll(): List<Run>{
        return runRepository.findAll()
    }
    fun getLongRuns(): List<Run>{
        return runRepository.findAll().filter{it.km >= 10}
    }
    fun totalKm(): Int{
        return runRepository.findAll().sumOf{it.km}
    }
    fun save(newRun: Run): Run{
        return runRepository.save(newRun)
    }

}