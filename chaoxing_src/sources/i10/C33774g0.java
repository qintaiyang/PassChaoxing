package i10;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import androidx.camera.video.internal.C0913h;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import e10.C32694j;
import g10.C33207b;
import g10.C33210e;
import g10.C33212g;
import g10.C33213h;
import g10.InterfaceC33209d;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C35487h2;
import kotlin.concurrent.C35438b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import org.webrtc.ThreadUtils;
import org.webrtc.audio.BufferCallback;
import org.webrtc.audio.WebRtcAudioEffects;
import org.webrtc.audio.WebRtcAudioManager;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i10.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33774g0 {

    /* renamed from: u */
    public static final a f129128u = new a(null);

    /* renamed from: a */
    public final Context f129129a;

    /* renamed from: b */
    public final InterfaceC33773g f129130b;

    /* renamed from: c */
    public final InterfaceC33209d f129131c;

    /* renamed from: d */
    public AudioRecord f129132d;

    /* renamed from: e */
    public Thread f129133e;

    /* renamed from: f */
    public int f129134f;

    /* renamed from: g */
    public int f129135g;

    /* renamed from: h */
    public int f129136h;

    /* renamed from: i */
    public int f129137i;

    /* renamed from: j */
    public final int f129138j;

    /* renamed from: k */
    public final ByteBuffer f129139k;

    /* renamed from: l */
    public int f129140l;

    /* renamed from: m */
    public final WebRtcAudioEffects f129141m;

    /* renamed from: n */
    public volatile boolean f129142n;

    /* renamed from: o */
    public final byte[] f129143o;

    /* renamed from: p */
    public volatile boolean f129144p;

    /* renamed from: q */
    public final AudioManager f129145q;

    /* renamed from: r */
    public AudioDeviceInfo f129146r;

    /* renamed from: s */
    public final ConcurrentHashMap f129147s;

    /* renamed from: t */
    public Handler f129148t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i10.g0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C33774g0(Context context, InterfaceC33773g interfaceC33773g, InterfaceC33209d interfaceC33209d) {
        C35645f0.m144276p(context, "context");
        this.f129129a = context;
        this.f129130b = interfaceC33773g;
        this.f129131c = interfaceC33209d;
        this.f129134f = 48000;
        this.f129135g = 1;
        WebRtcAudioEffects webRtcAudioEffects = new WebRtcAudioEffects();
        this.f129141m = webRtcAudioEffects;
        this.f129144p = true;
        Object systemService = context.getSystemService("audio");
        C35645f0.m144274n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.f129145q = audioManager;
        this.f129147s = new ConcurrentHashMap();
        int sampleRate = WebRtcAudioManager.getSampleRate(audioManager);
        this.f129134f = sampleRate;
        int i11 = this.f129135g * 2;
        this.f129136h = i11;
        int i12 = sampleRate / 100;
        this.f129137i = i12;
        int i13 = i11 * i12;
        this.f129138j = i13;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i13);
        this.f129139k = byteBufferAllocateDirect;
        this.f129143o = new byte[byteBufferAllocateDirect.capacity()];
        webRtcAudioEffects.setAEC(true);
        webRtcAudioEffects.setNS(true);
        Looper looperM132946c = C32694j.f126211a.m132946c();
        this.f129148t = looperM132946c != null ? new Handler(looperM132946c, new Handler.Callback() { // from class: i10.e0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C33774g0.m136736h(this.f129106a, message);
            }
        }) : null;
    }

    /* renamed from: c */
    public static final C35487h2 m136735c(C33774g0 c33774g0) throws IllegalStateException, SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-19);
        C37291c.m153262d("RkAudioRecord", C33793q.f129164a.m136775a());
        c33774g0.m136739d();
        return C35487h2.f133515a;
    }

    /* renamed from: h */
    public static final boolean m136736h(C33774g0 c33774g0, Message it) {
        InterfaceC33209d interfaceC33209d;
        C35645f0.m144276p(it, "it");
        if (2 != it.what || (interfaceC33209d = c33774g0.f129131c) == null) {
            return false;
        }
        interfaceC33209d.mo134905g(C33213h.f127629a);
        return false;
    }

    /* renamed from: a */
    public final AudioRecord m136737a(int i11, int i12, int i13, int i14, int i15) {
        C37291c.m153262d("RkAudioRecord", "createAudioRecordOnLowerThanM");
        return new AudioRecord(i11, i12, i13, i14, i15);
    }

    /* renamed from: b */
    public final String m136738b(int i11) {
        if (i11 == 0) {
            return "INVALID";
        }
        switch (i11) {
            case 2:
                return "PCM_16BIT";
            case 3:
                return "PCM_8BIT";
            case 4:
                return "PCM_FLOAT";
            case 5:
            case 6:
                return "AC3";
            case 7:
                return "DTS";
            case 8:
                return "DTS_HD";
            case 9:
                return "MP3";
            default:
                return "Invalid encoding: " + i11;
        }
    }

    /* renamed from: d */
    public final void m136739d() throws IllegalStateException {
        Integer numValueOf;
        C37291c.m153262d("RkAudioRecord", "handleAudio: start");
        InterfaceC33773g interfaceC33773g = this.f129130b;
        if (interfaceC33773g != null) {
            interfaceC33773g.mo135680g();
        }
        ThreadLocal threadLocal = new ThreadLocal();
        threadLocal.set(Boolean.TRUE);
        while (this.f129144p && C35645f0.m144267g(threadLocal.get(), Boolean.TRUE)) {
            Handler handler = this.f129148t;
            if (handler != null) {
                handler.sendEmptyMessageDelayed(2, 3000L);
            }
            AudioRecord audioRecord = this.f129132d;
            if (audioRecord != null) {
                ByteBuffer byteBuffer = this.f129139k;
                numValueOf = Integer.valueOf(audioRecord.read(byteBuffer, byteBuffer.capacity()));
            } else {
                numValueOf = null;
            }
            Handler handler2 = this.f129148t;
            if (handler2 != null) {
                handler2.removeMessages(2);
            }
            int iCapacity = this.f129139k.capacity();
            if (numValueOf != null && numValueOf.intValue() == iCapacity) {
                if (this.f129142n) {
                    this.f129139k.clear();
                    this.f129139k.put(this.f129143o);
                }
                if (this.f129144p && !this.f129147s.isEmpty()) {
                    Iterator it = this.f129147s.entrySet().iterator();
                    while (it.hasNext()) {
                        ((BufferCallback) ((Map.Entry) it.next()).getValue()).data(this.f129140l);
                    }
                }
            } else {
                C37291c.m153265g("RkAudioRecord", "handleAudio:  " + ("AudioRecord.read failed: " + numValueOf) + " ");
                if (numValueOf != null && numValueOf.intValue() == -3) {
                    InterfaceC33209d interfaceC33209d = this.f129131c;
                    if (interfaceC33209d != null) {
                        interfaceC33209d.mo134905g(C33212g.f127626a);
                    }
                    this.f129144p = false;
                    threadLocal.set(Boolean.FALSE);
                }
            }
        }
        try {
            AudioRecord audioRecord2 = this.f129132d;
            if (audioRecord2 != null) {
                audioRecord2.stop();
            }
            InterfaceC33773g interfaceC33773g2 = this.f129130b;
            if (interfaceC33773g2 != null) {
                interfaceC33773g2.mo135679d();
            }
        } catch (Exception e11) {
            C37291c.m153265g("RkAudioRecord", "handleAudio: " + e11.getMessage());
        }
        C37291c.m153262d("RkAudioRecord", "handleAudio: end");
    }

    /* renamed from: e */
    public final void m136740e(int i11, BufferCallback callback) {
        C35645f0.m144276p(callback, "callback");
        C37291c.m153262d("RkAudioRecord", "addCallback: " + i11);
        callback.framesPerBuffer(this.f129137i);
        callback.buffer(this.f129139k);
        this.f129147s.put(Integer.valueOf(i11), callback);
    }

    /* renamed from: f */
    public final void m136741f(AudioDeviceInfo preferredDevice) {
        C35645f0.m144276p(preferredDevice, "preferredDevice");
        C37291c.m153262d("RkAudioRecord", "setPreferredDevice " + preferredDevice.getId());
        this.f129146r = preferredDevice;
        AudioRecord audioRecord = this.f129132d;
        if (audioRecord == null || !audioRecord.setPreferredDevice(preferredDevice)) {
            return;
        }
        C37291c.m153265g("RkAudioRecord", "setPreferredDevice failed");
    }

    /* renamed from: i */
    public final AudioRecord m136743i(int i11, int i12, int i13, int i14, int i15) {
        C37291c.m153262d("RkAudioRecord", "createAudioRecordOnMOrHigher");
        return C33797u.m136801a().setAudioSource(i11).setAudioFormat(new AudioFormat.Builder().setEncoding(i14).setSampleRate(i12).setChannelMask(i13).build()).setBufferSizeInBytes(i15).build();
    }

    /* renamed from: k */
    public final void m136745k() {
        AudioRecord audioRecord = this.f129132d;
        if (audioRecord != null) {
            C37291c.m153262d("RkAudioRecord", "AudioRecord: session ID: " + audioRecord.getAudioSessionId() + ", channels: " + audioRecord.getChannelCount() + ", sample rate: " + audioRecord.getSampleRate());
        }
    }

    /* renamed from: l */
    public final String m136746l(int i11) {
        return i11 != 12 ? i11 != 16 ? "INVALID" : "IN_MONO" : "IN_STEREO";
    }

    /* renamed from: m */
    public final void m136747m() {
        AudioRecord audioRecord;
        if (Build.VERSION.SDK_INT < 23 || (audioRecord = this.f129132d) == null) {
            return;
        }
        C37291c.m153262d("RkAudioRecord", "AudioRecord: buffer size in frames: " + audioRecord.getBufferSizeInFrames());
    }

    /* renamed from: n */
    public final int m136748n() {
        if (Build.VERSION.SDK_INT < 24) {
            C37291c.m153268j("RkAudioRecord", "AudioManager#getActiveRecordingConfigurations() requires N or higher");
            return 0;
        }
        AudioRecord audioRecord = this.f129132d;
        if (audioRecord == null) {
            return 0;
        }
        List activeRecordingConfigurations = this.f129145q.getActiveRecordingConfigurations();
        C35645f0.m144275o(activeRecordingConfigurations, "getActiveRecordingConfigurations(...)");
        int size = activeRecordingConfigurations.size();
        C37291c.m153262d("RkAudioRecord", "Number of active recording sessions: " + size);
        if (size > 0) {
            m136742g(audioRecord.getAudioSessionId(), activeRecordingConfigurations);
        }
        return size;
    }

    /* renamed from: o */
    public final void m136749o(int i11) {
        C37291c.m153262d("RkAudioRecord", "removeCallback: " + i11);
        this.f129147s.remove(Integer.valueOf(i11));
    }

    /* renamed from: p */
    public final int m136750p() {
        C37291c.m153262d("RkAudioRecord", "release: start");
        this.f129144p = false;
        Handler handler = this.f129148t;
        if (handler != null) {
            handler.removeMessages(2);
        }
        Thread thread = this.f129133e;
        if (thread != null && !ThreadUtils.joinUninterruptibly(thread, C23470c.f86893b)) {
            C37291c.m153265g("RkAudioRecord", "Join of AudioRecord-Thread timed out");
            C33793q.f129164a.m136782h("RkAudioRecord", this.f129129a, this.f129145q);
        }
        AudioRecord audioRecord = this.f129132d;
        if (audioRecord != null) {
            audioRecord.release();
        }
        this.f129132d = null;
        this.f129133e = null;
        this.f129148t = null;
        this.f129141m.release();
        C37291c.m153262d("RkAudioRecord", "release: end");
        return 0;
    }

    /* renamed from: q */
    public final int m136751q(int i11) throws IllegalStateException {
        AudioDeviceInfo audioDeviceInfo;
        C37291c.m153262d("RkAudioRecord", "startCapture: sampleRate = " + this.f129134f + " , channels = " + i11);
        this.f129135g = i11;
        this.f129144p = true;
        AudioRecord audioRecord = this.f129132d;
        if (audioRecord != null && audioRecord.getRecordingState() == 3) {
            C37291c.m153268j("RkAudioRecord", "startCapture: audioRecord is recording , return");
            return -1;
        }
        int i12 = i11 == 1 ? 16 : 12;
        int minBufferSize = AudioRecord.getMinBufferSize(this.f129134f, i12, 2);
        if (minBufferSize == -2 || minBufferSize == -1) {
            String str = "AudioRecord.getMinBufferSize failed: " + minBufferSize;
            InterfaceC33209d interfaceC33209d = this.f129131c;
            if (interfaceC33209d != null) {
                interfaceC33209d.mo134905g(C33207b.f127617a);
            }
            C37291c.m153268j("RkAudioRecord", "startCapture: " + str + " ");
            return -1;
        }
        C37291c.m153262d("RkAudioRecord", "AudioRecord.getMinBufferSize: " + minBufferSize);
        int iMax = Math.max(minBufferSize * 2, this.f129138j);
        this.f129140l = iMax;
        C37291c.m153262d("RkAudioRecord", "startCapture: bufferSizeInBytes==" + iMax);
        C37291c.m153262d("RkAudioRecord", "startCapture: byteBuffer.capacity == " + this.f129139k.capacity());
        try {
            int i13 = Build.VERSION.SDK_INT;
            this.f129132d = i13 >= 23 ? m136743i(7, this.f129134f, i12, 2, this.f129138j) : m136737a(7, this.f129134f, i12, 2, this.f129138j);
            if (i13 >= 23 && (audioDeviceInfo = this.f129146r) != null) {
                m136741f(audioDeviceInfo);
            }
            AudioRecord audioRecord2 = this.f129132d;
            if (audioRecord2 == null || audioRecord2.getState() != 1) {
                InterfaceC33209d interfaceC33209d2 = this.f129131c;
                if (interfaceC33209d2 != null) {
                    interfaceC33209d2.mo134905g(C33210e.f127620a);
                }
                C37291c.m153268j("RkAudioRecord", "startCapture: Creation or initialization of audio recorder failed. ");
                AudioRecord audioRecord3 = this.f129132d;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                return -1;
            }
            if (this.f129132d != null) {
                C37291c.m153262d("RkAudioRecord", "startCapture effects null != audioRecord ");
                WebRtcAudioEffects webRtcAudioEffects = this.f129141m;
                AudioRecord audioRecord4 = this.f129132d;
                C35645f0.m144273m(audioRecord4);
                webRtcAudioEffects.enable(audioRecord4.getAudioSessionId());
            } else {
                C37291c.m153265g("RkAudioRecord", "startCapture effects null == audioRecord fail to enable aec ns ");
            }
            m136745k();
            m136747m();
            int iM136748n = m136748n();
            if (iM136748n != 0) {
                C37291c.m153268j("RkAudioRecord", "Potential microphone conflict. Active sessions: " + iM136748n);
            }
            try {
                AudioRecord audioRecord5 = this.f129132d;
                if (audioRecord5 != null) {
                    audioRecord5.startRecording();
                }
                AudioRecord audioRecord6 = this.f129132d;
                if (audioRecord6 != null && audioRecord6.getRecordingState() == 3) {
                    this.f129133e = C35438b.m143489c(true, false, null, "RkAudioRecord", 0, new InterfaceC39199a() { // from class: i10.f0
                        @Override // q50.InterfaceC39199a
                        public final Object invoke() {
                            return C33774g0.m136735c(this.f129127a);
                        }
                    }, 22, null);
                    return 0;
                }
                AudioRecord audioRecord7 = this.f129132d;
                String str2 = "AudioRecord.startRecording failed - incorrect state: " + (audioRecord7 != null ? Integer.valueOf(audioRecord7.getRecordingState()) : null);
                InterfaceC33209d interfaceC33209d3 = this.f129131c;
                if (interfaceC33209d3 != null) {
                    interfaceC33209d3.mo134905g(C33210e.f127620a);
                }
                C37291c.m153268j("RkAudioRecord", "startCapture: " + str2 + " ");
                return -1;
            } catch (Exception e11) {
                String str3 = "AudioRecord.startRecording failed: " + e11.getMessage();
                InterfaceC33209d interfaceC33209d4 = this.f129131c;
                if (interfaceC33209d4 != null) {
                    interfaceC33209d4.mo134905g(C33210e.f127620a);
                }
                C37291c.m153268j("RkAudioRecord", "startCapture: " + str3 + " ");
                return -1;
            }
        } catch (Exception e12) {
            C37291c.m153265g("RkAudioRecord", "startCapture: " + e12.getMessage());
            AudioRecord audioRecord8 = this.f129132d;
            if (audioRecord8 != null) {
                audioRecord8.release();
            }
            this.f129132d = null;
            InterfaceC33209d interfaceC33209d5 = this.f129131c;
            if (interfaceC33209d5 != null) {
                interfaceC33209d5.mo134905g(C33210e.f127620a);
            }
            C37291c.m153268j("RkAudioRecord", "startCapture: Creation or initialization of audio recorder failed ");
            return -1;
        }
    }

    /* renamed from: r */
    public final int m136752r() {
        return m136751q(this.f129135g);
    }

    /* renamed from: g */
    public final boolean m136742g(int i11, List list) {
        Iterator it = list.iterator();
        C37291c.m153262d("RkAudioRecord", "AudioRecordingConfigurations: ");
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfigurationM1504a = C0913h.m1504a(it.next());
            StringBuilder sb2 = new StringBuilder();
            int clientAudioSource = audioRecordingConfigurationM1504a.getClientAudioSource();
            sb2.append("  client audio source=");
            sb2.append(m136744j(clientAudioSource));
            sb2.append(", client session id=");
            sb2.append(audioRecordingConfigurationM1504a.getClientAudioSessionId());
            sb2.append(" (");
            sb2.append(i11);
            sb2.append(")");
            sb2.append("\n");
            AudioFormat format = audioRecordingConfigurationM1504a.getFormat();
            sb2.append("  Device AudioFormat: ");
            sb2.append("channel count=");
            sb2.append(format.getChannelCount());
            sb2.append(", channel index mask=");
            sb2.append(format.getChannelIndexMask());
            sb2.append(", channel mask=");
            sb2.append(m136746l(format.getChannelMask()));
            sb2.append(", encoding=");
            sb2.append(m136738b(format.getEncoding()));
            sb2.append(", sample rate=");
            sb2.append(format.getSampleRate());
            sb2.append("\n");
            AudioFormat clientFormat = audioRecordingConfigurationM1504a.getClientFormat();
            sb2.append("  Client AudioFormat: ");
            sb2.append("channel count=");
            sb2.append(clientFormat.getChannelCount());
            sb2.append(", channel index mask=");
            sb2.append(clientFormat.getChannelIndexMask());
            sb2.append(", channel mask=");
            sb2.append(m136746l(clientFormat.getChannelMask()));
            sb2.append(", encoding=");
            sb2.append(m136738b(clientFormat.getEncoding()));
            sb2.append(", sample rate=");
            sb2.append(clientFormat.getSampleRate());
            sb2.append("\n");
            AudioDeviceInfo audioDevice = audioRecordingConfigurationM1504a.getAudioDevice();
            if (audioDevice != null) {
                sb2.append("  AudioDevice: ");
                sb2.append("type=");
                sb2.append(C33793q.f129164a.m136776b(audioDevice.getType()));
                sb2.append(", id=");
                sb2.append(audioDevice.getId());
            }
            String string = sb2.toString();
            C35645f0.m144275o(string, "toString(...)");
            C37291c.m153262d("RkAudioRecord", string);
        }
        return true;
    }

    /* renamed from: j */
    public final String m136744j(int i11) {
        switch (i11) {
            case 0:
                return "DEFAULT";
            case 1:
                return "MIC";
            case 2:
                return "VOICE_UPLINK";
            case 3:
                return "VOICE_DOWNLINK";
            case 4:
                return "VOICE_CALL";
            case 5:
                return "CAMCORDER";
            case 6:
                return "VOICE_RECOGNITION";
            case 7:
                return "VOICE_COMMUNICATION";
            case 8:
            default:
                return "INVALID";
            case 9:
                return "UNPROCESSED";
            case 10:
                return "VOICE_PERFORMANCE";
        }
    }
}
