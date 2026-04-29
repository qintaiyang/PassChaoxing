package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rklive.C21707e;
import com.chaoxing.mobile.rklive.RkOffLineDownloadActivity;
import com.chaoxing.mobile.rklive.RkSelectDownloadActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;
import p20.C38876c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DOWNLOAD_CLASSICAL_COURSE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22998l extends AbstractC22898a {

    /* renamed from: k */
    public Activity f84880k;

    /* renamed from: l */
    public C38876c f84881l;

    /* renamed from: G */
    public final void m92285G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("courseId");
            int iOptInt2 = jSONObject.optInt("type");
            String string = jSONObject.has("share") ? jSONObject.getString("share") : "";
            if (iOptInt2 != 0) {
                if (iOptInt2 == 1) {
                    this.f84880k.startActivity(new Intent(this.f84880k, (Class<?>) RkOffLineDownloadActivity.class));
                }
            } else {
                Intent intent = new Intent(this.f84880k, (Class<?>) RkSelectDownloadActivity.class);
                intent.putExtra("courseId", iOptInt);
                intent.putExtra("share", string);
                this.f84880k.startActivity(intent);
            }
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(C21707e.f80136a, (String) null, e11);
        }
    }

    public C22998l(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84880k = activity;
        this.f84881l = new C38876c((FragmentActivity) this.f84880k);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        m92285G(value);
    }
}
