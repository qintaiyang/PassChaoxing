package com.chaoxing.mobile.login;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerShowSoftKeyActivity;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.login.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16753a {

    /* renamed from: a */
    public static final int f59628a = -1;

    /* renamed from: b */
    public static final int f59629b = 0;

    /* renamed from: c */
    public static final int f59630c = 1;

    /* renamed from: d */
    public static final int f59631d = 1;

    /* renamed from: e */
    public static final int f59632e = 4;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ d f59633a;

        public a(final d val$callbacks) {
            this.f59633a = val$callbacks;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            d dVar = this.f59633a;
            if (dVar != null) {
                dVar.onCancel();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.a$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f59634a;

        /* renamed from: b */
        public final /* synthetic */ int f59635b;

        /* renamed from: c */
        public final /* synthetic */ int f59636c;

        public b(final Context val$context, final int val$type, final int val$requestCode) {
            this.f59634a = val$context;
            this.f59635b = val$type;
            this.f59636c = val$requestCode;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C16753a.m64945f(this.f59634a, this.f59635b, this.f59636c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.a$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface c {
        /* renamed from: a */
        void mo35347a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.a$d */
    public interface d {
        void onCancel();
    }

    /* renamed from: b */
    public static void m64941b(Context context, int type, String message, c callbacks, d cancelCallbacks, int requestCode) {
        if (type == 1) {
            if (AccountManager.m97946E().m97969F().getIsCertify() != -1 && AccountManager.m97946E().m97969F().getIsCertify() == 1) {
                if (callbacks != null) {
                    callbacks.mo35347a();
                    return;
                }
                return;
            } else {
                if (AccountManager.m97946E().m97969F().getIsCertify() != 2) {
                    m64947h(context, type, message, cancelCallbacks, requestCode);
                    return;
                }
                C6518a.m23606k(context, context.getResources().getString(C8207R.string.live_status_unauthory_doing)).m23623s();
                if (cancelCallbacks != null) {
                    cancelCallbacks.onCancel();
                    return;
                }
                return;
            }
        }
        if (type == 4) {
            if (m64946g()) {
                if (callbacks != null) {
                    callbacks.mo35347a();
                }
            } else {
                if (AccountManager.m97946E().m97969F().getIsCertify() != 2) {
                    m64947h(context, type, message, cancelCallbacks, requestCode);
                    return;
                }
                C6518a.m23606k(context, context.getResources().getString(C8207R.string.live_status_unauthory_doing)).m23623s();
                if (cancelCallbacks != null) {
                    cancelCallbacks.onCancel();
                }
            }
        }
    }

    /* renamed from: c */
    public static void m64942c(Context context, c callbacks) {
        m64941b(context, 1, "当前账号暂未实名认证，根据法律法规规定，使用直播功能时，需要您上传身份信息完成实名认证。", callbacks, null, -1);
    }

    /* renamed from: d */
    public static void m64943d(Context context, String message, c callbacks, d cancelCallbacks) {
        m64941b(context, 4, message, callbacks, cancelCallbacks, -1);
    }

    /* renamed from: e */
    public static void m64944e(Context context, String message, c callbacks, d cancelCallbacks, int requestCode) {
        m64941b(context, 4, message, callbacks, cancelCallbacks, requestCode);
    }

    /* renamed from: f */
    public static void m64945f(Context context, int type, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) WebAppViewerShowSoftKeyActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86988b2(type));
        webViewerParams.setTitle("实名认证");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setScalability(false);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        if (requestCode == -1) {
            context.startActivity(intent);
        } else if (context instanceof BaseActivity) {
            ((Activity) context).startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: h */
    public static void m64947h(final Context context, int type, String message, d callbacks, int requestCode) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24879v("实名认证");
        customerDialog.m24858C(message);
        customerDialog.m24864I("不同意", new a(callbacks));
        customerDialog.m24869N("同意", new b(context, type, requestCode));
        customerDialog.show();
    }

    /* renamed from: g */
    public static boolean m64946g() {
        if ((AccountManager.m97946E().m97969F().getIsCertify() != -1 && AccountManager.m97946E().m97969F().getIsCertify() == 4) || (AccountManager.m97946E().m97969F().getIsCertify() != -1 && AccountManager.m97946E().m97969F().getIsCertify() == 1)) {
            return true;
        }
        return false;
    }
}
