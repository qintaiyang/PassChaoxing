package com.chaoxing.mobile.main;

import android.content.Context;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.study.account.model.Account;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16966d {

    /* renamed from: b */
    public Context f60342b;

    /* renamed from: d */
    public InterfaceC16967e<Resource> f60344d;

    /* renamed from: e */
    public C21586v.w f60345e;

    /* renamed from: a */
    public List<Resource> f60341a = new ArrayList();

    /* renamed from: c */
    public boolean f60343c = false;

    /* renamed from: f */
    public boolean f60346f = false;

    /* renamed from: g */
    public C21586v.y f60347g = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.d$a */
    public class a implements C21586v.w {
        public a() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.w
        /* renamed from: b */
        public void mo65712b(Context context, List<Resource> resourceList, Account user) {
            synchronized (MyAndFriendsSubDataFragment.class) {
                try {
                    C16966d.this.f60346f = false;
                    C16966d.this.f60341a.clear();
                    C16966d.this.f60341a.addAll(resourceList);
                    if (C16966d.this.f60341a.isEmpty() && !C16966d.this.f60343c) {
                        C16966d.this.m65709j();
                    }
                    C16966d.this.f60344d.mo65716a(C16966d.this.f60341a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.w
        /* renamed from: a */
        public void mo65711a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.d$b */
    public class b implements C21586v.y {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: b */
        public void mo65714b() {
            C16966d.this.f60343c = true;
            C16966d.this.m65708i();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: c */
        public void mo65715c() {
            C16966d.this.f60343c = true;
            C16966d.this.m65708i();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.y
        /* renamed from: a */
        public void mo65713a() {
        }
    }

    /* renamed from: h */
    public void m65707h() {
        if (this.f60346f) {
            return;
        }
        this.f60346f = true;
        m65708i();
    }

    public C16966d(InterfaceC16967e onResourceReadyListener, Context context) {
        this.f60342b = context;
        this.f60344d = onResourceReadyListener;
        C21586v.m85230F().m85278g0(this.f60347g);
        this.f60345e = new a();
    }

    /* renamed from: i */
    public final void m65708i() {
        C21586v.m85230F().m85261P(this.f60342b, this.f60345e);
    }

    /* renamed from: j */
    public final void m65709j() {
        C21586v.m85230F().m85278g0(this.f60347g);
        C21586v.m85230F().m85272a0(this.f60342b);
    }

    /* renamed from: k */
    public void m65710k() {
        C21586v.m85230F().m85274c0(this.f60347g);
    }
}
