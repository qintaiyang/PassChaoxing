package com.networkbench.agent.impl.p377b;

import android.app.Activity;
import android.os.Looper;
import com.networkbench.agent.impl.data.type.InterfaceC29303l;
import com.networkbench.agent.impl.p377b.p378a.C29130a;
import com.networkbench.agent.impl.p377b.p378a.C29131b;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29140j implements InterfaceC29303l {

    /* renamed from: c */
    private static C29140j f109913c = new C29140j();

    /* renamed from: a */
    private boolean f109914a;

    /* renamed from: b */
    private int f109915b;

    /* renamed from: d */
    private C29130a f109916d = null;

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: a */
    public void mo116987a(Activity activity) {
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: b */
    public void mo116988b(Activity activity) {
        if (this.f109914a) {
            this.f109914a = false;
            return;
        }
        int i11 = this.f109915b + 1;
        this.f109915b = i11;
        if (i11 == 1) {
            m116984h(activity);
        }
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: c */
    public void mo116989c(Activity activity) {
    }

    /* renamed from: a */
    public static C29140j m116981a() {
        return f109913c;
    }

    /* renamed from: c */
    private void m116983c() {
        C29135e.m116964b().m116973f();
        C29130a c29130a = this.f109916d;
        if (c29130a != null) {
            c29130a.m116944b();
        }
    }

    /* renamed from: h */
    private void m116984h(Activity activity) {
        if (C29705p.m119822v().m119848Z() && C29705p.f112228q == 0 && C29705p.m119822v().m119865aB()) {
            m116982b();
        }
    }

    /* renamed from: i */
    private void m116985i(Activity activity) {
        if (C29705p.m119822v().m119848Z() && C29705p.f112228q == 0 && C29705p.m119822v().m119865aB()) {
            m116983c();
        }
    }

    /* renamed from: a */
    public List<C29131b> m116986a(long j11, long j12) {
        C29130a c29130a = this.f109916d;
        if (c29130a != null) {
            return c29130a.m116942a(j11, j12);
        }
        return new ArrayList();
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: e */
    public void mo116991e(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.f109914a = true;
            return;
        }
        int i11 = this.f109915b - 1;
        this.f109915b = i11;
        if (i11 == 0) {
            m116985i(activity);
        }
    }

    /* renamed from: b */
    private void m116982b() {
        C29135e.m116964b().m116972e();
        try {
            C29130a c29130a = new C29130a(C29705p.m119822v().m119866aC(), Looper.getMainLooper().getThread());
            this.f109916d = c29130a;
            c29130a.m116943a();
        } catch (Exception unused) {
            this.f109916d = null;
        }
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: d */
    public void mo116990d(Activity activity) {
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: f */
    public void mo116992f(Activity activity) {
    }

    @Override // com.networkbench.agent.impl.data.type.InterfaceC29303l
    /* renamed from: g */
    public void mo116993g(Activity activity) {
    }
}
