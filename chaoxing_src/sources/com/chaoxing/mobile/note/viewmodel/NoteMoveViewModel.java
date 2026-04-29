package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17369k;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.notify.bean.DataInfo;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p548ek.C32823d;
import p548ek.C32825f;
import p678j9.C35109t;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteMoveViewModel extends AndroidViewModel {

    /* renamed from: t */
    public static int f67966t = 50;

    /* renamed from: a */
    public NoteBook f67967a;

    /* renamed from: b */
    public String f67968b;

    /* renamed from: c */
    public ArrayList<NoteBook> f67969c;

    /* renamed from: d */
    public MediatorLiveData<ArrayList<NoteBook>> f67970d;

    /* renamed from: e */
    public int f67971e;

    /* renamed from: f */
    public int f67972f;

    /* renamed from: g */
    public int f67973g;

    /* renamed from: h */
    public String f67974h;

    /* renamed from: i */
    public String f67975i;

    /* renamed from: j */
    public boolean f67976j;

    /* renamed from: k */
    public boolean f67977k;

    /* renamed from: l */
    public C17386t f67978l;

    /* renamed from: m */
    public boolean f67979m;

    /* renamed from: n */
    public boolean f67980n;

    /* renamed from: o */
    public boolean f67981o;

    /* renamed from: p */
    public String f67982p;

    /* renamed from: q */
    public int f67983q;

    /* renamed from: r */
    public boolean f67984r;

    /* renamed from: s */
    public boolean f67985s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$a */
    public class C18682a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67986a;

        public C18682a(final NoteBook val$noteBook) {
            this.f67986a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m73923a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f67986a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(NoteMoveViewModel.this.f67978l.m67729E(this.f67986a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73923a = m73923a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73923a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$b */
    public class C18683b implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67988a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67989b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67990c;

        public C18683b(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$finalLiveData) {
            this.f67988a = val$time;
            this.f67989b = val$mediatorLiveData;
            this.f67990c = val$finalLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67988a));
            this.f67989b.removeSource(this.f67990c);
            if (noteBooks == null) {
                noteBooks = new ArrayList<>();
            }
            NoteMoveViewModel.this.f67969c.clear();
            NoteMoveViewModel.this.f67969c.addAll(noteBooks);
            NoteMoveViewModel.this.m73893J(noteBooks);
            NoteMoveViewModel.this.m73871V();
            if (NoteMoveViewModel.this.f67970d != null) {
                NoteMoveViewModel.this.f67970d.postValue(NoteMoveViewModel.this.f67969c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$c */
    public class C18684c implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67992a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67993b;

        public C18684c(final MediatorLiveData val$mediatorLiveData, final LiveData val$cooperateLiveData) {
            this.f67992a = val$mediatorLiveData;
            this.f67993b = val$cooperateLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67992a.removeSource(this.f67993b);
            if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                List list = data.getList();
                if (list != null) {
                    NoteMoveViewModel.this.f67969c.addAll(list);
                }
                if (NoteMoveViewModel.this.f67970d != null) {
                    NoteMoveViewModel.this.f67970d.postValue(NoteMoveViewModel.this.f67969c);
                }
                if (data.getPoff() != null) {
                    NoteMoveViewModel.this.f67982p = data.getPoff().getLastValue() + "";
                    NoteMoveViewModel.this.f67983q = data.getPoff().getLastPage();
                } else if (list == null || list.size() < NoteMoveViewModel.f67966t) {
                    NoteMoveViewModel.this.f67983q = 1;
                }
            }
            this.f67992a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$d */
    public class C18685d implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67995a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67996b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67997c;

        public C18685d(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67995a = val$time;
            this.f67996b = val$mediatorLiveData;
            this.f67997c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67995a));
            this.f67996b.removeSource(this.f67997c);
            if (NoteMoveViewModel.this.f67985s) {
                if (noteBooks == null) {
                    noteBooks = new ArrayList<>();
                }
                NoteMoveViewModel.this.f67969c.clear();
                NoteMoveViewModel.this.f67969c.addAll(noteBooks);
                NoteMoveViewModel.this.m73893J(noteBooks);
                NoteMoveViewModel.this.m73871V();
                if (NoteMoveViewModel.this.f67970d != null) {
                    NoteMoveViewModel.this.f67970d.postValue(NoteMoveViewModel.this.f67969c);
                }
                MediatorLiveData mediatorLiveData = this.f67996b;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(noteBooks);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$e */
    public class C18686e implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67999a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f68000b;

        public C18686e(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67999a = val$mediatorLiveData;
            this.f68000b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (!tDataListApiResponse.m132375f()) {
                this.f67999a.removeSource(this.f68000b);
                if (!NoteMoveViewModel.this.f67985s) {
                    if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                        List list = data.getList();
                        if (TextUtils.isEmpty(NoteMoveViewModel.this.f67982p)) {
                            NoteMoveViewModel.this.f67969c.clear();
                        }
                        if (list != null) {
                            NoteMoveViewModel.this.f67969c.addAll(list);
                        }
                        if (NoteMoveViewModel.this.f67970d != null) {
                            NoteMoveViewModel.this.f67970d.postValue(NoteMoveViewModel.this.f67969c);
                        }
                        if (data.getPoff() != null) {
                            NoteMoveViewModel.this.f67982p = data.getPoff().getLastValue() + "";
                            NoteMoveViewModel.this.f67983q = data.getPoff().getLastPage();
                        } else if (list == null || list.size() < NoteMoveViewModel.f67966t) {
                            NoteMoveViewModel.this.f67983q = 1;
                        }
                    }
                    this.f67999a.postValue(tDataListApiResponse.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$f */
    public class C18687f implements InterfaceC40499d<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f68002a;

        public C18687f(final MediatorLiveData val$mediatorLiveData) {
            this.f68002a = val$mediatorLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> noteBooks) {
            NoteMoveViewModel.this.f67969c.clear();
            if (noteBooks != null) {
                NoteMoveViewModel.this.f67969c.addAll(noteBooks);
            }
            this.f68002a.postValue(noteBooks);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$g */
    public class C18688g implements InterfaceC40498c<List<NoteBook>> {
        public C18688g() {
        }

        /* renamed from: a */
        public List<NoteBook> m73929a() {
            List<NoteBook> listM67231y;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteMoveViewModel.this.f67977k) {
                listM67231y = C17373o.m67576n(NoteMoveViewModel.this.getApplication()).m67590v(NoteMoveViewModel.this.f67968b, NoteMoveViewModel.this.f67967a);
            } else {
                listM67231y = C17334f.m67173u(NoteMoveViewModel.this.getApplication()).m67231y(NoteMoveViewModel.this.m73919w(), false);
                NoteMoveViewModel.this.f67978l.m67738z(listM67231y);
                NoteMoveViewModel.this.f67978l.m67726B();
            }
            if (listM67231y != null && !listM67231y.isEmpty() && !NoteMoveViewModel.this.f67984r) {
                for (int size = listM67231y.size() - 1; size >= 0; size--) {
                    NoteBook noteBook = listM67231y.get(size);
                    if (noteBook.getCategory() == 5) {
                        listM67231y.remove(noteBook);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67231y;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73929a = m73929a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73929a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$h */
    public class C18689h implements InterfaceC40499d<List<NoteBook>> {
        public C18689h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> bookList) {
            if (NoteMoveViewModel.this.f67970d != null) {
                NoteMoveViewModel.this.f67970d.postValue(NoteMoveViewModel.this.f67969c);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$i */
    public class C18690i implements InterfaceC40498c<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ List f68006a;

        public C18690i(final List val$list_notebook) {
            this.f68006a = val$list_notebook;
        }

        /* renamed from: a */
        public List<NoteBook> m73931a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f68006a;
            if (list != null && !list.isEmpty()) {
                for (NoteBook noteBook : this.f68006a) {
                    int iM67227t = C17334f.m67173u(NoteMoveViewModel.this.getApplication()).m67227t(noteBook);
                    noteBook.setNumCount(iM67227t);
                    C17369k.m67541c().m67544d(noteBook.getCid(), iM67227t);
                }
            }
            List<NoteBook> list2 = this.f68006a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73931a = m73931a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73931a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteMoveViewModel$j */
    public class C18691j implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f68008a;

        public C18691j(final MediatorLiveData val$liveData) {
            this.f68008a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f68008a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public boolean m73871V() {
        if (this.f67969c.isEmpty() || !this.f67978l.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: A */
    public boolean m73884A() {
        return this.f67979m;
    }

    /* renamed from: B */
    public boolean m73885B() {
        return this.f67985s;
    }

    /* renamed from: C */
    public boolean m73886C() {
        NoteBook noteBook = this.f67967a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f67967a.getCid());
    }

    /* renamed from: D */
    public boolean m73887D() {
        return this.f67977k;
    }

    /* renamed from: F */
    public LiveData<TListNewData<NoteBook>> m73889F() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67966t, this.f67982p, this.f67968b);
        mediatorLiveData.addSource(liveDataM133550j, new C18686e(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: G */
    public LiveData<List<NoteBook>> m73890G() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18688g()).mo31205b(new C18687f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: H */
    public LiveData<TListNewData<NoteBook>> m73891H() {
        LiveData<List<NoteBook>> liveDataM133555p = TextUtils.isEmpty(this.f67982p) ? C32823d.m133542k().m133555p(getApplication(), this.f67968b) : null;
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67966t, this.f67982p, this.f67968b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (liveDataM133555p != null) {
            mediatorLiveData.addSource(liveDataM133555p, new C18683b(jCurrentTimeMillis, mediatorLiveData, liveDataM133555p));
        }
        mediatorLiveData.addSource(liveDataM133550j, new C18684c(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: K */
    public void m73894K(boolean batchEdit) {
        this.f67976j = batchEdit;
    }

    /* renamed from: L */
    public void m73895L(boolean canSelectHeji) {
        this.f67984r = canSelectHeji;
    }

    /* renamed from: M */
    public void m73896M(int from) {
        this.f67971e = from;
    }

    /* renamed from: N */
    public void m73897N(String kw2) {
        this.f67968b = kw2;
    }

    /* renamed from: O */
    public void m73898O(int lastPage) {
        this.f67983q = lastPage;
    }

    /* renamed from: P */
    public void m73899P(String lastValue) {
        this.f67982p = lastValue;
    }

    /* renamed from: Q */
    public void m73900Q(int mMaxW) {
        this.f67972f = mMaxW;
    }

    /* renamed from: R */
    public void m73901R(boolean my2) {
        this.f67985s = my2;
    }

    /* renamed from: S */
    public void m73902S(int noteBookType) {
        this.f67973g = noteBookType;
    }

    /* renamed from: T */
    public void m73903T(boolean searchModel) {
        this.f67977k = searchModel;
    }

    /* renamed from: U */
    public void m73904U(NoteBook pNoteBook) {
        this.f67967a = pNoteBook;
    }

    /* renamed from: Y */
    public LiveData<Boolean> m73907Y(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18682a(noteBook)).mo31205b(new C18691j(mediatorLiveData));
        return mediatorLiveData;
    }

    public void clear() {
        this.f67969c.clear();
    }

    /* renamed from: n */
    public int m73910n() {
        return this.f67971e;
    }

    /* renamed from: o */
    public String m73911o() {
        return this.f67968b;
    }

    /* renamed from: p */
    public int m73912p() {
        return this.f67983q;
    }

    /* renamed from: q */
    public String m73913q() {
        return this.f67982p;
    }

    /* renamed from: s */
    public int m73915s() {
        return this.f67972f;
    }

    /* renamed from: t */
    public MediatorLiveData<ArrayList<NoteBook>> m73916t() {
        return this.f67970d;
    }

    /* renamed from: u */
    public int m73917u() {
        return this.f67973g;
    }

    /* renamed from: v */
    public ArrayList<NoteBook> m73918v() {
        return this.f67969c;
    }

    /* renamed from: x */
    public boolean m73920x() {
        return this.f67976j;
    }

    /* renamed from: y */
    public boolean m73921y() {
        return this.f67984r;
    }

    /* renamed from: z */
    public boolean m73922z() {
        return this.f67969c.isEmpty();
    }

    public NoteMoveViewModel(@NonNull Application application) {
        super(application);
        this.f67969c = new ArrayList<>();
        this.f67970d = new MediatorLiveData<>();
        this.f67979m = false;
        this.f67980n = false;
        this.f67981o = false;
        this.f67982p = "";
        this.f67983q = 0;
        this.f67984r = true;
        this.f67985s = true;
        this.f67972f = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f67978l = new C17386t(getApplication(), this.f67969c);
    }

    /* renamed from: E */
    public boolean m73888E() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: I */
    public LiveData<List<NoteBook>> m73892I() {
        LiveData<List<NoteBook>> liveDataM133555p = C32823d.m133542k().m133555p(getApplication(), this.f67968b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM133555p, new C18685d(System.currentTimeMillis(), mediatorLiveData, liveDataM133555p));
        return mediatorLiveData;
    }

    /* renamed from: J */
    public void m73893J(List<NoteBook> list_notebook) {
        C40496a.m164886b().mo31222a(new C18690i(list_notebook)).mo31205b(new C18689h());
    }

    /* renamed from: W */
    public void m73905W() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: X */
    public void m73906X() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: Z */
    public LiveData<TData<String>> m73908Z(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: m */
    public LiveData<C35109t<TData<String>>> m73909m(String puid) {
        return C32823d.m133542k().m133546f(puid);
    }

    /* renamed from: r */
    public LiveData<NoteBook> m73914r(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: w */
    public String m73919w() {
        if (m73886C()) {
            return "";
        }
        return this.f67967a.getCid();
    }
}
