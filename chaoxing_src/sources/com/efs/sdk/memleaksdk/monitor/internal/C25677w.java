package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.io.InterruptedIOException;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25677w {

    /* renamed from: a */
    public static final C25677w f98188a = new C25677w() { // from class: com.efs.sdk.memleaksdk.monitor.internal.w.1
        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25677w
        /* renamed from: a */
        public void mo105039a() throws IOException {
        }
    };

    /* renamed from: b */
    private boolean f98189b;

    /* renamed from: c */
    private long f98190c;

    /* renamed from: a */
    public void mo105039a() throws IOException {
        if (!Thread.interrupted()) {
            if (this.f98189b && this.f98190c - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        throw new InterruptedIOException("thread interrupted");
    }
}
