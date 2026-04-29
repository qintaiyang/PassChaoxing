package com.chaoxing.mobile.rklive;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.rklive.RkLiveVerificationActivity;
import com.chaoxing.mobile.rklive.bean.response.LivePwd;
import com.chaoxing.mobile.rklive.bean.response.PwdVerification;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p603gj.InterfaceC33361a;
import p629hj.C33645h;
import p889ql.InterfaceC39299a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21727k1 {

    /* renamed from: a */
    public static final int f80198a = 3856;

    /* renamed from: i */
    public static void m86033i(Context context, LiveParams params, String title) {
        m86034j(context, params, title, false);
    }

    /* renamed from: k */
    public static void m86035k(Context context, Rk46LocalParams localParams) {
        m86039o(context, null, null, true, localParams);
    }

    /* renamed from: l */
    public static void m86036l(Context context, RkParams rkParams, Rk46LiveParams params) {
        m86039o(context, rkParams, params, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m86025a(Context context, int i11, LiveParams liveParams, String str, int i12, C32518b c32518b) {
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
            m86045u(context, i11, liveParams, str, i12);
        } else {
            EventBus.getDefault().post(new C33645h(0));
            C6518a.m23605j(context, C8207R.string.live_pwd_error).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m86026b(Context context, boolean z11, LiveParams liveParams, int i11, String str, int i12, C32518b c32518b) {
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
            m86045u(context, i11, liveParams, str, i12);
            return;
        }
        if (!z11) {
            m86042r(context, i11, liveParams, str);
        } else if (C26117w.m106867s(liveParams.getPwd())) {
            m86042r(context, i11, liveParams, str);
        } else {
            m86028d(context, i11, liveParams, str, i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m86027c(Context context, LiveParams liveParams, String str, boolean z11, C32518b c32518b) {
        if (c32518b == null) {
            m86030f(context, liveParams, str, z11, 3856);
            return;
        }
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                m86030f(context, liveParams, str, z11, 3856);
                return;
            }
            return;
        }
        try {
            String strOptString = new JSONObject((String) c32518b.f125855c).optString("livestatus");
            if (C26117w.m106865q(strOptString)) {
                m86030f(context, liveParams, str, z11, 3856);
            } else {
                m86030f(context, liveParams, str, z11, Integer.parseInt(strOptString));
            }
        } catch (JSONException e11) {
            m86030f(context, liveParams, str, z11, 3856);
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m86028d(final Context context, final int type, final LiveParams liveParams, final String title, final int liveStatus) {
        ((InterfaceC39299a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC39299a.class)).m159999b(liveParams.getLiveId(), liveParams.getPwd()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.rklive.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C21727k1.m86025a(context, type, liveParams, title, liveStatus, (C32518b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static void m86029e(final Context context, final int type, final LiveParams liveParams, final String title, final boolean isByProtocol, final int liveStatus) {
        ((InterfaceC39299a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC39299a.class)).m159998a(liveParams.getLiveId()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.rklive.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C21727k1.m86026b(context, isByProtocol, liveParams, type, title, liveStatus, (C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public static void m86030f(Context context, LiveParams params, String title, boolean isByProtocol, int liveStatus) {
        if (liveStatus == 3856) {
            C6518a.m23605j(context, C8207R.string.live_status_error).m23623s();
        } else if (liveStatus == 4) {
            m86043s(context, params, title, isByProtocol, liveStatus);
        } else {
            m86040p(context, params, title, isByProtocol, liveStatus);
        }
    }

    /* renamed from: g */
    public static boolean m86031g(LiveParams params) {
        if (params == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(params.getPuid());
        sb2.append("");
        return C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static void m86032h(final Context context, final LiveParams params, final String title, final boolean isByProtocol) {
        if (params == null) {
            C6518a.m23605j(context, C8207R.string.live_params_empty).m23623s();
        } else {
            ((InterfaceC33361a) C32535s.m132431c("https://live.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135217n(params.getStreamName(), params.getVdoid()).observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.rklive.j1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C21727k1.m86027c(context, params, title, isByProtocol, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: m */
    public static void m86037m(Context context, RkParams rkParams, Rk46LiveParams params) {
        Intent intent = new Intent(context, (Class<?>) Rk46LivePlayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79813g, rkParams);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: n */
    public static void m86038n(Context context, RkParams rkParams, Rk46LiveParams params) {
        List<RkChapterEntity> listM85985m = C21704d.m85979l(context).m85985m("puid=" + AccountManager.m97946E().m97969F().getPuid() + " and " + C21760v1.f80264f + "=" + rkParams.getCourseId() + " and id=" + rkParams.getChapterId() + " and " + C21760v1.f80272n + "=2 and " + C21760v1.f80284z + "=1");
        if (listM85985m == null || listM85985m.size() <= 0) {
            m86036l(context, rkParams, params);
            return;
        }
        RkChapterEntity rkChapterEntity = listM85985m.get(0);
        Rk46LocalParams rk46LocalParams = new Rk46LocalParams();
        rk46LocalParams.setCourseId(rkParams.getCourseId());
        rk46LocalParams.setChapterId(rkParams.getChapterId());
        rk46LocalParams.setCourseName(rkChapterEntity.getCourseName());
        rk46LocalParams.setFilePath(rkChapterEntity.getFilePath());
        rk46LocalParams.setSubRoomId(params.getSub_roomid());
        m86035k(context, rk46LocalParams);
    }

    /* renamed from: o */
    public static void m86039o(Context context, RkParams rkParams, Rk46LiveParams params, boolean isLocal, Rk46LocalParams localParams) {
        Intent intent = new Intent(context, (Class<?>) Rk46LiveReplayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79813g, rkParams);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        intent.putExtra(Rk46LiveReplayActivity.f79769R, isLocal);
        intent.putExtra(Rk46LiveReplayActivity.f79770S, localParams);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: q */
    public static void m86041q(Context context, LiveParams params, String title, int liveStatus) {
        if (liveStatus == 0) {
            C6518a.m23605j(context, C8207R.string.ys_live_not_start).m23623s();
            return;
        }
        Intent intent = new Intent(context, (Class<?>) RkLivePlayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        intent.putExtra("title", title);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: r */
    public static void m86042r(Context context, int type, LiveParams liveParams, String title) {
        Intent intent = new Intent(context, (Class<?>) RkLiveVerificationActivity.class);
        RkLiveVerificationActivity.Params params = new RkLiveVerificationActivity.Params();
        params.setType(type);
        params.setLiveParams(liveParams);
        params.setTitle(title);
        intent.putExtra("params", params);
        context.startActivity(intent);
    }

    /* renamed from: t */
    public static void m86044t(Context context, LiveParams params, String title) {
        Intent intent = new Intent(context, (Class<?>) RkLiveReplayActivity.class);
        intent.putExtra(RkBaseLiveActivity.f79814h, params);
        intent.putExtra("title", title);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: u */
    public static void m86045u(Context context, int type, LiveParams liveParams, String title, int liveStatus) {
        if (type == 0) {
            m86041q(context, liveParams, title, liveStatus);
        } else {
            m86044t(context, liveParams, title);
        }
    }

    /* renamed from: j */
    public static void m86034j(Context context, LiveParams params, String title, boolean isByProtocol) {
        m86032h(context, params, title, isByProtocol);
    }

    /* renamed from: p */
    public static void m86040p(Context context, LiveParams params, String title, boolean isByProtocol, int liveStatus) {
        if (m86031g(params)) {
            m86045u(context, 0, params, title, liveStatus);
        } else {
            m86029e(context, 0, params, title, isByProtocol, liveStatus);
        }
    }

    /* renamed from: s */
    public static void m86043s(Context context, LiveParams params, String title, boolean isByProtocol, int liveStatus) {
        if (m86031g(params)) {
            m86045u(context, 1, params, title, liveStatus);
        } else {
            m86029e(context, 1, params, title, isByProtocol, liveStatus);
        }
    }
}
