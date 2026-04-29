package com.chaoxing.mobile.ocrnew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10809d;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.forward.ForwardActivity;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.ocrnew.bean.CloudInfoResult;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import l30.C37316a;
import me.C37737b;
import mk.InterfaceC37763a;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p006a5.C0096f;
import p1144z3.AbstractC41861n;
import p20.C38875b;
import p20.C38876c;
import p620ha.C33617e;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import tf.C40281c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.ocrnew.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19761d {

    /* renamed from: A */
    public static final String f72642A = "gallery";

    /* renamed from: B */
    public static final String f72643B = "cloud";

    /* renamed from: C */
    public static final String f72644C = "note";

    /* renamed from: D */
    public static final Executor f72645D = C10881c.m41487g();

    /* renamed from: p */
    public static final String f72646p = "OcrManager";

    /* renamed from: q */
    public static C19761d f72647q = null;

    /* renamed from: r */
    public static final int f72648r = 16539;

    /* renamed from: s */
    public static final int f72649s = 0;

    /* renamed from: t */
    public static final String f72650t = "APP_SCAN_IMG2LOCAL";

    /* renamed from: u */
    public static final String f72651u = "APP_SCAN_IMG2CLOUD";

    /* renamed from: v */
    public static final String f72652v = "APP_SCAN_IMG2NOTE";

    /* renamed from: w */
    public static final String f72653w = "IMG2PDF";

    /* renamed from: x */
    public static final String f72654x = "IMG2WORD";

    /* renamed from: y */
    public static final String f72655y = "pdf";

    /* renamed from: z */
    public static final String f72656z = "word";

    /* renamed from: a */
    public final Context f72657a;

    /* renamed from: b */
    public View f72658b;

    /* renamed from: c */
    public Activity f72659c;

    /* renamed from: d */
    public Fragment f72660d;

    /* renamed from: e */
    public Attachment f72661e;

    /* renamed from: f */
    public C40281c f72662f;

    /* renamed from: g */
    public WebClient f72663g;

    /* renamed from: h */
    public int f72664h;

    /* renamed from: i */
    public String f72665i;

    /* renamed from: j */
    public final List<CloudInfoResult> f72666j = new ArrayList();

    /* renamed from: k */
    public final List<ForwardPictureInfo> f72667k = new ArrayList();

    /* renamed from: l */
    public final List<String> f72668l = new ArrayList();

    /* renamed from: m */
    public final List<String> f72669m = new ArrayList();

    /* renamed from: n */
    public List<Uri> f72670n = new ArrayList();

    /* renamed from: o */
    public final Handler f72671o = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$a */
    public class a implements Observer<C32518b<TData>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$b */
    public class b implements Observer<C32518b<TData>> {
        public b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$c */
    public class c implements Observer<C32518b<TData>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$d */
    public class d implements InterfaceC40499d<String> {
        public d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String values) {
            if (C19761d.this.f72663g == null || C19761d.this.f72663g.m106541k() == null || C26119y.m106919e0(C19761d.this.f72663g.m106541k().getContext())) {
                return;
            }
            if (C26117w.m106852d(C19761d.this.f72665i, "scan")) {
                C19761d.this.f72663g.m106555y("CLIENT_OCR_SCAN_RESULT", values);
            } else if (C26117w.m106852d(C19761d.this.f72665i, "erasure")) {
                C19761d.this.f72663g.m106555y("CLIENT_OCR_ERASURE_RESULT", values);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22936H(C19761d.f72646p, tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.ocrnew.d$e */
    public class e implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ List f72676a;

        public e(final List val$uris) {
            this.f72676a = val$uris;
        }

        /* renamed from: a */
        public String m77848a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f72676a.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put("data:image/jpg;base64," + C22784o.m91410j(((Uri) it.next()).getPath()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("list", jSONArray);
                jSONObject.put("fromType", C19761d.this.f72664h);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            String string = jSONObject.toString();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return string;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM77848a = m77848a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM77848a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.ocrnew.d$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C19761d.this.m77814E();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$g */
    public class g extends AbstractC41861n<File> {

        /* renamed from: d */
        public final /* synthetic */ String f72678d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.ocrnew.d$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ File val$resource;

            public a(final File val$resource) {
                this.val$resource = val$resource;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26099e.m106603a(this.val$resource, new File(g.this.f72678d));
                C19761d.this.f72669m.add(g.this.f72678d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final String val$path) {
            this.f72678d = val$path;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo5112b(final File resource, InterfaceC0070f<? super File> transition) {
            C19761d.f72645D.execute(new a(resource));
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
            C19761d.this.f72671o.post(new Runnable() { // from class: com.chaoxing.mobile.ocrnew.e
                @Override // java.lang.Runnable
                public final void run() {
                    C19761d.this.m77822M(false);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$h */
    public class h implements C40281c.g {
        public h() {
        }

        @Override // tf.C40281c.g
        /* renamed from: a */
        public void mo60355a(String item) {
            C19761d c19761d = C19761d.this;
            c19761d.m77838t(item, c19761d.f72659c, C19761d.this.f72660d);
        }

        @Override // tf.C40281c.g
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$i */
    public class i implements C10365p.a {
        public i() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C19761d.this.m77824O(chooseFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$j */
    public class j implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ CloudDiskFile1 f72682a;

        public j(final CloudDiskFile1 val$chooseFolder) {
            this.f72682a = val$chooseFolder;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                if (C19761d.this.f72669m != null && !C19761d.this.f72669m.isEmpty()) {
                    C19761d.this.m77824O(this.f72682a);
                } else {
                    C6518a.m23606k(C6759c.m24570a(), C6759c.m24570a().getString(C8207R.string.ocr_exporting_save_cloud)).m23623s();
                    C19761d.this.m77815F();
                }
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$k */
    public class k implements Observer<C32518b<TData>> {
        public k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.d$l */
    public class l implements Observer<C32518b<TData>> {
        public l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData> response) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m77794a(C19761d c19761d) {
        c19761d.m77822M(true);
        c19761d.m77832W();
    }

    /* renamed from: y */
    public static synchronized C19761d m77809y(Context context) {
        try {
            if (f72647q == null) {
                f72647q = new C19761d(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f72647q;
    }

    /* renamed from: A */
    public String m77810A(Activity activity, String uri) throws IllegalArgumentException {
        String[] strArr;
        Cursor cursorQuery;
        if (uri.startsWith(CommonUtility.PREFIX_URI) && (cursorQuery = activity.getContentResolver().query(Uri.parse(uri), (strArr = new String[]{"_data"}), null, null, null)) != null) {
            if (cursorQuery.moveToFirst()) {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                cursorQuery.moveToFirst();
                uri = cursorQuery.getString(columnIndexOrThrow);
            }
            cursorQuery.close();
        }
        return uri;
    }

    /* renamed from: B */
    public final String m77811B(long time, String type) {
        String str;
        String str2;
        if (C26117w.m106852d(this.f72665i, "scan")) {
            str = "app_scan";
            str2 = "1Uro1IoAJ42KefKV_O-^";
        } else if (C26117w.m106852d(this.f72665i, "erasure")) {
            str = "app_sjcc";
            str2 = "sgXhxbwiC7@r-pdsvx7x";
        } else {
            str = "";
            str2 = str;
        }
        try {
            return URLEncoder.encode(C26104j.m106658d(type + '-' + str + '-' + time + '-' + str2), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: C */
    public List<Uri> m77812C() {
        return this.f72670n;
    }

    /* renamed from: D */
    public final void m77813D(Activity activity) {
        List<String> list = this.f72669m;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.f72669m) {
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            forwardPictureInfo.setLocalPath(str);
            arrayList.add(forwardPictureInfo);
        }
        C18599q.m73229p(activity, null, true, true, true, true, false, arrayList, true, 0, "", null);
    }

    /* renamed from: E */
    public final void m77814E() {
        List<String> list = this.f72668l;
        if (list == null || list.isEmpty()) {
            return;
        }
        String strRemove = this.f72668l.remove(0);
        String strM4697f = C3030c.m4697f(strRemove);
        C6335d.m22919d().m23008u().mo22909i(f72646p, "path==" + strM4697f);
        if (!C26117w.m106867s(strM4697f)) {
            if (new File(strM4697f).exists()) {
                this.f72669m.add(strM4697f);
            } else {
                ComponentCallbacks2C5403c.m17354E(this.f72657a).mo17594v().load(strRemove).m17544j1(new g(strM4697f));
            }
        }
        if (!this.f72668l.isEmpty() && this.f72668l != null) {
            m77814E();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f72646p, "图片已全部转换成本地数据");
            this.f72671o.post(new Runnable() { // from class: com.chaoxing.mobile.ocrnew.c
                @Override // java.lang.Runnable
                public final void run() {
                    C19761d.m77794a(this.f72641a);
                }
            });
        }
    }

    /* renamed from: F */
    public final void m77815F() {
        RequestBody requestBodyM77836r = m77836r("cloud");
        if (requestBodyM77836r == null) {
            return;
        }
        ((InterfaceC37763a) C32535s.m132429a().m135166a(new C19757a()).m135168c(InterfaceC37763a.f139328a).m160426g(InterfaceC37763a.class)).m155296a(requestBodyM77836r, System.currentTimeMillis(), m77811B(System.currentTimeMillis(), f72651u)).observeForever(new a());
    }

    /* renamed from: G */
    public final void m77816G() {
        RequestBody requestBodyM77836r = m77836r(f72642A);
        if (requestBodyM77836r == null) {
            return;
        }
        ((InterfaceC37763a) C32535s.m132429a().m135166a(new C19757a()).m135168c(InterfaceC37763a.f139328a).m160426g(InterfaceC37763a.class)).m155298c(requestBodyM77836r, System.currentTimeMillis(), m77811B(System.currentTimeMillis(), f72650t)).observeForever(new k());
    }

    /* renamed from: H */
    public void m77817H() {
        RequestBody requestBodyM77836r = m77836r("note");
        if (requestBodyM77836r == null) {
            return;
        }
        ((InterfaceC37763a) C32535s.m132429a().m135166a(new C19757a()).m135168c(InterfaceC37763a.f139328a).m160426g(InterfaceC37763a.class)).m155300e(requestBodyM77836r, System.currentTimeMillis(), m77811B(System.currentTimeMillis(), f72652v)).observeForever(new l());
    }

    /* renamed from: I */
    public final void m77818I() {
        RequestBody requestBodyM77836r = m77836r("pdf");
        if (requestBodyM77836r == null) {
            return;
        }
        ((InterfaceC37763a) C32535s.m132429a().m135166a(new C19757a()).m135168c(InterfaceC37763a.f139328a).m160426g(InterfaceC37763a.class)).m155299d(requestBodyM77836r, System.currentTimeMillis(), m77811B(System.currentTimeMillis(), f72653w)).observeForever(new b());
    }

    /* renamed from: J */
    public final void m77819J() {
        RequestBody requestBodyM77836r = m77836r("word");
        if (requestBodyM77836r == null) {
            return;
        }
        ((InterfaceC37763a) C32535s.m132429a().m135166a(new C19757a()).m135168c(InterfaceC37763a.f139328a).m160426g(InterfaceC37763a.class)).m155297b(requestBodyM77836r, System.currentTimeMillis(), m77811B(System.currentTimeMillis(), f72654x)).observeForever(new c());
    }

    /* renamed from: K */
    public void m77820K(Activity activity) {
        String str = C26117w.m106852d(this.f72665i, "scan") ? "https://fe.chaoxing.com/front/scanning/index.html" : C26117w.m106852d(this.f72665i, "erasure") ? "https://fe.chaoxing.com/front/erasure/index.html" : "";
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        activity.startActivity(intent);
    }

    /* renamed from: M */
    public final void m77822M(boolean isExport) {
        WebClient webClient = this.f72663g;
        if (webClient == null || webClient.m106541k() == null || C26119y.m106919e0(this.f72663g.m106541k().getContext())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", isExport);
            if (C26117w.m106852d(this.f72665i, "scan")) {
                this.f72663g.m106555y("CLIENT_OCR_SCAN_EXPORT", jSONObject.toString());
            } else if (C26117w.m106852d(this.f72665i, "erasure")) {
                this.f72663g.m106555y("CLIENT_OCR_ERASURE_EXPORT", jSONObject.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m77823N(List<String> paths) throws Throwable {
        if (paths == null || paths.isEmpty()) {
            return;
        }
        Iterator<String> it = paths.iterator();
        while (it.hasNext()) {
            try {
                C33617e.m135922q(C6759c.m24570a(), new File(it.next()), String.valueOf(System.currentTimeMillis()));
                C6518a.m23606k(C6759c.m24570a(), C6759c.m24570a().getString(C8207R.string.ocr_export_to_gallery)).m23623s();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        m77816G();
    }

    /* renamed from: O */
    public final void m77824O(CloudDiskFile1 chooseFolder) {
        File fileM77821L;
        List<String> list = this.f72669m;
        if (list == null || list.isEmpty()) {
            return;
        }
        String strRemove = this.f72669m.remove(0);
        if (C26117w.m106865q(strRemove)) {
            return;
        }
        File file = new File(strRemove);
        if (!file.exists() || (fileM77821L = m77821L(file)) == null) {
            return;
        }
        C10809d.m41133j().m41144q(Uri.fromFile(fileM77821L), chooseFolder, new j(chooseFolder));
    }

    /* renamed from: P */
    public void m77825P(String cameraMode) {
        this.f72665i = cameraMode;
    }

    /* renamed from: Q */
    public void m77826Q(int mFromType) {
        this.f72664h = mFromType;
    }

    /* renamed from: R */
    public void m77827R(Attachment noteAttachment) {
        this.f72661e = noteAttachment;
    }

    /* renamed from: S */
    public void m77828S(List<Uri> mUris) {
        this.f72670n = mUris;
    }

    /* renamed from: T */
    public void m77829T(WebClient WebClient) {
        this.f72663g = WebClient;
    }

    /* renamed from: U */
    public void m77830U(View view, Activity activity, Fragment fragment) {
        this.f72658b = view;
        this.f72659c = activity;
        this.f72660d = fragment;
    }

    /* renamed from: V */
    public final void m77831V(Activity activity) {
        List<String> list = this.f72669m;
        if (list == null || list.isEmpty()) {
            C6518a.m23605j(this.f72657a, C8207R.string.image_note_found).m23623s();
            return;
        }
        File file = new File(this.f72669m.remove(0));
        if (file.exists()) {
            ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
            forwardPictureInfo.setLocalPath(file.getAbsolutePath());
            this.f72667k.add(forwardPictureInfo);
        }
        List<String> list2 = this.f72669m;
        if (list2 == null || list2.isEmpty()) {
            m77840v(activity, 16539, this.f72667k);
        } else {
            m77831V(activity);
        }
    }

    /* renamed from: W */
    public final void m77832W() {
        C40281c c40281c = new C40281c();
        this.f72662f = c40281c;
        c40281c.m163605g(this.f72659c, m77843z());
        this.f72662f.m163617s(new h());
        this.f72662f.m163618t(this.f72658b);
    }

    /* renamed from: p */
    public final void m77834p(Fragment fragment) {
        new C38876c(fragment).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.ocrnew.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws Throwable {
                C19761d.m77795b(this.f72640a, (C38875b) obj);
            }
        });
    }

    /* renamed from: q */
    public final void m77835q() {
        C10365p.m39541a(this.f72657a, new i());
    }

    /* renamed from: r */
    public final RequestBody m77836r(String type) {
        Attachment attachment;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            if (C26117w.m106852d(this.f72665i, "scan")) {
                jSONObject.put(C37737b.f139172f, "app_scan");
            } else if (C26117w.m106852d(this.f72665i, "erasure")) {
                jSONObject.put(C37737b.f139172f, "app_sjcc");
            }
            jSONObject.put("async", "1");
            if (C26117w.m106852d(type, "note") && (attachment = this.f72661e) != null && attachment.getAtt_note() != null) {
                jSONObject.put("convertObjectId", this.f72661e.getAtt_note().getCid());
                jSONObject.put("convertName", C26117w.m106867s(this.f72661e.getAtt_note().getTitle()) ? C6759c.m24570a().getString(C8207R.string.ocr_unnamed_note) : this.f72661e.getAtt_note().getTitle());
            }
            JSONArray jSONArray = new JSONArray();
            List<CloudInfoResult> list = this.f72666j;
            if (list != null && !list.isEmpty()) {
                if (C26117w.m106852d(type, f72642A) || C26117w.m106852d(type, "cloud")) {
                    jSONObject.put("convertObjectId", this.f72666j.get(0).getObjectId());
                    jSONObject.put("convertName", this.f72666j.get(0).getName());
                }
                for (CloudInfoResult cloudInfoResult : this.f72666j) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("objectId", cloudInfoResult.getObjectId());
                    jSONObject2.put("name", cloudInfoResult.getName());
                    jSONObject2.put("size", cloudInfoResult.getSize());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("cloudInfos", jSONArray);
            return RequestBody.create(MediaType.parse("application/json"), jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: s */
    public void m77837s() {
        C40281c c40281c = this.f72662f;
        if (c40281c == null || !c40281c.m163611m()) {
            return;
        }
        this.f72662f.m163609k();
    }

    /* renamed from: t */
    public final void m77838t(String item, Activity activity, Fragment fragment) {
        if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.save_image_to_gallery), item)) {
            m77834p(fragment);
            return;
        }
        if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.save_image_to_note), item)) {
            m77813D(activity);
            return;
        }
        if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.save_cloud), item)) {
            m77835q();
            return;
        }
        if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.ocr_export_to_PDF), item)) {
            m77818I();
            Context context = this.f72657a;
            C6518a.m23606k(context, context.getResources().getString(C8207R.string.ocr_exporting_check_in_history_later)).m23623s();
        } else if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.ocr_export_to_Word), item)) {
            m77819J();
            Context context2 = this.f72657a;
            C6518a.m23606k(context2, context2.getResources().getString(C8207R.string.ocr_exporting_check_in_history_later)).m23623s();
        } else if (C26117w.m106852d(this.f72657a.getResources().getString(C8207R.string.forward_shard), item)) {
            this.f72667k.clear();
            m77831V(activity);
        }
    }

    /* renamed from: u */
    public final void m77839u(Activity activity, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(this.f72657a, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        if (activity != null) {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: v */
    public final void m77840v(Activity activity, int requestCode, List<ForwardPictureInfo> pictureInfoList) {
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(pictureInfoList);
        m77839u(activity, 2, sourceData, null, requestCode);
    }

    /* renamed from: w */
    public final BottomItem m77841w(String title, int icon) {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(title);
        bottomItem.setIcon(icon);
        return bottomItem;
    }

    /* renamed from: z */
    public final List<BottomItem> m77843z() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.save_image_to_gallery), C8207R.drawable.ic_option_save));
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.save_image_to_note), C8207R.drawable.ic_option_edit));
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.save_cloud), C8207R.drawable.ic_option_cloud));
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.ocr_export_to_PDF), C8207R.drawable.ic_option_pdf));
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.ocr_export_to_Word), C8207R.drawable.ic_option_word));
        arrayList.add(m77841w(this.f72657a.getResources().getString(C8207R.string.forward_shard), C8207R.drawable.ic_option_share));
        return arrayList;
    }

    public C19761d(Context context) {
        this.f72657a = context;
    }

    /* renamed from: b */
    public static /* synthetic */ void m77795b(C19761d c19761d, C38875b c38875b) throws Throwable {
        c19761d.getClass();
        if (c38875b.f141759b) {
            c19761d.m77823N(c19761d.f72669m);
        } else if (c38875b.f141760c) {
            C6518a.m23605j(c19761d.f72657a, C8207R.string.public_permission_external_storage_failed).m23623s();
        } else {
            C6518a.m23605j(c19761d.f72657a, C8207R.string.public_permission_external_storage_failed).m23623s();
        }
    }

    /* renamed from: L */
    public final File m77821L(File file) {
        File directory = C39258a.m159705g(C6759c.m24570a(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* renamed from: X */
    public void m77833X(final List<Uri> uris) {
        C40496a.m164886b().mo31222a(new e(uris)).mo31205b(new d());
    }

    /* renamed from: x */
    public void m77842x(String value) {
        if (!C26117w.m106867s(value)) {
            this.f72666j.clear();
            this.f72668l.clear();
            this.f72669m.clear();
            try {
                JSONArray jSONArray = new JSONObject(value).getJSONArray("list");
                if (jSONArray != null) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("url");
                            C6335d.m22919d().m23008u().mo22909i(f72646p, strOptString);
                            String strOptString2 = jSONObjectOptJSONObject.optString("objectid");
                            String strOptString3 = jSONObjectOptJSONObject.optString("size");
                            this.f72668l.add(strOptString);
                            CloudInfoResult cloudInfoResult = new CloudInfoResult();
                            cloudInfoResult.setObjectId(strOptString2);
                            cloudInfoResult.setName(C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
                            cloudInfoResult.setSize(strOptString3);
                            this.f72666j.add(cloudInfoResult);
                        }
                    }
                    new Thread(new f()).start();
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
