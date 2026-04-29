package p407z;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7841b {

    /* renamed from: a */
    public final List<C7861v> f24347a = new ArrayList();

    /* renamed from: a */
    public void m25889a(C7861v c7861v) {
        this.f24347a.add(c7861v);
    }

    /* renamed from: b */
    public void m25890b(Path path) {
        for (int size = this.f24347a.size() - 1; size >= 0; size--) {
            C6006j.m20240b(path, this.f24347a.get(size));
        }
    }
}
