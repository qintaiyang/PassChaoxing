package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.util.DisplayMetrics;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.lib_calculator_api.CommonParams;
import com.chaoxing.lib_calculator_api.ICalculatorServices;
import com.chaoxing.mobile.office.utils.C20076a1;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;
import p715kd.InterfaceC35302c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_CUSTOM_KEYBOARD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22922b1 extends AbstractC22898a implements InterfaceC35302c {

    /* renamed from: n */
    public static final float f84632n = 10.0f;

    /* renamed from: k */
    public final Activity f84633k;

    /* renamed from: l */
    public boolean f84634l;

    /* renamed from: m */
    public float f84635m;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            this.f84634l = true;
            JSONObject jSONObject = new JSONObject(value);
            final String string = jSONObject.getString("value");
            final String string2 = jSONObject.getString("name");
            this.f84635m = Float.parseFloat(jSONObject.getString("height")) + 10.0f;
            this.f84633k.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.a1
                @Override // java.lang.Runnable
                public final void run() {
                    C22922b1.m92014G(this.f84625a, string, string2);
                }
            });
        } catch (Exception e11) {
            this.f84634l = false;
            C6335d.m22919d().mo22908e(m91911l(), (String) null, e11);
        }
    }

    /* renamed from: H */
    public final CommonParams m92015H(String value, String name) {
        CommonParams commonParams = new CommonParams();
        commonParams.setValue(value);
        commonParams.setInputBoxLabel(name);
        return commonParams;
    }

    @Override // p715kd.InterfaceC35302c
    /* renamed from: c */
    public void mo92016c(String s11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", s11);
            m91917r(m91911l(), jSONObject.toString());
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(m91911l(), (String) null, e11);
        }
    }

    @Override // p715kd.InterfaceC35302c
    /* renamed from: e */
    public void mo92017e(String s11, int keyBoardHeight) {
        float f11;
        if (!this.f84634l || this.f84531b.m93565ka()) {
            return;
        }
        float fM93531U9 = this.f84531b.m93531U9();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f84633k.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i11 = displayMetrics.heightPixels;
        if (C20076a1.m79208c(this.f84633k)) {
            keyBoardHeight += C6515e.m23598c(this.f84633k);
        }
        float f12 = i11 - keyBoardHeight;
        if (f12 >= fM93531U9 && f12 < fM93531U9) {
            f11 = 0.0f;
            this.f84531b.m93541Z9().m106541k().scrollBy(0, (int) f11);
            this.f84634l = false;
        } else {
            float f13 = fM93531U9 - f12;
            float f14 = this.f84635m;
            f11 = f13 + f14;
            this.f84531b.m93541Z9().m106541k().scrollBy(0, (int) f11);
            this.f84634l = false;
        }
    }

    public C22922b1(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84634l = true;
        this.f84633k = activity;
    }

    /* renamed from: G */
    public static /* synthetic */ void m92014G(C22922b1 c22922b1, String str, String str2) {
        c22922b1.getClass();
        ((ICalculatorServices) C3731a.m9676j().m9692p(ICalculatorServices.class)).mo28768j(c22922b1.f84633k, c22922b1.m92015H(str, str2), c22922b1);
    }
}
