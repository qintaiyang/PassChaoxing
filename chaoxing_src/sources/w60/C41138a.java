package w60;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ncapitalizeDecapitalize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 capitalizeDecapitalize.kt\norg/jetbrains/kotlin/util/capitalizeDecapitalize/CapitalizeDecapitalizeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1#2:145\n288#3,2:146\n288#3,2:148\n766#3:150\n857#3,2:151\n1864#3,3:153\n*S KotlinDebug\n*F\n+ 1 capitalizeDecapitalize.kt\norg/jetbrains/kotlin/util/capitalizeDecapitalize/CapitalizeDecapitalizeKt\n*L\n34#1:146,2\n57#1:148,2\n72#1:150\n72#1:151,2\n78#1:153,3\n*E\n"})
/* renamed from: w60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41138a {
    @NotNull
    /* renamed from: a */
    public static final String m166426a(@NotNull String str) {
        char cCharAt;
        C35645f0.m144276p(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        char upperCase = Character.toUpperCase(cCharAt);
        String strSubstring = str.substring(1);
        C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
        return upperCase + strSubstring;
    }

    @NotNull
    /* renamed from: b */
    public static final String m166427b(@NotNull String str) {
        char cCharAt;
        C35645f0.m144276p(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
        return lowerCase + strSubstring;
    }

    @NotNull
    /* renamed from: c */
    public static final String m166428c(@NotNull String str, boolean z11) {
        Integer next;
        C35645f0.m144276p(str, "<this>");
        if (str.length() == 0 || !m166429d(str, 0, z11)) {
            return str;
        }
        if (str.length() == 1 || !m166429d(str, 1, z11)) {
            if (z11) {
                return m166427b(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = C36680l0.m150251z3(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!m166429d(str, next.intValue(), z11)) {
                break;
            }
        }
        Integer num = next;
        if (num == null) {
            return m166430e(str, z11);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb2 = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        C35645f0.m144275o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(m166430e(strSubstring2, z11));
        String strSubstring3 = str.substring(iIntValue);
        C35645f0.m144275o(strSubstring3, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring3);
        return sb2.toString();
    }

    /* renamed from: e */
    public static final String m166430e(String str, boolean z11) {
        if (z11) {
            return m166431f(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @NotNull
    /* renamed from: f */
    public static final String m166431f(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        C35645f0.m144275o(string, "builder.toString()");
        return string;
    }

    /* renamed from: d */
    public static final boolean m166429d(String str, int i11, boolean z11) {
        char cCharAt = str.charAt(i11);
        if (z11) {
            if ('A' > cCharAt || cCharAt >= '[') {
                return false;
            }
            return true;
        }
        return Character.isUpperCase(cCharAt);
    }
}
