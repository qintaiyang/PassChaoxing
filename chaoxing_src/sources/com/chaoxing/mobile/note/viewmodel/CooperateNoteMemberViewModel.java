package com.chaoxing.mobile.note.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.note.bean.CooperateNoteMember;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32824e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateNoteMemberViewModel extends AndroidViewModel {

    /* renamed from: k */
    public static int f67609k = 100;

    /* renamed from: a */
    public String f67610a;

    /* renamed from: b */
    public boolean f67611b;

    /* renamed from: c */
    public ArrayList<CooperateNoteMember> f67612c;

    /* renamed from: d */
    public MediatorLiveData<ArrayList<CooperateNoteMember>> f67613d;

    /* renamed from: e */
    public String f67614e;

    /* renamed from: f */
    public boolean f67615f;

    /* renamed from: g */
    public boolean f67616g;

    /* renamed from: h */
    public String f67617h;

    /* renamed from: i */
    public String f67618i;

    /* renamed from: j */
    public String f67619j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.CooperateNoteMemberViewModel$a */
    public class C18603a implements Observer<C32518b<TData<CooperateNoteMembers>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67620a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67621b;

        public C18603a(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67620a = val$mediatorLiveData;
            this.f67621b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateNoteMembers>> tDataListApiResponse) {
            TData<CooperateNoteMembers> tData;
            List<CooperateNoteMember> cooperators;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67620a.removeSource(this.f67621b);
            CooperateNoteMemberViewModel.this.f67612c.clear();
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                CooperateNoteMembers data = tData.getData();
                if (data != null && (cooperators = data.getCooperators()) != null) {
                    CooperateNoteMemberViewModel.this.f67612c.addAll(cooperators);
                }
                if (!TextUtils.isEmpty(CooperateNoteMemberViewModel.this.f67617h) && !CooperateNoteMemberViewModel.this.m73303o()) {
                    CooperateNoteMember cooperateNoteMember = new CooperateNoteMember();
                    cooperateNoteMember.setPuid(CooperateNoteMemberViewModel.this.f67617h);
                    if (TextUtils.equals(CooperateNoteMemberViewModel.this.f67617h, AccountManager.m97946E().m97969F().getPuid())) {
                        cooperateNoteMember.setName(AccountManager.m97946E().m97969F().getName());
                        cooperateNoteMember.setPic(AccountManager.m97946E().m97969F().getPic());
                    }
                    CooperateNoteMemberViewModel.this.f67612c.add(0, cooperateNoteMember);
                }
            }
            this.f67620a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.CooperateNoteMemberViewModel$b */
    public class C18604b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67623a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67624b;

        /* renamed from: c */
        public final /* synthetic */ String f67625c;

        public C18604b(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final String val$toPuid) {
            this.f67623a = val$mediatorLiveData;
            this.f67624b = val$liveData;
            this.f67625c = val$toPuid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataListApiResponse) {
            TData<String> tData;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67623a.removeSource(this.f67624b);
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                CooperateNoteMemberViewModel.this.f67617h = this.f67625c;
                CooperateNoteMemberViewModel.this.f67613d.postValue(CooperateNoteMemberViewModel.this.f67612c);
            }
            this.f67623a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.CooperateNoteMemberViewModel$c */
    public class C18605c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67627a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67628b;

        /* renamed from: c */
        public final /* synthetic */ String f67629c;

        public C18605c(final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData, final String val$puid) {
            this.f67627a = val$mediatorLiveData;
            this.f67628b = val$liveData;
            this.f67629c = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataListApiResponse) {
            TData<String> tData;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            this.f67627a.removeSource(this.f67628b);
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                CooperateNoteMemberViewModel.this.m73307s(this.f67629c);
                CooperateNoteMemberViewModel.this.f67613d.postValue(CooperateNoteMemberViewModel.this.f67612c);
            }
            this.f67627a.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.CooperateNoteMemberViewModel$d */
    public class C18606d implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ List f67631a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f67632b;

        /* renamed from: c */
        public final /* synthetic */ LiveData f67633c;

        public C18606d(final List val$cooperateNoteMembers, final MediatorLiveData val$mediatorLiveData, final LiveData val$liveData) {
            this.f67631a = val$cooperateNoteMembers;
            this.f67632b = val$mediatorLiveData;
            this.f67633c = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataListApiResponse) {
            TData<String> tData;
            if (tDataListApiResponse.m132375f()) {
                return;
            }
            if (tDataListApiResponse.m132376g() && (tData = tDataListApiResponse.f125855c) != null && tData.getResult() == 1) {
                CooperateNoteMemberViewModel.this.f67612c.addAll(this.f67631a);
                CooperateNoteMemberViewModel.this.f67613d.postValue(CooperateNoteMemberViewModel.this.f67612c);
            }
            this.f67632b.removeSource(this.f67633c);
            this.f67632b.postValue(tDataListApiResponse.f125855c);
        }
    }

    /* renamed from: A */
    public LiveData<TData<String>> m73292A(String toPuid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM133577i = C32824e.m133569f().m133577i(this.f67619j, this.f67617h, toPuid);
        mediatorLiveData.addSource(liveDataM133577i, new C18604b(mediatorLiveData, liveDataM133577i, toPuid));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TData<String>> m73293e(ArrayList<ContactPersonInfo> tempPersons) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = tempPersons.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            Iterator<CooperateNoteMember> it2 = this.f67612c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    CooperateNoteMember cooperateNoteMember = new CooperateNoteMember();
                    cooperateNoteMember.setName(next.getName());
                    cooperateNoteMember.setPuid(next.getPuid());
                    cooperateNoteMember.setPic(next.getPic());
                    cooperateNoteMember.setPermission(0);
                    arrayList.add(cooperateNoteMember);
                    sb2.append(next.getPuid());
                    sb2.append(",");
                    break;
                }
                if (TextUtils.equals(next.getPuid(), it2.next().getPuid())) {
                    break;
                }
            }
        }
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(this.f67618i)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.f67618i);
                jSONObject.put("resourceType", 0);
                jSONArray.put(jSONObject);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.f67619j)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("cid", this.f67619j);
                jSONObject2.put("resourceType", 3);
                jSONArray.put(jSONObject2);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<String>>> liveDataM133570a = C32824e.m133569f().m133570a("", sb2.toString(), this.f67617h, jSONArray.toString());
        mediatorLiveData.addSource(liveDataM133570a, new C18606d(arrayList, mediatorLiveData, liveDataM133570a));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<TData<String>> m73294f(String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(this.f67618i)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", this.f67618i);
                jSONObject.put("resourceType", 0);
                jSONArray.put(jSONObject);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.f67619j)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("cid", this.f67619j);
                jSONObject2.put("resourceType", 3);
                jSONArray.put(jSONObject2);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        LiveData<C32518b<TData<String>>> liveDataM133572c = C32824e.m133569f().m133572c("", puid, this.f67617h, jSONArray.toString());
        mediatorLiveData.addSource(liveDataM133572c, new C18605c(mediatorLiveData, liveDataM133572c, puid));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public String m73295g() {
        return this.f67617h;
    }

    /* renamed from: h */
    public String m73296h() {
        return this.f67610a;
    }

    /* renamed from: i */
    public MediatorLiveData<ArrayList<CooperateNoteMember>> m73297i() {
        return this.f67613d;
    }

    /* renamed from: j */
    public String m73298j() {
        return this.f67619j;
    }

    /* renamed from: k */
    public String m73299k() {
        return this.f67618i;
    }

    /* renamed from: l */
    public ArrayList<CooperateNoteMember> m73300l() {
        return this.f67612c;
    }

    /* renamed from: m */
    public boolean m73301m() {
        return this.f67611b;
    }

    /* renamed from: n */
    public boolean m73302n() {
        ArrayList<CooperateNoteMember> arrayList = this.f67612c;
        return arrayList == null || arrayList.isEmpty();
    }

    /* renamed from: o */
    public boolean m73303o() {
        ArrayList<CooperateNoteMember> arrayList = this.f67612c;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<CooperateNoteMember> it = this.f67612c.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(this.f67617h, it.next().getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m73304p() {
        return this.f67615f;
    }

    /* renamed from: q */
    public boolean m73305q() {
        return this.f67616g;
    }

    /* renamed from: r */
    public LiveData<TData<CooperateNoteMembers>> m73306r() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TData<CooperateNoteMembers>>> liveDataM133574e = C32824e.m133569f().m133574e(this.f67618i, this.f67619j, AccountManager.m97946E().m97969F().getPuid());
        mediatorLiveData.addSource(liveDataM133574e, new C18603a(mediatorLiveData, liveDataM133574e));
        return mediatorLiveData;
    }

    /* renamed from: s */
    public void m73307s(String puid) {
        ArrayList<CooperateNoteMember> arrayList = this.f67612c;
        if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(puid)) {
            return;
        }
        for (int i11 = 0; i11 < this.f67612c.size(); i11++) {
            CooperateNoteMember cooperateNoteMember = this.f67612c.get(i11);
            if (TextUtils.equals(cooperateNoteMember.getPuid(), puid)) {
                this.f67612c.remove(cooperateNoteMember);
                return;
            }
        }
    }

    /* renamed from: t */
    public void m73308t() {
        this.f67614e = "";
        this.f67615f = false;
        this.f67612c.clear();
    }

    /* renamed from: u */
    public void m73309u(boolean choiceModel) {
        this.f67611b = choiceModel;
    }

    /* renamed from: v */
    public void m73310v(String createrPuid) {
        this.f67617h = createrPuid;
    }

    /* renamed from: w */
    public void m73311w(String kw2) {
        this.f67610a = kw2;
    }

    /* renamed from: x */
    public void m73312x(String noteBookCid) {
        this.f67619j = noteBookCid;
    }

    /* renamed from: y */
    public void m73313y(String noteCid) {
        this.f67618i = noteCid;
    }

    /* renamed from: z */
    public void m73314z(boolean searchModel) {
        this.f67616g = searchModel;
    }

    public CooperateNoteMemberViewModel(@NonNull Application application) {
        super(application);
        this.f67612c = new ArrayList<>();
        this.f67613d = new MediatorLiveData<>();
        this.f67615f = false;
    }
}
