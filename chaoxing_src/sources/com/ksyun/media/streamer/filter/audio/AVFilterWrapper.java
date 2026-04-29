package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVFilterWrapper {

    /* renamed from: b */
    private static final String f107494b = "AVFilterWrapper";

    /* renamed from: d */
    private static final int f107495d = -1;

    /* renamed from: a */
    public SrcPin<AudioBufFrame> f107496a;

    /* renamed from: e */
    private long f107498e;

    /* renamed from: f */
    private AudioBufFormat f107499f;

    /* renamed from: g */
    private OutputStream f107500g;

    /* renamed from: h */
    private byte[] f107501h;

    /* renamed from: i */
    private float f107502i;

    /* renamed from: c */
    private final boolean f107497c = false;

    /* renamed from: j */
    private long f107503j = 0;

    /* renamed from: k */
    private boolean f107504k = false;

    private native void config(long j11, AudioBufFormat audioBufFormat);

    private native long create();

    private synchronized void onAudioFrame(ByteBuffer byteBuffer, long j11) {
        AudioBufFrame audioBufFrame = new AudioBufFrame(this.f107499f, byteBuffer, j11);
        byteBuffer.order(ByteOrder.nativeOrder());
        if (this.f107496a.isConnected() && !this.f107504k) {
            this.f107496a.onFrameAvailable(audioBufFrame);
        }
    }

    private native boolean process(long j11, ByteBuffer byteBuffer, int i11, long j12);

    private native void release(long j11);

    private native boolean setSpeed(long j11, float f11);

    /* renamed from: a */
    public void m114168a(AudioBufFormat audioBufFormat) {
        this.f107503j = 0L;
        config(this.f107498e, audioBufFormat);
        this.f107499f = audioBufFormat;
        if (this.f107496a.isConnected()) {
            this.f107496a.onFormatChanged(audioBufFormat);
        }
    }

    /* renamed from: b */
    public synchronized void m114170b() {
        this.f107504k = true;
    }

    /* renamed from: c */
    public void m114171c() {
        long j11 = this.f107498e;
        if (j11 != -1) {
            release(j11);
            this.f107498e = -1L;
        }
    }

    static {
        LibraryLoader.load();
    }

    public AVFilterWrapper() {
        this.f107498e = -1L;
        this.f107498e = create();
    }

    /* renamed from: a */
    public synchronized void m114166a() {
        this.f107504k = false;
    }

    /* renamed from: a */
    public void m114167a(float f11) {
        setSpeed(this.f107498e, f11);
        this.f107502i = 1.0f / f11;
        this.f107503j = 0L;
    }

    /* renamed from: a */
    public void m114169a(ByteBuffer byteBuffer, long j11) {
        long j12 = this.f107503j;
        if (j12 == 0) {
            this.f107503j = j11;
        } else {
            j11 = ((long) ((j11 - j12) * this.f107502i)) + j12;
        }
        process(this.f107498e, byteBuffer, byteBuffer.limit(), j11);
    }
}
