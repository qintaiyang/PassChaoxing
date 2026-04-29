package okio.internal;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.ByteString;
import okio.C38223l;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/internal/-Path\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,406:1\n59#1,22:407\n209#1:433\n209#1:434\n1549#2:429\n1620#2,3:430\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/internal/-Path\n*L\n53#1:407,22\n199#1:433\n204#1:434\n53#1:429\n53#1:430,3\n*E\n"})
@InterfaceC38925j(name = "-Path")
/* renamed from: okio.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38209c {

    /* renamed from: a */
    @NotNull
    public static final ByteString f141035a;

    /* renamed from: b */
    @NotNull
    public static final ByteString f141036b;

    /* renamed from: c */
    @NotNull
    public static final ByteString f141037c;

    /* renamed from: d */
    @NotNull
    public static final ByteString f141038d;

    /* renamed from: e */
    @NotNull
    public static final ByteString f141039e;

    static {
        ByteString.C38177a c38177a = ByteString.Companion;
        f141035a = c38177a.m157183l("/");
        f141036b = c38177a.m157183l("\\");
        f141037c = c38177a.m157183l("/\\");
        f141038d = c38177a.m157183l(C3734b.f7400h);
        f141039e = c38177a.m157183l("..");
    }

    @NotNull
    /* renamed from: A */
    public static final List<ByteString> m157471A(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        ArrayList arrayList = new ArrayList();
        int iM157483M = m157483M(c38249x0);
        if (iM157483M == -1) {
            iM157483M = 0;
        } else if (iM157483M < c38249x0.m157872j().size() && c38249x0.m157872j().getByte(iM157483M) == 92) {
            iM157483M++;
        }
        int size = c38249x0.m157872j().size();
        int i11 = iM157483M;
        while (iM157483M < size) {
            if (c38249x0.m157872j().getByte(iM157483M) == 47 || c38249x0.m157872j().getByte(iM157483M) == 92) {
                arrayList.add(c38249x0.m157872j().substring(i11, iM157483M));
                i11 = iM157483M + 1;
            }
            iM157483M++;
        }
        if (i11 < c38249x0.m157872j().size()) {
            arrayList.add(c38249x0.m157872j().substring(i11, c38249x0.m157872j().size()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: B */
    public static final C38249x0 m157472B(@NotNull String str, boolean z11) {
        C35645f0.m144276p(str, "<this>");
        return m157485O(new C38223l().mo157238V(str), z11);
    }

    @NotNull
    /* renamed from: C */
    public static final String m157473C(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return c38249x0.m157872j().utf8();
    }

    @Nullable
    /* renamed from: D */
    public static final Character m157474D(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        if (ByteString.indexOf$default(c38249x0.m157872j(), f141035a, 0, 2, (Object) null) != -1 || c38249x0.m157872j().size() < 2 || c38249x0.m157872j().getByte(1) != 58) {
            return null;
        }
        char c11 = (char) c38249x0.m157872j().getByte(0);
        if (('a' > c11 || c11 >= '{') && ('A' > c11 || c11 >= '[')) {
            return null;
        }
        return Character.valueOf(c11);
    }

    /* renamed from: N */
    public static final boolean m157484N(C38223l c38223l, ByteString byteString) {
        if (!C35645f0.m144267g(byteString, f141036b) || c38223l.size() < 2 || c38223l.m157685s0(1L) != 58) {
            return false;
        }
        char cM157685s0 = (char) c38223l.m157685s0(0L);
        if ('a' > cM157685s0 || cM157685s0 >= '{') {
            return 'A' <= cM157685s0 && cM157685s0 < '[';
        }
        return true;
    }

    @NotNull
    /* renamed from: O */
    public static final C38249x0 m157485O(@NotNull C38223l c38223l, boolean z11) throws EOFException {
        ByteString byteString;
        ByteString byteStringMo157167z;
        C35645f0.m144276p(c38223l, "<this>");
        C38223l c38223l2 = new C38223l();
        ByteString byteStringM157486P = null;
        int i11 = 0;
        while (true) {
            if (!c38223l.mo157161n(0L, f141035a)) {
                byteString = f141036b;
                if (!c38223l.mo157161n(0L, byteString)) {
                    break;
                }
            }
            byte b11 = c38223l.readByte();
            if (byteStringM157486P == null) {
                byteStringM157486P = m157486P(b11);
            }
            i11++;
        }
        boolean z12 = i11 >= 2 && C35645f0.m144267g(byteStringM157486P, byteString);
        if (z12) {
            C35645f0.m144273m(byteStringM157486P);
            c38223l2.mo157234M(byteStringM157486P);
            c38223l2.mo157234M(byteStringM157486P);
        } else if (i11 > 0) {
            C35645f0.m144273m(byteStringM157486P);
            c38223l2.mo157234M(byteStringM157486P);
        } else {
            long jMo157156f = c38223l.mo157156f(f141037c);
            if (byteStringM157486P == null) {
                byteStringM157486P = jMo157156f == -1 ? m157487Q(C38249x0.f141134c) : m157486P(c38223l.m157685s0(jMo157156f));
            }
            if (m157484N(c38223l, byteStringM157486P)) {
                if (jMo157156f == 2) {
                    c38223l2.write(c38223l, 3L);
                } else {
                    c38223l2.write(c38223l, 2L);
                }
            }
        }
        boolean z13 = c38223l2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c38223l.mo157153d0()) {
            long jMo157156f2 = c38223l.mo157156f(f141037c);
            if (jMo157156f2 == -1) {
                byteStringMo157167z = c38223l.mo157139I();
            } else {
                byteStringMo157167z = c38223l.mo157167z(jMo157156f2);
                c38223l.readByte();
            }
            ByteString byteString2 = f141039e;
            if (C35645f0.m144267g(byteStringMo157167z, byteString2)) {
                if (!z13 || !arrayList.isEmpty()) {
                    if (!z11 || (!z13 && (arrayList.isEmpty() || C35645f0.m144267g(C35411r0.m143385u3(arrayList), byteString2)))) {
                        arrayList.add(byteStringMo157167z);
                    } else if (!z12 || arrayList.size() != 1) {
                        C35396m0.m142721R0(arrayList);
                    }
                }
            } else if (!C35645f0.m144267g(byteStringMo157167z, f141038d) && !C35645f0.m144267g(byteStringMo157167z, ByteString.EMPTY)) {
                arrayList.add(byteStringMo157167z);
            }
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 > 0) {
                c38223l2.mo157234M(byteStringM157486P);
            }
            c38223l2.mo157234M((ByteString) arrayList.get(i12));
        }
        if (c38223l2.size() == 0) {
            c38223l2.mo157234M(f141038d);
        }
        return new C38249x0(c38223l2.mo157139I());
    }

    /* renamed from: P */
    public static final ByteString m157486P(byte b11) {
        if (b11 == 47) {
            return f141035a;
        }
        if (b11 == 92) {
            return f141036b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b11));
    }

    /* renamed from: Q */
    public static final ByteString m157487Q(String str) {
        if (C35645f0.m144267g(str, "/")) {
            return f141035a;
        }
        if (C35645f0.m144267g(str, "\\")) {
            return f141036b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }

    /* renamed from: j */
    public static final int m157497j(@NotNull C38249x0 c38249x0, @NotNull C38249x0 other) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(other, "other");
        return c38249x0.m157872j().compareTo(other.m157872j());
    }

    /* renamed from: k */
    public static final boolean m157498k(@NotNull C38249x0 c38249x0, @Nullable Object obj) {
        C35645f0.m144276p(c38249x0, "<this>");
        return (obj instanceof C38249x0) && C35645f0.m144267g(((C38249x0) obj).m157872j(), c38249x0.m157872j());
    }

    /* renamed from: l */
    public static final int m157499l(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return c38249x0.m157872j().hashCode();
    }

    /* renamed from: m */
    public static final boolean m157500m(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return m157483M(c38249x0) != -1;
    }

    /* renamed from: n */
    public static final boolean m157501n(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return m157483M(c38249x0) == -1;
    }

    /* renamed from: o */
    public static final boolean m157502o(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return m157483M(c38249x0) == c38249x0.m157872j().size();
    }

    @NotNull
    /* renamed from: p */
    public static final String m157503p(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return c38249x0.m157879r().utf8();
    }

    @NotNull
    /* renamed from: q */
    public static final ByteString m157504q(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        int iM157479I = m157479I(c38249x0);
        return iM157479I != -1 ? ByteString.substring$default(c38249x0.m157872j(), iM157479I + 1, 0, 2, null) : (c38249x0.m157870H() == null || c38249x0.m157872j().size() != 2) ? c38249x0.m157872j() : ByteString.EMPTY;
    }

    @NotNull
    /* renamed from: r */
    public static final C38249x0 m157505r(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        return C38249x0.f141133b.m157894d(c38249x0.toString(), true);
    }

    @Nullable
    /* renamed from: s */
    public static final C38249x0 m157506s(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        if (C35645f0.m144267g(c38249x0.m157872j(), f141038d) || C35645f0.m144267g(c38249x0.m157872j(), f141035a) || C35645f0.m144267g(c38249x0.m157872j(), f141036b) || m157482L(c38249x0)) {
            return null;
        }
        int iM157479I = m157479I(c38249x0);
        if (iM157479I == 2 && c38249x0.m157870H() != null) {
            if (c38249x0.m157872j().size() == 3) {
                return null;
            }
            return new C38249x0(ByteString.substring$default(c38249x0.m157872j(), 0, 3, 1, null));
        }
        if (iM157479I == 1 && c38249x0.m157872j().startsWith(f141036b)) {
            return null;
        }
        if (iM157479I != -1 || c38249x0.m157870H() == null) {
            return iM157479I == -1 ? new C38249x0(f141038d) : iM157479I == 0 ? new C38249x0(ByteString.substring$default(c38249x0.m157872j(), 0, 1, 1, null)) : new C38249x0(ByteString.substring$default(c38249x0.m157872j(), 0, iM157479I, 1, null));
        }
        if (c38249x0.m157872j().size() == 2) {
            return null;
        }
        return new C38249x0(ByteString.substring$default(c38249x0.m157872j(), 0, 2, 1, null));
    }

    @NotNull
    /* renamed from: t */
    public static final C38249x0 m157507t(@NotNull C38249x0 c38249x0, @NotNull C38249x0 other) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(other, "other");
        if (!C35645f0.m144267g(c38249x0.m157873k(), other.m157873k())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + c38249x0 + " and " + other).toString());
        }
        List<ByteString> listM157875n = c38249x0.m157875n();
        List<ByteString> listM157875n2 = other.m157875n();
        int iMin = Math.min(listM157875n.size(), listM157875n2.size());
        int i11 = 0;
        while (i11 < iMin && C35645f0.m144267g(listM157875n.get(i11), listM157875n2.get(i11))) {
            i11++;
        }
        if (i11 == iMin && c38249x0.m157872j().size() == other.m157872j().size()) {
            return C38249x0.a.m157889h(C38249x0.f141133b, C3734b.f7400h, false, 1, null);
        }
        if (listM157875n2.subList(i11, listM157875n2.size()).indexOf(f141039e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + c38249x0 + " and " + other).toString());
        }
        C38223l c38223l = new C38223l();
        ByteString byteStringM157481K = m157481K(other);
        if (byteStringM157481K == null && (byteStringM157481K = m157481K(c38249x0)) == null) {
            byteStringM157481K = m157487Q(C38249x0.f141134c);
        }
        int size = listM157875n2.size();
        for (int i12 = i11; i12 < size; i12++) {
            c38223l.mo157234M(f141039e);
            c38223l.mo157234M(byteStringM157481K);
        }
        int size2 = listM157875n.size();
        while (i11 < size2) {
            c38223l.mo157234M(listM157875n.get(i11));
            c38223l.mo157234M(byteStringM157481K);
            i11++;
        }
        return m157485O(c38223l, false);
    }

    @NotNull
    /* renamed from: u */
    public static final C38249x0 m157508u(@NotNull C38249x0 c38249x0, @NotNull String child, boolean z11) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(child, "child");
        return m157511x(c38249x0, m157485O(new C38223l().mo157238V(child), false), z11);
    }

    @NotNull
    /* renamed from: v */
    public static final C38249x0 m157509v(@NotNull C38249x0 c38249x0, @NotNull C38223l child, boolean z11) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(child, "child");
        return m157511x(c38249x0, m157485O(child, false), z11);
    }

    @NotNull
    /* renamed from: w */
    public static final C38249x0 m157510w(@NotNull C38249x0 c38249x0, @NotNull ByteString child, boolean z11) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(child, "child");
        return m157511x(c38249x0, m157485O(new C38223l().mo157234M(child), false), z11);
    }

    @NotNull
    /* renamed from: x */
    public static final C38249x0 m157511x(@NotNull C38249x0 c38249x0, @NotNull C38249x0 child, boolean z11) {
        C35645f0.m144276p(c38249x0, "<this>");
        C35645f0.m144276p(child, "child");
        if (child.isAbsolute() || child.m157870H() != null) {
            return child;
        }
        ByteString byteStringM157481K = m157481K(c38249x0);
        if (byteStringM157481K == null && (byteStringM157481K = m157481K(child)) == null) {
            byteStringM157481K = m157487Q(C38249x0.f141134c);
        }
        C38223l c38223l = new C38223l();
        c38223l.mo157234M(c38249x0.m157872j());
        if (c38223l.size() > 0) {
            c38223l.mo157234M(byteStringM157481K);
        }
        c38223l.mo157234M(child.m157872j());
        return m157485O(c38223l, z11);
    }

    @Nullable
    /* renamed from: y */
    public static final C38249x0 m157512y(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        int iM157483M = m157483M(c38249x0);
        if (iM157483M == -1) {
            return null;
        }
        return new C38249x0(c38249x0.m157872j().substring(0, iM157483M));
    }

    @NotNull
    /* renamed from: z */
    public static final List<String> m157513z(@NotNull C38249x0 c38249x0) {
        C35645f0.m144276p(c38249x0, "<this>");
        ArrayList arrayList = new ArrayList();
        int iM157483M = m157483M(c38249x0);
        if (iM157483M == -1) {
            iM157483M = 0;
        } else if (iM157483M < c38249x0.m157872j().size() && c38249x0.m157872j().getByte(iM157483M) == 92) {
            iM157483M++;
        }
        int size = c38249x0.m157872j().size();
        int i11 = iM157483M;
        while (iM157483M < size) {
            if (c38249x0.m157872j().getByte(iM157483M) == 47 || c38249x0.m157872j().getByte(iM157483M) == 92) {
                arrayList.add(c38249x0.m157872j().substring(i11, iM157483M));
                i11 = iM157483M + 1;
            }
            iM157483M++;
        }
        if (i11 < c38249x0.m157872j().size()) {
            arrayList.add(c38249x0.m157872j().substring(i11, c38249x0.m157872j().size()));
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    /* renamed from: I */
    public static final int m157479I(C38249x0 c38249x0) {
        int iLastIndexOf$default = ByteString.lastIndexOf$default(c38249x0.m157872j(), f141035a, 0, 2, (Object) null);
        if (iLastIndexOf$default != -1) {
            return iLastIndexOf$default;
        }
        return ByteString.lastIndexOf$default(c38249x0.m157872j(), f141036b, 0, 2, (Object) null);
    }

    /* renamed from: K */
    public static final ByteString m157481K(C38249x0 c38249x0) {
        ByteString byteStringM157872j = c38249x0.m157872j();
        ByteString byteString = f141035a;
        if (ByteString.indexOf$default(byteStringM157872j, byteString, 0, 2, (Object) null) != -1) {
            return byteString;
        }
        ByteString byteStringM157872j2 = c38249x0.m157872j();
        ByteString byteString2 = f141036b;
        if (ByteString.indexOf$default(byteStringM157872j2, byteString2, 0, 2, (Object) null) == -1) {
            return null;
        }
        return byteString2;
    }

    /* renamed from: L */
    public static final boolean m157482L(C38249x0 c38249x0) {
        if (!c38249x0.m157872j().endsWith(f141039e) || (c38249x0.m157872j().size() != 2 && !c38249x0.m157872j().rangeEquals(c38249x0.m157872j().size() - 3, f141035a, 0, 1) && !c38249x0.m157872j().rangeEquals(c38249x0.m157872j().size() - 3, f141036b, 0, 1))) {
            return false;
        }
        return true;
    }

    /* renamed from: M */
    public static final int m157483M(C38249x0 c38249x0) {
        if (c38249x0.m157872j().size() == 0) {
            return -1;
        }
        if (c38249x0.m157872j().getByte(0) == 47) {
            return 1;
        }
        if (c38249x0.m157872j().getByte(0) == 92) {
            if (c38249x0.m157872j().size() <= 2 || c38249x0.m157872j().getByte(1) != 92) {
                return 1;
            }
            int iIndexOf = c38249x0.m157872j().indexOf(f141036b, 2);
            if (iIndexOf == -1) {
                return c38249x0.m157872j().size();
            }
            return iIndexOf;
        }
        if (c38249x0.m157872j().size() > 2 && c38249x0.m157872j().getByte(1) == 58 && c38249x0.m157872j().getByte(2) == 92) {
            char c11 = (char) c38249x0.m157872j().getByte(0);
            if ('a' > c11 || c11 >= '{') {
                if ('A' <= c11 && c11 < '[') {
                    return 3;
                }
            } else {
                return 3;
            }
        }
        return -1;
    }

    /* renamed from: E */
    public static /* synthetic */ void m157475E() {
    }

    /* renamed from: F */
    public static /* synthetic */ void m157476F() {
    }

    /* renamed from: G */
    public static /* synthetic */ void m157477G() {
    }

    /* renamed from: H */
    public static /* synthetic */ void m157478H() {
    }

    /* renamed from: J */
    public static /* synthetic */ void m157480J() {
    }
}
