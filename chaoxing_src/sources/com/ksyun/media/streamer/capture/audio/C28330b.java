package com.ksyun.media.streamer.capture.audio;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.audio.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28330b implements InterfaceC28329a {

    /* renamed from: a */
    private int f107015a;

    /* renamed from: b */
    private int f107016b;

    /* renamed from: c */
    private int f107017c;

    /* renamed from: d */
    private long f107018d;

    /* renamed from: e */
    private int f107019e = 0;

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113891a(float f11) {
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: b */
    public int mo113893b() {
        return 0;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113892a(boolean z11) {
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: d */
    public long mo113895d() {
        return 0L;
    }

    public C28330b(int i11, int i12, int i13) {
        this.f107015a = i11;
        this.f107016b = i12 * 2;
        this.f107017c = (i13 * 1000) / i11;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113889a() {
        this.f107019e = 0;
        this.f107018d = System.nanoTime() / 1000;
        return 0;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113890a(ByteBuffer byteBuffer, int i11) throws InterruptedException {
        int i12;
        if (byteBuffer == null || byteBuffer.capacity() < i11) {
            return 0;
        }
        while (true) {
            i12 = this.f107019e;
            if (i12 >= i11) {
                break;
            }
            try {
                Thread.sleep(this.f107017c);
                long jNanoTime = System.nanoTime() / 1000;
                this.f107019e += m113896a(jNanoTime - this.f107018d);
                this.f107018d = jNanoTime;
            } catch (InterruptedException unused) {
                return 0;
            }
        }
        this.f107019e = i12 - i11;
        for (int i13 = 0; i13 < i11; i13++) {
            byteBuffer.put(i13, (byte) 0);
        }
        byteBuffer.limit(i11);
        byteBuffer.rewind();
        return i11;
    }

    /* renamed from: a */
    private int m113896a(long j11) {
        return (int) (((this.f107015a * j11) / 1000000) * this.f107016b);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: c */
    public void mo113894c() {
    }
}
