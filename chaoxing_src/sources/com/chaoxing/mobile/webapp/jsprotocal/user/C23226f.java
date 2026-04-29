package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26119y;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPERATE_FRIEND")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23226f extends AbstractC22898a {

    /* renamed from: n */
    public static final int f85693n = 36995;

    /* renamed from: k */
    public String f85694k;

    /* renamed from: l */
    public String f85695l;

    /* renamed from: m */
    public C24207u f85696m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.f$a */
    public class a implements InterfaceC26057a {

        /* renamed from: a */
        public final /* synthetic */ boolean f85697a;

        public a(final boolean val$success) {
            this.f85697a = val$success;
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(C23226f.this.m91909j())) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("friendid", C23226f.this.f85694k);
                jSONObject.put("result", this.f85697a ? 1 : 0);
                int i11 = 1;
                if (tDataList.getResult() == 1) {
                    C23226f c23226f = C23226f.this;
                    int iM98819g0 = c23226f.f85696m.m98819g0(c23226f.f85694k);
                    if (iM98819g0 == 1) {
                        iM98819g0 = 2;
                    } else if (iM98819g0 == 2) {
                        iM98819g0 = 3;
                    }
                    if (iM98819g0 == 3) {
                        i11 = 2;
                    }
                } else {
                    i11 = 0;
                }
                jSONObject.put("status", i11);
                C23226f.this.f84533d.m106555y(C23226f.this.f84532c, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* renamed from: J */
    public static void m93111J(Fragment fragment, int requestCode, String uid, String puid, boolean remove) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendid", uid);
        intent.putExtra("friendPid", puid);
        intent.putExtra("removeFriend", remove);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: K */
    public void m93112K(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            this.f85694k = jSONObject.optString("friendid");
            this.f85695l = jSONObject.optString("puid");
            int iOptInt = jSONObject.optInt("operate");
            boolean z11 = true;
            if (iOptInt != 1) {
                z11 = false;
            }
            m93111J(m91910k(), 36995, this.f85694k, this.f85695l, z11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23226f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85696m = C24207u.m98746M(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ?? r42;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 36995 && resultCode == -1) {
            int i11 = 1;
            if (resultCode == -1) {
                r42 = 1;
            } else {
                r42 = 0;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("friendid", this.f85694k);
                jSONObject.put("result", (int) r42);
                if (!TextUtils.isEmpty(this.f85694k)) {
                    if (!C24207u.m98755f0()) {
                        this.f85696m.m98827o0(new a(r42));
                        return;
                    }
                    int iM98819g0 = this.f85696m.m98819g0(this.f85694k);
                    if (iM98819g0 == 1) {
                        iM98819g0 = 2;
                    } else if (iM98819g0 == 2) {
                        iM98819g0 = 3;
                    }
                    if (iM98819g0 == 3) {
                        i11 = 2;
                    }
                    jSONObject.put("status", i11);
                    this.f84533d.m106555y(this.f84532c, jSONObject.toString());
                    return;
                }
                jSONObject.put("status", 0);
                this.f84533d.m106555y(this.f84532c, jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93112K(value);
    }
}
