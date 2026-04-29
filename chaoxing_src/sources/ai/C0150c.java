package ai;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.bean.TData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.CreatedGroupFolder;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import de.C32518b;
import de.C32535s;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p047bk.C2986a;
import p047bk.C2989d;
import p1157zh.InterfaceC41940a;
import q50.InterfaceC39210l;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ai.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0150c {

    /* renamed from: a */
    public static volatile C0150c f502a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$a */
    public class a implements InterfaceC39210l<C32518b<Data2<Group>>, C32518b<Data2<Group>>> {
        public a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data2<Group>> invoke(C32518b<Data2<Group>> input) {
            Data2<Group> data2;
            if (input.m132376g() && (data2 = input.f125855c) != null && data2.getResult() == 1) {
                if (input.f125855c.getData() != null) {
                    if (input.f125855c.getData().getList() == null) {
                        input.f125855c.getData().setList(new ArrayList());
                        return input;
                    }
                } else {
                    input.f125855c.setResult(0);
                    input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
                }
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$b */
    public class b implements InterfaceC39210l<C32518b<Data2<DynamicDataInfo>>, C32518b<Data2<DynamicDataInfo>>> {
        public b() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data2<DynamicDataInfo>> invoke(C32518b<Data2<DynamicDataInfo>> input) {
            Data2<DynamicDataInfo> data2;
            if (input.m132376g() && (data2 = input.f125855c) != null && data2.getResult() == 1) {
                if (input.f125855c.getData() != null) {
                    if (input.f125855c.getData().getList() == null) {
                        input.f125855c.getData().setList(new ArrayList());
                        return input;
                    }
                } else {
                    input.f125855c.setResult(0);
                    input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
                }
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$c */
    public class c implements InterfaceC39210l<C32518b<SimpleData>, C32518b<Result>> {
        public c() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Result> invoke(C32518b<SimpleData> input) {
            if (input.m132375f()) {
                return C32518b.m132370i(null);
            }
            if (input.m132376g()) {
                Result result = new Result();
                SimpleData simpleData = input.f125855c;
                if (simpleData != null) {
                    if (simpleData.getResult() == 1) {
                        result.setStatus(1);
                        result.setMessage(input.f125855c.getMsg());
                    } else {
                        result.setStatus(0);
                        result.setMessage(input.f125855c.getErrorMsg());
                    }
                }
                return C32518b.m132372k(result);
            }
            return C32518b.m132366a(input.f125854b, input.f125856d, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$d */
    public class d implements InterfaceC39210l<C32518b<String>, C32518b<Result<Group>>> {
        public d() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Result<Group>> invoke(C32518b<String> input) {
            if (input.m132375f()) {
                return C32518b.m132370i(null);
            }
            if (input.m132376g()) {
                return C32518b.m132372k(C0149b.m760a(input.f125855c));
            }
            return C32518b.m132366a(input.f125854b, input.f125856d, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$e */
    public class e implements InterfaceC39210l<C32518b<Data1<CreatedGroupFolder>>, C32518b<Data1<CreatedGroupFolder>>> {
        public e() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data1<CreatedGroupFolder>> invoke(C32518b<Data1<CreatedGroupFolder>> input) {
            Data1<CreatedGroupFolder> data1;
            if (input.m132376g() && (data1 = input.f125855c) != null && data1.getResult() == 1 && input.f125855c.getData() == null) {
                input.f125855c.setResult(0);
                input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$f */
    public class f implements InterfaceC39210l<C32518b<Data1<CreatedGroupFolder>>, C32518b<Data1<CreatedGroupFolder>>> {
        public f() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data1<CreatedGroupFolder>> invoke(C32518b<Data1<CreatedGroupFolder>> input) {
            Data1<CreatedGroupFolder> data1;
            if (input.m132376g() && (data1 = input.f125855c) != null && data1.getResult() == 1 && input.f125855c.getData() == null) {
                input.f125855c.setResult(0);
                input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$g */
    public class g implements InterfaceC39210l<C32518b<Data1<CreatedGroupFolder>>, C32518b<Data1<CreatedGroupFolder>>> {
        public g() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data1<CreatedGroupFolder>> invoke(C32518b<Data1<CreatedGroupFolder>> input) {
            Data1<CreatedGroupFolder> data1;
            if (input.m132376g() && (data1 = input.f125855c) != null && data1.getResult() == 1 && input.f125855c.getData() == null) {
                input.f125855c.setResult(0);
                input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$h */
    public class h implements InterfaceC39210l<C32518b<Data1<CreatedGroupFolder>>, C32518b<Data1<CreatedGroupFolder>>> {
        public h() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data1<CreatedGroupFolder>> invoke(C32518b<Data1<CreatedGroupFolder>> input) {
            Data1<CreatedGroupFolder> data1;
            if (input.m132376g() && (data1 = input.f125855c) != null && data1.getResult() == 1 && input.f125855c.getData() == null) {
                input.f125855c.setResult(0);
                input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ai.c$i */
    public class i implements InterfaceC39210l<C32518b<Data2<Group>>, C32518b<Data2<Group>>> {
        public i() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data2<Group>> invoke(C32518b<Data2<Group>> input) {
            Data2<Group> data2;
            if (input.m132376g() && (data2 = input.f125855c) != null && data2.getResult() == 1) {
                if (input.f125855c.getData() != null) {
                    if (input.f125855c.getData().getList() == null) {
                        input.f125855c.getData().setList(new ArrayList());
                        return input;
                    }
                } else {
                    input.f125855c.setResult(0);
                    input.f125855c.setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
                }
            }
            return input;
        }
    }

    /* renamed from: m */
    public static C0150c m761m() {
        if (f502a == null) {
            synchronized (C0150c.class) {
                try {
                    if (f502a == null) {
                        f502a = new C0150c();
                    }
                } finally {
                }
            }
        }
        return f502a;
    }

    /* renamed from: a */
    public LiveData<C32518b<Result>> m762a(String groupId, String uid, int attention) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169715f(groupId, uid, attention));
    }

    /* renamed from: b */
    public LiveData<C32518b<Data1<ContactsDepartmentInfo>>> m763b(String deptid, String groupId) {
        return ((InterfaceC41940a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41940a.class)).m169727r(deptid, groupId);
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m764c(String circleId, String uid, int showActivity) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169731v(circleId, uid, showActivity));
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m765d(String uuid, String puid) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169713d(uuid, puid));
    }

    /* renamed from: h */
    public LiveData<C32518b<Result<Group>>> m769h(String url, String uids, String eps_name, String deptids, String avatarPath) {
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("uids", uids).addFormDataPart("eps_name", eps_name).addFormDataPart("deptids", deptids);
        if (!TextUtils.isEmpty(avatarPath)) {
            File file = new File(avatarPath);
            if (file.exists()) {
                builderAddFormDataPart.addFormDataPart("file", file.getName(), RequestBody.create(MediaType.parse("application/octet-stream"), file));
            }
        }
        return Transformations.map(((InterfaceC41940a) C32535s.m132430b().m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169720k(url, builderAddFormDataPart.build()), new d());
    }

    /* renamed from: i */
    public LiveData<C32518b<TData<Group>>> m770i(Map<String, String> map) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169726q(map);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m771j(String puid, String id2) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169728s(puid, id2));
    }

    /* renamed from: k */
    public LiveData<C32518b<SimpleData>> m772k(String puid, String folderId, String name) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169735z(puid, folderId, name);
    }

    /* renamed from: l */
    public LiveData<C32518b<Data2<Group>>> m773l(String uid, String fid, String kw2, int order, int page, int pageSize) {
        return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169705B(uid, fid, kw2, order, page, pageSize), new i());
    }

    /* renamed from: n */
    public LiveData<C32518b<Data2<DynamicDataInfo>>> m774n(@InterfaceC40261y String url) {
        return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC41940a.class)).m169716g(url), new b());
    }

    /* renamed from: o */
    public LiveData<C32518b<TData<Group>>> m775o(Map<String, String> map) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169709F(map);
    }

    /* renamed from: p */
    public LiveData<C32518b<Data2<Group>>> m776p(String puid, String categoryId, int page, int pageSize) {
        return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169733x(puid, categoryId, page, pageSize), new a());
    }

    /* renamed from: s */
    public LiveData<C32518b<SimpleData>> m779s(String puid, String grouIds, String folderIds, String destFolderId) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169707D(puid, grouIds, folderIds, destFolderId);
    }

    /* renamed from: t */
    public LiveData<C32518b<Result>> m780t(String uuid, String puid) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169734y(uuid, puid));
    }

    /* renamed from: y */
    public LiveData<C32518b<Result>> m785y(String uid, String id2, int top2) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169723n(uid, id2, top2));
    }

    /* renamed from: z */
    public final LiveData<C32518b<Result>> m786z(LiveData<C32518b<SimpleData>> liveData) {
        return Transformations.map(liveData, new c());
    }

    /* renamed from: e */
    public LiveData<C32518b<Result>> m766e(String puid, String groupId, String bbsid) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41940a.class)).m169721l(puid, bbsid));
        }
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169711b(puid, groupId));
    }

    /* renamed from: f */
    public LiveData<C32518b<Data1<CreatedGroupFolder>>> m767f(String uid, String puid, String name) {
        if (!TextUtils.isEmpty(puid)) {
            return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169714e(puid, name), new e());
        }
        return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169724o(uid, name), new f());
    }

    /* renamed from: g */
    public LiveData<C32518b<Data1<CreatedGroupFolder>>> m768g(String uid, String puid, String name, String pid) {
        if (!TextUtils.isEmpty(puid)) {
            return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169732w(puid, name, pid), new g());
        }
        return Transformations.map(((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169730u(uid, name, pid), new h());
    }

    /* renamed from: q */
    public LiveData<C32518b<Result>> m777q(String puid, String groupId, String type) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169717h(puid, groupId, type));
    }

    /* renamed from: r */
    public LiveData<C32518b<Result>> m778r(String puid, String bbsid, String type) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41940a.class)).m169725p(puid, bbsid, type));
    }

    /* renamed from: u */
    public LiveData<C32518b<Result>> m781u(String uid, String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(bbsid)) {
            if (!TextUtils.isEmpty(puid)) {
                return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41940a.class)).m169722m(puid, bbsid));
            }
            return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41940a.class)).m169719j(uid, bbsid));
        }
        if (!TextUtils.isEmpty(puid)) {
            return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169718i(puid, groupId));
        }
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169704A(uid, groupId));
    }

    /* renamed from: v */
    public LiveData<C32518b<Result>> m782v(String puid, String groupId) {
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169706C(puid, groupId));
    }

    /* renamed from: w */
    public LiveData<C32518b<SimpleData>> m783w(String uid, String groupIds) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(puid)) {
            return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169710a(puid, groupIds);
        }
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169708E(uid, groupIds);
    }

    /* renamed from: x */
    public LiveData<C32518b<Result>> m784x(String puid, String groupId, String bbsid) {
        if (!TextUtils.isEmpty(bbsid)) {
            return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41940a.class)).m169712c(puid, bbsid));
        }
        return m786z(((InterfaceC41940a) C32535s.m132434f(C2989d.m4505b().m4506a(groupId)).m160426g(InterfaceC41940a.class)).m169729t(puid, groupId));
    }
}
