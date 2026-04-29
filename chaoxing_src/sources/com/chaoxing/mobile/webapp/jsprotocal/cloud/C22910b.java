package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p741lf.C37452a;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;
import p883qf.DialogC39280a;
import p995up.C40551a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DOWN_CLOUD_FILE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22910b extends AbstractC22898a {

    /* renamed from: k */
    public Handler f84587k;

    /* renamed from: l */
    public DialogC39280a f84588l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f84589a;

        public a(final ArrayList val$mCloudFiles) {
            this.f84589a = val$mCloudFiles;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22910b.this.m91975P(this.f84589a);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$c */
    public class c implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f84592a;

        public c(final ArrayList val$mCloudFiles) {
            this.f84592a = val$mCloudFiles;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> data) {
            if (data != null) {
                C22910b.this.m91979T(data, this.f84592a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$d */
    public class d implements InterfaceC37456e {

        /* renamed from: a */
        public final /* synthetic */ List f84594a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C22910b.this.f84588l != null) {
                    C22910b.this.f84588l.dismiss();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final List val$data) {
            this.f84594a = val$data;
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            C37453b.m153853k().m153861o(C22910b.this.f84530a, new ArrayList<>(this.f84594a));
            C22910b.this.m91976Q(true);
            try {
                if (C22910b.this.f84588l == null) {
                    C22910b.this.f84588l = new DialogC39280a(C22910b.this.f84530a);
                }
                C22910b.this.f84588l.show();
                if (!C40551a.m164958a(C22910b.this.f84530a)) {
                    C22910b.this.f84587k.postDelayed(new a(), C23470c.f86893b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.b$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C22910b.this.f84588l != null) {
                C22910b.this.f84588l.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: T */
    public final void m91979T(List<DownCloudData> data, ArrayList<CloudDiskFile1> files) {
        if (files.get(0) != null && files.get(0).getIsMirror() == 1) {
            C37453b.m153853k().m153859m(new MirrorConfig(files.get(0).getFid(), files.get(0).getIsMirror(), files.get(0).getMirrorConfig()));
        }
        if (!C37453b.m153853k().m153858l()) {
            C37453b.m153853k().m153854g(this.f84530a, new d(data));
            return;
        }
        C37453b.m153853k().m153861o(this.f84530a, new ArrayList<>(data));
        m91976Q(true);
        if (this.f84588l == null) {
            this.f84588l = new DialogC39280a(this.f84530a, files.get(0) == null ? null : files.get(0));
        }
        this.f84588l.show();
        this.f84587k.postDelayed(new e(), C23470c.f86893b);
    }

    /* renamed from: Q */
    public final void m91976Q(boolean status) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", status);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m91977R(ArrayList<CloudDiskFile1> mCloudFiles, double size) {
        if (C33960f.m137142r(this.f84530a)) {
            m91975P(mCloudFiles);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
        customerDialog.m24879v(this.f84530a.getString(C8207R.string.hint));
        if (size <= 5242880.0d) {
            m91975P(mCloudFiles);
            return;
        }
        customerDialog.m24858C(String.format(this.f84530a.getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(size)));
        customerDialog.m24869N(this.f84530a.getString(C8207R.string.continuation), new a(mCloudFiles));
        customerDialog.m24864I(this.f84530a.getString(C8207R.string.comment_cancle), new b());
        customerDialog.show();
    }

    public C22910b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84587k = new Handler();
        this.f84530a = activity;
    }

    /* renamed from: P */
    public final void m91975P(ArrayList<CloudDiskFile1> mCloudFiles) {
        C37452a.m153829d().m153832c(this.f84530a, mCloudFiles).observe((LifecycleOwner) this.f84530a, new c(mCloudFiles));
    }

    /* renamed from: S */
    public final void m91978S(String value) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (!C26117w.m106867s(value) && (jSONArrayOptJSONArray = new JSONObject(value).optJSONArray("data")) != null) {
                ArrayList<CloudDiskFile1> arrayList = new ArrayList<>();
                double d11 = 0.0d;
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObjectOptJSONObject.toString(), CloudDiskFile1.class);
                        if (C26117w.m106867s(cloudDiskFile1.getObjectId())) {
                            cloudDiskFile1.setIsfile(false);
                        } else {
                            cloudDiskFile1.setIsfile(true);
                        }
                        try {
                            d11 += Double.parseDouble(cloudDiskFile1.getSize());
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        arrayList.add(cloudDiskFile1);
                    }
                }
                m91977R(arrayList, d11);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91978S(value);
    }
}
