package cn.fly.mgs.p036a;

import android.text.TextUtils;
import cn.fly.commons.C2780f;
import cn.fly.tools.network.NetCommunicator;
import java.util.HashMap;

/* renamed from: cn.fly.mgs.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2825f {

    /* renamed from: a */
    private static volatile C2825f f3502a;

    /* renamed from: c */
    private volatile String f3504c;

    /* renamed from: e */
    private volatile boolean f3506e;

    /* renamed from: f */
    private volatile String f3507f;

    /* renamed from: b */
    private volatile boolean f3503b = false;

    /* renamed from: d */
    private byte[] f3505d = new byte[0];

    /* renamed from: a */
    public static C2825f m3767a() {
        if (f3502a == null) {
            synchronized (C2825f.class) {
                try {
                    if (f3502a == null) {
                        f3502a = new C2825f();
                    }
                } finally {
                }
            }
        }
        return f3502a;
    }

    /* renamed from: b */
    public void m3769b() {
        if (this.f3503b) {
            C2824e.m3761a().m3762a("MgsGlobal already initialized");
        } else {
            new AbstractC2827h() { // from class: cn.fly.mgs.a.f.1
                /* renamed from: a */
                public void m3774a() throws Throwable {
                    C2824e.m3761a().m3762a("MgsGlobal init: start");
                    C2825f.this.m3773f();
                    C2825f.this.f3503b = true;
                    C2824e.m3761a().m3762a("MgsGlobal init: done");
                }
            }.start();
        }
    }

    /* renamed from: c */
    public String m3770c() {
        if (TextUtils.isEmpty(this.f3504c)) {
            C2824e.m3761a().m3765b("WARNING: getDuidQuick got null!");
        }
        return this.f3504c;
    }

    /* renamed from: d */
    public boolean m3771d() {
        return this.f3506e;
    }

    /* renamed from: e */
    public String m3772e() {
        return this.f3507f;
    }

    /* renamed from: f */
    public String m3773f() {
        HashMap<String, Object> mapM3245b;
        if (TextUtils.isEmpty(this.f3504c)) {
            synchronized (this.f3505d) {
                try {
                    if (TextUtils.isEmpty(this.f3504c) && (mapM3245b = C2780f.m3245b(null)) != null) {
                        this.f3504c = (String) mapM3245b.get(NetCommunicator.KEY_DUID);
                        this.f3506e = ((Boolean) mapM3245b.get("isModified")).booleanValue();
                        this.f3507f = (String) mapM3245b.get("duidPrevious");
                        C2824e.m3761a().m3762a("MC Global -> duid: " + this.f3504c + ", duidPre: " + this.f3507f + ", isModified: " + this.f3506e);
                    }
                } finally {
                }
            }
        }
        return this.f3504c;
    }

    private C2825f() {
    }
}
