package kotlin.text;

import j50.InterfaceC35063f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_StringsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,108:1\n1260#2,14:109\n1584#2,14:123\n*S KotlinDebug\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n*L\n45#1:109,14\n66#1:123,14\n*E\n"})
/* renamed from: kotlin.text.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36682m0 extends C36680l0 {
    @InterfaceC38925j(name = "sumOfBigDecimal")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: A6 */
    public static final BigDecimal m150260A6(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends BigDecimal> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        C35645f0.m144275o(bigDecimalValueOf, "valueOf(...)");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            bigDecimalValueOf = bigDecimalValueOf.add(selector.invoke(Character.valueOf(charSequence.charAt(i11))));
            C35645f0.m144275o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @InterfaceC38925j(name = "sumOfBigInteger")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: B6 */
    public static final BigInteger m150261B6(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends BigInteger> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        C35645f0.m144275o(bigIntegerValueOf, "valueOf(...)");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            bigIntegerValueOf = bigIntegerValueOf.add(selector.invoke(Character.valueOf(charSequence.charAt(i11))));
            C35645f0.m144275o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @NotNull
    /* renamed from: C6 */
    public static final SortedSet<Character> m150262C6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return (SortedSet) C36694s0.m150322H9(charSequence, new TreeSet());
    }

    @InterfaceC35063f
    /* renamed from: t6 */
    public static final char m150263t6(CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.charAt(i11);
    }

    @InterfaceC35700o(message = "Use maxOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: u6 */
    public static final /* synthetic */ Character m150264u6(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return C36694s0.m150453s8(charSequence);
    }

    @InterfaceC35700o(message = "Use maxByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: v6 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Character m150265v6(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = selector.invoke(Character.valueOf(cCharAt));
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                R rInvoke2 = selector.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC35700o(message = "Use maxWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: w6 */
    public static final /* synthetic */ Character m150266w6(CharSequence charSequence, Comparator comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C36694s0.m150459u8(charSequence, comparator);
    }

    @InterfaceC35700o(message = "Use minOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minOrNull()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: x6 */
    public static final /* synthetic */ Character m150267x6(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return C36694s0.m150317G8(charSequence);
    }

    @InterfaceC35700o(message = "Use minByOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minByOrNull(selector)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: y6 */
    public static final /* synthetic */ <R extends Comparable<? super R>> Character m150268y6(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = selector.invoke(Character.valueOf(cCharAt));
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                R rInvoke2 = selector.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC35700o(message = "Use minWithOrNull instead.", replaceWith = @InterfaceC36765z0(expression = "this.minWithOrNull(comparator)", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: z6 */
    public static final /* synthetic */ Character m150269z6(CharSequence charSequence, Comparator comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        return C36694s0.m150325I8(charSequence, comparator);
    }
}
