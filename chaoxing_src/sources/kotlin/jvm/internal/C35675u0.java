package kotlin.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35675u0 {

    /* renamed from: a */
    public final ArrayList<Object> f133711a;

    /* renamed from: a */
    public void m144437a(Object obj) {
        this.f133711a.add(obj);
    }

    /* renamed from: b */
    public void m144438b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f133711a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f133711a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f133711a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f133711a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f133711a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    /* renamed from: c */
    public int m144439c() {
        return this.f133711a.size();
    }

    /* renamed from: d */
    public Object[] m144440d(Object[] objArr) {
        return this.f133711a.toArray(objArr);
    }

    public C35675u0(int i11) {
        this.f133711a = new ArrayList<>(i11);
    }
}
