package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.HeJiData;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.manager.C17373o;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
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
public class NoteHeJiSortViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f64818a;

    /* renamed from: b */
    public String f64819b;

    /* renamed from: c */
    public boolean f64820c;

    /* renamed from: d */
    public ArrayList<NoteBook> f64821d;

    /* renamed from: e */
    public ArrayList<Parcelable> f64822e;

    /* renamed from: f */
    public int f64823f;

    /* renamed from: g */
    public int f64824g;

    /* renamed from: h */
    public int f64825h;

    /* renamed from: i */
    public int f64826i;

    /* renamed from: j */
    public String f64827j;

    /* renamed from: k */
    public String f64828k;

    /* renamed from: l */
    public boolean f64829l;

    /* renamed from: m */
    public boolean f64830m;

    /* renamed from: n */
    public C17386t f64831n;

    /* renamed from: o */
    public boolean f64832o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortViewModel$a */
    public class C18005a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64833a;

        public C18005a(final MediatorLiveData val$liveData) {
            this.f64833a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f64833a;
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
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiSortViewModel$b */
    public class C18006b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64835a;

        public C18006b(final NoteBook val$noteBook) {
            this.f64835a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m70625a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f64835a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(NoteHeJiSortViewModel.this.f64831n.m67729E(this.f64835a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM70625a = m70625a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM70625a;
        }
    }

    /* renamed from: A */
    public LiveData<ArrayList<Parcelable>> m70581A() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.postValue(this.f64822e);
        return mediatorLiveData;
    }

    /* renamed from: B */
    public void m70582B(boolean batchEdit) {
        this.f64829l = batchEdit;
    }

    /* renamed from: C */
    public void m70583C(boolean choiceModel) {
        this.f64820c = choiceModel;
    }

    /* renamed from: D */
    public void m70584D(String classId) {
        this.f64827j = classId;
    }

    /* renamed from: E */
    public void m70585E(String courseId) {
        this.f64828k = courseId;
    }

    /* renamed from: F */
    public void m70586F(String dataHolderId) {
        SelectNoteData selectNoteData;
        DataHolder dataHolderM31229e = DataHolder.m31229e(dataHolderId, SelectNoteData.class);
        if (dataHolderM31229e == null || (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) == null) {
            return;
        }
        this.f64822e.addAll(selectNoteData);
    }

    /* renamed from: G */
    public void m70587G(int from) {
        this.f64823f = from;
    }

    /* renamed from: H */
    public void m70588H(String kw2) {
        this.f64819b = kw2;
    }

    /* renamed from: I */
    public void m70589I(int limitCount) {
        this.f64825h = limitCount;
    }

    /* renamed from: J */
    public void m70590J(ArrayList<NoteBook> listSelected) {
        this.f64821d = listSelected;
    }

    /* renamed from: K */
    public void m70591K(int mMaxW) {
        this.f64824g = mMaxW;
    }

    /* renamed from: L */
    public void m70592L(NoteBook mNoteBook) {
        this.f64818a = mNoteBook;
    }

    /* renamed from: M */
    public void m70593M(int noteBookType) {
        this.f64826i = noteBookType;
    }

    /* renamed from: N */
    public void m70594N(boolean searchModel) {
        this.f64830m = searchModel;
    }

    /* renamed from: P */
    public LiveData<Boolean> m70596P(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18006b(noteBook)).mo31205b(new C18005a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public void m70599b() {
        this.f64821d.clear();
    }

    /* renamed from: c */
    public ArrayList<Parcelable> m70600c(List<HeJiData> list, int level) {
        ArrayList<Parcelable> arrayListM70600c;
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        for (HeJiData heJiData : list) {
            if (heJiData.getType() == 1 && heJiData.getNotebook() != null) {
                heJiData.getNotebook().setHejiLevel(level);
                arrayList.add(heJiData.getNotebook());
                ArrayList<HeJiData> childList = heJiData.getNotebook().getChildList();
                if (childList != null && !childList.isEmpty() && (arrayListM70600c = m70600c(childList, level + 1)) != null && !arrayListM70600c.isEmpty()) {
                    arrayList.addAll(arrayListM70600c);
                }
            } else if (heJiData.getType() == 2 && heJiData.getNote() != null) {
                if (!TextUtils.isEmpty(heJiData.getNote().getContent())) {
                    ContentItems contentItems = new ContentItems(getApplication());
                    contentItems.setContentText2(heJiData.getNote().getContent());
                    heJiData.getNote().setTextContent(contentItems.createTitle());
                }
                heJiData.getNote().setHejiLevel(level);
                arrayList.add(heJiData.getNote());
            }
        }
        return arrayList;
    }

    public void clear() {
        this.f64822e.clear();
    }

    /* renamed from: d */
    public String m70601d() {
        return this.f64827j;
    }

    /* renamed from: e */
    public String m70602e() {
        return this.f64828k;
    }

    /* renamed from: f */
    public int m70603f() {
        return this.f64823f;
    }

    /* renamed from: g */
    public String m70604g() {
        return this.f64819b;
    }

    /* renamed from: h */
    public int m70605h() {
        return this.f64825h;
    }

    /* renamed from: i */
    public ArrayList<NoteBook> m70606i() {
        return this.f64821d;
    }

    /* renamed from: l */
    public int m70609l() {
        return this.f64824g;
    }

    /* renamed from: m */
    public NoteBook m70610m() {
        return this.f64818a;
    }

    /* renamed from: o */
    public int m70612o() {
        return this.f64826i;
    }

    /* renamed from: p */
    public ArrayList<Parcelable> m70613p() {
        return this.f64822e;
    }

    /* renamed from: q */
    public ArrayList<Parcelable> m70614q() {
        return this.f64822e;
    }

    /* renamed from: r */
    public int m70615r() {
        if (this.f64820c || this.f64830m) {
            return this.f64821d.size();
        }
        return -1;
    }

    /* renamed from: s */
    public SelectNoteData m70616s() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f64821d);
        return selectNoteData;
    }

    /* renamed from: t */
    public ArrayList<NoteBook> m70617t() {
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        Iterator<NoteBook> it = this.f64821d.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    public boolean m70618u() {
        return this.f64829l;
    }

    /* renamed from: v */
    public boolean m70619v() {
        return this.f64820c;
    }

    /* renamed from: w */
    public boolean m70620w() {
        return this.f64832o;
    }

    /* renamed from: x */
    public boolean m70621x() {
        NoteBook noteBook = this.f64818a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f64818a.getCid());
    }

    /* renamed from: y */
    public boolean m70622y() {
        return this.f64830m;
    }

    public NoteHeJiSortViewModel(@NonNull Application application) {
        super(application);
        this.f64821d = new ArrayList<>();
        this.f64822e = new ArrayList<>();
        this.f64832o = false;
        this.f64824g = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f64831n = new C17386t(getApplication(), this.f64822e);
    }

    /* renamed from: O */
    public void m70595O() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: Q */
    public LiveData<C35109t<TData<String>>> m70597Q(String puid, String cidStr, String notebookCid) {
        return C32823d.m133542k().m133561v(puid, cidStr, notebookCid);
    }

    /* renamed from: R */
    public LiveData<TData<String>> m70598R(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: j */
    public LiveData<NoteBook> m70607j(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: k */
    public LiveData<Double> m70608k(String cid) {
        return C32825f.m133578j().m133592k(getApplication(), cid);
    }

    /* renamed from: n */
    public LiveData<NoteBook> m70611n(String cid) {
        return C32825f.m133578j().m133594m(getApplication(), cid);
    }

    /* renamed from: z */
    public boolean m70623z() {
        return C17373o.m67576n(getApplication()).m67584p();
    }
}
