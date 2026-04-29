package p1140z;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p641i0.C33739j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41797b {

    /* renamed from: a */
    public final List<C41817v> f151607a = new ArrayList();

    /* renamed from: a */
    public void m169070a(C41817v c41817v) {
        this.f151607a.add(c41817v);
    }

    /* renamed from: b */
    public void m169071b(Path path) {
        for (int size = this.f151607a.size() - 1; size >= 0; size--) {
            C33739j.m136669b(path, this.f151607a.get(size));
        }
    }
}
