package com.chaoxing.mobile.recent;

import android.app.Application;
import android.content.Context;
import android.database.SQLException;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.recent.C20745m;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jm.C35165e;
import ml.C37771h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p748lo.C37495f0;
import p926rm.C39588a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recent.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20742j {

    /* renamed from: a */
    public static final C20742j f76190a = new C20742j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$a */
    public class a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ Context f76191a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.recent.j$a$a, reason: collision with other inner class name */
        public class C42127a implements InterfaceC40499d<String> {
            public C42127a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(String s11) {
                a aVar = a.this;
                C20742j.this.m82071n(aVar.f76191a, s11);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.recent.j$a$b */
        public class b implements InterfaceC40498c<String> {

            /* renamed from: a */
            public final /* synthetic */ ArrayList f76194a;

            /* renamed from: b */
            public final /* synthetic */ List f76195b;

            public b(final ArrayList val$list, final List val$items) {
                this.f76194a = val$list;
                this.f76195b = val$items;
            }

            /* renamed from: a */
            public String m82073a() {
                Resource resource;
                Group group;
                NBSRunnableInstrumentation.preRunMethod(this);
                for (int i11 = 0; i11 < this.f76194a.size(); i11++) {
                    ResourceLog resourceLog = (ResourceLog) this.f76194a.get(i11);
                    if (resourceLog != null && (resource = (Resource) C41243d.m166798a().m107935r(resourceLog.getResourceJson(), Resource.class)) != null) {
                        RecentResourceUploadItem recentResourceUploadItem = new RecentResourceUploadItem();
                        recentResourceUploadItem.setCataid(resource.getCataid());
                        if (C26117w.m106852d(resource.getCataid(), "100000013")) {
                            String content = resource.getContent();
                            if (!C26117w.m106867s(content) && (group = (Group) C41243d.m166798a().m107935r(content, Group.class)) != null) {
                                recentResourceUploadItem.setKey(group.getBbsid());
                            }
                        } else {
                            recentResourceUploadItem.setKey(resource.getKey());
                        }
                        recentResourceUploadItem.setCataName(resource.getCataName());
                        recentResourceUploadItem.setContent(resource.getContent());
                        recentResourceUploadItem.setTopsign(resourceLog.getTopSign());
                        recentResourceUploadItem.setUid(resourceLog.getUserId());
                        this.f76195b.add(recentResourceUploadItem);
                    }
                }
                String strM107913D = C41243d.m166798a().m107913D(this.f76195b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM107913D;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ String doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                String strM82073a = m82073a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM82073a;
            }
        }

        public a(final Context val$context) {
            this.f76191a = val$context;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws SQLException {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.isEmpty()) {
                C20742j.this.m82064f(this.f76191a);
            } else {
                C40496a.m164886b().mo31222a(new b(arrayList, new ArrayList())).mo31205b(new C42127a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$b */
    public class b implements InterfaceC39534f<ResponseBody> {

        /* renamed from: a */
        public final /* synthetic */ Context f76197a;

        public b(final Context val$context) {
            this.f76197a = val$context;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a;
            if (response.m160417g() && (responseBodyM160413a = response.m160413a()) != null) {
                try {
                    String strString = responseBodyM160413a.string();
                    if (!C26117w.m106867s(strString) && new JSONObject(strString).optInt("result") == 1) {
                        C20742j.this.m82064f(this.f76197a);
                        C20742j.this.m82069l(this.f76197a);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$c */
    public class c implements InterfaceC39534f<Result<List<Resource>>> {
        public c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result<List<Resource>>> call, C39533e0<Result<List<Resource>>> response) {
            Result<List<Resource>> resultM160413a;
            try {
                if (response.m160417g() && (resultM160413a = response.m160413a()) != null && resultM160413a.getResult() == 1) {
                    C20742j.this.m82070m(resultM160413a.getData());
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result<List<Resource>>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$d */
    public class d extends AbstractC33340c<Result<List<Resource>>> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<Resource>> mo879a(ResponseBody responseBody) throws IOException {
            return responseBody != null ? C20742j.this.m82068k(responseBody.string()) : new Result<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$e */
    public class e extends C2815a<List<Resource>> {
        public e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$f */
    public class f implements InterfaceC40499d<Void> {
        public f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            WebViewerUtil.m93623c().m93629h(2);
            WebViewerUtil.m93623c().m93631j();
            EventBus.getDefault().post(new C39588a(true));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.recent.j$g */
    public class g implements InterfaceC40499d<ArrayList<ResourceLog>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f76203a;

        public g(final InterfaceC26057a val$listener) {
            this.f76203a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ResourceLog> resources) {
            InterfaceC26057a interfaceC26057a = this.f76203a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(resources);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.recent.j$h */
    public class h implements InterfaceC40498c<ArrayList<ResourceLog>> {

        /* renamed from: a */
        public final /* synthetic */ Context f76205a;

        public h(final Context val$context) {
            this.f76205a = val$context;
        }

        /* renamed from: a */
        public ArrayList<ResourceLog> m82077a() {
            List<ResourceLog> listM155389s;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ResourceLog> arrayList = new ArrayList<>();
            try {
                listM155389s = C37771h.m155367z(this.f76205a).m155389s();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (listM155389s == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            arrayList.addAll(listM155389s);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ResourceLog> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ResourceLog> arrayListM82077a = m82077a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM82077a;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Void m82058a(List list, Context context, String str) throws InterruptedException {
        ResourceLog resourceLogM82051q;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            Resource resource = (Resource) list.get(i11);
            if (resource != null && (resourceLogM82051q = C20740h.m82051q(context, resource)) != null) {
                resourceLogM82051q.setOrderNumber(i11);
                arrayList.add(resourceLogM82051q);
            }
        }
        C37771h.m155367z(context).m155387q(str);
        C37771h.m155367z(context).m155384n(str, arrayList);
        C37771h.m155367z(context).m155378h(arrayList);
        return null;
    }

    /* renamed from: g */
    public static C20742j m82062g() {
        return f76190a;
    }

    /* renamed from: j */
    public void m82067j(Context context) {
        m82066i(context, new a(context));
    }

    /* renamed from: k */
    public final Result<List<Resource>> m82068k(String json) {
        Result<List<Resource>> result = new Result<>();
        if (C33960f.m137137m(json)) {
            try {
                JSONObject jSONObject = new JSONObject(json);
                int iOptInt = jSONObject.optInt("result");
                result.setResult(iOptInt);
                if (iOptInt == 1) {
                    result.setData((List) C41243d.m166798a().m107936s(jSONObject.optString("list"), new e().m2969g()));
                    return result;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return result;
    }

    /* renamed from: l */
    public void m82069l(Context context) {
        ((InterfaceC20733a) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC20733a.class)).m82033a(0).mo160392i(new c());
    }

    /* renamed from: m */
    public final void m82070m(final List<Resource> resources) {
        if (resources == null || resources.isEmpty()) {
            return;
        }
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        final String uid = AccountManager.m97946E().m97969F().getUid();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.recent.i
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C20742j.m82058a(resources, applicationM30979m, uid);
            }
        }).mo31205b(new f());
    }

    /* renamed from: n */
    public final void m82071n(Context context, String json) {
        ((InterfaceC20733a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC20733a.class)).m82034b(json).mo160392i(new b(context));
    }

    @Deprecated
    /* renamed from: e */
    public void m82063e(String cataId, String key) {
        C37495f0.m154285o().m154298m(cataId, key).mo160392i(new C20745m.b());
    }

    /* renamed from: f */
    public void m82064f(Context context) throws SQLException {
        C37771h.m155367z(context).m155388r();
    }

    /* renamed from: h */
    public void m82065h(Context context) {
        try {
            C35165e.m139666c();
            if (C37771h.m155367z(context).m155370C()) {
                m82067j(context);
            } else {
                m82069l(context);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public void m82066i(Context context, InterfaceC26057a listener) {
        C40496a.m164887c().mo31222a(new h(context)).mo31205b(new g(listener));
    }
}
