package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.Nullable;
import ax.C2815a;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1063wv.C41243d;
import p1144z3.AbstractC41861n;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_TRANSFER_INFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23180v extends AbstractC22898a {

    /* renamed from: m */
    public static final int f85572m = 65041;

    /* renamed from: k */
    public String f85573k;

    /* renamed from: l */
    public int f85574l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.v$a */
    public class a extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f85575d;

        /* renamed from: e */
        public final /* synthetic */ String f85576e;

        public a(final String val$tempPath, final String val$mLitUrl) {
            this.f85575d = val$tempPath;
            this.f85576e = val$mLitUrl;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (C23180v.this.f84530a == null || C23180v.this.f84530a.isFinishing()) {
                return;
            }
            C23180v.this.f84533d.m106547q();
            C26119y.m106935m0(resource, this.f85575d);
            C23180v.this.m92973Q(this.f85575d, this.f85576e);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable placeholder) {
            if (C23180v.this.f84530a == null || C23180v.this.f84530a.isFinishing()) {
                return;
            }
            C23180v.this.f84533d.m106528K();
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            if (C23180v.this.f84530a == null || C23180v.this.f84530a.isFinishing()) {
                return;
            }
            C23180v.this.f84533d.m106547q();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.v$b */
    public class b extends C2815a<HashMap<String, Object>> {
        public b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m92973Q(String imagePath, String url) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(imagePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        C13449m.m51821K(this.f84530a, 2, sourceData, null, 0);
    }

    /* renamed from: U */
    private void m92975U(JSONObject jsonObject, String cataid, String value) {
        CloudDiskFile1 cloudDiskFile1M39488k;
        this.f85573k = jsonObject.optString("aid");
        this.f85574l = 0;
        if ("100000022".equals(cataid)) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(m92976R(value));
            Account account = new Account();
            account.setUid(AccountManager.m97946E().m97969F().getUid());
            sourceData.setUser(account);
            C13449m.m51829S(m91910k(), sourceData, 65041);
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
            C13449m.m51829S(m91910k(), sourceData2, 65041);
            return;
        }
        if ("100000020".equals(cataid)) {
            Resource resource2 = (Resource) C41243d.m166798a().m107935r(value, Resource.class);
            if (resource2 == null) {
                return;
            }
            Attachment attachmentM51860u = C13449m.m51860u(resource2, AccountManager.m97946E().m97969F());
            SourceData sourceData3 = new SourceData();
            sourceData3.setSourceType(9);
            sourceData3.setChatAttachment(attachmentM51860u);
            C13449m.m51828R(m91910k(), sourceData3);
            return;
        }
        if ("100000001".equals(cataid)) {
            this.f85574l = 3;
        } else if ("100000005".equals(cataid)) {
            this.f85574l = 4;
        } else if ("100000008".equals(cataid)) {
            this.f85574l = 5;
        } else if ("100000006".equals(cataid)) {
            this.f85574l = 6;
        } else if ("100000018".equals(cataid)) {
            this.f85574l = 16;
        } else if ("100000015".equals(cataid)) {
            this.f85574l = 25;
        } else if (!"100000026".equals(cataid)) {
            return;
        } else {
            this.f85574l = 41;
        }
        SourceData sourceData4 = new SourceData();
        sourceData4.setSourceType(this.f85574l);
        if ("100000015".equals(cataid)) {
            AttWebPage attWebPage = new AttWebPage();
            String strOptString = jsonObject.optString("resTitle");
            String strOptString2 = jsonObject.optString("resUrl");
            String strOptString3 = jsonObject.optString("resLogo");
            int iOptInt = jsonObject.optInt("toolbarType", 2);
            int iOptInt2 = jsonObject.optInt("showContent");
            String strOptString4 = jsonObject.optString("resContent");
            int iOptInt3 = jsonObject.optInt("resType", 0);
            attWebPage.setContent(strOptString4);
            attWebPage.setResType(iOptInt3);
            attWebPage.setTitle(strOptString);
            attWebPage.setLogo(strOptString3);
            attWebPage.setUrl(strOptString2);
            attWebPage.setShowContent(iOptInt2);
            attWebPage.setToolbarType(iOptInt);
            sourceData4.setAttWebPage(attWebPage);
            sourceData4.setResWebJson(value);
        } else {
            sourceData4.setSubjectJson(value);
        }
        C13449m.m51829S(m91910k(), sourceData4, 65041);
    }

    /* renamed from: R */
    public Attachment m92976R(String value) {
        AttChatCourse attChatCourse = new AttChatCourse();
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("cataid");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("description");
            Map map = (Map) C41243d.m166798a().m107936s(jSONObjectOptJSONObject2.toString(), new b().m2969g());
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

    /* renamed from: T */
    public final void m92977T(int attachmentType, JSONObject jsonContent, String value) {
        if (jsonContent != null && attachmentType == 49) {
            String strOptString = jsonContent.optString("imageUrl");
            if (C26117w.m106867s(strOptString)) {
                return;
            }
            m92974S(strOptString);
        }
    }

    /* renamed from: V */
    public final void m92978V(Attachment attachment) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        Account account = new Account();
        account.setUid(AccountManager.m97946E().m97969F().getUid());
        sourceData.setUser(account);
        C13449m.m51829S(m91910k(), sourceData, 65041);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65041) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (resultCode == -1) {
                    jSONObject.put("result", 1);
                    if (data != null && data.getExtras() != null) {
                        Bundle extras = data.getExtras();
                        String string = extras.getString("target");
                        if (!C26117w.m106867s(string) && C26117w.m106852d(string, "shufang")) {
                            jSONObject.put("aid", extras.getString("aid"));
                            jSONObject.put("target", string);
                        }
                    }
                } else {
                    jSONObject.put("result", 0);
                }
                this.f84533d.m106555y("CLIENT_TRANSFER_INFO", jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public C23180v(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: S */
    private void m92974S(final String mLitUrl) {
        String strM4697f = C3030c.m4697f(mLitUrl);
        if (!C26117w.m106867s(strM4697f) && new File(strM4697f).exists()) {
            m92973Q(strM4697f, mLitUrl);
        } else {
            ComponentCallbacks2C5403c.m17352C(this.f84530a).mo17592t().load(mLitUrl).m17544j1(new a(strM4697f, mLitUrl));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("cataid");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
                int iOptInt = jSONObject.optInt("attachmentType", -1);
                if (!C26117w.m106867s(strOptString)) {
                    m92975U(jSONObjectOptJSONObject, strOptString, value);
                    return;
                }
                if (iOptInt != -1) {
                    if (iOptInt == 49) {
                        m92977T(iOptInt, jSONObjectOptJSONObject, value);
                        return;
                    }
                    Attachment attachment = (Attachment) C40262a.m163448a(value, Attachment.class);
                    if (attachment != null) {
                        m92978V(attachment);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
