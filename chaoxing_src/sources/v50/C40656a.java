package v50;

import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40656a {

    /* renamed from: a */
    @NotNull
    public static final C40656a f148279a = new C40656a();

    /* renamed from: b */
    @InterfaceC38922g
    public static final double f148280b = Math.log(2.0d);

    /* renamed from: c */
    @InterfaceC38922g
    public static final double f148281c;

    /* renamed from: d */
    @InterfaceC38922g
    public static final double f148282d;

    /* renamed from: e */
    @InterfaceC38922g
    public static final double f148283e;

    /* renamed from: f */
    @InterfaceC38922g
    public static final double f148284f;

    /* renamed from: g */
    @InterfaceC38922g
    public static final double f148285g;

    static {
        double dUlp = Math.ulp(1.0d);
        f148281c = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        f148282d = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        f148283e = dSqrt2;
        double d11 = 1;
        f148284f = d11 / dSqrt;
        f148285g = d11 / dSqrt2;
    }
}
