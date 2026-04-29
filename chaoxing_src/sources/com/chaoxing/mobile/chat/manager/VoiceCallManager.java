package com.chaoxing.mobile.chat.manager;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.manager.CallManager;
import com.chaoxing.mobile.chat.p217ui.VoiceCallActivity;
import com.chaoxing.mobile.chat.rtc.C8819a;
import com.chaoxing.mobile.chat.rtc.C8820b;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.chat.rtc.base.EaseCallEndReason;
import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.base.InsertMessageType;
import com.chaoxing.mobile.chat.rtc.base.SdkType;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallAction;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallState;
import com.chaoxing.mobile.chat.util.C10024k0;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.chat.widget.FloatVoiceCallView;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.chaoxing.mobile.conferencesw.CmdMeetRtcBroadcastScreenActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.util.C22794t;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.task.C26058b;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import de.C32535s;
import ga.C33328b;
import gf.C33348a;
import gf.C33349b;
import gf.C33350c;
import gf.C33351d;
import gf.C33352e;
import gf.C33353f;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1082xd.C41380a;
import p1163zo.C41966a;
import p502d2.C32378c;
import p514df.C32538a;
import p514df.C32551g0;
import p514df.C32579u0;
import p514df.C32583w0;
import p514df.C32585x0;
import p576ff.InterfaceC33052d;
import p576ff.InterfaceC33053e;
import p576ff.InterfaceC33055g;
import p625hf.C33632b;
import p684jg.C35147f;
import p693js.C35189c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceCallManager extends CallManager implements SensorEventListener {

    /* renamed from: C0 */
    public static final long f28364C0 = 60000;

    /* renamed from: P0 */
    public static final long f28365P0 = 58000;

    /* renamed from: W */
    public static final String f28366W = "VoiceCallManager";

    /* renamed from: X */
    public static int f28367X = 242;

    /* renamed from: Y */
    public static volatile VoiceCallManager f28368Y;

    /* renamed from: Z */
    public static PowerManager.WakeLock f28369Z;

    /* renamed from: a0 */
    public static Object f28370a0;

    /* renamed from: b0 */
    public static Object f28371b0;

    /* renamed from: c0 */
    public static boolean f28372c0;

    /* renamed from: A */
    public Thread f28373A;

    /* renamed from: B */
    public PhoneStateListener f28374B;

    /* renamed from: C */
    public BluetoothConnectionReceiver f28375C;

    /* renamed from: D */
    public long f28376D;

    /* renamed from: E */
    public boolean f28377E;

    /* renamed from: F */
    public boolean f28378F;

    /* renamed from: G */
    public Runnable f28379G;

    /* renamed from: H */
    public boolean f28380H;

    /* renamed from: I */
    public String f28381I;

    /* renamed from: J */
    public SdkType f28382J;

    /* renamed from: K */
    public String f28383K;

    /* renamed from: L */
    public String f28384L;

    /* renamed from: M */
    public String f28385M;

    /* renamed from: N */
    public InterfaceC33052d f28386N;

    /* renamed from: O */
    public BroadcastReceiver f28387O;

    /* renamed from: P */
    public SimpleDateFormat f28388P;

    /* renamed from: Q */
    public WindowManager f28389Q;

    /* renamed from: R */
    public WindowManager.LayoutParams f28390R;

    /* renamed from: S */
    public FloatVoiceCallView f28391S;

    /* renamed from: T */
    public boolean f28392T;

    /* renamed from: U */
    public volatile boolean f28393U;

    /* renamed from: V */
    public EaseCallType f28394V;

    /* renamed from: k */
    public String f28395k;

    /* renamed from: l */
    public boolean f28396l;

    /* renamed from: m */
    public boolean f28397m;

    /* renamed from: n */
    public boolean f28398n;

    /* renamed from: o */
    public boolean f28399o;

    /* renamed from: p */
    public int f28400p;

    /* renamed from: q */
    public boolean f28401q;

    /* renamed from: r */
    public Handler f28402r;

    /* renamed from: s */
    public NotificationManager f28403s;

    /* renamed from: t */
    public ContactPersonInfo f28404t;

    /* renamed from: u */
    public Timer f28405u;

    /* renamed from: v */
    public long f28406v;

    /* renamed from: w */
    public String f28407w;

    /* renamed from: x */
    public boolean f28408x;

    /* renamed from: y */
    public SensorManager f28409y;

    /* renamed from: z */
    public Sensor f28410z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class BluetoothConnectionReceiver extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$BluetoothConnectionReceiver$a */
        public class RunnableC8667a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC8667a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (VoiceCallManager.this.f28408x) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                AudioManager audioManager = VoiceCallManager.this.f28215g;
                if (audioManager != null) {
                    audioManager.setMode(3);
                    VoiceCallManager.this.f28215g.startBluetoothSco();
                    VoiceCallManager.this.f28215g.setBluetoothScoOn(true);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public BluetoothConnectionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AudioManager audioManager;
            if (!"android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                    intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    return;
                }
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", -1);
            if (intExtra == 2) {
                if (VoiceCallManager.this.f28402r != null) {
                    VoiceCallManager.this.f28402r.postDelayed(new RunnableC8667a(), 1000L);
                }
            } else {
                if (intExtra != 0 || (audioManager = VoiceCallManager.this.f28215g) == null || audioManager.isSpeakerphoneOn()) {
                    return;
                }
                VoiceCallManager voiceCallManager = VoiceCallManager.this;
                CallManager.CallingState callingState = voiceCallManager.f28212d;
                if (callingState == CallManager.CallingState.CONNECTING || callingState == CallManager.CallingState.CONNECTED) {
                    if (voiceCallManager.f28210b) {
                        voiceCallManager.f28215g.setMode(0);
                    } else {
                        voiceCallManager.f28215g.setMode(3);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$a */
    public class C8668a extends TimerTask {
        public C8668a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            EventBus.getDefault().post(new C32538a(VoiceCallManager.this.m32850J()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$b */
    public class ViewOnClickListenerC8669b implements View.OnClickListener {
        public ViewOnClickListenerC8669b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (VoiceCallManager.this.f28209a != null) {
                Intent intent = new Intent(VoiceCallManager.this.f28209a, (Class<?>) VoiceCallActivity.class);
                intent.addFlags(268435456);
                VoiceCallManager.this.f28209a.startActivity(intent);
            }
            if (VoiceCallManager.this.f28389Q != null && VoiceCallManager.this.f28391S != null) {
                VoiceCallManager.this.f28389Q.removeView(VoiceCallManager.this.f28391S);
            }
            VoiceCallManager.this.f28391S = null;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$c */
    public class RunnableC8670c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8670c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VoiceCallManager.this.f28212d = CallManager.CallingState.FINISH;
            EventBus.getDefault().post(new C32585x0(VoiceCallManager.this.f28212d));
            VoiceCallManager.m32808A0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$d */
    public class C8671d implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ C33350c f28413a;

        /* renamed from: b */
        public final /* synthetic */ EMConversation f28414b;

        /* renamed from: c */
        public final /* synthetic */ EMMessage f28415c;

        public C8671d(final C33350c val$event, final EMConversation val$conversation, final EMMessage val$message) {
            this.f28413a = val$event;
            this.f28414b = val$conversation;
            this.f28415c = val$message;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", "Invite call error " + code + ", " + error);
            EMConversation eMConversation = this.f28414b;
            if (eMConversation != null) {
                eMConversation.removeMessage(this.f28415c.getMsgId());
            }
            InterfaceC33052d interfaceC33052d = VoiceCallManager.this.f28386N;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32901e(EaseCallKit.EaseCallError.IM_ERROR, code, error);
            }
            C33350c c33350c = this.f28413a;
            EaseCallAction easeCallAction = c33350c.f127907a;
            if (easeCallAction == EaseCallAction.CALL_CANCEL) {
                VoiceCallManager.this.m32842E();
            } else if (easeCallAction == EaseCallAction.CALL_CONFIRM_CALLEE && !TextUtils.equals(((C33352e) c33350c).f127917i, C33632b.f128484r)) {
                VoiceCallManager.this.m32842E();
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            VoiceCallManager voiceCallManager;
            InterfaceC33052d interfaceC33052d;
            C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "success callAction = " + this.f28413a.f127907a);
            this.f28414b.removeMessage(this.f28415c.getMsgId());
            C33350c c33350c = this.f28413a;
            EaseCallAction easeCallAction = c33350c.f127907a;
            if (easeCallAction == EaseCallAction.CALL_CANCEL) {
                VoiceCallManager.this.m32842E();
                if (((C33351d) this.f28413a).f127915i) {
                    VoiceCallManager voiceCallManager2 = VoiceCallManager.this;
                    InterfaceC33052d interfaceC33052d2 = voiceCallManager2.f28386N;
                    if (interfaceC33052d2 != null) {
                        interfaceC33052d2.mo32903g(voiceCallManager2.f28394V, voiceCallManager2.f28381I, EaseCallEndReason.EaseCallEndReasonCancel, 0L);
                        return;
                    }
                    return;
                }
                VoiceCallManager voiceCallManager3 = VoiceCallManager.this;
                InterfaceC33052d interfaceC33052d3 = voiceCallManager3.f28386N;
                if (interfaceC33052d3 != null) {
                    interfaceC33052d3.mo32903g(voiceCallManager3.f28394V, voiceCallManager3.f28381I, EaseCallEndReason.EaseCallEndReasonRemoteNoResponse, 0L);
                    return;
                }
                return;
            }
            if (easeCallAction == EaseCallAction.CALL_CONFIRM_CALLEE) {
                if (!TextUtils.equals(((C33352e) c33350c).f127917i, C33632b.f128484r)) {
                    VoiceCallManager.this.m32842E();
                    if (TextUtils.equals(((C33352e) this.f28413a).f127917i, C33632b.f128485s) && (interfaceC33052d = (voiceCallManager = VoiceCallManager.this).f28386N) != null) {
                        interfaceC33052d.mo32903g(voiceCallManager.f28394V, voiceCallManager.f28381I, EaseCallEndReason.EaseCallEndReasonRefuse, 0L);
                        return;
                    }
                    return;
                }
                return;
            }
            EaseCallAction easeCallAction2 = EaseCallAction.CALL_ANSWER;
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$e */
    public class C8672e implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMConversation f28417a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f28418b;

        public C8672e(final EMConversation val$conversation, final EMMessage val$message) {
            this.f28417a = val$conversation;
            this.f28418b = val$message;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", "Invite call error " + code + ", " + error);
            InterfaceC33052d interfaceC33052d = VoiceCallManager.this.f28386N;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32901e(EaseCallKit.EaseCallError.IM_ERROR, code, error);
                VoiceCallManager.this.f28386N.mo32898b();
            }
            this.f28417a.removeMessage(this.f28418b.getMsgId());
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "Invite call success");
            InterfaceC33052d interfaceC33052d = VoiceCallManager.this.f28386N;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32898b();
            }
            this.f28417a.removeMessage(this.f28418b.getMsgId());
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$g */
    public class C8674g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f28421a;

        public C8674g(final String val$username) {
            this.f28421a = val$username;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws IllegalStateException {
            List list = (List) obj;
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (TextUtils.equals(contactPersonInfo.getUid(), this.f28421a)) {
                        VoiceCallManager.this.f28404t = contactPersonInfo;
                        break;
                    }
                }
            }
            if (VoiceCallManager.this.f28404t == null) {
                C6335d.m22919d().m23008u().mo22954v("获取用户信息失败");
                C6518a.m23606k(VoiceCallManager.this.f28209a, "获取用户信息失败，请稍后重试").m23623s();
                VoiceCallManager.this.m32843F();
            }
            EventBus.getDefault().post(new C32583w0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$h */
    public class RunnableC8675h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8675h() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            VoiceCallManager.this.m32868T();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$i */
    public class C8676i implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ boolean f28423a;

        /* renamed from: b */
        public final /* synthetic */ SdkType f28424b;

        public C8676i(final boolean val$autoInvite, final SdkType val$sdkType) {
            this.f28423a = val$autoInvite;
            this.f28424b = val$sdkType;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response == null || !response.m160417g() || response.m160413a() == null) {
                C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "获取token失败1");
                VoiceCallManager.this.m32841D("获取token失败");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(response.m160413a()).getJSONObject("msg");
                VoiceCallManager.this.f28383K = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f37005y);
                VoiceCallManager.this.f28384L = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f37006z);
                VoiceCallManager.this.f28385M = jSONObject.optString(CmdMeetRtcBroadcastScreenActivity.f36993C);
                if (this.f28423a) {
                    VoiceCallManager voiceCallManager = VoiceCallManager.this;
                    voiceCallManager.m32851J0(this.f28424b, EaseCallType.SINGLE_VOICE_CALL, voiceCallManager.f28381I);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22906d("VoiceCallManager", "获取token失败.", e11);
                VoiceCallManager.this.m32841D("获取token失败");
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22906d("VoiceCallManager", "....error......", t11);
            VoiceCallManager.this.m32841D("获取token失败");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$j */
    public class C8677j implements InterfaceC33052d {
        public C8677j() {
        }

        /* renamed from: h */
        public final void m32904h(EaseCallEndReason reason) throws IllegalStateException {
            VoiceCallManager.this.m32838B0();
            VoiceCallManager voiceCallManager = VoiceCallManager.this;
            if (voiceCallManager.f28212d == CallManager.CallingState.IN_CALL) {
                voiceCallManager.f28212d = CallManager.CallingState.DISCONNNECTED;
                VoiceCallManager.this.m32869W(m32905i(reason));
            } else {
                voiceCallManager.f28212d = CallManager.CallingState.OFFLINE;
                voiceCallManager.m32870X("对方已取消");
            }
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "endCall..");
            if (LessonOnlineManager.m41792q5()) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "fxa CALL_STATE_IDLE2");
                LessonOnlineManager.m41729V3().m41942P2(0);
            }
            EventBus.getDefault().post(new C32585x0(VoiceCallManager.this.f28212d));
            VoiceCallManager.this.m32843F();
        }

        /* renamed from: i */
        public final String m32905i(EaseCallEndReason reason) {
            if (reason == EaseCallEndReason.EaseCallEndReasonRemoteExceptionCancel) {
                return "通话中断 " + VoiceCallManager.this.m32850J();
            }
            return "通话时长 " + VoiceCallManager.this.m32850J();
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: a */
        public void mo32897a(String channelName, String userName, int uid, InterfaceC33055g callback) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onRemoteUserJoinChannel..........");
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: b */
        public void mo32898b() {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onInViteCallMessageSent..........");
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: c */
        public void mo32899c(Context context, String[] users, JSONObject ext) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onInviteUsers..........");
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: d */
        public void mo32900d(String userId, String channelName, String agoraAppId, InterfaceC33053e callback) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onGenerateToken..........");
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: e */
        public void mo32901e(EaseCallKit.EaseCallError type, int errorCode, String description) {
            C6335d.m22919d().m23008u().mo22954v("onCallError..........errorCode = " + errorCode + "; type = " + type + " ; description = " + description);
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: f */
        public void mo32902f(SdkType sdkType, EaseCallType callType, String userId, JSONObject ext) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onReceivedCall..........");
        }

        @Override // p576ff.InterfaceC33052d
        /* renamed from: g */
        public void mo32903g(EaseCallType callType, String channelName, EaseCallEndReason reason, long callTime) throws IllegalStateException {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.........." + reason);
            if (reason == EaseCallEndReason.EaseCallEndReasonRemoteExceptionCancel) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.对方异常中断.");
                m32904h(reason);
                return;
            }
            if (reason == EaseCallEndReason.EaseCallEndReasonRefuse) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.对方拒绝接听.");
                m32904h(reason);
                return;
            }
            if (reason == EaseCallEndReason.EaseCallEndReasonBusy) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.忙线中.");
                VoiceCallManager voiceCallManager = VoiceCallManager.this;
                voiceCallManager.f28212d = CallManager.CallingState.BUSY;
                voiceCallManager.m32887s0();
                VoiceCallManager.this.m32843F();
                return;
            }
            if (reason == EaseCallEndReason.EaseCallEndReasonRemoteCancel) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.对方取消通话.");
                m32904h(reason);
            } else if (reason == EaseCallEndReason.EaseCallEndReasonHangup) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.正常挂断.");
                m32904h(reason);
            } else if (reason == EaseCallEndReason.EaseCallEndReasonHandleOnOtherDevice) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onEndCallWithReason.其他设备处理.");
                m32904h(reason);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$k */
    public class RunnableC8678k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8678k() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C32551g0(0, 8));
            VoiceCallManager.this.m32888t0();
            VoiceCallManager voiceCallManager = VoiceCallManager.this;
            voiceCallManager.f28212d = CallManager.CallingState.IN_CALL;
            voiceCallManager.m32550a();
            EventBus.getDefault().post(new C32579u0());
            EventBus.getDefault().post(new C32585x0(VoiceCallManager.this.f28212d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$l */
    public class C8679l extends Thread {
        public C8679l() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(20000L);
            if (isInterrupted()) {
                return;
            }
            CallManager.CallingState callingState = VoiceCallManager.this.f28212d;
            CallManager.CallingState callingState2 = CallManager.CallingState.IN_CALL;
            if (callingState == callingState2) {
                return;
            }
            EventBus.getDefault().post(new C32551g0(C8207R.string.call_not_answer, 0));
            SystemClock.sleep(15000L);
            if (isInterrupted() || VoiceCallManager.this.f28212d == callingState2) {
                return;
            }
            EventBus.getDefault().post(new C32551g0(0, 8));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$m */
    public class C8680m extends PhoneStateListener {
        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            if (state != 2) {
                return;
            }
            VoiceCallManager.this.m32890v0();
        }

        public C8680m() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$n */
    public class C8681n extends BroadcastReceiver {
        public C8681n() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MediaPlayer mediaPlayer;
            String action = intent.getAction();
            action.getClass();
            if (action.equals("android.intent.action.HEADSET_PLUG") && (mediaPlayer = VoiceCallManager.this.f28216h) != null && mediaPlayer.isPlaying() && SystemClock.uptimeMillis() - VoiceCallManager.this.f28376D >= C23470c.f86893b) {
                int intExtra = intent.getIntExtra("state", 0);
                AudioManager audioManager = VoiceCallManager.this.f28215g;
                if (audioManager != null) {
                    if (intExtra == 1) {
                        audioManager.setSpeakerphoneOn(false);
                    } else if (intExtra == 0) {
                        audioManager.setSpeakerphoneOn(true);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$o */
    public class RunnableC8682o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8682o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatMessageTip chatMessageTip = new ChatMessageTip();
            chatMessageTip.setType(7);
            VoiceCallManager.m32817c0(chatMessageTip, VoiceCallManager.this.f28211c);
            C6518a.m23606k(VoiceCallManager.this.f28209a, "通话结束").m23623s();
            VoiceCallManager.m32810E0(VoiceCallManager.this.f28211c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: D0 */
    public static void m32809D0() {
        f28370a0 = null;
        f28371b0 = null;
        f28372c0 = false;
    }

    /* renamed from: U */
    public static void m32813U(EMMessage emMessage) {
        m32814V(emMessage, false);
    }

    /* renamed from: F */
    public void m32843F() throws IllegalStateException {
        PhoneStateListener phoneStateListener;
        this.f28380H = false;
        m32858N0();
        if (f28368Y == null || f28368Y != this) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "VoiceCALL finish instance != this");
        }
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "VoiceCALL finish");
        this.f28381I = "";
        EaseCallKit.m34361v().m34366E(this.f28386N);
        C8819a.m34389e().m34390c();
        C8819a.m34389e().m34399m();
        C8820b.m34408k().m34411j();
        C8820b.m34408k().m34418r();
        this.f28382J = SdkType.RONGKE;
        try {
            this.f28377E = true;
            this.f28402r.removeCallbacks(this.f28379G);
            Thread thread = this.f28373A;
            if (thread != null && !thread.isInterrupted()) {
                this.f28373A.interrupt();
            }
            if (C22794t.m91462c()) {
                this.f28215g.setBluetoothScoOn(false);
                this.f28215g.stopBluetoothSco();
            }
            mo32554e();
            Timer timer = this.f28405u;
            if (timer != null) {
                timer.cancel();
            }
            this.f28409y.unregisterListener(this);
            NotificationManager notificationManager = this.f28403s;
            if (notificationManager != null) {
                notificationManager.cancel(f28367X);
            }
            try {
                FloatVoiceCallView floatVoiceCallView = this.f28391S;
                if (floatVoiceCallView != null) {
                    this.f28389Q.removeView(floatVoiceCallView);
                    this.f28391S = null;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b("VoiceCallManager", "error finish remove floatView", e11);
            }
            this.f28402r.postDelayed(new RunnableC8670c(), 1000L);
            if (!this.f28408x) {
                this.f28209a.unregisterReceiver(this.f28387O);
                m32891w0();
                this.f28408x = true;
            }
            PowerManager.WakeLock wakeLock = f28369Z;
            if (wakeLock != null && wakeLock.isHeld()) {
                f28369Z.release();
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.f28209a.getSystemService("phone");
            if (telephonyManager != null && (phoneStateListener = this.f28374B) != null) {
                telephonyManager.listen(phoneStateListener, 0);
            }
            this.f28215g.setMode(0);
            try {
                this.f28209a.unregisterReceiver(this.f28375C);
            } catch (Exception unused) {
            }
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22903b("VoiceCallManager", "error finish ", e12);
        }
    }

    /* renamed from: o0 */
    public void m32883o0(Context context) {
        m32884p0(context, false);
    }

    /* renamed from: z */
    public void m32895z() throws IllegalStateException {
        m32836A(0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.VoiceCallManager$f */
    public static /* synthetic */ class C8673f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28420a;

        static {
            int[] iArr = new int[EaseCallAction.values().length];
            f28420a = iArr;
            try {
                iArr[EaseCallAction.CALL_ALERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28420a[EaseCallAction.CALL_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28420a[EaseCallAction.CALL_ANSWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28420a[EaseCallAction.CALL_CONFIRM_RING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f28420a[EaseCallAction.CALL_CONFIRM_CALLEE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: A0 */
    public static void m32808A0() {
        synchronized (VoiceCallManager.class) {
            try {
                if (f28368Y != null) {
                    C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", "release manager = " + f28368Y);
                    f28368Y = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: E0 */
    public static void m32810E0(String to2) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28130w);
        eMCmdMessageBody.deliverOnlineOnly(true);
        eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: F0 */
    public static void m32811F0(String to2, String callSessionId) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28131x));
        eMMessageCreateSendMessage.setAttribute("callSessionId", callSessionId);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: L */
    public static VoiceCallManager m32812L(Context context) {
        synchronized (VoiceCallManager.class) {
            try {
                if (f28368Y == null) {
                    f28368Y = new VoiceCallManager(context);
                    C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", " release manager add = " + f28368Y);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f28368Y;
    }

    /* renamed from: V */
    public static void m32814V(EMMessage emMessage, boolean unread) {
        emMessage.setAttribute(C8560b.f28094c, true);
        C8717g0.m33239J0(emMessage, unread);
    }

    /* renamed from: b0 */
    public static void m32816b0(String msg, String to2) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody(msg));
        eMMessageCreateSendMessage.setTo(to2);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        m32813U(eMMessageCreateSendMessage);
    }

    /* renamed from: c0 */
    public static void m32817c0(ChatMessageTip tip, String username) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateReceiveMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(tip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(username);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.Chat);
        m32813U(eMMessageCreateReceiveMessage);
    }

    /* renamed from: i0 */
    public static boolean m32820i0() {
        return f28368Y != null;
    }

    /* renamed from: B */
    public void m32837B() {
        m32883o0(this.f28209a);
        if (C33328b.m135101a(this.f28209a)) {
            this.f28389Q = (WindowManager) this.f28209a.getSystemService("window");
            m32838B0();
            FloatVoiceCallView floatVoiceCallView = new FloatVoiceCallView(this.f28209a);
            this.f28391S = floatVoiceCallView;
            floatVoiceCallView.setOnClickListener(new ViewOnClickListenerC8669b());
            WindowManager.LayoutParams layoutParamsM31470e = ((AppApplication) this.f28209a).m31470e();
            this.f28390R = layoutParamsM31470e;
            layoutParamsM31470e.type = 2038;
            if (Build.VERSION.SDK_INT < 26) {
                layoutParamsM31470e.type = 2002;
            }
            layoutParamsM31470e.format = 1;
            layoutParamsM31470e.flags = 40;
            layoutParamsM31470e.gravity = 51;
            layoutParamsM31470e.x = C35147f.m139471n(this.f28209a, 76);
            this.f28390R.y = C35147f.m139472o(this.f28209a, 100, true);
            WindowManager.LayoutParams layoutParams = this.f28390R;
            layoutParams.width = -2;
            layoutParams.height = -2;
            this.f28389Q.addView(this.f28391S, layoutParams);
            if (this.f28406v > 0) {
                EventBus.getDefault().post(new C32538a(m32850J()));
            }
        }
    }

    /* renamed from: B0 */
    public void m32838B0() {
        WindowManager windowManager;
        try {
            FloatVoiceCallView floatVoiceCallView = this.f28391S;
            if (floatVoiceCallView == null || (windowManager = this.f28389Q) == null) {
                return;
            }
            windowManager.removeView(floatVoiceCallView);
        } catch (Exception unused) {
        }
    }

    /* renamed from: C */
    public void m32839C() throws IllegalStateException {
        this.f28212d = CallManager.CallingState.ERROR;
        EventBus.getDefault().post(new C32585x0(this.f28212d));
        m32843F();
    }

    /* renamed from: C0 */
    public void m32840C0() {
        Handler handler = this.f28402r;
        if (handler != null) {
            handler.removeCallbacks(this.f28379G);
        }
    }

    /* renamed from: E */
    public final void m32842E() {
        if (this.f28392T) {
            C8819a.m34389e().m34398l();
        }
        if (m32860O0()) {
            C8819a.m34389e().m34390c();
        } else {
            C8820b.m34408k().m34411j();
        }
    }

    /* renamed from: G */
    public final JSONObject m32844G() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devId", EaseCallKit.f29596s);
            jSONObject.put("device", "android");
            jSONObject.put(C32378c.f125370m, 314);
            jSONObject.put("clientVersion", "6.7.5");
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: H */
    public final JSONObject m32846H() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devId", EaseCallKit.f29596s);
            jSONObject.put("device", "android");
            jSONObject.put(C32378c.f125370m, 314);
            jSONObject.put("clientVersion", "6.7.5");
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: I */
    public long m32848I() {
        if (this.f28406v == 0) {
            this.f28406v = System.currentTimeMillis();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f28406v;
        if (jCurrentTimeMillis > 1000) {
            return jCurrentTimeMillis;
        }
        return 1000L;
    }

    /* renamed from: K */
    public String m32852K(long callTime) {
        String str = this.f28388P.format(Long.valueOf(callTime));
        int i11 = (int) (((callTime / 1000) / 60) / 60);
        if (i11 <= 0) {
            return str;
        }
        String str2 = i11 + "";
        if (i11 < 10) {
            str2 = "0" + i11;
        }
        return str2 + Constants.COLON_SEPARATOR + str;
    }

    /* renamed from: K0 */
    public void m32853K0(CallManager.CallingState state) {
        this.f28212d = state;
        m32550a();
        EventBus.getDefault().post(new C32585x0(this.f28212d));
    }

    /* renamed from: M */
    public ContactPersonInfo m32855M() {
        return this.f28404t;
    }

    /* renamed from: M0 */
    public final void m32856M0() {
        Timer timer = this.f28405u;
        if (timer != null) {
            timer.cancel();
        }
        this.f28406v = System.currentTimeMillis();
        Timer timer2 = new Timer();
        this.f28405u = timer2;
        timer2.schedule(new C8668a(), 0L, 1000L);
    }

    /* renamed from: N */
    public String m32857N() {
        ContactPersonInfo contactPersonInfo = this.f28404t;
        if (contactPersonInfo != null) {
            return contactPersonInfo.getPic();
        }
        return null;
    }

    /* renamed from: N0 */
    public void m32858N0() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f28216h;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        C10024k0.m38263b();
    }

    /* renamed from: O */
    public void m32859O(SdkType sdkType, String channel, boolean autoInvite) {
        this.f28381I = channel;
        C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "username = " + this.f28211c + " channel = " + channel);
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168556S(AccountManager.m97946E().m97969F().getPuid(), channel).mo160392i(new C8676i(autoInvite, sdkType));
    }

    /* renamed from: P */
    public String m32861P() {
        ContactPersonInfo contactPersonInfo = this.f28404t;
        String showName = contactPersonInfo != null ? contactPersonInfo.getShowName(this.f28209a) : null;
        return TextUtils.isEmpty(showName) ? this.f28211c : showName;
    }

    /* renamed from: P0 */
    public final void m32862P0(SdkType sdkType) {
        this.f28382J = sdkType;
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "toCall..." + this.f28211c);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ContactPersonInfo contactPersonInfo = this.f28404t;
        String str = puid + "_" + (contactPersonInfo != null ? contactPersonInfo.getPuid() : "");
        EaseCallKit.m34361v().m34372K(this.f28382J, EaseCallType.SINGLE_VOICE_CALL, this.f28211c, null);
        m32859O(sdkType, str, true);
        m32864Q0();
        m32863Q(f28365P0);
    }

    /* renamed from: Q */
    public final void m32863Q(long time) {
        Handler handler = this.f28402r;
        if (handler != null) {
            handler.postDelayed(this.f28379G, time);
        }
    }

    /* renamed from: Q0 */
    public final void m32864Q0() {
        C8679l c8679l = new C8679l();
        this.f28373A = c8679l;
        c8679l.start();
    }

    /* renamed from: R */
    public void m32865R() {
        if (this.f28218j) {
            m32550a();
        } else {
            m32555f();
        }
        EventBus.getDefault().post(new C32585x0(this.f28212d));
    }

    /* renamed from: R0 */
    public void m32866R0() {
        if (this.f28397m) {
            try {
                AudioManager audioManager = this.f28215g;
                if (audioManager != null) {
                    audioManager.setMicrophoneMute(false);
                    this.f28397m = false;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } else {
            try {
                AudioManager audioManager2 = this.f28215g;
                if (audioManager2 != null) {
                    audioManager2.setMicrophoneMute(true);
                    this.f28397m = true;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        EventBus.getDefault().post(new C32585x0(this.f28212d));
    }

    /* renamed from: X */
    public final void m32870X(String msg) {
        m32871Y(msg, InsertMessageType.INSERT_TYPE_DEFAULT);
    }

    /* renamed from: Y */
    public final void m32871Y(String msg, InsertMessageType type) {
        if (C8717g0.m33278g1(this.f28211c, EaseCallKit.m34361v().m34375n())) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "insertReceiveMessage is repeat");
            return;
        }
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        eMMessageCreateReceiveMessage.setAttribute("callSessionId", EaseCallKit.m34361v().m34375n());
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "INSERT CLL_ID = " + EaseCallKit.m34361v().m34375n());
        eMMessageCreateReceiveMessage.addBody(new EMTextMessageBody(msg));
        eMMessageCreateReceiveMessage.setFrom(this.f28211c);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.Chat);
        m32813U(eMMessageCreateReceiveMessage);
    }

    /* renamed from: d0 */
    public final void m32873d0(String msg) {
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(msg);
        m32817c0(chatMessageTip, this.f28211c);
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void dealEvent(final C33350c event) {
        if (event != null) {
            C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "dealEvent event = " + event.f127907a);
            int i11 = C8673f.f28420a[event.f127907a.ordinal()];
            if (i11 == 1) {
                C33348a c33348a = (C33348a) event;
                C33353f c33353f = new C33353f();
                this.f28392T = true;
                C8819a.m34389e().m34395i(false, this.f28381I, this.f28383K, this.f28384L);
                if (!TextUtils.equals(c33348a.f127912f, EaseCallKit.m34361v().m34375n()) || EaseCallKit.m34361v().m34378q() == EaseCallState.CALL_ANSWERED) {
                    c33353f.f127909c = c33348a.f127909c;
                    c33353f.f127918i = Boolean.FALSE;
                    m32845G0(c33353f);
                } else {
                    c33353f.f127909c = c33348a.f127909c;
                    c33353f.f127918i = Boolean.TRUE;
                    m32845G0(c33353f);
                }
                this.f28393U = true;
                return;
            }
            if (i11 == 2) {
                C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "CALL_CANCEL 对方取消发起通话..");
                InterfaceC33052d interfaceC33052d = this.f28386N;
                if (interfaceC33052d != null) {
                    interfaceC33052d.mo32903g(this.f28394V, this.f28381I, EaseCallEndReason.EaseCallEndReasonRemoteCancel, 0L);
                    return;
                }
                return;
            }
            if (i11 != 3) {
                if (i11 != 5) {
                    return;
                }
                C33352e c33352e = (C33352e) event;
                String str = c33352e.f127909c;
                String str2 = c33352e.f127917i;
                if (TextUtils.equals(str, EaseCallKit.f29596s)) {
                    if (TextUtils.equals(str2, C33632b.f128484r)) {
                        EaseCallKit.m34361v().m34370I(EaseCallState.CALL_ANSWERED);
                        return;
                    } else {
                        if (TextUtils.equals(str2, C33632b.f128485s)) {
                            m32842E();
                            return;
                        }
                        return;
                    }
                }
                C6518a.m23606k(this.f28209a, TextUtils.equals(str2, C33632b.f128484r) ? "已经在其他设备接听" : TextUtils.equals(str2, C33632b.f128485s) ? "已经在其他设备拒绝" : null).m23623s();
                m32842E();
                InterfaceC33052d interfaceC33052d2 = this.f28386N;
                if (interfaceC33052d2 != null) {
                    interfaceC33052d2.mo32903g(this.f28394V, this.f28381I, EaseCallEndReason.EaseCallEndReasonHandleOnOtherDevice, 0L);
                    return;
                }
                return;
            }
            C33349b c33349b = (C33349b) event;
            this.f28382J = SdkType.getfrom(c33349b.f127906k);
            C33352e c33352e2 = new C33352e();
            boolean z11 = c33349b.f127905j;
            c33352e2.f127909c = c33349b.f127909c;
            c33352e2.f127908b = c33349b.f127908b;
            c33352e2.f127917i = c33349b.f127904i;
            C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "CALL_ANSWER result = " + c33349b.f127904i);
            if (TextUtils.equals(c33349b.f127904i, C33632b.f128483q)) {
                if (this.f28393U) {
                    C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "CALL_ANSWER mConfirm_ring..");
                    m32845G0(c33352e2);
                    return;
                } else {
                    InterfaceC33052d interfaceC33052d3 = this.f28386N;
                    if (interfaceC33052d3 != null) {
                        interfaceC33052d3.mo32903g(this.f28394V, this.f28381I, EaseCallEndReason.EaseCallEndReasonBusy, 0L);
                        return;
                    }
                    return;
                }
            }
            if (!TextUtils.equals(c33349b.f127904i, C33632b.f128484r)) {
                if (TextUtils.equals(c33349b.f127904i, C33632b.f128485s)) {
                    m32845G0(c33352e2);
                    return;
                }
                return;
            }
            C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "CALL_ANSWER 被叫方 接听..");
            EaseCallKit.m34361v().m34370I(EaseCallState.CALL_ANSWERED);
            m32878j0(false);
            m32845G0(c33352e2);
            if (z11) {
                EaseCallKit.m34361v().m34371J(EaseCallType.SINGLE_VOICE_CALL);
            }
        }
    }

    /* renamed from: e0 */
    public boolean m32874e0() {
        return this.f28396l;
    }

    /* renamed from: f0 */
    public boolean m32875f0() {
        return this.f28401q;
    }

    /* renamed from: g0 */
    public boolean m32876g0() {
        return this.f28218j;
    }

    /* renamed from: h0 */
    public boolean m32877h0() {
        return this.f28397m;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        float f11 = event.values[0];
    }

    /* renamed from: p0 */
    public void m32884p0(Context context, boolean invite) {
        Notification notificationBuild = new NotificationCompat.Builder(context, NotificationChannelInfo.CHANNEL_VOICE_CALL.getChannelId()).setSmallIcon(C8207R.drawable.item_chat_voice).setTicker("显示通知").setContentTitle(invite ? String.format("收到%s的语音聊天邀请", m32861P()) : "正在语音电话").setContentText("").setContentIntent(PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) VoiceCallActivity.class), 0)).setWhen(System.currentTimeMillis()).setOngoing(false).setAutoCancel(true).build();
        notificationBuild.flags = 32;
        NotificationManager notificationManager = this.f28403s;
        if (notificationManager != null) {
            notificationManager.notify(f28367X, notificationBuild);
        }
    }

    /* renamed from: r0 */
    public void m32886r0() {
        FloatVoiceCallView floatVoiceCallView = this.f28391S;
        if (floatVoiceCallView != null) {
            WindowManager windowManager = this.f28389Q;
            if (windowManager != null) {
                windowManager.removeView(floatVoiceCallView);
            }
            this.f28391S = null;
        }
        NotificationManager notificationManager = this.f28403s;
        if (notificationManager != null) {
            notificationManager.cancel(f28367X);
        }
    }

    /* renamed from: s0 */
    public final void m32887s0() {
        m32869W("对方忙线中");
        C6518a.m23605j(this.f28209a, C8207R.string.the_other_is_busy).m23623s();
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28126s);
        eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
        eMMessageCreateSendMessage.setTo(this.f28211c);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMCmdMessageBody.deliverOnlineOnly(true);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: u0 */
    public void m32889u0(SdkType sdkType) {
        if (this.f28380H) {
            C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", "Vioce is Use return");
        } else {
            this.f28382J = sdkType;
            mo32553d();
        }
    }

    /* renamed from: z0 */
    public final void m32896z0() {
        this.f28374B = new C8680m();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f28209a.getSystemService("phone");
            if (telephonyManager != null) {
                telephonyManager.listen(this.f28374B, 32);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public VoiceCallManager(Context mContext) {
        super(mContext);
        this.f28401q = false;
        this.f28402r = new Handler(Looper.getMainLooper());
        this.f28376D = 0L;
        this.f28377E = false;
        this.f28379G = new RunnableC8675h();
        this.f28382J = SdkType.RONGKE;
        this.f28386N = new C8677j();
        this.f28387O = new C8681n();
        this.f28388P = new SimpleDateFormat("mm:ss");
        this.f28389Q = null;
        this.f28390R = null;
        this.f28391S = null;
        this.f28392T = false;
        this.f28393U = false;
        this.f28394V = EaseCallType.SINGLE_VOICE_CALL;
        SensorManager sensorManager = (SensorManager) mContext.getSystemService(C30777bt.f117979ac);
        this.f28409y = sensorManager;
        if (sensorManager != null) {
            this.f28410z = sensorManager.getDefaultSensor(8);
        }
    }

    /* renamed from: Z */
    public static void m32815Z(String msg, String from, boolean unread) {
        if (TextUtils.equals(EMClient.getInstance().getCurrentUser(), from)) {
            return;
        }
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        eMMessageCreateReceiveMessage.addBody(new EMTextMessageBody(msg));
        eMMessageCreateReceiveMessage.setFrom(from);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.Chat);
        m32814V(eMMessageCreateReceiveMessage, unread);
    }

    /* renamed from: h */
    public static /* synthetic */ void m32818h(VoiceCallManager voiceCallManager) throws IllegalStateException {
        voiceCallManager.getClass();
        EventBus.getDefault().post(new C32585x0(voiceCallManager.f28212d));
        voiceCallManager.m32843F();
    }

    /* renamed from: A */
    public final void m32836A(final int i11) throws IllegalStateException {
        CallManager.CallingState callingState;
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "answerCall..i = " + i11);
        CallManager.CallingState callingState2 = this.f28212d;
        CallManager.CallingState callingState3 = CallManager.CallingState.CANCED;
        if (callingState2 != callingState3 && callingState2 != (callingState = CallManager.CallingState.DISCONNNECTED)) {
            if (this.f28210b) {
                try {
                    C33349b c33349b = new C33349b();
                    c33349b.f127906k = EaseCallKit.m34361v().m34385y().code;
                    c33349b.f127904i = C33632b.f128484r;
                    c33349b.f127912f = EaseCallKit.m34361v().m34375n();
                    c33349b.f127908b = EaseCallKit.m34361v().m34381t();
                    c33349b.f127909c = EaseCallKit.f29596s;
                    c33349b.f127910d = m32844G();
                    m32845G0(c33349b);
                    this.f28212d = CallManager.CallingState.ANSWERING;
                    EventBus.getDefault().post(new C32585x0(this.f28212d));
                    if (m32860O0()) {
                        m32880l0();
                    } else {
                        m32879k0();
                        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "answerCall..else");
                    }
                    this.f28396l = true;
                    m32888t0();
                    if (LessonOnlineManager.m41792q5()) {
                        C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "fxa CALL_STATE_OFFHOOK");
                        CallManager.CallingState callingState4 = this.f28212d;
                        if (callingState4 != callingState3 && callingState4 != callingState) {
                            LessonOnlineManager.m41729V3().m41942P2(2);
                            return;
                        }
                        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "fxa answerCall..but already canceled 2,CALL_STATE_IDLE");
                        m32845G0(new C33351d());
                        LessonOnlineManager.m41729V3().m41942P2(0);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    m32556g(0);
                    if (i11 > 4) {
                        m32839C();
                        return;
                    }
                    this.f28212d = CallManager.CallingState.ANSWERING;
                    EventBus.getDefault().post(new C32585x0(this.f28212d));
                    Handler handler = this.f28402r;
                    if (handler != null) {
                        handler.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.x3
                            @Override // java.lang.Runnable
                            public final void run() throws IllegalStateException {
                                this.f29507a.m32836A(i11 + 1);
                            }
                        }, 1000L);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "answerCall..but already canceled");
        m32845G0(new C33351d());
        if (LessonOnlineManager.m41792q5()) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "answerCall..but already canceled,CALL_STATE_IDLE");
            LessonOnlineManager.m41729V3().m41942P2(0);
        }
    }

    /* renamed from: D */
    public void m32841D(final String errorMsg) {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "errorRTC..." + errorMsg);
        this.f28402r.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.y3
            @Override // java.lang.Runnable
            public final void run() {
                C6518a.m23606k(this.f29527a.f28209a, errorMsg + "，请稍后重试").m23623s();
            }
        });
        m32867S();
    }

    /* renamed from: G0 */
    public void m32845G0(C33350c event) {
        Object obj;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sendCmdMsg = ");
        if (event == null) {
            obj = "";
        } else {
            obj = event.f127907a;
        }
        sb2.append(obj);
        abstractC6346oM23008u.mo22909i("VoiceCallManager", sb2.toString());
        String str = this.f28211c;
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody("rtcCall");
        eMMessageCreateSendMessage.setTo(str);
        eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
        if (event.f127907a.equals(EaseCallAction.CALL_CANCEL)) {
            eMCmdMessageBody.deliverOnlineOnly(false);
        } else {
            eMCmdMessageBody.deliverOnlineOnly(true);
        }
        eMMessageCreateSendMessage.setAttribute(C33632b.f128467a, event.f127907a.state);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128473g, EaseCallKit.f29596s);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128477k, EaseCallKit.m34361v().m34375n());
        eMMessageCreateSendMessage.setAttribute(C33632b.f128478l, System.currentTimeMillis());
        eMMessageCreateSendMessage.setAttribute(C33632b.f128479m, C33632b.f128482p);
        EaseCallAction easeCallAction = event.f127907a;
        if (easeCallAction == EaseCallAction.CALL_CONFIRM_RING) {
            C33353f c33353f = (C33353f) event;
            eMMessageCreateSendMessage.setAttribute(C33632b.f128480n, c33353f.f127918i.booleanValue());
            eMMessageCreateSendMessage.setAttribute(C33632b.f128474h, c33353f.f127909c);
        } else if (easeCallAction == EaseCallAction.CALL_CONFIRM_CALLEE) {
            C33352e c33352e = (C33352e) event;
            eMMessageCreateSendMessage.setAttribute(C33632b.f128481o, c33352e.f127917i);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128474h, c33352e.f127909c);
        } else if (easeCallAction == EaseCallAction.CALL_ANSWER) {
            C33349b c33349b = (C33349b) event;
            eMMessageCreateSendMessage.setAttribute(C33632b.f128481o, c33349b.f127904i);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128474h, c33349b.f127909c);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128473g, c33349b.f127908b);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128475i, c33349b.f127905j);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128470d, c33349b.f127906k);
            JSONObject jSONObject = event.f127910d;
            if (jSONObject != null) {
                eMMessageCreateSendMessage.setAttribute(C33632b.f128471e, jSONObject);
            }
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str, EMConversation.EMConversationType.Chat, true);
        EMLog.m113212i("VoiceCallManager", "createIfNotExists sendCmdMsg = " + str);
        eMMessageCreateSendMessage.setMessageStatusCallback(new C8671d(event, conversation, eMMessageCreateSendMessage));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: H0 */
    public void m32847H0(String uid, String channelId) {
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(channelId)) {
            C6335d.m22919d().mo22909i("VoiceCallManager", "sendCmdMsg 2args...");
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
            EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28079P);
            eMMessageCreateSendMessage.setTo(uid);
            eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
            try {
                eMMessageCreateSendMessage.setAttribute("data", new JSONObject("{\"channelId\":\"" + channelId + "\",\"reason\":\"0\"}"));
                EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                return;
            } catch (Exception e11) {
                C6335d.m22919d().mo22911w("VoiceCallManager", "sendCmdMsg 2args ex=" + e11);
                return;
            }
        }
        C6335d.m22919d().mo22911w("VoiceCallManager", "sendCmdMsg 2args is empty,return");
    }

    /* renamed from: I0 */
    public void m32849I0() {
        C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "sendHangUpMsg");
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setTo(this.f28211c);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody("rtcCall"));
        eMMessageCreateSendMessage.setAttribute(C33632b.f128477k, EaseCallKit.m34361v().m34375n());
        eMMessageCreateSendMessage.setAttribute(C33632b.f128467a, EaseCallAction.CALL_END.state);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128469c, this.f28394V.code);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128470d, this.f28382J.code);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128479m, C33632b.f128482p);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128473g, EaseCallKit.f29596s);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128478l, System.currentTimeMillis());
        eMMessageCreateSendMessage.setAttribute(C33632b.f128481o, C33632b.f128485s);
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: J */
    public String m32850J() {
        return m32852K(m32848I());
    }

    /* renamed from: J0 */
    public void m32851J0(SdkType sdkType, EaseCallType callType, String channelName) {
        C6335d.m22919d().m23008u().mo22905d("VoiceCallManager", "sendInviteeMsg... channelName = " + channelName);
        this.f28393U = false;
        EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage(String.format("来自%s的语音聊天邀请", AccountManager.m97946E().m97969F().getName()), this.f28211c);
        eMMessageCreateTxtSendMessage.setAttribute(C8560b.f28094c, true);
        eMMessageCreateTxtSendMessage.setAttribute(C10256w.f34825d, true);
        eMMessageCreateTxtSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128467a, EaseCallAction.CALL_INVITE.state);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128468b, channelName);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128469c, callType.code);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128470d, sdkType.code);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128473g, EaseCallKit.f29596s);
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128472f, m32846H());
        JSONObject jSONObjectM34383w = EaseCallKit.m34361v().m34383w();
        if (jSONObjectM34383w != null) {
            eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128486t, jSONObjectM34383w);
        } else {
            try {
                eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128486t, new JSONObject());
            } catch (Exception e11) {
                e11.getStackTrace();
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("isRtcCall", Boolean.TRUE);
            jSONObject.putOpt("callType", Integer.valueOf(callType.code));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        eMMessageCreateTxtSendMessage.setAttribute("em_apns_ext", jSONObject);
        if (EaseCallKit.m34361v().m34375n() == null) {
            EaseCallKit.m34361v().m34368G(UUID.randomUUID().toString());
        }
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128477k, EaseCallKit.m34361v().m34375n());
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128478l, System.currentTimeMillis());
        eMMessageCreateTxtSendMessage.setAttribute(C33632b.f128479m, C33632b.f128482p);
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.f28211c, EMConversation.EMConversationType.Chat, true);
        EMLog.m113212i("VoiceCallManager", "createIfNotExists sendInviteeMsg = " + this.f28211c);
        eMMessageCreateTxtSendMessage.setMessageStatusCallback(new C8672e(conversation, eMMessageCreateTxtSendMessage));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateTxtSendMessage);
    }

    /* renamed from: L0 */
    public void m32854L0(String username, boolean isInComingCall, ContactPersonInfo personInfo) {
        this.f28214f = UUID.randomUUID().toString();
        this.f28211c = username;
        this.f28210b = isInComingCall;
        if (personInfo == null) {
            m32881m0(username);
        } else {
            this.f28404t = personInfo;
        }
    }

    /* renamed from: O0 */
    public boolean m32860O0() {
        boolean z11;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("supportRTC = ");
        SdkType sdkType = this.f28382J;
        SdkType sdkType2 = SdkType.AGORA;
        if (sdkType == sdkType2) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        abstractC6346oM23008u.mo22909i("VoiceCallManager", sb2.toString());
        if (this.f28382J != sdkType2) {
            return false;
        }
        return true;
    }

    /* renamed from: S */
    public void m32867S() {
        String string;
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "hangupCall.." + this.f28212d);
        Timer timer = this.f28405u;
        if (timer != null) {
            timer.cancel();
        }
        m32858N0();
        m32838B0();
        if (LessonOnlineManager.m41792q5()) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "fxa CALL_STATE_IDLE1");
            LessonOnlineManager.m41729V3().m41942P2(0);
        }
        this.f28401q = true;
        if (this.f28212d == CallManager.CallingState.IN_CALL) {
            this.f28212d = CallManager.CallingState.DISCONNNECTED;
            m32869W("通话时长 " + m32850J());
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "CallEnd..");
        } else {
            if (!this.f28398n && !this.f28399o) {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "CallCancel..");
                m32811F0(this.f28211c, EaseCallKit.m34361v().m34375n());
            }
            this.f28212d = CallManager.CallingState.CANCED;
            m32845G0(new C33351d());
            if (!this.f28398n || this.f28399o) {
                Context context = this.f28209a;
                if (context != null) {
                    string = context.getString(C8207R.string.chat_phone_invate_cancle);
                } else {
                    string = "已取消";
                }
                m32869W(string);
            }
        }
        Handler handler = this.f28402r;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.w3
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    VoiceCallManager.m32818h(this.f29497a);
                }
            });
        }
    }

    /* renamed from: T */
    public void m32868T() throws IllegalStateException {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "hangupCallWhenNoResponse..");
        m32858N0();
        this.f28401q = true;
        if (m32552c()) {
            try {
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "hangupCallWhenNoResponse..endCall");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f28212d = CallManager.CallingState.BEREFUESD;
            m32871Y("对方已取消", InsertMessageType.INSERT_TYPE_CANCEL_TIMEOUT);
        } else {
            Context context = this.f28209a;
            C6518a.m23606k(context, context.getString(C8207R.string.connection_timeout)).m23623s();
            try {
                m32845G0(new C33351d());
                m32811F0(this.f28211c, EaseCallKit.m34361v().m34375n());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            this.f28212d = CallManager.CallingState.TIMEOUT;
            if (!this.f28398n || this.f28399o) {
                m32869W("对方无应答");
            }
        }
        EventBus.getDefault().post(new C32585x0(this.f28212d));
        m32843F();
    }

    /* renamed from: W */
    public final void m32869W(String msg) {
        if (m32552c()) {
            m32870X(msg);
        } else {
            m32872a0(msg);
        }
    }

    /* renamed from: a0 */
    public final void m32872a0(String msg) {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "insertSendMessage = " + msg);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody(msg));
        eMMessageCreateSendMessage.setTo(this.f28211c);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        m32813U(eMMessageCreateSendMessage);
    }

    @Override // com.chaoxing.mobile.chat.manager.CallManager
    /* renamed from: d */
    public void mo32553d() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.mo32553d();
        EventBus.getDefault().register(this);
        if (this.f28380H) {
            C6335d.m22919d().m23008u().mo22907e("VoiceCallManager", "Vioce is Use return");
            return;
        }
        this.f28380H = true;
        if (f28369Z == null) {
            f28369Z = ((PowerManager) this.f28209a.getSystemService("power")).newWakeLock(32, "chaoxing:onCalling");
        }
        PowerManager.WakeLock wakeLock = f28369Z;
        if (wakeLock != null && !wakeLock.isHeld()) {
            f28369Z.acquire();
        }
        this.f28406v = 0L;
        SensorManager sensorManager = this.f28409y;
        if (sensorManager != null) {
            sensorManager.registerListener(this, this.f28410z, 3);
        }
        m32893y();
        this.f28403s = (NotificationManager) this.f28209a.getSystemService("notification");
        this.f28375C = new BluetoothConnectionReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        Context context = this.f28209a;
        if (context != null) {
            context.registerReceiver(this.f28375C, intentFilter, C41380a.m167629a(context), null);
        }
        m32550a();
        m32882n0();
        this.f28216h = new MediaPlayer();
        try {
            this.f28216h.setDataSource(this.f28209a, Uri.parse("android.resource://" + this.f28209a.getPackageName() + "/" + C8207R.raw.call_ring));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m32892x0();
        this.f28407w = UUID.randomUUID().toString();
        if (this.f28209a != null) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "do start VoiceCallActivity " + this.f28382J);
            IntentFilter intentFilter2 = new IntentFilter("android.intent.action.HEADSET_PLUG");
            Context context2 = this.f28209a;
            context2.registerReceiver(this.f28387O, intentFilter2, C41380a.m167629a(context2), null);
            m32896z0();
            if (this.f28210b) {
                m32884p0(this.f28209a, true);
            }
            Intent intent = new Intent(this.f28209a, (Class<?>) VoiceCallActivity.class);
            intent.addFlags(268435456);
            this.f28209a.startActivity(intent);
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.CallManager
    /* renamed from: e */
    public void mo32554e() throws IllegalStateException {
        super.mo32554e();
        EventBus.getDefault().unregister(this);
        this.f28393U = false;
        this.f28392T = false;
        NotificationManager notificationManager = this.f28403s;
        if (notificationManager != null) {
            notificationManager.cancel(f28367X);
        }
    }

    /* renamed from: j0 */
    public void m32878j0(boolean autoInvite) {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "joinChannelAndInvite...mEngine");
        if (m32860O0()) {
            if (this.f28392T) {
                return;
            }
            C8819a.m34389e().m34395i(autoInvite, this.f28381I, this.f28383K, this.f28384L);
        } else {
            if (this.f28392T) {
                C8819a.m34389e().m34398l();
            }
            C8820b.m34408k().m34415o(autoInvite, this.f28381I, this.f28385M);
        }
    }

    /* renamed from: k0 */
    public void m32879k0() {
        C8820b.m34408k().m34414n(this.f28381I, this.f28385M);
    }

    /* renamed from: l0 */
    public void m32880l0() {
        C8819a.m34389e().m34394h(this.f28381I, this.f28383K, this.f28384L);
    }

    /* renamed from: m0 */
    public final void m32881m0(String username) {
        if (!TextUtils.isEmpty(username)) {
            try {
                ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f28209a).m139874Q(username);
                this.f28404t = contactPersonInfoM139874Q;
                if (contactPersonInfoM139874Q == null) {
                    HashSet hashSet = new HashSet();
                    hashSet.add(username);
                    C24197p.m98584k(this.f28209a).m98591p("VoiceCallManager", hashSet, new C8674g(username));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: n0 */
    public final void m32882n0() {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "makeVoiceCall.. isInComingCall = " + this.f28210b);
        if (!this.f28210b) {
            m32862P0(SdkType.RONGKE);
        } else {
            m32863Q(60000L);
        }
    }

    /* renamed from: q0 */
    public void m32885q0() {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onAcceptedCall");
        m32840C0();
        Handler handler = this.f28402r;
        if (handler != null) {
            handler.removeCallbacks(this.f28379G);
        }
        Thread thread = this.f28373A;
        if (thread != null && !thread.isInterrupted()) {
            this.f28373A.interrupt();
        }
        Handler handler2 = this.f28402r;
        if (handler2 != null) {
            handler2.post(new RunnableC8678k());
        }
    }

    /* renamed from: t0 */
    public final void m32888t0() throws IllegalStateException {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onCallConnected..");
        m32858N0();
        C10024k0.m38267f();
        m32856M0();
        m32838B0();
    }

    /* renamed from: v0 */
    public final void m32890v0() {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "onTelCalling...");
        CallManager.CallingState callingState = this.f28212d;
        if (callingState != CallManager.CallingState.CONNECTING && callingState != CallManager.CallingState.CONNECTED) {
            if (callingState == CallManager.CallingState.IN_CALL) {
                m32867S();
                Handler handler = this.f28402r;
                if (handler != null) {
                    handler.postDelayed(new RunnableC8682o(), 100L);
                    return;
                }
                return;
            }
            return;
        }
        m32867S();
    }

    /* renamed from: w0 */
    public void m32891w0() {
        C41966a.m169945b().m169949e();
    }

    /* renamed from: x0 */
    public void m32892x0() throws IllegalStateException, IOException {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "playRingtone");
        if (C22794t.m91463d()) {
            C22794t.m91468i();
        } else {
            AudioManager audioManager = this.f28215g;
            if (audioManager != null) {
                if (!this.f28210b) {
                    audioManager.setMode(3);
                } else {
                    audioManager.setMode(0);
                }
                this.f28215g.setSpeakerphoneOn(false);
            }
        }
        try {
            if (!this.f28216h.isPlaying()) {
                this.f28216h.setAudioStreamType(3);
                this.f28216h.setLooping(true);
                this.f28216h.prepare();
                this.f28216h.start();
                this.f28376D = SystemClock.uptimeMillis();
                C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "playRingtone isPlaying");
            }
            if (this.f28210b) {
                C10024k0.m38262a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e("playRingtone e = ", (String) null, e11);
        }
    }

    /* renamed from: y */
    public final void m32893y() {
        EaseCallKit.m34361v().m34369H(this.f28386N);
    }

    /* renamed from: y0 */
    public void m32894y0() throws IllegalStateException {
        C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "refuseCall...");
        if (this.f28216h != null) {
            m32858N0();
        }
        this.f28401q = true;
        try {
            C33349b c33349b = new C33349b();
            c33349b.f127904i = C33632b.f128485s;
            c33349b.f127912f = EaseCallKit.m34361v().m34375n();
            c33349b.f127908b = EaseCallKit.m34361v().m34381t();
            c33349b.f127909c = EaseCallKit.f29596s;
            m32845G0(c33349b);
            this.f28212d = CallManager.CallingState.REFUESD;
            m32869W("已拒绝");
            EventBus.getDefault().post(new C32585x0(this.f28212d));
        } catch (Exception e11) {
            e11.printStackTrace();
            m32556g(0);
            m32839C();
        }
        if (LessonOnlineManager.m41792q5()) {
            C6335d.m22919d().m23008u().mo22909i("VoiceCallManager", "fxa CALL_STATE_IDLE3");
            LessonOnlineManager.m41729V3().m41942P2(0);
        }
        m32843F();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
