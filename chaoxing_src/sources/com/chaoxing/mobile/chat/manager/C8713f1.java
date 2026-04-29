package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import cg.InterfaceC3188a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.SplashActivity;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.manager.C8713f1;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.LessonTransparentActivity;
import com.chaoxing.mobile.conferencesw.bean.ChannelTokenInfo;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24192k;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p295ui.WebClient;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import eg.C32813c;
import ie.C33960f;
import io.agora.rtc2.IRtcEngineEventHandler;
import mm.C37784b;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1084xf.C41382a;
import p1119yd.C41628a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8713f1 extends C10880b {

    /* renamed from: l */
    public static final String f28669l = "CmdMeetRtcStuScreenManager";

    /* renamed from: m */
    public static C8713f1 f28670m;

    /* renamed from: b */
    public Handler f28671b;

    /* renamed from: c */
    public k f28672c;

    /* renamed from: d */
    public k f28673d;

    /* renamed from: e */
    public CountDownTimer f28674e;

    /* renamed from: f */
    public long f28675f;

    /* renamed from: g */
    public String f28676g;

    /* renamed from: h */
    public String f28677h;

    /* renamed from: i */
    public WebClient f28678i;

    /* renamed from: j */
    public int f28679j;

    /* renamed from: k */
    public boolean f28680k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ m f28681a;

        public a(final m val$onCheckPopStatusListener) {
            this.f28681a = val$onCheckPopStatusListener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    String string = jSONObject.getString("result");
                    C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "checkPopStatus result " + string);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        this.f28681a.mo33175a(false);
                    } else {
                        this.f28681a.mo33175a(jSONObjectOptJSONObject.optBoolean(C8560b.f28077N, false));
                    }
                }
            } catch (JSONException e11) {
                C6335d.m22919d().mo22908e(C8713f1.f28669l, (String) null, e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "updateStuShowRecord onFailure" + t11.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$emMessage;

        public b(final EMMessage val$emMessage) {
            this.val$emMessage = val$emMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            k kVar = C8713f1.this.f28673d;
            if (kVar != null && kVar.isShowing()) {
                String stringAttribute = this.val$emMessage.getStringAttribute("msg", "");
                if (TextUtils.isEmpty(stringAttribute)) {
                    stringAttribute = "已在其他设备处理，主屏广播已失效";
                }
                C6518a.m23606k(C8713f1.this.f36805a, stringAttribute).m23623s();
                k kVar2 = C8713f1.this.f28673d;
                if (kVar2 != null) {
                    try {
                        kVar2.dismiss();
                    } catch (Exception unused) {
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6518a.m23606k(C8713f1.this.f36805a, "已在其他设备处理").m23623s();
                C8713f1 c8713f1 = C8713f1.this;
                c8713f1.m33156I(c8713f1.f28672c);
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$bigScreenUid;
        final /* synthetic */ String val$courseId;
        final /* synthetic */ EMMessage val$emMessage;
        final /* synthetic */ String val$lock;
        final /* synthetic */ String val$meetCode;
        final /* synthetic */ String val$requestUuid;
        final /* synthetic */ String val$type;
        final /* synthetic */ String val$uuid;

        public d(final String val$uuid, final String val$requestUuid, final EMMessage val$emMessage, final String val$courseId, final String val$meetCode, final String val$type, final String val$lock, final int val$bigScreenUid) {
            this.val$uuid = val$uuid;
            this.val$requestUuid = val$requestUuid;
            this.val$emMessage = val$emMessage;
            this.val$courseId = val$courseId;
            this.val$meetCode = val$meetCode;
            this.val$type = val$type;
            this.val$lock = val$lock;
            this.val$bigScreenUid = val$bigScreenUid;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8713f1.this.f28676g = this.val$uuid;
            C8713f1.this.f28677h = this.val$requestUuid;
            C8713f1.this.m33166T(this.val$emMessage.getFrom(), this.val$uuid, this.val$courseId, this.val$meetCode, this.val$type, this.val$lock, this.val$bigScreenUid);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$e */
    public class e implements m {

        /* renamed from: a */
        public final /* synthetic */ String f28683a;

        /* renamed from: b */
        public final /* synthetic */ String f28684b;

        /* renamed from: c */
        public final /* synthetic */ String f28685c;

        /* renamed from: d */
        public final /* synthetic */ String f28686d;

        /* renamed from: e */
        public final /* synthetic */ String f28687e;

        /* renamed from: f */
        public final /* synthetic */ String f28688f;

        /* renamed from: g */
        public final /* synthetic */ String f28689g;

        /* renamed from: h */
        public final /* synthetic */ int f28690h;

        /* renamed from: i */
        public final /* synthetic */ String f28691i;

        /* renamed from: j */
        public final /* synthetic */ String f28692j;

        public e(final String val$messageUid, final String val$puid, final String val$uuid, final String val$courseId, final String val$meetCode, final String val$type, final String val$lock, final int val$bigScreenUid, final String val$requestUuid, final String val$shareUidSelf) {
            this.f28683a = val$messageUid;
            this.f28684b = val$puid;
            this.f28685c = val$uuid;
            this.f28686d = val$courseId;
            this.f28687e = val$meetCode;
            this.f28688f = val$type;
            this.f28689g = val$lock;
            this.f28690h = val$bigScreenUid;
            this.f28691i = val$requestUuid;
            this.f28692j = val$shareUidSelf;
        }

        /* renamed from: c */
        public static /* synthetic */ void m33173c(final e eVar, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final int i11, final String str8, final String str9, ContactPersonInfo contactPersonInfo) {
            Activity activityM30980n;
            C8713f1 c8713f1 = C8713f1.this;
            c8713f1.m33156I(c8713f1.f28672c);
            if (contactPersonInfo == null || (activityM30980n = C8104e.m30969l().m30980n()) == null) {
                return;
            }
            C8713f1.this.f28672c = new k(activityM30980n);
            C8713f1.this.f28672c.m31017B(contactPersonInfo.getName() + "请求展示你的屏幕").m31023H(C8713f1.this.f36805a.getString(C8207R.string.jujue), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.manager.h1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    C8713f1.this.m33171Y(str, 2, str2, str3, str4, str5, str6, str7, i11, str8, str9, C37784b.m155438d());
                }
            }).m31028M(C8713f1.this.f36805a.getString(C8207R.string.cx_agree), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.manager.i1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) throws Resources.NotFoundException {
                    C8713f1.e.m33174d(this.f28881a, str, str2, str3, str4, str5, str6, str7, i11, str8, str9, dialogInterface, i12);
                }
            }).show();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8713f1.m
        /* renamed from: a */
        public void mo33175a(boolean show) {
            if (!show) {
                C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "fxa current show stu screen request ignore");
                return;
            }
            LiveData<ContactPersonInfo> liveDataM98531l = C24192k.m98527i(C8713f1.this.f36805a).m98531l(this.f28683a);
            final String str = this.f28684b;
            final String str2 = this.f28685c;
            final String str3 = this.f28683a;
            final String str4 = this.f28686d;
            final String str5 = this.f28687e;
            final String str6 = this.f28688f;
            final String str7 = this.f28689g;
            final int i11 = this.f28690h;
            final String str8 = this.f28691i;
            final String str9 = this.f28692j;
            liveDataM98531l.observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.g1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C8713f1.e.m33173c(this.f28817a, str, str2, str3, str4, str5, str6, str7, i11, str8, str9, (ContactPersonInfo) obj);
                }
            });
        }

        /* renamed from: d */
        public static /* synthetic */ void m33174d(e eVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i11, String str8, String str9, DialogInterface dialogInterface, int i12) throws Resources.NotFoundException {
            eVar.getClass();
            if (TextUtils.isEmpty(LessonOnlineManager.m41729V3().m42149n3())) {
                C8713f1.this.m33171Y(str, 1, str2, str3, str4, str5, str6, str7, i11, str8, str9, C37784b.m155438d());
            } else {
                LessonOnlineManager.m41729V3().m42138l9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$f */
    public class f implements InterfaceC3188a<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f28694a;

        /* renamed from: b */
        public final /* synthetic */ String f28695b;

        /* renamed from: c */
        public final /* synthetic */ String f28696c;

        /* renamed from: d */
        public final /* synthetic */ String f28697d;

        /* renamed from: e */
        public final /* synthetic */ String f28698e;

        /* renamed from: f */
        public final /* synthetic */ int f28699f;

        public f(final String val$uuid, final String val$courseId, final String val$channel, final String val$type, final String val$lock, final int val$bigScreenUid) {
            this.f28694a = val$uuid;
            this.f28695b = val$courseId;
            this.f28696c = val$channel;
            this.f28697d = val$type;
            this.f28698e = val$lock;
            this.f28699f = val$bigScreenUid;
        }

        @Override // cg.InterfaceC3188a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Boolean data) {
            if (data.booleanValue()) {
                C8713f1.this.m33157K(this.f28694a, this.f28695b, this.f28696c, this.f28697d, this.f28698e, this.f28699f);
            } else {
                C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "checkBroadcastStatus false");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$g */
    public class g implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC3188a f28701a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.f1$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$errorMsg;

            public a(final String val$errorMsg) {
                this.val$errorMsg = val$errorMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Build.VERSION.SDK_INT < 30) {
                    C6518a.m23606k(C8713f1.this.f36805a.getApplicationContext(), this.val$errorMsg).m23618n(17, 0, 0).m23623s();
                } else {
                    Toast toastMakeText = Toast.makeText(C8713f1.this.f36805a.getApplicationContext(), this.val$errorMsg, 1);
                    toastMakeText.setGravity(17, 0, 0);
                    toastMakeText.show();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final InterfaceC3188a val$callback) {
            this.f28701a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    int result = tData.getResult();
                    String errorMsg = tDataApiResponse.f125855c.getErrorMsg();
                    if (result == 1) {
                        this.f28701a.onResult(Boolean.TRUE);
                        return;
                    }
                    this.f28701a.onResult(Boolean.FALSE);
                    if (!TextUtils.isEmpty(errorMsg)) {
                        C8713f1.this.f28671b.post(new a(errorMsg));
                        return;
                    }
                    return;
                }
                this.f28701a.onResult(Boolean.TRUE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$h */
    public class h implements Observer<C32518b<TMsg<ChannelTokenInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ String f28703a;

        /* renamed from: b */
        public final /* synthetic */ String f28704b;

        /* renamed from: c */
        public final /* synthetic */ String f28705c;

        public h(final String val$channel, final String val$type, final String val$uid) {
            this.f28703a = val$channel;
            this.f28704b = val$type;
            this.f28705c = val$uid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<ChannelTokenInfo>> tDataApiResponse) {
            String strM168537a = "";
            String str = "获取信息失败，请退出重试";
            if (tDataApiResponse.m132376g()) {
                TMsg<ChannelTokenInfo> tMsg = tDataApiResponse.f125855c;
                if (tMsg != null && tMsg.getResult() == 1) {
                    ChannelTokenInfo msg = tMsg.getMsg();
                    if (msg != null) {
                        C8713f1.this.m33161O(this.f28703a, msg, this.f28704b, null, 0, this.f28705c);
                        return;
                    } else {
                        C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, "获取信息失败，请退出重试");
                        return;
                    }
                }
                if (tMsg != null) {
                    strM168537a = tMsg.getErrorMsg();
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, str);
                return;
            }
            if (tDataApiResponse.m132373d()) {
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    strM168537a = C41628a.m168537a(th2);
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$i */
    public class i implements Observer<C32518b<TMsg<ChannelTokenInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ String f28707a;

        /* renamed from: b */
        public final /* synthetic */ String f28708b;

        /* renamed from: c */
        public final /* synthetic */ String f28709c;

        /* renamed from: d */
        public final /* synthetic */ int f28710d;

        /* renamed from: e */
        public final /* synthetic */ String f28711e;

        public i(final String val$channel, final String val$type, final String val$lock, final int val$bigScreenUid, final String val$uuid) {
            this.f28707a = val$channel;
            this.f28708b = val$type;
            this.f28709c = val$lock;
            this.f28710d = val$bigScreenUid;
            this.f28711e = val$uuid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<ChannelTokenInfo>> tDataApiResponse) {
            String strM168537a = "";
            String str = "获取信息失败，请退出重试";
            if (tDataApiResponse.m132376g()) {
                TMsg<ChannelTokenInfo> tMsg = tDataApiResponse.f125855c;
                if (tMsg != null && tMsg.getResult() == 1) {
                    ChannelTokenInfo msg = tMsg.getMsg();
                    if (msg != null) {
                        C8713f1.this.m33161O(this.f28707a, msg, this.f28708b, this.f28709c, this.f28710d, this.f28711e);
                        return;
                    } else {
                        C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, "获取信息失败，请退出重试");
                        return;
                    }
                }
                if (tMsg != null) {
                    strM168537a = tMsg.getErrorMsg();
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, str);
                return;
            }
            if (tDataApiResponse.m132373d()) {
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    strM168537a = C41628a.m168537a(th2);
                }
                if (!TextUtils.isEmpty(strM168537a)) {
                    str = strM168537a;
                }
                C6335d.m22919d().m23008u().mo22907e(C8713f1.f28669l, str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$j */
    public class j implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ int f28713a;

        /* renamed from: b */
        public final /* synthetic */ String f28714b;

        /* renamed from: c */
        public final /* synthetic */ String f28715c;

        /* renamed from: d */
        public final /* synthetic */ String f28716d;

        /* renamed from: e */
        public final /* synthetic */ String f28717e;

        /* renamed from: f */
        public final /* synthetic */ String f28718f;

        /* renamed from: g */
        public final /* synthetic */ int f28719g;

        /* renamed from: h */
        public final /* synthetic */ String f28720h;

        /* renamed from: i */
        public final /* synthetic */ String f28721i;

        public j(final int val$status, final String val$meetUuid, final String val$courseId, final String val$meetCode, final String val$type, final String val$lock, final int val$bigScreenUid, final String val$messageUid, final String val$shareUidSelf) {
            this.f28713a = val$status;
            this.f28714b = val$meetUuid;
            this.f28715c = val$courseId;
            this.f28716d = val$meetCode;
            this.f28717e = val$type;
            this.f28718f = val$lock;
            this.f28719g = val$bigScreenUid;
            this.f28720h = val$messageUid;
            this.f28721i = val$shareUidSelf;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    String string = jSONObject.getString("result");
                    C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "updateStuShowRecord result " + string);
                    if (!string.equals("1")) {
                        if (string.equals("0")) {
                            final String string2 = jSONObject.getString("errorMsg");
                            C8713f1.this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.j1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C8713f1.this.f36805a, string2).m23623s();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    int i11 = this.f28713a;
                    if (i11 == 1) {
                        C8713f1.this.m33157K(this.f28714b, this.f28715c, this.f28716d, this.f28717e, this.f28718f, this.f28719g);
                        LessonOnlineManager.m41729V3().f37266m0 = true;
                    } else if (i11 == 2) {
                        C8751n.m33643z0(this.f28720h, this.f28721i);
                        LessonOnlineManager.m41729V3().f37266m0 = false;
                    }
                }
            } catch (JSONException e11) {
                C6335d.m22919d().mo22908e(C8713f1.f28669l, (String) null, e11);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, "updateStuShowRecord onFailure" + t11.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$k */
    public static class k extends DialogC8106g {

        /* renamed from: n */
        public Activity f28723n;

        /* renamed from: O */
        public boolean m33181O() {
            Activity activity = this.f28723n;
            return (activity == null || activity.isDestroyed()) ? false : true;
        }

        public k(Activity activity) {
            super(activity);
            this.f28723n = activity;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$l */
    public class l implements LessonOnlineManager.InterfaceC10943b5 {

        /* renamed from: a */
        public boolean f28724a;

        /* renamed from: b */
        public boolean f28725b;

        /* renamed from: c */
        public int f28726c;

        /* renamed from: d */
        public String f28727d;

        public l(String channel, boolean isShowScreen, boolean isStudentScreen, int sdkType) {
            this.f28724a = isShowScreen;
            this.f28725b = isStudentScreen;
            this.f28726c = sdkType;
            this.f28727d = channel;
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: B2 */
        public void mo33182B2() {
            C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, " onStartScreenShareSuccess..");
            if (this.f28725b) {
                LessonOnlineManager.m41732W3(C8713f1.this.f36805a).m42111i9();
            } else if (this.f28726c == 1) {
                LessonOnlineManager.m41732W3(C8713f1.this.f36805a).m42049b9();
                LessonOnlineManager.m41732W3(C8713f1.this.f36805a).m41962R6();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: b8 */
        public void mo33197b8() {
            int i11;
            C6335d.m22919d().m23008u().mo22909i(C8713f1.f28669l, " onJoinSuccess.." + this.f28724a + " = " + this.f28726c);
            if (this.f28724a) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (this.f28726c == 0) {
                    LessonOnlineManager.m41732W3(C8713f1.this.f36805a).m41997V9(activityM30980n);
                    return;
                }
                if (!C8713f1.this.f28680k) {
                    if (!this.f28725b) {
                        MeetingBean meetingBean = new MeetingBean();
                        meetingBean.type = 5;
                        meetingBean.qrcode = this.f28727d;
                        LessonOnlineManager.m41732W3(C8713f1.this.f36805a).m41916L8(meetingBean);
                    }
                    Intent intent = new Intent(activityM30980n, (Class<?>) LessonTransparentActivity.class);
                    String str = LessonTransparentActivity.f37546b;
                    if (this.f28725b) {
                        i11 = LessonTransparentActivity.f37549e;
                    } else {
                        i11 = LessonTransparentActivity.f37550f;
                    }
                    intent.putExtra(str, i11);
                    activityM30980n.startActivity(intent);
                    C8713f1.this.f28680k = true;
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: Q2 */
        public void mo33188Q2(int uid) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: V4 */
        public void mo33191V4(int action) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: d3 */
        public void mo33198d3(String time) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        public void onMemberCountUpdated(int count) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: q7 */
        public void mo33204q7(String id2) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: z3 */
        public void mo33211z3(String id2) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: H7 */
        public void mo33183H7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: J6 */
        public void mo33184J6() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: M8 */
        public void mo33185M8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: N4 */
        public void mo33186N4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: O3 */
        public void mo33187O3() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: S4 */
        public void mo33189S4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: S5 */
        public void mo33190S5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: W */
        public void mo33192W() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: W8 */
        public void mo33193W8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: X8 */
        public void mo33194X8() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: Z4 */
        public void mo33195Z4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: b7 */
        public void mo33196b7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: d7 */
        public void mo33199d7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: k5 */
        public void mo33200k5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: l6 */
        public void mo33201l6() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: n7 */
        public void mo33202n7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: p5 */
        public void mo33203p5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: r5 */
        public void mo33206r5() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: u2 */
        public void mo33207u2() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: u4 */
        public void mo33208u4() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: v2 */
        public void mo33209v2() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: z7 */
        public void mo33212z7() {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        public void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int i11) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: q8 */
        public void mo33205q8(int state, boolean isSelf) {
        }

        @Override // com.chaoxing.mobile.conferencesw.LessonOnlineManager.InterfaceC10943b5
        /* renamed from: w7 */
        public void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.f1$m */
    public interface m {
        /* renamed from: a */
        void mo33175a(boolean show);
    }

    /* renamed from: M */
    public boolean m33159M(int ignoreCmd) {
        return ignoreCmd == 1;
    }

    /* renamed from: N */
    public final boolean m33160N(String excludePuids) {
        if (excludePuids != null) {
            try {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                if (TextUtils.isEmpty(puid)) {
                    return false;
                }
                JSONArray jSONArray = new JSONArray(excludePuids);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    Object obj = jSONArray.get(i11);
                    if (obj != null && TextUtils.equals(obj.toString(), puid)) {
                        return true;
                    }
                }
            } catch (JSONException e11) {
                C6335d.m22919d().m23008u().mo22909i(f28669l, "puidsArray。e = " + e11);
            }
        }
        return false;
    }

    /* renamed from: J */
    public static synchronized C8713f1 m33124J() {
        try {
            if (f28670m == null) {
                f28670m = new C8713f1(C6759c.m24570a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28670m;
    }

    /* renamed from: a */
    public static /* synthetic */ void m33125a(C8713f1 c8713f1, EMMessage eMMessage, String str, String str2, String str3, String str4, String str5, String str6, int i11) throws Resources.NotFoundException {
        if (!TextUtils.isEmpty(LessonOnlineManager.m41732W3(c8713f1.f36805a).m42149n3())) {
            MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
            if (meetingBeanM42159o4 == null || meetingBeanM42159o4.type != 7) {
                C6335d.m22919d().m23008u().mo22909i(f28669l, "正在课堂中。。。无法响应");
                LessonOnlineManager.m41729V3().m42138l9();
                return;
            } else {
                C6335d.m22919d().m23008u().mo22909i(f28669l, "屏幕广播中，重新共享");
                c8713f1.m33170X();
            }
        }
        String stringAttribute = eMMessage.getStringAttribute(C8560b.f28115m0, "");
        if (!c8713f1.m33160N(stringAttribute)) {
            c8713f1.f28671b.postDelayed(c8713f1.new d(str, str2, eMMessage, str3, str4, str5, str6, i11), 300L);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28669l, "return excludePuids = " + stringAttribute);
    }

    /* renamed from: i */
    public static /* synthetic */ void m33133i(C8713f1 c8713f1, EMMessage eMMessage, String str, String str2, String str3, String str4, String str5, int i11, String str6, String str7) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(LessonOnlineManager.m41732W3(c8713f1.f36805a).m42149n3()) || !C8104e.m30969l().m30985s()) {
            c8713f1.m33163Q(eMMessage.getFrom(), str, str2, str3, str4, str5, i11, str6, str7);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "正在课堂中。。。无法响应,APP background");
            LessonOnlineManager.m41729V3().m42138l9();
        }
    }

    /* renamed from: D */
    public void m33151D() {
        this.f28675f = 0L;
        CountDownTimer countDownTimer = this.f28674e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f28674e = null;
        }
    }

    /* renamed from: F */
    public final boolean m33153F(Context context) {
        if (C33960f.m137136l(this.f36805a)) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 30) {
            C6518a.m23606k(context.getApplicationContext(), this.f36805a.getString(C8207R.string.course_online_net_down)).m23618n(17, 0, 0).m23623s();
        } else {
            Toast toastMakeText = Toast.makeText(this.f36805a.getApplicationContext(), this.f36805a.getString(C8207R.string.course_online_net_down), 1);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
        }
        return false;
    }

    /* renamed from: H */
    public final void m33155H(int sdkType, String rtc_appid, String rtc_video_token, String rtm_video_token, String rtc_screen_token, String rongke_token, String channel, int bigScreenUid, String lock) {
        if (CmdMeetRtcBroadcastScreenActivity.f37001K) {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "CmdMeetRtcBroadcastScreenActivity entered,return");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28669l, "cmdBroadcastScreen...");
        C8104e.m30969l().m30977j(CmdMeetRtcBroadcastScreenActivity.class);
        Intent intent = new Intent(this.f36805a, (Class<?>) CmdMeetRtcBroadcastScreenActivity.class);
        intent.putExtra("lock", lock);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f37005y, rtc_appid);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f37006z, rtc_video_token);
        intent.putExtra("channel", channel);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36995E, bigScreenUid);
        intent.putExtra("sdk_type", sdkType);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36992B, rtm_video_token);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36991A, rtc_screen_token);
        intent.putExtra(CmdMeetRtcBroadcastScreenActivity.f36993C, rongke_token);
        if (!Activity.class.isInstance(this.f36805a)) {
            intent.addFlags(268435456);
        }
        this.f36805a.startActivity(intent);
    }

    /* renamed from: I */
    public void m33156I(k dialog) {
        if (dialog != null && dialog.isShowing() && dialog.m33181O()) {
            C6335d.m22919d().mo22909i(f28669l, "dismissShowScreen..." + dialog);
            dialog.dismiss();
        }
    }

    /* renamed from: K */
    public final void m33157K(final String uuid, String classid, final String channel, final String type, final String lock, final int bigScreenUid) {
        this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.c1
            @Override // java.lang.Runnable
            public final void run() {
                C8713f1.m33126b(this.f28502a, channel, type, lock, bigScreenUid, uuid);
            }
        });
    }

    /* renamed from: L */
    public final void m33158L(final String uid, final String channel, final String type) {
        this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.d1
            @Override // java.lang.Runnable
            public final void run() {
                C8713f1.m33132h(this.f28538a, uid, channel, type);
            }
        });
    }

    /* renamed from: P */
    public void m33162P(final EMMessage emMessage) throws InterruptedException {
        if (emMessage == null) {
            return;
        }
        final String stringAttribute = emMessage.getStringAttribute("type", "");
        int intAttribute = emMessage.getIntAttribute(C8560b.f28099e0, 0);
        if ("otherDevHandleBroad".equals(stringAttribute)) {
            this.f28671b.post(new b(emMessage));
        }
        try {
            String stringAttribute2 = emMessage.getStringAttribute("deviceId", "");
            if ("otherDeviceSharing".equals(stringAttribute)) {
                String strM155438d = C37784b.m155438d();
                if (!TextUtils.isEmpty(stringAttribute2) && !TextUtils.isEmpty(stringAttribute2) && !stringAttribute2.equals(strM155438d)) {
                    this.f28671b.post(new c());
                    return;
                }
            }
        } catch (Exception unused) {
        }
        final String stringAttribute3 = emMessage.getStringAttribute("uuid", "");
        final String stringAttribute4 = emMessage.getStringAttribute(C8560b.f28089Z, "");
        final String stringAttribute5 = emMessage.getStringAttribute(C8560b.f28091a0, "");
        emMessage.getStringAttribute(C8560b.f28101f0, "");
        final String stringAttribute6 = emMessage.getStringAttribute(C8560b.f28103g0, "");
        final String stringAttribute7 = emMessage.getStringAttribute("lock", "");
        final String stringAttribute8 = emMessage.getStringAttribute("courseId", "");
        final int intAttribute2 = emMessage.getIntAttribute(C8560b.f28113l0, 0);
        C6335d.m22919d().m23008u().mo22909i(f28669l, "onReceiver_CMD_MEET_RTC_STU_SCREEN... = " + stringAttribute);
        if (TextUtils.equals(stringAttribute, C8560b.f28084U)) {
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n == null) {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException unused2) {
                }
                activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n == null) {
                    C6335d.m22919d().m23008u().mo22907e(f28669l, "onShowScreen error Activity");
                    return;
                }
            }
            this.f28671b.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.w0
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C8713f1.m33133i(this.f29458a, emMessage, stringAttribute3, stringAttribute8, stringAttribute6, stringAttribute, stringAttribute7, intAttribute2, stringAttribute5, stringAttribute4);
                }
            }, activityM30980n instanceof SplashActivity ? 5000 : 0);
            return;
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28107i0)) {
            if (m33159M(intAttribute)) {
                C6335d.m22919d().m23008u().mo22905d(f28669l, "recv screenSoundOp hx ignore cmd");
                return;
            } else {
                LessonOnlineManager.m41732W3(this.f36805a).m42091g7(emMessage.getIntAttribute("tag", 0) == 1);
                return;
            }
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28085V)) {
            if (m33159M(intAttribute)) {
                C6335d.m22919d().m23008u().mo22905d(f28669l, "recv unShowScreen hx ignore cmd");
                return;
            } else {
                this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.x0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8713f1.m33130f(this.f29500a);
                    }
                });
                return;
            }
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28086W)) {
            this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.y0
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C8713f1.m33125a(this.f29511a, emMessage, stringAttribute3, stringAttribute5, stringAttribute8, stringAttribute6, stringAttribute, stringAttribute7, intAttribute2);
                }
            });
            return;
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28087X)) {
            m33170X();
            return;
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28119o0)) {
            if (LessonOnlineManager.m41792q5() && TextUtils.equals(LessonOnlineManager.m41732W3(this.f36805a).m42149n3(), stringAttribute6)) {
                this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LessonOnlineManager.m41732W3(this.f29530a.f36805a).m41823A5();
                    }
                });
                return;
            }
            return;
        }
        if (TextUtils.equals(stringAttribute, C8560b.f28111k0)) {
            if (m33159M(intAttribute)) {
                C6335d.m22919d().m23008u().mo22905d(f28669l, "recv endProjection hx ignore cmd");
            } else {
                this.f28671b.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        LessonOnlineManager.m41732W3(this.f28438a.f36805a).m42025Z2();
                    }
                });
            }
        }
    }

    /* renamed from: S */
    public void m33165S(int uid, String appId, String rtcToken, String channelCode, String type, int sdkType, WebClient webClient) throws Resources.NotFoundException, NumberFormatException {
        this.f28678i = webClient;
        this.f28679j = sdkType;
        if (sdkType == LessonOnlineManager.f37142Z1) {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] onShowScreenFirst path: RONGKE -> onShowScreenFinal with rtc_screen_token=rtcToken");
            m33164R(appId, rtcToken, null, null, channelCode, type, uid + "", sdkType);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] onShowScreenFirst path: AROGA -> getTokenForShowScreen");
        m33158L(uid + "", channelCode, type);
    }

    /* renamed from: T */
    public final void m33166T(final String userId, final String uuid, final String courseId, final String channel, final String type, final String lock, final int bigScreenUid) {
        C24192k.m98527i(this.f36805a).m98531l(userId).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C8713f1.m33129e(this.f28556a, userId, uuid, courseId, channel, type, lock, bigScreenUid, (ContactPersonInfo) obj);
            }
        });
    }

    /* renamed from: U */
    public final void m33167U(String rtc_appid, String rtc_screen_token, String rtc_video_token, String rtm_video_token, String channel, int sdkType, String rongke_token) {
        C8713f1 c8713f1;
        C6335d.m22919d().m23008u().mo22935D(sdkType + " = toShowScreen... = " + channel);
        if (m33153F(this.f36805a)) {
            this.f28680k = false;
            try {
                C6518a.m23606k(this.f36805a.getApplicationContext(), this.f36805a.getString(C8207R.string.downloadres_readying)).m23623s();
            } catch (Exception unused) {
            }
            LessonOnlineManager.m41732W3(this.f36805a).m42006X1(new l(channel, true, true, sdkType));
            C6335d.m22919d().m23008u().mo22909i(f28669l, String.format("[课堂初始化] LessonOnlineManager.initData(student) -> rtc_appid=%s, rtc_video_token=%s, rtm_video_token=%s, rtc_screen_token=%s, rongke_token=%s, channel=%s", rtc_appid, rtc_video_token, rtm_video_token, rtc_screen_token, rongke_token, channel));
            LessonOnlineManager.m41732W3(this.f36805a).m42071e5(rtc_appid, rtc_video_token, rtm_video_token, rtc_screen_token, rongke_token, channel, 0, 0, 0, "", "", 0, "");
            if (sdkType == LessonOnlineManager.f37142Z1) {
                C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] LessonOnlineManager.createRtcInstance(RONGKE, TYPE_SCREEN_STU)");
                c8713f1 = this;
                LessonOnlineManager.m41732W3(c8713f1.f36805a).m42201t2(8, sdkType);
            } else {
                c8713f1 = this;
            }
            if (sdkType == LessonOnlineManager.f37141Y1) {
                try {
                    C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] LessonOnlineManager.createRtmInstance(AROGA) [student]");
                    LessonOnlineManager.m41732W3(c8713f1.f36805a).m42219v2(LessonOnlineManager.f37141Y1);
                } catch (Exception unused2) {
                }
            }
            LessonOnlineManager.m41732W3(c8713f1.f36805a).m42091g7(false);
        }
    }

    /* renamed from: V */
    public void m33168V(String rtc_appId, String rtc_token, String channel, String type, String uid, int sdkType) {
        C6335d.m22919d().m23008u().mo22909i(f28669l, String.format("[课堂初始化] toShowScreen4Cast -> appId=%s, rtc_token=%s, channel=%s, type=%s, uid=%s, sdkType=%d", rtc_appId, rtc_token, channel, type, uid, Integer.valueOf(sdkType)));
        if (m33153F(this.f36805a)) {
            try {
                C6518a.m23606k(this.f36805a.getApplicationContext(), this.f36805a.getString(C8207R.string.downloadres_readying)).m23623s();
            } catch (Exception unused) {
            }
            this.f28680k = false;
            LessonOnlineManager.m41732W3(this.f36805a).m42006X1(new l(channel, true, false, sdkType));
            LessonOnlineManager.m41732W3(this.f36805a).m42071e5(rtc_appId, sdkType == 0 ? rtc_token : null, null, null, sdkType == 0 ? null : rtc_token, channel, 0, 0, 0, "", type, Integer.parseInt(uid), "");
            LessonOnlineManager.m41732W3(this.f36805a).m42210u2(sdkType);
        }
    }

    /* renamed from: W */
    public void m33169W(String rtc_appId, String rtc_screen_token, String rtc_video_token, String rtm_video_token, String channel, String type, String uid, int sdkType) throws NumberFormatException {
        if (m33153F(this.f36805a)) {
            try {
                C6518a.m23606k(this.f36805a.getApplicationContext(), this.f36805a.getString(C8207R.string.downloadres_readying)).m23623s();
            } catch (Exception unused) {
            }
            this.f28680k = false;
            LessonOnlineManager.m41732W3(this.f36805a).m42006X1(new l(channel, true, false, sdkType));
            LessonOnlineManager.m41732W3(this.f36805a).m42071e5(rtc_appId, rtc_video_token, rtm_video_token, rtc_screen_token, null, channel, 0, 0, 0, "", type, Integer.parseInt(uid), "");
            if (sdkType == LessonOnlineManager.f37141Y1) {
                try {
                    LessonOnlineManager.m41732W3(this.f36805a).m42228w2(LessonOnlineManager.f37141Y1, uid);
                } catch (Exception unused2) {
                }
            }
        }
    }

    public C8713f1(Context mContext) {
        super(mContext);
        this.f28671b = new Handler(Looper.getMainLooper());
        this.f28675f = 0L;
        this.f28676g = null;
        this.f28677h = null;
        this.f28680k = false;
    }

    /* renamed from: b */
    public static /* synthetic */ void m33126b(C8713f1 c8713f1, String str, String str2, String str3, int i11, String str4) {
        c8713f1.getClass();
        C32813c.m133418h(str).observeForever(c8713f1.new i(str, str2, str3, i11, str4));
    }

    /* renamed from: e */
    public static /* synthetic */ void m33129e(final C8713f1 c8713f1, String str, final String str2, final String str3, final String str4, final String str5, final String str6, final int i11, ContactPersonInfo contactPersonInfo) {
        c8713f1.getClass();
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            c8713f1.m33156I(c8713f1.f28673d);
            if (contactPersonInfo != null) {
                str = contactPersonInfo.getName();
            }
            c8713f1.f28673d = new k(activityM30980n);
            c8713f1.f28673d.setCanceledOnTouchOutside(false);
            c8713f1.f28673d.setCancelable(false);
            c8713f1.f28673d.m31040u("即将观看" + str + "的屏幕广播").m31028M(c8713f1.f36805a.getString(C8207R.string.course_online_broadcast_watch_now), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.manager.b1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    C8713f1.m33131g(this.f28459a, str2, str3, str4, str5, str6, i11, dialogInterface, i12);
                }
            });
            k kVar = c8713f1.f28673d;
            if (kVar != null) {
                kVar.show();
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m33130f(C8713f1 c8713f1) {
        c8713f1.getClass();
        MeetingBean meetingBeanM42159o4 = LessonOnlineManager.m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null && !TextUtils.isEmpty(LessonOnlineManager.m41732W3(c8713f1.f36805a).m42149n3()) && meetingBeanM42159o4.type != 8) {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "正在课堂中。。。无法响应");
        } else {
            LessonOnlineManager.m41732W3(c8713f1.f36805a).m41823A5();
            c8713f1.m33156I(c8713f1.f28672c);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m33131g(C8713f1 c8713f1, String str, String str2, String str3, String str4, String str5, int i11, DialogInterface dialogInterface, int i12) {
        c8713f1.getClass();
        c8713f1.m33152E(c8713f1.new f(str, str2, str3, str4, str5, i11));
    }

    /* renamed from: h */
    public static /* synthetic */ void m33132h(C8713f1 c8713f1, String str, String str2, String str3) {
        c8713f1.getClass();
        C32813c.m133419i(str, str2).observeForever(c8713f1.new h(str2, str3, str));
    }

    /* renamed from: E */
    public final void m33152E(InterfaceC3188a<Boolean> callback) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (accountM97969F == null) {
            callback.onResult(Boolean.TRUE);
            return;
        }
        if (this.f28676g == null) {
            callback.onResult(Boolean.TRUE);
        } else if (this.f28677h == null) {
            callback.onResult(Boolean.TRUE);
        } else {
            C32813c.m133413c(accountM97969F.getPuid(), this.f28676g, this.f28677h).observeForever(new g(callback));
        }
    }

    /* renamed from: G */
    public final void m33154G(String puid, String meetUuid, String requestUuid, m onCheckPopStatusListener) {
        ((InterfaceC41629a) C32535s.m132430b().m135168c("https://appswh.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168579h0(puid, meetUuid, requestUuid).mo160392i(new a(onCheckPopStatusListener));
    }

    /* renamed from: O */
    public final void m33161O(String channelCode, ChannelTokenInfo channelTokenInfo, String type, String lock, int bigScreenUid, String uid) {
        C6335d.m22919d().m23008u().mo22935D("onMeetingResult.bean.." + type);
        try {
            ChannelTokenInfo.ChannelToken tokens = channelTokenInfo.getTokens();
            if (tokens != null) {
                String rtcScreenToken = tokens.getRtcScreenToken();
                String rtcVideoToken = tokens.getRtcVideoToken();
                String rtmVideoToken = tokens.getRtmVideoToken();
                String rtcAppid = tokens.getRtcAppid();
                String rongkeToken = tokens.getRongkeToken();
                if (TextUtils.equals(type, C8560b.f28084U)) {
                    MeetingBean meetingBean = new MeetingBean();
                    meetingBean.type = 8;
                    meetingBean.qrcode = channelCode;
                    LessonOnlineManager.m41732W3(this.f36805a).m41916L8(meetingBean);
                    m33167U(rtcAppid, rtcScreenToken, rtcVideoToken, rtmVideoToken, channelCode, channelTokenInfo.getSdkType(), rongkeToken);
                    return;
                }
                if (TextUtils.equals(type, C8560b.f28086W)) {
                    MeetingBean meetingBean2 = new MeetingBean();
                    meetingBean2.type = 7;
                    meetingBean2.qrcode = channelCode;
                    LessonOnlineManager.m41732W3(this.f36805a).m41916L8(meetingBean2);
                    m33155H(channelTokenInfo.getSdkType(), rtcAppid, rtcVideoToken, rtmVideoToken, rtcScreenToken, rongkeToken, channelCode, bigScreenUid, lock);
                    return;
                }
                if (TextUtils.equals(type, "mainScreen")) {
                    MeetingBean meetingBean3 = new MeetingBean();
                    meetingBean3.type = 5;
                    meetingBean3.qrcode = channelCode;
                    LessonOnlineManager.m41732W3(this.f36805a).m41916L8(meetingBean3);
                    m33164R(rtcAppid, rtcScreenToken, rtcVideoToken, rtmVideoToken, channelCode, type, uid, this.f28679j);
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22954v("onMeetingResult.bean..e = " + e11);
        }
    }

    /* renamed from: Q */
    public final void m33163Q(String messageUid, String uuid, String courseId, String meetCode, String type, String lock, int bigScreenUid, String requestUuid, String shareUidSelf) {
        C6335d.m22919d().m23008u().mo22909i(f28669l, "onShowScreen...");
        String puid = AccountManager.m97946E().m97969F().getPuid();
        m33154G(puid, uuid, requestUuid, new e(messageUid, puid, uuid, courseId, meetCode, type, lock, bigScreenUid, requestUuid, shareUidSelf));
    }

    /* renamed from: R */
    public void m33164R(String appId, String rtc_screen_token, String rtcVideoToken, String rtm_video_Token, String channelCode, String type, String uid, int sdkType) throws Resources.NotFoundException, NumberFormatException {
        C6335d.m22919d().m23008u().mo22909i(f28669l, String.format("[课堂初始化] onShowScreenFinal -> appId=%s, rtc_screen_token=%s, rtcVideoToken=%s, rtm_video_Token=%s, channel=%s, type=%s, uid=%s, sdkType=%d", appId, rtc_screen_token, rtcVideoToken, rtm_video_Token, channelCode, type, uid, Integer.valueOf(sdkType)));
        if (LessonOnlineManager.m41792q5() || !TextUtils.isEmpty(LessonOnlineManager.m41732W3(this.f36805a).m42149n3())) {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "onShowScreen:  isInMeeting");
            if (LessonOnlineManager.m41729V3().f37283s != LessonOnlineManager.f37148f2 && LessonOnlineManager.m41729V3().f37283s != LessonOnlineManager.f37150h2) {
                LessonOnlineManager.m41729V3().m42138l9();
                return;
            }
        }
        LessonOnlineManager.m41729V3().f37283s = LessonOnlineManager.f37147e2;
        if (sdkType == LessonOnlineManager.f37142Z1) {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] onShowScreenFinal next: toShowScreen4Cast (RONGKE)");
            m33124J().m33168V(appId, rtc_screen_token, channelCode, type, uid, sdkType);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f28669l, "[课堂初始化] onShowScreenFinal next: toShowScreen4CastAroga (AROGA)");
            m33124J().m33169W(appId, rtc_screen_token, rtcVideoToken, rtm_video_Token, channelCode, type, uid, sdkType);
        }
        if ((LessonOnlineManager.m41732W3(this.f36805a).m42105i3() != null || LessonOnlineManager.m41732W3(this.f36805a).m41840C4() != null) && this.f28678i != null) {
            LessonOnlineManager.m41732W3(this.f36805a).m41980T8(this.f28678i);
        }
    }

    /* renamed from: X */
    public void m33170X() {
        C6335d.m22919d().m23008u().mo22909i(f28669l, "unBroadcastScreen.CmdUndBroadcastScreenEvent..");
        EventBus.getDefault().post(new C41382a());
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && CmdMeetRtcBroadcastScreenActivity.f37003w.equals(activityM30980n.getClass().getSimpleName())) {
            return;
        }
        LessonOnlineManager.m41729V3().m41823A5();
    }

    /* renamed from: Y */
    public final void m33171Y(String puid, int status, String meetUuid, String messageUid, String courseId, String meetCode, String type, String lock, int bigScreenUid, String requestUuid, String shareUidSelf, String deviceId) {
        ((InterfaceC41629a) C32535s.m132430b().m135168c("https://appswh.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168561X(puid, status, meetUuid, requestUuid, deviceId).mo160392i(new j(status, meetUuid, courseId, meetCode, type, lock, bigScreenUid, messageUid, shareUidSelf));
    }
}
