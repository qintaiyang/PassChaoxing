package sj;

import android.database.Observable;
import com.chaoxing.mobile.IResourceInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40060a extends Observable<C40061b> {

    /* renamed from: a */
    public static C40060a f146010a;

    /* renamed from: a */
    public static C40060a m162805a() {
        if (f146010a == null) {
            synchronized (C40060a.class) {
                try {
                    if (f146010a == null) {
                        f146010a = new C40060a();
                    }
                } finally {
                }
            }
        }
        return f146010a;
    }

    /* renamed from: b */
    public void m162806b() {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C40061b) ((Observable) this).mObservers.get(size)).m162808a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m162807c(IResourceInfo resourceInfo) {
        synchronized (((Observable) this).mObservers) {
            try {
                for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                    ((C40061b) ((Observable) this).mObservers.get(size)).mo65895b(resourceInfo);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
