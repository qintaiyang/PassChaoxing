package i80;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC33877a {

    /* renamed from: a */
    public final DataSetObservable f129239a = new DataSetObservable();

    /* renamed from: a */
    public abstract int mo21812a();

    /* renamed from: b */
    public abstract InterfaceC33879c mo21813b(Context context);

    /* renamed from: c */
    public abstract InterfaceC33880d mo21814c(Context context, int i11);

    /* renamed from: d */
    public float m136929d(Context context, int i11) {
        return 1.0f;
    }

    /* renamed from: e */
    public final void m136930e() {
        this.f129239a.notifyChanged();
    }

    /* renamed from: f */
    public final void m136931f() {
        this.f129239a.notifyInvalidated();
    }

    /* renamed from: g */
    public final void m136932g(DataSetObserver dataSetObserver) {
        this.f129239a.registerObserver(dataSetObserver);
    }

    /* renamed from: h */
    public final void m136933h(DataSetObserver dataSetObserver) {
        this.f129239a.unregisterObserver(dataSetObserver);
    }
}
