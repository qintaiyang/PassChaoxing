package p227h5;

import com.chaoxing.aicore.find.bean.FindAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5985a {

    /* renamed from: a */
    public final List<FindAgent> f18676a = new ArrayList();

    /* renamed from: b */
    public final List<a> f18677b = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h5.a$a */
    public interface a {
        /* renamed from: a */
        void mo17589a();
    }

    /* renamed from: a */
    public void m20142a(a callback) {
        if (this.f18677b.contains(callback)) {
            return;
        }
        this.f18677b.add(callback);
    }

    /* renamed from: b */
    public List<FindAgent> m20143b() {
        return new ArrayList(this.f18676a);
    }

    /* renamed from: c */
    public void m20144c() {
        Iterator<a> it = this.f18677b.iterator();
        while (it.hasNext()) {
            it.next().mo17589a();
        }
    }

    /* renamed from: d */
    public void m20145d(a callback) {
        this.f18677b.add(callback);
    }
}
