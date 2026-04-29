package p1060wr;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.securitylib.cert.OnlineCert;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.json.JSONObject;
import p1096xr.C41460a;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41228b {
    /* renamed from: b */
    public static LiveData<String> m166723b(final Context context, final C41460a c41460a) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: wr.a
            @Override // java.lang.Runnable
            public final void run() {
                mutableLiveData.postValue(C41228b.m166728g(context, c41460a));
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: d */
    public static File m166725d(Context context, long j11) {
        return new File(m166727f(context, j11), m166726e(context));
    }

    /* renamed from: e */
    public static String m166726e(Context context) {
        return context.getPackageName() + ".cert.pem";
    }

    /* renamed from: f */
    public static File m166727f(Context context, long j11) {
        return new File(context.getFilesDir().getAbsolutePath() + "/oaid_cert/" + j11);
    }

    /* renamed from: i */
    public static String m166730i(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            bufferedReader.close();
                            fileInputStream.close();
                            return string;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: j */
    public static void m166731j(Context context, OnlineCert onlineCert) {
        if (onlineCert == null || onlineCert.getCertificateVersion() <= 0 || TextUtils.isEmpty(onlineCert.getCertificateMd5())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", onlineCert.getCertificateVersion());
            jSONObject.put("md5", onlineCert.getCertificateMd5());
            C41468i.m167853d(context, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static OnlineCert m166724c(Context context) {
        try {
            String strM167850a = C41468i.m167850a(context);
            if (!TextUtils.isEmpty(strM167850a)) {
                JSONObject jSONObject = new JSONObject(strM167850a);
                long jOptLong = jSONObject.optLong("version");
                String strOptString = jSONObject.optString("md5");
                OnlineCert onlineCert = new OnlineCert();
                onlineCert.setCertificateVersion(jOptLong);
                onlineCert.setCertificateMd5(strOptString);
                return onlineCert;
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public static String m166728g(Context context, C41460a c41460a) {
        long jM167823c = c41460a.m167823c();
        String strM167822b = c41460a.m167822b();
        OnlineCert onlineCertM166724c = m166724c(context);
        if (onlineCertM166724c != null && onlineCertM166724c.getCertificateVersion() > jM167823c) {
            File fileM166727f = m166727f(context, onlineCertM166724c.getCertificateVersion());
            if (!fileM166727f.exists()) {
                fileM166727f.mkdirs();
            }
            File file = new File(fileM166727f, m166726e(context));
            if (file.exists()) {
                return m166730i(file.getAbsolutePath());
            }
            return "";
        }
        return m166729h(context, strM167822b);
    }

    /* renamed from: h */
    public static String m166729h(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    }
                    String string = sb2.toString();
                    bufferedReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return string;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }
}
