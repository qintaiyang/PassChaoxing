package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import bf.C2967t;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.TopicVideoEditorActivity;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Random;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WRITE_COMMENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23054f extends AbstractC22898a {

    /* renamed from: l */
    public static final int f85113l = 65417;

    /* renamed from: m */
    public static String f85114m = "";

    /* renamed from: k */
    public long f85115k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            if (C16758f.m64957a(this.f84530a, false)) {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt(RemoteMessageConst.INPUT_TYPE);
                String strOptString = jSONObject.optString("bbsid");
                String strOptString2 = jSONObject.optString("hintText");
                String strOptString3 = jSONObject.optString("dataUuid");
                jSONObject.optString("type");
                String strOptString4 = jSONObject.optString("replyUuid");
                f85114m = jSONObject.optString(C2967t.f3099j);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Cookie2.COMMENT);
                Group group = new Group();
                group.setId(this.f85115k + "");
                group.setBbsid(strOptString);
                Intent intent = new Intent(this.f84530a, (Class<?>) TopicVideoEditorActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt("from", C10883e.f36836T);
                bundle.putInt("commentType", 1);
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, iOptInt);
                bundle.putParcelable("group", group);
                bundle.putString("dataUuid", strOptString3);
                bundle.putString("replyUuid", strOptString4);
                bundle.putString("hintText", strOptString2);
                bundle.putInt("canChooseOriginalImg", 1);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString5 = jSONObjectOptJSONObject.optString("content");
                    jSONObjectOptJSONObject.optString("contentImgs");
                    String strOptString6 = jSONObjectOptJSONObject.optString("uuid");
                    String strOptString7 = jSONObjectOptJSONObject.optString("creatorName");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("imgsArray");
                    TopicReply topicReply = new TopicReply();
                    topicReply.setCreater_name(strOptString7);
                    if (!TextUtils.isEmpty(strOptString5)) {
                        topicReply.setContent(strOptString5);
                    }
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            String strOptString8 = jSONArrayOptJSONArray.optString(i11);
                            if (!TextUtils.isEmpty(strOptString8)) {
                                TopicImage topicImage = new TopicImage();
                                topicImage.setImgUrl(strOptString8);
                                arrayList.add(topicImage);
                            }
                        }
                        topicReply.setImg_data(arrayList);
                    }
                    String strOptString9 = jSONObjectOptJSONObject.optString("attachment");
                    if (!TextUtils.isEmpty(strOptString9)) {
                        JSONArray jSONArray = new JSONArray(strOptString9);
                        ArrayList arrayList2 = new ArrayList();
                        if (jSONArray.length() > 0) {
                            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                arrayList2.add((Attachment) C41243d.m166798a().m107935r(jSONArray.getJSONObject(i12).toString(), Attachment.class));
                            }
                        }
                        topicReply.setAttachment(arrayList2);
                    }
                    bundle.putString("updateUUID", strOptString6);
                    bundle.putParcelable("editReply", topicReply);
                }
                intent.putExtra("args", bundle);
                m91910k().startActivityForResult(intent, 65417);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23054f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85115k = new Random(System.currentTimeMillis()).nextLong();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.mo88545a(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 65417 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
            String string = bundleExtra.getString("reply", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C2967t.f3099j, f85114m);
                    jSONObject.put("data", string);
                    this.f84533d.m106555y(this.f84532c, jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }
}
