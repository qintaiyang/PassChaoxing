package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.net.Uri;
import com.alibaba.android.arouter.utils.C3738f;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ne.C37914j;
import org.json.JSONException;
import org.json.JSONObject;
import p1086xh.C41406a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_UPLOAD_MEDIA_DATA")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23114h extends AbstractC22898a {
    public C23114h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C3738f.m9738d(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("type");
                String strOptString = jSONObject.optString("cid");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && !C3738f.m9738d(strOptString)) {
                    if (iOptInt == 1) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("url");
                        if (!C3738f.m9738d(strOptString2) && !strOptString2.startsWith("http")) {
                            if (strOptString2.startsWith("file://")) {
                                strOptString2 = Uri.decode(Uri.parse(strOptString2).getEncodedPath());
                            }
                            NoteImage noteImage = new NoteImage();
                            noteImage.setCode(strOptString);
                            noteImage.setLocalPath(strOptString2);
                            C41406a.m167668o().m167683y(noteImage);
                            return;
                        }
                        return;
                    }
                    if (iOptInt == 2) {
                        Attachment attachmentM156010b = C37914j.m156010b(jSONObjectOptJSONObject);
                        C8700c4.m33018k(this.f84530a).m33029q(attachmentM156010b, attachmentM156010b.getCid(), C10883e.f36826J);
                    } else if (iOptInt == 3) {
                        Attachment attachmentM156010b2 = C37914j.m156010b(jSONObjectOptJSONObject);
                        C8780s3.m34062s(this.f84530a).m34067A(attachmentM156010b2, attachmentM156010b2.getCid(), C10883e.f36826J);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
