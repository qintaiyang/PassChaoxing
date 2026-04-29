package i40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.AbstractC34190a;
import io.noties.markwon.C34216g;
import k40.C35258i;
import w30.C41116a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i40.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33834f extends AbstractC34190a {

    /* renamed from: a */
    public final C35258i f129221a;

    /* renamed from: b */
    public final InterfaceC33831c f129222b;

    /* renamed from: c */
    public final String f129223c;

    @NonNull
    /* renamed from: l */
    public static C33834f m136902l(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c) {
        return m136903m(c35258i, interfaceC33831c, null);
    }

    @NonNull
    /* renamed from: m */
    public static C33834f m136903m(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c, @Nullable String str) {
        return new C33834f(c35258i, interfaceC33831c, str);
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: g */
    public void mo289g(@NonNull C34216g.b bVar) {
        bVar.m137622m(C33829a.m136890c(this.f129221a, this.f129222b, this.f129223c));
    }

    @Override // io.noties.markwon.AbstractC34190a, io.noties.markwon.InterfaceC34296i
    /* renamed from: h */
    public void mo135046h(@NonNull C41116a.a aVar) {
        aVar.m166268J(this.f129222b.mo136900a()).m166262D(this.f129222b.background());
    }

    public C33834f(@NonNull C35258i c35258i, @NonNull InterfaceC33831c interfaceC33831c, @Nullable String str) {
        this.f129221a = c35258i;
        this.f129222b = interfaceC33831c;
        this.f129223c = str;
    }
}
