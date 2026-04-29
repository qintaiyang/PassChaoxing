package anet.channel.strategy;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ConnHistoryItem implements Serializable {

    /* renamed from: a */
    byte f2302a = 0;

    /* renamed from: b */
    long f2303b = 0;

    /* renamed from: c */
    long f2304c = 0;

    /* renamed from: a */
    public void m2564a(boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - (z11 ? this.f2303b : this.f2304c) > 10000) {
            this.f2302a = (byte) ((this.f2302a << 1) | (!z11 ? 1 : 0));
            if (z11) {
                this.f2303b = jCurrentTimeMillis;
            } else {
                this.f2304c = jCurrentTimeMillis;
            }
        }
    }

    /* renamed from: b */
    public boolean m2565b() {
        return (this.f2302a & 1) == 1;
    }

    /* renamed from: d */
    public boolean m2567d() {
        long j11 = this.f2303b;
        long j12 = this.f2304c;
        if (j11 <= j12) {
            j11 = j12;
        }
        return j11 != 0 && System.currentTimeMillis() - j11 > 86400000;
    }

    /* renamed from: c */
    public boolean m2566c() {
        if (m2563a() < 3 || System.currentTimeMillis() - this.f2304c > 300000) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public int m2563a() {
        int i11 = 0;
        for (int i12 = this.f2302a & 255; i12 > 0; i12 >>= 1) {
            i11 += i12 & 1;
        }
        return i11;
    }
}
