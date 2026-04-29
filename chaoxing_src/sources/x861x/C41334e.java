package x861x;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SynthesizerListener;
import com.iflytek.cloud.msc.module.z963z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import z861z.C41908d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x861x.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41334e extends z963z implements C41908d.c {

    /* renamed from: g */
    public Context f150193g;

    /* renamed from: h */
    public C41908d f150194h;

    /* renamed from: i */
    public C41908d f150195i;

    @Override // z861z.C41908d.c
    /* renamed from: a */
    public void mo167300a() {
        synchronized (this) {
            try {
                C41908d c41908d = this.f150195i;
                if (c41908d != null) {
                    c41908d.m169475s();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z963z, com.iflytek.cloud.msc.module.z743z
    public boolean destroy() {
        m167302g(false);
        super.destroy();
        return true;
    }

    /* renamed from: f */
    public final int m167301f(String str, SynthesizerListener synthesizerListener, String str2) {
        DebugLog.LogD("new Session Start");
        C41908d c41908d = new C41908d(this.f150193g);
        this.f150194h = c41908d;
        c41908d.m169473k(this);
        int iM169470g = this.f150194h.m169470g(str, this.mSessionParams, synthesizerListener, true, this.mSessionParams.m154840c(SpeechConstant.TTS_AUDIO_PATH));
        if (!TextUtils.isEmpty(str2)) {
            C41908d c41908d2 = new C41908d(this.f150193g);
            this.f150195i = c41908d2;
            c41908d2.m169473k(this);
            this.f150195i.m169472j(str2, this.mSessionParams);
        }
        return iM169470g;
    }

    /* renamed from: g */
    public void m167302g(boolean z11) {
        DebugLog.LogD("stopSpeaking enter:" + z11);
        synchronized (this) {
            try {
                if (this.f150194h != null) {
                    DebugLog.LogD("-->stopSpeaking cur");
                    this.f150194h.cancel(z11);
                    this.f150194h = null;
                }
                if (this.f150195i != null) {
                    DebugLog.LogD("-->stopSpeaking cur next");
                    this.f150195i.cancel(false);
                    this.f150195i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("stopSpeaking leave");
    }

    /* renamed from: h */
    public int m167303h() {
        int iM169474p;
        DebugLog.LogD("getState enter");
        synchronized (this) {
            try {
                C41908d c41908d = this.f150194h;
                iM169474p = c41908d != null ? c41908d.m169474p() : 4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("getState leave");
        return iM169474p;
    }

    public boolean isSpeaking() {
        boolean zIsSpeaking;
        DebugLog.LogD("isSpeaking enter");
        synchronized (this) {
            try {
                C41908d c41908d = this.f150194h;
                zIsSpeaking = c41908d != null ? c41908d.isSpeaking() : false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("isSpeaking leave");
        return zIsSpeaking;
    }

    public void pauseSpeaking() {
        DebugLog.LogD("pauseSpeaking enter");
        synchronized (this) {
            try {
                C41908d c41908d = this.f150194h;
                if (c41908d != null) {
                    c41908d.pauseSpeaking();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("pauseSpeaking leave");
    }

    public void resumeSpeaking() {
        DebugLog.LogD("resumeSpeaking enter");
        synchronized (this) {
            try {
                C41908d c41908d = this.f150194h;
                if (c41908d != null) {
                    c41908d.resumeSpeaking();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("resumeSpeaking leave");
    }

    public int startSpeaking(String str, SynthesizerListener synthesizerListener) {
        int i11;
        int iM167301f;
        DebugLog.LogD("startSpeaking enter");
        synchronized (this) {
            try {
                String strM154855u = this.mSessionParams.m154855u(SpeechConstant.NEXT_TEXT);
                C41908d c41908d = this.f150194h;
                i11 = 0;
                if (c41908d != null && c41908d.isSpeaking()) {
                    this.f150194h.cancel(this.mSessionParams.m154847j(SpeechConstant.TTS_INTERRUPT_ERROR, false));
                }
                C41908d c41908d2 = this.f150195i;
                if (c41908d2 == null) {
                    iM167301f = m167301f(str, synthesizerListener, strM154855u);
                } else if (str.equals(c41908d2.f152133p)) {
                    C41908d c41908d3 = this.f150195i;
                    if (c41908d3.f152134q == null && c41908d3.f152131n) {
                        this.f150195i = null;
                        if (!TextUtils.isEmpty(strM154855u)) {
                            C41908d c41908d4 = new C41908d(this.f150193g);
                            this.f150195i = c41908d4;
                            c41908d4.m169473k(this);
                            this.f150195i.m169472j(strM154855u, this.mSessionParams);
                        }
                        this.f150194h = c41908d3;
                        c41908d3.m169471i(synthesizerListener);
                        this.f150194h.resumeSpeaking();
                        if (this.f150194h.f152132o) {
                            mo167300a();
                            DebugLog.LogD("startSpeaking NextSession pause");
                        }
                    }
                    c41908d3.cancel(false);
                    this.f150195i = null;
                    iM167301f = m167301f(str, synthesizerListener, strM154855u);
                } else {
                    this.f150195i.cancel(false);
                    this.f150195i = null;
                    iM167301f = m167301f(str, synthesizerListener, strM154855u);
                }
                i11 = iM167301f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("startSpeaking leave");
        return i11;
    }

    public int synthesizeToUri(String str, String str2, SynthesizerListener synthesizerListener) {
        int iM169469f;
        DebugLog.LogD("synthesizeToUri enter");
        synchronized (this) {
            try {
                C41908d c41908d = this.f150194h;
                if (c41908d != null && c41908d.isSpeaking()) {
                    this.f150194h.cancel(this.mSessionParams.m154847j(SpeechConstant.TTS_INTERRUPT_ERROR, false));
                }
                C41908d c41908d2 = new C41908d(this.f150193g);
                this.f150194h = c41908d2;
                iM169469f = c41908d2.m169469f(str, str2, this.mSessionParams, synthesizerListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("synthesizeToUri leave");
        return iM169469f;
    }

    public C41334e(Context context) {
        super(context);
        this.f150193g = null;
        this.f150194h = null;
        this.f150195i = null;
        this.f150193g = context.getApplicationContext();
    }
}
