package ss.virovitica.honjaku.model

//If Languages.kt is changed, please also update values/strings.xml(languagesArray)
class Languages {
    companion object {
        private const val ENGLISH_CODE = "eng"
        private const val CROATIAN_CODE = "hrv"
        private const val SERBIAN_CODE = "srp"
        private const val SPANISH_CODE = "spa"

        //functions

        fun spinnerIndexToLangCode(index: Int): String {
            return when(index) {
                0 -> ENGLISH_CODE
                1 -> CROATIAN_CODE
                2 -> SERBIAN_CODE
                3 -> SPANISH_CODE

                else -> ENGLISH_CODE
            }
        }
    }
}