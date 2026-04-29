package com.chaoxing.mobile.user.settings;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.PagingData;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.bean.UserGroup;
import com.chaoxing.mobile.user.settings.RemarkSettingsViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.mine.C24686g;
import com.fanzhou.task.C26058b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import p1093xo.C41447d;
import p1129yo.C41732r0;
import p678j9.C35097h;
import p678j9.C35109t;
import p693js.C35189c;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemarkSettingsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public RemarkSettingsParams f84041a;

    /* renamed from: b */
    public final C24686g f84042b;

    /* renamed from: c */
    public final MutableLiveData<User> f84043c;

    /* renamed from: d */
    public final MediatorLiveData<FollowStatus> f84044d;

    /* renamed from: e */
    public final MediatorLiveData<String> f84045e;

    /* renamed from: f */
    public final MutableLiveData<List<PersonGroup>> f84046f;

    /* renamed from: g */
    public final MutableLiveData<List<PersonGroup>> f84047g;

    /* renamed from: h */
    public final MutableLiveData<String> f84048h;

    /* renamed from: i */
    public final MutableLiveData<List<PersonGroup>> f84049i;

    /* renamed from: j */
    public final MutableLiveData<String> f84050j;

    /* renamed from: k */
    public final LiveData<Boolean> f84051k;

    /* renamed from: l */
    public final MutableLiveData<Boolean> f84052l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.RemarkSettingsViewModel$a */
    public class C22748a extends C26058b {
        public C22748a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            RemarkSettingsViewModel.this.f84047g.postValue(new ArrayList(C24207u.m98747O()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m91187a(RemarkSettingsViewModel remarkSettingsViewModel, LiveData liveData, C35109t c35109t) {
        remarkSettingsViewModel.f84044d.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            remarkSettingsViewModel.f84044d.postValue((FollowStatus) ((ResponseData) c35109t.m139286g()).data);
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m91195i(RemarkSettingsViewModel remarkSettingsViewModel, String str, List list, List list2, List list3, MediatorLiveData mediatorLiveData, C35109t c35109t) {
        if (str != null) {
            remarkSettingsViewModel.m91197A(str);
        }
        remarkSettingsViewModel.m91213z(list, list2, list3);
        mediatorLiveData.postValue(c35109t);
    }

    /* renamed from: k */
    public void m91198k(String name) {
        String strTrim = name != null ? name.trim() : null;
        if (strTrim == null || strTrim.isEmpty() || m91202o(strTrim)) {
            return;
        }
        PersonGroup personGroup = new PersonGroup();
        personGroup.setName(strTrim);
        List<PersonGroup> value = this.f84049i.getValue();
        Objects.requireNonNull(value);
        ArrayList arrayList = new ArrayList(value);
        arrayList.add(personGroup);
        this.f84049i.postValue(arrayList);
    }

    /* renamed from: l */
    public final List<ContactPersonInfo> m91199l(List<Long> groupIds, User user) {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = groupIds.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setGid((int) jLongValue);
            contactPersonInfo.setUid(user.getUid());
            contactPersonInfo.setPuid(user.getPuid());
            contactPersonInfo.setName(user.getName());
            contactPersonInfo.setSex(user.getSex());
            contactPersonInfo.setPic(user.getPic());
            contactPersonInfo.setFid(user.getFid() + "");
            contactPersonInfo.setDept(user.getDept());
            contactPersonInfo.setPhone(user.getPhone());
            contactPersonInfo.setEmail(user.getEmail());
            contactPersonInfo.setSchoolname(user.getSchoolname());
            contactPersonInfo.setAttentionTime(System.currentTimeMillis());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    /* renamed from: n */
    public boolean m91201n() {
        FollowStatus value = this.f84044d.getValue();
        if (value != null) {
            return value.isFollower();
        }
        return false;
    }

    /* renamed from: o */
    public boolean m91202o(String name) {
        String strTrim = name != null ? name.trim() : null;
        List<PersonGroup> value = this.f84049i.getValue();
        Objects.requireNonNull(value);
        Iterator<PersonGroup> it = value.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getName(), strTrim)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m91203p() {
        String value = this.f84050j.getValue();
        List<PersonGroup> value2 = this.f84049i.getValue();
        Objects.requireNonNull(value2);
        ArrayList<PersonGroup> arrayList = new ArrayList(value2);
        List<PersonGroup> value3 = this.f84046f.getValue();
        Objects.requireNonNull(value3);
        ArrayList arrayList2 = new ArrayList(value3);
        if (value != null && !value.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    PersonGroup personGroup = new PersonGroup();
                    personGroup.setName(value);
                    arrayList.add(personGroup);
                    break;
                }
                if (Objects.equals(((PersonGroup) it.next()).getName(), value)) {
                    break;
                }
            }
        }
        boolean z11 = arrayList2.size() != arrayList.size();
        if (!z11) {
            for (PersonGroup personGroup2 : arrayList) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (Objects.equals(((PersonGroup) it2.next()).getName(), personGroup2.getName())) {
                        break;
                    }
                }
                return true;
            }
        }
        return z11;
    }

    /* renamed from: q */
    public final boolean m91204q() {
        return !Objects.equals(this.f84048h.getValue() != null ? this.f84048h.getValue() : "", this.f84045e.getValue() != null ? this.f84045e.getValue() : "");
    }

    /* renamed from: r */
    public void m91205r() {
        List<PersonGroup> value = this.f84046f.getValue();
        Objects.requireNonNull(value);
        ArrayList<PersonGroup> arrayList = new ArrayList(value);
        ArrayList arrayList2 = new ArrayList(C24207u.m98746M(getApplication()).m98809W(this.f84041a.puid));
        List<PersonGroup> value2 = this.f84049i.getValue();
        Objects.requireNonNull(value2);
        ArrayList arrayList3 = new ArrayList(value2);
        for (PersonGroup personGroup : arrayList) {
            Iterator it = arrayList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Objects.equals(((PersonGroup) it.next()).getName(), personGroup.getName())) {
                        it.remove();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            PersonGroup personGroup2 = (PersonGroup) it2.next();
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (Objects.equals(((PersonGroup) it3.next()).getName(), personGroup2.getName())) {
                        it2.remove();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        arrayList3.addAll(0, arrayList2);
        this.f84046f.postValue(arrayList2);
        this.f84049i.postValue(arrayList3);
    }

    /* renamed from: t */
    public void m91207t() {
        final LiveData<C35109t<ResponseData<FollowStatus>>> liveDataM167780e = C41447d.m167780e(this.f84041a.puid, null);
        this.f84044d.addSource(liveDataM167780e, new Observer() { // from class: yo.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsViewModel.m91187a(this.f151331a, liveDataM167780e, (C35109t) obj);
            }
        });
    }

    /* renamed from: u */
    public void m91208u() {
        LiveData<String> liveDataM101041q = this.f84042b.m101041q(getApplication(), this.f84041a.puid);
        MediatorLiveData<String> mediatorLiveData = this.f84045e;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(liveDataM101041q, new C41732r0(mediatorLiveData));
    }

    /* renamed from: w */
    public void m91210w(String name) {
        String strTrim = name != null ? name.trim() : null;
        if (strTrim == null || strTrim.isEmpty()) {
            List<PersonGroup> value = this.f84049i.getValue();
            Objects.requireNonNull(value);
            List<PersonGroup> list = value;
            if (list.isEmpty()) {
                return;
            }
            list.remove(list.size() - 1);
            this.f84049i.postValue(list);
            return;
        }
        String strTrim2 = strTrim.trim();
        List<PersonGroup> value2 = this.f84049i.getValue();
        Objects.requireNonNull(value2);
        List<PersonGroup> list2 = value2;
        Iterator<PersonGroup> it = list2.iterator();
        while (it.hasNext()) {
            if (Objects.equals(strTrim2, it.next().getName())) {
                it.remove();
                this.f84049i.postValue(list2);
                return;
            }
        }
    }

    /* renamed from: x */
    public LiveData<C35109t<ResponseData<PagingData<UserGroup, Void>>>> m91211x() {
        PersonGroup next;
        C35097h c35097h = new C35097h();
        c35097h.m139256a("puid", AccountManager.m97946E().m97969F().getPuid()).m139256a("tofollowPuid", this.f84041a.puid);
        final String value = m91204q() ? this.f84048h.getValue() : null;
        c35097h.m139256a("alias", value);
        List<PersonGroup> value2 = this.f84046f.getValue();
        Objects.requireNonNull(value2);
        List<PersonGroup> list = value2;
        List<PersonGroup> value3 = this.f84047g.getValue();
        Objects.requireNonNull(value3);
        List<PersonGroup> list2 = value3;
        List<PersonGroup> value4 = this.f84049i.getValue();
        Objects.requireNonNull(value4);
        ArrayList<PersonGroup> arrayList = new ArrayList(value4);
        String value5 = this.f84050j.getValue();
        if (value5 != null && !value5.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    PersonGroup personGroup = new PersonGroup();
                    personGroup.setName(value5);
                    arrayList.add(personGroup);
                    break;
                }
                if (Objects.equals(((PersonGroup) it.next()).getName(), value5)) {
                    break;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList();
        for (PersonGroup personGroup2 : arrayList) {
            Iterator<PersonGroup> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (Objects.equals(personGroup2.getName(), it2.next().getName())) {
                        break;
                    }
                } else {
                    Iterator<PersonGroup> it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        if (Objects.equals(next.getName(), personGroup2.getName())) {
                            break;
                        }
                    }
                    if (next != null) {
                        arrayList3.add(Long.valueOf(next.getId()));
                    } else {
                        arrayList2.add(personGroup2.getName());
                    }
                }
            }
        }
        for (PersonGroup personGroup3 : list) {
            Iterator it4 = arrayList.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    arrayList4.add(Long.valueOf(personGroup3.getId()));
                    break;
                }
                if (Objects.equals(((PersonGroup) it4.next()).getName(), personGroup3.getName())) {
                    break;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                jSONArray.put((String) it5.next());
            }
            c35097h.m139256a("gnames", jSONArray.toString());
        }
        if (!arrayList3.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                jSONArray2.put((Long) it6.next());
            }
            c35097h.m139256a("cgids", jSONArray2.toString());
        }
        if (!arrayList4.isEmpty()) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                jSONArray3.put((Long) it7.next());
            }
            c35097h.m139256a("dgids", jSONArray3.toString());
        }
        final LiveData<C35109t<ResponseData<PagingData<UserGroup, Void>>>> liveDataM167786k = C41447d.m167786k(c35097h.m139258c());
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM167786k, new Observer() { // from class: yo.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsViewModel.m91189c(this.f151375a, mediatorLiveData, liveDataM167786k, value, arrayList3, arrayList4, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: y */
    public void m91212y(RemarkSettingsParams params) {
        this.f84041a = params;
    }

    public RemarkSettingsViewModel(@NonNull Application application) {
        super(application);
        this.f84042b = new C24686g();
        this.f84043c = new MutableLiveData<>();
        this.f84044d = new MediatorLiveData<>();
        MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        this.f84045e = mediatorLiveData;
        MutableLiveData<List<PersonGroup>> mutableLiveData = new MutableLiveData<>(new ArrayList());
        this.f84046f = mutableLiveData;
        this.f84047g = new MutableLiveData<>(new ArrayList());
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.f84048h = mutableLiveData2;
        MutableLiveData<List<PersonGroup>> mutableLiveData3 = new MutableLiveData<>(new ArrayList());
        this.f84049i = mutableLiveData3;
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.f84050j = mutableLiveData4;
        Boolean bool = Boolean.FALSE;
        this.f84052l = new MutableLiveData<>(bool);
        final MediatorLiveData mediatorLiveData2 = new MediatorLiveData(bool);
        mediatorLiveData2.addSource(mediatorLiveData, new Observer() { // from class: yo.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue(Boolean.valueOf(this.f151345a.m91204q()));
            }
        });
        mediatorLiveData2.addSource(mutableLiveData2, new Observer() { // from class: yo.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue(Boolean.valueOf(this.f151348a.m91204q()));
            }
        });
        mediatorLiveData2.addSource(mutableLiveData, new Observer() { // from class: yo.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue(Boolean.valueOf(this.f151353a.m91203p()));
            }
        });
        mediatorLiveData2.addSource(mutableLiveData4, new Observer() { // from class: yo.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue(Boolean.valueOf(this.f151356a.m91203p()));
            }
        });
        mediatorLiveData2.addSource(mutableLiveData3, new Observer() { // from class: yo.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData2.postValue(Boolean.valueOf(this.f151361a.m91203p()));
            }
        });
        this.f84051k = Transformations.map(mediatorLiveData2, new InterfaceC39210l() { // from class: yo.x0
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(this.f151365a.m91200m());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m91189c(final RemarkSettingsViewModel remarkSettingsViewModel, final MediatorLiveData mediatorLiveData, LiveData liveData, final String str, final List list, final List list2, final C35109t c35109t) {
        remarkSettingsViewModel.getClass();
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            final List data = ((PagingData) ((ResponseData) c35109t.m139286g()).data).getData();
            new Thread(new Runnable() { // from class: yo.y0
                @Override // java.lang.Runnable
                public final void run() {
                    RemarkSettingsViewModel.m91195i(this.f151367a, str, data, list, list2, mediatorLiveData, c35109t);
                }
            }).start();
        } else {
            mediatorLiveData.postValue(c35109t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m91192f(RemarkSettingsViewModel remarkSettingsViewModel, MediatorLiveData mediatorLiveData, LiveData liveData, C35109t c35109t) {
        remarkSettingsViewModel.getClass();
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            remarkSettingsViewModel.f84043c.postValue((User) ((ResponseData) c35109t.m139286g()).data);
        }
        mediatorLiveData.postValue(c35109t);
    }

    /* renamed from: A */
    public final void m91197A(String newRemark) {
        try {
            C35189c.m139842N(getApplication()).m139870M0(this.f84041a.puid, newRemark);
            C24207u.m98746M(getApplication()).m98800R0();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public final boolean m91200m() {
        if (!m91204q() && !m91203p()) {
            return false;
        }
        return true;
    }

    /* renamed from: s */
    public void m91206s() {
        C24207u.m98746M(getApplication()).m98833s0(new C22748a());
    }

    /* renamed from: v */
    public LiveData<C35109t<ResponseData<User>>> m91209v() {
        final LiveData<C35109t<ResponseData<User>>> liveDataM167782g = C41447d.m167782g(AccountManager.m97946E().m97969F().getPuid(), this.f84041a.puid, null);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM167782g, new Observer() { // from class: yo.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RemarkSettingsViewModel.m91192f(this.f151335a, mediatorLiveData, liveDataM167782g, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: z */
    public final void m91213z(List<UserGroup> newAddedGroups, List<Long> newAddedGroupIds, List<Long> deletedGroupIds) {
        if (!newAddedGroups.isEmpty() || !newAddedGroupIds.isEmpty() || !deletedGroupIds.isEmpty()) {
            C24207u c24207uM98746M = C24207u.m98746M(getApplication());
            try {
                for (UserGroup userGroup : newAddedGroups) {
                    PersonGroup personGroup = new PersonGroup();
                    personGroup.setId((int) userGroup.getId());
                    personGroup.setName(userGroup.getName());
                    personGroup.setCnt(userGroup.getCnt());
                    personGroup.setInserttime(userGroup.getInserttime());
                    personGroup.setNorder(userGroup.getNorder());
                    personGroup.setUpdatetime(userGroup.getUpdatetime());
                    c24207uM98746M.m98840w(personGroup);
                    newAddedGroupIds.add(Long.valueOf(userGroup.getId()));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            User value = this.f84043c.getValue();
            Objects.requireNonNull(value);
            try {
                List<ContactPersonInfo> listM91199l = m91199l(newAddedGroupIds, value);
                if (!listM91199l.isEmpty()) {
                    c24207uM98746M.m98843y(listM91199l);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            try {
                List<ContactPersonInfo> listM91199l2 = m91199l(deletedGroupIds, value);
                if (!listM91199l2.isEmpty()) {
                    c24207uM98746M.m98773C0(listM91199l2);
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }
}
