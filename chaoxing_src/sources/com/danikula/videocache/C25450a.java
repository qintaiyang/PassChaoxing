package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25450a implements InterfaceC25452c {

    /* renamed from: a */
    public volatile byte[] f96998a;

    /* renamed from: b */
    public volatile boolean f96999b;

    public C25450a() {
        this(new byte[0]);
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public void complete() {
        this.f96999b = true;
    }

    public C25450a(byte[] bArr) {
        this.f96998a = (byte[]) C25472n.m104208d(bArr);
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    /* renamed from: a */
    public void mo104107a(byte[] bArr, int i11) throws ProxyCacheException {
        C25472n.m104208d(this.f96998a);
        C25472n.m104206b(i11 >= 0 && i11 <= bArr.length);
        byte[] bArrCopyOf = Arrays.copyOf(this.f96998a, this.f96998a.length + i11);
        System.arraycopy(bArr, 0, bArrCopyOf, this.f96998a.length, i11);
        this.f96998a = bArrCopyOf;
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public long available() throws ProxyCacheException {
        return this.f96998a.length;
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    /* renamed from: b */
    public int mo104108b(byte[] bArr, long j11, int i11) throws ProxyCacheException {
        if (j11 >= this.f96998a.length) {
            return -1;
        }
        if (j11 <= 2147483647L) {
            return new ByteArrayInputStream(this.f96998a).read(bArr, (int) j11, i11);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j11);
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public boolean isCompleted() {
        return this.f96999b;
    }

    @Override // com.danikula.videocache.InterfaceC25452c
    public void close() throws ProxyCacheException {
    }
}
