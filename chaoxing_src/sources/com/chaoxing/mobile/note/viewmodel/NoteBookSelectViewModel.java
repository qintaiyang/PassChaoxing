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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17369k;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.notify.bean.DataInfo;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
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
public class NoteBookSelectViewModel extends AndroidViewModel {

    /* renamed from: u */
    public static int f67747u = 50;

    /* renamed from: a */
    public NoteBook f67748a;

    /* renamed from: b */
    public String f67749b;

    /* renamed from: c */
    public ArrayList<NoteBook> f67750c;

    /* renamed from: d */
    public MediatorLiveData<ArrayList<NoteBook>> f67751d;

    /* renamed from: e */
    public int f67752e;

    /* renamed from: f */
    public int f67753f;

    /* renamed from: g */
    public int f67754g;

    /* renamed from: h */
    public String f67755h;

    /* renamed from: i */
    public String f67756i;

    /* renamed from: j */
    public boolean f67757j;

    /* renamed from: k */
    public boolean f67758k;

    /* renamed from: l */
    public C17386t f67759l;

    /* renamed from: m */
    public boolean f67760m;

    /* renamed from: n */
    public boolean f67761n;

    /* renamed from: o */
    public boolean f67762o;

    /* renamed from: p */
    public String f67763p;

    /* renamed from: q */
    public int f67764q;

    /* renamed from: r */
    public boolean f67765r;

    /* renamed from: s */
    public boolean f67766s;

    /* renamed from: t */
    public int f67767t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$a */
    public class C18627a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67768a;

        public C18627a(final NoteBook val$noteBook) {
            this.f67768a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m73525a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f67768a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(NoteBookSelectViewModel.this.f67759l.m67729E(this.f67768a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73525a = m73525a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73525a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$b */
    public class C18628b implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67770a;

        public C18628b(final MediatorLiveData val$liveData) {
            this.f67770a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            MediatorLiveData mediatorLiveData = this.f67770a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteBook);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$c */
    public class C18629c implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f67772a;

        public C18629c(final String val$noteBookCid) {
            this.f67772a = val$noteBookCid;
        }

        /* renamed from: a */
        public NoteBook m73527a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67182I = C17334f.m67173u(NoteBookSelectViewModel.this.getApplication()).m67182I(this.f67772a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67182I;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM73527a = m73527a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM73527a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$d */
    public class C18630d implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67774a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67775b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67776c;

        public C18630d(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$finalLiveData) {
            this.f67774a = val$time;
            this.f67775b = val$mediatorLiveData;
            this.f67776c = val$finalLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67774a));
            this.f67775b.removeSource(this.f67776c);
            if (noteBooks == null) {
                noteBooks = new ArrayList<>();
            }
            NoteBookSelectViewModel.this.f67750c.clear();
            NoteBookSelectViewModel.this.f67750c.addAll(noteBooks);
            NoteBookSelectViewModel.this.m73495M(noteBooks);
            NoteBookSelectViewModel.this.m73469Z();
            if (NoteBookSelectViewModel.this.f67751d != null) {
                NoteBookSelectViewModel.this.f67751d.postValue(NoteBookSelectViewModel.this.f67750c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$e */
    public class C18631e implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67778a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67779b;

        public C18631e(final MediatorLiveData val$mediatorLiveData, final LiveData val$cooperateLiveData) {
            this.f67778a = val$mediatorLiveData;
            this.f67779b = val$cooperateLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67778a.removeSource(this.f67779b);
            if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                List list = data.getList();
                if (list != null) {
                    NoteBookSelectViewModel.this.f67750c.addAll(list);
                }
                if (NoteBookSelectViewModel.this.f67751d != null) {
                    NoteBookSelectViewModel.this.f67751d.postValue(NoteBookSelectViewModel.this.f67750c);
                }
                if (data.getPoff() != null) {
                    NoteBookSelectViewModel.this.f67763p = data.getPoff().getLastValue() + "";
                    NoteBookSelectViewModel.this.f67764q = data.getPoff().getLastPage();
                } else if (list == null || list.size() < NoteBookSelectViewModel.f67747u) {
                    NoteBookSelectViewModel.this.f67764q = 1;
                }
            }
            this.f67778a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$f */
    public class C18632f implements Observer<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f67781a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67782b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67783c;

        public C18632f(final long val$time, final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67781a = val$time;
            this.f67782b = val$mediatorLiveData;
            this.f67783c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67781a));
            this.f67782b.removeSource(this.f67783c);
            if (NoteBookSelectViewModel.this.f67766s) {
                if (noteBooks == null) {
                    noteBooks = new ArrayList<>();
                }
                NoteBookSelectViewModel.this.f67750c.clear();
                NoteBookSelectViewModel.this.f67750c.addAll(noteBooks);
                NoteBookSelectViewModel.this.m73495M(noteBooks);
                NoteBookSelectViewModel.this.m73469Z();
                if (NoteBookSelectViewModel.this.f67751d != null) {
                    NoteBookSelectViewModel.this.f67751d.postValue(NoteBookSelectViewModel.this.f67750c);
                }
                MediatorLiveData mediatorLiveData = this.f67782b;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(noteBooks);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$g */
    public class C18633g implements Observer<C32518b<TListNewData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67785a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67786b;

        public C18633g(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67785a = val$mediatorLiveData;
            this.f67786b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TListNewData<NoteBook>> tDataListApiResponse) {
            TListNewData<NoteBook> tListNewData;
            DataInfo data;
            if (!tDataListApiResponse.m132375f()) {
                this.f67785a.removeSource(this.f67786b);
                if (!NoteBookSelectViewModel.this.f67766s) {
                    if (tDataListApiResponse.m132376g() && (tListNewData = tDataListApiResponse.f125855c) != null && tListNewData.getResult() == 1 && (data = tListNewData.getData()) != null) {
                        List list = data.getList();
                        if (TextUtils.isEmpty(NoteBookSelectViewModel.this.f67763p)) {
                            NoteBookSelectViewModel.this.f67750c.clear();
                        }
                        if (list != null) {
                            NoteBookSelectViewModel.this.f67750c.addAll(list);
                        }
                        if (NoteBookSelectViewModel.this.f67751d != null) {
                            NoteBookSelectViewModel.this.f67751d.postValue(NoteBookSelectViewModel.this.f67750c);
                        }
                        if (data.getPoff() != null) {
                            NoteBookSelectViewModel.this.f67763p = data.getPoff().getLastValue() + "";
                            NoteBookSelectViewModel.this.f67764q = data.getPoff().getLastPage();
                        } else if (list == null || list.size() < NoteBookSelectViewModel.f67747u) {
                            NoteBookSelectViewModel.this.f67764q = 1;
                        }
                    }
                    this.f67785a.postValue(tDataListApiResponse.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$h */
    public class C18634h implements InterfaceC40499d<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67788a;

        public C18634h(final MediatorLiveData val$mediatorLiveData) {
            this.f67788a = val$mediatorLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> noteBooks) {
            NoteBookSelectViewModel.this.f67750c.clear();
            if (noteBooks != null) {
                NoteBookSelectViewModel.this.f67750c.addAll(noteBooks);
            }
            this.f67788a.postValue(noteBooks);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$i */
    public class C18635i implements InterfaceC40498c<List<NoteBook>> {
        public C18635i() {
        }

        /* renamed from: a */
        public List<NoteBook> m73533a() {
            String cid;
            List<NoteBook> listM67231y;
            int iM67217n;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteBookSelectViewModel.this.f67748a != null) {
                cid = NoteBookSelectViewModel.this.f67748a.getCid();
            } else {
                cid = null;
            }
            if (NoteBookSelectViewModel.this.f67758k) {
                listM67231y = C17373o.m67576n(NoteBookSelectViewModel.this.getApplication()).m67590v(NoteBookSelectViewModel.this.f67749b, NoteBookSelectViewModel.this.f67748a);
            } else {
                listM67231y = C17334f.m67173u(NoteBookSelectViewModel.this.getApplication()).m67231y(cid, false);
                NoteBookSelectViewModel.this.f67759l.m67738z(listM67231y);
                NoteBookSelectViewModel.this.f67759l.m67726B();
            }
            if (listM67231y != null && !listM67231y.isEmpty()) {
                int i11 = 0;
                while (i11 < listM67231y.size()) {
                    NoteBook noteBook = listM67231y.get(i11);
                    if (noteBook.getCategory() == 5 || noteBook.getCategory() == 6) {
                        noteBook.setSubNoteBookCount(0);
                    }
                    if (!NoteBookSelectViewModel.this.f67765r && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                        listM67231y.remove(i11);
                        i11--;
                    }
                    i11++;
                }
                if (!NoteBookSelectViewModel.this.f67758k && NoteBookSelectViewModel.this.f67767t <= 0 && NoteBookSelectViewModel.this.f67748a == null && NoteBookSelectViewModel.this.f67765r && (iM67217n = C17334f.m67173u(NoteBookSelectViewModel.this.getApplication()).m67217n()) > 0) {
                    NoteBook noteBook2 = new NoteBook();
                    noteBook2.setName(NoteBookSelectViewModel.this.getApplication().getString(C8207R.string.comment_note_subject_lib));
                    noteBook2.setOpenedState(0);
                    noteBook2.setCid(NoteListViewModel.f67886y);
                    noteBook2.setSubNoteBookCount(iM67217n);
                    listM67231y.add(0, noteBook2);
                }
            }
            if (!NoteBookSelectViewModel.this.f67758k) {
                if (NoteBookSelectViewModel.this.f67767t <= 0 && NoteBookSelectViewModel.this.f67748a == null) {
                    NoteBook noteBook3 = new NoteBook();
                    noteBook3.setCid("");
                    noteBook3.setName(NoteBookSelectViewModel.this.getApplication().getString(C8207R.string.comment_root_folder));
                    noteBook3.setOpenedState(-1);
                    noteBook3.setShowIcon(false);
                    listM67231y.add(0, noteBook3);
                }
                if (NoteBookSelectViewModel.this.f67748a != null && !C26117w.m106852d(NoteBookSelectViewModel.this.f67748a.getCid(), NoteListViewModel.f67886y)) {
                    NoteBook noteBook4 = new NoteBook();
                    noteBook4.setCid(NoteBookSelectViewModel.this.f67748a.getCid());
                    noteBook4.setName(NoteBookSelectViewModel.this.f67748a.getName());
                    noteBook4.setShowIcon(false);
                    listM67231y.add(0, noteBook4);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67231y;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73533a = m73533a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73533a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$j */
    public class C18636j implements InterfaceC40499d<List<NoteBook>> {
        public C18636j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> bookList) {
            if (NoteBookSelectViewModel.this.f67751d != null) {
                NoteBookSelectViewModel.this.f67751d.postValue(NoteBookSelectViewModel.this.f67750c);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$k */
    public class C18637k implements InterfaceC40498c<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ List f67792a;

        public C18637k(final List val$list_notebook) {
            this.f67792a = val$list_notebook;
        }

        /* renamed from: a */
        public List<NoteBook> m73535a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f67792a;
            if (list != null && !list.isEmpty()) {
                for (NoteBook noteBook : this.f67792a) {
                    if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        int iM67227t = C17334f.m67173u(NoteBookSelectViewModel.this.getApplication()).m67227t(noteBook);
                        noteBook.setNumCount(iM67227t);
                        C17369k.m67541c().m67544d(noteBook.getCid(), iM67227t);
                    }
                }
            }
            List<NoteBook> list2 = this.f67792a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73535a = m73535a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73535a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookSelectViewModel$l */
    public class C18638l implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67794a;

        public C18638l(final MediatorLiveData val$liveData) {
            this.f67794a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67794a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public boolean m73469Z() {
        if (this.f67750c.isEmpty() || !this.f67759l.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: A */
    public boolean m73483A() {
        return this.f67757j;
    }

    /* renamed from: B */
    public boolean m73484B() {
        return this.f67765r;
    }

    /* renamed from: C */
    public boolean m73485C() {
        return this.f67750c.isEmpty();
    }

    /* renamed from: D */
    public boolean m73486D() {
        return this.f67760m;
    }

    /* renamed from: E */
    public boolean m73487E() {
        return this.f67766s;
    }

    /* renamed from: F */
    public boolean m73488F() {
        NoteBook noteBook = this.f67748a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f67748a.getCid());
    }

    /* renamed from: G */
    public boolean m73489G() {
        return this.f67758k;
    }

    /* renamed from: I */
    public LiveData<TListNewData<NoteBook>> m73491I() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67747u, this.f67763p, this.f67749b);
        mediatorLiveData.addSource(liveDataM133550j, new C18633g(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: J */
    public LiveData<List<NoteBook>> m73492J() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18635i()).mo31205b(new C18634h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: K */
    public LiveData<TListNewData<NoteBook>> m73493K() {
        LiveData<List<NoteBook>> liveDataM133555p = TextUtils.isEmpty(this.f67763p) ? C32823d.m133542k().m133555p(getApplication(), this.f67749b) : null;
        LiveData<C32518b<TListNewData<NoteBook>>> liveDataM133550j = C32823d.m133542k().m133550j(AccountManager.m97946E().m97969F().getPuid(), f67747u, this.f67763p, this.f67749b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (liveDataM133555p != null) {
            mediatorLiveData.addSource(liveDataM133555p, new C18630d(jCurrentTimeMillis, mediatorLiveData, liveDataM133555p));
        }
        mediatorLiveData.addSource(liveDataM133550j, new C18631e(mediatorLiveData, liveDataM133550j));
        return mediatorLiveData;
    }

    /* renamed from: N */
    public void m73496N(boolean batchEdit) {
        this.f67757j = batchEdit;
    }

    /* renamed from: O */
    public void m73497O(boolean canSelectHeji) {
        this.f67765r = canSelectHeji;
    }

    /* renamed from: P */
    public void m73498P(int from) {
        this.f67752e = from;
    }

    /* renamed from: Q */
    public void m73499Q(String kw2) {
        this.f67749b = kw2;
    }

    /* renamed from: R */
    public void m73500R(int lastPage) {
        this.f67764q = lastPage;
    }

    /* renamed from: S */
    public void m73501S(String lastValue) {
        this.f67763p = lastValue;
    }

    /* renamed from: T */
    public void m73502T(int mMaxW) {
        this.f67753f = mMaxW;
    }

    /* renamed from: U */
    public void m73503U(boolean my2) {
        this.f67766s = my2;
    }

    /* renamed from: V */
    public void m73504V(int noteBookType) {
        this.f67754g = noteBookType;
    }

    /* renamed from: W */
    public void m73505W(int openedState) {
        this.f67767t = openedState;
    }

    /* renamed from: X */
    public void m73506X(boolean searchModel) {
        this.f67758k = searchModel;
    }

    /* renamed from: Y */
    public void m73507Y(NoteBook pNoteBook) {
        this.f67748a = pNoteBook;
    }

    /* renamed from: c0 */
    public LiveData<Boolean> m73510c0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18627a(noteBook)).mo31205b(new C18638l(mediatorLiveData));
        return mediatorLiveData;
    }

    public void clear() {
        this.f67750c.clear();
    }

    /* renamed from: o */
    public int m73513o() {
        return this.f67752e;
    }

    /* renamed from: p */
    public String m73514p() {
        return this.f67749b;
    }

    /* renamed from: q */
    public int m73515q() {
        return this.f67764q;
    }

    /* renamed from: r */
    public String m73516r() {
        return this.f67763p;
    }

    /* renamed from: t */
    public int m73518t() {
        return this.f67753f;
    }

    /* renamed from: u */
    public MediatorLiveData<ArrayList<NoteBook>> m73519u() {
        return this.f67751d;
    }

    /* renamed from: v */
    public int m73520v() {
        return this.f67754g;
    }

    /* renamed from: w */
    public ArrayList<NoteBook> m73521w() {
        return this.f67750c;
    }

    /* renamed from: x */
    public LiveData<NoteBook> m73522x(String noteBookCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18629c(noteBookCid)).mo31205b(new C18628b(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: y */
    public int m73523y() {
        return this.f67767t;
    }

    public NoteBookSelectViewModel(@NonNull Application application) {
        super(application);
        this.f67750c = new ArrayList<>();
        this.f67751d = new MediatorLiveData<>();
        this.f67760m = false;
        this.f67761n = false;
        this.f67762o = false;
        this.f67763p = "";
        this.f67764q = 0;
        this.f67765r = true;
        this.f67766s = true;
        this.f67767t = -1;
        this.f67753f = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f67759l = new C17386t(getApplication(), this.f67750c);
    }

    /* renamed from: H */
    public boolean m73490H() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: L */
    public LiveData<List<NoteBook>> m73494L() {
        LiveData<List<NoteBook>> liveDataM133555p = C32823d.m133542k().m133555p(getApplication(), this.f67749b);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM133555p, new C18632f(System.currentTimeMillis(), mediatorLiveData, liveDataM133555p));
        return mediatorLiveData;
    }

    /* renamed from: M */
    public void m73495M(List<NoteBook> list_notebook) {
        C40496a.m164886b().mo31222a(new C18637k(list_notebook)).mo31205b(new C18636j());
    }

    /* renamed from: a0 */
    public void m73508a0() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: b0 */
    public void m73509b0() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: d0 */
    public LiveData<TData<String>> m73511d0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: n */
    public LiveData<C35109t<TData<String>>> m73512n(String puid) {
        return C32823d.m133542k().m133546f(puid);
    }

    /* renamed from: s */
    public LiveData<NoteBook> m73517s(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: z */
    public String m73524z() {
        if (m73488F()) {
            return "";
        }
        return this.f67748a.getCid();
    }
}
