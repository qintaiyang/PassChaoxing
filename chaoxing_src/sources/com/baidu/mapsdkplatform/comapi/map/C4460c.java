package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3208a;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.commonutils.C4453b;
import com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c;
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
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4460c {

    /* renamed from: a */
    private static final String f12318a = "c";

    /* renamed from: b */
    private AsyncHttpClient f12319b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$a */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a */
        final /* synthetic */ Context f12320a;

        /* renamed from: b */
        final /* synthetic */ String f12321b;

        /* renamed from: c */
        final /* synthetic */ c f12322c;

        public a(Context context, String str, c cVar) {
            this.f12320a = context;
            this.f12321b = str;
            this.f12322c = cVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            String strM11765a = C4460c.this.m11765a(this.f12320a, this.f12321b);
            if (!C4460c.this.m11783b(strM11765a)) {
                strM11765a = null;
            }
            c cVar = this.f12322c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM11765a);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4453b.m11573a().m11576a("CustomMap failed error = " + httpStateError.ordinal());
            }
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) throws IOException {
            C4460c.this.m11771a(this.f12320a, str, this.f12321b, this.f12322c);
            if (OpenLogUtil.isMapLogEnable()) {
                C4453b.m11573a().m11576a("CustomMap result = " + str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$b */
    public class b implements C4456c.d {

        /* renamed from: a */
        final /* synthetic */ Context f12324a;

        /* renamed from: b */
        final /* synthetic */ String f12325b;

        /* renamed from: c */
        final /* synthetic */ c f12326c;

        /* renamed from: d */
        final /* synthetic */ String f12327d;

        /* renamed from: e */
        final /* synthetic */ String f12328e;

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c.d
        /* renamed from: a */
        public void mo11594a(File file) throws Throwable {
            boolean zM11777a = C4460c.this.m11777a(this.f12324a, file, this.f12325b);
            if (OpenLogUtil.isMapLogEnable()) {
                C4453b.m11573a().m11576a("CustomMap loadStyleFile success ret = " + zM11777a);
            }
            if (zM11777a) {
                C4460c.this.m11770a(this.f12324a, this.f12325b, this.f12327d);
                if (this.f12326c != null) {
                    this.f12326c.onCustomMapStyleLoadSuccess(true, C4460c.this.m11783b(this.f12328e) ? this.f12328e : null);
                    return;
                }
                return;
            }
            c cVar = this.f12326c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
            }
        }

        public b(Context context, String str, c cVar, String str2, String str3) {
            this.f12324a = context;
            this.f12325b = str;
            this.f12326c = cVar;
            this.f12327d = str2;
            this.f12328e = str3;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.p119c.C4456c.d
        /* renamed from: a */
        public void mo11593a() {
            c cVar = this.f12326c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4453b.m11573a().m11576a("CustomMap loadStyleFile failed");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$c */
    public interface c {
        void onCustomMapStyleLoadFailed(int i9, String str, String str2);

        void onCustomMapStyleLoadSuccess(boolean z9, String str);

        void onPreLoadLastCustomMapStyle(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$d */
    public static class d {

        /* renamed from: a */
        private static final C4460c f12330a = new C4460c(null);
    }

    public /* synthetic */ C4460c(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m11783b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    private C4460c() {
        this.f12319b = new AsyncHttpClient();
    }

    /* renamed from: b */
    private void m11782b(Context context, String str, String str2, c cVar) {
        this.f12319b.get(str, new a(context, str2, cVar));
    }

    /* renamed from: b */
    private String m11781b(Context context, String str) {
        try {
            JSONArray jSONArray = new JSONArray(m11764a(context));
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                String strOptString = ((JSONObject) jSONArray.opt(i9)).optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    return strOptString;
                }
            }
        } catch (JSONException unused) {
        }
        return "";
    }

    /* renamed from: a */
    public static C4460c m11763a() {
        return d.f12330a;
    }

    /* renamed from: a */
    public void m11784a(Context context, String str, c cVar) {
        m11773a(context, str, true, cVar);
    }

    /* renamed from: a */
    private void m11773a(Context context, String str, boolean z9, c cVar) {
        String strM11765a = m11765a(context, str);
        if (!m11783b(strM11765a)) {
            strM11765a = null;
        }
        if (cVar != null) {
            cVar.onPreLoadLastCustomMapStyle(strM11765a);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), strM11765a);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strM11766a = m11766a(context, str, z9);
        if (TextUtils.isEmpty(strM11766a)) {
            Log.e(f12318a, "build request url failed");
        } else {
            m11782b(context, strM11766a, str, cVar);
        }
    }

    /* renamed from: a */
    private String m11766a(Context context, String str, boolean z9) {
        if (context == null) {
            return "";
        }
        String strM11781b = m11781b(context, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        if (z9) {
            linkedHashMap.put("type", "publish");
        } else {
            linkedHashMap.put("type", "edit");
        }
        linkedHashMap.put("md5", strM11781b);
        linkedHashMap.put("token", SyncSysInfo.getAuthToken());
        String str2 = m11769a(linkedHashMap) + SyncSysInfo.getPhoneInfo();
        return m11768a("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle") + "?" + (str2 + "&sign=" + AppMD5.getSignMD5String(str2));
    }

    /* renamed from: a */
    private String m11769a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        for (String str : map.keySet()) {
            String strEncodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i9 == 0) {
                sb.append(str);
                sb.append("=");
                sb.append(strEncodeUrlParamsValue);
            } else {
                sb.append("&");
                sb.append(str);
                sb.append("=");
                sb.append(strEncodeUrlParamsValue);
            }
            i9++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    private String m11768a(String str) {
        if (HttpClient.isHttpsEnable) {
            return "https://" + str;
        }
        return "http://" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11771a(Context context, String str, String str2, c cVar) throws IOException {
        String strM11765a = m11765a(context, str2);
        String str3 = m11783b(strM11765a) ? strM11765a : null;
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
            if (!m11776a(iOptInt, strM11765a)) {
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
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                    m11772a(context, jSONObjectOptJSONObject.optString("pb_url", ""), str2, jSONObjectOptJSONObject.optString("md5", ""), cVar);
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
    private boolean m11776a(int i9, String str) {
        return (103 == i9 && m11783b(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m11765a(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getFilesDir().getAbsolutePath() + File.separator + "sc_sty_" + str + ".sty";
    }

    /* renamed from: a */
    private void m11772a(Context context, String str, String str2, String str3, c cVar) throws IOException {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        String strM11768a = m11768a(str);
        String strM11765a = m11765a(context, str2);
        new C4456c().m11590a(strM11768a, context.getFilesDir().getAbsolutePath(), str2 + C3208a.f5660b, 2, new b(context, str2, cVar, str3, strM11765a));
    }

    /* renamed from: a */
    private String m11764a(Context context) throws Throwable {
        BufferedReader bufferedReader = null;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        if (!file.exists()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                    } catch (IOException e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
                return sb.toString();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e14) {
            e = e14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11770a(Context context, String str, String str2) throws Throwable {
        JSONArray jSONArray;
        PrintWriter printWriter;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
        String strM11764a = m11764a(context);
        PrintWriter printWriter2 = null;
        try {
            try {
                if (TextUtils.isEmpty(strM11764a)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(strM11764a);
                }
                int length = jSONArray.length();
                if (length == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    jSONArray.put(jSONObject);
                } else {
                    int i9 = 0;
                    JSONObject jSONObject2 = null;
                    while (true) {
                        if (i9 >= length) {
                            i9 = -1;
                            break;
                        }
                        jSONObject2 = (JSONObject) jSONArray.opt(i9);
                        if (jSONObject2 != null && jSONObject2.has(str)) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    if (i9 != -1 && jSONObject2 != null) {
                        jSONObject2.put(str, str2);
                        jSONArray.put(i9, jSONObject2);
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str, str2);
                        jSONArray.put(jSONObject3);
                    }
                }
                printWriter = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            printWriter.write(jSONArray.toString());
            printWriter.close();
        } catch (Exception e11) {
            e = e11;
            printWriter2 = printWriter;
            e.printStackTrace();
            if (printWriter2 != null) {
                printWriter2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            printWriter2 = printWriter;
            if (printWriter2 != null) {
                printWriter2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m11777a(Context context, File file, String str) throws Throwable {
        ZipFile zipFile;
        if (file == null || context == null) {
            return false;
        }
        ZipFile zipFile2 = null;
        try {
            try {
                try {
                    zipFile = new ZipFile(file.getAbsoluteFile());
                } catch (IOException e10) {
                    Log.e(f12318a, "Close zipFile failed", e10);
                    return false;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
            } catch (IOException e12) {
                e = e12;
            } catch (IllegalStateException e13) {
                e = e13;
            } catch (NullPointerException e14) {
                e = e14;
            } catch (SecurityException e15) {
                e = e15;
            } catch (ZipException e16) {
                e = e16;
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ZipEntry entry = zipFile.getEntry(str + ".sty");
            if (entry == null) {
                try {
                    zipFile.close();
                    return false;
                } catch (IOException e17) {
                    Log.e(f12318a, "Close zipFile failed", e17);
                    return false;
                }
            }
            boolean zM11780a = m11780a(zipFile.getInputStream(entry), new FileOutputStream(new File(m11765a(context, str))));
            file.delete();
            try {
                zipFile.close();
                return zM11780a;
            } catch (IOException e18) {
                Log.e(f12318a, "Close zipFile failed", e18);
                return zM11780a;
            }
        } catch (FileNotFoundException e19) {
            e = e19;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file FileNotFoundException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (IOException e20) {
            e = e20;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file IOException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (IllegalStateException e21) {
            e = e21;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file IllegalStateException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (NullPointerException e22) {
            e = e22;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file NullPointerException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (SecurityException e23) {
            e = e23;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file SecurityException", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return false;
        } catch (ZipException e24) {
            e = e24;
            zipFile2 = zipFile;
            Log.e(f12318a, "unzip style file ZipException", e);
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
        } catch (Throwable th2) {
            th = th2;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e25) {
                    Log.e(f12318a, "Close zipFile failed", e25);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private boolean m11780a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException, NullPointerException {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i9 = inputStream.read(bArr);
                if (i9 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i9);
            } finally {
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e10) {
            Log.e(f12318a, "Close InputStream error", e10);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e11) {
            Log.e(f12318a, "Close OutputStream error", e11);
            return true;
        }
    }
}
