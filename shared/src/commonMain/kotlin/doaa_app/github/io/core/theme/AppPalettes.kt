package doaa_app.github.io.core.theme

import androidx.compose.ui.graphics.Color

/*
 * تعریف پالت‌های رنگی روشن و تاریک برنامه و نگهداری رنگ‌های هر پالت.
 */

// مدل رنگ‌های مورد استفاده در اجزای مختلف برنامه
internal data class AppPalette(
    val id: String,
    val name: String,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val outlineVariant: Color
)

// شناسه پالت‌های پیش‌فرض برنامه
internal const val DefaultLightPaletteId = "emerald"
internal const val DefaultDarkPaletteId = "forest"

// ساخت یک پالت با رنگ‌های اصلی و رنگ‌های مکمل
private fun createPalette(
    id: String,
    name: String,
    primary: Color,
    onPrimary: Color,
    primaryContainer: Color,
    onPrimaryContainer: Color,
    tertiary: Color,
    onTertiary: Color,
    tertiaryContainer: Color,
    onTertiaryContainer: Color,
    background: Color,
    onBackground: Color,
    surface: Color,
    onSurface: Color,
    surfaceVariant: Color,
    onSurfaceVariant: Color,
    outline: Color,
    outlineVariant: Color
) = AppPalette(
    id = id,
    name = name,
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = primaryContainer,
    onSecondary = onPrimaryContainer,
    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,
    outline = outline,
    outlineVariant = outlineVariant
)

// ده پالت روشن با رنگ‌های هماهنگ برای حالت روشن برنامه
internal val LightPalettes = listOf(

    // سبز زمردی؛ پالت روشن فعلی برنامه
    createPalette(
        "emerald", "زمردی",
        Color(0xFF176B55), Color(0xFFFFFFFF),
        Color(0xFFD9E9DF), Color(0xFF242B27),
        Color(0xFFC49A45), Color(0xFFFFFFFF),
        Color(0xFFF3E7CE), Color(0xFF493518),
        Color(0xFFF7F8F3), Color(0xFF242B27),
        Color(0xFFFFFFFF), Color(0xFF242B27),
        Color(0xFFD9E9DF), Color(0xFF46564D),
        Color(0xFF78877D), Color(0xFFD5DED7)
    ),

    // آبی اقیانوسی
    createPalette(
        "ocean", "اقیانوسی",
        Color(0xFF176A8A), Color(0xFFFFFFFF),
        Color(0xFFD9EDF4), Color(0xFF173744),
        Color(0xFFB87943), Color(0xFFFFFFFF),
        Color(0xFFF4E4D4), Color(0xFF50351F),
        Color(0xFFF3F8FA), Color(0xFF20313A),
        Color(0xFFFFFFFF), Color(0xFF20313A),
        Color(0xFFD9EDF4), Color(0xFF405A65),
        Color(0xFF718B95), Color(0xFFD2E0E5)
    ),

    // بنفش یاسی
    createPalette(
        "lavender", "یاسی",
        Color(0xFF70518E), Color(0xFFFFFFFF),
        Color(0xFFE9DDF2), Color(0xFF382A45),
        Color(0xFFAD795F), Color(0xFFFFFFFF),
        Color(0xFFF2E3DB), Color(0xFF50372D),
        Color(0xFFF8F5FA), Color(0xFF302A35),
        Color(0xFFFFFFFF), Color(0xFF302A35),
        Color(0xFFE9DDF2), Color(0xFF51445C),
        Color(0xFF897A92), Color(0xFFE1D8E8)
    ),

    // آبی آسمانی
    createPalette(
        "sky", "آسمانی",
        Color(0xFF356CBA), Color(0xFFFFFFFF),
        Color(0xFFDCE8FA), Color(0xFF233B60),
        Color(0xFFB77954), Color(0xFFFFFFFF),
        Color(0xFFF4E4D9), Color(0xFF513729),
        Color(0xFFF4F7FC), Color(0xFF252F3E),
        Color(0xFFFFFFFF), Color(0xFF252F3E),
        Color(0xFFDCE8FA), Color(0xFF435875),
        Color(0xFF7C8FA9), Color(0xFFD6E0EF)
    ),

    // رزگلد
    createPalette(
        "rose", "رزگلد",
        Color(0xFFAD596B), Color(0xFFFFFFFF),
        Color(0xFFF3DDE2), Color(0xFF4A2932),
        Color(0xFFB17B49), Color(0xFFFFFFFF),
        Color(0xFFF3E6D6), Color(0xFF4D3927),
        Color(0xFFFBF5F5), Color(0xFF382B2E),
        Color(0xFFFFFFFF), Color(0xFF382B2E),
        Color(0xFFF3DDE2), Color(0xFF62434A),
        Color(0xFF987C81), Color(0xFFE9D8DC)
    ),

    // کهربایی
    createPalette(
        "amber", "کهربایی",
        Color(0xFF94620E), Color(0xFFFFFFFF),
        Color(0xFFF3E7C9), Color(0xFF463719),
        Color(0xFF9A5B35), Color(0xFFFFFFFF),
        Color(0xFFF2DED1), Color(0xFF4D3022),
        Color(0xFFFAF8F0), Color(0xFF342F25),
        Color(0xFFFFFFFF), Color(0xFF342F25),
        Color(0xFFF3E7C9), Color(0xFF5C5038),
        Color(0xFF92866B), Color(0xFFE7DFC9)
    ),

    // فیروزه‌ای
    createPalette(
        "turquoise", "فیروزه‌ای",
        Color(0xFF087E7B), Color(0xFFFFFFFF),
        Color(0xFFD4EEEA), Color(0xFF1D4140),
        Color(0xFFB17A49), Color(0xFFFFFFFF),
        Color(0xFFF2E3D3), Color(0xFF4B3525),
        Color(0xFFF2F9F7), Color(0xFF243633),
        Color(0xFFFFFFFF), Color(0xFF243633),
        Color(0xFFD4EEEA), Color(0xFF405B57),
        Color(0xFF78928D), Color(0xFFD3E4DF)
    ),

    // زیتونی
    createPalette(
        "olive", "زیتونی",
        Color(0xFF65752F), Color(0xFFFFFFFF),
        Color(0xFFE5EACF), Color(0xFF353D22),
        Color(0xFFA47B3F), Color(0xFFFFFFFF),
        Color(0xFFF1E6D1), Color(0xFF493B25),
        Color(0xFFF7F8F0), Color(0xFF303328),
        Color(0xFFFFFFFF), Color(0xFF303328),
        Color(0xFFE5EACF), Color(0xFF50583C),
        Color(0xFF858C70), Color(0xFFDEE2D0)
    ),

    // مرجانی
    createPalette(
        "coral", "مرجانی",
        Color(0xFFC15D4B), Color(0xFFFFFFFF),
        Color(0xFFF6DED7), Color(0xFF4B302B),
        Color(0xFF9B783D), Color(0xFFFFFFFF),
        Color(0xFFF1E7D2), Color(0xFF493B25),
        Color(0xFFFCF6F2), Color(0xFF392D2A),
        Color(0xFFFFFFFF), Color(0xFF392D2A),
        Color(0xFFF6DED7), Color(0xFF61443D),
        Color(0xFF987C74), Color(0xFFEBDAD4)
    ),

    // خاکستری مینیمال
    createPalette(
        "minimal", "مینیمال",
        Color(0xFF505B66), Color(0xFFFFFFFF),
        Color(0xFFE2E6E9), Color(0xFF303940),
        Color(0xFF8A7656), Color(0xFFFFFFFF),
        Color(0xFFEDE5D9), Color(0xFF443A2D),
        Color(0xFFF5F6F7), Color(0xFF292E33),
        Color(0xFFFFFFFF), Color(0xFF292E33),
        Color(0xFFE2E6E9), Color(0xFF4B555E),
        Color(0xFF858E95), Color(0xFFD9DEE2)
    )
)

// ده پالت تاریک با رنگ‌های هماهنگ برای حالت تاریک برنامه
internal val DarkPalettes = listOf(

    // سبز جنگلی؛ پالت تاریک فعلی برنامه
    createPalette(
        "forest", "جنگلی",
        Color(0xFF75C5A3), Color(0xFF00382A),
        Color(0xFF344C40), Color(0xFFB7EBD1),
        Color(0xFFD6B66F), Color(0xFF3D2D0A),
        Color(0xFF59451D), Color(0xFFF5DEA9),
        Color(0xFF121A17), Color(0xFFE7EEE9),
        Color(0xFF1D2923), Color(0xFFE7EEE9),
        Color(0xFF344C40), Color(0xFFC1D0C6),
        Color(0xFF899B8F), Color(0xFF465A4E)
    ),

    // آبی نیمه‌شب
    createPalette(
        "midnight", "نیمه‌شب",
        Color(0xFF8DBBFA), Color(0xFF102F58),
        Color(0xFF263F60), Color(0xFFD5E5FF),
        Color(0xFFE2BD7B), Color(0xFF3D2C0E),
        Color(0xFF58451F), Color(0xFFF5DEA9),
        Color(0xFF111A28), Color(0xFFE6ECF7),
        Color(0xFF1B2738), Color(0xFFE6ECF7),
        Color(0xFF263F60), Color(0xFFC2D1E5),
        Color(0xFF899BB3), Color(0xFF3D506A)
    ),

    // بنفش عمیق
    createPalette(
        "violet", "بنفش عمیق",
        Color(0xFFC7A5F0), Color(0xFF382052),
        Color(0xFF49345F), Color(0xFFEBD9FF),
        Color(0xFFE5B58D), Color(0xFF482B17),
        Color(0xFF61432D), Color(0xFFFFDCC0),
        Color(0xFF1C1723), Color(0xFFF0EAF5),
        Color(0xFF292130), Color(0xFFF0EAF5),
        Color(0xFF49345F), Color(0xFFD2C2DF),
        Color(0xFFA394B0), Color(0xFF5B496B)
    ),

    // آبی نفتی
    createPalette(
        "petrol", "نفتی",
        Color(0xFF7ED4D0), Color(0xFF003B3A),
        Color(0xFF244C4B), Color(0xFFC5EFEC),
        Color(0xFFE1B77C), Color(0xFF432D12),
        Color(0xFF5D4528), Color(0xFFF6DDBA),
        Color(0xFF101D20), Color(0xFFE4F0EF),
        Color(0xFF1B2B2E), Color(0xFFE4F0EF),
        Color(0xFF244C4B), Color(0xFFBED8D6),
        Color(0xFF829D9B), Color(0xFF3D5A59)
    ),

    // زرشکی
    createPalette(
        "burgundy", "زرشکی",
        Color(0xFFF0A7B8), Color(0xFF511C2B),
        Color(0xFF59313E), Color(0xFFFFD9E1),
        Color(0xFFE7BE83), Color(0xFF432D12),
        Color(0xFF5D4628), Color(0xFFF6DFB9),
        Color(0xFF21151A), Color(0xFFF2E7EA),
        Color(0xFF302027), Color(0xFFF2E7EA),
        Color(0xFF59313E), Color(0xFFE3C5CD),
        Color(0xFFA58A92), Color(0xFF67434F)
    ),

    // برنزی
    createPalette(
        "bronze", "برنزی",
        Color(0xFFE0B879), Color(0xFF402A0D),
        Color(0xFF51402A), Color(0xFFF5E1C0),
        Color(0xFFB6C99A), Color(0xFF26351B),
        Color(0xFF3E5231), Color(0xFFD9EAC5),
        Color(0xFF1E1A14), Color(0xFFEDE7DC),
        Color(0xFF2B251C), Color(0xFFEDE7DC),
        Color(0xFF51402A), Color(0xFFD9C9AC),
        Color(0xFF9B8C73), Color(0xFF61533D)
    ),

    // دریای عمیق
    createPalette(
        "deep_sea", "دریای عمیق",
        Color(0xFF83C5E8), Color(0xFF07334A),
        Color(0xFF28485A), Color(0xFFD0EDFC),
        Color(0xFF9DD4B2), Color(0xFF173B27),
        Color(0xFF2D513C), Color(0xFFD1F0DA),
        Color(0xFF101B24), Color(0xFFE3EDF3),
        Color(0xFF1B2934), Color(0xFFE3EDF3),
        Color(0xFF28485A), Color(0xFFC0D6E2),
        Color(0xFF829BA9), Color(0xFF405968)
    ),

    // خزه‌ای
    createPalette(
        "moss", "خزه‌ای",
        Color(0xFFB8CC83), Color(0xFF293711),
        Color(0xFF414D2D), Color(0xFFE0EDC3),
        Color(0xFFD8B77C), Color(0xFF3F2D10),
        Color(0xFF594628), Color(0xFFF3DDB8),
        Color(0xFF191D15), Color(0xFFE8EBDD),
        Color(0xFF252B20), Color(0xFFE8EBDD),
        Color(0xFF414D2D), Color(0xFFC9D2B7),
        Color(0xFF929C80), Color(0xFF505C42)
    ),

    // شرابی
    createPalette(
        "wine", "شرابی",
        Color(0xFFE6A5D0), Color(0xFF4B1D3D),
        Color(0xFF57334D), Color(0xFFF8D9EE),
        Color(0xFFE8B77D), Color(0xFF462C11),
        Color(0xFF604329), Color(0xFFF6DDBA),
        Color(0xFF20151F), Color(0xFFF0E5EF),
        Color(0xFF2D202D), Color(0xFFF0E5EF),
        Color(0xFF57334D), Color(0xFFDFC4D8),
        Color(0xFFA58A9F), Color(0xFF65465F)
    ),

    // ذغالی
    createPalette(
        "charcoal", "ذغالی",
        Color(0xFFB9C4D0), Color(0xFF28323D),
        Color(0xFF3B4652), Color(0xFFE0E7EF),
        Color(0xFFD6B887), Color(0xFF3D2D15),
        Color(0xFF58472D), Color(0xFFF1DEBC),
        Color(0xFF171A1E), Color(0xFFE7E9EC),
        Color(0xFF24282E), Color(0xFFE7E9EC),
        Color(0xFF3B4652), Color(0xFFC8D0D9),
        Color(0xFF929BA5), Color(0xFF4B545F)
    )
)
