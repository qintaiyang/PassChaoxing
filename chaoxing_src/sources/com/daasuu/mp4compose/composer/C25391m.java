package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import com.daasuu.mp4compose.SampleType;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25391m implements InterfaceC25385g {

    /* renamed from: A */
    public static final int f96717A = 2;

    /* renamed from: x */
    public static final SampleType f96718x = SampleType.AUDIO;

    /* renamed from: y */
    public static final int f96719y = 0;

    /* renamed from: z */
    public static final int f96720z = 1;

    /* renamed from: a */
    public final MediaExtractor f96721a;

    /* renamed from: b */
    public final C25390l f96722b;

    /* renamed from: c */
    public long f96723c;

    /* renamed from: d */
    public final int f96724d;

    /* renamed from: e */
    public final MediaFormat f96725e;

    /* renamed from: g */
    public MediaCodec f96727g;

    /* renamed from: h */
    public MediaCodec f96728h;

    /* renamed from: i */
    public MediaFormat f96729i;

    /* renamed from: j */
    public boolean f96730j;

    /* renamed from: k */
    public boolean f96731k;

    /* renamed from: l */
    public boolean f96732l;

    /* renamed from: m */
    public boolean f96733m;

    /* renamed from: n */
    public boolean f96734n;

    /* renamed from: o */
    public C25380b f96735o;

    /* renamed from: p */
    public final float f96736p;

    /* renamed from: q */
    public final boolean f96737q;

    /* renamed from: r */
    public final long f96738r;

    /* renamed from: s */
    public final long f96739s;

    /* renamed from: u */
    public boolean f96741u;

    /* renamed from: v */
    public int f96742v;

    /* renamed from: w */
    public long f96743w;

    /* renamed from: f */
    public final MediaCodec.BufferInfo f96726f = new MediaCodec.BufferInfo();

    /* renamed from: t */
    public int f96740t = 0;

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    /* renamed from: a */
    public boolean mo103733a() {
        boolean z11 = false;
        while (m103836e(0L) != 0) {
            z11 = true;
        }
        while (!this.f96735o.m103727g()) {
            int iM103835d = m103835d(0L);
            if (iM103835d != 0) {
                z11 = true;
            }
            if (iM103835d != 1) {
                break;
            }
        }
        while (this.f96735o.mo103720b(0L)) {
            z11 = true;
        }
        while (m103837f(0L) != 0) {
            z11 = true;
        }
        return z11;
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    /* renamed from: b */
    public void mo103734b() throws IOException {
        this.f96721a.selectTrack(this.f96724d);
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.f96725e.getString("mime"));
            this.f96728h = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(this.f96725e, (Surface) null, (MediaCrypto) null, 1);
            this.f96728h.start();
            this.f96734n = true;
            MediaFormat trackFormat = this.f96721a.getTrackFormat(this.f96724d);
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                this.f96727g = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                this.f96727g.start();
                this.f96733m = true;
                this.f96735o = new C25380b(this.f96727g, this.f96728h, this.f96725e, this.f96736p, this.f96737q);
            } catch (IOException e11) {
                throw new IllegalStateException(e11);
            }
        } catch (IOException e12) {
            throw new IllegalStateException(e12);
        }
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    /* renamed from: c */
    public long mo103735c() {
        return (long) (this.f96723c * this.f96736p);
    }

    /* renamed from: d */
    public final int m103835d(long j11) {
        if (this.f96731k) {
            return 0;
        }
        int iDequeueOutputBuffer = this.f96727g.dequeueOutputBuffer(this.f96726f, j11);
        if (iDequeueOutputBuffer != -3) {
            if (iDequeueOutputBuffer != -2) {
                if (iDequeueOutputBuffer == -1) {
                    return 0;
                }
                MediaCodec.BufferInfo bufferInfo = this.f96726f;
                if ((bufferInfo.flags & 4) != 0) {
                    this.f96731k = true;
                    this.f96735o.mo103719a(-1, 0L);
                    return 2;
                }
                if (bufferInfo.size <= 0) {
                    return 2;
                }
                this.f96735o.mo103719a(iDequeueOutputBuffer, bufferInfo.presentationTimeUs);
                return 2;
            }
            this.f96735o.mo103722d(this.f96727g.getOutputFormat());
        }
        return 1;
    }

    /* renamed from: e */
    public final int m103836e(long j11) {
        if (this.f96732l) {
            return 0;
        }
        int iDequeueOutputBuffer = this.f96728h.dequeueOutputBuffer(this.f96726f, j11);
        if (iDequeueOutputBuffer == -3) {
            return 1;
        }
        if (iDequeueOutputBuffer == -2) {
            if (this.f96729i != null) {
                throw new RuntimeException("Audio output format changed twice.");
            }
            MediaFormat outputFormat = this.f96728h.getOutputFormat();
            this.f96729i = outputFormat;
            this.f96741u = AudioEncodeFormat.MIME_AAC.equals(outputFormat.getString("mime"));
            this.f96722b.m103829c(f96718x, this.f96729i);
            return 1;
        }
        if (iDequeueOutputBuffer == -1) {
            return 0;
        }
        if (this.f96729i == null) {
            throw new RuntimeException("Could not determine actual output format.");
        }
        MediaCodec.BufferInfo bufferInfo = this.f96726f;
        int i11 = bufferInfo.flags;
        if ((i11 & 4) != 0) {
            this.f96732l = true;
            bufferInfo.set(0, 0, 0L, i11);
        }
        if ((this.f96726f.flags & 2) != 0) {
            this.f96728h.releaseOutputBuffer(iDequeueOutputBuffer, false);
            return 1;
        }
        this.f96722b.m103830d(f96718x, this.f96728h.getOutputBuffer(iDequeueOutputBuffer), this.f96726f);
        this.f96723c = this.f96726f.presentationTimeUs;
        this.f96728h.releaseOutputBuffer(iDequeueOutputBuffer, false);
        return 2;
    }

    /* renamed from: f */
    public final int m103837f(long j11) throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        if (this.f96730j) {
            return 0;
        }
        int sampleTrackIndex = this.f96721a.getSampleTrackIndex();
        if ((sampleTrackIndex >= 0 && sampleTrackIndex != this.f96724d) || (iDequeueInputBuffer = this.f96727g.dequeueInputBuffer(j11)) < 0) {
            return 0;
        }
        if (sampleTrackIndex >= 0) {
            long j12 = this.f96723c;
            long j13 = this.f96739s;
            if (j12 < j13 || j13 == -1) {
                this.f96727g.queueInputBuffer(iDequeueInputBuffer, 0, this.f96721a.readSampleData(this.f96727g.getInputBuffer(iDequeueInputBuffer), 0), this.f96721a.getSampleTime(), (this.f96721a.getSampleFlags() & 1) != 0 ? 1 : 0);
                this.f96721a.advance();
                this.f96740t++;
                return 2;
            }
        }
        this.f96730j = true;
        this.f96727g.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        this.f96721a.unselectTrack(this.f96724d);
        return 0;
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    public boolean isFinished() {
        return this.f96732l;
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    public void release() {
        MediaCodec mediaCodec = this.f96727g;
        if (mediaCodec != null) {
            if (this.f96733m) {
                mediaCodec.stop();
            }
            this.f96727g.release();
            this.f96727g = null;
        }
        MediaCodec mediaCodec2 = this.f96728h;
        if (mediaCodec2 != null) {
            if (this.f96734n) {
                mediaCodec2.stop();
            }
            this.f96728h.release();
            this.f96728h = null;
        }
    }

    public C25391m(MediaExtractor mediaExtractor, int i11, MediaFormat mediaFormat, C25390l c25390l, float f11, boolean z11, long j11, long j12) {
        this.f96721a = mediaExtractor;
        this.f96724d = i11;
        this.f96725e = mediaFormat;
        this.f96722b = c25390l;
        this.f96736p = f11;
        this.f96737q = z11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f96738r = timeUnit.toMicros(j11);
        this.f96739s = j12 != -1 ? timeUnit.toMicros(j12) : j12;
    }
}
