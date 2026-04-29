package com.chaoxing.mobile.webapp;

import android.graphics.Bitmap;
import android.view.View;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23297t {

    /* renamed from: a */
    public int f85916a;

    /* renamed from: b */
    public String f85917b;

    /* renamed from: c */
    public String f85918c;

    /* renamed from: d */
    public String f85919d;

    /* renamed from: e */
    public List<C23297t> f85920e;

    /* renamed from: f */
    public int f85921f;

    /* renamed from: g */
    public int f85922g;

    /* renamed from: h */
    public int f85923h;

    /* renamed from: i */
    public C25836a f85924i = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.t$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC23298u f85925a;

        /* renamed from: b */
        public final /* synthetic */ File f85926b;

        public a(final InterfaceC23298u val$callback, final File val$filePath) {
            this.f85925a = val$callback;
            this.f85926b = val$filePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f85925a.m93353a(loadedImage);
                C26119y.m106935m0(loadedImage, this.f85926b.getAbsolutePath());
            }
        }
    }

    /* renamed from: b */
    public static C23297t m93333b(String jsonvalue) {
        try {
            return m93334c(new JSONObject(jsonvalue));
        } catch (JSONException e11) {
            C6335d.m22919d().mo22912w("cx", "fromJson error!", e11);
            return null;
        }
    }

    /* renamed from: c */
    public static C23297t m93334c(JSONObject jsonObject) {
        C23297t c23297t = new C23297t();
        try {
            c23297t.f85917b = jsonObject.optString("icon");
            c23297t.f85918c = jsonObject.optString("menu");
            c23297t.f85919d = jsonObject.optString("option");
            c23297t.f85916a = jsonObject.optInt("show");
            c23297t.f85921f = jsonObject.optInt("index");
            c23297t.f85922g = jsonObject.optInt("width", 24);
            c23297t.f85923h = jsonObject.optInt("height", 24);
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                c23297t.f85920e = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    C23297t c23297tM93334c = m93334c(jSONArrayOptJSONArray.getJSONObject(i11));
                    if (c23297tM93334c != null) {
                        c23297t.f85920e.add(c23297tM93334c);
                    }
                }
            }
            return c23297t;
        } catch (JSONException e11) {
            C6335d.m22919d().mo22912w("cx", "fromJson error!", e11);
            return c23297t;
        }
    }

    /* renamed from: a */
    public void m93335a(String url, final File filePath, final InterfaceC23298u callback) {
        this.f85924i.m105607l(url, new a(callback, filePath));
    }

    /* renamed from: d */
    public List<C23297t> m93336d() {
        return this.f85920e;
    }

    /* renamed from: e */
    public int m93337e() {
        return this.f85923h;
    }

    /* renamed from: f */
    public String m93338f() {
        return this.f85917b;
    }

    /* renamed from: g */
    public int m93339g() {
        return this.f85921f;
    }

    /* renamed from: h */
    public String m93340h() {
        return this.f85919d;
    }

    /* renamed from: i */
    public String m93341i() {
        return this.f85918c;
    }

    /* renamed from: j */
    public int m93342j() {
        return this.f85916a;
    }

    /* renamed from: k */
    public int m93343k() {
        return this.f85922g;
    }

    /* renamed from: l */
    public Bitmap m93344l(InterfaceC23298u callback) {
        if (C26117w.m106867s(this.f85917b)) {
            return null;
        }
        String strM4695d = C3030c.m4695d(this.f85917b);
        if (C26117w.m106867s(strM4695d)) {
            return null;
        }
        File file = new File(strM4695d);
        File parentFile = file.getParentFile();
        if (!parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        if (file.isFile()) {
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile != null) {
                callback.m93353a(bitmapDecodeFile);
                return bitmapDecodeFile;
            }
            file.delete();
        }
        m93335a(this.f85917b, file, callback);
        return null;
    }

    /* renamed from: m */
    public void m93345m(int height) {
        this.f85923h = height;
    }

    /* renamed from: n */
    public void m93346n(String iconUrl) {
        this.f85917b = iconUrl;
    }

    /* renamed from: o */
    public void m93347o(int index) {
        this.f85921f = index;
    }

    /* renamed from: p */
    public void m93348p(int show) {
        this.f85916a = show;
    }

    /* renamed from: q */
    public void m93349q(int width) {
        this.f85922g = width;
    }
}
