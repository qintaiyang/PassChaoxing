package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.PagesOffset;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataPageOffList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TPageOffList;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p548ek.C32824e;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListCooperateViewModel extends AndroidViewModel {

    /* renamed from: q */
    public static int f67859q = 100;

    /* renamed from: a */
    public int f67860a;

    /* renamed from: b */
    public NoteBook f67861b;

    /* renamed from: c */
    public String f67862c;

    /* renamed from: d */
    public boolean f67863d;

    /* renamed from: e */
    public ArrayList<Parcelable> f67864e;

    /* renamed from: f */
    public MediatorLiveData<ArrayList<Parcelable>> f67865f;

    /* renamed from: g */
    public ArrayList<Parcelable> f67866g;

    /* renamed from: h */
    public String f67867h;

    /* renamed from: i */
    public boolean f67868i;

    /* renamed from: j */
    public boolean f67869j;

    /* renamed from: k */
    public boolean f67870k;

    /* renamed from: l */
    public int f67871l;

    /* renamed from: m */
    public int f67872m;

    /* renamed from: n */
    public int f67873n;

    /* renamed from: o */
    public String f67874o;

    /* renamed from: p */
    public String f67875p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListCooperateViewModel$a */
    public class C18652a implements Observer<C32518b<TDataPageOffList<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67876a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67877b;

        public C18652a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67876a = val$mediatorLiveData;
            this.f67877b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataPageOffList<NoteInfo>> apiResponse) {
            TPageOffList<NoteInfo> data;
            boolean z11;
            if (apiResponse.m132375f()) {
                return;
            }
            this.f67876a.removeSource(this.f67877b);
            TDataPageOffList<NoteInfo> tDataPageOffList = apiResponse.f125855c;
            if (tDataPageOffList == null) {
                tDataPageOffList = new TDataPageOffList<>();
            }
            if (tDataPageOffList.getResult() == 1 && (data = tDataPageOffList.getData()) != null) {
                PagesOffset poff = data.getPoff();
                if (TextUtils.isEmpty(NoteListCooperateViewModel.this.f67867h)) {
                    NoteListCooperateViewModel.this.f67864e.clear();
                }
                if (poff != null) {
                    NoteListCooperateViewModel.this.f67867h = poff.getLastValue() + "";
                    NoteListCooperateViewModel noteListCooperateViewModel = NoteListCooperateViewModel.this;
                    if (poff.getLastPage() == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    noteListCooperateViewModel.f67868i = z11;
                }
                List<NoteInfo> list = data.getList();
                if (list == null || list.isEmpty()) {
                    NoteListCooperateViewModel.this.f67868i = true;
                } else {
                    NoteListCooperateViewModel.this.f67864e.addAll(list);
                }
            }
            this.f67876a.postValue(tDataPageOffList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteListCooperateViewModel$b */
    public class C18653b implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67879a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67880b;

        /* renamed from: c */
        public final /* synthetic */ NoteInfo f67881c;

        public C18653b(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final NoteInfo val$noteInfo) {
            this.f67879a = val$mediatorLiveData;
            this.f67880b = val$liveData;
            this.f67881c = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            this.f67879a.removeSource(this.f67880b);
            TData<PraiseResult> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f67881c, NotifyFrom.TOPICBODY);
                this.f67879a.postValue(tData);
            }
            this.f67881c.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f67881c.isPraiseing(), NotifyFrom.TOPICBODY, this.f67881c);
        }
    }

    /* renamed from: A */
    public LiveData<TData<PraiseResult>> m73661A(NoteInfo noteInfo) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        String strM86827Pa = noteInfo.getIsPraise() == 0 ? C21883s.m86827Pa(getApplication(), noteInfo.getCid()) : C21883s.m86830Q(getApplication(), noteInfo.getCid());
        if (noteInfo.getIsPraise() == 0) {
            noteInfo.setIsPraise(1);
            noteInfo.setPraise_count(noteInfo.getPraise_count() + 1);
            noteInfo.addS_praisecount(1);
        } else {
            noteInfo.setIsPraise(0);
            noteInfo.setPraise_count(noteInfo.getPraise_count() - 1);
            noteInfo.delS_praisecount(1);
        }
        mediatorLiveData.postValue(null);
        LiveData<C32518b<TData<PraiseResult>>> liveDataM133576h = C32824e.m133569f().m133576h(strM86827Pa);
        mediatorLiveData.addSource(liveDataM133576h, new C18653b(mediatorLiveData, liveDataM133576h, noteInfo));
        return mediatorLiveData;
    }

    /* renamed from: B */
    public void m73662B(String cid) {
        ArrayList<Parcelable> arrayList = this.f67864e;
        if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(cid)) {
            return;
        }
        Iterator<Parcelable> it = this.f67864e.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if ((next instanceof Note) && TextUtils.equals(((Note) next).getCid(), cid)) {
                this.f67864e.remove(next);
                return;
            }
        }
    }

    /* renamed from: D */
    public MediatorLiveData<TData<String>> m73664D(NoteInfo selNote) {
        int size;
        MediatorLiveData<TData<String>> mediatorLiveData = new MediatorLiveData<>();
        TData<String> tData = new TData<>();
        int i11 = 0;
        while (true) {
            if (i11 < this.f67866g.size()) {
                Parcelable parcelable = this.f67866g.get(i11);
                if (((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) && ((Note) parcelable).getCid().equals(selNote.getCid())) {
                    this.f67866g.remove(i11);
                    break;
                }
                i11++;
            } else {
                if (this.f67872m > 0) {
                    if (this.f67871l != C10883e.f36826J) {
                        size = this.f67866g.size();
                    } else {
                        ArrayList<Parcelable> arrayList = this.f67866g;
                        if (arrayList == null || arrayList.isEmpty()) {
                            size = 0;
                        } else {
                            Iterator<Parcelable> it = this.f67866g.iterator();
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
                    if (size >= this.f67872m) {
                        tData.setResult(0);
                        tData.setErrorMsg("最多只能加" + this.f67872m + "个，不能再加了哦！");
                        mediatorLiveData.postValue(tData);
                        return mediatorLiveData;
                    }
                }
                if (this.f67870k) {
                    this.f67866g.clear();
                }
                this.f67866g.add(selNote);
            }
        }
        tData.setResult(1);
        mediatorLiveData.postValue(tData);
        return mediatorLiveData;
    }

    /* renamed from: E */
    public void m73665E(boolean choiceModel) {
        this.f67863d = choiceModel;
    }

    /* renamed from: F */
    public void m73666F(String classId) {
        this.f67874o = classId;
    }

    /* renamed from: G */
    public void m73667G(String courseId) {
        this.f67875p = courseId;
    }

    /* renamed from: H */
    public void m73668H(int from) {
        this.f67871l = from;
    }

    /* renamed from: J */
    public void m73670J(String kw2) {
        this.f67862c = kw2;
    }

    /* renamed from: K */
    public void m73671K(int limitCount) {
        this.f67872m = limitCount;
    }

    /* renamed from: L */
    public void m73672L(ArrayList<Parcelable> listSelected) {
        this.f67866g = listSelected;
    }

    /* renamed from: M */
    public void m73673M(NoteBook mNoteBook) {
        this.f67861b = mNoteBook;
    }

    /* renamed from: N */
    public void m73674N(int noteBookType) {
        this.f67873n = noteBookType;
    }

    /* renamed from: O */
    public void m73675O(boolean onlyCanSelectOne) {
        this.f67870k = onlyCanSelectOne;
    }

    /* renamed from: P */
    public void m73676P(boolean searchModel) {
        this.f67869j = searchModel;
    }

    public void clear() {
        this.f67867h = "";
        this.f67868i = false;
    }

    /* renamed from: e */
    public String m73677e() {
        return this.f67874o;
    }

    /* renamed from: f */
    public String m73678f() {
        return this.f67875p;
    }

    /* renamed from: g */
    public int m73679g() {
        return this.f67871l;
    }

    /* renamed from: h */
    public String m73680h() {
        return this.f67862c;
    }

    /* renamed from: i */
    public int m73681i() {
        return this.f67872m;
    }

    /* renamed from: j */
    public ArrayList<Parcelable> m73682j() {
        return this.f67866g;
    }

    /* renamed from: k */
    public MediatorLiveData<ArrayList<Parcelable>> m73683k() {
        return this.f67865f;
    }

    /* renamed from: l */
    public NoteBook m73684l() {
        return this.f67861b;
    }

    /* renamed from: m */
    public String m73685m() {
        NoteBook noteBook = this.f67861b;
        return noteBook == null ? "" : noteBook.getName();
    }

    /* renamed from: n */
    public int m73686n() {
        return this.f67873n;
    }

    /* renamed from: o */
    public ArrayList<Parcelable> m73687o() {
        return this.f67864e;
    }

    /* renamed from: p */
    public int m73688p() {
        if (this.f67863d || this.f67869j) {
            return this.f67866g.size();
        }
        return -1;
    }

    /* renamed from: q */
    public SelectNoteData m73689q() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f67866g);
        return selectNoteData;
    }

    /* renamed from: r */
    public int m73690r() {
        Iterator<Parcelable> it = this.f67866g.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof NoteBook) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: t */
    public boolean m73692t() {
        return this.f67863d;
    }

    /* renamed from: u */
    public boolean m73693u() {
        ArrayList<Parcelable> arrayList = this.f67864e;
        return arrayList == null || arrayList.isEmpty();
    }

    /* renamed from: v */
    public boolean m73694v() {
        return this.f67868i;
    }

    /* renamed from: w */
    public boolean m73695w() {
        return this.f67869j;
    }

    /* renamed from: x */
    public boolean m73696x() {
        return this.f67866g.isEmpty();
    }

    /* renamed from: y */
    public LiveData<TDataPageOffList<NoteInfo>> m73697y() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TDataPageOffList<NoteInfo>>> liveDataM133573d = C32824e.m133569f().m133573d(this.f67867h, f67859q, this.f67860a, this.f67862c);
        mediatorLiveData.addSource(liveDataM133573d, new C18652a(mediatorLiveData, liveDataM133573d));
        return mediatorLiveData;
    }

    public NoteListCooperateViewModel(@NonNull Application application) {
        super(application);
        this.f67864e = new ArrayList<>();
        this.f67865f = new MediatorLiveData<>();
        this.f67866g = new ArrayList<>();
        this.f67868i = false;
        this.f67860a = (int) ((C6515e.m23597b(C6515e.m23600e(application)).getWidth() - C6514d.m23592a(getApplication(), 36.0f)) / 3.0f);
    }

    /* renamed from: C */
    public void m73663C() {
        clear();
        this.f67864e.clear();
    }

    /* renamed from: I */
    public void m73669I(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!TextUtils.isEmpty(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
            this.f67866g.addAll(selectNoteData);
        }
    }

    /* renamed from: s */
    public LiveData<C32518b<TMsg<DynamicDataInfo>>> m73691s(String cid) {
        return C32824e.m133569f().m133575g(AccountManager.m97946E().m97969F().getPuid(), cid, 1, 200);
    }

    /* renamed from: z */
    public LiveData<NoteBook> m73698z(String cid) {
        return C32825f.m133578j().m133594m(getApplication(), cid);
    }
}
