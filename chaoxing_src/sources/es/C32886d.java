package es;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import okhttp3.OkHttpClient;
import p678j9.C35095f;
import p678j9.InterfaceC35101l;
import p678j9.InterfaceC35105p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: es.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32886d implements InterfaceC35101l {

    /* renamed from: c */
    public static volatile OkHttpClient f126738c;

    /* renamed from: d */
    public static InterfaceC32884b f126739d;

    /* renamed from: e */
    public static InterfaceC32897o f126740e;

    /* renamed from: a */
    public final InterfaceC32884b f126741a = f126739d;

    /* renamed from: b */
    public final InterfaceC32897o f126742b = f126740e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.d$a */
    public class a implements InterfaceC35105p {
        @Override // p678j9.InterfaceC35105p
        /* renamed from: a */
        public void mo133704a() {
            OkHttpClient unused = C32886d.f126738c = null;
        }
    }

    static {
        C35095f.m139222d(new a());
    }

    /* renamed from: c */
    public static C32886d m133702c() {
        return new C32886d();
    }

    /* renamed from: d */
    public static void m133703d(@NonNull InterfaceC32884b interfaceC32884b, @NonNull InterfaceC32897o interfaceC32897o) {
        f126739d = interfaceC32884b;
        f126740e = interfaceC32897o;
        f126738c = null;
    }

    @Override // p678j9.InterfaceC35101l
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo132527a() {
        if (this.f126741a == null || this.f126742b == null) {
            throw new RuntimeException("clientId 没有初始化");
        }
        if (f126738c == null) {
            synchronized (C32886d.class) {
                try {
                    if (f126738c == null) {
                        OkHttpClient.Builder builderAddInterceptor = C35095f.m139226h().newBuilder().addInterceptor(new C32887e(this.f126741a, this.f126742b));
                        f126738c = !C0264s.m968a(builderAddInterceptor) ? builderAddInterceptor.build() : NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
                    }
                } finally {
                }
            }
        }
        return f126738c;
    }
}
