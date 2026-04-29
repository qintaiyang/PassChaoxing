package x00;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41264a {

    /* renamed from: a */
    public int f149966a;

    /* renamed from: b */
    public int f149967b;

    /* renamed from: c */
    public long f149968c;

    /* renamed from: d */
    public int f149969d;

    /* renamed from: e */
    public long f149970e;

    public int getAppMemoryUsageKB() {
        return this.f149966a;
    }

    public int getAppMemoryUsageRatio() {
        return this.f149967b;
    }

    public long getSysMemoryKB() {
        return this.f149970e;
    }

    public long getSysMemoryUsageKB() {
        return this.f149968c;
    }

    public int getSysMemoryUsageRatio() {
        return this.f149969d;
    }

    public void setAppMemoryUsageKB(int i11) {
        this.f149966a = i11;
    }

    public void setAppMemoryUsageRatio(int i11) {
        this.f149967b = i11;
    }

    public void setSysMemoryKB(long j11) {
        this.f149970e = j11;
    }

    public void setSysMemoryUsageKB(long j11) {
        this.f149968c = j11;
    }

    public void setSysMemoryUsageRatio(int i11) {
        this.f149969d = i11;
    }

    public String toString() {
        return "MemoryInfo{appMemoryUsageKB=" + this.f149966a + ", appMemoryUsageRatio=" + this.f149967b + ", sysMemoryUsageKB=" + this.f149968c + ", sysMemoryUsageRatio=" + this.f149969d + ", sysMemoryKB=" + this.f149970e + '}';
    }
}
