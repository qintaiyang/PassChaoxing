package p720ko;

import android.content.Context;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.webkit.Page;
import ie.C33960f;
import ie.C33964j;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ko.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35322a {
    /* renamed from: a */
    public static void m140665a(Context context, Page page, String extract, String webInfo) throws NoSuchAlgorithmException {
        try {
            JSONObject jSONObject = new JSONObject(webInfo);
            int iOptInt = jSONObject.optInt("urlType");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C39569b.a.f143600m);
            if (jSONObjectOptJSONObject == null) {
                m140666b(context, page, extract);
            } else if (iOptInt == 3) {
                m140668d(context, page, extract, jSONObjectOptJSONObject);
            } else {
                m140666b(context, page, extract);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m140666b(Context context, Page page, String noteText) throws NoSuchAlgorithmException {
        Attachment attachment = new Attachment();
        AttWebPage attWebPage = new AttWebPage();
        String title = page.getTitle();
        if (C33960f.m137127c(title) || title.startsWith("http://") || title.startsWith("https://")) {
            title = "无标题链接";
        }
        attWebPage.setTitle(title);
        attWebPage.setUrl(page.getUrl());
        attWebPage.setToolbarType(2);
        attachment.setAttachmentType(25);
        attachment.setAtt_web(attWebPage);
        String strM137169c = C33964j.m137169c(page.getUrl());
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C18599q.m73237z(context, null, 11, strM137169c, arrayList, false, true, true, true, true, null, false, 0, noteText, null, null, null, null, null, 0);
    }

    /* renamed from: c */
    public static void m140667c(Context context, Page page, String noteText) {
        if (page == null || C33960f.m137127c(page.getUrl())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(noteText);
            String strOptString = jSONObject.optString("extract");
            String strOptString2 = jSONObject.optString("webinfo");
            if (C33960f.m137127c(strOptString) || C33960f.m137127c(strOptString2)) {
                m140666b(context, page, strOptString);
            } else {
                m140665a(context, page, strOptString, strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m140668d(Context context, Page page, String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            Attachment attachment = new Attachment();
            AttWebPage attWebPage = new AttWebPage();
            String title = page.getTitle();
            if (C33960f.m137127c(title) || title.startsWith("http://") || title.startsWith("https://")) {
                title = "无标题链接";
            }
            attWebPage.setTitle(title);
            attWebPage.setUrl(page.getUrl());
            attWebPage.setToolbarType(2);
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("quoteInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("transferLogo");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("transferTitle");
                    String strOptString3 = jSONObjectOptJSONObject2.optString("transferDescription");
                    attWebPage.setLogo(strOptString);
                    if (!C33960f.m137127c(title)) {
                        attWebPage.setTitle(strOptString2);
                    }
                    attWebPage.setChapter(strOptString3);
                    attWebPage.setExtract(str);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("content");
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("sourceConfig")) != null) {
                    String strOptString4 = jSONObjectOptJSONObject.optString("author");
                    attWebPage.setContent(strOptString4);
                    attWebPage.setShowContent(!C33960f.m137127c(strOptString4) ? 1 : 0);
                }
            }
            attachment.setAttachmentType(25);
            attachment.setAtt_web(attWebPage);
            String strM137169c = C33964j.m137169c(page.getUrl());
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            C18599q.m73237z(context, null, 11, strM137169c, arrayList, false, true, true, true, true, null, false, 0, null, null, null, null, null, null, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
