package okio;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.internal.C38209c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/Path\n+ 2 Path.kt\nokio/internal/-Path\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n45#2,3:133\n53#2,28:136\n59#2,22:168\n112#2:190\n117#2:191\n122#2,6:192\n139#2,5:198\n149#2:203\n154#2,25:204\n194#2:229\n199#2,11:230\n204#2,6:241\n199#2,11:247\n204#2,6:258\n228#2,36:264\n268#2:300\n282#2:301\n287#2:302\n292#2:303\n297#2:304\n1549#3:164\n1620#3,3:165\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/Path\n*L\n44#1:133,3\n47#1:136,28\n50#1:168,22\n53#1:190\n56#1:191\n60#1:192,6\n64#1:198,5\n68#1:203\n72#1:204,25\n75#1:229\n78#1:230,11\n81#1:241,6\n87#1:247,11\n90#1:258,6\n95#1:264,36\n97#1:300\n104#1:301\n106#1:302\n108#1:303\n110#1:304\n47#1:164\n47#1:165,3\n*E\n"})
/* renamed from: okio.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38249x0 implements Comparable<C38249x0> {

    /* renamed from: b */
    @NotNull
    public static final a f141133b = new a(null);

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final String f141134c;

    /* renamed from: a */
    @NotNull
    public final ByteString f141135a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.x0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: g */
        public static /* synthetic */ C38249x0 m157888g(a aVar, File file, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m157892b(file, z11);
        }

        /* renamed from: h */
        public static /* synthetic */ C38249x0 m157889h(a aVar, String str, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m157894d(str, z11);
        }

        /* renamed from: i */
        public static /* synthetic */ C38249x0 m157890i(a aVar, Path path, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            return aVar.m157896f(path, z11);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: a */
        public final C38249x0 m157891a(@NotNull File file) {
            C35645f0.m144276p(file, "<this>");
            return m157888g(this, file, false, 1, null);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: b */
        public final C38249x0 m157892b(@NotNull File file, boolean z11) {
            C35645f0.m144276p(file, "<this>");
            String string = file.toString();
            C35645f0.m144275o(string, "toString(...)");
            return m157894d(string, z11);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: c */
        public final C38249x0 m157893c(@NotNull String str) {
            C35645f0.m144276p(str, "<this>");
            return m157889h(this, str, false, 1, null);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: d */
        public final C38249x0 m157894d(@NotNull String str, boolean z11) {
            C35645f0.m144276p(str, "<this>");
            return C38209c.m157472B(str, z11);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: e */
        public final C38249x0 m157895e(@NotNull Path path) {
            C35645f0.m144276p(path, "<this>");
            return m157890i(this, path, false, 1, null);
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        /* renamed from: f */
        public final C38249x0 m157896f(@NotNull Path path, boolean z11) {
            C35645f0.m144276p(path, "<this>");
            return m157894d(path.toString(), z11);
        }
    }

    static {
        String separator = File.separator;
        C35645f0.m144275o(separator, "separator");
        f141134c = separator;
    }

    public C38249x0(@NotNull ByteString bytes) {
        C35645f0.m144276p(bytes, "bytes");
        this.f141135a = bytes;
    }

    /* renamed from: B */
    public static /* synthetic */ C38249x0 m157859B(C38249x0 c38249x0, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c38249x0.m157884w(str, z11);
    }

    /* renamed from: C */
    public static /* synthetic */ C38249x0 m157860C(C38249x0 c38249x0, ByteString byteString, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c38249x0.m157886y(byteString, z11);
    }

    /* renamed from: F */
    public static /* synthetic */ C38249x0 m157861F(C38249x0 c38249x0, C38249x0 c38249x02, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c38249x0.m157868A(c38249x02, z11);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: b */
    public static final C38249x0 m157862b(@NotNull File file) {
        return f141133b.m157891a(file);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: c */
    public static final C38249x0 m157863c(@NotNull File file, boolean z11) {
        return f141133b.m157892b(file, z11);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: d */
    public static final C38249x0 m157864d(@NotNull String str) {
        return f141133b.m157893c(str);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: e */
    public static final C38249x0 m157865e(@NotNull String str, boolean z11) {
        return f141133b.m157894d(str, z11);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: h */
    public static final C38249x0 m157866h(@NotNull Path path) {
        return f141133b.m157895e(path);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    /* renamed from: i */
    public static final C38249x0 m157867i(@NotNull Path path, boolean z11) {
        return f141133b.m157896f(path, z11);
    }

    @NotNull
    /* renamed from: A */
    public final C38249x0 m157868A(@NotNull C38249x0 child, boolean z11) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, child, z11);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C38249x0 other) {
        C35645f0.m144276p(other, "other");
        return m157872j().compareTo(other.m157872j());
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C38249x0) && C35645f0.m144267g(((C38249x0) obj).m157872j(), m157872j());
    }

    @NotNull
    /* renamed from: j */
    public final ByteString m157872j() {
        return this.f141135a;
    }

    @NotNull
    /* renamed from: m */
    public final List<String> m157874m() {
        ArrayList arrayList = new ArrayList();
        int iM157483M = C38209c.m157483M(this);
        if (iM157483M == -1) {
            iM157483M = 0;
        } else if (iM157483M < m157872j().size() && m157872j().getByte(iM157483M) == 92) {
            iM157483M++;
        }
        int size = m157872j().size();
        int i11 = iM157483M;
        while (iM157483M < size) {
            if (m157872j().getByte(iM157483M) == 47 || m157872j().getByte(iM157483M) == 92) {
                arrayList.add(m157872j().substring(i11, iM157483M));
                i11 = iM157483M + 1;
            }
            iM157483M++;
        }
        if (i11 < m157872j().size()) {
            arrayList.add(m157872j().substring(i11, m157872j().size()));
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ByteString) it.next()).utf8());
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: n */
    public final List<ByteString> m157875n() {
        ArrayList arrayList = new ArrayList();
        int iM157483M = C38209c.m157483M(this);
        if (iM157483M == -1) {
            iM157483M = 0;
        } else if (iM157483M < m157872j().size() && m157872j().getByte(iM157483M) == 92) {
            iM157483M++;
        }
        int size = m157872j().size();
        int i11 = iM157483M;
        while (iM157483M < size) {
            if (m157872j().getByte(iM157483M) == 47 || m157872j().getByte(iM157483M) == 92) {
                arrayList.add(m157872j().substring(i11, iM157483M));
                i11 = iM157483M + 1;
            }
            iM157483M++;
        }
        if (i11 < m157872j().size()) {
            arrayList.add(m157872j().substring(i11, m157872j().size()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: s */
    public final C38249x0 m157880s() {
        return f141133b.m157894d(toString(), true);
    }

    @NotNull
    public final File toFile() {
        return new File(toString());
    }

    @NotNull
    /* renamed from: u */
    public final C38249x0 m157882u(@NotNull C38249x0 other) {
        C35645f0.m144276p(other, "other");
        if (!C35645f0.m144267g(m157873k(), other.m157873k())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        List<ByteString> listM157875n = m157875n();
        List<ByteString> listM157875n2 = other.m157875n();
        int iMin = Math.min(listM157875n.size(), listM157875n2.size());
        int i11 = 0;
        while (i11 < iMin && C35645f0.m144267g(listM157875n.get(i11), listM157875n2.get(i11))) {
            i11++;
        }
        if (i11 == iMin && m157872j().size() == other.m157872j().size()) {
            return a.m157889h(f141133b, C3734b.f7400h, false, 1, null);
        }
        if (listM157875n2.subList(i11, listM157875n2.size()).indexOf(C38209c.f141039e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        C38223l c38223l = new C38223l();
        ByteString byteStringM157481K = C38209c.m157481K(other);
        if (byteStringM157481K == null && (byteStringM157481K = C38209c.m157481K(this)) == null) {
            byteStringM157481K = C38209c.m157487Q(f141134c);
        }
        int size = listM157875n2.size();
        for (int i12 = i11; i12 < size; i12++) {
            c38223l.mo157234M(C38209c.f141039e);
            c38223l.mo157234M(byteStringM157481K);
        }
        int size2 = listM157875n.size();
        while (i11 < size2) {
            c38223l.mo157234M(listM157875n.get(i11));
            c38223l.mo157234M(byteStringM157481K);
            i11++;
        }
        return C38209c.m157485O(c38223l, false);
    }

    @InterfaceC38925j(name = "resolve")
    @NotNull
    /* renamed from: v */
    public final C38249x0 m157883v(@NotNull String child) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, C38209c.m157485O(new C38223l().mo157238V(child), false), false);
    }

    @NotNull
    /* renamed from: w */
    public final C38249x0 m157884w(@NotNull String child, boolean z11) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, C38209c.m157485O(new C38223l().mo157238V(child), false), z11);
    }

    @InterfaceC38925j(name = "resolve")
    @NotNull
    /* renamed from: x */
    public final C38249x0 m157885x(@NotNull ByteString child) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, C38209c.m157485O(new C38223l().mo157234M(child), false), false);
    }

    @NotNull
    /* renamed from: y */
    public final C38249x0 m157886y(@NotNull ByteString child, boolean z11) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, C38209c.m157485O(new C38223l().mo157234M(child), false), z11);
    }

    @InterfaceC38925j(name = "resolve")
    @NotNull
    /* renamed from: z */
    public final C38249x0 m157887z(@NotNull C38249x0 child) {
        C35645f0.m144276p(child, "child");
        return C38209c.m157511x(this, child, false);
    }

    @NotNull
    /* renamed from: G */
    public final Path m157869G() {
        Path path = Paths.get(toString(), new String[0]);
        C35645f0.m144275o(path, "get(...)");
        return path;
    }

    @InterfaceC38925j(name = "volumeLetter")
    @Nullable
    /* renamed from: H */
    public final Character m157870H() {
        if (ByteString.indexOf$default(m157872j(), C38209c.f141035a, 0, 2, (Object) null) != -1 || m157872j().size() < 2 || m157872j().getByte(1) != 58) {
            return null;
        }
        char c11 = (char) m157872j().getByte(0);
        if (('a' > c11 || c11 >= '{') && ('A' > c11 || c11 >= '[')) {
            return null;
        }
        return Character.valueOf(c11);
    }

    public int hashCode() {
        return m157872j().hashCode();
    }

    public final boolean isAbsolute() {
        if (C38209c.m157483M(this) != -1) {
            return true;
        }
        return false;
    }

    @Nullable
    /* renamed from: k */
    public final C38249x0 m157873k() {
        int iM157483M = C38209c.m157483M(this);
        if (iM157483M == -1) {
            return null;
        }
        return new C38249x0(m157872j().substring(0, iM157483M));
    }

    /* renamed from: o */
    public final boolean m157876o() {
        if (C38209c.m157483M(this) == -1) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m157877p() {
        if (C38209c.m157483M(this) == m157872j().size()) {
            return true;
        }
        return false;
    }

    @InterfaceC38925j(name = "name")
    @NotNull
    /* renamed from: q */
    public final String m157878q() {
        return m157879r().utf8();
    }

    @InterfaceC38925j(name = "nameBytes")
    @NotNull
    /* renamed from: r */
    public final ByteString m157879r() {
        int iM157479I = C38209c.m157479I(this);
        if (iM157479I != -1) {
            return ByteString.substring$default(m157872j(), iM157479I + 1, 0, 2, null);
        }
        if (m157870H() != null && m157872j().size() == 2) {
            return ByteString.EMPTY;
        }
        return m157872j();
    }

    @InterfaceC38925j(name = "parent")
    @Nullable
    /* renamed from: t */
    public final C38249x0 m157881t() {
        if (!C35645f0.m144267g(m157872j(), C38209c.f141038d) && !C35645f0.m144267g(m157872j(), C38209c.f141035a) && !C35645f0.m144267g(m157872j(), C38209c.f141036b) && !C38209c.m157482L(this)) {
            int iM157479I = C38209c.m157479I(this);
            if (iM157479I == 2 && m157870H() != null) {
                if (m157872j().size() == 3) {
                    return null;
                }
                return new C38249x0(ByteString.substring$default(m157872j(), 0, 3, 1, null));
            }
            if (iM157479I == 1 && m157872j().startsWith(C38209c.f141036b)) {
                return null;
            }
            if (iM157479I == -1 && m157870H() != null) {
                if (m157872j().size() == 2) {
                    return null;
                }
                return new C38249x0(ByteString.substring$default(m157872j(), 0, 2, 1, null));
            }
            if (iM157479I == -1) {
                return new C38249x0(C38209c.f141038d);
            }
            if (iM157479I == 0) {
                return new C38249x0(ByteString.substring$default(m157872j(), 0, 1, 1, null));
            }
            return new C38249x0(ByteString.substring$default(m157872j(), 0, iM157479I, 1, null));
        }
        return null;
    }

    @NotNull
    public String toString() {
        return m157872j().utf8();
    }
}
