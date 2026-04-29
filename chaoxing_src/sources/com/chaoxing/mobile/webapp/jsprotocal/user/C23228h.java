package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import p620ha.C33617e;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SAVE_IMAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23228h extends AbstractC22898a {

    /* renamed from: k */
    public Handler f85700k;

    /* renamed from: l */
    public String f85701l;

    /* renamed from: m */
    public boolean f85702m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.h$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$imageUrl;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.h$a$a, reason: collision with other inner class name */
        public class C42168a implements Observer<File> {
            public C42168a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable File file) throws Throwable {
                if (file == null) {
                    C6518a.m23606k(C23228h.this.f84530a, "保存失败").m23623s();
                    return;
                }
                String path = file.getPath();
                if (TextUtils.isEmpty(path)) {
                    C6518a.m23606k(C23228h.this.f84530a, "保存失败").m23623s();
                } else {
                    C23228h.this.m93119N(path);
                }
            }
        }

        public a(final String val$imageUrl) {
            this.val$imageUrl = val$imageUrl;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveData<File> liveDataM91550o = C22802x.m91550o(C23228h.this.f84530a, C23228h.this.f85701l, this.val$imageUrl);
            if (liveDataM91550o != null) {
                liveDataM91550o.observeForever(new C42168a());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: M */
    public final boolean m93120M() {
        new C38876c((FragmentActivity) this.f84530a).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.user.g
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C23228h.m93113G(this.f85699a, (C38875b) obj);
            }
        });
        return this.f85702m;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws Throwable {
        if (!TextUtils.isEmpty(value) && m93120M()) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("imageUrl", "");
                String strOptString2 = jSONObject.optString("imageData", "");
                jSONObject.optString("suffix", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f85701l = C3030c.m4700i(strOptString);
                    this.f85700k.post(new a(strOptString));
                    return;
                }
                if (TextUtils.isEmpty(strOptString2)) {
                    return;
                }
                String strM4700i = C3030c.m4700i(strOptString2);
                this.f85701l = strM4700i;
                if (!C22802x.m91539d(strOptString2, strM4700i)) {
                    C6518a.m23606k(this.f84530a, "保存失败").m23623s();
                    return;
                }
                String str = this.f85701l;
                if (str == null) {
                    C6518a.m23606k(this.f84530a, "保存失败").m23623s();
                } else if (TextUtils.isEmpty(str)) {
                    C6518a.m23606k(this.f84530a, "保存失败").m23623s();
                } else {
                    m93119N(str);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    public C23228h(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85701l = "";
        this.f85702m = false;
        this.f85700k = new Handler(Looper.getMainLooper());
    }

    /* renamed from: G */
    public static /* synthetic */ void m93113G(C23228h c23228h, C38875b c38875b) {
        c23228h.getClass();
        if (c38875b.f141759b) {
            c23228h.f85702m = true;
        } else if (c38875b.f141760c) {
            c23228h.f85702m = false;
            C6518a.m23605j(c23228h.f84530a, C8207R.string.public_permission_external_storage_failed).m23623s();
        } else {
            c23228h.f85702m = false;
            C6518a.m23605j(c23228h.f84530a, C8207R.string.public_permission_external_storage_failed).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m93119N(String imageFilePath) throws Throwable {
        try {
            C33617e.m135922q(m91909j(), new File(imageFilePath), null);
            C6518a.m23606k(m91909j(), this.f84530a.getResources().getString(C8207R.string.preview_image_save)).m23623s();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
