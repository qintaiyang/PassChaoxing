package p801o4;

import java.util.concurrent.Executor;
import p776n4.C37872e;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38090e implements InterfaceC37869b.a {
    @Override // p776n4.InterfaceC37869b.a
    /* renamed from: b */
    public <T> InterfaceC37869b<T> mo155843b(InterfaceC37870c<T> callable, Executor executor) {
        return new C38089d(callable, executor);
    }

    @Override // p776n4.InterfaceC37869b.b
    /* renamed from: a */
    public <T> InterfaceC37869b<T> mo155844a(InterfaceC37870c<T> callable) {
        return mo155843b(callable, C37872e.m155845a());
    }
}
