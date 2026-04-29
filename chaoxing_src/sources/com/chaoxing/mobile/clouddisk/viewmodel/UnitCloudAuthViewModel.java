package com.chaoxing.mobile.clouddisk.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUserListResponse;
import com.chaoxing.mobile.clouddisk.bean.UnitPerson;
import com.chaoxing.mobile.clouddisk.p219ui.UnitCloudAuthUsersActivity;
import com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudAuthViewModel;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import nf.C37951h;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitCloudAuthViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C37951h f36607a;

    /* renamed from: b */
    public UnitCloudAuthUsersActivity.Params f36608b;

    /* renamed from: c */
    public ArrayList<ContactPersonInfo> f36609c;

    /* renamed from: d */
    public List<ContactsDepartmentInfo> f36610d;

    /* renamed from: e */
    public MediatorLiveData<List<UnitPerson>> f36611e;

    /* renamed from: f */
    public MediatorLiveData<Boolean> f36612f;

    /* renamed from: g */
    public MediatorLiveData<String> f36613g;

    /* renamed from: h */
    public MediatorLiveData<Boolean> f36614h;

    /* renamed from: i */
    public List<UnitPerson> f36615i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.UnitCloudAuthViewModel$a */
    public class C10847a implements Observer<C32518b<CloudUserListResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36616a;

        public C10847a(final LiveData val$liveData) {
            this.f36616a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUserListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                UnitCloudAuthViewModel.this.f36612f.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                UnitCloudAuthViewModel.this.f36612f.postValue(Boolean.FALSE);
                UnitCloudAuthViewModel.this.f36611e.removeSource(this.f36616a);
                CloudUserListResponse cloudUserListResponse = apiResponse.f125855c;
                if (cloudUserListResponse != null && cloudUserListResponse.getResult() && apiResponse.f125855c.getData() != null) {
                    UnitCloudAuthViewModel.this.f36615i.clear();
                    if (apiResponse.f125855c.getAdminAuthFolder() != null) {
                        UnitCloudAuthViewModel.this.f36615i.add(apiResponse.f125855c.getAdminAuthFolder());
                    }
                    UnitCloudAuthViewModel.this.f36615i.addAll(apiResponse.f125855c.getData());
                    UnitCloudAuthViewModel.this.f36611e.postValue(UnitCloudAuthViewModel.this.f36615i);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                UnitCloudAuthViewModel.this.f36612f.postValue(Boolean.FALSE);
            }
        }
    }

    /* renamed from: f */
    public void m41336f(ArrayList<ContactPersonInfo> selectedItems, ArrayList<ContactsDepartmentInfo> departments) {
        this.f36609c.clear();
        this.f36609c.addAll(selectedItems);
        this.f36610d.clear();
        this.f36610d.addAll(departments);
        if (this.f36609c.isEmpty() && this.f36610d.isEmpty()) {
            return;
        }
        C37951h c37951h = this.f36607a;
        UnitCloudAuthUsersActivity.Params params = this.f36608b;
        String str = params.fid;
        CloudDiskFile1 cloudDiskFile1 = params.folder;
        final LiveData<C32518b<CloudBaseResponse>> liveDataM156314a = c37951h.m156314a(str, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0", this.f36608b.mirrorConfig, m41338h());
        this.f36614h.addSource(liveDataM156314a, new Observer() { // from class: rf.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudAuthViewModel.m41332b(this.f143564a, liveDataM156314a, (C32518b) obj);
            }
        });
    }

    /* renamed from: g */
    public void m41337g(UnitPerson person) {
        C37951h c37951h = this.f36607a;
        UnitCloudAuthUsersActivity.Params params = this.f36608b;
        String str = params.fid;
        CloudDiskFile1 cloudDiskFile1 = params.folder;
        final LiveData<C32518b<CloudBaseResponse>> liveDataM156315b = c37951h.m156315b(str, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0", this.f36608b.mirrorConfig, person.getId());
        this.f36614h.addSource(liveDataM156315b, new Observer() { // from class: rf.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UnitCloudAuthViewModel.m41331a(this.f143562a, liveDataM156315b, (C32518b) obj);
            }
        });
    }

    /* renamed from: h */
    public final String m41338h() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<ContactPersonInfo> it = this.f36609c.iterator();
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("role", 4);
                jSONObject.put("id", next.getPuid());
                jSONArray.put(jSONObject);
            }
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f36610d) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("role", 3);
                jSONObject2.put("id", contactsDepartmentInfo.getId());
                jSONArray.put(jSONObject2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONArray.toString();
    }

    /* renamed from: i */
    public void m41339i() {
        C37951h c37951h = this.f36607a;
        UnitCloudAuthUsersActivity.Params params = this.f36608b;
        String str = params.fid;
        CloudDiskFile1 cloudDiskFile1 = params.folder;
        LiveData<C32518b<CloudUserListResponse>> liveDataM156316c = c37951h.m156316c(str, cloudDiskFile1 != null ? cloudDiskFile1.getResid() : "0", this.f36608b.mirrorConfig);
        this.f36611e.addSource(liveDataM156316c, new C10847a(liveDataM156316c));
    }

    /* renamed from: j */
    public UnitCloudAuthUsersActivity.Params m41340j() {
        return this.f36608b;
    }

    /* renamed from: k */
    public MediatorLiveData<Boolean> m41341k() {
        return this.f36614h;
    }

    /* renamed from: l */
    public MediatorLiveData<Boolean> m41342l() {
        return this.f36612f;
    }

    /* renamed from: m */
    public MediatorLiveData<String> m41343m() {
        return this.f36613g;
    }

    /* renamed from: n */
    public MediatorLiveData<List<UnitPerson>> m41344n() {
        return this.f36611e;
    }

    /* renamed from: o */
    public void m41345o(UnitCloudAuthUsersActivity.Params params) {
        if (params.mirrorConfig == null) {
            params.mirrorConfig = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");
        }
        this.f36608b = params;
    }

    /* renamed from: p */
    public void m41346p(UnitPerson person) {
        Iterator<UnitPerson> it = this.f36615i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UnitPerson next = it.next();
            if (Objects.equals(person.getId(), next.getId())) {
                next.setAudit(person.getAudit());
                next.setEdit(person.getEdit());
                next.setOpen(person.getOpen());
                next.setCreate(person.getCreate());
                next.setUpload(person.getUpload());
                next.setDelete(person.getDelete());
                next.setDownload(person.getDownload());
                next.setSave(person.getSave());
                next.setForward(person.getForward());
                next.setRename(person.getRename());
                next.setMove(person.getMove());
                break;
            }
        }
        this.f36611e.postValue(this.f36615i);
    }

    public UnitCloudAuthViewModel(@NonNull Application application) {
        super(application);
        this.f36609c = new ArrayList<>();
        this.f36610d = new ArrayList();
        this.f36611e = new MediatorLiveData<>();
        this.f36612f = new MediatorLiveData<>();
        this.f36613g = new MediatorLiveData<>();
        this.f36614h = new MediatorLiveData<>();
        this.f36615i = new ArrayList();
        this.f36607a = new C37951h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m41331a(UnitCloudAuthViewModel unitCloudAuthViewModel, LiveData liveData, C32518b c32518b) {
        unitCloudAuthViewModel.getClass();
        if (c32518b.m132375f()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.TRUE);
            return;
        }
        if (c32518b.m132376g()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.FALSE);
            unitCloudAuthViewModel.f36614h.removeSource(liveData);
            unitCloudAuthViewModel.f36614h.postValue(Boolean.TRUE);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                String msg = ((CloudBaseResponse) t11).getMsg();
                if (((CloudBaseResponse) c32518b.f125855c).getResult()) {
                    if (C33960f.m137129e(msg)) {
                        msg = "操作成功";
                    }
                } else if (C33960f.m137129e(msg)) {
                    msg = "操作失败";
                }
                unitCloudAuthViewModel.f36613g.setValue(msg);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m41332b(UnitCloudAuthViewModel unitCloudAuthViewModel, LiveData liveData, C32518b c32518b) {
        unitCloudAuthViewModel.getClass();
        if (c32518b.m132375f()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.TRUE);
            return;
        }
        if (c32518b.m132376g()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.FALSE);
            unitCloudAuthViewModel.f36614h.removeSource(liveData);
            unitCloudAuthViewModel.f36614h.postValue(Boolean.TRUE);
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                String msg = ((CloudBaseResponse) t11).getMsg();
                if (((CloudBaseResponse) c32518b.f125855c).getResult()) {
                    if (C33960f.m137129e(msg)) {
                        msg = "操作成功";
                    }
                } else if (C33960f.m137129e(msg)) {
                    msg = "操作失败";
                }
                unitCloudAuthViewModel.f36613g.setValue(msg);
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            unitCloudAuthViewModel.f36612f.postValue(Boolean.FALSE);
        }
    }
}
