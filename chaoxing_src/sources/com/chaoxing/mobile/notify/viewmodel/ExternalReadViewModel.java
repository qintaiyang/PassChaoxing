package com.chaoxing.mobile.notify.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.bean.ExternalReadDetailsInfo;
import com.chaoxing.mobile.notify.bean.ExternalReadListInfo;
import com.chaoxing.mobile.notify.bean.TListNewData;
import de.C32518b;
import de.C32535s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ExternalReadViewModel extends AndroidViewModel {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.viewmodel.ExternalReadViewModel$a */
    public class C19656a implements Observer<C32518b<TListNewData<ExternalReadListInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f72082a;

        /* renamed from: b */
        public final /* synthetic */ Context f72083b;

        public C19656a(final MediatorLiveData val$readLiveData, final Context val$pContext) {
            this.f72082a = val$readLiveData;
            this.f72083b = val$pContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TListNewData<ExternalReadListInfo>> pTDataApiResponse) {
            if (pTDataApiResponse.m132376g()) {
                TListNewData<ExternalReadListInfo> tListNewData = pTDataApiResponse.f125855c;
                if (tListNewData != null) {
                    this.f72082a.postValue(tListNewData);
                } else if (pTDataApiResponse.m132373d()) {
                    C6518a.m23606k(this.f72083b, "获取失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.viewmodel.ExternalReadViewModel$b */
    public class C19657b implements Observer<C32518b<TListNewData<ExternalReadDetailsInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f72085a;

        /* renamed from: b */
        public final /* synthetic */ Context f72086b;

        public C19657b(final MediatorLiveData val$readLiveData, final Context val$pContext) {
            this.f72085a = val$readLiveData;
            this.f72086b = val$pContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TListNewData<ExternalReadDetailsInfo>> pTDataApiResponse) {
            if (pTDataApiResponse.m132376g()) {
                TListNewData<ExternalReadDetailsInfo> tListNewData = pTDataApiResponse.f125855c;
                if (tListNewData != null) {
                    this.f72085a.postValue(tListNewData);
                } else if (pTDataApiResponse.m132373d()) {
                    C6518a.m23606k(this.f72086b, "获取失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public LiveData<TListNewData<ExternalReadDetailsInfo>> m77443a(Context pContext, String type, String sid, String browserType, String offVal, String pageSize) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC19019a) C32535s.m132432d("https://sharewh.chaoxing.com/", true).m160426g(InterfaceC19019a.class)).m74849q(type, sid, browserType, offVal, pageSize).observe((LifecycleOwner) pContext, new C19657b(mediatorLiveData, pContext));
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public LiveData<TListNewData<ExternalReadListInfo>> m77444b(Context pContext, String type, String sid, String needCount) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC19019a) C32535s.m132432d("https://sharewh.chaoxing.com/", true).m160426g(InterfaceC19019a.class)).m74823R(type, sid, needCount).observe((LifecycleOwner) pContext, new C19656a(mediatorLiveData, pContext));
        return mediatorLiveData;
    }

    public ExternalReadViewModel(@NonNull Application application) {
        super(application);
    }
}
