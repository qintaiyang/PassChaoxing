package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.C2668b;
import anet.channel.util.HttpConstant;
import anet.channel.util.StringUtils;
import anetwork.channel.cookie.C2747a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2770d implements InterfaceRunnableC2767a {

    /* renamed from: c */
    private C2778l f2661c;

    /* renamed from: f */
    private Request f2664f;

    /* renamed from: b */
    private volatile boolean f2660b = false;

    /* renamed from: a */
    volatile Cancelable f2659a = null;

    /* renamed from: d */
    private int f2662d = 0;

    /* renamed from: e */
    private int f2663e = 0;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f2660b = true;
        if (this.f2659a != null) {
            this.f2659a.cancel();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m2831b(C2770d c2770d) {
        int i11 = c2770d.f2663e;
        c2770d.f2663e = i11 + 1;
        return i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f2660b) {
            return;
        }
        if (this.f2661c.f2701a.m2819n()) {
            String strM2737j = C2747a.m2737j(this.f2661c.f2701a.m2817l());
            if (!TextUtils.isEmpty(strM2737j)) {
                Request.Builder builderNewBuilder = this.f2664f.newBuilder();
                String str = this.f2664f.getHeaders().get(HttpConstant.COOKIE);
                if (!TextUtils.isEmpty(str)) {
                    strM2737j = StringUtils.concatString(str, "; ", strM2737j);
                }
                builderNewBuilder.addHeader(HttpConstant.COOKIE, strM2737j);
                this.f2664f = builderNewBuilder.build();
            }
        }
        this.f2664f.f2186a.degraded = 2;
        this.f2664f.f2186a.sendBeforeTime = System.currentTimeMillis() - this.f2664f.f2186a.reqStart;
        C2668b.m2540a(this.f2664f, new C2771e(this));
    }

    public C2770d(C2778l c2778l) {
        this.f2661c = c2778l;
        this.f2664f = c2778l.f2701a.m2806a();
    }
}
