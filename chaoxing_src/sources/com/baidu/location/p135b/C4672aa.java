package com.baidu.location.p135b;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.baidu.location.p143h.C4801d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4672aa {

    /* renamed from: com.baidu.location.b.aa$a */
    public static class a {

        /* renamed from: a */
        public static final C4672aa f10528a = new C4672aa();
    }

    private C4672aa() {
    }

    /* renamed from: a */
    public static C4672aa m12855a() {
        return a.f10528a;
    }

    /* renamed from: a */
    public void m12858a(Context context) {
        Log.d("UrlConfigManger", "updateUrl");
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
            String str = File.separator;
            sb2.append(str);
            sb2.append("baiduLocDev");
            sb2.append(str);
            sb2.append("loc_local_config");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            try {
                if (!new File(string).exists()) {
                    Log.d("baidu_location_dev", "loc_local_config not exit...");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(string);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        fileInputStream.close();
                        m12857a(sb3.toString());
                        return;
                    }
                    sb3.append(new String(bArr, 0, i11));
                }
            } catch (FileNotFoundException e11) {
                e = e11;
                e.printStackTrace();
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m12856a(String str, String str2, String str3) {
        Log.d("UrlConfigManger", "setConfig");
        Log.d("baidu_location_dev", "type:" + str + ", owner: " + str2 + " ,url: " + str3);
        if (str2.contains("default_owner") || "default_url".equals(str3) || !str3.contains("https")) {
            Log.d("baidu_location_dev", "url 不合法");
            return;
        }
        str.getClass();
        switch (str) {
            case "indoor_roadnet":
                C4801d.f11736f = str3;
                break;
            case "vdr_log_update":
                C4801d.f11739i = str3;
                break;
            case "hdyawupdate":
                C4801d.f11740j = str3;
                break;
            case "basement_inout":
                C4801d.f11741k = str3;
                break;
            case "indoor_poi_data":
                C4801d.f11738h = str3;
                break;
            case "loc":
                C4801d.f11733c = str3;
                break;
            case "cfgs":
                C4801d.f11734d = str3;
                break;
            case "indoor_rects":
                C4801d.f11737g = str3;
                break;
        }
    }

    /* renamed from: a */
    private boolean m12857a(String str) {
        JSONArray jSONArrayOptJSONArray;
        Log.d("UrlConfigManger", "parseConfig");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("url_config") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("url_config")) == null) {
                return true;
            }
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                m12856a(jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("owner"), jSONObjectOptJSONObject.optString("url"));
            }
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
