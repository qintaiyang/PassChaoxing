package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32625w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveHeJiToNoteListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f64078a;

    /* renamed from: b */
    public String f64079b;

    /* renamed from: c */
    public boolean f64080c;

    /* renamed from: d */
    public ArrayList<NoteInfo> f64081d;

    /* renamed from: e */
    public ArrayList<Parcelable> f64082e;

    /* renamed from: f */
    public ArrayList<Parcelable> f64083f;

    /* renamed from: g */
    public MediatorLiveData<ArrayList<Parcelable>> f64084g;

    /* renamed from: h */
    public int f64085h;

    /* renamed from: i */
    public int f64086i;

    /* renamed from: j */
    public int f64087j;

    /* renamed from: k */
    public int f64088k;

    /* renamed from: l */
    public String f64089l;

    /* renamed from: m */
    public String f64090m;

    /* renamed from: n */
    public boolean f64091n;

    /* renamed from: o */
    public boolean f64092o;

    /* renamed from: p */
    public C17386t f64093p;

    /* renamed from: q */
    public boolean f64094q;

    /* renamed from: r */
    public boolean f64095r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListViewModel$a */
    public class C17838a implements InterfaceC40499d<NoteBook> {
        public C17838a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (noteBook == null || noteBook.getEditStatus() == 2) {
                return;
            }
            MoveHeJiToNoteListViewModel.this.f64078a = noteBook;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListViewModel$b */
    public class C17839b implements InterfaceC40498c<NoteBook> {
        public C17839b() {
        }

        /* renamed from: a */
        public NoteBook m69745a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67176C = C17334f.m67173u(MoveHeJiToNoteListViewModel.this.getApplication()).m67176C(MoveHeJiToNoteListViewModel.this.f64078a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM69745a = m69745a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM69745a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListViewModel$c */
    public class C17840c implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64098a;

        public C17840c(final MediatorLiveData val$liveData) {
            this.f64098a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f64098a;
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
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListViewModel$d */
    public class C17841d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64100a;

        public C17841d(final NoteBook val$noteBook) {
            this.f64100a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m69747a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f64100a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(MoveHeJiToNoteListViewModel.this.f64093p.m67729E(this.f64100a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69747a = m69747a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69747a;
        }
    }

    /* renamed from: d0 */
    private boolean m69686d0() {
        if (this.f64082e.isEmpty() || !this.f64093p.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: A */
    public boolean m69687A() {
        return this.f64091n;
    }

    /* renamed from: B */
    public boolean m69688B() {
        ArrayList<NoteInfo> arrayList;
        return (!this.f64080c || (arrayList = this.f64081d) == null || arrayList.isEmpty()) ? false : true;
    }

    /* renamed from: C */
    public boolean m69689C() {
        return this.f64080c;
    }

    /* renamed from: D */
    public boolean m69690D() {
        return this.f64082e.isEmpty();
    }

    /* renamed from: E */
    public boolean m69691E() {
        return this.f64094q;
    }

    /* renamed from: F */
    public boolean m69692F() {
        return this.f64095r;
    }

    /* renamed from: G */
    public boolean m69693G() {
        NoteBook noteBook = this.f64078a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f64078a.getCid());
    }

    /* renamed from: H */
    public boolean m69694H() {
        return this.f64092o;
    }

    /* renamed from: I */
    public boolean m69695I() {
        return this.f64081d.isEmpty();
    }

    /* renamed from: K */
    public LiveData<List<Parcelable>> m69697K() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (this.f64092o) {
            this.f64082e.clear();
            ArrayList<Parcelable> arrayList = this.f64083f;
            if (arrayList != null && !arrayList.isEmpty() && !TextUtils.isEmpty(this.f64079b)) {
                Iterator<Parcelable> it = this.f64083f.iterator();
                while (it.hasNext()) {
                    Parcelable next = it.next();
                    if (next instanceof NoteInfo) {
                        NoteInfo noteInfo = (NoteInfo) next;
                        if (noteInfo.getTitle() != null && noteInfo.getTitle().contains(this.f64079b)) {
                            Parcelable parcelableM69736s = m69736s(noteInfo);
                            if (parcelableM69736s != null && !this.f64082e.contains(parcelableM69736s)) {
                                this.f64082e.add(parcelableM69736s);
                            }
                            this.f64082e.add(next);
                        } else if (noteInfo.getContent() != null && noteInfo.getContent().contains(this.f64079b)) {
                            Parcelable parcelableM69736s2 = m69736s(noteInfo);
                            if (parcelableM69736s2 != null && !this.f64082e.contains(parcelableM69736s2)) {
                                this.f64082e.add(parcelableM69736s2);
                            }
                            this.f64082e.add(next);
                        }
                    }
                }
            }
        } else {
            this.f64082e.clear();
            this.f64082e.addAll(this.f64083f);
        }
        MediatorLiveData<ArrayList<Parcelable>> mediatorLiveData = this.f64084g;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f64082e);
        }
        mutableLiveData.postValue(this.f64082e);
        return mutableLiveData;
    }

    /* renamed from: M */
    public void m69699M() {
        ArrayList<NoteInfo> arrayList = this.f64081d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<NoteInfo> it = this.f64081d.iterator();
            while (it.hasNext()) {
                m69718f(it.next());
            }
        }
        this.f64081d.clear();
        this.f64084g.postValue(this.f64082e);
    }

    /* renamed from: N */
    public MediatorLiveData<TData<String>> m69700N(NoteInfo selNote) {
        int size;
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        TData<String> tData = new TData<>();
        int i11 = 0;
        while (true) {
            if (i11 < this.f64081d.size()) {
                NoteInfo noteInfo = this.f64081d.get(i11);
                if ((noteInfo instanceof NoteInfo) && noteInfo.getCid().equals(selNote.getCid())) {
                    this.f64081d.remove(i11);
                    break;
                }
                i11++;
            } else {
                if (this.f64087j > 0) {
                    if (this.f64085h != C10883e.f36826J) {
                        size = this.f64081d.size();
                    } else {
                        ArrayList<NoteInfo> arrayList = this.f64081d;
                        if (arrayList == null || arrayList.isEmpty()) {
                            size = 0;
                        } else {
                            Iterator<NoteInfo> it = this.f64081d.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                NoteInfo next = it.next();
                                if ((next instanceof Note) || (next instanceof NoteInfo)) {
                                    i12++;
                                }
                            }
                            size = i12;
                        }
                    }
                    if (size >= this.f64087j) {
                        tData.setResult(0);
                        tData.setErrorMsg("最多只能加" + this.f64087j + "个，不能再加了哦！");
                        mediatorLiveData.postValue(tData);
                        return mediatorLiveData;
                    }
                }
                if (this.f64095r) {
                    this.f64081d.clear();
                }
                this.f64081d.add(selNote);
            }
        }
        tData.setResult(1);
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: O */
    public void m69701O(boolean batchEdit) {
        this.f64091n = batchEdit;
    }

    /* renamed from: P */
    public void m69702P(boolean choiceModel) {
        this.f64080c = choiceModel;
    }

    /* renamed from: Q */
    public void m69703Q(String classId) {
        this.f64089l = classId;
    }

    /* renamed from: R */
    public void m69704R(String courseId) {
        this.f64090m = courseId;
    }

    /* renamed from: S */
    public void m69705S(String dataHolderId) {
        SelectNoteData selectNoteData;
        DataHolder dataHolderM31229e = DataHolder.m31229e(dataHolderId, SelectNoteData.class);
        if (dataHolderM31229e == null || (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) == null) {
            return;
        }
        this.f64083f.addAll(selectNoteData);
    }

    /* renamed from: T */
    public void m69706T(int from) {
        this.f64085h = from;
    }

    /* renamed from: V */
    public void m69708V(String kw2) {
        this.f64079b = kw2;
    }

    /* renamed from: W */
    public void m69709W(int limitCount) {
        this.f64087j = limitCount;
    }

    /* renamed from: X */
    public void m69710X(ArrayList<NoteInfo> listSelected) {
        this.f64081d = listSelected;
    }

    /* renamed from: Y */
    public void m69711Y(int mMaxW) {
        this.f64086i = mMaxW;
    }

    /* renamed from: Z */
    public void m69712Z(NoteBook mNoteBook) {
        this.f64078a = mNoteBook;
        if (mNoteBook != null) {
            m69725i0();
        }
    }

    /* renamed from: a0 */
    public void m69713a0(int noteBookType) {
        this.f64088k = noteBookType;
    }

    /* renamed from: b0 */
    public void m69714b0(boolean onlyCanSelectOne) {
        this.f64095r = onlyCanSelectOne;
    }

    /* renamed from: c0 */
    public void m69715c0(boolean searchModel) {
        this.f64092o = searchModel;
    }

    public void clear() {
        this.f64082e.clear();
    }

    /* renamed from: d */
    public void m69716d() {
        this.f64081d.clear();
    }

    /* renamed from: e */
    public ArrayList<Note> m69717e(List<NoteInfo> noteList) {
        return (noteList == null || noteList.isEmpty()) ? new ArrayList<>() : C32825f.m133578j().m133586d(noteList);
    }

    /* renamed from: f */
    public final void m69718f(Note note) {
        if (note != null) {
            ArrayList<Parcelable> arrayList = this.f64082e;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<Parcelable> it = this.f64082e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Parcelable next = it.next();
                    if ((next instanceof Note) && TextUtils.equals(((Note) next).getCid(), note.getCid())) {
                        this.f64082e.remove(next);
                        break;
                    }
                }
            }
            ArrayList<Parcelable> arrayList2 = this.f64083f;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            Iterator<Parcelable> it2 = this.f64083f.iterator();
            while (it2.hasNext()) {
                Parcelable next2 = it2.next();
                if ((next2 instanceof Note) && TextUtils.equals(((Note) next2).getCid(), note.getCid())) {
                    this.f64083f.remove(next2);
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    public void m69720g() {
        ArrayList<NoteInfo> arrayList = this.f64081d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<NoteInfo> it = this.f64081d.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                EventBus.getDefault().post(new C32625w(next));
                m69698L(next);
                m69718f(next);
            }
        }
        this.f64081d.clear();
        this.f64084g.postValue(this.f64082e);
        m69721g0();
    }

    /* renamed from: h */
    public String m69722h() {
        return this.f64089l;
    }

    /* renamed from: h0 */
    public LiveData<Boolean> m69723h0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17841d(noteBook)).mo31205b(new C17840c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: i */
    public String m69724i() {
        return this.f64090m;
    }

    /* renamed from: j */
    public int m69726j() {
        return this.f64085h;
    }

    /* renamed from: k */
    public String m69728k() {
        return this.f64079b;
    }

    /* renamed from: l */
    public int m69729l() {
        return this.f64087j;
    }

    /* renamed from: m */
    public ArrayList<NoteInfo> m69730m() {
        return this.f64081d;
    }

    /* renamed from: n */
    public int m69731n() {
        return this.f64086i;
    }

    /* renamed from: o */
    public NoteBook m69732o() {
        return this.f64078a;
    }

    /* renamed from: p */
    public MediatorLiveData<ArrayList<Parcelable>> m69733p() {
        return this.f64084g;
    }

    /* renamed from: q */
    public int m69734q() {
        return this.f64088k;
    }

    /* renamed from: r */
    public ArrayList<Parcelable> m69735r() {
        return this.f64082e;
    }

    /* renamed from: s */
    public final Parcelable m69736s(NoteInfo noteInfo) {
        ArrayList<Parcelable> arrayList = this.f64083f;
        if (arrayList == null || !arrayList.isEmpty() || TextUtils.isEmpty(this.f64079b)) {
            return null;
        }
        Iterator<Parcelable> it = this.f64083f.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) next;
                if (noteInfo != null && TextUtils.equals(noteInfo.getNotebookCid(), noteBook.getCid())) {
                    return next;
                }
            }
        }
        return null;
    }

    /* renamed from: t */
    public NoteBook m69737t(NoteBook noteBook) {
        NoteBook noteBook2;
        ArrayList<Parcelable> arrayList = this.f64082e;
        if (arrayList == null || arrayList.isEmpty()) {
            return this.f64078a;
        }
        Iterator<Parcelable> it = this.f64082e.iterator();
        while (true) {
            if (!it.hasNext()) {
                noteBook2 = null;
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                noteBook2 = (NoteBook) next;
                if (TextUtils.equals(noteBook.getPcid(), noteBook2.getCid())) {
                    break;
                }
            }
        }
        return noteBook2 == null ? this.f64078a : noteBook2;
    }

    /* renamed from: u */
    public ArrayList<Attachment> m69738u() {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        ArrayList<NoteInfo> arrayList2 = this.f64081d;
        if (arrayList2 != null) {
            Iterator<NoteInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                Attachment attachmentM51837a = C13449m.m51837a(getApplication(), it.next(), AccountManager.m97946E().m97969F());
                if (attachmentM51837a != null) {
                    arrayList.add(attachmentM51837a);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public int m69739v() {
        if (this.f64080c || this.f64092o) {
            return this.f64081d.size();
        }
        return -1;
    }

    /* renamed from: w */
    public SelectNoteData m69740w() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f64081d);
        return selectNoteData;
    }

    /* renamed from: x */
    public int m69741x() {
        ArrayList<NoteInfo> arrayList = this.f64081d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: y */
    public ArrayList<Parcelable> m69742y() {
        return this.f64083f;
    }

    /* renamed from: z */
    public boolean m69743z() {
        ArrayList<NoteInfo> arrayList = this.f64081d;
        if (arrayList == null) {
            return false;
        }
        Iterator<NoteInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            if (!TextUtils.equals(it.next().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                return true;
            }
        }
        return false;
    }

    public MoveHeJiToNoteListViewModel(@NonNull Application application) {
        super(application);
        this.f64081d = new ArrayList<>();
        this.f64082e = new ArrayList<>();
        this.f64083f = new ArrayList<>();
        this.f64084g = new MediatorLiveData<>();
        this.f64094q = false;
        this.f64086i = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f64093p = new C17386t(getApplication(), this.f64082e);
    }

    /* renamed from: J */
    public boolean m69696J() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: L */
    public MediatorLiveData<Object> m69698L(Note note) {
        return C32825f.m133578j().m133603v(note, getApplication());
    }

    /* renamed from: U */
    public void m69707U(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof Note) {
                    this.f64081d.add((NoteInfo) next);
                }
            }
        }
    }

    /* renamed from: f0 */
    public void m69719f0() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: g0 */
    public void m69721g0() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: i0 */
    public void m69725i0() {
        C40496a.m164886b().mo31222a(new C17839b()).mo31205b(new C17838a());
    }

    /* renamed from: j0 */
    public LiveData<TData<String>> m69727j0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }
}
