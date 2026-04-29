package cn.com.chinatelecom.account.api.p070c;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import cn.com.chinatelecom.account.api.p071d.C3246a;
import cn.com.chinatelecom.account.api.p071d.C3247b;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import com.xiaomi.mipush.sdk.Constants;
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
public final class C3238b extends AbstractC3242f {

    /* renamed from: b */
    private static final String f4096b = "b";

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
    public C3244h m5728a(String str, String str2, int i11, C3243g c3243g) throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        IOException iOException;
        UnknownHostException unknownHostException;
        SocketTimeoutException socketTimeoutException;
        Throwable th3;
        InputStream inputStream;
        C3244h c3244h = new C3244h();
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
                    HttpURLConnection httpURLConnectionM5743b = m5743b(str, str2, i11, c3243g);
                    int responseCode = httpURLConnectionM5743b.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream3 = httpURLConnectionM5743b.getInputStream();
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream3));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    sb2.append(line);
                                    sb2.append("\n");
                                } catch (SocketTimeoutException e11) {
                                    socketTimeoutException = e11;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c3244h.f4132b = C3255j.m5861b(80005, C3229d.m5688a(C3255j.f4192f) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage());
                                    C3225a.m5673a(f4096b, "SocketTimeoutException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + socketTimeoutException.getMessage(), socketTimeoutException);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("SocketTimeoutException ：");
                                    sb3.append(socketTimeoutException.getMessage());
                                    C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb3.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                        str2.close();
                                    }
                                    return c3244h;
                                } catch (UnknownHostException e12) {
                                    unknownHostException = e12;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c3244h.f4132b = C3255j.m5861b(80006, C3229d.m5688a(C3255j.f4193g) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage());
                                    C3225a.m5673a(f4096b, "UnknownHostException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + unknownHostException.getMessage(), unknownHostException);
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("UnknownHostException ：");
                                    sb4.append(unknownHostException.getMessage());
                                    C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb4.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c3244h;
                                } catch (IOException e13) {
                                    iOException = e13;
                                    bufferedReader2 = bufferedReader;
                                    str2 = inputStream3;
                                    c3244h.f4132b = C3255j.m5861b(80007, C3229d.m5688a(C3255j.f4194h) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage());
                                    C3225a.m5673a(f4096b, "IOException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iOException.getMessage(), iOException);
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("IOException ：");
                                    sb5.append(iOException.getMessage());
                                    C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb5.toString());
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    if (str2 != 0) {
                                    }
                                    return c3244h;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    inputStream2 = inputStream3;
                                    try {
                                        c3244h.f4132b = C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage());
                                        C3225a.m5673a(f4096b, "Throwable-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th2.getMessage(), th2);
                                        StringBuilder sb6 = new StringBuilder();
                                        sb6.append("Throwable ：");
                                        sb6.append(th2.getMessage());
                                        C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb6.toString());
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStream2 != null) {
                                            inputStream2.close();
                                        }
                                        return c3244h;
                                    } catch (Throwable th5) {
                                        th3 = th5;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream2 != null) {
                                        }
                                    }
                                }
                            }
                            c3244h.f4131a = 0;
                            String string = sb2.toString();
                            if (!TextUtils.isEmpty(string)) {
                                JSONObject jSONObject = new JSONObject(string);
                                c3244h.f4132b = jSONObject;
                                C3251f.m5824a(c3243g.f4112d, jSONObject, null);
                            }
                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, null);
                            C3240d c3240dM5769a = C3246a.m5769a(this.f4108a, httpURLConnectionM5743b, true);
                            if (c3240dM5769a != null) {
                                c3244h.f4133c = c3240dM5769a.f4102a;
                                c3244h.f4134d = c3240dM5769a.f4106e;
                                C3251f.m5821a(c3243g.f4112d).m5819f(c3240dM5769a.f4104c).m5812b(C3252g.m5841f(this.f4108a));
                            }
                            bufferedReader3 = bufferedReader;
                            inputStream = inputStream3;
                        } catch (SocketTimeoutException e14) {
                            socketTimeoutException = e14;
                            str2 = inputStream3;
                        } catch (UnknownHostException e15) {
                            unknownHostException = e15;
                            str2 = inputStream3;
                        } catch (IOException e16) {
                            iOException = e16;
                            str2 = inputStream3;
                        } catch (Throwable th6) {
                            th2 = th6;
                            bufferedReader = null;
                        }
                    } else {
                        if (responseCode == 302) {
                            int i12 = c3243g.f4110b;
                            if (i12 < 10) {
                                c3243g.f4110b = i12 + 1;
                                c3243g.f4114f = false;
                                String headerField = httpURLConnectionM5743b.getHeaderField("Location");
                                C3240d c3240dM5770a = C3246a.m5770a(httpURLConnectionM5743b);
                                C3251f.m5821a(c3243g.f4112d).m5819f(c3240dM5770a.f4104c).m5812b(C3252g.m5841f(this.f4108a));
                                int i13 = (TextUtils.isEmpty(c3240dM5770a.f4105d) || c3240dM5770a.f4105d.equals("0")) ? 0 : 1;
                                C3225a.m5672a(f4096b, " method : " + i13);
                                return mo5729a(headerField, null, i13, c3243g, false);
                            }
                            JSONObject jSONObjectM5861b = C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + "-Redirect more than 10 times");
                            c3244h.f4132b = jSONObjectM5861b;
                            C3251f.m5824a(c3243g.f4112d, jSONObjectM5861b, "Redirect more than 10 times");
                        } else {
                            c3244h.f4132b = C3255j.m5861b(80002, C3229d.m5688a(C3255j.f4189c) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + "-code : " + responseCode);
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(" Http response code :");
                            sb7.append(responseCode);
                            String string2 = sb7.toString();
                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, string2);
                            C3225a.m5672a(f4096b, string2);
                        }
                        inputStream = null;
                    }
                    if (bufferedReader3 != null) {
                        bufferedReader3.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                        return c3244h;
                    }
                } catch (Throwable th7) {
                    th3 = th7;
                    bufferedReader = bufferedReader2;
                    inputStream2 = str2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th3;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th3;
                    }
                    inputStream2.close();
                    throw th3;
                }
            } catch (SocketTimeoutException e18) {
                socketTimeoutException = e18;
                str2 = 0;
            } catch (UnknownHostException e19) {
                unknownHostException = e19;
                str2 = 0;
            } catch (IOException e21) {
                iOException = e21;
                str2 = 0;
            } catch (Throwable th8) {
                th2 = th8;
                bufferedReader = null;
            }
        } catch (IOException e22) {
            e22.printStackTrace();
        }
        return c3244h;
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
    public C3244h m5730b(String str, String str2, int i11, C3243g c3243g, boolean z11) throws Throwable {
        InputStream inputStream;
        boolean zM5742a;
        String str3;
        BufferedReader bufferedReader;
        Throwable th2;
        InputStream inputStream2;
        String str4;
        String strReplace;
        BufferedReader bufferedReader2;
        Context context;
        long jCurrentTimeMillis;
        C3244h c3244h = new C3244h();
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
                    boolean zM5838c = C3252g.m5838c(this.f4108a);
                    zM5742a = m5742a(c3243g.f4114f, c3243g.f4115g);
                    if (zM5742a) {
                        try {
                            try {
                                str4 = str;
                            } catch (UnknownHostException e11) {
                                e = e11;
                                str4 = str;
                            }
                            try {
                                strReplace = str4.replace(c3243g.f4116h, c3243g.f4115g);
                            } catch (UnknownHostException e12) {
                                e = e12;
                                str3 = str4;
                                bufferedReader = null;
                                if (!z11) {
                                }
                                if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                }
                                c3244h.f4134d = true;
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                if (inputStream3 != null) {
                                }
                                return c3244h;
                            }
                        } catch (SocketTimeoutException e13) {
                            e = e13;
                            inputStream = null;
                            if (!c3243g.f4113e && zM5742a) {
                                c3244h.f4134d = false;
                            }
                            c3244h.f4132b = C3255j.m5861b(80005, C3229d.m5688a(C3255j.f4192f) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage());
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("SocketTimeoutException : ");
                            sb2.append(e.getMessage());
                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb2.toString());
                            C3225a.m5673a(f4096b, "STE_" + c3243g.f4111c + "_" + e.getMessage(), e);
                            if (bufferedReader4 != null) {
                                bufferedReader4.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c3244h;
                        } catch (IOException e14) {
                            e = e14;
                            inputStream = null;
                            if (!c3243g.f4113e && zM5742a) {
                                c3244h.f4134d = false;
                            }
                            c3244h.f4132b = C3255j.m5861b(80007, C3229d.m5688a(C3255j.f4194h) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage());
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("IOException : ");
                            sb3.append(e.getMessage());
                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb3.toString());
                            C3225a.m5673a(f4096b, "IOException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage(), e);
                            if (bufferedReader5 != null) {
                                bufferedReader5.close();
                            }
                            if (inputStream != null) {
                            }
                            return c3244h;
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                            if (!c3243g.f4113e && zM5742a) {
                                c3244h.f4134d = false;
                            }
                            c3244h.f4132b = C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th.getMessage());
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("Throwable : ");
                            sb4.append(th.getMessage());
                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb4.toString());
                            C3225a.m5673a(f4096b, "Throwable-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th.getMessage(), th);
                            if (bufferedReader6 != null) {
                                bufferedReader6.close();
                            }
                            if (inputStream != null) {
                            }
                            return c3244h;
                        }
                    } else {
                        strReplace = str;
                    }
                    try {
                        try {
                            if (c3243g.f4110b > 0 && !zM5838c) {
                                try {
                                    if (!m5740a()) {
                                        AbstractC3242f.m5738a(this.f4108a, strReplace);
                                    }
                                } catch (UnknownHostException e15) {
                                    e = e15;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                    if (!z11) {
                                    }
                                    if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                    }
                                    c3244h.f4134d = true;
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                    return c3244h;
                                }
                            }
                            HttpsURLConnection httpsURLConnectionM5744c = m5744c(strReplace, str2, i11, c3243g);
                            int responseCode = httpsURLConnectionM5744c.getResponseCode();
                            if (responseCode == 200) {
                                inputStream = httpsURLConnectionM5744c.getInputStream();
                                try {
                                    StringBuilder sb5 = new StringBuilder();
                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                    while (true) {
                                        try {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            sb5.append(line);
                                            sb5.append("\n");
                                        } catch (SocketTimeoutException e16) {
                                            e = e16;
                                            bufferedReader4 = bufferedReader;
                                            if (!c3243g.f4113e) {
                                                c3244h.f4134d = false;
                                            }
                                            c3244h.f4132b = C3255j.m5861b(80005, C3229d.m5688a(C3255j.f4192f) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage());
                                            StringBuilder sb22 = new StringBuilder();
                                            sb22.append("SocketTimeoutException : ");
                                            sb22.append(e.getMessage());
                                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb22.toString());
                                            C3225a.m5673a(f4096b, "STE_" + c3243g.f4111c + "_" + e.getMessage(), e);
                                            if (bufferedReader4 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c3244h;
                                        } catch (UnknownHostException e17) {
                                            e = e17;
                                            str3 = strReplace;
                                            inputStream3 = inputStream;
                                            if (!z11) {
                                            }
                                            if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                            }
                                            c3244h.f4134d = true;
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            if (bufferedReader != null) {
                                            }
                                            if (inputStream3 != null) {
                                            }
                                            return c3244h;
                                        } catch (IOException e18) {
                                            e = e18;
                                            bufferedReader5 = bufferedReader;
                                            if (!c3243g.f4113e) {
                                                c3244h.f4134d = false;
                                            }
                                            c3244h.f4132b = C3255j.m5861b(80007, C3229d.m5688a(C3255j.f4194h) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage());
                                            StringBuilder sb32 = new StringBuilder();
                                            sb32.append("IOException : ");
                                            sb32.append(e.getMessage());
                                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb32.toString());
                                            C3225a.m5673a(f4096b, "IOException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage(), e);
                                            if (bufferedReader5 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c3244h;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedReader6 = bufferedReader;
                                            if (!c3243g.f4113e) {
                                                c3244h.f4134d = false;
                                            }
                                            c3244h.f4132b = C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th.getMessage());
                                            StringBuilder sb42 = new StringBuilder();
                                            sb42.append("Throwable : ");
                                            sb42.append(th.getMessage());
                                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb42.toString());
                                            C3225a.m5673a(f4096b, "Throwable-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + th.getMessage(), th);
                                            if (bufferedReader6 != null) {
                                            }
                                            if (inputStream != null) {
                                            }
                                            return c3244h;
                                        }
                                    }
                                    c3244h.f4131a = 0;
                                    String string = sb5.toString();
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        c3244h.f4132b = jSONObject;
                                        C3251f.m5824a(c3243g.f4112d, jSONObject, null);
                                    }
                                    C3240d c3240dM5769a = C3246a.m5769a(this.f4108a, httpsURLConnectionM5744c, true);
                                    if (c3240dM5769a != null) {
                                        c3244h.f4133c = c3240dM5769a.f4102a;
                                        C3251f.m5821a(c3243g.f4112d).m5819f(c3240dM5769a.f4104c);
                                    }
                                    if (c3240dM5769a.f4106e && z11) {
                                        if (strReplace.contains(C3229d.m5688a(C3247b.f4144g))) {
                                            c3244h.f4135e = "1";
                                        } else {
                                            c3244h.f4135e = "2";
                                        }
                                        c3244h.f4134d = true;
                                    }
                                    if (!z11) {
                                        if (strReplace.contains(C3229d.m5688a(C3247b.f4143f))) {
                                            context = this.f4108a;
                                            jCurrentTimeMillis = 0;
                                        } else {
                                            C3252g.m5834a(this.f4108a, "2");
                                            context = this.f4108a;
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                        }
                                        C3252g.m5833a(context, jCurrentTimeMillis);
                                    }
                                    bufferedReader2 = bufferedReader;
                                } catch (SocketTimeoutException e19) {
                                    e = e19;
                                } catch (UnknownHostException e21) {
                                    e = e21;
                                    str3 = strReplace;
                                    bufferedReader = null;
                                } catch (IOException e22) {
                                    e = e22;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                if (responseCode == 302) {
                                    int i12 = c3243g.f4110b;
                                    try {
                                        if (i12 < 10) {
                                            c3243g.f4110b = i12 + 1;
                                            c3243g.f4114f = false;
                                            String headerField = httpsURLConnectionM5744c.getHeaderField("Location");
                                            C3240d c3240dM5770a = C3246a.m5770a(httpsURLConnectionM5744c);
                                            C3251f.m5821a(c3243g.f4112d).m5819f(c3240dM5770a.f4104c).m5812b(C3252g.m5841f(this.f4108a));
                                            int i13 = (TextUtils.isEmpty(c3240dM5770a.f4105d) || c3240dM5770a.f4105d.equals("0")) ? 0 : 1;
                                            C3225a.m5672a(f4096b, "method : " + i13);
                                            return mo5729a(headerField, null, i13, c3243g, false);
                                        }
                                        JSONObject jSONObjectM5861b = C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + "-Redirect more than 10 times");
                                        c3244h.f4132b = jSONObjectM5861b;
                                        C3251f.m5824a(c3243g.f4112d, jSONObjectM5861b, "Redirect more than 10 times");
                                    } catch (UnknownHostException e23) {
                                        e = e23;
                                        bufferedReader = null;
                                        if (!z11) {
                                            try {
                                                if (!c3243g.f4113e && zM5742a) {
                                                    c3244h.f4134d = false;
                                                }
                                                c3244h.f4132b = C3255j.m5861b(80006, C3229d.m5688a(C3255j.f4193g) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage());
                                                StringBuilder sb6 = new StringBuilder();
                                                sb6.append("UnknownHostException : ");
                                                sb6.append(e.getMessage());
                                                C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, sb6.toString());
                                                C3225a.m5673a(f4096b, "UnknownHostException-" + c3243g.f4111c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + e.getMessage(), e);
                                            } catch (Throwable th6) {
                                                th2 = th6;
                                                inputStream2 = inputStream3;
                                                bufferedReader3 = bufferedReader;
                                                if (bufferedReader3 != null) {
                                                }
                                                if (inputStream2 != null) {
                                                }
                                            }
                                        }
                                        if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                            c3244h.f4135e = "1";
                                        } else {
                                            c3244h.f4135e = "2";
                                        }
                                        c3244h.f4134d = true;
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Throwable unused) {
                                                if (bufferedReader != null) {
                                                }
                                                if (inputStream3 != null) {
                                                }
                                                return c3244h;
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
                                        return c3244h;
                                    }
                                } else {
                                    str3 = strReplace;
                                    try {
                                        if (!z11) {
                                            C3252g.m5833a(this.f4108a, 0L);
                                            c3244h.f4132b = C3255j.m5861b(80002, C3229d.m5688a(C3255j.f4189c) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c3243g.f4111c + "-code : " + responseCode);
                                            StringBuilder sb7 = new StringBuilder();
                                            sb7.append("response code ：");
                                            sb7.append(responseCode);
                                            String string2 = sb7.toString();
                                            C3251f.m5824a(c3243g.f4112d, c3244h.f4132b, string2);
                                            C3225a.m5672a(f4096b, string2);
                                            return c3244h;
                                        }
                                        if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                            c3244h.f4135e = "1";
                                        } else {
                                            c3244h.f4135e = "2";
                                        }
                                        c3244h.f4134d = true;
                                    } catch (UnknownHostException e24) {
                                        e = e24;
                                        bufferedReader = null;
                                        inputStream3 = null;
                                        if (!z11) {
                                        }
                                        if (str3.contains(C3229d.m5688a(C3247b.f4144g))) {
                                        }
                                        c3244h.f4134d = true;
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        return c3244h;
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
                                return c3244h;
                            }
                        } catch (UnknownHostException e25) {
                            e = e25;
                            str3 = strReplace;
                        }
                    } catch (SocketTimeoutException e26) {
                        e = e26;
                        inputStream = null;
                        bufferedReader4 = null;
                    } catch (IOException e27) {
                        e = e27;
                        inputStream = null;
                        bufferedReader5 = null;
                    } catch (Throwable th7) {
                        th = th7;
                        inputStream = null;
                        bufferedReader6 = null;
                    }
                } catch (Throwable th8) {
                    th2 = th8;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e28) {
                            e28.printStackTrace();
                            throw th2;
                        }
                    }
                    if (inputStream2 != null) {
                        throw th2;
                    }
                    inputStream2.close();
                    throw th2;
                }
            } catch (SocketTimeoutException e29) {
                e = e29;
                inputStream = null;
                bufferedReader4 = null;
                zM5742a = false;
            } catch (UnknownHostException e31) {
                e = e31;
                str3 = str;
                bufferedReader = null;
                inputStream3 = null;
                zM5742a = false;
            } catch (IOException e32) {
                e = e32;
                inputStream = null;
                bufferedReader5 = null;
                zM5742a = false;
            } catch (Throwable th9) {
                th = th9;
                inputStream = null;
                bufferedReader6 = null;
                zM5742a = false;
            }
        } catch (IOException e33) {
            e33.printStackTrace();
        }
        return c3244h;
    }

    @Override // cn.com.chinatelecom.account.api.p070c.InterfaceC3241e
    /* renamed from: a */
    public C3244h mo5729a(String str, String str2, int i11, C3243g c3243g, boolean z11) {
        return m5741a(str) ? m5730b(str, str2, i11, c3243g, z11) : m5728a(str, str2, i11, c3243g);
    }

    public C3238b(Context context) {
        super(context);
    }
}
