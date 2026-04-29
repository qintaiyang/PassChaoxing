package p392x4;

import com.chaoxing.aicommon.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7753c implements InterfaceC7754d {

    /* renamed from: a */
    public long f23804a;

    /* renamed from: b */
    public long f23805b;

    @Override // p392x4.InterfaceC7754d
    /* renamed from: a */
    public boolean mo25378a(MediaColumns columns) {
        if (this.f23804a == -1 || columns.getSize() >= this.f23804a) {
            return this.f23805b == -1 || columns.getSize() <= this.f23805b;
        }
        return false;
    }

    public C7753c(long minSize, long maxSize) {
        this.f23804a = minSize < 0 ? -1L : minSize;
        this.f23805b = maxSize < 0 ? -1L : maxSize;
    }
}
