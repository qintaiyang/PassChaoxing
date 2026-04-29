package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.mapsdkplatform.comapi.commonutils.p152c.C4982c;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4986c {

    /* renamed from: a */
    private static final String f14045a = "c";

    /* renamed from: b */
    private AsyncHttpClient f14046b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ Context f14047a;

        /* renamed from: b */
        final /* synthetic */ String f14048b;

        /* renamed from: c */
        final /* synthetic */ c f14049c;

        public a(Context context, String str, c cVar) {
            this.f14047a = context;
            this.f14048b = str;
            this.f14049c = cVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            String strM15046a = C4986c.this.m15046a(this.f14047a, this.f14048b);
            if (!C4986c.this.m15064b(strM15046a)) {
                strM15046a = null;
            }
            c cVar = this.f14049c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM15046a);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("CustomMap failed error = " + httpStateError.ordinal());
            }
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) throws IOException {
            C4986c.this.m15052a(this.f14047a, str, this.f14048b, this.f14049c);
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("CustomMap result = " + str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$b */
    public class b implements C4982c.d {

        /* renamed from: a */
        final /* synthetic */ Context f14051a;

        /* renamed from: b */
        final /* synthetic */ String f14052b;

        /* renamed from: c */
        final /* synthetic */ c f14053c;

        /* renamed from: d */
        final /* synthetic */ String f14054d;

        /* renamed from: e */
        final /* synthetic */ String f14055e;

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p152c.C4982c.d
        /* renamed from: a */
        public void mo14875a(File file) throws Throwable {
            boolean zM15058a = C4986c.this.m15058a(this.f14051a, file, this.f14052b);
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("CustomMap loadStyleFile success ret = " + zM15058a);
            }
            if (zM15058a) {
                C4986c.this.m15051a(this.f14051a, this.f14052b, this.f14054d);
                if (this.f14053c != null) {
                    this.f14053c.onCustomMapStyleLoadSuccess(true, C4986c.this.m15064b(this.f14055e) ? this.f14055e : null);
                    return;
                }
                return;
            }
            c cVar = this.f14053c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
            }
        }

        public b(Context context, String str, c cVar, String str2, String str3) {
            this.f14051a = context;
            this.f14052b = str;
            this.f14053c = cVar;
            this.f14054d = str2;
            this.f14055e = str3;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p152c.C4982c.d
        /* renamed from: a */
        public void mo14874a() {
            c cVar = this.f14053c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("CustomMap loadStyleFile failed");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$c */
    public interface c {
        void onCustomMapStyleLoadFailed(int i11, String str, String str2);

        void onCustomMapStyleLoadSuccess(boolean z11, String str);

        void onPreLoadLastCustomMapStyle(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$d */
    public static class d {

        /* renamed from: a */
        private static final C4986c f14057a = new C4986c(null);
    }

    public /* synthetic */ C4986c(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m15064b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    private C4986c() {
        this.f14046b = new AsyncHttpClient();
    }

    /* renamed from: b */
    private void m15063b(Context context, String str, String str2, c cVar) {
        this.f14046b.get(str, new a(context, str2, cVar));
    }

    /* renamed from: b */
    private String m15062b(Context context, String str) {
        try {
            JSONArray jSONArray = new JSONArray(m15045a(context));
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                String strOptString = ((JSONObject) jSONArray.opt(i11)).optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    /* renamed from: a */
    public static C4986c m15044a() {
        return d.f14057a;
    }

    /* renamed from: a */
    public void m15065a(Context context, String str, c cVar) {
        m15054a(context, str, true, cVar);
    }

    /* renamed from: a */
    private void m15054a(Context context, String str, boolean z11, c cVar) {
        String strM15046a = m15046a(context, str);
        if (!m15064b(strM15046a)) {
            strM15046a = null;
        }
        if (cVar != null) {
            cVar.onPreLoadLastCustomMapStyle(strM15046a);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM15046a);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM15047a = m15047a(context, str, z11);
        if (TextUtils.isEmpty(strM15047a)) {
            Log.e(f14045a, "build request url failed");
        } else {
            m15063b(context, strM15047a, str, cVar);
        }
    }

    /* renamed from: a */
    private String m15047a(Context context, String str, boolean z11) {
        if (context == null) {
            return "";
        }
        String strM15062b = m15062b(context, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        if (z11) {
            linkedHashMap.put("type", "publish");
        } else {
            linkedHashMap.put("type", "edit");
        }
        linkedHashMap.put("md5", strM15062b);
        linkedHashMap.put("token", SyncSysInfo.getAuthToken());
        String str2 = m15050a(linkedHashMap) + SyncSysInfo.getPhoneInfo();
        return m15049a("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle") + "?" + (str2 + "&sign=" + AppMD5.getSignMD5String(str2));
    }

    /* renamed from: a */
    private String m15050a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (String str : map.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i11 == 0) {
                sb2.append(str);
                sb2.append("=");
                sb2.append(strEncodeUrlParamsValue);
            } else {
                sb2.append("&");
                sb2.append(str);
                sb2.append("=");
                sb2.append(strEncodeUrlParamsValue);
            }
            i11++;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private String m15049a(String str) {
        if (HttpClient.isHttpsEnable) {
            return "https://" + str;
        }
        return "http://" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15052a(Context context, String str, String str2, c cVar) throws IOException {
        String strM15046a = m15046a(context, str2);
        String str3 = m15064b(strM15046a) ? strM15046a : null;
        if (TextUtils.isEmpty(str)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.SERVER_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), str3);
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("message");
            if (!m15057a(iOptInt, strM15046a)) {
                if (cVar != null) {
                    cVar.onCustomMapStyleLoadSuccess(false, str3);
                }
            } else {
                if (iOptInt != 0) {
                    if (cVar != null) {
                        cVar.onCustomMapStyleLoadFailed(iOptInt, strOptString, str3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                    m15053a(context, jSONObjectOptJSONObject.optString("pb_url", ""), str2, jSONObjectOptJSONObject.optString("md5", ""), cVar);
                } else if (cVar != null) {
                    cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.SERVER_ERROR.ordinal(), "custom style data is null", str3);
                }
            }
        } catch (JSONException unused) {
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "parse response result failed", str3);
            }
        }
    }

    /* renamed from: a */
    private boolean m15057a(int i11, String str) {
        return (103 == i11 && m15064b(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m15046a(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getAbsolutePath() + File.separator + "sc_sty_" + str + ".sty";
    }

    /* renamed from: a */
    private void m15053a(Context context, String str, String str2, String str3, c cVar) throws IOException {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        String strM15049a = m15049a(str);
        String strM15046a = m15046a(context, str2);
        new C4982c().m14871a(strM15049a, context.getFilesDir().getAbsolutePath(), str2 + ".zip", 2, new b(context, str2, cVar, str3, strM15046a));
    }

    /* renamed from: a */
    private String m15045a(Context context) throws Throwable {
        BufferedReader bufferedReader = null;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            sb2.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                    } catch (IOException e12) {
                        e = e12;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                return sb2.toString();
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e15) {
            e = e15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15051a(Context context, String str, String str2) throws Throwable {
        JSONArray jSONArray;
        PrintWriter printWriter;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        String strM15045a = m15045a(context);
        PrintWriter printWriter2 = null;
        try {
            try {
                if (TextUtils.isEmpty(strM15045a)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strM15045a);
                }
                int length = jSONArray.length();
                if (length == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONArray.put(jSONObject);
                } else {
                    int i11 = 0;
                    JSONObject jSONObject2 = null;
                    while (true) {
                        if (i11 >= length) {
                            i11 = -1;
                            break;
                        }
                        jSONObject2 = (JSONObject) jSONArray.opt(i11);
                        if (jSONObject2 != null && jSONObject2.has(str)) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (i11 != -1 && jSONObject2 != null) {
                        jSONObject2.put(str, str2);
                        jSONArray.put(i11, jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, str2);
                        jSONArray.put(jSONObject3);
                    }
                }
                printWriter = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            printWriter.write(jSONArray.toString());
            printWriter.close();
        } catch (Exception e12) {
            e = e12;
            printWriter2 = printWriter;
            e.printStackTrace();
            if (printWriter2 != null) {
                printWriter2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            printWriter2 = printWriter;
            if (printWriter2 != null) {
                printWriter2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m15058a(Context context, File file, String str) throws Throwable {
        ZipFile zipFile;
        if (file == null || context == null) {
            return false;
        }
        ZipFile zipFile2 = null;
        try {
            try {
                try {
                    zipFile = new ZipFile(file.getAbsoluteFile());
                } catch (IOException e11) {
                    Log.e(f14045a, "Close zipFile failed", e11);
                    return false;
                }
            } catch (FileNotFoundException e12) {
                e = e12;
            } catch (IOException e13) {
                e = e13;
            } catch (IllegalStateException e14) {
                e = e14;
            } catch (NullPointerException e15) {
                e = e15;
            } catch (SecurityException e16) {
                e = e16;
            } catch (ZipException e17) {
                e = e17;
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ZipEntry entry = zipFile.getEntry(str + ".sty");
            if (entry == null) {
                try {
                    zipFile.close();
                    return false;
                } catch (IOException e18) {
                    Log.e(f14045a, "Close zipFile failed", e18);
                    return false;
                }
            }
            boolean zM15061a = m15061a(zipFile.getInputStream(entry), new FileOutputStream(new File(m15046a(context, str))));
            file.delete();
            try {
                zipFile.close();
                return zM15061a;
            } catch (IOException e19) {
                Log.e(f14045a, "Close zipFile failed", e19);
                return zM15061a;
            }
        } catch (FileNotFoundException e21) {
            e = e21;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file FileNotFoundException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (IOException e22) {
            e = e22;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file IOException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (IllegalStateException e23) {
            e = e23;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file IllegalStateException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (NullPointerException e24) {
            e = e24;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file NullPointerException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (SecurityException e25) {
            e = e25;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file SecurityException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (ZipException e26) {
            e = e26;
            zipFile2 = zipFile;
            Log.e(f14045a, "unzip style file ZipException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (Exception unused2) {
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e27) {
                    Log.e(f14045a, "Close zipFile failed", e27);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private boolean m15061a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException, NullPointerException {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i11);
            } finally {
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e11) {
            Log.e(f14045a, "Close InputStream error", e11);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e12) {
            Log.e(f14045a, "Close OutputStream error", e12);
            return true;
        }
    }
}
