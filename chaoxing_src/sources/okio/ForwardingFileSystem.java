package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35393l0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p501d1.C32365n;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nForwardingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1620#2,3:244\n1620#2,3:247\n*S KotlinDebug\n*F\n+ 1 ForwardingFileSystem.kt\nokio/ForwardingFileSystem\n*L\n166#1:244,3\n174#1:247,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ForwardingFileSystem extends AbstractC38240t {

    /* renamed from: e */
    @NotNull
    public final AbstractC38240t f140953e;

    public ForwardingFileSystem(@NotNull AbstractC38240t delegate) {
        C35645f0.m144276p(delegate, "delegate");
        this.f140953e = delegate;
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: B */
    public InterfaceC36625m<C38249x0> mo157188B(@NotNull C38249x0 dir, boolean z11) {
        C35645f0.m144276p(dir, "dir");
        return SequencesKt___SequencesKt.m149353N1(this.f140953e.mo157188B(m157195O(dir, "listRecursively", "dir"), z11), new InterfaceC39210l<C38249x0, C38249x0>() { // from class: okio.ForwardingFileSystem$listRecursively$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @NotNull
            public final C38249x0 invoke(@NotNull C38249x0 it) {
                C35645f0.m144276p(it, "it");
                return this.this$0.m157196P(it, "listRecursively");
            }
        });
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    public C38238s mo157189E(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        C38238s c38238sMo157189E = this.f140953e.mo157189E(m157195O(path, "metadataOrNull", "path"));
        if (c38238sMo157189E == null) {
            return null;
        }
        return c38238sMo157189E.m157763i() == null ? c38238sMo157189E : C38238s.m157755b(c38238sMo157189E, false, false, m157196P(c38238sMo157189E.m157763i(), "metadataOrNull"), null, null, null, null, null, C32365n.f125067n, null);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: F */
    public AbstractC38236r mo157190F(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        return this.f140953e.mo157190F(m157195O(file, "openReadOnly", "file"));
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: H */
    public AbstractC38236r mo157191H(@NotNull C38249x0 file, boolean z11, boolean z12) throws IOException {
        C35645f0.m144276p(file, "file");
        return this.f140953e.mo157191H(m157195O(file, "openReadWrite", "file"), z11, z12);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: K */
    public InterfaceC38192e1 mo157192K(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        return this.f140953e.mo157192K(m157195O(file, "sink", "file"), z11);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: M */
    public InterfaceC38198g1 mo157193M(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        return this.f140953e.mo157193M(m157195O(file, "source", "file"));
    }

    @InterfaceC38925j(name = "delegate")
    @NotNull
    /* renamed from: N */
    public final AbstractC38240t m157194N() {
        return this.f140953e;
    }

    @NotNull
    /* renamed from: O */
    public C38249x0 m157195O(@NotNull C38249x0 path, @NotNull String functionName, @NotNull String parameterName) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(functionName, "functionName");
        C35645f0.m144276p(parameterName, "parameterName");
        return path;
    }

    @NotNull
    /* renamed from: P */
    public C38249x0 m157196P(@NotNull C38249x0 path, @NotNull String functionName) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(functionName, "functionName");
        return path;
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: e */
    public InterfaceC38192e1 mo157197e(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        return this.f140953e.mo157197e(m157195O(file, "appendingSink", "file"), z11);
    }

    @Override // okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        this.f140953e.mo157198g(m157195O(source, "atomicMove", "source"), m157195O(target, "atomicMove", "target"));
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: h */
    public C38249x0 mo157199h(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        return m157196P(this.f140953e.mo157199h(m157195O(path, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: n */
    public void mo157200n(@NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(dir, "dir");
        this.f140953e.mo157200n(m157195O(dir, "createDirectory", "dir"), z11);
    }

    @Override // okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        this.f140953e.mo157201p(m157195O(source, "createSymlink", "source"), m157195O(target, "createSymlink", "target"));
    }

    @Override // okio.AbstractC38240t
    /* renamed from: r */
    public void mo157202r(@NotNull C38249x0 path, boolean z11) throws IOException {
        C35645f0.m144276p(path, "path");
        this.f140953e.mo157202r(m157195O(path, "delete", "path"), z11);
    }

    @NotNull
    public String toString() {
        return C35661n0.m144339d(getClass()).mo144418E() + '(' + this.f140953e + ')';
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: y */
    public List<C38249x0> mo157203y(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        List<C38249x0> listMo157203y = this.f140953e.mo157203y(m157195O(dir, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo157203y.iterator();
        while (it.hasNext()) {
            arrayList.add(m157196P((C38249x0) it.next(), "list"));
        }
        C35393l0.m142675o0(arrayList);
        return arrayList;
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: z */
    public List<C38249x0> mo157204z(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        List<C38249x0> listMo157204z = this.f140953e.mo157204z(m157195O(dir, "listOrNull", "dir"));
        if (listMo157204z == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo157204z.iterator();
        while (it.hasNext()) {
            arrayList.add(m157196P((C38249x0) it.next(), "listOrNull"));
        }
        C35393l0.m142675o0(arrayList);
        return arrayList;
    }
}
