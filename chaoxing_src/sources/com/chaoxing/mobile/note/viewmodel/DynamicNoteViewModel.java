package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.TDynamicRecommendList;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.manager.C17365g;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p548ek.C32820a;
import p548ek.C32823d;
import p548ek.C32825f;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicNoteViewModel extends AndroidViewModel {

    /* renamed from: m */
    public static TDataDynamicList<DynamicDataInfo> f67635m = null;

    /* renamed from: n */
    public static List<Parcelable> f67636n = new ArrayList();

    /* renamed from: o */
    public static final int f67637o = 20;

    /* renamed from: a */
    public C32820a f67638a;

    /* renamed from: b */
    public int f67639b;

    /* renamed from: c */
    public String f67640c;

    /* renamed from: d */
    public String f67641d;

    /* renamed from: e */
    public int f67642e;

    /* renamed from: f */
    public int f67643f;

    /* renamed from: g */
    public TDynamicRecommendList<DynamicRecommend> f67644g;

    /* renamed from: h */
    public int f67645h;

    /* renamed from: i */
    public int f67646i;

    /* renamed from: j */
    public int f67647j;

    /* renamed from: k */
    public String f67648k;

    /* renamed from: l */
    public String f67649l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.DynamicNoteViewModel$a */
    public class C18607a implements Observer<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67650a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67651b;

        /* renamed from: c */
        public final /* synthetic */ int f67652c;

        /* renamed from: d */
        public final /* synthetic */ String f67653d;

        /* renamed from: e */
        public final /* synthetic */ long f67654e;

        /* renamed from: f */
        public final /* synthetic */ int f67655f;

        /* renamed from: g */
        public final /* synthetic */ String f67656g;

        /* renamed from: h */
        public final /* synthetic */ String f67657h;

        /* renamed from: i */
        public final /* synthetic */ boolean f67658i;

        public C18607a(final MediatorLiveData val$dynamicData, final LiveData val$cacheData, final int val$page, final String val$request_tag, final long val$time, final int val$dynamicType, final String val$groupId, final String val$puid, final boolean val$isSearchModel) {
            this.f67650a = val$dynamicData;
            this.f67651b = val$cacheData;
            this.f67652c = val$page;
            this.f67653d = val$request_tag;
            this.f67654e = val$time;
            this.f67655f = val$dynamicType;
            this.f67656g = val$groupId;
            this.f67657h = val$puid;
            this.f67658i = val$isSearchModel;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TDataDynamicList<DynamicDataInfo> tData) {
            this.f67650a.removeSource(this.f67651b);
            if (tData == null) {
                tData = new TDataDynamicList<>();
                tData.setResult(0);
            }
            tData.setPage(this.f67652c);
            tData.setRequest_tag(this.f67653d);
            if (tData.getResult() == 1) {
                C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----loadCache-----time=" + (System.currentTimeMillis() - this.f67654e));
                this.f67650a.postValue(tData);
            }
            TDataDynamicList unused = DynamicNoteViewModel.f67635m = tData;
            DynamicNoteViewModel.this.m73329k(this.f67650a, this.f67655f, this.f67656g, this.f67657h, this.f67652c, this.f67658i, this.f67653d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.DynamicNoteViewModel$b */
    public class C18608b implements Observer<C32518b<TDataDynamicList<DynamicDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67660a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67661b;

        /* renamed from: c */
        public final /* synthetic */ int f67662c;

        /* renamed from: d */
        public final /* synthetic */ String f67663d;

        /* renamed from: e */
        public final /* synthetic */ long f67664e;

        /* renamed from: f */
        public final /* synthetic */ boolean f67665f;

        /* renamed from: g */
        public final /* synthetic */ int f67666g;

        /* renamed from: h */
        public final /* synthetic */ String f67667h;

        /* renamed from: i */
        public final /* synthetic */ String f67668i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.viewmodel.DynamicNoteViewModel$b$a */
        public class a implements Observer<TDataDynamicList<DynamicDataInfo>> {

            /* renamed from: a */
            public final /* synthetic */ LiveData f67670a;

            public a(final LiveData val$cacheData) {
                this.f67670a = val$cacheData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(TDataDynamicList<DynamicDataInfo> tdata) {
                C18608b.this.f67660a.removeSource(this.f67670a);
                if (tdata == null) {
                    tdata = new TDataDynamicList<>();
                    tdata.setResult(0);
                }
                tdata.setPage(C18608b.this.f67662c);
                tdata.setRequest_tag(C18608b.this.f67663d);
                if (tdata.getResult() == 1) {
                    C18608b.this.f67660a.postValue(tdata);
                    TDataDynamicList unused = DynamicNoteViewModel.f67635m = tdata;
                } else {
                    C18608b.this.f67660a.postValue(tdata);
                    TDataDynamicList unused2 = DynamicNoteViewModel.f67635m = tdata;
                }
            }
        }

        public C18608b(final MediatorLiveData val$dynamicData, final LiveData val$serverData, final int val$page, final String val$request_tag, final long val$time, final boolean val$isSearchModel, final int val$dynamicType, final String val$puid, final String val$groupId) {
            this.f67660a = val$dynamicData;
            this.f67661b = val$serverData;
            this.f67662c = val$page;
            this.f67663d = val$request_tag;
            this.f67664e = val$time;
            this.f67665f = val$isSearchModel;
            this.f67666g = val$dynamicType;
            this.f67667h = val$puid;
            this.f67668i = val$groupId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataDynamicList<DynamicDataInfo>> response) {
            if (!response.m132375f()) {
                this.f67660a.removeSource(this.f67661b);
                TDataDynamicList<DynamicDataInfo> tDataDynamicList = response.f125855c;
                if (tDataDynamicList == null) {
                    tDataDynamicList = new TDataDynamicList<>();
                    tDataDynamicList.setResult(0);
                }
                TDataDynamicList<DynamicDataInfo> tDataDynamicList2 = tDataDynamicList;
                tDataDynamicList2.setLoadServer(true);
                tDataDynamicList2.setPage(this.f67662c);
                tDataDynamicList2.setRequest_tag(this.f67663d);
                C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----loadFromServer-----time=" + (System.currentTimeMillis() - this.f67664e));
                if (!this.f67665f) {
                    TDataDynamicList unused = DynamicNoteViewModel.f67635m = tDataDynamicList2;
                    if (tDataDynamicList2.getResult() == 1) {
                        this.f67660a.postValue(tDataDynamicList2);
                        DynamicNoteViewModel dynamicNoteViewModel = DynamicNoteViewModel.this;
                        dynamicNoteViewModel.m73336r(tDataDynamicList2, this.f67662c, this.f67666g, dynamicNoteViewModel.f67648k, this.f67667h, this.f67665f);
                        return;
                    }
                    int i11 = this.f67662c;
                    if (i11 > 1 && i11 < 25) {
                        LiveData<TDataDynamicList<DynamicDataInfo>> liveDataM67505c = C17365g.m67503b(DynamicNoteViewModel.this.getApplication()).m67505c(this.f67666g, this.f67668i, this.f67667h, this.f67662c);
                        if (liveDataM67505c != null) {
                            this.f67660a.addSource(liveDataM67505c, new a(liveDataM67505c));
                            return;
                        }
                        return;
                    }
                    this.f67660a.postValue(tDataDynamicList2);
                    return;
                }
                this.f67660a.postValue(tDataDynamicList2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.DynamicNoteViewModel$c */
    public class C18609c implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ TDataDynamicList f67672a;

        /* renamed from: b */
        public final /* synthetic */ int f67673b;

        /* renamed from: c */
        public final /* synthetic */ String f67674c;

        /* renamed from: d */
        public final /* synthetic */ int f67675d;

        /* renamed from: e */
        public final /* synthetic */ String f67676e;

        public C18609c(final TDataDynamicList val$data, final int val$loadType, final String val$shareDynamicGroup, final int val$mPage, final String val$puid) {
            this.f67672a = val$data;
            this.f67673b = val$loadType;
            this.f67674c = val$shareDynamicGroup;
            this.f67675d = val$mPage;
            this.f67676e = val$puid;
        }

        /* renamed from: a */
        public Void m73340a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM163454g = C40262a.m163454g(this.f67672a);
                if (!C26117w.m106867s(strM163454g)) {
                    C17365g.m67503b(DynamicNoteViewModel.this.getApplication()).m67507e(this.f67673b, this.f67674c, this.f67675d, this.f67676e, strM163454g);
                }
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM73340a = m73340a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM73340a;
        }
    }

    /* renamed from: q */
    public void m73335q() {
        this.f67639b = 1;
        this.f67642e = 0;
        this.f67641d = "";
        this.f67640c = "";
        this.f67643f = 1;
    }

    /* renamed from: r */
    public void m73336r(TDataDynamicList<DynamicDataInfo> data, int mPage, int loadType, String shareDynamicGroup, String puid, boolean isSearchModel) {
        if (mPage < 1 || mPage >= 25 || loadType == -1 || data.getResult() != 1 || data.getData() == null || isSearchModel) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18609c(data, loadType, shareDynamicGroup, mPage, puid)).execute();
    }

    /* renamed from: e */
    public static List<Parcelable> m73320e() {
        return f67636n;
    }

    /* renamed from: h */
    public static TDataDynamicList<DynamicDataInfo> m73321h() {
        return f67635m;
    }

    /* renamed from: d */
    public LiveData<C32518b<TMsg<String>>> m73324d(String circleId, String uid, int attention) {
        return this.f67638a.m133511a(circleId, uid, attention);
    }

    /* renamed from: f */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m73325f(String puid, int page, int loadType, String kw2, String index_updateTime, String index_Id, String shareDynamicGroup, boolean isSearchModel) {
        C6335d.m22919d().mo22909i("DynamicNote", "-----loadData---------loadType==" + loadType + "----index_updateTime---" + index_updateTime + "-------index_Id----" + index_Id);
        if (loadType == 21) {
            return this.f67638a.m133517h(puid, 20, kw2, 720, index_updateTime, index_Id);
        }
        if (loadType == 22) {
            return this.f67638a.m133518i(puid, 20, kw2, 720, index_updateTime, index_Id);
        }
        if (loadType == 10) {
            return this.f67638a.m133514e(puid, 20, kw2, 720, index_updateTime, index_Id);
        }
        if (loadType == 1) {
            return this.f67638a.m133515f(puid, 20, kw2, 720, index_updateTime, index_Id, 1, AccountManager.m97946E().m97969F().getUnitConfigInfo() == null ? 0 : AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate());
        }
        return loadType == 13 ? this.f67638a.m133519j(puid, AccountManager.m97946E().m97969F().getFid(), 20, kw2, 720, index_updateTime, index_Id) : loadType == 12 ? !isSearchModel ? this.f67638a.m133522m("1,4,100000001,100000006", "0", "20", "", "1", 1, 720) : this.f67638a.m133520k("", "", 20, page, kw2, 720, "1,4,100000001,100000006", "", "") : this.f67638a.m133516g(puid, shareDynamicGroup, 20, kw2, 720, index_updateTime, index_Id);
    }

    /* renamed from: g */
    public LiveData<C32518b<TMsg<String>>> m73326g(String puid, String uid, String followedPuid, String followedUid, int topSign) {
        return this.f67638a.m133523n(puid, uid, followedPuid, followedUid, topSign);
    }

    /* renamed from: j */
    public LiveData<TDataDynamicList<DynamicDataInfo>> m73328j(boolean isRefresh, int dynamicType, String groupId, String puid, int page, boolean isSearchModel, String request_tag) {
        MediatorLiveData<TDataDynamicList<DynamicDataInfo>> mediatorLiveData = new MediatorLiveData<>();
        if (page != 1) {
            m73329k(mediatorLiveData, dynamicType, groupId, puid, page, isSearchModel, request_tag);
            return mediatorLiveData;
        }
        if (isSearchModel || isRefresh) {
            m73329k(mediatorLiveData, dynamicType, groupId, puid, page, isSearchModel, request_tag);
            return mediatorLiveData;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----loadCache-----start");
        LiveData liveDataM67505c = C17365g.m67503b(getApplication()).m67505c(dynamicType, groupId, puid, page);
        if (liveDataM67505c == null) {
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(liveDataM67505c, new C18607a(mediatorLiveData, liveDataM67505c, page, request_tag, jCurrentTimeMillis, dynamicType, groupId, puid, isSearchModel));
        return mediatorLiveData;
    }

    public DynamicNoteViewModel(@NonNull Application application) {
        super(application);
        this.f67638a = C32820a.m133510c();
        this.f67639b = 1;
        this.f67640c = "";
        this.f67641d = "";
        this.f67642e = 0;
        this.f67643f = 0;
        this.f67644g = null;
        this.f67646i = 21;
        this.f67647j = 1;
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<PraiseResult>>> m73322b(NoteBook hejiNotebook) {
        return C32823d.m133542k().m133544d(AccountManager.m97946E().m97969F().getPuid(), hejiNotebook.getCid());
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<PraiseResult>>> m73323c(NoteBook hejiNotebook) {
        return C32823d.m133542k().m133544d(AccountManager.m97946E().m97969F().getPuid(), hejiNotebook.getCid());
    }

    /* renamed from: i */
    public void m73327i(NoteGroup noteGroup) {
        C32820a.m133510c().m133524o(getApplication(), noteGroup);
    }

    /* renamed from: k */
    public void m73329k(MediatorLiveData<TDataDynamicList<DynamicDataInfo>> dynamicData, int dynamicType, String groupId, String puid, int page, boolean isSearchModel, String request_tag) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----loadFromServer-----start");
        LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> liveDataM73325f = m73325f(puid, page, dynamicType, this.f67649l, this.f67640c, this.f67641d, this.f67648k, isSearchModel);
        if (liveDataM73325f != null && dynamicData != null) {
            dynamicData.addSource(liveDataM73325f, new C18608b(dynamicData, liveDataM73325f, page, request_tag, jCurrentTimeMillis, isSearchModel, dynamicType, puid, groupId));
        }
    }

    /* renamed from: l */
    public LiveData<Note> m73330l(String cid) {
        return C32825f.m133578j().m133593l(getApplication(), cid);
    }

    /* renamed from: m */
    public LiveData<NoteBook> m73331m(String cid) {
        return C32825f.m133578j().m133594m(getApplication(), cid);
    }

    /* renamed from: n */
    public LiveData<NoteGroup> m73332n(String puid) {
        return C32820a.m133510c().m133513d(getApplication(), puid);
    }

    /* renamed from: o */
    public LiveData<Object> m73333o(Note note) {
        return C32825f.m133578j().m133603v(note, getApplication());
    }

    /* renamed from: p */
    public LiveData<C32518b<TData<String>>> m73334p(Note note) {
        return C32825f.m133578j().m133588f(note);
    }
}
