package com.baidu.p168vi;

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
    private static Handler f13690a = new HandlerC4835a();

    /* renamed from: b */
    private volatile AudioRecord f13691b;

    /* renamed from: c */
    private int f13692c;

    /* renamed from: d */
    private int f13693d;

    /* renamed from: e */
    private int f13694e;

    /* renamed from: f */
    private boolean f13695f;

    /* renamed from: g */
    private int f13696g;

    /* renamed from: h */
    private int f13697h;

    /* renamed from: i */
    private volatile boolean f13698i = false;

    /* renamed from: j */
    private Object f13699j = new Object();

    /* renamed from: k */
    private Thread f13700k = new C4836b(AudioRecorder.class.getSimpleName() + "-Record");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.AudioRecorder$b */
    public class C4836b extends Thread {
        public C4836b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IllegalStateException, SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-19);
            AudioRecorder.this.f13691b.startRecording();
            int i9 = 0;
            while (AudioRecorder.this.f13698i) {
                byte[] bArr = new byte[AudioRecorder.this.f13696g];
                if (AudioRecorder.this.f13691b != null) {
                    i9 = AudioRecorder.this.f13691b.read(bArr, 0, AudioRecorder.this.f13696g);
                }
                if (i9 == -3 || i9 == -2 || i9 == -1 || i9 == 0) {
                    AudioRecorder.this.m13654a();
                } else {
                    AudioRecorder.this.m13656a(bArr, i9);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.vi.AudioRecorder$c */
    public class C4837c {

        /* renamed from: a */
        AudioRecorder f13702a;

        /* renamed from: b */
        byte[] f13703b;

        /* renamed from: c */
        int f13704c;

        public C4837c(AudioRecorder audioRecorder, byte[] bArr, int i9) {
            this.f13702a = audioRecorder;
            this.f13703b = bArr;
            this.f13704c = i9;
        }
    }

    public native void onReadData(byte[] bArr, int i9);

    public native void onReadError();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.vi.AudioRecorder$a */
    public static class HandlerC4835a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AudioRecorder audioRecorder = ((C4837c) message.obj).f13702a;
            int i9 = message.what;
            if (i9 != 1) {
                if (i9 == 2 && audioRecorder.f13698i) {
                    audioRecorder.onReadError();
                }
            } else if (audioRecorder.f13698i) {
                C4837c c4837c = (C4837c) message.obj;
                audioRecorder.onReadData(c4837c.f13703b, c4837c.f13704c);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AudioRecorder(int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f13695f = true;
        if (i11 == 8) {
            this.f13694e = 3;
        } else {
            this.f13694e = 2;
        }
        if (i12 == 2) {
            this.f13693d = 3;
        } else {
            this.f13693d = 2;
        }
        this.f13695f = i15 == 1;
        this.f13692c = i10;
        this.f13697h = i13;
        this.f13696g = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13654a() {
        if (this.f13695f) {
            C4837c c4837c = new C4837c(this, null, 0);
            Handler handler = f13690a;
            handler.sendMessage(handler.obtainMessage(2, c4837c));
        } else if (this.f13698i) {
            onReadError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13656a(byte[] bArr, int i9) {
        if (this.f13695f) {
            C4837c c4837c = new C4837c(this, bArr, i9);
            Handler handler = f13690a;
            handler.sendMessage(handler.obtainMessage(1, c4837c));
        } else if (this.f13698i) {
            onReadData(bArr, i9);
        }
    }
}
