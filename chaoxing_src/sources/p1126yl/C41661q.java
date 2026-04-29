package p1126yl;

import android.content.Context;
import bw.C3030c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCloudSubscriptionInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1161zl.C41951d;
import p1161zl.C41953f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41661q extends MyAsyncTask<String, Void, Boolean> {

    /* renamed from: h */
    public Context f151209h;

    /* renamed from: i */
    public C41951d f151210i;

    /* renamed from: j */
    public boolean f151211j = false;

    /* renamed from: k */
    public InterfaceC26057a f151212k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yl.q$a */
    public class a {

        /* renamed from: e */
        public static final int f151213e = 1;

        /* renamed from: f */
        public static final int f151214f = 2;

        /* renamed from: g */
        public static final int f151215g = 3;

        /* renamed from: a */
        public RssCollectionsInfo f151216a;

        /* renamed from: b */
        public int f151217b = 0;

        /* renamed from: c */
        public boolean f151218c = false;

        public a() {
        }
    }

    public C41661q() {
    }

    /* renamed from: u */
    public void m168767u() {
        super.m106455d(true);
        this.f151211j = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x003f A[SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap<String, a> m168764y(List<RssCollectionsInfo> collections, List<RssCloudSubscriptionInfo> cloudSubscriptions) {
        String uuid;
        HashMap<String, a> map = new HashMap<>();
        if (collections != null) {
            for (RssCollectionsInfo rssCollectionsInfo : collections) {
                if (this.f151211j) {
                    break;
                }
                String siteId = rssCollectionsInfo.getSiteId();
                a aVar = map.get(siteId);
                if (aVar == null) {
                    aVar = new a();
                    aVar.f151216a = rssCollectionsInfo;
                    map.put(siteId, aVar);
                }
                aVar.f151217b |= 1;
            }
        }
        if (cloudSubscriptions != null) {
            for (RssCloudSubscriptionInfo rssCloudSubscriptionInfo : cloudSubscriptions) {
                if (this.f151211j) {
                    break;
                }
                int scribeType = rssCloudSubscriptionInfo.getScribeType();
                if (scribeType == 5 || scribeType == 16 || scribeType == 17) {
                    uuid = rssCloudSubscriptionInfo.getUuid();
                    if (!C26117w.m106867s(uuid)) {
                        a aVar2 = map.get(uuid);
                        if (aVar2 == null) {
                            aVar2 = new a();
                            aVar2.f151216a = C41651g.m168667f(rssCloudSubscriptionInfo);
                            map.put(uuid, aVar2);
                        } else {
                            RssCollectionsInfo rssCollectionsInfoM168667f = C41651g.m168667f(rssCloudSubscriptionInfo);
                            if (!aVar2.f151216a.equals(rssCollectionsInfoM168667f)) {
                                aVar2.f151216a = rssCollectionsInfoM168667f;
                                aVar2.f151218c = true;
                            }
                        }
                        aVar2.f151217b |= 2;
                    }
                } else if (scribeType == 2 || scribeType == 3 || scribeType == 4) {
                    uuid = rssCloudSubscriptionInfo.getDxid();
                    if (!C26117w.m106867s(uuid)) {
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: B */
    public void m168766B(C41951d collectionsDao) {
        this.f151210i = collectionsDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f151212k;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151212k = asyncTaskListener;
    }

    /* renamed from: v */
    public final boolean m168768v(String uuid, String owner, int action) {
        return C41953f.m169905g(this.f151209h.getApplicationContext()).m169909d(uuid, owner, action);
    }

    /* renamed from: x */
    public C41951d m168770x() {
        return this.f151210i;
    }

    public C41661q(Context context) {
        this.f151209h = context;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo889q(Void... values) {
        super.mo889q(values);
        InterfaceC26057a interfaceC26057a = this.f151212k;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168769w = m168769w(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168769w;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f151212k;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: w */
    public Boolean m168769w(String... params) throws NumberFormatException {
        NBSRunnableInstrumentation.preRunMethod(this);
        boolean z11 = false;
        String str = params[0];
        String str2 = params[1];
        boolean z12 = Boolean.parseBoolean(params[2]);
        int i11 = Integer.parseInt(params[3]);
        if (str2 == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        List<RssCollectionsInfo> listM169873h = this.f151210i.m169873h(new int[]{i11}, str, str2);
        ArrayList arrayList = new ArrayList();
        if (C41654j.m168717u(C21883s.m86824P7(this.f151209h, i11), arrayList) == 2) {
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }
        for (a aVar : m168764y(listM169873h, arrayList).values()) {
            if (this.f151211j) {
                Boolean bool3 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool3;
            }
            int i12 = aVar.f151217b;
            if (i12 == 1) {
                String string = this.f151209h.getString(C8207R.string.fixed_site_id_header);
                if (!z12 && this.f151210i != null && !aVar.f151216a.getSiteId().startsWith(string) && aVar.f151216a.getResourceType() != 15 && aVar.f151216a.getResourceType() != 10 && aVar.f151216a.getResourceType() != 0) {
                    if (!m168768v(aVar.f151216a.getSiteId(), str2, 2)) {
                        this.f151210i.m169868c(aVar.f151216a.getSiteId(), str, str2);
                    }
                    String strM4697f = C3030c.m4697f(aVar.f151216a.getCover());
                    if (!C26117w.m106867s(strM4697f)) {
                        File file = new File(strM4697f);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                    z11 = true;
                }
            } else if (i12 == 2) {
                boolean zM168768v = m168768v(aVar.f151216a.getSiteId(), str2, 2);
                if (this.f151210i != null && !zM168768v) {
                    aVar.f151216a.setOwner(str2);
                    aVar.f151216a.setUnitId(str);
                    this.f151210i.m169883s(aVar.f151216a);
                    z11 = true;
                }
            } else if (aVar.f151218c) {
                C41951d c41951d = this.f151210i;
                RssCollectionsInfo rssCollectionsInfo = aVar.f151216a;
                c41951d.m169886v(rssCollectionsInfo, rssCollectionsInfo);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151212k;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151212k = null;
        this.f151209h = null;
    }
}
