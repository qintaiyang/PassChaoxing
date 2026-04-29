package com.baidu.p201vi;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AudioRecorder {

    /* renamed from: a */
    @SuppressLint({"HandlerLeak"})
    private static Handler f15417a = new HandlerC5361a();

    /* renamed from: b */
    private volatile AudioRecord f15418b;

    /* renamed from: c */
    private int f15419c;

    /* renamed from: d */
    private int f15420d;

    /* renamed from: e */
    private int f15421e;

    /* renamed from: f */
    private boolean f15422f;

    /* renamed from: g */
    private int f15423g;

    /* renamed from: h */
    private int f15424h;

    /* renamed from: i */
    private volatile boolean f15425i = false;

    /* renamed from: j */
    private Object f15426j = new Object();

    /* renamed from: k */
    private Thread f15427k = new C5362b(AudioRecorder.class.getSimpleName() + "-Record");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.AudioRecorder$b */
    public class C5362b extends Thread {
        public C5362b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException, SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-19);
            AudioRecorder.this.f15418b.startRecording();
            int i11 = 0;
            while (AudioRecorder.this.f15425i) {
                byte[] bArr = new byte[AudioRecorder.this.f15423g];
                if (AudioRecorder.this.f15418b != null) {
                    i11 = AudioRecorder.this.f15418b.read(bArr, 0, AudioRecorder.this.f15423g);
                }
                if (i11 == -3 || i11 == -2 || i11 == -1 || i11 == 0) {
                    AudioRecorder.this.m16935a();
                } else {
                    AudioRecorder.this.m16937a(bArr, i11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.AudioRecorder$c */
    public class C5363c {

        /* renamed from: a */
        AudioRecorder f15429a;

        /* renamed from: b */
        byte[] f15430b;

        /* renamed from: c */
        int f15431c;

        public C5363c(AudioRecorder audioRecorder, byte[] bArr, int i11) {
            this.f15429a = audioRecorder;
            this.f15430b = bArr;
            this.f15431c = i11;
        }
    }

    public native void onReadData(byte[] bArr, int i11);

    public native void onReadError();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.AudioRecorder$a */
    public static class HandlerC5361a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AudioRecorder audioRecorder = ((C5363c) message.obj).f15429a;
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 == 2 && audioRecorder.f15425i) {
                    audioRecorder.onReadError();
                }
            } else if (audioRecorder.f15425i) {
                C5363c c5363c = (C5363c) message.obj;
                audioRecorder.onReadData(c5363c.f15430b, c5363c.f15431c);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AudioRecorder(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f15422f = true;
        if (i13 == 8) {
            this.f15421e = 3;
        } else {
            this.f15421e = 2;
        }
        if (i14 == 2) {
            this.f15420d = 3;
        } else {
            this.f15420d = 2;
        }
        this.f15422f = i17 == 1;
        this.f15419c = i12;
        this.f15424h = i15;
        this.f15423g = i16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16935a() {
        if (this.f15422f) {
            C5363c c5363c = new C5363c(this, null, 0);
            Handler handler = f15417a;
            handler.sendMessage(handler.obtainMessage(2, c5363c));
        } else if (this.f15425i) {
            onReadError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16937a(byte[] bArr, int i11) {
        if (this.f15422f) {
            C5363c c5363c = new C5363c(this, bArr, i11);
            Handler handler = f15417a;
            handler.sendMessage(handler.obtainMessage(1, c5363c));
        } else if (this.f15425i) {
            onReadData(bArr, i11);
        }
    }
}
