package com.meizu.p371x;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC29049l extends Closeable, Flushable {
    /* renamed from: a */
    void mo116416a(C29039b c29039b, long j11) throws IOException;

    void close() throws IOException;

    @Override // java.io.Flushable
    void flush() throws IOException;
}
