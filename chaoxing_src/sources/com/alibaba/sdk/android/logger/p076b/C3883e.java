package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.ILoggerWithControl;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.alibaba.sdk.android.logger.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3883e implements ILogger {

    /* renamed from: a */
    private static final ILogger f7714a = new C3882d();

    /* renamed from: b */
    private ILogger f7715b = f7714a;

    /* renamed from: c */
    private ArrayList<ILogger> f7716c = new ArrayList<>();

    /* renamed from: d */
    private C3880b f7717d;

    /* renamed from: a */
    public void m8467a(ILogger iLogger) {
        if (iLogger == null) {
            this.f7715b = f7714a;
        } else {
            this.f7715b = iLogger;
        }
    }

    /* renamed from: a */
    private boolean m8466a(ILogger iLogger, LogLevel logLevel) {
        if (iLogger == null || !(iLogger instanceof ILoggerWithControl)) {
            return this.f7717d.m8465b(logLevel);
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
    public void m8469b(ILogger iLogger) {
        if (iLogger != null) {
            this.f7716c.add(iLogger);
        }
    }

    /* renamed from: c */
    public void m8470c(ILogger iLogger) {
        if (iLogger != null) {
            this.f7716c.remove(iLogger);
        }
    }

    @Override // com.alibaba.sdk.android.logger.ILogger
    public void print(LogLevel logLevel, String str, String str2) {
        if (m8466a(this.f7715b, logLevel)) {
            try {
                this.f7715b.print(logLevel, str, str2);
            } catch (Throwable unused) {
            }
        }
        try {
            Iterator<ILogger> it = this.f7716c.iterator();
            while (it.hasNext()) {
                ILogger next = it.next();
                if (m8466a(next, logLevel)) {
                    try {
                        next.print(logLevel, str, str2);
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public C3883e(C3880b c3880b) {
        this.f7717d = c3880b;
    }

    /* renamed from: a */
    public boolean m8468a(LogLevel logLevel) {
        if (m8466a(this.f7715b, logLevel)) {
            return true;
        }
        try {
            Iterator<ILogger> it = this.f7716c.iterator();
            while (it.hasNext()) {
                if (m8466a(it.next(), logLevel)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
