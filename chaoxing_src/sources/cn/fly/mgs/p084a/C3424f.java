package cn.fly.mgs.p084a;

import android.text.TextUtils;
import cn.fly.commons.C3379f;
import cn.fly.tools.network.NetCommunicator;
import java.util.HashMap;

/* renamed from: cn.fly.mgs.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3424f {

    /* renamed from: a */
    private static volatile C3424f f5451a;

    /* renamed from: c */
    private volatile String f5453c;

    /* renamed from: e */
    private volatile boolean f5455e;

    /* renamed from: f */
    private volatile String f5456f;

    /* renamed from: b */
    private volatile boolean f5452b = false;

    /* renamed from: d */
    private byte[] f5454d = new byte[0];

    /* renamed from: a */
    public static C3424f m7247a() {
        if (f5451a == null) {
            synchronized (C3424f.class) {
                try {
                    if (f5451a == null) {
                        f5451a = new C3424f();
                    }
                } finally {
                }
            }
        }
        return f5451a;
    }

    /* renamed from: b */
    public void m7249b() {
        if (this.f5452b) {
            C3423e.m7241a().m7242a("MgsGlobal already initialized");
        } else {
            new AbstractC3426h() { // from class: cn.fly.mgs.a.f.1
                @Override // cn.fly.tools.utils.AbstractC3525j
                /* renamed from: a */
                public void mo6390a() throws Throwable {
                    C3423e.m7241a().m7242a("MgsGlobal init: start");
                    C3424f.this.m7253f();
                    C3424f.this.f5452b = true;
                    C3423e.m7241a().m7242a("MgsGlobal init: done");
                }
            }.start();
        }
    }

    /* renamed from: c */
    public String m7250c() {
        if (TextUtils.isEmpty(this.f5453c)) {
            C3423e.m7241a().m7245b("WARNING: getDuidQuick got null!");
        }
        return this.f5453c;
    }

    /* renamed from: d */
    public boolean m7251d() {
        return this.f5455e;
    }

    /* renamed from: e */
    public String m7252e() {
        return this.f5456f;
    }

    /* renamed from: f */
    public String m7253f() {
        HashMap<String, Object> mapM6815b;
        if (TextUtils.isEmpty(this.f5453c)) {
            synchronized (this.f5454d) {
                try {
                    if (TextUtils.isEmpty(this.f5453c) && (mapM6815b = C3379f.m6815b(null)) != null) {
                        this.f5453c = (String) mapM6815b.get(NetCommunicator.KEY_DUID);
                        this.f5455e = ((Boolean) mapM6815b.get(NetCommunicator.KEY_IS_MODIFIED)).booleanValue();
                        this.f5456f = (String) mapM6815b.get(NetCommunicator.KEY_DUID_PREVIOUS);
                        C3423e.m7241a().m7242a("MC Global -> duid: " + this.f5453c + ", duidPre: " + this.f5456f + ", isModified: " + this.f5455e);
                    }
                } finally {
                }
            }
        }
        return this.f5453c;
    }

    private C3424f() {
    }
}
