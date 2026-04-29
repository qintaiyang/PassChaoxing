package p1096xr;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Observer;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import com.chaoxing.securitylib.cert.OnlineCert;
import com.chaoxing.securitylib.oaid.OAidError;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import p1060wr.C41228b;
import p1060wr.C41229c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xr.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41467h {

    /* renamed from: h */
    public static final int f150773h = 1;

    /* renamed from: i */
    public static final int f150774i = 2;

    /* renamed from: j */
    public static final int f150775j = 3;

    /* renamed from: a */
    public Context f150776a;

    /* renamed from: b */
    public c f150777b;

    /* renamed from: c */
    public boolean f150778c;

    /* renamed from: d */
    public volatile int f150779d;

    /* renamed from: e */
    public String f150780e;

    /* renamed from: f */
    public final Handler f150781f;

    /* renamed from: g */
    public C41460a f150782g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xr.h$a */
    public class a implements IPermissionCallbackListener {
        public a() {
        }

        @Override // com.bun.miitmdid.interfaces.IPermissionCallbackListener
        public void onAskAgain(List<String> list) {
            C41467h.this.f150779d = 3;
            C41467h.this.f150780e = OAidError.ERROR_RETURN_PERMISSION_DENIED.value();
        }

        @Override // com.bun.miitmdid.interfaces.IPermissionCallbackListener
        public void onDenied(List<String> list) {
            C41467h.this.f150779d = 3;
            C41467h.this.f150780e = OAidError.ERROR_RETURN_PERMISSION_DENIED.value();
        }

        @Override // com.bun.miitmdid.interfaces.IPermissionCallbackListener
        public void onGranted(String[] strArr) {
            C41467h.this.m167847q(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xr.h$b */
    public static final class b {

        /* renamed from: a */
        public static final C41467h f150784a = new C41467h(null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xr.h$c */
    public interface c {
        /* renamed from: a */
        void mo94028a();
    }

    public /* synthetic */ C41467h(a aVar) {
        this();
    }

    /* renamed from: m */
    public final synchronized void m167844m(final Context context, String str, final boolean z11) {
        int iInitSdk;
        if (this.f150778c) {
            MdidSdkHelper.setGlobalTimeout(5000L);
            iInitSdk = MdidSdkHelper.InitSdk(context, true, true, false, false, new IIdentifierListener() { // from class: xr.d
                @Override // com.bun.miitmdid.interfaces.IIdentifierListener
                public final void onSupport(IdSupplier idSupplier) {
                    C41467h.m167833c(this.f150765a, context, z11, idSupplier);
                }
            });
            if (iInitSdk != 1008610) {
                this.f150779d = 3;
                this.f150780e = OAidError.errorOAid(iInitSdk);
            }
            m167849s("OAid_SDK初始化:" + OAidError.msg(iInitSdk));
        } else {
            try {
                this.f150778c = MdidSdkHelper.InitCert(context, str);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                MdidSdkHelper.setGlobalTimeout(5000L);
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                iInitSdk = MdidSdkHelper.InitSdk(context, true, true, false, false, new IIdentifierListener() { // from class: xr.d
                    @Override // com.bun.miitmdid.interfaces.IIdentifierListener
                    public final void onSupport(IdSupplier idSupplier) {
                        C41467h.m167833c(this.f150765a, context, z11, idSupplier);
                    }
                });
            } catch (Throwable th4) {
                th4.printStackTrace();
                iInitSdk = 0;
            }
            if (iInitSdk != 1008610 && iInitSdk != 1008614) {
                this.f150779d = 3;
                this.f150780e = OAidError.errorOAid(iInitSdk);
            }
            m167849s("OAid_SDK初始化:" + OAidError.msg(iInitSdk));
        }
    }

    /* renamed from: q */
    public final void m167847q(final boolean z11) {
        this.f150779d = 1;
        new Thread(new Runnable() { // from class: xr.c
            @Override // java.lang.Runnable
            public final void run() {
                C41467h.m167834d(this.f150763a, z11);
            }
        }).start();
    }

    static {
        System.loadLibrary("msaoaidsec");
    }

    public C41467h() {
        this.f150780e = "";
        this.f150781f = new Handler(Looper.getMainLooper());
        this.f150782g = C41460a.m167821a();
    }

    /* renamed from: a */
    public static /* synthetic */ void m167831a(C41467h c41467h) {
        c cVar = c41467h.f150777b;
        if (cVar != null) {
            cVar.mo94028a();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m167833c(final C41467h c41467h, final Context context, boolean z11, IdSupplier idSupplier) {
        if (idSupplier != null) {
            c41467h.getClass();
            if (idSupplier.isSupported()) {
                if (!idSupplier.isLimited()) {
                    c41467h.f150779d = 2;
                    String oaid = idSupplier.getOAID();
                    if (m167840n(oaid)) {
                        String strM167851b = C41468i.m167851b(context);
                        C41468i.m167854e(context, oaid);
                        c41467h.f150780e = oaid;
                        if (TextUtils.isEmpty(strM167851b) || TextUtils.equals(strM167851b, oaid)) {
                            return;
                        }
                        c41467h.m167845o();
                        return;
                    }
                    return;
                }
                if (z11 && idSupplier.isSupportRequestOAIDPermission()) {
                    c41467h.f150781f.post(new Runnable() { // from class: xr.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f150771a.m167846p(context);
                        }
                    });
                    return;
                }
            }
        }
        c41467h.f150779d = 3;
        c41467h.f150780e = OAidError.errorOAid(idSupplier);
        c41467h.m167849s("OAid_SDK返回失败：" + c41467h.f150780e);
    }

    /* renamed from: d */
    public static /* synthetic */ void m167834d(C41467h c41467h, boolean z11) {
        String strM166728g = C41228b.m166728g(c41467h.f150776a, c41467h.f150782g);
        if (TextUtils.isEmpty(strM166728g)) {
            strM166728g = "";
        }
        c41467h.m167844m(c41467h.f150776a, strM166728g, z11);
    }

    /* renamed from: j */
    public static C41467h m167839j() {
        return b.f150784a;
    }

    /* renamed from: k */
    public String m167842k() {
        String strM167851b = (TextUtils.isEmpty(this.f150780e) || OAidError.isErrorOAid(this.f150780e)) ? C41468i.m167851b(this.f150776a) : "";
        return TextUtils.isEmpty(strM167851b) ? this.f150779d == 1 ? OAidError.OAID_LOADING.value() : this.f150780e : strM167851b;
    }

    /* renamed from: l */
    public String m167843l() {
        return C41468i.m167851b(this.f150776a);
    }

    /* renamed from: o */
    public final void m167845o() {
        this.f150781f.postDelayed(new Runnable() { // from class: xr.e
            @Override // java.lang.Runnable
            public final void run() {
                C41467h.m167831a(this.f150768a);
            }
        }, 5000L);
    }

    /* renamed from: p */
    public final void m167846p(Context context) {
        MdidSdkHelper.requestOAIDPermission(context, new a());
    }

    /* renamed from: s */
    public final void m167849s(String str) {
        if (this.f150782g.m167825e()) {
            Log.d("cx_oaid::", str);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m167832b(C41467h c41467h, OnlineCert onlineCert, C41229c c41229c) {
        c41467h.getClass();
        if (c41229c.m166736e() == -1) {
            c41467h.m167849s("oaid cert is the latest version");
        } else {
            if (c41229c.m166736e() == 1) {
                C41228b.m166731j(c41467h.f150776a, onlineCert);
                c41467h.f150778c = false;
                c41467h.m167847q(true);
                return;
            }
            c41467h.m167849s("oaid cert update failed");
        }
    }

    /* renamed from: n */
    public static boolean m167840n(String str) {
        if (!TextUtils.isEmpty(str)) {
            String strReplace = str.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            return !TextUtils.equals(C41461b.m167830a("0", strReplace.length()), strReplace);
        }
        return false;
    }

    /* renamed from: i */
    public void m167841i(final OnlineCert onlineCert) {
        if (onlineCert.getCertificateVersion() > this.f150782g.m167823c()) {
            OnlineCert onlineCertM166724c = C41228b.m166724c(this.f150776a);
            if (this.f150782g.m167824d() != null) {
                this.f150782g.m167824d().mo166742a(this.f150776a, onlineCert, onlineCertM166724c).observeForever(new Observer() { // from class: xr.f
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C41467h.m167832b(this.f150769a, onlineCert, (C41229c) obj);
                    }
                });
            }
        }
    }

    /* renamed from: r */
    public void m167848r(Context context, C41460a c41460a, c cVar) {
        this.f150776a = context.getApplicationContext();
        if (c41460a != null) {
            this.f150782g = c41460a;
        }
        this.f150777b = cVar;
        String strM167851b = C41468i.m167851b(context);
        if (!TextUtils.isEmpty(strM167851b) && !m167840n(strM167851b)) {
            C41468i.m167854e(context, "");
        }
        m167847q(true);
    }
}
