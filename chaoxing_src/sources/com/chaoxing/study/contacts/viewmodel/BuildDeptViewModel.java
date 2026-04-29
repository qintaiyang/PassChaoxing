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
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsgList;
import de.C32518b;
import de.C32535s;
import java.util.Map;
import ls.InterfaceC37553a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BuildDeptViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<TData<String>> f93092a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$a */
    public class C24501a implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f93093a;

        public C24501a(final Context val$pContext) {
            this.f93093a = val$pContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> pTDataApiResponse) {
            if (pTDataApiResponse.m132376g()) {
                TData<String> tData = pTDataApiResponse.f125855c;
                if (tData != null) {
                    BuildDeptViewModel.this.f93092a.postValue(tData);
                } else if (pTDataApiResponse.m132373d()) {
                    C6518a.m23606k(this.f93093a, "操作失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$b */
    public class C24502b implements InterfaceC39534f<TMsgList<MultipleUnitsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93095a;

        public C24502b(final MediatorLiveData val$userunitlist) {
            this.f93095a = val$userunitlist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList<MultipleUnitsInfo>> call, C39533e0<TMsgList<MultipleUnitsInfo>> response) {
            if (response.m160417g()) {
                this.f93095a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList<MultipleUnitsInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$c */
    public class C24503c implements InterfaceC39534f<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93097a;

        public C24503c(final MediatorLiveData val$personlist) {
            this.f93097a = val$personlist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<String>> call, C39533e0<TDataList<String>> response) {
            if (response.m160417g()) {
                this.f93097a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$d */
    public class C24504d implements InterfaceC39534f<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93099a;

        public C24504d(final MediatorLiveData val$personlist) {
            this.f93099a = val$personlist;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TDataList<String>> call, C39533e0<TDataList<String>> response) {
            if (response.m160417g()) {
                this.f93099a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TDataList<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$e */
    public class C24505e implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93101a;

        /* renamed from: b */
        public final /* synthetic */ Context f93102b;

        public C24505e(final MediatorLiveData val$personlist, final Context val$pContext) {
            this.f93101a = val$personlist;
            this.f93102b = val$pContext;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> pTDataApiResponse) {
            if (pTDataApiResponse.m132376g()) {
                if (pTDataApiResponse.f125855c != null) {
                    this.f93101a.postValue(pTDataApiResponse);
                } else if (pTDataApiResponse.m132373d()) {
                    C6518a.m23606k(this.f93102b, "操作失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$f */
    public class C24506f implements Observer<C32518b<TDataListNew<MultipleUnitsInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93104a;

        public C24506f(final MediatorLiveData val$userunitlist) {
            this.f93104a = val$userunitlist;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListNew<MultipleUnitsInfo>> tMsgListApiResponse) {
            if (tMsgListApiResponse.m132376g()) {
                TDataListNew<MultipleUnitsInfo> tDataListNew = tMsgListApiResponse.f125855c;
                if (tDataListNew != null) {
                    this.f93104a.postValue(tDataListNew);
                } else if (tMsgListApiResponse.m132373d()) {
                    this.f93104a.postValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel$g */
    public class C24507g implements Observer<C32518b<TDataListNew<MultipleUnitsInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93106a;

        public C24507g(final MediatorLiveData val$userunitlist) {
            this.f93106a = val$userunitlist;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListNew<MultipleUnitsInfo>> tMsgListApiResponse) {
            if (tMsgListApiResponse.m132376g()) {
                TDataListNew<MultipleUnitsInfo> tDataListNew = tMsgListApiResponse.f125855c;
                if (tDataListNew != null) {
                    this.f93106a.postValue(tDataListNew);
                } else if (tMsgListApiResponse.m132373d()) {
                    this.f93106a.postValue(null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public LiveData m100177a(Context pContext, String url, String mName, Map<String, String> map_parameter) {
        ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154388K(url, mName, map_parameter).observe((LifecycleOwner) pContext, new C24501a(pContext));
        return this.f93092a;
    }

    /* renamed from: d */
    public MediatorLiveData<TData<String>> m100180d() {
        return this.f93092a;
    }

    public BuildDeptViewModel(@NonNull Application application) {
        super(application);
        this.f93092a = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public LiveData<TDataListNew<MultipleUnitsInfo>> m100178b(Context pContext, String unitFid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154420z(unitFid, puid).observe((LifecycleOwner) pContext, new C24507g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public LiveData<TDataListNew<MultipleUnitsInfo>> m100179c(Context pContext) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154407m(puid).observe((LifecycleOwner) pContext, new C24506f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TDataList<String>> m100181e(String kw2, int page, int pageSize, String fid) {
        AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d(InterfaceC37553a.f138523d, true).m160426g(InterfaceC37553a.class)).m154393P(fid, kw2, page + "", pageSize + "").mo160392i(new C24503c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<TDataList<String>> m100182f(String kw2, int page, int pageSize, String fid, Map<String, String> map_parameter) {
        AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d(InterfaceC37553a.f138523d, true).m160426g(InterfaceC37553a.class)).m154412r(fid, page + "", pageSize + "", map_parameter).mo160392i(new C24504d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public LiveData<C32518b<String>> m100183g(Context pContext, String fid, String group) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        AccountManager.m97946E().m97969F().getUid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d(InterfaceC37553a.f138523d, true).m160426g(InterfaceC37553a.class)).m154399e(fid, puid, group).observe((LifecycleOwner) pContext, new C24505e(mediatorLiveData, pContext));
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<TMsgList<MultipleUnitsInfo>> m100184h() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d(InterfaceC37553a.f138523d, true).m160426g(InterfaceC37553a.class)).m154383F(puid).mo160392i(new C24502b(mediatorLiveData));
        return mediatorLiveData;
    }
}
