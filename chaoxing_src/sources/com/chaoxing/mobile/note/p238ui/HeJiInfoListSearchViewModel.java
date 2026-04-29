package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteReplyOrder;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p548ek.C32823d;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeJiInfoListSearchViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f63878a;

    /* renamed from: b */
    public String f63879b;

    /* renamed from: c */
    public boolean f63880c;

    /* renamed from: d */
    public ArrayList<NoteInfo> f63881d;

    /* renamed from: e */
    public int f63882e;

    /* renamed from: f */
    public int f63883f;

    /* renamed from: g */
    public int f63884g;

    /* renamed from: h */
    public int f63885h;

    /* renamed from: i */
    public String f63886i;

    /* renamed from: j */
    public String f63887j;

    /* renamed from: k */
    public boolean f63888k;

    /* renamed from: l */
    public boolean f63889l;

    /* renamed from: m */
    public C17386t f63890m;

    /* renamed from: n */
    public boolean f63891n;

    /* renamed from: o */
    public List<PraiseUser> f63892o;

    /* renamed from: p */
    public NoteReplyOrder f63893p;

    /* renamed from: q */
    public int f63894q;

    /* renamed from: r */
    public int f63895r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$a */
    public class C17780a implements Observer<C32518b<TDataList<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63896a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f63897b;

        public C17780a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f63896a = val$mediatorLiveData;
            this.f63897b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataList<NoteInfo>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                HeJiInfoListSearchViewModel.this.f63891n = false;
                this.f63896a.removeSource(this.f63897b);
                TDataList<NoteInfo> tDataList = tDataApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1 && tDataList.getData() != null) {
                    if (HeJiInfoListSearchViewModel.this.f63894q == 1) {
                        HeJiInfoListSearchViewModel.this.f63881d.clear();
                    }
                    List<NoteInfo> list = tDataList.getData().getList();
                    if (list != null) {
                        Iterator<NoteInfo> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().setParent(HeJiInfoListSearchViewModel.this.f63878a);
                        }
                        HeJiInfoListSearchViewModel.this.f63881d.addAll(list);
                    }
                    if (list != null && list.size() >= HeJiInfoListSearchViewModel.this.f63895r) {
                        HeJiInfoListSearchViewModel.m69360c(HeJiInfoListSearchViewModel.this);
                    }
                }
                MediatorLiveData mediatorLiveData = this.f63896a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(tDataList);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$b */
    public class C17781b implements InterfaceC40499d<NoteBook> {
        public C17781b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (noteBook == null || noteBook.getEditStatus() == 2) {
                return;
            }
            HeJiInfoListSearchViewModel.this.f63878a = noteBook;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$c */
    public class C17782c implements InterfaceC40498c<NoteBook> {
        public C17782c() {
        }

        /* renamed from: a */
        public NoteBook m69415a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67176C = C17334f.m67173u(HeJiInfoListSearchViewModel.this.getApplication()).m67176C(HeJiInfoListSearchViewModel.this.f63878a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM69415a = m69415a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM69415a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$d */
    public class C17783d implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63901a;

        public C17783d(final MediatorLiveData val$liveData) {
            this.f63901a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f63901a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$e */
    public class C17784e implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63903a;

        public C17784e(final NoteBook val$noteBook) {
            this.f63903a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m69417a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f63903a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(HeJiInfoListSearchViewModel.this.f63890m.m67729E(this.f63903a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69417a = m69417a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69417a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$f */
    public class C17785f implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63905a;

        public C17785f(final MediatorLiveData val$liveData) {
            this.f63905a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void unused) {
            this.f63905a.postValue(null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListSearchViewModel$g */
    public class C17786g implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f63907a;

        public C17786g(final List val$dynamicDataInfos) {
            this.f63907a = val$dynamicDataInfos;
        }

        /* renamed from: a */
        public Void m69419a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (DynamicDataInfo dynamicDataInfo : this.f63907a) {
                if (dynamicDataInfo.getType() == 2 && dynamicDataInfo.getNote() != null) {
                    C17337i.m67293t(HeJiInfoListSearchViewModel.this.getApplication()).m67305P(dynamicDataInfo.getNote());
                    HeJiInfoListSearchViewModel.this.f63881d.remove(dynamicDataInfo.getNote());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM69419a = m69419a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM69419a;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m69360c(HeJiInfoListSearchViewModel heJiInfoListSearchViewModel) {
        int i11 = heJiInfoListSearchViewModel.f63894q;
        heJiInfoListSearchViewModel.f63894q = i11 + 1;
        return i11;
    }

    /* renamed from: A */
    public boolean m69366A() {
        return this.f63881d.isEmpty();
    }

    /* renamed from: B */
    public boolean m69367B() {
        return this.f63891n;
    }

    /* renamed from: C */
    public boolean m69368C() {
        NoteBook noteBook = this.f63878a;
        return noteBook != null && TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: D */
    public boolean m69369D() {
        NoteBook noteBook = this.f63878a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f63878a.getCid());
    }

    /* renamed from: E */
    public boolean m69370E() {
        return this.f63889l;
    }

    /* renamed from: H */
    public LiveData<TDataList<NoteInfo>> m69373H() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TDataList<NoteInfo>>> liveDataM133557r = C32823d.m133542k().m133557r(AccountManager.m97946E().m97969F().getPuid(), this.f63878a.getCid(), this.f63879b, this.f63894q, this.f63895r, 720);
        mediatorLiveData.addSource(liveDataM133557r, new C17780a(mediatorLiveData, liveDataM133557r));
        return mediatorLiveData;
    }

    /* renamed from: I */
    public LiveData<Void> m69374I(List<DynamicDataInfo> dynamicDataInfos) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (dynamicDataInfos != null && !dynamicDataInfos.isEmpty()) {
            C40496a.m164886b().mo31222a(new C17786g(dynamicDataInfos)).mo31205b(new C17785f(mediatorLiveData));
        }
        return mediatorLiveData;
    }

    /* renamed from: J */
    public void m69375J(boolean batchEdit) {
        this.f63888k = batchEdit;
    }

    /* renamed from: K */
    public void m69376K(boolean choiceModel) {
        this.f63880c = choiceModel;
    }

    /* renamed from: L */
    public void m69377L(String classId) {
        this.f63886i = classId;
    }

    /* renamed from: M */
    public void m69378M(String courseId) {
        this.f63887j = courseId;
    }

    /* renamed from: N */
    public void m69379N(int from) {
        this.f63882e = from;
    }

    /* renamed from: O */
    public void m69380O(String kw2) {
        this.f63879b = kw2;
    }

    /* renamed from: P */
    public void m69381P(int limitCount) {
        this.f63884g = limitCount;
    }

    /* renamed from: Q */
    public void m69382Q(int mMaxW) {
        this.f63883f = mMaxW;
    }

    /* renamed from: R */
    public void m69383R(NoteBook mNoteBook) {
        this.f63878a = mNoteBook;
        if (mNoteBook != null) {
            m69393b0();
        }
    }

    /* renamed from: S */
    public void m69384S(int noteBookType) {
        this.f63885h = noteBookType;
    }

    /* renamed from: T */
    public void m69385T(NoteReplyOrder mNoteReplyOrder) {
        this.f63893p = mNoteReplyOrder;
    }

    /* renamed from: U */
    public void m69386U(int page) {
        this.f63894q = page;
    }

    /* renamed from: V */
    public void m69387V(List<PraiseUser> praiseUsers) {
        this.f63892o = praiseUsers;
    }

    /* renamed from: W */
    public void m69388W(int order) {
        NoteReplyOrder noteReplyOrder = this.f63893p;
        if (noteReplyOrder != null) {
            noteReplyOrder.setOrders(order);
        }
    }

    /* renamed from: X */
    public void m69389X(boolean searchModel) {
        this.f63889l = searchModel;
    }

    /* renamed from: a0 */
    public LiveData<Boolean> m69392a0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17784e(noteBook)).mo31205b(new C17783d(mediatorLiveData));
        return mediatorLiveData;
    }

    public void clear() {
        this.f63881d.clear();
    }

    /* renamed from: i */
    public SelectNoteData m69395i() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        ArrayList<NoteInfo> arrayList2 = this.f63881d;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<NoteInfo> it = this.f63881d.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                if (next instanceof NoteInfo) {
                    arrayList.add(next);
                } else if (next instanceof Note) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(next);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    arrayList.add(noteInfoConvertFromNote);
                }
            }
        }
        selectNoteData.addAll(arrayList);
        return selectNoteData;
    }

    /* renamed from: j */
    public String m69396j() {
        return this.f63886i;
    }

    /* renamed from: k */
    public String m69397k() {
        return this.f63887j;
    }

    /* renamed from: l */
    public int m69398l() {
        return this.f63882e;
    }

    /* renamed from: m */
    public String m69399m() {
        return this.f63879b;
    }

    /* renamed from: n */
    public int m69400n() {
        return this.f63884g;
    }

    /* renamed from: q */
    public int m69403q() {
        return this.f63883f;
    }

    /* renamed from: r */
    public NoteBook m69404r() {
        return this.f63878a;
    }

    /* renamed from: t */
    public int m69406t() {
        return this.f63885h;
    }

    /* renamed from: u */
    public int m69407u() {
        return this.f63895r;
    }

    /* renamed from: v */
    public List<PraiseUser> m69408v() {
        return this.f63892o;
    }

    /* renamed from: w */
    public int m69409w() {
        NoteReplyOrder noteReplyOrder = this.f63893p;
        if (noteReplyOrder == null) {
            return 2;
        }
        return noteReplyOrder.getOrders();
    }

    /* renamed from: x */
    public ArrayList<NoteInfo> m69410x() {
        return this.f63881d;
    }

    /* renamed from: y */
    public boolean m69411y() {
        return this.f63888k;
    }

    /* renamed from: z */
    public boolean m69412z() {
        return this.f63880c;
    }

    public HeJiInfoListSearchViewModel(@NonNull Application application) {
        super(application);
        this.f63881d = new ArrayList<>();
        this.f63891n = false;
        this.f63892o = new ArrayList();
        this.f63894q = 1;
        this.f63895r = 20;
        this.f63883f = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f63890m = new C17386t(getApplication(), this.f63881d);
    }

    /* renamed from: F */
    public boolean m69371F() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: G */
    public LiveData<Note> m69372G(String cid) {
        return C32825f.m133578j().m133593l(getApplication(), cid);
    }

    /* renamed from: Y */
    public void m69390Y() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: Z */
    public void m69391Z() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: b0 */
    public void m69393b0() {
        C40496a.m164886b().mo31222a(new C17782c()).mo31205b(new C17781b());
    }

    /* renamed from: c0 */
    public LiveData<TData<String>> m69394c0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: o */
    public LiveData<NoteBook> m69401o(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: p */
    public LiveData<Double> m69402p(String cid) {
        return C32825f.m133578j().m133592k(getApplication(), cid);
    }

    /* renamed from: s */
    public LiveData<NoteBook> m69405s(String cid) {
        return C32825f.m133578j().m133594m(getApplication(), cid);
    }
}
