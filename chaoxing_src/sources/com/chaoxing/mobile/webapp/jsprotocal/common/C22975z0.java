package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.os.Vibrator;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SENSOR_VIBRATOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22975z0 extends AbstractC22898a {
    public C22975z0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        long jOptLong = 200;
        if (C33960f.m137137m(value)) {
            try {
                jOptLong = new JSONObject(value).optLong("milliseconds", 200L);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (jOptLong > 0) {
            try {
                ((Vibrator) m91910k().getActivity().getApplication().getSystemService("vibrator")).vibrate(jOptLong);
            } catch (Throwable unused) {
            }
        }
    }
}
