package cn.fly.verify.util;

import cn.fly.verify.C3596u;
import cn.fly.verify.C3634v;

/* renamed from: cn.fly.verify.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3624m {

    /* renamed from: a */
    private boolean f6785a;

    /* renamed from: b */
    private Object f6786b;

    /* renamed from: c */
    private String f6787c;

    /* renamed from: d */
    private C3596u f6788d;

    /* renamed from: a */
    public synchronized Object m9105a() {
        if (!this.f6785a) {
            this.f6786b = null;
            this.f6785a = true;
            C3634v.m9147a(this.f6787c + " do lock");
            return null;
        }
        try {
            C3634v.m9147a(this.f6787c + " wait lock");
            wait();
            C3634v.m9147a(this.f6787c + " after wait, result = " + this.f6786b);
            return this.f6786b;
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public synchronized Object m9108b() {
        if (!this.f6785a) {
            return null;
        }
        try {
            C3634v.m9147a(this.f6787c + " wait lock");
            wait();
            C3634v.m9147a(this.f6787c + " after wait, result = " + this.f6786b);
            return this.f6786b;
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public void m9106a(C3596u c3596u) {
        this.f6788d = c3596u;
        C3634v.m9147a("last:" + c3596u.m9018e());
    }

    /* renamed from: c */
    public C3596u m9109c() {
        C3634v.m9147a("last:" + this.f6788d.m9018e());
        return this.f6788d;
    }

    public C3624m(String str) {
        this.f6787c = str == null ? getClass().getSimpleName() : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000c A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:8:0x0008, B:10:0x000c), top: B:19:0x0008, outer: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m9107a(Object obj) {
        if (obj != null) {
            this.f6786b = obj;
            try {
                if (this.f6785a) {
                    C3634v.m9147a(this.f6787c + " notify wait");
                    notifyAll();
                    this.f6785a = false;
                }
            } catch (Throwable th2) {
                C3634v.m9148a(th2);
            }
        } else if (this.f6785a) {
        }
    }
}
