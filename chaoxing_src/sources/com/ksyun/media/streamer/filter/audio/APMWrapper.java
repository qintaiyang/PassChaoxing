package com.ksyun.media.streamer.filter.audio;

import android.util.Log;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class APMWrapper {

    /* renamed from: a */
    public static final int f107482a = 0;

    /* renamed from: b */
    public static final int f107483b = 1;

    /* renamed from: c */
    public static final int f107484c = 2;

    /* renamed from: d */
    public static final int f107485d = 3;

    /* renamed from: e */
    public static final int f107486e = 48000;

    /* renamed from: f */
    public static final int f107487f = 2;

    /* renamed from: g */
    public static final int f107488g = 1;

    /* renamed from: h */
    public static boolean f107489h = true;

    /* renamed from: i */
    private static final String f107490i = "APMWrapper";

    /* renamed from: j */
    private static final int f107491j = 0;

    /* renamed from: k */
    private long f107492k;

    /* renamed from: l */
    private AudioBufFormat f107493l;

    private native void attachTo(long j11, int i11, long j12, boolean z11);

    /* renamed from: c */
    private int m114156c(boolean z11) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        return enableVAD(j11, z11);
    }

    private native int config(long j11, int i11, int i12);

    private native long create();

    private native int enableHighPassFilter(long j11, boolean z11);

    private native int enableNs(long j11, boolean z11);

    private native int enableVAD(long j11, boolean z11);

    private native ByteBuffer processStream(long j11, ByteBuffer byteBuffer, int i11);

    private native int read(long j11, ByteBuffer byteBuffer, int i11);

    private native void release(long j11);

    private native int setNsLevel(long j11, int i11);

    private native int setVADLikelihood(long j11, int i11);

    /* renamed from: a */
    public long m114161a() {
        return this.f107492k;
    }

    /* renamed from: b */
    public AudioBufFormat m114164b() {
        return this.f107493l;
    }

    /* renamed from: b */
    private int m114155b(boolean z11) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        return enableHighPassFilter(j11, z11);
    }

    /* renamed from: a */
    public ByteBuffer m114162a(ByteBuffer byteBuffer) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return null;
        }
        return processStream(j11, byteBuffer, byteBuffer.limit());
    }

    static {
        LibraryLoader.load();
        try {
            System.loadLibrary("ksyapm");
        } catch (UnsatisfiedLinkError unused) {
            f107489h = false;
            Log.e(f107490i, "No libksyapm.so! Please check ");
        }
    }

    public APMWrapper() {
        this.f107492k = 0L;
        if (!f107489h) {
            Log.e(f107490i, "native library not loaded!");
            return;
        }
        this.f107492k = create();
        this.f107493l = new AudioBufFormat(1, 48000, 2);
        if (this.f107492k == 0) {
            Log.e(f107490i, "apm create failed ，ret " + this.f107492k);
        }
    }

    /* renamed from: c */
    public void m114165c() {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return;
        }
        release(j11);
    }

    /* renamed from: b */
    private int m114154b(int i11) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        return setVADLikelihood(j11, i11);
    }

    /* renamed from: a */
    public int m114160a(boolean z11) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        return enableNs(j11, z11);
    }

    /* renamed from: a */
    public int m114157a(int i11) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        return setNsLevel(j11, i11);
    }

    /* renamed from: a */
    public int m114158a(int i11, int i12) {
        long j11 = this.f107492k;
        if (j11 == 0) {
            return -1;
        }
        AudioBufFormat audioBufFormat = this.f107493l;
        audioBufFormat.sampleRate = i11;
        audioBufFormat.channels = i12;
        return config(j11, i11, i12);
    }

    /* renamed from: a */
    public void m114163a(int i11, long j11, boolean z11) {
        attachTo(this.f107492k, i11, j11, z11);
    }

    /* renamed from: a */
    public int m114159a(ByteBuffer byteBuffer, int i11) {
        int i12 = read(this.f107492k, byteBuffer, i11);
        if (i12 >= 0) {
            byteBuffer.rewind();
            byteBuffer.limit(i12);
        }
        return i12;
    }
}
