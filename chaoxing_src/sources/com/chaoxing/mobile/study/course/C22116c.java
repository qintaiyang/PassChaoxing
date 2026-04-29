package com.chaoxing.mobile.study.course;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.VerifyCodeActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import okio.BufferedSource;
import org.json.JSONObject;
import p575fe.AbstractC33044c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.course.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22116c extends AbstractC33044c {

    /* renamed from: e */
    public static final int f81584e = 4369;

    /* renamed from: a */
    public Handler f81585a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public Context f81586b;

    /* renamed from: c */
    public LifecycleOwner f81587c;

    /* renamed from: d */
    public InterfaceC22118e f81588d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.course.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$verifyUrl;

        public a(final String val$verifyUrl) {
            this.val$verifyUrl = val$verifyUrl;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22674c.m90872c(C22116c.this.f81586b, "", this.val$verifyUrl);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.course.c$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$description;
        final /* synthetic */ String val$imgUrl;
        final /* synthetic */ Intent val$intent;

        public b(final String val$imgUrl, final Intent val$intent, final String val$description) {
            this.val$imgUrl = val$imgUrl;
            this.val$intent = val$intent;
            this.val$description = val$description;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.val$imgUrl)) {
                if (C22116c.this.f81586b instanceof Activity) {
                    ((Activity) C22116c.this.f81586b).startActivityForResult(this.val$intent, 4369);
                } else {
                    this.val$intent.addFlags(268435456);
                    C22116c.this.f81586b.startActivity(this.val$intent);
                }
            } else {
                C6518a.m23606k(C22116c.this.f81586b, this.val$description).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public final boolean m88098d(String json) {
        Exception e11;
        boolean z11;
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (C26117w.m106867s(jSONObject.optString("error"))) {
                return false;
            }
            z11 = true;
            try {
                String strOptString = jSONObject.optString("error_description");
                String strOptString2 = jSONObject.optString("unlock_form_path");
                String strOptString3 = jSONObject.optString("unlock_form_ucodename");
                String strOptString4 = jSONObject.optString("verify_png_path");
                if (jSONObject.optInt("version", 0) < 2) {
                    m88099e(strOptString, strOptString2, strOptString3, strOptString4);
                    return true;
                }
                String strOptString5 = jSONObject.optString("verify_path");
                if (C26117w.m106867s(strOptString5)) {
                    m88099e(strOptString, strOptString2, strOptString3, strOptString4);
                    return true;
                }
                m88100f(strOptString5);
                return true;
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
                return z11;
            }
        } catch (Exception e13) {
            e11 = e13;
            z11 = false;
        }
    }

    /* renamed from: e */
    public final void m88099e(String description, String path, String name, String imgUrl) {
        Intent intent = new Intent(this.f81586b, (Class<?>) VerifyCodeActivity.class);
        intent.putExtra("description", description);
        intent.putExtra("path", path);
        intent.putExtra("imgUrl", imgUrl);
        intent.putExtra("name", name);
        this.f81585a.post(new b(imgUrl, intent, description));
    }

    /* renamed from: f */
    public final void m88100f(String verifyUrl) {
        this.f81585a.post(new a(verifyUrl));
    }

    public C22116c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        this.f81586b = context.getApplicationContext();
        this.f81587c = owner;
        this.f81588d = callback;
        VerificationHelper.m88082c().m88083b(this.f81587c, this.f81588d);
    }

    @Override // p575fe.AbstractC33044c
    /* renamed from: b */
    public void mo88097b(BufferedSource result) {
        if (!m88098d(result.mo157158k().mo157140K())) {
            VerificationHelper.m88082c().m88088h(this.f81588d);
        }
    }
}
