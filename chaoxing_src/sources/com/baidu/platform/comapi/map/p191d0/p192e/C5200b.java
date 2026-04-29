package com.baidu.platform.comapi.map.p191d0.p192e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.p191d0.C5195a;
import com.baidu.platform.comapi.map.p191d0.C5198d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5200b {

    /* renamed from: a */
    public C5195a.a f15045a;

    /* renamed from: b */
    public C5195a.a f15046b;

    /* renamed from: c */
    public C5195a.a f15047c;

    /* renamed from: d */
    public MotionEvent f15048d;

    /* renamed from: f */
    private a f15050f;

    /* renamed from: e */
    public C5198d f15049e = new C5198d();

    /* renamed from: g */
    private boolean f15051g = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.e.b$a */
    public interface a {
        /* renamed from: a */
        boolean mo16408a(C5200b c5200b);

        /* renamed from: a */
        boolean mo16409a(C5200b c5200b, MotionEvent motionEvent);

        /* renamed from: b */
        boolean mo16410b(C5200b c5200b);
    }

    /* renamed from: a */
    private void m16403a() {
        this.f15049e.m16397b();
        this.f15045a = null;
        this.f15046b = null;
        this.f15047c = null;
        this.f15051g = true;
        this.f15050f.mo16410b(this);
    }

    /* renamed from: b */
    public void m16407b(MotionEvent motionEvent) {
        this.f15048d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.f15051g) {
                m16404a(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    m16403a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.f15051g) {
                    return;
                }
                m16403a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.f15051g) {
            m16405b();
        }
    }

    public C5200b(a aVar) {
        this.f15050f = aVar;
    }

    /* renamed from: c */
    private void m16406c(MotionEvent motionEvent) {
        C5195a.a aVarM16375a = C5195a.a.m16375a(motionEvent);
        C5195a.a aVar = this.f15047c;
        if (aVar == null) {
            aVar = aVarM16375a;
        }
        this.f15046b = aVar;
        this.f15047c = aVarM16375a;
        if (this.f15045a == null) {
            this.f15045a = aVarM16375a;
        }
    }

    /* renamed from: a */
    private void m16404a(MotionEvent motionEvent) {
        this.f15049e.m16396a(motionEvent);
        Pair<C5195a.d, C5195a.d> pairM16398c = this.f15049e.m16398c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((C5195a.d) pairM16398c.first).f15016a) > 0.0d || Math.abs(((C5195a.d) pairM16398c.first).f15017b) > 0.0d || Math.abs(((C5195a.d) pairM16398c.second).f15016a) > 0.0d || Math.abs(((C5195a.d) pairM16398c.second).f15017b) > 0.0d) {
                m16406c(motionEvent);
                this.f15050f.mo16409a(this, motionEvent);
            }
        }
    }

    /* renamed from: b */
    private void m16405b() {
        this.f15049e.m16395a();
        this.f15051g = false;
        this.f15050f.mo16408a(this);
    }
}
