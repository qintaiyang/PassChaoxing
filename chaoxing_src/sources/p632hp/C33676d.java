package p632hp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.mobile.pay.p242ui.PayFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_PAY")
/* renamed from: hp.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33676d extends AbstractC22898a {

    /* renamed from: o */
    public static final int f128769o = 4015;

    /* renamed from: k */
    public int f128770k;

    /* renamed from: l */
    public int f128771l;

    /* renamed from: m */
    public String f128772m;

    /* renamed from: n */
    public String f128773n;

    /* renamed from: G */
    public final void m136214G(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("money");
            String strOptString = jSONObject.optString("orderInfo");
            String strOptString2 = jSONObject.optString("orderTitle");
            this.f128770k = jSONObject.optInt("category");
            this.f128771l = jSONObject.optInt("returntype");
            this.f128772m = jSONObject.optString("type");
            this.f128773n = jSONObject.optString("callback");
            Intent intent = new Intent(this.f84530a, (Class<?>) PayFragment.class);
            Bundle bundle = new Bundle();
            bundle.putInt("money", iOptInt);
            bundle.putString("orderInfo", strOptString);
            bundle.putString("orderTitle", strOptString2);
            bundle.putInt("category", this.f128770k);
            bundle.putString("type", this.f128772m);
            intent.putExtras(bundle);
            m91906F(intent, f128769o);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C33676d(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == f128769o && resultCode == -1) {
            if (!TextUtils.isEmpty(this.f128773n)) {
                this.f84533d.m106535e(this.f128773n + "()");
            }
            if (this.f128771l == 1) {
                if (this.f128770k == 100) {
                    this.f84533d.m106535e("reload()");
                    return;
                } else {
                    this.f84533d.m106554x("CLIENT_OPEN_PAY");
                    return;
                }
            }
            if (this.f128770k != 3) {
                Intent intent = new Intent();
                intent.putExtra("paySuccess", true);
                this.f84530a.setResult(-1, intent);
            }
            this.f84530a.finish();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m136214G(value);
    }
}
