package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.C2472b;
import anet.channel.util.HttpConstant;
import anet.channel.util.StringUtils;
import anetwork.channel.cookie.C2551a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2574d implements InterfaceRunnableC2571a {

    /* renamed from: c */
    private C2582l f1931c;

    /* renamed from: f */
    private Request f1934f;

    /* renamed from: b */
    private volatile boolean f1930b = false;

    /* renamed from: a */
    volatile Cancelable f1929a = null;

    /* renamed from: d */
    private int f1932d = 0;

    /* renamed from: e */
    private int f1933e = 0;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f1930b = true;
        if (this.f1929a != null) {
            this.f1929a.cancel();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m1895b(C2574d c2574d) {
        int i2 = c2574d.f1933e;
        c2574d.f1933e = i2 + 1;
        return i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1930b) {
            return;
        }
        if (this.f1931c.f1971a.m1883n()) {
            String strM1801j = C2551a.m1801j(this.f1931c.f1971a.m1881l());
            if (!TextUtils.isEmpty(strM1801j)) {
                Request.Builder builderNewBuilder = this.f1934f.newBuilder();
                String str = this.f1934f.getHeaders().get(HttpConstant.COOKIE);
                if (!TextUtils.isEmpty(str)) {
                    strM1801j = StringUtils.concatString(str, "; ", strM1801j);
                }
                builderNewBuilder.addHeader(HttpConstant.COOKIE, strM1801j);
                this.f1934f = builderNewBuilder.build();
            }
        }
        this.f1934f.f1456a.degraded = 2;
        this.f1934f.f1456a.sendBeforeTime = System.currentTimeMillis() - this.f1934f.f1456a.reqStart;
        C2472b.m1604a(this.f1934f, new C2575e(this));
    }

    public C2574d(C2582l c2582l) {
        this.f1931c = c2582l;
        this.f1934f = c2582l.f1971a.m1870a();
    }
}
