package kotlin.reflect.jvm.internal.impl.renderer;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nRenderingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,75:1\n1083#2,2:76\n*S KotlinDebug\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n*L\n29#1:76,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.renderer.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36256e {
    @NotNull
    /* renamed from: a */
    public static final String m147914a(@NotNull C36204d c36204d) {
        C35645f0.m144276p(c36204d, "<this>");
        List<C36206f> listM147320h = c36204d.m147320h();
        C35645f0.m144275o(listM147320h, "pathSegments()");
        return m147916c(listM147320h);
    }

    @NotNull
    /* renamed from: b */
    public static final String m147915b(@NotNull C36206f c36206f) {
        C35645f0.m144276p(c36206f, "<this>");
        if (!m147918e(c36206f)) {
            String strM147338b = c36206f.m147338b();
            C35645f0.m144275o(strM147338b, "asString()");
            return strM147338b;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM147338b2 = c36206f.m147338b();
        C35645f0.m144275o(strM147338b2, "asString()");
        sb2.append('`' + strM147338b2);
        sb2.append('`');
        return sb2.toString();
    }

    @NotNull
    /* renamed from: c */
    public static final String m147916c(@NotNull List<C36206f> pathSegments) {
        C35645f0.m144276p(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        for (C36206f c36206f : pathSegments) {
            if (sb2.length() > 0) {
                sb2.append(C3734b.f7400h);
            }
            sb2.append(m147915b(c36206f));
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Nullable
    /* renamed from: d */
    public static final String m147917d(@NotNull String lowerRendered, @NotNull String lowerPrefix, @NotNull String upperRendered, @NotNull String upperPrefix, @NotNull String foldedPrefix) {
        C35645f0.m144276p(lowerRendered, "lowerRendered");
        C35645f0.m144276p(lowerPrefix, "lowerPrefix");
        C35645f0.m144276p(upperRendered, "upperRendered");
        C35645f0.m144276p(upperPrefix, "upperPrefix");
        C35645f0.m144276p(foldedPrefix, "foldedPrefix");
        if (C36670g0.m149884J2(lowerRendered, lowerPrefix, false, 2, null) && C36670g0.m149884J2(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            C35645f0.m144275o(strSubstring2, "this as java.lang.String).substring(startIndex)");
            String str = foldedPrefix + strSubstring;
            if (C35645f0.m144267g(strSubstring, strSubstring2)) {
                return str;
            }
            if (m147919f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final boolean m147919f(@NotNull String lower, @NotNull String upper) {
        C35645f0.m144276p(lower, "lower");
        C35645f0.m144276p(upper, "upper");
        if (C35645f0.m144267g(lower, C36670g0.m149948z2(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (C36670g0.m149919b2(upper, "?", false, 2, null)) {
            if (C35645f0.m144267g(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(lower);
        sb2.append(")?");
        return C35645f0.m144267g(sb2.toString(), upper);
    }

    /* renamed from: e */
    public static final boolean m147918e(C36206f c36206f) {
        String strM147338b = c36206f.m147338b();
        C35645f0.m144275o(strM147338b, "asString()");
        if (!C36255d.f135608a.contains(strM147338b)) {
            for (int i11 = 0; i11 < strM147338b.length(); i11++) {
                char cCharAt = strM147338b.charAt(i11);
                if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
