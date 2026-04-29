package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36766z1 {
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: a */
    public static final long[] m151001a(int i11, InterfaceC39210l<? super Integer, C36760x1> init) {
        C35645f0.m144276p(init, "init");
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = init.invoke(Integer.valueOf(i12)).m150980q0();
        }
        return C36763y1.m150983h(jArr);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36755w
    @InterfaceC35063f
    /* renamed from: b */
    public static final long[] m151002b(long... elements) {
        C35645f0.m144276p(elements, "elements");
        return elements;
    }
}
