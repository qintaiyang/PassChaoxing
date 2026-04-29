package com.chaoxing.mobile.main;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.loader.Result;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16965c {

    /* renamed from: b */
    public Context f60331b;

    /* renamed from: e */
    public LifecycleOwner f60334e;

    /* renamed from: f */
    public InterfaceC16967e<Resource> f60335f;

    /* renamed from: a */
    public List<Resource> f60330a = new ArrayList();

    /* renamed from: c */
    public boolean f60332c = false;

    /* renamed from: d */
    public Resource f60333d = null;

    /* renamed from: g */
    public boolean f60336g = false;

    /* renamed from: h */
    public C21097f.g0 f60337h = new a();

    /* renamed from: i */
    public C21097f.i0 f60338i = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.c$a */
    public class a implements C21097f.g0 {
        public a() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            C16965c.this.f60336g = false;
            C16965c.this.f60330a.clear();
            C16965c.this.f60330a.addAll(courseList);
            C16965c.this.f60333d = C21097f.m83252H().m83267F();
            if (C16965c.this.f60330a.isEmpty() && !C16965c.this.f60332c) {
                C16965c.this.m65698l();
            }
            C16965c.this.f60335f.mo65716a(C16965c.this.f60330a);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.c$b */
    public class b implements C21097f.i0 {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: a */
        public void mo45379a(List<Resource> courseList, String message, Result result) {
            C16965c.this.f60332c = true;
            C16965c.this.m65697k();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: b */
        public void mo45380b(String message) {
            C16965c.this.f60332c = true;
            C16965c.this.m65697k();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        public void onStart() {
        }
    }

    /* renamed from: i */
    public void m65695i() {
        if (this.f60336g) {
            return;
        }
        this.f60336g = true;
        m65697k();
    }

    /* renamed from: j */
    public Resource m65696j() {
        return this.f60333d;
    }

    public C16965c(Context context, LifecycleOwner owner, InterfaceC16967e onCourseReadyListener) {
        this.f60331b = context.getApplicationContext();
        this.f60335f = onCourseReadyListener;
        this.f60334e = owner;
        C21097f.m83252H().m83283W(this.f60337h);
        C21097f.m83252H().m83284X(this.f60338i);
    }

    /* renamed from: k */
    public final void m65697k() {
        C21097f.m83252H().m83269I(this.f60331b);
    }

    /* renamed from: l */
    public final void m65698l() {
        C21097f.m83252H().m83271K(this.f60331b, this.f60334e);
    }

    /* renamed from: m */
    public void m65699m() {
        C21097f.m83252H().m83276P(this.f60337h);
        C21097f.m83252H().m83278R(this.f60338i);
    }
}
