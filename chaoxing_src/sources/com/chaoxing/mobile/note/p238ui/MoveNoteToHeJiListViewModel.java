package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.note.HeJiData;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32607e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import p548ek.C32823d;
import p548ek.C32825f;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveNoteToHeJiListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f64137a;

    /* renamed from: b */
    public boolean f64138b;

    /* renamed from: c */
    public ArrayList<NoteBook> f64139c;

    /* renamed from: d */
    public ArrayList<Note> f64140d;

    /* renamed from: e */
    public ArrayList<NoteBook> f64141e;

    /* renamed from: f */
    public ArrayList<Parcelable> f64142f;

    /* renamed from: g */
    public int f64143g;

    /* renamed from: h */
    public int f64144h;

    /* renamed from: i */
    public int f64145i;

    /* renamed from: j */
    public int f64146j;

    /* renamed from: k */
    public String f64147k;

    /* renamed from: l */
    public String f64148l;

    /* renamed from: m */
    public boolean f64149m;

    /* renamed from: n */
    public boolean f64150n;

    /* renamed from: o */
    public boolean f64151o;

    /* renamed from: p */
    public boolean f64152p;

    /* renamed from: q */
    public boolean f64153q;

    /* renamed from: r */
    public boolean f64154r;

    /* renamed from: s */
    public NoteInfo f64155s;

    /* renamed from: t */
    public Topic f64156t;

    /* renamed from: u */
    public Attachment f64157u;

    /* renamed from: v */
    public boolean f64158v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$a */
    public class C17853a implements InterfaceC40498c<ArrayList<NoteInfo>> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64159a;

        public C17853a(final NoteBook val$newNoteBook) {
            this.f64159a = val$newNoteBook;
        }

        /* renamed from: a */
        public ArrayList<NoteInfo> m69862a() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel = MoveNoteToHeJiListViewModel.this;
            ArrayList<NoteInfo> arrayListM69787V = moveNoteToHeJiListViewModel.m69787V(moveNoteToHeJiListViewModel.f64140d, this.f64159a);
            MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel2 = MoveNoteToHeJiListViewModel.this;
            moveNoteToHeJiListViewModel2.m69786U(moveNoteToHeJiListViewModel2.f64141e, MoveNoteToHeJiListViewModel.this.f64137a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM69787V;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteInfo> doInBackground() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteInfo> arrayListM69862a = m69862a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM69862a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$b */
    public class C17854b implements InterfaceC40499d<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ long f64161a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f64162b;

        public C17854b(final long val$time, final MutableLiveData val$liveData) {
            this.f64161a = val$time;
            this.f64162b = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> parcelables) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f64161a));
            MoveNoteToHeJiListViewModel.this.f64151o = false;
            if (parcelables == null) {
                parcelables = new ArrayList<>();
            }
            MoveNoteToHeJiListViewModel.this.f64142f.clear();
            MoveNoteToHeJiListViewModel.this.f64142f.addAll(parcelables);
            MutableLiveData mutableLiveData = this.f64162b;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(parcelables);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$c */
    public class C17855c implements InterfaceC40498c<List<NoteBook>> {
        public C17855c() {
        }

        /* renamed from: a */
        public List<NoteBook> m69864a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM67226s = C17334f.m67173u(MoveNoteToHeJiListViewModel.this.getApplication()).m67226s(MoveNoteToHeJiListViewModel.this.f64137a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67226s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM69864a = m69864a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM69864a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$d */
    public class C17856d implements Observer<ArrayList<HeJiData>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64165a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f64166b;

        public C17856d(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f64165a = val$mediatorLiveData;
            this.f64166b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<HeJiData> parcelables) {
            this.f64165a.removeSource(this.f64166b);
            MoveNoteToHeJiListViewModel.this.f64151o = false;
            if (parcelables == null) {
                parcelables = new ArrayList<>();
            }
            MoveNoteToHeJiListViewModel.this.f64142f.clear();
            ArrayList<NoteBook> arrayListM69846s = MoveNoteToHeJiListViewModel.this.m69846s(parcelables, 1);
            if (arrayListM69846s == null) {
                arrayListM69846s = new ArrayList<>();
            }
            MoveNoteToHeJiListViewModel.this.f64142f.addAll(0, arrayListM69846s);
            TData tData = new TData();
            tData.setResult(1);
            MediatorLiveData mediatorLiveData = this.f64165a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(tData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$e */
    public class C17857e implements Observer<C32518b<TData<HeJiResult>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64168a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f64169b;

        public C17857e(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f64168a = val$mediatorLiveData;
            this.f64169b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<HeJiResult>> tDataApiResponse) {
            ArrayList<NoteBook> arrayListM69846s;
            if (!tDataApiResponse.m132375f()) {
                MoveNoteToHeJiListViewModel.this.f64151o = false;
                this.f64168a.removeSource(this.f64169b);
                TData<HeJiResult> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    MoveNoteToHeJiListViewModel.this.f64142f.clear();
                    HeJiResult data = tData.getData();
                    if (data != null) {
                        NoteBook noteBook = data.getNoteBook();
                        if (noteBook != null) {
                            MoveNoteToHeJiListViewModel.this.f64137a = noteBook;
                        }
                        ArrayList<HeJiData> list = data.getList();
                        ArrayList arrayList = new ArrayList();
                        if (list != null && !list.isEmpty() && (arrayListM69846s = MoveNoteToHeJiListViewModel.this.m69846s(list, 1)) != null) {
                            arrayList.addAll(arrayListM69846s);
                        }
                        MoveNoteToHeJiListViewModel.this.f64142f.addAll(0, arrayList);
                    }
                }
                MediatorLiveData mediatorLiveData = this.f64168a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(tData);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$f */
    public class C17858f implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64171a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f64172b;

        public C17858f(final MediatorLiveData val$liveData, final NoteBook val$newNoteBook) {
            this.f64171a = val$liveData;
            this.f64172b = val$newNoteBook;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note != null) {
                C17373o.m67576n(MoveNoteToHeJiListViewModel.this.getApplication()).m67579j(note.getCid(), null);
            }
            MediatorLiveData mediatorLiveData = this.f64171a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(this.f64172b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f64171a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$g */
    public class C17859g implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64174a;

        public C17859g(final NoteBook val$newNoteBook) {
            this.f64174a = val$newNoteBook;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Note m69868a() {
            Note noteM69824X;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (MoveNoteToHeJiListViewModel.this.f64158v) {
                if (MoveNoteToHeJiListViewModel.this.f64155s != null) {
                    MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel = MoveNoteToHeJiListViewModel.this;
                    noteM69824X = moveNoteToHeJiListViewModel.m69825Y(moveNoteToHeJiListViewModel.f64155s, this.f64174a);
                } else if (MoveNoteToHeJiListViewModel.this.f64156t != null) {
                    MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel2 = MoveNoteToHeJiListViewModel.this;
                    noteM69824X = moveNoteToHeJiListViewModel2.m69824X(moveNoteToHeJiListViewModel2.f64156t, this.f64174a);
                }
            } else {
                noteM69824X = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM69824X;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM69868a = m69868a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM69868a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$h */
    public class C17860h implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64176a;

        public C17860h(final MediatorLiveData val$liveData) {
            this.f64176a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean == null) {
                aBoolean = Boolean.FALSE;
            }
            MediatorLiveData mediatorLiveData = this.f64176a;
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
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$i */
    public class C17861i implements InterfaceC40498c<Boolean> {
        public C17861i() {
        }

        /* renamed from: a */
        public Boolean m69870a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z11 = false;
            NoteBook noteBook = (NoteBook) MoveNoteToHeJiListViewModel.this.f64139c.get(0);
            if (noteBook.getHejiLevel() == 3 && !MoveNoteToHeJiListViewModel.this.f64141e.isEmpty()) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            Iterator it = MoveNoteToHeJiListViewModel.this.f64141e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!C17334f.m67173u(MoveNoteToHeJiListViewModel.this.getApplication()).m67203g(((NoteBook) it.next()).getCid(), noteBook.getHejiLevel())) {
                        break;
                    }
                } else {
                    z11 = true;
                    break;
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM69870a = m69870a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM69870a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListViewModel$j */
    public class C17862j implements InterfaceC40499d<ArrayList<NoteInfo>> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64179a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f64180b;

        public C17862j(final NoteBook val$newNoteBook, final MediatorLiveData val$liveData) {
            this.f64179a = val$newNoteBook;
            this.f64180b = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteInfo> noteInfos) {
            C17373o.m67576n(MoveNoteToHeJiListViewModel.this.getApplication()).m67591w();
            C17373o.m67576n(MoveNoteToHeJiListViewModel.this.getApplication()).m67592x();
            if (MoveNoteToHeJiListViewModel.this.f64143g == C10883e.f36861j && this.f64179a.getCategory() == 5) {
                new C15932u().m61540h(MoveNoteToHeJiListViewModel.this.getApplication(), this.f64179a);
            }
            ArrayList arrayList = new ArrayList();
            if (MoveNoteToHeJiListViewModel.this.f64141e != null && !MoveNoteToHeJiListViewModel.this.f64141e.isEmpty()) {
                Iterator it = MoveNoteToHeJiListViewModel.this.f64141e.iterator();
                while (it.hasNext()) {
                    NoteBook noteBook = (NoteBook) it.next();
                    MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel = MoveNoteToHeJiListViewModel.this;
                    arrayList.add(moveNoteToHeJiListViewModel.m69844r(noteBook, moveNoteToHeJiListViewModel.f64137a));
                }
            }
            EventBus.getDefault().post(new C32607e(noteInfos, arrayList));
            MediatorLiveData mediatorLiveData = this.f64180b;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(noteInfos);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f64180b;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m69786U(List<NoteBook> noteBooks, NoteBook newNoteBook) throws SQLiteException, InterruptedException {
        NoteBook noteBookM67176C;
        if (noteBooks == null || noteBooks.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (NoteBook noteBook : noteBooks) {
            if (noteBook != null) {
                String pcid = noteBook.getPcid();
                if (!TextUtils.isEmpty(pcid) && !arrayList.contains(pcid)) {
                    arrayList.add(pcid);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str) && (noteBookM67176C = C17334f.m67173u(getApplication()).m67176C(str)) != null) {
                    noteBookM67176C.setCanSync(1);
                    C17334f.m67173u(getApplication()).m67208i0(noteBookM67176C);
                }
            }
        }
        double dM67232z = C17334f.m67173u(getApplication()).m67232z(newNoteBook.getCid());
        for (int i11 = 0; i11 < noteBooks.size(); i11++) {
            NoteBook noteBook2 = noteBooks.get(i11);
            if (noteBook2 != null && noteBook2.getCategory() == 5 && newNoteBook.getCategory() == 5) {
                List<Note> listM67336x = C17337i.m67293t(getApplication()).m67336x(noteBook2.getCid());
                List<NoteBook> listM67228v = C17334f.m67173u(getApplication()).m67228v(noteBook2.getCid());
                m69787V(listM67336x, newNoteBook);
                m69786U(listM67228v, newNoteBook);
                noteBook2.setCanSync(1);
                noteBook2.setEditStatus(2);
                C17334f.m67173u(getApplication()).m67208i0(noteBook2);
            } else {
                noteBook2.setPcid(newNoteBook.getCid());
                if (!TextUtils.isEmpty(newNoteBook.getCid())) {
                    noteBook2.setOpenedState(newNoteBook.getOpenedState());
                    noteBook2.setFriendsGroupIds(newNoteBook.getFriendsGroupIds());
                    noteBook2.setCircleGroupIds(newNoteBook.getCircleGroupIds());
                    noteBook2.setDeptIds(newNoteBook.getDeptIds());
                    noteBook2.setUsersGroupId(newNoteBook.getUsersGroupId());
                    noteBook2.setIntroduce(newNoteBook.getIntroduce());
                    noteBook2.setTag(newNoteBook.getTag());
                    noteBook2.setOperable(newNoteBook.getOperable());
                    noteBook2.setDisplayable(newNoteBook.getDisplayable());
                }
                if (noteBook2.getCategory() != 5) {
                    if (newNoteBook.getCategory() == 5) {
                        noteBook2.setCategory(6);
                        noteBook2.setSort(i11 + dM67232z + 1.0d);
                    } else {
                        noteBook2.setCategory(newNoteBook.getCategory());
                    }
                }
                C17334f.m67173u(getApplication()).m67210j0(noteBook2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public ArrayList<NoteInfo> m69787V(List<Note> notes, NoteBook noteBook) throws SQLiteException, InterruptedException {
        NoteBook noteBookM67176C;
        ArrayList<NoteInfo> arrayList = new ArrayList<>();
        if (notes != null && !notes.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Note note : notes) {
                if (note != null) {
                    String notebookCid = note.getNotebookCid();
                    if (!TextUtils.isEmpty(notebookCid) && !arrayList2.contains(notebookCid)) {
                        arrayList2.add(notebookCid);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str) && (noteBookM67176C = C17334f.m67173u(getApplication()).m67176C(str)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(getApplication()).m67208i0(noteBookM67176C);
                    }
                }
            }
            if (noteBook == null || noteBook.getCategory() != 5) {
                for (Note note2 : notes) {
                    note2.setNotebookCid(noteBook.getCid());
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note2);
                    if (noteBook.getCategory() == 6) {
                        noteInfoConvertFromNote.setParent(this.f64137a);
                    }
                    noteInfoConvertFromNote.setNotebookCid(noteBook.getCid());
                    noteInfoConvertFromNote.setNotebookName(noteBook.getName());
                    noteInfoConvertFromNote.setOpenedState(noteBook.getOpenedState());
                    arrayList.add(noteInfoConvertFromNote);
                }
                C17337i.m67293t(getApplication()).m67303N(notes, noteBook.getCid());
            } else {
                NoteBook noteBookM67174A = C17334f.m67173u(getApplication()).m67174A(noteBook.getCid());
                if (noteBookM67174A != null) {
                    for (Note note3 : notes) {
                        note3.setNotebookCid(noteBookM67174A.getCid());
                        NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote(note3);
                        noteInfoConvertFromNote2.setParent(noteBook);
                        noteInfoConvertFromNote2.setNotebookCid(noteBookM67174A.getCid());
                        noteInfoConvertFromNote2.setNotebookName(noteBookM67174A.getName());
                        noteInfoConvertFromNote2.setOpenedState(noteBookM67174A.getOpenedState());
                        arrayList.add(noteInfoConvertFromNote2);
                    }
                    C17337i.m67293t(getApplication()).m67303N(notes, noteBookM67174A.getCid());
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: A */
    public int m69803A() {
        return this.f64146j;
    }

    /* renamed from: B */
    public ArrayList<Parcelable> m69804B() {
        return this.f64142f;
    }

    /* renamed from: C */
    public int m69805C() {
        if (this.f64138b || this.f64150n) {
            return this.f64139c.size();
        }
        return -1;
    }

    /* renamed from: D */
    public SelectNoteData m69806D() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f64139c);
        return selectNoteData;
    }

    /* renamed from: E */
    public boolean m69807E() {
        return this.f64149m;
    }

    /* renamed from: F */
    public boolean m69808F() {
        return this.f64138b;
    }

    /* renamed from: G */
    public boolean m69809G() {
        return this.f64142f.isEmpty();
    }

    /* renamed from: H */
    public boolean m69810H() {
        return this.f64151o;
    }

    /* renamed from: I */
    public boolean m69811I() {
        return this.f64152p;
    }

    /* renamed from: J */
    public boolean m69812J() {
        NoteBook noteBook = this.f64137a;
        return noteBook != null && TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: K */
    public boolean m69813K() {
        return this.f64153q;
    }

    /* renamed from: L */
    public boolean m69814L() {
        return this.f64154r;
    }

    /* renamed from: M */
    public boolean m69815M() {
        NoteBook noteBook = this.f64137a;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f64137a.getCid());
    }

    /* renamed from: N */
    public boolean m69816N() {
        return this.f64150n;
    }

    /* renamed from: O */
    public boolean m69817O() {
        return this.f64139c.isEmpty();
    }

    /* renamed from: Q */
    public LiveData<List<NoteBook>> m69819Q() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f64151o = true;
        C40496a.m164886b().mo31222a(new C17855c()).mo31205b(new C17854b(System.currentTimeMillis(), mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: R */
    public LiveData<TData<HeJiResult>> m69820R() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.f64151o = true;
        if (m69812J()) {
            LiveData<ArrayList<HeJiData>> liveDataM133554o = C32823d.m133542k().m133554o(getApplication(), this.f64137a);
            mediatorLiveData.addSource(liveDataM133554o, new C17856d(mediatorLiveData, liveDataM133554o));
        }
        return mediatorLiveData;
    }

    /* renamed from: S */
    public LiveData<TData<HeJiResult>> m69821S() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<HeJiResult>>> liveDataM133552m = C32823d.m133542k().m133552m(AccountManager.m97946E().m97969F().getPuid(), this.f64137a.getCid(), 720, 0);
        mediatorLiveData.addSource(liveDataM133552m, new C17857e(mediatorLiveData, liveDataM133552m));
        return mediatorLiveData;
    }

    /* renamed from: T */
    public LiveData<ArrayList<NoteInfo>> m69822T() {
        ArrayList<NoteBook> arrayList = this.f64139c;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        NoteBook noteBook = this.f64139c.get(0);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17853a(noteBook)).mo31205b(new C17862j(noteBook, mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: W */
    public LiveData<NoteBook> m69823W() {
        ArrayList<NoteBook> arrayList = this.f64139c;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        NoteBook noteBook = this.f64139c.get(0);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17859g(noteBook)).mo31205b(new C17858f(mediatorLiveData, noteBook));
        return mediatorLiveData;
    }

    /* renamed from: X */
    public final Note m69824X(Topic topic, NoteBook noteBook) {
        Note note = new Note();
        String string = UUID.randomUUID().toString();
        if (C26117w.m106867s(noteBook.getCid()) || C26117w.m106852d(noteBook.getCid(), "-1")) {
            note.setNotebookCid("");
        } else {
            note.setNotebookCid(noteBook.getCid());
        }
        note.setCid(string);
        note.setTitle(topic.getTitle());
        note.setContent(topic.getContent());
        if (topic.getAttachment() != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>(topic.getAttachment());
            note.setAttachment(arrayList);
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Attachment> it = arrayList.iterator();
                while (it.hasNext()) {
                    String strM31747b = C8280a.m31747b(it.next());
                    if (!C26117w.m106867s(strM31747b)) {
                        jSONArray.put(strM31747b);
                    }
                }
                if (jSONArray.length() > 0) {
                    note.setAttachTitles(jSONArray.toString());
                }
            }
        }
        note.setEditStatus(3);
        note.setCreateTime(System.currentTimeMillis());
        note.setUserId(AccountManager.m97946E().m97969F().getUid());
        Attachment attachment = this.f64157u;
        if (attachment != null) {
            note.setTransInfo(C40262a.m163454g(attachment));
        }
        if (topic.getEditorData() != null) {
            topic.getEditorData().setId(string);
            note.setEditorId(string);
            note.setEditorData(topic.getEditorData());
            note.setIsRtf(1);
        }
        C17337i.m67293t(getApplication()).m67295F(note);
        return note;
    }

    /* renamed from: Y */
    public final Note m69825Y(NoteInfo noteInfo, NoteBook noteBook) {
        Note note = new Note();
        String string = UUID.randomUUID().toString();
        if (C26117w.m106867s(noteBook.getCid()) || C26117w.m106852d(noteBook.getCid(), "-1")) {
            note.setNotebookCid("");
        } else {
            note.setNotebookCid(noteBook.getCid());
        }
        note.setCid(string);
        note.setTitle(noteInfo.getTitle());
        note.setContent(noteInfo.getContent());
        note.setCoopResource(noteInfo.getCoopResource());
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        note.setAttachment(noteInfo.getAttachment());
        if (attachment != null && !attachment.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                String strM31747b = C8280a.m31747b(it.next());
                if (!C26117w.m106867s(strM31747b)) {
                    jSONArray.put(strM31747b);
                }
            }
            if (jSONArray.length() > 0) {
                note.setAttachTitles(jSONArray.toString());
            }
        }
        note.setEditStatus(3);
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        note.setImgs(imgs);
        if (imgs != null && !imgs.isEmpty()) {
            Iterator<NoteImage> it2 = imgs.iterator();
            while (it2.hasNext()) {
                NoteImage next = it2.next();
                if (!C26117w.m106867s(next.getImgUrl())) {
                    C40302u.m163653k(getApplication()).m163676y(next);
                }
            }
        }
        note.setIsNewNote(noteInfo.isCooperateNote() ? 1 : 0);
        note.setCreateTime(System.currentTimeMillis());
        note.setUserId(AccountManager.m97946E().m97969F().getUid());
        note.setExtension(noteInfo.getExtension());
        Attachment attachment2 = this.f64157u;
        if (attachment2 != null) {
            note.setTransInfo(C40262a.m163454g(attachment2));
        }
        if (noteInfo.getEditorData() != null) {
            noteInfo.getEditorData().setId(string);
            note.setEditorId(string);
            note.setEditorData(noteInfo.getEditorData());
            note.setIsRtf(1);
        }
        C17337i.m67293t(getApplication()).m67295F(note);
        return note;
    }

    /* renamed from: Z */
    public MediatorLiveData<TData<String>> m69826Z(NoteBook selNoteBook) {
        int size;
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        TData<String> tData = new TData<>();
        int i11 = 0;
        while (true) {
            if (i11 < this.f64139c.size()) {
                NoteBook noteBook = this.f64139c.get(i11);
                if ((noteBook instanceof NoteBook) && noteBook.getCid().equals(selNoteBook.getCid())) {
                    this.f64139c.remove(i11);
                    break;
                }
                i11++;
            } else {
                if (this.f64145i > 0) {
                    if (this.f64143g != C10883e.f36826J) {
                        size = this.f64139c.size();
                    } else {
                        ArrayList<NoteBook> arrayList = this.f64139c;
                        if (arrayList == null || arrayList.isEmpty()) {
                            size = 0;
                        } else {
                            Iterator<NoteBook> it = this.f64139c.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                if (it.next() instanceof NoteBook) {
                                    i12++;
                                }
                            }
                            size = i12;
                        }
                    }
                    if (size >= this.f64145i) {
                        tData.setResult(0);
                        tData.setErrorMsg("最多只能加" + this.f64145i + "个，不能再加了哦！");
                        mediatorLiveData.postValue(tData);
                        return mediatorLiveData;
                    }
                }
                if (this.f64154r) {
                    this.f64139c.clear();
                }
                this.f64139c.add(selNoteBook);
            }
        }
        tData.setResult(1);
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: a0 */
    public void m69827a0(Attachment attachment) {
        this.f64157u = attachment;
    }

    /* renamed from: b0 */
    public void m69828b0(boolean batchEdit) {
        this.f64149m = batchEdit;
    }

    /* renamed from: c0 */
    public void m69829c0(boolean choiceModel) {
        this.f64138b = choiceModel;
    }

    public void clear() {
        this.f64142f.clear();
    }

    /* renamed from: d0 */
    public void m69830d0(String classId) {
        this.f64147k = classId;
    }

    /* renamed from: f0 */
    public void m69831f0(String courseId) {
        this.f64148l = courseId;
    }

    /* renamed from: g0 */
    public void m69832g0(int from) {
        this.f64143g = from;
    }

    /* renamed from: i0 */
    public void m69834i0(int limitCount) {
        this.f64145i = limitCount;
    }

    /* renamed from: j0 */
    public void m69835j0(ArrayList<NoteBook> listSelected) {
        this.f64139c = listSelected;
    }

    /* renamed from: k0 */
    public void m69836k0(int mMaxW) {
        this.f64144h = mMaxW;
    }

    /* renamed from: m0 */
    public void m69837m0(boolean move) {
        this.f64152p = move;
    }

    /* renamed from: n0 */
    public void m69838n0(ArrayList<NoteBook> moveNoteBooks) {
        this.f64141e = moveNoteBooks;
    }

    /* renamed from: o0 */
    public void m69839o0(ArrayList<Note> moveNotes) {
        this.f64140d = moveNotes;
    }

    /* renamed from: p */
    public LiveData<Boolean> m69840p() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList<NoteBook> arrayList = this.f64139c;
        if (arrayList == null || arrayList.isEmpty()) {
            mediatorLiveData.setValue(Boolean.FALSE);
            return mediatorLiveData;
        }
        ArrayList<NoteBook> arrayList2 = this.f64141e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            mediatorLiveData.setValue(Boolean.TRUE);
            return mediatorLiveData;
        }
        C40496a.m164886b().mo31222a(new C17861i()).mo31205b(new C17860h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: p0 */
    public void m69841p0(NoteBook mNoteBook) {
        this.f64137a = mNoteBook;
    }

    /* renamed from: q */
    public void m69842q() {
        this.f64139c.clear();
    }

    /* renamed from: q0 */
    public void m69843q0(boolean noteBookSelect) {
        this.f64153q = noteBookSelect;
    }

    /* renamed from: r */
    public NoteBook m69844r(NoteBook noteBook, NoteBook parent) {
        NoteBook noteBook2 = new NoteBook();
        noteBook2.setName(noteBook.getName());
        noteBook2.setAuthorName(noteBook.getAuthorName());
        noteBook2.setLogo(noteBook.getLogo());
        noteBook2.setGroupInfos(noteBook.getGroupInfos());
        noteBook2.setParent(parent);
        noteBook2.setNumCount(noteBook.getNumCount());
        noteBook2.setVersion(noteBook.getVersion());
        noteBook2.setTop(noteBook.getTop());
        noteBook2.setCategory(noteBook.getCategory());
        noteBook2.setTag(noteBook.getTag());
        noteBook2.setSort(noteBook.getSort());
        noteBook2.setCid(noteBook.getCid());
        noteBook2.setPcid(parent == null ? "" : parent.getCid());
        noteBook2.setCreaterName(noteBook.getCreaterName());
        noteBook2.setCreaterPuid(noteBook.getCreaterPuid());
        noteBook2.setCreaterPic(noteBook.getCreaterPic());
        noteBook2.setCircleGroupIds(noteBook.getCircleGroupIds());
        noteBook2.setFriendsGroupIds(noteBook.getFriendsGroupIds());
        noteBook2.setIntroduce(noteBook.getIntroduce());
        noteBook2.setEditStatus(noteBook.getEditStatus());
        noteBook2.setOpenedState(noteBook.getOpenedState());
        noteBook2.setUpdateTime(noteBook.getUpdateTime());
        noteBook2.setCreateTime(noteBook.getCreateTime());
        noteBook2.setDeptIds(noteBook.getDeptIds());
        noteBook2.setPraiseCount(noteBook.getPraiseCount());
        noteBook2.setReadCount(noteBook.getReadCount());
        noteBook2.setReplyCount(noteBook.getReplyCount());
        noteBook2.setS_praisecount(noteBook.getS_praisecount());
        noteBook2.setS_readcount(noteBook.getS_readcount());
        noteBook2.setS_replycount(noteBook.getS_replycount());
        noteBook2.setDeleted(noteBook.getDeleted());
        noteBook2.setIsPraise(noteBook.getIsPraise());
        noteBook2.setDisplayable(noteBook.getDisplayable());
        return noteBook2;
    }

    /* renamed from: r0 */
    public void m69845r0(int noteBookType) {
        this.f64146j = noteBookType;
    }

    /* renamed from: s */
    public ArrayList<NoteBook> m69846s(List<HeJiData> list, int level) {
        ArrayList<NoteBook> arrayListM69846s;
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        for (HeJiData heJiData : list) {
            if (heJiData.getType() == 1 && heJiData.getNotebook() != null) {
                heJiData.getNotebook().setHejiLevel(level);
                arrayList.add(heJiData.getNotebook());
                ArrayList<HeJiData> childList = heJiData.getNotebook().getChildList();
                if (childList != null && !childList.isEmpty() && (arrayListM69846s = m69846s(childList, level + 1)) != null && !arrayListM69846s.isEmpty()) {
                    arrayList.addAll(arrayListM69846s);
                }
            } else if (heJiData.getType() == 2) {
                heJiData.getNote();
            }
        }
        return arrayList;
    }

    /* renamed from: s0 */
    public void m69847s0(NoteInfo noteInfo) {
        this.f64155s = noteInfo;
    }

    /* renamed from: t */
    public String m69848t() {
        return this.f64147k;
    }

    /* renamed from: t0 */
    public void m69849t0(boolean onlyCanSelectOne) {
        this.f64154r = onlyCanSelectOne;
    }

    /* renamed from: u */
    public String m69850u() {
        return this.f64148l;
    }

    /* renamed from: u0 */
    public void m69851u0(boolean save) {
        this.f64158v = save;
    }

    /* renamed from: v */
    public int m69852v() {
        return this.f64143g;
    }

    /* renamed from: v0 */
    public void m69853v0(boolean searchModel) {
        this.f64150n = searchModel;
    }

    /* renamed from: w */
    public int m69854w() {
        return this.f64145i;
    }

    /* renamed from: w0 */
    public void m69855w0(Topic topic) {
        this.f64156t = topic;
    }

    /* renamed from: x */
    public ArrayList<NoteBook> m69856x() {
        return this.f64139c;
    }

    /* renamed from: y */
    public int m69858y() {
        return this.f64144h;
    }

    /* renamed from: z */
    public NoteBook m69860z() {
        return this.f64137a;
    }

    public MoveNoteToHeJiListViewModel(@NonNull Application application) {
        super(application);
        this.f64139c = new ArrayList<>();
        this.f64140d = new ArrayList<>();
        this.f64141e = new ArrayList<>();
        this.f64142f = new ArrayList<>();
        this.f64151o = false;
        this.f64144h = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
    }

    /* renamed from: P */
    public boolean m69818P() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: h0 */
    public void m69833h0(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof Note) {
                    this.f64140d.add((Note) next);
                }
            }
        }
    }

    /* renamed from: x0 */
    public void m69857x0() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: y0 */
    public void m69859y0() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: z0 */
    public LiveData<TData<String>> m69861z0(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }
}
