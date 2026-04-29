package com.chaoxing.mobile.study.home.mainpage.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelData;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelTypes;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse;
import com.chaoxing.mobile.study.home.mainpage.bean.RefreshData;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage.bean.TagInfo;
import com.chaoxing.mobile.study.home.mainpage.p252db.HomeDatabase;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import ml.C37773j;
import okhttp3.ResponseBody;
import om.InterfaceC38256a;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p1119yd.C41628a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22350b {

    /* renamed from: a */
    public static final String f82407a = "XXT";

    /* renamed from: b */
    public static final String f82408b = "[8cqQXVL72cK7nOwU]";

    /* renamed from: c */
    public static final String f82409c = "channel=%d&index=%d&page=%d&refresh=%d&source=XXT&timestamp=%s&uid=%s";

    /* renamed from: d */
    public static final String f82410d = "timestamp=%s&uid=%s";

    /* renamed from: e */
    public static final String f82411e = "id=%s&type=%d&uid=%s";

    /* renamed from: f */
    public static final String f82412f = "qK`b3XjC";

    /* renamed from: g */
    public static final String f82413g = "source=XXT&timestamp=%s&uid=%s";

    /* renamed from: h */
    public static final String f82414h = "channelId=%d&page=%d&size=%d&sort=%s&source=XXT&timestamp=%s&uid=%s";

    /* renamed from: i */
    public static final String f82415i = "page=%d&size=%d&source=XXT&uid=%s";

    /* renamed from: j */
    public static final int f82416j = 10;

    /* renamed from: k */
    public static final int f82417k = 15;

    /* renamed from: l */
    public static volatile C22350b f82418l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$a */
    public class a implements InterfaceC39432g<C32518b<RecommendResponse>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f82419a;

        public a(final MutableLiveData val$liveData) {
            this.f82419a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C32518b<RecommendResponse> apiResponse) throws Exception {
            this.f82419a.postValue(apiResponse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$b */
    public class b implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f82421a;

        /* renamed from: b */
        public final /* synthetic */ C32518b f82422b;

        public b(final MutableLiveData val$liveData, final C32518b val$response) {
            this.f82421a = val$liveData;
            this.f82422b = val$response;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable throwable) throws Exception {
            this.f82421a.postValue(this.f82422b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$c */
    public class c extends C2815a<Group> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$d */
    public class d implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ PraiseItem val$data;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public d(final Context val$context, final PraiseItem val$data) {
            this.val$context = val$context;
            this.val$data = val$data;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            HomeDatabase.m88538h(this.val$context).mo88539i().mo166637b(this.val$data);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$e */
    public class e implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$puid;
        final /* synthetic */ int val$recommendId;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public e(final Context val$context, final String val$puid, final int val$recommendId) {
            this.val$context = val$context;
            this.val$puid = val$puid;
            this.val$recommendId = val$recommendId;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            HomeDatabase.m88538h(this.val$context).mo88539i().mo166636a(this.val$puid, this.val$recommendId);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.viewmodel.b$f */
    public class f extends AbstractC33340c<DataModel<String>> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataModel<String> mo879a(ResponseBody responseBody) throws IOException {
            DataModel<String> dataModel = new DataModel<>();
            try {
                JSONObject jSONObject = new JSONObject(responseBody.string());
                boolean zOptBoolean = jSONObject.optBoolean("status");
                String strOptString = jSONObject.optString("msg");
                if (zOptBoolean) {
                    dataModel.setResult(1);
                    return dataModel;
                }
                dataModel.setErrorMsg(strOptString);
                return dataModel;
            } catch (JSONException e11) {
                dataModel.setErrorMsg(C41628a.m168537a(e11));
                return dataModel;
            }
        }
    }

    /* renamed from: g */
    public static C22350b m89056g() {
        if (f82418l == null) {
            synchronized (C22350b.class) {
                try {
                    if (f82418l == null) {
                        f82418l = new C22350b();
                    }
                } finally {
                }
            }
        }
        return f82418l;
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m89057b(String puid, String rid, int channel) throws NoSuchAlgorithmException {
        return ((InterfaceC38256a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC38256a.class)).m157956c(puid, rid, channel, C33964j.m137169c((rid + channel + puid) + "qK`b3XjC"));
    }

    /* renamed from: c */
    public AbstractC34882z<Boolean> m89058c(Context context, String puid, int recommendId) {
        return AbstractC34882z.fromCallable(new e(context, puid, recommendId));
    }

    /* renamed from: d */
    public void m89059d(List<RecommendData> recommendList) {
        List<String> list = C21232n.f78069H;
        Iterator<RecommendData> it = recommendList.iterator();
        while (it.hasNext()) {
            RecommendData next = it.next();
            if (RecommendType.InterfaceC22186d.f81771b.equals(next.getDataType())) {
                Resource resource = next.getResource();
                Iterator<String> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    } else if (it2.next().equals(resource.getCataid())) {
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public AbstractC34882z<Boolean> m89063i(Context context, PraiseItem data) {
        return AbstractC34882z.fromCallable(new d(context, data));
    }

    /* renamed from: j */
    public final void m89064j(List<PraiseItem> praiseList, RecommendData data) {
        if (praiseList == null || praiseList.isEmpty()) {
            return;
        }
        Iterator<PraiseItem> it = praiseList.iterator();
        while (it.hasNext()) {
            if (it.next().getRecommendId() == data.getId()) {
                data.setIsPraise(RecommendData.PRAISE_YES);
                return;
            }
        }
    }

    /* renamed from: n */
    public LiveData<C32518b<TData<PraiseResult>>> m89068n(String cid, String puid) {
        return ((InterfaceC38256a) C32535s.m132431c(C2986a.f3177c).m160426g(InterfaceC38256a.class)).m157968o(cid, puid);
    }

    /* renamed from: o */
    public LiveData<C32518b<TData<PraiseResult>>> m89069o(String cid, String puid) {
        return ((InterfaceC38256a) C32535s.m132431c(C2986a.f3177c).m160426g(InterfaceC38256a.class)).m157953G(cid, puid);
    }

    /* renamed from: p */
    public LiveData<C32518b<RecommendResponse>> m89070p(final C32518b<RecommendResponse> response) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        AbstractC34882z.create(new InterfaceC34336c0() { // from class: com.chaoxing.mobile.study.home.mainpage.viewmodel.a
            @Override // io.reactivex.InterfaceC34336c0
            /* renamed from: a */
            public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                C22350b.m89055a(this.f82405a, response, interfaceC34334b0);
            }
        }).subscribeOn(C34864b.m138669d()).subscribe(new a(mutableLiveData), new b(mutableLiveData, response));
        return mutableLiveData;
    }

    /* renamed from: r */
    public final void m89072r(List<ColumnData> columnList) {
        if (columnList != null) {
            try {
                if (columnList.isEmpty()) {
                    return;
                }
                List<Group> listM53112F = GroupManager.m53092I(C8104e.m30969l().m30979m()).m53112F();
                for (ColumnData columnData : columnList) {
                    Resource resource = columnData.getResource();
                    if (resource != null && !C33960f.m137127c(resource.getContent())) {
                        Group group = (Group) C41243d.m166798a().m107936s(resource.getContent(), new c().m2969g());
                        Iterator<Group> it = listM53112F.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Group next = it.next();
                                if (group != null && next.getBbsid().equals(group.getBbsid())) {
                                    columnData.setStatus(ColumnData.STATUS_YES);
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: s */
    public final void m89073s(List<ColumnData> subjectList) {
        if (subjectList == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (ColumnData columnData : subjectList) {
                Resource resource = columnData.getResource();
                if (resource != null) {
                    arrayList.add(resource);
                    TagInfo tagInfo = new TagInfo();
                    tagInfo.setCataid(resource.getCataid());
                    tagInfo.setKey(resource.getKey());
                    columnData.setTagInfo(tagInfo);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            List<Resource> listM155415o = C37773j.m155402w(C8104e.m30969l().m30979m()).m155415o(AccountManager.m97946E().m97969F().getUid(), arrayList);
            for (ColumnData columnData2 : subjectList) {
                if (columnData2.getTagInfo().getCataid() != null && columnData2.getTagInfo().getKey() != null) {
                    Iterator<Resource> it = listM155415o.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), columnData2.getTagInfo().getCataid()) && C26117w.m106852d(next.getKey(), columnData2.getTagInfo().getKey())) {
                                columnData2.setStatus(ColumnData.STATUS_YES);
                                break;
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public LiveData<C32518b<DataModel<String>>> m89074t(String source, String puid, String channels) {
        return ((InterfaceC38256a) new C33346i().m135176k(new f()).m135169d(C32535s.a.f125886a, "https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157970q(source, puid, channels);
    }

    /* renamed from: u */
    public LiveData<C32518b<String>> m89075u(String puid, String rids, int channel) throws NoSuchAlgorithmException {
        return ((InterfaceC38256a) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC38256a.class)).m157950D(puid, rids, channel, C33964j.m137169c((rids + channel + puid) + "qK`b3XjC"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89055a(C22350b c22350b, C32518b c32518b, InterfaceC34334b0 interfaceC34334b0) {
        T t11;
        List<RecommendData> data;
        c22350b.getClass();
        if (c32518b != null && c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((RecommendResponse) t11).isStatus() && (data = ((RecommendResponse) c32518b.f125855c).getData()) != null && data.size() > 0) {
            List<PraiseItem> listMo166638c = HomeDatabase.m88538h(C8104e.m30969l().m30979m()).mo88539i().mo166638c(AccountManager.m97946E().m97969F().getPuid());
            for (RecommendData recommendData : data) {
                if (RecommendType.InterfaceC22186d.f81770a.equals(recommendData.getDataType())) {
                    if (RecommendType.InterfaceC22184b.f81765g.equals(recommendData.getColumnType())) {
                        c22350b.m89073s(recommendData.getData());
                    } else if (RecommendType.InterfaceC22184b.f81766h.equals(recommendData.getColumnType())) {
                        c22350b.m89072r(recommendData.getData());
                    }
                } else if (RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType()) && RecommendType.InterfaceC22189g.f81785d.equals(recommendData.getResourceType())) {
                    c22350b.m89064j(listMo166638c, recommendData);
                }
            }
            c22350b.m89059d(data);
        }
        interfaceC34334b0.onNext(c32518b);
    }

    /* renamed from: e */
    public LiveData<C32518b<ResponseData<ChannelTypes>>> m89060e(String puid) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157973t(puid, f82407a, jCurrentTimeMillis, C33964j.m137169c(String.format(f82413g, jCurrentTimeMillis + "", puid) + f82408b));
    }

    /* renamed from: f */
    public LiveData<C32518b<ResponseData<ChannelData>>> m89061f(String puid) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157958e(puid, f82407a, jCurrentTimeMillis, C33964j.m137169c(String.format(f82413g, jCurrentTimeMillis + "", puid) + f82408b));
    }

    /* renamed from: h */
    public LiveData<C32518b<ResponseData>> m89062h(String puid, int type, String dataId) {
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157952F(puid, type, dataId, C33964j.m137169c(String.format(f82411e, dataId, Integer.valueOf(type), puid) + f82408b));
    }

    /* renamed from: k */
    public LiveData<C32518b<RecommendResponse>> m89065k(String puid, int page, int channelId, String sort) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157961h(puid, page, 10, channelId, sort, f82407a, jCurrentTimeMillis, C33964j.m137169c(String.format(f82414h, Integer.valueOf(channelId), Integer.valueOf(page), 10, sort, jCurrentTimeMillis + "", puid) + f82408b));
    }

    /* renamed from: l */
    public LiveData<C32518b<RecommendResponse>> m89066l(int page, String puid) {
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157960g(page, 15, f82407a, puid, C33964j.m137169c(String.format(f82415i, Integer.valueOf(page), 15, puid) + f82408b));
    }

    /* renamed from: m */
    public LiveData<C32518b<RecommendResponse>> m89067m(String puid, int loadPage, int refresh, int index, int channel) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157969p(puid, loadPage, refresh, f82407a, jCurrentTimeMillis, index, channel, C33964j.m137169c(String.format(f82409c, Integer.valueOf(channel), Integer.valueOf(index), Integer.valueOf(loadPage), Integer.valueOf(refresh), jCurrentTimeMillis + "", puid) + f82408b));
    }

    /* renamed from: q */
    public LiveData<C32518b<ResponseData<RefreshData>>> m89071q(String puid) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((InterfaceC38256a) C32535s.m132431c("https://rec2.chaoxing.com/").m160426g(InterfaceC38256a.class)).m157954a(puid, jCurrentTimeMillis, C33964j.m137169c(String.format(f82410d, jCurrentTimeMillis + "", puid) + f82408b));
    }
}
