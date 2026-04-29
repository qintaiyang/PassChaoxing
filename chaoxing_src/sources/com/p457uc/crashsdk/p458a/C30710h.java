package com.p457uc.crashsdk.p458a;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.document.SpeechInfo;
import com.google.android.material.timepicker.TimeModel;
import com.p457uc.crashsdk.C30702a;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30714e;
import com.p457uc.crashsdk.C30716g;
import com.p457uc.crashsdk.JNIBridge;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.ccg.C30869a;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p693js.C35196j;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30710h {

    /* renamed from: a */
    static final /* synthetic */ boolean f117448a = true;

    /* renamed from: b */
    private static final Object f117449b = new Object();

    /* renamed from: c */
    private static final Map<String, String> f117450c = new HashMap();

    /* renamed from: d */
    private static int f117451d = 0;

    /* renamed from: e */
    private static final Map<String, a> f117452e = new HashMap();

    /* renamed from: f */
    private static final Object f117453f = new Object();

    /* renamed from: g */
    private static final Object f117454g = new Object();

    /* renamed from: h */
    private static final SparseArray<String> f117455h = new SparseArray<>();

    /* renamed from: i */
    private static boolean f117456i = false;

    /* renamed from: j */
    private static boolean f117457j = false;

    /* renamed from: k */
    private static final Object f117458k = new Object();

    /* renamed from: l */
    private static String f117459l = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.uc.crashsdk.a.h$a */
    public static class a {

        /* renamed from: a */
        long f117460a = 0;

        /* renamed from: b */
        int f117461b = 0;

        /* renamed from: c */
        Map<String, String> f117462c = new HashMap();

        /* renamed from: d */
        private String f117463d;

        /* renamed from: e */
        private boolean f117464e;

        /* renamed from: f */
        private boolean f117465f;

        /* renamed from: a */
        public final void m124669a(String str, String str2) {
            this.f117462c.put(str, str2);
        }

        /* renamed from: a */
        public final void m124668a(String str, long j11) {
            long jM124665d = m124665d(str) + j11;
            if (jM124665d <= 100) {
                j11 = 0;
                if (jM124665d >= 0) {
                    j11 = jM124665d;
                }
            }
            m124669a(str, String.valueOf(j11));
        }

        public a(String str, boolean z11, boolean z12) {
            this.f117464e = false;
            this.f117465f = false;
            this.f117463d = str;
            this.f117464e = z11;
            this.f117465f = z12;
        }

        /* renamed from: d */
        private long m124665d(String str) {
            return C30709g.m124608c(m124666a(str));
        }

        /* renamed from: b */
        public final String m124671b(String str) {
            String strM124666a = m124666a(str);
            if (strM124666a == null) {
                return "";
            }
            return strM124666a;
        }

        /* renamed from: c */
        public final boolean m124672c(String str) throws NumberFormatException {
            if (C30709g.m124602a(str)) {
                return false;
            }
            HashMap map = new HashMap();
            Map mapM124649c = C30710h.m124649c(str);
            String str2 = null;
            long jM124608c = 0;
            int iM124608c = 0;
            for (String str3 : mapM124649c.keySet()) {
                String str4 = (String) mapM124649c.get(str3);
                if (str3.equals("lt")) {
                    str2 = str4;
                } else if (this.f117464e && str3.equals("up")) {
                    jM124608c = C30709g.m124608c(str4);
                } else if (this.f117464e && str3.equals("pid")) {
                    iM124608c = (int) C30709g.m124608c(str4);
                } else {
                    map.put(str3, str4);
                }
            }
            String str5 = this.f117463d;
            if (str5 != null && !str5.equals(str2)) {
                return false;
            }
            this.f117460a = jM124608c;
            this.f117461b = iM124608c;
            this.f117463d = str2;
            this.f117462c = map;
            return true;
        }

        /* renamed from: a */
        public final boolean m124670a(a aVar) {
            if (!this.f117465f) {
                C30703a.m124546a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.f117463d), null);
                return false;
            }
            for (String str : aVar.f117462c.keySet()) {
                if (str.startsWith("c_")) {
                    m124669a(str, aVar.m124666a(str));
                } else {
                    long jM124665d = aVar.m124665d(str);
                    if (jM124665d == 0) {
                        m124669a(str, aVar.m124666a(str));
                    } else if (jM124665d < 100) {
                        m124668a(str, jM124665d);
                    }
                }
            }
            return true;
        }

        /* renamed from: a */
        public final String m124666a(String str) {
            return this.f117462c.get(str);
        }

        /* renamed from: a */
        public final String m124667a(boolean z11, boolean z12, boolean z13) {
            if (this.f117463d == null) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            if (z11) {
                C30710h.m124644b(sb2, "lt", "uc");
                C30710h.m124644b(sb2, C40111a.f146203m, C30716g.m124977e());
                C30710h.m124644b(sb2, "pkg", C30702a.f117386a);
                C30710h.m124644b(sb2, "rom", Build.VERSION.RELEASE);
                C30710h.m124644b(sb2, "brd", Build.BRAND);
                C30710h.m124644b(sb2, Constants.KEY_MODEL, Build.MODEL);
                C30710h.m124634a(sb2, C30869a.f118770u, Build.VERSION.SDK_INT);
                C30710h.m124644b(sb2, C30777bt.f118049w, C30714e.m124844e());
                C30710h.m124644b(sb2, "hdw", C30714e.m124849f());
                long jM124664o = C30710h.m124664o();
                C30710h.m124634a(sb2, "ram", jM124664o);
                C30710h.m124644b(sb2, "aram", C30710h.m124623a(jM124664o));
                C30710h.m124644b(sb2, "cver", "3.3.2.2");
                C30710h.m124644b(sb2, "cseq", "240515102041");
                C30710h.m124644b(sb2, "ctag", "umeng");
                C30710h.m124644b(sb2, "aver", C30702a.m124512a());
                C30710h.m124644b(sb2, "ver", C30716g.m124952U());
                C30710h.m124644b(sb2, "sver", C30716g.m124953V());
                C30710h.m124644b(sb2, "seq", C30716g.m124954W());
                C30710h.m124644b(sb2, "grd", C30711b.m124673A() ? "fg" : SpeechInfo.BEGIN);
                C30710h.m124644b(sb2, "os", "android");
                C30710h.m124644b(sb2, "dn", C30714e.m124876q());
                String strM124968ac = C30716g.m124968ac();
                if (TextUtils.isEmpty(strM124968ac)) {
                    strM124968ac = C30714e.m124876q();
                }
                C30710h.m124644b(sb2, "k_uid", strM124968ac);
                String strM124969ad = C30716g.m124969ad();
                if (!TextUtils.isEmpty(strM124969ad)) {
                    C30710h.m124644b(sb2, "k_channel", strM124969ad);
                }
                sb2.append("\n");
            }
            C30710h.m124644b(sb2, "lt", this.f117463d);
            C30710h.m124636a(sb2, this.f117462c);
            if (this.f117464e && !z12) {
                long j11 = this.f117460a;
                if (j11 != 0) {
                    C30710h.m124644b(sb2, "up", String.valueOf(j11));
                }
                if (z13) {
                    C30710h.m124644b(sb2, "pid", String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(Process.myPid())));
                } else {
                    int i11 = this.f117461b;
                    if (i11 != 0) {
                        C30710h.m124644b(sb2, "pid", String.format(Locale.US, TimeModel.NUMBER_FORMAT, Integer.valueOf(i11)));
                    }
                }
            }
            sb2.append("\n");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ String m124623a(long j11) {
        return j11 < 524288 ? "512M" : String.format(Locale.US, "%dG", Long.valueOf(((j11 / 1024) + 512) / 1024));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m124644b(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        sb2.append("`");
    }

    /* renamed from: c */
    public static /* synthetic */ Map m124649c(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("`")) {
            if (str2.length() > 1) {
                String[] strArrSplit = str2.split("=", 3);
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    /* renamed from: d */
    public static void m124652d() {
        m124642b(2, C23470c.f86893b);
        m124627a(1, 70000L);
    }

    /* renamed from: f */
    public static void m124655f() {
        m124642b(1, C23470c.f86893b);
    }

    /* renamed from: g */
    public static void m124656g() {
        m124642b(3, 0L);
    }

    /* renamed from: h */
    public static void m124657h() {
        m124642b(4, 0L);
    }

    /* renamed from: j */
    public static byte[] m124659j() {
        return new byte[]{Byte.MAX_VALUE, 100, 110, 31};
    }

    /* renamed from: a */
    public static /* synthetic */ void m124634a(StringBuilder sb2, String str, long j11) {
        m124644b(sb2, str, String.valueOf(j11));
    }

    /* renamed from: b */
    public static void m124641b() {
        m124627a(2, 0L);
    }

    /* renamed from: c */
    public static void m124650c() {
        m124627a(3, 0L);
    }

    /* renamed from: e */
    public static boolean m124654e() {
        return f117457j;
    }

    /* renamed from: k */
    public static void m124660k() {
        synchronized (f117458k) {
            f117459l = null;
        }
    }

    /* renamed from: m */
    private static String m124662m() {
        return C30716g.m124955X() + "pv.wa";
    }

    /* renamed from: n */
    private static String m124663n() {
        return C30716g.m124955X() + "cdt.wa";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static long m124664o() {
        Iterator<String> it = C30709g.m124592a(new File("/proc/meminfo"), 2).iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.contains("MemTotal:")) {
                try {
                    return Long.parseLong(next.replaceAll("\\D+", ""));
                } catch (NumberFormatException e11) {
                    C30709g.m124597a(e11);
                    return 0L;
                }
            }
        }
        return 0L;
    }

    /* renamed from: b */
    private static void m124642b(int i11, long j11) {
        if (C30716g.m124949R()) {
            C30708f.m124584a(1, new RunnableC30707e(301, new Object[]{Integer.valueOf(i11)}), j11);
        }
    }

    /* renamed from: c */
    private static boolean m124651c(String str, String str2) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        boolean z11;
        String string;
        byte[] bArrM124561a;
        byte[] bArrM124563a;
        if (C30709g.m124602a(str2)) {
            return true;
        }
        byte[] bytes = str2.getBytes();
        try {
            byte[] bArr = new byte[16];
            C30705c.m124556a(bArr, 0, C30705c.m124559a());
            C30705c.m124556a(bArr, 4, m124659j());
            C30705c.m124556a(bArr, 8, C30702a.m124533f());
            C30705c.m124556a(bArr, 12, C30706d.m124574d());
            bArrM124563a = C30705c.m124563a(bytes, bArr);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        if (bArrM124563a != null) {
            bytes = bArrM124563a;
            z11 = true;
        } else {
            z11 = false;
        }
        if (str == null) {
            str = "unknown";
        }
        String str3 = C30716g.m124950S() ? "4ea4e41a3993" : "28ef1713347d";
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strM124613d = C30709g.m124613d(str3 + str + strValueOf + "AppChk#2014");
        if (strM124613d == null) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C30716g.m124932A());
            sb2.append("?chk=");
            sb2.append(strM124613d.substring(strM124613d.length() - 8, strM124613d.length()));
            sb2.append("&vno=");
            sb2.append(strValueOf);
            sb2.append("&uuid=");
            sb2.append(str);
            sb2.append("&app=");
            sb2.append(str3);
            if (z11) {
                sb2.append("&enc=aes");
            }
            string = sb2.toString();
        }
        return (string == null || (bArrM124561a = C30705c.m124561a(string, bytes)) == null || !new String(bArrM124561a).contains("retcode=0")) ? false : true;
    }

    /* renamed from: d */
    private static boolean m124653d(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        boolean zM124651c;
        File file = new File(str);
        Iterator<a> it = m124625a(file, "cst", 30).iterator();
        while (it.hasNext()) {
            a next = it.next();
            String strM124666a = next.m124666a("prc");
            if (!C30709g.m124602a(strM124666a)) {
                Map<String, a> map = f117452e;
                a aVar = map.get(strM124666a);
                if (aVar != null) {
                    aVar.m124670a(next);
                } else {
                    map.put(strM124666a, next);
                }
            }
        }
        Map<String, a> map2 = f117452e;
        StringBuilder sbM124624a = m124624a((Iterable<a>) map2.values(), true, false);
        if (C30716g.m124967ab()) {
            zM124651c = m124647b(C30714e.m124876q(), sbM124624a.toString());
        } else {
            zM124651c = m124651c(C30714e.m124876q(), sbM124624a.toString());
        }
        C30709g.m124605b(file);
        if (zM124651c || C30709g.m124600a(file, m124624a((Iterable<a>) map2.values(), false, true).toString())) {
            map2.clear();
        }
        return true;
    }

    /* renamed from: i */
    public static void m124658i() {
        if (!C30716g.m124949R()) {
            return;
        }
        C30708f.m124583a(1, new RunnableC30707e(303));
    }

    /* renamed from: a */
    public static /* synthetic */ void m124636a(StringBuilder sb2, Map map) {
        for (String str : map.keySet()) {
            m124644b(sb2, str, (String) map.get(str));
        }
    }

    /* renamed from: a */
    public static void m124632a(String str) {
        synchronized (f117449b) {
            try {
                File file = new File(m124662m());
                a aVar = new a("pv", true, true);
                String strM124610c = C30709g.m124610c(file);
                if (!C30709g.m124602a(strM124610c)) {
                    aVar.m124672c(strM124610c);
                }
                aVar.m124668a(str, 1L);
                aVar.m124668a("aujv", 1L);
                C30709g.m124600a(file, aVar.m124667a(false, false, false));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static boolean m124646b(int i11, Object[] objArr) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        switch (i11) {
            case 351:
                if (!f117448a && objArr == null) {
                    throw new AssertionError();
                }
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (iIntValue == 1) {
                    if (f117457j) {
                        return false;
                    }
                    f117457j = true;
                }
                if (!C30716g.m124966aa()) {
                    return false;
                }
                File file = new File(str);
                ArrayList<a> arrayListM124625a = m124625a(file, "crp", 100);
                if (iIntValue != 4) {
                    a aVar = new a("crp", false, false);
                    if (iIntValue == 1) {
                        aVar.m124669a("et", String.valueOf(C30711b.m124681I()));
                        aVar.m124669a("ete", String.valueOf(C30711b.m124682J()));
                    } else if (iIntValue == 3) {
                        aVar.m124669a("et", "1");
                        aVar.m124669a("ete", "1");
                    } else if (iIntValue == 2) {
                        aVar.m124669a("hpv", "1");
                    }
                    aVar.m124669a("prc", C30714e.m124858h());
                    aVar.m124669a(C30761bd.f117864c, C30711b.m124678F() ? "1" : "0");
                    m124631a(aVar);
                    arrayListM124625a.add(0, aVar);
                }
                if (!arrayListM124625a.isEmpty()) {
                    boolean zM124651c = m124651c(C30714e.m124876q(), m124624a((Iterable<a>) arrayListM124625a, true, false).toString());
                    C30709g.m124605b(file);
                    if (!zM124651c) {
                        C30709g.m124600a(file, m124624a((Iterable<a>) arrayListM124625a, false, true).toString());
                    }
                }
                return true;
            case 352:
                if (f117448a || objArr != null) {
                    return m124653d((String) objArr[0]);
                }
                throw new AssertionError();
            case 353:
                if (f117448a || objArr != null) {
                    return m124648b((String) objArr[0], (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
                }
                throw new AssertionError();
            case 354:
                if (!f117448a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                boolean zM124651c2 = m124651c(C30714e.m124876q(), m124624a((Iterable<a>) m124625a(file2, "cst", 30), true, false).toString());
                if (zM124651c2) {
                    C30709g.m124605b(file2);
                }
                return zM124651c2;
            default:
                return false;
        }
    }

    /* renamed from: a */
    public static void m124626a() {
        m124627a(0, C30711b.m124680H() ? 700000L : 70000L);
    }

    /* renamed from: a */
    private static void m124627a(int i11, long j11) {
        if (C30711b.m124678F()) {
            C30708f.m124584a(0, new RunnableC30707e(302, new Object[]{Integer.valueOf(i11)}), j11);
        }
    }

    /* renamed from: a */
    public static boolean m124638a(String str, String str2) {
        String strReplaceAll;
        try {
            String str3 = "c_" + str.replaceAll("[^0-9a-zA-Z-_]", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (C30709g.m124602a(str2)) {
                strReplaceAll = "";
            } else {
                strReplaceAll = str2.replaceAll("[`=]", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            Map<String, String> map = f117450c;
            synchronized (map) {
                try {
                    if (map.get(str3) == null) {
                        int i11 = f117451d;
                        if (i11 >= 20) {
                            return false;
                        }
                        f117451d = i11 + 1;
                    }
                    map.put(str3, strReplaceAll);
                    return true;
                } finally {
                }
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return false;
        }
    }

    /* renamed from: b */
    public static void m124645b(boolean z11) {
        if (m124640a(z11, "crash detail upload")) {
            return;
        }
        String str = C30716g.m124955X() + "dt.wa";
        C30711b.m124706a(f117453f, str, new RunnableC30707e(352, new Object[]{str}));
        String strM124663n = m124663n();
        C30711b.m124706a(f117454g, strM124663n, new RunnableC30707e(354, new Object[]{strM124663n}));
    }

    /* renamed from: b */
    private static boolean m124647b(String str, String str2) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        boolean z11;
        byte[] bArrM124561a;
        byte[] bArrM124563a;
        if (C30709g.m124602a(str2)) {
            return true;
        }
        byte[] bytes = str2.getBytes();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM124613d = C30709g.m124613d(C30716g.m124977e() + str + jCurrentTimeMillis + "AppChk#2014");
        try {
            bArrM124563a = C30705c.m124563a(bytes, strM124613d.substring(strM124613d.length() - 16, strM124613d.length()).getBytes());
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        if (bArrM124563a != null) {
            bytes = bArrM124563a;
            z11 = true;
        } else {
            z11 = false;
        }
        String strSubstring = strM124613d.substring(strM124613d.length() - 8, strM124613d.length());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C30716g.m124932A());
        sb2.append("/api/v1/crashtrack/upload?chk=");
        sb2.append(strSubstring);
        sb2.append("&vno=");
        sb2.append(jCurrentTimeMillis);
        sb2.append("&uuid=");
        sb2.append(str);
        sb2.append("&app=");
        sb2.append(C30716g.m124977e());
        if (z11) {
            sb2.append("&enc=aes");
        }
        String string = sb2.toString();
        return (string == null || (bArrM124561a = C30705c.m124561a(string, bytes)) == null || !new String(bArrM124561a).contains("retcode=0")) ? false : true;
    }

    /* renamed from: a */
    private static void m124631a(a aVar) {
        Map<String, String> map = f117450c;
        synchronized (map) {
            try {
                for (String str : map.keySet()) {
                    aVar.m124669a(str, f117450c.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m124637a(boolean z11) {
        m124629a(1, z11);
    }

    /* renamed from: b */
    private static boolean m124648b(String str, String str2, boolean z11, boolean z12) {
        a aVar;
        File file = new File(m124663n());
        ArrayList<a> arrayListM124625a = m124625a(file, "cst", 30);
        String str3 = str + str2;
        Iterator<a> it = arrayListM124625a.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar = null;
                break;
            }
            aVar = it.next();
            if (str3.equals(aVar.m124671b("prc") + aVar.m124671b("typ"))) {
                break;
            }
        }
        if (aVar == null) {
            aVar = new a("cst", false, true);
            aVar.m124669a("prc", str);
            aVar.m124669a("typ", str2);
            m124631a(aVar);
            arrayListM124625a.add(aVar);
        }
        aVar.m124668a(C35196j.f132967g, 1L);
        if (z11) {
            aVar.m124668a("lim", 1L);
        }
        if (z12) {
            aVar.m124668a("syu", 1L);
        }
        return C30709g.m124600a(file, m124624a((Iterable<a>) arrayListM124625a, false, false).toString());
    }

    /* renamed from: a */
    public static boolean m124640a(boolean z11, String str) {
        if (!C30711b.f117506d || z11 || !JNIBridge.nativeIsCrashing()) {
            return false;
        }
        C30703a.m124548b("crashsdk", "Native is crashing, skip stat for " + str);
        return true;
    }

    /* renamed from: a */
    private static void m124629a(int i11, boolean z11) {
        if (m124640a(z11, "crash rate")) {
            return;
        }
        String str = C30716g.m124955X() + "cr.wa";
        C30711b.m124706a(f117449b, str, new RunnableC30707e(351, new Object[]{str, Integer.valueOf(i11)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004b A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:19:0x0023, B:21:0x002e, B:23:0x0032, B:55:0x00d6, B:26:0x0038, B:28:0x0043, B:30:0x004b, B:32:0x0066, B:34:0x006b, B:39:0x0078, B:40:0x0081, B:46:0x0098, B:48:0x00a4, B:53:0x00bc, B:54:0x00cf, B:51:0x00b2, B:45:0x008e), top: B:67:0x0023 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124630a(int i11, Object[] objArr) {
        String strM124610c;
        a aVar;
        String str;
        String strM124876q;
        long j11;
        switch (i11) {
            case 301:
                if (!f117448a && objArr == null) {
                    throw new AssertionError();
                }
                m124629a(((Integer) objArr[0]).intValue(), false);
                return;
            case 302:
                if (!f117448a && objArr == null) {
                    throw new AssertionError();
                }
                synchronized (f117449b) {
                    try {
                        int iIntValue = ((Integer) objArr[0]).intValue();
                        if (iIntValue != 0) {
                            if (C30702a.f117387b.equals("2.0") || !C30711b.m124719c(268435456)) {
                                File file = new File(m124662m());
                                strM124610c = C30709g.m124610c(file);
                                aVar = new a("pv", true, true);
                                if (!C30709g.m124602a(strM124610c)) {
                                    aVar.m124672c(strM124610c);
                                }
                                if (iIntValue == 0 || aVar.f117461b != Process.myPid()) {
                                    if (iIntValue != 0) {
                                        aVar.m124668a("pv", 1L);
                                        str = "fjv";
                                    } else if (iIntValue == 1) {
                                        str = "hpv";
                                    } else {
                                        if (iIntValue == 2) {
                                            aVar.m124668a("pv", 1L);
                                            str = "npv";
                                        }
                                        strM124876q = C30714e.m124876q();
                                        j11 = aVar.f117460a;
                                        if ((j11 == 0 || System.currentTimeMillis() - j11 >= 28800000) ? m124651c(strM124876q, aVar.m124667a(true, true, false)) : false) {
                                            aVar.f117462c = new HashMap();
                                            aVar.f117460a = System.currentTimeMillis();
                                            aVar.f117461b = Process.myPid();
                                        }
                                        C30709g.m124600a(file, aVar.m124667a(false, false, true));
                                    }
                                    aVar.m124668a(str, 1L);
                                    strM124876q = C30714e.m124876q();
                                    j11 = aVar.f117460a;
                                    if (j11 == 0) {
                                        if ((j11 == 0 || System.currentTimeMillis() - j11 >= 28800000) ? m124651c(strM124876q, aVar.m124667a(true, true, false)) : false) {
                                        }
                                        C30709g.m124600a(file, aVar.m124667a(false, false, true));
                                    }
                                }
                            }
                        } else if (!f117456i) {
                            f117456i = true;
                            if (C30702a.f117387b.equals("2.0")) {
                                File file2 = new File(m124662m());
                                strM124610c = C30709g.m124610c(file2);
                                aVar = new a("pv", true, true);
                                if (!C30709g.m124602a(strM124610c)) {
                                }
                                if (iIntValue == 0) {
                                    if (iIntValue != 0) {
                                    }
                                    aVar.m124668a(str, 1L);
                                    strM124876q = C30714e.m124876q();
                                    j11 = aVar.f117460a;
                                }
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 303:
                m124645b(false);
                return;
            default:
                if (!f117448a) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: b */
    public static void m124643b(String str) {
        synchronized (f117458k) {
            f117459l = str;
            C30704b.m124553a(C30711b.m124730k(), str + "\n");
        }
    }

    /* renamed from: a */
    private static StringBuilder m124624a(Iterable<a> iterable, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        boolean z13 = true;
        for (a aVar : iterable) {
            if (z13) {
                sb2.append(aVar.m124667a(z11, z11, z12));
                z13 = false;
            } else {
                sb2.append(aVar.m124667a(false, z11, z12));
            }
        }
        return sb2;
    }

    /* renamed from: a */
    public static void m124633a(String str, int i11, int i12) {
        if (C30716g.m124949R()) {
            synchronized (f117453f) {
                try {
                    Map<String, a> map = f117452e;
                    a aVar = map.get(str);
                    if (aVar == null) {
                        aVar = new a("cst", false, true);
                        map.put(str, aVar);
                        m124631a(aVar);
                    }
                    SparseArray<String> sparseArray = f117455h;
                    synchronized (sparseArray) {
                        try {
                            if (sparseArray.size() == 0) {
                                m124628a(100, "pv");
                                m124628a(102, "hpv");
                                m124628a(1, "all");
                                m124628a(2, "afg");
                                m124628a(101, "abg");
                                m124628a(3, "jfg");
                                m124628a(4, "jbg");
                                m124628a(7, "nfg");
                                m124628a(8, "nbg");
                                m124628a(27, "nafg");
                                m124628a(28, "nabg");
                                m124628a(9, "nho");
                                m124628a(10, "uar");
                                m124628a(29, "ulm");
                                m124628a(30, "ukt");
                                m124628a(31, "uet");
                                m124628a(32, "urs");
                                m124628a(11, "ufg");
                                m124628a(12, "ubg");
                                m124628a(40, "anf");
                                m124628a(41, "anb");
                                m124628a(42, "ancf");
                                m124628a(43, "ancb");
                                m124628a(13, "lup");
                                m124628a(14, "luf");
                                m124628a(15, "lef");
                                m124628a(200, "ltf");
                                m124628a(16, "laf");
                                m124628a(22, "lac");
                                m124628a(23, "lau");
                                m124628a(17, "llf");
                                m124628a(18, "lul");
                                m124628a(19, "lub");
                                m124628a(20, "luc");
                                m124628a(21, "luu");
                                m124628a(24, "lzc");
                                m124628a(201, "lec");
                                m124628a(25, "lrc");
                                m124628a(26, "lss");
                            }
                        } finally {
                        }
                    }
                    String str2 = sparseArray.get(i11);
                    if (str2 == null) {
                        C30703a.m124546a("crashsdk", "map key is not set with: " + i11, null);
                    }
                    aVar.m124669a("prc", str);
                    if (str2 != null) {
                        aVar.m124669a(str2, String.valueOf(i12));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m124639a(String str, String str2, boolean z11, boolean z12) {
        if (!C30716g.m124949R()) {
            return false;
        }
        return C30711b.m124706a(f117454g, m124663n(), new RunnableC30707e(353, new Object[]{str, str2, Boolean.valueOf(z11), Boolean.valueOf(z12)}));
    }

    /* renamed from: a */
    private static void m124628a(int i11, String str) {
        f117455h.put(i11, str);
    }

    /* renamed from: a */
    private static ArrayList<a> m124625a(File file, String str, int i11) {
        ArrayList<String> arrayListM124592a = C30709g.m124592a(file, i11);
        ArrayList<a> arrayList = new ArrayList<>();
        Iterator<String> it = arrayListM124592a.iterator();
        while (it.hasNext()) {
            String next = it.next();
            a aVar = new a(str, false, false);
            if (aVar.m124672c(next)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
