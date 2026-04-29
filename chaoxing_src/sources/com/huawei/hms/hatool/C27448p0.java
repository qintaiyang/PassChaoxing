package com.huawei.hms.hatool;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27448p0 {

    /* renamed from: a */
    private long f103311a = 1800000;

    /* renamed from: b */
    private volatile boolean f103312b = false;

    /* renamed from: c */
    private a f103313c = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.p0$a */
    public class a {

        /* renamed from: a */
        String f103314a = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");

        /* renamed from: b */
        boolean f103315b;

        /* renamed from: c */
        private long f103316c;

        /* renamed from: b */
        private void m110373b(long j11) {
            C27460v.m110474c("hmsSdk", "getNewSession() session is flush!");
            String string = UUID.randomUUID().toString();
            this.f103314a = string;
            this.f103314a = string.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            this.f103314a += "_" + j11;
            this.f103316c = j11;
            this.f103315b = true;
        }

        /* renamed from: a */
        public void m110375a(long j11) {
            if (C27448p0.this.f103312b) {
                C27448p0.this.f103312b = false;
                m110373b(j11);
            } else if (m110374b(this.f103316c, j11) || m110372a(this.f103316c, j11)) {
                m110373b(j11);
            } else {
                this.f103316c = j11;
                this.f103315b = false;
            }
        }

        public a(long j11) {
            this.f103314a += "_" + j11;
            this.f103316c = j11;
            this.f103315b = true;
            C27448p0.this.f103312b = false;
        }

        /* renamed from: a */
        private boolean m110372a(long j11, long j12) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j11);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j12);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        /* renamed from: b */
        private boolean m110374b(long j11, long j12) {
            return j12 - j11 >= C27448p0.this.f103311a;
        }
    }

    /* renamed from: a */
    public String m110369a() {
        a aVar = this.f103313c;
        if (aVar != null) {
            return aVar.f103314a;
        }
        C27460v.m110479f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    /* renamed from: a */
    public void m110370a(long j11) {
        a aVar = this.f103313c;
        if (aVar != null) {
            aVar.m110375a(j11);
        } else {
            C27460v.m110474c("hmsSdk", "Session is first flush");
            this.f103313c = new a(j11);
        }
    }

    /* renamed from: b */
    public boolean m110371b() {
        a aVar = this.f103313c;
        if (aVar != null) {
            return aVar.f103315b;
        }
        C27460v.m110479f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
