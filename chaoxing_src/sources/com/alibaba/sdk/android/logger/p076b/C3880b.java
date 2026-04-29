package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.LogLevel;

/* renamed from: com.alibaba.sdk.android.logger.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3880b {

    /* renamed from: a */
    private static final LogLevel f7709a = LogLevel.WARN;

    /* renamed from: b */
    private boolean f7710b = true;

    /* renamed from: c */
    private LogLevel f7711c = f7709a;

    /* renamed from: a */
    public void m8463a(LogLevel logLevel) {
        this.f7711c = logLevel;
    }

    /* renamed from: a */
    public void m8464a(boolean z9) {
        this.f7710b = z9;
    }

    /* renamed from: b */
    public boolean m8465b(LogLevel logLevel) {
        return this.f7710b && logLevel.ordinal() >= this.f7711c.ordinal();
    }
}
