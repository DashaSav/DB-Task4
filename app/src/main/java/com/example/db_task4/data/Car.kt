package com.example.db_task4.data

open class Car protected constructor(
    val brand: String,
    val model: String,
    val color: String
) {
    private constructor(builder: Builder) : this(
        builder.brand.orEmpty(),
        builder.model.orEmpty(),
        builder.color.orEmpty()
    )

    companion object {
        fun builder() = Builder()
    }

    class Builder() {
        var brand: String? = null
            private set
        var model: String? = null
            private set
        var color: String? = null
            private set

        fun brand(brand: String) = apply { this.brand = brand }
        fun model(model: String) = apply { this.model = model }
        fun color(color: String) = apply { this.color = color }

        fun build() = Car(this)
    }

    override fun toString(): String {
        return "$model, $brand, $color"
    }
}
