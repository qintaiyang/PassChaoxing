package com.huawei.agconnect.config.impl;

import android.util.Log;
import com.huawei.agconnect.config.ConfigReader;
import com.umeng.socialize.common.SocializeConstants;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.agconnect.config.impl.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27212i implements ConfigReader {

    /* renamed from: a */
    private final JSONObject f102429a;

    /* renamed from: a */
    private JSONObject m109338a(InputStream inputStream) {
        String str;
        if (inputStream != null) {
            try {
                return new JSONObject(Utils.toString(inputStream, "UTF-8"));
            } catch (IOException unused) {
                str = "IOException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            } catch (JSONException unused2) {
                str = "JSONException when reading the 'Config' from InputStream.";
                Log.e("InputStreamReader", str);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    /* renamed from: a */
    private void m109339a(String str) {
        try {
            JSONObject jSONObjectM109341b = m109341b(str);
            if (jSONObjectM109341b == null) {
                return;
            }
            String string = getString("/configuration_version", "");
            BigDecimal bigDecimal = new BigDecimal("0.0");
            try {
                bigDecimal = BigDecimal.valueOf(Double.parseDouble(string));
            } catch (NumberFormatException unused) {
                Log.d("InputStreamReader", "configuration_version to double error");
            }
            if (bigDecimal.compareTo(new BigDecimal("2.0")) == 0) {
                this.f102429a.getJSONObject("client").put("app_id", jSONObjectM109341b.getString("app_id"));
                return;
            }
            if (bigDecimal.compareTo(new BigDecimal(SocializeConstants.PROTOCOL_VERSON)) >= 0) {
                Iterator itKeys = jSONObjectM109341b.keys();
                while (itKeys.hasNext()) {
                    String str2 = (String) itKeys.next();
                    if (!"package_name".equals(str2)) {
                        m109340a(str2, jSONObjectM109341b.get(str2), this.f102429a);
                    }
                }
            }
        } catch (JSONException unused2) {
            Log.d("InputStreamReader", "JSONException when reading the 'appInfos' from InputStream.");
        }
    }

    /* renamed from: b */
    private JSONObject m109341b(String str) throws JSONException {
        JSONArray jSONArray = this.f102429a.getJSONArray("appInfos");
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.getString("package_name").equals(str)) {
                return jSONObject;
            }
        }
        return null;
    }

    @Override // com.huawei.agconnect.config.ConfigReader
    public String getString(String str, String str2) {
        if (!str.endsWith("/")) {
            String[] strArrSplit = str.split("/");
            try {
                JSONObject jSONObject = this.f102429a;
                for (int i11 = 1; i11 < strArrSplit.length; i11++) {
                    if (i11 == strArrSplit.length - 1) {
                        str = jSONObject.get(strArrSplit[i11]).toString();
                        return str;
                    }
                    jSONObject = jSONObject.getJSONObject(strArrSplit[i11]);
                }
            } catch (JSONException unused) {
                Log.w("InputStreamReader", "JSONException when reading 'path': " + str);
                return str2;
            }
        }
        return str2;
    }

    public String toString() {
        return "InputStreamReader{config=" + this.f102429a.toString().hashCode() + '}';
    }

    public C27212i(InputStream inputStream, String str) {
        this.f102429a = m109338a(inputStream);
        m109339a(str);
    }

    /* renamed from: a */
    private void m109340a(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (str == null || obj == null || jSONObject == null) {
            return;
        }
        if (!(obj instanceof JSONObject)) {
            jSONObject.put(str, obj);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        Iterator itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String str2 = (String) itKeys.next();
            m109340a(str2, jSONObject2.get(str2), jSONObject.getJSONObject(str));
        }
    }
}
