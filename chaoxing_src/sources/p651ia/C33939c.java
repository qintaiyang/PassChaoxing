package p651ia;

import com.chaoxing.android.provider.columns.MediaColumns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ia.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33939c implements InterfaceC33940d {

    /* renamed from: a */
    public long f129387a;

    /* renamed from: b */
    public long f129388b;

    @Override // p651ia.InterfaceC33940d
    /* renamed from: a */
    public boolean mo41023a(MediaColumns columns) {
        if (this.f129387a == -1 || columns.getSize() >= this.f129387a) {
            return this.f129388b == -1 || columns.getSize() <= this.f129388b;
        }
        return false;
    }

    public C33939c(long minSize, long maxSize) {
        this.f129387a = minSize < 0 ? -1L : minSize;
        this.f129388b = maxSize < 0 ? -1L : maxSize;
    }
}
