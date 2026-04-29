package cn.fly.verify.util;

import cn.fly.verify.C3080u;
import cn.fly.verify.C3118v;

/* renamed from: cn.fly.verify.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3108m {

    /* renamed from: a */
    private boolean f5078a;

    /* renamed from: b */
    private Object f5079b;

    /* renamed from: c */
    private String f5080c;

    /* renamed from: d */
    private C3080u f5081d;

    /* renamed from: a */
    public synchronized Object m5814a() {
        if (!this.f5078a) {
            this.f5079b = null;
            this.f5078a = true;
            C3118v.m5856a(this.f5080c + " do lock");
            return null;
        }
        try {
            C3118v.m5856a(this.f5080c + " wait lock");
            wait();
            C3118v.m5856a(this.f5080c + " after wait, result = " + this.f5079b);
            return this.f5079b;
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }

    /* renamed from: b */
    public synchronized Object m5817b() {
        if (!this.f5078a) {
            return null;
        }
        try {
            C3118v.m5856a(this.f5080c + " wait lock");
            wait();
            C3118v.m5856a(this.f5080c + " after wait, result = " + this.f5079b);
            return this.f5079b;
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }

    /* renamed from: a */
    public void m5815a(C3080u c3080u) {
        this.f5081d = c3080u;
        C3118v.m5856a("last:" + c3080u.m5727e());
    }

    /* renamed from: c */
    public C3080u m5818c() {
        C3118v.m5856a("last:" + this.f5081d.m5727e());
        return this.f5081d;
    }

    public C3108m(String str) {
        this.f5080c = str == null ? getClass().getSimpleName() : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000c A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:8:0x0008, B:10:0x000c), top: B:19:0x0008, outer: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m5816a(Object obj) {
        if (obj != null) {
            this.f5079b = obj;
            try {
                if (this.f5078a) {
                    C3118v.m5856a(this.f5080c + " notify wait");
                    notifyAll();
                    this.f5078a = false;
                }
            } catch (Throwable th) {
                C3118v.m5857a(th);
            }
        } else if (this.f5078a) {
        }
    }
}
