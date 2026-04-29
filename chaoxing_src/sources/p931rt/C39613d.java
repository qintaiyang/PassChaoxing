package p931rt;

import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39613d extends AbstractC39612c {

    /* renamed from: b */
    public long f143789b;

    @Override // p931rt.AbstractC39612c
    /* renamed from: f */
    public boolean mo160815f(File file, long totalSize, int totalCount) {
        return ((float) totalSize) / 1024.0f <= ((float) this.f143789b);
    }

    /* renamed from: i */
    public void m160817i(long maxSizeKB) {
        this.f143789b = maxSizeKB;
    }
}
