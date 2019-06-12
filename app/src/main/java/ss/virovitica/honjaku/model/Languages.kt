package ss.virovitica.honjaku.model

//If Languages.kt is changed, please also update values/strings.xml(languagesArray)
class Languages {
    companion object {
        private const val ENGLISH_CODE_1 = "en"
        private const val CROATIAN_CODE_1 = "hr"
        private const val SERBIAN_CODE_1 = "sr"
        private const val SPANISH_CODE_1 = "es"

        private const val ENGLISH_CODE_3 = "eng"
        private const val CROATIAN_CODE_3 = "hrv"
        private const val SERBIAN_CODE_3 = "srp"
        private const val SPANISH_CODE_3 = "spa"

        //functions

        fun spinnerIndexToLangCode1(index: Int): String {
            return when(index) {
                0 -> ENGLISH_CODE_1
                1 -> CROATIAN_CODE_1
                2 -> SERBIAN_CODE_1
                3 -> SPANISH_CODE_1

                else -> ENGLISH_CODE_1
            }
        }

        fun spinnerIndexToLangCode3(index: Int): String {
            return when(index) {
                0 -> ENGLISH_CODE_3
                1 -> CROATIAN_CODE_3
                2 -> SERBIAN_CODE_3
                3 -> SPANISH_CODE_3

                else -> ENGLISH_CODE_3
            }
        }
    }
}