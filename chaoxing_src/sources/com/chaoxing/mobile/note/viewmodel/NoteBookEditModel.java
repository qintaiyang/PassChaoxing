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
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jm.C35167g;
import org.json.JSONException;
import org.json.JSONObject;
import p548ek.C32821b;
import p693js.C35187a;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookEditModel extends AndroidViewModel {

    /* renamed from: a */
    public String f67708a;

    /* renamed from: b */
    public String f67709b;

    /* renamed from: c */
    public String f67710c;

    /* renamed from: d */
    public String f67711d;

    /* renamed from: e */
    public int f67712e;

    /* renamed from: f */
    public MediatorLiveData<List<Parcelable>> f67713f;

    /* renamed from: g */
    public MediatorLiveData<Boolean> f67714g;

    /* renamed from: h */
    public List<PersonGroup> f67715h;

    /* renamed from: i */
    public List<ContactPersonInfo> f67716i;

    /* renamed from: j */
    public List<Group> f67717j;

    /* renamed from: k */
    public List<ContactsDepartmentInfo> f67718k;

    /* renamed from: l */
    public boolean f67719l;

    /* renamed from: m */
    public String f67720m;

    /* renamed from: n */
    public boolean f67721n;

    /* renamed from: o */
    public boolean f67722o;

    /* renamed from: p */
    public boolean f67723p;

    /* renamed from: q */
    public boolean f67724q;

    /* renamed from: r */
    public int f67725r;

    /* renamed from: s */
    public NoteBook f67726s;

    /* renamed from: t */
    public NoteBook f67727t;

    /* renamed from: u */
    public NoteBook f67728u;

    /* renamed from: v */
    public double f67729v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$a */
    public class C18619a implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f67730a;

        public C18619a(final LiveData val$liveData) {
            this.f67730a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            TDataList<ContactPersonInfo> tDataList;
            if (!tDataListApiResponse.m132375f()) {
                NoteBookEditModel.this.f67713f.removeSource(this.f67730a);
                if (tDataListApiResponse.m132376g() && (tDataList = tDataListApiResponse.f125855c) != null && tDataList.getResult() == 1 && tDataList.getData().getList() != null) {
                    NoteBookEditModel.this.f67716i.clear();
                    NoteBookEditModel.this.f67716i.addAll(tDataList.getData().getList());
                    NoteBookEditModel.this.m73429Q();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$b */
    public class C18620b implements InterfaceC40499d<List<ContactsDepartmentInfo>> {
        public C18620b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactsDepartmentInfo> contactsDepartmentInfos) {
            NoteBookEditModel.this.f67718k.clear();
            if (contactsDepartmentInfos != null) {
                NoteBookEditModel.this.f67718k.addAll(contactsDepartmentInfos);
            }
            NoteBookEditModel.this.m73429Q();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$c */
    public class C18621c implements InterfaceC40498c<List<ContactsDepartmentInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f67733a;

        public C18621c(final String val$deptIds) {
            this.f67733a = val$deptIds;
        }

        /* renamed from: a */
        public List<ContactsDepartmentInfo> m73464a() {
            ContactsDepartmentInfo contactsDepartmentInfoM139821q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f67733a)) {
                for (String str : this.f67733a.split(",")) {
                    if (!TextUtils.isEmpty(str) && (contactsDepartmentInfoM139821q = C35187a.m139803v(NoteBookEditModel.this.getApplication()).m139821q(str)) != null) {
                        arrayList.add(contactsDepartmentInfoM139821q);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactsDepartmentInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactsDepartmentInfo> listM73464a = m73464a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM73464a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$d */
    public class C18622d implements GroupManager.InterfaceC13811j {

        /* renamed from: a */
        public final /* synthetic */ String[] f67735a;

        public C18622d(final String[] val$strs) {
            this.f67735a = val$strs;
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            String[] strArr;
            if (!result || (strArr = this.f67735a) == null) {
                return;
            }
            NoteBookEditModel.this.m73428P(strArr);
            NoteBookEditModel.this.m73429Q();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$e */
    public class C18623e implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67737a;

        public C18623e(final MediatorLiveData val$liveData) {
            this.f67737a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> stringTData) {
            if (stringTData == null || this.f67737a == null) {
                return;
            }
            if (stringTData.getResult() == 1) {
                C35167g.m139734Q(NoteBookEditModel.this.f67726s.getOpenedState());
            }
            this.f67737a.postValue(stringTData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$f */
    public class C18624f implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f67739a;

        /* renamed from: b */
        public final /* synthetic */ int f67740b;

        /* renamed from: a */
        public TData<String> m73466a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f67739a;
            TData<String> tData = new TData<>();
            if (C26115u.m106829l(str)) {
                tData.setResult(-500);
                tData.setErrorMsg(NoteBookEditModel.this.getApplication().getString(C8207R.string.note_noteisnotempty));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            }
            if (TextUtils.equals(str, NoteBookEditModel.this.getApplication().getString(C8207R.string.comment_draftbox))) {
                tData.setResult(-500);
                tData.setErrorMsg(NoteBookEditModel.this.getApplication().getString(C8207R.string.note_noteisnotmore));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            }
            if (str.equals(NoteBookEditModel.this.f67726s.getName())) {
                z11 = false;
            } else {
                String cid = NoteBookEditModel.this.f67727t != null ? NoteBookEditModel.this.f67727t.getCid() : null;
                NoteBook noteBookM67177D = C17334f.m67173u(NoteBookEditModel.this.getApplication()).m67177D(cid, str);
                if (noteBookM67177D != null && noteBookM67177D.getEditStatus() != 2 && noteBookM67177D.getEditStatus() != 4) {
                    tData.setResult(-500);
                    tData.setErrorMsg(NoteBookEditModel.this.getApplication().getString(C8207R.string.note_noteisnotmore));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tData;
                }
                NoteBookEditModel.this.f67726s.setPcid(cid);
                NoteBookEditModel.this.f67726s.setName(str);
                z11 = true;
            }
            if (NoteBookEditModel.this.f67727t == null) {
                if (NoteBookEditModel.this.f67726s.getOpenedState() != this.f67740b) {
                    NoteBookEditModel.this.f67726s.setOpenedState(this.f67740b);
                    z11 = true;
                }
                if (this.f67740b == 2) {
                    if (!TextUtils.equals(NoteBookEditModel.this.f67708a, NoteBookEditModel.this.f67726s.getFriendsGroupIds())) {
                        NoteBookEditModel.this.f67726s.setFriendsGroupIds(NoteBookEditModel.this.f67708a);
                        z11 = true;
                    }
                    if (!TextUtils.equals(NoteBookEditModel.this.f67709b, NoteBookEditModel.this.f67726s.getCircleGroupIds())) {
                        NoteBookEditModel.this.f67726s.setCircleGroupIds(NoteBookEditModel.this.f67709b);
                        z11 = true;
                    }
                    if (!TextUtils.equals(NoteBookEditModel.this.f67710c, NoteBookEditModel.this.f67726s.getDeptIds())) {
                        NoteBookEditModel.this.f67726s.setDeptIds(NoteBookEditModel.this.f67710c);
                        z11 = true;
                    }
                    if (!TextUtils.equals(NoteBookEditModel.this.f67711d, NoteBookEditModel.this.f67726s.getUsersGroupId())) {
                        NoteBookEditModel.this.f67726s.setUsersGroupId(NoteBookEditModel.this.f67711d);
                        z11 = true;
                    }
                    if (!TextUtils.equals(NoteBookEditModel.this.f67720m, NoteBookEditModel.this.f67726s.getIntroduce())) {
                        NoteBookEditModel.this.f67726s.setIntroduce(NoteBookEditModel.this.f67720m);
                        z11 = true;
                    }
                    if (TextUtils.isEmpty(NoteBookEditModel.this.f67708a) && TextUtils.isEmpty(NoteBookEditModel.this.f67709b) && TextUtils.isEmpty(NoteBookEditModel.this.f67710c) && TextUtils.isEmpty(NoteBookEditModel.this.f67726s.getUsersGroupId()) && this.f67740b == 2) {
                        tData.setResult(-500);
                        tData.setErrorMsg("请选择共享小组或者个人");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tData;
                    }
                } else {
                    NoteBookEditModel.this.f67726s.setFriendsGroupIds("");
                    NoteBookEditModel.this.f67726s.setCircleGroupIds("");
                    NoteBookEditModel.this.f67726s.setDeptIds("");
                    NoteBookEditModel.this.f67726s.setUsersGroupId("");
                    NoteBookEditModel.this.f67726s.setIntroduce("");
                }
                NoteBookEditModel.this.f67726s.setLevel(1);
            } else {
                if (!NoteBookEditModel.this.f67719l) {
                    NoteBookEditModel.this.f67726s.setOpenedState(NoteBookEditModel.this.f67727t.getOpenedState());
                    NoteBookEditModel.this.f67726s.setFriendsGroupIds(NoteBookEditModel.this.f67727t.getFriendsGroupIds());
                    NoteBookEditModel.this.f67726s.setCircleGroupIds(NoteBookEditModel.this.f67727t.getCircleGroupIds());
                    NoteBookEditModel.this.f67726s.setUsersGroupId(NoteBookEditModel.this.f67727t.getUsersGroupId());
                    NoteBookEditModel.this.f67726s.setDeptIds(NoteBookEditModel.this.f67727t.getDeptIds());
                    NoteBookEditModel.this.f67726s.setTag(NoteBookEditModel.this.f67727t.getTag());
                    NoteBookEditModel.this.f67726s.setIntroduce(NoteBookEditModel.this.f67727t.getIntroduce());
                    NoteBookEditModel.this.f67726s.setLevel(NoteBookEditModel.this.f67727t.getLevel() + 1);
                    NoteBookEditModel.this.f67726s.setOperable(NoteBookEditModel.this.f67727t.getOperable());
                    NoteBookEditModel.this.f67726s.setDisplayable(NoteBookEditModel.this.f67727t.getDisplayable());
                }
                if (NoteBookEditModel.this.f67727t.getCategory() == 5 || NoteBookEditModel.this.f67727t.getCategory() == 6) {
                    NoteBookEditModel.this.f67726s.setCategory(6);
                    if (NoteBookEditModel.this.f67729v != 0.0d) {
                        NoteBookEditModel.this.f67726s.setSort(NoteBookEditModel.this.f67729v);
                    } else if (NoteBookEditModel.this.f67726s.getSort() == 0.0d) {
                        NoteBookEditModel.this.f67726s.setSort(C17334f.m67173u(NoteBookEditModel.this.getApplication()).m67232z(NoteBookEditModel.this.f67727t.getCid()) + 1.0d);
                    }
                }
            }
            if (z11) {
                tData.setResult(1);
                C17334f.m67173u(NoteBookEditModel.this.getApplication()).m67189R(NoteBookEditModel.this.f67726s);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        public C18624f(final String val$newName, final int val$openState) {
            this.f67739a = val$newName;
            this.f67740b = val$openState;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM73466a = m73466a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM73466a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$g */
    public class C18625g implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67742a;

        public C18625g(final MediatorLiveData val$liveData) {
            this.f67742a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            if (data != null && data.getResult() == 1) {
                C17373o.m67576n(NoteBookEditModel.this.getApplication()).m67592x();
            }
            MediatorLiveData mediatorLiveData = this.f67742a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(data);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.viewmodel.NoteBookEditModel$h */
    public class C18626h implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f67744a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f67745b;

        public C18626h(final MediatorLiveData val$liveData, final LiveData val$addUserGroupLiveData) {
            this.f67744a = val$liveData;
            this.f67745b = val$addUserGroupLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (!tDataApiResponse.m132375f()) {
                this.f67744a.removeSource(this.f67745b);
                String str = "抱歉，请稍后再试";
                if (tDataApiResponse.m132376g()) {
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData == null) {
                        tData = new TData<>();
                    }
                    if (tData.getResult() == 1 && !TextUtils.isEmpty(tData.getData())) {
                        try {
                            JSONObject jSONObject = new JSONObject(tData.getData());
                            NoteBookEditModel.this.f67711d = jSONObject.optString(C17342n.f61941v, "");
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    } else {
                        String errorMsg = tData.getErrorMsg();
                        if (!C26117w.m106865q(errorMsg)) {
                            str = errorMsg;
                        }
                        tData.setResult(0);
                        tData.setErrorMsg(str);
                    }
                    this.f67744a.postValue(tData);
                    return;
                }
                if (tDataApiResponse.m132373d()) {
                    TData tData2 = new TData();
                    String message = tDataApiResponse.f125856d.getMessage();
                    if (!C26117w.m106865q(message)) {
                        str = message;
                    }
                    tData2.setResult(0);
                    tData2.setErrorMsg(str);
                    this.f67744a.postValue(tData2);
                }
            }
        }
    }

    /* renamed from: r */
    public void m73453r(ArrayList<ContactPersonInfo> tempPersons) {
        if (tempPersons == null || tempPersons.isEmpty()) {
            tempPersons = C38006a.m156580b(true);
        }
        this.f67721n = true;
        if (!this.f67716i.isEmpty()) {
            if (tempPersons != null && !tempPersons.isEmpty()) {
                int i11 = 0;
                while (i11 < tempPersons.size()) {
                    ContactPersonInfo contactPersonInfo = tempPersons.get(i11);
                    Iterator<ContactPersonInfo> it = this.f67716i.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (TextUtils.equals(contactPersonInfo.getPuid(), it.next().getPuid())) {
                                tempPersons.remove(i11);
                                i11--;
                                break;
                            }
                        }
                    }
                    i11++;
                }
            }
            if (tempPersons != null && !tempPersons.isEmpty()) {
                this.f67716i.addAll(tempPersons);
            }
        } else if (tempPersons != null && !tempPersons.isEmpty()) {
            this.f67716i.clear();
            this.f67716i.addAll(tempPersons);
        }
        m73429Q();
    }

    /* renamed from: A */
    public List<ContactsDepartmentInfo> m73413A() {
        return this.f67718k;
    }

    /* renamed from: B */
    public List<Group> m73414B() {
        return this.f67717j;
    }

    /* renamed from: C */
    public List<PersonGroup> m73415C() {
        return this.f67715h;
    }

    /* renamed from: D */
    public List<ContactPersonInfo> m73416D() {
        return this.f67716i;
    }

    /* renamed from: E */
    public String m73417E() {
        NoteBook noteBook = this.f67726s;
        if (noteBook == null || TextUtils.isEmpty(noteBook.getCid())) {
            C35167g.m139738d();
            NoteBook noteBook2 = this.f67727t;
            return (noteBook2 == null || noteBook2.getCategory() != 5) ? getApplication().getString(C8207R.string.menu_group_list_new_folder) : getApplication().getString(C8207R.string.menu_heji_list_new_folder);
        }
        C35167g.m139727J();
        NoteBook noteBook3 = this.f67727t;
        return (noteBook3 == null || noteBook3.getCategory() != 5) ? getApplication().getString(C8207R.string.note_Edit) : getApplication().getString(C8207R.string.heji_folder_Edit);
    }

    /* renamed from: F */
    public LiveData<TData<String>> m73418F() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", puid);
        if (!TextUtils.isEmpty(this.f67726s.getUsersGroupId())) {
            map.put(C17342n.f61941v, this.f67726s.getUsersGroupId());
        }
        StringBuilder sb2 = new StringBuilder();
        for (ContactPersonInfo contactPersonInfo : this.f67716i) {
            if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                sb2.append(contactPersonInfo.getPuid());
                sb2.append(",");
            }
        }
        map.put("puids", sb2.toString());
        LiveData<C32518b<TData<String>>> liveDataM73454s = m73454s(map);
        mediatorLiveData.addSource(liveDataM73454s, new C18626h(mediatorLiveData, liveDataM73454s));
        return mediatorLiveData;
    }

    /* renamed from: G */
    public String m73419G() {
        return this.f67711d;
    }

    /* renamed from: H */
    public NoteBook m73420H() {
        return this.f67727t;
    }

    /* renamed from: I */
    public boolean m73421I() {
        return this.f67719l;
    }

    /* renamed from: J */
    public void m73422J() {
        if (this.f67727t == null && ServiceAppConfig.getCurConfig().getNotefolderIsPrivate() == 0) {
            m73426N();
            m73424L();
            m73423K();
            m73425M();
        }
    }

    /* renamed from: K */
    public final void m73423K() {
        String deptIds = this.f67726s.getDeptIds();
        if (!TextUtils.isEmpty(deptIds)) {
            C40496a.m164886b().mo31222a(new C18621c(deptIds)).mo31205b(new C18620b());
        } else {
            this.f67718k.clear();
            m73429Q();
        }
    }

    /* renamed from: L */
    public void m73424L() {
        String circleGroupIds = this.f67726s.getCircleGroupIds();
        if (TextUtils.isEmpty(circleGroupIds)) {
            return;
        }
        String[] strArrSplit = circleGroupIds.split(",");
        if (GroupManager.m53092I(getApplication()).m53109C().isEmpty()) {
            GroupManager.m53092I(getApplication()).m53127X(getApplication(), new C18622d(strArrSplit));
        } else if (strArrSplit != null) {
            m73428P(strArrSplit);
            m73429Q();
        }
    }

    /* renamed from: N */
    public final void m73426N() {
        PersonGroup personGroupM98803T;
        String friendsGroupIds = this.f67726s.getFriendsGroupIds();
        this.f67715h.clear();
        if (TextUtils.isEmpty(friendsGroupIds)) {
            return;
        }
        for (String str : friendsGroupIds.split(",")) {
            if (!TextUtils.isEmpty(str) && (personGroupM98803T = C24207u.m98746M(getApplication()).m98803T(str)) != null) {
                this.f67715h.add(personGroupM98803T);
            }
        }
        m73429Q();
    }

    /* renamed from: P */
    public final void m73428P(String[] strs) {
        Group groupM53156u;
        this.f67717j.clear();
        if (strs == null) {
            return;
        }
        for (String str : strs) {
            if (!TextUtils.isEmpty(str) && (groupM53156u = GroupManager.m53092I(getApplication()).m53156u(str)) != null) {
                this.f67717j.add(groupM53156u);
            }
        }
    }

    /* renamed from: Q */
    public void m73429Q() {
        ArrayList arrayList = new ArrayList();
        List<PersonGroup> list = this.f67715h;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(this.f67715h);
        }
        List<Group> list2 = this.f67717j;
        if (list2 != null && !list2.isEmpty()) {
            arrayList.addAll(this.f67717j);
        }
        List<ContactsDepartmentInfo> list3 = this.f67718k;
        if (list3 != null && !list3.isEmpty()) {
            arrayList.addAll(this.f67718k);
        }
        List<ContactPersonInfo> list4 = this.f67716i;
        if (list4 != null && !list4.isEmpty()) {
            arrayList.addAll(this.f67716i);
        }
        this.f67713f.postValue(arrayList);
    }

    /* renamed from: R */
    public void m73430R(Object object) {
        if (object instanceof PersonGroup) {
            this.f67715h.remove(object);
            this.f67723p = true;
        } else if (object instanceof Group) {
            this.f67717j.remove(object);
            this.f67722o = true;
        } else if (object instanceof ContactPersonInfo) {
            this.f67716i.remove(object);
            this.f67721n = true;
        } else if (object instanceof ContactsDepartmentInfo) {
            this.f67718k.remove(object);
            this.f67724q = true;
        }
        m73429Q();
        if (m73457v().getValue() == null || m73457v().getValue().isEmpty()) {
            this.f67723p = false;
            this.f67722o = false;
            this.f67721n = false;
            this.f67724q = false;
        }
    }

    /* renamed from: S */
    public LiveData<TData<String>> m73431S(String newName, int openState) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        m73448k0();
        C40496a.m164886b().mo31222a(new C18624f(newName, openState)).mo31205b(new C18623e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: T */
    public void m73432T(boolean deptChanged) {
        this.f67724q = deptChanged;
    }

    /* renamed from: U */
    public void m73433U(boolean edit) {
        this.f67719l = edit;
    }

    /* renamed from: V */
    public void m73434V(int from) {
        this.f67712e = from;
    }

    /* renamed from: W */
    public void m73435W(boolean groupChanged) {
        this.f67722o = groupChanged;
    }

    /* renamed from: X */
    public void m73436X(NoteBook hejiNoteBook) {
        this.f67728u = hejiNoteBook;
    }

    /* renamed from: Y */
    public void m73437Y(NoteBook mNoteBook) {
        this.f67726s = mNoteBook;
    }

    /* renamed from: Z */
    public void m73438Z(double noteBookSort) {
        this.f67729v = noteBookSort;
    }

    /* renamed from: a0 */
    public void m73439a0(int oldOpenState) {
        this.f67725r = oldOpenState;
    }

    /* renamed from: b0 */
    public void m73440b0(boolean personChanged) {
        this.f67721n = personChanged;
    }

    /* renamed from: c0 */
    public void m73441c0(boolean personGroupChanged) {
        this.f67723p = personGroupChanged;
    }

    public void clear() {
        this.f67713f.postValue(new ArrayList());
    }

    /* renamed from: d0 */
    public void m73442d0(List<ContactsDepartmentInfo> selectDepts) {
        this.f67718k = selectDepts;
    }

    /* renamed from: f0 */
    public void m73443f0(List<Group> selectGroups) {
        this.f67717j = selectGroups;
    }

    /* renamed from: g0 */
    public void m73444g0(List<PersonGroup> selectPersonGroups) {
        this.f67715h = selectPersonGroups;
    }

    /* renamed from: h0 */
    public void m73445h0(List<ContactPersonInfo> selectPersons) {
        this.f67716i = selectPersons;
    }

    /* renamed from: i0 */
    public void m73446i0(String usersGroupId) {
        this.f67711d = usersGroupId;
    }

    /* renamed from: j0 */
    public void m73447j0(NoteBook pNoteBook) {
        this.f67727t = pNoteBook;
    }

    /* renamed from: k0 */
    public final void m73448k0() {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (PersonGroup personGroup : this.f67715h) {
            if (personGroup != null) {
                sb2.append(personGroup.getId() + "");
                sb2.append(",");
                sb3.append(personGroup.getName());
                sb3.append(",");
            }
        }
        if (sb2.length() > 0) {
            this.f67708a = sb2.substring(0, sb2.length() - 1);
        } else {
            this.f67708a = "";
        }
        StringBuilder sb4 = new StringBuilder();
        for (Group group : this.f67717j) {
            if (group != null) {
                sb4.append(group.getId() + "");
                sb4.append(",");
                sb3.append(group.getName());
                sb3.append(",");
            }
        }
        StringBuilder sb5 = new StringBuilder();
        for (ContactsDepartmentInfo contactsDepartmentInfo : this.f67718k) {
            if (contactsDepartmentInfo != null) {
                sb5.append(contactsDepartmentInfo.getId() + "");
                sb5.append(",");
                sb3.append(contactsDepartmentInfo.getName());
                sb3.append(",");
            }
        }
        int i11 = 0;
        for (ContactPersonInfo contactPersonInfo : this.f67716i) {
            if (i11 > 10) {
                break;
            }
            if (contactPersonInfo != null) {
                sb3.append(contactPersonInfo.getShowName());
                sb3.append(",");
            }
            i11++;
        }
        if (sb4.length() > 0) {
            this.f67709b = sb4.substring(0, sb4.length() - 1);
        } else {
            this.f67709b = "";
        }
        if (sb5.length() > 0) {
            this.f67710c = sb5.substring(0, sb5.length() - 1);
        } else {
            this.f67710c = "";
        }
        if (sb3.length() > 0) {
            this.f67720m = sb3.substring(0, sb3.length() - 1);
        } else {
            this.f67720m = "";
        }
    }

    /* renamed from: m0 */
    public LiveData<TData<String>> m73449m0(NoteBook noteBook) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C17373o.m67576n(getApplication()).m67580k(noteBook.getCid(), new C18625g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: o */
    public void m73450o(ArrayList<ContactsDepartmentInfo> tempDepts) {
        if (tempDepts != null) {
            this.f67718k.clear();
            this.f67718k.addAll(tempDepts);
        }
        this.f67724q = true;
        m73429Q();
    }

    /* renamed from: p */
    public void m73451p(ArrayList<Group> tempGroups) {
        if (tempGroups != null) {
            this.f67717j.clear();
            this.f67717j.addAll(tempGroups);
        }
        this.f67722o = true;
        m73429Q();
    }

    /* renamed from: q */
    public void m73452q(ArrayList<PersonGroup> tempPersonGroups) {
        if (tempPersonGroups != null) {
            this.f67715h.clear();
            this.f67715h.addAll(tempPersonGroups);
        }
        this.f67723p = true;
        m73429Q();
    }

    /* renamed from: t */
    public MediatorLiveData<Boolean> m73455t() {
        return this.f67714g;
    }

    /* renamed from: u */
    public int m73456u() {
        return this.f67712e;
    }

    /* renamed from: v */
    public MediatorLiveData<List<Parcelable>> m73457v() {
        return this.f67713f;
    }

    /* renamed from: x */
    public NoteBook m73459x() {
        return this.f67728u;
    }

    /* renamed from: y */
    public NoteBook m73460y() {
        return this.f67726s;
    }

    /* renamed from: z */
    public double m73461z() {
        return this.f67729v;
    }

    public NoteBookEditModel(@NonNull Application application) {
        super(application);
        this.f67713f = new MediatorLiveData<>();
        this.f67714g = new MediatorLiveData<>();
        this.f67715h = new ArrayList();
        this.f67716i = new ArrayList();
        this.f67717j = new ArrayList();
        this.f67718k = new ArrayList();
        this.f67719l = false;
        this.f67720m = "";
        this.f67721n = false;
        this.f67722o = false;
        this.f67723p = false;
        this.f67724q = false;
    }

    /* renamed from: M */
    public final void m73425M() {
        LiveData<C32518b<TDataList<ContactPersonInfo>>> liveDataM73458w = m73458w(AccountManager.m97946E().m97969F().getPuid(), this.f67726s.getUsersGroupId(), 1, 100);
        this.f67713f.addSource(liveDataM73458w, new C18619a(liveDataM73458w));
    }

    /* renamed from: O */
    public void m73427O(String newName, int newOpenedState, boolean isCheckShare) {
        NoteBook noteBook;
        NoteBook noteBook2;
        boolean z11 = false;
        if (!TextUtils.isEmpty(newName) && ((noteBook = this.f67726s) == null || !TextUtils.equals(noteBook.getName(), newName) || this.f67725r != newOpenedState ? !isCheckShare || this.f67723p || this.f67722o || this.f67721n || this.f67724q || this.f67727t != null || (((noteBook2 = this.f67726s) == null || !TextUtils.equals(noteBook2.getName(), newName)) && m73457v().getValue() != null && !m73457v().getValue().isEmpty()) : !isCheckShare || this.f67723p || this.f67722o || this.f67721n || this.f67724q || this.f67727t != null)) {
            z11 = true;
        }
        this.f67714g.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: s */
    public LiveData<C32518b<TData<String>>> m73454s(HashMap<String, String> map) {
        return C32821b.m133529c().m133530a(map);
    }

    /* renamed from: w */
    public LiveData<C32518b<TDataList<ContactPersonInfo>>> m73458w(String puid, String usersGroupId, int page, int pageSize) {
        return C32821b.m133529c().m133531b(puid, usersGroupId, page, pageSize);
    }
}
