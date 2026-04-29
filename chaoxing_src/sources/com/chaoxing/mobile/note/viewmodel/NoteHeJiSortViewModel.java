package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiSortViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f67843a;

    /* renamed from: b */
    public int f67844b;

    /* renamed from: c */
    public int f67845c;

    /* renamed from: d */
    public ArrayList<Parcelable> f67846d;

    /* renamed from: e */
    public MediatorLiveData<ArrayList<Parcelable>> f67847e;

    /* renamed from: f */
    public ArrayList<Note> f67848f;

    /* renamed from: g */
    public ArrayList<NoteBook> f67849g;

    /* renamed from: h */
    public int f67850h;

    /* renamed from: i */
    public boolean f67851i;

    /* renamed from: j */
    public String f67852j;

    /* renamed from: k */
    public boolean f67853k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiSortViewModel$a */
    public class C18649a implements InterfaceC40499d<List<Parcelable>> {
        public C18649a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) {
            NoteHeJiSortViewModel.this.f67846d.clear();
            NoteHeJiSortViewModel.this.f67846d.addAll(list);
            if (NoteHeJiSortViewModel.this.f67847e != null) {
                NoteHeJiSortViewModel.this.f67847e.postValue(NoteHeJiSortViewModel.this.f67846d);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiSortViewModel$b */
    public class C18650b implements InterfaceC40498c<List<Parcelable>> {
        public C18650b() {
        }

        /* renamed from: a */
        public List<Parcelable> m73655a() throws SQLiteException {
            List<NoteBook> listM67229w;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteHeJiSortViewModel.this.f67843a != null) {
                listM67229w = C17334f.m67173u(NoteHeJiSortViewModel.this.getApplication()).m67229w(NoteHeJiSortViewModel.this.f67843a.getCid(), NoteHeJiSortViewModel.this.f67852j);
                if (!NoteHeJiSortViewModel.this.m73644q()) {
                    C17337i.m67293t(NoteHeJiSortViewModel.this.getApplication()).m67336x(NoteHeJiSortViewModel.this.f67843a.getCid());
                } else {
                    C17373o c17373oM67576n = C17373o.m67576n(NoteHeJiSortViewModel.this.getApplication());
                    NoteHeJiSortViewModel noteHeJiSortViewModel = NoteHeJiSortViewModel.this;
                    List<Note> listM67587s = c17373oM67576n.m67587s(noteHeJiSortViewModel.f67852j, noteHeJiSortViewModel.f67843a);
                    if (listM67587s != null && !listM67587s.isEmpty()) {
                        new C17386t(NoteHeJiSortViewModel.this.getApplication(), listM67587s).m67726B();
                    }
                }
            } else {
                listM67229w = C17334f.m67173u(NoteHeJiSortViewModel.this.getApplication()).m67229w(null, NoteHeJiSortViewModel.this.f67852j);
                if (!NoteHeJiSortViewModel.this.m73644q()) {
                    C17337i.m67293t(NoteHeJiSortViewModel.this.getApplication()).m67332s();
                } else {
                    List<Note> listM67587s2 = C17373o.m67576n(NoteHeJiSortViewModel.this.getApplication()).m67587s(NoteHeJiSortViewModel.this.f67852j, null);
                    if (listM67587s2 != null && !listM67587s2.isEmpty()) {
                        new C17386t(NoteHeJiSortViewModel.this.getApplication(), listM67587s2).m67726B();
                    }
                }
            }
            if (NoteHeJiSortViewModel.this.f67844b != -1 && listM67229w != null) {
                for (int size = listM67229w.size() - 1; size >= 0; size--) {
                    int openedState = listM67229w.get(size).getOpenedState();
                    if (openedState > 0) {
                        openedState = 1;
                    }
                    if (openedState != NoteHeJiSortViewModel.this.f67844b) {
                        listM67229w.remove(size);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (listM67229w == null || listM67229w.isEmpty()) {
                NoteHeJiSortViewModel.this.f67845c = 0;
            } else {
                NoteHeJiSortViewModel.this.f67845c = listM67229w.size();
                arrayList.addAll(listM67229w);
            }
            if (!NoteHeJiSortViewModel.this.m73644q()) {
                new C17386t(NoteHeJiSortViewModel.this.getApplication(), arrayList).m67727C();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM73655a = m73655a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73655a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteHeJiSortViewModel$c */
    public class C18651c implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67856a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67857b;

        public C18651c(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67856a = val$mediatorLiveData;
            this.f67857b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            this.f67856a.removeSource(this.f67857b);
            C17373o.m67576n(NoteHeJiSortViewModel.this.getApplication()).m67592x();
            this.f67856a.postValue(data);
        }
    }

    /* renamed from: t */
    public void m73647t(int from, int to2) {
        this.f67851i = true;
        new C17386t(getApplication(), this.f67846d).m67735v(from, to2);
    }

    /* renamed from: A */
    public void m73628A(ArrayList<NoteBook> listSelectedNoteBook) {
        this.f67849g = listSelectedNoteBook;
    }

    /* renamed from: B */
    public void m73629B(NoteBook mNoteBook) {
        this.f67843a = mNoteBook;
    }

    /* renamed from: C */
    public void m73630C(ArrayList<Parcelable> mObjList) {
        this.f67846d = mObjList;
    }

    /* renamed from: D */
    public void m73631D(int openedState) {
        this.f67844b = openedState;
    }

    /* renamed from: E */
    public void m73632E(boolean searchModel) {
        this.f67853k = searchModel;
    }

    /* renamed from: f */
    public int m73633f() {
        return this.f67850h;
    }

    /* renamed from: g */
    public ArrayList<Note> m73634g() {
        return this.f67848f;
    }

    /* renamed from: h */
    public ArrayList<NoteBook> m73635h() {
        return this.f67849g;
    }

    /* renamed from: i */
    public NoteBook m73636i() {
        return this.f67843a;
    }

    /* renamed from: j */
    public int m73637j() {
        return this.f67845c;
    }

    /* renamed from: k */
    public MediatorLiveData<ArrayList<Parcelable>> m73638k() {
        return this.f67847e;
    }

    /* renamed from: l */
    public ArrayList<Parcelable> m73639l() {
        return this.f67846d;
    }

    /* renamed from: m */
    public int m73640m() {
        return this.f67844b;
    }

    /* renamed from: n */
    public String m73641n() {
        NoteBook noteBook = this.f67843a;
        return noteBook == null ? getApplication().getString(C8207R.string.common_batch_edit) : noteBook.getName();
    }

    /* renamed from: o */
    public boolean m73642o() {
        ArrayList<Parcelable> arrayList = this.f67846d;
        return arrayList == null || arrayList.isEmpty();
    }

    /* renamed from: p */
    public boolean m73643p() {
        return this.f67851i;
    }

    /* renamed from: q */
    public boolean m73644q() {
        return this.f67853k;
    }

    /* renamed from: r */
    public boolean m73645r() {
        return this.f67848f.size() + this.f67849g.size() >= this.f67846d.size();
    }

    /* renamed from: u */
    public void m73648u() {
        Iterator<Note> it = this.f67848f.iterator();
        while (it.hasNext()) {
            this.f67846d.remove(it.next());
        }
        Iterator<NoteBook> it2 = this.f67849g.iterator();
        while (it2.hasNext()) {
            this.f67846d.remove(it2.next());
        }
        this.f67851i = true;
        this.f67845c -= this.f67849g.size();
        this.f67848f.clear();
        this.f67849g.clear();
        this.f67847e.postValue(this.f67846d);
    }

    /* renamed from: v */
    public LiveData<TData<String>> m73649v() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<TData<String>> liveDataM67728D = new C17386t(getApplication(), this.f67846d).m67728D(this.f67846d);
        mediatorLiveData.addSource(liveDataM67728D, new C18651c(mediatorLiveData, liveDataM67728D));
        return mediatorLiveData;
    }

    /* renamed from: w */
    public void m73650w(int from) {
        this.f67850h = from;
    }

    /* renamed from: x */
    public void m73651x(boolean hasBatchEdit) {
        this.f67851i = hasBatchEdit;
    }

    /* renamed from: y */
    public void m73652y(String kw2) {
        this.f67852j = kw2;
        this.f67846d.clear();
    }

    /* renamed from: z */
    public void m73653z(ArrayList<Note> listSelectedNote) {
        this.f67848f = listSelectedNote;
    }

    public NoteHeJiSortViewModel(@NonNull Application application) {
        super(application);
        this.f67844b = -1;
        this.f67845c = 0;
        this.f67846d = new ArrayList<>();
        this.f67847e = new MediatorLiveData<>();
        this.f67848f = new ArrayList<>();
        this.f67849g = new ArrayList<>();
        this.f67851i = false;
    }

    /* renamed from: s */
    public void m73646s() {
        C40496a.m164886b().mo31222a(new C18650b()).mo31205b(new C18649a());
    }
}
