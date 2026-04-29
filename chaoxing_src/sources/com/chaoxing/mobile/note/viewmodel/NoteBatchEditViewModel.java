package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17369k;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32625w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p548ek.C32825f;
import p548ek.C32826g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBatchEditViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f67678a;

    /* renamed from: b */
    public int f67679b;

    /* renamed from: c */
    public int f67680c;

    /* renamed from: d */
    public ArrayList<Parcelable> f67681d;

    /* renamed from: e */
    public MediatorLiveData<ArrayList<Parcelable>> f67682e;

    /* renamed from: f */
    public ArrayList<Note> f67683f;

    /* renamed from: g */
    public ArrayList<NoteBook> f67684g;

    /* renamed from: h */
    public int f67685h;

    /* renamed from: i */
    public boolean f67686i;

    /* renamed from: j */
    public String f67687j;

    /* renamed from: k */
    public boolean f67688k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$a */
    public class C18610a implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f67689a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67690b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67691c;

        public C18610a(final ArrayList val$list, final MediatorLiveData val$delRubbishData, final LiveData val$liveData) {
            this.f67689a = val$list;
            this.f67690b = val$delRubbishData;
            this.f67691c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            NoteBatchEditViewModel.this.f67681d.clear();
            NoteBatchEditViewModel.this.f67681d.addAll(this.f67689a);
            this.f67690b.removeSource(this.f67691c);
            TData<String> tData = tDataApiResponse.f125855c;
            if (tData == null) {
                TData tData2 = new TData();
                tData2.setResult(0);
                tData2.setErrorMsg("删除失败");
            } else if (tData.getResult() == 1) {
                NoteBatchEditViewModel.this.f67686i = true;
                NoteBatchEditViewModel.this.f67683f.clear();
                NoteBatchEditViewModel.this.f67684g.clear();
            }
            this.f67690b.postValue(tDataApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$b */
    public class C18611b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f67693a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67694b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67695c;

        public C18611b(final ArrayList val$list, final MediatorLiveData val$recoverRubbishData, final LiveData val$liveData) {
            this.f67693a = val$list;
            this.f67694b = val$recoverRubbishData;
            this.f67695c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            NoteBatchEditViewModel.this.f67681d.clear();
            NoteBatchEditViewModel.this.f67681d.addAll(this.f67693a);
            this.f67694b.removeSource(this.f67695c);
            TData<String> tData = tDataApiResponse.f125855c;
            if (tData == null) {
                TData tData2 = new TData();
                tData2.setResult(0);
                tData2.setErrorMsg("还原失败");
            } else if (tData.getResult() == 1) {
                NoteBatchEditViewModel.this.f67686i = true;
                NoteBatchEditViewModel.this.f67683f.clear();
                NoteBatchEditViewModel.this.f67684g.clear();
            }
            this.f67694b.postValue(tDataApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$c */
    public class C18612c implements InterfaceC40499d<List<Parcelable>> {
        public C18612c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) {
            NoteBatchEditViewModel.this.f67681d.clear();
            NoteBatchEditViewModel.this.f67681d.addAll(list);
            if (NoteBatchEditViewModel.this.f67682e != null) {
                NoteBatchEditViewModel.this.f67682e.postValue(NoteBatchEditViewModel.this.f67681d);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$d */
    public class C18613d implements InterfaceC40498c<List<Parcelable>> {
        public C18613d() {
        }

        /* renamed from: a */
        public List<Parcelable> m73395a() throws SQLiteException {
            List<NoteBook> listM67229w;
            List<Note> listM67587s;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteBatchEditViewModel.this.f67678a != null) {
                listM67229w = C17334f.m67173u(NoteBatchEditViewModel.this.getApplication()).m67229w(NoteBatchEditViewModel.this.f67678a.getCid(), NoteBatchEditViewModel.this.f67687j);
                if (!NoteBatchEditViewModel.this.m73359H()) {
                    listM67587s = C17337i.m67293t(NoteBatchEditViewModel.this.getApplication()).m67336x(NoteBatchEditViewModel.this.f67678a.getCid());
                } else {
                    C17373o c17373oM67576n = C17373o.m67576n(NoteBatchEditViewModel.this.getApplication());
                    NoteBatchEditViewModel noteBatchEditViewModel = NoteBatchEditViewModel.this;
                    listM67587s = c17373oM67576n.m67587s(noteBatchEditViewModel.f67687j, noteBatchEditViewModel.f67678a);
                    if (listM67587s != null && !listM67587s.isEmpty()) {
                        new C17386t(NoteBatchEditViewModel.this.getApplication(), listM67587s).m67726B();
                    }
                }
            } else {
                listM67229w = C17334f.m67173u(NoteBatchEditViewModel.this.getApplication()).m67229w(null, NoteBatchEditViewModel.this.f67687j);
                if (!NoteBatchEditViewModel.this.m73359H()) {
                    listM67587s = C17337i.m67293t(NoteBatchEditViewModel.this.getApplication()).m67332s();
                } else {
                    listM67587s = C17373o.m67576n(NoteBatchEditViewModel.this.getApplication()).m67587s(NoteBatchEditViewModel.this.f67687j, null);
                    if (listM67587s != null && !listM67587s.isEmpty()) {
                        new C17386t(NoteBatchEditViewModel.this.getApplication(), listM67587s).m67726B();
                    }
                }
            }
            if (NoteBatchEditViewModel.this.f67679b != -1 && listM67229w != null) {
                for (int size = listM67229w.size() - 1; size >= 0; size--) {
                    int openedState = listM67229w.get(size).getOpenedState();
                    if (openedState > 0) {
                        openedState = 1;
                    }
                    if (openedState != NoteBatchEditViewModel.this.f67679b) {
                        listM67229w.remove(size);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (listM67229w == null || listM67229w.isEmpty()) {
                NoteBatchEditViewModel.this.f67680c = 0;
            } else {
                NoteBatchEditViewModel.this.f67680c = listM67229w.size();
                for (NoteBook noteBook : listM67229w) {
                    int iM67227t = C17334f.m67173u(NoteBatchEditViewModel.this.getApplication()).m67227t(noteBook);
                    noteBook.setNumCount(iM67227t);
                    C17369k.m67541c().m67544d(noteBook.getCid(), iM67227t);
                }
                arrayList.addAll(listM67229w);
            }
            if (listM67587s != null && !listM67587s.isEmpty()) {
                arrayList.addAll(NoteBatchEditViewModel.this.m73351p(listM67587s));
            }
            if (!NoteBatchEditViewModel.this.m73359H()) {
                new C17386t(NoteBatchEditViewModel.this.getApplication(), arrayList).m67727C();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM73395a = m73395a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73395a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$e */
    public class C18614e implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67699a;

        public C18614e(final MediatorLiveData val$liveData) {
            this.f67699a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            NoteBatchEditViewModel.this.f67686i = true;
            if (NoteBatchEditViewModel.this.f67683f != null && !NoteBatchEditViewModel.this.f67683f.isEmpty()) {
                C17373o.m67576n(NoteBatchEditViewModel.this.getApplication()).m67591w();
            }
            if (NoteBatchEditViewModel.this.f67684g != null && !NoteBatchEditViewModel.this.f67684g.isEmpty()) {
                C17373o.m67576n(NoteBatchEditViewModel.this.getApplication()).m67592x();
            }
            if (this.f67699a != null) {
                TData tData = new TData();
                tData.setResult(1);
                this.f67699a.postValue(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$f */
    public class C18615f implements InterfaceC40498c<Object> {
        public C18615f() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = NoteBatchEditViewModel.this.f67683f.iterator();
            while (it.hasNext()) {
                Note note = (Note) it.next();
                C17337i.m67293t(NoteBatchEditViewModel.this.getApplication()).m67305P(note);
                EventBus.getDefault().post(new C32625w(note));
            }
            Iterator it2 = NoteBatchEditViewModel.this.f67684g.iterator();
            while (it2.hasNext()) {
                C17334f.m67173u(NoteBatchEditViewModel.this.getApplication()).m67196Z((NoteBook) it2.next());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$g */
    public class C18616g implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67702a;

        public C18616g(final MediatorLiveData val$liveData) {
            this.f67702a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67702a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$h */
    public class C18617h implements InterfaceC40498c<Boolean> {
        public C18617h() {
        }

        /* renamed from: a */
        public Boolean m73397a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteBatchEditViewModel.this.f67684g != null && !NoteBatchEditViewModel.this.f67684g.isEmpty()) {
                Iterator it = NoteBatchEditViewModel.this.f67684g.iterator();
                while (it.hasNext()) {
                    NoteBook noteBook = (NoteBook) it.next();
                    z11 = false;
                    if (noteBook.getCategory() == 5 || C17334f.m67173u(NoteBatchEditViewModel.this.getApplication()).m67192U(noteBook.getCid())) {
                        break;
                    }
                }
                z11 = true;
            } else {
                z11 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73397a = m73397a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73397a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBatchEditViewModel$i */
    public class C18618i implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67705a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67706b;

        public C18618i(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67705a = val$mediatorLiveData;
            this.f67706b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            this.f67705a.removeSource(this.f67706b);
            C17373o.m67576n(NoteBatchEditViewModel.this.getApplication()).m67592x();
            this.f67705a.postValue(data);
        }
    }

    /* renamed from: L */
    public void m73363L(int from, int to2) {
        this.f67686i = true;
        new C17386t(getApplication(), this.f67681d).m67735v(from, to2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public List<NoteInfo> m73351p(List<Note> listNote) {
        if (listNote == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listNote.size(); i11++) {
            arrayList.add(m73350o(listNote.get(i11)));
        }
        return arrayList;
    }

    /* renamed from: A */
    public ArrayList<Parcelable> m73352A() {
        return this.f67681d;
    }

    /* renamed from: B */
    public int m73353B() {
        return this.f67679b;
    }

    /* renamed from: C */
    public SelectNoteData m73354C() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f67683f);
        selectNoteData.addAll(this.f67684g);
        return selectNoteData;
    }

    /* renamed from: D */
    public String m73355D() {
        NoteBook noteBook = this.f67678a;
        return noteBook == null ? getApplication().getString(C8207R.string.common_batch_edit) : noteBook.getName();
    }

    /* renamed from: E */
    public boolean m73356E() {
        Iterator<NoteBook> it = this.f67684g.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            if ((next instanceof NoteBook) && next.getCategory() == 5) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F */
    public boolean m73357F() {
        ArrayList<Parcelable> arrayList = this.f67681d;
        return arrayList == null || arrayList.isEmpty();
    }

    /* renamed from: G */
    public boolean m73358G() {
        return this.f67686i;
    }

    /* renamed from: H */
    public boolean m73359H() {
        return this.f67688k;
    }

    /* renamed from: I */
    public boolean m73360I() {
        return this.f67683f.size() + this.f67684g.size() >= this.f67681d.size();
    }

    /* renamed from: J */
    public boolean m73361J() {
        return this.f67684g.isEmpty() && this.f67683f.isEmpty();
    }

    /* renamed from: M */
    public LiveData m73364M() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList(this.f67681d);
        Iterator<Note> it = this.f67683f.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            Note next = it.next();
            strSubstring = strSubstring + next.getCid() + ",";
            arrayList.remove(next);
        }
        Iterator<NoteBook> it2 = this.f67684g.iterator();
        while (it2.hasNext()) {
            NoteBook next2 = it2.next();
            strSubstring = strSubstring + next2.getCid() + ",";
            arrayList.remove(next2);
        }
        if (!TextUtils.isEmpty(strSubstring)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        LiveData<C32518b<TData<String>>> liveDataM133637e = C32826g.m133633b().m133637e(strSubstring);
        mediatorLiveData.addSource(liveDataM133637e, new C18611b(arrayList, mediatorLiveData, liveDataM133637e));
        return mediatorLiveData;
    }

    /* renamed from: N */
    public void m73365N() {
        Iterator<Note> it = this.f67683f.iterator();
        while (it.hasNext()) {
            this.f67681d.remove(it.next());
        }
        Iterator<NoteBook> it2 = this.f67684g.iterator();
        while (it2.hasNext()) {
            this.f67681d.remove(it2.next());
        }
        this.f67686i = true;
        this.f67680c -= this.f67684g.size();
        this.f67683f.clear();
        this.f67684g.clear();
        this.f67682e.postValue(this.f67681d);
    }

    /* renamed from: O */
    public LiveData<TData<String>> m73366O() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<TData<String>> liveDataM67728D = new C17386t(getApplication(), this.f67681d).m67728D(this.f67681d);
        mediatorLiveData.addSource(liveDataM67728D, new C18618i(mediatorLiveData, liveDataM67728D));
        return mediatorLiveData;
    }

    /* renamed from: P */
    public void m73367P(boolean isAdd) {
        if (isAdd) {
            m73377j();
        } else {
            m73380m();
        }
    }

    /* renamed from: Q */
    public void m73368Q(int from) {
        this.f67685h = from;
    }

    /* renamed from: R */
    public void m73369R(boolean hasBatchEdit) {
        this.f67686i = hasBatchEdit;
    }

    /* renamed from: S */
    public void m73370S(String kw2) {
        this.f67687j = kw2;
        this.f67681d.clear();
    }

    /* renamed from: T */
    public void m73371T(ArrayList<Note> listSelectedNote) {
        this.f67683f = listSelectedNote;
    }

    /* renamed from: U */
    public void m73372U(ArrayList<NoteBook> listSelectedNoteBook) {
        this.f67684g = listSelectedNoteBook;
    }

    /* renamed from: V */
    public void m73373V(NoteBook mNoteBook) {
        this.f67678a = mNoteBook;
    }

    /* renamed from: W */
    public void m73374W(ArrayList<Parcelable> mObjList) {
        this.f67681d = mObjList;
    }

    /* renamed from: X */
    public void m73375X(int openedState) {
        this.f67679b = openedState;
    }

    /* renamed from: Y */
    public void m73376Y(boolean searchModel) {
        this.f67688k = searchModel;
    }

    /* renamed from: j */
    public void m73377j() {
        this.f67684g.clear();
        this.f67683f.clear();
        Iterator<Parcelable> it = this.f67681d.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof Note) {
                this.f67683f.add((Note) next);
            } else if (next instanceof NoteBook) {
                this.f67684g.add((NoteBook) next);
            }
        }
    }

    /* renamed from: k */
    public LiveData<Boolean> m73378k() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18617h()).mo31205b(new C18616g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: l */
    public void m73379l(Object obj) {
        if (obj instanceof NoteBook) {
            NoteBook noteBook = (NoteBook) obj;
            if (this.f67684g.contains(noteBook)) {
                this.f67684g.remove(noteBook);
                return;
            } else {
                this.f67684g.add(noteBook);
                return;
            }
        }
        if (obj instanceof Note) {
            Note note = (Note) obj;
            if (this.f67683f.contains(note)) {
                this.f67683f.remove(note);
            } else {
                this.f67683f.add(note);
            }
        }
    }

    /* renamed from: m */
    public void m73380m() {
        this.f67684g.clear();
        this.f67683f.clear();
    }

    /* renamed from: n */
    public ArrayList<Attachment> m73381n() {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        Iterator<Note> it = this.f67683f.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51837a = C13449m.m51837a(getApplication(), it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51837a != null) {
                arrayList.add(attachmentM51837a);
            }
        }
        Iterator<NoteBook> it2 = this.f67684g.iterator();
        while (it2.hasNext()) {
            Attachment attachmentM51855p = C13449m.m51855p(it2.next());
            if (attachmentM51855p != null) {
                arrayList.add(attachmentM51855p);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public ArrayList<Note> m73382q() {
        ArrayList<Note> arrayList = new ArrayList<>();
        ArrayList<Note> arrayList2 = this.f67683f;
        return (arrayList2 == null || arrayList2.isEmpty()) ? arrayList : C32825f.m133578j().m133585c(this.f67683f);
    }

    /* renamed from: r */
    public LiveData<TData<String>> m73383r() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18615f()).mo31205b(new C18614e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public LiveData<TData<String>> m73384s(boolean isClearData) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList(this.f67681d);
        if (isClearData) {
            arrayList.clear();
        } else {
            isClearData = false;
        }
        String strSubstring = "";
        if (!isClearData) {
            Iterator<Note> it = this.f67683f.iterator();
            while (it.hasNext()) {
                Note next = it.next();
                strSubstring = strSubstring + next.getCid() + ",";
                arrayList.remove(next);
            }
            Iterator<NoteBook> it2 = this.f67684g.iterator();
            while (it2.hasNext()) {
                NoteBook next2 = it2.next();
                strSubstring = strSubstring + next2.getCid() + ",";
                arrayList.remove(next2);
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        }
        LiveData<C32518b<TData<String>>> liveDataM133634a = C32826g.m133633b().m133634a(strSubstring, isClearData);
        mediatorLiveData.addSource(liveDataM133634a, new C18610a(arrayList, mediatorLiveData, liveDataM133634a));
        return mediatorLiveData;
    }

    /* renamed from: t */
    public LiveData<TData<String>> m73385t(boolean isClearData) {
        return this.f67685h != C10883e.f36858h0 ? m73383r() : m73384s(isClearData);
    }

    /* renamed from: u */
    public int m73386u() {
        return this.f67685h;
    }

    /* renamed from: v */
    public ArrayList<Note> m73387v() {
        return this.f67683f;
    }

    /* renamed from: w */
    public ArrayList<NoteBook> m73388w() {
        return this.f67684g;
    }

    /* renamed from: x */
    public NoteBook m73389x() {
        return this.f67678a;
    }

    /* renamed from: y */
    public int m73390y() {
        return this.f67680c;
    }

    /* renamed from: z */
    public MediatorLiveData<ArrayList<Parcelable>> m73391z() {
        return this.f67682e;
    }

    public NoteBatchEditViewModel(@NonNull Application application) {
        super(application);
        this.f67679b = -1;
        this.f67680c = 0;
        this.f67681d = new ArrayList<>();
        this.f67682e = new MediatorLiveData<>();
        this.f67683f = new ArrayList<>();
        this.f67684g = new ArrayList<>();
        this.f67686i = false;
    }

    /* renamed from: o */
    private NoteInfo m73350o(Note note) {
        NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote2(note);
        noteInfoConvertFromNote2.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote2.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote2.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        noteInfoConvertFromNote2.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        ContentItems contentItems = new ContentItems(getApplication());
        contentItems.setContentText2(note.getContent());
        String txtContentText = contentItems.getTxtContentText();
        ArrayList<NoteImage> allNoteImages = contentItems.getAllNoteImages();
        if (allNoteImages == null) {
            allNoteImages = new ArrayList<>();
        }
        noteInfoConvertFromNote2.setTextContent(txtContentText);
        noteInfoConvertFromNote2.setImgs(allNoteImages);
        return noteInfoConvertFromNote2;
    }

    /* renamed from: K */
    public void m73362K() {
        C40496a.m164886b().mo31222a(new C18613d()).mo31205b(new C18612c());
    }
}
