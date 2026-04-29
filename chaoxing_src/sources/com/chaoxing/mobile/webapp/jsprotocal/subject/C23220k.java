package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RES_PUBLISH")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23220k extends AbstractC22898a {

    /* renamed from: p */
    public static final String f85676p = "100000001";

    /* renamed from: q */
    public static final int f85677q = 62854;

    /* renamed from: k */
    public int f85678k;

    /* renamed from: l */
    public Group f85679l;

    /* renamed from: m */
    public String f85680m;

    /* renamed from: n */
    public String f85681n;

    /* renamed from: o */
    public Handler f85682o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.k$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C23220k.this.m93101I();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.k$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.k$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$jsonObject;

        public c(final JSONObject val$jsonObject) {
            this.val$jsonObject = val$jsonObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23220k c23220k = C23220k.this;
            c23220k.m91917r(c23220k.f84532c, this.val$jsonObject.toString());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: J */
    private void m93102J() {
        if (!C26117w.m106865q(this.f85680m)) {
            CustomerDialog customerDialog = new CustomerDialog(this.f84530a);
            customerDialog.m24879v("提示");
            customerDialog.m24858C(this.f85680m);
            customerDialog.m24869N("去看看", new a());
            customerDialog.m24864I(this.f84530a.getString(C8207R.string.dialog_btn_add_group_cancel), new b());
            customerDialog.show();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", 1);
            this.f85682o.post(new c(jSONObject));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23220k(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85682o = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m93101I() {
        C14125v.m54295j(m91909j(), this.f85679l);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 62854 && resultCode == -1 && data != null) {
            if (!C26117w.m106865q(data.getStringExtra("success"))) {
                m93102J();
            } else {
                C6518a.m23606k(this.f84530a, this.f85681n).m23623s();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("cataid");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("target");
                int iOptInt = jSONObjectOptJSONObject.optInt("type");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("tipMsg");
                if (jSONObjectOptJSONObject2 != null) {
                    this.f85680m = jSONObjectOptJSONObject2.optString("sucMsg");
                    this.f85681n = jSONObjectOptJSONObject2.optString("errMsg");
                }
                this.f85678k = 0;
                if ("100000001".equals(strOptString)) {
                    this.f85678k = 3;
                    Attachment attachmentM51862w = C13449m.m51862w(value, 3);
                    if (iOptInt == 0) {
                        this.f85679l = (Group) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.optString("targetInfo"), Group.class);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(attachmentM51862w);
                        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                        arrayList2.add(this.f85679l);
                        SourceData sourceData = new SourceData();
                        sourceData.setSubjectJson(value);
                        sourceData.setSourceType(this.f85678k);
                        ForwardParams forwardParams = new ForwardParams();
                        forwardParams.setAttachmentList(arrayList);
                        forwardParams.setForwardMode(0);
                        forwardParams.setSourceType(this.f85678k);
                        forwardParams.setSourceData(sourceData);
                        Intent intent = new Intent(this.f84530a, (Class<?>) CreateTopicActivityNew.class);
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("forwardParams", forwardParams);
                        bundle.putParcelableArrayList("selectedGroups", arrayList2);
                        bundle.putInt("from", C10883e.f36861j);
                        intent.putExtra("args", bundle);
                        m91910k().startActivityForResult(intent, f85677q);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
