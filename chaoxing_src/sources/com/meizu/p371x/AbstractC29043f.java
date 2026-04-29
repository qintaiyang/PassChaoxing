package com.meizu.p371x;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC29043f implements InterfaceC29049l {

    /* renamed from: a */
    private final InterfaceC29049l f109372a;

    @Override // com.meizu.p371x.InterfaceC29049l
    /* renamed from: a */
    public void mo116416a(C29039b c29039b, long j11) throws IOException {
        this.f109372a.mo116416a(c29039b, j11);
    }

    @Override // com.meizu.p371x.InterfaceC29049l, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f109372a.close();
    }

    @Override // com.meizu.p371x.InterfaceC29049l, java.io.Flushable
    public void flush() throws IOException {
        this.f109372a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f109372a.toString() + ")";
    }

    public AbstractC29043f(InterfaceC29049l interfaceC29049l) {
        if (interfaceC29049l != null) {
            this.f109372a = interfaceC29049l;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
