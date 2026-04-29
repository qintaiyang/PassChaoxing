package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.HeJiData;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteHeJiPraiseItem;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteReplyOrder;
import com.chaoxing.mobile.note.bean.AddNoteHeJi;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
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
public class HeJiInfoListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f63909a;

    /* renamed from: b */
    public String f63910b;

    /* renamed from: c */
    public boolean f63911c;

    /* renamed from: d */
    public ArrayList<NoteBook> f63912d;

    /* renamed from: e */
    public ArrayList<Parcelable> f63913e;

    /* renamed from: f */
    public MediatorLiveData<ArrayList<Parcelable>> f63914f;

    /* renamed from: g */
    public int f63915g;

    /* renamed from: h */
    public int f63916h;

    /* renamed from: i */
    public int f63917i;

    /* renamed from: j */
    public int f63918j;

    /* renamed from: k */
    public String f63919k;

    /* renamed from: l */
    public String f63920l;

    /* renamed from: m */
    public boolean f63921m;

    /* renamed from: n */
    public boolean f63922n;

    /* renamed from: o */
    public C17386t f63923o;

    /* renamed from: p */
    public boolean f63924p;

    /* renamed from: q */
    public AddNoteHeJi f63925q;

    /* renamed from: r */
    public NoteHeJiPraiseItem f63926r;

    /* renamed from: s */
    public List<PraiseUser> f63927s;

    /* renamed from: t */
    public NoteReplyOrder f63928t;

    /* renamed from: u */
    public boolean f63929u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$a */
    public class C17787a implements InterfaceC40498c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63930a;

        public C17787a(final NoteBook val$noteBook) {
            this.f63930a = val$noteBook;
        }

        /* renamed from: a */
        public Integer m69517a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67179F(this.f63930a.getPcid()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM69517a = m69517a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM69517a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$b */
    public class C17788b implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63932a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f63933b;

        /* renamed from: c */
        public final /* synthetic */ NoteBook f63934c;

        public C17788b(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final NoteBook val$noteBook) {
            this.f63932a = val$mediatorLiveData;
            this.f63933b = val$liveData;
            this.f63934c = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            this.f63932a.removeSource(this.f63933b);
            int i11 = 0;
            while (i11 < HeJiInfoListViewModel.this.f63913e.size()) {
                Parcelable parcelable = (Parcelable) HeJiInfoListViewModel.this.f63913e.get(i11);
                if (parcelable instanceof Note) {
                    if (TextUtils.equals(this.f63934c.getCid(), ((Note) parcelable).getNotebookCid())) {
                        HeJiInfoListViewModel.this.f63913e.remove(parcelable);
                        i11--;
                    }
                } else if ((parcelable instanceof NoteBook) && TextUtils.equals(this.f63934c.getCid(), ((NoteBook) parcelable).getCid())) {
                    HeJiInfoListViewModel.this.f63913e.remove(parcelable);
                    i11--;
                }
                i11++;
            }
            this.f63932a.postValue(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$c */
    public class C17789c implements Observer<ArrayList<HeJiData>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63936a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f63937b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63938c;

        public C17789c(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final boolean val$isOnlyRefreshNote) {
            this.f63936a = val$mediatorLiveData;
            this.f63937b = val$liveData;
            this.f63938c = val$isOnlyRefreshNote;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<HeJiData> parcelables) {
            this.f63936a.removeSource(this.f63937b);
            HeJiInfoListViewModel.this.f63924p = false;
            if (parcelables == null) {
                parcelables = new ArrayList<>();
            }
            if (this.f63938c) {
                int i11 = 0;
                while (i11 < HeJiInfoListViewModel.this.f63913e.size()) {
                    Parcelable parcelable = (Parcelable) HeJiInfoListViewModel.this.f63913e.get(i11);
                    if ((parcelable instanceof NoteBook) || (parcelable instanceof Note) || (parcelable instanceof AddNoteHeJi) || (parcelable instanceof NoteHeJiPraiseItem)) {
                        HeJiInfoListViewModel.this.f63913e.remove(i11);
                        i11--;
                    }
                    i11++;
                }
            } else {
                HeJiInfoListViewModel.this.f63913e.clear();
            }
            ArrayList<Parcelable> arrayListM69497q = HeJiInfoListViewModel.this.m69497q(parcelables, 1);
            if (arrayListM69497q == null) {
                arrayListM69497q = new ArrayList<>();
            }
            arrayListM69497q.add(HeJiInfoListViewModel.this.f63925q);
            HeJiInfoListViewModel.this.f63913e.addAll(0, arrayListM69497q);
            if (HeJiInfoListViewModel.this.f63914f != null) {
                HeJiInfoListViewModel.this.f63914f.postValue(HeJiInfoListViewModel.this.f63913e);
            }
            TData tData = new TData();
            tData.setResult(1);
            MediatorLiveData mediatorLiveData = this.f63936a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(tData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$d */
    public class C17790d implements Observer<C32518b<TData<HeJiResult>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63940a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f63941b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63942c;

        public C17790d(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final boolean val$isOnlyRefreshNote) {
            this.f63940a = val$mediatorLiveData;
            this.f63941b = val$liveData;
            this.f63942c = val$isOnlyRefreshNote;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<HeJiResult>> tDataApiResponse) {
            boolean z11;
            if (!tDataApiResponse.m132375f()) {
                HeJiInfoListViewModel.this.f63924p = false;
                this.f63940a.removeSource(this.f63941b);
                TData<HeJiResult> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    if (this.f63942c) {
                        int i11 = 0;
                        while (i11 < HeJiInfoListViewModel.this.f63913e.size()) {
                            Parcelable parcelable = (Parcelable) HeJiInfoListViewModel.this.f63913e.get(i11);
                            if ((parcelable instanceof NoteBook) || (parcelable instanceof Note) || (parcelable instanceof AddNoteHeJi) || (parcelable instanceof NoteHeJiPraiseItem)) {
                                HeJiInfoListViewModel.this.f63913e.remove(i11);
                                i11--;
                            }
                            i11++;
                        }
                    } else {
                        HeJiInfoListViewModel.this.f63913e.clear();
                    }
                    HeJiResult data = tData.getData();
                    if (data != null) {
                        NoteBook noteBook = data.getNoteBook();
                        if (noteBook != null) {
                            HeJiInfoListViewModel.this.f63909a = noteBook;
                            HeJiInfoListViewModel heJiInfoListViewModel = HeJiInfoListViewModel.this;
                            if (heJiInfoListViewModel.f63909a.getIsCooperate() == 1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            heJiInfoListViewModel.f63929u = z11;
                        }
                        ArrayList<HeJiData> list = data.getList();
                        ArrayList arrayList = new ArrayList();
                        if (list != null && !list.isEmpty()) {
                            ArrayList<Parcelable> arrayListM69497q = HeJiInfoListViewModel.this.m69497q(list, 1);
                            if (arrayListM69497q != null) {
                                arrayList.addAll(arrayListM69497q);
                            }
                            if (HeJiInfoListViewModel.this.m69484g0() || HeJiInfoListViewModel.this.m69480b0()) {
                                if (HeJiInfoListViewModel.this.m69484g0()) {
                                    HeJiInfoListViewModel.this.m69469S0(new ArrayList(arrayList), noteBook);
                                }
                                arrayList.add(HeJiInfoListViewModel.this.f63925q);
                            }
                            HeJiInfoListViewModel.this.f63926r.setNumber(1);
                            HeJiInfoListViewModel.this.f63926r.setPraiseUsers(data.getPraiseUsers());
                            HeJiInfoListViewModel.this.f63927s = data.getPraiseUsers();
                            HeJiInfoListViewModel.this.f63926r.setNotebook(HeJiInfoListViewModel.this.f63909a);
                            if (HeJiInfoListViewModel.this.f63913e.contains(HeJiInfoListViewModel.this.f63926r)) {
                                HeJiInfoListViewModel.this.f63913e.remove(HeJiInfoListViewModel.this.f63926r);
                            }
                            if (data.getPraiseUsers() != null && !data.getPraiseUsers().isEmpty()) {
                                if (HeJiInfoListViewModel.this.f63909a.getPraiseCount() == 0) {
                                    HeJiInfoListViewModel.this.f63909a.setPraiseCount(HeJiInfoListViewModel.this.f63927s.size());
                                }
                                arrayList.add(HeJiInfoListViewModel.this.f63926r);
                            }
                            HeJiInfoListViewModel.this.f63913e.addAll(0, arrayList);
                        } else {
                            if (HeJiInfoListViewModel.this.m69484g0() || HeJiInfoListViewModel.this.m69480b0()) {
                                arrayList.add(HeJiInfoListViewModel.this.f63925q);
                            }
                            HeJiInfoListViewModel.this.f63913e.addAll(0, arrayList);
                        }
                    }
                }
                if (HeJiInfoListViewModel.this.f63914f != null) {
                    HeJiInfoListViewModel.this.f63914f.postValue(HeJiInfoListViewModel.this.f63913e);
                }
                MediatorLiveData mediatorLiveData = this.f63940a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(tData);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$e */
    public class C17791e implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63944a;

        /* renamed from: b */
        public final /* synthetic */ List f63945b;

        public C17791e(final NoteBook val$noteBook, final List val$parcelables) {
            this.f63944a = val$noteBook;
            this.f63945b = val$parcelables;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HeJiInfoListViewModel.this.m69467R0(this.f63944a);
            List list = this.f63945b;
            if (list != null && !list.isEmpty()) {
                for (Parcelable parcelable : this.f63945b) {
                    if (parcelable instanceof NoteBook) {
                        HeJiInfoListViewModel.this.m69467R0((NoteBook) parcelable);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$f */
    public class C17792f implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63947a;

        public C17792f(final MediatorLiveData val$liveData) {
            this.f63947a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean o11) {
            if (o11 != null) {
                if (o11.booleanValue()) {
                    C17373o.m67576n(HeJiInfoListViewModel.this.getApplication()).m67592x();
                    C17373o.m67576n(HeJiInfoListViewModel.this.getApplication()).m67591w();
                }
                MediatorLiveData mediatorLiveData = this.f63947a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(o11);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f63947a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$g */
    public class C17793g implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f63949a;

        public C17793g(final ArrayList val$listSelected) {
            this.f63949a = val$listSelected;
        }

        /* renamed from: a */
        public Boolean m69521a() throws SQLiteException, InterruptedException {
            NoteBook noteBookM67176C;
            NoteBook noteBookM67176C2;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (HeJiInfoListViewModel.this.f63909a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            NoteBook noteBookM67174A = C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67174A(HeJiInfoListViewModel.this.f63909a.getCid());
            if (noteBookM67174A == null) {
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = this.f63949a.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof Note) {
                    Note note = (Note) parcelable;
                    arrayList.add(note);
                    String notebookCid = note.getNotebookCid();
                    if (!C26117w.m106867s(notebookCid) && !arrayList2.contains(notebookCid)) {
                        arrayList2.add(notebookCid);
                    }
                } else {
                    NoteBook noteBook = (NoteBook) parcelable;
                    arrayList3.add(noteBook);
                    String pcid = noteBook.getPcid();
                    if (!C26117w.m106867s(pcid) && !arrayList4.contains(pcid)) {
                        arrayList4.add(pcid);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!C26117w.m106867s(str) && (noteBookM67176C2 = C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67176C(str)) != null) {
                        noteBookM67176C2.setCanSync(1);
                        C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67208i0(noteBookM67176C2);
                    }
                }
                C17337i.m67293t(HeJiInfoListViewModel.this.getApplication()).m67303N(arrayList, noteBookM67174A.getCid());
            }
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    if (!C26117w.m106867s(str2) && (noteBookM67176C = C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67176C(str2)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67208i0(noteBookM67176C);
                    }
                }
                new C17386t(HeJiInfoListViewModel.this.getApplication(), C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67228v(noteBookM67174A.getPcid())).m67726B();
                double dM67232z = C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67232z(HeJiInfoListViewModel.this.f63909a.getCid());
                for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                    NoteBook noteBook2 = (NoteBook) arrayList3.get(i11);
                    noteBook2.setPcid(HeJiInfoListViewModel.this.f63909a.getCid());
                    if (!C26117w.m106867s(HeJiInfoListViewModel.this.f63909a.getCid())) {
                        noteBook2.setOpenedState(HeJiInfoListViewModel.this.f63909a.getOpenedState());
                        noteBook2.setFriendsGroupIds(HeJiInfoListViewModel.this.f63909a.getFriendsGroupIds());
                        noteBook2.setCircleGroupIds(HeJiInfoListViewModel.this.f63909a.getCircleGroupIds());
                        noteBook2.setDeptIds(HeJiInfoListViewModel.this.f63909a.getDeptIds());
                        noteBook2.setUsersGroupId(HeJiInfoListViewModel.this.f63909a.getUsersGroupId());
                        noteBook2.setIntroduce(HeJiInfoListViewModel.this.f63909a.getIntroduce());
                        noteBook2.setTag(HeJiInfoListViewModel.this.f63909a.getTag());
                        noteBook2.setOperable(HeJiInfoListViewModel.this.f63909a.getOperable());
                        noteBook2.setDisplayable(HeJiInfoListViewModel.this.f63909a.getDisplayable());
                    }
                    noteBook2.setSort(i11 + dM67232z + 1.0d);
                    noteBook2.setCategory(6);
                    C17334f.m67173u(HeJiInfoListViewModel.this.getApplication()).m67210j0(noteBook2);
                }
            }
            Boolean bool3 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69521a = m69521a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69521a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$h */
    public class C17794h implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63951a;

        public C17794h(final MediatorLiveData val$liveData) {
            this.f63951a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f63951a;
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
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$i */
    public class C17795i implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63953a;

        public C17795i(final NoteBook val$noteBook) {
            this.f63953a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m69523a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f63953a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(HeJiInfoListViewModel.this.f63923o.m67729E(this.f63953a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69523a = m69523a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69523a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$j */
    public class C17796j implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63955a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f63956b;

        /* renamed from: c */
        public final /* synthetic */ Note f63957c;

        public C17796j(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final Note val$note) {
            this.f63955a = val$mediatorLiveData;
            this.f63956b = val$liveData;
            this.f63957c = val$note;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            this.f63955a.removeSource(this.f63956b);
            HeJiInfoListViewModel.this.m69502s0(this.f63957c);
            this.f63955a.postValue(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.HeJiInfoListViewModel$k */
    public class C17797k implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63959a;

        public C17797k(final MediatorLiveData val$liveData) {
            this.f63959a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            MediatorLiveData mediatorLiveData = this.f63959a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(integer);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            MediatorLiveData mediatorLiveData = this.f63959a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(0);
            }
        }
    }

    /* renamed from: S */
    public NoteBook m69468S(Note note) {
        if (note == null) {
            return null;
        }
        Iterator<Parcelable> it = this.f63913e.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) next;
                if (TextUtils.equals(noteBook.getCid(), note.getNotebookCid())) {
                    return noteBook;
                }
            }
        }
        return null;
    }

    /* renamed from: c0 */
    public boolean m69481c0(Note note) {
        if (note == null) {
            return false;
        }
        Iterator<Parcelable> it = this.f63913e.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof NoteBook) && TextUtils.equals(((NoteBook) next).getCid(), note.getNotebookCid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A */
    public NoteBook m69432A() {
        ArrayList<Parcelable> arrayList = this.f63913e;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        Iterator<Parcelable> it = this.f63913e.iterator();
        NoteBook noteBook = null;
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                if (noteBook != null) {
                    return null;
                }
                noteBook = (NoteBook) next;
            }
        }
        return noteBook;
    }

    /* renamed from: A0 */
    public void m69433A0(boolean cooperate) {
        this.f63929u = cooperate;
    }

    /* renamed from: B */
    public double m69434B(NoteBook noteBook) {
        if (noteBook == null) {
            return 1.0d;
        }
        Iterator<Parcelable> it = this.f63913e.iterator();
        double dMax = 1.0d;
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) next;
                if (TextUtils.equals(noteBook.getCid(), noteBook2.getPcid())) {
                    dMax = Math.max(noteBook2.getSort(), dMax);
                }
            } else if (next instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) next;
                if (TextUtils.equals(noteBook.getCid(), noteInfo.getNotebookCid())) {
                    dMax = Math.max(noteInfo.getSort(), dMax);
                }
            }
        }
        return dMax + 1.0d;
    }

    /* renamed from: B0 */
    public void m69435B0(String courseId) {
        this.f63920l = courseId;
    }

    /* renamed from: C */
    public double m69436C(NoteBook noteBook) {
        if (noteBook == null) {
            return 1.0d;
        }
        double sort = noteBook.getSort();
        int i11 = 0;
        for (int i12 = 0; i12 < this.f63913e.size(); i12++) {
            Parcelable parcelable = this.f63913e.get(i12);
            if ((parcelable instanceof NoteBook) && TextUtils.equals(((NoteBook) parcelable).getCid(), noteBook.getCid())) {
                i11 = i12;
            }
        }
        int i13 = i11 + 1;
        Parcelable parcelable2 = i13 < this.f63913e.size() ? this.f63913e.get(i13) : null;
        if (parcelable2 == null || (parcelable2 instanceof AddNoteHeJi)) {
            return sort + 1.0d;
        }
        double sort2 = -1.0d;
        if (parcelable2 instanceof NoteBook) {
            NoteBook noteBook2 = (NoteBook) parcelable2;
            if (TextUtils.equals(noteBook2.getCid(), noteBook.getCid())) {
                sort2 = noteBook2.getSort();
            }
        } else if (parcelable2 instanceof NoteInfo) {
            NoteInfo noteInfo = (NoteInfo) parcelable2;
            if (TextUtils.equals(noteInfo.getNotebookCid(), noteBook.getCid())) {
                sort2 = noteInfo.getSort();
            }
        }
        return sort2 < 0.0d ? sort + 1.0d : (sort + sort2) / 2.0d;
    }

    /* renamed from: C0 */
    public void m69437C0(int from) {
        this.f63915g = from;
    }

    /* renamed from: D0 */
    public void m69439D0(String kw2) {
        this.f63910b = kw2;
    }

    /* renamed from: E */
    public String m69440E() {
        return this.f63910b;
    }

    /* renamed from: E0 */
    public void m69441E0(int limitCount) {
        this.f63917i = limitCount;
    }

    /* renamed from: F */
    public int m69442F() {
        return this.f63917i;
    }

    /* renamed from: F0 */
    public void m69443F0(ArrayList<NoteBook> listSelected) {
        this.f63912d = listSelected;
    }

    /* renamed from: G */
    public ArrayList<NoteBook> m69444G() {
        return this.f63912d;
    }

    /* renamed from: G0 */
    public void m69445G0(int mMaxW) {
        this.f63916h = mMaxW;
    }

    /* renamed from: H0 */
    public void m69447H0(NoteBook mNoteBook) {
        NoteBook noteBookM67176C;
        this.f63909a = mNoteBook;
        if (mNoteBook == null || (noteBookM67176C = C17334f.m67173u(getApplication()).m67176C(mNoteBook.getCid())) == null || noteBookM67176C.getEditStatus() == 2) {
            return;
        }
        this.f63909a = noteBookM67176C;
    }

    /* renamed from: I */
    public NoteBook m69448I() {
        Iterator<Parcelable> it = this.f63913e.iterator();
        NoteBook noteBook = null;
        double dMax = 0.0d;
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) next;
                if (TextUtils.equals(noteBook2.getPcid(), this.f63909a.getCid())) {
                    dMax = Math.max(noteBook2.getSort(), dMax);
                    if (dMax == noteBook2.getSort()) {
                        noteBook = noteBook2;
                    }
                }
            }
        }
        return noteBook;
    }

    /* renamed from: I0 */
    public void m69449I0(int noteBookType) {
        this.f63918j = noteBookType;
    }

    /* renamed from: J0 */
    public void m69451J0(NoteReplyOrder mNoteReplyOrder) {
        this.f63928t = mNoteReplyOrder;
    }

    /* renamed from: K */
    public int m69452K() {
        return this.f63916h;
    }

    /* renamed from: K0 */
    public void m69453K0(List<PraiseUser> praiseUsers) {
        this.f63927s = praiseUsers;
    }

    /* renamed from: L0 */
    public void m69455L0(int order) {
        NoteReplyOrder noteReplyOrder = this.f63928t;
        if (noteReplyOrder != null) {
            noteReplyOrder.setOrders(order);
        }
    }

    /* renamed from: M */
    public NoteBook m69456M() {
        return this.f63909a;
    }

    /* renamed from: M0 */
    public void m69457M0(boolean searchModel) {
        this.f63922n = searchModel;
    }

    /* renamed from: N0 */
    public final boolean m69459N0() {
        if (this.f63913e.isEmpty() || !this.f63923o.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: O */
    public MediatorLiveData<ArrayList<Parcelable>> m69460O() {
        return this.f63914f;
    }

    /* renamed from: P */
    public int m69462P() {
        return this.f63918j;
    }

    /* renamed from: Q */
    public ArrayList<Parcelable> m69464Q() {
        return this.f63913e;
    }

    /* renamed from: Q0 */
    public LiveData<Boolean> m69465Q0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17795i(noteBook)).mo31205b(new C17794h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: R */
    public NoteBook m69466R(NoteBook noteBook) {
        NoteBook noteBook2;
        ArrayList<Parcelable> arrayList = this.f63913e;
        if (arrayList == null || arrayList.isEmpty()) {
            return this.f63909a;
        }
        Iterator<Parcelable> it = this.f63913e.iterator();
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
        return noteBook2 == null ? this.f63909a : noteBook2;
    }

    /* renamed from: R0 */
    public void m69467R0(NoteBook noteBook) {
        if (noteBook != null) {
            NoteBook noteBookM67176C = C17334f.m67173u(getApplication()).m67176C(noteBook.getCid());
            if (noteBookM67176C == null || noteBookM67176C.getVersion() < noteBook.getVersion()) {
                C17334f.m67173u(getApplication()).m67189R(noteBook);
            }
        }
    }

    /* renamed from: T */
    public List<PraiseUser> m69470T() {
        return this.f63927s;
    }

    /* renamed from: T0 */
    public void m69471T0(int replyCount) {
        List<PraiseUser> list = this.f63927s;
        if ((list == null || list.isEmpty()) && replyCount <= 1) {
            this.f63913e.remove(this.f63926r);
        }
    }

    /* renamed from: U */
    public int m69472U() {
        NoteReplyOrder noteReplyOrder = this.f63928t;
        if (noteReplyOrder == null) {
            return 2;
        }
        return noteReplyOrder.getOrders();
    }

    /* renamed from: V */
    public int m69474V() {
        if (this.f63911c || this.f63922n) {
            return this.f63912d.size();
        }
        return -1;
    }

    /* renamed from: W */
    public SelectNoteData m69475W() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f63912d);
        return selectNoteData;
    }

    /* renamed from: X */
    public ArrayList<NoteBook> m69476X() {
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        Iterator<NoteBook> it = this.f63912d.iterator();
        while (it.hasNext()) {
            NoteBook next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: Y */
    public boolean m69477Y() {
        return this.f63921m;
    }

    /* renamed from: Z */
    public boolean m69478Z() {
        return this.f63911c;
    }

    /* renamed from: a0 */
    public boolean m69479a0() {
        return this.f63913e.contains(this.f63926r);
    }

    /* renamed from: b0 */
    public boolean m69480b0() {
        return this.f63929u;
    }

    public void clear() {
        this.f63913e.clear();
    }

    /* renamed from: d0 */
    public boolean m69482d0() {
        return this.f63913e.isEmpty();
    }

    /* renamed from: f0 */
    public boolean m69483f0() {
        return this.f63924p;
    }

    /* renamed from: g0 */
    public boolean m69484g0() {
        NoteBook noteBook = this.f63909a;
        return noteBook != null && TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: h0 */
    public boolean m69485h0() {
        NoteBook noteBook = this.f63909a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f63909a.getCid());
    }

    /* renamed from: i0 */
    public boolean m69486i0() {
        return this.f63922n;
    }

    /* renamed from: j0 */
    public boolean m69487j0() {
        return this.f63912d.isEmpty();
    }

    /* renamed from: m */
    public void m69489m() {
        this.f63913e.add(this.f63926r);
    }

    /* renamed from: m0 */
    public LiveData<TData<HeJiResult>> m69490m0(boolean isOnlyRefreshNote) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.f63924p = true;
        if (m69484g0()) {
            LiveData<ArrayList<HeJiData>> liveDataM133554o = C32823d.m133542k().m133554o(getApplication(), this.f63909a);
            mediatorLiveData.addSource(liveDataM133554o, new C17789c(mediatorLiveData, liveDataM133554o, isOnlyRefreshNote));
        }
        return mediatorLiveData;
    }

    /* renamed from: n */
    public void m69491n(PraiseUser praiseUser) {
        if (this.f63927s == null) {
            this.f63927s = new ArrayList();
        }
        int i11 = 0;
        this.f63927s.add(0, praiseUser);
        if (this.f63926r == null) {
            this.f63926r = new NoteHeJiPraiseItem();
        }
        this.f63926r.setPraiseUsers(this.f63927s);
        this.f63926r.setNotebook(this.f63909a);
        this.f63926r.setNumber(1);
        if (!this.f63913e.contains(this.f63926r)) {
            while (true) {
                if (i11 >= this.f63913e.size()) {
                    i11 = -1;
                    break;
                } else if (this.f63913e.get(i11) instanceof CooperateNoteReply) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                this.f63913e.add(i11, this.f63926r);
            } else {
                this.f63913e.add(this.f63926r);
            }
        }
        MediatorLiveData<ArrayList<Parcelable>> mediatorLiveData = this.f63914f;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f63913e);
        }
    }

    /* renamed from: n0 */
    public LiveData<TData<HeJiResult>> m69492n0(boolean isOnlyRefreshNote) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<HeJiResult>>> liveDataM133552m = C32823d.m133542k().m133552m(AccountManager.m97946E().m97969F().getPuid(), this.f63909a.getCid(), 720, 0);
        mediatorLiveData.addSource(liveDataM133552m, new C17790d(mediatorLiveData, liveDataM133552m, isOnlyRefreshNote));
        return mediatorLiveData;
    }

    /* renamed from: o */
    public void m69493o() {
        this.f63912d.clear();
    }

    /* renamed from: o0 */
    public LiveData<Boolean> m69494o0(ArrayList<Parcelable> listSelected) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17793g(listSelected)).mo31205b(new C17792f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p */
    public MediatorLiveData<Object> m69495p(Note note) {
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        MediatorLiveData<Object> mediatorLiveDataM133603v = C32825f.m133578j().m133603v(note, getApplication());
        mediatorLiveData.addSource(mediatorLiveDataM133603v, new C17796j(mediatorLiveData, mediatorLiveDataM133603v, note));
        return mediatorLiveData;
    }

    /* renamed from: p0 */
    public LiveData<C32518b<TData<String>>> m69496p0(Note note) {
        if (this.f63909a == null) {
            return null;
        }
        return C32823d.m133542k().m133556q(this.f63909a.getCreaterPuid(), note.getCid(), this.f63909a.getCid());
    }

    /* renamed from: q */
    public ArrayList<Parcelable> m69497q(List<HeJiData> list, int level) {
        ArrayList<HeJiData> childList;
        ArrayList<Parcelable> arrayListM69497q;
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        for (HeJiData heJiData : list) {
            if (heJiData.getType() == 1 && heJiData.getNotebook() != null) {
                heJiData.getNotebook().setHejiLevel(level);
                arrayList.add(heJiData.getNotebook());
                if (heJiData.getNotebook().isExpend() && (childList = heJiData.getNotebook().getChildList()) != null && !childList.isEmpty() && (arrayListM69497q = m69497q(childList, level + 1)) != null && !arrayListM69497q.isEmpty()) {
                    arrayList.addAll(arrayListM69497q);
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

    /* renamed from: q0 */
    public void m69498q0() {
        for (int size = this.f63913e.size(); size > 0; size--) {
            int i11 = size - 1;
            if (this.f63913e.get(i11) instanceof CooperateNoteReply) {
                this.f63913e.remove(i11);
            }
        }
    }

    /* renamed from: r */
    public ArrayList<Parcelable> m69499r(List<HeJiData> list, int level, double initSort) {
        ArrayList<HeJiData> childList;
        ArrayList<Parcelable> arrayListM69499r;
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        for (HeJiData heJiData : list) {
            if (heJiData.getType() == 1 && heJiData.getNotebook() != null) {
                heJiData.getNotebook().setHejiLevel(level);
                double d11 = initSort + 1.0d;
                heJiData.getNotebook().setSort(initSort);
                arrayList.add(heJiData.getNotebook());
                if (heJiData.getNotebook().isExpend() && (childList = heJiData.getNotebook().getChildList()) != null && !childList.isEmpty() && (arrayListM69499r = m69499r(childList, level + 1, 1.0d)) != null && !arrayListM69499r.isEmpty()) {
                    arrayList.addAll(arrayListM69499r);
                }
                initSort = d11;
            } else if (heJiData.getType() == 2 && heJiData.getNote() != null) {
                if (!TextUtils.isEmpty(heJiData.getNote().getContent())) {
                    ContentItems contentItems = new ContentItems(getApplication());
                    contentItems.setContentText2(heJiData.getNote().getContent());
                    heJiData.getNote().setTextContent(contentItems.createTitle());
                }
                heJiData.getNote().setHejiLevel(level);
                heJiData.getNote().setSort(initSort);
                arrayList.add(heJiData.getNote());
                initSort = 1.0d + initSort;
            }
        }
        return arrayList;
    }

    /* renamed from: s */
    public void m69501s(NoteBook noteBook) {
        if (noteBook == null || noteBook.getChildList() == null || noteBook.getChildList().isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f63913e.size(); i11++) {
            Parcelable parcelable = this.f63913e.get(i11);
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) parcelable;
                if (TextUtils.equals(noteBook2.getCid(), noteBook.getCid())) {
                    noteBook2.setExpend(!noteBook2.isExpend());
                    ArrayList<HeJiData> childList = noteBook2.getChildList();
                    if (!noteBook2.isExpend()) {
                        m69500r0(noteBook2);
                        return;
                    } else {
                        this.f63913e.addAll(i11 + 1, m69497q(childList, noteBook2.getHejiLevel() + 1));
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: s0 */
    public void m69502s0(Note note) {
        Iterator<Parcelable> it = this.f63913e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) next;
                if (TextUtils.equals(note.getNotebookCid(), noteBook.getCid())) {
                    ArrayList<HeJiData> childList = noteBook.getChildList();
                    if (childList != null && !childList.isEmpty()) {
                        Iterator<HeJiData> it2 = childList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            HeJiData next2 = it2.next();
                            if (next2.getType() == 2 && next2.getNote() != null && TextUtils.equals(next2.getNote().getCid(), note.getCid())) {
                                childList.remove(next2);
                                break;
                            }
                        }
                    }
                }
            }
        }
        Iterator<Parcelable> it3 = this.f63913e.iterator();
        while (it3.hasNext()) {
            Parcelable next3 = it3.next();
            if ((next3 instanceof Note) && TextUtils.equals(note.getCid(), ((Note) next3).getCid())) {
                this.f63913e.remove(next3);
                return;
            }
        }
    }

    /* renamed from: t */
    public final List<NoteBook> m69503t(NoteBook noteBook) {
        List<NoteBook> listM69503t;
        ArrayList arrayList = new ArrayList();
        ArrayList<HeJiData> childList = noteBook.getChildList();
        if (childList != null && !childList.isEmpty()) {
            for (HeJiData heJiData : childList) {
                if (heJiData.getType() == 1 && heJiData.getNotebook() != null) {
                    arrayList.add(heJiData.getNotebook());
                    ArrayList<HeJiData> childList2 = heJiData.getNotebook().getChildList();
                    if (childList2 != null && !childList2.isEmpty() && (listM69503t = m69503t(heJiData.getNotebook())) != null) {
                        arrayList.addAll(listM69503t);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: t0 */
    public LiveData<Object> m69504t0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        MediatorLiveData<Object> mediatorLiveDataM133605x = C32825f.m133578j().m133605x(noteBook, getApplication());
        mediatorLiveData.addSource(mediatorLiveDataM133605x, new C17788b(mediatorLiveData, mediatorLiveDataM133605x, noteBook));
        return mediatorLiveData;
    }

    /* renamed from: u */
    public SelectNoteData m69505u() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        ArrayList<Parcelable> arrayList2 = this.f63913e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<Parcelable> it = this.f63913e.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteInfo) {
                    arrayList.add((NoteInfo) next);
                } else if (next instanceof Note) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote((Note) next);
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

    /* renamed from: u0 */
    public void m69506u0() {
        int i11 = 0;
        if (!this.f63929u) {
            while (i11 < this.f63913e.size()) {
                Parcelable parcelable = this.f63913e.get(i11);
                if (parcelable != null && (parcelable instanceof AddNoteHeJi)) {
                    this.f63913e.remove(i11);
                    return;
                }
                i11++;
            }
            return;
        }
        int i12 = -1;
        while (i11 < this.f63913e.size()) {
            Parcelable parcelable2 = this.f63913e.get(i11);
            if (parcelable2 != null && (parcelable2 instanceof AddNoteHeJi)) {
                return;
            }
            if (parcelable2 == null || !((parcelable2 instanceof Note) || (parcelable2 instanceof NoteBook))) {
                break;
            }
            int i13 = i11;
            i11++;
            i12 = i13;
        }
        if (i12 >= 0) {
            this.f63913e.add(i12 + 1, this.f63925q);
        }
    }

    /* renamed from: v */
    public ArrayList<Parcelable> m69507v() {
        ArrayList<Parcelable> arrayListM69499r;
        ArrayList<Parcelable> arrayList = new ArrayList<>();
        int i11 = 1;
        for (int i12 = 0; i12 < this.f63913e.size(); i12++) {
            Parcelable parcelable = this.f63913e.get(i12);
            if (parcelable != null && ((parcelable instanceof Note) || (parcelable instanceof NoteBook))) {
                Parcelable parcelable2 = (Parcelable) C22765e0.m91329a(parcelable);
                if (parcelable2 instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) parcelable2;
                    int i13 = i11 + 1;
                    noteBook.setSort(i11);
                    if (noteBook.getHejiLevel() == 1) {
                        arrayList.add(parcelable2);
                        ArrayList<HeJiData> childList = noteBook.getChildList();
                        if (childList != null && !childList.isEmpty() && (arrayListM69499r = m69499r(childList, noteBook.getHejiLevel() + 1, 1.0d)) != null && !arrayListM69499r.isEmpty()) {
                            arrayList.addAll(arrayListM69499r);
                        }
                    }
                    i11 = i13;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: v0 */
    public void m69508v0() {
        this.f63913e.remove(this.f63926r);
    }

    /* renamed from: w */
    public String m69509w() {
        return this.f63919k;
    }

    /* renamed from: w0 */
    public void m69510w0(String puid, int replyCount) {
        if (this.f63927s != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f63927s.size()) {
                    break;
                }
                if (TextUtils.equals(puid, this.f63927s.get(i11).getPuid() + "")) {
                    this.f63927s.remove(i11);
                    break;
                }
                i11++;
            }
        }
        this.f63926r.setPraiseUsers(this.f63927s);
        List<PraiseUser> list = this.f63927s;
        if ((list == null || list.isEmpty()) && replyCount <= 1) {
            this.f63913e.remove(this.f63926r);
        }
        MediatorLiveData<ArrayList<Parcelable>> mediatorLiveData = this.f63914f;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f63913e);
        }
    }

    /* renamed from: x */
    public String m69511x() {
        return this.f63920l;
    }

    /* renamed from: x0 */
    public void m69512x0(boolean batchEdit) {
        this.f63921m = batchEdit;
    }

    /* renamed from: y */
    public int m69513y() {
        return this.f63915g;
    }

    /* renamed from: y0 */
    public void m69514y0(boolean choiceModel) {
        this.f63911c = choiceModel;
    }

    /* renamed from: z */
    public LiveData<Integer> m69515z(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17787a(noteBook)).mo31205b(new C17797k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: z0 */
    public void m69516z0(String classId) {
        this.f63919k = classId;
    }

    public HeJiInfoListViewModel(@NonNull Application application) {
        super(application);
        this.f63912d = new ArrayList<>();
        this.f63913e = new ArrayList<>();
        this.f63914f = new MediatorLiveData<>();
        this.f63924p = false;
        this.f63925q = new AddNoteHeJi();
        this.f63926r = new NoteHeJiPraiseItem();
        this.f63927s = new ArrayList();
        this.f63929u = false;
        this.f63916h = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f63923o = new C17386t(getApplication(), this.f63913e);
    }

    /* renamed from: D */
    public double m69438D(Note note, int position) {
        double sort = note.getSort();
        int i11 = position + 1;
        if (i11 < this.f63913e.size()) {
            Parcelable parcelable = this.f63913e.get(i11);
            if (parcelable instanceof Note) {
                return (sort + ((Note) parcelable).getSort()) / 2.0d;
            }
            return sort + 1.0d;
        }
        return sort + 1.0d;
    }

    /* renamed from: H */
    public LiveData<NoteBook> m69446H(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: J */
    public LiveData<Double> m69450J(String cid) {
        return C32825f.m133578j().m133592k(getApplication(), cid);
    }

    /* renamed from: L */
    public LiveData<Note> m69454L(String cid) {
        return C32825f.m133578j().m133593l(getApplication(), cid);
    }

    /* renamed from: N */
    public LiveData<NoteBook> m69458N(String cid) {
        return C32825f.m133578j().m133594m(getApplication(), cid);
    }

    /* renamed from: O0 */
    public void m69461O0() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: P0 */
    public void m69463P0() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: S0 */
    public final void m69469S0(List<Parcelable> parcelables, NoteBook noteBook) {
        C40496a.m164886b().mo31222a(new C17791e(noteBook, parcelables)).execute();
    }

    /* renamed from: U0 */
    public LiveData<TData<String>> m69473U0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: k0 */
    public boolean m69488k0() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: r0 */
    public final void m69500r0(NoteBook mNoteBook) {
        ArrayList<HeJiData> childList = mNoteBook.getChildList();
        if (childList != null && !childList.isEmpty()) {
            List<NoteBook> listM69503t = m69503t(mNoteBook);
            if (listM69503t == null) {
                listM69503t = new ArrayList<>();
            }
            int i11 = 0;
            listM69503t.add(0, mNoteBook);
            while (i11 < this.f63913e.size()) {
                Parcelable parcelable = this.f63913e.get(i11);
                for (NoteBook noteBook : listM69503t) {
                    if (parcelable instanceof NoteBook) {
                        if (TextUtils.equals(((NoteBook) parcelable).getPcid(), noteBook.getCid())) {
                            this.f63913e.remove(i11);
                            i11--;
                            break;
                        }
                    } else if ((parcelable instanceof NoteInfo) && TextUtils.equals(((NoteInfo) parcelable).getNotebookCid(), noteBook.getCid())) {
                        this.f63913e.remove(i11);
                        i11--;
                        break;
                        break;
                    }
                }
                i11++;
            }
        }
    }
}
