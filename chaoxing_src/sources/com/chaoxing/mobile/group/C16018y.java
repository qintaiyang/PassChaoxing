package com.chaoxing.mobile.group;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.group.C14537u;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16018y {

    /* renamed from: e */
    public static final int f57241e = 1;

    /* renamed from: f */
    public static final int f57242f = 2;

    /* renamed from: b */
    public C14537u f57244b;

    /* renamed from: d */
    public e f57246d;

    /* renamed from: a */
    public d f57243a = new d();

    /* renamed from: c */
    public boolean f57245c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.y$a */
    public class a implements C14537u.f {

        /* renamed from: a */
        public final /* synthetic */ double f57247a;

        /* renamed from: b */
        public final /* synthetic */ String f57248b;

        /* renamed from: c */
        public final /* synthetic */ String f57249c;

        /* renamed from: d */
        public final /* synthetic */ int f57250d;

        /* renamed from: e */
        public final /* synthetic */ String f57251e;

        @Override // com.chaoxing.mobile.group.C14537u.f
        /* renamed from: a */
        public void mo49484a(int score) {
            if (score == this.f57247a) {
                return;
            }
            C16018y.this.m62024h(this.f57248b, this.f57249c, score + "", this.f57250d, this.f57251e);
        }

        public a(final double val$beforeScore, final String val$resid, final String val$puid, final int val$type, final String val$bbsid) {
            this.f57247a = val$beforeScore;
            this.f57248b = val$resid;
            this.f57249c = val$puid;
            this.f57250d = val$type;
            this.f57251e = val$bbsid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.y$b */
    public class b implements C14537u.f {

        /* renamed from: a */
        public final /* synthetic */ double f57253a;

        /* renamed from: b */
        public final /* synthetic */ Context f57254b;

        /* renamed from: c */
        public final /* synthetic */ String f57255c;

        /* renamed from: d */
        public final /* synthetic */ String f57256d;

        /* renamed from: e */
        public final /* synthetic */ int f57257e;

        /* renamed from: f */
        public final /* synthetic */ String f57258f;

        @Override // com.chaoxing.mobile.group.C14537u.f
        /* renamed from: a */
        public void mo49484a(int score) {
            if (score == this.f57253a) {
                return;
            }
            if (C16018y.this.f57245c) {
                C6518a.m23606k(this.f57254b, "正在打分中请稍后...").m23623s();
                return;
            }
            C16018y.this.m62024h(this.f57255c, this.f57256d, score + "", this.f57257e, this.f57258f);
        }

        public b(final double val$beforeScore, final Context val$context, final String val$resid, final String val$puid, final int val$type, final String val$bbsid) {
            this.f57253a = val$beforeScore;
            this.f57254b = val$context;
            this.f57255c = val$resid;
            this.f57256d = val$puid;
            this.f57257e = val$type;
            this.f57258f = val$bbsid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.y$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$url;

        public c(final String val$url) {
            this.val$url = val$url;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            C16018y.this.f57243a.sendEmptyMessage(0);
            try {
                strM135959g = C33627c.m135959g(this.val$url);
            } catch (Exception e11) {
                e11.printStackTrace();
                strM135959g = null;
            }
            if (C26117w.m106867s(strM135959g)) {
                C16018y.this.m62025i("网络通信出现问题，获取数据失败，稍后再试试吧");
                C16018y.this.f57243a.sendEmptyMessage(3);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM135959g);
                if (jSONObject.getInt("result") == 1) {
                    String strOptString = jSONObject.optString("data");
                    String strOptString2 = jSONObject.optString("msg");
                    if (!C26117w.m106867s(strOptString)) {
                        C16018y.this.m62026j((ScoreItem) C41243d.m166798a().m107935r(strOptString, ScoreItem.class), strOptString2);
                    }
                } else {
                    String string = jSONObject.getString("errorMsg");
                    if (C26117w.m106867s(string)) {
                        C16018y.this.m62025i("网络通信出现问题，获取数据失败，稍后再试试吧");
                    } else {
                        C16018y.this.m62025i(string);
                    }
                }
            } catch (JSONException e12) {
                e12.printStackTrace();
                C16018y.this.m62025i("网络通信出现问题，获取数据失败，稍后再试试吧");
            }
            C16018y.this.f57243a.sendEmptyMessage(3);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.y$d */
    public class d extends Handler {
        public static final int HANDLER_MESSAGE_COMPLETE = 3;
        public static final int HANDLER_MESSAGE_ERROR = 2;
        public static final int HANDLER_MESSAGE_START = 0;
        public static final int HANDLER_MESSAGE_SUCCESS = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (C16018y.this.f57246d != null) {
                C16018y.this.f57245c = false;
                int i11 = msg.what;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 == 3) {
                                C16018y.this.f57246d.onComplete();
                            }
                        } else {
                            C16018y.this.f57246d.onError((String) msg.obj);
                        }
                    } else {
                        Bundle data = msg.getData();
                        String string = data.getString("msg");
                        ScoreItem scoreItem = (ScoreItem) data.getParcelable("data");
                        if (scoreItem != null) {
                            C16018y.this.f57246d.mo59567a(scoreItem, string);
                        }
                    }
                } else {
                    C16018y.this.f57246d.onStart();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.y$e */
    public interface e {
        /* renamed from: a */
        void mo59567a(ScoreItem score, String msg);

        void onComplete();

        void onError(String msg);

        void onStart();
    }

    /* renamed from: e */
    public String m62021e(int type, String puid, String resid, String score, String bbsid) {
        if (type == 1) {
            return C21883s.m87216q5(puid, resid, score, bbsid);
        }
        if (type != 2) {
            return null;
        }
        return C21883s.m87201p5(puid, resid, score, bbsid);
    }

    /* renamed from: f */
    public void m62022f(final Context context, final View parent, final String resid, final String puid, final int type, final double beforeScore, float maxScore, float minScore, String bbsid, boolean isCourseGroups) {
        C14537u c14537u = new C14537u();
        this.f57244b = c14537u;
        c14537u.m56076k(minScore, maxScore);
        this.f57244b.m56075j(beforeScore);
        this.f57244b.m56077l(new a(beforeScore, resid, puid, type, bbsid));
        if (type == 2) {
            this.f57244b.m56081p(parent, context, isCourseGroups);
        } else {
            this.f57244b.m56079n(parent, context);
        }
    }

    /* renamed from: g */
    public void m62023g(final Context context, final View parent, final String resid, final String puid, final int type, final double beforeScore, final String bbsid, boolean isCourseGroups) {
        C14537u c14537u = new C14537u();
        this.f57244b = c14537u;
        c14537u.m56075j(beforeScore);
        this.f57244b.m56077l(new b(beforeScore, context, resid, puid, type, bbsid));
        if (type == 2) {
            this.f57244b.m56081p(parent, context, isCourseGroups);
        } else {
            this.f57244b.m56079n(parent, context);
        }
    }

    /* renamed from: h */
    public void m62024h(String resid, String puid, final String score, int type, String bbsid) {
        if (this.f57246d == null) {
            return;
        }
        this.f57245c = true;
        String strM62021e = m62021e(type, puid, resid, score, bbsid);
        if (C26117w.m106867s(strM62021e)) {
            return;
        }
        new Thread(new c(strM62021e)).start();
    }

    /* renamed from: k */
    public void m62027k(e onMarkResListener) {
        this.f57246d = onMarkResListener;
    }

    /* renamed from: i */
    public void m62025i(String errorMsg) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = errorMsg;
        this.f57243a.sendMessage(messageObtain);
    }

    /* renamed from: j */
    public void m62026j(ScoreItem scoreItem, String msg) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        Bundle bundle = new Bundle();
        bundle.putString("msg", msg);
        bundle.putParcelable("data", scoreItem);
        messageObtain.setData(bundle);
        this.f57243a.sendMessage(messageObtain);
    }
}
