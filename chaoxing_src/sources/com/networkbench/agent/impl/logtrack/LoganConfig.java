package com.networkbench.agent.impl.logtrack;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LoganConfig {

    /* renamed from: i */
    protected static final int f111340i = 7;

    /* renamed from: j */
    private static final long f111341j = 86400000;

    /* renamed from: k */
    private static final long f111342k = 1048576;

    /* renamed from: l */
    private static final long f111343l = 604800000;

    /* renamed from: m */
    private static final long f111344m = 10485760;

    /* renamed from: n */
    private static final long f111345n = 52428800;

    /* renamed from: o */
    private static final int f111346o = 500;

    /* renamed from: a */
    String f111347a;

    /* renamed from: b */
    String f111348b;

    /* renamed from: c */
    long f111349c;

    /* renamed from: d */
    long f111350d;

    /* renamed from: e */
    long f111351e;

    /* renamed from: f */
    long f111352f;

    /* renamed from: g */
    byte[] f111353g;

    /* renamed from: h */
    byte[] f111354h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        String f111355a;

        /* renamed from: b */
        String f111356b;

        /* renamed from: e */
        byte[] f111359e;

        /* renamed from: f */
        byte[] f111360f;

        /* renamed from: c */
        long f111357c = 10485760;

        /* renamed from: d */
        long f111358d = 604800000;

        /* renamed from: g */
        long f111361g = 52428800;

        public LoganConfig build() {
            LoganConfig loganConfig = new LoganConfig();
            loganConfig.m118709a(this.f111355a);
            loganConfig.m118715b(this.f111356b);
            loganConfig.m118711b(this.f111357c);
            loganConfig.m118717c(this.f111361g);
            loganConfig.m118705a(this.f111358d);
            loganConfig.m118716b(this.f111359e);
            loganConfig.m118710a(this.f111360f);
            return loganConfig;
        }

        public Builder setCachePath(String str) {
            this.f111355a = str;
            return this;
        }

        public Builder setEncryptIV16(byte[] bArr) {
            this.f111360f = bArr;
            return this;
        }

        public Builder setEncryptKey16(byte[] bArr) {
            this.f111359e = bArr;
            return this;
        }

        public Builder setMinSDCard(long j11) {
            this.f111361g = j11;
            return this;
        }

        public Builder setPath(String str) {
            this.f111356b = str;
            return this;
        }

        public Builder setDay(long j11) {
            this.f111358d = j11 * 86400000;
            return this;
        }

        public Builder setMaxFile(long j11) {
            this.f111357c = j11 * 1048576;
            return this;
        }
    }

    private LoganConfig() {
        this.f111349c = 10485760L;
        this.f111350d = 604800000L;
        this.f111351e = 500L;
        this.f111352f = 52428800L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m118717c(long j11) {
        this.f111352f = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m118715b(String str) {
        this.f111348b = str;
    }

    /* renamed from: a */
    public boolean m118719a() {
        return (TextUtils.isEmpty(this.f111347a) || TextUtils.isEmpty(this.f111348b) || this.f111353g == null || this.f111354h == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118709a(String str) {
        this.f111347a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m118711b(long j11) {
        this.f111349c = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118705a(long j11) {
        this.f111350d = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m118716b(byte[] bArr) {
        this.f111353g = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118710a(byte[] bArr) {
        this.f111354h = bArr;
    }
}
