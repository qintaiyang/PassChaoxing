package ms;

import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.study.account.AccountManager;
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
import com.taobao.accs.common.Constants;
import de.C32518b;
import de.C32535s;
import es.C32890h;
import es.C32898p;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import ls.InterfaceC37553a;
import ls.InterfaceC37554b;
import p693js.C35198l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ms.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37810e {

    /* renamed from: a */
    public static C37810e f139556a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$a */
    public class a implements InterfaceC39534f<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139557a;

        public a(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139557a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, Throwable t11) {
            this.f139557a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, C39533e0<TMsgList2<TList<ContactPersonInfo>>> response) {
            if (response.m160417g()) {
                this.f139557a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$b */
    public class b implements InterfaceC39534f<TMsgList2<TList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139559a;

        public b(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139559a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, Throwable t11) {
            this.f139559a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<TList<ContactPersonInfo>>> call, C39533e0<TMsgList2<TList<ContactPersonInfo>>> response) {
            if (response.m160417g()) {
                this.f139559a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$c */
    public class c implements InterfaceC39534f<TMsgList2<TList<ContactsDepartmentInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139561a;

        public c(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139561a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<TList<ContactsDepartmentInfo>>> call, Throwable t11) {
            this.f139561a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<TList<ContactsDepartmentInfo>>> call, C39533e0<TMsgList2<TList<ContactsDepartmentInfo>>> response) {
            if (response.m160417g()) {
                this.f139561a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$d */
    public class d implements InterfaceC39534f<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139563a;

        public d(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139563a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsg<String>> call, C39533e0<TMsg<String>> response) {
            if (response.m160417g()) {
                this.f139563a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsg<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$e */
    public class e implements InterfaceC39534f<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139565a;

        public e(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139565a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsg<String>> call, C39533e0<TMsg<String>> response) {
            if (response.m160417g()) {
                this.f139565a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsg<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$f */
    public class f implements InterfaceC39534f<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139567a;

        public f(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139567a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsg<String>> call, C39533e0<TMsg<String>> response) {
            if (response.m160417g()) {
                this.f139567a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsg<String>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$g */
    public class g implements InterfaceC39534f<TMsgList2<ListContactsDepartmentInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139569a;

        public g(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139569a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList2<ListContactsDepartmentInfo>> call, Throwable t11) {
            this.f139569a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList2<ListContactsDepartmentInfo>> call, C39533e0<TMsgList2<ListContactsDepartmentInfo>> response) {
            if (response.m160417g()) {
                this.f139569a.postValue(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$h */
    public class h implements InterfaceC39534f<TMsgList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139571a;

        public h(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139571a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList<ContactPersonInfo>> call, C39533e0<TMsgList<ContactPersonInfo>> response) {
            if (response.m160417g()) {
                this.f139571a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList<ContactPersonInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$i */
    public class i implements InterfaceC39534f<TMsgList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139573a;

        public i(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139573a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList<ContactPersonInfo>> call, C39533e0<TMsgList<ContactPersonInfo>> response) {
            if (response.m160417g()) {
                this.f139573a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList<ContactPersonInfo>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$j */
    public class j implements InterfaceC39534f<TData<CreateDeptData.Deptconfig>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139575a;

        public j(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139575a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<CreateDeptData.Deptconfig>> call, C39533e0<TData<CreateDeptData.Deptconfig>> response) {
            if (response.m160417g()) {
                this.f139575a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<CreateDeptData.Deptconfig>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$k */
    public class k implements InterfaceC39534f<TData<CreateDeptData.Deptconfig>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139577a;

        public k(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139577a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<CreateDeptData.Deptconfig>> call, C39533e0<TData<CreateDeptData.Deptconfig>> response) {
            if (response.m160417g()) {
                this.f139577a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<CreateDeptData.Deptconfig>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.e$l */
    public class l implements InterfaceC39534f<TMsgList<ContactsDepartmentInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f139579a;

        public l(final MediatorLiveData val$tMsgMediatorLiveData) {
            this.f139579a = val$tMsgMediatorLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TMsgList<ContactsDepartmentInfo>> call, Throwable t11) {
            this.f139579a.postValue(null);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TMsgList<ContactsDepartmentInfo>> call, C39533e0<TMsgList<ContactsDepartmentInfo>> response) {
            if (response.m160417g()) {
                this.f139579a.postValue(response.m160413a());
            }
        }
    }

    /* renamed from: l */
    public static C37810e m155518l() {
        if (f139556a == null) {
            synchronized (C37810e.class) {
                try {
                    if (f139556a == null) {
                        f139556a = new C37810e();
                    }
                } finally {
                }
            }
        }
        return f139556a;
    }

    /* renamed from: a */
    public LiveData<TMsg<String>> m155519a(String deptid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154405k(deptid).mo160392i(new d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: b */
    public LiveData<TMsg<String>> m155520b(String deptid, Map<String, String> map) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154411q(deptid, map).mo160392i(new e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: c */
    public LiveData<TData<CreateDeptData.Deptconfig>> m155521c(String deptid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154414t(deptid).mo160392i(new k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: q */
    public LiveData<TData<CreateDeptData.Deptconfig>> m155534q(String deptid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154384G(deptid).mo160392i(new j(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: r */
    public LiveData<TMsg<String>> m155535r(String uid, String phone, String email) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154417w(uid, phone, email).mo160392i(new f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: d */
    public LiveData<TMsgList2<TList<ContactsDepartmentInfo>>> m155522d(String fid, String pid, String lastValue, String offsetAuxValue, int pageSize, String serviceId, String type) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", "" + puid);
        map.put("fid", "" + fid);
        map.put("pid", "" + pid);
        map.put(Constants.KEY_SERVICE_ID, "" + serviceId);
        map.put("filterFuncDept", "1");
        map.put("offsetValue", "" + lastValue);
        map.put("offsetAuxValue", "" + offsetAuxValue);
        map.put("pageSize", pageSize + "");
        if (!TextUtils.isEmpty(type)) {
            map.put("type", type);
        }
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154386I(map).mo160392i(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<TMsgList<ContactsDepartmentInfo>> m155523e(String fid, String pid, int cpage, int pageSize, String serviceId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", "" + puid);
        map.put("fid", "" + fid);
        map.put("pid", "" + pid);
        map.put(Constants.KEY_SERVICE_ID, "" + serviceId);
        map.put("filterFuncDept", "1");
        map.put("cpage", "" + cpage);
        map.put("pageSize", pageSize + "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154416v(map).mo160392i(new l(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<TMsgList2<ListContactsDepartmentInfo>> m155524f(String pid, int level) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("type", "custom");
        map.put("puid", "" + puid);
        map.put("pid", "" + pid);
        map.put("level", "" + level);
        map.put("cpage", "1");
        map.put("pageSize", "9999");
        map.put("open", "2");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154385H(map).mo160392i(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<TMsgList2<TList<ContactPersonInfo>>> m155525g(String deptid, int cpage, int pageSize) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("deptId", "" + deptid);
        map.put("includeSub", "0");
        map.put("puid", "" + puid);
        map.put("cpage", "" + cpage);
        map.put("pageSize", "" + pageSize);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154382E(map).mo160392i(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: h */
    public C39533e0<TMsgList<ContactPersonInfo>> m155526h(String unitfid, String deptid, String name, int cpage) {
        String fid = AccountManager.m97946E().m97969F().getFid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(unitfid)) {
            map.put("fid", "" + unitfid);
        } else {
            map.put("fid", "" + fid);
        }
        map.put("type", "byuid");
        map.put(C35198l.f133005g, "" + deptid);
        map.put("name", "" + name);
        map.put("puid", "" + puid);
        map.put("cpage", "" + cpage);
        map.put("pageSize", com.tencent.connect.common.Constants.DEFAULT_UIN);
        new MediatorLiveData();
        try {
            return ((InterfaceC37553a) C32535s.m132432d("https://contactsyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154387J(map).execute();
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public C39533e0<TData<TList<ContactPersonInfo>>> m155527i(String unitfid, String deptid, String name, String offsetValue) {
        String fid = AccountManager.m97946E().m97969F().getFid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(unitfid)) {
            map.put("fid", "" + unitfid);
        } else {
            map.put("fid", "" + fid);
        }
        map.put("type", "byuid");
        map.put(C35198l.f133005g, "" + deptid);
        map.put("name", "" + name);
        map.put("puid", "" + puid);
        map.put("offsetValue", "" + offsetValue);
        map.put("pageSize", com.tencent.connect.common.Constants.DEFAULT_UIN);
        try {
            return ((InterfaceC37553a) C32535s.m132432d("https://structureyd.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154389L(map).execute();
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public LiveData<TMsgList<ContactPersonInfo>> m155528j(String fid, String deptid, String name) {
        String fid2 = AccountManager.m97946E().m97969F().getFid();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(fid)) {
            map.put("fid", "" + fid);
        } else {
            map.put("fid", "" + fid2);
        }
        map.put(C35198l.f133005g, "" + deptid);
        map.put("name", "" + name);
        map.put("uid", "");
        map.put("cpage", "1");
        map.put("pageSize", "9999");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154409o(map).mo160392i(new i(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<TMsgList<ContactPersonInfo>> m155529k(String deptid, String name) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        HashMap map = new HashMap();
        map.put("type", "byuid");
        map.put(C35198l.f133005g, "" + deptid);
        map.put("name", "" + name);
        map.put("uid", "" + uid);
        map.put("cpage", "1");
        map.put("pageSize", "9999");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37553a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC37553a.class)).m154409o(map).mo160392i(new h(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<TRolePersonInfoDataList<ContactPersonInfo>>>> m155530m(String fid, String roleIds, String cpage) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C33346i c33346iM132429a = C32535s.m132429a();
        Pair<String, String> pair = C32898p.f126771b;
        return ((InterfaceC37553a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c("https://structureyd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154403i(puid, fid, roleIds, cpage);
    }

    /* renamed from: n */
    public LiveData<C32518b<TData<TRoleInfoDataList<ContactRoleInfo>>>> m155531n(String fid, String rolegroupid, String cpage) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C33346i c33346iM132429a = C32535s.m132429a();
        Pair<String, String> pair = C32898p.f126771b;
        return ((InterfaceC37553a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c("https://structureyd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154400f(puid, fid, rolegroupid, cpage);
    }

    /* renamed from: o */
    public LiveData<C32518b<TData<TRoleGroupDataList<RoleGroupInfo>>>> m155532o(String fid, String cpage) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C33346i c33346iM132429a = C32535s.m132429a();
        Pair<String, String> pair = C32898p.f126771b;
        return ((InterfaceC37553a) c33346iM132429a.m135166a(new C32890h((String) pair.first, (String) pair.second)).m135168c("https://structureyd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154396b(puid, fid, cpage);
    }

    /* renamed from: p */
    public LiveData<TMsgList2<TList<ContactPersonInfo>>> m155533p(String unitfid, String deptid, String keyword, int page, int pageSize, String serviceId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(unitfid)) {
            map.put("fid", "" + unitfid);
        }
        if (!TextUtils.isEmpty(deptid)) {
            map.put("includeSub", "0");
        }
        if (!TextUtils.isEmpty(serviceId)) {
            map.put(Constants.KEY_SERVICE_ID, "" + serviceId);
        }
        map.put("puid", "" + puid);
        if (!TextUtils.isEmpty(deptid)) {
            map.put("deptId", "" + deptid);
        }
        map.put("keyword", "" + keyword);
        map.put("page", "" + page);
        map.put("pageSize", "" + pageSize);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37554b) C32535s.m132434f("https://structureyd.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154424d(map).mo160392i(new b(mediatorLiveData));
        return mediatorLiveData;
    }
}
