package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23017d.f84931d)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23178t extends AbstractC22898a {

    /* renamed from: k */
    public int f85565k;

    /* renamed from: l */
    public C21592x.a f85566l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.t$a */
    public class a implements C21592x.a {
        public a() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            if (selectedResource == null || selectedResource.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedResource);
            try {
                String strM107913D = C41243d.m166798a().m107913D(arrayList);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("selectInfo", strM107913D);
                C23178t.this.m91917r(C23017d.f84931d, jSONObject.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        this.f85566l = null;
        C21592x.m85366d().m85374i(null);
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        Intent intentM84850Ba;
        try {
            if (C26117w.m106867s(value)) {
                intentM84850Ba = ResourceSelectorFragment.m84925xa(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT.ordinal(), false);
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("enableSingleSelctedEvent", 0);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cataidList");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        String strOptString = jSONArrayOptJSONArray.optJSONObject(i11).optString("cataid");
                        if (!C26117w.m106852d(strOptString, "100000017")) {
                            arrayList.add(strOptString);
                        }
                    }
                }
                arrayList.add("100000017");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("suffixList");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        arrayList2.add(jSONArrayOptJSONArray2.optJSONObject(i12).optString("suffix"));
                    }
                }
                if (arrayList2.size() > 0 && !arrayList.contains("100000019")) {
                    arrayList.add("100000019");
                }
                int iOptInt2 = jSONObject.optInt("ignoreEmptyFolder", 0);
                this.f85565k = iOptInt2;
                intentM84850Ba = ResourceSelectorFragment.m84850Ba(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, arrayList, arrayList2, iOptInt, iOptInt2 != 0);
            }
            C21592x.m85366d().m85374i(this.f85566l);
            this.f84530a.startActivity(intentM84850Ba);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23178t(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85566l = new a();
    }
}
