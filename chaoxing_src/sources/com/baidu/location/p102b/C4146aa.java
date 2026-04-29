package com.baidu.location.p102b;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.baidu.location.p110h.C4275d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4146aa {

    /* renamed from: com.baidu.location.b.aa$a */
    public static class a {

        /* renamed from: a */
        public static final C4146aa f8801a = new C4146aa();
    }

    private C4146aa() {
    }

    /* renamed from: a */
    public static C4146aa m9574a() {
        return a.f8801a;
    }

    /* renamed from: a */
    public void m9577a(Context context) throws IOException {
        Log.d("UrlConfigManger", "updateUrl");
        if (context == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(context.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
            String str = File.separator;
            sb.append(str);
            sb.append("baiduLocDev");
            sb.append(str);
            sb.append("loc_local_config");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            try {
                if (!new File(string).exists()) {
                    Log.d("baidu_location_dev", "loc_local_config not exit...");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(string);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i9 = fileInputStream.read(bArr);
                    if (i9 <= 0) {
                        fileInputStream.close();
                        m9576a(sb2.toString());
                        return;
                    }
                    sb2.append(new String(bArr, 0, i9));
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                e.printStackTrace();
            } catch (IOException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m9575a(String str, String str2, String str3) {
        Log.d("UrlConfigManger", "setConfig");
        Log.d("baidu_location_dev", "type:" + str + ", owner: " + str2 + " ,url: " + str3);
        if (str2.contains("default_owner") || "default_url".equals(str3) || !str3.contains("https")) {
            Log.d("baidu_location_dev", "url 不合法");
            return;
        }
        str.getClass();
        switch (str) {
            case "indoor_roadnet":
                C4275d.f10009f = str3;
                break;
            case "vdr_log_update":
                C4275d.f10012i = str3;
                break;
            case "hdyawupdate":
                C4275d.f10013j = str3;
                break;
            case "basement_inout":
                C4275d.f10014k = str3;
                break;
            case "indoor_poi_data":
                C4275d.f10011h = str3;
                break;
            case "loc":
                C4275d.f10006c = str3;
                break;
            case "cfgs":
                C4275d.f10007d = str3;
                break;
            case "indoor_rects":
                C4275d.f10010g = str3;
                break;
        }
    }

    /* renamed from: a */
    private boolean m9576a(String str) {
        JSONArray jSONArrayOptJSONArray;
        Log.d("UrlConfigManger", "parseConfig");
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("url_config") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("url_config")) == null) {
                return true;
            }
            for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
                m9575a(jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("owner"), jSONObjectOptJSONObject.optString("url"));
            }
            return true;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
