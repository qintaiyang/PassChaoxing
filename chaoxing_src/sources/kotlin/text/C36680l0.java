package kotlin.text;

import io.noties.markwon.ext.latex.C34207e;
import j50.InterfaceC35063f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35632j1;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36586s0;
import kotlin.InterfaceC36765z0;
import kotlin.Pair;
import kotlin.collections.AbstractC35372e0;
import kotlin.collections.C35340a0;
import kotlin.collections.C35378g0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p951t.C40111a;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41566j;
import y50.C41568l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1580:1\n78#1,22:1581\n112#1,5:1603\n129#1,5:1608\n78#1,22:1613\n106#1:1635\n78#1,22:1636\n112#1,5:1658\n123#1:1663\n112#1,5:1664\n129#1,5:1669\n140#1:1674\n129#1,5:1675\n78#1,22:1680\n112#1,5:1702\n129#1,5:1707\n1069#2,2:1712\n12717#3,2:1714\n12717#3,2:1716\n295#4,2:1718\n295#4,2:1720\n1563#4:1723\n1634#4,3:1724\n1563#4:1727\n1634#4,3:1728\n1#5:1722\n*S KotlinDebug\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n106#1:1581,22\n123#1:1603,5\n140#1:1608,5\n145#1:1613,22\n150#1:1635\n150#1:1636,22\n155#1:1658,5\n160#1:1663\n160#1:1664,5\n165#1:1669,5\n170#1:1674\n170#1:1675,5\n175#1:1680,22\n186#1:1702,5\n197#1:1707,5\n310#1:1712,2\n967#1:1714,2\n991#1:1716,2\n1030#1:1718,2\n1036#1:1720,2\n1401#1:1723\n1401#1:1724,3\n1427#1:1727\n1427#1:1728,3\n*E\n"})
/* renamed from: kotlin.text.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36680l0 extends C36670g0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.text.l0$a */
    public static final class a extends AbstractC35372e0 {

        /* renamed from: a */
        public int f136514a;

        /* renamed from: b */
        public final /* synthetic */ CharSequence f136515b;

        public a(CharSequence charSequence) {
            this.f136515b = charSequence;
        }

        @Override // kotlin.collections.AbstractC35372e0
        /* renamed from: c */
        public char mo142487c() {
            CharSequence charSequence = this.f136515b;
            int i11 = this.f136514a;
            this.f136514a = i11 + 1;
            return charSequence.charAt(i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f136514a < this.f136515b.length();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,731:1\n1487#2:732\n*E\n"})
    /* renamed from: kotlin.text.l0$b */
    public static final class b implements InterfaceC36625m<String> {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f136516a;

        public b(CharSequence charSequence) {
            this.f136516a = charSequence;
        }

        @Override // kotlin.sequences.InterfaceC36625m
        public Iterator<String> iterator() {
            return new C36679l(this.f136516a);
        }
    }

    /* renamed from: G3 */
    public static final int m150098G3(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12) {
        C41566j c41568l = !z12 ? new C41568l(C41577u.m168385u(i11, 0), C41577u.m168251B(i12, charSequence.length())) : C41577u.m168356k0(C41577u.m168251B(i11, m150080A3(charSequence)), C41577u.m168385u(i12, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM168203d = c41568l.m168203d();
            int iM168204h = c41568l.m168204h();
            int iM168205i = c41568l.m168205i();
            if ((iM168205i <= 0 || iM168203d > iM168204h) && (iM168205i >= 0 || iM168204h > iM168203d)) {
                return -1;
            }
            int i13 = iM168203d;
            while (true) {
                String str = (String) charSequence2;
                boolean z13 = z11;
                if (C36670g0.m149936s2(str, 0, (String) charSequence, i13, str.length(), z13)) {
                    return i13;
                }
                if (i13 == iM168204h) {
                    return -1;
                }
                i13 += iM168205i;
                z11 = z13;
            }
        } else {
            boolean z14 = z11;
            int iM168203d2 = c41568l.m168203d();
            int iM168204h2 = c41568l.m168204h();
            int iM168205i2 = c41568l.m168205i();
            if ((iM168205i2 <= 0 || iM168203d2 > iM168204h2) && (iM168205i2 >= 0 || iM168204h2 > iM168203d2)) {
                return -1;
            }
            int i14 = iM168203d2;
            while (true) {
                boolean z15 = z14;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z14 = z15;
                if (m150240v4(charSequence4, 0, charSequence3, i14, charSequence2.length(), z15)) {
                    return i14;
                }
                if (i14 == iM168204h2) {
                    return -1;
                }
                i14 += iM168205i2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* renamed from: v3 */
    public static final Pair<Integer, String> m150239v3(CharSequence charSequence, Collection<String> collection, int i11, boolean z11, boolean z12) {
        CharSequence charSequence2;
        Object next;
        boolean z13;
        Object next2;
        if (!z11 && collection.size() == 1) {
            String str = (String) C35411r0.m143337k5(collection);
            int iM150107J3 = !z12 ? m150107J3(charSequence, str, i11, false, 4, null) : m150152Y3(charSequence, str, i11, false, 4, null);
            if (iM150107J3 < 0) {
                return null;
            }
            return C35632j1.m144207a(Integer.valueOf(iM150107J3), str);
        }
        CharSequence charSequence3 = charSequence;
        C41566j c41568l = !z12 ? new C41568l(C41577u.m168385u(i11, 0), charSequence3.length()) : C41577u.m168356k0(C41577u.m168251B(i11, m150080A3(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM168203d = c41568l.m168203d();
            int iM168204h = c41568l.m168204h();
            int iM168205i = c41568l.m168205i();
            if ((iM168205i > 0 && iM168203d <= iM168204h) || (iM168205i < 0 && iM168204h <= iM168203d)) {
                int i12 = iM168203d;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z13 = z11;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z13 = z11;
                        if (C36670g0.m149936s2(str2, 0, (String) charSequence3, i12, str2.length(), z13)) {
                            break;
                        }
                        z11 = z13;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i12 == iM168204h) {
                            break;
                        }
                        i12 += iM168205i;
                        z11 = z13;
                    } else {
                        return C35632j1.m144207a(Integer.valueOf(i12), str3);
                    }
                }
            }
        } else {
            boolean z14 = z11;
            int iM168203d2 = c41568l.m168203d();
            int iM168204h2 = c41568l.m168204h();
            int iM168205i2 = c41568l.m168205i();
            if ((iM168205i2 > 0 && iM168203d2 <= iM168204h2) || (iM168205i2 < 0 && iM168204h2 <= iM168203d2)) {
                int i13 = iM168203d2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z15 = z14;
                        charSequence2 = charSequence3;
                        z14 = z15;
                        if (m150240v4(str4, 0, charSequence2, i13, str4.length(), z15)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i13 == iM168204h2) {
                            break;
                        }
                        i13 += iM168205i2;
                        charSequence3 = charSequence2;
                    } else {
                        return C35632j1.m144207a(Integer.valueOf(i13), str5);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: A3 */
    public static int m150080A3(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    @InterfaceC35063f
    /* renamed from: A4 */
    public static final String m150081A4(String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        return m150249y4(str, i11, i12).toString();
    }

    /* renamed from: A5 */
    public static /* synthetic */ boolean m150082A5(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150247x5(charSequence, c11, z11);
    }

    /* renamed from: B3 */
    public static final boolean m150083B3(@NotNull CharSequence charSequence, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        return i11 >= 0 && i11 <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i11)) && Character.isLowSurrogate(charSequence.charAt(i11 + 1));
    }

    @InterfaceC35063f
    /* renamed from: B4 */
    public static final String m150084B4(String str, C41568l range) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(range, "range");
        return m150252z4(str, range).toString();
    }

    /* renamed from: B5 */
    public static /* synthetic */ boolean m150085B5(CharSequence charSequence, CharSequence charSequence2, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150250y5(charSequence, charSequence2, i11, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: C3 */
    public static final <C extends CharSequence & R, R> R m150086C3(C c11, InterfaceC39199a<? extends R> defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return m150122O3(c11) ? defaultValue.invoke() : c11;
    }

    @NotNull
    /* renamed from: C4 */
    public static final CharSequence m150087C4(@NotNull CharSequence charSequence, @NotNull CharSequence suffix) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        return m150233t3(charSequence, suffix, false, 2, null) ? charSequence.subSequence(0, charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    /* renamed from: C5 */
    public static /* synthetic */ boolean m150088C5(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150253z5(charSequence, charSequence2, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: D3 */
    public static final <C extends CharSequence & R, R> R m150089D3(C c11, InterfaceC39199a<? extends R> defaultValue) {
        C35645f0.m144276p(defaultValue, "defaultValue");
        return c11.length() == 0 ? defaultValue.invoke() : c11;
    }

    @NotNull
    /* renamed from: D4 */
    public static String m150090D4(@NotNull String str, @NotNull CharSequence suffix) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        if (!m150233t3(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: D5 */
    public static final CharSequence m150091D5(@NotNull CharSequence charSequence, @NotNull C41568l range) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1);
    }

    /* renamed from: E3 */
    public static final int m150092E3(@NotNull CharSequence charSequence, char c11, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? m150113L3(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).indexOf(c11, i11);
    }

    @NotNull
    /* renamed from: E4 */
    public static final CharSequence m150093E4(@NotNull CharSequence charSequence, @NotNull CharSequence delimiter) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        return m150096F4(charSequence, delimiter, delimiter);
    }

    @InterfaceC35700o(message = "Use parameters named startIndex and endIndex.", replaceWith = @InterfaceC36765z0(expression = "subSequence(startIndex = start, endIndex = end)", imports = {}))
    @InterfaceC35063f
    /* renamed from: E5 */
    public static final CharSequence m150094E5(String str, int i11, int i12) {
        C35645f0.m144276p(str, "<this>");
        return str.subSequence(i11, i12);
    }

    /* renamed from: F3 */
    public static final int m150095F3(@NotNull CharSequence charSequence, @NotNull String string, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(string, "string");
        return (z11 || !(charSequence instanceof String)) ? m150101H3(charSequence, string, i11, charSequence.length(), z11, false, 16, null) : ((String) charSequence).indexOf(string, i11);
    }

    @NotNull
    /* renamed from: F4 */
    public static final CharSequence m150096F4(@NotNull CharSequence charSequence, @NotNull CharSequence prefix, @NotNull CharSequence suffix) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(suffix, "suffix");
        return (charSequence.length() >= prefix.length() + suffix.length() && m150088C5(charSequence, prefix, false, 2, null) && m150233t3(charSequence, suffix, false, 2, null)) ? charSequence.subSequence(prefix.length(), charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC35063f
    /* renamed from: F5 */
    public static final String m150097F5(CharSequence charSequence, int i11, int i12) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.subSequence(i11, i12).toString();
    }

    @NotNull
    /* renamed from: G4 */
    public static String m150099G4(@NotNull String str, @NotNull CharSequence delimiter) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        return m150102H4(str, delimiter, delimiter);
    }

    @NotNull
    /* renamed from: G5 */
    public static final String m150100G5(@NotNull CharSequence charSequence, @NotNull C41568l range) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    /* renamed from: H3 */
    public static /* synthetic */ int m150101H3(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z11, boolean z12, int i13, Object obj) {
        return m150098G3(charSequence, charSequence2, i11, i12, z11, (i13 & 16) != 0 ? false : z12);
    }

    @NotNull
    /* renamed from: H4 */
    public static final String m150102H4(@NotNull String str, @NotNull CharSequence prefix, @NotNull CharSequence suffix) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        C35645f0.m144276p(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !m150088C5(str, prefix, false, 2, null) || !m150233t3(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    /* renamed from: H5 */
    public static final String m150103H5(@NotNull String str, @NotNull C41568l range) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(range, "range");
        String strSubstring = str.substring(range.getStart().intValue(), range.getEndInclusive().intValue() + 1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: I3 */
    public static /* synthetic */ int m150104I3(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150092E3(charSequence, c11, i11, z11);
    }

    @InterfaceC35063f
    /* renamed from: I4 */
    public static final String m150105I4(CharSequence charSequence, Regex regex, String replacement) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        C35645f0.m144276p(replacement, "replacement");
        return regex.replace(charSequence, replacement);
    }

    /* renamed from: I5 */
    public static /* synthetic */ String m150106I5(CharSequence charSequence, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i12 = charSequence.length();
        }
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.subSequence(i11, i12).toString();
    }

    /* renamed from: J3 */
    public static /* synthetic */ int m150107J3(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150095F3(charSequence, str, i11, z11);
    }

    @InterfaceC35063f
    /* renamed from: J4 */
    public static final String m150108J4(CharSequence charSequence, Regex regex, InterfaceC39210l<? super InterfaceC36687p, ? extends CharSequence> transform) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        C35645f0.m144276p(transform, "transform");
        return regex.replace(charSequence, transform);
    }

    @NotNull
    /* renamed from: J5 */
    public static final String m150109J5(@NotNull String str, char c11, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150104I3 = m150104I3(str, c11, 0, false, 6, null);
        if (iM150104I3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM150104I3 + 1, str.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: K3 */
    public static final int m150110K3(@NotNull CharSequence charSequence, @NotNull Collection<String> strings, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(strings, "strings");
        Pair<Integer, String> pairM150239v3 = m150239v3(charSequence, strings, i11, z11, false);
        if (pairM150239v3 != null) {
            return pairM150239v3.getFirst().intValue();
        }
        return -1;
    }

    @NotNull
    /* renamed from: K4 */
    public static final String m150111K4(@NotNull String str, char c11, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150104I3 = m150104I3(str, c11, 0, false, 6, null);
        return iM150104I3 == -1 ? missingDelimiterValue : m150171d5(str, iM150104I3 + 1, str.length(), replacement).toString();
    }

    @NotNull
    /* renamed from: K5 */
    public static String m150112K5(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150107J3 = m150107J3(str, delimiter, 0, false, 6, null);
        if (iM150107J3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM150107J3 + delimiter.length(), str.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: L3 */
    public static final int m150113L3(@NotNull CharSequence charSequence, @NotNull char[] chars, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C35340a0.m141797gt(chars), i11);
        }
        int iM168385u = C41577u.m168385u(i11, 0);
        int iM150080A3 = m150080A3(charSequence);
        if (iM168385u > iM150080A3) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iM168385u);
            for (char c11 : chars) {
                if (C36663d.m149784J(c11, cCharAt, z11)) {
                    return iM168385u;
                }
            }
            if (iM168385u == iM150080A3) {
                return -1;
            }
            iM168385u++;
        }
    }

    @NotNull
    /* renamed from: L4 */
    public static final String m150114L4(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150107J3 = m150107J3(str, delimiter, 0, false, 6, null);
        return iM150107J3 == -1 ? missingDelimiterValue : m150171d5(str, iM150107J3 + delimiter.length(), str.length(), replacement).toString();
    }

    /* renamed from: L5 */
    public static /* synthetic */ String m150115L5(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return m150109J5(str, c11, str2);
    }

    /* renamed from: M3 */
    public static /* synthetic */ int m150116M3(CharSequence charSequence, Collection collection, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150110K3(charSequence, collection, i11, z11);
    }

    /* renamed from: M4 */
    public static /* synthetic */ String m150117M4(String str, char c11, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = str;
        }
        return m150111K4(str, c11, str2, str3);
    }

    /* renamed from: M5 */
    public static /* synthetic */ String m150118M5(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return m150112K5(str, str2, str3);
    }

    /* renamed from: N3 */
    public static /* synthetic */ int m150119N3(CharSequence charSequence, char[] cArr, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150113L3(charSequence, cArr, i11, z11);
    }

    /* renamed from: N4 */
    public static /* synthetic */ String m150120N4(String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str4 = str;
        }
        return m150114L4(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: N5 */
    public static String m150121N5(@NotNull String str, char c11, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150149X3 = m150149X3(str, c11, 0, false, 6, null);
        if (iM150149X3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM150149X3 + 1, str.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: O3 */
    public static boolean m150122O3(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!C36661c.m149728r(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: O4 */
    public static final String m150123O4(@NotNull String str, char c11, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150149X3 = m150149X3(str, c11, 0, false, 6, null);
        return iM150149X3 == -1 ? missingDelimiterValue : m150171d5(str, iM150149X3 + 1, str.length(), replacement).toString();
    }

    @NotNull
    /* renamed from: O5 */
    public static final String m150124O5(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150152Y3 = m150152Y3(str, delimiter, 0, false, 6, null);
        if (iM150152Y3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM150152Y3 + delimiter.length(), str.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35063f
    /* renamed from: P3 */
    public static final boolean m150125P3(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    @NotNull
    /* renamed from: P4 */
    public static final String m150126P4(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150152Y3 = m150152Y3(str, delimiter, 0, false, 6, null);
        return iM150152Y3 == -1 ? missingDelimiterValue : m150171d5(str, iM150152Y3 + delimiter.length(), str.length(), replacement).toString();
    }

    /* renamed from: P5 */
    public static /* synthetic */ String m150127P5(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return m150121N5(str, c11, str2);
    }

    @InterfaceC35063f
    /* renamed from: Q3 */
    public static final boolean m150128Q3(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return !m150122O3(charSequence);
    }

    /* renamed from: Q4 */
    public static /* synthetic */ String m150129Q4(String str, char c11, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = str;
        }
        return m150123O4(str, c11, str2, str3);
    }

    /* renamed from: Q5 */
    public static /* synthetic */ String m150130Q5(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return m150124O5(str, str2, str3);
    }

    @InterfaceC35063f
    /* renamed from: R3 */
    public static final boolean m150131R3(CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() > 0;
    }

    /* renamed from: R4 */
    public static /* synthetic */ String m150132R4(String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str4 = str;
        }
        return m150126P4(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: R5 */
    public static final String m150133R5(@NotNull String str, char c11, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150104I3 = m150104I3(str, c11, 0, false, 6, null);
        if (iM150104I3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM150104I3);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35063f
    /* renamed from: S3 */
    public static final boolean m150134S3(CharSequence charSequence) {
        return charSequence == null || m150122O3(charSequence);
    }

    @NotNull
    /* renamed from: S4 */
    public static final String m150135S4(@NotNull String str, char c11, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150104I3 = m150104I3(str, c11, 0, false, 6, null);
        return iM150104I3 == -1 ? missingDelimiterValue : m150171d5(str, 0, iM150104I3, replacement).toString();
    }

    @NotNull
    /* renamed from: S5 */
    public static final String m150136S5(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150107J3 = m150107J3(str, delimiter, 0, false, 6, null);
        if (iM150107J3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM150107J3);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC35063f
    /* renamed from: T3 */
    public static final boolean m150137T3(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @NotNull
    /* renamed from: T4 */
    public static final String m150138T4(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150107J3 = m150107J3(str, delimiter, 0, false, 6, null);
        return iM150107J3 == -1 ? missingDelimiterValue : m150171d5(str, 0, iM150107J3, replacement).toString();
    }

    /* renamed from: T5 */
    public static /* synthetic */ String m150139T5(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return m150133R5(str, c11, str2);
    }

    @NotNull
    /* renamed from: U3 */
    public static final AbstractC35372e0 m150140U3(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return new a(charSequence);
    }

    /* renamed from: U4 */
    public static /* synthetic */ String m150141U4(String str, char c11, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = str;
        }
        return m150135S4(str, c11, str2, str3);
    }

    /* renamed from: U5 */
    public static /* synthetic */ String m150142U5(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return m150136S5(str, str2, str3);
    }

    /* renamed from: V3 */
    public static final int m150143V3(@NotNull CharSequence charSequence, char c11, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return (z11 || !(charSequence instanceof String)) ? m150158a4(charSequence, new char[]{c11}, i11, z11) : ((String) charSequence).lastIndexOf(c11, i11);
    }

    /* renamed from: V4 */
    public static /* synthetic */ String m150144V4(String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str4 = str;
        }
        return m150138T4(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: V5 */
    public static final String m150145V5(@NotNull String str, char c11, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150149X3 = m150149X3(str, c11, 0, false, 6, null);
        if (iM150149X3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM150149X3);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: W3 */
    public static final int m150146W3(@NotNull CharSequence charSequence, @NotNull String string, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(string, "string");
        return (z11 || !(charSequence instanceof String)) ? m150098G3(charSequence, string, i11, 0, z11, true) : ((String) charSequence).lastIndexOf(string, i11);
    }

    @NotNull
    /* renamed from: W4 */
    public static final String m150147W4(@NotNull String str, char c11, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150149X3 = m150149X3(str, c11, 0, false, 6, null);
        return iM150149X3 == -1 ? missingDelimiterValue : m150171d5(str, 0, iM150149X3, replacement).toString();
    }

    @NotNull
    /* renamed from: W5 */
    public static String m150148W5(@NotNull String str, @NotNull String delimiter, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150152Y3 = m150152Y3(str, delimiter, 0, false, 6, null);
        if (iM150152Y3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM150152Y3);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: X3 */
    public static /* synthetic */ int m150149X3(CharSequence charSequence, char c11, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = m150080A3(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150143V3(charSequence, c11, i11, z11);
    }

    @NotNull
    /* renamed from: X4 */
    public static final String m150150X4(@NotNull String str, @NotNull String delimiter, @NotNull String replacement, @NotNull String missingDelimiterValue) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(delimiter, "delimiter");
        C35645f0.m144276p(replacement, "replacement");
        C35645f0.m144276p(missingDelimiterValue, "missingDelimiterValue");
        int iM150152Y3 = m150152Y3(str, delimiter, 0, false, 6, null);
        return iM150152Y3 == -1 ? missingDelimiterValue : m150171d5(str, 0, iM150152Y3, replacement).toString();
    }

    /* renamed from: X5 */
    public static /* synthetic */ String m150151X5(String str, char c11, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = str;
        }
        return m150145V5(str, c11, str2);
    }

    /* renamed from: Y3 */
    public static /* synthetic */ int m150152Y3(CharSequence charSequence, String str, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = m150080A3(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150146W3(charSequence, str, i11, z11);
    }

    /* renamed from: Y4 */
    public static /* synthetic */ String m150153Y4(String str, char c11, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = str;
        }
        return m150147W4(str, c11, str2, str3);
    }

    /* renamed from: Y5 */
    public static /* synthetic */ String m150154Y5(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str3 = str;
        }
        return m150148W5(str, str2, str3);
    }

    /* renamed from: Z3 */
    public static final int m150155Z3(@NotNull CharSequence charSequence, @NotNull Collection<String> strings, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(strings, "strings");
        Pair<Integer, String> pairM150239v3 = m150239v3(charSequence, strings, i11, z11, true);
        if (pairM150239v3 != null) {
            return pairM150239v3.getFirst().intValue();
        }
        return -1;
    }

    /* renamed from: Z4 */
    public static /* synthetic */ String m150156Z4(String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str4 = str;
        }
        return m150150X4(str, str2, str3, str4);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: Z5 */
    public static final boolean m150157Z5(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        if (C35645f0.m144267g(str, C40111a.f146200j)) {
            return true;
        }
        if (C35645f0.m144267g(str, "false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    /* renamed from: a4 */
    public static final int m150158a4(@NotNull CharSequence charSequence, @NotNull char[] chars, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(chars, "chars");
        if (!z11 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C35340a0.m141797gt(chars), i11);
        }
        for (int iM168251B = C41577u.m168251B(i11, m150080A3(charSequence)); -1 < iM168251B; iM168251B--) {
            char cCharAt = charSequence.charAt(iM168251B);
            for (char c11 : chars) {
                if (C36663d.m149784J(c11, cCharAt, z11)) {
                    return iM168251B;
                }
            }
        }
        return -1;
    }

    @InterfaceC35063f
    /* renamed from: a5 */
    public static final String m150159a5(CharSequence charSequence, Regex regex, String replacement) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        C35645f0.m144276p(replacement, "replacement");
        return regex.replaceFirst(charSequence, replacement);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: a6 */
    public static final Boolean m150160a6(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        if (C35645f0.m144267g(str, C40111a.f146200j)) {
            return Boolean.TRUE;
        }
        if (C35645f0.m144267g(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: b4 */
    public static /* synthetic */ int m150162b4(CharSequence charSequence, Collection collection, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = m150080A3(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150155Z3(charSequence, collection, i11, z11);
    }

    @InterfaceC38925j(name = "replaceFirstCharWithChar")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: b5 */
    public static final String m150163b5(String str, InterfaceC39210l<? super Character, Character> transform) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(transform, "transform");
        if (str.length() <= 0) {
            return str;
        }
        char cCharValue = transform.invoke(Character.valueOf(str.charAt(0))).charValue();
        String strSubstring = str.substring(1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return cCharValue + strSubstring;
    }

    @NotNull
    /* renamed from: b6 */
    public static CharSequence m150164b6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zM149728r = C36661c.m149728r(charSequence.charAt(!z11 ? i11 : length));
            if (z11) {
                if (!zM149728r) {
                    break;
                }
                length--;
            } else if (zM149728r) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    /* renamed from: c4 */
    public static /* synthetic */ int m150166c4(CharSequence charSequence, char[] cArr, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = m150080A3(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150158a4(charSequence, cArr, i11, z11);
    }

    @InterfaceC38925j(name = "replaceFirstCharWithCharSequence")
    @InterfaceC36586s0
    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: c5 */
    public static final String m150167c5(String str, InterfaceC39210l<? super Character, ? extends CharSequence> transform) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(transform, "transform");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) transform.invoke(Character.valueOf(str.charAt(0))));
        String strSubstring = str.substring(1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @NotNull
    /* renamed from: c6 */
    public static final CharSequence m150168c6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zBooleanValue = predicate.invoke(Character.valueOf(charSequence.charAt(!z11 ? i11 : length))).booleanValue();
            if (z11) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    @NotNull
    /* renamed from: d4 */
    public static final InterfaceC36625m<String> m150170d4(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return new b(charSequence);
    }

    @NotNull
    /* renamed from: d5 */
    public static final CharSequence m150171d5(@NotNull CharSequence charSequence, int i11, int i12, @NotNull CharSequence replacement) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        if (i12 >= i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i11);
            C35645f0.m144275o(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i12, charSequence.length());
            C35645f0.m144275o(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i12 + ") is less than start index (" + i11 + ").");
    }

    @NotNull
    /* renamed from: d6 */
    public static final CharSequence m150172d6(@NotNull CharSequence charSequence, @NotNull char... chars) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = charSequence.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zM142285w8 = C35340a0.m142285w8(chars, charSequence.charAt(!z11 ? i11 : length));
            if (z11) {
                if (!zM142285w8) {
                    break;
                }
                length--;
            } else if (zM142285w8) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return charSequence.subSequence(i11, length + 1);
    }

    @NotNull
    /* renamed from: e4 */
    public static List<String> m150174e4(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return SequencesKt___SequencesKt.m149335I3(m150170d4(charSequence));
    }

    @NotNull
    /* renamed from: e5 */
    public static final CharSequence m150175e5(@NotNull CharSequence charSequence, @NotNull C41568l range, @NotNull CharSequence replacement) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(range, "range");
        C35645f0.m144276p(replacement, "replacement");
        return m150171d5(charSequence, range.getStart().intValue(), range.getEndInclusive().intValue() + 1, replacement);
    }

    @InterfaceC35063f
    /* renamed from: e6 */
    public static final String m150176e6(String str) {
        C35645f0.m144276p(str, "<this>");
        return m150164b6(str).toString();
    }

    @NotNull
    /* renamed from: f3 */
    public static final String m150177f3(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        int iMin = Math.min(charSequence.length(), other.length());
        int i11 = 0;
        while (i11 < iMin && C36663d.m149784J(charSequence.charAt(i11), other.charAt(i11), z11)) {
            i11++;
        }
        int i12 = i11 - 1;
        if (m150083B3(charSequence, i12) || m150083B3(other, i12)) {
            i11--;
        }
        return charSequence.subSequence(0, i11).toString();
    }

    @InterfaceC35063f
    /* renamed from: f4 */
    public static final boolean m150178f4(CharSequence charSequence, Regex regex) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.matches(charSequence);
    }

    @InterfaceC35063f
    /* renamed from: f5 */
    public static final String m150179f5(String str, int i11, int i12, CharSequence replacement) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(replacement, "replacement");
        return m150171d5(str, i11, i12, replacement).toString();
    }

    @NotNull
    /* renamed from: f6 */
    public static final String m150180f6(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = str.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zBooleanValue = predicate.invoke(Character.valueOf(str.charAt(!z11 ? i11 : length))).booleanValue();
            if (z11) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }

    /* renamed from: g3 */
    public static /* synthetic */ String m150181g3(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150177f3(charSequence, charSequence2, z11);
    }

    @InterfaceC35063f
    /* renamed from: g4 */
    public static final String m150182g4(String str) {
        return str == null ? "" : str;
    }

    @InterfaceC35063f
    /* renamed from: g5 */
    public static final String m150183g5(String str, C41568l range, CharSequence replacement) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(range, "range");
        C35645f0.m144276p(replacement, "replacement");
        return m150175e5(str, range, replacement).toString();
    }

    @NotNull
    /* renamed from: g6 */
    public static String m150184g6(@NotNull String str, @NotNull char... chars) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = str.length() - 1;
        int i11 = 0;
        boolean z11 = false;
        while (i11 <= length) {
            boolean zM142285w8 = C35340a0.m142285w8(chars, str.charAt(!z11 ? i11 : length));
            if (z11) {
                if (!zM142285w8) {
                    break;
                }
                length--;
            } else if (zM142285w8) {
                i11++;
            } else {
                z11 = true;
            }
        }
        return str.subSequence(i11, length + 1).toString();
    }

    @NotNull
    /* renamed from: h3 */
    public static final String m150185h3(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        int length = charSequence.length();
        int iMin = Math.min(length, other.length());
        int i11 = 0;
        while (i11 < iMin && C36663d.m149784J(charSequence.charAt((length - i11) - 1), other.charAt((r1 - i11) - 1), z11)) {
            i11++;
        }
        if (m150083B3(charSequence, (length - i11) - 1) || m150083B3(other, (r1 - i11) - 1)) {
            i11--;
        }
        return charSequence.subSequence(length - i11, length).toString();
    }

    @NotNull
    /* renamed from: h4 */
    public static final CharSequence m150186h4(@NotNull CharSequence charSequence, int i11, char c11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException("Desired length " + i11 + " is less than zero.");
        }
        if (i11 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i11);
        sb2.append(charSequence);
        int length = i11 - charSequence.length();
        int i12 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c11);
                if (i12 == length) {
                    break;
                }
                i12++;
            }
        }
        return sb2;
    }

    /* renamed from: h5 */
    public static final void m150187h5(int i11) {
        if (i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i11).toString());
    }

    @NotNull
    /* renamed from: h6 */
    public static final CharSequence m150188h6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i11 = length - 1;
            if (!C36661c.m149728r(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i11 < 0) {
                return "";
            }
            length = i11;
        }
    }

    /* renamed from: i3 */
    public static /* synthetic */ String m150189i3(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150185h3(charSequence, charSequence2, z11);
    }

    @NotNull
    /* renamed from: i4 */
    public static final String m150190i4(@NotNull String str, int i11, char c11) {
        C35645f0.m144276p(str, "<this>");
        return m150186h4(str, i11, c11).toString();
    }

    @InterfaceC35063f
    /* renamed from: i5 */
    public static final List<String> m150191i5(CharSequence charSequence, Regex regex, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.split(charSequence, i11);
    }

    @NotNull
    /* renamed from: i6 */
    public static final CharSequence m150192i6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i11 = length - 1;
            if (!predicate.invoke(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i11 < 0) {
                return "";
            }
            length = i11;
        }
    }

    /* renamed from: j3 */
    public static final boolean m150193j3(@NotNull CharSequence charSequence, char c11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return m150104I3(charSequence, c11, 0, z11, 2, null) >= 0;
    }

    /* renamed from: j4 */
    public static /* synthetic */ CharSequence m150194j4(CharSequence charSequence, int i11, char c11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            c11 = C34207e.f129636e;
        }
        return m150186h4(charSequence, i11, c11);
    }

    @NotNull
    /* renamed from: j5 */
    public static final List<String> m150195j5(@NotNull CharSequence charSequence, @NotNull char[] delimiters, boolean z11, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m150203l5(charSequence, String.valueOf(delimiters[0]), z11, i11);
        }
        Iterable iterableM149447l0 = SequencesKt___SequencesKt.m149447l0(m150226r4(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterableM149447l0, 10));
        Iterator it = iterableM149447l0.iterator();
        while (it.hasNext()) {
            arrayList.add(m150100G5(charSequence, (C41568l) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: j6 */
    public static final CharSequence m150196j6(@NotNull CharSequence charSequence, @NotNull char... chars) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i11 = length - 1;
            if (!C35340a0.m142285w8(chars, charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i11 < 0) {
                return "";
            }
            length = i11;
        }
    }

    /* renamed from: k3 */
    public static boolean m150197k3(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        return other instanceof String ? m150107J3(charSequence, (String) other, 0, z11, 2, null) >= 0 : m150101H3(charSequence, other, 0, charSequence.length(), z11, false, 16, null) >= 0;
    }

    /* renamed from: k4 */
    public static /* synthetic */ String m150198k4(String str, int i11, char c11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            c11 = C34207e.f129636e;
        }
        return m150190i4(str, i11, c11);
    }

    @NotNull
    /* renamed from: k5 */
    public static final List<String> m150199k5(@NotNull CharSequence charSequence, @NotNull String[] delimiters, boolean z11, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m150203l5(charSequence, str, z11, i11);
            }
        }
        Iterable iterableM149447l0 = SequencesKt___SequencesKt.m149447l0(m150230s4(charSequence, delimiters, 0, z11, i11, 2, null));
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(iterableM149447l0, 10));
        Iterator it = iterableM149447l0.iterator();
        while (it.hasNext()) {
            arrayList.add(m150100G5(charSequence, (C41568l) it.next()));
        }
        return arrayList;
    }

    @InterfaceC35063f
    /* renamed from: k6 */
    public static final String m150200k6(String str) {
        C35645f0.m144276p(str, "<this>");
        return m150188h6(str).toString();
    }

    @InterfaceC35063f
    /* renamed from: l3 */
    public static final boolean m150201l3(CharSequence charSequence, Regex regex) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.containsMatchIn(charSequence);
    }

    @NotNull
    /* renamed from: l4 */
    public static final CharSequence m150202l4(@NotNull CharSequence charSequence, int i11, char c11) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException("Desired length " + i11 + " is less than zero.");
        }
        if (i11 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i11);
        int length = i11 - charSequence.length();
        int i12 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c11);
                if (i12 == length) {
                    break;
                }
                i12++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    @NotNull
    /* renamed from: l6 */
    public static final String m150204l6(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        CharSequence charSequenceSubSequence;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (!predicate.invoke(Character.valueOf(str.charAt(length))).booleanValue()) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    /* renamed from: m3 */
    public static /* synthetic */ boolean m150205m3(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150193j3(charSequence, c11, z11);
    }

    @NotNull
    /* renamed from: m4 */
    public static String m150206m4(@NotNull String str, int i11, char c11) {
        C35645f0.m144276p(str, "<this>");
        return m150202l4(str, i11, c11).toString();
    }

    /* renamed from: m5 */
    public static /* synthetic */ List m150207m5(CharSequence charSequence, Regex regex, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.split(charSequence, i11);
    }

    @NotNull
    /* renamed from: m6 */
    public static final String m150208m6(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (!C35340a0.m142285w8(chars, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    /* renamed from: n3 */
    public static /* synthetic */ boolean m150209n3(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150197k3(charSequence, charSequence2, z11);
    }

    /* renamed from: n4 */
    public static /* synthetic */ CharSequence m150210n4(CharSequence charSequence, int i11, char c11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            c11 = C34207e.f129636e;
        }
        return m150202l4(charSequence, i11, c11);
    }

    /* renamed from: n5 */
    public static /* synthetic */ List m150211n5(CharSequence charSequence, char[] cArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m150195j5(charSequence, cArr, z11, i11);
    }

    @NotNull
    /* renamed from: n6 */
    public static final CharSequence m150212n6(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!C36661c.m149728r(charSequence.charAt(i11))) {
                return charSequence.subSequence(i11, charSequence.length());
            }
        }
        return "";
    }

    /* renamed from: o3 */
    public static final boolean m150213o3(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return C36670g0.m149920c2((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!C36663d.m149784J(charSequence.charAt(i11), charSequence2.charAt(i11), true)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o4 */
    public static /* synthetic */ String m150214o4(String str, int i11, char c11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            c11 = C34207e.f129636e;
        }
        return m150206m4(str, i11, c11);
    }

    /* renamed from: o5 */
    public static /* synthetic */ List m150215o5(CharSequence charSequence, String[] strArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m150199k5(charSequence, strArr, z11, i11);
    }

    @NotNull
    /* renamed from: o6 */
    public static final CharSequence m150216o6(@NotNull CharSequence charSequence, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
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

    /* renamed from: p3 */
    public static final boolean m150217p3(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return C35645f0.m144267g(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (charSequence.charAt(i11) != charSequence2.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC35332b1(version = "1.6")
    @InterfaceC35063f
    /* renamed from: p5 */
    public static final InterfaceC36625m<String> m150219p5(CharSequence charSequence, Regex regex, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.splitToSequence(charSequence, i11);
    }

    @NotNull
    /* renamed from: p6 */
    public static final CharSequence m150220p6(@NotNull CharSequence charSequence, @NotNull char... chars) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!C35340a0.m142285w8(chars, charSequence.charAt(i11))) {
                return charSequence.subSequence(i11, charSequence.length());
            }
        }
        return "";
    }

    /* renamed from: q3 */
    public static final boolean m150221q3(@NotNull CharSequence charSequence, char c11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() > 0 && C36663d.m149784J(charSequence.charAt(m150080A3(charSequence)), c11, z11);
    }

    @NotNull
    /* renamed from: q5 */
    public static final InterfaceC36625m<String> m150223q5(@NotNull final CharSequence charSequence, @NotNull char[] delimiters, boolean z11, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(delimiters, "delimiters");
        return SequencesKt___SequencesKt.m149353N1(m150226r4(charSequence, delimiters, 0, z11, i11, 2, null), new InterfaceC39210l() { // from class: kotlin.text.h0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36680l0.m150244w5(charSequence, (C41568l) obj);
            }
        });
    }

    @InterfaceC35063f
    /* renamed from: q6 */
    public static final String m150224q6(String str) {
        C35645f0.m144276p(str, "<this>");
        return m150212n6(str).toString();
    }

    /* renamed from: r3 */
    public static final boolean m150225r3(@NotNull CharSequence charSequence, @NotNull CharSequence suffix, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        return (!z11 && (charSequence instanceof String) && (suffix instanceof String)) ? C36670g0.m149919b2((String) charSequence, (String) suffix, false, 2, null) : m150240v4(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z11);
    }

    /* renamed from: r4 */
    public static /* synthetic */ InterfaceC36625m m150226r4(CharSequence charSequence, char[] cArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return m150218p4(charSequence, cArr, i11, z11, i12);
    }

    @NotNull
    /* renamed from: r5 */
    public static final InterfaceC36625m<String> m150227r5(@NotNull final CharSequence charSequence, @NotNull String[] delimiters, boolean z11, int i11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(delimiters, "delimiters");
        return SequencesKt___SequencesKt.m149353N1(m150230s4(charSequence, delimiters, 0, z11, i11, 2, null), new InterfaceC39210l() { // from class: kotlin.text.k0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36680l0.m150241v5(charSequence, (C41568l) obj);
            }
        });
    }

    @NotNull
    /* renamed from: r6 */
    public static final String m150228r6(@NotNull String str, @NotNull InterfaceC39210l<? super Character, Boolean> predicate) {
        CharSequence charSequenceSubSequence;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(predicate, "predicate");
        int length = str.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!predicate.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(i11, str.length());
                break;
            }
            i11++;
        }
        return charSequenceSubSequence.toString();
    }

    /* renamed from: s3 */
    public static /* synthetic */ boolean m150229s3(CharSequence charSequence, char c11, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150221q3(charSequence, c11, z11);
    }

    /* renamed from: s4 */
    public static /* synthetic */ InterfaceC36625m m150230s4(CharSequence charSequence, String[] strArr, int i11, boolean z11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            z11 = false;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return m150222q4(charSequence, strArr, i11, z11, i12);
    }

    /* renamed from: s5 */
    public static /* synthetic */ InterfaceC36625m m150231s5(CharSequence charSequence, Regex regex, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(regex, "regex");
        return regex.splitToSequence(charSequence, i11);
    }

    @NotNull
    /* renamed from: s6 */
    public static final String m150232s6(@NotNull String str, @NotNull char... chars) {
        CharSequence charSequenceSubSequence;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(chars, "chars");
        int length = str.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!C35340a0.m142285w8(chars, str.charAt(i11))) {
                charSequenceSubSequence = str.subSequence(i11, str.length());
                break;
            }
            i11++;
        }
        return charSequenceSubSequence.toString();
    }

    /* renamed from: t3 */
    public static /* synthetic */ boolean m150233t3(CharSequence charSequence, CharSequence charSequence2, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m150225r3(charSequence, charSequence2, z11);
    }

    /* renamed from: t4 */
    public static final Pair m150234t4(char[] cArr, boolean z11, CharSequence DelimitedRangesSequence, int i11) {
        C35645f0.m144276p(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iM150113L3 = m150113L3(DelimitedRangesSequence, cArr, i11, z11);
        if (iM150113L3 < 0) {
            return null;
        }
        return C35632j1.m144207a(Integer.valueOf(iM150113L3), 1);
    }

    /* renamed from: t5 */
    public static /* synthetic */ InterfaceC36625m m150235t5(CharSequence charSequence, char[] cArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m150223q5(charSequence, cArr, z11, i11);
    }

    @Nullable
    /* renamed from: u3 */
    public static final Pair<Integer, String> m150236u3(@NotNull CharSequence charSequence, @NotNull Collection<String> strings, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(strings, "strings");
        return m150239v3(charSequence, strings, i11, z11, false);
    }

    /* renamed from: u4 */
    public static final Pair m150237u4(List list, boolean z11, CharSequence DelimitedRangesSequence, int i11) {
        C35645f0.m144276p(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        Pair<Integer, String> pairM150239v3 = m150239v3(DelimitedRangesSequence, list, i11, z11, false);
        if (pairM150239v3 != null) {
            return C35632j1.m144207a(pairM150239v3.getFirst(), Integer.valueOf(pairM150239v3.getSecond().length()));
        }
        return null;
    }

    /* renamed from: u5 */
    public static /* synthetic */ InterfaceC36625m m150238u5(CharSequence charSequence, String[] strArr, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return m150227r5(charSequence, strArr, z11, i11);
    }

    /* renamed from: v4 */
    public static final boolean m150240v4(@NotNull CharSequence charSequence, int i11, @NotNull CharSequence other, int i12, int i13, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(other, "other");
        if (i12 < 0 || i11 < 0 || i11 > charSequence.length() - i13 || i12 > other.length() - i13) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!C36663d.m149784J(charSequence.charAt(i11 + i14), other.charAt(i12 + i14), z11)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v5 */
    public static final String m150241v5(CharSequence charSequence, C41568l it) {
        C35645f0.m144276p(it, "it");
        return m150100G5(charSequence, it);
    }

    /* renamed from: w3 */
    public static /* synthetic */ Pair m150242w3(CharSequence charSequence, Collection collection, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150236u3(charSequence, collection, i11, z11);
    }

    @NotNull
    /* renamed from: w4 */
    public static final CharSequence m150243w4(@NotNull CharSequence charSequence, @NotNull CharSequence prefix) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return m150088C5(charSequence, prefix, false, 2, null) ? charSequence.subSequence(prefix.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    /* renamed from: w5 */
    public static final String m150244w5(CharSequence charSequence, C41568l it) {
        C35645f0.m144276p(it, "it");
        return m150100G5(charSequence, it);
    }

    @Nullable
    /* renamed from: x3 */
    public static final Pair<Integer, String> m150245x3(@NotNull CharSequence charSequence, @NotNull Collection<String> strings, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(strings, "strings");
        return m150239v3(charSequence, strings, i11, z11, true);
    }

    @NotNull
    /* renamed from: x4 */
    public static String m150246x4(@NotNull String str, @NotNull CharSequence prefix) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        if (!m150088C5(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        C35645f0.m144275o(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: x5 */
    public static final boolean m150247x5(@NotNull CharSequence charSequence, char c11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        return charSequence.length() > 0 && C36663d.m149784J(charSequence.charAt(0), c11, z11);
    }

    /* renamed from: y3 */
    public static /* synthetic */ Pair m150248y3(CharSequence charSequence, Collection collection, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = m150080A3(charSequence);
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        return m150245x3(charSequence, collection, i11, z11);
    }

    @NotNull
    /* renamed from: y4 */
    public static final CharSequence m150249y4(@NotNull CharSequence charSequence, int i11, int i12) {
        C35645f0.m144276p(charSequence, "<this>");
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("End index (" + i12 + ") is less than start index (" + i11 + ").");
        }
        if (i12 == i11) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() - (i12 - i11));
        sb2.append(charSequence, 0, i11);
        C35645f0.m144275o(sb2, "append(...)");
        sb2.append(charSequence, i12, charSequence.length());
        C35645f0.m144275o(sb2, "append(...)");
        return sb2;
    }

    /* renamed from: y5 */
    public static final boolean m150250y5(@NotNull CharSequence charSequence, @NotNull CharSequence prefix, int i11, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return (!z11 && (charSequence instanceof String) && (prefix instanceof String)) ? C36670g0.m149882I2((String) charSequence, (String) prefix, i11, false, 4, null) : m150240v4(charSequence, i11, prefix, 0, prefix.length(), z11);
    }

    @NotNull
    /* renamed from: z3 */
    public static C41568l m150251z3(@NotNull CharSequence charSequence) {
        C35645f0.m144276p(charSequence, "<this>");
        return new C41568l(0, charSequence.length() - 1);
    }

    @NotNull
    /* renamed from: z4 */
    public static final CharSequence m150252z4(@NotNull CharSequence charSequence, @NotNull C41568l range) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(range, "range");
        return m150249y4(charSequence, range.getStart().intValue(), range.getEndInclusive().intValue() + 1);
    }

    /* renamed from: z5 */
    public static final boolean m150253z5(@NotNull CharSequence charSequence, @NotNull CharSequence prefix, boolean z11) {
        C35645f0.m144276p(charSequence, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return (!z11 && (charSequence instanceof String) && (prefix instanceof String)) ? C36670g0.m149884J2((String) charSequence, (String) prefix, false, 2, null) : m150240v4(charSequence, 0, prefix, 0, prefix.length(), z11);
    }

    /* renamed from: l5 */
    public static final List<String> m150203l5(CharSequence charSequence, String str, boolean z11, int i11) {
        boolean z12;
        m150187h5(i11);
        int length = 0;
        int iM150095F3 = m150095F3(charSequence, str, 0, z11);
        if (iM150095F3 != -1 && i11 != 1) {
            if (i11 > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            int iM168251B = 10;
            if (z12) {
                iM168251B = C41577u.m168251B(i11, 10);
            }
            ArrayList arrayList = new ArrayList(iM168251B);
            do {
                arrayList.add(charSequence.subSequence(length, iM150095F3).toString());
                length = str.length() + iM150095F3;
                if (z12 && arrayList.size() == i11 - 1) {
                    break;
                }
                iM150095F3 = m150095F3(charSequence, str, length, z11);
            } while (iM150095F3 != -1);
            arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
            return arrayList;
        }
        return C35378g0.m142517l(charSequence.toString());
    }

    /* renamed from: p4 */
    public static final InterfaceC36625m<C41568l> m150218p4(CharSequence charSequence, final char[] cArr, int i11, final boolean z11, int i12) {
        m150187h5(i12);
        return new C36669g(charSequence, i11, i12, new InterfaceC39214p() { // from class: kotlin.text.i0
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return C36680l0.m150234t4(cArr, z11, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* renamed from: q4 */
    public static final InterfaceC36625m<C41568l> m150222q4(CharSequence charSequence, String[] strArr, int i11, final boolean z11, int i12) {
        m150187h5(i12);
        final List listM143078t = C35407q.m143078t(strArr);
        return new C36669g(charSequence, i11, i12, new InterfaceC39214p() { // from class: kotlin.text.j0
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return C36680l0.m150237u4(listM143078t, z11, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }
}
