package g40;

import androidx.annotation.NonNull;
import g40.C33246j;
import io.noties.markwon.AbstractC34190a;
import org.commonmark.parser.Parser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g40.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33248l extends AbstractC34190a {

    /* renamed from: a */
    public final C33246j.b f127696a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g40.l$a */
    public interface a<B extends C33246j.b> {
        /* renamed from: a */
        void m134979a(@NonNull B b11);
    }

    @NonNull
    /* renamed from: m */
    public static C33248l m134974m(@NonNull C33246j.b bVar) {
        return new C33248l(bVar);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: f */
    public void mo134977f(@NonNull Parser.Builder builder) {
        builder.inlineParserFactory(this.f127696a.build());
    }

    @NonNull
    /* renamed from: p */
    public C33246j.b m134978p() {
        return this.f127696a;
    }

    public C33248l(@NonNull C33246j.b bVar) {
        this.f127696a = bVar;
    }

    @NonNull
    /* renamed from: l */
    public static C33248l m134973l() {
        return m134974m(C33246j.m134945r());
    }

    @NonNull
    /* renamed from: n */
    public static <B extends C33246j.b> C33248l m134975n(@NonNull B b11, @NonNull a<B> aVar) {
        aVar.m134979a(b11);
        return new C33248l(b11);
    }

    @NonNull
    /* renamed from: o */
    public static C33248l m134976o(@NonNull a<C33246j.b> aVar) {
        C33246j.b bVarM134945r = C33246j.m134945r();
        aVar.m134979a(bVarM134945r);
        return new C33248l(bVarM134945r);
    }
}
