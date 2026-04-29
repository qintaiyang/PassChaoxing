package com.chaoxing.mobile.chat.manager;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.VoiceToTextResult;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10027m;
import com.chaoxing.mobile.chat.widget.C10209f;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.chaoxing.mobile.util.C22794t;
import com.chaoxing.record.C23912c;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1154ze.C41926a;
import p1154ze.C41927b;
import p1154ze.C41929d;
import p1154ze.C41930e;
import p514df.C32559k0;
import p514df.C32587y0;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.z3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8815z3 {

    /* renamed from: a */
    public static final String f29573a = "VoicePlayHelper";

    /* renamed from: b */
    public static final int f29574b = 1;

    /* renamed from: c */
    public static String f29575c;

    /* renamed from: d */
    public static boolean f29576d;

    /* renamed from: e */
    public static MediaPlayer f29577e;

    /* renamed from: f */
    public static C8688a4 f29578f;

    /* renamed from: g */
    public static Handler f29579g = new d(Looper.getMainLooper());

    /* renamed from: h */
    public static Handler f29580h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public static Runnable f29581i = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$a */
    public class a implements Observer<List<byte[]>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29582a;

        /* renamed from: b */
        public final /* synthetic */ Context f29583b;

        public a(final InterfaceC26057a val$listener, final Context val$context) {
            this.f29582a = val$listener;
            this.f29583b = val$context;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<byte[]> bytes) {
            if (bytes != null) {
                if (C41927b.m169654a().mo169656a()) {
                    C8815z3.m34331p(this.f29583b, bytes, this.f29582a);
                    return;
                } else {
                    C8815z3.m34334s(bytes, this.f29583b, this.f29582a);
                    return;
                }
            }
            C6335d.m22919d().m23008u().mo22909i(C8815z3.f29573a, "convertTextWithDecode1 = null");
            InterfaceC26057a interfaceC26057a = this.f29582a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$b */
    public class b implements C41926a.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29584a;

        /* renamed from: b */
        public final /* synthetic */ List f29585b;

        public b(final InterfaceC26057a val$listener, final List val$pcmData) {
            this.f29584a = val$listener;
            this.f29585b = val$pcmData;
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: b */
        public void mo34344b(int code, String reason) {
            C41929d.f152254e++;
            InterfaceC26057a interfaceC26057a = this.f29584a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
            C41930e.m169660b().m169666g();
            C6335d.m22919d().m23008u().mo22909i(C8815z3.f29573a, code + "onRecognizeError..." + reason);
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: c */
        public void mo34345c() {
            C8815z3.m34311B(this.f29585b, this.f29584a);
        }

        @Override // p1154ze.C41926a.a
        /* renamed from: a */
        public void mo34343a(String text, boolean isEnd) {
            C6335d.m22919d().mo22909i(C8815z3.f29573a, isEnd + " = onRecognizeText..." + text);
            if (isEnd) {
                C8815z3.m34337v(text, this.f29584a);
                C41930e.m169660b().m169666g();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$c */
    public class c implements RecognizerListener {

        /* renamed from: a */
        public final /* synthetic */ StringBuilder f29586a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f29587b;

        public c(final StringBuilder val$stringBuilder, final InterfaceC26057a val$listener) {
            this.f29586a = val$stringBuilder;
            this.f29587b = val$listener;
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            if (this.f29587b != null) {
                TData tData = new TData();
                tData.setResult(0);
                tData.setErrorMsg(speechError.getErrorDescription());
                this.f29587b.onPostExecute(tData);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean b11) {
            if (recognizerResult == null || recognizerResult.getResultString() == null) {
                return;
            }
            this.f29586a.append(recognizerResult.getResultString());
            if (b11) {
                String string = this.f29586a.toString();
                if (this.f29587b == null || string == null) {
                    return;
                }
                TData tData = new TData();
                tData.setResult(1);
                VoiceToTextResult voiceToTextResult = new VoiceToTextResult();
                voiceToTextResult.setResult(string);
                tData.setData(voiceToTextResult);
                this.f29587b.onPostExecute(tData);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bytes) {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int eventType, int arg1, int arg2, Bundle obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$d */
    public class d extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                String str = (String) msg.obj;
                if (!TextUtils.isEmpty(str)) {
                    EventBus.getDefault().post(new C32587y0(str));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$g */
    public class g implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f29588a;

        public g(final EMMessage val$message) {
            this.f29588a = val$message;
        }

        /* renamed from: a */
        public Void m34347a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10209f.m38994b(this.f29588a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34347a = m34347a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34347a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$h */
    public class h implements MediaPlayer.OnPreparedListener {

        /* renamed from: a */
        public final /* synthetic */ int f29589a;

        public h(final int val$savedProgress) {
            this.f29589a = val$savedProgress;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mp2) throws IllegalStateException {
            if (this.f29589a > 0) {
                C8815z3.f29577e.seekTo(this.f29589a);
                C6335d.m22919d().m23008u().mo22905d(C8815z3.f29573a, "继续播放: " + this.f29589a + NBSSpanMetricUnit.Millisecond);
            }
            C8815z3.f29577e.start();
            C8815z3.m34312C();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$i */
    public class i implements MediaPlayer.OnCompletionListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f29590a;

        /* renamed from: b */
        public final /* synthetic */ Context f29591b;

        public i(final boolean val$isListend, final Context val$context) {
            this.f29590a = val$isListend;
            this.f29591b = val$context;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp2) {
            C8815z3.m34314E();
            if (C8815z3.f29578f != null && C8815z3.f29575c != null) {
                C8815z3.f29578f.m32910b(C8815z3.f29575c);
            }
            if (C8815z3.f29577e != null) {
                C8815z3.f29577e.release();
                MediaPlayer unused = C8815z3.f29577e = null;
            }
            if (!this.f29590a) {
                Message message = new Message();
                message.what = 1;
                message.obj = C8815z3.f29575c;
                C8815z3.f29579g.sendMessageDelayed(message, 1000L);
            }
            C8815z3.m34313D(this.f29591b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$k */
    public class k implements InterfaceC40499d<ArrayList<byte[]>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f29592a;

        public k(final MutableLiveData val$liveData) {
            this.f29592a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<byte[]> pcmData) {
            this.f29592a.postValue(pcmData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable e11) {
            C6335d.m22919d().m23008u().mo22908e(C8815z3.f29573a, "Error onError a", e11);
            this.f29592a.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$l */
    public class l implements InterfaceC40498c<ArrayList<byte[]>> {

        /* renamed from: a */
        public final /* synthetic */ String f29593a;

        public l(final String val$audioPath) {
            this.f29593a = val$audioPath;
        }

        /* renamed from: a */
        public ArrayList<byte[]> m34349a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<byte[]> arrayListM38288a = C10027m.m38288a(this.f29593a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM38288a;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<byte[]> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<byte[]> arrayListM34349a = m34349a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM34349a;
        }
    }

    /* renamed from: D */
    public static void m34313D(Context context) {
        f29576d = false;
        m34314E();
        if ((context instanceof Activity) && !(context instanceof LesssonOnlineActivitySw)) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        audioManager.abandonAudioFocus(null);
        try {
            audioManager.setMicrophoneMute(false);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (f29575c == null) {
            return;
        }
        MediaPlayer mediaPlayer = f29577e;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            f29577e.stop();
            f29577e.release();
            f29577e = null;
        }
        f29575c = null;
        m34315F();
    }

    /* renamed from: x */
    public static void m34339x(Context context, final EMMessage message) {
        m34340y(context, message, 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8815z3.f29577e != null && C8815z3.f29576d && C8815z3.f29575c != null && C8815z3.f29578f != null) {
                try {
                    C8815z3.f29578f.m32913f(C8815z3.f29575c, C8815z3.f29577e.getCurrentPosition(), C8815z3.f29577e.getDuration());
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e(C8815z3.f29573a, "保存播放进度失败", e11);
                }
                C8815z3.f29580h.postDelayed(this, 500L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$f */
    public class f implements InterfaceC40499d<Void> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            EventBus.getDefault().post(new C32559k0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z3$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (C8815z3.f29577e != null && !C8815z3.f29577e.isPlaying()) {
                    boolean unused = C8815z3.f29576d = true;
                    C8815z3.f29577e.start();
                }
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A */
    public static void m34310A(Context context) throws IllegalStateException {
        MediaPlayer mediaPlayer = f29577e;
        if (mediaPlayer == null || f29576d || f29575c == null) {
            return;
        }
        try {
            mediaPlayer.start();
            f29576d = true;
            m34312C();
            C6335d.m22919d().m23008u().mo22905d(f29573a, "系统事件恢复，继续播放");
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f29573a, "恢复播放失败", e11);
        }
    }

    /* renamed from: B */
    public static void m34311B(List<byte[]> pcmData, InterfaceC26057a listener) {
        if (pcmData != null) {
            try {
                for (byte[] bArr : pcmData) {
                    C41930e.m169660b().m169664e(bArr, bArr.length);
                }
                return;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f29573a, "Error processing PCM data", e11);
            } finally {
                C41930e.m169660b().m169663d();
            }
        }
        if (listener != null) {
            listener.onPostExecute(null);
        }
    }

    /* renamed from: E */
    public static void m34314E() {
        Runnable runnable;
        Handler handler = f29580h;
        if (handler == null || (runnable = f29581i) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    /* renamed from: m */
    public static LiveData<List<byte[]>> m34328m(String audioPath) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164886b().mo31222a(new l(audioPath)).mo31205b(new k(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: n */
    public static void m34329n(Context context) {
        if (f29578f == null) {
            f29578f = C8688a4.m32908c(context);
        }
        C8688a4 c8688a4 = f29578f;
        if (c8688a4 != null) {
            c8688a4.m32909a();
        }
    }

    /* renamed from: q */
    public static String m34332q(String filePath) {
        if (filePath == null) {
            return "audio_" + System.currentTimeMillis() + C23912c.f89897h;
        }
        return filePath.substring(filePath.lastIndexOf(47) + 1) + C23912c.f89897h;
    }

    /* renamed from: r */
    public static boolean m34333r(Context context, String msgId) {
        if (f29578f == null) {
            f29578f = C8688a4.m32908c(context);
        }
        C8688a4 c8688a4 = f29578f;
        return c8688a4 != null && c8688a4.m32912e(msgId);
    }

    /* renamed from: t */
    public static boolean m34335t() {
        return f29576d;
    }

    /* renamed from: u */
    public static void m34336u() throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = f29577e;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            f29577e.pause();
            int currentPosition = f29577e.getCurrentPosition();
            int i11 = currentPosition > 50 ? currentPosition - 50 : 0;
            f29577e.seekTo(i11);
            if (f29578f != null && f29575c != null) {
                try {
                    f29578f.m32913f(f29575c, i11, f29577e.getDuration());
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e(f29573a, "保存播放进度失败", e11);
                }
            }
            f29579g.postDelayed(new j(), 1700L);
        } catch (IllegalStateException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: v */
    public static void m34337v(String result, InterfaceC26057a listener) {
        if (listener == null || result == null) {
            return;
        }
        TData tData = new TData();
        tData.setResult(1);
        VoiceToTextResult voiceToTextResult = new VoiceToTextResult();
        voiceToTextResult.setResult(result);
        tData.setData(voiceToTextResult);
        listener.onPostExecute(tData);
    }

    /* renamed from: w */
    public static void m34338w(Context context) throws IllegalStateException {
        MediaPlayer mediaPlayer = f29577e;
        if (mediaPlayer == null || !f29576d || f29575c == null) {
            return;
        }
        try {
            mediaPlayer.pause();
            f29576d = false;
            if (f29578f != null) {
                f29578f.m32913f(f29575c, f29577e.getCurrentPosition(), f29577e.getDuration());
            }
            m34314E();
            C6335d.m22919d().m23008u().mo22905d(f29573a, "系统事件打断，暂停播放并保存进度");
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f29573a, "暂停播放失败", e11);
        }
    }

    /* renamed from: z */
    public static void m34341z(final Context context, EMMessage message, final String filePath, int savedProgress) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (new File(filePath).exists()) {
            if (VoiceCallManager.m32820i0()) {
                C6518a.m23605j(context, C8207R.string.on_voice_call).m23623s();
                return;
            }
            if (context instanceof Activity) {
                ((Activity) context).getWindow().addFlags(128);
            }
            f29575c = message.getMsgId();
            boolean zIsListened = message.isListened();
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.requestAudioFocus(null, 3, 2);
            f29577e = new MediaPlayer();
            try {
                audioManager.setMicrophoneMute(true);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            f29577e.setAudioStreamType(0);
            if (C22794t.m91463d()) {
                audioManager.setSpeakerphoneOn(false);
            } else {
                audioManager.setSpeakerphoneOn(true);
            }
            try {
                f29577e.setDataSource(filePath);
                f29577e.setOnPreparedListener(new h(savedProgress));
                f29577e.prepareAsync();
                f29576d = true;
                f29577e.setOnCompletionListener(new i(zIsListened, context));
                if (message.direct() == EMMessage.Direct.RECEIVE) {
                    try {
                        if (!message.isAcked()) {
                            if (message.getChatType() != EMMessage.ChatType.GroupChat) {
                                EMClient.getInstance().chatManager().ackMessageRead(message.getFrom(), message.getMsgId());
                            } else {
                                ChatRecordManager.m32622u1(context, message);
                            }
                        }
                    } catch (Exception unused) {
                        message.setAcked(false);
                    }
                    if (zIsListened) {
                        return;
                    }
                    EMClient.getInstance().chatManager().setVoiceMessageListened(message);
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: C */
    public static void m34312C() {
        Runnable runnable;
        m34314E();
        Handler handler = f29580h;
        if (handler != null && (runnable = f29581i) != null) {
            handler.post(runnable);
        }
    }

    /* renamed from: F */
    public static void m34315F() {
        EventBus.getDefault().post(new C32559k0());
    }

    /* renamed from: o */
    public static void m34330o(LifecycleOwner lifecycle, Context context, String audioPath, InterfaceC26057a listener) {
        m34328m(audioPath).observe(lifecycle, new a(listener, context));
    }

    /* renamed from: p */
    public static void m34331p(Context context, List<byte[]> pcmData, InterfaceC26057a listener) {
        C6335d.m22919d().m23008u().mo22909i(f29573a, "convertTextWithDecodeCx...");
        C41930e.m169660b().m169668i(C41926a.f152246e);
        C41930e.m169660b().m169661a();
        C41930e.m169660b().m169667h(new b(listener, pcmData));
    }

    /* renamed from: s */
    public static void m34334s(List<byte[]> pcmData, Context context, InterfaceC26057a listener) {
        C6335d.m22919d().m23008u().mo22909i(f29573a, "initSpeechRecognizer...");
        C8694b4.m32973a(context).m32976d(context, pcmData, new c(new StringBuilder(), listener));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m34340y(Context context, final EMMessage message, int progress) throws IllegalStateException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        MediaPlayer mediaPlayer;
        if (message.getType() != EMMessage.Type.VOICE) {
            return;
        }
        boolean z11 = true;
        f29579g.removeMessages(1);
        String string = context.getResources().getString(C8207R.string.is_download_voice_click_later);
        if (f29578f == null) {
            f29578f = C8688a4.m32908c(context);
        }
        String str = f29575c;
        if (str != null) {
            if (str.equals(message.getMsgId())) {
                m34313D(context);
                return;
            }
            if (f29578f != null && (mediaPlayer = f29577e) != null) {
                try {
                    f29578f.m32913f(f29575c, mediaPlayer.getCurrentPosition(), f29577e.getDuration());
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e(f29573a, "保存当前播放进度失败", e11);
                }
            }
            m34313D(context);
        }
        EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) message.getBody();
        if (message.direct() == EMMessage.Direct.SEND) {
            m34341z(context, message, eMVoiceMessageBody.getLocalUrl(), progress);
        } else if (message.status() == EMMessage.Status.SUCCESS) {
            File file = new File(eMVoiceMessageBody.getLocalUrl());
            if (file.exists() && file.isFile()) {
                m34341z(context, message, eMVoiceMessageBody.getLocalUrl(), progress);
                z11 = false;
                C6335d.m22919d().m23008u().mo22909i(f29573a, z11 + " = message.status = " + message.status());
                if (z11) {
                }
            } else {
                double dM38268a = C10025l.m38268a(message.getMsgTime());
                if (dM38268a > 7.0d) {
                    string = C6759c.m24571b(C8207R.string.chat_message_overdue_voice);
                    z11 = false;
                }
                C6335d.m22919d().m23008u().mo22909i(f29573a, "playMessage file not exist = " + dM38268a);
                C6518a.m23606k(context, string).m23623s();
                C6335d.m22919d().m23008u().mo22909i(f29573a, z11 + " = message.status = " + message.status());
                if (z11) {
                    C40496a.m164887c().mo31222a(new g(message)).mo31205b(new f());
                }
            }
        } else {
            if (message.status() == EMMessage.Status.INPROGRESS) {
                C6518a.m23606k(context, string).m23623s();
            } else {
                if (message.status() == EMMessage.Status.FAIL) {
                    C6518a.m23606k(context, string).m23623s();
                }
                C6335d.m22919d().m23008u().mo22909i(f29573a, z11 + " = message.status = " + message.status());
                if (z11) {
                }
            }
            z11 = false;
            C6335d.m22919d().m23008u().mo22909i(f29573a, z11 + " = message.status = " + message.status());
            if (z11) {
            }
        }
        m34315F();
    }
}
