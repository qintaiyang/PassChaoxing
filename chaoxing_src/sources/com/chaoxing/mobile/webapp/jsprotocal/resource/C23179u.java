package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.os.Bundle;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardForQRCodeActivity;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_RESOURCE_QR_CODE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23179u extends AbstractC22898a {

    /* renamed from: m */
    public static final int f85568m = 65041;

    /* renamed from: k */
    public String f85569k;

    /* renamed from: l */
    public int f85570l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.u$a */
    public class a extends C2815a<HashMap<String, Object>> {
        public a() {
        }
    }

    /* renamed from: G */
    public Attachment m92961G(String value) {
        AttChatCourse attChatCourse = new AttChatCourse();
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("cataid");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("description");
            Map map = (Map) C41243d.m166798a().m107936s(jSONObjectOptJSONObject2.toString(), new a().m2969g());
            if ("100000022".equals(strOptString)) {
                attChatCourse.setDescription((HashMap) map);
                attChatCourse.setSubTitle(jSONObjectOptJSONObject.optString("subTitle"));
                attChatCourse.setTitle(jSONObjectOptJSONObject2.optString("liveTitle"));
                attChatCourse.setType(4);
                attChatCourse.setToolbarType(2);
                attChatCourse.setLogo(jSONObjectOptJSONObject.optString("logo"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(15);
        attachment.setAtt_chat_course(attChatCourse);
        return attachment;
    }

    /* renamed from: H */
    public final void m92962H(JSONObject jsonObject, String cataid, String value) {
        CloudDiskFile1 cloudDiskFile1M39488k;
        this.f85569k = jsonObject.optString("aid");
        this.f85570l = 0;
        if ("100000022".equals(cataid)) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(m92961G(value));
            Account account = new Account();
            account.setUid(AccountManager.m97946E().m97969F().getUid());
            sourceData.setUser(account);
            return;
        }
        if ("100000019".equals(cataid)) {
            Resource resource = (Resource) C41243d.m166798a().m107935r(value, Resource.class);
            if (resource == null || (cloudDiskFile1M39488k = C10355f0.m39488k(resource)) == null) {
                return;
            }
            SourceData sourceData2 = new SourceData();
            sourceData2.setSourceType(18);
            sourceData2.setCloudDiskFile(cloudDiskFile1M39488k);
            return;
        }
        if ("100000001".equals(cataid)) {
            this.f85570l = 3;
        } else if ("100000005".equals(cataid)) {
            this.f85570l = 4;
        } else if ("100000008".equals(cataid)) {
            this.f85570l = 5;
        } else if ("100000006".equals(cataid)) {
            this.f85570l = 6;
        } else if ("100000018".equals(cataid)) {
            this.f85570l = 16;
        } else if ("100000015".equals(cataid)) {
            this.f85570l = 25;
        } else if (!"100000026".equals(cataid)) {
            return;
        } else {
            this.f85570l = 41;
        }
        SourceData sourceData3 = new SourceData();
        sourceData3.setSourceType(this.f85570l);
        if ("100000015".equals(cataid)) {
            AttWebPage attWebPage = new AttWebPage();
            String strOptString = jsonObject.optString("resTitle");
            String strOptString2 = jsonObject.optString("resUrl");
            String strOptString3 = jsonObject.optString("resLogo");
            int iOptInt = jsonObject.optInt("toolbarType", 2);
            int iOptInt2 = jsonObject.optInt("showContent");
            attWebPage.setContent(jsonObject.optString("resContent"));
            attWebPage.setTitle(strOptString);
            attWebPage.setLogo(strOptString3);
            attWebPage.setUrl(strOptString2);
            attWebPage.setShowContent(iOptInt2);
            attWebPage.setToolbarType(iOptInt);
            sourceData3.setAttWebPage(attWebPage);
            sourceData3.setResWebJson(value);
        } else {
            sourceData3.setSubjectJson(value);
        }
        Attachment attachmentM51864y = C13449m.m51864y(this.f84530a, sourceData3);
        if (attachmentM51864y != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51864y);
            ForwardParams forwardParams = new ForwardParams();
            forwardParams.setSourceType(sourceData3.getSourceType());
            forwardParams.setForwardMode(0);
            forwardParams.setSourceData(sourceData3);
            forwardParams.setAttachmentList(arrayList);
            Bundle bundle = new Bundle();
            bundle.putParcelable(ForwardForQRCodeActivity.f45999n, forwardParams);
            ForwardForQRCodeActivity.m51586y5(this.f84530a, bundle, 65041);
        }
    }

    public C23179u(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m92962H(jSONObject.optJSONObject("content"), jSONObject.optString("cataid"), value);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
