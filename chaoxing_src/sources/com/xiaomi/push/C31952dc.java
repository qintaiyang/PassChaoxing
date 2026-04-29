package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.LoggerInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31952dc implements LoggerInterface {

    /* renamed from: a */
    private LoggerInterface f122293a;

    /* renamed from: b */
    private LoggerInterface f122294b;

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str) {
        LoggerInterface loggerInterface = this.f122293a;
        if (loggerInterface != null) {
            loggerInterface.log(str);
        }
        LoggerInterface loggerInterface2 = this.f122294b;
        if (loggerInterface2 != null) {
            loggerInterface2.log(str);
        }
    }

    public C31952dc(LoggerInterface loggerInterface, LoggerInterface loggerInterface2) {
        this.f122293a = loggerInterface;
        this.f122294b = loggerInterface2;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String str, Throwable th2) {
        LoggerInterface loggerInterface = this.f122293a;
        if (loggerInterface != null) {
            loggerInterface.log(str, th2);
        }
        LoggerInterface loggerInterface2 = this.f122294b;
        if (loggerInterface2 != null) {
            loggerInterface2.log(str, th2);
        }
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void setTag(String str) {
    }
}
