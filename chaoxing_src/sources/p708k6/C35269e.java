package p708k6;

import am.C0164d;
import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.aicore.request.model.AgentResult;
import com.huawei.hms.actions.SearchIntents;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p777n5.C37875a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35269e {
    /* renamed from: a */
    public static AgentResult m140369a(int resultType, String url) {
        AgentResult agentResult = new AgentResult();
        agentResult.setResultType(resultType);
        agentResult.setUrl(url);
        return agentResult;
    }

    /* renamed from: c */
    public static AgentResult m140371c(Uri uri) {
        String strOptString;
        int i11;
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(uri.getQueryParameter("data"));
            strOptString = jSONObject.optString("url");
            try {
                iOptInt = jSONObject.optInt(C0164d.f693a, 0);
            } catch (JSONException unused) {
            }
        } catch (JSONException unused2) {
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(strOptString);
        HashMap<String, String> map = new HashMap<>();
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.equals("data", str)) {
                sb2.append(sb2.toString().contains("?") ? "&" : "?");
                String queryParameter = uri.getQueryParameter(str);
                sb2.append(str);
                sb2.append("=");
                sb2.append(queryParameter);
                map.put(str, queryParameter);
            }
        }
        if (iOptInt == 1) {
            i11 = 6;
            if (!TextUtils.isEmpty(map.get(SearchIntents.EXTRA_QUERY))) {
                String str2 = map.get("channel");
                if (TextUtils.equals(str2, "图书") || TextUtils.equals(str2, "期刊")) {
                    i11 = 7;
                }
            }
        } else {
            i11 = 2;
        }
        AgentResult agentResultM140369a = m140369a(i11, sb2.toString());
        agentResultM140369a.setParams(map);
        return agentResultM140369a;
    }

    /* renamed from: d */
    public static AgentResult m140372d(Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return m140369a(4, queryParameter);
    }

    /* renamed from: b */
    public static AgentResult m140370b(String url) {
        Uri uri;
        String path;
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        try {
            uri = Uri.parse(url);
            path = uri.getPath();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (TextUtils.equals(C37875a.f139867V, path)) {
            return m140371c(uri);
        }
        if (TextUtils.equals(C37875a.f139870Y, path)) {
            return m140372d(uri);
        }
        if (TextUtils.equals(C37875a.f139868W, path)) {
            return m140369a(3, url);
        }
        if (TextUtils.equals(C37875a.f139869X, path)) {
            return m140369a(5, url);
        }
        if (TextUtils.equals(C37875a.f139894t, path)) {
            return m140369a(1, url);
        }
        if (TextUtils.equals(C37875a.f139871Z, path)) {
            return m140369a(8, url);
        }
        return null;
    }
}
