package com.chaoxing.mobile.study.account;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.bean.LoginConfig;
import de.C32518b;
import de.C32535s;
import p746lm.InterfaceC37475a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22101g {

    /* renamed from: b */
    public static C22101g f81550b = new C22101g();

    /* renamed from: a */
    public MediatorLiveData<LoginConfig> f81551a = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.g$a */
    public class a implements Observer<C32518b<DataModel<LoginConfig>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f81552a;

        public a(final LiveData val$configLiveData) {
            this.f81552a = val$configLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<LoginConfig>> apiResponse) {
            DataModel<LoginConfig> dataModel;
            if (!apiResponse.m132375f()) {
                C22101g.this.f81551a.removeSource(this.f81552a);
                if (apiResponse.m132376g() && (dataModel = apiResponse.f125855c) != null) {
                    DataModel<LoginConfig> dataModel2 = dataModel;
                    if (dataModel2.getResult() == 1) {
                        C22101g.this.f81551a.postValue(dataModel2.getData());
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static C22101g m88043b() {
        return f81550b;
    }

    /* renamed from: c */
    public LiveData<LoginConfig> m88044c() {
        return this.f81551a;
    }

    /* renamed from: d */
    public void m88045d() {
        LiveData<C32518b<DataModel<LoginConfig>>> liveDataM154031b = ((InterfaceC37475a) C32535s.m132431c("https://passport2-api.chaoxing.com/").m160426g(InterfaceC37475a.class)).m154031b();
        this.f81551a.addSource(liveDataM154031b, new a(liveDataM154031b));
    }
}
