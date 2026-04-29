package com.coralline.sea01;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.rklive.C21760v1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;
import p1154ze.C41926a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25312f0 {

    /* renamed from: a */
    public final String f96352a;

    /* renamed from: b */
    public final List<String> f96353b;

    /* renamed from: c */
    public final boolean f96354c;

    /* renamed from: d */
    public final String f96355d;

    /* renamed from: e */
    public final boolean f96356e;

    /* renamed from: a */
    public final List<String> m103509a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                String strOptString = jSONArrayOptJSONArray.optString(i11);
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final boolean m103510a(String str, String str2, Context context) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str.split(",")) {
            if (str3.length() == 0 || str3.contains(str2) || str2.contains(str3) || context.getPackageName().equals(str3)) {
                return true;
            }
        }
        return false;
    }

    public C25312f0(Context context, String str, String str2) throws ParseException {
        String string;
        this.f96352a = str;
        JSONObject jSONObject = new JSONObject(C25325j0.m103543a(str));
        if (jSONObject.has("agent_id")) {
            string = Integer.toString(jSONObject.getInt("agent_id"));
        } else {
            string = null;
        }
        this.f96355d = string;
        m103509a(jSONObject, C21760v1.f80281w);
        this.f96353b = m103509a(jSONObject, "business_url");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C41926a.f152246e);
        boolean z11 = false;
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("enable")) {
            this.f96354c = true;
            String strOptString = jSONObjectOptJSONObject.optString("end_time");
            String strOptString2 = jSONObjectOptJSONObject.optString("package_binding");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Etc/GMT+0"));
                String str3 = simpleDateFormat.format(new Date());
                if (simpleDateFormat.parse(strOptString).getTime() > simpleDateFormat.parse(str3).getTime()) {
                    if (m103510a(strOptString2, str2, context)) {
                        z11 = true;
                    }
                } else {
                    C25334m0.m103569a("-105");
                }
            } catch (Exception unused) {
            }
            this.f96356e = z11;
            return;
        }
        this.f96354c = false;
        this.f96356e = true;
    }
}
