package cn.fly.mgs.p051a;

import android.text.TextUtils;
import cn.fly.commons.C2863f;
import cn.fly.tools.network.NetCommunicator;
import java.util.HashMap;

/* renamed from: cn.fly.mgs.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2908f {

    /* renamed from: a */
    private static volatile C2908f f3744a;

    /* renamed from: c */
    private volatile String f3746c;

    /* renamed from: e */
    private volatile boolean f3748e;

    /* renamed from: f */
    private volatile String f3749f;

    /* renamed from: b */
    private volatile boolean f3745b = false;

    /* renamed from: d */
    private byte[] f3747d = new byte[0];

    /* renamed from: a */
    public static C2908f m3956a() {
        if (f3744a == null) {
            synchronized (C2908f.class) {
                try {
                    if (f3744a == null) {
                        f3744a = new C2908f();
                    }
                } finally {
                }
            }
        }
        return f3744a;
    }

    /* renamed from: b */
    public void m3958b() {
        if (this.f3745b) {
            C2907e.m3950a().m3951a("MgsGlobal already initialized");
        } else {
            new AbstractC2910h() { // from class: cn.fly.mgs.a.f.1
                @Override // cn.fly.tools.utils.AbstractC3009j
                /* renamed from: a */
                public void mo3099a() throws Throwable {
                    C2907e.m3950a().m3951a("MgsGlobal init: start");
                    C2908f.this.m3962f();
                    C2908f.this.f3745b = true;
                    C2907e.m3950a().m3951a("MgsGlobal init: done");
                }
            }.start();
        }
    }

    /* renamed from: c */
    public String m3959c() {
        if (TextUtils.isEmpty(this.f3746c)) {
            C2907e.m3950a().m3954b("WARNING: getDuidQuick got null!");
        }
        return this.f3746c;
    }

    /* renamed from: d */
    public boolean m3960d() {
        return this.f3748e;
    }

    /* renamed from: e */
    public String m3961e() {
        return this.f3749f;
    }

    /* renamed from: f */
    public String m3962f() {
        HashMap<String, Object> mapM3524b;
        if (TextUtils.isEmpty(this.f3746c)) {
            synchronized (this.f3747d) {
                try {
                    if (TextUtils.isEmpty(this.f3746c) && (mapM3524b = C2863f.m3524b(null)) != null) {
                        this.f3746c = (String) mapM3524b.get(NetCommunicator.KEY_DUID);
                        this.f3748e = ((Boolean) mapM3524b.get(NetCommunicator.KEY_IS_MODIFIED)).booleanValue();
                        this.f3749f = (String) mapM3524b.get(NetCommunicator.KEY_DUID_PREVIOUS);
                        C2907e.m3950a().m3951a("MC Global -> duid: " + this.f3746c + ", duidPre: " + this.f3749f + ", isModified: " + this.f3748e);
                    }
                } finally {
                }
            }
        }
        return this.f3746c;
    }

    private C2908f() {
    }
}
