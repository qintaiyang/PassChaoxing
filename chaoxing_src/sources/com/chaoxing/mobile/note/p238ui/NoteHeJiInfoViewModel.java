package com.chaoxing.mobile.note.p238ui;

import android.app.Application;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.C17386t;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import p548ek.C32823d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoViewModel extends AndroidViewModel {

    /* renamed from: a */
    public NoteBook f64719a;

    /* renamed from: b */
    public boolean f64720b;

    /* renamed from: c */
    public MediatorLiveData<String> f64721c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoViewModel$a */
    public class C17975a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f64722a;

        public C17975a(final MediatorLiveData val$liveData) {
            this.f64722a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean o11) {
            if (o11 != null) {
                if (o11.booleanValue()) {
                    C17373o.m67576n(NoteHeJiInfoViewModel.this.getApplication()).m67592x();
                    C17373o.m67576n(NoteHeJiInfoViewModel.this.getApplication()).m67591w();
                }
                MediatorLiveData mediatorLiveData = this.f64722a;
                if (mediatorLiveData != null) {
                    mediatorLiveData.postValue(o11);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MediatorLiveData mediatorLiveData = this.f64722a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoViewModel$b */
    public class C17976b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f64724a;

        public C17976b(final ArrayList val$listSelected) {
            this.f64724a = val$listSelected;
        }

        /* renamed from: a */
        public Boolean m70468a() throws SQLiteException, InterruptedException {
            NoteBook noteBookM67176C;
            NoteBook noteBookM67176C2;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NoteHeJiInfoViewModel.this.f64719a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            NoteBook noteBookM67174A = C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67174A(NoteHeJiInfoViewModel.this.f64719a.getCid());
            if (noteBookM67174A == null) {
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = this.f64724a.iterator();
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
                    if (!C26117w.m106867s(str) && (noteBookM67176C2 = C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67176C(str)) != null) {
                        noteBookM67176C2.setCanSync(1);
                        C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67208i0(noteBookM67176C2);
                    }
                }
                C17337i.m67293t(NoteHeJiInfoViewModel.this.getApplication()).m67303N(arrayList, noteBookM67174A.getCid());
            }
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    if (!C26117w.m106867s(str2) && (noteBookM67176C = C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67176C(str2)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67208i0(noteBookM67176C);
                    }
                }
                new C17386t(NoteHeJiInfoViewModel.this.getApplication(), C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67228v(noteBookM67174A.getPcid())).m67726B();
                double dM67232z = C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67232z(NoteHeJiInfoViewModel.this.f64719a.getCid());
                for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                    NoteBook noteBook2 = (NoteBook) arrayList3.get(i11);
                    noteBook2.setPcid(NoteHeJiInfoViewModel.this.f64719a.getCid());
                    if (!C26117w.m106867s(noteBookM67174A.getCid())) {
                        noteBook2.setOpenedState(noteBookM67174A.getOpenedState());
                        noteBook2.setFriendsGroupIds(noteBookM67174A.getFriendsGroupIds());
                        noteBook2.setCircleGroupIds(noteBookM67174A.getCircleGroupIds());
                        noteBook2.setDeptIds(noteBookM67174A.getDeptIds());
                        noteBook2.setUsersGroupId(noteBookM67174A.getUsersGroupId());
                        noteBook2.setIntroduce(noteBookM67174A.getIntroduce());
                        noteBook2.setTag(noteBookM67174A.getTag());
                        noteBook2.setOperable(noteBookM67174A.getOperable());
                        noteBook2.setDisplayable(noteBookM67174A.getDisplayable());
                    }
                    noteBook2.setSort(i11 + dM67232z + 1.0d);
                    noteBook2.setCategory(6);
                    C17334f.m67173u(NoteHeJiInfoViewModel.this.getApplication()).m67210j0(noteBook2);
                }
            }
            Boolean bool3 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM70468a = m70468a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM70468a;
        }
    }

    /* renamed from: d */
    public String m70455d() {
        NoteBook noteBook = this.f64719a;
        return noteBook != null ? noteBook.getAuthorName() : "";
    }

    /* renamed from: f */
    public NoteBook m70457f() {
        return this.f64719a;
    }

    /* renamed from: g */
    public MediatorLiveData<String> m70458g() {
        return this.f64721c;
    }

    /* renamed from: h */
    public String m70459h() {
        NoteBook noteBook = this.f64719a;
        return noteBook != null ? noteBook.getLogo() : "";
    }

    /* renamed from: i */
    public String m70460i() {
        NoteBook noteBook = this.f64719a;
        return noteBook != null ? noteBook.getName() : "";
    }

    /* renamed from: j */
    public boolean m70461j() {
        return this.f64720b;
    }

    /* renamed from: k */
    public boolean m70462k() {
        NoteBook noteBook = this.f64719a;
        return noteBook != null && TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: l */
    public LiveData<Boolean> m70463l(ArrayList<Parcelable> listSelected) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17976b(listSelected)).mo31205b(new C17975a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: n */
    public void m70464n(boolean cooperate) {
        this.f64720b = cooperate;
    }

    /* renamed from: o */
    public void m70465o(NoteBook hejiNotebook) {
        this.f64719a = hejiNotebook;
    }

    /* renamed from: p */
    public void m70466p(String logo) {
        NoteBook noteBook = this.f64719a;
        if (noteBook != null) {
            noteBook.setLogo(logo);
        }
    }

    public NoteHeJiInfoViewModel(@NonNull Application application) {
        super(application);
        this.f64720b = false;
        this.f64721c = new MediatorLiveData<>();
    }

    /* renamed from: m */
    private String m70452m(String avatarUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(avatarUrl).m98180k(width).m98174e(height).m98171b();
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<PraiseResult>>> m70453b() {
        return C32823d.m133542k().m133544d(AccountManager.m97946E().m97969F().getPuid(), this.f64719a.getCid());
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<PraiseResult>>> m70454c() {
        return C32823d.m133542k().m133545e(AccountManager.m97946E().m97969F().getPuid(), this.f64719a.getCid());
    }

    /* renamed from: e */
    public String m70456e(int width, int height) {
        return m70452m(m70459h(), width, height);
    }
}
