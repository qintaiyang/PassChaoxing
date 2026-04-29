package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.loader.Result;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33964j;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p681jc.C35133c;
import tc.C40272c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_EDIT_IMAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22957q0 extends AbstractC22898a {

    /* renamed from: k */
    public String f84794k;

    /* renamed from: l */
    public String f84795l;

    /* renamed from: m */
    public String f84796m;

    /* renamed from: n */
    public int f84797n;

    /* renamed from: o */
    public int f84798o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.q0$a */
    public class a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f84799d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.q0$a$a, reason: collision with other inner class name */
        public class RunnableC42156a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$resource;

            public RunnableC42156a(final Bitmap val$resource) {
                this.val$resource = val$resource;
            }

            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$resource, a.this.f84799d);
                a aVar = a.this;
                C22957q0.this.f84794k = aVar.f84799d;
                C22957q0.this.m92210T();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$tempPath) {
            this.f84799d = val$tempPath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(final Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (C22957q0.this.f84533d != null) {
                C22957q0.this.f84533d.m106547q();
            }
            new Thread(new RunnableC42156a(resource)).start();
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            if (C22957q0.this.f84533d != null) {
                C22957q0.this.f84533d.m106528K();
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            if (C22957q0.this.f84533d != null) {
                C22957q0.this.f84533d.m106547q();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.q0$b */
    public class b implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ String f84801a;

        public b(final String val$filePath) {
            this.f84801a = val$filePath;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (C22957q0.this.f84533d != null) {
                C22957q0.this.f84533d.m106547q();
            }
            if (result.getStatus() != 1 || (cloudDiskFile1 = (CloudDiskFile1) result.getData()) == null) {
                return;
            }
            C22957q0.this.m92212V(this.f84801a, cloudDiskFile1.getObjectId(), cloudDiskFile1.getResid());
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
            if (C22957q0.this.f84533d != null) {
                C22957q0.this.f84533d.m106528K();
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* renamed from: T */
    public final void m92210T() throws NoSuchAlgorithmException {
        String str;
        File file = new File(this.f84794k);
        if (file.exists()) {
            String name = file.getName();
            String strM137169c = C33964j.m137169c(C40272c.m163522j());
            if (this.f84797n == 1) {
                str = strM137169c + ".png";
            } else {
                str = strM137169c + C19747o.f72588d;
            }
            String strReplace = this.f84794k.replace(name, str);
            EditorParams editorParams = new EditorParams();
            editorParams.setImageUri(Uri.fromFile(file));
            editorParams.setOutputPath(strReplace);
            editorParams.setInsertGallery(C16960q.m65651a().m65653c(this.f84530a));
            editorParams.setOutputType(this.f84797n);
            editorParams.setBackgroundColor(this.f84795l);
            editorParams.setCoverColor(this.f84796m);
            m91904D(C35133c.m139305e(this.f84530a, editorParams), this.f84798o);
        }
    }

    /* renamed from: V */
    public final void m92212V(String path, String objectid, String resId) {
        File file = new File(path);
        if (file.exists()) {
            try {
                String name = file.getName();
                JSONObject jSONObject = new JSONObject();
                String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
                jSONObject.put("name", name);
                jSONObject.put("type", MimeTypeMap.getSingleton().getMimeTypeFromExtension(strSubstring));
                jSONObject.put("objectid", objectid);
                jSONObject.put("resid", resId);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("file", jSONObject);
                m91917r("CLIENT_EDIT_IMAGE", jSONObject2.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        if (requestCode == this.f84798o && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra(EditImageActivity.f23951V);
            if (data.getBooleanExtra(EditImageActivity.f23952W, false) && !C26117w.m106867s(stringExtra) && new File(stringExtra).exists()) {
                m92213W(stringExtra);
            }
        }
    }

    public C22957q0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84798o = 65280;
    }

    /* renamed from: U */
    public final void m92211U(final String mLitUrl) throws NoSuchAlgorithmException {
        String strM4697f = C3030c.m4697f(mLitUrl);
        if (!C26117w.m106867s(strM4697f) && new File(strM4697f).exists()) {
            this.f84794k = strM4697f;
            m92210T();
        } else {
            ComponentCallbacks2C5403c.m17352C(this.f84530a).mo17592t().load(mLitUrl).m17544j1(new a(strM4697f));
        }
    }

    /* renamed from: W */
    public final void m92213W(final String filePath) {
        C10807b.m41066p().m41067A(Uri.fromFile(new File(filePath)), new b(filePath));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws NoSuchAlgorithmException {
        if (!C26117w.m106867s(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("imageUrl");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                this.f84795l = jSONObject.optString("backgroundColor");
                this.f84796m = jSONObject.optString("canvasColor");
                this.f84797n = jSONObject.optInt("resultImageType");
                m92211U(strOptString);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
