package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.daasuu.mp4compose.composer.AbstractC25382d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25379a extends AbstractC25382d {
    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: c */
    public long mo103721c(long j11, int i11, int i12) {
        return (j11 / (i11 * 1000000)) / i12;
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: a */
    public void mo103719a(int i11, long j11) {
        if (this.f96618j == null) {
            throw new RuntimeException("Buffer received before format!");
        }
        ByteBuffer outputBuffer = i11 == -1 ? null : this.f96611c.getOutputBuffer(i11);
        AbstractC25382d.a aVarPoll = this.f96609a.poll();
        if (aVarPoll == null) {
            aVarPoll = new AbstractC25382d.a();
        }
        aVarPoll.f96619a = i11;
        aVarPoll.f96620b = j11;
        aVarPoll.f96621c = outputBuffer != null ? outputBuffer.asShortBuffer() : null;
        AbstractC25382d.a aVar = this.f96617i;
        if (aVar.f96621c == null) {
            aVar.f96621c = ByteBuffer.allocateDirect(outputBuffer.capacity()).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.f96617i.f96621c.clear().flip();
        }
        this.f96610b.add(aVarPoll);
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: b */
    public boolean mo103720b(long j11) throws MediaCodec.CryptoException {
        int iDequeueInputBuffer;
        ShortBuffer shortBuffer = this.f96617i.f96621c;
        boolean z11 = shortBuffer != null && shortBuffer.hasRemaining();
        if ((this.f96610b.isEmpty() && !z11) || (iDequeueInputBuffer = this.f96612d.dequeueInputBuffer(j11)) < 0) {
            return false;
        }
        ShortBuffer shortBufferAsShortBuffer = this.f96612d.getInputBuffer(iDequeueInputBuffer).asShortBuffer();
        if (z11) {
            this.f96612d.queueInputBuffer(iDequeueInputBuffer, 0, shortBufferAsShortBuffer.position() * 2, m103723e(shortBufferAsShortBuffer), 0);
            return true;
        }
        AbstractC25382d.a aVarPoll = this.f96610b.poll();
        if (aVarPoll.f96619a == -1) {
            this.f96612d.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            return false;
        }
        this.f96612d.queueInputBuffer(iDequeueInputBuffer, 0, shortBufferAsShortBuffer.position() * 2, m103724f(aVarPoll, shortBufferAsShortBuffer), 0);
        this.f96611c.releaseOutputBuffer(aVarPoll.f96619a, false);
        this.f96609a.add(aVarPoll);
        return true;
    }

    /* renamed from: e */
    public final long m103723e(ShortBuffer shortBuffer) {
        ShortBuffer shortBuffer2 = this.f96617i.f96621c;
        int iLimit = shortBuffer2.limit();
        int iRemaining = shortBuffer2.remaining();
        long jMo103721c = this.f96617i.f96620b + mo103721c(shortBuffer2.position(), this.f96614f, this.f96616h);
        shortBuffer.clear();
        shortBuffer2.limit(shortBuffer.capacity());
        shortBuffer.put(shortBuffer2);
        if (iRemaining >= shortBuffer.capacity()) {
            shortBuffer2.clear().limit(0);
            return jMo103721c;
        }
        shortBuffer2.limit(iLimit);
        return jMo103721c;
    }

    /* renamed from: f */
    public final long m103724f(AbstractC25382d.a aVar, ShortBuffer shortBuffer) {
        ShortBuffer shortBuffer2 = aVar.f96621c;
        ShortBuffer shortBuffer3 = this.f96617i.f96621c;
        shortBuffer.clear();
        shortBuffer2.clear();
        if (shortBuffer2.remaining() > shortBuffer.remaining()) {
            shortBuffer2.limit(shortBuffer.capacity());
            shortBuffer.put(shortBuffer2);
            shortBuffer2.limit(shortBuffer2.capacity());
            long jMo103721c = mo103721c(shortBuffer2.position(), this.f96614f, this.f96615g);
            shortBuffer3.put(shortBuffer2);
            shortBuffer3.flip();
            this.f96617i.f96620b = aVar.f96620b + jMo103721c;
        } else {
            shortBuffer.put(shortBuffer2);
        }
        return aVar.f96620b;
    }

    public C25379a(MediaCodec mediaCodec, MediaCodec mediaCodec2, MediaFormat mediaFormat) {
        super(mediaCodec, mediaCodec2, mediaFormat);
    }

    @Override // com.daasuu.mp4compose.composer.AbstractC25382d
    /* renamed from: d */
    public void mo103722d(MediaFormat mediaFormat) {
        super.mo103722d(mediaFormat);
        int i11 = this.f96615g;
        if (i11 != 1 && i11 != 2) {
            throw new UnsupportedOperationException("Input channel count (" + this.f96615g + ") not supported.");
        }
    }
}
