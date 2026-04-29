package com.chaoxing.mobile.office;

import android.os.Build;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20095g1;
import com.fanzhou.util.C26119y;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20064t1 {

    /* renamed from: c */
    public static final int f73652c = 1;

    /* renamed from: a */
    public final C38876c f73653a;

    /* renamed from: b */
    public final Fragment f73654b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.t1$a */
    public class a implements C20095g1.c {
        public a() {
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: b */
        public void mo79096b(String permission) {
            C20064t1.this.m79093g();
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: c */
        public void mo79097c() {
            C20064t1.this.m79091e();
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        public void onCancel() {
            if (Build.VERSION.SDK_INT < 28) {
                C20064t1.this.m79092f();
            }
        }

        @Override // com.chaoxing.mobile.office.utils.C20095g1.c
        /* renamed from: a */
        public void mo79095a(String permission) {
        }
    }

    /* renamed from: e */
    public final void m79091e() {
        if (!this.f73654b.isAdded() || C26119y.m106919e0(this.f73654b.getActivity())) {
            return;
        }
        this.f73654b.getActivity().finish();
    }

    /* renamed from: f */
    public final void m79092f() {
        if (!this.f73654b.isAdded() || C26119y.m106919e0(this.f73654b.getActivity())) {
            return;
        }
        Fragment fragment = this.f73654b;
        if (fragment instanceof PunchFragment) {
            ((PunchFragment) fragment).m78055ba();
        } else if (fragment instanceof PunchGroupFragment) {
            ((PunchGroupFragment) fragment).m78176ca();
        }
    }

    /* renamed from: h */
    public final void m79094h() {
        if (!this.f73654b.isAdded() || C26119y.m106919e0(this.f73654b.getActivity())) {
            return;
        }
        C20095g1.m79331b(this.f73654b.getActivity(), "android.permission.ACCESS_COARSE_LOCATION", this.f73654b.getString(C8207R.string.permission_get_location), 1, new a(), C20077a2.m79213A(), true);
    }

    public C20064t1(Fragment fragment) {
        this.f73654b = fragment;
        this.f73653a = new C38876c(fragment);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79088b(C20064t1 c20064t1, C38875b c38875b) {
        c20064t1.getClass();
        if (c38875b.f141759b && C20077a2.m79213A()) {
            c20064t1.m79092f();
        } else {
            if (c38875b.f141760c) {
                if (C20077a2.m79213A()) {
                    c20064t1.m79094h();
                    return;
                }
                return;
            }
            c20064t1.m79094h();
        }
    }

    /* renamed from: g */
    public void m79093g() {
        if (!C20077a2.m79213A() || this.f73653a.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
            m79092f();
        }
        if (!this.f73653a.m158736j("android.permission.ACCESS_FINE_LOCATION")) {
            this.f73653a.m158744r("android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.r1
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    C20064t1.m79088b(this.f73641a, (C38875b) obj);
                }
            }, new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.s1
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    this.f73648a.m79094h();
                }
            });
        }
    }
}
