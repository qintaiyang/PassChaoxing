package com.chaoxing.mobile.resource.persistence;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.resource.RecommendSubscripData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.SubscribePublicCnt;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.bean.RecommendResourceList;
import com.chaoxing.mobile.resource.bean.SortResult;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Data3;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26119y;
import com.google.gson.JsonSyntaxException;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p047bk.C2986a;
import p745ll.InterfaceC37473a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.persistence.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21245k {

    /* renamed from: a */
    public static volatile C21245k f78134a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.k$a */
    public class a extends AbstractC33340c<Result<RecommendResourceList>> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<RecommendResourceList> mo879a(ResponseBody responseBody) throws IOException {
            return C21241g.m83882a(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.k$b */
    public class b implements InterfaceC39210l<C32518b<Data2<SharedData>>, C32518b<Data2<SharedData>>> {
        public b() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data2<SharedData>> invoke(C32518b<Data2<SharedData>> input) {
            Data2<SharedData> data2;
            if (input.m132376g() && (data2 = input.f125855c) != null && data2.getResult() == 1) {
                if (input.f125855c.getData() == null) {
                    input.f125855c.setData(new ListData<>());
                }
                if (input.f125855c.getData().getList() == null) {
                    input.f125855c.getData().setList(new ArrayList());
                }
            }
            return input;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.k$c */
    public class c implements InterfaceC39210l<C32518b<Data2<TalentData>>, C32518b<Data2<TalentData>>> {
        public c() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C32518b<Data2<TalentData>> invoke(C32518b<Data2<TalentData>> input) {
            Data2<TalentData> data2;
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
    /* renamed from: com.chaoxing.mobile.resource.persistence.k$d */
    public class d extends AbstractC33340c<Result<List<SubscribePublicCnt>>> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<SubscribePublicCnt>> mo879a(ResponseBody responseBody) throws IOException {
            return C21241g.m83884c(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.persistence.k$e */
    public class e extends AbstractC33340c<Result<Resource>> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<Resource> mo879a(ResponseBody responseBody) throws IOException {
            return C21241g.m83883b(responseBody.string());
        }
    }

    /* renamed from: e */
    public static C21245k m83889e() {
        if (f78134a == null) {
            synchronized (C21245k.class) {
                try {
                    if (f78134a == null) {
                        f78134a = new C21245k();
                    }
                } finally {
                }
            }
        }
        return f78134a;
    }

    /* renamed from: d */
    public LiveData<C32518b<Result<Resource>>> m83890d(Map<String, String> params) {
        return Transformations.map(((InterfaceC37473a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154014g(params), new InterfaceC39210l() { // from class: com.chaoxing.mobile.resource.persistence.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C21245k.m83888c((C32518b) obj);
            }
        });
    }

    /* renamed from: f */
    public LiveData<C32518b<Result<RecommendResourceList>>> m83891f(String puid, int page, int pageSize) {
        return ((InterfaceC37473a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://rec.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154009b(puid, page, pageSize);
    }

    /* renamed from: g */
    public LiveData<C32518b<Data3<RecommendSubscripData>>> m83892g(String courseId, String fields, String version) {
        return ((InterfaceC37473a) C32535s.m132434f("https://special.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154015h(courseId, fields, version);
    }

    /* renamed from: h */
    public LiveData<C32518b<Data2<SharedData>>> m83893h(String uid, String puid, int page, int pageSize) {
        return Transformations.map(((InterfaceC37473a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC37473a.class)).m154013f(uid, puid, page, pageSize), new b());
    }

    /* renamed from: i */
    public LiveData<C32518b<Result<List<SubscribePublicCnt>>>> m83894i(String puids) {
        return ((InterfaceC37473a) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154010c(puids);
    }

    /* renamed from: j */
    public LiveData<C32518b<Data2<TalentData>>> m83895j(int page, int pageSize, int praiseStatus) {
        return Transformations.map(((InterfaceC37473a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154008a(page, pageSize, praiseStatus), new c());
    }

    /* renamed from: k */
    public LiveData<C32518b<Data1<SortResult>>> m83896k(String version, Map<String, String> params) {
        return Transformations.map(((InterfaceC37473a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154016i(version, params), new InterfaceC39210l() { // from class: com.chaoxing.mobile.resource.persistence.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C21245k.m83886a((C32518b) obj);
            }
        });
    }

    /* renamed from: l */
    public LiveData<C32518b<Result<Resource>>> m83897l(Resource resource, String folderId) {
        int iOptInt;
        HashMap map = new HashMap();
        map.put("uid", AccountManager.m97946E().m97969F().getUid());
        map.put("cataid", resource.getCataid());
        map.put("key", resource.getKey());
        map.put("cfid", folderId);
        map.put("content", resource.getContent());
        try {
            iOptInt = new JSONObject(resource.getContent()).optInt("_source_");
        } catch (Exception e11) {
            e11.printStackTrace();
            iOptInt = 0;
        }
        map.put("source", iOptInt + "");
        map.put("version", C26108n.f100229c);
        return ((InterfaceC37473a) new C33346i().m135176k(new e()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154012e(map);
    }

    /* renamed from: m */
    public LiveData<C32518b<Result<Resource>>> m83898m(Map<String, String> params) {
        return Transformations.map(((InterfaceC37473a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37473a.class)).m154017j(params), new InterfaceC39210l() { // from class: com.chaoxing.mobile.resource.persistence.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C21245k.m83887b((C32518b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C32518b m83886a(C32518b c32518b) {
        T t11;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((Data1) t11).getResult() == 1 && ((Data1) c32518b.f125855c).getData() == null) {
            ((Data1) c32518b.f125855c).setResult(0);
            ((Data1) c32518b.f125855c).setErrorMsg(C26119y.m106895L(C8104e.m30969l().m30979m(), new JsonSyntaxException("")));
        }
        return c32518b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ C32518b m83887b(C32518b c32518b) {
        if (c32518b.m132375f()) {
            return C32518b.m132370i(null);
        }
        if (c32518b.m132376g()) {
            return C32518b.m132372k(C21241g.m83885d((TMsg) c32518b.f125855c));
        }
        return C32518b.m132366a(c32518b.f125854b, c32518b.f125856d, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ C32518b m83888c(C32518b c32518b) {
        if (c32518b.m132375f()) {
            return C32518b.m132370i(null);
        }
        if (c32518b.m132376g()) {
            return C32518b.m132372k(C21241g.m83885d((TMsg) c32518b.f125855c));
        }
        return C32518b.m132366a(c32518b.f125854b, c32518b.f125856d, null);
    }
}
