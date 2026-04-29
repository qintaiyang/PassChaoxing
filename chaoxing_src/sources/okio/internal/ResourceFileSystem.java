package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.C35485h0;
import kotlin.C35632j1;
import kotlin.InterfaceC35477f0;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okio.AbstractC38236r;
import okio.AbstractC38240t;
import okio.C38238s;
import okio.C38239s0;
import okio.C38249x0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n766#2:211\n857#2,2:212\n1549#2:214\n1620#2,3:215\n766#2:218\n857#2,2:219\n1549#2:221\n1620#2,3:222\n1603#2,9:225\n1855#2:234\n1856#2:236\n1612#2:237\n1603#2,9:238\n1855#2:247\n1856#2:249\n1612#2:250\n1#3:235\n1#3:248\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n74#1:211\n74#1:212,2\n75#1:214\n75#1:215,3\n90#1:218\n90#1:219,2\n91#1:221\n91#1:222,3\n173#1:225,9\n173#1:234\n173#1:236\n173#1:237\n174#1:238,9\n174#1:247\n174#1:249\n174#1:250\n173#1:235\n174#1:248\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ResourceFileSystem extends AbstractC38240t {

    /* renamed from: h */
    @NotNull
    public static final C38205a f141013h = new C38205a(null);

    /* renamed from: i */
    @NotNull
    public static final C38249x0 f141014i = C38249x0.a.m157889h(C38249x0.f141133b, "/", false, 1, null);

    /* renamed from: e */
    @NotNull
    public final ClassLoader f141015e;

    /* renamed from: f */
    @NotNull
    public final AbstractC38240t f141016f;

    /* renamed from: g */
    @NotNull
    public final InterfaceC35477f0 f141017g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.internal.ResourceFileSystem$a */
    public static final class C38205a {
        public /* synthetic */ C38205a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C38205a() {
        }

        @NotNull
        /* renamed from: d */
        public final C38249x0 m157356d(@NotNull C38249x0 c38249x0, @NotNull C38249x0 base) {
            C35645f0.m144276p(c38249x0, "<this>");
            C35645f0.m144276p(base, "base");
            return m157354b().m157883v(C36670g0.m149946y2(C36680l0.m150246x4(c38249x0.toString(), base.toString()), '\\', '/', false, 4, null));
        }

        @NotNull
        /* renamed from: b */
        public final C38249x0 m157354b() {
            return ResourceFileSystem.f141014i;
        }

        /* renamed from: c */
        public final boolean m157355c(C38249x0 c38249x0) {
            return !C36670g0.m149917a2(c38249x0.m157878q(), ".class", true);
        }
    }

    public /* synthetic */ ResourceFileSystem(ClassLoader classLoader, boolean z11, AbstractC38240t abstractC38240t, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z11, (i11 & 4) != 0 ? AbstractC38240t.f141118b : abstractC38240t);
    }

    /* renamed from: R */
    private final C38249x0 m157347R(C38249x0 c38249x0) {
        return f141014i.m157868A(c38249x0, true);
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    public C38238s mo157189E(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        if (!f141013h.m157355c(path)) {
            return null;
        }
        String strM157352W = m157352W(path);
        for (Pair<AbstractC38240t, C38249x0> pair : m157348S()) {
            C38238s c38238sMo157189E = pair.component1().mo157189E(pair.component2().m157883v(strM157352W));
            if (c38238sMo157189E != null) {
                return c38238sMo157189E;
            }
        }
        return null;
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: F */
    public AbstractC38236r mo157190F(@NotNull C38249x0 file) throws FileNotFoundException {
        C35645f0.m144276p(file, "file");
        if (!f141013h.m157355c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strM157352W = m157352W(file);
        for (Pair<AbstractC38240t, C38249x0> pair : m157348S()) {
            try {
                return pair.component1().mo157190F(pair.component2().m157883v(strM157352W));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: H */
    public AbstractC38236r mo157191H(@NotNull C38249x0 file, boolean z11, boolean z12) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: K */
    public InterfaceC38192e1 mo157192K(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: M */
    public InterfaceC38198g1 mo157193M(@NotNull C38249x0 file) throws FileNotFoundException {
        InterfaceC38198g1 interfaceC38198g1M157786u;
        C35645f0.m144276p(file, "file");
        if (!f141013h.m157355c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        C38249x0 c38249x0 = f141014i;
        InputStream resourceAsStream = this.f141015e.getResourceAsStream(C38249x0.m157861F(c38249x0, file, false, 2, null).m157882u(c38249x0).toString());
        if (resourceAsStream != null && (interfaceC38198g1M157786u = C38239s0.m157786u(resourceAsStream)) != null) {
            return interfaceC38198g1M157786u;
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    /* renamed from: S */
    public final List<Pair<AbstractC38240t, C38249x0>> m157348S() {
        return (List) this.f141017g.getValue();
    }

    /* renamed from: T */
    public final List<Pair<AbstractC38240t, C38249x0>> m157349T(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        C35645f0.m144275o(resources, "getResources(...)");
        ArrayList<URL> list = Collections.list(resources);
        C35645f0.m144275o(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            C35645f0.m144273m(url);
            Pair<AbstractC38240t, C38249x0> pairM157350U = m157350U(url);
            if (pairM157350U != null) {
                arrayList.add(pairM157350U);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        C35645f0.m144275o(resources2, "getResources(...)");
        ArrayList<URL> list2 = Collections.list(resources2);
        C35645f0.m144275o(list2, "list(this)");
        ArrayList arrayList2 = new ArrayList();
        for (URL url2 : list2) {
            C35645f0.m144273m(url2);
            Pair<AbstractC38240t, C38249x0> pairM157351V = m157351V(url2);
            if (pairM157351V != null) {
                arrayList2.add(pairM157351V);
            }
        }
        return C35411r0.m143197I4(arrayList, arrayList2);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: e */
    public InterfaceC38192e1 mo157197e(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: h */
    public C38249x0 mo157199h(@NotNull C38249x0 path) {
        C35645f0.m144276p(path, "path");
        return m157347R(path);
    }

    @Override // okio.AbstractC38240t
    /* renamed from: n */
    public void mo157200n(@NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: r */
    public void mo157202r(@NotNull C38249x0 path, boolean z11) throws IOException {
        C35645f0.m144276p(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: y */
    public List<C38249x0> mo157203y(@NotNull C38249x0 dir) throws FileNotFoundException {
        C35645f0.m144276p(dir, "dir");
        String strM157352W = m157352W(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z11 = false;
        for (Pair<AbstractC38240t, C38249x0> pair : m157348S()) {
            AbstractC38240t abstractC38240tComponent1 = pair.component1();
            C38249x0 c38249x0Component2 = pair.component2();
            try {
                List<C38249x0> listMo157203y = abstractC38240tComponent1.mo157203y(c38249x0Component2.m157883v(strM157352W));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo157203y) {
                    if (f141013h.m157355c((C38249x0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(f141013h.m157356d((C38249x0) it.next(), c38249x0Component2));
                }
                C35396m0.m142729s0(linkedHashSet, arrayList2);
                z11 = true;
            } catch (IOException unused) {
            }
        }
        if (z11) {
            return C35411r0.m143288a6(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: z */
    public List<C38249x0> mo157204z(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        String strM157352W = m157352W(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<AbstractC38240t, C38249x0>> it = m157348S().iterator();
        boolean z11 = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<AbstractC38240t, C38249x0> next = it.next();
            AbstractC38240t abstractC38240tComponent1 = next.component1();
            C38249x0 c38249x0Component2 = next.component2();
            List<C38249x0> listMo157204z = abstractC38240tComponent1.mo157204z(c38249x0Component2.m157883v(strM157352W));
            if (listMo157204z != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listMo157204z) {
                    if (f141013h.m157355c((C38249x0) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(f141013h.m157356d((C38249x0) it2.next(), c38249x0Component2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                C35396m0.m142729s0(linkedHashSet, arrayList);
                z11 = true;
            }
        }
        if (z11) {
            return C35411r0.m143288a6(linkedHashSet);
        }
        return null;
    }

    public ResourceFileSystem(@NotNull ClassLoader classLoader, boolean z11, @NotNull AbstractC38240t systemFileSystem) {
        C35645f0.m144276p(classLoader, "classLoader");
        C35645f0.m144276p(systemFileSystem, "systemFileSystem");
        this.f141015e = classLoader;
        this.f141016f = systemFileSystem;
        this.f141017g = C35485h0.m143661c(new InterfaceC39199a<List<? extends Pair<? extends AbstractC38240t, ? extends C38249x0>>>() { // from class: okio.internal.ResourceFileSystem$roots$2
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final List<? extends Pair<? extends AbstractC38240t, ? extends C38249x0>> invoke() {
                ResourceFileSystem resourceFileSystem = this.this$0;
                return resourceFileSystem.m157349T(resourceFileSystem.f141015e);
            }
        });
        if (z11) {
            m157348S().size();
        }
    }

    /* renamed from: U */
    public final Pair<AbstractC38240t, C38249x0> m157350U(URL url) {
        if (!C35645f0.m144267g(url.getProtocol(), "file")) {
            return null;
        }
        return C35632j1.m144207a(this.f141016f, C38249x0.a.m157888g(C38249x0.f141133b, new File(url.toURI()), false, 1, null));
    }

    /* renamed from: V */
    public final Pair<AbstractC38240t, C38249x0> m157351V(URL url) {
        int iM150152Y3;
        String string = url.toString();
        C35645f0.m144275o(string, "toString(...)");
        if (!C36670g0.m149884J2(string, "jar:file:", false, 2, null) || (iM150152Y3 = C36680l0.m150152Y3(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        C38249x0.a aVar = C38249x0.f141133b;
        String strSubstring = string.substring(4, iM150152Y3);
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return C35632j1.m144207a(ZipFilesKt.m157360d(C38249x0.a.m157888g(aVar, new File(URI.create(strSubstring)), false, 1, null), this.f141016f, new InterfaceC39210l<C38215i, Boolean>() { // from class: okio.internal.ResourceFileSystem$toJarRoot$zip$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull C38215i entry) {
                C35645f0.m144276p(entry, "entry");
                return Boolean.valueOf(ResourceFileSystem.f141013h.m157355c(entry.m157593a()));
            }
        }), f141014i);
    }

    /* renamed from: W */
    public final String m157352W(C38249x0 c38249x0) {
        return m157347R(c38249x0).m157882u(f141014i).toString();
    }
}
