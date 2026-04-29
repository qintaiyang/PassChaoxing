package p258k6;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.aicore.request.model.AgentResult;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p287n5.C6290a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6104e {
    /* renamed from: a */
    public static AgentResult m20481a(int resultType, String url) {
        AgentResult agentResult = new AgentResult();
        agentResult.setResultType(resultType);
        agentResult.setUrl(url);
        return agentResult;
    }

    /* renamed from: c */
    public static AgentResult m20483c(Uri uri) {
        String strOptString;
        int i9;
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(uri.getQueryParameter(AbstractC6021e.f18737m));
            strOptString = jSONObject.optString("url");
            try {
                iOptInt = jSONObject.optInt("searchType", 0);
            } catch (JSONException unused) {
            }
        } catch (JSONException unused2) {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(strOptString);
        HashMap<String, String> map = new HashMap<>();
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.equals(AbstractC6021e.f18737m, str)) {
                sb.append(sb.toString().contains("?") ? "&" : "?");
                String queryParameter = uri.getQueryParameter(str);
                sb.append(str);
                sb.append("=");
                sb.append(queryParameter);
                map.put(str, queryParameter);
            }
        }
        if (iOptInt == 1) {
            i9 = 6;
            if (!TextUtils.isEmpty(map.get("query"))) {
                String str2 = map.get("channel");
                if (TextUtils.equals(str2, "图书") || TextUtils.equals(str2, "期刊")) {
                    i9 = 7;
                }
            }
        } else {
            i9 = 2;
        }
        AgentResult agentResultM20481a = m20481a(i9, sb.toString());
        agentResultM20481a.setParams(map);
        return agentResultM20481a;
    }

    /* renamed from: d */
    public static AgentResult m20484d(Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return m20481a(4, queryParameter);
    }

    /* renamed from: b */
    public static AgentResult m20482b(String url) {
        Uri uri;
        String path;
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        try {
            uri = Uri.parse(url);
            path = uri.getPath();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (TextUtils.equals(C6290a.f19380V, path)) {
            return m20483c(uri);
        }
        if (TextUtils.equals(C6290a.f19383Y, path)) {
            return m20484d(uri);
        }
        if (TextUtils.equals(C6290a.f19381W, path)) {
            return m20481a(3, url);
        }
        if (TextUtils.equals(C6290a.f19382X, path)) {
            return m20481a(5, url);
        }
        if (TextUtils.equals(C6290a.f19407t, path)) {
            return m20481a(1, url);
        }
        if (TextUtils.equals(C6290a.f19384Z, path)) {
            return m20481a(8, url);
        }
        return null;
    }
}
