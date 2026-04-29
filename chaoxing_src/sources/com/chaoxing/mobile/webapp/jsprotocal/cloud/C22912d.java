package com.chaoxing.mobile.webapp.jsprotocal.cloud;

import ae.C0133a;
import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p812of.C38142b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CLOUD_FILE_DOWN_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22912d extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.cloud.d$a */
    public class a implements Observer<List<DownCloudData>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f84600a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f84601b;

        public a(final ArrayList val$files, final LiveData val$listLiveData) {
            this.f84600a = val$files;
            this.f84601b = val$listLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DownCloudData> datas) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (datas != null) {
                try {
                    Iterator it = this.f84600a.iterator();
                    while (it.hasNext()) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it.next();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("resid", cloudDiskFile1.getResid());
                        jSONObject2.put("objectId", cloudDiskFile1.getObjectId());
                        boolean z11 = false;
                        for (DownCloudData downCloudData : datas) {
                            if (downCloudData.getObjectId().equals(cloudDiskFile1.getObjectId())) {
                                jSONObject2.put("status", downCloudData.getDownState());
                                z11 = true;
                            }
                        }
                        if (!z11) {
                            jSONObject2.put("status", -1);
                        }
                        jSONArray.put(jSONObject2);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            try {
                jSONObject.put("data", jSONArray);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            this.f84601b.removeObservers((LifecycleOwner) C22912d.this.f84530a);
            C22912d c22912d = C22912d.this;
            c22912d.m91917r(c22912d.f84532c, jSONObject.toString());
        }
    }

    public C22912d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84530a = activity;
    }

    /* renamed from: I */
    public final void m91985I(String value) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (!C26117w.m106867s(value) && (jSONArrayOptJSONArray = new JSONObject(value).optJSONArray("data")) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObjectOptJSONObject.toString(), CloudDiskFile1.class);
                        arrayList2.add(cloudDiskFile1);
                        arrayList.add(cloudDiskFile1.getObjectId());
                    }
                }
                LiveData<List<DownCloudData>> liveDataM157026e = C38142b.m157025p(this.f84530a).m157026e(arrayList);
                liveDataM157026e.observe((LifecycleOwner) this.f84530a, new a(arrayList2, liveDataM157026e));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91985I(value);
    }
}
