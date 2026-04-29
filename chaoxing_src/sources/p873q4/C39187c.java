package p873q4;

import java.util.concurrent.Executor;
import p776n4.C37872e;
import p850p4.InterfaceC38903b;
import p850p4.InterfaceC38904c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39187c implements InterfaceC38903b.a {
    @Override // p850p4.InterfaceC38903b.a
    /* renamed from: b */
    public <T> InterfaceC38903b<T> mo158855b(InterfaceC38904c<T> callable, Executor executor) {
        return new C39186b(callable, executor);
    }

    @Override // p850p4.InterfaceC38903b.b
    /* renamed from: a */
    public <T> InterfaceC38903b<T> mo158856a(InterfaceC38904c<T> callable) {
        return mo158855b(callable, C37872e.m155845a());
    }
}
