package com.baidu.platform.comapi.map.p158d0.p159e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.p158d0.C4669a;
import com.baidu.platform.comapi.map.p158d0.C4672d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.d0.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4674b {

    /* renamed from: a */
    public C4669a.a f13318a;

    /* renamed from: b */
    public C4669a.a f13319b;

    /* renamed from: c */
    public C4669a.a f13320c;

    /* renamed from: d */
    public MotionEvent f13321d;

    /* renamed from: f */
    private a f13323f;

    /* renamed from: e */
    public C4672d f13322e = new C4672d();

    /* renamed from: g */
    private boolean f13324g = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.d0.e.b$a */
    public interface a {
        /* renamed from: a */
        boolean mo13127a(C4674b c4674b);

        /* renamed from: a */
        boolean mo13128a(C4674b c4674b, MotionEvent motionEvent);

        /* renamed from: b */
        boolean mo13129b(C4674b c4674b);
    }

    /* renamed from: a */
    private void m13122a() {
        this.f13322e.m13116b();
        this.f13318a = null;
        this.f13319b = null;
        this.f13320c = null;
        this.f13324g = true;
        this.f13323f.mo13129b(this);
    }

    /* renamed from: b */
    public void m13126b(MotionEvent motionEvent) {
        this.f13321d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.f13324g) {
                m13123a(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    m13122a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.f13324g) {
                    return;
                }
                m13122a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.f13324g) {
            m13124b();
        }
    }

    public C4674b(a aVar) {
        this.f13323f = aVar;
    }

    /* renamed from: c */
    private void m13125c(MotionEvent motionEvent) {
        C4669a.a aVarM13094a = C4669a.a.m13094a(motionEvent);
        C4669a.a aVar = this.f13320c;
        if (aVar == null) {
            aVar = aVarM13094a;
        }
        this.f13319b = aVar;
        this.f13320c = aVarM13094a;
        if (this.f13318a == null) {
            this.f13318a = aVarM13094a;
        }
    }

    /* renamed from: a */
    private void m13123a(MotionEvent motionEvent) {
        this.f13322e.m13115a(motionEvent);
        Pair<C4669a.d, C4669a.d> pairM13117c = this.f13322e.m13117c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((C4669a.d) pairM13117c.first).f13289a) > 0.0d || Math.abs(((C4669a.d) pairM13117c.first).f13290b) > 0.0d || Math.abs(((C4669a.d) pairM13117c.second).f13289a) > 0.0d || Math.abs(((C4669a.d) pairM13117c.second).f13290b) > 0.0d) {
                m13125c(motionEvent);
                this.f13323f.mo13128a(this, motionEvent);
            }
        }
    }

    /* renamed from: b */
    private void m13124b() {
        this.f13322e.m13114a();
        this.f13324g = false;
        this.f13323f.mo13127a(this);
    }
}
