package com.danikula.videocache;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC25452c {
    /* renamed from: a */
    void mo104107a(byte[] bArr, int i11) throws ProxyCacheException;

    long available() throws ProxyCacheException;

    /* renamed from: b */
    int mo104108b(byte[] bArr, long j11, int i11) throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;

    boolean isCompleted();
}
