package com.chaoxing.mobile.webapp.jsprotocal.common;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.course.shot.C11632b;
import com.chaoxing.mobile.course.shot.MediaProjectionService;
import com.chaoxing.mobile.exam.collect.C12183g;
import com.chaoxing.mobile.exam.collect.C12184h;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p620ha.C33617e;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C22934f1.f84658B)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22934f1 extends AbstractC22898a {

    /* renamed from: A */
    public static final int f84657A = 65281;

    /* renamed from: B */
    public static final String f84658B = "CLIENT_SNAPSHOT";

    /* renamed from: z */
    public static final int f84659z = 65399;

    /* renamed from: k */
    public final WebClient f84660k;

    /* renamed from: l */
    public final C23017d f84661l;

    /* renamed from: m */
    public Activity f84662m;

    /* renamed from: n */
    public String f84663n;

    /* renamed from: o */
    public String f84664o;

    /* renamed from: p */
    public String f84665p;

    /* renamed from: q */
    public int f84666q;

    /* renamed from: r */
    public int f84667r;

    /* renamed from: s */
    public int f84668s;

    /* renamed from: t */
    public String f84669t;

    /* renamed from: u */
    public String f84670u;

    /* renamed from: v */
    public Handler f84671v;

    /* renamed from: w */
    public int f84672w;

    /* renamed from: x */
    public C11632b.d f84673x;

    /* renamed from: y */
    public C12184h.b f84674y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$a */
    public class a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f84675d;

        public a(final String val$tempPath) {
            this.f84675d = val$tempPath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (C22934f1.this.f84662m == null || C22934f1.this.f84662m.isFinishing()) {
                return;
            }
            C26119y.m106935m0(resource, this.f84675d);
            C22934f1.this.f84663n = this.f84675d;
            C22934f1.this.f84660k.m106547q();
            C11632b.m44894n().m44916y(C22934f1.this.f84663n);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            if (C22934f1.this.f84662m == null || C22934f1.this.f84662m.isFinishing()) {
                return;
            }
            C22934f1.this.f84660k.m106528K();
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C22934f1.this.f84662m != null && C22934f1.this.f84662m.getWindow() != null) {
                if (FaceCollectManager.m46881Z().m46931c0() == 1) {
                    C22934f1.this.f84662m.getWindow().addFlags(8192);
                } else if (FaceCollectManager.m46881Z().m46931c0() == 0) {
                    C22934f1.this.m92078b0();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$c */
    public class c implements C11632b.d {
        public c() {
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: b */
        public void mo44921b(MediaProjectionService mMediaProjectionService) {
            if (C22934f1.this.f84672w == 4) {
                C22934f1 c22934f1 = C22934f1.this;
                c22934f1.m91917r(C22934f1.f84658B, c22934f1.m92083e0(1));
            } else {
                C11632b.m44894n().m44897B(C22934f1.this.f84673x);
                C11632b.m44894n().m44902i(C22934f1.this.f84673x);
                C22934f1.this.m92090m0();
            }
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: a */
        public void mo44920a(String msg) {
            C6335d.m22919d().mo22952m("shotError");
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: c */
        public void mo44922c() {
            C6335d.m22919d().mo22952m("shotStart");
            if (C22934f1.this.f84672w != 3) {
                C22934f1.this.f84660k.m106528K();
            }
            C22934f1.this.m92078b0();
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: e */
        public void mo44924e(String path) throws Throwable {
            C6335d.m22919d().mo22952m("shotEnd");
            if (C22934f1.this.f84662m != null && !C22934f1.this.f84662m.isFinishing()) {
                C22934f1.this.m92077Y();
                if (C22934f1.this.f84672w == 1) {
                    C22934f1.this.m92082d0();
                } else if (C22934f1.this.f84672w == 0) {
                    C22934f1.this.m92086i0(path);
                    C22934f1.this.m92085h0(path);
                } else if (C22934f1.this.f84672w == 2) {
                    if (C33960f.m137137m(path)) {
                        File file = new File(path);
                        if (file.exists()) {
                            Uri uriFromFile = Uri.fromFile(file);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(uriFromFile);
                            C22934f1.this.f84661l.m92407x(C22934f1.this.f84662m, arrayList, 65281);
                        }
                    }
                } else if (C22934f1.this.f84672w == 3) {
                    if (C22934f1.this.f84662m != null && !C22934f1.this.f84662m.isFinishing()) {
                        C22934f1.this.m92093q0(new File(path));
                    } else {
                        return;
                    }
                }
                if (C22934f1.this.f84672w != 3) {
                    C22934f1.this.f84660k.m106547q();
                }
            }
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: d */
        public void mo44923d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$d */
    public class d extends C2815a<Map<String, String>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$e */
    public class e implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ File f84679a;

        public e(final File val$file) {
            this.f84679a = val$file;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object instanceof Result) {
                Result result = (Result) object;
                if (result.getStatus() == 1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (cloudDiskFile1 == null) {
                        CloudDiskFile1 cloudDiskFile12 = new CloudDiskFile1();
                        C22934f1 c22934f1 = C22934f1.this;
                        c22934f1.m91917r(C22934f1.f84658B, c22934f1.m92084f0(0, cloudDiskFile12));
                    } else {
                        if (C22934f1.this.f84662m == null || C22934f1.this.f84662m.isFinishing()) {
                            return;
                        }
                        cloudDiskFile1.setCloudType(1);
                        C22934f1 c22934f12 = C22934f1.this;
                        c22934f12.m91917r(C22934f1.f84658B, c22934f12.m92084f0(1, cloudDiskFile1));
                    }
                } else {
                    CloudDiskFile1 cloudDiskFile13 = new CloudDiskFile1();
                    C22934f1 c22934f13 = C22934f1.this;
                    c22934f13.m91917r(C22934f1.f84658B, c22934f13.m92084f0(0, cloudDiskFile13));
                }
            } else {
                CloudDiskFile1 cloudDiskFile14 = new CloudDiskFile1();
                C22934f1 c22934f14 = C22934f1.this;
                c22934f14.m91917r(C22934f1.f84658B, c22934f14.m92084f0(0, cloudDiskFile14));
            }
            C12183g.m46987b(this.f84679a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.f1$f */
    public class f implements C12184h.b {
        public f() {
        }

        @Override // com.chaoxing.mobile.exam.collect.C12184h.b
        /* renamed from: a */
        public void mo46998a() {
            C22934f1.this.m92091o0();
        }
    }

    /* renamed from: k0 */
    public final void m92088k0() {
        this.f84667r = 0;
        this.f84666q = 0;
        C12184h.m46992d().m46993c();
        C12184h.m46992d().m46996g();
        C11632b.m44894n().m44914w(this.f84673x);
        C11632b.m44894n().m44905l();
    }

    /* renamed from: p0 */
    public final void m92092p0() {
        this.f84667r = 0;
        C12184h.m46992d().m46993c();
        C12184h.m46992d().m46997h(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m92077Y() {
        this.f84671v.postDelayed(new b(), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public void m92078b0() {
        Activity activity = this.f84662m;
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        this.f84662m.getWindow().clearFlags(8192);
        View decorView = this.f84662m.getWindow().getDecorView();
        decorView.requestLayout();
        decorView.invalidate();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        this.f84660k.m106547q();
        if (requestCode != 65399) {
            if (requestCode == 65281) {
                if (resultCode != -1 || data == null) {
                    m92087j0("");
                    return;
                } else {
                    m92087j0(data.getStringExtra("images"));
                    return;
                }
            }
            return;
        }
        if (data != null && resultCode == -1) {
            C11632b.m44894n().m44902i(this.f84673x);
            C11632b.m44894n().m44897B(this.f84673x);
            C11632b.m44894n().m44917z(resultCode, data);
            return;
        }
        int i11 = this.f84672w;
        if (i11 == 3) {
            m91917r(f84658B, m92084f0(-1, null));
        } else if (i11 == 4) {
            m91917r(f84658B, m92083e0(-1));
        }
    }

    /* renamed from: d0 */
    public final void m92082d0() {
        this.f84660k.m106547q();
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(this.f84664o);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        C13449m.m51821K(this.f84662m, 2, sourceData, null, 0);
    }

    /* renamed from: e0 */
    public final String m92083e0(int status) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("permissionStatus", status);
            jSONObject.put("funconfig", this.f84665p);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: f0 */
    public final String m92084f0(int status, CloudDiskFile1 cloudDiskFile) {
        JSONObject jSONObject = new JSONObject();
        String objectId = "";
        if (cloudDiskFile != null) {
            try {
                if (!C33960f.m137127c(cloudDiskFile.getObjectId())) {
                    objectId = cloudDiskFile.getObjectId();
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        jSONObject.put("objectId", objectId);
        jSONObject.put("captureStatus", status);
        jSONObject.put("funconfig", this.f84665p);
        return jSONObject.toString();
    }

    /* renamed from: i0 */
    public final void m92086i0(String path) {
        File file = new File(path);
        if (file.exists()) {
            try {
                String name = file.getName();
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
                jSONObject.put("name", name);
                jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
                jSONObject.put("data", C22784o.m91410j(path));
                jSONArray.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("files", jSONArray);
                m91917r(f84658B, jSONObject2.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: j0 */
    public final void m92087j0(String images) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("files", images);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l0 */
    public final void m92089l0() {
        int i11;
        int i12 = this.f84667r;
        if (i12 > 0 && (i11 = this.f84666q) > 0 && i11 != i12) {
            this.f84667r = i11;
            if (this.f84668s != 1) {
                m92092p0();
                return;
            }
            C12184h.m46992d().m46993c();
            C12184h.m46992d().m46995f(this.f84667r);
            C12184h.m46992d().m46997h(this.f84674y);
            return;
        }
        int i13 = this.f84666q;
        if (i13 <= 0 || i12 != 0) {
            return;
        }
        this.f84667r = i13;
        if (this.f84668s != 1) {
            m92092p0();
        } else {
            C12184h.m46992d().m46995f(this.f84667r);
            C12184h.m46992d().m46997h(this.f84674y);
        }
    }

    /* renamed from: m0 */
    public final void m92090m0() {
        this.f84671v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.e1
            @Override // java.lang.Runnable
            public final void run() {
                C11632b.m44894n().m44899D();
            }
        }, 200L);
    }

    /* renamed from: q0 */
    public final void m92093q0(File file) {
        if (file == null || !file.exists()) {
            m91917r(f84658B, m92084f0(-1, null));
            return;
        }
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        if (C33960f.m137127c(this.f84669t)) {
            cloudUploadConfig.putRequestParams("uploadtype", "examkeeper");
        } else {
            Map map = (Map) C0133a.m638c(this.f84669t, new d().m2969g());
            for (String str : map.keySet()) {
                cloudUploadConfig.putRequestParams(str, (String) map.get(str));
            }
        }
        C10808c.m41099q().m41105F(m91910k(), cloudUploadConfig, Uri.fromFile(file), new e(file));
    }

    public C22934f1(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84665p = "";
        this.f84666q = 0;
        this.f84667r = 0;
        this.f84668s = 0;
        this.f84671v = new Handler(Looper.getMainLooper());
        this.f84672w = 0;
        this.f84673x = new c();
        this.f84674y = new f();
        this.f84662m = activity;
        this.f84660k = webClient;
        this.f84661l = new C23017d();
    }

    /* renamed from: g0 */
    private void m92079g0(final String mLitUrl) {
        String strM4697f = C3030c.m4697f(mLitUrl);
        if (!C26117w.m106867s(strM4697f) && new File(strM4697f).exists()) {
            this.f84663n = strM4697f;
            m92080a0();
        } else {
            ComponentCallbacks2C5403c.m17352C(this.f84662m).mo17592t().load(mLitUrl).m17544j1(new a(strM4697f));
        }
    }

    /* renamed from: a0 */
    public final void m92080a0() {
        if (C11632b.m44895o()) {
            if (C11632b.m44894n().m44908q()) {
                C11632b.m44894n().m44902i(this.f84673x);
                C11632b.m44894n().m44897B(this.f84673x);
                m92090m0();
                return;
            } else if (Build.VERSION.SDK_INT >= 34) {
                m91904D(((MediaProjectionManager) this.f84662m.getSystemService("media_projection")).createScreenCaptureIntent(MediaProjectionConfig.createConfigForDefaultDisplay()), f84659z);
                return;
            } else {
                m91904D(((MediaProjectionManager) this.f84662m.getSystemService("media_projection")).createScreenCaptureIntent(), f84659z);
                return;
            }
        }
        C6518a.m23606k(this.f84662m, "版本过低,无法截屏").m23623s();
    }

    /* renamed from: c0 */
    public final void m92081c0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f84664o = new File(C39258a.m159705g(m91909j(), "image", new String[0]).getDirectory(), jCurrentTimeMillis + ".png").getAbsolutePath();
        C11632b.m44894n().m44896A(this.f84664o);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        m92088k0();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106867s(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                this.f84672w = jSONObject.optInt("type");
                boolean zOptBoolean = jSONObject.optBoolean("reTakeAuth", false);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("internalTime", -1);
                    this.f84666q = iOptInt;
                    if (iOptInt >= 0 && iOptInt <= 10000) {
                        this.f84666q = 10000;
                    }
                    this.f84665p = jSONObjectOptJSONObject.optString("funconfig");
                    this.f84668s = jSONObjectOptJSONObject.optInt("enable", 0);
                    this.f84669t = jSONObjectOptJSONObject.optString("uploadParams");
                    this.f84670u = jSONObjectOptJSONObject.optString("uploadConfig");
                    if (this.f84668s == 0) {
                        m92092p0();
                        return;
                    }
                }
                int i11 = this.f84672w;
                if (i11 == 1) {
                    m92079g0(jSONObject.optString("litUrl"));
                    m92091o0();
                    return;
                }
                if (i11 != 0 && i11 != 2) {
                    if (i11 == 3) {
                        if (this.f84666q < 0) {
                            m92091o0();
                            return;
                        } else {
                            m92089l0();
                            return;
                        }
                    }
                    if (i11 == 4) {
                        if (zOptBoolean) {
                            m92088k0();
                            m92091o0();
                            return;
                        } else if (C11632b.m44894n().m44908q()) {
                            m91917r(f84658B, m92083e0(1));
                            return;
                        } else {
                            m92091o0();
                            return;
                        }
                    }
                    return;
                }
                m92091o0();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: h0 */
    public final void m92085h0(String imageFilePath) throws Throwable {
        C33617e.m135922q(m91909j(), new File(imageFilePath), null);
    }

    /* renamed from: o0 */
    public final void m92091o0() {
        m92081c0();
        m92080a0();
    }
}
