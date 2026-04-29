package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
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
import java.util.Iterator;
import java.util.List;
import p548ek.C32823d;
import p548ek.C32825f;
import p678j9.C35109t;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiListViewModel extends AndroidViewModel {

    /* renamed from: x */
    public static int f67796x = 50;

    /* renamed from: a */
    public NoteBook f67797a;

    /* renamed from: b */
    public String f67798b;

    /* renamed from: c */
    public boolean f67799c;

    /* renamed from: d */
    public ArrayList<NoteBook> f67800d;

    /* renamed from: e */
    public ArrayList<NoteBook> f67801e;

    /* renamed from: f */
    public MediatorLiveData<ArrayList<NoteBook>> f67802f;

    /* renamed from: g */
    public int f67803g;

    /* renamed from: h */
    public int f67804h;

    /* renamed from: i */
    public int f67805i;

    /* renamed from: j */
    public int f67806j;

    /* renamed from: k */
    public String f67807k;

    /* renamed from: l */
    public String f67808l;

    /* renamed from: m */
    public boolean f67809m;

    /* renamed from: n */
    public boolean f67810n;

    /* renamed from: o */
    public boolean f67811o;

    /* renamed from: p */
    public C17386t f67812p;

    /* renamed from: q */
    public boolean f67813q;

    /* renamed from: r */
    public boolean f67814r;

    /* renamed from: s */
    public boolean f67815s;

    /* renamed from: t */
    public NoteBook f67816t;

    /* renamed from: u */
    public boolean f67817u;

    /* renamed from: v */
    public String f67818v;

    /* renamed from: w */
    public int f67819w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$a */
    public class C18639a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67820a;

        public C18639a(final NoteBook val$noteBook) {
            this.f67820a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m73613a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f67820a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(NoteHeJiListViewModel.this.f67812p.m67729E(this.f67820a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73613a = m73613a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73613a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$b */
    public class C18640b implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67822a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67823b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67824c;

        public C18640b(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$finalLiveData) {
            this.f67822a = val$time;
            this.f67823b = val$mediatorLiveData;
            this.f67824c = val$finalLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67822a));
            this.f67823b.removeSource(this.f67824c);
            if (noteBooks == null) {
                noteBooks = new ArrayList<>();
            }
            NoteHeJiListViewModel.this.f67801e.clear();
            NoteHeJiListViewModel.this.f67801e.addAll(noteBooks);
            NoteHeJiListViewModel.this.m73570V(noteBooks);
            NoteHeJiListViewModel.this.m73548u0();
            if (NoteHeJiListViewModel.this.f67802f != null) {
                NoteHeJiListViewModel.this.f67802f.postValue(NoteHeJiListViewModel.this.f67801e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$c */
    public class C18641c implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67826a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67827b;

        public C18641c(final MediatorLiveData val$mediatorLiveData, final LiveData val$cooperateLiveData) {
            this.f67826a = val$mediatorLiveData;
            this.f67827b = val$cooperateLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67826a.removeSource(this.f67827b);
            if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                List list = data.getList();
                if (list != null) {
                    NoteHeJiListViewModel.this.f67801e.addAll(list);
                }
                if (NoteHeJiListViewModel.this.f67802f != null) {
                    NoteHeJiListViewModel.this.f67802f.postValue(NoteHeJiListViewModel.this.f67801e);
                }
                if (data.getPoff() != null) {
                    NoteHeJiListViewModel.this.f67818v = data.getPoff().getLastValue() + "";
                    NoteHeJiListViewModel.this.f67819w = data.getPoff().getLastPage();
                } else if (list == null || list.size() < NoteHeJiListViewModel.f67796x) {
                    NoteHeJiListViewModel.this.f67819w = 1;
                }
            }
            this.f67826a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$d */
    public class C18642d implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67829a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67830b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67831c;

        public C18642d(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67829a = val$time;
            this.f67830b = val$mediatorLiveData;
            this.f67831c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67829a));
            this.f67830b.removeSource(this.f67831c);
            if (NoteHeJiListViewModel.this.f67817u) {
                if (noteBooks == null) {
                    noteBooks = new ArrayList<>();
                }
                NoteHeJiListViewModel.this.f67801e.clear();
                NoteHeJiListViewModel.this.f67801e.addAll(noteBooks);
                NoteHeJiListViewModel.this.m73570V(noteBooks);
                NoteHeJiListViewModel.this.m73548u0();
                if (NoteHeJiListViewModel.this.f67802f != null) {
                    NoteHeJiListViewModel.this.f67802f.postValue(NoteHeJiListViewModel.this.f67801e);
                }
                MediatorLiveData mediatorLiveData = this.f67830b;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(noteBooks);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$e */
    public class C18643e implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67833a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67834b;

        public C18643e(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67833a = val$mediatorLiveData;
            this.f67834b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (!tDataListApiResponse.m132375f()) {
                this.f67833a.removeSource(this.f67834b);
                if (!NoteHeJiListViewModel.this.f67817u) {
                    if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                        List list = data.getList();
                        if (TextUtils.isEmpty(NoteHeJiListViewModel.this.f67818v)) {
                            NoteHeJiListViewModel.this.f67801e.clear();
                        }
                        if (list != null) {
                            NoteHeJiListViewModel.this.f67801e.addAll(list);
                        }
                        if (NoteHeJiListViewModel.this.f67802f != null) {
                            NoteHeJiListViewModel.this.f67802f.postValue(NoteHeJiListViewModel.this.f67801e);
                        }
                        if (data.getPoff() != null) {
                            NoteHeJiListViewModel.this.f67818v = data.getPoff().getLastValue() + "";
                            NoteHeJiListViewModel.this.f67819w = data.getPoff().getLastPage();
                        } else if (list == null || list.size() < NoteHeJiListViewModel.f67796x) {
                            NoteHeJiListViewModel.this.f67819w = 1;
                        }
                    }
                    this.f67833a.postValue(tDataListApiResponse.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$f */
    public class C18644f implements InterfaceC40499d<List<NoteBook>> {
        public C18644f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> bookList) {
            if (NoteHeJiListViewModel.this.f67802f != null) {
                NoteHeJiListViewModel.this.f67802f.postValue(NoteHeJiListViewModel.this.f67801e);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$g */
    public class C18645g implements InterfaceC40498c<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ List f67837a;

        public C18645g(final List val$list_notebook) {
            this.f67837a = val$list_notebook;
        }

        /* renamed from: a */
        public List<NoteBook> m73619a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f67837a;
            if (list != null && !list.isEmpty()) {
                for (NoteBook noteBook : this.f67837a) {
                    if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        int iM67227t = C17334f.m67173u(NoteHeJiListViewModel.this.getApplication()).m67227t(noteBook);
                        noteBook.setNumCount(iM67227t);
                        C17369k.m67541c().m67544d(noteBook.getCid(), iM67227t);
                    }
                }
            }
            List<NoteBook> list2 = this.f67837a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73619a = m73619a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73619a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$h */
    public class C18646h implements InterfaceC40499d<NoteBook> {
        public C18646h() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (noteBook == null || noteBook.getEditStatus() == 2) {
                return;
            }
            NoteHeJiListViewModel.this.f67797a = noteBook;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$i */
    public class C18647i implements InterfaceC40498c<NoteBook> {
        public C18647i() {
        }

        /* renamed from: a */
        public NoteBook m73621a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67176C = C17334f.m67173u(NoteHeJiListViewModel.this.getApplication()).m67176C(NoteHeJiListViewModel.this.f67797a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM73621a = m73621a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM73621a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel$j */
    public class C18648j implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67841a;

        public C18648j(final MediatorLiveData val$liveData) {
            this.f67841a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67841a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u0 */
    public boolean m73548u0() {
        if (this.f67801e.isEmpty() || !this.f67812p.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: A */
    public NoteBook m73549A() {
        return this.f67797a;
    }

    /* renamed from: B */
    public MediatorLiveData<ArrayList<NoteBook>> m73550B() {
        return this.f67802f;
    }

    /* renamed from: C */
    public int m73551C() {
        return this.f67806j;
    }

    /* renamed from: D */
    public ArrayList<NoteBook> m73552D() {
        return this.f67801e;
    }

    /* renamed from: E */
    public int m73553E() {
        if (this.f67799c || this.f67811o) {
            return this.f67800d.size();
        }
        return -1;
    }

    /* renamed from: F */
    public SelectNoteData m73554F() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f67800d);
        return selectNoteData;
    }

    /* renamed from: G */
    public ArrayList<NoteBook> m73555G() {
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        Iterator<NoteBook> it = this.f67800d.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: H */
    public boolean m73556H() {
        return this.f67815s;
    }

    /* renamed from: I */
    public boolean m73557I() {
        return this.f67809m;
    }

    /* renamed from: J */
    public boolean m73558J() {
        return this.f67814r;
    }

    /* renamed from: K */
    public boolean m73559K() {
        return this.f67799c;
    }

    /* renamed from: L */
    public boolean m73560L() {
        return this.f67801e.isEmpty();
    }

    /* renamed from: M */
    public boolean m73561M() {
        return this.f67813q;
    }

    /* renamed from: N */
    public boolean m73562N() {
        return this.f67817u;
    }

    /* renamed from: O */
    public boolean m73563O() {
        NoteBook noteBook = this.f67797a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f67797a.getCid());
    }

    /* renamed from: P */
    public boolean m73564P() {
        return this.f67811o;
    }

    /* renamed from: Q */
    public boolean m73565Q() {
        return this.f67800d.isEmpty();
    }

    /* renamed from: S */
    public LiveData<TListNewData<NoteBook>> m73567S() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67796x, this.f67818v, this.f67798b);
        mediatorLiveData.addSource(liveDataM133550j, new C18643e(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: U */
    public LiveData<TListNewData<NoteBook>> m73569U() {
        LiveData<List<NoteBook>> liveDataM133555p = TextUtils.isEmpty(this.f67818v) ? C32823d.m133542k().m133555p(getApplication(), this.f67798b) : null;
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67796x, this.f67818v, this.f67798b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (liveDataM133555p != null) {
            mediatorLiveData.addSource(liveDataM133555p, new C18640b(jCurrentTimeMillis, mediatorLiveData, liveDataM133555p));
        }
        mediatorLiveData.addSource(liveDataM133550j, new C18641c(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: X */
    public MediatorLiveData<TData<String>> m73571X(NoteBook selNoteBook) {
        int size;
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        TData<String> tData = new TData<>();
        if ((this.f67799c && this.f67803g != C10883e.f36826J) || this.f67809m) {
            int i11 = 0;
            while (true) {
                if (i11 < this.f67800d.size()) {
                    NoteBook noteBook = this.f67800d.get(i11);
                    if ((noteBook instanceof NoteBook) && noteBook.getCid().equals(selNoteBook.getCid())) {
                        this.f67800d.remove(i11);
                        break;
                    }
                    i11++;
                } else {
                    if (this.f67805i > 0) {
                        if (this.f67803g != C10883e.f36826J) {
                            size = this.f67800d.size();
                        } else {
                            ArrayList<NoteBook> arrayList = this.f67800d;
                            if (arrayList == null || arrayList.isEmpty()) {
                                size = 0;
                            } else {
                                Iterator<NoteBook> it = this.f67800d.iterator();
                                int i12 = 0;
                                while (it.hasNext()) {
                                    NoteBook next = it.next();
                                    if ((next instanceof Note) || (next instanceof NoteInfo)) {
                                        i12++;
                                    }
                                }
                                size = i12;
                            }
                        }
                        if (size >= this.f67805i) {
                            tData.setResult(0);
                            tData.setErrorMsg("最多只能加" + this.f67805i + "个，不能再加了哦！");
                            mediatorLiveData.postValue(tData);
                            return mediatorLiveData;
                        }
                    }
                    if (this.f67810n) {
                        this.f67800d.clear();
                    }
                    this.f67800d.add(selNoteBook);
                }
            }
            tData.setResult(1);
        }
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: Y */
    public void m73572Y(boolean addHeJi) {
        this.f67815s = addHeJi;
    }

    /* renamed from: Z */
    public void m73573Z(boolean batchEdit) {
        this.f67809m = batchEdit;
    }

    /* renamed from: a0 */
    public void m73574a0(boolean canNewHeJi) {
        this.f67814r = canNewHeJi;
    }

    /* renamed from: b0 */
    public void m73575b0(boolean choiceModel) {
        this.f67799c = choiceModel;
    }

    /* renamed from: c0 */
    public void m73576c0(String classId) {
        this.f67807k = classId;
    }

    public void clear() {
        this.f67801e.clear();
    }

    /* renamed from: d0 */
    public void m73577d0(String courseId) {
        this.f67808l = courseId;
    }

    /* renamed from: f0 */
    public void m73578f0(int from) {
        this.f67803g = from;
    }

    /* renamed from: g0 */
    public void m73579g0(NoteBook hejiNoteBook) {
        this.f67816t = hejiNoteBook;
        if (hejiNoteBook != null) {
            this.f67800d.add(hejiNoteBook);
        }
    }

    /* renamed from: i0 */
    public void m73581i0(String kw2) {
        this.f67798b = kw2;
    }

    /* renamed from: j0 */
    public void m73582j0(int lastPage) {
        this.f67819w = lastPage;
    }

    /* renamed from: k0 */
    public void m73584k0(String lastValue) {
        this.f67818v = lastValue;
    }

    /* renamed from: l */
    public void m73585l() {
        this.f67800d.clear();
    }

    /* renamed from: m0 */
    public void m73587m0(int limitCount) {
        this.f67805i = limitCount;
    }

    /* renamed from: n */
    public final void m73588n(NoteBook noteBook) {
        ArrayList<NoteBook> arrayList;
        if (noteBook == null || TextUtils.isEmpty(noteBook.getCid()) || (arrayList = this.f67801e) == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<NoteBook> it = this.f67801e.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            if ((next instanceof NoteBook) && TextUtils.equals(next.getCid(), noteBook.getCid())) {
                this.f67801e.remove(next);
                return;
            }
        }
    }

    /* renamed from: n0 */
    public void m73589n0(ArrayList<NoteBook> listSelected) {
        this.f67800d = listSelected;
    }

    /* renamed from: o0 */
    public void m73591o0(int mMaxW) {
        this.f67804h = mMaxW;
    }

    /* renamed from: p */
    public String m73592p() {
        return this.f67807k;
    }

    /* renamed from: p0 */
    public void m73593p0(boolean my2) {
        this.f67817u = my2;
    }

    /* renamed from: q */
    public String m73594q() {
        return this.f67808l;
    }

    /* renamed from: q0 */
    public void m73595q0(NoteBook mNoteBook) {
        this.f67797a = mNoteBook;
        if (mNoteBook != null) {
            m73610y0();
        }
    }

    /* renamed from: r */
    public int m73596r() {
        return this.f67803g;
    }

    /* renamed from: r0 */
    public void m73597r0(int noteBookType) {
        this.f67806j = noteBookType;
    }

    /* renamed from: s */
    public NoteBook m73598s() {
        return this.f67816t;
    }

    /* renamed from: s0 */
    public void m73599s0(boolean onlyCanSelectOne) {
        this.f67810n = onlyCanSelectOne;
    }

    /* renamed from: t */
    public String m73600t() {
        return this.f67798b;
    }

    /* renamed from: t0 */
    public void m73601t0(boolean searchModel) {
        this.f67811o = searchModel;
    }

    /* renamed from: u */
    public int m73602u() {
        return this.f67819w;
    }

    /* renamed from: v */
    public String m73603v() {
        return this.f67818v;
    }

    /* renamed from: w */
    public int m73605w() {
        return this.f67805i;
    }

    /* renamed from: x */
    public ArrayList<NoteBook> m73607x() {
        return this.f67800d;
    }

    /* renamed from: x0 */
    public LiveData<Boolean> m73608x0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18639a(noteBook)).mo31205b(new C18648j(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: z */
    public int m73611z() {
        return this.f67804h;
    }

    public NoteHeJiListViewModel(@NonNull Application application) {
        super(application);
        this.f67800d = new ArrayList<>();
        this.f67801e = new ArrayList<>();
        this.f67802f = new MediatorLiveData<>();
        this.f67813q = false;
        this.f67814r = false;
        this.f67815s = false;
        this.f67817u = true;
        this.f67818v = "";
        this.f67819w = 0;
        this.f67804h = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f67812p = new C17386t(getApplication(), this.f67801e);
    }

    /* renamed from: W */
    private LiveData<Object> m73537W(NoteBook noteBook) {
        return C32825f.m133578j().m133605x(noteBook, getApplication());
    }

    /* renamed from: R */
    public boolean m73566R() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: T */
    public LiveData<List<NoteBook>> m73568T() {
        LiveData<List<NoteBook>> liveDataM133555p = C32823d.m133542k().m133555p(getApplication(), this.f67798b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM133555p, new C18642d(System.currentTimeMillis(), mediatorLiveData, liveDataM133555p));
        return mediatorLiveData;
    }

    /* renamed from: V */
    public void m73570V(List<NoteBook> list_notebook) {
        C40496a.m164886b().mo31222a(new C18645g(list_notebook)).mo31205b(new C18644f());
    }

    /* renamed from: h0 */
    public void m73580h0(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteBook) {
                    this.f67800d.add((NoteBook) next);
                }
            }
        }
    }

    /* renamed from: k */
    public LiveData<C35109t<TData<String>>> m73583k(String puid) {
        return C32823d.m133542k().m133546f(puid);
    }

    /* renamed from: m */
    public LiveData<Object> m73586m(NoteBook noteBook) {
        m73590o(noteBook);
        return m73537W(noteBook);
    }

    /* renamed from: o */
    public final void m73590o(NoteBook noteBook) {
        m73588n(noteBook);
        this.f67802f.postValue(this.f67801e);
    }

    /* renamed from: v0 */
    public void m73604v0() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: w0 */
    public void m73606w0() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: y */
    public LiveData<NoteBook> m73609y(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: y0 */
    public void m73610y0() {
        C40496a.m164886b().mo31222a(new C18647i()).mo31205b(new C18646h());
    }

    /* renamed from: z0 */
    public LiveData<TData<String>> m73612z0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }
}
