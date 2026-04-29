package com.chaoxing.aivoiceui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aivoiceui.C5948a;
import com.chaoxing.aivoiceui.p209ui.view.AiCustomerDialog;
import p006a5.C0092b;
import p1110y4.C41538a;
import p1110y4.C41540c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5948a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f17467a;

        public b(Activity activity) {
            this.f17467a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C5664i.m18856j(this.f17467a, C5947R.string.cxai_please_allow_audio_permission).m18874s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$c */
    public interface c {
        /* renamed from: a */
        void mo20253a();

        /* renamed from: b */
        void mo20254b();

        void onError(Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$a */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C5948a.m20249h();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m20244a(c cVar, Throwable th2) {
        if (cVar != null) {
            cVar.onError(th2);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m20245b(c cVar, Throwable th2) {
        if (cVar != null) {
            cVar.onError(th2);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m20246c(c cVar, C41538a c41538a) {
        if (c41538a.f150906b) {
            if (cVar != null) {
                cVar.mo20253a();
            }
        } else {
            if (cVar != null) {
                cVar.mo20254b();
            }
            if (c41538a.f150907c) {
                return;
            }
            m20250i();
        }
    }

    /* renamed from: g */
    public static boolean m20248g(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0;
    }

    /* renamed from: e */
    public void m20251e(Fragment fragment, final c cVar) {
        new C41540c(fragment).m168057q("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: b7.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C5948a.m20247d(cVar, (Boolean) obj);
            }
        }, new InterfaceC39432g() { // from class: b7.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C5948a.m20245b(cVar, (Throwable) obj);
            }
        });
    }

    /* renamed from: f */
    public void m20252f(Fragment fragment, final c cVar) {
        new C41540c(fragment).m168058r("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: b7.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C5948a.m20246c(cVar, (C41538a) obj);
            }
        }, new InterfaceC39432g() { // from class: b7.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C5948a.m20244a(cVar, (Throwable) obj);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ void m20247d(c cVar, Boolean bool) {
        if (bool.booleanValue() && cVar != null) {
            cVar.mo20253a();
        }
    }

    /* renamed from: h */
    public static void m20249h() {
        try {
            Application applicationM385g = C0092b.m378f().m385g();
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", applicationM385g.getPackageName(), null));
            intent.addFlags(268435456);
            applicationM385g.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public static void m20250i() {
        Activity activityM386h = C0092b.m378f().m386h();
        AiCustomerDialog aiCustomerDialog = new AiCustomerDialog(activityM386h);
        aiCustomerDialog.m22085u(C5947R.string.cxai_require_permission);
        aiCustomerDialog.m22061C(activityM386h.getString(C5947R.string.cxai_allow_audio_prompt));
        aiCustomerDialog.m22070L(C5947R.string.cxai_permission_to_set, new a());
        aiCustomerDialog.m22065G(android.R.string.cancel, new b(activityM386h));
        aiCustomerDialog.setCanceledOnTouchOutside(false);
        aiCustomerDialog.setCancelable(false);
        aiCustomerDialog.show();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$d */
    public static class d implements c {
        @Override // com.chaoxing.aivoiceui.C5948a.c
        /* renamed from: a */
        public void mo20253a() {
        }

        @Override // com.chaoxing.aivoiceui.C5948a.c
        /* renamed from: b */
        public void mo20254b() {
        }

        @Override // com.chaoxing.aivoiceui.C5948a.c
        public void onError(Throwable th2) {
        }
    }
}
