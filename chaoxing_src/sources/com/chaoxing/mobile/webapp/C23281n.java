package com.chaoxing.mobile.webapp;

import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.task.MyAsyncTask;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.FormBody;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p1043w9.C41169b;
import p1043w9.C41170c;
import p1043w9.C41171d;
import p678j9.C35092c;
import p678j9.C35095f;
import p678j9.C35096g;
import p678j9.C35108s;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23281n extends MyAsyncTask<Void, Long, Long> {

    /* renamed from: A */
    public static final int f85854A = -1;

    /* renamed from: B */
    public static final int f85855B = -2;

    /* renamed from: u */
    public static final String f85856u = "UploadTask";

    /* renamed from: v */
    public static final int f85857v = 1;

    /* renamed from: w */
    public static final int f85858w = 2;

    /* renamed from: x */
    public static final int f85859x = 3;

    /* renamed from: y */
    public static final int f85860y = 4;

    /* renamed from: z */
    public static final int f85861z = 5;

    /* renamed from: h */
    public final String f85862h;

    /* renamed from: i */
    public C23279l f85863i;

    /* renamed from: j */
    public final Map<String, String> f85864j;

    /* renamed from: k */
    public final Map<String, File> f85865k;

    /* renamed from: l */
    public final Map<String, String> f85866l;

    /* renamed from: m */
    public String f85867m;

    /* renamed from: n */
    public String f85868n;

    /* renamed from: o */
    public boolean f85869o;

    /* renamed from: p */
    public Throwable f85870p;

    /* renamed from: q */
    public String f85871q;

    /* renamed from: r */
    public int f85872r;

    /* renamed from: s */
    public final RequestBody f85873s;

    /* renamed from: t */
    public C35092c f85874t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.n$a */
    public class a implements Observer<C41171d> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C41171d progress) {
            C6335d.m22919d().mo22905d(C23281n.f85856u, progress.toString());
            if (!C23281n.this.m106460k()) {
                C23281n.this.m106464s(Long.valueOf(progress.f149491b), Long.valueOf(progress.f149490a));
            }
        }
    }

    public C23281n(String id2, String url, Map<String, String> textEntry, Map<String, File> fileEntry, Map<String, String> heads, int flag) {
        this(id2, url, textEntry, fileEntry, heads, flag, null);
    }

    public C23281n(String uuid, String urlStr, Map<String, String> textEntry, Map<String, File> fileEntry, Map<String, String> heads, int flag, InterfaceC23282o listener) {
        this.f85869o = false;
        this.f85870p = null;
        this.f85872r = flag;
        this.f85868n = uuid;
        this.f85867m = "--------" + this.f85868n;
        this.f85862h = urlStr;
        this.f85864j = textEntry;
        this.f85865k = fileEntry;
        this.f85866l = heads;
        C23279l c23279l = new C23279l();
        this.f85863i = c23279l;
        c23279l.m93241f(listener);
        this.f85873s = m93272w();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo887o(Long result) {
        if (this.f85869o) {
            this.f85863i.mo92012d(this.f85868n, -2);
        } else if (result.longValue() == -1 || this.f85870p != null) {
            this.f85863i.mo92013e(this.f85868n, this.f85870p, -1);
        } else {
            this.f85863i.mo92011c(this.f85868n, 5, this.f85871q);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo889q(Long... progress) {
        this.f85863i.mo92009a(this.f85868n, progress[0].longValue(), progress[1].longValue());
    }

    /* renamed from: C */
    public void m93267C() {
        this.f85863i.m93243h();
    }

    /* renamed from: D */
    public void m93268D(InterfaceC23282o listener) {
        this.f85863i.m93242g(listener);
    }

    /* renamed from: E */
    public final long m93269E() throws Exception {
        if (this.f85869o || this.f85873s == null) {
            return -1L;
        }
        C35108s.b bVarM139230l = C35095f.m139230l(this.f85862h);
        Map<String, String> map = this.f85866l;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bVarM139230l.m139274k(entry.getKey(), entry.getValue());
            }
        }
        C35092c c35092cM139209v = bVarM139230l.m139280q(this.f85873s).m139278o().m139189F(2147483647L, TimeUnit.MILLISECONDS).m139209v();
        this.f85874t = c35092cM139209v;
        this.f85871q = c35092cM139209v.m139179k();
        return this.f85873s.contentLength();
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        this.f85863i.mo92010b(this.f85868n, 1);
    }

    /* renamed from: v */
    public void m93271v(InterfaceC23282o listener) {
        this.f85863i.m93241f(listener);
    }

    /* renamed from: w */
    public final RequestBody m93272w() {
        try {
            C41169b c41169b = new C41169b();
            c41169b.m166563g().observeForever(new a());
            MultipartBody.Builder type = new MultipartBody.Builder(this.f85867m).setType(MultipartBody.FORM);
            Map<String, String> map = this.f85864j;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        type.addPart(new C41170c(new FormBody.Builder().add(entry.getKey(), entry.getValue()).build(), c41169b));
                    }
                }
            }
            Map<String, File> map2 = this.f85865k;
            if (map2 != null) {
                for (Map.Entry<String, File> entry2 : map2.entrySet()) {
                    String key = entry2.getKey();
                    File value = entry2.getValue();
                    if (key != null && value != null) {
                        type.addFormDataPart(key, value.getName(), new C41170c(new C35096g(value, C39262e.m159743e(C39260c.m159709b(value))), c41169b));
                    }
                }
            }
            return type.build();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: y */
    public String m93274y() {
        return this.f85868n;
    }

    /* renamed from: z */
    public InterfaceC23282o m93275z() {
        return this.f85863i;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ Long mo886e(Void[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Long lM93273x = m93273x(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lM93273x;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: m */
    public void mo93270m() {
        super.mo93270m();
        this.f85869o = true;
        C35092c c35092c = this.f85874t;
        if (c35092c != null && !c35092c.isCanceled()) {
            this.f85874t.cancel();
        }
    }

    /* renamed from: x */
    public Long m93273x(Void... params) {
        long jM93269E;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            jM93269E = m93269E();
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f85870p = e11;
            jM93269E = -1;
        }
        Long lValueOf = Long.valueOf(jM93269E);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return lValueOf;
    }
}
