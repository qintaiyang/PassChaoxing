package com.baidu.mshield.p181x6.p183c;

import android.os.Build;
import android.view.InputDevice;
import com.baidu.mshield.p181x6.p186f.C5125f;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5109b {
    /* renamed from: b */
    public static boolean m15887b() {
        try {
            return Build.VERSION.SDK_INT >= 26;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static String m15886a() {
        try {
            int[] deviceIds = InputDevice.getDeviceIds();
            JSONArray jSONArray = new JSONArray();
            for (int i11 : deviceIds) {
                InputDevice device = InputDevice.getDevice(i11);
                if (device != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", device.getName());
                    jSONObject.put("1", device.isVirtual() ? 1 : 0);
                    jSONObject.put("2", device.getVendorId());
                    jSONObject.put("3", device.getSources());
                    String string = device.toString();
                    jSONObject.put("4", string.indexOf("Location: built-in") > 0 ? 1 : string.indexOf("Location: external") > 0 ? 2 : 0);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString().replace("   ", "");
        } catch (Exception e11) {
            C5125f.m15966b(e11);
            return "";
        }
    }
}
