package id.ac.unimal.simkesma.util

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

object LocaleHelper {
    fun getLanguage(context: Context): String = "id"

    fun wrap(context: Context): Context = updateResources(context)

    private fun updateResources(context: Context): Context {
        val locale = Locale("id")
        Locale.setDefault(locale)
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        return context.createConfigurationContext(config)
    }
}
