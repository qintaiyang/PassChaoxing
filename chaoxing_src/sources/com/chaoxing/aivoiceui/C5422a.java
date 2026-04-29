package com.chaoxing.aivoiceui;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aivoiceui.C5422a;
import com.chaoxing.aivoiceui.p176ui.view.AiCustomerDialog;
import p179d1.C5684o;
import p402y4.C7809a;
import p402y4.C7811c;
import r40.g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5422a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f15740a;

        public b(Activity activity) {
            this.f15740a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i9) {
            C5138i.m15596j(this.f15740a, C5421R.string.cxai_please_allow_audio_permission).m15614s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$c */
    public interface c {
        /* renamed from: a */
        void mo16994a();

        /* renamed from: b */
        void mo16995b();

        void onError(Throwable th);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$a */
    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i9) {
            C5422a.m16990h();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m16985a(c cVar, Throwable th) {
        if (cVar != null) {
            cVar.onError(th);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m16986b(c cVar, Throwable th) {
        if (cVar != null) {
            cVar.onError(th);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m16987c(c cVar, C7809a c7809a) {
        if (c7809a.f24234b) {
            if (cVar != null) {
                cVar.mo16994a();
            }
        } else {
            if (cVar != null) {
                cVar.mo16995b();
            }
            if (c7809a.f24235c) {
                return;
            }
            m16991i();
        }
    }

    /* renamed from: g */
    public static boolean m16989g(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0;
    }

    /* renamed from: e */
    public void m16992e(Fragment fragment, final c cVar) {
        new C7811c(fragment).m25794q("android.permission.RECORD_AUDIO").subscribe(new g() { // from class: b7.d
            public final void accept(Object obj) {
                C5422a.m16988d(cVar, (Boolean) obj);
            }
        }, new g() { // from class: b7.e
            public final void accept(Object obj) {
                C5422a.m16986b(cVar, (Throwable) obj);
            }
        });
    }

    /* renamed from: f */
    public void m16993f(Fragment fragment, final c cVar) {
        new C7811c(fragment).m25795r("android.permission.RECORD_AUDIO").subscribe(new g() { // from class: b7.b
            public final void accept(Object obj) {
                C5422a.m16987c(cVar, (C7809a) obj);
            }
        }, new g() { // from class: b7.c
            public final void accept(Object obj) {
                C5422a.m16985a(cVar, (Throwable) obj);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ void m16988d(c cVar, Boolean bool) {
        if (bool.booleanValue() && cVar != null) {
            cVar.mo16994a();
        }
    }

    /* renamed from: h */
    public static void m16990h() {
        try {
            Application applicationG = a5.b.f().g();
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", applicationG.getPackageName(), null));
            intent.addFlags(C5684o.f17438p);
            applicationG.startActivity(intent);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: i */
    public static void m16991i() {
        Activity activityH = a5.b.f().h();
        AiCustomerDialog aiCustomerDialog = new AiCustomerDialog(activityH);
        aiCustomerDialog.m18846u(C5421R.string.cxai_require_permission);
        aiCustomerDialog.m18822C(activityH.getString(C5421R.string.cxai_allow_audio_prompt));
        aiCustomerDialog.m18831L(C5421R.string.cxai_permission_to_set, new a());
        aiCustomerDialog.m18826G(android.R.string.cancel, new b(activityH));
        aiCustomerDialog.setCanceledOnTouchOutside(false);
        aiCustomerDialog.setCancelable(false);
        aiCustomerDialog.show();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.a$d */
    public static class d implements c {
        @Override // com.chaoxing.aivoiceui.C5422a.c
        /* renamed from: a */
        public void mo16994a() {
        }

        @Override // com.chaoxing.aivoiceui.C5422a.c
        /* renamed from: b */
        public void mo16995b() {
        }

        @Override // com.chaoxing.aivoiceui.C5422a.c
        public void onError(Throwable th) {
        }
    }
}
