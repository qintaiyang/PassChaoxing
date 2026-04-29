package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.CooperateNoteMember;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p548ek.C32822c;
import p548ek.C32824e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddCooperateNoteMemberViewModel extends AndroidViewModel {

    /* renamed from: l */
    public static int f67586l = 100;

    /* renamed from: a */
    public NoteBook f67587a;

    /* renamed from: b */
    public String f67588b;

    /* renamed from: c */
    public boolean f67589c;

    /* renamed from: d */
    public ArrayList<CooperateNoteMember> f67590d;

    /* renamed from: e */
    public ArrayList<CooperateNoteMember> f67591e;

    /* renamed from: f */
    public MediatorLiveData<ArrayList<CooperateNoteMember>> f67592f;

    /* renamed from: g */
    public String f67593g;

    /* renamed from: h */
    public boolean f67594h;

    /* renamed from: i */
    public boolean f67595i;

    /* renamed from: j */
    public String f67596j;

    /* renamed from: k */
    public String f67597k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.AddCooperateNoteMemberViewModel$a */
    public class C18600a implements Observer<C32518b<TData<CooperateNoteMembers>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67598a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67599b;

        public C18600a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67598a = val$mediatorLiveData;
            this.f67599b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateNoteMembers>> tDataListApiResponse) {
            TData<CooperateNoteMembers> tData;
            List listSubList;
            List listSubList2;
            List<CooperateNoteMember> cooperators;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67598a.removeSource(this.f67599b);
            AddCooperateNoteMemberViewModel.this.f67591e.clear();
            AddCooperateNoteMemberViewModel.this.f67590d.clear();
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                CooperateNoteMembers data = tData.getData();
                if (data != null && (cooperators = data.getCooperators()) != null) {
                    AddCooperateNoteMemberViewModel.this.f67590d.addAll(cooperators);
                }
                if (!TextUtils.isEmpty(AddCooperateNoteMemberViewModel.this.f67596j) && !AddCooperateNoteMemberViewModel.this.m73273o()) {
                    CooperateNoteMember cooperateNoteMember = new CooperateNoteMember();
                    cooperateNoteMember.setPuid(AddCooperateNoteMemberViewModel.this.f67596j);
                    if (TextUtils.equals(AddCooperateNoteMemberViewModel.this.f67596j, AccountManager.m97946E().m97969F().getPuid())) {
                        cooperateNoteMember.setName(AccountManager.m97946E().m97969F().getName());
                        cooperateNoteMember.setPic(AccountManager.m97946E().m97969F().getPic());
                    }
                    AddCooperateNoteMemberViewModel.this.f67590d.add(0, cooperateNoteMember);
                }
                if (TextUtils.equals(AddCooperateNoteMemberViewModel.this.f67596j, AccountManager.m97946E().m97969F().getPuid())) {
                    ArrayList arrayList = AddCooperateNoteMemberViewModel.this.f67591e;
                    if (AddCooperateNoteMemberViewModel.this.f67590d.size() <= 9) {
                        listSubList2 = AddCooperateNoteMemberViewModel.this.f67590d;
                    } else {
                        listSubList2 = AddCooperateNoteMemberViewModel.this.f67590d.subList(0, 9);
                    }
                    arrayList.addAll(listSubList2);
                    CooperateNoteMember cooperateNoteMember2 = new CooperateNoteMember();
                    cooperateNoteMember2.setType(1);
                    AddCooperateNoteMemberViewModel.this.f67591e.add(cooperateNoteMember2);
                } else {
                    ArrayList arrayList2 = AddCooperateNoteMemberViewModel.this.f67591e;
                    if (AddCooperateNoteMemberViewModel.this.f67590d.size() <= 10) {
                        listSubList = AddCooperateNoteMemberViewModel.this.f67590d;
                    } else {
                        listSubList = AddCooperateNoteMemberViewModel.this.f67590d.subList(0, 10);
                    }
                    arrayList2.addAll(listSubList);
                }
            }
            this.f67598a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.AddCooperateNoteMemberViewModel$b */
    public class C18601b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67601a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67602b;

        /* renamed from: c */
        public final /* synthetic */ String f67603c;

        public C18601b(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final String val$puid) {
            this.f67601a = val$mediatorLiveData;
            this.f67602b = val$liveData;
            this.f67603c = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataListApiResponse) {
            TData<String> tData;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67601a.removeSource(this.f67602b);
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                AddCooperateNoteMemberViewModel.this.m73278t(this.f67603c);
                AddCooperateNoteMemberViewModel.this.f67592f.postValue(AddCooperateNoteMemberViewModel.this.f67591e);
            }
            this.f67601a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.AddCooperateNoteMemberViewModel$c */
    public class C18602c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ List f67605a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67606b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67607c;

        public C18602c(final List val$cooperateNoteMembers, final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67605a = val$cooperateNoteMembers;
            this.f67606b = val$mediatorLiveData;
            this.f67607c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataListApiResponse) {
            TData<String> tData;
            List listSubList;
            List listSubList2;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                AddCooperateNoteMemberViewModel.this.f67590d.addAll(this.f67605a);
                if (AddCooperateNoteMemberViewModel.this.f67591e.size() < 10) {
                    AddCooperateNoteMemberViewModel.this.f67591e.clear();
                    if (TextUtils.equals(AddCooperateNoteMemberViewModel.this.f67596j, AccountManager.m97946E().m97969F().getPuid())) {
                        ArrayList arrayList = AddCooperateNoteMemberViewModel.this.f67591e;
                        if (AddCooperateNoteMemberViewModel.this.f67590d.size() <= 9) {
                            listSubList2 = AddCooperateNoteMemberViewModel.this.f67590d;
                        } else {
                            listSubList2 = AddCooperateNoteMemberViewModel.this.f67590d.subList(0, 9);
                        }
                        arrayList.addAll(listSubList2);
                        CooperateNoteMember cooperateNoteMember = new CooperateNoteMember();
                        cooperateNoteMember.setType(1);
                        AddCooperateNoteMemberViewModel.this.f67591e.add(cooperateNoteMember);
                    } else {
                        ArrayList arrayList2 = AddCooperateNoteMemberViewModel.this.f67591e;
                        if (AddCooperateNoteMemberViewModel.this.f67590d.size() <= 10) {
                            listSubList = AddCooperateNoteMemberViewModel.this.f67590d;
                        } else {
                            listSubList = AddCooperateNoteMemberViewModel.this.f67590d.subList(0, 10);
                        }
                        arrayList2.addAll(listSubList);
                    }
                    AddCooperateNoteMemberViewModel.this.f67592f.postValue(AddCooperateNoteMemberViewModel.this.f67591e);
                }
            }
            this.f67606b.removeSource(this.f67607c);
            this.f67606b.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* renamed from: e */
    public LiveData<TData<String>> m73263e(ArrayList<ContactPersonInfo> tempPersons) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = tempPersons.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            CooperateNoteMember cooperateNoteMember = new CooperateNoteMember();
            cooperateNoteMember.setName(next.getName());
            cooperateNoteMember.setPuid(next.getPuid());
            cooperateNoteMember.setPic(next.getPic());
            cooperateNoteMember.setPermission(0);
            arrayList.add(cooperateNoteMember);
            sb2.append(next.getPuid());
            sb2.append(",");
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM133570a = C32824e.m133569f().m133570a(this.f67597k, sb2.toString(), this.f67596j, "");
        mediatorLiveData.addSource(liveDataM133570a, new C18602c(arrayList, mediatorLiveData, liveDataM133570a));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<TData<String>> m73264f(String noteCid, String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM133572c = C32824e.m133569f().m133572c(noteCid, puid, this.f67596j, "");
        mediatorLiveData.addSource(liveDataM133572c, new C18601b(mediatorLiveData, liveDataM133572c, puid));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public ArrayList<CooperateNoteMember> m73265g() {
        return this.f67590d;
    }

    /* renamed from: h */
    public String m73266h() {
        return this.f67596j;
    }

    /* renamed from: i */
    public String m73267i() {
        return this.f67588b;
    }

    /* renamed from: j */
    public MediatorLiveData<ArrayList<CooperateNoteMember>> m73268j() {
        return this.f67592f;
    }

    /* renamed from: k */
    public String m73269k() {
        return this.f67597k;
    }

    /* renamed from: l */
    public ArrayList<CooperateNoteMember> m73270l() {
        return this.f67591e;
    }

    /* renamed from: m */
    public boolean m73271m() {
        return this.f67589c;
    }

    /* renamed from: n */
    public boolean m73272n() {
        ArrayList<CooperateNoteMember> arrayList = this.f67591e;
        return arrayList == null || arrayList.isEmpty();
    }

    /* renamed from: o */
    public boolean m73273o() {
        ArrayList<CooperateNoteMember> arrayList = this.f67590d;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<CooperateNoteMember> it = this.f67590d.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.f67596j, it.next().getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m73274p() {
        return this.f67594h;
    }

    /* renamed from: q */
    public boolean m73275q() {
        return this.f67595i;
    }

    /* renamed from: r */
    public LiveData<TData<CooperateNoteMembers>> m73276r(String noteCid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<CooperateNoteMembers>>> liveDataM133574e = C32824e.m133569f().m133574e(noteCid, "", AccountManager.m97946E().m97969F().getPuid());
        mediatorLiveData.addSource(liveDataM133574e, new C18600a(mediatorLiveData, liveDataM133574e));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public final void m73277s() {
        ArrayList<CooperateNoteMember> arrayList = this.f67591e;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int size = this.f67591e.size() - 1; size >= 0; size--) {
            if (this.f67591e.get(size).getType() == 1) {
                this.f67591e.remove(size);
            }
        }
    }

    /* renamed from: t */
    public void m73278t(String puid) {
        ArrayList<CooperateNoteMember> arrayList = this.f67591e;
        if (arrayList != null && !arrayList.isEmpty() && !TextUtils.isEmpty(puid)) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f67591e.size()) {
                    break;
                }
                CooperateNoteMember cooperateNoteMember = this.f67591e.get(i11);
                if (TextUtils.equals(cooperateNoteMember.getPuid(), puid)) {
                    this.f67591e.remove(cooperateNoteMember);
                    break;
                }
                i11++;
            }
        }
        ArrayList<CooperateNoteMember> arrayList2 = this.f67590d;
        if (arrayList2 == null || arrayList2.isEmpty() || TextUtils.isEmpty(puid)) {
            return;
        }
        for (int i12 = 0; i12 < this.f67590d.size(); i12++) {
            CooperateNoteMember cooperateNoteMember2 = this.f67590d.get(i12);
            if (TextUtils.equals(cooperateNoteMember2.getPuid(), puid)) {
                this.f67590d.remove(cooperateNoteMember2);
                return;
            }
        }
    }

    /* renamed from: u */
    public void m73279u() {
        this.f67593g = "";
        this.f67594h = false;
        this.f67591e.clear();
        this.f67590d.clear();
    }

    /* renamed from: v */
    public void m73280v(boolean choiceModel) {
        this.f67589c = choiceModel;
    }

    /* renamed from: w */
    public void m73281w(String createrPuid) {
        this.f67596j = createrPuid;
    }

    /* renamed from: x */
    public void m73282x(String kw2) {
        this.f67588b = kw2;
    }

    /* renamed from: y */
    public void m73283y(String noteCid) {
        this.f67597k = noteCid;
    }

    /* renamed from: z */
    public void m73284z(boolean searchModel) {
        this.f67595i = searchModel;
    }

    public AddCooperateNoteMemberViewModel(@NonNull Application application) {
        super(application);
        this.f67590d = new ArrayList<>();
        this.f67591e = new ArrayList<>();
        this.f67592f = new MediatorLiveData<>();
        this.f67594h = false;
    }

    /* renamed from: A */
    public LiveData<TData<String>> m73262A(Note note) {
        return C32822c.m133533b().m133537f(getApplication(), note);
    }
}
