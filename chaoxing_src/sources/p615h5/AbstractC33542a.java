package p615h5;

import com.chaoxing.aicore.find.bean.FindAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC33542a {

    /* renamed from: a */
    public final List<FindAgent> f128365a = new ArrayList();

    /* renamed from: b */
    public final List<a> f128366b = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h5.a$a */
    public interface a {
        /* renamed from: a */
        void mo20848a();
    }

    /* renamed from: a */
    public void m135773a(a callback) {
        if (this.f128366b.contains(callback)) {
            return;
        }
        this.f128366b.add(callback);
    }

    /* renamed from: b */
    public List<FindAgent> m135774b() {
        return new ArrayList(this.f128365a);
    }

    /* renamed from: c */
    public void m135775c() {
        Iterator<a> it = this.f128366b.iterator();
        while (it.hasNext()) {
            it.next().mo20848a();
        }
    }

    /* renamed from: d */
    public void m135776d(a callback) {
        this.f128366b.add(callback);
    }
}
