package p616h6;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicore.recognize.C5874c;
import com.chaoxing.aicore.wakeup.C5941b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33556b extends C33557c {

    /* renamed from: u */
    public static final String f128376u = "RegEvent";

    /* renamed from: r */
    public Handler f128377r;

    /* renamed from: s */
    public long f128378s = 0;

    /* renamed from: t */
    public boolean f128379t = true;

    /* renamed from: u */
    public final void m135834u(String message, int what) {
        m135835v(message, what, false);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: e */
    public void mo135818e(String word, C5941b result) {
        m135836w(SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS, "唤醒成功");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: i */
    public void mo135822i(int errorCode, String s11, C5941b result) {
        m135836w(SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR, "唤醒失败");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: j */
    public void mo135823j() {
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_LOADED, "离线资源加载成功。没有此回调可能离线语法功能不能使用。");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: k */
    public void mo135824k(int errorCode, String s11, C5874c result) {
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_ERROR, "识别失败");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: o */
    public void mo135828o() {
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED, "离线资源卸载成功。");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: s */
    public void mo135832s() {
        m135836w(SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED, "唤醒停止");
    }

    /* renamed from: t */
    public final void m135833t(String message) {
        m135834u(message, 9001);
    }

    /* renamed from: v */
    public final void m135835v(String message, int what, boolean highlight) {
        if (this.f128379t && what != 6) {
            message = message + "  ;time=" + System.currentTimeMillis();
        }
        if (this.f128377r == null) {
            Log.i("RegEvent", message);
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = what;
        messageObtain.arg1 = this.f128381p;
        if (highlight) {
            messageObtain.arg2 = 1;
        }
        messageObtain.obj = message + "\n";
        this.f128377r.sendMessage(messageObtain);
    }

    /* renamed from: w */
    public final void m135836w(String eventName, String message) {
        m135834u("[" + eventName + "]" + message, this.f128381p);
    }

    public C33556b(Handler handler) {
        this.f128377r = handler;
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: b */
    public void mo135815b() {
        super.mo135815b();
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH, "长语音识别结束。");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: d */
    public void mo135817d(int volumePercent, int volume) {
        super.mo135817d(volumePercent, volume);
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.arg1 = volumePercent;
        messageObtain.obj = Integer.valueOf(volume);
        this.f128377r.sendMessage(messageObtain);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: f */
    public void mo135819f() {
        super.mo135819f();
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, "识别引擎结束并空闲中");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: g */
    public void mo135820g(C5874c RegResult) {
        super.mo135820g(RegResult);
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, "识别一段话结束。如果是长语音的情况会继续识别下段话。");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: h */
    public void mo135821h(String[] results, C5874c RegResult) {
        Message messageObtain = Message.obtain();
        int i11 = this.f128381p;
        messageObtain.what = i11;
        messageObtain.arg1 = i11;
        messageObtain.obj = RegResult;
        this.f128377r.sendMessage(messageObtain);
        super.mo135821h(results, RegResult);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: l */
    public void mo135825l() {
        super.mo135825l();
        m135836w(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN, "检测到用户说话");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: m */
    public void mo135826m() {
        super.mo135826m();
        this.f128378s = System.currentTimeMillis();
        m135834u("【asr.end事件】检测到用户说话结束", this.f128381p);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: n */
    public void mo135827n(String[] results, C5874c RegResult) {
        super.mo135827n(results, RegResult);
        Message messageObtain = Message.obtain();
        int i11 = this.f128381p;
        messageObtain.what = i11;
        messageObtain.arg1 = i11;
        messageObtain.obj = RegResult;
        this.f128377r.sendMessage(messageObtain);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: p */
    public void mo135829p(String nluResult) {
        super.mo135829p(nluResult);
        if (!nluResult.isEmpty()) {
            m135836w(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, "原始语义识别结果json：" + nluResult);
        }
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: q */
    public void mo135830q(int errorCode, int subErrorCode, String descMessage, C5874c RegResult) {
        super.mo135830q(errorCode, subErrorCode, descMessage, RegResult);
        Message messageObtain = Message.obtain();
        messageObtain.what = this.f128381p;
        messageObtain.arg1 = errorCode;
        messageObtain.obj = RegResult;
        this.f128377r.sendMessage(messageObtain);
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: r */
    public void mo135831r() {
        super.mo135831r();
        this.f128378s = 0L;
        m135836w(SpeechConstant.CALLBACK_EVENT_WAKEUP_READY, "引擎就绪，可以开始说话。");
    }

    @Override // p616h6.C33557c, p616h6.InterfaceC33555a
    /* renamed from: c */
    public void mo135816c(byte[] data, int offset, int length) {
    }
}
