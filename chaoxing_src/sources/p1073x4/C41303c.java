package p1073x4;

import com.chaoxing.aicommon.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41303c implements InterfaceC41304d {

    /* renamed from: a */
    public long f150026a;

    /* renamed from: b */
    public long f150027b;

    @Override // p1073x4.InterfaceC41304d
    /* renamed from: a */
    public boolean mo167090a(MediaColumns columns) {
        if (this.f150026a == -1 || columns.getSize() >= this.f150026a) {
            return this.f150027b == -1 || columns.getSize() <= this.f150027b;
        }
        return false;
    }

    public C41303c(long minSize, long maxSize) {
        this.f150026a = minSize < 0 ? -1L : minSize;
        this.f150027b = maxSize < 0 ? -1L : maxSize;
    }
}
