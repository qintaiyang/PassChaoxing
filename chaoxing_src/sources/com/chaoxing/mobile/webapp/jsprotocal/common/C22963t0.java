package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.imageeditlibrary.watermark.CWatermark;
import com.chaoxing.imageeditlibrary.watermark.InterfaceC7577b;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_WATERMARK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22963t0 extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.t0$a */
    public class a implements InterfaceC7577b {
        public a() {
        }

        @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7577b
        /* renamed from: a */
        public void mo28413a() {
            if (C22963t0.this.f84533d != null) {
                C22963t0.this.f84533d.m106554x("CLIENT_REFRESH_EVENT");
            }
        }
    }

    /* renamed from: O */
    private void m92220O(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            String strOptString2 = jSONObject.optString("resId");
            String strOptString3 = jSONObject.optString("objectId");
            String strOptString4 = jSONObject.optString("suffix");
            if (C33960f.m137127c(strOptString)) {
                return;
            }
            int iM92221I = m92221I(strOptString4);
            if (iM92221I == -1) {
                C6518a.m23606k(this.f84530a, "暂不支持该类型文件").m23623s();
                return;
            }
            WatermarkParams watermarkParams = new WatermarkParams();
            watermarkParams.setImageUrl(strOptString);
            watermarkParams.setWidth(iOptInt);
            watermarkParams.setHeight(iOptInt2);
            watermarkParams.setResId(strOptString2);
            watermarkParams.setObjectId(strOptString3);
            watermarkParams.setFileType(iM92221I);
            m92226N(watermarkParams);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: L */
    public final boolean m92224L(String suffix) {
        return "pdf".equalsIgnoreCase(suffix);
    }

    public C22963t0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: I */
    public final int m92221I(String suffix) {
        if (C33960f.m137137m(suffix)) {
            if (m92222J(suffix)) {
                return 0;
            }
            if (m92224L(suffix)) {
                return 1;
            }
            if (m92225M(suffix)) {
                return 2;
            }
            if (m92223K(suffix)) {
                return 3;
            }
            return -1;
        }
        return -1;
    }

    /* renamed from: J */
    public final boolean m92222J(String suffix) {
        if (!C33960f.m137137m(suffix)) {
            return false;
        }
        String lowerCase = suffix.toLowerCase();
        if (!C26117w.m106852d("jpg", lowerCase) && !C26117w.m106852d("png", lowerCase) && !C26117w.m106852d("jpeg", lowerCase) && !C26117w.m106852d("gif", lowerCase) && !C26117w.m106852d("bmp", lowerCase) && !C26117w.m106852d("heic", lowerCase)) {
            return false;
        }
        return true;
    }

    /* renamed from: K */
    public final boolean m92223K(String suffix) {
        if (!C33960f.m137137m(suffix)) {
            return false;
        }
        String lowerCase = suffix.toLowerCase();
        if (!C26117w.m106852d("ppt", lowerCase) && !C26117w.m106852d("pptx", lowerCase) && !C26117w.m106852d("pptm", lowerCase) && !C26117w.m106852d("doc", lowerCase) && !C26117w.m106852d("docx", lowerCase) && !C26117w.m106852d("docm", lowerCase)) {
            return false;
        }
        return true;
    }

    /* renamed from: M */
    public final boolean m92225M(String suffix) {
        if (!C33960f.m137137m(suffix)) {
            return false;
        }
        String lowerCase = suffix.toLowerCase();
        if (!C26117w.m106852d("mp4", lowerCase) && !C26117w.m106852d("3gp", lowerCase) && !C26117w.m106852d("avi", lowerCase) && !C26117w.m106852d("rmvb", lowerCase) && !C26117w.m106852d("rm", lowerCase) && !C26117w.m106852d("asf", lowerCase) && !C26117w.m106852d("divx", lowerCase) && !C26117w.m106852d("mpg", lowerCase) && !C26117w.m106852d("mpeg", lowerCase) && !C26117w.m106852d("mpe", lowerCase) && !C26117w.m106852d("mkv", lowerCase) && !C26117w.m106852d("vob", lowerCase) && !C26117w.m106852d("flv", lowerCase) && !C26117w.m106852d("m4v", lowerCase) && !C26117w.m106852d("mov", lowerCase) && !C26117w.m106852d("f4v", lowerCase) && !C26117w.m106852d("wmv", lowerCase)) {
            return false;
        }
        return true;
    }

    /* renamed from: N */
    public final void m92226N(WatermarkParams params) {
        CWatermark.m28403b().m28407f(this.f84530a, this.f84531b, params, new a());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        m92220O(value);
    }
}
