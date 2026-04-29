package com.networkbench.agent.impl.plugin.p422g.p423a.p424a;

import androidx.exifinterface.media.ExifInterface;
import java.util.Locale;
import me.leolin.shortcutbadger.impl.AdwHomeBadger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29606c {

    /* renamed from: a */
    public static final int f111816a = 1;

    /* renamed from: b */
    public static final int f111817b = 5;

    /* renamed from: c */
    public final String f111818c;

    /* renamed from: d */
    public final int f111819d;

    /* renamed from: e */
    public final int f111820e;

    /* renamed from: f */
    public final long f111821f;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C29606c)) {
            C29606c c29606c = (C29606c) obj;
            if (this.f111818c.equals(c29606c.f111818c) && this.f111819d == c29606c.f111819d && this.f111820e == c29606c.f111820e && this.f111821f == c29606c.f111821f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m119107a() {
        return this.f111819d == 1;
    }

    public String toString() {
        String str;
        int i11 = this.f111819d;
        if (i11 == 1) {
            str = ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
        } else if (i11 == 5) {
            str = AdwHomeBadger.f139227c;
        } else {
            str = "type-" + this.f111819d;
        }
        return String.format(Locale.ENGLISH, "%s\t%s\t%d", str, this.f111818c, Integer.valueOf(this.f111820e));
    }

    public C29606c(String str, int i11, int i12, long j11) {
        this.f111818c = str;
        this.f111819d = i11;
        this.f111820e = i12;
        this.f111821f = j11;
    }
}
