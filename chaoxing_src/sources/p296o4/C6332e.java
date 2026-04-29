package p296o4;

import java.util.concurrent.Executor;
import p286n4.C6288e;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6332e implements InterfaceC6285b.a {
    @Override // p286n4.InterfaceC6285b.a
    /* renamed from: b */
    public <T> InterfaceC6285b<T> mo20991b(InterfaceC6286c<T> callable, Executor executor) {
        return new C6331d(callable, executor);
    }

    @Override // p286n4.InterfaceC6285b.b
    /* renamed from: a */
    public <T> InterfaceC6285b<T> mo20992a(InterfaceC6286c<T> callable) {
        return mo20991b(callable, C6288e.m20993a());
    }
}
