package com.chaoxing.mobile.conferencesw.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.chaoxing.mobile.conferencesw.bean.VirtureBgBean;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p515dg.C32589a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseVirtureBgViewModel extends AndroidViewModel {

    /* renamed from: a */
    public List<VirtureBgBean> f38914a;

    /* renamed from: b */
    public VirtureBgBean f38915b;

    /* renamed from: c */
    public VirtureBgBean f38916c;

    /* renamed from: d */
    public String f38917d;

    /* renamed from: e */
    public MediatorLiveData<List<VirtureBgBean>> f38918e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.OnlineCourseVirtureBgViewModel$a */
    public class C11419a implements Observer<C32518b<TDataListNew<VirtureBgBean>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f38919a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f38920b;

        public C11419a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f38919a = val$mediatorLiveData;
            this.f38920b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListNew<VirtureBgBean>> tDataListOldApiResponse) {
            if (tDataListOldApiResponse.m132375f()) {
                return;
            }
            this.f38919a.removeSource(this.f38920b);
            TDataListNew<VirtureBgBean> tDataListNew = tDataListOldApiResponse.f125855c;
            if (tDataListOldApiResponse.m132376g()) {
                if (tDataListNew != null && tDataListNew.getResult() == 1 && tDataListNew.getData() != null) {
                    OnlineCourseVirtureBgViewModel.this.f38914a.clear();
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel.f38914a.add(onlineCourseVirtureBgViewModel.f38916c);
                    OnlineCourseVirtureBgViewModel.this.f38914a.addAll(tDataListNew.getData());
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel2 = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel2.f38914a.add(onlineCourseVirtureBgViewModel2.f38915b);
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel3 = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel3.f38918e.postValue(onlineCourseVirtureBgViewModel3.f38914a);
                } else {
                    OnlineCourseVirtureBgViewModel.this.f38914a.clear();
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel4 = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel4.f38914a.add(onlineCourseVirtureBgViewModel4.f38916c);
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel5 = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel5.f38914a.add(onlineCourseVirtureBgViewModel5.f38915b);
                    OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel6 = OnlineCourseVirtureBgViewModel.this;
                    onlineCourseVirtureBgViewModel6.f38918e.postValue(onlineCourseVirtureBgViewModel6.f38914a);
                }
            } else {
                OnlineCourseVirtureBgViewModel.this.f38914a.clear();
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel7 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel7.f38914a.add(onlineCourseVirtureBgViewModel7.f38916c);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel8 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel8.f38914a.add(onlineCourseVirtureBgViewModel8.f38915b);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel9 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel9.f38918e.postValue(onlineCourseVirtureBgViewModel9.f38914a);
            }
            if (tDataListNew == null) {
                tDataListNew = new TDataListNew<>();
            }
            this.f38919a.postValue(tDataListNew);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.OnlineCourseVirtureBgViewModel$b */
    public class C11420b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f38922a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f38923b;

        /* renamed from: c */
        public final /* synthetic */ VirtureBgBean f38924c;

        public C11420b(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final VirtureBgBean val$bgBean) {
            this.f38922a = val$mediatorLiveData;
            this.f38923b = val$liveData;
            this.f38924c = val$bgBean;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataListOldApiResponse) {
            if (tDataListOldApiResponse.m132375f()) {
                return;
            }
            this.f38922a.removeSource(this.f38923b);
            TData<String> tData = tDataListOldApiResponse.f125855c;
            if (tDataListOldApiResponse.m132376g() && tData != null && tData.getResult() == 1) {
                OnlineCourseVirtureBgViewModel.this.m43856h(this.f38924c);
                if (TextUtils.equals(OnlineCourseVirtureBgViewModel.this.f38917d, C3030c.m4697f(this.f38924c.getUrl()))) {
                    OnlineCourseVirtureBgViewModel.this.m43857i("");
                }
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel.f38918e.postValue(onlineCourseVirtureBgViewModel.f38914a);
            }
            if (tData == null) {
                tData = new TData<>();
            }
            this.f38922a.postValue(tData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.viewmodel.OnlineCourseVirtureBgViewModel$c */
    public class C11421c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f38926a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f38927b;

        /* renamed from: c */
        public final /* synthetic */ VirtureBgBean f38928c;

        public C11421c(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final VirtureBgBean val$item) {
            this.f38926a = val$mediatorLiveData;
            this.f38927b = val$liveData;
            this.f38928c = val$item;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            this.f38926a.removeSource(this.f38927b);
            TData<String> tData = apiResponse.f125855c;
            if (tData == null) {
                tData = new TData<>();
            }
            if (tData.getResult() == 1) {
                this.f38928c.setUploadStatus(3);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel.f38918e.postValue(onlineCourseVirtureBgViewModel.f38914a);
                return;
            }
            if (tData.getResult() == -1) {
                this.f38928c.setUploadStatus(2);
                OnlineCourseVirtureBgViewModel.this.m43856h(this.f38928c);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel2 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel2.f38918e.postValue(onlineCourseVirtureBgViewModel2.f38914a);
            } else if (tData.getResult() == -2) {
                this.f38928c.setUploadStatus(2);
                OnlineCourseVirtureBgViewModel.this.m43856h(this.f38928c);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel3 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel3.f38918e.postValue(onlineCourseVirtureBgViewModel3.f38914a);
            } else {
                this.f38928c.setUploadStatus(2);
                OnlineCourseVirtureBgViewModel onlineCourseVirtureBgViewModel4 = OnlineCourseVirtureBgViewModel.this;
                onlineCourseVirtureBgViewModel4.f38918e.postValue(onlineCourseVirtureBgViewModel4.f38914a);
            }
            this.f38926a.postValue(tData);
        }
    }

    /* renamed from: b */
    public void m43850b() {
        if (this.f38914a.contains(this.f38915b)) {
            return;
        }
        this.f38914a.add(this.f38915b);
        this.f38918e.postValue(this.f38914a);
    }

    /* renamed from: c */
    public LiveData<TData<String>> m43851c(String puid, VirtureBgBean item) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM132496b = C32589a.m132490f().m132496b(puid, item.getUrl());
        if (liveDataM132496b != null) {
            mediatorLiveData.addSource(liveDataM132496b, new C11421c(mediatorLiveData, liveDataM132496b, item));
        }
        return mediatorLiveData;
    }

    /* renamed from: d */
    public LiveData<TData<String>> m43852d(VirtureBgBean bgBean) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM132498d = C32589a.m132490f().m132498d(AccountManager.m97946E().m97969F().getPuid(), bgBean.getUrl());
        if (liveDataM132498d != null) {
            mediatorLiveData.addSource(liveDataM132498d, new C11420b(mediatorLiveData, liveDataM132498d, bgBean));
        }
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TDataListNew<VirtureBgBean>> m43853e(String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TDataListNew<VirtureBgBean>>> liveDataM132503m = C32589a.m132490f().m132503m(puid);
        if (liveDataM132503m != null) {
            mediatorLiveData.addSource(liveDataM132503m, new C11419a(mediatorLiveData, liveDataM132503m));
        }
        return mediatorLiveData;
    }

    /* renamed from: f */
    public String m43854f() {
        return this.f38917d;
    }

    /* renamed from: g */
    public void m43855g() {
        if (this.f38914a.contains(this.f38915b)) {
            this.f38914a.remove(this.f38915b);
        }
    }

    /* renamed from: h */
    public void m43856h(VirtureBgBean virtureBgBean) {
        this.f38914a.remove(virtureBgBean);
    }

    /* renamed from: i */
    public void m43857i(String virturePath) {
        this.f38917d = virturePath;
    }

    public OnlineCourseVirtureBgViewModel(@NonNull Application application) {
        super(application);
        this.f38914a = new ArrayList();
        this.f38915b = new VirtureBgBean(0, "", "添加");
        this.f38916c = new VirtureBgBean(0, "", "空白");
        this.f38917d = "";
        this.f38918e = new MediatorLiveData<>();
    }
}
