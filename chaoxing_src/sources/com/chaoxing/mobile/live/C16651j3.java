package com.chaoxing.mobile.live;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveVerificationActivity;
import com.chaoxing.mobile.live.bean.response.LivePwd;
import com.chaoxing.mobile.live.bean.response.PwdVerification;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1063wv.C41243d;
import p603gj.InterfaceC33361a;
import p629hj.C33645h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16651j3 {

    /* renamed from: a */
    public static SharedPreferences f59411a = null;

    /* renamed from: b */
    public static final String f59412b = "sp_float_view_open_status";

    /* renamed from: c */
    public static final String f59413c = "sp_key_float_view_open_status";

    /* renamed from: k */
    public static void m64717k(final Context context, final String liveParamsStr, final String subTitle) {
        m64719m(context, liveParamsStr, subTitle, false, false, false);
    }

    /* renamed from: l */
    public static void m64718l(final Context context, final String liveParamsStr, final String subTitle, boolean isByProtocol) {
        m64719m(context, liveParamsStr, subTitle, false, false, isByProtocol);
    }

    /* renamed from: p */
    public static void m64722p(final Context context, final String liveParamsStr, final String subTitle) {
        m64726t(context, liveParamsStr, subTitle, false, false, false);
    }

    /* renamed from: q */
    public static void m64723q(final Context context, String showInvite, String source, String sourceKey) {
        m64715i(context, showInvite, source, sourceKey, false, 0);
    }

    /* renamed from: s */
    public static void m64725s(final Context context, final String liveParamsStr, final String subTitle, boolean isByProtocol) {
        m64726t(context, liveParamsStr, subTitle, false, false, isByProtocol);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m64707a(Context context, String str, String str2, LiveParams liveParams, String str3, boolean z11, C32518b c32518b) {
        if (c32518b == null || c32518b.m132375f()) {
            return;
        }
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                EventBus.getDefault().post(new C33645h(0));
                C6518a.m23605j(context, C8207R.string.live_pwd_error).m23623s();
                return;
            }
            return;
        }
        LivePwd livePwd = (LivePwd) c32518b.f125855c;
        if (livePwd == null) {
            EventBus.getDefault().post(new C33645h(0));
            C6518a.m23605j(context, C8207R.string.live_pwd_error).m23623s();
        } else if (livePwd.isValidate()) {
            EventBus.getDefault().post(new C33645h(1));
            m64721o(context, str, str2, liveParams, str3, z11);
        } else {
            EventBus.getDefault().post(new C33645h(0));
            C6518a.m23605j(context, C8207R.string.live_pwd_error).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m64708b(Context context, boolean z11, LiveParams liveParams, String str, String str2, String str3, boolean z12, C32518b c32518b) {
        if (c32518b == null || c32518b.m132375f()) {
            return;
        }
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                C6518a.m23605j(context, C8207R.string.live_open_error).m23623s();
                return;
            }
            return;
        }
        PwdVerification pwdVerification = (PwdVerification) c32518b.f125855c;
        if (pwdVerification == null) {
            C6518a.m23605j(context, C8207R.string.live_open_error).m23623s();
            return;
        }
        if (!pwdVerification.needVerify()) {
            m64721o(context, str, str2, liveParams, str3, z12);
            return;
        }
        if (!z11) {
            m64727u(context, str, str2, liveParams, str3, z12);
        } else if (C26117w.m106867s(liveParams.getPwd())) {
            m64727u(context, str, str2, liveParams, str3, z12);
        } else {
            m64709c(context, str, str2, liveParams, str3, z12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m64709c(final Context context, final String method, final String liveParamsStr, final LiveParams liveParams, final String subTitle, final boolean isStartFromFloatView) {
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135205b(liveParams.getLiveId(), liveParams.getPwd()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.live.i3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C16651j3.m64707a(context, method, liveParamsStr, liveParams, subTitle, isStartFromFloatView, (C32518b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m64710d(final Context context, final String method, final String liveParamsStr, final LiveParams liveParams, final String subTitle, final boolean isStartFromFloatView, final boolean isByProtocol) {
        ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135204a(liveParams.getLiveId()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.live.h3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C16651j3.m64708b(context, isByProtocol, liveParams, method, liveParamsStr, subTitle, isStartFromFloatView, (C32518b) obj);
            }
        });
    }

    /* renamed from: g */
    public static boolean m64713g(LiveParams params) {
        if (params == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(params.getPuid());
        sb2.append("");
        return C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: o */
    public static void m64721o(Context context, String method, String liveParamsStr, LiveParams liveParams, String subTitle, boolean isStartFromFloatView) {
        Intent intent = new Intent(context, (Class<?>) LaunchLiveActivity.class);
        intent.putExtra("method", method);
        intent.putExtra("liveParamsStr", liveParamsStr);
        intent.putExtra("liveParams", liveParams);
        intent.putExtra("subTitle", subTitle);
        intent.putExtra("isStartFromFloatView", isStartFromFloatView);
        if (!isStartFromFloatView) {
            context.startActivity(intent);
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            intent.addFlags(131072);
            activityM30980n.startActivity(intent);
        } else {
            intent.addFlags(131072);
            intent.addFlags(268435456);
            C8104e.m30969l().m30979m().startActivity(intent);
        }
    }

    /* renamed from: u */
    public static void m64727u(Context context, String method, String liveParamsStr, LiveParams liveParams, String subTitle, boolean isStartFromFloatView) {
        Intent intent = new Intent(context, (Class<?>) LiveVerificationActivity.class);
        LiveVerificationActivity.Params params = new LiveVerificationActivity.Params();
        params.setMethod(method);
        params.setLiveParamsStr(liveParamsStr);
        params.setLiveParams(liveParams);
        params.setSubTitle(subTitle);
        params.setStartFromFloatView(isStartFromFloatView);
        intent.putExtra("params", params);
        context.startActivity(intent);
    }

    /* renamed from: e */
    public static void m64711e() {
        C24774e.m101290s().m101294o();
    }

    /* renamed from: f */
    public static boolean m64712f(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (f59411a == null) {
            f59411a = applicationContext.getSharedPreferences(f59412b, 0);
        }
        return f59411a.getBoolean(f59413c + AccountManager.m97946E().m97969F().getPuid(), true);
    }

    /* renamed from: h */
    public static void m64714h(final Context context, final String liveParamsStr, final LiveParams liveParams, final String subTitle, boolean isActivityNewTask, boolean isStartFromFloatView, boolean isByProtocol) {
        m64711e();
        if (isStartFromFloatView) {
            m64721o(context, "live", liveParamsStr, liveParams, subTitle, isStartFromFloatView);
        } else if (m64713g(liveParams)) {
            m64721o(context, "live", liveParamsStr, liveParams, subTitle, isStartFromFloatView);
        } else {
            m64710d(context, "live", liveParamsStr, liveParams, subTitle, isStartFromFloatView, isByProtocol);
        }
    }

    /* renamed from: i */
    public static void m64715i(final Context context, final String showInvite, final String source, final String sourceKey, boolean isForResult, int requestCode) {
        m64711e();
        Intent intent = new Intent(context, (Class<?>) LaunchLiveActivity.class);
        intent.putExtra("method", "live");
        intent.putExtra(LiveActivity.f58543C, showInvite);
        intent.putExtra("source", source);
        intent.putExtra(LiveActivity.f58545E, sourceKey);
        if (isForResult && (context instanceof Activity)) {
            ((Activity) context).startActivityForResult(intent, requestCode);
            return;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: j */
    public static void m64716j(final Context context, final String liveParamsStr, final LiveParams liveParams, final String subTitle, boolean isActivityNewTask, boolean isStartFromFloatView, boolean isByProtocol) {
        m64711e();
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(context);
            return;
        }
        if (isStartFromFloatView) {
            m64721o(context, "replay", liveParamsStr, liveParams, subTitle, isStartFromFloatView);
        } else if (m64713g(liveParams)) {
            m64721o(context, "replay", liveParamsStr, liveParams, subTitle, isStartFromFloatView);
        } else {
            m64710d(context, "replay", liveParamsStr, liveParams, subTitle, isStartFromFloatView, isByProtocol);
        }
    }

    /* renamed from: m */
    public static void m64719m(final Context context, final String liveParamsStr, final String subTitle, boolean isActivityNewTask, boolean isStartFromFloatView, boolean isByProtocol) {
        if (C33960f.m137127c(liveParamsStr)) {
            C6518a.m23605j(context, C8207R.string.live_params_error).m23623s();
            return;
        }
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(liveParamsStr).toString(), LiveParams.class);
            if (liveParams == null) {
                C6518a.m23605j(context, C8207R.string.live_params_error).m23623s();
            } else {
                m64716j(context, liveParamsStr, liveParams, subTitle, isActivityNewTask, isStartFromFloatView, isByProtocol);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public static void m64720n(Context context, boolean isOpen) {
        Context applicationContext = context.getApplicationContext();
        if (f59411a == null) {
            f59411a = applicationContext.getSharedPreferences(f59412b, 0);
        }
        f59411a.edit().putBoolean(f59413c + AccountManager.m97946E().m97969F().getPuid(), isOpen).apply();
    }

    /* renamed from: r */
    public static void m64724r(final Context context, String showInvite, String source, String sourceKey, boolean isForResult, int requestCode) {
        m64715i(context, showInvite, source, sourceKey, isForResult, requestCode);
    }

    /* renamed from: t */
    public static void m64726t(final Context context, final String liveParamsStr, final String subTitle, boolean isActivityNewTask, boolean isStartFromFloatView, boolean isByProtocol) {
        if (C33960f.m137127c(liveParamsStr)) {
            C6518a.m23605j(context, C8207R.string.live_params_error).m23623s();
            return;
        }
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(liveParamsStr).toString(), LiveParams.class);
            if (liveParams == null) {
                C6518a.m23605j(context, C8207R.string.live_params_error).m23623s();
            } else {
                m64714h(context, liveParamsStr, liveParams, subTitle, isActivityNewTask, isStartFromFloatView, isByProtocol);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
