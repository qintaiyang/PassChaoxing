package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25380b extends AbstractC25382d {

    /* renamed from: x */
    public static final String f96582x = "AUDIO_CHANNEL_WITH_SONIC";

    /* renamed from: o */
    public C25392n f96583o;

    /* renamed from: p */
    public float f96584p;

    /* renamed from: q */
    public boolean f96585q;

    /* renamed from: r */
    public int f96586r;

    /* renamed from: s */
    public long f96587s;

    /* renamed from: t */
    public int f96588t;

    /* renamed from: u */
    public ByteBuffer f96589u;

    /* renamed from: v */
    public boolean f96590v;

    /* renamed from: w */
    public boolean f96591w;

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: c */
    public long mo103721c(long j11, int i11, int i12) {
        return (long) (((j11 * 1.0f) * 1000000.0f) / ((i11 * 1.0f) * i12));
    }

    /* renamed from: f */
    public final boolean m103726f(int i11) {
        this.f96590v = false;
        return m103728h(null, i11);
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: a */
    public void mo103719a(int i11, long j11) {
        if (this.f96618j == null) {
            throw new RuntimeException("Buffer received before format!");
        }
        ByteBuffer outputBuffer = i11 == -1 ? null : this.f96611c.getOutputBuffer(i11);
        if (outputBuffer == null) {
            this.f96583o.m103883q();
            this.f96585q = true;
        } else {
            m103732l(outputBuffer.asShortBuffer());
            this.f96588t = i11;
            this.f96585q = false;
            this.f96611c.releaseOutputBuffer(i11, false);
        }
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: b */
    public boolean mo103720b(long j11) {
        C25392n c25392n = this.f96583o;
        if (c25392n == null || !this.f96590v || (!this.f96585q && c25392n.m103854P() == 0)) {
            m103731k();
            return false;
        }
        if (!this.f96585q && this.f96584p < 1.0f && this.f96583o.m103854P() > 0 && this.f96583o.m103854P() * this.f96616h < this.f96586r) {
            m103731k();
            return false;
        }
        int iDequeueInputBuffer = this.f96612d.dequeueInputBuffer(j11);
        if (iDequeueInputBuffer < 0) {
            return false;
        }
        return this.f96584p < 1.0f ? m103730j(iDequeueInputBuffer) : m103725e(iDequeueInputBuffer);
    }

    /* renamed from: e */
    public final boolean m103725e(int i11) {
        int iM103854P = this.f96583o.m103854P();
        int i12 = this.f96616h * iM103854P;
        int i13 = this.f96586r;
        if (i12 >= i13) {
            return m103729i(i13, i11);
        }
        if (i12 > 0 && i12 < i13) {
            return m103729i(i12, i11);
        }
        if (this.f96585q && iM103854P == 0) {
            return m103726f(i11);
        }
        return false;
    }

    /* renamed from: g */
    public boolean m103727g() {
        return this.f96588t != -1;
    }

    /* renamed from: h */
    public final boolean m103728h(short[] sArr, int i11) throws MediaCodec.CryptoException {
        ShortBuffer shortBufferAsShortBuffer = this.f96612d.getInputBuffer(i11).asShortBuffer();
        shortBufferAsShortBuffer.clear();
        if (sArr == null) {
            this.f96612d.queueInputBuffer(i11, 0, 0, 0L, 4);
            return false;
        }
        shortBufferAsShortBuffer.put(sArr);
        long length = this.f96587s + sArr.length;
        this.f96587s = length;
        this.f96612d.queueInputBuffer(i11, 0, sArr.length * 2, mo103721c(length, this.f96614f, this.f96616h), 0);
        return false;
    }

    /* renamed from: i */
    public final boolean m103729i(int i11, int i12) {
        short[] sArr = new short[i11];
        this.f96583o.m103849K(sArr, i11 / this.f96616h);
        return m103728h(sArr, i12);
    }

    /* renamed from: j */
    public final boolean m103730j(int i11) {
        int iM103854P = this.f96583o.m103854P() * this.f96616h;
        int i12 = this.f96586r;
        if (iM103854P >= i12) {
            return m103729i(i12, i11);
        }
        boolean z11 = this.f96585q;
        if (z11 && iM103854P > 0 && iM103854P < i12) {
            return m103729i(iM103854P, i11);
        }
        if (z11 && iM103854P == 0) {
            return m103726f(i11);
        }
        return false;
    }

    /* renamed from: k */
    public final void m103731k() {
        if (this.f96588t != -1) {
            this.f96588t = -1;
        }
    }

    public C25380b(MediaCodec mediaCodec, MediaCodec mediaCodec2, MediaFormat mediaFormat, float f11, boolean z11) {
        super(mediaCodec, mediaCodec2, mediaFormat);
        this.f96583o = null;
        this.f96585q = false;
        this.f96586r = 2048;
        this.f96587s = 0L;
        this.f96588t = -1;
        this.f96589u = null;
        this.f96590v = true;
        this.f96591w = z11;
        this.f96584p = f11;
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: d */
    public void mo103722d(MediaFormat mediaFormat) {
        super.mo103722d(mediaFormat);
        if (this.f96615g <= 2) {
            this.f96583o = new C25392n(this.f96614f, this.f96616h);
            this.f96585q = false;
            this.f96587s = 0L;
            this.f96590v = true;
            this.f96589u = ByteBuffer.allocateDirect(this.f96586r * 16).order(ByteOrder.nativeOrder());
            if (this.f96591w) {
                this.f96583o.m103859U(this.f96584p);
                return;
            } else {
                this.f96583o.m103860V(this.f96584p);
                return;
            }
        }
        throw new UnsupportedOperationException("Input channel count (" + this.f96615g + ") not supported.");
    }

    /* renamed from: l */
    public final void m103732l(ShortBuffer shortBuffer) {
        int iCapacity = shortBuffer.capacity();
        short[] sArr = new short[iCapacity];
        shortBuffer.get(sArr);
        shortBuffer.rewind();
        this.f96583o.m103868b0(sArr, iCapacity / this.f96616h);
    }
}
