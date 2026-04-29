package cn.com.chinatelecom.account.api.p037c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import cn.com.chinatelecom.account.api.p038d.C2733a;
import cn.com.chinatelecom.account.api.p038d.C2734b;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2725b extends AbstractC2729f {

    /* renamed from: b */
    private static final String f2395b = "b";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0390 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0297 A[Catch: IOException -> 0x019b, PHI: r10 r13
  0x0297: PHI (r10v8 java.io.BufferedReader) = (r10v5 java.io.BufferedReader), (r10v6 java.io.BufferedReader), (r10v9 java.io.BufferedReader) binds: [B:77:0x0295, B:85:0x0314, B:90:0x0389] A[DONT_GENERATE, DONT_INLINE]
  0x0297: PHI (r13v15 ??) = (r13v12 ??), (r13v13 ??), (r13v16 ??) binds: [B:77:0x0295, B:85:0x0314, B:90:0x0389] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #13 {IOException -> 0x019b, blocks: (B:59:0x0197, B:63:0x01a0, B:68:0x0215, B:70:0x021a, B:76:0x0292, B:78:0x0297, B:84:0x0311, B:89:0x0386), top: B:107:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0399 A[Catch: IOException -> 0x0394, TRY_LEAVE, TryCatch #0 {IOException -> 0x0394, blocks: (B:94:0x0390, B:98:0x0399), top: B:102:0x0390 }] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2731h m2437a(String str, String str2, int i9, C2730g c2730g) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        IOException iOException;
        UnknownHostException unknownHostException;
        SocketTimeoutException socketTimeoutException;
        Throwable th2;
        InputStream inputStream;
        C2731h c2731h = new C2731h();
        BufferedReader bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    HttpURLConnection httpURLConnectionM2452b = m2452b(str, str2, i9, c2730g);
                    int responseCode = httpURLConnectionM2452b.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream3 = httpURLConnectionM2452b.getInputStream();
                        try {
                            StringBuilder sb = new StringBuilder();
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream3));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb.append(line);
                                    sb.append("\n");
                                } catch (SocketTimeoutException e10) {
                                    socketTimeoutException = e10;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2731h.f2431b = C2742j.m2570b(80005, C2716d.m2397a(C2742j.f2491f) + "-" + c2730g.f2410c + "-" + socketTimeoutException.getMessage());
                                    C2712a.m2382a(f2395b, "SocketTimeoutException-" + c2730g.f2410c + "-" + socketTimeoutException.getMessage(), socketTimeoutException);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("SocketTimeoutException ：");
                                    sb2.append(socketTimeoutException.getMessage());
                                    C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb2.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                        str2.close();
                                    }
                                    return c2731h;
                                } catch (UnknownHostException e11) {
                                    unknownHostException = e11;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2731h.f2431b = C2742j.m2570b(80006, C2716d.m2397a(C2742j.f2492g) + "-" + c2730g.f2410c + "-" + unknownHostException.getMessage());
                                    C2712a.m2382a(f2395b, "UnknownHostException-" + c2730g.f2410c + "-" + unknownHostException.getMessage(), unknownHostException);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("UnknownHostException ：");
                                    sb3.append(unknownHostException.getMessage());
                                    C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb3.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c2731h;
                                } catch (IOException e12) {
                                    iOException = e12;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2731h.f2431b = C2742j.m2570b(80007, C2716d.m2397a(C2742j.f2493h) + "-" + c2730g.f2410c + "-" + iOException.getMessage());
                                    C2712a.m2382a(f2395b, "IOException-" + c2730g.f2410c + "-" + iOException.getMessage(), iOException);
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("IOException ：");
                                    sb4.append(iOException.getMessage());
                                    C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb4.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c2731h;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream2 = inputStream3;
                                    try {
                                        c2731h.f2431b = C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "-" + c2730g.f2410c + "-" + th.getMessage());
                                        C2712a.m2382a(f2395b, "Throwable-" + c2730g.f2410c + "-" + th.getMessage(), th);
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append("Throwable ：");
                                        sb5.append(th.getMessage());
                                        C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb5.toString());
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        return c2731h;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                    }
                                }
                            }
                            c2731h.f2430a = 0;
                            String string = sb.toString();
                            if (!TextUtils.isEmpty(string)) {
                                JSONObject jSONObject = new JSONObject(string);
                                c2731h.f2431b = jSONObject;
                                C2738f.m2533a(c2730g.f2411d, jSONObject, null);
                            }
                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, null);
                            C2727d c2727dM2478a = C2733a.m2478a(this.f2407a, httpURLConnectionM2452b, true);
                            if (c2727dM2478a != null) {
                                c2731h.f2432c = c2727dM2478a.f2401a;
                                c2731h.f2433d = c2727dM2478a.f2405e;
                                C2738f.m2530a(c2730g.f2411d).m2528f(c2727dM2478a.f2403c).m2521b(C2739g.m2550f(this.f2407a));
                            }
                            bufferedReader3 = bufferedReader;
                            inputStream = inputStream3;
                        } catch (SocketTimeoutException e13) {
                            socketTimeoutException = e13;
                            str2 = inputStream3;
                        } catch (UnknownHostException e14) {
                            unknownHostException = e14;
                            str2 = inputStream3;
                        } catch (IOException e15) {
                            iOException = e15;
                            str2 = inputStream3;
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = null;
                        }
                    } else {
                        if (responseCode == 302) {
                            int i10 = c2730g.f2409b;
                            if (i10 < 10) {
                                c2730g.f2409b = i10 + 1;
                                c2730g.f2413f = false;
                                String headerField = httpURLConnectionM2452b.getHeaderField("Location");
                                C2727d c2727dM2479a = C2733a.m2479a(httpURLConnectionM2452b);
                                C2738f.m2530a(c2730g.f2411d).m2528f(c2727dM2479a.f2403c).m2521b(C2739g.m2550f(this.f2407a));
                                int i11 = (TextUtils.isEmpty(c2727dM2479a.f2404d) || c2727dM2479a.f2404d.equals("0")) ? 0 : 1;
                                C2712a.m2381a(f2395b, " method : " + i11);
                                return mo2438a(headerField, null, i11, c2730g, false);
                            }
                            JSONObject jSONObjectM2570b = C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "-Redirect more than 10 times");
                            c2731h.f2431b = jSONObjectM2570b;
                            C2738f.m2533a(c2730g.f2411d, jSONObjectM2570b, "Redirect more than 10 times");
                        } else {
                            c2731h.f2431b = C2742j.m2570b(80002, C2716d.m2397a(C2742j.f2488c) + "-" + c2730g.f2410c + "-code : " + responseCode);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(" Http response code :");
                            sb6.append(responseCode);
                            String string2 = sb6.toString();
                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, string2);
                            C2712a.m2381a(f2395b, string2);
                        }
                        inputStream = null;
                    }
                    if (bufferedReader3 != null) {
                        bufferedReader3.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                        return c2731h;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    bufferedReader = bufferedReader2;
                    inputStream2 = str2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            throw th2;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th2;
                    }
                    inputStream2.close();
                    throw th2;
                }
            } catch (SocketTimeoutException e17) {
                socketTimeoutException = e17;
                str2 = 0;
            } catch (UnknownHostException e18) {
                unknownHostException = e18;
                str2 = 0;
            } catch (IOException e19) {
                iOException = e19;
                str2 = 0;
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
        } catch (IOException e20) {
            e20.printStackTrace();
        }
        return c2731h;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02e3 A[Catch: IOException -> 0x023c, TRY_ENTER, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e8 A[Catch: IOException -> 0x023c, PHI: r3
  0x02e8: PHI (r3v5 java.io.InputStream) = (r3v3 java.io.InputStream), (r3v4 java.io.InputStream), (r3v6 java.io.InputStream) binds: [B:143:0x02e6, B:153:0x0368, B:186:0x0497] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0365 A[Catch: IOException -> 0x023c, TRY_ENTER, TRY_LEAVE, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03f7 A[Catch: all -> 0x0378, TryCatch #10 {all -> 0x0378, blocks: (B:156:0x036e, B:159:0x0374, B:162:0x037e, B:163:0x03eb, B:165:0x03f7, B:168:0x03fe, B:167:0x03fb), top: B:203:0x036e }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03fb A[Catch: all -> 0x0378, TryCatch #10 {all -> 0x0378, blocks: (B:156:0x036e, B:159:0x0374, B:162:0x037e, B:163:0x03eb, B:165:0x03f7, B:168:0x03fe, B:167:0x03fb), top: B:203:0x036e }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x040a A[Catch: all -> 0x0406, TRY_LEAVE, TryCatch #18 {all -> 0x0406, blocks: (B:170:0x0402, B:173:0x040a), top: B:208:0x0402 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x040f A[Catch: IOException -> 0x023c, TRY_ENTER, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0414 A[Catch: IOException -> 0x023c, TRY_LEAVE, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0494 A[Catch: IOException -> 0x023c, TRY_ENTER, TRY_LEAVE, TryCatch #14 {IOException -> 0x023c, blocks: (B:175:0x040f, B:177:0x0414, B:117:0x0238, B:121:0x0240, B:142:0x02e3, B:144:0x02e8, B:152:0x0365, B:185:0x0494), top: B:207:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04a6 A[Catch: IOException -> 0x04a2, TRY_LEAVE, TryCatch #28 {IOException -> 0x04a2, blocks: (B:190:0x049e, B:194:0x04a6), top: B:213:0x049e }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x036e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0402 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x049e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2731h m2439b(String str, String str2, int i9, C2730g c2730g, boolean z9) throws Throwable {
        InputStream inputStream;
        boolean zM2451a;
        String str3;
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream2;
        String str4;
        String strReplace;
        BufferedReader bufferedReader2;
        Context context;
        long jCurrentTimeMillis;
        C2731h c2731h = new C2731h();
        BufferedReader bufferedReader3 = null;
        bufferedReader = null;
        bufferedReader = null;
        bufferedReader = null;
        InputStream inputStream3 = null;
        BufferedReader bufferedReader4 = null;
        BufferedReader bufferedReader5 = null;
        BufferedReader bufferedReader6 = null;
        try {
            try {
                try {
                    boolean zM2547c = C2739g.m2547c(this.f2407a);
                    zM2451a = m2451a(c2730g.f2413f, c2730g.f2414g);
                    if (zM2451a) {
                        try {
                            try {
                                str4 = str;
                            } catch (UnknownHostException e10) {
                                e = e10;
                                str4 = str;
                            }
                            try {
                                strReplace = str4.replace(c2730g.f2415h, c2730g.f2414g);
                            } catch (UnknownHostException e11) {
                                e = e11;
                                str3 = str4;
                                bufferedReader = null;
                                if (!z9) {
                                }
                                if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                }
                                c2731h.f2433d = true;
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                return c2731h;
                            }
                        } catch (SocketTimeoutException e12) {
                            e = e12;
                            inputStream = null;
                            if (!c2730g.f2412e && zM2451a) {
                                c2731h.f2433d = false;
                            }
                            c2731h.f2431b = C2742j.m2570b(80005, C2716d.m2397a(C2742j.f2491f) + "-" + c2730g.f2410c + "-" + e.getMessage());
                            StringBuilder sb = new StringBuilder();
                            sb.append("SocketTimeoutException : ");
                            sb.append(e.getMessage());
                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb.toString());
                            C2712a.m2382a(f2395b, "STE_" + c2730g.f2410c + "_" + e.getMessage(), e);
                            if (bufferedReader4 != null) {
                                bufferedReader4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c2731h;
                        } catch (IOException e13) {
                            e = e13;
                            inputStream = null;
                            if (!c2730g.f2412e && zM2451a) {
                                c2731h.f2433d = false;
                            }
                            c2731h.f2431b = C2742j.m2570b(80007, C2716d.m2397a(C2742j.f2493h) + "-" + c2730g.f2410c + "-" + e.getMessage());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("IOException : ");
                            sb2.append(e.getMessage());
                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb2.toString());
                            C2712a.m2382a(f2395b, "IOException-" + c2730g.f2410c + "-" + e.getMessage(), e);
                            if (bufferedReader5 != null) {
                                bufferedReader5.close();
                            }
                            if (inputStream != null) {
                            }
                            return c2731h;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                            if (!c2730g.f2412e && zM2451a) {
                                c2731h.f2433d = false;
                            }
                            c2731h.f2431b = C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "-" + c2730g.f2410c + "-" + th.getMessage());
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Throwable : ");
                            sb3.append(th.getMessage());
                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb3.toString());
                            C2712a.m2382a(f2395b, "Throwable-" + c2730g.f2410c + "-" + th.getMessage(), th);
                            if (bufferedReader6 != null) {
                                bufferedReader6.close();
                            }
                            if (inputStream != null) {
                            }
                            return c2731h;
                        }
                    } else {
                        strReplace = str;
                    }
                    try {
                        try {
                            if (c2730g.f2409b > 0 && !zM2547c) {
                                try {
                                    if (!m2449a()) {
                                        AbstractC2729f.m2447a(this.f2407a, strReplace);
                                    }
                                } catch (UnknownHostException e14) {
                                    e = e14;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                    if (!z9) {
                                    }
                                    if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                    }
                                    c2731h.f2433d = true;
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    return c2731h;
                                }
                            }
                            HttpsURLConnection httpsURLConnectionM2453c = m2453c(strReplace, str2, i9, c2730g);
                            int responseCode = httpsURLConnectionM2453c.getResponseCode();
                            if (responseCode == 200) {
                                inputStream = httpsURLConnectionM2453c.getInputStream();
                                try {
                                    StringBuilder sb4 = new StringBuilder();
                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                    while (true) {
                                        try {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            sb4.append(line);
                                            sb4.append("\n");
                                        } catch (SocketTimeoutException e15) {
                                            e = e15;
                                            bufferedReader4 = bufferedReader;
                                            if (!c2730g.f2412e) {
                                                c2731h.f2433d = false;
                                            }
                                            c2731h.f2431b = C2742j.m2570b(80005, C2716d.m2397a(C2742j.f2491f) + "-" + c2730g.f2410c + "-" + e.getMessage());
                                            StringBuilder sb5 = new StringBuilder();
                                            sb5.append("SocketTimeoutException : ");
                                            sb5.append(e.getMessage());
                                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb5.toString());
                                            C2712a.m2382a(f2395b, "STE_" + c2730g.f2410c + "_" + e.getMessage(), e);
                                            if (bufferedReader4 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2731h;
                                        } catch (UnknownHostException e16) {
                                            e = e16;
                                            str3 = strReplace;
                                            inputStream3 = inputStream;
                                            if (!z9) {
                                            }
                                            if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                            }
                                            c2731h.f2433d = true;
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            return c2731h;
                                        } catch (IOException e17) {
                                            e = e17;
                                            bufferedReader5 = bufferedReader;
                                            if (!c2730g.f2412e) {
                                                c2731h.f2433d = false;
                                            }
                                            c2731h.f2431b = C2742j.m2570b(80007, C2716d.m2397a(C2742j.f2493h) + "-" + c2730g.f2410c + "-" + e.getMessage());
                                            StringBuilder sb22 = new StringBuilder();
                                            sb22.append("IOException : ");
                                            sb22.append(e.getMessage());
                                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb22.toString());
                                            C2712a.m2382a(f2395b, "IOException-" + c2730g.f2410c + "-" + e.getMessage(), e);
                                            if (bufferedReader5 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2731h;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedReader6 = bufferedReader;
                                            if (!c2730g.f2412e) {
                                                c2731h.f2433d = false;
                                            }
                                            c2731h.f2431b = C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "-" + c2730g.f2410c + "-" + th.getMessage());
                                            StringBuilder sb32 = new StringBuilder();
                                            sb32.append("Throwable : ");
                                            sb32.append(th.getMessage());
                                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb32.toString());
                                            C2712a.m2382a(f2395b, "Throwable-" + c2730g.f2410c + "-" + th.getMessage(), th);
                                            if (bufferedReader6 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2731h;
                                        }
                                    }
                                    c2731h.f2430a = 0;
                                    String string = sb4.toString();
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        c2731h.f2431b = jSONObject;
                                        C2738f.m2533a(c2730g.f2411d, jSONObject, null);
                                    }
                                    C2727d c2727dM2478a = C2733a.m2478a(this.f2407a, httpsURLConnectionM2453c, true);
                                    if (c2727dM2478a != null) {
                                        c2731h.f2432c = c2727dM2478a.f2401a;
                                        C2738f.m2530a(c2730g.f2411d).m2528f(c2727dM2478a.f2403c);
                                    }
                                    if (c2727dM2478a.f2405e && z9) {
                                        if (strReplace.contains(C2716d.m2397a(C2734b.f2443g))) {
                                            c2731h.f2434e = "1";
                                        } else {
                                            c2731h.f2434e = "2";
                                        }
                                        c2731h.f2433d = true;
                                    }
                                    if (!z9) {
                                        if (strReplace.contains(C2716d.m2397a(C2734b.f2442f))) {
                                            context = this.f2407a;
                                            jCurrentTimeMillis = 0;
                                        } else {
                                            C2739g.m2543a(this.f2407a, "2");
                                            context = this.f2407a;
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                        }
                                        C2739g.m2542a(context, jCurrentTimeMillis);
                                    }
                                    bufferedReader2 = bufferedReader;
                                } catch (SocketTimeoutException e18) {
                                    e = e18;
                                } catch (UnknownHostException e19) {
                                    e = e19;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                } catch (IOException e20) {
                                    e = e20;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } else {
                                if (responseCode == 302) {
                                    int i10 = c2730g.f2409b;
                                    try {
                                        if (i10 < 10) {
                                            c2730g.f2409b = i10 + 1;
                                            c2730g.f2413f = false;
                                            String headerField = httpsURLConnectionM2453c.getHeaderField("Location");
                                            C2727d c2727dM2479a = C2733a.m2479a(httpsURLConnectionM2453c);
                                            C2738f.m2530a(c2730g.f2411d).m2528f(c2727dM2479a.f2403c).m2521b(C2739g.m2550f(this.f2407a));
                                            int i11 = (TextUtils.isEmpty(c2727dM2479a.f2404d) || c2727dM2479a.f2404d.equals("0")) ? 0 : 1;
                                            C2712a.m2381a(f2395b, "method : " + i11);
                                            return mo2438a(headerField, null, i11, c2730g, false);
                                        }
                                        JSONObject jSONObjectM2570b = C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "-Redirect more than 10 times");
                                        c2731h.f2431b = jSONObjectM2570b;
                                        C2738f.m2533a(c2730g.f2411d, jSONObjectM2570b, "Redirect more than 10 times");
                                    } catch (UnknownHostException e21) {
                                        e = e21;
                                        bufferedReader = null;
                                        if (!z9) {
                                            try {
                                                if (!c2730g.f2412e && zM2451a) {
                                                    c2731h.f2433d = false;
                                                }
                                                c2731h.f2431b = C2742j.m2570b(80006, C2716d.m2397a(C2742j.f2492g) + "-" + c2730g.f2410c + "-" + e.getMessage());
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append("UnknownHostException : ");
                                                sb6.append(e.getMessage());
                                                C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, sb6.toString());
                                                C2712a.m2382a(f2395b, "UnknownHostException-" + c2730g.f2410c + "-" + e.getMessage(), e);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                inputStream2 = inputStream3;
                                                bufferedReader3 = bufferedReader;
                                                if (bufferedReader3 != null) {
                                                }
                                                if (inputStream2 != null) {
                                                }
                                            }
                                        }
                                        if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                            c2731h.f2434e = "1";
                                        } else {
                                            c2731h.f2434e = "2";
                                        }
                                        c2731h.f2433d = true;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable unused) {
                                                if (bufferedReader != null) {
                                                }
                                                if (inputStream3 != null) {
                                                }
                                                return c2731h;
                                            }
                                        }
                                        if (inputStream3 != null) {
                                            inputStream3.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStream3 != null) {
                                            inputStream3.close();
                                        }
                                        return c2731h;
                                    }
                                } else {
                                    str3 = strReplace;
                                    try {
                                        if (!z9) {
                                            C2739g.m2542a(this.f2407a, 0L);
                                            c2731h.f2431b = C2742j.m2570b(80002, C2716d.m2397a(C2742j.f2488c) + "-" + c2730g.f2410c + "-code : " + responseCode);
                                            StringBuilder sb7 = new StringBuilder();
                                            sb7.append("response code ：");
                                            sb7.append(responseCode);
                                            String string2 = sb7.toString();
                                            C2738f.m2533a(c2730g.f2411d, c2731h.f2431b, string2);
                                            C2712a.m2381a(f2395b, string2);
                                            return c2731h;
                                        }
                                        if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                            c2731h.f2434e = "1";
                                        } else {
                                            c2731h.f2434e = "2";
                                        }
                                        c2731h.f2433d = true;
                                    } catch (UnknownHostException e22) {
                                        e = e22;
                                        bufferedReader = null;
                                        inputStream3 = null;
                                        if (!z9) {
                                        }
                                        if (str3.contains(C2716d.m2397a(C2734b.f2443g))) {
                                        }
                                        c2731h.f2433d = true;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        return c2731h;
                                    }
                                }
                                inputStream = null;
                                bufferedReader2 = null;
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                                return c2731h;
                            }
                        } catch (UnknownHostException e23) {
                            e = e23;
                            str3 = strReplace;
                        }
                    } catch (SocketTimeoutException e24) {
                        e = e24;
                        inputStream = null;
                        bufferedReader4 = null;
                    } catch (IOException e25) {
                        e = e25;
                        inputStream = null;
                        bufferedReader5 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = null;
                        bufferedReader6 = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e26) {
                            e26.printStackTrace();
                            throw th;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th;
                    }
                    inputStream2.close();
                    throw th;
                }
            } catch (SocketTimeoutException e27) {
                e = e27;
                inputStream = null;
                bufferedReader4 = null;
                zM2451a = false;
            } catch (UnknownHostException e28) {
                e = e28;
                str3 = str;
                bufferedReader = null;
                inputStream3 = null;
                zM2451a = false;
            } catch (IOException e29) {
                e = e29;
                inputStream = null;
                bufferedReader5 = null;
                zM2451a = false;
            } catch (Throwable th8) {
                th = th8;
                inputStream = null;
                bufferedReader6 = null;
                zM2451a = false;
            }
        } catch (IOException e30) {
            e30.printStackTrace();
        }
        return c2731h;
    }

    @Override // cn.com.chinatelecom.account.api.p037c.InterfaceC2728e
    /* renamed from: a */
    public C2731h mo2438a(String str, String str2, int i9, C2730g c2730g, boolean z9) {
        return m2450a(str) ? m2439b(str, str2, i9, c2730g, z9) : m2437a(str, str2, i9, c2730g);
    }

    public C2725b(Context context) {
        super(context);
    }
}
