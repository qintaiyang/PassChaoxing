package com.chaoxing.study.contacts.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import ls.InterfaceC37553a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitDeptChangeViewModel extends AndroidViewModel {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.UnitDeptChangeViewModel$a */
    public class C24508a implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93109a;

        public C24508a(final MediatorLiveData val$deptLiveData) {
            this.f93109a = val$deptLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> pTDataApiResponse) {
            if (pTDataApiResponse.m132376g()) {
                TData<String> tData = pTDataApiResponse.f125855c;
                if (tData != null) {
                    this.f93109a.postValue(tData);
                } else {
                    pTDataApiResponse.m132373d();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public LiveData m100206a(Context pContext, String fid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154391N(fid, AccountManager.m97946E().m97969F().getPuid()).observe((LifecycleOwner) pContext, new C24508a(mediatorLiveData));
        return mediatorLiveData;
    }

    public UnitDeptChangeViewModel(@NonNull Application application) {
        super(application);
    }
}
