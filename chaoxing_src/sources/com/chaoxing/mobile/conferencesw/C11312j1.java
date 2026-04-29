package com.chaoxing.mobile.conferencesw;

import a10.C0052a;
import a10.C0054c;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.conferencesw.C11312j1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.C11277c;
import com.chaoxing.mobile.conferencesw.bean.C11278d;
import com.chaoxing.mobile.conferencesw.system.DesktopShareService;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.util.C26103i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.RKCloudConferenceEngine;
import com.rkcloud.conferenceengine.constants.RKConfConstants;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.entity.ConfUserEntity;
import com.rkcloud.conferenceengine.entity.RKCloudConferenceEngineRTCStats;
import com.rkcloud.conferenceengine.entity.RKConfVideoSourceType;
import com.rkcloud.conferenceengine.entity.RKConferenceEngineQualityType;
import com.rkcloud.conferenceengine.entity.RKEngineConfig;
import com.rkcloud.conferenceengine.entity.RoomInfoEntity;
import com.rkcloud.conferenceengine.entity.RtcConnection;
import com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.conferenceengine.translate.DataChannelState;
import com.rkcloud.data.AudioSpeakModel;
import com.rkcloud.data.CameraCaptureConfig;
import com.rkcloud.data.RKConferenceEngineAudioState;
import com.rkcloud.data.RKConferenceEngineVideoState;
import com.rkcloud.data.StateReason;
import com.rkcloud.data.VideoDisplayConfig;
import com.rkcloud.data.VideoResolution;
import com.rkcloud.data.VideoType;
import io.agora.rtc2.IRtcEngineEventHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import m00.C37593d;
import org.json.JSONException;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import wf.C41199a;
import wf.C41201c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11312j1 {

    /* renamed from: B */
    public static final String f38275B = "j1";

    /* renamed from: C */
    public static final int f38276C = 10086;

    /* renamed from: D */
    public static final String f38277D = "{\"JoinIncognito\":1}";

    /* renamed from: E */
    public static C11312j1 f38278E;

    /* renamed from: a */
    public Context f38280a;

    /* renamed from: b */
    public Handler f38281b;

    /* renamed from: c */
    public RKCloudConferenceEngine f38282c;

    /* renamed from: d */
    public RKCloudConferenceEngine f38283d;

    /* renamed from: e */
    public C11277c f38284e;

    /* renamed from: f */
    public String f38285f;

    /* renamed from: g */
    public RKCloudConferenceEngine f38286g;

    /* renamed from: h */
    public int f38287h;

    /* renamed from: l */
    public String f38291l;

    /* renamed from: m */
    public String f38292m;

    /* renamed from: n */
    public int f38293n;

    /* renamed from: o */
    public int f38294o;

    /* renamed from: p */
    public int f38295p;

    /* renamed from: q */
    public int f38296q;

    /* renamed from: u */
    public String f38300u;

    /* renamed from: w */
    public C0052a f38302w;

    /* renamed from: x */
    public ViewGroup f38303x;

    /* renamed from: i */
    public boolean f38288i = true;

    /* renamed from: j */
    public boolean f38289j = false;

    /* renamed from: k */
    public boolean f38290k = false;

    /* renamed from: r */
    public AudioSpeakModel f38297r = AudioSpeakModel.SPEAKER;

    /* renamed from: s */
    public boolean f38298s = false;

    /* renamed from: t */
    public boolean f38299t = false;

    /* renamed from: v */
    public boolean f38301v = false;

    /* renamed from: y */
    public final Map<String, ViewGroup> f38304y = new HashMap();

    /* renamed from: z */
    public final Map<String, ViewGroup> f38305z = new HashMap();

    /* renamed from: A */
    public final Map<String, Boolean> f38279A = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$a */
    public class a implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f38306a;

        /* renamed from: b */
        public final /* synthetic */ boolean f38307b;

        /* renamed from: c */
        public final /* synthetic */ boolean f38308c;

        /* renamed from: d */
        public final /* synthetic */ RKCloudConferenceEngine f38309d;

        /* renamed from: e */
        public final /* synthetic */ C11277c f38310e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$a$a, reason: collision with other inner class name */
        public class RunnableC42080a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42080a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                C11312j1.this.m43361Z(aVar.f38309d, aVar.f38306a, aVar.f38308c);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RKConfErrorCode val$errorCode;

            public b(final RKConfErrorCode val$errorCode) {
                this.val$errorCode = val$errorCode;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11277c c11277c = a.this.f38310e;
                if (c11277c != null) {
                    c11277c.mo42307j(this.val$errorCode.getCode());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$channel, final boolean val$mainChannel, final boolean val$isGroupMode, final RKCloudConferenceEngine val$conferenceEngine, final C11277c val$onlineCourseListener) {
            this.f38306a = val$channel;
            this.f38307b = val$mainChannel;
            this.f38308c = val$isGroupMode;
            this.f38309d = val$conferenceEngine;
            this.f38310e = val$onlineCourseListener;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            String str = String.format(Locale.getDefault(), "初始化失败, 错误码为：%d, 原因说明：%s", Integer.valueOf(errorCode.getCode()), errorCode.getDescription());
            C6335d.m22919d().m23008u().mo22905d(C11312j1.f38275B, "------createInstance() onFailed------" + str);
            C11312j1.this.f38281b.post(new b(errorCode));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "[课堂初始化] createInstance init success: channel=" + this.f38306a + ", mainChannel=" + this.f38307b + ", isGroupMode=" + this.f38308c);
            C11312j1.this.f38281b.post(new RunnableC42080a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$b */
    public class b implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ RKConfRequestCallBack f38312a;

        public b(final RKConfRequestCallBack val$rkConfRequestCallBack) {
            this.f38312a = val$rkConfRequestCallBack;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            this.f38312a.onFailed(rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            this.f38312a.onSuccess(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$c */
    public class c implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ boolean f38314a;

        /* renamed from: b */
        public final /* synthetic */ String f38315b;

        public c(final boolean val$isClose, final String val$userId) {
            this.f38314a = val$isClose;
            this.f38315b = val$userId;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            if (this.f38314a) {
                String.format("您对%s的关闭视频操作执行失败，原因为：%s", this.f38315b, errorCode.getDescription());
            } else {
                String.format("您对%s的开启视频操作执行失败，原因为：%s", this.f38315b, errorCode.getDescription());
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            if (this.f38314a) {
                String.format("您对%s的关闭视频操作执行成功", this.f38315b);
            } else {
                String.format("您对%s的开启视频操作执行成功", this.f38315b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$d */
    public class d implements RKConfRequestCallBack {
        public d() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage2Peer--onFailed--errorCode: " + errorCode, new Object[0]));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage2Peer--onSuccess", new Object[0]));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$e */
    public class e implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f38318a;

        public e(final List val$datas) {
            this.f38318a = val$datas;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.f38318a.iterator();
            while (it.hasNext()) {
                int iM106650u = C26103i.m106650u(((ConfUserEntity) it.next()).getUserId(), -1);
                if (iM106650u > -1) {
                    C11350s1.m43545A().m43592i(iM106650u);
                }
            }
            C11350s1.m43545A().m43622z0();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$f */
    public class f implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ C11277c f38320a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f38321b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                InterfaceC24110v interfaceC24110v = f.this.f38321b;
                if (interfaceC24110v != null) {
                    interfaceC24110v.mo30046a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public f(final C11277c val$onlineCourseListener, final InterfaceC24110v val$operable) {
            this.f38320a = val$onlineCourseListener;
            this.f38321b = val$operable;
        }

        /* renamed from: a */
        public static /* synthetic */ void m43393a(InterfaceC24110v interfaceC24110v) {
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            ArrayList<UserStatusData> arrayList;
            List<UserStatusData> listM43573L = C11350s1.m43545A().m43573L();
            if (listM43573L != null) {
                arrayList = new ArrayList(listM43573L);
            } else {
                arrayList = new ArrayList();
            }
            for (UserStatusData userStatusData : arrayList) {
                if (userStatusData != null) {
                    String puid = AccountManager.m97946E().m97969F().getPuid();
                    if (!TextUtils.isEmpty(puid)) {
                        if (!puid.equals(userStatusData.mUid + "") && C11312j1.this.f38296q == 8) {
                            return;
                        }
                    }
                    if (userStatusData.containStatus(4)) {
                        int i11 = C11350s1.f38502r + userStatusData.mUid;
                        C11277c c11277c = this.f38320a;
                        if (c11277c != null) {
                            int screenShown = userStatusData.getScreenShown();
                            int i12 = LessonOnlineManager.f37144b2;
                            if (screenShown != i12) {
                                i12 = LessonOnlineManager.f37145c2;
                            }
                            c11277c.mo42315s(i11, 1, 6, 0, i12);
                        }
                    }
                    if (!userStatusData.containStatus(2)) {
                        C11312j1.this.m43326D(userStatusData.mUid + "", true);
                        C11277c c11277c2 = this.f38320a;
                        if (c11277c2 != null) {
                            c11277c2.onRemoteAudioStateChanged(userStatusData.mUid, 4, 6, 0);
                        }
                    }
                    if (!userStatusData.containStatus(1) && userStatusData.mView == null) {
                        userStatusData.mView = new RelativeLayout(C11312j1.this.f38280a);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        layoutParams.addRule(13);
                        userStatusData.mView.setLayoutParams(layoutParams);
                    }
                }
            }
            C11350s1.m43545A().m43597l0();
            C11312j1.this.f38281b.postDelayed(new a(), 50L);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22908e(C11312j1.f38275B, "onerror", throwable);
            C11350s1.m43545A().m43597l0();
            Handler handler = C11312j1.this.f38281b;
            final InterfaceC24110v interfaceC24110v = this.f38321b;
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.k1
                @Override // java.lang.Runnable
                public final void run() {
                    C11312j1.f.m43393a(interfaceC24110v);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$g */
    public class g implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f38323a;

        public g(final List val$datas) {
            this.f38323a = val$datas;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f38323a;
            if (list != null && list.size() > 0) {
                for (ConfUserEntity confUserEntity : this.f38323a) {
                    C6335d.m22919d().mo22905d(C11312j1.f38275B, "syncRoomAttendees ext->" + confUserEntity.getExt());
                    if (!TextUtils.equals(C11312j1.f38277D, confUserEntity.getExt())) {
                        C11350s1.m43545A().m43583b(confUserEntity, C11312j1.this.f38280a);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$i */
    public class i implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f38326a;

        public i(final String val$channel) {
            this.f38326a = val$channel;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(final RKConfErrorCode errorCode) {
            C11312j1.this.f38281b.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.l1
                @Override // java.lang.Runnable
                public final void run() {
                    C11312j1.i.m43394a(this.f38373a, errorCode);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ void m43394a(i iVar, RKConfErrorCode rKConfErrorCode) {
            int code;
            String description;
            iVar.getClass();
            if (rKConfErrorCode != null) {
                code = rKConfErrorCode.getCode();
                description = rKConfErrorCode.getDescription();
            } else {
                code = -1;
                description = "未知错误";
            }
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, String.format("joinRoom onFailed, 错误码：%d, 原因：%s", Integer.valueOf(code), description));
            if (C11312j1.this.f38284e != null) {
                C11312j1.this.f38284e.mo42308k(code, description);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, this.f38326a + " = joinRoom onSuccess= " + obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11312j1.this.m43391z();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$k */
    public class k implements InterfaceC40499d<Boolean> {
        public k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (C11312j1.this.f38284e != null) {
                C11312j1.this.f38284e.onMemberCountUpdated(C11350s1.m43545A().m43573L().size());
            }
            C11350s1.m43545A().m43597l0();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22903b(C11312j1.f38275B, "-onSyncConfInfo onError-", tr2);
            if (C11312j1.this.f38284e != null) {
                C11312j1.this.f38284e.onMemberCountUpdated(C11350s1.m43545A().m43573L().size());
            }
            C11350s1.m43545A().m43597l0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$l */
    public class l implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f38329a;

        public l(final String val$content) {
            this.f38329a = val$content;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage--onFailed--errorCode: " + errorCode, new Object[0]));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage--onSuccess" + this.f38329a, new Object[0]));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$m */
    public class m implements RKConfRequestCallBack {
        public m() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage2Peer--onFailed--errorCode: " + errorCode, new Object[0]));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("sendCustomMessage2Peer--onSuccess", new Object[0]));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$n */
    public class n implements RKConfRequestCallBack {
        public n() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$o */
    public class o implements RKConfRequestCallBack {
        public o() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$p */
    public class p implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ boolean f38334a;

        /* renamed from: b */
        public final /* synthetic */ String f38335b;

        public p(final boolean val$isMute, final String val$userId) {
            this.f38334a = val$isMute;
            this.f38335b = val$userId;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode errorCode) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, this.f38334a ? String.format("您对%s的静音操作执行失败，原因为：%s", this.f38335b, errorCode.getDescription()) : String.format("您对%s的取消静音操作执行失败，原因为：%s", this.f38335b, errorCode.getDescription()));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object obj) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, this.f38334a ? String.format("您对%s的静音操作执行成功", this.f38335b) : String.format("您对%s的取消静音操作执行成功", this.f38335b));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$q */
    public class q implements RKConfEventCallBack {

        /* renamed from: a */
        public C11277c f38337a;

        /* renamed from: b */
        public boolean f38338b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;
            final /* synthetic */ String val$roomId;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$a$a, reason: collision with other inner class name */
            public class RunnableC42081a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42081a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C11312j1.this.m43391z();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$a$b */
            public class b implements InterfaceC24110v {
                public b() {
                }

                @Override // com.chaoxing.study.account.InterfaceC24110v
                /* renamed from: a */
                public void mo30046a() {
                    C11312j1.this.f38289j = true;
                    C11312j1 c11312j1 = C11312j1.this;
                    boolean z11 = c11312j1.f38298s || c11312j1.f38299t;
                    C6335d.m22919d().m23008u().mo22905d(C11312j1.f38275B, "set MainChannel EnterSuccess");
                    if (!C11350s1.m43557a0(C11350s1.m43547D(C11350s1.m43545A().f38513i + "")) && C11330m.m43460j() == 1 && C11330m.m43457g() == 0 && C11330m.m43459i() == 1 && C11330m.m43458h() == 0 && C11312j1.this.f38293n == 1 && C11312j1.this.f38294o == 1) {
                        Context context = C11312j1.this.f38280a;
                        C6518a.m23606k(context, context.getString(C8207R.string.course_online_teacher_lock_all)).m23623s();
                    } else {
                        boolean zM43558b0 = C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid());
                        if (z11 && zM43558b0) {
                            if (LessonOnlineManager.m41729V3().f37208P0) {
                                LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42108i6(false);
                            }
                        } else if (C11312j1.this.f38294o == 1) {
                            LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42108i6(false);
                        }
                        if (!zM43558b0) {
                            int i11 = C11330m.f38451w;
                            if (i11 == 2) {
                                if (C11312j1.this.f38293n == 1 && C11350s1.m43545A().m43573L().size() > 6) {
                                    C11312j1.this.f38293n = 0;
                                    Context context2 = C11312j1.this.f38280a;
                                    C6518a.m23606k(context2, context2.getString(C8207R.string.course_online_teacher_has_mute_voice)).m23623s();
                                } else if (C11312j1.this.f38293n == 1) {
                                    LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42090g6(false, false);
                                }
                            } else if (i11 == 0) {
                                Context context3 = C11312j1.this.f38280a;
                                C6518a.m23606k(context3, context3.getString(C8207R.string.course_online_teacher_has_mute_voice)).m23623s();
                            } else if (C11312j1.this.f38293n == 1) {
                                LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42090g6(false, false);
                            }
                        } else if (z11) {
                            if (LessonOnlineManager.m41729V3().f37210Q0) {
                                C11312j1.this.f38282c.enablePublishAudioStream(false);
                                LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42090g6(false, false);
                            }
                        } else if (C11312j1.this.f38293n == 1) {
                            LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m42090g6(false, false);
                        }
                    }
                    if (C11312j1.this.f38295p == 1) {
                        LessonOnlineManager.m41732W3(C11312j1.this.f38280a).m41997V9(C8104e.m30969l().m30980n());
                    }
                    C11312j1.this.f38299t = false;
                }
            }

            public a(final String val$roomId, final List val$list) {
                this.val$roomId = val$roomId;
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                q qVar = q.this;
                if (!qVar.f38338b) {
                    boolean zM43356U = C11312j1.this.m43356U(this.val$roomId);
                    boolean zM43357V = C11312j1.this.m43357V(this.val$roomId);
                    C6335d.m22919d().mo22905d(C11312j1.f38275B, "fxa isMiddleChannel->" + zM43356U + " isWaitChannel:" + zM43357V + " roomId:" + this.val$roomId);
                    if (!zM43356U && !zM43357V) {
                        C11312j1.this.f38298s = true;
                    }
                }
                if (!TextUtils.equals(C11312j1.this.f38285f, this.val$roomId)) {
                    if (C11312j1.this.m43356U(this.val$roomId)) {
                        if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                            LessonOnlineManager.m41729V3().m42198s8();
                        }
                    } else if (C11312j1.this.m43357V(this.val$roomId)) {
                        C11312j1.this.m43346N0(this.val$roomId, this.val$list);
                    } else {
                        C11277c c11277c = q.this.f38337a;
                        if (c11277c != null) {
                            c11277c.mo42306i();
                        }
                        C6335d.m22919d().mo22909i(C11312j1.f38275B, "enterGroupChannel isEnterGroupSuccess");
                        C11312j1.this.f38281b.postDelayed(new RunnableC42081a(), 1500L);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C11312j1.this.m43362a0(this.val$roomId);
                q qVar2 = q.this;
                C11312j1.this.m43344M0(this.val$list, qVar2.f38337a, new b());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                q.this.f38337a.onConnectionStateChanged(4, 5);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                q.this.f38337a.onNetworkQuality(0, 3, 3);
                q.this.f38337a.onConnectionStateChanged(3, 2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11277c c11277c = q.this.f38337a;
                if (c11277c != null) {
                    c11277c.mo42311n();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$roomId;
            final /* synthetic */ String val$uid;
            final /* synthetic */ String val$uniqueUser;
            final /* synthetic */ RKConfConstants.UserState val$userState;

            @Override // java.lang.Runnable
            public void run() {
                C11277c c11277c;
                NBSRunnableInstrumentation.preRunMethod(this);
                RKConfConstants.UserState userState = this.val$userState;
                if (userState == RKConfConstants.UserState.JOIN) {
                    C11278d c11278d = new C11278d(this.val$uniqueUser, this.val$roomId);
                    q qVar = q.this;
                    if (qVar.f38337a != null) {
                        if (C11312j1.this.m43387x(this.val$uniqueUser, this.val$roomId)) {
                            q.this.f38337a.mo42313p(c11278d, this.val$roomId);
                        } else if (TextUtils.isEmpty(this.val$roomId) || !this.val$roomId.endsWith("waitRoom")) {
                            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "onRoomMemberStateChange uniqueUser:" + this.val$uniqueUser + " in group");
                        } else {
                            C11350s1.m43545A().m43593j(c11278d);
                            C11350s1.m43545A().m43622z0();
                        }
                    }
                } else if (userState == RKConfConstants.UserState.LEAVE) {
                    int iM106650u = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    int i11 = C11350s1.f38502r + iM106650u;
                    if (C11350s1.m43545A().m43581Y(i11) && (c11277c = q.this.f38337a) != null) {
                        c11277c.onUserOffline(i11, 0);
                    }
                    try {
                        ViewGroup viewGroup = (ViewGroup) C11312j1.this.f38304y.remove(iM106650u + "");
                        if (viewGroup != null) {
                            viewGroup.removeAllViews();
                        }
                        C11312j1.this.f38279A.remove(C11312j1.this.m43383v(this.val$uniqueUser, VideoType.VIDEO));
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22908e(C11312j1.f38275B, "onRoomMemberStateChange mOthersVideoContainerMap.remove err", e11);
                    }
                    try {
                        ViewGroup viewGroup2 = (ViewGroup) C11312j1.this.f38305z.remove(iM106650u + "");
                        if (viewGroup2 != null) {
                            viewGroup2.removeAllViews();
                        }
                        C11312j1.this.f38279A.remove(C11312j1.this.m43383v(this.val$uniqueUser, VideoType.SHARE));
                    } catch (Exception e12) {
                        C6335d.m22919d().m23008u().mo22908e(C11312j1.f38275B, "onRoomMemberStateChange mOthersVideoContainerMap.remove err", e12);
                    }
                    C11278d c11278d2 = new C11278d(this.val$uniqueUser, this.val$roomId);
                    C11277c c11277c2 = q.this.f38337a;
                    if (c11277c2 != null) {
                        c11277c2.mo42314q(c11278d2, this.val$roomId);
                    }
                } else if (userState == RKConfConstants.UserState.BEKICKOUT) {
                    C11338o1 c11338o1 = new C11338o1();
                    c11338o1.setText(C11312j1.this.m43345N(this.val$uniqueUser));
                    C11277c c11277c3 = q.this.f38337a;
                    if (c11277c3 != null) {
                        c11277c3.onMessageReceived(c11338o1, "");
                    }
                } else if (userState == RKConfConstants.UserState.PUBLISH_AUDIO) {
                    int iM106650u2 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u2 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (C11312j1.this.f38298s && C11350s1.m43557a0(C11350s1.m43547D(this.val$uniqueUser))) {
                        C11312j1.this.m43328E(this.val$uniqueUser, true);
                        C6335d.m22919d().mo22909i(C11312j1.f38275B, "订阅EX频道教师音频: " + this.val$uniqueUser);
                    }
                    if (!C11350s1.m43560d0(iM106650u2)) {
                        C11312j1.this.m43326D(this.val$uniqueUser, true);
                    }
                    C11277c c11277c4 = q.this.f38337a;
                    if (c11277c4 != null) {
                        c11277c4.onRemoteAudioStateChanged(iM106650u2, 4, 6, 0);
                    }
                } else if (userState == RKConfConstants.UserState.UNPUBLISH_AUDIO) {
                    int iM106650u3 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u3 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (!C11350s1.m43560d0(iM106650u3)) {
                        C11312j1.this.m43326D(this.val$uniqueUser, false);
                    }
                    C11277c c11277c5 = q.this.f38337a;
                    if (c11277c5 != null) {
                        c11277c5.onRemoteAudioStateChanged(iM106650u3, 3, 5, 0);
                    }
                } else if (userState == RKConfConstants.UserState.PUBLISH_VIDEO_CAMERA) {
                    int iM106650u4 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u4 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    q qVar2 = q.this;
                    if (qVar2.f38337a != null && C11312j1.this.m43387x(this.val$uniqueUser, this.val$roomId)) {
                        q.this.f38337a.mo42315s(iM106650u4, 1, 6, 0, LessonOnlineManager.f37145c2);
                    }
                } else if (userState == RKConfConstants.UserState.UNPUBLISH_VIDEO_CAMERA) {
                    int iM106650u5 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u5 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        ViewGroup viewGroup3 = (ViewGroup) C11312j1.this.f38304y.remove(iM106650u5 + "");
                        if (viewGroup3 != null) {
                            viewGroup3.removeAllViews();
                        }
                        C11312j1.this.f38279A.remove(C11312j1.this.m43383v(this.val$uniqueUser, VideoType.VIDEO));
                    } catch (Exception e13) {
                        C6335d.m22919d().m23008u().mo22908e(C11312j1.f38275B, "onRoomMemberStateChange mOthersVideoContainerMap.remove err", e13);
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    q qVar3 = q.this;
                    if (qVar3.f38337a != null && C11312j1.this.m43387x(this.val$uniqueUser, this.val$roomId)) {
                        q.this.f38337a.mo42315s(iM106650u5, 0, 5, 0, LessonOnlineManager.f37145c2);
                    }
                } else if (userState == RKConfConstants.UserState.PUBLISH_VIDEO_SHARE) {
                    int iM106650u6 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u6 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    int i12 = LessonOnlineManager.f37145c2;
                    int i13 = C11350s1.f38502r;
                    if (iM106650u6 < i13) {
                        iM106650u6 += i13;
                    } else {
                        i12 = LessonOnlineManager.f37144b2;
                    }
                    int i14 = iM106650u6;
                    int i15 = i12;
                    C11277c c11277c6 = q.this.f38337a;
                    if (c11277c6 != null) {
                        c11277c6.mo42315s(i14, 1, 6, 0, i15);
                    }
                } else if (userState == RKConfConstants.UserState.UNPUBLISH_VIDEO_SHARE) {
                    int iM106650u7 = C26103i.m106650u(this.val$uniqueUser, -1);
                    if (iM106650u7 < 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        ViewGroup viewGroup4 = (ViewGroup) C11312j1.this.f38305z.remove(iM106650u7 + "");
                        if (viewGroup4 != null) {
                            viewGroup4.removeAllViews();
                        }
                        C11312j1.this.f38279A.remove(C11312j1.this.m43383v(this.val$uniqueUser, VideoType.SHARE));
                    } catch (Exception e14) {
                        C6335d.m22919d().m23008u().mo22908e(C11312j1.f38275B, "onRoomMemberStateChange mOthersVideoContainerMap.remove err", e14);
                    }
                    if (!TextUtils.isEmpty(this.val$uid) && !this.val$uid.equals(this.val$uniqueUser) && C11312j1.this.f38296q == 8) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    int i16 = LessonOnlineManager.f37143a2;
                    int i17 = C11350s1.f38502r;
                    if (iM106650u7 < i17) {
                        iM106650u7 += i17;
                    } else {
                        i16 = LessonOnlineManager.f37144b2;
                    }
                    int i18 = i16;
                    int i19 = iM106650u7;
                    C11277c c11277c7 = q.this.f38337a;
                    if (c11277c7 != null) {
                        c11277c7.mo42315s(i19, 0, 5, 0, i18);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            public e(final RKConfConstants.UserState val$userState, final String val$uniqueUser, final String val$roomId, final String val$uid) {
                this.val$userState = val$userState;
                this.val$uniqueUser = val$uniqueUser;
                this.val$roomId = val$roomId;
                this.val$uid = val$uid;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.j1$q$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11277c c11277c = q.this.f38337a;
                if (c11277c != null) {
                    c11277c.mo42307j(RKConfErrorCode.JOIN_ROOM_FAILED.getCode());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public q(C11277c onlineCourseListener, boolean mainChannel) {
            this.f38337a = onlineCourseListener;
            this.f38338b = mainChannel;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onCustomMessage(RtcConnection connection, String sender, String receiver, String message) {
            String roomId = connection != null ? connection.getRoomId() : "";
            C6335d.m22919d().mo22905d(C11312j1.f38275B, String.format("onCustomMessage roomId=%s, sender=%s, receiver=%s, message=%s", roomId, sender, receiver, message));
            if (TextUtils.isEmpty(message)) {
                return;
            }
            C11338o1 c11338o1 = new C11338o1();
            c11338o1.setText(message);
            if (this.f38337a != null) {
                if (TextUtils.isEmpty(receiver)) {
                    this.f38337a.onMessageReceived(c11338o1, new C11278d(sender, roomId));
                } else {
                    this.f38337a.onMessageReceived(c11338o1, sender);
                }
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onNetworkQuality(RtcConnection connection, String userId, RKConferenceEngineQualityType rkConferenceEngineQualityType, RKConferenceEngineQualityType rkConferenceEngineQualityType1) {
            C11277c c11277c = this.f38337a;
            if (c11277c != null) {
                c11277c.onNetworkQuality(C26103i.m106649t(userId), rkConferenceEngineQualityType.getValue(), rkConferenceEngineQualityType1.getValue());
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRepeatLogin(RtcConnection connection) {
            C11277c c11277c = this.f38337a;
            if (c11277c != null) {
                c11277c.onConnectionStateChanged(3, 8);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onReportAudioVolumeIndicationOfSpeakers(RtcConnection connection, List<C0054c> volumeList) {
            String roomId = connection != null ? connection.getRoomId() : "";
            if (volumeList == null || volumeList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < volumeList.size(); i11++) {
                C0054c c0054c = volumeList.get(i11);
                if (c0054c != null) {
                    IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = new IRtcEngineEventHandler.AudioVolumeInfo();
                    try {
                        audioVolumeInfo.uid = Integer.parseInt(c0054c.m155e());
                        audioVolumeInfo.volume = c0054c.m156f();
                        arrayList.add(audioVolumeInfo);
                    } catch (NumberFormatException e11) {
                        C6335d.m22919d().m23008u().mo22907e(C11312j1.f38275B, c0054c.m155e() + ":onReportAudioVolumeIndicationOfSpeakers:" + e11);
                    }
                }
            }
            IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfoArr = (IRtcEngineEventHandler.AudioVolumeInfo[]) arrayList.toArray(new IRtcEngineEventHandler.AudioVolumeInfo[arrayList.size()]);
            C11277c c11277c = this.f38337a;
            if (c11277c != null) {
                c11277c.mo42305h(audioVolumeInfoArr, 0, roomId);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomError(RtcConnection connection, RKConfErrorCode errorCode, String reason) {
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, String.format("onRoomError uid=%s, roomId=%s, errorCode=%s", connection != null ? connection.getLocalUid() : "", connection != null ? connection.getRoomId() : "", errorCode));
            if (RKConfErrorCode.JOIN_ROOM_FAILED.getCode() == errorCode.getCode()) {
                C11312j1.this.f38281b.post(new f());
                return;
            }
            if (RKConfErrorCode.AUDIO_UNMUTE_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.AUDIO_MUTE_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.AUDIO_SUBSCRIBE_OPEN_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.AUDIO_SUBSCRIBE_CANCEL_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.CAMERA_OPEN_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.CAMERA_CLOSE_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.CAMERA_SUBSCRIBE_OPEN_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.CAMERA_SUBSCRIBE_CANCEL_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.SHARE_START_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.SHARE_CLOSE_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.SHARE_SUBSCRIBE_OPEN_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.SHARE_SUBSCRIBE_CANCEL_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.CAMERA_CHANGE_FAILED.getCode() == errorCode.getCode() || RKConfErrorCode.NO_NETWORK.getCode() == errorCode.getCode()) {
                return;
            }
            RKConfErrorCode.FAILURE_NO_REASON.getCode();
            errorCode.getCode();
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomMemberStateChange(RtcConnection connection, String uniqueUser, RKConfConstants.UserState userState) {
            String localUid = connection != null ? connection.getLocalUid() : "";
            String roomId = connection != null ? connection.getRoomId() : "";
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, String.format("onRoomMemberStateChange uid=%s, roomId=%s, uniqueUser=%s, userState=%s", localUid, roomId, uniqueUser, userState.toString()));
            if (TextUtils.isEmpty(uniqueUser)) {
                return;
            }
            C11312j1.this.f38281b.post(new e(userState, uniqueUser, roomId, localUid));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRoomStateChange(RtcConnection connection, RKConfConstants.RoomState roomState) {
            Handler handler;
            String localUid = connection != null ? connection.getLocalUid() : "";
            String roomId = connection != null ? connection.getRoomId() : "";
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("onRoomStateChange uid=%s, roomId=%s , roomState=%s,  s=%s", localUid, roomId, roomState, "sdk已删除该字段"));
            if (roomState == RKConfConstants.RoomState.STARTED) {
                RKCloudConferenceEngine rKCloudConferenceEngine = this.f38338b ? C11312j1.this.f38282c : (C11312j1.this.m43357V(roomId) || C11312j1.this.m43356U(roomId)) ? C11312j1.this.f38283d : C11312j1.this.f38286g;
                if (rKCloudConferenceEngine != null) {
                    RoomInfoEntity roomInfo = rKCloudConferenceEngine.getRoomInfo();
                    if (roomInfo == null) {
                        C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "fxa onRoomStateChange roomInfoEntity null roomId :" + roomId);
                        return;
                    }
                    List<ConfUserEntity> memberList = roomInfo.getMemberList();
                    if (memberList != null) {
                        m43396a(localUid, roomId, memberList);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "fxa onRoomStateChange userEntities null roomId:" + roomId);
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "fxa onRoomStateChange roomInfoEntity null roomId :" + roomId);
                }
            }
            if (roomState == RKConfConstants.RoomState.INTERRUPTED) {
                if (this.f38337a == null || (handler = C11312j1.this.f38281b) == null) {
                    return;
                }
                handler.post(new b());
                return;
            }
            if (roomState == RKConfConstants.RoomState.RESUME) {
                C11312j1.this.f38281b.post(new c());
                return;
            }
            if (roomState == RKConfConstants.RoomState.CLOSE) {
                C11312j1.this.f38281b.post(new d());
                return;
            }
            if (roomState == RKConfConstants.RoomState.AUDIO_MUTE) {
                C11338o1 c11338o1 = new C11338o1();
                c11338o1.setText(C41201c.f149587f);
                C11278d c11278d = new C11278d("", roomId);
                C11277c c11277c = this.f38337a;
                if (c11277c != null) {
                    c11277c.onMessageReceived(c11338o1, c11278d);
                    return;
                }
                return;
            }
            if (roomState == RKConfConstants.RoomState.AUDIO_UNMUTE) {
                C11338o1 c11338o12 = new C11338o1();
                c11338o12.setText(C41201c.f149588g);
                C11278d c11278d2 = new C11278d("", roomId);
                C11277c c11277c2 = this.f38337a;
                if (c11277c2 != null) {
                    c11277c2.onMessageReceived(c11338o12, c11278d2);
                }
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onSnapshotTaken(RtcConnection connection, String userId, RKConfVideoSourceType rkConfVideoSourceType, String filePath, int width, int height, int errCode) {
            if (this.f38337a != null) {
                int iM106649t = C26103i.m106649t(userId);
                if (rkConfVideoSourceType == RKConfVideoSourceType.VIDEO_SOURCE_SCREEN_SHARE) {
                    iM106649t += C11350s1.f38502r;
                }
                this.f38337a.mo42316t(connection != null ? connection.getRoomId() : "", iM106649t, filePath, width, height, errCode);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onVideoSizeChanged(RtcConnection connection, String userId, RKConfVideoSourceType rkConfVideoSourceType, int width, int height, int rotation) {
            if (this.f38337a != null) {
                int iM106649t = C26103i.m106649t(userId);
                if (rkConfVideoSourceType == RKConfVideoSourceType.VIDEO_SOURCE_SCREEN_SHARE) {
                    iM106649t += C11350s1.f38502r;
                }
                this.f38337a.onVideoSizeChanged(null, iM106649t, width, height, rotation);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onVideoStateChanged(RtcConnection connection, String userId, VideoType type, RKConferenceEngineVideoState state, StateReason stateReason) {
            Context context;
            VideoType videoType;
            String localUid = connection != null ? connection.getLocalUid() : "";
            if (state != RKConferenceEngineVideoState.STARTED) {
                if (state == RKConferenceEngineVideoState.FAILED) {
                    if (type == VideoType.SHARE && stateReason == StateReason.STOP && (context = C11312j1.this.f38280a) != null) {
                        Toast.makeText(context.getApplicationContext(), C11312j1.this.f38280a.getString(C8207R.string.screen_share_app_closed), 0).show();
                        C11312j1 c11312j1 = C11312j1.this;
                        c11312j1.m43339J0(c11312j1.f38280a);
                        C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "onVideoStateChanged state FAILED SHARE StateReason.STOP");
                        return;
                    }
                    return;
                }
                if (state == RKConferenceEngineVideoState.CAPTURING && type == VideoType.SHARE) {
                    int i11 = h.f38325a[stateReason.ordinal()];
                    if (i11 == 1) {
                        C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "onVideoStateChanged state CAPTURING SHARE VISIBLE");
                        return;
                    } else {
                        if (i11 == 2 && C11312j1.this.f38280a != null) {
                            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "onVideoStateChanged state CAPTURING SHARE INVISIBLE");
                            Toast.makeText(C11312j1.this.f38280a.getApplicationContext(), C11312j1.this.f38280a.getString(C8207R.string.screen_share_app_hidden), 0).show();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (TextUtils.equals(localUid, userId)) {
                if (C11312j1.this.f38303x == null || type != (videoType = VideoType.VIDEO)) {
                    return;
                }
                VideoDisplayConfig videoDisplayConfig = new VideoDisplayConfig();
                videoDisplayConfig.f113638b = C11312j1.this.f38303x;
                videoDisplayConfig.f113637a = userId;
                videoDisplayConfig.f113639c = videoType;
                C11312j1.this.f38282c.setVideoDisplay(videoDisplayConfig);
                return;
            }
            String strM43383v = C11312j1.this.m43383v(userId, type);
            Boolean bool = (Boolean) C11312j1.this.f38279A.get(strM43383v);
            if (bool != null && bool.booleanValue()) {
                C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "skip setVideoDisplay for re-subscribed userId=" + userId + ", type=" + type);
                return;
            }
            ViewGroup viewGroup = type == VideoType.VIDEO ? (ViewGroup) C11312j1.this.f38304y.get(userId) : null;
            if (type == VideoType.SHARE) {
                viewGroup = (ViewGroup) C11312j1.this.f38305z.get(userId);
            }
            if (viewGroup != null) {
                VideoDisplayConfig videoDisplayConfig2 = new VideoDisplayConfig();
                videoDisplayConfig2.f113638b = viewGroup;
                videoDisplayConfig2.f113637a = userId;
                videoDisplayConfig2.f113639c = type;
                C11312j1.this.f38282c.setVideoDisplay(videoDisplayConfig2);
                C11312j1.this.f38279A.put(strM43383v, Boolean.TRUE);
                return;
            }
            C6335d.m22919d().m23008u().mo22911w(C11312j1.f38275B, "container is null, skip setVideoDisplay userId=" + userId + ", type=" + type);
        }

        /* renamed from: a */
        public void m43396a(String uid, String roomId, List<ConfUserEntity> list) {
            C6335d.m22919d().mo22909i(C11312j1.f38275B, String.format("onJoinedRoom uid=%s, roomId=%s", uid, roomId) + " mainChannel:" + this.f38338b);
            C11312j1.this.f38281b.post(new a(roomId, list));
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onAudioRouteChanged(RtcConnection connection, AudioSpeakModel audioSpeakModel) {
            C6335d.m22919d().m23008u().mo22909i(C11312j1.f38275B, "onAudioRouteChanged..." + audioSpeakModel.ordinal());
            C11277c c11277c = this.f38337a;
            if (c11277c != null) {
                c11277c.mo42304g(C11312j1.this.m43351Q(audioSpeakModel));
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onDataMessageReceived(RtcConnection connection, String msg) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onRtcStats(RtcConnection connection, RKCloudConferenceEngineRTCStats rkCloudConferenceEngineRTCStats) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onAudioStateChanged(RtcConnection connection, String userId, RKConferenceEngineAudioState state) {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfEventCallBack
        public void onDataChannelStateChanged(RtcConnection connection, DataChannelState state, String info) {
        }
    }

    /* renamed from: J0 */
    public void m43339J0(Context context) {
        m43379r0(false, null, false);
        C11350s1.m43545A().m43603p0(C11350s1.m43545A().f38514j);
        if (Build.VERSION.SDK_INT >= 26) {
            context.stopService(new Intent(context, (Class<?>) DesktopShareService.class));
        }
    }

    /* renamed from: W */
    public void m43358W(String channel, String rongke_token, String puid, String username, C11277c onlineCourseListener) {
        m43359X(channel, rongke_token, puid, username, true, false, onlineCourseListener);
    }

    /* renamed from: c0 */
    public void m43364c0() {
        m43365d0(true);
    }

    /* renamed from: g0 */
    public void m43368g0() {
        this.f38301v = false;
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38283d;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.leaveRoom();
        this.f38283d = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.j1$h */
    public static /* synthetic */ class h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38325a;

        static {
            int[] iArr = new int[StateReason.values().length];
            f38325a = iArr;
            try {
                iArr[StateReason.VISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38325a[StateReason.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: M */
    public static synchronized C11312j1 m43298M(Context context) {
        try {
            if (f38278E == null) {
                f38278E = new C11312j1(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38278E;
    }

    /* renamed from: A */
    public void m43320A() {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.closeRoom(new n());
    }

    /* renamed from: A0 */
    public final void m43321A0(int op2, String type) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("op", op2);
            jSONObject.put("type", type);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C41201c.f149592k, jSONObject);
            m43384v0(jSONObject2.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B */
    public RKCloudConferenceEngine m43322B(String channel, String rongke_token, String puid, String username, boolean mainChannel, boolean isGroupMode, C11277c onlineCourseListener) {
        RKCloudConferenceEngine rKCloudConferenceEngineM154517c = C37593d.m154517c(channel + "_" + System.currentTimeMillis(), new q(onlineCourseListener, mainChannel));
        this.f38290k = true;
        RKEngineConfig.Builder builder = new RKEngineConfig.Builder();
        builder.setContext(this.f38280a);
        builder.setUserId(puid);
        builder.setUserName(username);
        builder.setPassword(rongke_token);
        builder.setRoomId(channel);
        builder.setLogDebug(true);
        String str = f38277D;
        if (!mainChannel) {
            if (m43357V(channel) || m43356U(channel)) {
                C6335d.m22919d().m23008u().mo22909i(f38275B, "[课堂初始化] not main but is waitroom ignore");
            } else {
                builder.setExt(f38277D);
                C6335d.m22919d().m23008u().mo22909i(f38275B, "[课堂初始化] not main and not waitroom: " + channel + " set GROUP_MODE_EXT");
            }
        }
        builder.setHost(C41199a.f149532e);
        RKEngineConfig rKEngineConfigBuild = builder.build();
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str2 = f38275B;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[课堂初始化] createInstance config built: roomId=");
        sb2.append(channel);
        sb2.append(", userId=");
        sb2.append(puid);
        sb2.append(", userName=");
        sb2.append(username);
        sb2.append(", Password=");
        sb2.append(rongke_token);
        sb2.append(", mainChannel=");
        sb2.append(mainChannel);
        sb2.append(", groupExt=");
        if (mainChannel) {
            str = "none";
        }
        sb2.append(str);
        abstractC6346oM23008u.mo22909i(str2, sb2.toString());
        if (rKCloudConferenceEngineM154517c == null) {
            return rKCloudConferenceEngineM154517c;
        }
        C6335d.m22919d().m23008u().mo22909i(str2, "[课堂初始化] createInstance init call: engineNonNull=true, roomId=" + channel);
        rKCloudConferenceEngineM154517c.init(rKEngineConfigBuild, new a(channel, mainChannel, isGroupMode, rKCloudConferenceEngineM154517c, onlineCourseListener));
        return rKCloudConferenceEngineM154517c;
    }

    /* renamed from: B0 */
    public void m43323B0(int recordStatus, String recordUid, String recodingId, String sid, String resourceId) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", recordStatus);
            if (recodingId != null) {
                jSONObject2.put("recodingId", recodingId);
            }
            if (sid != null) {
                jSONObject2.put("sid", sid);
            }
            if (resourceId != null) {
                jSONObject2.put("resourceId", resourceId);
            }
            jSONObject2.put("recordUid", recordUid);
            jSONObject2.put("operateUid", AccountManager.m97946E().m97969F().getPuid());
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && userStatusDataM43568B.getLessonMember() != null && userStatusDataM43568B.getLessonMember().getUsername() != null) {
                jSONObject2.put("operateUserName", userStatusDataM43568B.getLessonMember().getUsername());
            }
            jSONObject.put(C41201c.f149572B, jSONObject2);
            m43384v0(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C */
    public void m43324C(boolean needReportVoice, int cycleTime) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine != null) {
            rKCloudConferenceEngine.enableAudioVolumeIndication(needReportVoice, cycleTime);
        }
    }

    /* renamed from: C0 */
    public void m43325C0(int recordStatus, int uid) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", recordStatus);
            jSONObject2.put("recordUid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put(C41201c.f149572B, jSONObject2);
            m43388x0(uid + "", jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: E0 */
    public void m43329E0(String activityId, RKConfRequestCallBack callBack) {
        if (this.f38286g != null) {
            try {
                C6335d.m22919d().mo22909i(f38275B, "---sendStopGroupActivityMsg...");
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", 0);
                jSONObject2.put("activityId", activityId);
                jSONObject.put(C41201c.f149607z, jSONObject2);
                this.f38286g.sendCustomMessage("", jSONObject.toString(), callBack);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: F */
    public void m43330F(String user, boolean isEnable, ViewGroup showVideoView) {
        if (TextUtils.equals(user, C11350s1.m43545A().f38514j + "") || TextUtils.equals(user, AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        this.f38305z.put(user, showVideoView);
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine != null) {
            RKConfErrorCode rKConfErrorCodeEnableSubscribeShareStream = rKCloudConferenceEngine.enableSubscribeShareStream(user, isEnable);
            C6335d.m22919d().m23008u().mo22909i(f38275B, user + " = enableSubscribeAudioStream = " + rKConfErrorCodeEnableSubscribeShareStream.toString());
        }
    }

    /* renamed from: F0 */
    public void m43331F0(String userId, String content, RKConfRequestCallBack requestCallBack) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38283d;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.sendCustomMessage(userId, content, requestCallBack);
    }

    /* renamed from: G */
    public void m43332G(UserStatusData userStatusData, boolean isEnable, ViewGroup showVideoView) {
        if (TextUtils.equals(userStatusData.mUid + "", AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        this.f38304y.put(userStatusData.mUid + "", showVideoView);
        RKConfErrorCode rKConfErrorCodeEnableSubscribeVideoStream = this.f38282c.enableSubscribeVideoStream(userStatusData.mUid + "", isEnable);
        if (rKConfErrorCodeEnableSubscribeVideoStream != null) {
            RoomInfoEntity roomInfo = this.f38282c.getRoomInfo();
            boolean zContains = false;
            if (roomInfo != null) {
                Set<String> videoConsumers = roomInfo.getVideoConsumers();
                if (videoConsumers != null) {
                    zContains = videoConsumers.contains(userStatusData.mUid + "");
                }
                userStatusData.setEnableSubscriberVideo(zContains);
            }
            C6335d.m22919d().m23008u().mo22909i(f38275B, userStatusData.mUid + " = enableSubscribeVideoStream =" + rKConfErrorCodeEnableSubscribeVideoStream + " isEnable:" + isEnable + " subscribed:" + zContains);
        }
    }

    /* renamed from: G0 */
    public void m43333G0(C11277c onlineCourseListener) {
        this.f38284e = onlineCourseListener;
    }

    /* renamed from: H */
    public AudioSpeakModel m43334H() {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        return rKCloudConferenceEngine == null ? AudioSpeakModel.SPEAKER : rKCloudConferenceEngine.getCurrSpeakerMode();
    }

    /* renamed from: H0 */
    public void m43335H0(Activity activity) {
        if (this.f38289j) {
            if (Build.VERSION.SDK_INT >= 26) {
                activity.startForegroundService(new Intent(activity, (Class<?>) DesktopShareService.class));
            }
            activity.startActivityForResult(((MediaProjectionManager) this.f38280a.getSystemService("media_projection")).createScreenCaptureIntent(), 10086);
        } else {
            Context context = this.f38280a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_enter_tip)).m23623s();
            m43380s0();
        }
    }

    /* renamed from: I */
    public String m43336I() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("role", 3);
            jSONObject.put(C41201c.f149576F, jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: I0 */
    public void m43337I0(Activity activity) {
        if (Build.VERSION.SDK_INT >= 26) {
            activity.startForegroundService(new Intent(activity, (Class<?>) DesktopShareService.class));
        }
        activity.startActivityForResult(((MediaProjectionManager) this.f38280a.getSystemService("media_projection")).createScreenCaptureIntent(), 10086);
    }

    /* renamed from: J */
    public RKCloudConferenceEngine m43338J() {
        return this.f38282c;
    }

    /* renamed from: K */
    public RKCloudConferenceEngine m43340K() {
        return this.f38286g;
    }

    /* renamed from: K0 */
    public void m43341K0(Activity activity) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                activity.stopService(new Intent(activity, (Class<?>) DesktopShareService.class));
            } catch (Exception e11) {
                C6335d.m22919d().mo22955z(f38275B, e11);
            }
        }
    }

    /* renamed from: L */
    public AudioSpeakModel m43342L() {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        return rKCloudConferenceEngine != null ? rKCloudConferenceEngine.getCurrSpeakerMode() : AudioSpeakModel.SPEAKER;
    }

    /* renamed from: N */
    public String m43345N(String puid) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("kickType", 0);
            jSONObject2.put("tip", "你已被教师移出课堂");
            jSONObject2.put("memberPuid", puid);
            jSONObject2.put("tipType", 1);
            jSONObject.put("kickMember", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: O */
    public void m43347O() {
        if (this.f38289j) {
            RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
            if (rKCloudConferenceEngine == null) {
                C6335d.m22919d().m23008u().mo22909i(f38275B, "fxa getMembers mConferenceEngine null");
                return;
            }
            RoomInfoEntity roomInfo = rKCloudConferenceEngine.getRoomInfo();
            if (roomInfo == null) {
                C6335d.m22919d().m23008u().mo22909i(f38275B, "fxa getMembers roomInfoEntity null");
            } else {
                m43378q0(roomInfo);
            }
        }
    }

    /* renamed from: O0 */
    public void m43348O0(int uid, RKConfVideoSourceType rkConfVideoSourceType, String filePath) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (this.f38289j && (rKCloudConferenceEngine = this.f38282c) != null) {
            rKCloudConferenceEngine.takeSnapshot(uid + "", rkConfVideoSourceType, filePath);
        }
    }

    /* renamed from: P */
    public List<ConfUserEntity> m43349P() {
        return this.f38282c.getRoomAttendees();
    }

    /* renamed from: Q */
    public LessonOnlineManager.AudioRoute m43351Q(AudioSpeakModel audioSpeakModel) {
        this.f38297r = audioSpeakModel;
        if (audioSpeakModel == AudioSpeakModel.SPEAKER) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        }
        if (audioSpeakModel == AudioSpeakModel.HEADSET) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_HEADSET;
        }
        if (audioSpeakModel == AudioSpeakModel.BLUETOOTH) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_BLUETOOTH;
        }
        if (audioSpeakModel == AudioSpeakModel.PHONE) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_EARPIECE;
        }
        C6335d.m22919d().m23008u().mo22907e(f38275B, "----getRouting---routing======" + audioSpeakModel);
        return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
    }

    /* renamed from: Q0 */
    public RKConfErrorCode m43352Q0(boolean publishAudio) {
        C0052a c0052a = this.f38302w;
        if (c0052a == null) {
            return null;
        }
        c0052a.f116a = publishAudio;
        return this.f38282c.enablePublishShareStream(c0052a.f117b, publishAudio);
    }

    /* renamed from: R */
    public void m43353R(int clazzMemberRole, int audioStatus, int videoStatus, int screenStatus, int bType, Handler handler) {
        this.f38287h = clazzMemberRole;
        this.f38293n = audioStatus;
        this.f38294o = videoStatus;
        this.f38295p = screenStatus;
        this.f38296q = bType;
        this.f38281b = handler;
    }

    /* renamed from: S */
    public boolean m43354S() {
        return this.f38282c != null && this.f38289j;
    }

    /* renamed from: T */
    public boolean m43355T() {
        return this.f38283d != null && this.f38301v;
    }

    /* renamed from: X */
    public void m43359X(String channel, String rongke_token, String puid, String username, boolean mainChannel, boolean isGroupMode, C11277c onlineCourseListener) {
        this.f38285f = channel;
        this.f38289j = false;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f38275B;
        abstractC6346oM23008u.mo22905d(str, "set MainChannel EnterSuccess false");
        if (this.f38282c != null && this.f38290k && TextUtils.equals(puid, this.f38291l)) {
            m43361Z(this.f38282c, channel, isGroupMode);
            return;
        }
        this.f38291l = puid;
        this.f38292m = username;
        this.f38282c = m43322B(channel, rongke_token, puid, username, mainChannel, isGroupMode, onlineCourseListener);
        C6335d.m22919d().mo22905d(str, "createInstance join mConferenceEngine->" + this.f38282c);
    }

    /* renamed from: Y */
    public void m43360Y(String channel, String rongke_token, String puid, boolean mainChannel, boolean isGroupMode, C11277c onlineCourseListener) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38286g;
        if (rKCloudConferenceEngine != null) {
            m43361Z(rKCloudConferenceEngine, channel, isGroupMode);
            return;
        }
        this.f38286g = m43322B(channel, rongke_token, puid, this.f38292m, mainChannel, isGroupMode, onlineCourseListener);
        C6335d.m22919d().mo22905d(f38275B, "createInstance joinChannelEx mConferenceEngineEx->" + this.f38286g);
    }

    /* renamed from: Z */
    public void m43361Z(RKCloudConferenceEngine mConferenceEngine, String channel, boolean isGroupMode) {
        if (mConferenceEngine == null) {
            C6335d.m22919d().m23008u().mo22909i(f38275B, "joinRoom null = " + channel);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f38275B, "joinRoom isGroupMode = " + isGroupMode);
        if (!m43357V(channel) && !m43356U(channel)) {
            if (isGroupMode) {
                C11350s1.m43545A().m43604q();
            } else {
                C11350s1.m43545A().m43606r();
            }
        }
        mConferenceEngine.joinRoom(channel, new i(channel));
    }

    /* renamed from: a0 */
    public void m43362a0(String roomId) {
        if (this.f38282c == null) {
            C6335d.m22919d().m23008u().mo22907e(f38275B, "joinSuccess null = " + roomId);
            LessonOnlineManager.m41729V3().m42015Y1();
            return;
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f38275B;
        abstractC6346oM23008u.mo22909i(str, "onJoinedRoom joinSuccess");
        this.f38297r = this.f38282c.getCurrSpeakerMode();
        if (LessonOnlineManager.m41729V3().m42159o4() != null && LessonOnlineManager.m41729V3().m42159o4().type == 8) {
            this.f38289j = true;
        }
        m43324C(true, 2);
        this.f38288i = true;
        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
        if (userStatusDataM43570I == null) {
            UserStatusData userStatusData = new UserStatusData(C11350s1.m43545A().f38513i, new RelativeLayout(this.f38280a));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            userStatusData.mView.setLayoutParams(layoutParams);
            C11350s1.m43545A().m43590g(userStatusData);
            userStatusDataM43570I = userStatusData;
        }
        if (userStatusDataM43570I.mView == null) {
            userStatusDataM43570I.mView = new RelativeLayout(this.f38280a);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            userStatusDataM43570I.mView.setLayoutParams(layoutParams2);
        }
        if (this.f38287h == 3) {
            C11350s1.m43545A().m43584c(C11350s1.m43545A().f38513i + "");
            userStatusDataM43570I.setRole(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()));
        }
        C11277c c11277c = this.f38284e;
        if (c11277c != null) {
            c11277c.mo42310m();
        } else {
            C6335d.m22919d().m23008u().mo22909i(str, "onlineCourseListener null");
            LessonOnlineManager.m41729V3().m42015Y1();
        }
        this.f38281b.postDelayed(new j(), C23470c.f86893b);
    }

    /* renamed from: b0 */
    public void m43363b0(String channel1, String rongke_token, C11277c onlineCourseListener) {
        if (this.f38301v && m43357V(channel1)) {
            return;
        }
        m43333G0(onlineCourseListener);
        this.f38300u = channel1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String name = AccountManager.m97946E().m97969F().getName();
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38283d;
        if (rKCloudConferenceEngine != null) {
            m43361Z(rKCloudConferenceEngine, this.f38300u, false);
            return;
        }
        C6335d.m22919d().mo22905d(f38275B, "createInstance join mConferenceWaitingEx->" + this.f38300u);
        this.f38283d = m43322B(this.f38300u, rongke_token, puid, name, false, false, onlineCourseListener);
    }

    /* renamed from: e0 */
    public void m43366e0() {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38286g;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.leaveRoom();
        this.f38286g = null;
        this.f38298s = false;
    }

    /* renamed from: f0 */
    public final void m43367f0() {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.leaveRoom();
    }

    /* renamed from: h0 */
    public void m43369h0(String userId, String content) {
        m43331F0(userId, content, new d());
    }

    /* renamed from: i0 */
    public void m43370i0(boolean muteVideo, boolean muteAudio) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine != null) {
            rKCloudConferenceEngine.enablePublish(muteAudio, muteVideo);
        }
    }

    /* renamed from: j0 */
    public int m43371j0(boolean muted) {
        RKConfErrorCode rKConfErrorCodeMuteAllRemoteAudioStreams;
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null || (rKConfErrorCodeMuteAllRemoteAudioStreams = rKCloudConferenceEngine.muteAllRemoteAudioStreams(muted)) == null) {
            return -1;
        }
        return rKConfErrorCodeMuteAllRemoteAudioStreams.getCode();
    }

    /* renamed from: k0 */
    public void m43372k0(String userId, boolean isMute, boolean isTeacherControl) {
        if (!isTeacherControl && !isMute && C11330m.m43457g() == 0 && C11330m.m43460j() == 1 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            Context context = this.f38280a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_teacher_limited_voice)).m23623s();
        } else {
            RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
            if (rKCloudConferenceEngine == null) {
                return;
            }
            rKCloudConferenceEngine.muteAudio(userId, isMute, new p(isMute, userId));
        }
    }

    /* renamed from: l0 */
    public int m43373l0(boolean z11) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (!this.f38289j || (rKCloudConferenceEngine = this.f38282c) == null) {
            Context context = this.f38280a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_enter_tip)).m23623s();
            m43380s0();
            return -1;
        }
        RKConfErrorCode rKConfErrorCodeEnablePublishAudioStream = rKCloudConferenceEngine.enablePublishAudioStream(!z11);
        if (rKConfErrorCodeEnablePublishAudioStream != null) {
            int code = rKConfErrorCodeEnablePublishAudioStream.getCode();
            C6335d.m22919d().m23008u().mo22909i(f38275B, z11 + " = muteLocalAudio...enable = " + code);
            if (code == RKConfErrorCode.SUCCESS.getCode()) {
                if (z11) {
                    C11350s1.m43545A().m43595k(C11350s1.m43545A().f38513i, 2);
                    this.f38281b.removeMessages(LessonOnlineManager.f37128L1);
                    C11350s1.f38504t = 0;
                } else {
                    C11350s1.m43545A().m43605q0(C11350s1.m43545A().f38513i, 2);
                    this.f38281b.sendEmptyMessage(LessonOnlineManager.f37128L1);
                }
                m43321A0(!z11 ? 1 : 0, "audio");
                return 0;
            }
            if (code == RKConfErrorCode.FAILURE_NO_REASON.getCode()) {
                Context context2 = this.f38280a;
                C6518a.m23606k(context2, context2.getString(C8207R.string.control_failed)).m23623s();
            }
        }
        return -1;
    }

    /* renamed from: o0 */
    public void m43376o0(boolean isMute) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.muteRoom(isMute, new o());
    }

    /* renamed from: p0 */
    public void m43377p0(String userId, boolean isClose) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null) {
            return;
        }
        rKCloudConferenceEngine.muteVideo(userId, isClose, new c(isClose, userId));
    }

    /* renamed from: q0 */
    public final void m43378q0(final RoomInfoEntity entity) {
        if (entity == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.conferencesw.i1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C11312j1.m43299a(this.f38271a, entity);
            }
        }).mo31205b(new k());
    }

    /* renamed from: r0 */
    public RKConfErrorCode m43379r0(boolean isShare, Intent intent, boolean publishAudio) {
        if (this.f38282c == null) {
            return null;
        }
        C0052a c0052a = new C0052a();
        c0052a.f119d = intent;
        c0052a.f118c = VideoResolution.R720P;
        if (isShare) {
            c0052a.f116a = true;
            c0052a.f117b = true;
            this.f38282c.startScreenCapture(c0052a);
        } else {
            c0052a.f116a = false;
            c0052a.f117b = false;
            this.f38282c.stopScreenCapture();
        }
        if (!isShare) {
            return this.f38282c.enablePublishShareStream(false, false);
        }
        if (this.f38302w == null) {
            this.f38302w = new C0052a();
        }
        C0052a c0052a2 = this.f38302w;
        c0052a2.f116a = publishAudio;
        c0052a2.f117b = true;
        return this.f38282c.enablePublishShareStream(true, publishAudio);
    }

    /* renamed from: u0 */
    public void m43382u0(int uid) {
        m43388x0(uid + "", m43336I());
    }

    /* renamed from: v */
    public final String m43383v(String userId, VideoType type) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(userId);
        sb2.append("#");
        sb2.append(type == null ? "" : type.name());
        return sb2.toString();
    }

    /* renamed from: v0 */
    public void m43384v0(String content) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (this.f38289j && (rKCloudConferenceEngine = this.f38282c) != null) {
            rKCloudConferenceEngine.sendCustomMessage("", content, new l(content));
        }
    }

    /* renamed from: w0 */
    public void m43386w0(String content, RKConfRequestCallBack callBack) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null) {
            callBack.onFailed(new RKConfErrorCode(4000, "mConferenceEngine null"));
            return;
        }
        if (this.f38289j) {
            rKCloudConferenceEngine.sendCustomMessage("", content, callBack);
            return;
        }
        callBack.onFailed(new RKConfErrorCode(4000, "isEnterSuccess false"));
        if (C41201c.f149583b.equals(content)) {
            this.f38282c.sendCustomMessage("", content, callBack);
            C6335d.m22919d().m23008u().mo22909i(f38275B, "sendCustomMessage END_MEETING force when isEnterSuccess false");
        }
    }

    /* renamed from: x0 */
    public void m43388x0(String userId, String content) {
        m43390y0(userId, content, new m());
    }

    /* renamed from: y */
    public boolean m43389y(AudioSpeakModel speakModel) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine == null || speakModel == null) {
            return false;
        }
        boolean speaker = rKCloudConferenceEngine.setSpeaker(speakModel);
        if (speaker) {
            this.f38297r = speakModel;
        }
        C6335d.m22919d().m23008u().mo22909i(f38275B, speaker + " = changeSpeakerMode..." + speakModel);
        return speaker;
    }

    /* renamed from: y0 */
    public void m43390y0(String userId, String content, RKConfRequestCallBack requestCallBack) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (this.f38289j && (rKCloudConferenceEngine = this.f38282c) != null) {
            rKCloudConferenceEngine.sendCustomMessage(userId, content, requestCallBack);
        }
    }

    /* renamed from: z */
    public void m43391z() {
        if (this.f38298s) {
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            String str = f38275B;
            abstractC6346oM22919d.mo22909i(str, "检查并订阅分组外频道的教师音频");
            RKCloudConferenceEngine rKCloudConferenceEngine = this.f38286g;
            if (rKCloudConferenceEngine == null) {
                C6335d.m22919d().mo22909i(str, "checkAndSubscribeTeacherAudioFromMainChannel mConferenceEngineEx null");
                return;
            }
            List<ConfUserEntity> roomAttendees = rKCloudConferenceEngine.getRoomAttendees();
            if (roomAttendees == null || roomAttendees.isEmpty()) {
                return;
            }
            for (ConfUserEntity confUserEntity : roomAttendees) {
                String userId = confUserEntity.getUserId();
                if (!TextUtils.isEmpty(userId) && C11350s1.m43557a0(C11350s1.m43547D(userId)) && confUserEntity.isEnablePublishAudio()) {
                    C6335d.m22919d().mo22909i(f38275B, "发现分组外频道发布音频的教师: " + userId + ", 订阅其音频到EX频道");
                    m43328E(userId, true);
                }
            }
        }
    }

    /* renamed from: z0 */
    public void m43392z0(String content, RKConfRequestCallBack callBack) {
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38286g;
        if (rKCloudConferenceEngine == null) {
            callBack.onFailed(new RKConfErrorCode(4000, "mConferenceEngineEx null"));
        } else {
            rKCloudConferenceEngine.sendCustomMessage("", content, callBack);
        }
    }

    public C11312j1(Context context) {
        this.f38280a = context;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m43299a(C11312j1 c11312j1, RoomInfoEntity roomInfoEntity) {
        c11312j1.getClass();
        C11350s1.m43545A().m43600o();
        Map<String, ConfUserEntity> memberMap = roomInfoEntity.getMemberMap();
        if (memberMap != null && !memberMap.isEmpty()) {
            Iterator<String> it = memberMap.keySet().iterator();
            while (it.hasNext()) {
                C11350s1.m43545A().m43583b(memberMap.get(it.next()), c11312j1.f38280a);
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f38275B, "-onSyncConfInfo =" + C11350s1.m43545A().m43573L().size());
        return Boolean.TRUE;
    }

    /* renamed from: D */
    public void m43326D(String user, boolean isEnable) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (!TextUtils.equals(user, AccountManager.m97946E().m97969F().getPuid()) && (rKCloudConferenceEngine = this.f38282c) != null) {
            RKConfErrorCode rKConfErrorCodeEnableSubscribeAudioStream = rKCloudConferenceEngine.enableSubscribeAudioStream(user, isEnable);
            C6335d.m22919d().m23008u().mo22909i(f38275B, user + " = enableSubscribeAudioStream = " + rKConfErrorCodeEnableSubscribeAudioStream);
        }
    }

    /* renamed from: D0 */
    public void m43327D0(int i11) {
        try {
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
            if (userStatusDataM43570I != null) {
                JSONObject jSONObject = new JSONObject();
                int i12 = !userStatusDataM43570I.containStatus(1) ? 1 : 0;
                int i13 = !userStatusDataM43570I.containStatus(2) ? 1 : 0;
                boolean zContainStatus = userStatusDataM43570I.containStatus(8);
                if (zContainStatus) {
                    jSONObject.put("videoStatus", i12);
                    jSONObject.put("audioStatus", i13);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("op", zContainStatus ? 1 : 0);
                    jSONObject2.put("memberPuid", AccountManager.m97946E().m97969F().getPuid());
                    jSONObject.put(C41201c.f149575E, jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("userDevStatus", jSONObject);
                    m43388x0(i11 + "", jSONObject3.toString());
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: E */
    public void m43328E(String user, boolean isEnable) {
        if (TextUtils.equals(user, AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38286g;
        if (rKCloudConferenceEngine != null) {
            RKConfErrorCode rKConfErrorCodeEnableSubscribeAudioStream = rKCloudConferenceEngine.enableSubscribeAudioStream(user, isEnable);
            C6335d.m22919d().m23008u().mo22909i(f38275B, user + " = enableSubscribeExAudioStream = " + rKConfErrorCodeEnableSubscribeAudioStream);
            return;
        }
        C6335d.m22919d().mo22907e(f38275B, "enableSubscribeExAudioStream: mConferenceEngineEx is null");
    }

    /* renamed from: L0 */
    public void m43343L0() {
        CameraCaptureConfig.CameraDirection cameraDirection;
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && !userStatusDataM43568B.containStatus(1) && this.f38282c != null) {
            CameraCaptureConfig cameraCaptureConfig = new CameraCaptureConfig();
            if (this.f38288i) {
                cameraDirection = CameraCaptureConfig.CameraDirection.BACK;
            } else {
                cameraDirection = CameraCaptureConfig.CameraDirection.FRONT;
            }
            cameraCaptureConfig.f113634b = cameraDirection;
            if (this.f38282c.setCameraDevice(cameraCaptureConfig) == RKConfErrorCode.SUCCESS) {
                this.f38288i = !this.f38288i;
                String string = this.f38280a.getString(C8207R.string.course_online_switch_front_camera);
                if (!this.f38288i) {
                    string = this.f38280a.getString(C8207R.string.course_online_switch_back_camera);
                }
                C6518a.m23606k(this.f38280a, string).m23623s();
                return;
            }
            Context context = this.f38280a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_switch_failed)).m23623s();
        }
    }

    /* renamed from: M0 */
    public void m43344M0(List<ConfUserEntity> datas, C11277c onlineCourseListener, InterfaceC24110v operable) {
        C6335d.m22919d().m23008u().mo22909i(f38275B, "syncRoomAttendees...");
        C40496a.m164886b().mo31222a(new g(datas)).mo31205b(new f(onlineCourseListener, operable));
    }

    /* renamed from: N0 */
    public void m43346N0(String roomId, List<ConfUserEntity> datas) {
        if (!TextUtils.isEmpty(roomId) && m43357V(roomId) && datas != null && !datas.isEmpty()) {
            this.f38301v = true;
            C11350s1.m43545A().m43608s();
            C6335d.m22919d().m23008u().mo22909i(f38275B, "syncWaitRoomUser..." + roomId);
            C40496a.m164886b().mo31222a(new e(datas)).execute();
        }
    }

    /* renamed from: P0 */
    public void m43350P0() {
        m43366e0();
        RKCloudConferenceEngine rKCloudConferenceEngine = this.f38282c;
        if (rKCloudConferenceEngine != null) {
            rKCloudConferenceEngine.unInit();
        }
        this.f38282c = null;
        this.f38289j = false;
        this.f38303x = null;
        this.f38304y.clear();
        this.f38305z.clear();
        this.f38279A.clear();
        if (!VoiceCallManager.m32820i0()) {
            C37593d.m154518d();
        }
    }

    /* renamed from: U */
    public final boolean m43356U(String channel) {
        if (TextUtils.isEmpty(channel) || !channel.endsWith("middlePage")) {
            return false;
        }
        return true;
    }

    /* renamed from: V */
    public final boolean m43357V(String channel) {
        if (TextUtils.isEmpty(channel) || !channel.endsWith("waitRoom")) {
            return false;
        }
        return true;
    }

    /* renamed from: d0 */
    public void m43365d0(boolean isMainChannelLeave) {
        m43367f0();
        if (isMainChannelLeave) {
            m43368g0();
            m43350P0();
        }
        this.f38282c = null;
        this.f38284e = null;
        this.f38289j = false;
    }

    /* renamed from: m0 */
    public int m43374m0(boolean z11, ViewGroup viewGroup) {
        CameraCaptureConfig.CameraDirection cameraDirection;
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f38275B;
        abstractC6346oM22919d.mo22909i(str, "muteLocalVideo..." + z11);
        if (!this.f38289j) {
            Context context = this.f38280a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_enter_tip)).m23623s();
            m43380s0();
            return -1;
        }
        this.f38282c.enableDualStreamMode(!z11);
        C6335d.m22919d().mo22909i(str, "muteLocalVideo enableDualStreamMode:" + (!z11));
        if (!z11) {
            this.f38303x = viewGroup;
            CameraCaptureConfig cameraCaptureConfig = new CameraCaptureConfig();
            cameraCaptureConfig.f113633a = VideoResolution.R720P;
            if (this.f38288i) {
                cameraDirection = CameraCaptureConfig.CameraDirection.FRONT;
            } else {
                cameraDirection = CameraCaptureConfig.CameraDirection.BACK;
            }
            cameraCaptureConfig.f113634b = cameraDirection;
            this.f38282c.setCameraDevice(cameraCaptureConfig);
        }
        RKConfErrorCode rKConfErrorCodeEnablePublishVideoStream = this.f38282c.enablePublishVideoStream(!z11);
        if (rKConfErrorCodeEnablePublishVideoStream != null) {
            if (rKConfErrorCodeEnablePublishVideoStream.getCode() == RKConfErrorCode.SUCCESS.getCode()) {
                if (z11) {
                    C11350s1.m43545A().m43595k(C11350s1.m43545A().f38513i, 1);
                } else {
                    C11350s1.m43545A().m43605q0(C11350s1.m43545A().f38513i, 1);
                }
                m43321A0(!z11 ? 1 : 0, "video");
                C6335d.m22919d().m23008u().mo22905d(str, "enablePublishVideoStream... success mute:" + z11);
                return 0;
            }
            if (rKConfErrorCodeEnablePublishVideoStream.getCode() == RKConfErrorCode.FAILURE_NO_REASON.getCode() || rKConfErrorCodeEnablePublishVideoStream.getCode() == RKConfErrorCode.CAMERA_OPEN_FAILED.getCode() || rKConfErrorCodeEnablePublishVideoStream.getCode() == RKConfErrorCode.CAMERA_CLOSE_FAILED.getCode()) {
                Context context2 = this.f38280a;
                C6518a.m23606k(context2, context2.getString(C8207R.string.control_failed)).m23623s();
                C6335d.m22919d().m23008u().mo22905d(str, "enablePublishVideoStream... err:" + rKConfErrorCodeEnablePublishVideoStream);
            }
        }
        return -1;
    }

    /* renamed from: n0 */
    public void m43375n0(int uid, boolean mute) {
        UserStatusData userStatusDataM43570I;
        C6335d.m22919d().mo22909i(f38275B, "------muteRemoteVideo--------uid===" + uid + "----mute===" + mute);
        if (this.f38282c != null && !C11350s1.m43560d0(uid) && C11350s1.m43545A().f38513i != uid && (userStatusDataM43570I = C11350s1.m43545A().m43570I(uid)) != null) {
            if (mute) {
                if (userStatusDataM43570I.isEnableSubscriberVideo()) {
                    m43332G(userStatusDataM43570I, false, userStatusDataM43570I.mView);
                    return;
                }
                return;
            }
            if (!TextUtils.equals(uid + "", AccountManager.m97946E().m97969F().getPuid()) && !userStatusDataM43570I.isEnableSubscriberVideo()) {
                if (userStatusDataM43570I.mView == null) {
                    userStatusDataM43570I.mView = new RelativeLayout(this.f38280a);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    userStatusDataM43570I.mView.setLayoutParams(layoutParams);
                }
                m43332G(userStatusDataM43570I, true, userStatusDataM43570I.mView);
            }
        }
    }

    /* renamed from: t0 */
    public void m43381t0(int status, String callID, RKConfRequestCallBack rkConfRequestCallBack) {
        try {
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null) {
                if (status == 0) {
                    userStatusDataM43568B.removeStatus(8);
                } else {
                    userStatusDataM43568B.appendStatus(8);
                }
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("op", status);
            jSONObject2.put("callID", callID);
            jSONObject2.put("memberPuid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put(C41201c.f149575E, jSONObject2);
            m43386w0(jSONObject.toString(), new b(rkConfRequestCallBack));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w */
    public void m43385w(int state) {
        C37593d.m154515a(state);
    }

    /* renamed from: x */
    public final boolean m43387x(String uniqueUser, String roomId) {
        RKCloudConferenceEngine rKCloudConferenceEngine;
        if (m43357V(roomId)) {
            rKCloudConferenceEngine = this.f38283d;
        } else {
            rKCloudConferenceEngine = this.f38282c;
            if (rKCloudConferenceEngine == null) {
                rKCloudConferenceEngine = this.f38286g;
            }
        }
        if (rKCloudConferenceEngine == null) {
            return false;
        }
        RoomInfoEntity roomInfo = rKCloudConferenceEngine.getRoomInfo();
        if (roomInfo == null) {
            C6335d.m22919d().m23008u().mo22909i(f38275B, "fxa canAddUser entity null");
            return false;
        }
        ConfUserEntity userById = roomInfo.getUserById(uniqueUser);
        if (userById == null) {
            C6335d.m22919d().m23008u().mo22909i(f38275B, "fxa canAddUser confUserEntity null");
            return false;
        }
        String ext = userById.getExt();
        C6335d.m22919d().m23008u().mo22909i(f38275B, "fxa canAddUser uniqueUser:" + uniqueUser + " ext:" + ext + " roomId:" + roomId);
        if (TextUtils.equals(f38277D, ext) || !TextUtils.equals(roomId, LessonOnlineManager.m41729V3().m42070e4())) {
            return false;
        }
        return true;
    }

    /* renamed from: s0 */
    public final void m43380s0() {
    }
}
