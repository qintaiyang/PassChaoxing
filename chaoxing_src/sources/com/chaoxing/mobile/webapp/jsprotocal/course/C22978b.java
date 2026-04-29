package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ATTACHMENT_SELECTED")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22978b extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.b$a */
    public class a extends C2815a<ArrayList<Attachment>> {
        public a() {
        }
    }

    public C22978b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            ArrayList<? extends Parcelable> arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new a().m2969g());
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("attachmentList", arrayList);
            this.f84530a.setResult(-1, intent);
            this.f84530a.finish();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
