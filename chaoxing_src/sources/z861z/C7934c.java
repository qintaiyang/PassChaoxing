package z861z;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import j90.C6091a;
import java.util.ArrayList;
import m90.C6252a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import z102z.C7871d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z861z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7934c extends z895z {

    /* renamed from: p */
    public static int f24815p;

    /* renamed from: q */
    public static int f24816q;

    /* renamed from: a */
    private String f24817a;

    /* renamed from: b */
    private C7933b f24818b;

    /* renamed from: c */
    private InterfaceC7932a f24819c;

    /* renamed from: d */
    private ArrayList<byte[]> f24820d;

    /* renamed from: e */
    private int f24821e;

    /* renamed from: f */
    private int f24822f;

    /* renamed from: g */
    private boolean f24823g;

    /* renamed from: h */
    private boolean f24824h;

    /* renamed from: i */
    private int f24825i;

    /* renamed from: j */
    private final JSONObject f24826j;

    /* renamed from: k */
    private JSONArray f24827k;

    /* renamed from: l */
    private int f24828l;

    /* renamed from: m */
    private int f24829m;

    /* renamed from: n */
    private String f24830n;

    /* renamed from: o */
    private int f24831o;

    /* renamed from: a */
    public void m26283a(String str, InterfaceC7932a interfaceC7932a) {
        this.f24817a = str;
        this.f24819c = interfaceC7932a;
        if (str == null || TextUtils.isEmpty(str)) {
            exit(new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_PACKETS));
            return;
        }
        this.f24823g = getParam().m20756j("tts_spell_info", false);
        this.f24824h = getParam().m20756j("audio_info", this.f24824h);
        start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    /* renamed from: b */
    public void m26284b() throws Exception {
        C6091a.m20441a("SDKSessionBegin", null);
        int iSessionBegin = this.f24818b.sessionBegin(((z895z) this).mContext, null, this);
        if (iSessionBegin != 0) {
            int i9 = this.f24831o + 1;
            this.f24831o = i9;
            if (i9 > 40) {
                throw new SpeechError(iSessionBegin);
            }
            if (isRunning()) {
                sendMsg(1, z895z.z895z.b, false, 15);
                return;
            }
            return;
        }
        byte[] bytes = this.f24817a.getBytes(getTextEncoding());
        if (!"unicode".equals(getTextEncoding())) {
            this.f24818b.m26277a(bytes);
        } else if (Build.VERSION.SDK_INT >= 27) {
            byte[] bArr = new byte[bytes.length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            for (int i10 = 0; i10 < bytes.length / 2; i10++) {
                int i11 = i10 * 2;
                int i12 = i11 + 1;
                bArr[i12] = bytes[i11];
                bArr[i11] = bytes[i12];
            }
            this.f24818b.m26277a(bArr);
        } else {
            byte[] bArr2 = new byte[bytes.length - 2];
            System.arraycopy(bytes, 2, bArr2, 0, bytes.length - 2);
            this.f24818b.m26277a(bArr2);
        }
        setStatus(z895z.z235z.d);
        sendMsg(5);
        updateTimeoutMsg();
    }

    /* renamed from: c */
    public void m26285c() throws Exception {
        int i9;
        C6091a.m20441a("GetNotifyResult", null);
        if (this.f24818b.m26281e()) {
            DebugLog.LogD("tts msc get last audio");
            if (this.f24819c != null) {
                if (this.f24824h) {
                    this.f24826j.put("audio_len", this.f24825i);
                }
                JSONArray jSONArray = this.f24827k;
                if (jSONArray != null) {
                    this.f24826j.put("spell_info", jSONArray);
                    this.f24827k = null;
                }
                this.f24819c.mo26276a(this.f24820d, this.f24829m, this.f24822f, this.f24817a.length() - 1, this.f24826j.length() > 0 ? this.f24826j.toString() : null);
            }
            exit((SpeechError) null);
            return;
        }
        byte[] bArrM26278b = this.f24818b.m26278b();
        getSessionID();
        if (bArrM26278b == null || this.f24819c == null) {
            sendMsg(5, z895z.z895z.b, false, 10);
            return;
        }
        this.f24825i += bArrM26278b.length;
        int iM26279c = Build.VERSION.SDK_INT >= 27 ? (this.f24818b.m26279c() / 2) - 2 : (this.f24818b.m26279c() / 2) - 1;
        if (iM26279c < 0) {
            DebugLog.LogD("get audio index value error: " + iM26279c);
            iM26279c = 0;
        }
        if (this.f24823g) {
            String strM26280d = this.f24818b.m26280d();
            if (!TextUtils.isEmpty(strM26280d)) {
                if (this.f24827k == null) {
                    this.f24827k = new JSONArray();
                }
                this.f24827k.put(strM26280d);
            }
        }
        if (this.f24828l < 0 && (i9 = this.f24821e) != 0 && iM26279c != i9 && this.f24820d.size() > 0) {
            DebugLog.LogI("tts msc get audio beg=" + this.f24822f + ", end=" + this.f24821e);
            m26282a();
        }
        updateTimeoutMsg();
        this.f24821e = iM26279c;
        this.f24820d.add(bArrM26278b);
        if (this.f24828l >= 0) {
            m26282a();
        }
        sendMsg(5, z895z.z895z.b, false, 0);
    }

    public void cancel(boolean z9) {
        InterfaceC7932a interfaceC7932a;
        if (z9 && isRunning() && (interfaceC7932a = this.f24819c) != null) {
            interfaceC7932a.onCompleted(new SpeechError(20017));
        }
        super.cancel(z9);
    }

    public String getClientID() {
        return this.f24818b.getClientID();
    }

    public String getSessionID() {
        if (TextUtils.isEmpty(this.f24830n)) {
            this.f24830n = this.f24818b.getSessionID();
        }
        return this.f24830n;
    }

    public void onEnd(SpeechError speechError) {
        f24815p = this.f24818b.getIntValue("upflow");
        f24816q = this.f24818b.getIntValue("downflow");
        getSessionID();
        C6091a.m20441a("SessionEndBegin", null);
        if (this.f24819c == null) {
            this.f24818b.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f24818b.sessionEnd(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR + speechError.getErrorCode());
            DebugLog.LogD("QTts Error Code = " + speechError.getErrorCode());
        } else {
            this.f24818b.sessionEnd("success");
        }
        C6091a.m20441a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f24819c != null) {
            if (((z895z) this).mUserCancel) {
                DebugLog.LogD("MscSynthesizer#onCancel");
            } else {
                DebugLog.LogD("MscSynthesizer#onEnd");
                this.f24819c.onCompleted(speechError);
            }
        }
    }

    public void onMsgProcess(Message message) throws Exception {
        int i9 = message.what;
        if (i9 == 0) {
            proc_Msg_Start();
        } else if (i9 == 1) {
            m26284b();
        } else {
            if (i9 != 5) {
                return;
            }
            m26285c();
        }
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("tts msg start:" + System.currentTimeMillis());
        String strM20749c = getParam().m20749c("engine_type");
        boolean zM20756j = getParam().m20756j("net_check", true);
        if (("cloud".equals(strM20749c) || "distributed".equals(strM20749c)) && zM20756j) {
            C7871d.m25983b(((z895z) this).mContext);
        }
        sendMsg(1);
    }

    public C7934c(Context context, C6252a c6252a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f24817a = "";
        this.f24818b = null;
        this.f24819c = null;
        this.f24820d = null;
        this.f24821e = 0;
        this.f24822f = 0;
        this.f24823g = false;
        this.f24824h = false;
        this.f24825i = 0;
        this.f24826j = new JSONObject();
        this.f24827k = null;
        this.f24828l = -1;
        this.f24829m = 100;
        this.f24830n = null;
        this.f24831o = 0;
        this.f24818b = new C7933b();
        this.f24820d = new ArrayList<>();
        setParams(c6252a);
    }

    public String getTextEncoding() {
        return getParam().m20750d("text_encoding", "unicode");
    }

    public void onParseParam() {
        this.f24828l = getParam().m20747a("tts_buffer_time", this.f24828l);
        this.f24829m = getParam().m20747a("tts_proc_scale", this.f24829m);
        super.onParseParam();
    }

    /* renamed from: a */
    private void m26282a() throws JSONException, SpeechError {
        int i9 = this.f24829m;
        int iMin = Math.min(i9 - 1, (this.f24821e * i9) / this.f24817a.length());
        if (this.f24824h) {
            this.f24826j.put("audio_len", this.f24825i);
        }
        JSONArray jSONArray = this.f24827k;
        if (jSONArray != null) {
            this.f24826j.put("spell_info", jSONArray);
            this.f24827k = null;
        }
        this.f24819c.mo26276a(this.f24820d, iMin, this.f24822f, this.f24821e, this.f24826j.length() > 0 ? this.f24826j.toString() : null);
        this.f24820d = new ArrayList<>();
        this.f24822f = Math.min(this.f24821e + 1, this.f24817a.length() - 1);
    }
}
