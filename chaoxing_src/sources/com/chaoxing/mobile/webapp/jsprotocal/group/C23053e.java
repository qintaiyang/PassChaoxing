package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.TopicEditorActivity;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WRITE_TOPIC")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23053e extends AbstractC22898a {

    /* renamed from: k */
    public static final int f85112k = 65417;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            if (C16758f.m64957a(this.f84530a, false)) {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt(RemoteMessageConst.INPUT_TYPE);
                String strOptString = jSONObject.optString("GroupId");
                String strOptString2 = jSONObject.optString("Groupbbsid");
                String strOptString3 = jSONObject.optString("flagInfo");
                String strOptString4 = jSONObject.optString("hintText");
                Attachment attachmentM51862w = C13449m.m51862w(value, 3);
                String strM107913D = "";
                if (attachmentM51862w != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(attachmentM51862w);
                    strM107913D = C41243d.m166798a().m107913D(arrayList);
                }
                Group group = new Group();
                group.setId(strOptString);
                group.setBbsid(strOptString2);
                Intent intent = new Intent(this.f84530a, (Class<?>) TopicEditorActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt("from", C10883e.f36836T);
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, iOptInt);
                bundle.putParcelable("group", group);
                bundle.putString("flagInfo", strOptString3);
                bundle.putString("hintText", strOptString4);
                bundle.putString("attachment", strM107913D);
                intent.putExtra("args", bundle);
                m91910k().startActivityForResult(intent, 65417);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23053e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.mo88545a(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 65417 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
            String string = bundleExtra.getString("NewTopicJson");
            if (!C26117w.m106865q(string)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("jsonResult", string);
                    this.f84533d.m106555y(this.f84532c, jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }
}
