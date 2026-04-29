package com.danikula.videocache;

import java.io.ByteArrayInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25451b implements InterfaceC25476r {

    /* renamed from: a */
    public final byte[] f97000a;

    /* renamed from: b */
    public ByteArrayInputStream f97001b;

    @Override // com.danikula.videocache.InterfaceC25476r
    /* renamed from: a */
    public void mo104109a(long j11) throws ProxyCacheException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f97000a);
        this.f97001b = byteArrayInputStream;
        byteArrayInputStream.skip(j11);
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public long length() throws ProxyCacheException {
        return this.f97000a.length;
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public int read(byte[] bArr) throws ProxyCacheException {
        return this.f97001b.read(bArr, 0, bArr.length);
    }

    public C25451b(byte[] bArr) {
        this.f97000a = bArr;
    }

    @Override // com.danikula.videocache.InterfaceC25476r
    public void close() throws ProxyCacheException {
    }
}
