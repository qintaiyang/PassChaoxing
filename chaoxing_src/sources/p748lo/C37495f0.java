package p748lo;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.bean.MicroRecordData;
import com.chaoxing.mobile.study.home.record.RecordAddFragment;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import l30.C37317b;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lo.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37495f0 {

    /* renamed from: a */
    public static volatile C37495f0 f138397a = null;

    /* renamed from: b */
    public static final String f138398b = "type=%s&uid=%s";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$a */
    public class a extends AbstractC33340c<Boolean> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(C37495f0.this.m154308x(responseBody.string()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$b */
    public class b extends AbstractC33340c<Boolean> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(C37495f0.this.m154308x(responseBody.string()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$c */
    public class c extends AbstractC33340c<Boolean> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(C37495f0.this.m154308x(responseBody.string()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$d */
    public class d extends AbstractC33340c<Boolean> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(C37495f0.this.m154308x(responseBody.string()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$e */
    public class e implements InterfaceC40499d<List<ResourceLog>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f138403a;

        public e(final MutableLiveData val$transLiveData) {
            this.f138403a = val$transLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ResourceLog> resourceLogList) {
            this.f138403a.postValue(resourceLogList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f138403a.postValue(new ArrayList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lo.f0$f */
    public class f extends AbstractC33340c<DataModel<String>> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<String> mo879a(ResponseBody responseBody) throws IOException {
            return C37495f0.this.m154307w(responseBody.string());
        }
    }

    /* renamed from: c */
    public static /* synthetic */ List m154282c(List list, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MicroRecordData.MicroRecord microRecord = (MicroRecordData.MicroRecord) it.next();
            ResourceLog resourceLog = new ResourceLog();
            resourceLog.setCataid(RecordAddFragment.f83534o);
            resourceLog.setKey(microRecord.getClassifyId());
            Resource resource = new Resource();
            resource.setCataid(RecordAddFragment.f83534o);
            resource.setKey(microRecord.getClassifyId());
            resource.setCataName(microRecord.getClassifyName());
            resourceLog.setResource(resource);
            arrayList.add(resourceLog);
            if (microRecord.getAppList() != null) {
                Iterator<Resource> it2 = microRecord.getAppList().iterator();
                while (it2.hasNext()) {
                    ResourceLog resourceLogM82051q = C20740h.m82051q(context, it2.next());
                    if (resourceLogM82051q != null) {
                        arrayList.add(resourceLogM82051q);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public static C37495f0 m154285o() {
        if (f138397a == null) {
            synchronized (C37495f0.class) {
                try {
                    if (f138397a == null) {
                        f138397a = new C37495f0();
                    }
                } finally {
                }
            }
        }
        return f138397a;
    }

    /* renamed from: E */
    public final LiveData<List<ResourceLog>> m154290E(MicroRecordData data) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (data == null || data.getList() == null || data.getList().isEmpty()) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        final List<MicroRecordData.MicroRecord> list = data.getList();
        final Application applicationM30979m = C8104e.m30969l().m30979m();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: lo.e0
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C37495f0.m154282c(list, applicationM30979m);
            }
        }).mo31205b(new e(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public InterfaceC39530d<String> m154292g(String cataId, String key, String content) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154227m(cataId, key, content);
    }

    /* renamed from: k */
    public LiveData<C32518b<String>> m154296k(ResourceLog record) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154215a(record.getCataid(), record.getKey());
    }

    /* renamed from: m */
    public InterfaceC39530d<String> m154298m(String cataId, String key) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154223i(cataId, key);
    }

    /* renamed from: p */
    public final String m154300p(List<ResourceLog> resourceLogs) {
        if (resourceLogs == null || resourceLogs.isEmpty()) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (ResourceLog resourceLog : resourceLogs) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", resourceLog.getCataid());
                jSONObject.put("key", resourceLog.getKey());
                jSONObject.put("content", resourceLog.getResource().getContent());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: q */
    public final String m154301q(List<ResourceLog> resourceLogs) {
        if (resourceLogs == null || resourceLogs.isEmpty()) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (ResourceLog resourceLog : resourceLogs) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", resourceLog.getKey());
                jSONObject.put("cataid", resourceLog.getCataid());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: r */
    public final String m154302r(List<Resource> resources) {
        if (resources == null || resources.isEmpty()) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (Resource resource : resources) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", resource.getKey());
                jSONObject.put("cataid", resource.getCataid());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: s */
    public LiveData<C32518b<DataModel<MicroRecordData>>> m154303s(String fid, String puid, String dwcode) {
        return ((InterfaceC37484a) C32535s.m132431c("https://v1.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154226l(fid, puid, C33964j.m137169c(fid + puid + new SimpleDateFormat(C37317b.f137893b).format(new Date()) + "D1hU4w9OZ9").toUpperCase(), dwcode);
    }

    /* renamed from: t */
    public LiveData<DataModel<List<ResourceLog>>> m154304t(String puid, String fid, String dwcode) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<C32518b<DataModel<MicroRecordData>>> liveDataM154303s = m154303s(fid, puid, dwcode);
        mediatorLiveData.addSource(liveDataM154303s, new Observer() { // from class: lo.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37495f0.m154281b(this.f138386a, mediatorLiveData, liveDataM154303s, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: u */
    public LiveData<C32518b<String>> m154305u(String cataid, String key, String content) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154216b(cataid, key, content);
    }

    /* renamed from: v */
    public InterfaceC39530d<String> m154306v(String cataid, String key, String content) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154217c(cataid, key, content);
    }

    /* renamed from: w */
    public final DataModel<String> m154307w(String str) {
        DataModel<String> dataModel = new DataModel<>();
        if (C33960f.m137137m(str)) {
            try {
                dataModel.setResult(new JSONObject(str).optBoolean("status") ? 1 : 0);
                return dataModel;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return dataModel;
    }

    /* renamed from: z */
    public InterfaceC39530d<String> m154310z(String cataId, String key, String content, int topSign) {
        return ((InterfaceC37484a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC37484a.class)).m154224j(cataId, key, content, topSign);
    }

    /* renamed from: a */
    public static /* synthetic */ void m154280a(MediatorLiveData mediatorLiveData, LiveData liveData, DataModel dataModel, List list) {
        mediatorLiveData.removeSource(liveData);
        dataModel.setData(list);
        mediatorLiveData.postValue(dataModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m154281b(C37495f0 c37495f0, final MediatorLiveData mediatorLiveData, LiveData liveData, C32518b c32518b) {
        T t11;
        c37495f0.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mediatorLiveData.removeSource(liveData);
        final DataModel dataModel = new DataModel();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            dataModel.setResult(1);
            final LiveData<List<ResourceLog>> liveDataM154290E = c37495f0.m154290E((MicroRecordData) ((DataModel) c32518b.f125855c).getData());
            mediatorLiveData.addSource(liveDataM154290E, new Observer() { // from class: lo.d0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C37495f0.m154280a(mediatorLiveData, liveDataM154290E, dataModel, (List) obj);
                }
            });
        } else {
            if (c32518b.m132373d()) {
                dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
            }
            mediatorLiveData.postValue(dataModel);
        }
    }

    /* renamed from: A */
    public LiveData<C32518b<Boolean>> m154286A(List<ResourceLog> resourceLogs) {
        return ((InterfaceC37484a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154218d(m154301q(resourceLogs));
    }

    /* renamed from: B */
    public LiveData<C32518b<Boolean>> m154287B(List<Resource> resources) {
        return ((InterfaceC37484a) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154218d(m154302r(resources));
    }

    /* renamed from: C */
    public InterfaceC39530d<Boolean> m154288C(List<ResourceLog> resourceLogs) {
        return ((InterfaceC37484a) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154221g(m154301q(resourceLogs));
    }

    /* renamed from: D */
    public InterfaceC39530d<Boolean> m154289D(List<Resource> resources) {
        return ((InterfaceC37484a) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, "https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154221g(m154302r(resources));
    }

    /* renamed from: f */
    public LiveData<C32518b<String>> m154291f(ResourceLog record) {
        Resource resource = record.getResource();
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154219e(resource.getCataid(), resource.getKey(), resource.getContent());
    }

    /* renamed from: h */
    public InterfaceC39530d<DataModel<String>> m154293h(List<ResourceLog> recordList) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154228n(m154300p(recordList));
    }

    /* renamed from: i */
    public LiveData<C32518b<DataModel<String>>> m154294i(List<ResourceLog> resourceLogs) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154229o(m154301q(resourceLogs));
    }

    /* renamed from: j */
    public InterfaceC39530d<DataModel<String>> m154295j(List<ResourceLog> resourceLogs) {
        return ((InterfaceC37484a) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154220f(m154301q(resourceLogs));
    }

    /* renamed from: l */
    public InterfaceC39530d<String> m154297l(ResourceLog record) {
        return m154298m(record.getCataid(), record.getKey());
    }

    /* renamed from: n */
    public LiveData<C32518b<DataModel<String>>> m154299n(String key, String reasons) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        return ((InterfaceC37484a) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125886a, "https://rec.chaoxing.com/").m160426g(InterfaceC37484a.class)).m154222h(key, puid, reasons, C33964j.m137169c(String.format(f138398b, reasons, puid) + C22350b.f82408b));
    }

    /* renamed from: x */
    public final boolean m154308x(String json) {
        if (C33960f.m137137m(json)) {
            try {
                if (new JSONObject(json).optInt("result") != 1) {
                    return false;
                }
                return true;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: y */
    public LiveData<C32518b<String>> m154309y(ResourceLog record, int topSign) {
        Resource resource = record.getResource();
        return ((InterfaceC37484a) C32535s.m132432d("https://apps.chaoxing.com/", true).m160426g(InterfaceC37484a.class)).m154225k(resource.getCataid(), resource.getKey(), resource.getContent(), topSign);
    }
}
