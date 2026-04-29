package e10;

import kotlin.jvm.internal.C35645f0;
import org.webrtc.C38796j;
import org.webrtc.EglBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e10.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32689e {

    /* renamed from: a */
    public static final C32689e f126209a = new C32689e();

    /* renamed from: b */
    public static final EglBase f126210b;

    static {
        EglBase eglBaseM158562b = C38796j.m158562b();
        C35645f0.m144275o(eglBaseM158562b, "create(...)");
        f126210b = eglBaseM158562b;
    }

    /* renamed from: a */
    public static final EglBase.Context m132907a() {
        EglBase.Context eglBaseContext = f126210b.getEglBaseContext();
        C35645f0.m144275o(eglBaseContext, "getEglBaseContext(...)");
        return eglBaseContext;
    }
}
