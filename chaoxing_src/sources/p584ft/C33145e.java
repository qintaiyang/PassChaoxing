package p584ft;

import com.chaoxing.document.CloudResult;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import okhttp3.FormBody;
import okhttp3.Response;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import org.json.JSONException;
import org.json.JSONObject;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33145e extends C33144d {

    /* renamed from: j */
    public static final String f127410j = "e";

    /* renamed from: A */
    public CloudResult m134586A(String uploadUrl, String filePath, boolean isJc) {
        if (!isJc) {
            return super.m134584o(uploadUrl, filePath);
        }
        String strM139179k = null;
        try {
            InterfaceC38198g1 interfaceC38198g1M157785t = C38239s0.m157785t(new File(filePath));
            try {
                String strMo157137F = C38239s0.m157770e(interfaceC38198g1M157785t).mo157137F(StandardCharsets.UTF_8);
                FormBody.Builder builder = new FormBody.Builder();
                if (strMo157137F != null) {
                    builder.add("content", strMo157137F);
                }
                strM139179k = C35095f.m139230l(uploadUrl).m139280q(builder.build()).m139278o().m139189F(2147483647L, TimeUnit.MILLISECONDS).m139209v().m139179k();
                if (interfaceC38198g1M157785t != null) {
                    interfaceC38198g1M157785t.close();
                }
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        CloudResult cloudResultM134590t = m134590t(strM139179k);
        if (cloudResultM134590t.resultCode == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: p */
    public int m134587p(String downloadUrl, String filePath) {
        if (downloadUrl == null || downloadUrl.equals("")) {
            return -1;
        }
        int i11 = 0;
        try {
            Response responseExecute = C35095f.m139230l(downloadUrl).m139278o().m139185B(2147483647L, TimeUnit.MILLISECONDS).m139209v().execute();
            try {
                if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                    InterfaceC38192e1 interfaceC38192e1M157779n = C38239s0.m157779n(new File(filePath));
                    try {
                        C38239s0.m157769d(interfaceC38192e1M157779n).mo157239X(responseExecute.body().source());
                        i11 = 1;
                        if (interfaceC38192e1M157779n != null) {
                            interfaceC38192e1M157779n.close();
                        }
                    } finally {
                    }
                }
                responseExecute.close();
                return i11;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: q */
    public CloudResult m134588q(String downloadUrl, String filePath, boolean isJc) {
        if (!isJc) {
            return super.m134571b(downloadUrl, filePath);
        }
        CloudResult cloudResultM134590t = m134590t(m134585r(downloadUrl));
        if (m134587p(cloudResultM134590t.url, filePath) == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.resultCode = 1;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: s */
    public int m134589s(String queryUrl, boolean isJc) {
        if (!isJc) {
            return super.m134575f(queryUrl);
        }
        String strM134585r = m134585r(queryUrl);
        if (strM134585r == null || strM134585r.trim().equals("")) {
            return 0;
        }
        return m134590t(strM134585r).resultCode;
    }

    /* renamed from: t */
    public CloudResult m134590t(String jsonStr) {
        CloudResult cloudResult = new CloudResult();
        if (jsonStr == null || jsonStr.trim().equals("")) {
            cloudResult.resultCode = cloudResult.result;
            return cloudResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonStr.trim());
            if (jSONObject.has("status")) {
                cloudResult.resultCode = jSONObject.getInt("status");
            }
            if (jSONObject.has("url")) {
                cloudResult.url = jSONObject.getString("url");
            }
            if (jSONObject.has("version")) {
                String strTrim = jSONObject.getString("version").trim();
                if (!strTrim.equals("")) {
                    cloudResult.newRevision = Integer.valueOf(strTrim).intValue();
                }
            }
            if (jSONObject.has("content")) {
                cloudResult.content = jSONObject.getString("content");
            }
            if (jSONObject.has("share_status")) {
                cloudResult.share_status = jSONObject.getInt("share_status");
            }
            if (jSONObject.has("message")) {
                cloudResult.msg = jSONObject.getString("message");
            }
            return cloudResult;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: u */
    public CloudResult m134591u(String queryUrl, boolean isJc) {
        if (!isJc) {
            return super.m134578i(queryUrl);
        }
        CloudResult cloudResultM134590t = m134590t(m134585r(queryUrl));
        if (cloudResultM134590t.resultCode == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: v */
    public CloudResult m134592v(String queryUrl, boolean isJc) {
        if (!isJc) {
            return super.m134579j(queryUrl);
        }
        String strM134585r = m134585r(queryUrl);
        CloudResult cloudResult = new CloudResult();
        if (strM134585r != null && !strM134585r.trim().equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(strM134585r);
                if (jSONObject.has("status")) {
                    cloudResult.share_status = jSONObject.getInt("status");
                }
                if (jSONObject.has("message")) {
                    cloudResult.msg = jSONObject.getString("message");
                }
                cloudResult.resultCode = 1;
                cloudResult.result = 0;
                cloudResult.sendBroadcast = 1;
                return cloudResult;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return cloudResult;
    }

    /* renamed from: w */
    public CloudResult m134593w(String queryUrl, boolean isJc) {
        if (!isJc) {
            return super.m134580k(queryUrl);
        }
        CloudResult cloudResultM134590t = m134590t(m134585r(queryUrl));
        if (cloudResultM134590t.resultCode == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: x */
    public CloudResult m134594x(String downloadUrl, boolean isJc) {
        if (!isJc) {
            return super.m134581l(downloadUrl);
        }
        CloudResult cloudResultM134590t = m134590t(m134585r(downloadUrl));
        if (cloudResultM134590t.resultCode == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: y */
    public CloudResult m134595y(String downloadUrl, String filePath, boolean isJc) {
        if (!isJc) {
            return super.m134582m(downloadUrl, filePath);
        }
        CloudResult cloudResultM134590t = m134590t(m134585r(downloadUrl));
        if (m134587p(cloudResultM134590t.url, filePath) == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.resultCode = 1;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: z */
    public CloudResult m134596z(String uploadUrl, String content, String tempFileName, boolean isJc) {
        String strM139179k;
        if (!isJc) {
            return super.m134583n(uploadUrl, content, tempFileName);
        }
        try {
            FormBody.Builder builder = new FormBody.Builder();
            if (content != null) {
                builder.add("content", content);
            }
            strM139179k = C35095f.m139230l(uploadUrl).m139280q(builder.build()).m139277n().m139179k();
        } catch (Exception e11) {
            e11.printStackTrace();
            strM139179k = null;
        }
        CloudResult cloudResultM134590t = m134590t(strM139179k);
        if (cloudResultM134590t.resultCode == 1) {
            cloudResultM134590t.result = 0;
            cloudResultM134590t.sendBroadcast = 1;
        }
        return cloudResultM134590t;
    }

    /* renamed from: r */
    public static String m134585r(String url) {
        try {
            return C35095f.m139230l(url).m139277n().m139179k();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
