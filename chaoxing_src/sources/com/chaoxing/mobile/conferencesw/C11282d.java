package com.chaoxing.mobile.conferencesw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Observer;
import cg.InterfaceC3188a;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.common.service.CommonNotificationService;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.C11275a;
import com.chaoxing.mobile.conferencesw.bean.C11277c;
import com.chaoxing.mobile.conferencesw.bean.HelpMessage;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.conferencesw.bean.VECItem;
import com.chaoxing.mobile.conferencesw.system.DesktopShareService;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22803x0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26119y;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import eg.InterfaceC32814d;
import io.agora.rtc2.ChannelMediaOptions;
import io.agora.rtc2.ClientRoleOptions;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.RtcConnection;
import io.agora.rtc2.RtcEngine;
import io.agora.rtc2.RtcEngineConfig;
import io.agora.rtc2.RtcEngineEx;
import io.agora.rtc2.ScreenCaptureParameters;
import io.agora.rtc2.live.LiveTranscoding;
import io.agora.rtc2.video.SegmentationProperty;
import io.agora.rtc2.video.VideoCanvas;
import io.agora.rtc2.video.VideoEncoderConfiguration;
import io.agora.rtc2.video.VirtualBackgroundSource;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmChannel;
import io.agora.rtm.RtmChannelAttribute;
import io.agora.rtm.RtmChannelListener;
import io.agora.rtm.RtmChannelMember;
import io.agora.rtm.RtmChannelMemberCount;
import io.agora.rtm.RtmClient;
import io.agora.rtm.RtmClientListener;
import io.agora.rtm.RtmFileMessage;
import io.agora.rtm.RtmImageMessage;
import io.agora.rtm.RtmMediaOperationProgress;
import io.agora.rtm.RtmMessage;
import io.agora.rtm.SendMessageOptions;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p010a9.InterfaceC0113c;
import p1084xf.C41384c;
import p1136yw.C41784a;
import p510da.C32512d;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import wf.C41201c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11282d {

    /* renamed from: I */
    public static final String f38114I = "AgroManager";

    /* renamed from: K */
    public static final int f38116K = 24;

    /* renamed from: L */
    public static final String f38117L = "sideScreen";

    /* renamed from: M */
    public static final String f38118M = "mainScreen";

    /* renamed from: N */
    public static final int f38119N = 1;

    /* renamed from: P */
    public static final int f38121P = 4;

    /* renamed from: A */
    public C11275a f38122A;

    /* renamed from: B */
    public RtcConnection f38123B;

    /* renamed from: C */
    public RtcConnection f38124C;

    /* renamed from: F */
    public RtmChannel f38127F;

    /* renamed from: H */
    public AsyncTask f38129H;

    /* renamed from: a */
    public Context f38130a;

    /* renamed from: b */
    public VideoEncoderConfiguration f38131b;

    /* renamed from: c */
    public RtcEngineEx f38132c;

    /* renamed from: d */
    public RtmClient f38133d;

    /* renamed from: e */
    public RtmChannel f38134e;

    /* renamed from: f */
    public RtmChannel f38135f;

    /* renamed from: g */
    public RtmChannel f38136g;

    /* renamed from: h */
    public RtmChannel f38137h;

    /* renamed from: i */
    public int f38138i;

    /* renamed from: j */
    public int f38139j;

    /* renamed from: k */
    public String f38140k;

    /* renamed from: l */
    public String f38141l;

    /* renamed from: m */
    public String f38142m;

    /* renamed from: n */
    public String f38143n;

    /* renamed from: o */
    public String f38144o;

    /* renamed from: p */
    public int f38145p;

    /* renamed from: q */
    public int f38146q;

    /* renamed from: r */
    public int f38147r;

    /* renamed from: s */
    public String f38148s;

    /* renamed from: t */
    public int f38149t;

    /* renamed from: w */
    public C11277c f38152w;

    /* renamed from: x */
    public AudioManager f38153x;

    /* renamed from: y */
    public Handler f38154y;

    /* renamed from: z */
    public t f38155z;

    /* renamed from: J */
    public static final VideoEncoderConfiguration.VideoDimensions f38115J = new VideoEncoderConfiguration.VideoDimensions(1920, 1080);

    /* renamed from: O */
    public static final Integer f38120O = 3;

    /* renamed from: u */
    public int f38150u = 2;

    /* renamed from: v */
    public boolean f38151v = true;

    /* renamed from: D */
    public ChannelMediaOptions f38125D = new ChannelMediaOptions();

    /* renamed from: E */
    public RtmClientListener f38126E = new h();

    /* renamed from: G */
    public LiveTranscoding f38128G = new LiveTranscoding();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$a */
    public class a implements ResultCallback<List<RtmChannelMember>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f38156a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$a$a, reason: collision with other inner class name */
        public class RunnableC42075a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public RunnableC42075a(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                int errorCode;
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                if (errorInfo != null) {
                    errorCode = errorInfo.getErrorCode();
                } else {
                    errorCode = 0;
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42307j(errorCode);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            LessonOnlineManager.f37159q2 = false;
            C11282d.this.f38154y.post(new RunnableC42075a(errorInfo));
        }

        public a(final InterfaceC24110v val$operable) {
            this.f38156a = val$operable;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<RtmChannelMember> rtmChannelMembers) {
            C11350s1.m43545A().m43600o();
            if (rtmChannelMembers != null && !rtmChannelMembers.isEmpty()) {
                Iterator<RtmChannelMember> it = rtmChannelMembers.iterator();
                while (it.hasNext()) {
                    C11350s1.m43545A().m43591h(it.next());
                }
            }
            C6335d.m22919d().mo22909i("onlineCourse", "getMembers====" + C11350s1.m43545A().m43573L().size());
            C11350s1.m43545A().m43597l0();
            int size = C11350s1.m43545A().m43573L().size();
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onMemberCountUpdated(size);
            }
            InterfaceC24110v interfaceC24110v = this.f38156a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$b */
    public class b implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ TokenInfo f38158a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.d$b$a */
        public class a implements InterfaceC24110v {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.conferencesw.d$b$a$a, reason: collision with other inner class name */
            public class RunnableC42076a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42076a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    b bVar = b.this;
                    C11282d.this.m43121O(bVar.f38158a.getGrouptokens().getRtc_video_token(), b.this.f38158a.getChannelId(), C11350s1.m43545A().f38513i);
                    if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                        C11282d c11282d = C11282d.this;
                        c11282d.m43129S(c11282d.f38141l, C11282d.this.f38144o, C11350s1.m43545A().f38513i);
                    }
                    LessonOnlineManager.f37159q2 = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                C11282d.this.f38154y.post(new RunnableC42076a());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$b$b, reason: collision with other inner class name */
        public class RunnableC42077b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public RunnableC42077b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final TokenInfo val$tokenInfo) {
            this.f38158a = val$tokenInfo;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C11282d.this.m43113K(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().m23008u().mo22935D("----onFailure22222---tokenInfo.getChannelId()====" + this.f38158a.getChannelId() + "-----" + errorInfo.toString());
            LessonOnlineManager.f37159q2 = false;
            C11282d.this.f38154y.post(new RunnableC42077b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$c */
    public class c implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ int f38161a;

        /* renamed from: b */
        public final /* synthetic */ String f38162b;

        public c(final int val$uid, final String val$msg) {
            this.f38161a = val$uid;
            this.f38162b = val$msg;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, this.f38161a + " = sendMessageToPeer:onSuccess" + this.f38162b);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, this.f38161a + "= " + this.f38162b + "sendMessageToPeer:onFailure" + errorInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$d */
    public class d implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ ResultCallback f38164a;

        public d(final ResultCallback val$resultCallback) {
            this.f38164a = val$resultCallback;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            this.f38164a.onFailure(errorInfo);
            C6335d.m22919d().m23008u().mo22907e(C11282d.f38114I, "sendCallStatus onFailure = " + errorInfo.toString());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, "sendCallStatus onSuccess");
            this.f38164a.onSuccess(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$e */
    public class e implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ Context f38166a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3188a f38167b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws RuntimeException {
                NBSRunnableInstrumentation.preRunMethod(this);
                e eVar = e.this;
                C11282d c11282d = C11282d.this;
                c11282d.m43125Q(eVar.f38166a, c11282d.f38144o, e.this.f38167b);
                if (C11330m.f38446r == 1 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                    C11282d c11282d2 = C11282d.this;
                    c11282d2.m43133U(c11282d2.f38144o);
                }
                if (C11330m.f38452x == 0 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                    C11282d c11282d3 = C11282d.this;
                    c11282d3.m43135V(c11282d3.f38144o);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 9) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_login_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final Context val$context, final InterfaceC3188a val$callback) {
            this.f38166a = val$context;
            this.f38167b = val$callback;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            if (C26119y.m106919e0(this.f38166a)) {
                return;
            }
            C11282d.this.f38154y.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$f */
    public class f implements ResultCallback<Void> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11282d c11282d = C11282d.this;
                c11282d.m43133U(c11282d.f38144o);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 9) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_login_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public f() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C11282d.this.f38154y.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$g */
    public class g implements ResultCallback<Void> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11282d c11282d = C11282d.this;
                c11282d.m43135V(c11282d.f38144o);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 9) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_login_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C11282d.this.f38154y.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$h */
    public class h implements RtmClientListener {
        public h() {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onConnectionStateChanged(int state, int reason) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onConnectionStateChanged(state, reason);
            }
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onMessageReceived(RtmMessage rtmMessage, String s11) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onMessageReceived(rtmMessage, s11);
            }
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onPeersOnlineStatusChanged(Map<String, Integer> map) {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onTokenExpired() {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onFileMessageReceivedFromPeer(RtmFileMessage rtmFileMessage, String s11) {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onImageMessageReceivedFromPeer(RtmImageMessage rtmImageMessage, String s11) {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onMediaDownloadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long l11) {
        }

        @Override // io.agora.rtm.RtmClientListener
        public void onMediaUploadingProgress(RtmMediaOperationProgress rtmMediaOperationProgress, long l11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$i */
    public class i implements ResultCallback<Void> {
        public i() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void unused) {
            C6335d.m22919d().mo22935D("leaveLiveChannel onSuccess");
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().mo22954v("leaveLiveChannel errorInfo = " + errorInfo.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.d$j */
    public class j extends AsyncTask {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterfaceC0113c val$callback;
        final /* synthetic */ String val$pushUrl;

        public j(final String val$pushUrl, final InterfaceC0113c val$callback) {
            this.val$pushUrl = val$pushUrl;
            this.val$callback = val$callback;
        }

        @Override // android.os.AsyncTask
        public Object doInBackground(Object[] objects) throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = null;
            for (int i11 = 0; i11 < C11282d.f38120O.intValue(); i11++) {
                try {
                    int iM43154e1 = C11282d.this.m43154e1(this.val$pushUrl);
                    numValueOf = Integer.valueOf(iM43154e1);
                    if (iM43154e1 == 0) {
                        break;
                    }
                    Thread.sleep(10000L);
                } catch (InterruptedException e11) {
                    C6335d.m22919d().mo22954v("startRtmpStreamWithTranscoding e = " + e11.getMessage());
                }
            }
            if (numValueOf.intValue() == 0) {
                this.val$callback.onSuccess(0);
            } else {
                this.val$callback.mo575a(numValueOf.intValue(), "");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$k */
    public class k implements Observer<List<UserStatusData>> {
        public k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserStatusData> userStatusDatas) {
            UserStatusData userStatusData;
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && !userStatusDataM43568B.containStatus(1)) {
                int i11 = 0;
                if (userStatusDatas != null && !userStatusDatas.isEmpty()) {
                    Iterator it = new ArrayList(userStatusDatas).iterator();
                    while (it.hasNext() && ((userStatusData = (UserStatusData) it.next()) == null || userStatusData.containStatus(1) || (i11 = i11 + 1) < 3)) {
                    }
                }
                C11282d.this.m43138W0(i11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$l */
    public class l implements InterfaceC40499d<String> {
        public l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            if (!TextUtils.isEmpty(s11)) {
                C11282d.this.m43183r1(s11);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$m */
    public class m implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ File f38175a;

        public m(final File val$file) {
            this.f38175a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42302e(upload, total);
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42301d(cloudDiskFile1);
                }
            }
            C26099e.m106604b(this.f38175a);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$n */
    public class n implements ResultCallback<Void> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.d$n$a */
        public class a implements InterfaceC24110v {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.conferencesw.d$n$a$a, reason: collision with other inner class name */
            public class RunnableC42078a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42078a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C11282d c11282d = C11282d.this;
                    c11282d.m43121O(c11282d.f38141l, C11282d.this.f38144o, C11350s1.m43545A().f38513i);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                C11282d.this.f38154y.post(new RunnableC42078a());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$n$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public n() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C11282d.this.m43113K(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().mo22935D("----onFailure22222---channel===" + C11282d.this.f38144o + "-----" + errorInfo.toString());
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$o */
    public class o implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f38179a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC3188a f38180b;

        /* renamed from: c */
        public final /* synthetic */ Context f38181c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.d$o$a */
        public class a implements InterfaceC24110v {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.conferencesw.d$o$a$a, reason: collision with other inner class name */
            public class RunnableC42079a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42079a() {
                }

                @Override // java.lang.Runnable
                public void run() throws RuntimeException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    o oVar = o.this;
                    InterfaceC3188a interfaceC3188a = oVar.f38180b;
                    if (interfaceC3188a != null) {
                        interfaceC3188a.onResult(Boolean.TRUE);
                    } else {
                        C11282d.this.m43187t(oVar.f38181c);
                    }
                    C11282d.this.m43131T();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                C11282d.this.f38154y.post(new RunnableC42079a());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$o$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public o(final String val$channel, final InterfaceC3188a val$callback, final Context val$context) {
            this.f38179a = val$channel;
            this.f38180b = val$callback;
            this.f38181c = val$context;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, "joinRtmChannel onSuccess----channel====" + this.f38179a);
            C11282d.this.m43113K(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            String string;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("joinRtmChannel onFailure----channel====");
            sb2.append(this.f38179a);
            sb2.append("---");
            if (errorInfo == null) {
                string = "";
            } else {
                string = errorInfo.toString();
            }
            sb2.append(string);
            abstractC6346oM23008u.mo22909i(C11282d.f38114I, sb2.toString());
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$p */
    public class p implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f38184a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public a(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public p(final String val$channel) {
            this.f38184a = val$channel;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, "joinWaitingChannel onSuccess----channel====" + this.f38184a);
            C11282d.this.m43149c0();
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            String string;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            if (("joinWaitingChannel onFailure----channel====" + this.f38184a + "---" + errorInfo) == null) {
                string = "";
            } else {
                string = errorInfo.toString();
            }
            abstractC6346oM23008u.mo22909i(C11282d.f38114I, string);
            C11282d.this.f38154y.post(new a(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$q */
    public class q implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f38186a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$q$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                    LessonOnlineManager.m41732W3(C11282d.this.f38130a).m42198s8();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$q$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public q(final String val$channel) {
            this.f38186a = val$channel;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, "joinWaitingTeacherInChannel onSuccess----channel====" + this.f38186a);
            C11282d.this.f38154y.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            String string;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            if (("joinWaitingTeacherInChannel onFailure----channel====" + this.f38186a + "---" + errorInfo) == null) {
                string = "";
            } else {
                string = errorInfo.toString();
            }
            abstractC6346oM23008u.mo22909i(C11282d.f38114I, string);
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$r */
    public class r implements ResultCallback<List<RtmChannelMember>> {
        public r() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<RtmChannelMember> rtmChannelMembers) {
            C11350s1.m43545A().m43608s();
            if (rtmChannelMembers != null && !rtmChannelMembers.isEmpty()) {
                Iterator<RtmChannelMember> it = rtmChannelMembers.iterator();
                while (it.hasNext()) {
                    C11350s1.m43545A().m43593j(it.next());
                }
            }
            C11350s1.m43545A().m43622z0();
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$s */
    public class s implements ResultCallback<Void> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11282d c11282d = C11282d.this;
                c11282d.m43106G0(c11282d.m43107H());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.d$s$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ErrorInfo errorInfo = this.val$errorInfo;
                String string = "";
                int errorCode = 2000;
                if (errorInfo != null) {
                    errorCode = 2000 + errorInfo.getErrorCode();
                    if (this.val$errorInfo.getErrorCode() == 4) {
                        string = C11282d.this.f38130a.getString(C8207R.string.course_online_rtm_join_channel_timeout);
                    }
                }
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.mo42308k(errorCode, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public s() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            C11282d c11282d = C11282d.this;
            if (c11282d.f38139j == 3) {
                c11282d.f38154y.post(new a());
            }
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C11282d.this.f38154y.post(new b(errorInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$t */
    public class t extends IRtcEngineEventHandler {

        /* renamed from: a */
        public String f38190a;

        public t(String channel) {
            this.f38190a = channel;
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onActiveSpeaker(int uid) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onActiveSpeaker(uid);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int totalVolume) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42305h(audioVolumeInfos, totalVolume, this.f38190a);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onConnectionStateChanged(int state, int reason) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onConnectionStateChanged(state, reason);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onError(int i11) {
            C11282d.this.m43190u0("------onError--------i===" + i11);
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onLocalVideoStateChanged(Constants.VideoSourceType source, int state, int error) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onLocalVideoStateChanged(source, state, error);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onNetworkQuality(int uid, int txQuality, int rxQuality) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onNetworkQuality(uid, txQuality, rxQuality);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onRemoteAudioStateChanged(int uid, int state, int reason, int elapsed) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onRemoteAudioStateChanged(uid, state, reason, elapsed);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onRemoteAudioStats(remoteAudioStats);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onRemoteVideoStateChanged(int uid, int state, int reason, int elapsed) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42315s(uid, state, reason, elapsed, LessonOnlineManager.f37145c2);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onRemoteVideoStats(remoteVideoStats);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onSnapshotTaken(int uid, String filePath, int width, int height, int errCode) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42316t(this.f38190a, uid, filePath, width, height, errCode);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserJoined(final int uid, int elapsed) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42318w(uid, elapsed, this.f38190a);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserOffline(int uid, int reason) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onUserOffline(uid, reason);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onVideoSizeChanged(Constants.VideoSourceType source, int uid, int width, int height, int rotation) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onVideoSizeChanged(source, uid, width, height, rotation);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onVideoSubscribeStateChanged(String channel, int uid, int oldState, int newState, int elapseSinceLastState) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onVideoSubscribeStateChanged(channel, uid, oldState, newState, elapseSinceLastState);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onAudioRouteChanged(int routing) {
            C6335d.m22919d().m23008u().mo22909i(C11282d.f38114I, "onAudioRouteChanged..." + routing);
            LessonOnlineManager.AudioRoute audioRouteM43101E = C11282d.this.m43101E(routing);
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42304g(audioRouteM43101E);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onClientRoleChanged(int oldRole, int newRole, ClientRoleOptions newRoleOptions) {
            C6335d.m22919d().mo22909i(C11282d.f38114I, "------onClientRoleChanged--------oldRole===" + oldRole + "----newRole===" + newRole);
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onClientRoleChanged(oldRole, newRole, newRoleOptions);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String channel, int uid, int elapsed) {
            C6335d.m22919d().mo22909i(C11282d.f38114I, "------onJoinChannelSuccess--------uid===" + uid + "----channel===" + channel);
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onJoinChannelSuccess(channel, uid, elapsed);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserEnableLocalVideo(int uid, boolean enabled) {
            if (!C11350s1.m43559c0(uid) && C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42317v(this.f38190a, uid, enabled);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onNetworkTypeChanged(int i11) {
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.d$u */
    public class u implements RtmChannelListener {

        /* renamed from: a */
        public String f38192a;

        public u(String channel) {
            this.f38192a = channel;
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onAttributesUpdated(List<RtmChannelAttribute> list) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onAttributesUpdated(list);
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onFileMessageReceived(RtmFileMessage rtmFileMessage, RtmChannelMember rtmChannelMember) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onFileMessageReceived(rtmFileMessage, rtmChannelMember);
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onImageMessageReceived(RtmImageMessage rtmImageMessage, RtmChannelMember rtmChannelMember) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onImageMessageReceived(rtmImageMessage, rtmChannelMember);
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberCountUpdated(int i11) {
            if (TextUtils.isEmpty(this.f38192a) || !(this.f38192a.endsWith("group") || this.f38192a.endsWith("waitRoom"))) {
                C11282d.this.m43190u0("----onMemberCountUpdated====" + i11);
                C6335d.m22919d().mo22909i("onlineCourse", "onMemberCountUpdated====" + i11);
                if (C11282d.this.f38152w != null) {
                    C11282d.this.f38152w.onMemberCountUpdated(i11);
                }
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberJoined(RtmChannelMember rtmChannelMember) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42313p(rtmChannelMember, this.f38192a);
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberLeft(RtmChannelMember rtmChannelMember) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.mo42314q(rtmChannelMember, this.f38192a);
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMessageReceived(RtmMessage rtmMessage, RtmChannelMember rtmChannelMember) {
            if (C11282d.this.f38152w != null) {
                C11282d.this.f38152w.onMessageReceived(rtmMessage, rtmChannelMember);
            }
        }
    }

    /* renamed from: E */
    public LessonOnlineManager.AudioRoute m43101E(int routing) {
        if (routing == 3 || routing == 4) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        }
        if (routing == 0 || routing == 2 || routing == 5) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_HEADSET;
        }
        if (routing == 1) {
            return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_EARPIECE;
        }
        C6335d.m22919d().m23008u().mo22907e(f38114I, "----getAudioRouteFormAgro error ==" + routing);
        return LessonOnlineManager.AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
    }

    /* renamed from: E0 */
    public void m43102E0(String msg, RtmChannel channel) {
        m43104F0(msg, channel, null);
    }

    /* renamed from: J */
    public void m43111J() {
        m43113K(null);
    }

    /* renamed from: g1 */
    public void m43158g1(String rtc_appid, String rtc_screen_token, String channel, int shareUid, Activity activity) {
        boolean z11 = TextUtils.equals("sideScreen", this.f38148s) || TextUtils.equals("mainScreen", this.f38148s);
        if (z11) {
            CommonNotificationService.m41507b(this.f38130a, activity.getString(C8207R.string.app_name_study), "正在投屏", null, null);
        } else {
            m43150c1();
        }
        C6335d.m22919d().mo22935D("startScreenCapture");
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        ScreenCaptureParameters screenCaptureParameters = new ScreenCaptureParameters();
        ScreenCaptureParameters.VideoCaptureParameters videoCaptureParameters = screenCaptureParameters.videoCaptureParameters;
        videoCaptureParameters.width = 720;
        videoCaptureParameters.height = (int) ((720.0f / r2.widthPixels) * r2.heightPixels);
        videoCaptureParameters.framerate = 24;
        screenCaptureParameters.captureAudio = true;
        screenCaptureParameters.captureVideo = true;
        int iStartScreenCapture = this.f38132c.startScreenCapture(screenCaptureParameters);
        C6335d.m22919d().m23008u().mo22909i(f38114I, "startScreenCapture---result=" + iStartScreenCapture);
        if (iStartScreenCapture != 0 && iStartScreenCapture != -3) {
            if (z11) {
                CommonNotificationService.m41508c(activity);
            } else {
                m43160h1();
            }
            Context context = this.f38130a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_screen_capture_failed)).m23623s();
            return;
        }
        ChannelMediaOptions channelMediaOptions = this.f38125D;
        Boolean bool = Boolean.FALSE;
        channelMediaOptions.autoSubscribeAudio = bool;
        channelMediaOptions.autoSubscribeVideo = bool;
        Boolean bool2 = Boolean.TRUE;
        channelMediaOptions.publishScreenCaptureVideo = bool2;
        channelMediaOptions.publishScreenCaptureAudio = bool2;
        channelMediaOptions.publishCameraTrack = bool;
        channelMediaOptions.publishMicrophoneTrack = bool;
        channelMediaOptions.enableAudioRecordingOrPlayout = bool;
        channelMediaOptions.clientRoleType = 1;
        this.f38125D.channelProfile = 1;
        RtcConnection rtcConnection = new RtcConnection();
        this.f38123B = rtcConnection;
        rtcConnection.channelId = channel;
        rtcConnection.localUid = shareUid;
        if (z11) {
            this.f38132c.updateChannelMediaOptions(this.f38125D);
        } else {
            this.f38132c.joinChannelEx(rtc_screen_token, rtcConnection, this.f38125D, new t(channel));
        }
        if (iStartScreenCapture == -3) {
            Context context2 = this.f38130a;
            C6518a.m23606k(context2, context2.getString(C8207R.string.course_online_screen_capture_not_surpport_voice)).m23623s();
        }
    }

    /* renamed from: x */
    public final void m43195x(int videoCount) {
        VideoEncoderConfiguration videoEncoderConfiguration;
        VideoEncoderConfiguration videoEncoderConfiguration2;
        VideoEncoderConfiguration videoEncoderConfiguration3;
        if (videoCount >= 3) {
            if (this.f38132c == null || (videoEncoderConfiguration3 = this.f38131b) == null) {
                return;
            }
            VideoEncoderConfiguration.VideoDimensions videoDimensions = videoEncoderConfiguration3.dimensions;
            VideoEncoderConfiguration.VideoDimensions videoDimensions2 = VideoEncoderConfiguration.VD_640x360;
            if (videoDimensions.equals(videoDimensions2)) {
                return;
            }
            VideoEncoderConfiguration videoEncoderConfiguration4 = this.f38131b;
            videoEncoderConfiguration4.dimensions = videoDimensions2;
            this.f38132c.setVideoEncoderConfiguration(videoEncoderConfiguration4);
            return;
        }
        if (videoCount == 2) {
            if (this.f38132c == null || (videoEncoderConfiguration2 = this.f38131b) == null) {
                return;
            }
            VideoEncoderConfiguration.VideoDimensions videoDimensions3 = videoEncoderConfiguration2.dimensions;
            VideoEncoderConfiguration.VideoDimensions videoDimensions4 = VideoEncoderConfiguration.VD_1280x720;
            if (videoDimensions3.equals(videoDimensions4)) {
                return;
            }
            VideoEncoderConfiguration videoEncoderConfiguration5 = this.f38131b;
            videoEncoderConfiguration5.dimensions = videoDimensions4;
            this.f38132c.setVideoEncoderConfiguration(videoEncoderConfiguration5);
            return;
        }
        if (videoCount != 1 || this.f38132c == null || (videoEncoderConfiguration = this.f38131b) == null) {
            return;
        }
        VideoEncoderConfiguration.VideoDimensions videoDimensions5 = videoEncoderConfiguration.dimensions;
        VideoEncoderConfiguration.VideoDimensions videoDimensions6 = f38115J;
        if (videoDimensions5.equals(videoDimensions6)) {
            return;
        }
        VideoEncoderConfiguration videoEncoderConfiguration6 = this.f38131b;
        videoEncoderConfiguration6.dimensions = videoDimensions6;
        this.f38132c.setVideoEncoderConfiguration(videoEncoderConfiguration6);
    }

    /* renamed from: a */
    public static /* synthetic */ String m43078a() throws InterruptedException {
        String str;
        Exception e11;
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        File[] fileArrListFiles3;
        File[] fileArrListFiles4;
        try {
            Thread.sleep(1000L);
            String nowDataFormat = DateUtils.getNowDataFormat("yyyyMMddHHmmssSSS");
            File directory = C39258a.m159707i(C6759c.m24570a(), "classroom/agora/log", new String[0]).getDirectory();
            File directory2 = C39258a.m159706h(C6759c.m24570a()).getDirectory();
            str = directory2.getPath() + File.separator + "ketang_android_" + AccountManager.m97946E().m97969F().getPuid() + "_5_logs_" + nowDataFormat + ".zip";
            if (directory != null) {
                try {
                    if (directory.exists() && (fileArrListFiles = directory.listFiles()) != null && fileArrListFiles.length > 0) {
                        for (File file : fileArrListFiles) {
                            if (file.getName().contains(AccountManager.m97946E().m97969F().getPuid()) && file.getName().endsWith(".log")) {
                                String strM91566l = C22803x0.m91566l(file.getPath(), str, "");
                                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(!TextUtils.isEmpty(strM91566l));
                                sb2.append("; zip agora log = ");
                                sb2.append(file.getName());
                                abstractC6346oM23008u.mo22909i(f38114I, sb2.toString());
                            }
                        }
                    }
                } catch (Exception e12) {
                    e11 = e12;
                    C6335d.m22919d().m23008u().mo22908e(f38114I, "zipDump..e = ", e11);
                    return str;
                }
            }
            if (directory2.exists() && (fileArrListFiles4 = directory2.listFiles()) != null && fileArrListFiles4.length > 0) {
                for (File file2 : fileArrListFiles4) {
                    if (file2.getName().endsWith(".wav") || file2.getName().endsWith(".pcm") || (file2.getName().startsWith("agorasdk") && file2.getName().endsWith(".log"))) {
                        String strM91566l2 = C22803x0.m91566l(file2.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(!TextUtils.isEmpty(strM91566l2));
                        sb3.append("; zip  agora audio = ");
                        sb3.append(file2.getName());
                        abstractC6346oM23008u2.mo22909i(f38114I, sb3.toString());
                        file2.delete();
                    }
                }
            }
            File directory3 = C39258a.m159707i(C6759c.m24570a(), CrashHianalyticsData.EVENT_ID_CRASH, new String[0]).getDirectory();
            if (directory3 != null && directory3.exists() && (fileArrListFiles3 = directory3.listFiles()) != null && fileArrListFiles3.length > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - 432000000;
                for (File file3 : fileArrListFiles3) {
                    if (jCurrentTimeMillis < file3.lastModified()) {
                        String strM91566l3 = C22803x0.m91566l(file3.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u3 = C6335d.m22919d().m23008u();
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(!TextUtils.isEmpty(strM91566l3));
                        sb4.append("; zip crash log = ");
                        sb4.append(file3.getName());
                        abstractC6346oM23008u3.mo22909i(f38114I, sb4.toString());
                    }
                }
            }
            File file4 = new File(C39258a.m159704f(C6759c.m24570a()).getDirectory(), "log");
            if (file4.exists() && (fileArrListFiles2 = file4.listFiles()) != null && fileArrListFiles2.length > 0) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
                for (File file5 : fileArrListFiles2) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j11 = jCurrentTimeMillis2 - 86400000;
                    String str2 = simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis2));
                    String str3 = simpleDateFormat.format(Long.valueOf(j11));
                    if (!TextUtils.isEmpty(str2) && file5.getName().startsWith(str2)) {
                        String strM91566l4 = C22803x0.m91566l(file5.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u4 = C6335d.m22919d().m23008u();
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(!TextUtils.isEmpty(strM91566l4));
                        sb5.append("; zip  fileLogcat = ");
                        sb5.append(file4.getName());
                        abstractC6346oM23008u4.mo22909i(f38114I, sb5.toString());
                    } else if (!TextUtils.isEmpty(str2) && file5.getName().startsWith(str3)) {
                        String strM91566l5 = C22803x0.m91566l(file5.getPath(), str, "");
                        AbstractC6346o abstractC6346oM23008u5 = C6335d.m22919d().m23008u();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(!TextUtils.isEmpty(strM91566l5));
                        sb6.append("; zip  fileLogcat = ");
                        sb6.append(file4.getName());
                        abstractC6346oM23008u5.mo22909i(f38114I, sb6.toString());
                    }
                }
            }
            return str;
        } catch (Exception e13) {
            str = "";
            e11 = e13;
        }
    }

    /* renamed from: A */
    public int m43093A(boolean mute) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return -1;
        }
        return rtcEngineEx.enableLocalVideo(mute);
    }

    /* renamed from: A0 */
    public void m43094A0(String msg, ResultCallback callback) {
        m43104F0(msg, this.f38127F, callback);
    }

    /* renamed from: B */
    public void m43095B() {
        RtcEngineEx rtcEngineEx;
        if (!C11313k.f38357n || (rtcEngineEx = this.f38132c) == null) {
            return;
        }
        rtcEngineEx.setBeautyEffectOptions(true, C11313k.f38363t);
    }

    /* renamed from: B0 */
    public final void m43096B0(int op2, String type) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("op", op2);
            jSONObject.put("type", type);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C41201c.f149592k, jSONObject);
            m43098C0(jSONObject2.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C */
    public void m43097C(boolean enabled, VirtualBackgroundSource backgroundSource, SegmentationProperty segproperty) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.enableVirtualBackground(enabled, backgroundSource, segproperty);
        }
    }

    /* renamed from: C0 */
    public void m43098C0(String msg) {
        m43102E0(msg, this.f38134e);
    }

    /* renamed from: D */
    public void m43099D(TokenInfo tokenInfo) {
        if (this.f38132c == null) {
            return;
        }
        LessonOnlineManager.f37159q2 = true;
        m43141Y();
        m43143Z();
        C11277c c11277c = this.f38152w;
        if (c11277c != null) {
            c11277c.mo42319x(tokenInfo);
        }
        m43127R(tokenInfo.getChannelId(), new b(tokenInfo));
    }

    /* renamed from: D0 */
    public void m43100D0(String msg, ResultCallback callback) {
        m43104F0(msg, this.f38134e, callback);
    }

    /* renamed from: F */
    public String m43103F() {
        t tVar = this.f38155z;
        return tVar != null ? tVar.f38190a : this.f38144o;
    }

    /* renamed from: F0 */
    public void m43104F0(String msg, RtmChannel channel, ResultCallback callback) {
        if (channel != null) {
            SendMessageOptions sendMessageOptions = new SendMessageOptions();
            sendMessageOptions.enableOfflineMessaging = true;
            sendMessageOptions.enableHistoricalMessaging = false;
            C11338o1 c11338o1 = new C11338o1();
            c11338o1.setText(msg);
            C6335d.m22919d().m23008u().mo22909i(f38114I, "-----sendMessage------msg====" + msg);
            channel.sendMessage(c11338o1, sendMessageOptions, callback);
        }
    }

    /* renamed from: G */
    public void m43105G(List<String> list, ResultCallback<List<RtmChannelMemberCount>> resultCallback) {
        RtmClient rtmClient = this.f38133d;
        if (rtmClient != null) {
            rtmClient.getChannelMemberCount(list, resultCallback);
        } else if (resultCallback != null) {
            resultCallback.onFailure(null);
        }
    }

    /* renamed from: G0 */
    public void m43106G0(String msg) {
        m43102E0(msg, this.f38135f);
    }

    /* renamed from: H */
    public String m43107H() {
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

    /* renamed from: H0 */
    public void m43108H0(String msg, ResultCallback callback) {
        if (this.f38135f != null) {
            SendMessageOptions sendMessageOptions = new SendMessageOptions();
            sendMessageOptions.enableOfflineMessaging = true;
            sendMessageOptions.enableHistoricalMessaging = false;
            C11338o1 c11338o1 = new C11338o1();
            c11338o1.setText(msg);
            C6335d.m22919d().m23008u().mo22909i(f38114I, "-----sendMessageByVirtual------msg====" + msg);
            this.f38135f.sendMessage(c11338o1, sendMessageOptions, callback);
        }
    }

    /* renamed from: I */
    public C11275a m43109I() {
        if (this.f38122A == null) {
            this.f38122A = new C11275a();
        }
        return this.f38122A;
    }

    /* renamed from: I0 */
    public void m43110I0(String msg) {
        m43102E0(msg, this.f38136g);
    }

    /* renamed from: J0 */
    public void m43112J0(String msg) {
        m43102E0(msg, this.f38137h);
    }

    /* renamed from: K */
    public void m43113K(InterfaceC24110v operable) {
        if (this.f38134e == null) {
            LessonOnlineManager.f37159q2 = false;
            C11277c c11277c = this.f38152w;
            if (c11277c != null) {
                c11277c.mo42307j(0);
                return;
            }
            return;
        }
        if (C11350s1.m43545A().m43573L().size() <= 500 || LessonOnlineManager.f37159q2) {
            this.f38134e.getMembers(new a(operable));
        } else if (operable != null) {
            operable.mo30046a();
        }
    }

    /* renamed from: K0 */
    public void m43114K0(int uid, String msg) {
        m43116L0(uid, msg, new c(uid, msg));
    }

    /* renamed from: L */
    public C11277c m43115L() {
        return this.f38152w;
    }

    /* renamed from: L0 */
    public void m43116L0(int uid, String msg, ResultCallback<Void> resultCallback) {
        if (this.f38133d != null) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "-----sendMessageToPeer------uid===" + uid + "------msg====" + msg);
            SendMessageOptions sendMessageOptions = new SendMessageOptions();
            sendMessageOptions.enableOfflineMessaging = true;
            sendMessageOptions.enableHistoricalMessaging = false;
            C11338o1 c11338o1 = new C11338o1();
            c11338o1.setText(msg);
            this.f38133d.sendMessageToPeer(uid + "", c11338o1, sendMessageOptions, resultCallback);
        }
    }

    /* renamed from: M */
    public void m43117M(String rtc_appid, String channel, int clazzMemberRole, String rtc_token, String rtm_token, String rtc_screen_token, int audioStatus, int videoStatus, int screenStatus, int hosterLimit, String type, int uid) {
        this.f38140k = rtc_appid;
        this.f38144o = channel;
        this.f38139j = clazzMemberRole;
        this.f38141l = rtc_token;
        this.f38142m = rtm_token;
        this.f38143n = rtc_screen_token;
        this.f38145p = audioStatus;
        this.f38146q = videoStatus;
        this.f38147r = screenStatus;
        this.f38138i = hosterLimit;
        this.f38148s = type;
        this.f38149t = uid;
    }

    /* renamed from: M0 */
    public void m43118M0(int recordStatus, String recordUid, String recodingId, String sid, String resourceId) {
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
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && userStatusDataM43568B.getLessonMember() != null && userStatusDataM43568B.getLessonMember().getUsername() != null) {
                jSONObject2.put("operateUserName", userStatusDataM43568B.getLessonMember().getUsername());
            }
            jSONObject2.put("recordUid", recordUid);
            jSONObject2.put("operateUid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put(C41201c.f149572B, jSONObject2);
            m43106G0(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public boolean m43119N() {
        return this.f38128G != null;
    }

    /* renamed from: N0 */
    public void m43120N0(int recordStatus, int uid) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", recordStatus);
            jSONObject2.put("recordUid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put(C41201c.f149572B, jSONObject2);
            m43114K0(uid, jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m43121O(String token, String channel, int uid) {
        if (this.f38132c == null) {
            return;
        }
        if (TextUtils.equals(token, "")) {
            token = null;
        }
        C6335d.m22919d().m23008u().mo22909i(f38114I, "joinChannel = " + channel);
        this.f38132c.setParameters("{\"che.video.android_zero_copy_mode\":0}");
        this.f38132c.setParameters("{\"che.audio.enable_audio_dump\":true}");
        ChannelMediaOptions channelMediaOptions = new ChannelMediaOptions();
        channelMediaOptions.autoSubscribeAudio = Boolean.TRUE;
        channelMediaOptions.autoSubscribeVideo = Boolean.FALSE;
        this.f38155z.f38190a = channel;
        this.f38132c.joinChannel(token, channel, uid, channelMediaOptions);
        m43095B();
    }

    /* renamed from: P */
    public void m43123P(String liveChannelID, ResultCallback<Void> callback, LessonOnlineManager.C11083y4 listener) {
        RtmClient rtmClient = this.f38133d;
        if (rtmClient != null) {
            RtmChannel rtmChannelCreateChannel = rtmClient.createChannel(liveChannelID, listener);
            this.f38127F = rtmChannelCreateChannel;
            rtmChannelCreateChannel.join(callback);
        } else if (callback != null) {
            callback.onFailure(null);
        }
    }

    /* renamed from: P0 */
    public void m43124P0(String activityId, ResultCallback callback) {
        if (this.f38135f != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", 0);
                jSONObject2.put("activityId", activityId);
                jSONObject.put(C41201c.f149607z, jSONObject2);
                m43104F0(jSONObject.toString(), this.f38135f, callback);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Q */
    public final void m43125Q(Context context, String channel, InterfaceC3188a<Boolean> callback) throws RuntimeException {
        m43127R(channel, new o(channel, callback, context));
    }

    @RequiresApi(api = 29)
    /* renamed from: Q0 */
    public void m43126Q0() {
        this.f38153x.setAllowedCapturePolicy(1);
    }

    /* renamed from: R */
    public final void m43127R(String channel, ResultCallback<Void> callback) throws RuntimeException {
        RtmClient rtmClient = this.f38133d;
        if (rtmClient != null) {
            RtmChannel rtmChannelCreateChannel = rtmClient.createChannel(channel, new u(channel));
            this.f38134e = rtmChannelCreateChannel;
            rtmChannelCreateChannel.join(callback);
        } else if (callback != null) {
            callback.onFailure(null);
        }
    }

    /* renamed from: R0 */
    public int m43128R0(int renderMode, int mirrorMode) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return -1;
        }
        return rtcEngineEx.setLocalRenderMode(renderMode, mirrorMode);
    }

    /* renamed from: S */
    public final void m43129S(String rtc_token, String channel, int myUserId) {
        if (this.f38132c == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f38114I, "joinSecondRtcChannel = " + channel);
        ChannelMediaOptions channelMediaOptions = new ChannelMediaOptions();
        channelMediaOptions.autoSubscribeAudio = Boolean.TRUE;
        Boolean bool = Boolean.FALSE;
        channelMediaOptions.autoSubscribeVideo = bool;
        channelMediaOptions.publishScreenCaptureVideo = bool;
        channelMediaOptions.publishScreenCaptureAudio = bool;
        channelMediaOptions.publishCameraTrack = bool;
        channelMediaOptions.publishCustomAudioTrack = bool;
        channelMediaOptions.clientRoleType = 2;
        channelMediaOptions.channelProfile = 1;
        RtcConnection rtcConnection = new RtcConnection();
        this.f38124C = rtcConnection;
        rtcConnection.channelId = channel;
        rtcConnection.localUid = myUserId;
        this.f38132c.joinChannelEx(rtc_token, rtcConnection, channelMediaOptions, new t(channel));
        C11277c c11277c = this.f38152w;
        if (c11277c != null) {
            c11277c.mo42306i();
        }
    }

    /* renamed from: S0 */
    public final void m43130S0() throws IOException {
        if (this.f38132c == null) {
            return;
        }
        File fileM132353c = ((C11285e) C32512d.m132358b(C11285e.class)).m132348b().m132353c(C11285e.f38195f, "log");
        File file = new File(fileM132353c, AccountManager.m97946E().m97969F().getPuid() + "_rtc.log");
        try {
            if (!fileM132353c.exists()) {
                fileM132353c.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.f38132c.setLogFile(file.getPath());
        } catch (Exception unused) {
        }
    }

    /* renamed from: T */
    public final void m43131T() throws RuntimeException {
        if (this.f38133d == null) {
            return;
        }
        String str = this.f38144o + "group";
        RtmChannel rtmChannelCreateChannel = this.f38133d.createChannel(str, new u(str));
        this.f38135f = rtmChannelCreateChannel;
        rtmChannelCreateChannel.join(new s());
    }

    /* renamed from: T0 */
    public final void m43132T0() {
        m43128R0(2, C22775j0.m91364c(this.f38130a, LessonOnlineManager.f37161s2 + "_" + AccountManager.m97946E().m97969F().getPuid(), 1));
    }

    /* renamed from: U */
    public void m43133U(String channel) {
        if (this.f38136g != null || this.f38133d == null) {
            return;
        }
        String str = channel + "waitRoom";
        RtmChannel rtmChannelCreateChannel = this.f38133d.createChannel(str, new u(str));
        this.f38136g = rtmChannelCreateChannel;
        rtmChannelCreateChannel.join(new p(channel));
    }

    /* renamed from: U0 */
    public void m43134U0(C11277c onlineCourseListener) {
        this.f38152w = onlineCourseListener;
    }

    /* renamed from: V */
    public void m43135V(String channel) {
        if (this.f38137h != null || this.f38133d == null) {
            return;
        }
        String str = channel + "middlePage";
        RtmChannel rtmChannelCreateChannel = this.f38133d.createChannel(str, new u(str));
        this.f38137h = rtmChannelCreateChannel;
        rtmChannelCreateChannel.join(new q(channel));
    }

    /* renamed from: V0 */
    public final void m43136V0() throws IOException {
        if (this.f38133d == null) {
            return;
        }
        File fileM132353c = ((C11285e) C32512d.m132358b(C11285e.class)).m132348b().m132353c(C11285e.f38195f, "log");
        File file = new File(fileM132353c, AccountManager.m97946E().m97969F().getPuid() + "_rtm.log");
        try {
            if (!fileM132353c.exists()) {
                fileM132353c.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.f38133d.setLogFile(file.getPath());
        } catch (Exception unused) {
        }
    }

    /* renamed from: W0 */
    public final void m43138W0(int videoCount) {
        List<VECItem> list = LessonOnlineManager.m41732W3(this.f38130a).m42159o4().resolution;
        if (list == null || list.isEmpty()) {
            m43195x(videoCount);
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                i11 = -1;
                break;
            }
            VECItem vECItem = list.get(i11);
            if (vECItem != null && vECItem.level == videoCount) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1 || this.f38132c == null || this.f38131b == null) {
            m43195x(videoCount);
            return;
        }
        VECItem vECItem2 = list.get(i11);
        VideoEncoderConfiguration.VideoDimensions videoDimensions = this.f38131b.dimensions;
        int i12 = videoDimensions.width;
        int i13 = vECItem2.width;
        if (i12 != i13 || videoDimensions.height != vECItem2.height) {
            this.f38131b.dimensions = new VideoEncoderConfiguration.VideoDimensions(i13, vECItem2.height);
        }
        VideoEncoderConfiguration videoEncoderConfiguration = this.f38131b;
        videoEncoderConfiguration.bitrate = vECItem2.bitrate;
        videoEncoderConfiguration.frameRate = vECItem2.frameRate;
        this.f38132c.setVideoEncoderConfiguration(videoEncoderConfiguration);
    }

    /* renamed from: X */
    public void m43139X(ResultCallback<Void> callback) {
        RtmChannel rtmChannel = this.f38127F;
        if (rtmChannel != null) {
            rtmChannel.leave(callback);
        }
    }

    /* renamed from: X0 */
    public final void m43140X0() {
        String strM91367f = C22775j0.m91367f(this.f38130a, LessonOnlineManager.f37160r2 + "_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (TextUtils.isEmpty(strM91367f)) {
            m43097C(false, new VirtualBackgroundSource(2, 0, "", 0), new SegmentationProperty());
        } else if (new File(strM91367f).isFile()) {
            m43097C(true, new VirtualBackgroundSource(2, 0, strM91367f, 0), new SegmentationProperty());
        }
    }

    /* renamed from: Y0 */
    public void m43142Y0(TextureView ssV, int renderMode, int uid) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return;
        }
        rtcEngineEx.setupLocalVideo(new VideoCanvas(ssV, renderMode, uid));
    }

    /* renamed from: Z */
    public final void m43143Z() {
        RtmChannel rtmChannel = this.f38134e;
        if (rtmChannel != null) {
            rtmChannel.leave(null);
            this.f38134e.release();
            this.f38134e = null;
        }
    }

    /* renamed from: Z0 */
    public void m43144Z0(IRtcEngineEventHandler.RemoteVideoStats videoStats) {
        UserStatusData userStatusDataM43569G;
        if (this.f38132c == null || (userStatusDataM43569G = C11350s1.m43545A().m43569G()) == null) {
            return;
        }
        userStatusDataM43569G.setVideoStats(videoStats);
    }

    /* renamed from: a0 */
    public void m43145a0() {
        RtmChannel rtmChannel = this.f38136g;
        if (rtmChannel != null) {
            rtmChannel.leave(null);
            this.f38136g.release();
            this.f38136g = null;
        }
        C11350s1.m43545A().m43608s();
    }

    /* renamed from: a1 */
    public void m43146a1(TextureView ssV, int renderMode, int uid) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return;
        }
        rtcEngineEx.setupRemoteVideo(new VideoCanvas(ssV, renderMode, uid));
    }

    /* renamed from: b0 */
    public void m43147b0() {
        RtmChannel rtmChannel = this.f38137h;
        if (rtmChannel != null) {
            rtmChannel.leave(null);
            this.f38137h.release();
            this.f38137h = null;
        }
    }

    /* renamed from: c0 */
    public final void m43149c0() {
        RtmChannel rtmChannel = this.f38136g;
        if (rtmChannel != null) {
            rtmChannel.getMembers(new r());
        }
    }

    /* renamed from: c1 */
    public final void m43150c1() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f38130a.startForegroundService(new Intent(this.f38130a, (Class<?>) DesktopShareService.class));
        }
    }

    /* renamed from: d0 */
    public final void m43151d0(String rtm_token, String puid, ResultCallback<Void> callback) {
        RtmClient rtmClient = this.f38133d;
        if (rtmClient != null) {
            rtmClient.login(rtm_token, puid, callback);
        } else if (callback != null) {
            callback.onFailure(null);
        }
    }

    /* renamed from: e0 */
    public int m43153e0(boolean muted) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            return rtcEngineEx.muteAllRemoteAudioStreams(muted);
        }
        return -1;
    }

    /* renamed from: e1 */
    public int m43154e1(String url) {
        if (this.f38132c == null) {
            return -100;
        }
        int iStartRtmpStreamWithTranscoding = m43119N() ? this.f38132c.startRtmpStreamWithTranscoding(url, this.f38128G) : this.f38132c.startRtmpStreamWithoutTranscoding(url);
        C6335d.m22919d().mo22935D("startRtmpStreaming = " + iStartRtmpStreamWithTranscoding);
        return iStartRtmpStreamWithTranscoding;
    }

    /* renamed from: f0 */
    public int m43155f0(boolean z11) {
        if (this.f38132c == null) {
            return -1;
        }
        C6335d.m22919d().m23008u().mo22909i(f38114I, "muteLocalAudioStream..." + z11);
        if (z11) {
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && userStatusDataM43568B.containStatus(1)) {
                int iM43178q = m43178q(2);
                C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteLocalAudioStream--------关麦changeRole===" + iM43178q);
            }
        } else {
            int iM43621z = C11350s1.m43545A().m43621z();
            int i11 = this.f38138i;
            if (iM43621z >= i11) {
                Context context = this.f38130a;
                C6518a.m23606k(context, context.getString(C8207R.string.course_online_brocaster_limited_voice, Integer.valueOf(i11))).m23623s();
                return -1;
            }
            int iM43178q2 = m43178q(1);
            C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteLocalAudioStream--------开麦changeRole===" + iM43178q2);
        }
        int iMuteLocalAudioStream = this.f38132c.muteLocalAudioStream(z11);
        if (iMuteLocalAudioStream < 0) {
            Context context2 = this.f38130a;
            C6518a.m23606k(context2, context2.getString(C8207R.string.control_failed)).m23623s();
            return iMuteLocalAudioStream;
        }
        if (z11) {
            C11350s1.m43545A().m43595k(C11350s1.m43545A().f38513i, 2);
            Handler handler = this.f38154y;
            if (handler != null) {
                handler.removeMessages(LessonOnlineManager.f37128L1);
            }
            C11350s1.f38504t = 0;
        } else {
            C11350s1.m43545A().m43605q0(C11350s1.m43545A().f38513i, 2);
            Handler handler2 = this.f38154y;
            if (handler2 != null) {
                handler2.sendEmptyMessage(LessonOnlineManager.f37128L1);
            }
        }
        m43096B0(!z11 ? 1 : 0, "audio");
        return iMuteLocalAudioStream;
    }

    /* renamed from: f1 */
    public void m43156f1(TokenInfo tokenInfo, Activity activity) {
        if (this.f38132c == null || C26119y.m106919e0(activity)) {
            LessonOnlineManager.f37127K1 = false;
            return;
        }
        C6335d.m22919d().mo22905d(f38114I, "startScreenShot: " + RtcEngine.getSdkVersion());
        if (tokenInfo != null) {
            m43158g1(tokenInfo.getGrouptokens().getRtc_appid(), tokenInfo.getGrouptokens().getRtc_screen_token(), tokenInfo.getChannelId(), C11350s1.m43545A().f38514j, activity);
            LessonOnlineManager.f37127K1 = true;
            return;
        }
        if (TextUtils.equals("sideScreen", this.f38148s) || TextUtils.equals("mainScreen", this.f38148s)) {
            m43158g1(this.f38140k, this.f38141l, this.f38144o, this.f38149t, activity);
        } else {
            m43158g1(this.f38140k, this.f38143n, this.f38144o, C11350s1.m43545A().f38514j, activity);
        }
        LessonOnlineManager.f37127K1 = true;
    }

    /* renamed from: g0 */
    public int m43157g0(boolean z11) {
        if (this.f38132c == null) {
            return -1;
        }
        C6335d.m22919d().mo22909i(f38114I, "muteLocalVideo.." + z11);
        if (z11) {
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B != null && userStatusDataM43568B.containStatus(2) && !userStatusDataM43568B.containStatus(4)) {
                int iM43178q = m43178q(2);
                C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteLocalVideo--------关视频changeRole===" + iM43178q);
            }
        } else {
            int iM43621z = C11350s1.m43545A().m43621z();
            int i11 = this.f38138i;
            if (iM43621z >= i11) {
                Context context = this.f38130a;
                C6518a.m23606k(context, context.getString(C8207R.string.course_online_brocaster_limited_video, Integer.valueOf(i11))).m23623s();
                return -1;
            }
            int iM43178q2 = m43178q(1);
            C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteLocalVideo--------开视频changeRole===" + iM43178q2);
        }
        int iM43093A = m43093A(!z11);
        C6335d.m22919d().m23008u().mo22909i(f38114I, (!z11) + "------enableLocalVideo-------===" + iM43093A);
        if (iM43093A < 0) {
            Context context2 = this.f38130a;
            C6518a.m23606k(context2, context2.getString(C8207R.string.control_failed)).m23623s();
            return iM43093A;
        }
        if (z11) {
            C11350s1.m43545A().m43595k(C11350s1.m43545A().f38513i, 1);
        } else {
            C11350s1.m43545A().m43605q0(C11350s1.m43545A().f38513i, 1);
        }
        m43096B0(!z11 ? 1 : 0, "video");
        return iM43093A;
    }

    /* renamed from: h0 */
    public int m43159h0(boolean mute) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return -1;
        }
        return rtcEngineEx.muteLocalVideoStream(mute);
    }

    /* renamed from: h1 */
    public void m43160h1() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f38130a.stopService(new Intent(this.f38130a, (Class<?>) DesktopShareService.class));
        }
    }

    /* renamed from: i0 */
    public void m43161i0(int uid, boolean muted) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.muteRemoteAudioStream(uid, muted);
        }
    }

    /* renamed from: j1 */
    public int m43164j1(String url) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            return rtcEngineEx.stopRtmpStream(url);
        }
        AsyncTask asyncTask = this.f38129H;
        if (asyncTask == null) {
            return -1;
        }
        asyncTask.cancel(true);
        return -1;
    }

    /* renamed from: k1 */
    public void m43166k1() {
        if (this.f38132c == null) {
            LessonOnlineManager.f37127K1 = false;
            return;
        }
        C11350s1.m43545A().m43603p0(C11350s1.m43545A().f38514j);
        m43168l1();
        LessonOnlineManager.f37127K1 = false;
    }

    /* renamed from: l1 */
    public void m43168l1() {
        RtcEngineEx rtcEngineEx;
        ChannelMediaOptions channelMediaOptions;
        if (TextUtils.equals("sideScreen", this.f38148s) || TextUtils.equals("mainScreen", this.f38148s)) {
            CommonNotificationService.m41508c(this.f38130a);
        } else {
            m43160h1();
        }
        if (this.f38132c != null) {
            if (this.f38123B != null && (channelMediaOptions = this.f38125D) != null) {
                Boolean bool = Boolean.FALSE;
                channelMediaOptions.autoSubscribeAudio = bool;
                channelMediaOptions.autoSubscribeVideo = bool;
                channelMediaOptions.publishScreenCaptureVideo = bool;
                channelMediaOptions.publishScreenCaptureAudio = bool;
                channelMediaOptions.publishCameraTrack = bool;
                channelMediaOptions.publishMicrophoneTrack = bool;
                channelMediaOptions.enableAudioRecordingOrPlayout = bool;
                channelMediaOptions.clientRoleType = 2;
                this.f38132c.updateChannelMediaOptionsEx(this.f38125D, this.f38123B);
            }
            this.f38132c.stopScreenCapture();
        }
        RtcConnection rtcConnection = this.f38123B;
        if (rtcConnection == null || (rtcEngineEx = this.f38132c) == null) {
            return;
        }
        rtcEngineEx.leaveChannelEx(rtcConnection);
    }

    /* renamed from: n0 */
    public void m43171n0() {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.setEnableSpeakerphone(true);
        }
        if (this.f38153x.isSpeakerphoneOn()) {
            return;
        }
        this.f38153x.setSpeakerphoneOn(true);
    }

    /* renamed from: n1 */
    public void m43172n1(String channel, int uid, String filePath) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.takeSnapshot(uid, filePath);
        }
    }

    /* renamed from: o0 */
    public void m43173o0(boolean start, View view, int uid) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            return;
        }
        if (start) {
            rtcEngineEx.setupLocalVideo(new VideoCanvas(view, 2, uid));
            this.f38132c.startPreview();
        } else {
            rtcEngineEx.setupLocalVideo(new VideoCanvas(null, 2, uid));
            this.f38132c.stopPreview();
        }
    }

    /* renamed from: o1 */
    public void m43174o1(int orientation) {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            if (orientation == 2) {
                VideoEncoderConfiguration videoEncoderConfiguration = this.f38131b;
                videoEncoderConfiguration.orientationMode = VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_LANDSCAPE;
                rtcEngineEx.setVideoEncoderConfiguration(videoEncoderConfiguration);
            } else if (orientation == 1) {
                VideoEncoderConfiguration videoEncoderConfiguration2 = this.f38131b;
                videoEncoderConfiguration2.orientationMode = VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT;
                rtcEngineEx.setVideoEncoderConfiguration(videoEncoderConfiguration2);
            }
        }
    }

    /* renamed from: p0 */
    public int m43176p0(boolean enable) {
        ChannelMediaOptions channelMediaOptions;
        if (this.f38132c == null || (channelMediaOptions = this.f38125D) == null || this.f38123B == null) {
            return -1;
        }
        channelMediaOptions.publishScreenCaptureAudio = Boolean.valueOf(enable);
        return this.f38132c.updateChannelMediaOptionsEx(this.f38125D, this.f38123B);
    }

    /* renamed from: p1 */
    public void m43177p1() {
        int userCount;
        if (this.f38132c == null || (userCount = this.f38128G.getUserCount()) == 0) {
            return;
        }
        C6335d.m22919d().mo22935D("updateLiveUserView..userCount = " + userCount);
        if (userCount == 1) {
            LiveTranscoding liveTranscoding = this.f38128G;
            VideoEncoderConfiguration.VideoDimensions videoDimensions = VideoEncoderConfiguration.VD_640x360;
            liveTranscoding.width = videoDimensions.height;
            liveTranscoding.height = videoDimensions.width;
            LiveTranscoding.TranscodingUser transcodingUser = liveTranscoding.getUsers().get(0);
            transcodingUser.f129548x = 0;
            transcodingUser.f129549y = 0;
            LiveTranscoding liveTranscoding2 = this.f38128G;
            transcodingUser.width = liveTranscoding2.width;
            transcodingUser.height = liveTranscoding2.height;
            C6335d.m22919d().mo22935D("transcoding.width = " + this.f38128G.width + "; transcoding.height = " + this.f38128G.height);
        } else {
            LiveTranscoding liveTranscoding3 = this.f38128G;
            VideoEncoderConfiguration.VideoDimensions videoDimensions2 = VideoEncoderConfiguration.VD_1280x720;
            int i11 = videoDimensions2.width;
            liveTranscoding3.width = i11;
            liveTranscoding3.height = videoDimensions2.height;
            int i12 = userCount > 2 ? 2 : 1;
            int i13 = 720 / i12;
            int i14 = 405 / i12;
            int i15 = (i11 - (i14 * 2)) / 3;
            C6335d.m22919d().mo22935D("userCount = " + userCount + "；col = 2, lineCont" + i12 + " ; width = " + i14 + " , height = " + i13);
            for (int i16 = 0; i16 < userCount; i16++) {
                LiveTranscoding.TranscodingUser transcodingUser2 = this.f38128G.getUsers().get(i16);
                String puid = AccountManager.m97946E().m97969F().getPuid();
                if (C11350s1.m43545A().m43569G() != null && C11350s1.m43559c0(C11350s1.m43545A().m43569G().mUid) && TextUtils.equals(String.valueOf(transcodingUser2.uid), puid)) {
                    C6335d.m22919d().mo22935D("isScreenShoting remove video");
                } else {
                    int i17 = i16 / 2;
                    int i18 = i17 > 0 ? i16 % 2 : i16;
                    transcodingUser2.f129548x = (i18 * i14) + (i18 * i15) + i15;
                    transcodingUser2.f129549y = i17 * i13;
                    transcodingUser2.width = i14;
                    transcodingUser2.height = i13;
                    C6335d.m22919d().mo22935D("i = " + i16 + "; nowLine = " + i17 + " ； x = " + transcodingUser2.f129548x + " , y = " + transcodingUser2.f129549y);
                    AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("user.width  = ");
                    sb2.append(transcodingUser2.width);
                    sb2.append("; user.height = ");
                    sb2.append(transcodingUser2.height);
                    abstractC6346oM22919d.mo22935D(sb2.toString());
                }
            }
        }
        this.f38132c.updateRtmpTranscoding(this.f38128G);
    }

    /* renamed from: q */
    public final int m43178q(int role) {
        UserStatusData userStatusDataM43568B;
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx == null) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "changeRole error  error");
            return -1;
        }
        if (role == this.f38150u) {
            return 1;
        }
        int clientRole = rtcEngineEx.setClientRole(role);
        if (clientRole == 0) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "changeRole sucess = " + role);
            this.f38150u = role;
            if (role == 1 && (userStatusDataM43568B = C11350s1.m43545A().m43568B()) != null && userStatusDataM43568B.containStatus(2)) {
                this.f38132c.muteLocalAudioStream(true);
                C6335d.m22919d().m23008u().mo22909i(f38114I, "changeRole muteLocalAudioStream");
            }
        }
        return clientRole;
    }

    /* renamed from: q0 */
    public void m43179q0(ResultCallback<List<RtmChannelMember>> callback) {
        RtmChannel rtmChannel = this.f38135f;
        if (rtmChannel != null) {
            rtmChannel.getMembers(callback);
        }
    }

    /* renamed from: r */
    public void m43181r() {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.setEnableSpeakerphone(false);
        }
        if (this.f38153x.isSpeakerphoneOn()) {
            this.f38153x.setSpeakerphoneOn(false);
        }
    }

    /* renamed from: s0 */
    public final void m43185s0() {
        RtmChannel rtmChannel = this.f38134e;
        if (rtmChannel != null) {
            rtmChannel.leave(null);
            this.f38134e.release();
            this.f38134e = null;
        }
        RtmChannel rtmChannel2 = this.f38135f;
        if (rtmChannel2 != null) {
            rtmChannel2.leave(null);
            this.f38135f.release();
            this.f38135f = null;
        }
        m43145a0();
        m43147b0();
        RtmClient rtmClient = this.f38133d;
        if (rtmClient != null) {
            rtmClient.logout(null);
            this.f38133d.release();
            this.f38133d = null;
        }
    }

    /* renamed from: u */
    public void m43189u(Context context, String puid, InterfaceC3188a<Boolean> callback) {
        try {
            if (this.f38133d == null) {
                this.f38133d = RtmClient.createInstance(context, this.f38140k, this.f38126E);
                m43136V0();
                m43151d0(this.f38142m, puid, new e(context, callback));
                return;
            }
            m43125Q(context, this.f38144o, callback);
            if (C11330m.f38446r == 1 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                m43133U(this.f38144o);
            }
            if (C11330m.f38452x == 0 && C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                m43135V(this.f38144o);
            }
        } catch (Exception e11) {
            C11277c c11277c = this.f38152w;
            if (c11277c != null) {
                c11277c.mo42307j(LessonOnlineManager.f37137U1);
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m43191v(Context context) {
        try {
            if (this.f38133d != null) {
                m43133U(this.f38144o);
                return;
            }
            this.f38133d = RtmClient.createInstance(context, this.f38140k, this.f38126E);
            m43136V0();
            m43151d0(this.f38142m, C11350s1.m43545A().f38513i + "", new f());
        } catch (Exception e11) {
            C11277c c11277c = this.f38152w;
            if (c11277c != null) {
                c11277c.mo42307j(LessonOnlineManager.f37137U1);
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: w */
    public void m43193w(Context context) {
        try {
            if (this.f38133d != null) {
                m43135V(this.f38144o);
                return;
            }
            this.f38133d = RtmClient.createInstance(context, this.f38140k, this.f38126E);
            m43136V0();
            m43151d0(this.f38142m, C11350s1.m43545A().f38513i + "", new g());
        } catch (Exception e11) {
            C11277c c11277c = this.f38152w;
            if (c11277c != null) {
                c11277c.mo42307j(LessonOnlineManager.f37137U1);
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: x0 */
    public void m43196x0(String activityId, String groupId, int action, String helpPuid) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", action + "");
            jSONObject2.put("activityId", activityId);
            jSONObject2.put("groupId", groupId);
            jSONObject2.put("helpPuid", helpPuid);
            jSONObject.put(C41201c.f149574D, jSONObject2);
            m43106G0(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y */
    public void m43197y() {
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.setBeautyEffectOptions(false, C11313k.f38363t);
        }
    }

    /* renamed from: y0 */
    public void m43198y0(String activityId, String groupId) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("activityId", activityId);
            jSONObject2.put("groupId", groupId);
            jSONObject.put(C41201c.f149573C, jSONObject2);
            m43106G0(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z0 */
    public void m43200z0(int action, HelpMessage message) {
        if (this.f38135f == null || message == null) {
            return;
        }
        String puid = message.getPuid();
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        if (!puid.contains(",")) {
            m43196x0(message.getActivityId(), message.getGroupId(), action, puid);
            return;
        }
        String[] strArrSplit = puid.split(",");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            return;
        }
        for (String str : strArrSplit) {
            m43196x0(message.getActivityId(), message.getGroupId(), action, str);
        }
    }

    public C11282d(Context context, Handler mHandler) {
        this.f38130a = context;
        this.f38153x = (AudioManager) context.getSystemService("audio");
        this.f38154y = mHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m43079b(File file, C32518b c32518b) {
        if (c32518b.m132376g()) {
            if (((TData) c32518b.f125855c).getResult() == 1) {
                C6335d.m22919d().m23008u().mo22909i(f38114I, "uploadLog.success..");
                C26099e.m106604b(file);
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(f38114I, "uploadLog = " + ((TData) c32518b.f125855c).getErrorMsg());
            return;
        }
        if (c32518b.m132373d()) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "uploadLog.isError..");
            C26099e.m106604b(file);
        }
    }

    /* renamed from: O0 */
    public void m43122O0(int i11) {
        try {
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
            if (userStatusDataM43570I != null) {
                JSONObject jSONObject = new JSONObject();
                int i12 = !userStatusDataM43570I.containStatus(1) ? 1 : 0;
                int i13 = 1 ^ (userStatusDataM43570I.containStatus(2) ? 1 : 0);
                boolean zContainStatus = userStatusDataM43570I.containStatus(8);
                jSONObject.put("videoStatus", i12);
                jSONObject.put("audioStatus", i13);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("op", zContainStatus ? 1 : 0);
                jSONObject2.put("memberPuid", AccountManager.m97946E().m97969F().getPuid());
                jSONObject.put(C41201c.f149575E, jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("userDevStatus", jSONObject);
                m43114K0(i11, jSONObject3.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W */
    public void m43137W() {
        C6335d.m22919d().mo22909i("APPPPPPPPP", "------leaveChannel-------");
        m43197y();
        m43178q(2);
        m43141Y();
        RtcEngine.destroy();
        this.f38132c = null;
        m43185s0();
    }

    /* renamed from: Y */
    public final void m43141Y() {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            m43157g0(true);
            m43155f0(true);
        }
        if (LessonOnlineManager.f37127K1) {
            m43166k1();
        }
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null) {
            rtcEngineEx.leaveChannel();
        }
        C11350s1.m43545A().m43604q();
        C11277c c11277c = this.f38152w;
        if (c11277c != null) {
            c11277c.mo42312o();
        }
    }

    /* renamed from: b1 */
    public boolean m43148b1() {
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G == null || C11350s1.m43559c0(userStatusDataM43569G.mUid)) {
            return false;
        }
        String puid = userStatusDataM43569G.getPuid();
        LessonMember lessonMember = userStatusDataM43569G.getLessonMember();
        if (lessonMember != null) {
            puid = lessonMember.getUsername();
        }
        C6518a.m23606k(this.f38130a, puid + this.f38130a.getString(C8207R.string.course_online_sharing_conflict)).m23618n(17, 0, 0).m23619o(TypedValue.applyDimension(1, 20.0f, this.f38130a.getResources().getDisplayMetrics()), 0.0f).m23623s();
        return true;
    }

    /* renamed from: d1 */
    public void m43152d1(String pushUrl, InterfaceC0113c callback) {
        C6335d.m22919d().mo22935D("startRtmpStreamWithTranscoding..");
        m43167l0(true);
        j jVar = new j(pushUrl, callback);
        this.f38129H = jVar;
        jVar.execute(new Object[0]);
    }

    /* renamed from: i1 */
    public void m43162i1(String pushUrl) {
        C6335d.m22919d().mo22935D("stopLive...");
        m43164j1(pushUrl);
        AsyncTask asyncTask = this.f38129H;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        this.f38128G.getUsers().clear();
        m43139X(new i());
    }

    /* renamed from: j0 */
    public void m43163j0(int uid, boolean mute) {
        C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteRemoteVideo--------uid===" + uid + "----mute===" + mute);
        if (this.f38132c == null) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteRemoteVideo--------mRtcEngine == null");
            return;
        }
        if (C11350s1.m43545A().f38513i == uid) {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteRemoteVideo--------UserStatusManager.getInstance().myUserId == uid");
            return;
        }
        int iMuteRemoteVideoStream = this.f38132c.muteRemoteVideoStream(uid, mute);
        C6335d.m22919d().m23008u().mo22909i(f38114I, "------muteRemoteVideo--------result===" + iMuteRemoteVideoStream);
    }

    /* renamed from: k0 */
    public final void m43165k0() {
        C11350s1.m43545A().m43616w().observeForever(new k());
    }

    /* renamed from: l0 */
    public void m43167l0(boolean joinOrLeft) {
        int iM106649t = C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid());
        if (joinOrLeft) {
            m43175p(iM106649t);
        } else {
            m43188t0(iM106649t);
        }
    }

    /* renamed from: m0 */
    public int m43169m0(boolean enabled) {
        int iM43093A = m43093A(enabled);
        if (iM43093A >= 0 && enabled) {
            return m43159h0(enabled);
        }
        return iM43093A;
    }

    /* renamed from: m1 */
    public void m43170m1() {
        RtcEngineEx rtcEngineEx;
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && !userStatusDataM43568B.containStatus(1) && (rtcEngineEx = this.f38132c) != null) {
            if (rtcEngineEx.switchCamera() >= 0) {
                this.f38151v = !this.f38151v;
                String string = this.f38130a.getString(C8207R.string.course_online_switch_front_camera);
                if (!this.f38151v) {
                    string = this.f38130a.getString(C8207R.string.course_online_switch_back_camera);
                }
                C6518a.m23606k(this.f38130a, string).m23623s();
                return;
            }
            Context context = this.f38130a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_switch_failed)).m23623s();
        }
    }

    /* renamed from: p */
    public void m43175p(int uid) {
        C6335d.m22919d().mo22935D("addUserToLiveTranscoding..");
        if (!m43119N()) {
            C6335d.m22919d().mo22935D(" isTranscoding false.");
            return;
        }
        int iM106649t = C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid());
        if (iM106649t == uid) {
            Iterator<LiveTranscoding.TranscodingUser> it = this.f38128G.getUsers().iterator();
            while (it.hasNext()) {
                if (it.next().uid == C11350s1.m43545A().f38514j) {
                    return;
                }
            }
        }
        if (C11350s1.m43545A().f38514j == uid) {
            Iterator<LiveTranscoding.TranscodingUser> it2 = this.f38128G.getUsers().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().uid == iM106649t) {
                    this.f38128G.removeUser(iM106649t);
                    break;
                }
            }
        }
        if (this.f38128G.getUsers().size() >= 4) {
            C6335d.m22919d().mo22954v("user size max ed..");
            return;
        }
        LiveTranscoding.TranscodingUser transcodingUser = new LiveTranscoding.TranscodingUser();
        transcodingUser.uid = uid;
        if (this.f38128G.addUser(transcodingUser) == 0) {
            m43177p1();
        }
    }

    /* renamed from: q1 */
    public final void m43180q1(String path) {
        C6335d.m22919d().m23008u().mo22909i(f38114I, "uploadLog  = " + path);
        final File file = new File(path);
        ((InterfaceC32814d) C32535s.m132434f(InterfaceC32814d.f126481c).m160426g(InterfaceC32814d.class)).m133480t(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("files", file.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file)).addFormDataPart(C10256w.f34819A, String.valueOf(C26108n.f100227a)).addFormDataPart("type", "5").addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build()).observeForever(new Observer() { // from class: com.chaoxing.mobile.conferencesw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C11282d.m43079b(file, (C32518b) obj);
            }
        });
    }

    /* renamed from: r0 */
    public void m43182r0() {
        m43141Y();
        m43143Z();
        C11277c c11277c = this.f38152w;
        if (c11277c != null) {
            c11277c.mo42319x(null);
        }
        m43127R(this.f38144o, new n());
    }

    /* renamed from: r1 */
    public final void m43183r1(String path) {
        C6335d.m22919d().m23008u().mo22909i(f38114I, "uploadLog  = " + path);
        File file = new File(path);
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("srcAsHd", "1");
        C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new m(file));
    }

    /* renamed from: s */
    public TextureView m43184s(Context var0) {
        return RtcEngine.CreateTextureView(var0);
    }

    /* renamed from: s1 */
    public final void m43186s1() {
        C6335d.m22919d().m23008u().mo22909i(f38114I, "zipDump...");
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.conferencesw.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C11282d.m43078a();
            }
        }).mo31205b(new l());
    }

    /* renamed from: t */
    public void m43187t(Context context) {
        boolean z11;
        boolean zM42108i6;
        boolean z12;
        boolean zM42090g6;
        boolean z13;
        boolean z14;
        int i11;
        if (AccountManager.m97946E().m98012c0()) {
            C11277c c11277c = this.f38152w;
            if (c11277c != null) {
                c11277c.mo42311n();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(this.f38140k)) {
            C11277c c11277c2 = this.f38152w;
            if (c11277c2 != null) {
                c11277c2.mo42307j(-1008);
                return;
            }
            return;
        }
        try {
            C6335d.m22919d().m23008u().mo22909i(f38114I, "createRtcEngine SdkVersion = " + RtcEngine.getSdkVersion());
            RtcEngineConfig rtcEngineConfig = new RtcEngineConfig();
            rtcEngineConfig.mContext = context.getApplicationContext();
            rtcEngineConfig.mAppId = this.f38140k;
            rtcEngineConfig.mChannelProfile = 1;
            t tVar = new t(this.f38144o);
            this.f38155z = tVar;
            rtcEngineConfig.mEventHandler = tVar;
            rtcEngineConfig.mAudioScenario = Constants.AudioScenario.getValue(Constants.AudioScenario.GAME_STREAMING);
            rtcEngineConfig.mAreaCode = m43109I().m43060a();
            this.f38132c = (RtcEngineEx) RtcEngine.create(rtcEngineConfig);
            C11277c c11277c3 = this.f38152w;
            if (c11277c3 != null) {
                c11277c3.mo42309l();
            }
            m43130S0();
            this.f38132c.setChannelProfile(1);
            this.f38132c.enableAudio();
            this.f38132c.enableVideo();
            this.f38132c.enableAudioVolumeIndication(360, 3, true);
            if (C0112b.m563d()) {
                this.f38132c.setParameters("{\"che.audio.start_debug_recording\":\"all\"}");
            }
            VideoEncoderConfiguration videoEncoderConfiguration = new VideoEncoderConfiguration(VideoEncoderConfiguration.VD_640x360, VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15, 0, VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT);
            this.f38131b = videoEncoderConfiguration;
            this.f38132c.setVideoEncoderConfiguration(videoEncoderConfiguration);
            this.f38132c.setClientRole(2);
            this.f38132c.setAudioProfile(0, 3);
            this.f38132c.setParameters(String.format(Locale.US, "{\"che.audio.force.bluetooth.a2dp\": 1}", new Object[0]));
            this.f38132c.setParameters("{\"che.audio.codec.bitrate\":16000}");
            if (!TextUtils.equals("sideScreen", this.f38148s) && !TextUtils.equals("mainScreen", this.f38148s)) {
                m43121O(this.f38141l, this.f38144o, C11350s1.m43545A().f38513i);
                EventBus.getDefault().post(new C41384c(this.f38144o));
                TextureView textureViewM43184s = m43184s(this.f38130a);
                m43173o0(true, textureViewM43184s, C11350s1.m43545A().f38513i);
                UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
                if (userStatusDataM43570I == null) {
                    UserStatusData userStatusData = new UserStatusData(C11350s1.m43545A().f38513i, new RelativeLayout(this.f38130a));
                    C11350s1.m43545A().m43590g(userStatusData);
                    userStatusDataM43570I = userStatusData;
                } else {
                    ViewGroup viewGroup = userStatusDataM43570I.mView;
                    if (viewGroup == null) {
                        userStatusDataM43570I.mView = new RelativeLayout(this.f38130a);
                    } else {
                        viewGroup.removeAllViews();
                    }
                }
                userStatusDataM43570I.mView.addView(textureViewM43184s);
                if (this.f38139j == 3) {
                    C11350s1.m43545A().m43584c(C11350s1.m43545A().f38513i + "");
                    userStatusDataM43570I.setRole(C11350s1.m43547D(C11350s1.m43545A().f38513i + ""));
                }
                if (!C11350s1.m43557a0(C11350s1.m43547D(C11350s1.m43545A().f38513i + "")) && C11330m.m43460j() == 1 && C11330m.m43457g() == 0 && C11330m.m43459i() == 1 && C11330m.m43458h() == 0 && (i11 = this.f38145p) == 1 && this.f38146q == 1) {
                    if (i11 == 1) {
                        Context context2 = this.f38130a;
                        C6518a.m23606k(context2, context2.getString(C8207R.string.course_online_teacher_lock_all)).m23623s();
                    }
                    this.f38145p = 0;
                    this.f38146q = 0;
                    zM42108i6 = LessonOnlineManager.m41732W3(this.f38130a).m42108i6(true);
                    zM42090g6 = LessonOnlineManager.m41732W3(this.f38130a).m42090g6(true, false);
                } else {
                    LessonOnlineManager lessonOnlineManagerM41732W3 = LessonOnlineManager.m41732W3(this.f38130a);
                    if (this.f38146q == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zM42108i6 = lessonOnlineManagerM41732W3.m42108i6(z11);
                    if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                        int i12 = C11330m.f38451w;
                        if (i12 == 2) {
                            if (this.f38145p == 1 && C11350s1.m43545A().m43573L().size() > 6) {
                                this.f38145p = 0;
                                zM42090g6 = LessonOnlineManager.m41732W3(this.f38130a).m42090g6(true, false);
                                Context context3 = this.f38130a;
                                C6518a.m23606k(context3, context3.getString(C8207R.string.course_online_teacher_has_mute_voice)).m23623s();
                            } else {
                                LessonOnlineManager lessonOnlineManagerM41732W32 = LessonOnlineManager.m41732W3(this.f38130a);
                                if (this.f38145p == 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                zM42090g6 = lessonOnlineManagerM41732W32.m42090g6(z14, false);
                            }
                        } else if (i12 == 0) {
                            if (this.f38145p == 1) {
                                Context context4 = this.f38130a;
                                C6518a.m23606k(context4, context4.getString(C8207R.string.course_online_teacher_has_mute_voice)).m23623s();
                            }
                            this.f38145p = 0;
                            zM42090g6 = LessonOnlineManager.m41732W3(this.f38130a).m42090g6(true, false);
                        } else {
                            LessonOnlineManager lessonOnlineManagerM41732W33 = LessonOnlineManager.m41732W3(this.f38130a);
                            if (this.f38145p == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            zM42090g6 = lessonOnlineManagerM41732W33.m42090g6(z13, false);
                        }
                    } else {
                        LessonOnlineManager lessonOnlineManagerM41732W34 = LessonOnlineManager.m41732W3(this.f38130a);
                        if (this.f38145p == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        zM42090g6 = lessonOnlineManagerM41732W34.m42090g6(z12, false);
                    }
                }
                if (this.f38145p == 1 && !zM42090g6) {
                    m43155f0(true);
                }
                if (this.f38146q == 1 && !zM42108i6) {
                    m43157g0(true);
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    m43126Q0();
                }
                if (this.f38147r == 1) {
                    LessonOnlineManager.m41732W3(this.f38130a).m41997V9(C8104e.m30969l().m30980n());
                }
                m43165k0();
                m43140X0();
                m43132T0();
                C11277c c11277c4 = this.f38152w;
                if (c11277c4 != null) {
                    c11277c4.mo42310m();
                    return;
                }
                return;
            }
            m43121O(this.f38141l, this.f38144o, this.f38149t);
            C11277c c11277c5 = this.f38152w;
            if (c11277c5 != null) {
                c11277c5.mo42310m();
            }
        } catch (Exception e11) {
            C11277c c11277c6 = this.f38152w;
            if (c11277c6 != null) {
                c11277c6.mo42307j(1001);
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: t0 */
    public void m43188t0(int uid) {
        C6335d.m22919d().mo22935D("removeUserToLiveTranscoding..");
        if (this.f38128G.removeUser(uid) == 0) {
            m43177p1();
        }
    }

    /* renamed from: v0 */
    public void m43192v0(int status, String callID, @NonNull ResultCallback resultCallback) {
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
            jSONObject2.put("callID", callID);
            jSONObject2.put("op", status);
            jSONObject2.put("memberPuid", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put(C41201c.f149575E, jSONObject2);
            m43108H0(jSONObject.toString(), new d(resultCallback));
        } catch (JSONException e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f38114I, "sendCallStatus e = ", e11);
        }
    }

    /* renamed from: w0 */
    public void m43194w0(int uid) {
        m43114K0(uid, m43107H());
    }

    /* renamed from: z */
    public void m43199z() {
        C6335d.m22919d().m23008u().mo22909i(f38114I, "dump...");
        RtcEngineEx rtcEngineEx = this.f38132c;
        if (rtcEngineEx != null && rtcEngineEx.setParameters("{\"che.audio.start_audio_dump\":\"\"}") == 0) {
            m43186s1();
        }
    }

    /* renamed from: u0 */
    public final void m43190u0(String s11) {
    }
}
