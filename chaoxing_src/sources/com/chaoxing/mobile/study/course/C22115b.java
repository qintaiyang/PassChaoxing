package com.chaoxing.mobile.study.course;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.VerifyCodeActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.course.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22115b {

    /* renamed from: e */
    public static final int f81576e = 4369;

    /* renamed from: a */
    public Handler f81577a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public Context f81578b;

    /* renamed from: c */
    public LifecycleOwner f81579c;

    /* renamed from: d */
    public InterfaceC22118e f81580d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.course.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$verifyUrl;

        public a(final String val$verifyUrl) {
            this.val$verifyUrl = val$verifyUrl;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (VerificationHelper.m88082c().m88084d()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            VerificationHelper.m88082c().m88086f(true);
            C22115b.m88091e(C22115b.this.f81578b, "", this.val$verifyUrl);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.course.b$b */
    public class b implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Object f81581a;

        /* renamed from: b */
        public final /* synthetic */ String f81582b;

        /* renamed from: c */
        public final /* synthetic */ String f81583c;

        public b(final Object val$host, final String val$title, final String val$url) {
            this.f81581a = val$host;
            this.f81582b = val$title;
            this.f81583c = val$url;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v5, types: [android.app.Fragment] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            Activity activity;
            Fragment fragment;
            ?? r32;
            Context context;
            Activity activity2;
            Object obj = this.f81581a;
            Context context2 = null;
            if (obj instanceof Activity) {
                Activity activity3 = (Activity) obj;
                activity = (Activity) obj;
                r32 = 0;
                context2 = activity3;
                fragment = null;
            } else {
                if (obj instanceof Fragment) {
                    context = ((Fragment) obj).getContext();
                    fragment = (Fragment) this.f81581a;
                    activity2 = null;
                } else if (obj instanceof android.app.Fragment) {
                    Activity activity4 = ((android.app.Fragment) obj).getActivity();
                    r32 = (android.app.Fragment) this.f81581a;
                    fragment = null;
                    context2 = activity4;
                    activity = null;
                } else if (obj instanceof Context) {
                    context = (Context) obj;
                    fragment = null;
                    activity2 = null;
                } else {
                    activity = null;
                    fragment = null;
                    r32 = 0;
                }
                context2 = context;
                activity = activity2;
                r32 = activity2;
            }
            if (context2 != null) {
                Intent intent = new Intent(context2, (Class<?>) VerifyWebActivity.class);
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUseClientTool(1);
                webViewerParams.setToolbarType(2);
                webViewerParams.setTitle(this.f81582b);
                webViewerParams.setUrl(this.f81583c);
                intent.putExtra("webViewerParams", webViewerParams);
                if (activity != null) {
                    activity.startActivity(intent);
                    return;
                }
                if (fragment != null) {
                    fragment.startActivity(intent);
                } else if (r32 != 0) {
                    r32.startActivity(intent);
                } else {
                    intent.addFlags(268435456);
                    context2.startActivity(intent);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.course.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$description;
        final /* synthetic */ String val$imgUrl;
        final /* synthetic */ Intent val$intent;

        public c(final String val$imgUrl, final Intent val$intent, final String val$description) {
            this.val$imgUrl = val$imgUrl;
            this.val$intent = val$intent;
            this.val$description = val$description;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.val$imgUrl)) {
                if (C22115b.this.f81578b instanceof Activity) {
                    ((Activity) C22115b.this.f81578b).startActivityForResult(this.val$intent, 4369);
                } else {
                    this.val$intent.addFlags(268435456);
                    C22115b.this.f81578b.startActivity(this.val$intent);
                }
            } else {
                C6518a.m23606k(C22115b.this.f81578b, this.val$description).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public final boolean m88093d(String json) {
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
                    m88094f(strOptString, strOptString2, strOptString3, strOptString4);
                    return true;
                }
                String strOptString5 = jSONObject.optString("verify_path");
                if (C26117w.m106867s(strOptString5)) {
                    m88094f(strOptString, strOptString2, strOptString3, strOptString4);
                    return true;
                }
                m88095g(strOptString5);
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
    public static void m88091e(final Object host, final String title, final String url) {
        C33968n.m137221b(new b(host, title, url));
    }

    /* renamed from: f */
    public final void m88094f(String description, String path, String name, String imgUrl) {
        Intent intent = new Intent(this.f81578b, (Class<?>) VerifyCodeActivity.class);
        intent.putExtra("description", description);
        intent.putExtra("path", path);
        intent.putExtra("imgUrl", imgUrl);
        intent.putExtra("name", name);
        this.f81577a.post(new c(imgUrl, intent, description));
    }

    /* renamed from: g */
    public final void m88095g(String verifyUrl) {
        this.f81577a.post(new a(verifyUrl));
    }

    public C22115b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        this.f81578b = context.getApplicationContext();
        this.f81579c = owner;
        this.f81580d = callback;
        if (callback != null) {
            VerificationHelper.m88082c().m88083b(this.f81579c, this.f81580d);
        }
    }

    /* renamed from: c */
    public boolean m88092c(String ss2) {
        if (!m88093d(ss2)) {
            if (this.f81580d != null) {
                VerificationHelper.m88082c().m88088h(this.f81580d);
                return false;
            }
            return false;
        }
        return true;
    }
}
