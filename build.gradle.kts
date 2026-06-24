// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.androidapp) apply false
    alias(libs.plugins.kotlincompose) apply false
    alias(libs.plugins.daggerhilt) apply false
    alias(libs.plugins.kotlinserialization) apply false
    alias(libs.plugins.ksp) apply false
}
