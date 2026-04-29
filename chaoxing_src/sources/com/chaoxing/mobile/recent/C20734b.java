package com.chaoxing.mobile.recent;

import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.resource.Resource;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.recent.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20734b {
    /* renamed from: b */
    public static Resource m82036b(AttWebPage attWebPage) {
        if (attWebPage == null) {
            return null;
        }
        try {
            Resource resource = new Resource();
            resource.setCataid("100000009");
            resource.setKey("weidushu");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appid", "weidushu");
            jSONObject.put("needRegist", 0);
            jSONObject.put("loginId", 0);
            jSONObject.put("needLogin", 1);
            jSONObject.put("logopath", attWebPage.getLogo());
            jSONObject.put("appname", attWebPage.getTitle());
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static Resource m82037c(AttWebPage attWebPage) {
        if (attWebPage == null) {
            return null;
        }
        try {
            Resource resource = new Resource();
            resource.setCataid("100000009");
            resource.setKey("zhishipin");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", "100000009");
            jSONObject.put("appid", "zhishipin");
            jSONObject.put("needRegist", 0);
            jSONObject.put("loginId", 0);
            jSONObject.put("needLogin", 1);
            jSONObject.put("logopath", attWebPage.getLogo());
            jSONObject.put("appname", attWebPage.getTitle());
            jSONObject.put("appurl", attWebPage.getUrl());
            jSONObject.put("isWebapp", 1);
            jSONObject.put("useClientTool", 2);
            resource.setContent(jSONObject.toString());
            return resource;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static String[] m82038d() {
        return new String[]{"100000009", "weidushu"};
    }

    /* renamed from: f */
    public static String[] m82040f() {
        return new String[]{"100000009", "zhishipin"};
    }

    /* renamed from: a */
    public static Resource m82035a(Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 3) {
            return ForwardHeader.m51630z(attachment, null, 0);
        }
        if (attachmentType == 7) {
            return ForwardHeader.m51630z(attachment, null, 0);
        }
        if (attachmentType == 18) {
            return ForwardHeader.m51630z(attachment, null, 0);
        }
        if (attachmentType != 25) {
            return null;
        }
        return ForwardHeader.m51630z(attachment, null, 0);
    }

    /* renamed from: e */
    public static String[] m82039e(Attachment attachment) {
        Resource resourceM82035a = m82035a(attachment);
        if (resourceM82035a != null && C33960f.m137137m(resourceM82035a.getCataid()) && C33960f.m137137m(resourceM82035a.getKey())) {
            return new String[]{resourceM82035a.getCataid(), resourceM82035a.getKey()};
        }
        return null;
    }
}
