package com.example.dogandgod.model

import androidx.annotation.StringRes
import com.example.dogandgod.R

enum class Requerimientos(
    @StringRes val label: Int
) {
    CAPITAL_LETTER(R.string.mayuscula),
    NUMBER(label = R.string.numero),
    EIGHT_CHARACTERS(label = R.string.requisitos)
}
