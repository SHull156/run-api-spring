package com.example.run_api_spring.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id

@Entity
class Run(
    @Column(name = "run_day")
    var day: String,
    var km: Int,
    @Id @GeneratedValue
    var id: Long? = null
)