package p228h6;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicore.recognize.C5348c;
import com.chaoxing.aicore.wakeup.C5415b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5987b extends C5988c {

    /* renamed from: u */
    public static final String f18678u = "RegEvent";

    /* renamed from: r */
    public Handler f18679r;

    /* renamed from: s */
    public long f18680s = 0;

    /* renamed from: t */
    public boolean f18681t = true;

    /* renamed from: u */
    public final void m20166u(String message, int what) {
        m20167v(message, what, false);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: e */
    public void mo20150e(String word, C5415b result) {
        m20168w(SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS, "唤醒成功");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: i */
    public void mo20154i(int errorCode, String s9, C5415b result) {
        m20168w(SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR, "唤醒失败");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: j */
    public void mo20155j() {
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_LOADED, "离线资源加载成功。没有此回调可能离线语法功能不能使用。");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: k */
    public void mo20156k(int errorCode, String s9, C5348c result) {
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_ERROR, "识别失败");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: o */
    public void mo20160o() {
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED, "离线资源卸载成功。");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: s */
    public void mo20164s() {
        m20168w(SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED, "唤醒停止");
    }

    /* renamed from: t */
    public final void m20165t(String message) {
        m20166u(message, 9001);
    }

    /* renamed from: v */
    public final void m20167v(String message, int what, boolean highlight) {
        if (this.f18681t && what != 6) {
            message = message + "  ;time=" + System.currentTimeMillis();
        }
        if (this.f18679r == null) {
            Log.i("RegEvent", message);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = what;
        messageObtain.arg1 = this.f18683p;
        if (highlight) {
            messageObtain.arg2 = 1;
        }
        messageObtain.obj = message + "\n";
        this.f18679r.sendMessage(messageObtain);
    }

    /* renamed from: w */
    public final void m20168w(String eventName, String message) {
        m20166u("[" + eventName + "]" + message, this.f18683p);
    }

    public C5987b(Handler handler) {
        this.f18679r = handler;
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: b */
    public void mo20147b() {
        super.mo20147b();
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH, "长语音识别结束。");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: d */
    public void mo20149d(int volumePercent, int volume) {
        super.mo20149d(volumePercent, volume);
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.arg1 = volumePercent;
        messageObtain.obj = Integer.valueOf(volume);
        this.f18679r.sendMessage(messageObtain);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: f */
    public void mo20151f() {
        super.mo20151f();
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, "识别引擎结束并空闲中");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: g */
    public void mo20152g(C5348c RegResult) {
        super.mo20152g(RegResult);
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, "识别一段话结束。如果是长语音的情况会继续识别下段话。");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: h */
    public void mo20153h(String[] results, C5348c RegResult) {
        Message messageObtain = Message.obtain();
        int i9 = this.f18683p;
        messageObtain.what = i9;
        messageObtain.arg1 = i9;
        messageObtain.obj = RegResult;
        this.f18679r.sendMessage(messageObtain);
        super.mo20153h(results, RegResult);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: l */
    public void mo20157l() {
        super.mo20157l();
        m20168w(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN, "检测到用户说话");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: m */
    public void mo20158m() {
        super.mo20158m();
        this.f18680s = System.currentTimeMillis();
        m20166u("【asr.end事件】检测到用户说话结束", this.f18683p);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: n */
    public void mo20159n(String[] results, C5348c RegResult) {
        super.mo20159n(results, RegResult);
        Message messageObtain = Message.obtain();
        int i9 = this.f18683p;
        messageObtain.what = i9;
        messageObtain.arg1 = i9;
        messageObtain.obj = RegResult;
        this.f18679r.sendMessage(messageObtain);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: p */
    public void mo20161p(String nluResult) {
        super.mo20161p(nluResult);
        if (!nluResult.isEmpty()) {
            m20168w(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, "原始语义识别结果json：" + nluResult);
        }
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: q */
    public void mo20162q(int errorCode, int subErrorCode, String descMessage, C5348c RegResult) {
        super.mo20162q(errorCode, subErrorCode, descMessage, RegResult);
        Message messageObtain = Message.obtain();
        messageObtain.what = this.f18683p;
        messageObtain.arg1 = errorCode;
        messageObtain.obj = RegResult;
        this.f18679r.sendMessage(messageObtain);
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: r */
    public void mo20163r() {
        super.mo20163r();
        this.f18680s = 0L;
        m20168w(SpeechConstant.CALLBACK_EVENT_WAKEUP_READY, "引擎就绪，可以开始说话。");
    }

    @Override // p228h6.C5988c, p228h6.InterfaceC5986a
    /* renamed from: c */
    public void mo20148c(byte[] data, int offset, int length) {
    }
}
