package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.recent.C20745m;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_RECENT_RECORD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23169k extends AbstractC22898a {
    public C23169k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public static /* synthetic */ void m92952G(C23169k c23169k, ArrayList arrayList) {
        c23169k.getClass();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        map.put("list", arrayList);
        c23169k.m91916q(C41243d.m166798a().m107913D(map));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        int iOptInt = 15;
        if (!TextUtils.isEmpty(value)) {
            try {
                iOptInt = new JSONObject(value).optInt("numCount", 15);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f84530a instanceof AppCompatActivity) {
            C20745m.m82080e().m82083f(this.f84530a, iOptInt).observe((AppCompatActivity) this.f84530a, new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.resource.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C23169k.m92952G(this.f85560a, (ArrayList) obj);
                }
            });
        }
    }
}
