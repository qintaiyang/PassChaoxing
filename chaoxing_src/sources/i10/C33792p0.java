package i10;

import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Process;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C35487h2;
import kotlin.concurrent.C35438b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import org.webrtc.ThreadUtils;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i10.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C33792p0 {

    /* renamed from: n */
    public static final a f129150n = new a(null);

    /* renamed from: a */
    public final MediaProjection f129151a;

    /* renamed from: b */
    public AudioRecord f129152b;

    /* renamed from: c */
    public Thread f129153c;

    /* renamed from: d */
    public int f129154d;

    /* renamed from: e */
    public int f129155e;

    /* renamed from: f */
    public int f129156f;

    /* renamed from: g */
    public int f129157g;

    /* renamed from: h */
    public final int f129158h;

    /* renamed from: i */
    public final ByteBuffer f129159i;

    /* renamed from: j */
    public final int f129160j;

    /* renamed from: k */
    public int f129161k;

    /* renamed from: l */
    public volatile boolean f129162l;

    /* renamed from: m */
    public final ConcurrentHashMap f129163m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i10.p0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C33792p0(MediaProjection mediaProjection) {
        C35645f0.m144276p(mediaProjection, "mediaProjection");
        this.f129151a = mediaProjection;
        this.f129154d = 48000;
        this.f129155e = 1;
        this.f129160j = 2;
        this.f129162l = true;
        this.f129163m = new ConcurrentHashMap();
        int i11 = this.f129155e * 2;
        this.f129156f = i11;
        int i12 = this.f129154d / 100;
        this.f129157g = i12;
        int i13 = i11 * i12;
        this.f129158h = i13;
        this.f129159i = ByteBuffer.allocateDirect(i13);
    }

    /* renamed from: b */
    public static final C35487h2 m136767b(C33792p0 c33792p0) throws IllegalStateException, SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-19);
        c33792p0.m136769c();
        return C35487h2.f133515a;
    }

    /* renamed from: a */
    public final int m136768a(int i11) {
        return 16;
    }

    /* renamed from: c */
    public final void m136769c() throws IllegalStateException {
        C37291c.m153262d("ScreenCaptureAudio", "handleAudio: start");
        while (true) {
            Integer numValueOf = null;
            if (this.f129162l) {
                AudioRecord audioRecord = this.f129152b;
                if (audioRecord != null) {
                    ByteBuffer byteBuffer = this.f129159i;
                    numValueOf = Integer.valueOf(audioRecord.read(byteBuffer, byteBuffer.capacity()));
                }
                int iCapacity = this.f129159i.capacity();
                if (numValueOf != null && numValueOf.intValue() == iCapacity) {
                    if (this.f129162l && !this.f129163m.isEmpty()) {
                        Iterator it = this.f129163m.entrySet().iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC33776h0) ((Map.Entry) it.next()).getValue()).mo135712a(this.f129159i.capacity());
                            } catch (Exception e11) {
                                C37291c.m153265g("ScreenCaptureAudio", "handleAudio:  " + e11.getMessage() + " ");
                                this.f129162l = false;
                            }
                        }
                    }
                } else if (numValueOf != null && numValueOf.intValue() == -3) {
                    C37291c.m153265g("ScreenCaptureAudio", "handleAudio:  AudioRecord.ERROR_INVALID_OPERATION ");
                    this.f129162l = false;
                }
            } else {
                try {
                    break;
                } catch (Exception e12) {
                    C37291c.m153265g("ScreenCaptureAudio", "handleAudio: " + e12.getMessage());
                }
            }
        }
        AudioRecord audioRecord2 = this.f129152b;
        if (audioRecord2 != null) {
            audioRecord2.stop();
        }
        AudioRecord audioRecord3 = this.f129152b;
        if (audioRecord3 != null) {
            audioRecord3.release();
        }
        this.f129152b = null;
        C37291c.m153262d("ScreenCaptureAudio", "handleAudio: end");
    }

    /* renamed from: d */
    public final void m136770d(int i11, InterfaceC33776h0 callback) {
        C35645f0.m144276p(callback, "callback");
        C37291c.m153262d("ScreenCaptureAudio", "addCallback: " + i11);
        callback.mo135713a(this.f129159i, this.f129154d, this.f129155e, m136768a(this.f129160j));
        this.f129163m.put(Integer.valueOf(i11), callback);
    }

    /* renamed from: e */
    public final int m136771e() {
        return m136774h(this.f129155e);
    }

    /* renamed from: f */
    public final void m136772f(int i11) {
        C37291c.m153262d("ScreenCaptureAudio", "removeCallback: " + i11);
        this.f129163m.remove(Integer.valueOf(i11));
    }

    /* renamed from: h */
    public final int m136774h(int i11) throws UnsupportedOperationException, IllegalStateException {
        C37291c.m153262d("ScreenCaptureAudio", "startAudioCapture: sampleRate = " + this.f129154d + " , channels = " + i11);
        this.f129155e = i11;
        AudioRecord audioRecord = this.f129152b;
        if (audioRecord != null && audioRecord.getRecordingState() == 3) {
            C37291c.m153262d("ScreenCaptureAudio", "startAudioCapture: audioRecord is recording , return");
            return -1;
        }
        C33786m0.m136762a();
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = C33784l0.m136760a(this.f129151a).addMatchingUsage(1).addMatchingUsage(0).addMatchingUsage(14).build();
        C35645f0.m144275o(audioPlaybackCaptureConfigurationBuild, "build(...)");
        int i12 = i11 == 1 ? 16 : 12;
        this.f129161k = Math.max(AudioRecord.getMinBufferSize(this.f129154d, i12, this.f129160j) * 2, this.f129158h);
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(this.f129160j).setSampleRate(this.f129154d).setChannelMask(i12).build();
        C37291c.m153262d("ScreenCaptureAudio", "startAudioCapture: bufferSizeInBytes==" + this.f129161k);
        C37291c.m153262d("ScreenCaptureAudio", "startAudioCapture: byteBuffer.capacity == " + this.f129159i.capacity());
        try {
            C33788n0.m136764a();
            AudioRecord audioRecordBuild = C33797u.m136801a().setAudioFormat(audioFormatBuild).setBufferSizeInBytes(this.f129161k).setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).build();
            this.f129152b = audioRecordBuild;
            if (audioRecordBuild != null) {
                audioRecordBuild.startRecording();
            }
            this.f129153c = C35438b.m143489c(true, false, null, "CaptureAudio-Thread", 0, new InterfaceC39199a() { // from class: i10.o0
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return C33792p0.m136767b(this.f129149a);
                }
            }, 22, null);
            return 0;
        } catch (Exception e11) {
            C37291c.m153265g("ScreenCaptureAudio", "startCapture: " + e11.getMessage());
            AudioRecord audioRecord2 = this.f129152b;
            if (audioRecord2 != null) {
                audioRecord2.release();
            }
            this.f129152b = null;
            return -1;
        }
    }

    /* renamed from: g */
    public final int m136773g() {
        C37291c.m153262d("ScreenCaptureAudio", "stopAudioCapture: start");
        this.f129162l = false;
        this.f129151a.stop();
        Thread thread = this.f129153c;
        if (thread != null && !ThreadUtils.joinUninterruptibly(thread, C23470c.f86893b)) {
            C37291c.m153265g("ScreenCaptureAudio", "Join of AudioRecordJavaThread timed out");
        }
        this.f129153c = null;
        C37291c.m153262d("ScreenCaptureAudio", "stopAudioCapture: end");
        return 0;
    }
}
