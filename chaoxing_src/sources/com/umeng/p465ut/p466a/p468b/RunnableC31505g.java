package com.umeng.p465ut.p466a.p468b;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.p465ut.p466a.p467a.C31497a;
import com.umeng.p465ut.p466a.p467a.C31498b;
import com.umeng.p465ut.p466a.p469c.C31508c;
import com.umeng.p465ut.p466a.p469c.C31510e;
import com.umeng.p465ut.p470b.p473b.C31516a;
import com.umeng.p465ut.p470b.p473b.C31519d;
import com.umeng.p465ut.p470b.p473b.C31520e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.ut.a.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC31505g implements Runnable {

    /* renamed from: a */
    private static volatile boolean f120935a;

    /* renamed from: a */
    private Context f120936a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    private void m127247a() {
        C31510e.m127269c();
        if (C31508c.m127257b(this.f120936a) && !f120935a) {
            f120935a = true;
            if (C31519d.m127289a(this.f120936a).m127302b()) {
                try {
                    m127250b();
                    f120935a = false;
                } catch (Throwable unused) {
                    f120935a = false;
                }
            }
        }
    }

    /* renamed from: b */
    private void m127250b() {
        C31510e.m127269c();
        String strM127249b = m127249b();
        if (TextUtils.isEmpty(strM127249b)) {
            C31510e.m127265a("postData is empty", new Object[0]);
        } else if (m127248a(strM127249b)) {
            C31510e.m127265a("", "upload success");
        } else {
            C31510e.m127265a("", "upload fail");
        }
    }

    public RunnableC31505g(Context context) {
        this.f120936a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                Thread.sleep(C31516a.m127283b());
            } catch (Exception unused) {
            }
            m127247a();
        } catch (Throwable th2) {
            C31510e.m127264a("", th2, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: a */
    private boolean m127248a(String str) throws Throwable {
        C31499a c31499aM127246a = C31500b.m127246a("https://audid.umeng.com/v3/a/audid/req", str, true);
        if (c31499aM127246a == null) {
            return false;
        }
        return C31520e.m127306a(c31499aM127246a);
    }

    /* renamed from: b */
    private String m127249b() {
        String strM127285i = C31516a.m127282a().m127285i();
        if (TextUtils.isEmpty(strM127285i)) {
            return null;
        }
        String strM127242a = C31497a.m127242a(strM127285i);
        if (C31510e.m127266a()) {
            C31510e.m127268b("", strM127242a);
        }
        return C31498b.m127244b(strM127242a);
    }
}
