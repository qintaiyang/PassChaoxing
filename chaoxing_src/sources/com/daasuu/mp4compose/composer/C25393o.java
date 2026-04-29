package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.FillModeCustomItem;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.SampleType;
import com.daasuu.mp4compose.filter.C25411i;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p635hv.InterfaceC33698b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25393o {

    /* renamed from: u */
    public static final String f96776u = "VideoComposer";

    /* renamed from: v */
    public static final int f96777v = 0;

    /* renamed from: w */
    public static final int f96778w = 1;

    /* renamed from: x */
    public static final int f96779x = 2;

    /* renamed from: a */
    public final MediaExtractor f96780a;

    /* renamed from: b */
    public final int f96781b;

    /* renamed from: c */
    public final MediaFormat f96782c;

    /* renamed from: d */
    public final C25390l f96783d;

    /* renamed from: e */
    public final MediaCodec.BufferInfo f96784e = new MediaCodec.BufferInfo();

    /* renamed from: f */
    public MediaCodec f96785f;

    /* renamed from: g */
    public MediaCodec f96786g;

    /* renamed from: h */
    public MediaFormat f96787h;

    /* renamed from: i */
    public C25383e f96788i;

    /* renamed from: j */
    public C25384f f96789j;

    /* renamed from: k */
    public boolean f96790k;

    /* renamed from: l */
    public boolean f96791l;

    /* renamed from: m */
    public boolean f96792m;

    /* renamed from: n */
    public boolean f96793n;

    /* renamed from: o */
    public boolean f96794o;

    /* renamed from: p */
    public long f96795p;

    /* renamed from: q */
    public final float f96796q;

    /* renamed from: r */
    public final long f96797r;

    /* renamed from: s */
    public final long f96798s;

    /* renamed from: t */
    public final InterfaceC33698b f96799t;

    /* renamed from: h */
    public boolean m103900h() {
        int iM103893a;
        boolean z11 = false;
        while (m103894b() != 0) {
            z11 = true;
        }
        do {
            iM103893a = m103893a();
            if (iM103893a != 0) {
                z11 = true;
            }
        } while (iM103893a == 1);
        while (m103895c() != 0) {
            z11 = true;
        }
        return z11;
    }

    /* renamed from: a */
    public final int m103893a() {
        boolean z11 = false;
        if (this.f96791l) {
            return 0;
        }
        int iDequeueOutputBuffer = this.f96785f.dequeueOutputBuffer(this.f96784e, 0L);
        if (iDequeueOutputBuffer == -3 || iDequeueOutputBuffer == -2) {
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if ((this.f96784e.flags & 4) != 0) {
            this.f96786g.signalEndOfInputStream();
            this.f96791l = true;
            this.f96784e.size = 0;
        }
        MediaCodec.BufferInfo bufferInfo = this.f96784e;
        if (bufferInfo.size > 0) {
            long j11 = bufferInfo.presentationTimeUs;
            if (j11 >= this.f96797r) {
                long j12 = this.f96798s;
                if (j11 <= j12 || j12 == -1) {
                    z11 = true;
                }
            }
        }
        this.f96785f.releaseOutputBuffer(iDequeueOutputBuffer, z11);
        if (z11) {
            this.f96788i.m103736a();
            this.f96788i.m103738c();
            this.f96789j.m103753e(this.f96784e.presentationTimeUs * 1000);
            this.f96789j.m103754f();
            return 2;
        }
        long j13 = this.f96784e.presentationTimeUs;
        if (j13 == 0) {
            return 2;
        }
        this.f96795p = j13;
        return 2;
    }

    /* renamed from: b */
    public final int m103894b() {
        if (this.f96792m) {
            return 0;
        }
        int iDequeueOutputBuffer = this.f96786g.dequeueOutputBuffer(this.f96784e, 0L);
        if (iDequeueOutputBuffer == -3) {
            return 1;
        }
        if (iDequeueOutputBuffer == -2) {
            if (this.f96787h != null) {
                throw new RuntimeException("Video output format changed twice.");
            }
            MediaFormat outputFormat = this.f96786g.getOutputFormat();
            this.f96787h = outputFormat;
            this.f96783d.m103829c(SampleType.VIDEO, outputFormat);
            this.f96783d.m103828b();
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if (this.f96787h == null) {
            throw new RuntimeException("Could not determine actual output format.");
        }
        MediaCodec.BufferInfo bufferInfo = this.f96784e;
        int i11 = bufferInfo.flags;
        if ((i11 & 4) != 0) {
            this.f96792m = true;
            bufferInfo.set(0, 0, 0L, i11);
        }
        if ((this.f96784e.flags & 2) != 0) {
            this.f96786g.releaseOutputBuffer(iDequeueOutputBuffer, false);
            return 1;
        }
        this.f96783d.m103830d(SampleType.VIDEO, this.f96786g.getOutputBuffer(iDequeueOutputBuffer), this.f96784e);
        this.f96795p = this.f96784e.presentationTimeUs;
        this.f96786g.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return 2;
    }

    /* renamed from: c */
    public final int m103895c() throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        if (this.f96790k) {
            return 0;
        }
        int sampleTrackIndex = this.f96780a.getSampleTrackIndex();
        this.f96799t.debug(f96776u, "drainExtractor trackIndex:" + sampleTrackIndex);
        if ((sampleTrackIndex >= 0 && sampleTrackIndex != this.f96781b) || (iDequeueInputBuffer = this.f96785f.dequeueInputBuffer(0L)) < 0) {
            return 0;
        }
        if (sampleTrackIndex >= 0) {
            long j11 = this.f96795p;
            long j12 = this.f96798s;
            if (j11 < j12 || j12 == -1) {
                this.f96785f.queueInputBuffer(iDequeueInputBuffer, 0, this.f96780a.readSampleData(this.f96785f.getInputBuffer(iDequeueInputBuffer), 0), (long) (this.f96780a.getSampleTime() / this.f96796q), (this.f96780a.getSampleFlags() & 1) != 0 ? 1 : 0);
                this.f96780a.advance();
                return 2;
            }
        }
        this.f96790k = true;
        this.f96785f.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        this.f96780a.unselectTrack(this.f96781b);
        return 0;
    }

    /* renamed from: d */
    public long m103896d() {
        return (long) (this.f96795p * this.f96796q);
    }

    /* renamed from: e */
    public boolean m103897e() {
        return this.f96792m;
    }

    /* renamed from: f */
    public void m103898f() {
        C25383e c25383e = this.f96788i;
        if (c25383e != null) {
            c25383e.m103740e();
            this.f96788i = null;
        }
        C25384f c25384f = this.f96789j;
        if (c25384f != null) {
            c25384f.m103752d();
            this.f96789j = null;
        }
        MediaCodec mediaCodec = this.f96785f;
        if (mediaCodec != null) {
            if (this.f96793n) {
                mediaCodec.stop();
            }
            this.f96785f.release();
            this.f96785f = null;
        }
        MediaCodec mediaCodec2 = this.f96786g;
        if (mediaCodec2 != null) {
            if (this.f96794o) {
                mediaCodec2.stop();
            }
            this.f96786g.release();
            this.f96786g = null;
        }
    }

    /* renamed from: g */
    public void m103899g(C25411i c25411i, Rotation rotation, Size size, Size size2, FillMode fillMode, FillModeCustomItem fillModeCustomItem, boolean z11, boolean z12, EGLContext eGLContext) throws IOException {
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.f96782c.getString("mime"));
            this.f96786g = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(this.f96782c, (Surface) null, (MediaCrypto) null, 1);
            C25384f c25384f = new C25384f(this.f96786g.createInputSurface(), eGLContext);
            this.f96789j = c25384f;
            c25384f.m103751c();
            this.f96786g.start();
            this.f96794o = true;
            MediaFormat trackFormat = this.f96780a.getTrackFormat(this.f96781b);
            this.f96780a.seekTo(this.f96797r, 0);
            if (trackFormat.containsKey("rotation-degrees")) {
                trackFormat.setInteger("rotation-degrees", 0);
            }
            C25383e c25383e = new C25383e(c25411i, this.f96799t);
            this.f96788i = c25383e;
            c25383e.m103747l(rotation);
            this.f96788i.m103746k(size);
            this.f96788i.m103745j(size2);
            this.f96788i.m103741f(fillMode);
            this.f96788i.m103742g(fillModeCustomItem);
            this.f96788i.m103743h(z12);
            this.f96788i.m103744i(z11);
            this.f96788i.m103737b();
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                this.f96785f = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(trackFormat, this.f96788i.m103739d(), (MediaCrypto) null, 0);
                this.f96785f.start();
                this.f96793n = true;
            } catch (IOException e11) {
                throw new IllegalStateException(e11);
            }
        } catch (IOException e12) {
            throw new IllegalStateException(e12);
        }
    }

    public C25393o(@NonNull MediaExtractor mediaExtractor, int i11, @NonNull MediaFormat mediaFormat, @NonNull C25390l c25390l, float f11, long j11, long j12, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96780a = mediaExtractor;
        this.f96781b = i11;
        this.f96782c = mediaFormat;
        this.f96783d = c25390l;
        this.f96796q = f11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f96797r = timeUnit.toMicros(j11);
        this.f96798s = j12 != -1 ? timeUnit.toMicros(j12) : j12;
        this.f96799t = interfaceC33698b;
    }
}
