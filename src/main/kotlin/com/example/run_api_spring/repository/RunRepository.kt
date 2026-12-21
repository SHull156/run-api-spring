package com.example.run_api_spring.repository

import com.example.run_api_spring.model.Run
import org.springframework.data.jpa.repository.JpaRepository

interface RunRepository : JpaRepository<Run, Long>