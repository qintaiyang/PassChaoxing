package com.chaoxing.mobile.chat.util;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10003a {

    /* renamed from: l */
    public static final String f33461l = "AudioDecode";

    /* renamed from: a */
    public String f33462a;

    /* renamed from: b */
    public MediaCodec f33463b;

    /* renamed from: c */
    public MediaExtractor f33464c;

    /* renamed from: d */
    public ByteBuffer[] f33465d;

    /* renamed from: e */
    public ByteBuffer[] f33466e;

    /* renamed from: f */
    public MediaCodec.BufferInfo f33467f;

    /* renamed from: g */
    public ArrayList<byte[]> f33468g;

    /* renamed from: h */
    public c f33469h;

    /* renamed from: i */
    public boolean f33470i = false;

    /* renamed from: j */
    public byte[] f33471j;

    /* renamed from: k */
    public Thread f33472k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.a$c */
    public interface c {
        /* renamed from: a */
        void m38161a(ArrayList<byte[]> chunkPCMDataContainer);
    }

    /* renamed from: n */
    public final void m38159n() throws MediaCodec.CryptoException {
        c cVar;
        boolean z11 = false;
        while (!z11) {
            try {
                int iDequeueInputBuffer = this.f33463b.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = this.f33463b.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer != null) {
                        int sampleData = this.f33464c.readSampleData(inputBuffer, 0);
                        if (sampleData < 0) {
                            this.f33470i = true;
                            break;
                        } else {
                            this.f33463b.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, this.f33464c.getSampleTime(), 0);
                            this.f33464c.advance();
                        }
                    }
                } else {
                    this.f33470i = true;
                    z11 = true;
                }
                int iDequeueOutputBuffer = this.f33463b.dequeueOutputBuffer(this.f33467f, 10000L);
                while (iDequeueOutputBuffer >= 0) {
                    ByteBuffer outputBuffer = this.f33463b.getOutputBuffer(iDequeueOutputBuffer);
                    MediaCodec.BufferInfo bufferInfo = this.f33467f;
                    if (bufferInfo.size != 0 && outputBuffer != null) {
                        outputBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.f33467f;
                        outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        byte[] bArr = new byte[this.f33467f.size];
                        outputBuffer.get(bArr);
                        outputBuffer.clear();
                        m38153h(bArr);
                        this.f33463b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        iDequeueOutputBuffer = this.f33463b.dequeueOutputBuffer(this.f33467f, 10000L);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f33470i = true;
                z11 = true;
            }
        }
        if (!this.f33470i || (cVar = this.f33469h) == null) {
            return;
        }
        cVar.m38161a(this.f33468g);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (!C10003a.this.f33470i) {
                try {
                    C10003a.this.m38159n();
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C10003a.f33461l, "DecodeRunnable error:", e11);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    public static C10003a m38149f() {
        return new C10003a();
    }

    /* renamed from: d */
    public final byte[] m38150d() {
        synchronized (C10003a.class) {
            try {
                if (this.f33468g.isEmpty()) {
                    return null;
                }
                byte[] bArr = this.f33468g.get(0);
                this.f33468g.remove(bArr);
                return bArr;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public final void m38151e() throws IOException {
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            this.f33464c = mediaExtractor;
            mediaExtractor.setDataSource(this.f33462a);
            int i11 = 0;
            while (true) {
                if (i11 >= this.f33464c.getTrackCount()) {
                    break;
                }
                MediaFormat trackFormat = this.f33464c.getTrackFormat(i11);
                trackFormat.setInteger("bitrate", 2);
                String string = trackFormat.getString("mime");
                if (string.startsWith("audio")) {
                    this.f33464c.selectTrack(i11);
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                    this.f33463b = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                    break;
                }
                i11++;
            }
            MediaCodec mediaCodec = this.f33463b;
            if (mediaCodec == null) {
                C6335d.m22919d().mo22907e(f33461l, "create mediaDecode failed");
                return;
            }
            mediaCodec.start();
            this.f33465d = this.f33463b.getInputBuffers();
            this.f33466e = this.f33463b.getOutputBuffers();
            this.f33467f = new MediaCodec.BufferInfo();
            m38157l("buffers:" + this.f33465d.length);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g */
    public void m38152g() throws IOException {
        if (this.f33462a == null) {
            throw new IllegalArgumentException("srcPath can't be null");
        }
        this.f33468g = new ArrayList<>();
        m38151e();
    }

    /* renamed from: h */
    public final void m38153h(byte[] pcmChunk) {
        synchronized (C10003a.class) {
            this.f33468g.add(pcmChunk);
        }
    }

    /* renamed from: i */
    public void m38154i() {
        try {
            Thread thread = this.f33472k;
            if (thread != null && thread.isAlive()) {
                this.f33472k.interrupt();
                this.f33470i = true;
            }
            MediaCodec mediaCodec = this.f33463b;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.f33463b.release();
                this.f33463b = null;
            }
            MediaExtractor mediaExtractor = this.f33464c;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.f33464c = null;
            }
            if (this.f33469h != null) {
                this.f33469h = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    public void m38155j(String srcPath) {
        this.f33462a = srcPath;
    }

    /* renamed from: k */
    public void m38156k(c onCompleteListener) {
        this.f33469h = onCompleteListener;
    }

    /* renamed from: m */
    public final void m38158m() throws MediaCodec.CryptoException {
        c cVar;
        if (this.f33465d != null) {
            for (int i11 = 0; i11 < this.f33465d.length - 1; i11++) {
                try {
                    int iDequeueInputBuffer = this.f33463b.dequeueInputBuffer(-1L);
                    if (iDequeueInputBuffer < 0) {
                        this.f33470i = true;
                        return;
                    }
                    ByteBuffer byteBuffer = this.f33465d[iDequeueInputBuffer];
                    byteBuffer.clear();
                    int sampleData = this.f33464c.readSampleData(byteBuffer, 0);
                    if (sampleData < 0) {
                        this.f33470i = true;
                    } else {
                        this.f33463b.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, 0L, 0);
                        this.f33464c.advance();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    this.f33470i = true;
                    c cVar2 = this.f33469h;
                    if (cVar2 != null) {
                        cVar2.m38161a(this.f33468g);
                        return;
                    }
                    return;
                }
            }
            int iDequeueOutputBuffer = this.f33463b.dequeueOutputBuffer(this.f33467f, 10000L);
            while (iDequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer2 = this.f33466e[iDequeueOutputBuffer];
                byte[] bArr = new byte[this.f33467f.size];
                byteBuffer2.get(bArr);
                byteBuffer2.clear();
                m38153h(bArr);
                this.f33463b.releaseOutputBuffer(iDequeueOutputBuffer, false);
                iDequeueOutputBuffer = this.f33463b.dequeueOutputBuffer(this.f33467f, 10000L);
            }
            if (!this.f33470i || (cVar = this.f33469h) == null) {
                return;
            }
            cVar.m38161a(this.f33468g);
        }
    }

    /* renamed from: o */
    public void m38160o() {
        Thread thread = new Thread(new b());
        this.f33472k = thread;
        thread.start();
    }

    /* renamed from: l */
    public final void m38157l(String msg) {
        C6335d.m22919d().mo22907e("AudioCodec", msg);
    }
}
