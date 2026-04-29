package a40;

import a40.C0086k;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e40.C32713a;
import e40.C32714b;
import e40.C32715c;
import e40.C32716d;
import e40.C32718f;
import e40.C32719g;
import e40.C32721i;
import e40.C32722j;
import e40.C32723k;
import e40.C32724l;
import e40.C32725m;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.C34216g;
import io.noties.markwon.InterfaceC34313m;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0080e extends AbstractC34190a {

    /* renamed from: e */
    public static final float f251e = 0.75f;

    /* renamed from: b */
    public AbstractC0083h f253b;

    /* renamed from: c */
    public AbstractC0085j f254c;

    /* renamed from: d */
    public C0079d f255d = new C0079d();

    /* renamed from: a */
    public final C0086k.c f252a = new C0086k.c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.e$a */
    public class a implements InterfaceC34313m.c<HtmlInline> {
        public a() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull HtmlInline htmlInline) {
            C0080e.this.m296t(interfaceC34313m, htmlInline.getLiteral());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.e$b */
    public class b implements InterfaceC34313m.c<HtmlBlock> {
        public b() {
        }

        @Override // io.noties.markwon.InterfaceC34313m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo297a(@NonNull InterfaceC34313m interfaceC34313m, @NonNull HtmlBlock htmlBlock) {
            C0080e.this.m296t(interfaceC34313m, htmlBlock.getLiteral());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.e$c */
    public interface c {
        /* renamed from: a */
        void m300a(@NonNull C0080e c0080e);
    }

    @NonNull
    /* renamed from: o */
    public static C0080e m286o() {
        return new C0080e();
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: d */
    public void mo288d(@NonNull InterfaceC34313m.b bVar) {
        bVar.mo137780a(HtmlBlock.class, new b()).mo137780a(HtmlInline.class, new a());
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: g */
    public void mo289g(@NonNull C34216g.b bVar) {
        C0086k.c cVar = this.f252a;
        if (!cVar.m342g()) {
            cVar.m336a(C32716d.m133092e());
            cVar.m336a(new C32718f());
            cVar.m336a(new C32713a());
            cVar.m336a(new C32723k());
            cVar.m336a(new C32724l());
            cVar.m336a(new C32722j());
            cVar.m336a(new C32721i());
            cVar.m336a(new C32725m());
            cVar.m336a(new C32719g());
            cVar.m336a(new C32714b());
            cVar.m336a(new C32715c());
        }
        this.f253b = C0084i.m317h(this.f255d);
        this.f254c = cVar.m339d();
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: i */
    public void mo290i(@NonNull Node node, @NonNull InterfaceC34313m interfaceC34313m) {
        AbstractC0085j abstractC0085j = this.f254c;
        if (abstractC0085j == null) {
            throw new IllegalStateException("Unexpected state, html-renderer is not defined");
        }
        abstractC0085j.mo334a(interfaceC34313m, this.f253b);
    }

    @NonNull
    /* renamed from: m */
    public C0080e m291m(@NonNull AbstractC0088m abstractC0088m) {
        this.f252a.m337b(abstractC0088m);
        return this;
    }

    @NonNull
    /* renamed from: n */
    public C0080e m292n(boolean z11) {
        this.f252a.m338c(z11);
        return this;
    }

    @NonNull
    /* renamed from: q */
    public C0080e m293q(@NonNull C0079d c0079d) {
        this.f255d = c0079d;
        return this;
    }

    @NonNull
    /* renamed from: r */
    public C0080e m294r(boolean z11) {
        this.f252a.m341f(z11);
        return this;
    }

    @Nullable
    /* renamed from: s */
    public AbstractC0088m m295s(@NonNull String str) {
        return this.f252a.m343h(str);
    }

    /* renamed from: t */
    public final void m296t(@NonNull InterfaceC34313m interfaceC34313m, @Nullable String str) {
        if (str != null) {
            this.f253b.mo313c(interfaceC34313m.builder(), str);
        }
    }

    @NonNull
    /* renamed from: p */
    public static C0080e m287p(@NonNull c cVar) {
        C0080e c0080eM286o = m286o();
        cVar.m300a(c0080eM286o);
        return c0080eM286o;
    }
}
