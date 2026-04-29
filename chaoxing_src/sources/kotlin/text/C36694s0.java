package kotlin.text;

import j50.InterfaceC35063f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.C36649t1;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.collections.C35341a1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.collections.C35435z0;
import kotlin.collections.InterfaceC35423v0;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import r50.InterfaceC39452a;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\n_Strings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2565:1\n130#1,2:2566\n221#1,5:2568\n507#1,5:2574\n507#1,5:2579\n467#1:2584\n1188#1,2:2585\n468#1,2:2587\n1190#1:2589\n470#1:2590\n467#1:2591\n1188#1,2:2592\n468#1,2:2594\n1190#1:2596\n470#1:2597\n1188#1,3:2598\n497#1,2:2601\n497#1,2:2603\n755#1,4:2605\n724#1,4:2609\n740#1,4:2613\n787#1,4:2617\n887#1,5:2621\n928#1,3:2626\n931#1,3:2636\n946#1,3:2639\n949#1,3:2649\n1046#1,3:2666\n1016#1,4:2669\n1005#1:2673\n1188#1,2:2674\n1190#1:2677\n1006#1:2678\n1188#1,3:2679\n1037#1:2682\n1179#1:2683\n1180#1:2685\n1038#1:2686\n1179#1,2:2687\n1188#1,3:2689\n2069#1,2:2692\n2071#1,6:2695\n2093#1,2:2701\n2095#1,6:2704\n2510#1,6:2710\n2540#1,7:2716\n1#2:2573\n1#2:2676\n1#2:2684\n1#2:2694\n1#2:2703\n382#3,7:2629\n382#3,7:2642\n382#3,7:2652\n382#3,7:2659\n*S KotlinDebug\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n56#1:2566,2\n66#1:2568,5\n425#1:2574,5\n434#1:2579,5\n445#1:2584\n445#1:2585,2\n445#1:2587,2\n445#1:2589\n445#1:2590\n456#1:2591\n456#1:2592,2\n456#1:2594,2\n456#1:2596\n456#1:2597\n467#1:2598,3\n479#1:2601,2\n488#1:2603,2\n682#1:2605,4\n697#1:2609,4\n711#1:2613,4\n774#1:2617,4\n847#1:2621,5\n903#1:2626,3\n903#1:2636,3\n916#1:2639,3\n916#1:2649,3\n975#1:2666,3\n985#1:2669,4\n995#1:2673\n995#1:2674,2\n995#1:2677\n995#1:2678\n1005#1:2679,3\n1029#1:2682\n1029#1:2683\n1029#1:2685\n1029#1:2686\n1037#1:2687,2\n1875#1:2689,3\n2163#1:2692,2\n2163#1:2695,6\n2180#1:2701,2\n2180#1:2704,6\n2499#1:2710,6\n2527#1:2716,7\n995#1:2676\n1029#1:2684\n2163#1:2694\n2180#1:2703\n903#1:2629,7\n916#1:2642,7\n930#1:2652,7\n948#1:2659,7\n*E\n"})
/* renamed from: kotlin.text.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36694s0 extends C36682m0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,70:1\n2554#2:71\n*E\n"})
    /* renamed from: kotlin.text.s0$a */
    public static final class a implements Iterable<Character>, InterfaceC39452a {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f136534a;

        public a(CharSequence charSequence) {
            this.f136534a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<Character> iterator() {
            return C36680l0.m150140U3(this.f136534a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,731:1\n2562#2:732\n*E\n"})
    /* renamed from: kotlin.text.s0$b */
    public static final class b implements InterfaceC36625m<Character> {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f136535a;

        public b(CharSequence charSequence) {
            this.f136535a = charSequence;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<Character> iterator() {
            return C36680l0.m150140U3(this.f136535a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\n_Strings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt$groupingBy$1\n*L\n1#1,2565:1\n*E\n"})
    /* renamed from: kotlin.text.s0$c */
    public static final class c<K> implements InterfaceC35423v0<Character, K> {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f136536a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<Character, K> f136537b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends K> interfaceC39210l) {
            this.f136536a = charSequence;
            this.f136537b = interfaceC39210l;
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo142410a(Character ch2) {
            return m150476c(ch2.charValue());
        }

        @Override // kotlin.collections.InterfaceC35423v0
        /* renamed from: b */
        public Iterator<Character> mo142411b() {
            return C36680l0.m150140U3(this.f136536a);
        }

        /* renamed from: c */
        public K m150476c(char c11) {
            return this.f136537b.invoke(Character.valueOf(c11));
        }
    }

    /* renamed from: W9 */
    public static final Object m150382W9(int i11, CharSequence charSequence, InterfaceC39210l interfaceC39210l, int i12) {
        int length = i11 + i12;
        if (length < 0 || length > charSequence.length()) {
            length = charSequence.length();
        }
        return interfaceC39210l.invoke(charSequence.subSequence(i12, length));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A7 */
    public static final <R> R m150294A7(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            R rInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: A8 */
    public static final <R extends Comparable<? super R>> R m150295A8(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @NotNull
    /* renamed from: A9 */
    public static String m150296A9(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(0, C41577u.m168251B(i11, str.length()));
            C35645f0.m144275o(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @Nullable
    /* renamed from: B7 */
    public static final Character m150297B7(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: B8 */
    public static final <R extends Comparable<? super R>> R m150298B8(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @NotNull
    /* renamed from: B9 */
    public static final CharSequence m150299B9(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 >= 0) {
            int length = charSequence.length();
            return charSequence.subSequence(length - C41577u.m168251B(i11, length), length);
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @Nullable
    /* renamed from: C7 */
    public static final Character m150300C7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: C8 */
    public static final Double m150301C8(CharSequence charSequence, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @NotNull
    /* renamed from: C9 */
    public static final String m150302C9(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        if (i11 >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - C41577u.m168251B(i11, length));
            C35645f0.m144275o(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: D7 */
    public static final <R> List<R> m150304D7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            C35396m0.m142729s0(arrayList, transform.invoke(Character.valueOf(charSequence.charAt(i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: D8 */
    public static final Float m150305D8(CharSequence charSequence, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).floatValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @NotNull
    /* renamed from: D9 */
    public static final CharSequence m150306D9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM150080A3 = C36680l0.m150080A3(charSequence); -1 < iM150080A3; iM150080A3--) {
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(iM150080A3))).booleanValue()) {
                return charSequence.subSequence(iM150080A3 + 1, charSequence.length());
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC38925j(name = "flatMapIndexedIterable")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: E7 */
    public static final <R> List<R> m150308E7(CharSequence charSequence, InterfaceC39214p<? super Integer, ? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            C35396m0.m142729s0(arrayList, transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: E8 */
    public static final <R> R m150309E8(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @NotNull
    /* renamed from: E9 */
    public static final String m150310E9(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM150080A3 = C36680l0.m150080A3(str); -1 < iM150080A3; iM150080A3--) {
            if (!predicate.invoke(Character.valueOf(str.charAt(iM150080A3))).booleanValue()) {
                String strSubstring = str.substring(iM150080A3 + 1);
                C35645f0.m144275o(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    @InterfaceC38925j(name = "flatMapIndexedIterableTo")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: F7 */
    public static final <R, C extends Collection<? super R>> C m150312F7(CharSequence charSequence, C destination, InterfaceC39214p<? super Integer, ? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            C35396m0.m142729s0(destination, transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: F8 */
    public static final <R> R m150313F8(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (comparator.compare(obj, obj2) > 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @NotNull
    /* renamed from: F9 */
    public static final CharSequence m150314F9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return charSequence.subSequence(0, i11);
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    @NotNull
    /* renamed from: G7 */
    public static final <R, C extends Collection<? super R>> C m150316G7(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, ? extends Iterable<? extends R>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            C35396m0.m142729s0(destination, transform.invoke(Character.valueOf(charSequence.charAt(i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: G8 */
    public static final Character m150317G8(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (C35645f0.m144280t(cCharAt, cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @NotNull
    /* renamed from: G9 */
    public static final String m150318G9(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!predicate.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
                String strSubstring = str.substring(0, i11);
                C35645f0.m144275o(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    /* renamed from: H7 */
    public static final <R> R m150320H7(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            r11 = operation.invoke(r11, Character.valueOf(charSequence.charAt(i11)));
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minOrThrow")
    /* renamed from: H8 */
    public static final char m150321H8(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (C35645f0.m144280t(cCharAt, cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    @NotNull
    /* renamed from: H9 */
    public static final <C extends Collection<? super Character>> C m150322H9(@NotNull CharSequence charSequence, @NotNull C destination) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            destination.add(Character.valueOf(charSequence.charAt(i11)));
        }
        return destination;
    }

    /* renamed from: I6 */
    public static final boolean m150323I6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I7 */
    public static final <R> R m150324I7(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            R r12 = r11;
            r11 = operation.invoke(Integer.valueOf(i12), r12, Character.valueOf(charSequence.charAt(i11)));
            i11++;
            i12++;
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: I8 */
    public static final Character m150325I8(@NotNull CharSequence charSequence, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @NotNull
    /* renamed from: I9 */
    public static final HashSet<Character> m150326I9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return (HashSet) m150322H9(charSequence, new HashSet(C35388j1.m142584j(C41577u.m168251B(charSequence.length(), 128))));
    }

    /* renamed from: J6 */
    public static final boolean m150327J6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return !(charSequence.length() == 0);
    }

    /* renamed from: J7 */
    public static final <R> R m150328J7(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39214p<? super Character, ? super R, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM150080A3 = C36680l0.m150080A3(charSequence); iM150080A3 >= 0; iM150080A3--) {
            r11 = operation.invoke(Character.valueOf(charSequence.charAt(iM150080A3)), r11);
        }
        return r11;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minWithOrThrow")
    /* renamed from: J8 */
    public static final char m150329J8(@NotNull CharSequence charSequence, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    @NotNull
    /* renamed from: J9 */
    public static final List<Character> m150330J9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length();
        return length != 0 ? length != 1 ? m150334K9(charSequence) : C35378g0.m142517l(Character.valueOf(charSequence.charAt(0))) : C35381h0.m142535J();
    }

    /* renamed from: K6 */
    public static final boolean m150331K6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K7 */
    public static final <R> R m150332K7(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super R, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        for (int iM150080A3 = C36680l0.m150080A3(charSequence); iM150080A3 >= 0; iM150080A3--) {
            r11 = operation.invoke(Integer.valueOf(iM150080A3), Character.valueOf(charSequence.charAt(iM150080A3)), r11);
        }
        return r11;
    }

    /* renamed from: K8 */
    public static final boolean m150333K8(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    @NotNull
    /* renamed from: K9 */
    public static final List<Character> m150334K9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return (List) m150322H9(charSequence, new ArrayList(charSequence.length()));
    }

    @NotNull
    /* renamed from: L6 */
    public static final Iterable<Character> m150335L6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? C35381h0.m142535J() : new a(charSequence);
    }

    /* renamed from: L7 */
    public static final void m150336L7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, C35487h2> action) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(action, "action");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            action.invoke(Character.valueOf(charSequence.charAt(i11)));
        }
    }

    /* renamed from: L8 */
    public static final boolean m150337L8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: L9 */
    public static final Set<Character> m150338L9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length();
        return length != 0 ? length != 1 ? (Set) m150322H9(charSequence, new LinkedHashSet(C35388j1.m142584j(C41577u.m168251B(charSequence.length(), 128)))) : C35421u1.m143431f(Character.valueOf(charSequence.charAt(0))) : C35424v1.m143436k();
    }

    @NotNull
    /* renamed from: M6 */
    public static final InterfaceC36625m<Character> m150339M6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? SequencesKt__SequencesKt.m149285l() : new b(charSequence);
    }

    /* renamed from: M7 */
    public static final void m150340M7(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Integer, ? super Character, C35487h2> action) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(action, "action");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            action.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11)));
            i11++;
            i12++;
        }
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: M8 */
    public static final <S extends CharSequence> S m150341M8(@NotNull S s11, @NotNull InterfaceC39210l<? super Character, C35487h2> action) {
        C35645f0.m144276p(s11, "<this>");
        C35645f0.m144276p(action, "action");
        for (int i11 = 0; i11 < s11.length(); i11++) {
            action.invoke(Character.valueOf(s11.charAt(i11)));
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: M9 */
    public static final List<String> m150342M9(@NotNull CharSequence charSequence, int i11, int i12, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150346N9(charSequence, i11, i12, z11, new InterfaceC39210l() { // from class: kotlin.text.n0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36694s0.m150358Q9((CharSequence) obj);
            }
        });
    }

    @NotNull
    /* renamed from: N6 */
    public static final <K, V> Map<K, V> m150343N6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(charSequence.length()), 16));
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            linkedHashMap.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @InterfaceC35063f
    /* renamed from: N7 */
    public static final char m150344N7(CharSequence charSequence, int i11, InterfaceC39210l<? super Integer, Character> defaultValue) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= charSequence.length()) ? defaultValue.invoke(Integer.valueOf(i11)).charValue() : charSequence.charAt(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: N8 */
    public static final <S extends CharSequence> S m150345N8(@NotNull S s11, @NotNull InterfaceC39214p<? super Integer, ? super Character, C35487h2> action) {
        C35645f0.m144276p(s11, "<this>");
        C35645f0.m144276p(action, "action");
        int i11 = 0;
        int i12 = 0;
        while (i11 < s11.length()) {
            action.invoke(Integer.valueOf(i12), Character.valueOf(s11.charAt(i11)));
            i11++;
            i12++;
        }
        return s11;
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: N9 */
    public static final <R> List<R> m150346N9(@NotNull CharSequence charSequence, int i11, int i12, boolean z11, @NotNull InterfaceC39210l<? super CharSequence, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        SlidingWindowKt.m140740a(i11, i12);
        int length = charSequence.length();
        int i13 = 0;
        ArrayList arrayList = new ArrayList((length / i12) + (length % i12 == 0 ? 0 : 1));
        while (i13 >= 0 && i13 < length) {
            int i14 = i13 + i11;
            if (i14 < 0 || i14 > length) {
                if (!z11) {
                    break;
                }
                i14 = length;
            }
            arrayList.add(transform.invoke(charSequence.subSequence(i13, i14)));
            i13 += i12;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: O6 */
    public static final <K> Map<K, Character> m150347O6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(charSequence.length()), 16));
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            linkedHashMap.put(keySelector.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    @Nullable
    /* renamed from: O7 */
    public static final Character m150348O7(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 < 0 || i11 >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i11));
    }

    @NotNull
    /* renamed from: O8 */
    public static final Pair<CharSequence, CharSequence> m150349O8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            } else {
                sb3.append(cCharAt);
            }
        }
        return new Pair<>(sb2, sb3);
    }

    /* renamed from: O9 */
    public static /* synthetic */ List m150350O9(CharSequence charSequence, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m150342M9(charSequence, i11, i12, z11);
    }

    @NotNull
    /* renamed from: P6 */
    public static final <K, V> Map<K, V> m150351P6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(charSequence.length()), 16));
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            linkedHashMap.put(keySelector.invoke(Character.valueOf(cCharAt)), valueTransform.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: P7 */
    public static final <K> Map<K, List<Character>> m150352P7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            K kInvoke = keySelector.invoke(Character.valueOf(cCharAt));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: P8 */
    public static final Pair<String, String> m150353P8(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            } else {
                sb3.append(cCharAt);
            }
        }
        return new Pair<>(sb2.toString(), sb3.toString());
    }

    /* renamed from: P9 */
    public static /* synthetic */ List m150354P9(CharSequence charSequence, int i11, int i12, boolean z11, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m150346N9(charSequence, i11, i12, z11, interfaceC39210l);
    }

    @NotNull
    /* renamed from: Q6 */
    public static final <K, M extends Map<? super K, ? super Character>> M m150355Q6(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            destination.put(keySelector.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return destination;
    }

    @NotNull
    /* renamed from: Q7 */
    public static final <K, V> Map<K, List<V>> m150356Q7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            K kInvoke = keySelector.invoke(Character.valueOf(cCharAt));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(valueTransform.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: Q8 */
    public static final char m150357Q8(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150361R8(charSequence, Random.Default);
    }

    /* renamed from: Q9 */
    public static final String m150358Q9(CharSequence it) {
        C35645f0.m144276p(it, "it");
        return it.toString();
    }

    @NotNull
    /* renamed from: R6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m150359R6(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            destination.put(keySelector.invoke(Character.valueOf(cCharAt)), valueTransform.invoke(Character.valueOf(cCharAt)));
        }
        return destination;
    }

    @NotNull
    /* renamed from: R7 */
    public static final <K, M extends Map<? super K, List<Character>>> M m150360R7(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            K kInvoke = keySelector.invoke(Character.valueOf(cCharAt));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: R8 */
    public static final char m150361R8(@NotNull CharSequence charSequence, @NotNull Random random) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(random, "random");
        if (charSequence.length() != 0) {
            return charSequence.charAt(random.nextInt(charSequence.length()));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: R9 */
    public static final InterfaceC36625m<String> m150362R9(@NotNull CharSequence charSequence, int i11, int i12, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150366S9(charSequence, i11, i12, z11, new InterfaceC39210l() { // from class: kotlin.text.o0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36694s0.m150378V9((CharSequence) obj);
            }
        });
    }

    @NotNull
    /* renamed from: S6 */
    public static final <K, V, M extends Map<? super K, ? super V>> M m150363S6(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends Pair<? extends K, ? extends V>> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            Pair<? extends K, ? extends V> pairInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            destination.put(pairInvoke.getFirst(), pairInvoke.getSecond());
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: S7 */
    public static final <K, V, M extends Map<? super K, List<V>>> M m150364S7(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector, @NotNull InterfaceC39210l<? super Character, ? extends V> valueTransform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(keySelector, "keySelector");
        C35645f0.m144276p(valueTransform, "valueTransform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            K kInvoke = keySelector.invoke(Character.valueOf(cCharAt));
            Object arrayList = destination.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                destination.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(valueTransform.invoke(Character.valueOf(cCharAt)));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: S8 */
    public static final Character m150365S8(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150369T8(charSequence, Random.Default);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: S9 */
    public static final <R> InterfaceC36625m<R> m150366S9(@NotNull final CharSequence charSequence, final int i11, int i12, boolean z11, @NotNull final InterfaceC39210l<? super CharSequence, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        SlidingWindowKt.m140740a(i11, i12);
        return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(C41577u.m168253B1(z11 ? C36680l0.m150251z3(charSequence) : C41577u.m168316W1(0, (charSequence.length() - i11) + 1), i12)), new InterfaceC39210l() { // from class: kotlin.text.r0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36694s0.m150382W9(i11, charSequence, transform, ((Integer) obj).intValue());
            }
        });
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: T6 */
    public static final <V> Map<Character, V> m150367T6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends V> valueSelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(valueSelector, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(C41577u.m168251B(charSequence.length(), 128)), 16));
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            linkedHashMap.put(Character.valueOf(cCharAt), valueSelector.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: T7 */
    public static final <K> InterfaceC35423v0<Character, K> m150368T7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends K> keySelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(keySelector, "keySelector");
        return new c(charSequence, keySelector);
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: T8 */
    public static final Character m150369T8(@NotNull CharSequence charSequence, @NotNull Random random) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(random, "random");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(random.nextInt(charSequence.length())));
    }

    /* renamed from: T9 */
    public static /* synthetic */ InterfaceC36625m m150370T9(CharSequence charSequence, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m150362R9(charSequence, i11, i12, z11);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: U6 */
    public static final <V, M extends Map<? super Character, ? super V>> M m150371U6(@NotNull CharSequence charSequence, @NotNull M destination, @NotNull InterfaceC39210l<? super Character, ? extends V> valueSelector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(valueSelector, "valueSelector");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            destination.put(Character.valueOf(cCharAt), valueSelector.invoke(Character.valueOf(cCharAt)));
        }
        return destination;
    }

    /* renamed from: U7 */
    public static final int m150372U7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: U8 */
    public static final char m150373U8(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                cCharAt = operation.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11))).charValue();
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    /* renamed from: U9 */
    public static /* synthetic */ InterfaceC36625m m150374U9(CharSequence charSequence, int i11, int i12, boolean z11, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = 1;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        return m150366S9(charSequence, i11, i12, z11, interfaceC39210l);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: V6 */
    public static final List<String> m150375V6(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150342M9(charSequence, i11, i11, true);
    }

    /* renamed from: V7 */
    public static final int m150376V7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (predicate.invoke(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                    return length;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        return -1;
    }

    /* renamed from: V8 */
    public static final char m150377V8(@NotNull CharSequence charSequence, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                cCharAt = operation.invoke(Integer.valueOf(i11), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11))).charValue();
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    /* renamed from: V9 */
    public static final String m150378V9(CharSequence it) {
        C35645f0.m144276p(it, "it");
        return it.toString();
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: W6 */
    public static final <R> List<R> m150379W6(@NotNull CharSequence charSequence, int i11, @NotNull InterfaceC39210l<? super CharSequence, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m150346N9(charSequence, i11, i11, true, transform);
    }

    /* renamed from: W7 */
    public static char m150380W7(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(C36680l0.m150080A3(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: W8 */
    public static final Character m150381W8(@NotNull CharSequence charSequence, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                cCharAt = operation.invoke(Integer.valueOf(i11), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11))).charValue();
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: X6 */
    public static final InterfaceC36625m<String> m150383X6(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150387Y6(charSequence, i11, new InterfaceC39210l() { // from class: kotlin.text.p0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36694s0.m150391Z6((CharSequence) obj);
            }
        });
    }

    /* renamed from: X7 */
    public static final char m150384X7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (!predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                    if (i11 < 0) {
                        break;
                    }
                    length = i11;
                } else {
                    return cCharAt;
                }
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: X8 */
    public static final Character m150385X8(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                cCharAt = operation.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11))).charValue();
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @NotNull
    /* renamed from: X9 */
    public static final Iterable<C35435z0<Character>> m150386X9(@NotNull final CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return new C35341a1(new InterfaceC39199a() { // from class: kotlin.text.q0
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return C36694s0.m150390Y9(charSequence);
            }
        });
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: Y6 */
    public static final <R> InterfaceC36625m<R> m150387Y6(@NotNull CharSequence charSequence, int i11, @NotNull InterfaceC39210l<? super CharSequence, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        return m150366S9(charSequence, i11, i11, true, transform);
    }

    @Nullable
    /* renamed from: Y7 */
    public static final Character m150388Y7(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    /* renamed from: Y8 */
    public static final char m150389Y8(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(iM150080A3);
        for (int i11 = iM150080A3 - 1; i11 >= 0; i11--) {
            cCharAt = operation.invoke(Character.valueOf(charSequence.charAt(i11)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    /* renamed from: Z6 */
    public static final String m150391Z6(CharSequence it) {
        C35645f0.m144276p(it, "it");
        return it.toString();
    }

    @Nullable
    /* renamed from: Z7 */
    public static final Character m150392Z7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            char cCharAt = charSequence.charAt(length);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    /* renamed from: Z8 */
    public static final char m150393Z8(@NotNull CharSequence charSequence, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(iM150080A3);
        for (int i11 = iM150080A3 - 1; i11 >= 0; i11--) {
            cCharAt = operation.invoke(Integer.valueOf(i11), Character.valueOf(charSequence.charAt(i11)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    @NotNull
    /* renamed from: Z9 */
    public static final List<Pair<Character, Character>> m150394Z9(@NotNull CharSequence charSequence, @NotNull CharSequence other) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(charSequence.length(), other.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(C35632j1.m144207a(Character.valueOf(charSequence.charAt(i11)), Character.valueOf(other.charAt(i11))));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: a7 */
    public static final int m150395a7(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length();
    }

    @NotNull
    /* renamed from: a8 */
    public static final <R> List<R> m150396a8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            arrayList.add(transform.invoke(Character.valueOf(charSequence.charAt(i11))));
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: a9 */
    public static final Character m150397a9(@NotNull CharSequence charSequence, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(iM150080A3);
        for (int i11 = iM150080A3 - 1; i11 >= 0; i11--) {
            cCharAt = operation.invoke(Integer.valueOf(i11), Character.valueOf(charSequence.charAt(i11)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @NotNull
    /* renamed from: aa */
    public static final <V> List<V> m150398aa(@NotNull CharSequence charSequence, @NotNull CharSequence other, @NotNull InterfaceC39214p<? super Character, ? super Character, ? extends V> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        C35645f0.m144276p(transform, "transform");
        int iMin = Math.min(charSequence.length(), other.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i11 = 0; i11 < iMin; i11++) {
            arrayList.add(transform.invoke(Character.valueOf(charSequence.charAt(i11)), Character.valueOf(other.charAt(i11))));
        }
        return arrayList;
    }

    /* renamed from: b7 */
    public static final int m150399b7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        for (int i12 = 0; i12 < charSequence.length(); i12++) {
            if (predicate.invoke(Character.valueOf(charSequence.charAt(i12))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    @NotNull
    /* renamed from: b8 */
    public static final <R> List<R> m150400b8(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            arrayList.add(transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11))));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: b9 */
    public static final Character m150401b9(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(iM150080A3);
        for (int i11 = iM150080A3 - 1; i11 >= 0; i11--) {
            cCharAt = operation.invoke(Character.valueOf(charSequence.charAt(i11)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: ba */
    public static final List<Pair<Character, Character>> m150402ba(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            i11++;
            arrayList.add(C35632j1.m144207a(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11))));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c7 */
    public static final CharSequence m150403c7(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 >= 0) {
            return charSequence.subSequence(C41577u.m168251B(i11, charSequence.length()), charSequence.length());
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: c8 */
    public static final <R> List<R> m150404c8(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            int i13 = i12 + 1;
            R rInvoke = transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i11++;
            i12 = i13;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c9 */
    public static final CharSequence m150405c9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return new StringBuilder(charSequence).reverse();
    }

    @InterfaceC35332b1(version = "1.2")
    @NotNull
    /* renamed from: ca */
    public static final <R> List<R> m150406ca(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return C35381h0.m142535J();
        }
        ArrayList arrayList = new ArrayList(length);
        int i11 = 0;
        while (i11 < length) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i11));
            i11++;
            arrayList.add(transform.invoke(chValueOf, Character.valueOf(charSequence.charAt(i11))));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d7 */
    public static String m150407d7(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        if (i11 >= 0) {
            String strSubstring = str.substring(C41577u.m168251B(i11, str.length()));
            C35645f0.m144275o(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: d8 */
    public static final <R, C extends Collection<? super R>> C m150408d8(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            int i13 = i12 + 1;
            R rInvoke = transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    @InterfaceC35063f
    /* renamed from: d9 */
    public static final String m150409d9(String str) {
        C35645f0.m144276p(str, "<this>");
        return m150405c9(str).toString();
    }

    @NotNull
    /* renamed from: e7 */
    public static final CharSequence m150410e7(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 >= 0) {
            return m150475z9(charSequence, C41577u.m168385u(charSequence.length() - i11, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: e8 */
    public static final <R, C extends Collection<? super R>> C m150411e8(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            destination.add(transform.invoke(Integer.valueOf(i12), Character.valueOf(charSequence.charAt(i11))));
            i11++;
            i12++;
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: e9 */
    public static final <R> List<R> m150412e9(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r11);
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            r11 = operation.invoke(r11, Character.valueOf(charSequence.charAt(i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f7 */
    public static String m150413f7(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        if (i11 >= 0) {
            return m150296A9(str, C41577u.m168385u(str.length() - i11, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: f8 */
    public static final <R> List<R> m150414f8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            R rInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: f9 */
    public static final <R> List<R> m150415f9(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r11);
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Character.valueOf(charSequence.charAt(i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g7 */
    public static final CharSequence m150416g7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM150080A3 = C36680l0.m150080A3(charSequence); -1 < iM150080A3; iM150080A3--) {
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(iM150080A3))).booleanValue()) {
                return charSequence.subSequence(0, iM150080A3 + 1);
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: g8 */
    public static final <R, C extends Collection<? super R>> C m150417g8(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            R rInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                destination.add(rInvoke);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: g9 */
    public static final List<Character> m150418g9(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35381h0.m142535J();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i11 = 1;
        while (i11 < length) {
            Character chInvoke = operation.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11)));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i11++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h7 */
    public static final String m150419h7(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int iM150080A3 = C36680l0.m150080A3(str); -1 < iM150080A3; iM150080A3--) {
            if (!predicate.invoke(Character.valueOf(str.charAt(iM150080A3))).booleanValue()) {
                String strSubstring = str.substring(0, iM150080A3 + 1);
                C35645f0.m144275o(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @NotNull
    /* renamed from: h8 */
    public static final <R, C extends Collection<? super R>> C m150420h8(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, ? extends R> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(transform, "transform");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            destination.add(transform.invoke(Character.valueOf(charSequence.charAt(i11))));
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: h9 */
    public static final List<Character> m150421h9(@NotNull CharSequence charSequence, @NotNull InterfaceC39215q<? super Integer, ? super Character, ? super Character, Character> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35381h0.m142535J();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i11 = 1;
        while (i11 < length) {
            Character chInvoke = operation.invoke(Integer.valueOf(i11), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i11)));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i11++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: i7 */
    public static final CharSequence m150422i7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(i11))).booleanValue()) {
                return charSequence.subSequence(i11, charSequence.length());
            }
        }
        return "";
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: i8 */
    public static final <R extends Comparable<? super R>> Character m150423i8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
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

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: i9 */
    public static final <R> List<R> m150424i9(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39214p<? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r11);
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            r11 = operation.invoke(r11, Character.valueOf(charSequence.charAt(i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: j7 */
    public static final String m150425j7(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!predicate.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
                String strSubstring = str.substring(i11);
                C35645f0.m144275o(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxByOrThrow")
    /* renamed from: j8 */
    public static final <R extends Comparable<? super R>> char m150426j8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 != 0) {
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
        }
        return cCharAt;
    }

    @InterfaceC35332b1(version = "1.4")
    @NotNull
    /* renamed from: j9 */
    public static final <R> List<R> m150427j9(@NotNull CharSequence charSequence, R r11, @NotNull InterfaceC39215q<? super Integer, ? super R, ? super Character, ? extends R> operation) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(operation, "operation");
        if (charSequence.length() == 0) {
            return C35378g0.m142517l(r11);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r11);
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            r11 = operation.invoke(Integer.valueOf(i11), r11, Character.valueOf(charSequence.charAt(i11)));
            arrayList.add(r11);
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: k7 */
    public static final char m150428k7(CharSequence charSequence, int i11, InterfaceC39210l<? super Integer, Character> defaultValue) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return (i11 < 0 || i11 >= charSequence.length()) ? defaultValue.invoke(Integer.valueOf(i11)).charValue() : charSequence.charAt(i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: k8 */
    public static final double m150429k8(CharSequence charSequence, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    /* renamed from: k9 */
    public static final char m150430k9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    @InterfaceC35063f
    /* renamed from: l7 */
    public static final Character m150431l7(CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150348O7(charSequence, i11);
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: l8 */
    public static final float m150432l8(CharSequence charSequence, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).floatValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    /* renamed from: l9 */
    public static final char m150433l9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Character chValueOf = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                if (z11) {
                    throw new IllegalArgumentException("Char sequence contains more than one matching element.");
                }
                chValueOf = Character.valueOf(cCharAt);
                z11 = true;
            }
        }
        if (!z11) {
            throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
        }
        C35645f0.m144274n(chValueOf, "null cannot be cast to non-null type kotlin.Char");
        return chValueOf.charValue();
    }

    @NotNull
    /* renamed from: m7 */
    public static final CharSequence m150434m7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
        }
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: m8 */
    public static final <R extends Comparable<? super R>> R m150435m8(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @Nullable
    /* renamed from: m9 */
    public static final Character m150436m9(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 1) {
            return Character.valueOf(charSequence.charAt(0));
        }
        return null;
    }

    @NotNull
    /* renamed from: n7 */
    public static final String m150437n7(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: n8 */
    public static final <R extends Comparable<? super R>> R m150438n8(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                R rInvoke2 = selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return rInvoke;
    }

    @Nullable
    /* renamed from: n9 */
    public static final Character m150439n9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        Character chValueOf = null;
        boolean z11 = false;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                if (z11) {
                    return null;
                }
                chValueOf = Character.valueOf(cCharAt);
                z11 = true;
            }
        }
        if (z11) {
            return chValueOf;
        }
        return null;
    }

    @NotNull
    /* renamed from: o7 */
    public static final CharSequence m150440o7(@NotNull CharSequence charSequence, @NotNull InterfaceC39214p<? super Integer, ? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
            i11++;
            i12 = i13;
        }
        return sb2;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: o8 */
    public static final Double m150441o8(CharSequence charSequence, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @NotNull
    /* renamed from: o9 */
    public static final CharSequence m150442o9(@NotNull CharSequence charSequence, @NotNull Iterable<Integer> indices) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(indices, "indices");
        int iM142570d0 = C35384i0.m142570d0(indices, 10);
        if (iM142570d0 == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(iM142570d0);
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            sb2.append(charSequence.charAt(it.next().intValue()));
        }
        return sb2;
    }

    @NotNull
    /* renamed from: p7 */
    public static final String m150443p7(@NotNull String str, @NotNull InterfaceC39214p<? super Integer, ? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        int i12 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
            i11++;
            i12 = i13;
        }
        return sb2.toString();
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: p8 */
    public static final Float m150444p8(CharSequence charSequence, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).floatValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @NotNull
    /* renamed from: p9 */
    public static final CharSequence m150445p9(@NotNull CharSequence charSequence, @NotNull C41568l indices) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? "" : C36680l0.m150091D5(charSequence, indices);
    }

    @NotNull
    /* renamed from: q7 */
    public static final <C extends Appendable> C m150446q7(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39214p<? super Integer, ? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            int i13 = i12 + 1;
            if (predicate.invoke(Integer.valueOf(i12), Character.valueOf(cCharAt)).booleanValue()) {
                destination.append(cCharAt);
            }
            i11++;
            i12 = i13;
        }
        return destination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: q8 */
    public static final <R> R m150447q8(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        Object obj = (R) selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @InterfaceC35063f
    /* renamed from: q9 */
    public static final String m150448q9(String str, Iterable<Integer> indices) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(indices, "indices");
        return m150442o9(str, indices).toString();
    }

    @NotNull
    /* renamed from: r7 */
    public static final CharSequence m150449r7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (!predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
        }
        return sb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: r8 */
    public static final <R> R m150450r8(CharSequence charSequence, Comparator<? super R> comparator, InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        Object obj = (R) selector.invoke(Character.valueOf(charSequence.charAt(0)));
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                Object obj2 = (R) selector.invoke(Character.valueOf(charSequence.charAt(i11)));
                if (comparator.compare(obj, obj2) < 0) {
                    obj = (R) obj2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return (R) obj;
    }

    @NotNull
    /* renamed from: r9 */
    public static final String m150451r9(@NotNull String str, @NotNull C41568l indices) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(indices, "indices");
        return indices.isEmpty() ? "" : C36680l0.m150103H5(str, indices);
    }

    @NotNull
    /* renamed from: s7 */
    public static final String m150452s7(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (!predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: s8 */
    public static final Character m150453s8(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (C35645f0.m144280t(cCharAt, cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: s9 */
    public static final int m150454s9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Integer> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            iIntValue += selector.invoke(Character.valueOf(charSequence.charAt(i11))).intValue();
        }
        return iIntValue;
    }

    @NotNull
    /* renamed from: t7 */
    public static final <C extends Appendable> C m150455t7(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (!predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                destination.append(cCharAt);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxOrThrow")
    /* renamed from: t8 */
    public static final char m150456t8(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (C35645f0.m144280t(cCharAt, cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    @InterfaceC35700o(message = "Use sumOf instead.", replaceWith = @InterfaceC36765z0(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC35703p(warningSince = "1.5")
    /* renamed from: t9 */
    public static final double m150457t9(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            dDoubleValue += selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @NotNull
    /* renamed from: u7 */
    public static final <C extends Appendable> C m150458u7(@NotNull CharSequence charSequence, @NotNull C destination, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) throws IOException {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(destination, "destination");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                destination.append(cCharAt);
            }
        }
        return destination;
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: u8 */
    public static final Character m150459u8(@NotNull CharSequence charSequence, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @InterfaceC38925j(name = "sumOfDouble")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: u9 */
    public static final double m150460u9(CharSequence charSequence, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            dDoubleValue += selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC35063f
    /* renamed from: v7 */
    public static final Character m150461v7(CharSequence charSequence, InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "maxWithOrThrow")
    /* renamed from: v8 */
    public static final char m150462v8(@NotNull CharSequence charSequence, @NotNull Comparator<? super Character> comparator) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i11);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return cCharAt;
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC38925j(name = "sumOfInt")
    @InterfaceC35063f
    /* renamed from: v9 */
    public static final int m150463v9(CharSequence charSequence, InterfaceC39210l<? super Character, Integer> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iIntValue = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            iIntValue += selector.invoke(Character.valueOf(charSequence.charAt(i11))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC35063f
    /* renamed from: w7 */
    public static final Character m150464w7(CharSequence charSequence, InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i11 = length - 1;
            char cCharAt = charSequence.charAt(length);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
            if (i11 < 0) {
                return null;
            }
            length = i11;
        }
    }

    @InterfaceC35332b1(version = "1.4")
    @Nullable
    /* renamed from: w8 */
    public static final <R extends Comparable<? super R>> Character m150465w8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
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

    @InterfaceC38925j(name = "sumOfLong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35063f
    /* renamed from: w9 */
    public static final long m150466w9(CharSequence charSequence, InterfaceC39210l<? super Character, Long> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jLongValue = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            jLongValue += selector.invoke(Character.valueOf(charSequence.charAt(i11))).longValue();
        }
        return jLongValue;
    }

    /* renamed from: x7 */
    public static final char m150467x7(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @InterfaceC35332b1(version = "1.7")
    @InterfaceC38925j(name = "minByOrThrow")
    /* renamed from: x8 */
    public static final <R extends Comparable<? super R>> char m150468x8(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, ? extends R> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        if (iM150080A3 != 0) {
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
        }
        return cCharAt;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC38925j(name = "sumOfUInt")
    @InterfaceC35063f
    /* renamed from: x9 */
    public static final int m150469x9(CharSequence charSequence, InterfaceC39210l<? super Character, C36649t1> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        int iM149667j = C36649t1.m149667j(0);
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            iM149667j = C36649t1.m149667j(iM149667j + selector.invoke(Character.valueOf(charSequence.charAt(i11))).m149692q0());
        }
        return iM149667j;
    }

    /* renamed from: y7 */
    public static final char m150470y7(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            char cCharAt = charSequence.charAt(i11);
            if (predicate.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return cCharAt;
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: y8 */
    public static final double m150471y8(CharSequence charSequence, InterfaceC39210l<? super Character, Double> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).doubleValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return dDoubleValue;
    }

    @InterfaceC38925j(name = "sumOfULong")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: y9 */
    public static final long m150472y9(CharSequence charSequence, InterfaceC39210l<? super Character, C36760x1> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        long jM150955j = C36760x1.m150955j(0L);
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            jM150955j = C36760x1.m150955j(jM150955j + selector.invoke(Character.valueOf(charSequence.charAt(i11))).m150980q0());
        }
        return jM150955j;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: z7 */
    public static final <R> R m150473z7(CharSequence charSequence, InterfaceC39210l<? super Character, ? extends R> transform) {
        R rInvoke;
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(transform, "transform");
        int i11 = 0;
        while (true) {
            if (i11 >= charSequence.length()) {
                rInvoke = null;
                break;
            }
            rInvoke = transform.invoke(Character.valueOf(charSequence.charAt(i11)));
            if (rInvoke != null) {
                break;
            }
            i11++;
        }
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the char sequence was transformed to a non-null value.");
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36586s0
    @InterfaceC35063f
    /* renamed from: z8 */
    public static final float m150474z8(CharSequence charSequence, InterfaceC39210l<? super Character, Float> selector) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(selector, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = selector.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int iM150080A3 = C36680l0.m150080A3(charSequence);
        int i11 = 1;
        if (1 <= iM150080A3) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, selector.invoke(Character.valueOf(charSequence.charAt(i11))).floatValue());
                if (i11 == iM150080A3) {
                    break;
                }
                i11++;
            }
        }
        return fFloatValue;
    }

    @NotNull
    /* renamed from: z9 */
    public static final CharSequence m150475z9(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 >= 0) {
            return charSequence.subSequence(0, C41577u.m168251B(i11, charSequence.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i11 + " is less than zero.").toString());
    }

    /* renamed from: Y9 */
    public static final Iterator m150390Y9(CharSequence charSequence) {
        return C36680l0.m150140U3(charSequence);
    }
}
