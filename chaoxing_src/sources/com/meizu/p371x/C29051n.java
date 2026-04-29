package com.meizu.p371x;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29051n {

    /* renamed from: c */
    public static final C29051n f109394c = new a();

    /* renamed from: a */
    private boolean f109395a;

    /* renamed from: b */
    private long f109396b;

    /* renamed from: a */
    public void mo116481a() throws IOException {
        if (!Thread.interrupted()) {
            if (this.f109395a && this.f109396b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("thread interrupted");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.x.n$a */
    public class a extends C29051n {
        @Override // com.meizu.p371x.C29051n
        /* renamed from: a */
        public void mo116481a() {
        }
    }
}
