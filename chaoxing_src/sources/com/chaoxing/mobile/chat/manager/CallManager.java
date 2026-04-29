package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.chaoxing.mobile.chat.util.C10024k0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CallManager {

    /* renamed from: a */
    public Context f28209a;

    /* renamed from: b */
    public boolean f28210b;

    /* renamed from: c */
    public String f28211c;

    /* renamed from: d */
    public CallingState f28212d = CallingState.NORMAL;

    /* renamed from: e */
    public String f28213e;

    /* renamed from: f */
    public String f28214f;

    /* renamed from: g */
    public AudioManager f28215g;

    /* renamed from: h */
    public MediaPlayer f28216h;

    /* renamed from: i */
    public int f28217i;

    /* renamed from: j */
    public boolean f28218j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CallingState {
        CANCED,
        NORMAL,
        REFUESD,
        BEREFUESD,
        UNANSWERED,
        OFFLINE,
        NORESPONSE,
        BUSY,
        CONNECTING,
        CONNECTED,
        IN_CALL,
        FINISH,
        DISCONNNECTED,
        TIMEOUT,
        ERROR,
        ANSWERING
    }

    /* renamed from: a */
    public void m32550a() {
        try {
            AudioManager audioManager = this.f28215g;
            if (audioManager != null && audioManager.isSpeakerphoneOn()) {
                this.f28215g.setSpeakerphoneOn(false);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f28218j = false;
    }

    /* renamed from: f */
    public void m32555f() {
        try {
            AudioManager audioManager = this.f28215g;
            if (audioManager != null && !audioManager.isSpeakerphoneOn()) {
                this.f28215g.setSpeakerphoneOn(true);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f28218j = true;
    }

    /* renamed from: b */
    public CallingState m32551b() {
        return this.f28212d;
    }

    /* renamed from: c */
    public boolean m32552c() {
        return this.f28210b;
    }

    /* renamed from: d */
    public void mo32553d() {
        this.f28215g = (AudioManager) this.f28209a.getSystemService("audio");
    }

    /* renamed from: e */
    public void mo32554e() throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f28216h;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.f28216h.stop();
        }
        try {
            this.f28215g.setMode(0);
            this.f28215g.setMicrophoneMute(false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        C10024k0.m38263b();
    }

    public CallManager(Context mContext) {
        this.f28209a = mContext;
    }

    /* renamed from: g */
    public void m32556g(int type) {
    }
}
