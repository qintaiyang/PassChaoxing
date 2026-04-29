package p1129yo;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yo.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C41732r0 implements Observer {

    /* renamed from: a */
    public final /* synthetic */ MediatorLiveData f151342a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f151342a.postValue((String) obj);
    }
}
