package gdrivemodzap

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback
import net.minecraft.server.command.CommandManager.literal
import net.minecraft.server.command.CommandManager.argument
import com.mojang.brigadier.arguments.StringArgumentType
import net.minecraft.text.Text
import org.slf4j.LoggerFactory
import java.util.regex.Pattern

object Gdrivemod : ModInitializer {
    private val logger = LoggerFactory.getLogger("gdrive")
    
    // Patrón regex para extraer el ID del enlace de Google Drive
    private val gdrivePattern = Pattern.compile(
        "(?:https?://)?(?:www\\.)?drive\\.google\\.com/(?:file/d/|open\\?id=)([a-zA-Z0-9_-]+)"
    )

    override fun onInitialize() {
        logger.info("GDrive Link Generator mod initialized!")
        
        // Registrar el comando /gdrive
        CommandRegistrationCallback.EVENT.register { dispatcher, registryAccess, environment ->
            dispatcher.register(
                literal("gdrive")
                    .requires { source -> source.hasPermissionLevel(0) } // Cualquier jugador puede usar el comando
                    .then(
                        argument("link", StringArgumentType.greedyString())
                            .executes { context ->
                                val link = StringArgumentType.getString(context, "link")
                                val source = context.source
                                
                                try {
                                    val directLink = generateDirectLink(link)
                                    if (directLink != null) {
                                        source.sendFeedback(
                                            { Text.literal("§aEnlace directo generado: §f$directLink") },
                                            false
                                        )
                                    } else {
                                        source.sendFeedback(
                                            { Text.literal("§cError: No se pudo extraer el ID del enlace de Google Drive. Asegúrate de usar un enlace válido.") },
                                            false
                                        )
                                    }
                                } catch (e: Exception) {
                                    logger.error("Error procesando comando gdrive", e)
                                    source.sendFeedback(
                                        { Text.literal("§cError interno procesando el comando.") },
                                        false
                                    )
                                }
                                
                                1 // Comando ejecutado exitosamente
                            }
                    )
            )
        }
    }
    
    private fun generateDirectLink(link: String): String? {
        val matcher = gdrivePattern.matcher(link.trim())
        return if (matcher.find()) {
            val fileId = matcher.group(1)
            "https://drive.google.com/uc?export=download&id=$fileId"
        } else {
            null
        }
    }
}