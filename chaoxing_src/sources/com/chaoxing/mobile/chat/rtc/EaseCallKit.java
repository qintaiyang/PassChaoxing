package com.chaoxing.mobile.chat.rtc;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.base.SdkType;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallAction;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallState;
import com.chaoxing.mobile.util.C22769g0;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import gf.C33348a;
import gf.C33349b;
import gf.C33350c;
import gf.C33351d;
import gf.C33352e;
import gf.C33354g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p576ff.C33049a;
import p576ff.C33050b;
import p576ff.InterfaceC33052d;
import p625hf.C33631a;
import p625hf.C33632b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EaseCallKit {

    /* renamed from: q */
    public static final String f29594q = "EaseCallKit";

    /* renamed from: r */
    public static EaseCallKit f29595r = null;

    /* renamed from: s */
    public static String f29596s = "android_";

    /* renamed from: t */
    public static boolean f29597t = true;

    /* renamed from: f */
    public String f29603f;

    /* renamed from: g */
    public String f29604g;

    /* renamed from: h */
    public String f29605h;

    /* renamed from: n */
    public InterfaceC33052d f29611n;

    /* renamed from: p */
    public C33050b f29613p;

    /* renamed from: a */
    public boolean f29598a = false;

    /* renamed from: b */
    public Context f29599b = null;

    /* renamed from: c */
    public EaseCallType f29600c = EaseCallType.SINGLE_VOICE_CALL;

    /* renamed from: d */
    public SdkType f29601d = SdkType.RONGKE;

    /* renamed from: e */
    public EaseCallState f29602e = EaseCallState.CALL_IDLE;

    /* renamed from: i */
    public String f29606i = null;

    /* renamed from: j */
    public JSONObject f29607j = null;

    /* renamed from: k */
    public C33049a f29608k = new C33049a();

    /* renamed from: l */
    public HandlerC8818c f29609l = new HandlerC8818c(this, null);

    /* renamed from: m */
    public Map<String, C33049a> f29610m = new HashMap();

    /* renamed from: o */
    public ArrayList<String> f29612o = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EaseCallError {
        PROCESS_ERROR,
        RTC_ERROR,
        IM_ERROR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.rtc.EaseCallKit$a */
    public class C8816a implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMConversation f29614a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f29615b;

        public C8816a(final EMConversation val$conversation, final EMMessage val$message) {
            this.f29614a = val$conversation;
            this.f29615b = val$message;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22907e(EaseCallKit.f29594q, "sendCmdMsg error " + code + ", " + error);
            this.f29614a.removeMessage(this.f29615b.getMsgId());
            if (EaseCallKit.this.f29611n != null) {
                EaseCallKit.this.f29611n.mo32901e(EaseCallError.IM_ERROR, code, error);
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(EaseCallKit.f29594q, "sendCmdMsg success");
            this.f29614a.removeMessage(this.f29615b.getMsgId());
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.rtc.EaseCallKit$c */
    public class HandlerC8818c extends Handler {
        private final int MSG_START_ACTIVITY;
        private String fromCallId;
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ EaseCallKit this$0;

        private HandlerC8818c(final EaseCallKit this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.MSG_START_ACTIVITY = 1;
        }

        public void stopTime() {
            removeMessages(1);
        }

        public void startSendEvent(String fromCallId) {
            this.fromCallId = fromCallId;
            sendEmptyMessageDelayed(1, 500L);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HandlerC8818c(EaseCallKit easeCallKit, C8816a c8816a) {
            this(easeCallKit);
            this.nbsHandler = new NBSRunnableInspect();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                if (!this.this$0.f29610m.containsKey(this.fromCallId)) {
                    C6335d.m22919d().m23008u().mo22935D("RTC邀请 已失效");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                this.this$0.f29609l.stopTime();
                String strM135979h = C33631a.m135979h(this.this$0.f29604g);
                if (this.this$0.f29600c == EaseCallType.SINGLE_VOICE_CALL) {
                    C6335d.m22919d().m23008u().mo22935D("语音邀请 callState == " + this.this$0.f29602e);
                    VoiceCallManager.m32808A0();
                    VoiceCallManager voiceCallManagerM32812L = VoiceCallManager.m32812L(C8104e.m30969l().m30979m());
                    voiceCallManagerM32812L.m32854L0(strM135979h, true, null);
                    voiceCallManagerM32812L.m32889u0(this.this$0.f29601d);
                    voiceCallManagerM32812L.m32859O(this.this$0.f29601d, this.this$0.f29603f, false);
                    boolean unused = EaseCallKit.f29597t = true;
                }
                if (this.this$0.f29611n != null) {
                    this.this$0.f29611n.mo32902f(this.this$0.f29601d, this.this$0.f29600c, this.this$0.f29604g, this.this$0.f29607j);
                }
            }
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: B */
    public synchronized boolean m34363B(Context context, C33050b config) {
        if (this.f29598a) {
            return true;
        }
        this.f29599b = context;
        if (!m34365D(context)) {
            C6335d.m22919d().m23008u().mo22907e(f29594q, "enter the service process!");
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f29594q, "init");
        f29596s += C33631a.m135973b();
        C33050b c33050b = new C33050b();
        this.f29613p = c33050b;
        c33050b.m134294g(config.m134288a());
        this.f29613p.m134300m(config.m134292e());
        this.f29613p.m134296i(config.m134290c());
        this.f29613p.m134295h(config.m134289b());
        this.f29613p.m134298k(config.m134291d());
        this.f29613p.m134297j(config.m134293f());
        this.f29598a = true;
        return true;
    }

    /* renamed from: E */
    public void m34366E(InterfaceC33052d listener) {
        this.f29611n = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CALL_PROCESS_ERROR {
        CALL_STATE_ERROR(0),
        CALL_TYPE_ERROR(1),
        CALL_PARAM_ERROR(2),
        CALL_RECEIVE_ERROR(3);

        public int code;

        CALL_PROCESS_ERROR(int code) {
            this.code = code;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.rtc.EaseCallKit$b */
    public static /* synthetic */ class C8817b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29617a;

        static {
            int[] iArr = new int[EaseCallAction.values().length];
            f29617a = iArr;
            try {
                iArr[EaseCallAction.CALL_INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29617a[EaseCallAction.CALL_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29617a[EaseCallAction.CALL_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29617a[EaseCallAction.CALL_ALERT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29617a[EaseCallAction.CALL_CONFIRM_RING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29617a[EaseCallAction.CALL_CONFIRM_CALLEE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29617a[EaseCallAction.CALL_ANSWER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: v */
    public static EaseCallKit m34361v() {
        if (f29595r == null) {
            synchronized (EaseCallKit.class) {
                try {
                    if (f29595r == null) {
                        f29595r = new EaseCallKit();
                    }
                } finally {
                }
            }
        }
        return f29595r;
    }

    /* renamed from: A */
    public void m34362A(EMMessage message) {
        JSONObject jSONObjectAttribute;
        EaseCallType easeCallType;
        String stringAttribute = message.getStringAttribute(C33632b.f128479m, "");
        if (!TextUtils.equals(stringAttribute, C33632b.f128482p) || TextUtils.equals(message.getFrom(), EMClient.getInstance().getCurrentUser())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f29594q, "Receive msg:" + message.getMsgId() + " from:" + message.getFrom() + "  messageType:" + stringAttribute);
        String stringAttribute2 = message.getStringAttribute(C33632b.f128467a, "");
        String stringAttribute3 = message.getStringAttribute(C33632b.f128473g, "");
        String stringAttribute4 = message.getStringAttribute(C33632b.f128477k, "");
        String from = message.getFrom();
        String stringAttribute5 = message.getStringAttribute(C33632b.f128468b, "");
        try {
            jSONObjectAttribute = message.getJSONObjectAttribute(C33632b.f128486t);
        } catch (HyphenateException e11) {
            e11.printStackTrace();
            jSONObjectAttribute = null;
        }
        if (stringAttribute2 == null || stringAttribute3 == null || stringAttribute4 == null || from == null || stringAttribute5 == null) {
            InterfaceC33052d interfaceC33052d = this.f29611n;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32901e(EaseCallError.PROCESS_ERROR, CALL_PROCESS_ERROR.CALL_RECEIVE_ERROR.code, "receive message error");
                return;
            }
            return;
        }
        if (C8817b.f29617a[EaseCallAction.getfrom(stringAttribute2).ordinal()] != 1) {
            return;
        }
        int intAttribute = message.getIntAttribute(C33632b.f128470d, 0);
        SdkType sdkType = SdkType.getfrom(intAttribute);
        EaseCallType easeCallType2 = EaseCallType.getfrom(message.getIntAttribute(C33632b.f128469c, 0));
        if (this.f29602e == EaseCallState.CALL_IDLE && !C22769g0.m91345a(C8104e.m30969l().m30979m())) {
            this.f29608k.m134282k(stringAttribute3);
            this.f29608k.m134280i(stringAttribute4);
            this.f29608k.m134281j(easeCallType2);
            this.f29608k.m134287p(sdkType);
            this.f29608k.m134283l(stringAttribute5);
            this.f29608k.m134284m(true);
            this.f29608k.m134286o(from);
            this.f29608k.m134285n(jSONObjectAttribute);
            this.f29603f = stringAttribute5;
            this.f29610m.put(stringAttribute4, this.f29608k);
            C33350c c33348a = new C33348a();
            c33348a.f127908b = stringAttribute3;
            c33348a.f127912f = stringAttribute4;
            try {
                VoiceCallManager.f28370a0 = message.getJSONObjectAttribute(C33632b.f128472f);
                C6335d.m22919d().m23008u().mo22909i(f29594q, "fxa sCallerInfo init:" + VoiceCallManager.f28370a0);
            } catch (Exception unused) {
            }
            m34367F(c33348a, from);
            C6335d.m22919d().m23008u().mo22909i(f29594q, "收到邀请 = " + intAttribute);
        } else if (TextUtils.equals(stringAttribute4, this.f29606i) && TextUtils.equals(from, this.f29604g) && easeCallType2 == (easeCallType = EaseCallType.SINGLE_VOICE_CALL) && this.f29600c == easeCallType) {
            C33354g c33354g = new C33354g();
            c33354g.f127912f = stringAttribute4;
            c33354g.f127919i = easeCallType2;
            EventBus.getDefault().post(c33354g);
        } else {
            C33349b c33349b = new C33349b();
            c33349b.f127904i = C33632b.f128483q;
            c33349b.f127908b = stringAttribute3;
            c33349b.f127912f = stringAttribute4;
            m34367F(c33349b, from);
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(from, EMConversation.EMConversationType.Chat, true);
        EMLog.m113212i(f29594q, "createIfNotExists 本地删除语音邀请文字 = " + from);
        if (conversation != null) {
            conversation.removeMessage(message.getMsgId());
        }
    }

    /* renamed from: C */
    public final boolean m34364C(Activity mActivity) {
        return mActivity == null || mActivity.isFinishing() || mActivity.isDestroyed();
    }

    /* renamed from: G */
    public void m34368G(String callID) {
        this.f29606i = callID;
    }

    /* renamed from: H */
    public void m34369H(InterfaceC33052d listener) {
        this.f29611n = listener;
    }

    /* renamed from: I */
    public void m34370I(EaseCallState callState) {
        this.f29602e = callState;
    }

    /* renamed from: J */
    public void m34371J(EaseCallType callType) {
        this.f29600c = callType;
    }

    /* renamed from: K */
    public void m34372K(final SdkType sdkType, final EaseCallType type, final String user, final Map<String, Object> ext) {
        if (this.f29602e != EaseCallState.CALL_IDLE) {
            InterfaceC33052d interfaceC33052d = this.f29611n;
            if (interfaceC33052d != null) {
                interfaceC33052d.mo32901e(EaseCallError.PROCESS_ERROR, CALL_PROCESS_ERROR.CALL_STATE_ERROR.code, "current state is busy");
                return;
            }
            return;
        }
        if (user != null && user.length() == 0) {
            InterfaceC33052d interfaceC33052d2 = this.f29611n;
            if (interfaceC33052d2 != null) {
                interfaceC33052d2.mo32901e(EaseCallError.PROCESS_ERROR, CALL_PROCESS_ERROR.CALL_PARAM_ERROR.code, "user is null");
                return;
            }
            return;
        }
        this.f29600c = type;
        this.f29601d = sdkType;
        this.f29602e = EaseCallState.CALL_OUTGOING;
        this.f29604g = user;
        if (ext != null) {
            this.f29607j = C33631a.m135972a(ext);
        }
        f29597t = false;
    }

    /* renamed from: a */
    public void m34373a() {
        this.f29612o.clear();
    }

    /* renamed from: m */
    public Context m34374m() {
        return this.f29599b;
    }

    /* renamed from: n */
    public String m34375n() {
        return this.f29606i;
    }

    /* renamed from: o */
    public C33050b m34376o() {
        return this.f29613p;
    }

    /* renamed from: p */
    public InterfaceC33052d m34377p() {
        return this.f29611n;
    }

    /* renamed from: q */
    public EaseCallState m34378q() {
        return this.f29602e;
    }

    /* renamed from: r */
    public EaseCallType m34379r() {
        return this.f29600c;
    }

    /* renamed from: s */
    public String m34380s() {
        return this.f29603f;
    }

    /* renamed from: t */
    public String m34381t() {
        return this.f29605h;
    }

    /* renamed from: u */
    public String m34382u() {
        return this.f29604g;
    }

    /* renamed from: w */
    public JSONObject m34383w() {
        return this.f29607j;
    }

    /* renamed from: x */
    public ArrayList<String> m34384x() {
        return this.f29612o;
    }

    /* renamed from: y */
    public SdkType m34385y() {
        return this.f29601d;
    }

    /* renamed from: z */
    public void m34386z(EMMessage message) {
        String stringAttribute = message.getStringAttribute(C33632b.f128479m, "");
        if (!TextUtils.equals(stringAttribute, C33632b.f128482p) || TextUtils.equals(message.getFrom(), EMClient.getInstance().getCurrentUser())) {
            return;
        }
        String stringAttribute2 = message.getStringAttribute(C33632b.f128467a, "");
        String stringAttribute3 = message.getStringAttribute(C33632b.f128473g, "");
        String stringAttribute4 = message.getStringAttribute(C33632b.f128477k, "");
        String from = message.getFrom();
        message.getStringAttribute(C33632b.f128468b, "");
        EaseCallAction easeCallAction = EaseCallAction.getfrom(stringAttribute2);
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f29594q;
        abstractC6346oM23008u.mo22909i(str, "Receive cmdmsg:" + message.getMsgId() + " from:" + message.getFrom() + "  messageType:" + stringAttribute + "----- callAction = " + easeCallAction.state);
        switch (C8817b.f29617a[easeCallAction.ordinal()]) {
            case 2:
                VoiceCallManager.f28372c0 = true;
                C6335d.m22919d().m23008u().mo22909i(str, "fxa CALL_END sReceiveEndCallMsg true");
                break;
            case 3:
                EaseCallState easeCallState = this.f29602e;
                EaseCallState easeCallState2 = EaseCallState.CALL_IDLE;
                if (easeCallState != easeCallState2) {
                    C6335d.m22919d().m23008u().mo22909i(str, "----- CALL_CANCEL =  CallCancelEvent");
                    C33351d c33351d = new C33351d();
                    c33351d.f127908b = stringAttribute3;
                    c33351d.f127912f = stringAttribute4;
                    c33351d.f127914h = from;
                    if (TextUtils.equals(this.f29606i, stringAttribute4)) {
                        this.f29602e = easeCallState2;
                    }
                    this.f29610m.remove(stringAttribute4);
                    if (VoiceCallManager.m32820i0()) {
                        EventBus.getDefault().post(c33351d);
                        break;
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22909i(str, "----- CALL_CANCEL =  CALL_IDLE");
                    this.f29609l.stopTime();
                    this.f29610m.remove(stringAttribute4);
                    break;
                }
                break;
            case 4:
                String stringAttribute5 = message.getStringAttribute(C33632b.f128474h, "");
                C33348a c33348a = new C33348a();
                c33348a.f127912f = stringAttribute4;
                c33348a.f127909c = stringAttribute5;
                c33348a.f127914h = from;
                EventBus.getDefault().post(c33348a);
                break;
            case 5:
                String stringAttribute6 = message.getStringAttribute(C33632b.f128474h, "");
                boolean booleanAttribute = message.getBooleanAttribute(C33632b.f128480n, false);
                if (TextUtils.equals(stringAttribute6, f29596s)) {
                    this.f29609l.stopTime();
                    if (!booleanAttribute) {
                        this.f29610m.remove(stringAttribute4);
                        break;
                    } else if (this.f29602e != EaseCallState.CALL_IDLE) {
                        this.f29610m.remove(stringAttribute4);
                        this.f29609l.stopTime();
                        break;
                    } else {
                        this.f29602e = EaseCallState.CALL_ALERTING;
                        this.f29605h = stringAttribute3;
                        this.f29606i = stringAttribute4;
                        C33049a c33049a = this.f29610m.get(stringAttribute4);
                        if (c33049a != null) {
                            this.f29603f = c33049a.m134275d();
                            this.f29600c = c33049a.m134273b();
                            this.f29601d = c33049a.m134278g();
                            this.f29604g = c33049a.m134277f();
                            this.f29607j = c33049a.m134276e();
                        }
                        this.f29610m.clear();
                        this.f29610m.put(stringAttribute4, this.f29608k);
                        this.f29609l.startSendEvent(stringAttribute4);
                        break;
                    }
                }
                break;
            case 6:
                String stringAttribute7 = message.getStringAttribute(C33632b.f128481o, "");
                String stringAttribute8 = message.getStringAttribute(C33632b.f128474h, "");
                C33352e c33352e = new C33352e();
                c33352e.f127909c = stringAttribute8;
                c33352e.f127917i = stringAttribute7;
                c33352e.f127908b = stringAttribute3;
                c33352e.f127912f = stringAttribute4;
                c33352e.f127914h = from;
                EventBus.getDefault().post(c33352e);
                break;
            case 7:
                int intAttribute = message.getIntAttribute(C33632b.f128470d, 0);
                C6335d.m22919d().mo22909i(str, "收到被叫的回复消息 = " + intAttribute);
                String stringAttribute9 = message.getStringAttribute(C33632b.f128481o, "");
                if (TextUtils.equals(stringAttribute9, C33632b.f128484r)) {
                    try {
                        VoiceCallManager.f28371b0 = message.getJSONObjectAttribute(C33632b.f128471e);
                    } catch (Exception unused) {
                    }
                    C6335d.m22919d().mo22909i(f29594q, "fxa call accept by other,set callee info->" + VoiceCallManager.f28371b0);
                }
                String stringAttribute10 = message.getStringAttribute(C33632b.f128474h, "");
                boolean booleanAttribute2 = message.getBooleanAttribute(C33632b.f128475i, false);
                if (this.f29600c == EaseCallType.SINGLE_VOICE_CALL) {
                    if (!f29597t || TextUtils.equals(stringAttribute10, f29596s)) {
                        C33349b c33349b = new C33349b();
                        c33349b.f127904i = stringAttribute9;
                        c33349b.f127909c = stringAttribute10;
                        c33349b.f127908b = stringAttribute3;
                        c33349b.f127912f = stringAttribute4;
                        c33349b.f127914h = from;
                        c33349b.f127905j = booleanAttribute2;
                        c33349b.f127906k = intAttribute;
                        SdkType sdkType = SdkType.getfrom(intAttribute);
                        this.f29601d = sdkType;
                        this.f29608k.m134287p(sdkType);
                        EventBus.getDefault().post(c33349b);
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: D */
    public final boolean m34365D(Context context) {
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return TextUtils.equals(context.getApplicationInfo().packageName, runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    /* renamed from: F */
    public void m34367F(C33350c event, String username) {
        String str;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str2 = f29594q;
        if (("sendCmdMsg" + event) == null) {
            str = "";
        } else {
            str = event.f127907a.state;
        }
        abstractC6346oM23008u.mo22909i(str2, str);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setTo(username);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody("rtcCall"));
        eMMessageCreateSendMessage.setAttribute(C33632b.f128467a, event.f127907a.state);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128473g, event.f127908b);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128477k, event.f127912f);
        eMMessageCreateSendMessage.setAttribute(C33632b.f128478l, System.currentTimeMillis());
        eMMessageCreateSendMessage.setAttribute(C33632b.f128479m, C33632b.f128482p);
        EaseCallAction easeCallAction = event.f127907a;
        if (easeCallAction == EaseCallAction.CALL_ANSWER) {
            eMMessageCreateSendMessage.setAttribute(C33632b.f128474h, f29596s);
            eMMessageCreateSendMessage.setAttribute(C33632b.f128481o, ((C33349b) event).f127904i);
        } else if (easeCallAction == EaseCallAction.CALL_ALERT) {
            eMMessageCreateSendMessage.setAttribute(C33632b.f128474h, f29596s);
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(username, EMConversation.EMConversationType.Chat, true);
        EMLog.m113212i(str2, "createIfNotExists sendCmdMsg = " + username);
        eMMessageCreateSendMessage.setMessageStatusCallback(new C8816a(conversation, eMMessageCreateSendMessage));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }
}
