package com.chaoxing.mobile.study.home.mainpage.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelSortType;
import com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22304f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import de.C32518b;
import ie.C33967m;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import o40.C38092b;
import p1063wv.C41243d;
import q50.InterfaceC39210l;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendViewModel extends AndroidViewModel {

    /* renamed from: i */
    public static final String f82391i = "_mainpage_last_loadpage";

    /* renamed from: j */
    public static final String f82392j = "_last_data";

    /* renamed from: k */
    public static final String f82393k = "sp_mainpage_data";

    /* renamed from: a */
    public MediatorLiveData<RecommendResponse> f82394a;

    /* renamed from: b */
    public C22304f f82395b;

    /* renamed from: c */
    public ChannelItem f82396c;

    /* renamed from: d */
    public ChannelSortType f82397d;

    /* renamed from: e */
    public boolean f82398e;

    /* renamed from: f */
    public int f82399f;

    /* renamed from: g */
    public int f82400g;

    /* renamed from: h */
    public int f82401h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.RecommendViewModel$a */
    public class C22347a implements InterfaceC39432g<RecommendResponse> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f82402a;

        public C22347a(final MutableLiveData val$liveData) {
            this.f82402a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RecommendResponse recommendResponse) throws Exception {
            if (recommendResponse == null || recommendResponse.getData() == null) {
                return;
            }
            this.f82402a.setValue(recommendResponse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.RecommendViewModel$b */
    public class C22348b implements InterfaceC34336c0<RecommendResponse> {
        public C22348b() {
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<RecommendResponse> emitter) throws Exception {
            RecommendResponse recommendResponseM89050w = RecommendViewModel.this.m89050w();
            if (recommendResponseM89050w == null) {
                recommendResponseM89050w = new RecommendResponse();
            }
            emitter.onNext(recommendResponseM89050w);
            emitter.onComplete();
        }
    }

    /* renamed from: A */
    public void m89031A(ChannelSortType sortType) {
        this.f82397d = sortType;
    }

    /* renamed from: h */
    public ChannelItem m89035h() {
        return this.f82396c;
    }

    /* renamed from: i */
    public int m89036i(String puid) {
        ChannelItem channelItem = this.f82396c;
        int id2 = channelItem == null ? 0 : channelItem.getId();
        return C33967m.m137204k(getApplication().getApplicationContext(), "sp_mainpage_page", puid + "_" + id2 + f82391i, 0);
    }

    /* renamed from: j */
    public C22304f m89037j() {
        return this.f82395b;
    }

    /* renamed from: k */
    public List<RecommendData> m89038k(List<RecommendData> windowShowList, List<RecommendData> needDotList) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(needDotList);
        needDotList.clear();
        synchronized (windowShowList) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ListIterator<RecommendData> listIterator = windowShowList.listIterator();
                while (listIterator.hasNext()) {
                    RecommendData next = listIterator.next();
                    if (next.getTimeTag() > 0 && jCurrentTimeMillis - next.getTimeTag() >= 1000) {
                        arrayList.add(next);
                        next.setTimeTag(0L);
                        listIterator.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public void m89039l(boolean z11, boolean z12) {
        int i11;
        int i12;
        this.f82398e = z11;
        int i13 = !z11 ? 1 : 0;
        if (z11 || z12 || (i11 = this.f82399f) == 0) {
            i11 = this.f82399f + 1;
        }
        final int i14 = i11;
        final int i15 = z11 ? 1 + this.f82401h : 1;
        ChannelItem channelItem = this.f82396c;
        int id2 = channelItem == null ? 0 : channelItem.getId();
        C6335d.m22919d().mo22905d("mainpage", "page: " + i14 + "      index: " + i15 + "   channel:" + id2);
        if (!z12 || (i12 = this.f82400g) <= 0 || i14 <= i12) {
            final LiveData liveDataSwitchMap = Transformations.switchMap(C22350b.m89056g().m89067m(AccountManager.m97946E().m97969F().getPuid(), i14, i13, i15, id2), new InterfaceC39210l() { // from class: com.chaoxing.mobile.study.home.mainpage.viewmodel.c
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return RecommendViewModel.m89027b((C32518b) obj);
                }
            });
            this.f82394a.addSource(liveDataSwitchMap, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage.viewmodel.d
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RecommendViewModel.m89026a(this.f82426a, liveDataSwitchMap, i14, i15, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: m */
    public LiveData<RecommendResponse> m89040m() {
        return this.f82394a;
    }

    /* renamed from: n */
    public void m89041n(boolean isLoadMore) {
        this.f82398e = isLoadMore;
        final int i11 = isLoadMore ? 1 + this.f82399f : 1;
        C6335d.m22919d().mo22905d("mainpage filter", "page: " + i11 + "      index: ");
        int i12 = this.f82400g;
        if (i12 <= 0 || i11 <= i12) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            ChannelItem channelItem = this.f82396c;
            if (channelItem == null) {
                return;
            }
            int parentId = channelItem.getId() == -100 ? this.f82396c.getParentId() : this.f82396c.getId();
            ChannelSortType channelSortType = this.f82397d;
            final LiveData liveDataSwitchMap = Transformations.switchMap(C22350b.m89056g().m89065k(puid, i11, parentId, channelSortType == null ? "default" : channelSortType.getSort()), new InterfaceC39210l() { // from class: com.chaoxing.mobile.study.home.mainpage.viewmodel.e
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return RecommendViewModel.m89028c((C32518b) obj);
                }
            });
            this.f82394a.addSource(liveDataSwitchMap, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage.viewmodel.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    RecommendViewModel.m89029d(this.f82430a, liveDataSwitchMap, i11, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: r */
    public boolean m89045r() {
        return this.f82399f >= this.f82400g;
    }

    /* renamed from: s */
    public boolean m89046s() {
        return this.f82398e;
    }

    /* renamed from: t */
    public MutableLiveData<RecommendResponse> m89047t() {
        MutableLiveData<RecommendResponse> mutableLiveData = new MutableLiveData<>();
        AbstractC34882z.create(new C22348b()).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C22347a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: z */
    public void m89053z(ChannelItem channel) {
        this.f82396c = channel;
    }

    public RecommendViewModel(@NonNull Application application) {
        super(application);
        this.f82394a = new MediatorLiveData<>();
        this.f82395b = new C22304f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89026a(RecommendViewModel recommendViewModel, LiveData liveData, int i11, int i12, C32518b c32518b) {
        T t11;
        recommendViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        recommendViewModel.f82394a.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((RecommendResponse) t11).isStatus()) {
            recommendViewModel.f82399f = i11;
            recommendViewModel.f82401h = i12;
            recommendViewModel.f82400g = (int) ((RecommendResponse) c32518b.f125855c).getTotalPage();
            recommendViewModel.f82394a.setValue((RecommendResponse) c32518b.f125855c);
            recommendViewModel.m89051x();
            recommendViewModel.m89052y(C41243d.m166798a().m107913D(c32518b.f125855c));
            return;
        }
        recommendViewModel.f82394a.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ LiveData m89027b(C32518b c32518b) {
        T t11;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((RecommendResponse) t11).isStatus()) {
            return C22350b.m89056g().m89070p(c32518b);
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(c32518b);
        return mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ LiveData m89028c(C32518b c32518b) {
        T t11;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((RecommendResponse) t11).isStatus()) {
            return C22350b.m89056g().m89070p(c32518b);
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(c32518b);
        return mutableLiveData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m89029d(RecommendViewModel recommendViewModel, LiveData liveData, int i11, C32518b c32518b) {
        T t11;
        recommendViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        recommendViewModel.f82394a.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((RecommendResponse) t11).isStatus()) {
            recommendViewModel.f82399f = i11;
            recommendViewModel.f82400g = (int) ((RecommendResponse) c32518b.f125855c).getTotalPage();
            recommendViewModel.f82394a.setValue((RecommendResponse) c32518b.f125855c);
            return;
        }
        recommendViewModel.f82394a.setValue(null);
    }

    /* renamed from: B */
    public LiveData<C32518b<String>> m89032B(List<RecommendData> dataList) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Iterator<RecommendData> it = dataList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + it.next().getStatId() + ",";
        }
        if (str.length() > 0) {
            int parentId = 0;
            String strSubstring = str.substring(0, str.length() - 1);
            ChannelItem channelItem = this.f82396c;
            if (channelItem != null) {
                parentId = channelItem.getId();
            }
            if (parentId == -100) {
                parentId = this.f82396c.getParentId();
            }
            return C22350b.m89056g().m89075u(puid, strSubstring, parentId);
        }
        return new MutableLiveData();
    }

    /* renamed from: f */
    public LiveData<C32518b<String>> m89033f(RecommendData data) {
        int id2;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String statId = data.getStatId();
        ChannelItem channelItem = this.f82396c;
        if (channelItem == null) {
            id2 = 0;
        } else {
            id2 = channelItem.getId();
        }
        if (id2 == -100) {
            id2 = this.f82396c.getParentId();
        }
        return C22350b.m89056g().m89057b(puid, statId, id2);
    }

    /* renamed from: g */
    public void m89034g(RecommendData data) {
        C22350b.m89056g().m89058c(getApplication(), AccountManager.m97946E().m97969F().getPuid(), data.getId()).subscribeOn(C34864b.m138669d()).subscribe();
    }

    /* renamed from: o */
    public LiveData<C32518b<ResponseData>> m89042o(int type, RecommendData data) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return C22350b.m89056g().m89062h(puid, type, data.getId() + "");
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: p */
    public void m89043p() {
        this.f82399f = m89036i(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: q */
    public void m89044q(RecommendData data) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        PraiseItem praiseItem = new PraiseItem();
        praiseItem.setRecommendId(data.getId());
        praiseItem.setPuid(puid);
        C22350b.m89056g().m89063i(getApplication(), praiseItem).subscribeOn(C34864b.m138669d()).subscribe();
    }

    /* renamed from: u */
    public LiveData<C32518b<TData<PraiseResult>>> m89048u(ResNote resNote) {
        return C22350b.m89056g().m89068n(resNote.getCid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: v */
    public LiveData<C32518b<TData<PraiseResult>>> m89049v(ResNote resNote) {
        return C22350b.m89056g().m89069o(resNote.getCid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: w */
    public final RecommendResponse m89050w() {
        int id2;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ChannelItem channelItem = this.f82396c;
        if (channelItem == null) {
            id2 = 0;
        } else {
            id2 = channelItem.getId();
        }
        return (RecommendResponse) C41243d.m166798a().m107935r(C33967m.m137208o(getApplication().getApplicationContext(), "sp_mainpage_data", puid + "_" + id2 + f82392j, ""), RecommendResponse.class);
    }

    /* renamed from: x */
    public final void m89051x() {
        int id2;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ChannelItem channelItem = this.f82396c;
        if (channelItem == null) {
            id2 = 0;
        } else {
            id2 = channelItem.getId();
        }
        C33967m.m137216w(getApplication().getApplicationContext(), "sp_mainpage_page", puid + "_" + id2 + f82391i, this.f82399f);
    }

    /* renamed from: y */
    public void m89052y(String json) {
        int id2;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        ChannelItem channelItem = this.f82396c;
        if (channelItem == null) {
            id2 = 0;
        } else {
            id2 = channelItem.getId();
        }
        C33967m.m137187A(getApplication().getApplicationContext(), "sp_mainpage_data", puid + "_" + id2 + f82392j, json);
    }
}
