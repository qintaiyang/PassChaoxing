package com.chaoxing.mobile.clouddisk.viewmodel;

import ae.C0133a;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDownCenterActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.liulishuo.okdownload.C28854g;
import java.util.ArrayList;
import java.util.List;
import p741lf.C37452a;
import p812of.C38142b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDownViewModel extends AndroidViewModel {

    /* renamed from: a */
    public CloudDownCenterActivity.Params f36553a;

    /* renamed from: b */
    public MediatorLiveData<ArrayList<DownCloudData>> f36554b;

    /* renamed from: c */
    public MediatorLiveData<ArrayList<DownCloudData>> f36555c;

    /* renamed from: d */
    public MediatorLiveData<CloudBaseResponse> f36556d;

    /* renamed from: e */
    public MediatorLiveData<CloudBaseResponse> f36557e;

    /* renamed from: f */
    public MediatorLiveData<Result<List<DownCloudData>>> f36558f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$a */
    public class C10832a implements Observer<CallData<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36559a;

        /* renamed from: b */
        public final /* synthetic */ int f36560b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$a$a */
        public class a implements Observer<List<DownCloudData>> {

            /* renamed from: a */
            public final /* synthetic */ LiveData f36562a;

            public a(final LiveData val$liveData) {
                this.f36562a = val$liveData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable List<DownCloudData> dbList) {
                ArrayList arrayList = new ArrayList();
                for (DownCloudData downCloudData : dbList) {
                    if (downCloudData.getType() == C10832a.this.f36560b) {
                        arrayList.add(downCloudData);
                    }
                }
                CloudDownViewModel.this.f36554b.removeSource(this.f36562a);
                CloudDownViewModel.this.f36554b.postValue(arrayList);
            }
        }

        public C10832a(final LiveData val$callLiveData, final int val$type) {
            this.f36559a = val$callLiveData;
            this.f36560b = val$type;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<Boolean> callData) {
            C6335d.m22919d().m23008u().mo22952m("get_local_data_" + C0133a.m642g(callData));
            if (callData != null && callData.isSuccess()) {
                CloudDownViewModel.this.f36554b.removeSource(this.f36559a);
                LiveData<List<DownCloudData>> liveDataM157032k = C38142b.m157025p(CloudDownViewModel.this.getApplication()).m157032k();
                CloudDownViewModel.this.f36554b.addSource(liveDataM157032k, new a(liveDataM157032k));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$b */
    public class C10833b implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ int f36564a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f36565b;

        public C10833b(final int val$type, final LiveData val$liveData) {
            this.f36564a = val$type;
            this.f36565b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> dbList) {
            ArrayList arrayList = new ArrayList();
            for (DownCloudData downCloudData : dbList) {
                if (downCloudData.getType() == this.f36564a) {
                    arrayList.add(downCloudData);
                }
            }
            CloudDownViewModel.this.f36554b.removeSource(this.f36565b);
            CloudDownViewModel.this.f36554b.postValue(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$c */
    public class C10834c implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36567a;

        public C10834c(final LiveData val$liveData) {
            this.f36567a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> dbList) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(dbList);
            CloudDownViewModel.this.f36555c.removeSource(this.f36567a);
            CloudDownViewModel.this.f36555c.postValue(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$d */
    public class C10835d implements Observer<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36569a;

        public C10835d(final LiveData val$liveData) {
            this.f36569a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            if (response == null || !response.getResult()) {
                return;
            }
            CloudDownViewModel.this.f36556d.removeSource(this.f36569a);
            CloudDownViewModel.this.f36556d.postValue(response);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$e */
    public class C10836e implements Observer<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36571a;

        public C10836e(final LiveData val$liveData) {
            this.f36571a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            if (response == null || !response.getResult()) {
                return;
            }
            CloudDownViewModel.this.f36556d.removeSource(this.f36571a);
            CloudDownViewModel.this.f36556d.postValue(response);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$f */
    public class C10837f implements Observer<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36573a;

        public C10837f(final LiveData val$liveData) {
            this.f36573a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse result) {
            if (result == null || !result.getResult()) {
                return;
            }
            CloudDownViewModel.this.f36557e.removeSource(this.f36573a);
            CloudDownViewModel.this.f36557e.postValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$g */
    public class C10838g implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36575a;

        /* renamed from: b */
        public final /* synthetic */ boolean f36576b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$g$a */
        public class a implements Observer<CloudBaseResponse> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable CloudBaseResponse result) {
                if (result == null || !result.getResult()) {
                    return;
                }
                CloudDownViewModel.this.f36557e.removeSource(C10838g.this.f36575a);
                CloudDownViewModel.this.f36557e.postValue(result);
            }
        }

        public C10838g(final LiveData val$liveData, final boolean val$pauseAll) {
            this.f36575a = val$liveData;
            this.f36576b = val$pauseAll;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> list) {
            CloudDownViewModel.this.f36557e.removeSource(this.f36575a);
            if (list != null) {
                for (DownCloudData downCloudData : list) {
                    if (downCloudData.getDownState() != DownCloudData.DownState.STATE_COMPLETE.ordinal()) {
                        downCloudData.setLastInsertTime(System.currentTimeMillis());
                        downCloudData.setDownState((this.f36576b ? DownCloudData.DownState.STATE_PAUSE : DownCloudData.DownState.STATE_DOWNLOADING).ordinal());
                    }
                }
                CloudDownViewModel.this.f36557e.addSource(C38142b.m157025p(CloudDownViewModel.this.getApplication()).m157045y(list), new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$h */
    public class C10839h implements Observer<Result<List<DownCloudData>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36579a;

        public C10839h(final LiveData val$liveData) {
            this.f36579a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<List<DownCloudData>> response) {
            if (response == null || response.getResult() != 1) {
                return;
            }
            CloudDownViewModel.this.f36558f.removeSource(this.f36579a);
            CloudDownViewModel.this.f36558f.postValue(response);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudDownViewModel$i */
    public class C10840i implements Observer<CloudBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36581a;

        public C10840i(final LiveData val$liveData) {
            this.f36581a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CloudBaseResponse response) {
            CloudDownViewModel.this.f36557e.removeSource(this.f36581a);
            CloudDownViewModel.this.f36557e.postValue(response);
        }
    }

    /* renamed from: h */
    public MediatorLiveData<CloudBaseResponse> m41273h() {
        return this.f36556d;
    }

    /* renamed from: i */
    public MediatorLiveData<ArrayList<DownCloudData>> m41274i() {
        return this.f36554b;
    }

    /* renamed from: j */
    public MediatorLiveData<ArrayList<DownCloudData>> m41275j() {
        return this.f36555c;
    }

    /* renamed from: k */
    public MediatorLiveData<CloudBaseResponse> m41276k() {
        return this.f36557e;
    }

    /* renamed from: l */
    public MediatorLiveData<Result<List<DownCloudData>>> m41277l() {
        return this.f36558f;
    }

    /* renamed from: m */
    public CloudDownCenterActivity.Params m41278m() {
        return this.f36553a;
    }

    /* renamed from: n */
    public LiveData<ArrayList<DownCloudData>> m41279n() {
        CloudDownCenterActivity.Params params = this.f36553a;
        int iOrdinal = ((params != null && params.getMirrorConfig().getIsMirror() == 1) ? DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR : DownCloudData.DownType.TYPE_PERSONAL_CLOUD).ordinal();
        LiveData<List<DownCloudData>> liveDataM157032k = C38142b.m157025p(getApplication()).m157032k();
        this.f36554b.addSource(liveDataM157032k, new C10833b(iOrdinal, liveDataM157032k));
        return this.f36554b;
    }

    /* renamed from: o */
    public LiveData<ArrayList<DownCloudData>> m41280o() {
        CloudDownCenterActivity.Params params = this.f36553a;
        int iOrdinal = ((params != null && params.getMirrorConfig().getIsMirror() == 1) ? DownCloudData.DownType.TYPE_PERSONAL_CLOUD_MIRROR : DownCloudData.DownType.TYPE_PERSONAL_CLOUD).ordinal();
        LiveData<CallData<Boolean>> liveDataM157037q = C38142b.m157025p(getApplication()).m157037q(getApplication(), iOrdinal);
        this.f36554b.addSource(liveDataM157037q, new C10832a(liveDataM157037q, iOrdinal));
        return this.f36554b;
    }

    /* renamed from: r */
    public void m41283r(DownCloudData item, int downState, boolean pause) {
        if (item != null) {
            item.setDownState((pause ? DownCloudData.DownState.STATE_PAUSE : DownCloudData.DownState.STATE_DOWNLOADING).ordinal());
            this.f36557e.addSource(C38142b.m157025p(getApplication()).m157044x(item), new C10837f(C38142b.m157025p(getApplication()).m157044x(item)));
        }
    }

    /* renamed from: s */
    public void m41284s(CloudDownCenterActivity.Params params) {
        this.f36553a = params;
    }

    public CloudDownViewModel(@NonNull Application application) {
        super(application);
        this.f36554b = new MediatorLiveData<>();
        this.f36555c = new MediatorLiveData<>();
        this.f36556d = new MediatorLiveData<>();
        this.f36557e = new MediatorLiveData<>();
        this.f36558f = new MediatorLiveData<>();
    }

    /* renamed from: f */
    public void m41271f() {
        LiveData<CloudBaseResponse> liveDataM157029h = C38142b.m157025p(getApplication()).m157029h(getApplication(), AccountManager.m97946E().m97969F().getPuid());
        this.f36556d.addSource(liveDataM157029h, new C10835d(liveDataM157029h));
    }

    /* renamed from: g */
    public LiveData<CloudBaseResponse> m41272g(DownCloudData item) {
        LiveData<CloudBaseResponse> liveDataM157031j = C38142b.m157025p(getApplication()).m157031j(getApplication(), AccountManager.m97946E().m97969F().getPuid(), item.getObjectId());
        this.f36556d.addSource(liveDataM157031j, new C10836e(liveDataM157031j));
        return this.f36556d;
    }

    /* renamed from: p */
    public LiveData<ArrayList<DownCloudData>> m41281p() {
        LiveData<List<DownCloudData>> liveDataM157035n = C38142b.m157025p(getApplication()).m157035n();
        this.f36555c.addSource(liveDataM157035n, new C10834c(liveDataM157035n));
        return this.f36555c;
    }

    /* renamed from: q */
    public void m41282q(boolean pauseAll) {
        LiveData<List<DownCloudData>> liveDataM157033l = C38142b.m157025p(getApplication()).m157033l();
        this.f36557e.addSource(liveDataM157033l, new C10838g(liveDataM157033l, pauseAll));
    }

    /* renamed from: t */
    public LiveData<Result<List<DownCloudData>>> m41285t(List<C28854g> allDownLoadingTasks, List<DownCloudData> list) {
        LiveData<Result<List<DownCloudData>>> liveDataM157038r = C38142b.m157025p(getApplication()).m157038r(allDownLoadingTasks, list);
        this.f36558f.addSource(liveDataM157038r, new C10839h(liveDataM157038r));
        return this.f36558f;
    }

    /* renamed from: u */
    public void m41286u(DownCloudData data) {
        LiveData<CloudBaseResponse> liveDataM153833e = C37452a.m153829d().m153833e(getApplication(), data);
        this.f36557e.addSource(liveDataM153833e, new C10840i(liveDataM153833e));
    }
}
