package kotlin.text;

import j50.InterfaceC35064g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,129:1\n119#1,2:131\n121#1,4:146\n126#1,2:159\n119#1,2:168\n121#1,4:183\n126#1,2:190\n1#2:130\n1#2:156\n1#2:187\n1#2:211\n1583#3,11:133\n1878#3,2:144\n1880#3:157\n1594#3:158\n774#3:161\n865#3,2:162\n1563#3:164\n1634#3,3:165\n1583#3,11:170\n1878#3,2:181\n1880#3:188\n1594#3:189\n1583#3,11:198\n1878#3,2:209\n1880#3:212\n1594#3:213\n158#4,6:150\n158#4,6:192\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n42#1:131,2\n42#1:146,4\n42#1:159,2\n83#1:168,2\n83#1:183,4\n83#1:190,2\n42#1:156\n83#1:187\n120#1:211\n42#1:133,11\n42#1:144,2\n42#1:157\n42#1:158\n79#1:161\n79#1:162,2\n80#1:164\n80#1:165,3\n83#1:170,11\n83#1:181,2\n83#1:188\n83#1:189\n120#1:198,11\n120#1:209,2\n120#1:212\n120#1:213\n43#1:150,6\n107#1:192,6\n*E\n"})
/* renamed from: kotlin.text.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36707z extends C36699v {
    /* renamed from: k */
    public static final String m150549k(String line) {
        C35645f0.m144276p(line, "line");
        return line;
    }

    /* renamed from: l */
    public static final String m150550l(String str, String line) {
        C35645f0.m144276p(line, "line");
        return str + line;
    }

    @NotNull
    /* renamed from: n */
    public static final String m150552n(@NotNull String str, @NotNull final String indent) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(indent, "indent");
        return SequencesKt___SequencesKt.m149329H1(SequencesKt___SequencesKt.m149353N1(C36680l0.m150170d4(str), new InterfaceC39210l() { // from class: kotlin.text.w
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36707z.m150554p(indent, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    /* renamed from: o */
    public static /* synthetic */ String m150553o(String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str2 = "    ";
        }
        return m150552n(str, str2);
    }

    /* renamed from: p */
    public static final String m150554p(String str, String it) {
        C35645f0.m144276p(it, "it");
        if (C36680l0.m150122O3(it)) {
            return it.length() < str.length() ? str : it;
        }
        return str + it;
    }

    @NotNull
    /* renamed from: r */
    public static final String m150556r(@NotNull String str, @NotNull String newIndent) {
        String strInvoke;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(newIndent, "newIndent");
        List<String> listM150174e4 = C36680l0.m150174e4(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM150174e4) {
            if (!C36680l0.m150122O3((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m150551m((String) it.next())));
        }
        Integer num = (Integer) C35411r0.m143346m4(arrayList2);
        int i11 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listM150174e4.size());
        InterfaceC39210l<String, String> interfaceC39210lM150548j = m150548j(newIndent);
        int iM142537L = C35381h0.m142537L(listM150174e4);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM150174e4) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            String str2 = (String) obj2;
            if ((i11 == 0 || i11 == iM142537L) && C36680l0.m150122O3(str2)) {
                str2 = null;
            } else {
                String strM150407d7 = C36694s0.m150407d7(str2, iIntValue);
                if (strM150407d7 != null && (strInvoke = interfaceC39210lM150548j.invoke(strM150407d7)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i11 = i12;
        }
        return ((StringBuilder) C35411r0.m143360p3(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, InterfaceC32369r.f125218l0, null)).toString();
    }

    /* renamed from: s */
    public static /* synthetic */ String m150557s(String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str2 = "";
        }
        return m150556r(str, str2);
    }

    @NotNull
    /* renamed from: t */
    public static final String m150558t(@NotNull String str, @NotNull String newIndent, @NotNull String marginPrefix) {
        String str2;
        String strInvoke;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(newIndent, "newIndent");
        C35645f0.m144276p(marginPrefix, "marginPrefix");
        if (C36680l0.m150122O3(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List<String> listM150174e4 = C36680l0.m150174e4(str);
        int length = str.length() + (newIndent.length() * listM150174e4.size());
        InterfaceC39210l<String, String> interfaceC39210lM150548j = m150548j(newIndent);
        int iM142537L = C35381h0.m142537L(listM150174e4);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : listM150174e4) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            String str3 = (String) obj;
            String strSubstring = null;
            if ((i11 == 0 || i11 == iM142537L) && C36680l0.m150122O3(str3)) {
                str2 = marginPrefix;
                str3 = null;
            } else {
                int length2 = str3.length();
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        i13 = -1;
                        break;
                    }
                    if (!C36661c.m149728r(str3.charAt(i13))) {
                        break;
                    }
                    i13++;
                }
                if (i13 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i14 = i13;
                    str2 = marginPrefix;
                    if (C36670g0.m149882I2(str3, str2, i14, false, 4, null)) {
                        int length3 = str2.length() + i14;
                        C35645f0.m144274n(str3, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str3.substring(length3);
                        C35645f0.m144275o(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (strInvoke = interfaceC39210lM150548j.invoke(strSubstring)) != null) {
                    str3 = strInvoke;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i11 = i12;
            marginPrefix = str2;
        }
        return ((StringBuilder) C35411r0.m143360p3(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, InterfaceC32369r.f125218l0, null)).toString();
    }

    /* renamed from: u */
    public static /* synthetic */ String m150559u(String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str2 = "";
        }
        if ((i11 & 2) != 0) {
            str3 = "|";
        }
        return m150558t(str, str2, str3);
    }

    @InterfaceC35064g
    @NotNull
    /* renamed from: v */
    public static String m150560v(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m150556r(str, "");
    }

    @InterfaceC35064g
    @NotNull
    /* renamed from: w */
    public static final String m150561w(@NotNull String str, @NotNull String marginPrefix) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(marginPrefix, "marginPrefix");
        return m150558t(str, "", marginPrefix);
    }

    /* renamed from: x */
    public static /* synthetic */ String m150562x(String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str2 = "|";
        }
        return m150561w(str, str2);
    }

    /* renamed from: j */
    public static final InterfaceC39210l<String, String> m150548j(final String str) {
        if (str.length() == 0) {
            return new InterfaceC39210l() { // from class: kotlin.text.x
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return C36707z.m150549k((String) obj);
                }
            };
        }
        return new InterfaceC39210l() { // from class: kotlin.text.y
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C36707z.m150550l(str, (String) obj);
            }
        };
    }

    /* renamed from: m */
    public static final int m150551m(String str) {
        int length = str.length();
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                if (!C36661c.m149728r(str.charAt(i11))) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 == -1) {
            return str.length();
        }
        return i11;
    }

    /* renamed from: q */
    public static final String m150555q(List<String> list, int i11, InterfaceC39210l<? super String, String> interfaceC39210l, InterfaceC39210l<? super String, String> interfaceC39210l2) {
        String strInvoke;
        int iM142537L = C35381h0.m142537L(list);
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            String str = (String) obj;
            if ((i12 == 0 || i12 == iM142537L) && C36680l0.m150122O3(str)) {
                str = null;
            } else {
                String strInvoke2 = interfaceC39210l2.invoke(str);
                if (strInvoke2 != null && (strInvoke = interfaceC39210l.invoke(strInvoke2)) != null) {
                    str = strInvoke;
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
            i12 = i13;
        }
        return ((StringBuilder) C35411r0.m143360p3(arrayList, new StringBuilder(i11), "\n", null, null, 0, null, null, InterfaceC32369r.f125218l0, null)).toString();
    }
}
