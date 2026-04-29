package com.chaoxing.study.contacts.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.ListContactsDepartmentInfo;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.CreateDeptData;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.bean.TRoleGroupDataList;
import com.chaoxing.study.contacts.bean.TRoleInfoDataList;
import com.chaoxing.study.contacts.bean.TRolePersonInfoDataList;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.p294to.TMsgList2;
import de.C32518b;
import java.util.Map;
import ms.C37810e;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactAllViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C37810e f93108a;

    /* renamed from: a */
    public LiveData<TMsg<String>> m100189a(String deptid) {
        return this.f93108a.m155519a(deptid);
    }

    /* renamed from: b */
    public LiveData<TMsg<String>> m100190b(String deptid, Map<String, String> map) {
        return this.f93108a.m155520b(deptid, map);
    }

    /* renamed from: c */
    public LiveData<TData<CreateDeptData.Deptconfig>> m100191c(String deptid) {
        return this.f93108a.m155521c(deptid);
    }

    /* renamed from: d */
    public LiveData<TMsgList2<TList<ContactsDepartmentInfo>>> m100192d(String fid, String pid, String lastValue, String offsetAuxValue, int pageSize, String serviceId, String type) {
        return this.f93108a.m155522d(fid, pid, lastValue, offsetAuxValue, pageSize, serviceId, type);
    }

    /* renamed from: e */
    public LiveData<TMsgList<ContactsDepartmentInfo>> m100193e(String fid, String pid, int cpage, int pageSize, String serviceId) {
        return this.f93108a.m155523e(fid, pid, cpage, pageSize, serviceId);
    }

    /* renamed from: f */
    public LiveData<TMsgList2<ListContactsDepartmentInfo>> m100194f(String pid, int level) {
        return this.f93108a.m155524f(pid, level);
    }

    /* renamed from: g */
    public LiveData<TMsgList2<TList<ContactPersonInfo>>> m100195g(String deptid, int cpage, int pageSize) {
        return this.f93108a.m155525g(deptid, cpage, pageSize);
    }

    /* renamed from: h */
    public C39533e0<TMsgList<ContactPersonInfo>> m100196h(String fid, String deptid, String name, int cpage) {
        return this.f93108a.m155526h(fid, deptid, name, cpage);
    }

    /* renamed from: i */
    public C39533e0<TData<TList<ContactPersonInfo>>> m100197i(String fid, String deptid, String name, String offsetValue) {
        return this.f93108a.m155527i(fid, deptid, name, offsetValue);
    }

    /* renamed from: j */
    public LiveData<TMsgList<ContactPersonInfo>> m100198j(String fid, String deptid, String name) {
        return this.f93108a.m155528j(fid, deptid, name);
    }

    /* renamed from: k */
    public LiveData<TMsgList<ContactPersonInfo>> m100199k(String deptid, String name) {
        return this.f93108a.m155529k(deptid, name);
    }

    /* renamed from: l */
    public LiveData<C32518b<TData<TRolePersonInfoDataList<ContactPersonInfo>>>> m100200l(String fid, String roleIds, String cpage) {
        return this.f93108a.m155530m(fid, roleIds, cpage);
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<TRoleInfoDataList<ContactRoleInfo>>>> m100201m(String fid, String rolegroupid, String cpage) {
        return this.f93108a.m155531n(fid, rolegroupid, cpage);
    }

    /* renamed from: n */
    public LiveData<C32518b<TData<TRoleGroupDataList<RoleGroupInfo>>>> m100202n(String fid, String cpage) {
        return this.f93108a.m155532o(fid, cpage);
    }

    /* renamed from: o */
    public LiveData<TMsgList2<TList<ContactPersonInfo>>> m100203o(String unitfid, String deptid, String keyword, int page, int pageSize, String serviceId) {
        return this.f93108a.m155533p(unitfid, deptid, keyword, page, pageSize, serviceId);
    }

    /* renamed from: p */
    public LiveData<TData<CreateDeptData.Deptconfig>> m100204p(String deptid) {
        return this.f93108a.m155534q(deptid);
    }

    /* renamed from: q */
    public LiveData<TMsg<String>> m100205q(String uid, String phone, String email) {
        return this.f93108a.m155535r(uid, phone, email);
    }

    public ContactAllViewModel(@NonNull Application application) {
        super(application);
        this.f93108a = C37810e.m155518l();
    }
}
