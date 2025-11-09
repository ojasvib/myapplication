package com.ojasvi.myapplication.data.model

data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val genre: String,
    val duration: String,
    val year: String,
    val rating: String,
    val thumbnailUrl: String,
    val videoUrl: String,
    val tileStyle: TileStyle = TileStyle.STANDARD
)

enum class TileStyle {
    STANDARD,
    WIDE,
    FEATURED
}
