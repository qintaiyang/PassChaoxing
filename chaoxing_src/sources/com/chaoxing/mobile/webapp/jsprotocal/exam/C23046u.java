package com.chaoxing.mobile.webapp.jsprotocal.exam;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.course.shot.C11632b;
import com.chaoxing.mobile.course.shot.MediaProjectionService;
import com.chaoxing.mobile.exam.collect.C12178b;
import com.chaoxing.mobile.exam.collect.C12184h;
import com.chaoxing.mobile.exam.collect.C12185i;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.exam.upload.C12216b;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.bean.CollectData;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import es.C32885c;
import es.InterfaceC32884b;
import es.InterfaceC32897o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p517di.C32595c;
import p517di.C32599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_MONITOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23046u extends AbstractC22898a {

    /* renamed from: x */
    public static final int f85080x = 65400;

    /* renamed from: y */
    public static InterfaceC32884b f85081y;

    /* renamed from: z */
    public static InterfaceC32897o f85082z;

    /* renamed from: k */
    public final WebClient f85083k;

    /* renamed from: l */
    public Activity f85084l;

    /* renamed from: m */
    public String f85085m;

    /* renamed from: n */
    public long f85086n;

    /* renamed from: o */
    public long f85087o;

    /* renamed from: p */
    public int f85088p;

    /* renamed from: q */
    public int f85089q;

    /* renamed from: r */
    public int f85090r;

    /* renamed from: s */
    public int f85091s;

    /* renamed from: t */
    public String f85092t;

    /* renamed from: u */
    public String f85093u;

    /* renamed from: v */
    public Handler f85094v;

    /* renamed from: w */
    public final C11632b.d f85095w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.u$a */
    public class a implements C11632b.d {

        /* renamed from: a */
        public CollectData f85096a;

        public a() {
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: a */
        public void mo44920a(String msg) {
            C23046u c23046u = C23046u.this;
            c23046u.m91917r("CLIENT_SCREEN_MONITOR_STATUS", c23046u.m92491V(0));
            String strM93663e = C23365x.m93659c().m93663e(C23046u.this.m91910k());
            C12178b.m46969d().m46970a(strM93663e, "shot_end_error_" + msg);
            C23046u.this.m92488R();
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: c */
        public void mo44922c() {
            C23046u c23046u = C23046u.this;
            c23046u.m91917r("CLIENT_SCREEN_MONITOR_STATUS", c23046u.m92491V(1));
            C23046u.this.m92490T();
            C6335d.m22919d().mo22952m("shotStart");
            CollectData collectData = new CollectData();
            this.f85096a = collectData;
            collectData.setCaptureType(CollectData.CaptureType.SCREEN_SHOT.ordinal());
            this.f85096a.setUploadStatus(0);
            this.f85096a.setPicCollectTime(System.currentTimeMillis());
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: d */
        public void mo44923d() {
            C23046u c23046u = C23046u.this;
            c23046u.m91917r("CLIENT_SCREEN_MONITOR_STATUS", c23046u.m92491V(-10));
            C23046u.this.m92488R();
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: b */
        public void mo44921b(MediaProjectionService mMediaProjectionService) {
            C11632b.m44894n().m44897B(C23046u.this.f85095w);
            C23046u.this.m92499c0();
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: e */
        public void mo44924e(String path) {
            C6335d.m22919d().mo22952m("shotEnd");
            if (C23046u.this.f85084l != null && !C23046u.this.f85084l.isFinishing()) {
                if (C23046u.this.f85084l == null || !C23046u.this.f85084l.isFinishing()) {
                    this.f85096a.setLocalPath(path);
                    this.f85096a.setCollectStatus(1);
                    this.f85096a.setUploadStatus(0);
                    this.f85096a.setCompleteTime(System.currentTimeMillis());
                    C23046u.this.m92488R();
                    C23046u.this.m92495W(this.f85096a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.exam.u$b */
    public class b implements C12216b.a {
        public b() {
        }

        @Override // com.chaoxing.mobile.exam.upload.C12216b.a
        /* renamed from: a */
        public void mo47177a(Result<List<CollectData>> data) {
            C23046u.this.m92496X(data);
        }
    }

    /* renamed from: H */
    public static /* synthetic */ void m92478H(C23046u c23046u) {
        Activity activity = c23046u.f85084l;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        if (FaceCollectManager.m46881Z().m46931c0() == 1) {
            c23046u.f85084l.getWindow().addFlags(8192);
        } else if (FaceCollectManager.m46881Z().m46931c0() == 0) {
            c23046u.m92490T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m92488R() {
        this.f85094v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.r
            @Override // java.lang.Runnable
            public final void run() {
                C23046u.m92478H(this.f85078a);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m92490T() {
        Activity activity = this.f85084l;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        this.f85084l.getWindow().clearFlags(8192);
        View decorView = this.f85084l.getWindow().getDecorView();
        if (decorView != null) {
            decorView.requestLayout();
            decorView.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public String m92491V(int status) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", status);
            jSONObject.put("funconfig", this.f85085m);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: b0 */
    private void m92492b0() {
        this.f85087o = 0L;
        this.f85086n = 0L;
        C12216b.m47170f().m47174d();
        C12185i.m47002e().m47009k();
        C12184h.m46992d().m46996g();
        C11632b.m44894n().m44914w(this.f85095w);
    }

    /* renamed from: d0 */
    private void m92493d0() {
        this.f85087o = 0L;
        C12185i.m47002e().m47003d();
        C12185i.m47002e().m47011m(null);
    }

    /* renamed from: U */
    public final void m92494U() {
        if (this.f85088p != 1) {
            m92493d0();
            return;
        }
        C12185i.m47002e().m47011m(new C12185i.d() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.s
            @Override // com.chaoxing.mobile.exam.collect.C12185i.d
            /* renamed from: a */
            public final void mo47012a() {
                this.f85079a.m92499c0();
            }
        });
        if (this.f85089q == 1) {
            C12185i.m47002e().m47007i(this.f85090r, this.f85091s);
            return;
        }
        if (this.f85086n != this.f85087o) {
            C12185i.m47002e().m47003d();
        }
        this.f85087o = this.f85086n;
        m92498a0();
    }

    /* renamed from: X */
    public final void m92496X(Result<List<CollectData>> data) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("controlType", this.f85089q);
            jSONObject.put("cxcid", f85081y.get());
            jSONObject.put("cxtime", Long.toString(jCurrentTimeMillis));
            if (data == null || data.getData() == null || data.getData().isEmpty()) {
                m92497Y(jCurrentTimeMillis, jSONObject);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("objectId", data.getData().get(0).getObjectId());
            jSONObject2.put("completeTime", data.getData().get(0).getCompleteTime());
            jSONObject2.put("picCollectTime", data.getData().get(0).getPicCollectTime());
            jSONObject.put("data", jSONObject2);
            HashMap map = new HashMap();
            map.put("objectId", data.getData().get(0).getObjectId());
            map.put("completeTime", data.getData().get(0).getCompleteTime() + "");
            map.put("picCollectTime", data.getData().get(0).getPicCollectTime() + "");
            jSONObject.put("signToken", C32885c.m133699a().m133700b(f85081y, f85082z, Long.toString(jCurrentTimeMillis), map));
            jSONObject.put("funconfig", this.f85085m);
            m91916q(jSONObject.toString());
            C6335d.m22919d().mo22905d("xxxxx_exam_screen_monitor_result", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Y */
    public final void m92497Y(long time, JSONObject jo2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("objectId", "");
        jSONObject.put("completeTime", "");
        jSONObject.put("picCollectTime", "");
        HashMap map = new HashMap();
        map.put("objectId", "");
        map.put("completeTime", "");
        map.put("picCollectTime", "");
        jo2.put("signToken", C32885c.m133699a().m133700b(f85081y, f85082z, Long.toString(time), map));
        jo2.put("funconfig", this.f85085m);
        m91916q(jo2.toString());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        this.f85083k.m106547q();
        if (requestCode == 65400) {
            if (data == null || resultCode != -1) {
                m91917r("CLIENT_SCREEN_MONITOR_STATUS", m92491V(-1));
                return;
            }
            C11632b.m44894n().m44917z(resultCode, data);
            C11632b.m44894n().m44897B(this.f85095w);
            C11632b.m44894n().m44902i(this.f85095w);
            m92494U();
        }
    }

    /* renamed from: a0 */
    public final void m92498a0() {
        if (this.f85087o < 0) {
            m92499c0();
        } else {
            C12185i.m47002e().m47006h(0L, this.f85087o);
        }
    }

    /* renamed from: c0 */
    public final void m92499c0() {
        this.f85094v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.exam.t
            @Override // java.lang.Runnable
            public final void run() {
                C11632b.m44894n().m44899D();
            }
        }, 200L);
    }

    public C23046u(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85085m = "";
        this.f85086n = 0L;
        this.f85087o = 0L;
        this.f85088p = 0;
        this.f85089q = 0;
        this.f85094v = new Handler(Looper.getMainLooper());
        this.f85095w = new a();
        this.f85084l = activity;
        this.f85083k = webClient;
        f85081y = C32595c.m132529a();
        f85082z = C32599g.m132533a();
    }

    /* renamed from: S */
    private void m92489S() {
        if (C11632b.m44895o()) {
            if (C11632b.m44894n().m44908q()) {
                C11632b.m44894n().m44902i(this.f85095w);
                C11632b.m44894n().m44897B(this.f85095w);
                m92494U();
                return;
            } else if (Build.VERSION.SDK_INT >= 34) {
                m91904D(((MediaProjectionManager) this.f85084l.getSystemService("media_projection")).createScreenCaptureIntent(MediaProjectionConfig.createConfigForDefaultDisplay()), f85080x);
                return;
            } else {
                m91904D(((MediaProjectionManager) this.f85084l.getSystemService("media_projection")).createScreenCaptureIntent(), f85080x);
                return;
            }
        }
        C6518a.m23606k(this.f85084l, "版本过低,无法截屏").m23623s();
    }

    /* renamed from: W */
    public final void m92495W(CollectData data) {
        C12216b.m47170f().m47176g(new b());
        ArrayList arrayList = new ArrayList();
        arrayList.add(data);
        C12216b.m47170f().m47173c(UUID.randomUUID().toString(), this.f85093u, this.f85092t, "", arrayList);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        m92492b0();
        C11632b.m44894n().m44905l();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85088p = jSONObject.optInt("enable");
            this.f85089q = jSONObject.optInt("controlType");
            this.f85085m = jSONObject.optString("funconfig");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("random");
            if (jSONObjectOptJSONObject != null) {
                this.f85090r = jSONObjectOptJSONObject.optInt("randomMin", 1);
                this.f85091s = jSONObjectOptJSONObject.optInt("randomMax", 2);
            }
            this.f85086n = jSONObject.optLong("internalTime", -1L);
            this.f85092t = jSONObject.optString("uploadParams");
            this.f85093u = jSONObject.optString("uploadConfig");
            if (this.f85088p == 1) {
                m92489S();
            } else {
                m92492b0();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
