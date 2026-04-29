package p1126yl;

import bw.C3030c;
import com.chaoxing.mobile.C8510b0;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1161zl.C41952e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: yl.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41660p extends MyAsyncTask<String, Void, Boolean> {

    /* renamed from: h */
    public C41952e f151200h;

    /* renamed from: i */
    public boolean f151201i = false;

    /* renamed from: j */
    public InterfaceC26057a f151202j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yl.p$a */
    public class a {

        /* renamed from: d */
        public static final int f151203d = 1;

        /* renamed from: e */
        public static final int f151204e = 2;

        /* renamed from: f */
        public static final int f151205f = 3;

        /* renamed from: a */
        public RssFavoriteInfo f151206a;

        /* renamed from: b */
        public int f151207b = 0;

        public a() {
        }
    }

    /* renamed from: u */
    public void m168758u() {
        super.m106455d(true);
        this.f151201i = true;
    }

    /* renamed from: A */
    public void m168757A(C41952e favoriteDao) {
        this.f151200h = favoriteDao;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f151202j;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f151202j = asyncTaskListener;
    }

    /* renamed from: w */
    public C41952e m168760w() {
        return this.f151200h;
    }

    /* renamed from: x */
    public final HashMap<String, a> m168761x(List<RssFavoriteInfo> localFavorites, List<RssFavoriteInfo> cloudFavorites) {
        HashMap<String, a> map = new HashMap<>();
        if (localFavorites != null) {
            for (RssFavoriteInfo rssFavoriteInfo : localFavorites) {
                if (this.f151201i) {
                    break;
                }
                String newsId = rssFavoriteInfo.getNewsId();
                a aVar = map.get(newsId);
                if (aVar == null) {
                    aVar = new a();
                    aVar.f151206a = rssFavoriteInfo;
                    map.put(newsId, aVar);
                }
                aVar.f151207b |= 1;
            }
        }
        if (cloudFavorites != null) {
            for (RssFavoriteInfo rssFavoriteInfo2 : cloudFavorites) {
                if (this.f151201i) {
                    break;
                }
                String newsId2 = rssFavoriteInfo2.getNewsId();
                a aVar2 = map.get(newsId2);
                if (aVar2 == null) {
                    aVar2 = new a();
                    aVar2.f151206a = rssFavoriteInfo2;
                    map.put(newsId2, aVar2);
                }
                aVar2.f151207b |= 2;
            }
        }
        return map;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Boolean mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM168759v = m168759v(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM168759v;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        super.mo888p();
        InterfaceC26057a interfaceC26057a = this.f151202j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: v */
    public Boolean m168759v(String... params) {
        C41952e c41952e;
        NBSRunnableInstrumentation.preRunMethod(this);
        boolean z11 = false;
        String str = params[0];
        boolean z12 = Boolean.parseBoolean(params[1]);
        if (str == null) {
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
        List<RssFavoriteInfo> listM169896e = this.f151200h.m169896e();
        ArrayList arrayList = new ArrayList();
        if (C41654j.m168702f(C8510b0.f27890Q, arrayList) == 2) {
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }
        for (a aVar : m168761x(listM169896e, arrayList).values()) {
            if (this.f151201i) {
                Boolean bool3 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool3;
            }
            int i11 = aVar.f151207b;
            if (i11 == 1) {
                if (!z12 && (c41952e = this.f151200h) != null) {
                    c41952e.m169892a(aVar.f151206a.getNewsId());
                    File file = new File(C3030c.m4696e(aVar.f151206a.getNewsId()));
                    if (file.exists()) {
                        file.delete();
                    }
                    z11 = true;
                }
            } else if (i11 == 2 && this.f151200h != null) {
                aVar.f151206a.setOwner(str);
                this.f151200h.m169902l(aVar.f151206a);
                z11 = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo887o(Boolean result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f151202j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
        this.f151202j = null;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo889q(Void... values) {
        super.mo889q(values);
        InterfaceC26057a interfaceC26057a = this.f151202j;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values);
        }
    }
}
