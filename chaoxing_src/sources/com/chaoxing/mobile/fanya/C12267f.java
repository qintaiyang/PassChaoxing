package com.chaoxing.mobile.fanya;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.clouddisk.C10412t;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.fanya.model.IClassOption;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ie.C33960f;
import ie.C33964j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37766c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p878q9.C39258a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12267f {

    /* renamed from: e */
    public static C12267f f42154e = null;

    /* renamed from: f */
    public static final String f42155f = "/voice/";

    /* renamed from: a */
    public C37766c f42156a;

    /* renamed from: c */
    public String f42158c;

    /* renamed from: b */
    public Handler f42157b = new Handler();

    /* renamed from: d */
    public boolean f42159d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.f$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f42160a;

        /* renamed from: b */
        public final /* synthetic */ List f42161b;

        /* renamed from: c */
        public final /* synthetic */ List f42162c;

        /* renamed from: d */
        public final /* synthetic */ String f42163d;

        public a(final Context val$context, final List val$uniqueIds, final List val$list, final String val$uniqueId) {
            this.f42160a = val$context;
            this.f42161b = val$uniqueIds;
            this.f42162c = val$list;
            this.f42163d = val$uniqueId;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                C12267f.this.m47363w(this.f42160a, response.m160414b(), response.m160413a(), this.f42161b, this.f42162c, this.f42163d);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.f$b */
    public class b implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ Context f42165a;

        /* renamed from: b */
        public final /* synthetic */ List f42166b;

        /* renamed from: c */
        public final /* synthetic */ String f42167c;

        /* renamed from: d */
        public final /* synthetic */ List f42168d;

        public b(final Context val$context, final List val$list, final String val$uniqueId, final List val$uniqueIds) {
            this.f42165a = val$context;
            this.f42166b = val$list;
            this.f42167c = val$uniqueId;
            this.f42168d = val$uniqueIds;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            C12267f.this.m47339B(this.f42165a, this.f42166b, this.f42167c, this.f42168d, result);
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
    /* renamed from: com.chaoxing.mobile.fanya.f$c */
    public class c implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Activity f42170a;

        /* renamed from: b */
        public final /* synthetic */ List f42171b;

        /* renamed from: c */
        public final /* synthetic */ String f42172c;

        /* renamed from: d */
        public final /* synthetic */ String f42173d;

        /* renamed from: e */
        public final /* synthetic */ Resource f42174e;

        public c(final Activity val$context, final List val$list, final String val$courseId, final String val$uniqueId, final Resource val$folder) {
            this.f42170a = val$context;
            this.f42171b = val$list;
            this.f42172c = val$courseId;
            this.f42173d = val$uniqueId;
            this.f42174e = val$folder;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C12267f.this.f42159d = false;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            C12267f.this.f42159d = false;
            if (response.m160417g()) {
                C12267f.this.m47364x(this.f42170a, response.m160414b(), response.m160413a(), this.f42171b, this.f42172c, this.f42173d, this.f42174e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.f$d */
    public class d implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Activity f42176a;

        /* renamed from: b */
        public final /* synthetic */ List f42177b;

        /* renamed from: c */
        public final /* synthetic */ String f42178c;

        /* renamed from: d */
        public final /* synthetic */ CloudDiskFile1 f42179d;

        public d(final Activity val$context, final List val$list, final String val$uniqueId, final CloudDiskFile1 val$folder) {
            this.f42176a = val$context;
            this.f42177b = val$list;
            this.f42178c = val$uniqueId;
            this.f42179d = val$folder;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C12267f.this.f42159d = false;
            C6518a.m23606k(this.f42176a, t11.getMessage()).m23623s();
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (!response.m160417g()) {
                C12267f.this.f42159d = false;
            } else {
                C12267f.this.m47365y(this.f42176a, response.m160414b(), response.m160413a(), this.f42177b, this.f42178c, this.f42179d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.f$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$context;
        final /* synthetic */ CloudDiskFile1 val$folder;
        final /* synthetic */ String val$uniqueId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.f$e$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                e eVar = e.this;
                C12267f.this.m47348K(eVar.val$context, eVar.val$uniqueId, eVar.val$folder);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.f$e$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public e(final Activity val$context, final String val$uniqueId, final CloudDiskFile1 val$folder) {
            this.val$context = val$context;
            this.val$uniqueId = val$uniqueId;
            this.val$folder = val$folder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CustomerDialog customerDialog = new CustomerDialog(this.val$context);
            customerDialog.m24883z(C8207R.string.iclass_save_fail);
            customerDialog.m24867L(C8207R.string.iclass_retry, new a());
            customerDialog.m24864I(this.val$context.getResources().getString(C8207R.string.public_cancel), new b());
            customerDialog.setCancelable(false);
            customerDialog.show();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.f$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$context;
        final /* synthetic */ String val$courseId;
        final /* synthetic */ Resource val$folder;
        final /* synthetic */ String val$uniqueId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.f$f$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                f fVar = f.this;
                C12267f.this.m47347J(fVar.val$context, fVar.val$uniqueId, fVar.val$courseId, fVar.val$folder);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.f$f$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public f(final Activity val$context, final String val$uniqueId, final String val$courseId, final Resource val$folder) {
            this.val$context = val$context;
            this.val$uniqueId = val$uniqueId;
            this.val$courseId = val$courseId;
            this.val$folder = val$folder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CustomerDialog customerDialog = new CustomerDialog(this.val$context);
            customerDialog.m24883z(C8207R.string.iclass_save_fail);
            customerDialog.m24867L(C8207R.string.iclass_retry, new a());
            customerDialog.m24864I(this.val$context.getResources().getString(C8207R.string.public_cancel), new b());
            customerDialog.setCancelable(false);
            customerDialog.show();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.f$g */
    public class g implements C10412t.e {

        /* renamed from: a */
        public final /* synthetic */ Activity f42185a;

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            if (code == 1) {
                C6518a.m23606k(this.f42185a, "速课保存到云盘成功").m23623s();
            } else {
                C6518a.m23606k(this.f42185a, "速课保存到云盘失败").m23623s();
            }
        }

        public g(final Activity val$context) {
            this.f42185a = val$context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.f$h */
    public class h implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ Activity f42187a;

        /* renamed from: b */
        public final /* synthetic */ String f42188b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f42189c;

        public h(final Activity val$activity, final String val$uniqueId, final CloudDiskFile1 val$folder) {
            this.f42187a = val$activity;
            this.f42188b = val$uniqueId;
            this.f42189c = val$folder;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            try {
                if (result.getStatus() == 1) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                    if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                        C12267f.m47335l().m47340C(this.f42187a, C12267f.this.m47357p(cloudDiskFile1));
                        C12267f.m47335l().m47340C(this.f42187a, C12267f.m47334j());
                        C12267f.this.m47348K(this.f42187a, this.f42188b, this.f42189c);
                        return;
                    }
                    C6518a.m23606k(this.f42187a, "录音文件上传失败").m23623s();
                    return;
                }
                C6518a.m23606k(this.f42187a, result.getMessage()).m23623s();
            } catch (Exception e11) {
                e11.printStackTrace();
                C6518a.m23606k(this.f42187a, e11.getMessage()).m23623s();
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

    /* renamed from: A */
    public void m47338A(Context context, String uniqueId) {
        this.f42159d = false;
        if (this.f42156a == null) {
            this.f42156a = new C37766c(context.getApplicationContext());
        }
        try {
            this.f42156a.m155314h(AccountManager.m97946E().m97969F().getPuid(), uniqueId);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: L */
    public final void m47349L(Context context, String uniqueId, List<String> uniqueIds, List<IClassOption> list) throws JSONException {
        String strOptString;
        if (C33960f.m137131g(list)) {
            return;
        }
        Iterator<IClassOption> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                strOptString = "";
                break;
            }
            JSONObject jSONObject = new JSONObject(it.next().getLogData());
            if (jSONObject.has("audioName")) {
                strOptString = new JSONObject(jSONObject.optString("data")).optString("audioName");
                break;
            }
        }
        if (C33960f.m137129e(strOptString)) {
            m47338A(context, uniqueId);
            return;
        }
        String strM47359s = m47359s(context, strOptString);
        if (C26117w.m106867s(strM47359s)) {
            return;
        }
        m47353h(context, new File(strM47359s), uniqueIds, uniqueId, list);
    }

    /* renamed from: M */
    public final void m47350M(Context context, String uniqueId, List<String> uniqueIds, List<IClassOption> list) throws JSONException {
        String strOptString;
        if (C33960f.m137131g(list)) {
            return;
        }
        Iterator<IClassOption> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                strOptString = "";
                break;
            }
            JSONObject jSONObject = new JSONObject(it.next().getLogData());
            if (jSONObject.has("videoName")) {
                strOptString = new JSONObject(jSONObject.optString("data")).optString("videoName");
                break;
            }
        }
        if (C33960f.m137129e(strOptString)) {
            m47338A(context, uniqueId);
            return;
        }
        String strM47359s = m47359s(context, strOptString);
        if (C26117w.m106867s(strM47359s)) {
            return;
        }
        m47353h(context, new File(strM47359s), uniqueIds, uniqueId, list);
    }

    /* renamed from: j */
    public static String m47334j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 200);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: l */
    public static C12267f m47335l() {
        if (f42154e == null) {
            synchronized (C12267f.class) {
                try {
                    if (f42154e == null) {
                        f42154e = new C12267f();
                    }
                } finally {
                }
            }
        }
        return f42154e;
    }

    /* renamed from: o */
    public static String m47336o(String funConfig) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 100);
            if (!C33960f.m137129e(funConfig)) {
                jSONObject.put("data", funConfig);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: C */
    public void m47340C(Context context, String logJson) throws InterruptedException {
        if (this.f42156a == null) {
            this.f42156a = new C37766c(context);
        }
        if (C26117w.m106867s(this.f42158c)) {
            return;
        }
        IClassOption iClassOption = new IClassOption();
        iClassOption.setUserId(AccountManager.m97946E().m97969F().getPuid());
        iClassOption.setUniqueId(this.f42158c);
        iClassOption.setInsertTime(System.currentTimeMillis());
        iClassOption.setLogData(logJson);
        this.f42156a.m155313g(iClassOption);
    }

    /* renamed from: D */
    public void m47341D(String uniqueId) {
        this.f42158c = uniqueId;
    }

    /* renamed from: H */
    public final void m47345H(Context context, List<String> uniqueIds, String uniqueId, List<IClassOption> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            for (IClassOption iClassOption : list) {
                JSONObject jSONObject = new JSONObject(iClassOption.getLogData());
                jSONObject.put("timestamp", iClassOption.getInsertTime());
                jSONArray.put(jSONObject);
            }
        }
        ((InterfaceC37478d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154192w0(AccountManager.m97946E().m97969F().getPuid(), C33964j.m137169c(uniqueId), 2, "速课", jSONArray.toString()).mo160392i(new a(context, uniqueIds, list, uniqueId));
    }

    /* renamed from: I */
    public final void m47346I(Context context, List<String> uniqueIds) {
        if (this.f42156a == null) {
            this.f42156a = new C37766c(context);
        }
        String str = uniqueIds.get(0);
        try {
            List<IClassOption> listM155316j = this.f42156a.m155316j(AccountManager.m97946E().m97969F().getPuid(), str);
            if (C33960f.m137131g(listM155316j)) {
                return;
            }
            if (listM155316j.size() <= 2) {
                m47338A(context, str);
                return;
            }
            JSONObject jSONObject = new JSONObject(listM155316j.get(1).getLogData());
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt != 3 && !jSONObject.has("audioName")) {
                if (iOptInt != 4 && !jSONObject.has("videoName")) {
                    m47345H(context, uniqueIds, str, listM155316j);
                    return;
                }
                m47350M(context, str, uniqueIds, listM155316j);
                return;
            }
            m47349L(context, str, uniqueIds, listM155316j);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public void m47347J(Activity context, String uniqueId, String courseId, Resource folder) {
        if (this.f42159d) {
            return;
        }
        this.f42159d = true;
        try {
            List<IClassOption> listM155316j = this.f42156a.m155316j(AccountManager.m97946E().m97969F().getPuid(), uniqueId);
            JSONArray jSONArray = new JSONArray();
            if (listM155316j != null && !listM155316j.isEmpty()) {
                for (IClassOption iClassOption : listM155316j) {
                    JSONObject jSONObject = new JSONObject(iClassOption.getLogData());
                    jSONObject.put("timestamp", iClassOption.getInsertTime());
                    jSONArray.put(jSONObject);
                }
            }
            ((InterfaceC37478d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154192w0(AccountManager.m97946E().m97969F().getPuid(), C33964j.m137169c(uniqueId), 2, "速课", jSONArray.toString()).mo160392i(new c(context, listM155316j, courseId, uniqueId, folder));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K */
    public void m47348K(Activity context, String uniqueId, CloudDiskFile1 folder) {
        if (this.f42159d) {
            return;
        }
        this.f42159d = true;
        try {
            List<IClassOption> listM155316j = this.f42156a.m155316j(AccountManager.m97946E().m97969F().getPuid(), uniqueId);
            JSONArray jSONArray = new JSONArray();
            if (listM155316j != null && !listM155316j.isEmpty()) {
                for (IClassOption iClassOption : listM155316j) {
                    JSONObject jSONObject = new JSONObject(iClassOption.getLogData());
                    jSONObject.put("timestamp", iClassOption.getInsertTime());
                    jSONArray.put(jSONObject);
                }
            }
            ((InterfaceC37478d) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154192w0(AccountManager.m97946E().m97969F().getPuid(), C33964j.m137169c(uniqueId), 2, "速课", jSONArray.toString()).mo160392i(new d(context, listM155316j, uniqueId, folder));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h */
    public final void m47353h(Context context, File file, List<String> uniqueIds, String uniqueId, List<IClassOption> list) {
        if (file == null || !file.isFile()) {
            m47338A(context, uniqueId);
        } else {
            C10807b.m41066p().m41067A(Uri.fromFile(file), new b(context, list, uniqueId, uniqueIds));
        }
    }

    /* renamed from: k */
    public final IClassOption m47354k(String uniqueId, String json) {
        IClassOption iClassOption = new IClassOption();
        iClassOption.setUserId(AccountManager.m97946E().m97969F().getPuid());
        iClassOption.setUniqueId(uniqueId);
        iClassOption.setInsertTime(System.currentTimeMillis());
        iClassOption.setLogData(json);
        return iClassOption;
    }

    /* renamed from: m */
    public final Resource m47355m(ResMicroCourse microCourse) {
        Resource resource = new Resource();
        resource.setCataid("100000026");
        resource.setCataName(C21232n.f78072K.get("100000026"));
        resource.setKey(microCourse.getUuid());
        resource.setContent(C41243d.m166798a().m107913D(microCourse));
        return resource;
    }

    /* renamed from: n */
    public final String m47356n(ResMicroCourse microCourse) {
        try {
            Resource resource = new Resource();
            resource.setCataid("100000026");
            resource.setCataName(C21232n.f78072K.get("100000026"));
            resource.setKey(microCourse.getUuid());
            resource.setContent(C41243d.m166798a().m107913D(microCourse));
            ArrayList arrayList = new ArrayList();
            arrayList.clear();
            arrayList.add(resource);
            String strM107913D = C41243d.m166798a().m107913D(arrayList);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selectInfo", strM107913D);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: p */
    public final String m47357p(CloudDiskFile1 cloudDiskFile1) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("logType", 0);
            jSONObject2.put("fileType", 1);
            jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
            jSONObject.put("data", jSONObject2.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: r */
    public String m47358r() {
        return this.f42158c;
    }

    /* renamed from: w */
    public final void m47363w(Context context, int code, String response, List<String> uniquIds, List<IClassOption> list, String uniqueId) {
        if (code == 200) {
            try {
                Result result = new Result();
                result.setRawData(response);
                DataParser.parseObject(context, result, ResMicroCourse.class);
                if (result.getStatus() != 1) {
                    this.f42159d = false;
                    return;
                }
                m47338A(context, uniqueId);
                if (result.getData() != null) {
                    uniquIds.remove(uniqueId);
                    if (uniquIds.isEmpty()) {
                        return;
                    }
                    m47346I(context, uniquIds);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: x */
    public final void m47364x(Activity context, int code, String response, List<IClassOption> list, String courseId, String uniqueId, Resource folder) {
        Exception exc;
        try {
            if (code != 200) {
                m47342E(context, courseId, uniqueId, folder);
                return;
            }
            try {
                m47341D("");
                Result result = new Result();
                result.setRawData(response);
                DataParser.parseObject(context, result, ResMicroCourse.class);
                JSONObject jSONObject = new JSONObject(list.get(0).getLogData());
                if (jSONObject.optInt("type", -1) != 100) {
                    m47338A(context, uniqueId);
                    return;
                }
                if (C26117w.m106867s(courseId)) {
                    try {
                        courseId = new JSONObject(jSONObject.optString("data")).optString("courseId");
                    } catch (Exception e11) {
                        exc = e11;
                        exc.printStackTrace();
                    }
                }
                String str = courseId;
                if (result.getStatus() == 1) {
                    m47338A(context, uniqueId);
                    if (result.getData() != null) {
                        m47361u(context, (ResMicroCourse) result.getData(), str, result.getMessage(), true, folder);
                        return;
                    }
                    return;
                }
                if (result.getStatus() == -1) {
                    C6518a.m23606k(context, result.getMessage()).m23623s();
                } else {
                    m47338A(context, uniqueId);
                    C6518a.m23606k(context, result.getMessage()).m23623s();
                }
            } catch (Exception e12) {
                e = e12;
                exc = e;
                exc.printStackTrace();
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    /* renamed from: y */
    public final void m47365y(Activity context, int code, String response, List<IClassOption> list, String uniqueId, CloudDiskFile1 folder) {
        try {
            if (code != 200) {
                this.f42159d = false;
                m47343F(context, uniqueId, folder);
                return;
            }
            m47341D("");
            Result result = new Result();
            result.setRawData(response);
            DataParser.parseObject(context, result, ResMicroCourse.class);
            JSONObject jSONObject = new JSONObject(list.get(0).getLogData());
            if (jSONObject.optInt("type", -1) != 100) {
                m47338A(context, uniqueId);
                return;
            }
            String strOptString = C26117w.m106867s(null) ? new JSONObject(jSONObject.optString("data")).optString("courseId") : null;
            if (result.getStatus() != 1) {
                if (result.getStatus() == -1) {
                    C6518a.m23606k(context, result.getMessage()).m23623s();
                    return;
                } else {
                    m47338A(context, uniqueId);
                    C6518a.m23606k(context, result.getMessage()).m23623s();
                    return;
                }
            }
            m47338A(context, uniqueId);
            if (result.getData() != null) {
                ResMicroCourse resMicroCourse = (ResMicroCourse) result.getData();
                if (C26117w.m106867s(result.getMessage())) {
                    result.setMessage("保存成功");
                }
                if (!C33960f.m137129e(strOptString)) {
                    m47352g(context, resMicroCourse, strOptString, "", false);
                }
                m47362v(context, resMicroCourse, result.getMessage(), true, folder);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public static File m47333i(String userName, Context applicationContext) {
        return new File(m47337q(applicationContext), ("/Android/data/" + applicationContext.getPackageName() + "/") + userName + "/voice/");
    }

    /* renamed from: q */
    public static File m47337q(Context applicationContext) {
        File directory = C39258a.m159706h(applicationContext).getDirectory();
        if (directory.exists()) {
            return directory;
        }
        return applicationContext.getFilesDir();
    }

    /* renamed from: B */
    public final void m47339B(Context context, List<IClassOption> list, String uniqueId, List<String> uniqueIds, Result result) {
        try {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
            if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                list.add(m47354k(uniqueId, m47357p(cloudDiskFile1)));
                m47345H(context, uniqueIds, uniqueId, list);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: E */
    public final void m47342E(Activity context, String courseId, String uniqueId, Resource folder) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        this.f42157b.post(new f(context, uniqueId, courseId, folder));
    }

    /* renamed from: F */
    public final void m47343F(Activity context, String uniqueId, CloudDiskFile1 folder) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        this.f42157b.post(new e(context, uniqueId, folder));
    }

    /* renamed from: G */
    public void m47344G(Activity activity, String uniqueId, CloudDiskFile1 folder, AttVoice att_voice) {
        if (C26117w.m106867s(att_voice.getLocal_Path())) {
            C6518a.m23606k(activity, "录音文件不存在").m23623s();
            return;
        }
        File file = new File(att_voice.getLocal_Path());
        if (file.isFile()) {
            C10807b.m41066p().m41067A(Uri.fromFile(file), new h(activity, uniqueId, folder));
        } else {
            C6518a.m23606k(activity, "录音文件不存在").m23623s();
        }
    }

    /* renamed from: N */
    public final void m47351N(Activity context, ResMicroCourse microCourse, String message, boolean showTips, CloudDiskFile1 folder) {
        C10412t.m39772a(context).m39774c(context, m47355m(microCourse), folder, new g(context), 4);
    }

    /* renamed from: s */
    public final String m47359s(Context context, String voiceFileName) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            puid = AccountManager.m97946E().m97969F().getName();
        }
        File fileM47333i = m47333i(puid, context);
        if (!fileM47333i.exists()) {
            fileM47333i.mkdirs();
        }
        return fileM47333i + "/" + voiceFileName;
    }

    /* renamed from: t */
    public void m47360t(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (this.f42156a == null) {
            this.f42156a = new C37766c(applicationContext);
        }
        List<String> listM155315i = this.f42156a.m155315i();
        if (!listM155315i.isEmpty()) {
            m47346I(applicationContext, listM155315i);
        }
    }

    /* renamed from: u */
    public final void m47361u(Context context, ResMicroCourse microCourse, String courseId, String message, boolean showTips, Resource folder) {
        if (C26117w.m106867s(courseId)) {
            return;
        }
        m47352g(context, microCourse, courseId, message, showTips);
    }

    /* renamed from: v */
    public final void m47362v(Activity context, ResMicroCourse microCourse, String message, boolean showTips, CloudDiskFile1 folder) {
        m47351N(context, microCourse, message, showTips, folder);
    }

    /* renamed from: z */
    public boolean m47366z(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (this.f42156a == null) {
            this.f42156a = new C37766c(applicationContext);
        }
        if (this.f42156a.m155315i().size() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final void m47352g(Context context, ResMicroCourse microCourse, String courseId, String message, boolean showTips) {
    }
}
