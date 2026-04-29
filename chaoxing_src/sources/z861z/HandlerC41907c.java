package z861z;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import j90.C35111a;
import java.util.ArrayList;
import m90.C37700a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import z102z.C41831d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z861z.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HandlerC41907c extends z895z {

    /* renamed from: p */
    public static int f152107p;

    /* renamed from: q */
    public static int f152108q;

    /* renamed from: a */
    private String f152109a;

    /* renamed from: b */
    private C41906b f152110b;

    /* renamed from: c */
    private InterfaceC41905a f152111c;

    /* renamed from: d */
    private ArrayList<byte[]> f152112d;

    /* renamed from: e */
    private int f152113e;

    /* renamed from: f */
    private int f152114f;

    /* renamed from: g */
    private boolean f152115g;

    /* renamed from: h */
    private boolean f152116h;

    /* renamed from: i */
    private int f152117i;

    /* renamed from: j */
    private final JSONObject f152118j;

    /* renamed from: k */
    private JSONArray f152119k;

    /* renamed from: l */
    private int f152120l;

    /* renamed from: m */
    private int f152121m;

    /* renamed from: n */
    private String f152122n;

    /* renamed from: o */
    private int f152123o;

    /* renamed from: a */
    public void m169446a(String str, InterfaceC41905a interfaceC41905a) {
        this.f152109a = str;
        this.f152111c = interfaceC41905a;
        if (str == null || TextUtils.isEmpty(str)) {
            exit(new SpeechError(20009));
            return;
        }
        this.f152115g = getParam().m154847j(SpeechConstant.TTS_SPELL_INFO, false);
        this.f152116h = getParam().m154847j("audio_info", this.f152116h);
        start();
    }

    /* renamed from: b */
    public void m169447b() throws Exception {
        C35111a.m139290a("SDKSessionBegin", null);
        int iSessionBegin = this.f152110b.sessionBegin(this.mContext, null, this);
        if (iSessionBegin != 0) {
            int i11 = this.f152123o + 1;
            this.f152123o = i11;
            if (i11 > 40) {
                throw new SpeechError(iSessionBegin);
            }
            if (isRunning()) {
                sendMsg(1, z895z.EnumC42215z895z.normal, false, 15);
                return;
            }
            return;
        }
        byte[] bytes = this.f152109a.getBytes(getTextEncoding());
        if (!"unicode".equals(getTextEncoding())) {
            this.f152110b.m169440a(bytes);
        } else if (Build.VERSION.SDK_INT >= 27) {
            byte[] bArr = new byte[bytes.length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            for (int i12 = 0; i12 < bytes.length / 2; i12++) {
                int i13 = i12 * 2;
                int i14 = i13 + 1;
                bArr[i14] = bytes[i13];
                bArr[i13] = bytes[i14];
            }
            this.f152110b.m169440a(bArr);
        } else {
            byte[] bArr2 = new byte[bytes.length - 2];
            System.arraycopy(bytes, 2, bArr2, 0, bytes.length - 2);
            this.f152110b.m169440a(bArr2);
        }
        setStatus(z895z.z235z.waitresult);
        sendMsg(5);
        updateTimeoutMsg();
    }

    /* renamed from: c */
    public void m169448c() throws Exception {
        int i11;
        C35111a.m139290a("GetNotifyResult", null);
        if (this.f152110b.m169444e()) {
            DebugLog.LogD("tts msc get last audio");
            if (this.f152111c != null) {
                if (this.f152116h) {
                    this.f152118j.put("audio_len", this.f152117i);
                }
                JSONArray jSONArray = this.f152119k;
                if (jSONArray != null) {
                    this.f152118j.put("spell_info", jSONArray);
                    this.f152119k = null;
                }
                this.f152111c.mo169439a(this.f152112d, this.f152121m, this.f152114f, this.f152109a.length() - 1, this.f152118j.length() > 0 ? this.f152118j.toString() : null);
            }
            exit(null);
            return;
        }
        byte[] bArrM169441b = this.f152110b.m169441b();
        getSessionID();
        if (bArrM169441b == null || this.f152111c == null) {
            sendMsg(5, z895z.EnumC42215z895z.normal, false, 10);
            return;
        }
        this.f152117i += bArrM169441b.length;
        int iM169442c = Build.VERSION.SDK_INT >= 27 ? (this.f152110b.m169442c() / 2) - 2 : (this.f152110b.m169442c() / 2) - 1;
        if (iM169442c < 0) {
            DebugLog.LogD("get audio index value error: " + iM169442c);
            iM169442c = 0;
        }
        if (this.f152115g) {
            String strM169443d = this.f152110b.m169443d();
            if (!TextUtils.isEmpty(strM169443d)) {
                if (this.f152119k == null) {
                    this.f152119k = new JSONArray();
                }
                this.f152119k.put(strM169443d);
            }
        }
        if (this.f152120l < 0 && (i11 = this.f152113e) != 0 && iM169442c != i11 && this.f152112d.size() > 0) {
            DebugLog.LogI("tts msc get audio beg=" + this.f152114f + ", end=" + this.f152113e);
            m169445a();
        }
        updateTimeoutMsg();
        this.f152113e = iM169442c;
        this.f152112d.add(bArrM169441b);
        if (this.f152120l >= 0) {
            m169445a();
        }
        sendMsg(5, z895z.EnumC42215z895z.normal, false, 0);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        InterfaceC41905a interfaceC41905a;
        if (z11 && isRunning() && (interfaceC41905a = this.f152111c) != null) {
            interfaceC41905a.onCompleted(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        super.cancel(z11);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.f152110b.getClientID();
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.f152122n)) {
            this.f152122n = this.f152110b.getSessionID();
        }
        return this.f152122n;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        f152107p = this.f152110b.getIntValue(z895z.TAG_UPFLOW);
        f152108q = this.f152110b.getIntValue(z895z.TAG_DOWNFLOW);
        getSessionID();
        C35111a.m139290a("SessionEndBegin", null);
        if (this.f152111c == null) {
            this.f152110b.sessionEnd("user abort");
        } else if (speechError != null) {
            this.f152110b.sessionEnd("error" + speechError.getErrorCode());
            DebugLog.LogD("QTts Error Code = " + speechError.getErrorCode());
        } else {
            this.f152110b.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.f152111c != null) {
            if (this.mUserCancel) {
                DebugLog.LogD("MscSynthesizer#onCancel");
            } else {
                DebugLog.LogD("MscSynthesizer#onEnd");
                this.f152111c.onCompleted(speechError);
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Exception {
        int i11 = message.what;
        if (i11 == 0) {
            proc_Msg_Start();
        } else if (i11 == 1) {
            m169447b();
        } else {
            if (i11 != 5) {
                return;
            }
            m169448c();
        }
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("tts msg start:" + System.currentTimeMillis());
        String strM154840c = getParam().m154840c(SpeechConstant.ENGINE_TYPE);
        boolean zM154847j = getParam().m154847j(SpeechConstant.NET_CHECK, true);
        if (("cloud".equals(strM154840c) || SpeechConstant.TYPE_DISTRIBUTED.equals(strM154840c)) && zM154847j) {
            C41831d.m169171b(this.mContext);
        }
        sendMsg(1);
    }

    public HandlerC41907c(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f152109a = "";
        this.f152110b = null;
        this.f152111c = null;
        this.f152112d = null;
        this.f152113e = 0;
        this.f152114f = 0;
        this.f152115g = false;
        this.f152116h = false;
        this.f152117i = 0;
        this.f152118j = new JSONObject();
        this.f152119k = null;
        this.f152120l = -1;
        this.f152121m = 100;
        this.f152122n = null;
        this.f152123o = 0;
        this.f152110b = new C41906b();
        this.f152112d = new ArrayList<>();
        setParams(c37700a);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getTextEncoding() {
        return getParam().m154841d(SpeechConstant.TEXT_ENCODING, "unicode");
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onParseParam() {
        this.f152120l = getParam().m154838a(SpeechConstant.TTS_BUFFER_TIME, this.f152120l);
        this.f152121m = getParam().m154838a("tts_proc_scale", this.f152121m);
        super.onParseParam();
    }

    /* renamed from: a */
    private void m169445a() throws JSONException, SpeechError {
        int i11 = this.f152121m;
        int iMin = Math.min(i11 - 1, (this.f152113e * i11) / this.f152109a.length());
        if (this.f152116h) {
            this.f152118j.put("audio_len", this.f152117i);
        }
        JSONArray jSONArray = this.f152119k;
        if (jSONArray != null) {
            this.f152118j.put("spell_info", jSONArray);
            this.f152119k = null;
        }
        this.f152111c.mo169439a(this.f152112d, iMin, this.f152114f, this.f152113e, this.f152118j.length() > 0 ? this.f152118j.toString() : null);
        this.f152112d = new ArrayList<>();
        this.f152114f = Math.min(this.f152113e + 1, this.f152109a.length() - 1);
    }
}
