package p321q4;

import java.util.concurrent.Executor;
import p286n4.C6288e;
import p311p4.InterfaceC6611b;
import p311p4.InterfaceC6612c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6684c implements InterfaceC6611b.a {
    @Override // p311p4.InterfaceC6611b.a
    /* renamed from: b */
    public <T> InterfaceC6611b<T> mo21748b(InterfaceC6612c<T> callable, Executor executor) {
        return new C6683b(callable, executor);
    }

    @Override // p311p4.InterfaceC6611b.b
    /* renamed from: a */
    public <T> InterfaceC6611b<T> mo21749a(InterfaceC6612c<T> callable) {
        return mo21748b(callable, C6288e.m20993a());
    }
}
