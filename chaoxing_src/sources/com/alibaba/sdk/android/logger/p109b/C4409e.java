package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.ILoggerWithControl;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.alibaba.sdk.android.logger.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4409e implements ILogger {

    /* renamed from: a */
    private static final ILogger f9441a = new C4408d();

    /* renamed from: b */
    private ILogger f9442b = f9441a;

    /* renamed from: c */
    private ArrayList<ILogger> f9443c = new ArrayList<>();

    /* renamed from: d */
    private C4406b f9444d;

    /* renamed from: a */
    public void m11749a(ILogger iLogger) {
        if (iLogger == null) {
            this.f9442b = f9441a;
        } else {
            this.f9442b = iLogger;
        }
    }

    /* renamed from: a */
    private boolean m11748a(ILogger iLogger, LogLevel logLevel) {
        if (iLogger == null || !(iLogger instanceof ILoggerWithControl)) {
            return this.f9444d.m11747b(logLevel);
        }
        try {
            if (((ILoggerWithControl) iLogger).isEnabled()) {
                return ((ILoggerWithControl) iLogger).isPrint(logLevel);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public void m11751b(ILogger iLogger) {
        if (iLogger != null) {
            this.f9443c.add(iLogger);
        }
    }

    /* renamed from: c */
    public void m11752c(ILogger iLogger) {
        if (iLogger != null) {
            this.f9443c.remove(iLogger);
        }
    }

    @Override // com.alibaba.sdk.android.logger.ILogger
    public void print(LogLevel logLevel, String str, String str2) {
        if (m11748a(this.f9442b, logLevel)) {
            try {
                this.f9442b.print(logLevel, str, str2);
            } catch (Throwable unused) {
            }
        }
        try {
            Iterator<ILogger> it = this.f9443c.iterator();
            while (it.hasNext()) {
                ILogger next = it.next();
                if (m11748a(next, logLevel)) {
                    try {
                        next.print(logLevel, str, str2);
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public C4409e(C4406b c4406b) {
        this.f9444d = c4406b;
    }

    /* renamed from: a */
    public boolean m11750a(LogLevel logLevel) {
        if (m11748a(this.f9442b, logLevel)) {
            return true;
        }
        try {
            Iterator<ILogger> it = this.f9443c.iterator();
            while (it.hasNext()) {
                if (m11748a(it.next(), logLevel)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
