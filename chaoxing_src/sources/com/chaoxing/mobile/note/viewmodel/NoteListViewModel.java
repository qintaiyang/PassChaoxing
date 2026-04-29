package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.network.Status;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.NoteListData;
import com.chaoxing.mobile.note.bean.NoteRecyclebinResouceCount;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17369k;
import com.chaoxing.mobile.note.manager.C17371m;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.webapp.bean.NoteInfoExecutor;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32625w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35167g;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32823d;
import p548ek.C32825f;
import p548ek.C32826g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListViewModel extends AndroidViewModel {

    /* renamed from: v */
    public static final String f67883v = "-2";

    /* renamed from: w */
    public static final String f67884w = "-3";

    /* renamed from: x */
    public static final String f67885x = "-4";

    /* renamed from: y */
    public static final String f67886y = "-5";

    /* renamed from: a */
    public List<NoteInfo> f67887a;

    /* renamed from: b */
    public List<NoteBook> f67888b;

    /* renamed from: c */
    public NoteBook f67889c;

    /* renamed from: d */
    public String f67890d;

    /* renamed from: e */
    public boolean f67891e;

    /* renamed from: f */
    public ArrayList<Parcelable> f67892f;

    /* renamed from: g */
    public ArrayList<Parcelable> f67893g;

    /* renamed from: h */
    public MediatorLiveData<ArrayList<Parcelable>> f67894h;

    /* renamed from: i */
    public int f67895i;

    /* renamed from: j */
    public int f67896j;

    /* renamed from: k */
    public int f67897k;

    /* renamed from: l */
    public int f67898l;

    /* renamed from: m */
    public String f67899m;

    /* renamed from: n */
    public String f67900n;

    /* renamed from: o */
    public boolean f67901o;

    /* renamed from: p */
    public boolean f67902p;

    /* renamed from: q */
    public boolean f67903q;

    /* renamed from: r */
    public boolean f67904r;

    /* renamed from: s */
    public boolean f67905s;

    /* renamed from: t */
    public C17386t f67906t;

    /* renamed from: u */
    public boolean f67907u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$a */
    public class C18654a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67908a;

        public C18654a(final MediatorLiveData val$liveData) {
            this.f67908a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67908a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$a0 */
    public class C18655a0 implements Observer<C32518b<TShareNoteDataList>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f67910a;

        /* renamed from: b */
        public final /* synthetic */ List f67911b;

        public C18655a0(final LiveData val$responseLiveData, final List val$list) {
            this.f67910a = val$responseLiveData;
            this.f67911b = val$list;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TShareNoteDataList> tShareNoteDataListApiResponse) {
            if (!tShareNoteDataListApiResponse.m132375f()) {
                NoteListViewModel.this.f67894h.removeSource(this.f67910a);
                TShareNoteDataList tShareNoteDataList = tShareNoteDataListApiResponse.f125855c;
                if (tShareNoteDataList != null && tShareNoteDataList.getResult() == 1) {
                    List<NoteInfo> list = tShareNoteDataList.getData().getList();
                    NoteListViewModel.this.f67887a.clear();
                    if (list != null) {
                        NoteListViewModel.this.f67887a.addAll(list);
                    }
                    if (!this.f67911b.isEmpty()) {
                        NoteListViewModel.this.m73743C1(this.f67911b);
                    }
                }
                if (NoteListViewModel.this.f67894h != null) {
                    NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$b */
    public class C18656b implements InterfaceC40498c<Boolean> {
        public C18656b() {
        }

        /* renamed from: a */
        public Boolean m73846a() {
            String cid;
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z11 = true;
            if (NoteListViewModel.this.f67893g == null || NoteListViewModel.this.f67893g.isEmpty()) {
                C17334f c17334fM67173u = C17334f.m67173u(NoteListViewModel.this.getApplication());
                String cid2 = "";
                if (NoteListViewModel.this.f67889c == null) {
                    cid = "";
                } else {
                    cid = NoteListViewModel.this.f67889c.getCid();
                }
                if (c17334fM67173u.m67181H(cid) <= 0) {
                    C17334f c17334fM67173u2 = C17334f.m67173u(NoteListViewModel.this.getApplication());
                    if (NoteListViewModel.this.f67889c != null) {
                        cid2 = NoteListViewModel.this.f67889c.getCid();
                    }
                    if (c17334fM67173u2.m67179F(cid2) <= 0) {
                        z11 = false;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73846a = m73846a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73846a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$b0 */
    public class C18657b0 implements Observer<C32518b<TDataList<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f67914a;

        /* renamed from: b */
        public final /* synthetic */ List f67915b;

        public C18657b0(final LiveData val$responseLiveData, final List val$list) {
            this.f67914a = val$responseLiveData;
            this.f67915b = val$list;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NoteBook>> apiResponse) {
            if (!apiResponse.m132375f()) {
                NoteListViewModel.this.f67894h.removeSource(this.f67914a);
                TDataList<NoteBook> tDataList = apiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    List<NoteBook> list = tDataList.getData().getList();
                    NoteListViewModel.this.f67888b.clear();
                    if (NoteListViewModel.this.f67888b != null) {
                        NoteListViewModel.this.f67888b.addAll(list);
                    }
                    if (!this.f67915b.isEmpty()) {
                        NoteListViewModel.this.m73737A1(this.f67915b);
                    }
                }
                if (NoteListViewModel.this.f67894h != null) {
                    NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$c */
    public class C18658c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67917a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67918b;

        public C18658c(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67917a = val$mediatorLiveData;
            this.f67918b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            TData<String> tData;
            if (apiResponse.m132375f()) {
                return;
            }
            this.f67917a.removeSource(this.f67918b);
            if (apiResponse.m132376g() && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                NoteListViewModel.this.m73786U();
                NoteListViewModel.this.f67893g.clear();
            }
            this.f67917a.postValue(apiResponse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$d */
    public class C18659d implements InterfaceC40499d<NoteBook> {
        public C18659d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (noteBook == null || noteBook.getEditStatus() == 2) {
                return;
            }
            NoteListViewModel.this.f67889c = noteBook;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$e */
    public class C18660e implements InterfaceC40498c<NoteBook> {
        public C18660e() {
        }

        /* renamed from: a */
        public NoteBook m73850a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67176C = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67176C(NoteListViewModel.this.f67889c.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67176C;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM73850a = m73850a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM73850a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$f */
    public class C18661f implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67922a;

        public C18661f(final MediatorLiveData val$liveData) {
            this.f67922a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            NoteListViewModel.this.m73752F1(this.f67922a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$g */
    public class C18662g implements InterfaceC40499d<List<Note>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67924a;

        public C18662g(final MediatorLiveData val$liveData) {
            this.f67924a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> notes) {
            MediatorLiveData mediatorLiveData = this.f67924a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(notes);
            }
            NoteListViewModel.this.m73704O1(notes);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$h */
    public class C18663h implements InterfaceC40498c<List<Note>> {
        public C18663h() {
        }

        /* renamed from: a */
        public List<Note> m73853a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM67273x = C17335g.m67238p(NoteListViewModel.this.getApplication()).m67273x();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67273x;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM73853a = m73853a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73853a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$i */
    public class C18664i implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f67927a;

        public C18664i(final List val$list) {
            this.f67927a = val$list;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (Note note : this.f67927a) {
                note.getEditorData();
                note.setIsNormalSave(0);
                C17335g.m67238p(NoteListViewModel.this.getApplication()).m67243F(note);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$j */
    public class C18665j implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67929a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67930b;

        public C18665j(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67929a = val$mediatorLiveData;
            this.f67930b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer integer) {
            if (integer != null && integer.intValue() <= 20 && integer.intValue() > 0) {
                NoteListViewModel.this.m73759I1();
            }
            MediatorLiveData mediatorLiveData = this.f67929a;
            if (mediatorLiveData != null) {
                mediatorLiveData.removeSource(this.f67930b);
                this.f67929a.postValue(integer);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$k */
    public class C18666k implements InterfaceC40499d<NoteListData> {

        /* renamed from: a */
        public final /* synthetic */ long f67932a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f67933b;

        public C18666k(final long val$time, final MutableLiveData val$liveData) {
            this.f67932a = val$time;
            this.f67933b = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteListData noteListData) {
            C6335d.m22919d().mo22909i("mObjList", "------time44444444-------" + (System.currentTimeMillis() - this.f67932a));
            NoteListViewModel.this.f67907u = false;
            if (noteListData == null) {
                noteListData = new NoteListData();
            }
            List<NoteInfo> noteList = noteListData.getNoteList();
            List<NoteInfo> list_Draft = noteListData.getList_Draft();
            List<NoteBook> list_notebook = noteListData.getList_notebook();
            NoteListViewModel.this.f67893g.clear();
            if (list_notebook != null && !list_notebook.isEmpty()) {
                NoteListViewModel.this.f67893g.addAll(list_notebook);
                NoteListViewModel.this.m73791W0();
                NoteListViewModel.this.m73781R0();
                NoteListViewModel.this.m73787U0(list_notebook);
                NoteListViewModel.this.m73785T0(list_notebook);
            }
            if (noteList != null && !noteList.isEmpty()) {
                NoteListViewModel.this.f67893g.addAll(noteList);
                NoteListViewModel.this.m73793X0(noteList);
            } else if (list_Draft != null && !list_Draft.isEmpty()) {
                NoteListViewModel.this.f67893g.addAll(list_Draft);
            }
            if (NoteListViewModel.this.f67889c == null || (!TextUtils.equals(NoteListViewModel.this.f67889c.getCid(), "-2") && !TextUtils.equals(NoteListViewModel.this.f67889c.getCid(), "-3") && !TextUtils.equals(NoteListViewModel.this.f67889c.getCid(), "-4") && !TextUtils.equals(NoteListViewModel.this.f67889c.getCid(), NoteListViewModel.f67886y))) {
                NoteListViewModel.this.m73701G1();
            }
            if (NoteListViewModel.this.f67894h != null) {
                NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
            }
            MutableLiveData mutableLiveData = this.f67933b;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(noteListData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$l */
    public class C18667l implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67935a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67936b;

        /* renamed from: c */
        public final /* synthetic */ NoteBook f67937c;

        public C18667l(final MediatorLiveData val$liveData, final MediatorLiveData val$mediatorLiveData, final NoteBook val$selNoteBook) {
            this.f67935a = val$liveData;
            this.f67936b = val$mediatorLiveData;
            this.f67937c = val$selNoteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            this.f67935a.removeSource(this.f67936b);
            if (aBoolean == null || !aBoolean.booleanValue()) {
                this.f67935a.postValue(NoteListViewModel.this.m73747E(this.f67937c));
            } else {
                TData tData = new TData();
                tData.setErrorMsg("包含子文件夹，暂不支持移入");
                this.f67935a.postValue(tData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$m */
    public class C18668m implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67939a;

        public C18668m(final MediatorLiveData val$liveData) {
            this.f67939a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67939a;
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
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$n */
    public class C18669n implements InterfaceC40498c<Boolean> {
        public C18669n() {
        }

        /* renamed from: a */
        public Boolean m73858a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteListViewModel.this.f67892f != null && !NoteListViewModel.this.f67892f.isEmpty()) {
                Iterator it = NoteListViewModel.this.f67892f.iterator();
                while (it.hasNext()) {
                    Parcelable parcelable = (Parcelable) it.next();
                    if (parcelable instanceof NoteBook) {
                        NoteBook noteBook = (NoteBook) parcelable;
                        z11 = false;
                        if (noteBook.getCategory() == 5 || C17334f.m67173u(NoteListViewModel.this.getApplication()).m67192U(noteBook.getCid())) {
                            break;
                        }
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
            Boolean boolM73858a = m73858a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73858a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$o */
    public class C18670o implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67942a;

        public C18670o(final MediatorLiveData val$liveData) {
            this.f67942a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean o11) {
            if (o11 != null) {
                if (o11.booleanValue()) {
                    C17373o.m67576n(NoteListViewModel.this.getApplication()).m67591w();
                }
                MediatorLiveData mediatorLiveData = this.f67942a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(o11);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f67942a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$p */
    public class C18671p implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67944a;

        public C18671p(final NoteBook val$hejiChildNoteBook) {
            this.f67944a = val$hejiChildNoteBook;
        }

        /* renamed from: a */
        public Boolean m73860a() throws InterruptedException {
            NoteBook noteBookM67176C;
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f67944a;
            if (noteBook == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = NoteListViewModel.this.f67892f.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof Note) {
                    Note note = (Note) parcelable;
                    arrayList.add(note);
                    String notebookCid = note.getNotebookCid();
                    if (!C26117w.m106867s(notebookCid) && !arrayList2.contains(notebookCid)) {
                        arrayList2.add(notebookCid);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!C26117w.m106867s(str) && (noteBookM67176C = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67176C(str)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(NoteListViewModel.this.getApplication()).m67208i0(noteBookM67176C);
                    }
                }
                C17337i.m67293t(NoteListViewModel.this.getApplication()).m67303N(arrayList, noteBook.getCid());
            }
            Boolean bool2 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73860a = m73860a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73860a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$q */
    public class C18672q implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67946a;

        public C18672q(final MediatorLiveData val$liveData) {
            this.f67946a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67946a;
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
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$r */
    public class C18673r implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67948a;

        public C18673r(final NoteBook val$noteBook) {
            this.f67948a = val$noteBook;
        }

        /* renamed from: a */
        public Boolean m73862a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBook = this.f67948a;
            noteBook.setTop(1 - noteBook.getTop());
            Boolean boolValueOf = Boolean.valueOf(NoteListViewModel.this.f67906t.m67729E(this.f67948a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73862a = m73862a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73862a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$s */
    public class C18674s implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67950a;

        public C18674s(final MediatorLiveData val$liveData) {
            this.f67950a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f67950a;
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
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$t */
    public class C18675t implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f67952a;

        public C18675t(final Note val$note) {
            this.f67952a = val$note;
        }

        /* renamed from: a */
        public Boolean m73864a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note note = this.f67952a;
            int i11 = 1;
            if (note.getTop() == 1) {
                i11 = 0;
            }
            note.setTop(i11);
            boolean zM73701G1 = NoteListViewModel.this.m73701G1();
            if (!zM73701G1) {
                C17337i.m67293t(NoteListViewModel.this.getApplication()).m67311V(this.f67952a, false);
            }
            Boolean boolValueOf = Boolean.valueOf(zM73701G1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73864a = m73864a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73864a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$u */
    public class C18676u implements InterfaceC40498c<NoteListData> {

        /* renamed from: a */
        public final /* synthetic */ long f67954a;

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public NoteListData m73865a() throws SQLiteException {
            List listM67332s;
            List listM67215m;
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<NoteBook> listM67183J = null;
            if (TextUtils.isEmpty(NoteListViewModel.this.f67890d)) {
                if (NoteListViewModel.this.f67889c == null) {
                    listM67183J = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67183J();
                    NoteListViewModel.this.m73770M1(listM67183J);
                    listM67332s = C17337i.m67293t(NoteListViewModel.this.getApplication()).m67332s();
                } else if (NoteListViewModel.this.m73758I0()) {
                    listM67332s = NoteListViewModel.this.f67895i == C10883e.f36870n0 ? C17335g.m67238p(NoteListViewModel.this.getApplication()).m67265o() : C17335g.m67238p(NoteListViewModel.this.getApplication()).m67266q(5);
                    if (!TextUtils.isEmpty(C23913a.m97494i0()) && listM67332s != null && !listM67332s.isEmpty()) {
                        Iterator<Note> it = listM67332s.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Note next = it.next();
                            if (TextUtils.equals(next.getCid(), C23913a.m97494i0())) {
                                listM67332s.remove(next);
                                break;
                            }
                        }
                    }
                } else if (NoteListViewModel.this.m73761J0()) {
                    listM67215m = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67215m("");
                    List list = listM67183J;
                    listM67183J = listM67215m;
                    listM67332s = list;
                } else {
                    listM67183J = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67228v(NoteListViewModel.this.f67889c.getCid());
                    for (NoteBook noteBook : listM67183J) {
                        if (noteBook.isChangChildState(NoteListViewModel.this.f67889c)) {
                            noteBook.setOpenedState(NoteListViewModel.this.f67889c.getOpenedState());
                            noteBook.setFriendsGroupIds(NoteListViewModel.this.f67889c.getFriendsGroupIds());
                            noteBook.setCircleGroupIds(NoteListViewModel.this.f67889c.getCircleGroupIds());
                            noteBook.setDeptIds(NoteListViewModel.this.f67889c.getDeptIds());
                            noteBook.setTag(NoteListViewModel.this.f67889c.getTag());
                            noteBook.setUsersGroupId(NoteListViewModel.this.f67889c.getUsersGroupId());
                            noteBook.setIntroduce(NoteListViewModel.this.f67889c.getIntroduce());
                            noteBook.setOperable(NoteListViewModel.this.f67889c.getOperable());
                            noteBook.setDisplayable(NoteListViewModel.this.f67889c.getDisplayable());
                            if (NoteListViewModel.this.f67889c.getCategory() == 5) {
                                noteBook.setCategory(6);
                            } else if (noteBook.getCategory() != 5) {
                                noteBook.setCategory(NoteListViewModel.this.f67889c.getCategory());
                            }
                            C17334f.m67173u(NoteListViewModel.this.getApplication()).m67206h0(noteBook);
                        }
                    }
                    listM67332s = C17337i.m67293t(NoteListViewModel.this.getApplication()).m67336x(NoteListViewModel.this.f67889c.getCid());
                }
            } else if (NoteListViewModel.this.m73758I0()) {
                NoteListViewModel noteListViewModel = NoteListViewModel.this;
                listM67332s = noteListViewModel.m73804d1(noteListViewModel.getApplication(), NoteListViewModel.this.f67890d, NoteListViewModel.this.f67895i);
                if (!TextUtils.isEmpty(C23913a.m97494i0()) && listM67332s != null && !listM67332s.isEmpty()) {
                    Iterator<Note> it2 = listM67332s.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Note next2 = it2.next();
                        if (TextUtils.equals(next2.getCid(), C23913a.m97494i0())) {
                            listM67332s.remove(next2);
                            break;
                        }
                    }
                }
            } else {
                if (NoteListViewModel.this.m73761J0()) {
                    listM67215m = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67215m(NoteListViewModel.this.f67890d);
                } else {
                    NoteListViewModel noteListViewModel2 = NoteListViewModel.this;
                    listM67215m = noteListViewModel2.m73807f1(noteListViewModel2.f67890d, NoteListViewModel.this.f67889c);
                    if (NoteListViewModel.this.f67889c != null) {
                        List<NoteBook> listM67193V = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67193V(NoteListViewModel.this.f67889c.getCid(), false);
                        if (listM67193V == null) {
                            listM67193V = new ArrayList<>();
                        }
                        listM67193V.add(NoteListViewModel.this.f67889c);
                        if (!listM67193V.isEmpty()) {
                            for (NoteBook noteBook2 : listM67193V) {
                                NoteListViewModel noteListViewModel3 = NoteListViewModel.this;
                                List<Note> listM73805e1 = noteListViewModel3.m73805e1(noteListViewModel3.getApplication(), NoteListViewModel.this.f67890d, noteBook2);
                                if (listM73805e1 != null && !listM73805e1.isEmpty()) {
                                    if (listM67183J == null) {
                                        listM67183J = new ArrayList();
                                    }
                                    listM67183J.addAll(listM73805e1);
                                }
                            }
                        }
                    } else {
                        NoteListViewModel noteListViewModel4 = NoteListViewModel.this;
                        listM67183J = noteListViewModel4.m73805e1(noteListViewModel4.getApplication(), NoteListViewModel.this.f67890d, null);
                    }
                }
                List list2 = listM67183J;
                listM67183J = listM67215m;
                listM67332s = list2;
            }
            if (!NoteListViewModel.this.f67903q && NoteListViewModel.this.f67889c == null) {
                if (NoteListViewModel.this.f67891e) {
                    i11 = 0;
                } else {
                    NoteBook noteBook3 = new NoteBook();
                    noteBook3.setName(NoteListViewModel.this.getApplication().getString(C8207R.string.comment_draftbox));
                    noteBook3.setOpenedState(0);
                    noteBook3.setCid("-2");
                    if (listM67183J == null) {
                        listM67183J = new ArrayList();
                    }
                    listM67183J.add(0, noteBook3);
                    NoteBook noteBook4 = new NoteBook();
                    noteBook4.setName(NoteListViewModel.this.getApplication().getString(C8207R.string.comment_rubish));
                    noteBook4.setOpenedState(0);
                    noteBook4.setCid("-3");
                    listM67183J.add(1, noteBook4);
                    i11 = 2;
                }
                if (NoteListViewModel.this.f67905s) {
                    NoteBook noteBook5 = new NoteBook();
                    noteBook5.setName(NoteListViewModel.this.getApplication().getString(C8207R.string.comment_cooperate_note));
                    noteBook5.setOpenedState(0);
                    noteBook5.setCid("-4");
                    listM67183J.add(i11, noteBook5);
                    i11++;
                }
                if (NoteListViewModel.this.f67904r) {
                    NoteBook noteBook6 = new NoteBook();
                    noteBook6.setName(NoteListViewModel.this.getApplication().getString(C8207R.string.comment_note_subject_lib));
                    noteBook6.setOpenedState(0);
                    noteBook6.setCid(NoteListViewModel.f67886y);
                    listM67183J.add(i11, noteBook6);
                }
            }
            C6335d.m22919d().mo22909i("mObjList", "------time111111-------" + (System.currentTimeMillis() - this.f67954a));
            if (listM67332s != null && !listM67332s.isEmpty()) {
                arrayList2.clear();
                if (NoteListViewModel.this.f67889c == null || !TextUtils.equals(NoteListViewModel.this.f67889c.getCid(), "-2")) {
                    NoteListViewModel noteListViewModel5 = NoteListViewModel.this;
                    arrayList2.addAll(noteListViewModel5.m73765L(noteListViewModel5.f67891e, listM67332s));
                } else {
                    NoteListViewModel noteListViewModel6 = NoteListViewModel.this;
                    arrayList.addAll(noteListViewModel6.m73765L(noteListViewModel6.f67891e, listM67332s));
                }
            }
            C6335d.m22919d().mo22909i("mObjList", "------time222222-------" + (System.currentTimeMillis() - this.f67954a));
            if (listM67183J != null && !listM67183J.isEmpty()) {
                for (int size = listM67183J.size() - 1; size >= 0; size--) {
                    NoteBook noteBook7 = (NoteBook) listM67183J.get(size);
                    if (noteBook7.getCategory() == 5) {
                        if (!NoteListViewModel.this.f67904r) {
                            listM67183J.remove(noteBook7);
                        } else if (TextUtils.equals(noteBook7.getCid(), "-2") && !TextUtils.equals(noteBook7.getCid(), "-3") && !TextUtils.equals(noteBook7.getCid(), "-4") && !TextUtils.equals(noteBook7.getCid(), NoteListViewModel.f67886y)) {
                            noteBook7.setNumCount(C17369k.m67541c().m67543b(noteBook7.getCid()));
                        }
                    } else if (noteBook7.getCategory() == 6) {
                        listM67183J.remove(noteBook7);
                    } else if (TextUtils.equals(noteBook7.getCid(), "-2")) {
                    }
                }
            }
            NoteListData noteListData = new NoteListData();
            NoteListViewModel.this.m73743C1(arrayList2);
            C6335d.m22919d().mo22909i("mObjList", "------time3333333-------" + (System.currentTimeMillis() - this.f67954a));
            noteListData.setNoteList(arrayList2);
            noteListData.setList_Draft(arrayList);
            NoteListViewModel.this.m73737A1(listM67183J);
            noteListData.setList_notebook(listM67183J);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteListData;
        }

        public C18676u(final long val$time) {
            this.f67954a = val$time;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteListData doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListData noteListDataM73865a = m73865a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteListDataM73865a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$v */
    public class C18677v implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f67956a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f67957b;

        public C18677v(final String val$kw, final MutableLiveData val$liveData) {
            this.f67956a = val$kw;
            this.f67957b = val$liveData;
        }

        /* renamed from: a */
        public Void m73866a() {
            List<NoteBook> listM73807f1;
            List<Note> listM73805e1;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f67956a)) {
                NoteListViewModel noteListViewModel = NoteListViewModel.this;
                listM73807f1 = noteListViewModel.m73807f1(this.f67956a, noteListViewModel.f67889c);
                NoteListViewModel noteListViewModel2 = NoteListViewModel.this;
                listM73805e1 = noteListViewModel2.m73805e1(noteListViewModel2.getApplication(), this.f67956a, null);
            } else {
                listM73807f1 = null;
                listM73805e1 = null;
            }
            if (listM73805e1 != null && !listM73805e1.isEmpty()) {
                arrayList.clear();
                arrayList.addAll(NoteListViewModel.this.m73768M(true, listM73805e1));
            }
            if (listM73807f1 != null && !listM73807f1.isEmpty()) {
                for (int size = listM73807f1.size() - 1; size >= 0; size--) {
                    NoteBook noteBook = listM73807f1.get(size);
                    if (noteBook.getCategory() != 5 && noteBook.getCategory() != 6) {
                        if (!TextUtils.equals(noteBook.getCid(), "-2") && !TextUtils.equals(noteBook.getCid(), "-3") && !TextUtils.equals(noteBook.getCid(), "-4")) {
                            noteBook.setNumCount(C17369k.m67541c().m67543b(noteBook.getCid()));
                        }
                    } else {
                        listM73807f1.remove(noteBook);
                    }
                }
            }
            NoteListData noteListData = new NoteListData();
            NoteListViewModel.this.m73743C1(arrayList);
            noteListData.setNoteList(arrayList);
            noteListData.setList_notebook(listM73807f1);
            this.f67957b.postValue(noteListData);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM73866a = m73866a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM73866a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$w */
    public class C18678w implements Observer<C32518b<TData<NoteRecyclebinResouceCount>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f67959a;

        public C18678w(final LiveData val$responseData) {
            this.f67959a = val$responseData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteRecyclebinResouceCount>> tDataApiResponse) {
            TData<NoteRecyclebinResouceCount> tData;
            if (!tDataApiResponse.m132375f()) {
                NoteListViewModel.this.f67894h.removeSource(this.f67959a);
                if (tDataApiResponse.f125853a == Status.SUCCESS && (tData = tDataApiResponse.f125855c) != null) {
                    NoteRecyclebinResouceCount data = tData.getData();
                    if (NoteListViewModel.this.f67893g != null && !NoteListViewModel.this.f67893g.isEmpty() && data != null) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= NoteListViewModel.this.f67893g.size()) {
                                break;
                            }
                            Parcelable parcelable = (Parcelable) NoteListViewModel.this.f67893g.get(i11);
                            if (!(parcelable instanceof NoteBook)) {
                                break;
                            }
                            NoteBook noteBook = (NoteBook) parcelable;
                            if (TextUtils.equals(noteBook.getCid(), "-3")) {
                                noteBook.setNumCount(data.getCount());
                                break;
                            }
                            i11++;
                        }
                        NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$x */
    public class C18679x implements Observer<C32518b<TData<Integer>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f67961a;

        public C18679x(final LiveData val$responseData) {
            this.f67961a = val$responseData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Integer>> tDataApiResponse) {
            TData<Integer> tData;
            if (!tDataApiResponse.m132375f()) {
                NoteListViewModel.this.f67894h.removeSource(this.f67961a);
                if (tDataApiResponse.f125853a == Status.SUCCESS && (tData = tDataApiResponse.f125855c) != null) {
                    Integer data = tData.getData();
                    if (NoteListViewModel.this.f67893g != null && !NoteListViewModel.this.f67893g.isEmpty() && data != null && data.intValue() > 0) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= NoteListViewModel.this.f67893g.size()) {
                                break;
                            }
                            Parcelable parcelable = (Parcelable) NoteListViewModel.this.f67893g.get(i11);
                            if (!(parcelable instanceof NoteBook)) {
                                break;
                            }
                            NoteBook noteBook = (NoteBook) parcelable;
                            if (TextUtils.equals(noteBook.getCid(), "-4")) {
                                noteBook.setNumCount(data.intValue());
                                break;
                            }
                            i11++;
                        }
                        NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$y */
    public class C18680y implements InterfaceC40499d<List<NoteBook>> {
        public C18680y() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteBook> bookList) {
            if (NoteListViewModel.this.f67894h != null) {
                NoteListViewModel.this.f67894h.postValue(NoteListViewModel.this.f67893g);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListViewModel$z */
    public class C18681z implements InterfaceC40498c<List<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ List f67964a;

        public C18681z(final List val$list_notebook) {
            this.f67964a = val$list_notebook;
        }

        /* renamed from: a */
        public List<NoteBook> m73870a() throws SQLiteException {
            int iM67269t;
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f67964a;
            if (list != null && !list.isEmpty()) {
                for (NoteBook noteBook : this.f67964a) {
                    if (TextUtils.equals(noteBook.getCid(), "-2")) {
                        if (NoteListViewModel.this.f67895i == C10883e.f36870n0) {
                            iM67269t = C17335g.m67238p(NoteListViewModel.this.getApplication()).m67274y(5);
                        } else {
                            iM67269t = C17335g.m67238p(NoteListViewModel.this.getApplication()).m67269t(5);
                        }
                        if (!TextUtils.isEmpty(C23913a.m97494i0()) && iM67269t > 0) {
                            iM67269t--;
                        }
                        noteBook.setNumCount(iM67269t);
                    } else if (!TextUtils.equals(noteBook.getCid(), "-3") && !TextUtils.equals(noteBook.getCid(), "-4")) {
                        if (TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
                            noteBook.setNumCount(C17334f.m67173u(NoteListViewModel.this.getApplication()).m67217n());
                        } else {
                            int iM67227t = C17334f.m67173u(NoteListViewModel.this.getApplication()).m67227t(noteBook);
                            noteBook.setNumCount(iM67227t);
                            C17369k.m67541c().m67544d(noteBook.getCid(), iM67227t);
                        }
                    }
                }
            }
            List<NoteBook> list2 = this.f67964a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteBook> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteBook> listM73870a = m73870a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73870a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G1 */
    public boolean m73701G1() {
        if (this.f67893g.isEmpty() || !this.f67906t.m67727C()) {
            return false;
        }
        C17373o.m67576n(getApplication()).m67592x();
        return true;
    }

    /* renamed from: K */
    public static NoteInfoExecutor m73703K(Note note) {
        NoteInfoExecutor noteInfoExecutor = new NoteInfoExecutor();
        noteInfoExecutor.setCid(note.getCid());
        noteInfoExecutor.setNotebookCid(note.getNotebookCid());
        noteInfoExecutor.setHejiCid(note.getHejiCid());
        noteInfoExecutor.setTitle(note.getTitle());
        noteInfoExecutor.setContent(note.getContent());
        noteInfoExecutor.setCreateTime(note.getCreateTime());
        noteInfoExecutor.setUpdateTime(note.getUpdateTime());
        noteInfoExecutor.setImgsStr(note.getImgsStr());
        noteInfoExecutor.setVersion(note.getVersion());
        noteInfoExecutor.setEditStatus(note.getEditStatus());
        noteInfoExecutor.setTop(note.getTop());
        noteInfoExecutor.setType(note.getType());
        noteInfoExecutor.setImgs(note.getImgs());
        noteInfoExecutor.setAttachment2(note.getAttachment2());
        noteInfoExecutor.setSort(note.getSort());
        noteInfoExecutor.setAttachments(note.getAttachments());
        noteInfoExecutor.setTag(note.getTag());
        noteInfoExecutor.setResourcesType(note.getResourcesType());
        noteInfoExecutor.setResourcesId(note.getResourcesId());
        noteInfoExecutor.setEditorId(note.getEditorId());
        noteInfoExecutor.setIsRtf(note.getIsRtf());
        noteInfoExecutor.setExtension(note.getExtension());
        noteInfoExecutor.setTransInfo(note.getTransInfo());
        noteInfoExecutor.setCategory(note.getCategory());
        noteInfoExecutor.setShareUrl(note.getShareUrl());
        return noteInfoExecutor;
    }

    /* renamed from: Q */
    private void m73705Q(NoteBook noteBook) {
        ArrayList<Parcelable> arrayList;
        if (noteBook == null || TextUtils.isEmpty(noteBook.getCid()) || (arrayList = this.f67893g) == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f67893g.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof NoteBook) && TextUtils.equals(((NoteBook) next).getCid(), noteBook.getCid())) {
                this.f67893g.remove(next);
                return;
            }
        }
    }

    /* renamed from: S */
    private void m73707S(Note note) {
        ArrayList<Parcelable> arrayList;
        if (note == null || (arrayList = this.f67893g) == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f67893g.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof Note) && TextUtils.equals(((Note) next).getCid(), note.getCid())) {
                this.f67893g.remove(next);
                return;
            }
        }
    }

    /* renamed from: A0 */
    public String m73736A0() {
        NoteBook noteBook = this.f67889c;
        return noteBook != null ? noteBook.getName() : getApplication().getString(C8207R.string.dynamic_my_note);
    }

    /* renamed from: A1 */
    public final void m73737A1(List<NoteBook> list) {
        List<NoteBook> list2;
        if (this.f67903q || list == null || (list2 = this.f67888b) == null || list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f67888b);
        for (NoteBook noteBook : list) {
            int i11 = 0;
            while (true) {
                if (i11 < arrayList.size()) {
                    NoteBook noteBook2 = (NoteBook) arrayList.get(i11);
                    if (TextUtils.equals(noteBook.getCid(), noteBook2.getCid())) {
                        noteBook.setIsPraise(noteBook2.getIsPraise());
                        noteBook.setPraiseCount(noteBook2.getPraiseCount());
                        noteBook.setReplyCount(noteBook2.getReplyCount());
                        noteBook.setReadCount(noteBook2.getReadCount());
                        noteBook.setS_replycount(noteBook2.getS_replycount());
                        noteBook.setS_readcount(noteBook2.getS_readcount());
                        noteBook.setS_praisecount(noteBook2.getS_praisecount());
                        arrayList.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
        }
    }

    /* renamed from: B */
    public LiveData<TData<String>> m73738B(String holderId) {
        int size;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        TData tData = new TData();
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            arrayList.addAll(selectNoteData);
        }
        if (this.f67897k > 0) {
            if (this.f67895i != C10883e.f36826J) {
                size = arrayList.size();
            } else if (arrayList.isEmpty()) {
                size = 0;
            } else {
                Iterator it = arrayList.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    Parcelable parcelable = (Parcelable) it.next();
                    if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                        i11++;
                    }
                }
                size = i11;
            }
            if (size > this.f67897k) {
                tData.setErrorMsg("最多只能加" + this.f67897k + "个，不能再加了哦！");
                tData.setResult(0);
                mediatorLiveData.postValue(tData);
                return mediatorLiveData;
            }
        }
        this.f67892f.clear();
        this.f67892f.addAll(arrayList);
        tData.setResult(1);
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: B0 */
    public int m73739B0() {
        NoteBook noteBook = this.f67889c;
        if (noteBook == null) {
            C35167g.m139726I();
            return 0;
        }
        int i11 = (noteBook == null || noteBook.getOpenedState() <= 0) ? C8207R.drawable.note_detail_title_icon : C8207R.drawable.note_detail_title_public_icon;
        if (TextUtils.equals(this.f67889c.getCid(), "-2")) {
            int i12 = C8207R.drawable.note_draft_title_icon;
            C35167g.m139728K();
            return i12;
        }
        if (TextUtils.equals(this.f67889c.getCid(), "-3")) {
            return C8207R.drawable.note_recycle_title_icon;
        }
        C35167g.m139726I();
        return i11;
    }

    /* renamed from: B1 */
    public void m73740B1(int noteBookType) {
        this.f67898l = noteBookType;
    }

    /* renamed from: C */
    public LiveData<Boolean> m73741C() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18669n()).mo31205b(new C18668m(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: C0 */
    public boolean m73742C0() {
        Iterator<Parcelable> it = this.f67892f.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof NoteBook) && ((NoteBook) next).getCategory() == 5) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C1 */
    public final void m73743C1(List<NoteInfo> list) {
        List<NoteInfo> list2;
        if (this.f67903q || list == null || (list2 = this.f67887a) == null || list2.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f67887a);
        for (NoteInfo noteInfo : list) {
            int i11 = 0;
            while (true) {
                if (i11 < arrayList.size()) {
                    NoteInfo noteInfo2 = (NoteInfo) arrayList.get(i11);
                    if (TextUtils.equals(noteInfo.getCid(), noteInfo2.getCid())) {
                        noteInfo.setIsPraise(noteInfo2.getIsPraise());
                        noteInfo.setPraise_count(noteInfo2.getPraise_count());
                        noteInfo.setReply_count(noteInfo2.getReply_count());
                        noteInfo.setReadCount(noteInfo2.getReadCount());
                        noteInfo.setReadPersonCount(noteInfo2.getReadPersonCount());
                        noteInfo.setS_readcount(noteInfo2.getS_readcount());
                        noteInfo.setS_replycount(noteInfo2.getS_replycount());
                        noteInfo.setS_praisecount(noteInfo2.getS_praisecount());
                        noteInfo.setCanClickReadCount(noteInfo2.getCanClickReadCount());
                        noteInfo.setShowFloor(noteInfo2.getShowFloor());
                        noteInfo.setShowRead(noteInfo2.getShowRead());
                        noteInfo.setShowPraise(noteInfo2.getShowPraise());
                        noteInfo.setShowReplyPart(noteInfo2.getShowReplyPart());
                        noteInfo.setClickPraise(noteInfo2.getClickPraise());
                        noteInfo.setUserAuth(noteInfo2.getUserAuth());
                        noteInfo.setShareUrl(noteInfo2.getShareUrl());
                        arrayList.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
        }
    }

    /* renamed from: D0 */
    public boolean m73745D0() {
        return this.f67901o;
    }

    /* renamed from: D1 */
    public void m73746D1(boolean onlyCanSelectOne) {
        this.f67902p = onlyCanSelectOne;
    }

    /* renamed from: E */
    public TData<String> m73747E(NoteBook selNoteBook) {
        int size;
        TData<String> tData = new TData<>();
        int i11 = 0;
        while (true) {
            if (i11 < this.f67892f.size()) {
                Parcelable parcelable = this.f67892f.get(i11);
                if ((parcelable instanceof NoteBook) && ((NoteBook) parcelable).getCid().equals(selNoteBook.getCid())) {
                    this.f67892f.remove(i11);
                    break;
                }
                i11++;
            } else {
                if (this.f67897k > 0) {
                    if (this.f67895i != C10883e.f36826J) {
                        size = this.f67892f.size();
                    } else {
                        ArrayList<Parcelable> arrayList = this.f67892f;
                        if (arrayList == null || arrayList.isEmpty()) {
                            size = 0;
                        } else {
                            Iterator<Parcelable> it = this.f67892f.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                Parcelable next = it.next();
                                if ((next instanceof Note) || (next instanceof NoteInfo)) {
                                    i12++;
                                }
                            }
                            size = i12;
                        }
                    }
                    if (size >= this.f67897k) {
                        tData.setResult(0);
                        tData.setErrorMsg("最多只能加" + this.f67897k + "个，不能再加了哦！");
                        return tData;
                    }
                }
                if (this.f67902p) {
                    this.f67892f.clear();
                } else if (this.f67895i == C10883e.f36878r0) {
                    m73753G(selNoteBook);
                }
                this.f67892f.add(selNoteBook);
            }
        }
        tData.setResult(1);
        return tData;
    }

    /* renamed from: E0 */
    public boolean m73748E0() {
        return this.f67891e && !this.f67892f.isEmpty();
    }

    /* renamed from: E1 */
    public void m73749E1(boolean searchModel) {
        this.f67903q = searchModel;
    }

    /* renamed from: F */
    public LiveData<C32518b<TData<String>>> m73750F() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM133583a = C32825f.m133578j().m133583a();
        mediatorLiveData.addSource(liveDataM133583a, new C18658c(mediatorLiveData, liveDataM133583a));
        return mediatorLiveData;
    }

    /* renamed from: F0 */
    public boolean m73751F0() {
        return this.f67904r;
    }

    /* renamed from: G */
    public final void m73753G(NoteBook noteBook) {
        if (noteBook == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < this.f67892f.size()) {
            Parcelable parcelable = this.f67892f.get(i11);
            if (parcelable instanceof NoteBook) {
                NoteBook noteBook2 = (NoteBook) parcelable;
                if (TextUtils.equals(noteBook2.getPcid(), noteBook.getCid())) {
                    this.f67892f.remove(i11);
                    i11--;
                    arrayList.add(noteBook2);
                }
            } else if ((parcelable instanceof Note) && TextUtils.equals(((Note) parcelable).getNotebookCid(), noteBook.getCid())) {
                this.f67892f.remove(i11);
                i11--;
            }
            i11++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m73753G((NoteBook) it.next());
        }
    }

    /* renamed from: G0 */
    public boolean m73754G0() {
        return this.f67905s;
    }

    /* renamed from: H */
    public void m73755H() {
        this.f67892f.clear();
    }

    /* renamed from: H0 */
    public boolean m73756H0() {
        return this.f67891e;
    }

    /* renamed from: I0 */
    public boolean m73758I0() {
        NoteBook noteBook = this.f67889c;
        return noteBook != null && TextUtils.equals(noteBook.getCid(), "-2");
    }

    /* renamed from: J0 */
    public boolean m73761J0() {
        NoteBook noteBook = this.f67889c;
        return noteBook != null && TextUtils.equals(noteBook.getCid(), f67886y);
    }

    /* renamed from: J1 */
    public LiveData<Boolean> m73762J1(Note note) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18675t(note)).mo31205b(new C18674s(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: K0 */
    public boolean m73763K0() {
        return this.f67893g.isEmpty();
    }

    /* renamed from: K1 */
    public LiveData<Boolean> m73764K1(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18673r(noteBook)).mo31205b(new C18672q(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: L */
    public final List<NoteInfo> m73765L(boolean choiceModel, List<Note> listNote) {
        if (listNote == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listNote.size(); i11++) {
            Note note = listNote.get(i11);
            if (!choiceModel || note.getVersion() != 0) {
                arrayList.add(m73702I(note));
            }
        }
        return arrayList;
    }

    /* renamed from: L0 */
    public boolean m73766L0() {
        return this.f67907u;
    }

    /* renamed from: L1 */
    public LiveData<List<Note>> m73767L1() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C17371m.m67556j(getApplication()).m67557k(new C18661f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: M */
    public final List<NoteInfo> m73768M(boolean choiceModel, List<Note> listNote) {
        if (listNote == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, NoteBook> mapM67180G = C17334f.m67173u(getApplication()).m67180G(listNote);
        for (int i11 = 0; i11 < listNote.size(); i11++) {
            Note note = listNote.get(i11);
            if (!choiceModel || note.getVersion() != 0) {
                arrayList.add(m73760J(note, mapM67180G.get(note.getNotebookCid())));
            }
        }
        return arrayList;
    }

    /* renamed from: M0 */
    public boolean m73769M0() {
        NoteBook noteBook = this.f67889c;
        return noteBook == null || TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(this.f67889c.getCid());
    }

    /* renamed from: M1 */
    public final void m73770M1(List<NoteBook> listNotebook) {
        if (listNotebook == null || listNotebook.isEmpty() || !m73769M0()) {
            return;
        }
        for (NoteBook noteBook : listNotebook) {
            if (noteBook.getCategory() == 6) {
                noteBook.setCategory(0);
                C17334f.m67173u(getApplication()).m67206h0(noteBook);
            }
        }
    }

    /* renamed from: N */
    public ArrayList<Note> m73771N(List<Note> noteList) {
        return (noteList == null || noteList.isEmpty()) ? new ArrayList<>() : C32825f.m133578j().m133585c(noteList);
    }

    /* renamed from: N0 */
    public boolean m73772N0() {
        return this.f67903q;
    }

    /* renamed from: O */
    public LiveData<Object> m73774O(Note note) {
        new MediatorLiveData();
        m73784T(note);
        EventBus.getDefault().post(new C32625w(note));
        return m73758I0() ? m73802c1(note) : m73799a1(note);
    }

    /* renamed from: O0 */
    public boolean m73775O0() {
        return this.f67892f.isEmpty();
    }

    /* renamed from: P0 */
    public LiveData<Boolean> m73777P0() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList<Parcelable> arrayList = this.f67893g;
        if (arrayList == null || arrayList.isEmpty()) {
            C40496a.m164886b().mo31222a(new C18656b()).mo31205b(new C18654a(mediatorLiveData));
            return mediatorLiveData;
        }
        mediatorLiveData.postValue(Boolean.TRUE);
        return mediatorLiveData;
    }

    /* renamed from: P1 */
    public void m73778P1(NoteBook hejiNoteBook) {
        if (hejiNoteBook == null) {
            return;
        }
        Iterator<Parcelable> it = this.f67893g.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) next;
                if (TextUtils.equals(noteBook.getCid(), hejiNoteBook.getCid())) {
                    noteBook.setName(hejiNoteBook.getName());
                    noteBook.setAuthorName(hejiNoteBook.getAuthorName());
                    noteBook.setLogo(hejiNoteBook.getLogo());
                }
            }
        }
        MediatorLiveData<ArrayList<Parcelable>> mediatorLiveData = this.f67894h;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f67893g);
        }
    }

    /* renamed from: R0 */
    public void m73781R0() {
        LiveData<C32518b<TData<Integer>>> liveDataM133635c;
        if (!this.f67903q && this.f67889c == null && C33960f.m137136l(getApplication()) && this.f67905s && (liveDataM133635c = C32826g.m133633b().m133635c()) != null) {
            this.f67894h.addSource(liveDataM133635c, new C18679x(liveDataM133635c));
        }
    }

    /* renamed from: S0 */
    public LiveData<NoteListData> m73783S0() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f67907u = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C40496a.m164886b().mo31222a(new C18676u(jCurrentTimeMillis)).mo31205b(new C18666k(jCurrentTimeMillis, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: T0 */
    public void m73785T0(List<NoteBook> list) {
        if (this.f67903q) {
            return;
        }
        NoteBook noteBook = this.f67889c;
        if (noteBook == null || !(TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(this.f67889c.getCid(), "-3") || TextUtils.equals(this.f67889c.getCid(), "-4") || TextUtils.equals(this.f67889c.getCid(), f67886y))) {
            NoteBook noteBook2 = this.f67889c;
            if (noteBook2 == null || !(noteBook2.getCategory() == 5 || this.f67889c.getCategory() == 6)) {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                NoteBook noteBook3 = this.f67889c;
                LiveData<C32518b<TDataList<NoteBook>>> liveDataM133598q = C32825f.m133578j().m133598q(puid, puid, noteBook3 == null ? "0" : noteBook3.getCid(), "", 999999);
                this.f67894h.addSource(liveDataM133598q, new C18657b0(liveDataM133598q, list));
            }
        }
    }

    /* renamed from: V */
    public void m73788V() {
        boolean z11;
        boolean z12 = false;
        if (this.f67892f.isEmpty()) {
            z11 = false;
        } else {
            Iterator<Parcelable> it = this.f67892f.iterator();
            z11 = false;
            while (it.hasNext()) {
                Parcelable next = it.next();
                if ((next instanceof Note) || (next instanceof NoteInfo)) {
                    Note note = (Note) next;
                    EventBus.getDefault().post(new C32625w(note));
                    m73799a1(note);
                    m73707S(note);
                    z12 = true;
                } else if (next instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) next;
                    m73710b1(noteBook);
                    m73705Q(noteBook);
                    z11 = true;
                }
            }
        }
        this.f67892f.clear();
        this.f67894h.postValue(this.f67893g);
        m73791W0();
        if (z12) {
            m73759I1();
        }
        if (z11) {
            m73757H1();
        }
    }

    /* renamed from: V0 */
    public final void m73789V0(NoteListData listData) {
        if (listData == null) {
            return;
        }
        List<NoteInfo> noteList = listData.getNoteList();
        if (noteList != null && !noteList.isEmpty()) {
            for (NoteInfo noteInfo : noteList) {
                ArrayList<NoteImage> allImgsFromContent = noteInfo.getAllImgsFromContent(getApplication());
                if (allImgsFromContent == null) {
                    allImgsFromContent = new ArrayList<>();
                }
                noteInfo.setImgs(allImgsFromContent);
            }
        }
        List<NoteInfo> list_Draft = listData.getList_Draft();
        if (list_Draft == null || list_Draft.isEmpty()) {
            return;
        }
        for (NoteInfo noteInfo2 : list_Draft) {
            ArrayList<NoteImage> allImgsFromContent2 = noteInfo2.getAllImgsFromContent(getApplication());
            if (allImgsFromContent2 == null) {
                allImgsFromContent2 = new ArrayList<>();
            }
            noteInfo2.setImgs(allImgsFromContent2);
        }
    }

    /* renamed from: W0 */
    public void m73791W0() {
        LiveData<C32518b<TData<NoteRecyclebinResouceCount>>> liveDataM133636d;
        if (this.f67903q || this.f67891e || this.f67889c != null || !C33960f.m137136l(getApplication()) || (liveDataM133636d = C32826g.m133633b().m133636d()) == null) {
            return;
        }
        this.f67894h.addSource(liveDataM133636d, new C18678w(liveDataM133636d));
    }

    /* renamed from: X */
    public ArrayList<Note> m73792X() {
        ArrayList<Note> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = this.f67893g.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof Note) {
                arrayList.add((Note) next);
            }
        }
        return arrayList;
    }

    /* renamed from: X0 */
    public void m73793X0(List<NoteInfo> list) {
        if (this.f67903q) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        NoteBook noteBook = this.f67889c;
        LiveData<C32518b<TShareNoteDataList>> liveDataM133597p = C32825f.m133578j().m133597p(puid, puid, noteBook == null ? "0" : noteBook.getCid(), "", 0, this.f67890d, 40, this.f67896j, 1, 999999);
        this.f67894h.addSource(liveDataM133597p, new C18655a0(liveDataM133597p, list));
    }

    /* renamed from: Y */
    public SelectNoteData m73794Y() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        ArrayList<Parcelable> arrayList2 = this.f67893g;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<Parcelable> it = this.f67893g.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteInfo) {
                    arrayList.add((NoteInfo) next);
                }
            }
        }
        selectNoteData.addAll(arrayList);
        return selectNoteData;
    }

    /* renamed from: Y0 */
    public LiveData<Boolean> m73795Y0(NoteBook hejiChildNoteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18671p(hejiChildNoteBook)).mo31205b(new C18670o(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Z */
    public ArrayList<NoteBook> m73796Z() {
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = this.f67893g.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add((NoteBook) next);
            }
        }
        return arrayList;
    }

    /* renamed from: a0 */
    public String m73798a0() {
        return this.f67899m;
    }

    /* renamed from: c0 */
    public String m73801c0() {
        return this.f67900n;
    }

    public void clear() {
        this.f67893g.clear();
    }

    /* renamed from: d0 */
    public int m73803d0() {
        return this.f67895i;
    }

    /* renamed from: d1 */
    public final List<Note> m73804d1(Context context, String kw2, int from) {
        List<Note> listM67251N = from == C10883e.f36870n0 ? C17335g.m67238p(context).m67251N(kw2) : C17335g.m67238p(context).m67250M(kw2);
        if (listM67251N == null) {
            return null;
        }
        for (int size = listM67251N.size() - 1; size >= 0; size--) {
            Note note = listM67251N.get(size);
            if ((TextUtils.isEmpty(note.getTitle()) || !note.getTitle().contains(kw2)) && (TextUtils.isEmpty(note.getAttachTitles()) || !note.getAttachTitles().contains(kw2))) {
                ContentItems contentItems = new ContentItems(context);
                contentItems.setContentText(note.getContent());
                String txtContentText = contentItems.getTxtContentText();
                if (TextUtils.isEmpty(txtContentText) || !txtContentText.contains(kw2)) {
                    listM67251N.remove(size);
                }
            }
        }
        return listM67251N;
    }

    /* renamed from: f0 */
    public List<Group> m73806f0(String groupNames) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(groupNames)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(groupNames).optJSONArray("circleGroup");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                        if (jSONObject != null) {
                            Group group = new Group();
                            String strOptString = jSONObject.optString("groupId");
                            String strOptString2 = jSONObject.optString(C14164z.f48667f);
                            group.setId(strOptString);
                            group.setName(strOptString2);
                            arrayList.add(group);
                        }
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: g1 */
    public List<NoteBook> m73809g1(String kw2, NoteBook mNoteBook) {
        return mNoteBook == null ? C17334f.m67173u(getApplication()).m67202f0(kw2, mNoteBook) : C17334f.m67173u(getApplication()).m67204g0(mNoteBook.getCid(), kw2);
    }

    /* renamed from: h0 */
    public String m73810h0() {
        return this.f67890d;
    }

    /* renamed from: h1 */
    public LiveData<NoteListData> m73811h1(String kw2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164886b().mo31222a(new C18677v(kw2, mutableLiveData)).execute();
        return mutableLiveData;
    }

    /* renamed from: i0 */
    public int m73812i0() {
        return this.f67897k;
    }

    /* renamed from: i1 */
    public MediatorLiveData<TData<String>> m73813i1(NoteBook selNoteBook) {
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        if ((!this.f67891e || this.f67895i == C10883e.f36826J) && !this.f67901o) {
            mediatorLiveData.postValue(new TData<>());
            return mediatorLiveData;
        }
        if (this.f67895i != C10883e.f36878r0) {
            mediatorLiveData.postValue(m73747E(selNoteBook));
            return mediatorLiveData;
        }
        if (selNoteBook.getCategory() != 5 && selNoteBook.getCategory() != 6) {
            MediatorLiveData<Boolean> mediatorLiveDataM133599r = C32825f.m133578j().m133599r(getApplication(), selNoteBook.getCid());
            mediatorLiveData.addSource(mediatorLiveDataM133599r, new C18667l(mediatorLiveData, mediatorLiveDataM133599r, selNoteBook));
            return mediatorLiveData;
        }
        TData<String> tData = new TData<>();
        tData.setErrorMsg("不支持此操作");
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: j0 */
    public ArrayList<Parcelable> m73814j0() {
        return this.f67892f;
    }

    /* renamed from: j1 */
    public MediatorLiveData<TData<String>> m73815j1(Note selNote) {
        int size;
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        TData<String> tData = new TData<>();
        int i11 = 0;
        while (true) {
            if (i11 < this.f67892f.size()) {
                Parcelable parcelable = this.f67892f.get(i11);
                if (((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) && ((Note) parcelable).getCid().equals(selNote.getCid())) {
                    this.f67892f.remove(i11);
                    break;
                }
                i11++;
            } else {
                if (this.f67897k > 0) {
                    if (this.f67895i != C10883e.f36826J) {
                        size = this.f67892f.size();
                    } else {
                        ArrayList<Parcelable> arrayList = this.f67892f;
                        if (arrayList == null || arrayList.isEmpty()) {
                            size = 0;
                        } else {
                            Iterator<Parcelable> it = this.f67892f.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                Parcelable next = it.next();
                                if ((next instanceof Note) || (next instanceof NoteInfo)) {
                                    i12++;
                                }
                            }
                            size = i12;
                        }
                    }
                    if (size >= this.f67897k) {
                        tData.setResult(0);
                        tData.setErrorMsg("最多只能加" + this.f67897k + "个，不能再加了哦！");
                        mediatorLiveData.postValue(tData);
                        return mediatorLiveData;
                    }
                }
                if (this.f67902p) {
                    this.f67892f.clear();
                }
                this.f67892f.add(selNote);
            }
        }
        tData.setResult(1);
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: k1 */
    public void m73817k1(boolean batchEdit) {
        this.f67901o = batchEdit;
    }

    /* renamed from: l1 */
    public void m73818l1(boolean canSelectHeJiNote) {
        this.f67904r = canSelectHeJiNote;
    }

    /* renamed from: m1 */
    public void m73820m1(boolean canSelectOperateNote) {
        this.f67905s = canSelectOperateNote;
    }

    /* renamed from: n0 */
    public int m73821n0() {
        return this.f67896j;
    }

    /* renamed from: o0 */
    public NoteBook m73822o0() {
        return this.f67889c;
    }

    /* renamed from: o1 */
    public void m73823o1(boolean choiceModel) {
        this.f67891e = choiceModel;
    }

    /* renamed from: p0 */
    public int m73824p0() {
        return this.f67898l;
    }

    /* renamed from: p1 */
    public void m73825p1(String classId) {
        this.f67899m = classId;
    }

    /* renamed from: q0 */
    public ArrayList<Parcelable> m73826q0() {
        return this.f67893g;
    }

    /* renamed from: q1 */
    public void m73827q1(String courseId) {
        this.f67900n = courseId;
    }

    /* renamed from: r0 */
    public MediatorLiveData<ArrayList<Parcelable>> m73828r0() {
        return this.f67894h;
    }

    /* renamed from: r1 */
    public void m73829r1(int from) {
        this.f67895i = from;
    }

    /* renamed from: s0 */
    public LiveData<Integer> m73830s0() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (!this.f67903q && !this.f67891e && this.f67889c == null) {
            LiveData<Integer> liveDataM133596o = C32825f.m133578j().m133596o(getApplication());
            mediatorLiveData.addSource(liveDataM133596o, new C18665j(mediatorLiveData, liveDataM133596o));
        }
        return mediatorLiveData;
    }

    /* renamed from: t0 */
    public ArrayList<Attachment> m73832t0() {
        Attachment attachmentM51855p;
        ArrayList<Attachment> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = this.f67892f.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof Note) || (next instanceof NoteInfo)) {
                Attachment attachmentM51837a = C13449m.m51837a(getApplication(), (Note) next, AccountManager.m97946E().m97969F());
                if (attachmentM51837a != null) {
                    arrayList.add(attachmentM51837a);
                }
            } else if ((next instanceof NoteBook) && (attachmentM51855p = C13449m.m51855p((NoteBook) next)) != null) {
                arrayList.add(attachmentM51855p);
            }
        }
        return arrayList;
    }

    /* renamed from: u0 */
    public int m73833u0() {
        if (this.f67891e || this.f67903q) {
            return this.f67892f.size();
        }
        return -1;
    }

    /* renamed from: u1 */
    public void m73834u1(String kw2) {
        this.f67890d = kw2;
    }

    /* renamed from: v0 */
    public SelectNoteData m73835v0() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f67892f);
        return selectNoteData;
    }

    /* renamed from: w0 */
    public ArrayList<Note> m73836w0() {
        ArrayList<Note> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = this.f67892f.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof Note) {
                arrayList.add((Note) next);
            }
        }
        return arrayList;
    }

    /* renamed from: w1 */
    public void m73837w1(int limitCount) {
        this.f67897k = limitCount;
    }

    /* renamed from: x0 */
    public ArrayList<NoteBook> m73838x0() {
        ArrayList<NoteBook> arrayList = new ArrayList<>();
        Iterator<Parcelable> it = this.f67892f.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                arrayList.add((NoteBook) next);
            }
        }
        return arrayList;
    }

    /* renamed from: x1 */
    public void m73839x1(ArrayList<Parcelable> listSelected) {
        this.f67892f = listSelected;
    }

    /* renamed from: y0 */
    public int m73840y0() {
        Iterator<Parcelable> it = this.f67892f.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof NoteBook) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: y1 */
    public void m73841y1(int mMaxW) {
        this.f67896j = mMaxW;
    }

    /* renamed from: z0 */
    public int m73842z0() {
        Iterator<Parcelable> it = this.f67892f.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof Note) || (next instanceof NoteInfo)) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: z1 */
    public void m73843z1(NoteBook mNoteBook) {
        this.f67889c = mNoteBook;
        if (mNoteBook != null) {
            m73773N1();
        }
    }

    public NoteListViewModel(@NonNull Application application) {
        super(application);
        this.f67887a = new ArrayList();
        this.f67888b = new ArrayList();
        this.f67892f = new ArrayList<>();
        this.f67893g = new ArrayList<>();
        this.f67894h = new MediatorLiveData<>();
        this.f67907u = false;
        this.f67896j = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
        this.f67906t = new C17386t(getApplication(), this.f67893g);
    }

    /* renamed from: I */
    private NoteInfo m73702I(Note note) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O1 */
    public void m73704O1(List<Note> list) {
        C40496a.m164886b().mo31222a(new C18664i(list)).execute();
    }

    /* renamed from: R */
    private void m73706R(NoteBook noteBook) {
        m73705Q(noteBook);
        this.f67894h.postValue(this.f67893g);
        m73791W0();
    }

    /* renamed from: b1 */
    private LiveData<Object> m73710b1(NoteBook noteBook) {
        return C32825f.m133578j().m133605x(noteBook, getApplication());
    }

    /* renamed from: A */
    public LiveData<C32518b<TData<PraiseResult>>> m73735A(NoteBook noteBook) {
        return C32823d.m133542k().m133544d(AccountManager.m97946E().m97969F().getPuid(), noteBook.getCid());
    }

    /* renamed from: D */
    public LiveData<C32518b<TData<PraiseResult>>> m73744D(NoteBook noteBook) {
        return C32823d.m133542k().m133545e(AccountManager.m97946E().m97969F().getPuid(), noteBook.getCid());
    }

    /* renamed from: F1 */
    public final void m73752F1(MediatorLiveData<List<Note>> liveData) {
        C40496a.m164886b().mo31222a(new C18663h()).mo31205b(new C18662g(liveData));
    }

    /* renamed from: H1 */
    public void m73757H1() {
        C17373o.m67576n(getApplication()).m67592x();
    }

    /* renamed from: I1 */
    public void m73759I1() {
        C17373o.m67576n(getApplication()).m67591w();
    }

    /* renamed from: J */
    public final NoteInfoExecutor m73760J(Note note, NoteBook noteBook) {
        String[] strArrSplit;
        NoteInfoExecutor noteInfoExecutorM73703K = m73703K(note);
        noteInfoExecutorM73703K.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoExecutorM73703K.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoExecutorM73703K.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        noteInfoExecutorM73703K.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        ContentItems contentItems = new ContentItems(getApplication());
        contentItems.setContentText2(note.getContent());
        String txtContentText = contentItems.getTxtContentText();
        ArrayList<NoteImage> allNoteImages = contentItems.getAllNoteImages();
        if (allNoteImages == null) {
            allNoteImages = new ArrayList<>();
        }
        noteInfoExecutorM73703K.setTextContent(txtContentText);
        noteInfoExecutorM73703K.setImgs(allNoteImages);
        if (noteBook != null) {
            noteInfoExecutorM73703K.setOpenedState(noteBook.getOpenedState());
            noteInfoExecutorM73703K.setNotebookName(noteBook.getName());
            String string = getApplication().getString(C8207R.string.note_SharewithsomeFriends);
            String introduce = noteBook.getIntroduce();
            if (TextUtils.isEmpty(introduce)) {
                String friendsGroupIds = noteBook.getFriendsGroupIds();
                List<Group> listM73806f0 = m73806f0(noteBook.getGroupInfos());
                if (friendsGroupIds != null && !TextUtils.isEmpty(friendsGroupIds)) {
                    strArrSplit = friendsGroupIds.split(",");
                } else {
                    strArrSplit = null;
                }
                String strM98801S = C24207u.m98746M(getApplication()).m98801S(strArrSplit, listM73806f0);
                if (!TextUtils.isEmpty(strM98801S)) {
                    string = getApplication().getString(C8207R.string.note_Share_to) + strM98801S;
                }
            } else {
                string = getApplication().getString(C8207R.string.note_Share_to) + introduce;
            }
            noteInfoExecutorM73703K.setIntroduce(string);
        }
        return noteInfoExecutorM73703K;
    }

    /* renamed from: N1 */
    public void m73773N1() {
        C40496a.m164886b().mo31222a(new C18660e()).mo31205b(new C18659d());
    }

    /* renamed from: P */
    public LiveData<Object> m73776P(NoteBook noteBook) {
        m73706R(noteBook);
        return m73710b1(noteBook);
    }

    /* renamed from: Q0 */
    public boolean m73779Q0() {
        return C17373o.m67576n(getApplication()).m67584p();
    }

    /* renamed from: Q1 */
    public LiveData<TData<String>> m73780Q1(String noteCid) {
        return C32825f.m133578j().m133581C(noteCid, getApplication());
    }

    /* renamed from: R1 */
    public LiveData<TData<String>> m73782R1(String noteBookCid) {
        return C32825f.m133578j().m133582D(noteBookCid, getApplication());
    }

    /* renamed from: T */
    public void m73784T(Note note) {
        m73707S(note);
        this.f67894h.postValue(this.f67893g);
        m73791W0();
    }

    /* renamed from: U */
    public final LiveData<Object> m73786U() {
        return C32825f.m133578j().m133587e(getApplication());
    }

    /* renamed from: U0 */
    public void m73787U0(List<NoteBook> list_notebook) {
        C40496a.m164886b().mo31222a(new C18681z(list_notebook)).mo31205b(new C18680y());
    }

    /* renamed from: W */
    public LiveData<Integer> m73790W() {
        return C32825f.m133578j().m133589g(getApplication());
    }

    /* renamed from: Z0 */
    public void m73797Z0() {
        m73791W0();
        m73781R0();
        ArrayList<Parcelable> arrayList = this.f67893g;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Parcelable> it = this.f67893g.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteBook) {
                    arrayList2.add((NoteBook) next);
                }
            }
            m73787U0(arrayList2);
        }
    }

    /* renamed from: a1 */
    public MediatorLiveData<Object> m73799a1(Note note) {
        return C32825f.m133578j().m133603v(note, getApplication());
    }

    /* renamed from: b0 */
    public int m73800b0() {
        return C7690g.m29186T(getApplication()).m29230W();
    }

    /* renamed from: c1 */
    public final MediatorLiveData<Object> m73802c1(Note note) {
        return C32825f.m133578j().m133607z(getApplication(), note);
    }

    /* renamed from: e1 */
    public List<Note> m73805e1(Context context, String kw2, NoteBook noteBook) {
        return C17373o.m67576n(context).m67586r(kw2, noteBook);
    }

    /* renamed from: f1 */
    public final List<NoteBook> m73807f1(String kw2, NoteBook noteBook) {
        return m73809g1(kw2, noteBook);
    }

    /* renamed from: g0 */
    public int m73808g0() {
        return C7690g.m29186T(getApplication()).m29221M();
    }

    /* renamed from: k0 */
    public LiveData<Note> m73816k0(String noteCid) {
        return C32825f.m133578j().m133593l(getApplication(), noteCid);
    }

    /* renamed from: m0 */
    public LiveData<NoteBook> m73819m0(String noteBookCid) {
        return C32825f.m133578j().m133594m(getApplication(), noteBookCid);
    }

    /* renamed from: s1 */
    public void m73831s1(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            this.f67892f.addAll(selectNoteData);
        }
    }
}
