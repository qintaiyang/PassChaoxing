package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.LogLevel;

/* renamed from: com.alibaba.sdk.android.logger.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4406b {

    /* renamed from: a */
    private static final LogLevel f9436a = LogLevel.WARN;

    /* renamed from: b */
    private boolean f9437b = true;

    /* renamed from: c */
    private LogLevel f9438c = f9436a;

    /* renamed from: a */
    public void m11745a(LogLevel logLevel) {
        this.f9438c = logLevel;
    }

    /* renamed from: a */
    public void m11746a(boolean z11) {
        this.f9437b = z11;
    }

    /* renamed from: b */
    public boolean m11747b(LogLevel logLevel) {
        return this.f9437b && logLevel.ordinal() >= this.f9438c.ordinal();
    }
}
