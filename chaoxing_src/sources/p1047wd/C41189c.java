package p1047wd;

import java.util.concurrent.Executor;
import p1015vd.InterfaceC40730b;
import p1015vd.InterfaceC40731c;
import p985ud.C40500e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wd.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41189c implements InterfaceC40730b.a {
    @Override // p1015vd.InterfaceC40730b.a
    /* renamed from: b */
    public <T> InterfaceC40730b<T> mo165578b(InterfaceC40731c<T> callable, Executor executor) {
        return new C41188b(callable, executor);
    }

    @Override // p1015vd.InterfaceC40730b.b
    /* renamed from: a */
    public <T> InterfaceC40730b<T> mo165579a(InterfaceC40731c<T> callable) {
        return mo165578b(callable, C40500e.m164888a());
    }
}
