package com.toofifi.mobile.component.play;

import a30.ApplicationC0064a;
import android.hardware.display.VirtualDisplay;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.iflytek.cloud.ErrorCode;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.LogType;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.C30531d;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.p454a.p455a.C30456b;
import com.toofifi.mobile.utils.C30685a;
import com.toofifi.mobile.utils.C30687c;
import com.toofifi.mobile.utils.C30688d;
import com.toofifi.mobile.utils.C30690f;
import i10.C33784l0;
import i10.C33786m0;
import i10.C33788n0;
import i10.C33797u;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t20.C40130a;
import t20.C40140k;
import u20.C40428h;
import u20.C40429i;
import u20.C40430j;
import x20.C41285a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoRecordThread {

    /* renamed from: P */
    public static BlockingQueue<C40140k> f116479P = new ArrayBlockingQueue(16);

    /* renamed from: C */
    public C30567d f116482C;

    /* renamed from: D */
    public C30567d f116483D;

    /* renamed from: G */
    public C30569f f116486G;

    /* renamed from: H */
    public C30571h f116487H;

    /* renamed from: M */
    public C30566c f116492M;

    /* renamed from: O */
    public SocketChannel f116494O;

    /* renamed from: a */
    public MediaProjection f116495a;

    /* renamed from: s */
    public C30565b f116513s;

    /* renamed from: t */
    public DatagramSocket f116514t;

    /* renamed from: v */
    public VirtualDisplay f116516v;

    /* renamed from: b */
    public int f116496b = 30;

    /* renamed from: c */
    public int f116497c = 10;

    /* renamed from: d */
    public int f116498d = 4000000;

    /* renamed from: e */
    public MediaCodec f116499e = null;

    /* renamed from: f */
    public long f116500f = 0;

    /* renamed from: g */
    public long f116501g = 0;

    /* renamed from: h */
    public long f116502h = 10000;

    /* renamed from: i */
    public EnumMediaCodecStatus f116503i = EnumMediaCodecStatus.stoped;

    /* renamed from: j */
    public int f116504j = -1;

    /* renamed from: k */
    public String f116505k = "";

    /* renamed from: l */
    public int f116506l = 0;

    /* renamed from: m */
    public Lock f116507m = new ReentrantLock();

    /* renamed from: n */
    public int f116508n = -1;

    /* renamed from: o */
    public Lock f116509o = new ReentrantLock();

    /* renamed from: p */
    public int f116510p = 10000;

    /* renamed from: q */
    public boolean f116511q = true;

    /* renamed from: r */
    public boolean f116512r = false;

    /* renamed from: u */
    public MediaCodec.BufferInfo f116515u = new MediaCodec.BufferInfo();

    /* renamed from: w */
    public C30576d f116517w = null;

    /* renamed from: x */
    public C30456b f116518x = null;

    /* renamed from: y */
    public Surface f116519y = null;

    /* renamed from: z */
    public int f116520z = 0;

    /* renamed from: A */
    public int f116480A = 0;

    /* renamed from: B */
    public int f116481B = 0;

    /* renamed from: E */
    public int f116484E = 10000;

    /* renamed from: F */
    public boolean f116485F = false;

    /* renamed from: I */
    public int f116488I = 1;

    /* renamed from: J */
    public int f116489J = 1;

    /* renamed from: K */
    public int f116490K = -1;

    /* renamed from: L */
    public Lock f116491L = new ReentrantLock();

    /* renamed from: N */
    public int f116493N = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EnumMediaCodecStatus {
        stoped,
        stoping,
        started,
        starting
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$a */
    public class C30564a implements C41285a.c {
        public C30564a() {
        }

        @Override // x20.C41285a.c
        /* renamed from: a */
        public void mo124016a() {
            Log.e("VideoRecordThread", "ScreenBroadcastReceiver.onScreenOn()");
            if (AppStatusManager.m123664h()) {
                Log.e("VideoRecordThread", "ScreenBroadcastReceiver.onUserPresent() before call startDecoder_v2() tag_MediaCodec_status=" + VideoRecordThread.this.f116503i);
                if (VideoRecordThread.this.f116503i == EnumMediaCodecStatus.stoped) {
                    VideoRecordThread.this.m124004I();
                }
                Log.e("VideoRecordThread", "ScreenBroadcastReceiver.onUserPresent() after call startDecoder_v2() tag_MediaCodec_status=" + VideoRecordThread.this.f116503i);
            }
        }

        @Override // x20.C41285a.c
        /* renamed from: b */
        public void mo124017b() {
            Log.e("VideoRecordThread", "ScreenBroadcastReceiver.onScreenOff()");
        }

        @Override // x20.C41285a.c
        /* renamed from: c */
        public void mo124018c() {
            Log.e("VideoRecordThread", "ScreenBroadcastReceiver.onUserPresent()");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$b */
    public class C30565b extends Thread {

        /* renamed from: a */
        private AudioRecord f116524a;

        /* renamed from: a */
        private MediaCodec.BufferInfo f116525a;

        /* renamed from: a */
        private MediaCodec f116526a;

        /* renamed from: a */
        private MediaFormat f116527a;

        /* renamed from: a */
        C30570g f116528a;

        /* renamed from: a */
        private String f116530a;

        /* renamed from: a */
        private byte[] f116533a;

        /* renamed from: b */
        private int f116534b;

        /* renamed from: b */
        private boolean f116535b;

        /* renamed from: c */
        private int f116536c;

        /* renamed from: a */
        private int f116523a = AudioRecord.getMinBufferSize(48000, 12, 2);

        /* renamed from: a */
        private volatile boolean f116532a = true;

        /* renamed from: c */
        private boolean f116537c = false;

        /* renamed from: d */
        private int f116538d = m124021a(48000);

        /* renamed from: a */
        C40130a f116531a = null;

        /* renamed from: a */
        public int m124021a(int i11) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.put(96000, 0);
            concurrentHashMap.put(88200, 1);
            concurrentHashMap.put(64000, 2);
            concurrentHashMap.put(48000, 3);
            concurrentHashMap.put(Integer.valueOf(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE), 4);
            concurrentHashMap.put(Integer.valueOf(LogType.UNEXP_KNOWN_REASON), 5);
            concurrentHashMap.put(Integer.valueOf(ErrorCode.ERROR_TTS_INVALID_PARA), 6);
            concurrentHashMap.put(22050, 7);
            concurrentHashMap.put(16000, 8);
            concurrentHashMap.put(Integer.valueOf(ErrorCode.MSP_ERROR_HTTP_BASE), 9);
            concurrentHashMap.put(11025, 10);
            concurrentHashMap.put(8000, 11);
            concurrentHashMap.put(7350, 12);
            int iIntValue = ((Integer) concurrentHashMap.get(Integer.valueOf(i11))).intValue();
            System.out.println("getSampleRateIndex() index=" + iIntValue);
            return iIntValue;
        }

        public C30565b(String str, int i11, boolean z11) {
            this.f116530a = str;
            this.f116534b = i11;
            this.f116535b = z11;
        }

        /* renamed from: a */
        private void m124019a(int i11, byte[] bArr) throws MediaCodec.CryptoException {
            MediaCodec mediaCodec = this.f116526a;
            if (mediaCodec != null) {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer = this.f116526a.getInputBuffers()[iDequeueInputBuffer];
                    byteBuffer.clear();
                    byteBuffer.put(bArr);
                    this.f116526a.queueInputBuffer(iDequeueInputBuffer, 0, i11, 0L, 0);
                }
                int iDequeueOutputBuffer = this.f116526a.dequeueOutputBuffer(this.f116525a, 0L);
                while (iDequeueOutputBuffer >= 0) {
                    MediaCodec.BufferInfo bufferInfo = this.f116525a;
                    if ((bufferInfo.flags & 2) != 0) {
                        this.f116526a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        return;
                    }
                    int i12 = bufferInfo.size + 7;
                    this.f116536c = i12;
                    this.f116533a = new byte[i12];
                    ByteBuffer byteBuffer2 = this.f116526a.getOutputBuffers()[iDequeueOutputBuffer];
                    byteBuffer2.position(this.f116525a.offset);
                    MediaCodec.BufferInfo bufferInfo2 = this.f116525a;
                    byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    byte[] bArr2 = this.f116533a;
                    int i13 = this.f116536c;
                    int i14 = this.f116538d;
                    bArr2[0] = -1;
                    bArr2[1] = -7;
                    bArr2[2] = (byte) ((i14 << 2) + 64);
                    bArr2[3] = (byte) ((i13 >> 11) + 128);
                    bArr2[4] = (byte) ((i13 & 2047) >> 3);
                    bArr2[5] = (byte) (((i13 & 7) << 5) + 31);
                    bArr2[6] = -4;
                    byteBuffer2.get(bArr2, 7, this.f116525a.size);
                    byteBuffer2.position(this.f116525a.offset);
                    C40130a c40130aM164338a = C40430j.m164338a();
                    this.f116531a = c40130aM164338a;
                    if (c40130aM164338a == null) {
                        Log.e("VideoRecordThread", "AudioRecoderThread: ObjectManager.allocateAudioDataInfoObj is null, continue!");
                    } else {
                        c40130aM164338a.f146239b = this.f116533a.length;
                        c40130aM164338a.f146238a.clear();
                        this.f116531a.f146238a.position(0);
                        this.f116531a.f146238a.limit(this.f116533a.length);
                        this.f116531a.f146240c = System.currentTimeMillis();
                        System.arraycopy(this.f116533a, 0, this.f116531a.f146238a.array(), 0, this.f116533a.length);
                        if (this.f116528a.m124034a() > 100) {
                            Log.e("VideoRecordThread", "send_aac_data_msg_queue.size() > 100, continue!");
                        } else if (this.f116528a.m124035a(this.f116531a) != 0) {
                        }
                        C40430j.m164342e(this.f116531a);
                        this.f116531a = null;
                    }
                    this.f116526a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    iDequeueOutputBuffer = this.f116526a.dequeueOutputBuffer(this.f116525a, 0L);
                    this.f116533a = null;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            AudioRecord audioRecord;
            Process.setThreadPriority(-19);
            byte[] bArr = new byte[this.f116523a];
            Log.i("VideoRecordThread", "AudioRecoderThread() enter.");
            while (this.f116532a && (audioRecord = this.f116524a) != null) {
                try {
                    int i11 = audioRecord.read(bArr, 0, this.f116523a);
                    if (-3 != i11) {
                        m124019a(i11, bArr);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            Log.i("VideoRecordThread", "AudioRecoderThread() exit.");
        }

        /* renamed from: a */
        public void m124022a() throws IllegalStateException, IOException {
            this.f116537c = false;
            this.f116532a = false;
            VideoRecordThread.m123975F(VideoRecordThread.this);
            if (this.f116535b) {
                VideoRecordThread videoRecordThread = VideoRecordThread.this;
                videoRecordThread.m124013s(videoRecordThread.f116482C);
            }
            AudioRecord audioRecord = this.f116524a;
            if (audioRecord != null) {
                try {
                    audioRecord.stop();
                    this.f116524a.release();
                } catch (IllegalStateException e11) {
                    e11.printStackTrace();
                }
            }
            MediaCodec mediaCodec = this.f116526a;
            if (mediaCodec != null) {
                try {
                    mediaCodec.stop();
                    this.f116526a.release();
                    this.f116526a = null;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            this.f116527a = null;
            this.f116525a = null;
            C30570g c30570g = this.f116528a;
            if (c30570g != null) {
                c30570g.m124036a();
                this.f116528a = null;
            }
        }

        /* renamed from: a */
        public int m124020a() throws UnsupportedOperationException, IllegalStateException, IOException {
            int i11;
            if (this.f116537c) {
                return 1;
            }
            if (this.f116535b) {
                VideoRecordThread videoRecordThread = VideoRecordThread.this;
                if (videoRecordThread.m124010g(this.f116530a, this.f116534b, videoRecordThread.f116482C) != 0) {
                    return 2;
                }
            } else {
                VideoRecordThread.m123997u(VideoRecordThread.this);
            }
            try {
                this.f116525a = new MediaCodec.BufferInfo();
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(AudioEncodeFormat.MIME_AAC, 48000, 2);
                this.f116527a = mediaFormatCreateAudioFormat;
                mediaFormatCreateAudioFormat.setInteger("bitrate", 96000);
                this.f116527a.setInteger("aac-profile", 2);
                this.f116527a.setInteger("max-input-size", 102400);
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(AudioEncodeFormat.MIME_AAC);
                this.f116526a = mediaCodecCreateEncoderByType;
                if (mediaCodecCreateEncoderByType != null) {
                    mediaCodecCreateEncoderByType.configure(this.f116527a, (Surface) null, (MediaCrypto) null, 1);
                    this.f116526a.start();
                    if (Build.VERSION.SDK_INT >= 29) {
                        try {
                            C33786m0.m136762a();
                            AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = C33784l0.m136760a(VideoRecordThread.this.f116495a).addMatchingUsage(1).build();
                            AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(2).setSampleRate(48000).setChannelMask(12).build();
                            C33788n0.m136764a();
                            AudioRecord audioRecordBuild = C33797u.m136801a().setAudioFormat(audioFormatBuild).setBufferSizeInBytes(this.f116523a * 3).setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild).build();
                            this.f116524a = audioRecordBuild;
                            audioRecordBuild.startRecording();
                            i11 = 0;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            i11 = 4;
                        }
                    } else {
                        i11 = 0;
                    }
                    C30570g c30570g = VideoRecordThread.this.new C30570g(this.f116530a, this.f116534b, this.f116535b);
                    this.f116528a = c30570g;
                    c30570g.start();
                    this.f116537c = true;
                    return i11;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
            return 3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$c */
    public class C30566c extends Thread {
        public C30566c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            while (1 == VideoRecordThread.this.f116493N) {
                int iM124015z = VideoRecordThread.this.m124015z();
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j11 = jUptimeMillis - VideoRecordThread.this.f116500f;
                if (-1 != iM124015z) {
                    if (j11 > VideoRecordThread.this.f116502h) {
                        Log.w("VideoRecordThread", "CheckTcpSendTimeOutThread.run() to call sendStopCurPlay(CmdInfo.stop_type_mirror_10s_timeout), span_time=" + j11);
                        UdpService.m123709M0(10);
                    } else if (j11 > C23470c.f86893b && jUptimeMillis - VideoRecordThread.this.f116501g > C23470c.f86893b) {
                        if (VideoRecordThread.this.f116483D.f116542c.equals(C40428h.f147602n)) {
                            Log.i("VideoRecordThread", "CheckTcpSendTimeOutThread.run() to call reconnect, span_time=" + j11 + ", GlobalData.CURRENT_SELECTED_IP=" + C40428h.f147602n);
                            VideoRecordThread videoRecordThread = VideoRecordThread.this;
                            C30567d c30567d = videoRecordThread.f116483D;
                            int iM124010g = videoRecordThread.m124010g(c30567d.f116542c, c30567d.f116543d, c30567d);
                            if (VideoRecordThread.this.f116511q && Build.VERSION.SDK_INT >= 29) {
                                VideoRecordThread videoRecordThread2 = VideoRecordThread.this;
                                if (videoRecordThread2.f116512r && iM124010g == 0) {
                                    C30567d c30567d2 = videoRecordThread2.f116482C;
                                    iM124010g = videoRecordThread2.m124010g(c30567d2.f116542c, c30567d2.f116543d, c30567d2);
                                }
                            }
                            if (iM124010g == 0) {
                                Log.i("VideoRecordThread", "CheckTcpSendTimeOutThread.run() to call restart, span_time=" + j11);
                                ApplicationC0064a.m247b().m253f();
                                VideoRecordThread.this.m124002D();
                                VideoRecordThread.this.m124004I();
                                VideoRecordThread.this.f116501g = jUptimeMillis;
                                Log.i("VideoRecordThread", "CheckTcpSendTimeOutThread.run() before call checkAndReconnectTcp()");
                                C30531d.m123846f();
                                ApplicationC0064a.m247b().f216a.m123790g1();
                                Log.i("VideoRecordThread", "CheckTcpSendTimeOutThread.run() after call checkAndReconnectTcp()");
                            }
                        } else {
                            Log.i("VideoRecordThread", "CheckTcpSendTimeOutThread.run() to call disconnect, span_time=" + j11 + ", GlobalData.CURRENT_SELECTED_IP=" + C40428h.f147602n);
                            VideoRecordThread videoRecordThread3 = VideoRecordThread.this;
                            videoRecordThread3.m124013s(videoRecordThread3.f116483D);
                            if (VideoRecordThread.this.f116511q && Build.VERSION.SDK_INT >= 29) {
                                VideoRecordThread videoRecordThread4 = VideoRecordThread.this;
                                if (videoRecordThread4.f116512r) {
                                    videoRecordThread4.m124013s(videoRecordThread4.f116482C);
                                }
                            }
                        }
                    }
                }
                SystemClock.sleep(1000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$d */
    public class C30567d {

        /* renamed from: a */
        public SocketChannel f116540a;

        /* renamed from: b */
        public int f116541b;

        /* renamed from: c */
        public String f116542c;

        /* renamed from: d */
        public int f116543d;

        /* renamed from: e */
        public Lock f116544e;

        public C30567d(VideoRecordThread videoRecordThread) {
            this.f116540a = null;
            this.f116541b = 0;
            this.f116542c = "";
            this.f116543d = 0;
            this.f116544e = new ReentrantLock();
        }

        public /* synthetic */ C30567d(VideoRecordThread videoRecordThread, C30564a c30564a) {
            this(videoRecordThread);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$e */
    public class C30568e {

        /* renamed from: a */
        public MediaCodec f116545a;

        /* renamed from: b */
        public int f116546b;

        /* renamed from: c */
        public int f116547c;

        /* renamed from: d */
        public String f116548d;

        public C30568e(VideoRecordThread videoRecordThread) {
            this.f116545a = null;
            this.f116546b = -1;
            this.f116547c = -1;
            this.f116548d = "";
        }

        public /* synthetic */ C30568e(VideoRecordThread videoRecordThread, C30564a c30564a) {
            this(videoRecordThread);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$f */
    public class C30569f extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SystemClock.sleep(500L);
                Log.e("VideoRecordThread", "ScreenBroadcastReceiver.getScreenStatus() == 0, before call stopDecoder() tag_MediaCodec_status=" + VideoRecordThread.this.f116503i);
                if (VideoRecordThread.this.f116503i == EnumMediaCodecStatus.started) {
                    VideoRecordThread.this.m124002D();
                }
                Log.e("VideoRecordThread", "ScreenBroadcastReceiver.getScreenStatus() == 0, after call stopDecoder() tag_MediaCodec_status=" + VideoRecordThread.this.f116503i);
                VideoRecordThread.this.f116520z = 0;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C30569f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            String str;
            String str2;
            C30568e c30568e = new C30568e(VideoRecordThread.this, null);
            while (true) {
                C40140k c40140kM164341d = null;
                boolean z11 = false;
                while (1 == VideoRecordThread.this.f116488I) {
                    VideoRecordThread.m123999w(VideoRecordThread.this, c30568e);
                    if (c30568e.f116545a != null) {
                        if (!z11) {
                            c40140kM164341d = C40430j.m164341d();
                            if (c40140kM164341d == null) {
                                Log.e("VideoRecordThread", "ReadH264DataThread-->ObjectManager.allocatePicDataInfoObj is null");
                            } else {
                                z11 = true;
                            }
                        }
                        VideoRecordThread.this.f116507m.lock();
                        int iM124007a = VideoRecordThread.this.m124007a();
                        VideoRecordThread videoRecordThread = VideoRecordThread.this;
                        if (videoRecordThread.f116506l != 0 && videoRecordThread.f116499e != null) {
                            EnumMediaCodecStatus enumMediaCodecStatus = VideoRecordThread.this.f116503i;
                            EnumMediaCodecStatus enumMediaCodecStatus2 = EnumMediaCodecStatus.started;
                            if (enumMediaCodecStatus == enumMediaCodecStatus2 && c30568e.f116547c == VideoRecordThread.this.f116504j && c30568e.f116546b == iM124007a) {
                                int iM246a = ApplicationC0064a.m246a();
                                if (ApplicationC0064a.m250g()) {
                                    str = "ReadH264DataThread-->isScreenOriatationChaged()==true, call resetMediaCodec()";
                                } else if (iM246a != 0) {
                                    str = "ReadH264DataThread-->isScreenCountChaged=" + iM246a + ", cur_receiverScreenCount=" + ((int) C40428h.f147560G) + ", call resetMediaCodec()";
                                } else if (ApplicationC0064a.m249e()) {
                                    str = "ReadH264DataThread-->isReceiverHasWHChaged()==true, cur_AppointWidth=" + C40428h.f147563J + ", cur_AppointHeight=" + C40428h.f147564K + ", call resetMediaCodec()";
                                } else {
                                    try {
                                        int iDequeueOutputBuffer = VideoRecordThread.this.f116499e.dequeueOutputBuffer(VideoRecordThread.this.f116515u, 33000L);
                                        if (iDequeueOutputBuffer < 0) {
                                            byte b11 = C40428h.f147610v;
                                        } else {
                                            int i11 = VideoRecordThread.this.f116515u.size;
                                            if (i11 > 1024000) {
                                                Log.e("VideoRecordThread", "ReadH264DataThread.run() continue by: pic_data_len > ObjectManager.PIC_DATA_SIZE,read pic_data_len=" + i11);
                                            } else {
                                                c40140kM164341d.f146325f = 0;
                                                c40140kM164341d.f146326g = i11;
                                                c40140kM164341d.f146323d.clear();
                                                c40140kM164341d.f146323d.position(0);
                                                c40140kM164341d.f146323d.limit(i11);
                                                VideoRecordThread.this.f116499e.getOutputBuffer(iDequeueOutputBuffer).get(c40140kM164341d.f146323d.array(), 0, i11);
                                                VideoRecordThread.this.f116499e.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                VideoRecordThread.this.f116507m.unlock();
                                                StringBuilder sb2 = c40140kM164341d.f146320a;
                                                sb2.delete(0, sb2.length());
                                                c40140kM164341d.f146320a.append(c30568e.f116548d);
                                                c40140kM164341d.f146321b = c30568e.f116547c;
                                                c40140kM164341d.f146322c = c30568e.f116546b;
                                                c40140kM164341d.f146323d.flip();
                                                c40140kM164341d.f146327h = System.currentTimeMillis();
                                                if (C30690f.m124473a(c40140kM164341d.f146323d.array(), 0) > 0) {
                                                    try {
                                                        if (Build.VERSION.SDK_INT >= 29 && C41285a.m167082a() == 0 && VideoRecordThread.this.f116520z == 0) {
                                                            VideoRecordThread.this.f116520z = 1;
                                                            new Thread(new a()).start();
                                                        }
                                                        if (C40428h.f147568O == 1) {
                                                            C40428h.f147568O = 0;
                                                            if (VideoRecordThread.this.f116503i == enumMediaCodecStatus2) {
                                                                Log.e("VideoRecordThread", "ReadH264DataThread() send I frame now!");
                                                                Bundle bundle = new Bundle();
                                                                bundle.putInt("request-sync", 0);
                                                                VideoRecordThread.this.f116499e.setParameters(bundle);
                                                            }
                                                        }
                                                        VideoRecordThread.f116479P.put(c40140kM164341d);
                                                        System.currentTimeMillis();
                                                    } catch (InterruptedException e11) {
                                                        e11.printStackTrace();
                                                        str2 = "ReadH264DataThread-->call send_h264_data_msg_queue.put(mPicDataInfo) failed.";
                                                    }
                                                } else {
                                                    str2 = "ReadH264DataThread outputBufferIndex=" + iDequeueOutputBuffer + ", pic_data_len=" + i11;
                                                }
                                                Log.e("VideoRecordThread", str2);
                                                c40140kM164341d.f146323d.clear();
                                            }
                                        }
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                Log.e("VideoRecordThread", str);
                                ApplicationC0064a.m247b().m253f();
                                VideoRecordThread.m123980M(VideoRecordThread.this);
                            }
                        }
                        VideoRecordThread.this.f116507m.unlock();
                    }
                }
                Log.e("VideoRecordThread", "ReadH264DataThread-->exit.");
                return;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$g */
    public class C30570g extends Thread {

        /* renamed from: a */
        private int f116551a;

        /* renamed from: a */
        private String f116553a;

        /* renamed from: a */
        private BlockingQueue<C40130a> f116554a = new ArrayBlockingQueue(150);

        /* renamed from: a */
        private boolean f116555a;

        /* renamed from: a */
        public int m124034a() {
            return this.f116554a.size();
        }

        public C30570g(String str, int i11, boolean z11) {
            this.f116553a = str;
            this.f116551a = i11;
            this.f116555a = z11;
        }

        /* renamed from: a */
        public int m124035a(C40130a c40130a) throws InterruptedException {
            try {
                this.f116554a.put(c40130a);
                return 0;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
                return 1;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            C30572i c30572i = new C30572i(VideoRecordThread.this, null);
            byte[] bArr = new byte[BmLocated.HALF_RIGHT_BOTTOM];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, BmLocated.HALF_RIGHT_BOTTOM);
            byte[] bArr2 = {ISO7816.INS_CHANGE_REF_DATA, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0});
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
            while (1 == VideoRecordThread.this.f116489J) {
                try {
                    C40130a c40130aTake = this.f116554a.take();
                    if (c40130aTake != null) {
                        try {
                            if (this.f116555a) {
                                VideoRecordThread.m123976G(VideoRecordThread.this, c30572i);
                                byte[] bArrArray = byteBufferWrap.array();
                                byte[] bArrArray2 = byteBufferWrap2.array();
                                System.arraycopy(C30688d.m124467f(c40130aTake.f146239b), 0, bArrArray, 6, 4);
                                System.arraycopy(C30688d.m124467f(c40130aTake.f146239b), 0, bArrArray2, 10, 4);
                                System.arraycopy(C30688d.m124470i(c40130aTake.f146240c), 0, bArrArray2, 2, 8);
                                ByteBuffer byteBuffer = C40428h.f147610v < 7 ? byteBufferWrap : byteBufferWrap2;
                                byteBuffer.position(0);
                                byteBuffer.limit(byteBuffer.capacity());
                                if (c30572i.f116557a != null) {
                                    c30572i.f116557a.write(byteBuffer);
                                    c30572i.f116557a.write(c40130aTake.f146238a);
                                }
                            } else if (VideoRecordThread.this.f116514t != null) {
                                System.arraycopy(c40130aTake.f146238a.array(), 0, bArr, 0, c40130aTake.f146239b);
                                datagramPacket.setLength(c40130aTake.f146239b);
                                datagramPacket.setAddress(InetAddress.getByName(this.f116553a));
                                datagramPacket.setPort(this.f116551a);
                                VideoRecordThread.this.f116514t.send(datagramPacket);
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        C40430j.m164342e(c40130aTake);
                    }
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                }
            }
        }

        /* renamed from: a */
        public void m124036a() {
            while (this.f116554a.size() > 0) {
                C40430j.m164342e(this.f116554a.poll());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$h */
    public class C30571h extends Thread {
        public C30571h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            C30572i c30572i = new C30572i(VideoRecordThread.this, null);
            byte[] bArr = {ISO7816.INS_CHANGE_REF_DATA, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0});
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
            while (1 == VideoRecordThread.this.f116489J) {
                try {
                    C40140k c40140k = (C40140k) VideoRecordThread.f116479P.take();
                    if (c40140k != null) {
                        VideoRecordThread.this.m124014t(c30572i);
                        int iM124007a = VideoRecordThread.this.m124007a();
                        if (c30572i.f116557a != null && c30572i.f116558b == c40140k.f146321b && c40140k.f146322c == iM124007a) {
                            byte[] bArrArray = byteBufferWrap.array();
                            byte[] bArrArray2 = byteBufferWrap2.array();
                            int iWrite = 0;
                            System.arraycopy(C30688d.m124467f(c40140k.f146326g), 0, bArrArray, 6, 4);
                            System.arraycopy(C30688d.m124467f(c40140k.f146326g), 0, bArrArray2, 10, 4);
                            System.arraycopy(C30688d.m124470i(c40140k.f146327h), 0, bArrArray2, 2, 8);
                            ByteBuffer byteBuffer = C40428h.f147610v < 7 ? byteBufferWrap : byteBufferWrap2;
                            byteBuffer.position(0);
                            byteBuffer.limit(byteBuffer.capacity());
                            try {
                                c30572i.f116557a.write(byteBuffer);
                                c40140k.f146323d.position(c40140k.f146325f);
                                c40140k.f146323d.limit(c40140k.f146326g);
                                try {
                                    SystemClock.uptimeMillis();
                                    if (VideoRecordThread.this.f116485F) {
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
                                        int i11 = c40140k.f146326g;
                                        int i12 = i11 / 8192;
                                        if (i11 % 8192 > 0) {
                                            i12++;
                                        }
                                        int iWrite2 = 0;
                                        for (int i13 = 0; i13 < i12; i13++) {
                                            int i14 = i11 - iWrite2;
                                            if (i14 > 8192) {
                                                i14 = 8192;
                                            }
                                            byteBufferAllocate.clear();
                                            byteBufferAllocate.position(0);
                                            byteBufferAllocate.limit(i14);
                                            byteBufferAllocate = ByteBuffer.wrap(c40140k.f146323d.array(), iWrite2, i14);
                                            iWrite2 += c30572i.f116557a.write(byteBufferAllocate);
                                        }
                                        iWrite = iWrite2;
                                    } else {
                                        iWrite = c30572i.f116557a.write(c40140k.f146323d);
                                    }
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    Log.e("VideoRecordThread", "222 socketChannelDataInfo.client_socket.write ERROR!!! tcp_send_timeout_count = " + VideoRecordThread.this.f116490K + ", write_length = 0");
                                }
                                if (iWrite > 0) {
                                    VideoRecordThread.this.f116500f = SystemClock.uptimeMillis();
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                                C40430j.m164345h(c40140k);
                                Log.e("VideoRecordThread", "socketChannelDataInfo.client_socket.write ERROR!!!, e=" + e12.toString());
                            }
                        }
                        C40430j.m164345h(c40140k);
                    }
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.play.VideoRecordThread$i */
    public class C30572i {

        /* renamed from: a */
        public SocketChannel f116557a;

        /* renamed from: b */
        public int f116558b;

        /* renamed from: c */
        public String f116559c;

        public C30572i(VideoRecordThread videoRecordThread) {
            this.f116557a = null;
            this.f116558b = -1;
            this.f116559c = "";
        }

        public /* synthetic */ C30572i(VideoRecordThread videoRecordThread, C30564a c30564a) {
            this(videoRecordThread);
        }
    }

    /* renamed from: D */
    public void m124002D() {
        Log.e("VideoRecordThread", "====stopDecoder():enter====, who=" + C30685a.m124451u(2));
        Log.e("VideoRecordThread", "====stopDecoder():before MediaCodec_lock.lock()====");
        this.f116507m.lock();
        synchronized (C40429i.m164337a()) {
            try {
                Log.e("VideoRecordThread", "====stopDecoder():after MediaCodec_lock.lock()====");
                if (this.f116518x != null) {
                    Log.e("VideoRecordThread", "====stopDecoder():before call mVideoSurfaceTexture1.release()====");
                    this.f116518x.m123562f();
                    Log.e("VideoRecordThread", "====stopDecoder():after call mVideoSurfaceTexture1.release()====");
                }
                C30576d c30576d = this.f116517w;
                if (c30576d != null) {
                    c30576d.m124084k();
                }
                Log.e("VideoRecordThread", "====stopDecoder():before call mEncoder.stop(),mEncoder=" + this.f116499e);
                MediaCodec mediaCodec = this.f116499e;
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.stop();
                        } catch (IllegalStateException e11) {
                            e11.printStackTrace();
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    this.f116499e.release();
                    this.f116499e = null;
                    this.f116503i = EnumMediaCodecStatus.stoped;
                    Log.e("VideoRecordThread", "====stopDecoder() ok====");
                }
                VirtualDisplay virtualDisplay = this.f116516v;
                if (virtualDisplay != null) {
                    virtualDisplay.release();
                }
                C40429i.m164337a().notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f116506l = 0;
        Log.e("VideoRecordThread", "stopDecoder() setTcpSendTimeoutCount(-1)");
        m124003E(-1);
        this.f116507m.unlock();
        Log.i("screen_count", "stopDecoder() before pre_receiverScreenCount=" + ((int) C40428h.f147561H) + ", cur_receiverScreenCount=" + ((int) C40428h.f147560G));
        C40428h.f147561H = (byte) 0;
        Log.i("screen_count", "stopDecoder() after pre_receiverScreenCount=" + ((int) C40428h.f147561H) + ", cur_receiverScreenCount=" + ((int) C40428h.f147560G));
        Log.e("VideoRecordThread", "====stopDecoder():exit====");
    }

    /* renamed from: N */
    public void m124006N() {
        this.f116488I = 0;
        this.f116489J = 0;
        this.f116493N = 0;
        m124013s(this.f116483D);
        m124002D();
        if (Build.VERSION.SDK_INT >= 29) {
            C41285a.m167084c();
        }
    }

    /* renamed from: t */
    public final void m124014t(C30572i c30572i) {
        c30572i.f116557a = null;
        c30572i.f116558b = 0;
        c30572i.f116559c = "";
        this.f116483D.f116544e.lock();
        if (this.f116483D.f116540a != null) {
            c30572i.f116557a = this.f116483D.f116540a;
            C30567d c30567d = this.f116483D;
            c30572i.f116558b = c30567d.f116541b;
            c30572i.f116559c = c30567d.f116542c;
        }
        this.f116483D.f116544e.unlock();
    }

    /* renamed from: F */
    public static void m123975F(VideoRecordThread videoRecordThread) {
        DatagramSocket datagramSocket = videoRecordThread.f116514t;
        if (datagramSocket != null) {
            try {
                datagramSocket.close();
                videoRecordThread.f116514t.disconnect();
                videoRecordThread.f116514t = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: u */
    public static void m123997u(VideoRecordThread videoRecordThread) throws SocketException {
        DatagramSocket datagramSocket = videoRecordThread.f116514t;
        if (datagramSocket != null) {
            try {
                datagramSocket.close();
                videoRecordThread.f116514t.disconnect();
                videoRecordThread.f116514t = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket();
            videoRecordThread.f116514t = datagramSocket2;
            datagramSocket2.setSendBufferSize(2048);
            videoRecordThread.f116514t.setReuseAddress(true);
            videoRecordThread.f116514t.setBroadcast(true);
        } catch (SocketException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: E */
    public void m124003E(int i11) {
        this.f116491L.lock();
        this.f116490K = i11;
        this.f116491L.unlock();
    }

    /* renamed from: I */
    public final int m124004I() {
        int i11;
        int i12 = C40428h.f147592g;
        int i13 = C40428h.f147594h;
        this.f116480A = i12;
        this.f116481B = i13;
        C30572i c30572i = new C30572i(this, null);
        Log.e("VideoRecordThread", "====startDecoder_v2():enter====");
        Log.e("VideoRecordThread", "====startDecoder_v2():before MediaCodec_lock.lock()====");
        this.f116507m.lock();
        this.f116497c = 86400;
        int i14 = C40428h.f147560G > 2 ? 15 : 25;
        this.f116496b = i14;
        this.f116498d = m124008b(i14);
        synchronized (C40429i.m164337a()) {
            Log.e("VideoRecordThread", "====startDecoder_v2():after MediaCodec_lock.lock()====");
            i11 = 1;
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i12, i13);
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                mediaFormatCreateVideoFormat.setInteger("bitrate", this.f116498d);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f116496b);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 86400);
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
                this.f116499e = mediaCodecCreateEncoderByType;
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                C30456b c30456b = new C30456b(this.f116499e.createInputSurface(), i12, i13, this.f116496b);
                this.f116518x = c30456b;
                this.f116519y = c30456b.m123557a();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("startDecoder_v2() mMediaProjection is null =");
                sb2.append(this.f116495a == null);
                Log.d("VideoRecordThread", sb2.toString());
                this.f116516v = this.f116495a.createVirtualDisplay("VideoRecordThread", i12, i13, C40428h.f147590f, C30687c.m124460a(), this.f116519y, null, null);
                Log.d("VideoRecordThread", "startDecoder_v2() width=" + i12 + ", height=" + i13 + ", DEVICE_DPI_v2=" + C40428h.f147590f);
                this.f116499e.start();
                this.f116503i = EnumMediaCodecStatus.started;
                m124012r(m124007a() + 1);
                m124014t(c30572i);
                this.f116504j = c30572i.f116558b;
                this.f116505k = c30572i.f116559c;
                this.f116506l = 1;
                m124003E(0);
                Log.e("VideoRecordThread", "====startDecoder_v2() ok====");
                C40429i.m164337a().notify();
                i11 = 0;
            } catch (Exception e11) {
                Log.e("VideoRecordThread", "startDecoder_v2() failed, e=" + e11.toString());
                e11.printStackTrace();
            }
        }
        this.f116507m.unlock();
        Log.e("VideoRecordThread", "====startDecoder_v2():exit====, rstResult=" + i11);
        ApplicationC0064a.m248c();
        return i11;
    }

    /* renamed from: a */
    public final int m124007a() {
        this.f116509o.lock();
        int i11 = this.f116508n;
        this.f116509o.unlock();
        return i11;
    }

    /* renamed from: b */
    public final int m124008b(int i11) {
        int i12 = i11 == 15 ? 2145728 : 4000000;
        if (i11 == 20) {
            return 3145728;
        }
        if (i11 == 60) {
            return 8388608;
        }
        return i12;
    }

    /* renamed from: c */
    public int m124009c(MediaProjection mediaProjection, String str, int i11, int i12, boolean z11) {
        int iM124004I;
        int iM124020a;
        Log.e("VideoRecordThread", "startPlayMirror() server_ip=" + str + ",isTcpAudio=" + z11 + ", server_h264_port=" + i11 + ", server_audio_port=" + i12 + ", Build.VERSION.SDK_INT=" + Build.VERSION.SDK_INT);
        this.f116512r = z11;
        this.f116495a = mediaProjection;
        int iM124010g = m124010g(str, i11, this.f116483D);
        int i13 = 1;
        if (iM124010g != 0) {
            Log.e("VideoRecordThread", "startPlay() call openClientSocket failed,server_ip=" + str + ",server_h264_port=" + i11 + ", call_code=" + iM124010g + ", rstResult=1");
            return 1;
        }
        C30564a c30564a = null;
        if (C40428h.f147610v > 1) {
            Log.e("VideoRecordThread", "startPlayMirror() call startDecoder_v2() BuildConfig.encoder_type=1");
            iM124004I = m124004I();
        } else {
            int i14 = C40428h.f147592g;
            int i15 = C40428h.f147594h;
            this.f116480A = i14;
            this.f116481B = i15;
            C30572i c30572i = new C30572i(this, c30564a);
            Log.e("VideoRecordThread", "====startDecoder():enter====");
            Log.e("VideoRecordThread", "====startDecoder():before MediaCodec_lock.lock()====");
            this.f116507m.lock();
            this.f116498d = 4000000;
            this.f116496b = 30;
            this.f116497c = 10;
            synchronized (C40429i.m164337a()) {
                Log.e("VideoRecordThread", "====startDecoder():after MediaCodec_lock.lock()====");
                try {
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i14, i15);
                    mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", this.f116498d);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f116496b);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.f116497c);
                    MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
                    this.f116499e = mediaCodecCreateEncoderByType;
                    mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    C30576d c30576d = new C30576d(i14, i15, this.f116499e.createInputSurface());
                    this.f116517w = c30576d;
                    this.f116519y = c30576d.m124076c();
                    this.f116516v = this.f116495a.createVirtualDisplay("VideoRecordThread", i14, i15, C40428h.f147590f, C30687c.m124460a(), this.f116519y, null, null);
                    Log.d("VideoRecordThread", "startDecoder() width=" + i14 + ",height=" + i15 + ",DEVICE_DPI_v2=" + C40428h.f147590f);
                    this.f116499e.start();
                    this.f116503i = EnumMediaCodecStatus.started;
                    m124012r(m124007a() + 1);
                    m124014t(c30572i);
                    this.f116504j = c30572i.f116558b;
                    this.f116505k = c30572i.f116559c;
                    this.f116506l = 1;
                    m124003E(0);
                    Log.e("VideoRecordThread", "====startDecoder() ok====");
                    C40429i.m164337a().notify();
                    i13 = 0;
                } catch (Exception e11) {
                    Log.e("VideoRecordThread", "startDecoder faild  to sendMirrorStop");
                    e11.printStackTrace();
                }
            }
            this.f116507m.unlock();
            Log.e("VideoRecordThread", "====startDecoder():exit====, rstResult=" + i13);
            ApplicationC0064a.m248c();
            iM124004I = i13;
        }
        if (iM124004I != 0) {
            Log.e("VideoRecordThread", "startPlayMirror() call startDecoder failed,server_ip=" + str + ",server_port=" + i11);
            m124013s(this.f116483D);
            return 2;
        }
        if (this.f116511q && Build.VERSION.SDK_INT >= 29) {
            Log.i("VideoRecordThread", "stopAudioRecoderThread()");
            C30565b c30565b = this.f116513s;
            if (c30565b != null) {
                c30565b.m124022a();
                this.f116513s = null;
            }
            if (this.f116513s == null) {
                C30565b c30565b2 = new C30565b(str, i12, z11);
                this.f116513s = c30565b2;
                iM124020a = c30565b2.m124020a();
                if (iM124020a == 0) {
                    this.f116513s.start();
                }
            } else {
                iM124020a = 0;
            }
            Log.i("VideoRecordThread", "startAudioRecoderThread() callCode=" + iM124020a);
        }
        this.f116500f = SystemClock.uptimeMillis();
        return 0;
    }

    /* renamed from: q */
    public void m124011q() {
        Log.e("VideoRecordThread", "VideoRecordThread, startThread() enter...");
        C30569f c30569f = new C30569f();
        this.f116486G = c30569f;
        c30569f.start();
        C30571h c30571h = new C30571h();
        this.f116487H = c30571h;
        c30571h.start();
        C30566c c30566c = new C30566c();
        this.f116492M = c30566c;
        c30566c.start();
        if (Build.VERSION.SDK_INT >= 29) {
            C41285a.m167085d(ApplicationC0064a.m247b());
            C41285a.m167086e(new C30564a());
        }
        Log.e("VideoRecordThread", "VideoRecordThread, startThread() exit...");
    }

    /* renamed from: r */
    public final void m124012r(int i11) {
        this.f116509o.lock();
        if (this.f116510p < i11) {
            i11 = 1;
        }
        this.f116508n = i11;
        this.f116509o.unlock();
    }

    /* renamed from: s */
    public final void m124013s(C30567d c30567d) throws IOException {
        if (c30567d == null) {
            return;
        }
        c30567d.f116544e.lock();
        Log.e("VideoRecordThread", "closeClientSocket() called by who=" + C30685a.m124451u(2) + ", port=" + c30567d.f116543d + ", ip=" + c30567d.f116542c);
        if (c30567d.f116540a != null) {
            try {
                c30567d.f116540a.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        c30567d.f116540a = null;
        c30567d.f116542c = "";
        c30567d.f116543d = 0;
        c30567d.f116544e.unlock();
    }

    /* renamed from: z */
    public int m124015z() {
        this.f116491L.lock();
        int i11 = this.f116490K;
        this.f116491L.unlock();
        return i11;
    }

    public VideoRecordThread() {
        C30564a c30564a = null;
        this.f116482C = new C30567d(this, c30564a);
        this.f116483D = new C30567d(this, c30564a);
    }

    /* renamed from: G */
    public static void m123976G(VideoRecordThread videoRecordThread, C30572i c30572i) {
        videoRecordThread.getClass();
        c30572i.f116557a = null;
        c30572i.f116558b = 0;
        c30572i.f116559c = "";
        videoRecordThread.f116483D.f116544e.lock();
        if (videoRecordThread.f116483D.f116540a != null) {
            c30572i.f116557a = videoRecordThread.f116482C.f116540a;
            C30567d c30567d = videoRecordThread.f116482C;
            c30572i.f116558b = c30567d.f116541b;
            c30572i.f116559c = c30567d.f116542c;
        }
        videoRecordThread.f116483D.f116544e.unlock();
    }

    /* renamed from: M */
    public static int m123980M(VideoRecordThread videoRecordThread) {
        int i11;
        videoRecordThread.getClass();
        int i12 = C40428h.f147592g;
        int i13 = C40428h.f147594h;
        if (videoRecordThread.f116480A == i12 && videoRecordThread.f116481B == i13) {
            Log.w("VideoRecordThread", "resetMediaCodec() failure, becasue: lastResetMediaCodecWidth=width=" + i12 + ", lastResetMediaCodecHeight=height=" + i13 + ", rstResult=1");
            return 1;
        }
        videoRecordThread.f116480A = i12;
        videoRecordThread.f116481B = i13;
        C30572i c30572i = new C30572i(videoRecordThread, null);
        Log.e("VideoRecordThread", "====resetMediaCodec():enter====");
        Log.e("VideoRecordThread", "====resetMediaCodec():before MediaCodec_lock.lock()====");
        videoRecordThread.f116507m.lock();
        videoRecordThread.f116497c = 86400;
        int i14 = 15;
        int i15 = 2;
        if (C40428h.f147560G > 2) {
            i11 = 15;
        } else {
            i11 = 25;
        }
        videoRecordThread.f116496b = i11;
        videoRecordThread.f116498d = videoRecordThread.m124008b(i11);
        synchronized (C40429i.m164337a()) {
            try {
                Log.e("VideoRecordThread", "====resetMediaCodec():after MediaCodec_lock.lock()====");
                try {
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i12, i13);
                    mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", videoRecordThread.f116498d);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", videoRecordThread.f116496b);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", videoRecordThread.f116497c);
                    if (videoRecordThread.f116499e == null) {
                        videoRecordThread.f116499e = MediaCodec.createEncoderByType("video/avc");
                    } else {
                        if (videoRecordThread.f116518x != null) {
                            Log.e("VideoRecordThread", "====resetMediaCodec():before call mVideoSurfaceTexture1.release()====");
                            videoRecordThread.f116518x.m123562f();
                            Log.e("VideoRecordThread", "====resetMediaCodec():after call mVideoSurfaceTexture1.release()====");
                        }
                        C30576d c30576d = videoRecordThread.f116517w;
                        if (c30576d != null) {
                            c30576d.m124084k();
                        }
                        videoRecordThread.f116499e.reset();
                        videoRecordThread.f116503i = EnumMediaCodecStatus.stoped;
                        VirtualDisplay virtualDisplay = videoRecordThread.f116516v;
                        if (virtualDisplay != null) {
                            virtualDisplay.release();
                        }
                    }
                    videoRecordThread.f116499e.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    Surface surfaceCreateInputSurface = videoRecordThread.f116499e.createInputSurface();
                    if (C40428h.f147560G <= 2) {
                        i14 = 20;
                    }
                    C30456b c30456b = new C30456b(surfaceCreateInputSurface, i12, i13, i14);
                    videoRecordThread.f116518x = c30456b;
                    videoRecordThread.f116519y = c30456b.m123557a();
                    videoRecordThread.f116516v = videoRecordThread.f116495a.createVirtualDisplay("VideoRecordThread", i12, i13, 1, C30687c.m124460a(), videoRecordThread.f116519y, null, null);
                    Log.d("VideoRecordThread", "resetMediaCodec() width=" + i12 + ", height=" + i13 + ", DEVICE_DPI_v2=" + C40428h.f147590f);
                    videoRecordThread.f116499e.start();
                    videoRecordThread.f116503i = EnumMediaCodecStatus.started;
                    videoRecordThread.m124012r(videoRecordThread.m124007a() + 1);
                    videoRecordThread.m124014t(c30572i);
                    videoRecordThread.f116504j = c30572i.f116558b;
                    videoRecordThread.f116505k = c30572i.f116559c;
                    videoRecordThread.f116506l = 1;
                    Log.e("VideoRecordThread", "====resetMediaCodec() ok====");
                    C40429i.m164337a().notify();
                    i15 = 0;
                } catch (Exception e11) {
                    Log.e("VideoRecordThread", "resetMediaCodec() failed, e=" + e11.toString());
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        videoRecordThread.f116507m.unlock();
        Log.e("VideoRecordThread", "====resetMediaCodec():exit====, rstResult=" + i15);
        ApplicationC0064a.m248c();
        return i15;
    }

    /* renamed from: w */
    public static void m123999w(VideoRecordThread videoRecordThread, C30568e c30568e) {
        videoRecordThread.getClass();
        c30568e.f116545a = null;
        c30568e.f116546b = 0;
        c30568e.f116547c = -1;
        c30568e.f116548d = "";
        synchronized (C40429i.m164337a()) {
            MediaCodec mediaCodec = videoRecordThread.f116499e;
            if (mediaCodec != null && videoRecordThread.f116503i == EnumMediaCodecStatus.started) {
                c30568e.f116545a = mediaCodec;
                c30568e.f116546b = videoRecordThread.m124007a();
                c30568e.f116547c = videoRecordThread.f116504j;
                c30568e.f116548d = videoRecordThread.f116505k;
            } else {
                try {
                    C40429i.m164337a().wait(3000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: L */
    public void m124005L() {
        Log.e("VideoRecordThread", "stopPlayMirror() enter...");
        m124013s(this.f116483D);
        m124002D();
        if (this.f116511q && Build.VERSION.SDK_INT >= 29) {
            Log.i("VideoRecordThread", "stopAudioRecoderThread()");
            C30565b c30565b = this.f116513s;
            if (c30565b != null) {
                c30565b.m124022a();
                this.f116513s = null;
            }
        }
        Log.e("VideoRecordThread", "stopPlayMirror() exit...");
    }

    /* renamed from: g */
    public final int m124010g(String str, int i11, C30567d c30567d) throws IOException {
        int i12;
        m124013s(c30567d);
        c30567d.f116544e.lock();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i11);
        try {
            SocketChannel socketChannelOpen = SocketChannel.open();
            this.f116494O = socketChannelOpen;
            socketChannelOpen.socket().setReuseAddress(true);
            this.f116494O.socket().setTcpNoDelay(true);
            this.f116494O.socket().setTrafficClass(16);
            this.f116494O.socket().setSendBufferSize(32768);
            this.f116494O.configureBlocking(true);
            this.f116494O.socket().connect(inetSocketAddress, 2000);
            c30567d.f116540a = this.f116494O;
            c30567d.f116542c = str;
            c30567d.f116543d = i11;
            int i13 = c30567d.f116541b + 1;
            c30567d.f116541b = i13;
            if (this.f116484E < i13) {
                c30567d.f116541b = 1;
            }
            i12 = 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            i12 = 2;
        }
        Log.e("VideoRecordThread", "openClientSocket : server_ip=" + str + ",port=" + i11 + ", rstResult = " + i12);
        c30567d.f116544e.unlock();
        return i12;
    }
}
