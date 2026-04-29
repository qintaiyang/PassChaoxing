package cn.com.chinatelecom.account.api.p022c;

import android.content.Context;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import cn.com.chinatelecom.account.api.p023d.C2650a;
import cn.com.chinatelecom.account.api.p023d.C2651b;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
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
public final class C2642b extends AbstractC2646f {

    /* renamed from: b */
    private static final String f2153b = "b";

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
    public C2648h m2132a(String str, String str2, int i2, C2647g c2647g) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        IOException iOException;
        UnknownHostException unknownHostException;
        SocketTimeoutException socketTimeoutException;
        Throwable th2;
        InputStream inputStream;
        C2648h c2648h = new C2648h();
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
                    HttpURLConnection httpURLConnectionM2147b = m2147b(str, str2, i2, c2647g);
                    int responseCode = httpURLConnectionM2147b.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream3 = httpURLConnectionM2147b.getInputStream();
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
                                } catch (SocketTimeoutException e2) {
                                    socketTimeoutException = e2;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2648h.f2189b = C2659j.m2265b(80005, C2633d.m2092a(C2659j.f2249f) + "-" + c2647g.f2168c + "-" + socketTimeoutException.getMessage());
                                    C2629a.m2077a(f2153b, "SocketTimeoutException-" + c2647g.f2168c + "-" + socketTimeoutException.getMessage(), socketTimeoutException);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("SocketTimeoutException ：");
                                    sb2.append(socketTimeoutException.getMessage());
                                    C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb2.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                        str2.close();
                                    }
                                    return c2648h;
                                } catch (UnknownHostException e3) {
                                    unknownHostException = e3;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2648h.f2189b = C2659j.m2265b(80006, C2633d.m2092a(C2659j.f2250g) + "-" + c2647g.f2168c + "-" + unknownHostException.getMessage());
                                    C2629a.m2077a(f2153b, "UnknownHostException-" + c2647g.f2168c + "-" + unknownHostException.getMessage(), unknownHostException);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("UnknownHostException ：");
                                    sb3.append(unknownHostException.getMessage());
                                    C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb3.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c2648h;
                                } catch (IOException e4) {
                                    iOException = e4;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c2648h.f2189b = C2659j.m2265b(80007, C2633d.m2092a(C2659j.f2251h) + "-" + c2647g.f2168c + "-" + iOException.getMessage());
                                    C2629a.m2077a(f2153b, "IOException-" + c2647g.f2168c + "-" + iOException.getMessage(), iOException);
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("IOException ：");
                                    sb4.append(iOException.getMessage());
                                    C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb4.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c2648h;
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream2 = inputStream3;
                                    try {
                                        c2648h.f2189b = C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "-" + c2647g.f2168c + "-" + th.getMessage());
                                        C2629a.m2077a(f2153b, "Throwable-" + c2647g.f2168c + "-" + th.getMessage(), th);
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append("Throwable ：");
                                        sb5.append(th.getMessage());
                                        C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb5.toString());
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        return c2648h;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                    }
                                }
                            }
                            c2648h.f2188a = 0;
                            String string = sb.toString();
                            if (!TextUtils.isEmpty(string)) {
                                JSONObject jSONObject = new JSONObject(string);
                                c2648h.f2189b = jSONObject;
                                C2655f.m2228a(c2647g.f2169d, jSONObject, null);
                            }
                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, null);
                            C2644d c2644dM2173a = C2650a.m2173a(this.f2165a, httpURLConnectionM2147b, true);
                            if (c2644dM2173a != null) {
                                c2648h.f2190c = c2644dM2173a.f2159a;
                                c2648h.f2191d = c2644dM2173a.f2163e;
                                C2655f.m2225a(c2647g.f2169d).m2223f(c2644dM2173a.f2161c).m2216b(C2656g.m2245f(this.f2165a));
                            }
                            bufferedReader3 = bufferedReader;
                            inputStream = inputStream3;
                        } catch (SocketTimeoutException e5) {
                            socketTimeoutException = e5;
                            str2 = inputStream3;
                        } catch (UnknownHostException e6) {
                            unknownHostException = e6;
                            str2 = inputStream3;
                        } catch (IOException e7) {
                            iOException = e7;
                            str2 = inputStream3;
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = null;
                        }
                    } else {
                        if (responseCode == 302) {
                            int i3 = c2647g.f2167b;
                            if (i3 < 10) {
                                c2647g.f2167b = i3 + 1;
                                c2647g.f2171f = false;
                                String headerField = httpURLConnectionM2147b.getHeaderField(HttpConstant.LOCATION);
                                C2644d c2644dM2174a = C2650a.m2174a(httpURLConnectionM2147b);
                                C2655f.m2225a(c2647g.f2169d).m2223f(c2644dM2174a.f2161c).m2216b(C2656g.m2245f(this.f2165a));
                                int i4 = (TextUtils.isEmpty(c2644dM2174a.f2162d) || c2644dM2174a.f2162d.equals("0")) ? 0 : 1;
                                C2629a.m2076a(f2153b, " method : " + i4);
                                return mo2133a(headerField, null, i4, c2647g, false);
                            }
                            JSONObject jSONObjectM2265b = C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "-Redirect more than 10 times");
                            c2648h.f2189b = jSONObjectM2265b;
                            C2655f.m2228a(c2647g.f2169d, jSONObjectM2265b, "Redirect more than 10 times");
                        } else {
                            c2648h.f2189b = C2659j.m2265b(80002, C2633d.m2092a(C2659j.f2246c) + "-" + c2647g.f2168c + "-code : " + responseCode);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(" Http response code :");
                            sb6.append(responseCode);
                            String string2 = sb6.toString();
                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, string2);
                            C2629a.m2076a(f2153b, string2);
                        }
                        inputStream = null;
                    }
                    if (bufferedReader3 != null) {
                        bufferedReader3.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                        return c2648h;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    bufferedReader = bufferedReader2;
                    inputStream2 = str2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                            throw th2;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th2;
                    }
                    inputStream2.close();
                    throw th2;
                }
            } catch (SocketTimeoutException e10) {
                socketTimeoutException = e10;
                str2 = 0;
            } catch (UnknownHostException e11) {
                unknownHostException = e11;
                str2 = 0;
            } catch (IOException e12) {
                iOException = e12;
                str2 = 0;
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return c2648h;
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
    public C2648h m2134b(String str, String str2, int i2, C2647g c2647g, boolean z) throws Throwable {
        InputStream inputStream;
        boolean zM2146a;
        String str3;
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream2;
        String str4;
        String strReplace;
        BufferedReader bufferedReader2;
        Context context;
        long jCurrentTimeMillis;
        C2648h c2648h = new C2648h();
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
                    boolean zM2242c = C2656g.m2242c(this.f2165a);
                    zM2146a = m2146a(c2647g.f2171f, c2647g.f2172g);
                    if (zM2146a) {
                        try {
                            try {
                                str4 = str;
                            } catch (UnknownHostException e2) {
                                e = e2;
                                str4 = str;
                            }
                            try {
                                strReplace = str4.replace(c2647g.f2173h, c2647g.f2172g);
                            } catch (UnknownHostException e3) {
                                e = e3;
                                str3 = str4;
                                bufferedReader = null;
                                if (!z) {
                                }
                                if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                }
                                c2648h.f2191d = true;
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                return c2648h;
                            }
                        } catch (SocketTimeoutException e4) {
                            e = e4;
                            inputStream = null;
                            if (!c2647g.f2170e && zM2146a) {
                                c2648h.f2191d = false;
                            }
                            c2648h.f2189b = C2659j.m2265b(80005, C2633d.m2092a(C2659j.f2249f) + "-" + c2647g.f2168c + "-" + e.getMessage());
                            StringBuilder sb = new StringBuilder();
                            sb.append("SocketTimeoutException : ");
                            sb.append(e.getMessage());
                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb.toString());
                            C2629a.m2077a(f2153b, "STE_" + c2647g.f2168c + "_" + e.getMessage(), e);
                            if (bufferedReader4 != null) {
                                bufferedReader4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c2648h;
                        } catch (IOException e5) {
                            e = e5;
                            inputStream = null;
                            if (!c2647g.f2170e && zM2146a) {
                                c2648h.f2191d = false;
                            }
                            c2648h.f2189b = C2659j.m2265b(80007, C2633d.m2092a(C2659j.f2251h) + "-" + c2647g.f2168c + "-" + e.getMessage());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("IOException : ");
                            sb2.append(e.getMessage());
                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb2.toString());
                            C2629a.m2077a(f2153b, "IOException-" + c2647g.f2168c + "-" + e.getMessage(), e);
                            if (bufferedReader5 != null) {
                                bufferedReader5.close();
                            }
                            if (inputStream != null) {
                            }
                            return c2648h;
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = null;
                            if (!c2647g.f2170e && zM2146a) {
                                c2648h.f2191d = false;
                            }
                            c2648h.f2189b = C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "-" + c2647g.f2168c + "-" + th.getMessage());
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Throwable : ");
                            sb3.append(th.getMessage());
                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb3.toString());
                            C2629a.m2077a(f2153b, "Throwable-" + c2647g.f2168c + "-" + th.getMessage(), th);
                            if (bufferedReader6 != null) {
                                bufferedReader6.close();
                            }
                            if (inputStream != null) {
                            }
                            return c2648h;
                        }
                    } else {
                        strReplace = str;
                    }
                    try {
                        try {
                            if (c2647g.f2167b > 0 && !zM2242c) {
                                try {
                                    if (!m2144a()) {
                                        AbstractC2646f.m2142a(this.f2165a, strReplace);
                                    }
                                } catch (UnknownHostException e6) {
                                    e = e6;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                    if (!z) {
                                    }
                                    if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                    }
                                    c2648h.f2191d = true;
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    return c2648h;
                                }
                            }
                            HttpsURLConnection httpsURLConnectionM2148c = m2148c(strReplace, str2, i2, c2647g);
                            int responseCode = httpsURLConnectionM2148c.getResponseCode();
                            if (responseCode == 200) {
                                inputStream = httpsURLConnectionM2148c.getInputStream();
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
                                        } catch (SocketTimeoutException e7) {
                                            e = e7;
                                            bufferedReader4 = bufferedReader;
                                            if (!c2647g.f2170e) {
                                                c2648h.f2191d = false;
                                            }
                                            c2648h.f2189b = C2659j.m2265b(80005, C2633d.m2092a(C2659j.f2249f) + "-" + c2647g.f2168c + "-" + e.getMessage());
                                            StringBuilder sb5 = new StringBuilder();
                                            sb5.append("SocketTimeoutException : ");
                                            sb5.append(e.getMessage());
                                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb5.toString());
                                            C2629a.m2077a(f2153b, "STE_" + c2647g.f2168c + "_" + e.getMessage(), e);
                                            if (bufferedReader4 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2648h;
                                        } catch (UnknownHostException e8) {
                                            e = e8;
                                            str3 = strReplace;
                                            inputStream3 = inputStream;
                                            if (!z) {
                                            }
                                            if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                            }
                                            c2648h.f2191d = true;
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            return c2648h;
                                        } catch (IOException e10) {
                                            e = e10;
                                            bufferedReader5 = bufferedReader;
                                            if (!c2647g.f2170e) {
                                                c2648h.f2191d = false;
                                            }
                                            c2648h.f2189b = C2659j.m2265b(80007, C2633d.m2092a(C2659j.f2251h) + "-" + c2647g.f2168c + "-" + e.getMessage());
                                            StringBuilder sb22 = new StringBuilder();
                                            sb22.append("IOException : ");
                                            sb22.append(e.getMessage());
                                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb22.toString());
                                            C2629a.m2077a(f2153b, "IOException-" + c2647g.f2168c + "-" + e.getMessage(), e);
                                            if (bufferedReader5 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2648h;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            bufferedReader6 = bufferedReader;
                                            if (!c2647g.f2170e) {
                                                c2648h.f2191d = false;
                                            }
                                            c2648h.f2189b = C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "-" + c2647g.f2168c + "-" + th.getMessage());
                                            StringBuilder sb32 = new StringBuilder();
                                            sb32.append("Throwable : ");
                                            sb32.append(th.getMessage());
                                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb32.toString());
                                            C2629a.m2077a(f2153b, "Throwable-" + c2647g.f2168c + "-" + th.getMessage(), th);
                                            if (bufferedReader6 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c2648h;
                                        }
                                    }
                                    c2648h.f2188a = 0;
                                    String string = sb4.toString();
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        c2648h.f2189b = jSONObject;
                                        C2655f.m2228a(c2647g.f2169d, jSONObject, null);
                                    }
                                    C2644d c2644dM2173a = C2650a.m2173a(this.f2165a, httpsURLConnectionM2148c, true);
                                    if (c2644dM2173a != null) {
                                        c2648h.f2190c = c2644dM2173a.f2159a;
                                        C2655f.m2225a(c2647g.f2169d).m2223f(c2644dM2173a.f2161c);
                                    }
                                    if (c2644dM2173a.f2163e && z) {
                                        if (strReplace.contains(C2633d.m2092a(C2651b.f2201g))) {
                                            c2648h.f2192e = "1";
                                        } else {
                                            c2648h.f2192e = ExifInterface.GPS_MEASUREMENT_2D;
                                        }
                                        c2648h.f2191d = true;
                                    }
                                    if (!z) {
                                        if (strReplace.contains(C2633d.m2092a(C2651b.f2200f))) {
                                            context = this.f2165a;
                                            jCurrentTimeMillis = 0;
                                        } else {
                                            C2656g.m2238a(this.f2165a, ExifInterface.GPS_MEASUREMENT_2D);
                                            context = this.f2165a;
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                        }
                                        C2656g.m2237a(context, jCurrentTimeMillis);
                                    }
                                    bufferedReader2 = bufferedReader;
                                } catch (SocketTimeoutException e11) {
                                    e = e11;
                                } catch (UnknownHostException e12) {
                                    e = e12;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                } catch (IOException e13) {
                                    e = e13;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } else {
                                if (responseCode == 302) {
                                    int i3 = c2647g.f2167b;
                                    try {
                                        if (i3 < 10) {
                                            c2647g.f2167b = i3 + 1;
                                            c2647g.f2171f = false;
                                            String headerField = httpsURLConnectionM2148c.getHeaderField(HttpConstant.LOCATION);
                                            C2644d c2644dM2174a = C2650a.m2174a(httpsURLConnectionM2148c);
                                            C2655f.m2225a(c2647g.f2169d).m2223f(c2644dM2174a.f2161c).m2216b(C2656g.m2245f(this.f2165a));
                                            int i4 = (TextUtils.isEmpty(c2644dM2174a.f2162d) || c2644dM2174a.f2162d.equals("0")) ? 0 : 1;
                                            C2629a.m2076a(f2153b, "method : " + i4);
                                            return mo2133a(headerField, null, i4, c2647g, false);
                                        }
                                        JSONObject jSONObjectM2265b = C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "-Redirect more than 10 times");
                                        c2648h.f2189b = jSONObjectM2265b;
                                        C2655f.m2228a(c2647g.f2169d, jSONObjectM2265b, "Redirect more than 10 times");
                                    } catch (UnknownHostException e14) {
                                        e = e14;
                                        bufferedReader = null;
                                        if (!z) {
                                            try {
                                                if (!c2647g.f2170e && zM2146a) {
                                                    c2648h.f2191d = false;
                                                }
                                                c2648h.f2189b = C2659j.m2265b(80006, C2633d.m2092a(C2659j.f2250g) + "-" + c2647g.f2168c + "-" + e.getMessage());
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append("UnknownHostException : ");
                                                sb6.append(e.getMessage());
                                                C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, sb6.toString());
                                                C2629a.m2077a(f2153b, "UnknownHostException-" + c2647g.f2168c + "-" + e.getMessage(), e);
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
                                        if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                            c2648h.f2192e = "1";
                                        } else {
                                            c2648h.f2192e = ExifInterface.GPS_MEASUREMENT_2D;
                                        }
                                        c2648h.f2191d = true;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable unused) {
                                                if (bufferedReader != null) {
                                                }
                                                if (inputStream3 != null) {
                                                }
                                                return c2648h;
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
                                        return c2648h;
                                    }
                                } else {
                                    str3 = strReplace;
                                    try {
                                        if (!z) {
                                            C2656g.m2237a(this.f2165a, 0L);
                                            c2648h.f2189b = C2659j.m2265b(80002, C2633d.m2092a(C2659j.f2246c) + "-" + c2647g.f2168c + "-code : " + responseCode);
                                            StringBuilder sb7 = new StringBuilder();
                                            sb7.append("response code ：");
                                            sb7.append(responseCode);
                                            String string2 = sb7.toString();
                                            C2655f.m2228a(c2647g.f2169d, c2648h.f2189b, string2);
                                            C2629a.m2076a(f2153b, string2);
                                            return c2648h;
                                        }
                                        if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                            c2648h.f2192e = "1";
                                        } else {
                                            c2648h.f2192e = ExifInterface.GPS_MEASUREMENT_2D;
                                        }
                                        c2648h.f2191d = true;
                                    } catch (UnknownHostException e15) {
                                        e = e15;
                                        bufferedReader = null;
                                        inputStream3 = null;
                                        if (!z) {
                                        }
                                        if (str3.contains(C2633d.m2092a(C2651b.f2201g))) {
                                        }
                                        c2648h.f2191d = true;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        return c2648h;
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
                                return c2648h;
                            }
                        } catch (UnknownHostException e16) {
                            e = e16;
                            str3 = strReplace;
                        }
                    } catch (SocketTimeoutException e17) {
                        e = e17;
                        inputStream = null;
                        bufferedReader4 = null;
                    } catch (IOException e18) {
                        e = e18;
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
                        } catch (IOException e19) {
                            e19.printStackTrace();
                            throw th;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th;
                    }
                    inputStream2.close();
                    throw th;
                }
            } catch (SocketTimeoutException e20) {
                e = e20;
                inputStream = null;
                bufferedReader4 = null;
                zM2146a = false;
            } catch (UnknownHostException e21) {
                e = e21;
                str3 = str;
                bufferedReader = null;
                inputStream3 = null;
                zM2146a = false;
            } catch (IOException e22) {
                e = e22;
                inputStream = null;
                bufferedReader5 = null;
                zM2146a = false;
            } catch (Throwable th8) {
                th = th8;
                inputStream = null;
                bufferedReader6 = null;
                zM2146a = false;
            }
        } catch (IOException e23) {
            e23.printStackTrace();
        }
        return c2648h;
    }

    @Override // cn.com.chinatelecom.account.api.p022c.InterfaceC2645e
    /* renamed from: a */
    public C2648h mo2133a(String str, String str2, int i2, C2647g c2647g, boolean z) {
        return m2145a(str) ? m2134b(str, str2, i2, c2647g, z) : m2132a(str, str2, i2, c2647g);
    }

    public C2642b(Context context) {
        super(context);
    }
}
