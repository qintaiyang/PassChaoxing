package com.p457uc.crashsdk;

import android.util.SparseArray;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30708f;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.C30710h;
import com.p457uc.crashsdk.p458a.RunnableC30707e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30715f {

    /* renamed from: a */
    static final /* synthetic */ boolean f117613a = true;

    /* renamed from: b */
    private static final Object f117614b = new Object();

    /* renamed from: c */
    private static final SparseArray<String> f117615c = new SparseArray<>();

    /* renamed from: d */
    private static final Object f117616d = new Object();

    /* renamed from: e */
    private static boolean f117617e = false;

    /* renamed from: a */
    public static void m124907a(int i11) {
        m124908a(i11, 1);
    }

    /* renamed from: b */
    private static boolean m124920b(int i11, int i12) {
        try {
            C30711b.m124743x();
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        try {
            String strM124922c = m124922c(i11);
            if (strM124922c == null) {
                C30703a.m124546a("crashsdk", "Stat type not exists: " + i11, null);
                return false;
            }
            File file = new File(C30711b.m124717c());
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
            StringBuffer stringBufferM124906a = m124906a(file);
            if (C30709g.m124603a(stringBufferM124906a)) {
                if (stringBufferM124906a == null) {
                    stringBufferM124906a = new StringBuffer();
                }
                stringBufferM124906a.append("[");
                stringBufferM124906a.append(C30714e.m124858h());
                stringBufferM124906a.append("]\n");
            }
            m124910a(stringBufferM124906a, strM124922c, m124903a(stringBufferM124906a, strM124922c) + i12);
            return m124912a(file, stringBufferM124906a);
        } catch (Throwable th4) {
            C30709g.m124597a(th4);
            return false;
        }
    }

    /* renamed from: c */
    private static boolean m124925c(String str) {
        if (!C30709g.m124602a(str) && new File(str).exists()) {
            return m124914a(str, new RunnableC30707e(755, new Object[]{str}));
        }
        return false;
    }

    /* renamed from: d */
    private static boolean m124927d(String str) throws Throwable {
        if (!f117613a && str == null) {
            throw new AssertionError();
        }
        File file = new File(str);
        StringBuffer stringBufferM124906a = m124906a(file);
        if (C30709g.m124603a(stringBufferM124906a)) {
            return false;
        }
        String strM124905a = m124905a(stringBufferM124906a);
        StringBuffer stringBuffer = null;
        if (strM124905a == null || strM124905a.length() <= 0) {
            C30703a.m124546a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> sparseArrayM124929e = m124929e();
        boolean zM124947P = C30716g.m124947P();
        if (zM124947P) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("notifyStatsDetailImpl: processName: ");
            stringBuffer.append(strM124905a + "\n");
        }
        boolean z11 = false;
        for (int i11 = 0; i11 < sparseArrayM124929e.size(); i11++) {
            try {
                int iKeyAt = sparseArrayM124929e.keyAt(i11);
                String str2 = sparseArrayM124929e.get(iKeyAt);
                int iM124903a = m124903a(stringBufferM124906a, str2);
                if (iM124903a > 0) {
                    if (zM124947P) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(iKeyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(iM124903a);
                        stringBuffer.append("\n");
                    }
                    C30713d.m124751a(strM124905a, iKeyAt, iM124903a);
                    m124910a(stringBufferM124906a, str2, 0);
                    z11 = true;
                }
            } catch (Throwable th2) {
                if (z11) {
                    m124912a(file, stringBufferM124906a);
                }
                throw th2;
            }
        }
        if (zM124947P) {
            C30703a.m124544a(stringBuffer.toString());
        }
        if (z11) {
            C30713d.m124751a(strM124905a, 1000000, 0);
        }
        if (z11) {
            m124912a(file, stringBufferM124906a);
        }
        return z11;
    }

    /* renamed from: e */
    private static boolean m124930e(String str) {
        if (!C30709g.m124602a(str) && new File(str).exists()) {
            return m124914a(str, new RunnableC30707e(756, new Object[]{str}));
        }
        return false;
    }

    /* renamed from: a */
    public static void m124908a(int i11, int i12) {
        if (i12 != 0) {
            m124914a(C30711b.m124717c(), new RunnableC30707e(751, new Object[]{Integer.valueOf(i11), Integer.valueOf(i12)}));
            return;
        }
        C30703a.m124547b("Add stat for type " + i11 + " with count 0!");
    }

    /* renamed from: f */
    private static void m124931f() {
        SparseArray<String> sparseArray = f117615c;
        synchronized (sparseArray) {
            try {
                if (sparseArray.size() != 0) {
                    return;
                }
                sparseArray.put(100, "start_pv");
                sparseArray.put(102, "start_hpv");
                sparseArray.put(1, "all_all");
                sparseArray.put(2, "all_fg");
                sparseArray.put(101, "all_bg");
                sparseArray.put(3, "java_fg");
                sparseArray.put(4, "java_bg");
                sparseArray.put(7, "native_fg");
                sparseArray.put(8, "native_bg");
                sparseArray.put(27, "native_anr_fg");
                sparseArray.put(28, "native_anr_bg");
                sparseArray.put(9, "native_ok");
                sparseArray.put(10, "unexp_anr");
                sparseArray.put(29, "unexp_lowmem");
                sparseArray.put(30, "unexp_killed");
                sparseArray.put(31, "unexp_exit");
                sparseArray.put(32, "unexp_restart");
                sparseArray.put(11, "unexp_fg");
                sparseArray.put(12, "unexp_bg");
                sparseArray.put(40, "anr_fg");
                sparseArray.put(41, "anr_bg");
                sparseArray.put(42, "anr_cr_fg");
                sparseArray.put(43, "anr_cr_bg");
                sparseArray.put(13, "log_up_succ");
                sparseArray.put(14, "log_up_fail");
                sparseArray.put(15, "log_empty");
                sparseArray.put(200, "log_tmp");
                sparseArray.put(16, "log_abd_all");
                sparseArray.put(22, "log_abd_builtin");
                sparseArray.put(23, "log_abd_custom");
                sparseArray.put(17, "log_large");
                sparseArray.put(18, "log_up_all");
                sparseArray.put(19, "log_up_bytes");
                sparseArray.put(20, "log_up_crash");
                sparseArray.put(21, "log_up_custom");
                sparseArray.put(24, "log_zipped");
                sparseArray.put(201, "log_enced");
                sparseArray.put(25, "log_renamed");
                sparseArray.put(26, "log_safe_skip");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private static String m124922c(int i11) {
        String str;
        m124931f();
        SparseArray<String> sparseArray = f117615c;
        synchronized (sparseArray) {
            str = sparseArray.get(i11);
        }
        return str;
    }

    /* renamed from: e */
    private static SparseArray<String> m124929e() {
        SparseArray<String> sparseArrayClone;
        m124931f();
        SparseArray<String> sparseArray = f117615c;
        synchronized (sparseArray) {
            sparseArrayClone = sparseArray.clone();
        }
        return sparseArrayClone;
    }

    /* renamed from: a */
    private static StringBuffer m124906a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        char[] cArrM124928d = m124928d();
        if (cArrM124928d == null) {
            C30703a.m124546a("crashsdk", "readCrashStatData alloc buffer failed!", null);
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                fileReader = new FileReader(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            int i11 = fileReader.read(cArrM124928d);
            if (i11 > 0) {
                stringBuffer.append(cArrM124928d, 0, i11);
            }
            C30709g.m124595a(fileReader);
            return stringBuffer;
        } catch (Exception e12) {
            e = e12;
            fileReader2 = fileReader;
            C30709g.m124597a(e);
            C30709g.m124595a(fileReader2);
            return stringBuffer;
        } catch (Throwable th3) {
            th = th3;
            fileReader2 = fileReader;
            C30709g.m124595a(fileReader2);
            throw th;
        }
    }

    /* renamed from: c */
    public static void m124924c(boolean z11) {
        if (C30716g.m124949R() && !C30711b.m124684L()) {
            C30714e.m124863j();
            if (!C30710h.m124654e()) {
                C30710h.m124637a(z11);
            }
            if (C30711b.m124678F()) {
                m124926d(z11);
                m124915a(C30711b.m124717c(), z11);
                C30710h.m124645b(z11);
            }
        }
    }

    /* renamed from: a */
    private static String m124905a(StringBuffer stringBuffer) {
        if (stringBuffer == null) {
            return null;
        }
        int iIndexOf = stringBuffer.indexOf("[");
        if (iIndexOf < 0) {
            C30703a.m124546a("crashsdk", "getProcessName: Can not found process name start!", null);
            return null;
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = stringBuffer.indexOf("]", i11);
        if (iIndexOf2 < 0) {
            C30703a.m124546a("crashsdk", "getProcessName: Can not found process name end!", null);
            return null;
        }
        String strSubstring = stringBuffer.substring(i11, iIndexOf2);
        if (strSubstring.length() > 0) {
            return strSubstring;
        }
        C30703a.m124546a("crashsdk", "getProcessName: process name is empty", null);
        return null;
    }

    /* renamed from: b */
    private static boolean m124921b(String str) throws Throwable {
        File file = new File(str);
        StringBuffer stringBufferM124906a = m124906a(file);
        if (C30709g.m124603a(stringBufferM124906a)) {
            return false;
        }
        String strM124905a = m124905a(stringBufferM124906a);
        StringBuffer stringBuffer = null;
        if (strM124905a != null && strM124905a.length() > 0) {
            SparseArray<String> sparseArrayM124929e = m124929e();
            HashMap map = new HashMap();
            boolean zM124947P = C30716g.m124947P();
            if (zM124947P) {
                stringBuffer = new StringBuffer();
                stringBuffer.append("reportCrashStatImpl: processName: ");
                stringBuffer.append(strM124905a + "\n");
            }
            boolean z11 = false;
            for (int i11 = 0; i11 < sparseArrayM124929e.size(); i11++) {
                try {
                    int iKeyAt = sparseArrayM124929e.keyAt(i11);
                    String str2 = sparseArrayM124929e.get(iKeyAt);
                    int iM124903a = m124903a(stringBufferM124906a, str2);
                    if (iM124903a > 0) {
                        if (zM124947P) {
                            stringBuffer.append("name: ");
                            stringBuffer.append(str2);
                            stringBuffer.append(", key: ");
                            stringBuffer.append(iKeyAt);
                            stringBuffer.append(", count: ");
                            stringBuffer.append(iM124903a);
                            stringBuffer.append("\n");
                        }
                        C30710h.m124633a(strM124905a, iKeyAt, iM124903a);
                        map.put(str2, Integer.valueOf(iM124903a));
                        m124910a(stringBufferM124906a, str2, 0);
                        z11 = true;
                    }
                } catch (Throwable th2) {
                    if (z11) {
                        m124912a(file, stringBufferM124906a);
                        if (map.size() > 0) {
                            m124909a(strM124905a, (HashMap<String, Integer>) map, C30711b.m124701a(str));
                        }
                    }
                    throw th2;
                }
            }
            if (zM124947P) {
                C30703a.m124544a(stringBuffer.toString());
            }
            if (z11) {
                m124912a(file, stringBufferM124906a);
                if (map.size() > 0) {
                    m124909a(strM124905a, (HashMap<String, Integer>) map, C30711b.m124701a(str));
                }
            }
            return true;
        }
        C30703a.m124546a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
        return false;
    }

    /* renamed from: c */
    public static void m124923c() {
        C30708f.m124584a(1, new RunnableC30707e(700), 3000L);
    }

    /* renamed from: a */
    private static int m124903a(StringBuffer stringBuffer, String str) throws NumberFormatException {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            return 0;
        }
        int iIndexOf2 = stringBuffer.indexOf("=", iIndexOf + str.length());
        if (iIndexOf2 < 0) {
            C30703a.m124547b(str + " line not contain '='!");
            return 0;
        }
        int i11 = iIndexOf2 + 1;
        int iIndexOf3 = stringBuffer.indexOf("\n", i11);
        if (iIndexOf3 < 0) {
            iIndexOf3 = stringBuffer.length();
        }
        try {
            int i12 = Integer.parseInt(stringBuffer.substring(i11, iIndexOf3));
            if (i12 < 0) {
                return 0;
            }
            return i12;
        } catch (NumberFormatException e11) {
            C30709g.m124597a(e11);
            return 0;
        }
    }

    /* renamed from: d */
    private static char[] m124928d() {
        char[] cArr = null;
        int i11 = 1024;
        while (cArr == null && i11 > 0) {
            try {
                cArr = new char[i11];
            } catch (Throwable unused) {
                i11 /= 2;
                if (i11 < 512) {
                    break;
                }
            }
        }
        return cArr;
    }

    /* renamed from: d */
    public static void m124926d(boolean z11) {
        if (f117617e) {
            return;
        }
        synchronized (f117616d) {
            try {
                if (f117617e) {
                    return;
                }
                if (C30710h.m124640a(z11, "crash detail")) {
                    return;
                }
                if (C30711b.m124738s()) {
                    m124908a(2, 1);
                    if (C30711b.m124737r()) {
                        m124908a(42, 1);
                    }
                } else {
                    if (C30711b.m124739t()) {
                        m124908a(101, 1);
                        if (C30711b.m124737r()) {
                            m124908a(43, 1);
                        }
                    }
                    m124908a(100, 1);
                    f117617e = true;
                }
                m124908a(1, 1);
                m124908a(100, 1);
                f117617e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static void m124910a(StringBuffer stringBuffer, String str, int i11) {
        int iIndexOf = stringBuffer.indexOf(str);
        if (iIndexOf < 0) {
            if (i11 > 0) {
                stringBuffer.append(str);
                stringBuffer.append("=");
                stringBuffer.append(i11);
                stringBuffer.append("\n");
                return;
            }
            return;
        }
        int iIndexOf2 = stringBuffer.indexOf("\n", iIndexOf);
        if (iIndexOf2 < 0) {
            iIndexOf2 = stringBuffer.length();
        }
        stringBuffer.replace(iIndexOf, iIndexOf2, str + "=" + String.valueOf(i11));
    }

    /* renamed from: a */
    private static boolean m124912a(File file, StringBuffer stringBuffer) throws Throwable {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String string = stringBuffer.toString();
            fileWriter.write(string, 0, string.length());
            C30709g.m124595a(fileWriter);
            return true;
        } catch (Exception e12) {
            e = e12;
            fileWriter2 = fileWriter;
            C30709g.m124597a(e);
            C30709g.m124595a(fileWriter2);
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileWriter2 = fileWriter;
            C30709g.m124595a(fileWriter2);
            throw th;
        }
    }

    /* renamed from: a */
    private static void m124909a(String str, HashMap<String, Integer> map, String str2) {
        if (map.size() <= 0) {
            return;
        }
        if (C30709g.m124602a(str)) {
            C30703a.m124546a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
        } else if (C30709g.m124602a(str2)) {
            C30703a.m124546a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
        } else {
            m124914a(str2, new RunnableC30707e(754, new Object[]{str, map, str2}));
        }
    }

    /* renamed from: a */
    public static int m124904a(boolean z11) {
        if (z11) {
            return m124925c(C30711b.m124722e()) ? 1 : 0;
        }
        File[] fileArrM124725f = C30711b.m124725f();
        if (fileArrM124725f == null) {
            return 0;
        }
        int i11 = 0;
        for (File file : fileArrM124725f) {
            if (m124925c(file.getAbsolutePath())) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: b */
    private static void m124919b(String str, HashMap<String, Integer> map, String str2) {
        try {
            C30711b.m124743x();
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        try {
            File file = new File(str2);
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
            StringBuffer stringBufferM124906a = m124906a(file);
            if (C30709g.m124603a(stringBufferM124906a)) {
                if (stringBufferM124906a == null) {
                    stringBufferM124906a = new StringBuffer();
                }
                stringBufferM124906a.append("[");
                stringBufferM124906a.append(str);
                stringBufferM124906a.append("]\n");
            }
            boolean z11 = false;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                int iIntValue = entry.getValue().intValue();
                if (iIntValue > 0) {
                    String key = entry.getKey();
                    m124910a(stringBufferM124906a, key, iIntValue + m124903a(stringBufferM124906a, key));
                    z11 = true;
                }
            }
            if (z11) {
                m124912a(file, stringBufferM124906a);
            }
        } catch (Throwable th4) {
            C30709g.m124597a(th4);
        }
    }

    /* renamed from: a */
    private static boolean m124914a(String str, RunnableC30707e runnableC30707e) {
        return C30711b.m124706a(f117614b, str, runnableC30707e);
    }

    /* renamed from: a */
    public static boolean m124915a(String str, boolean z11) {
        if (C30710h.m124640a(z11, "crash detail report")) {
            return false;
        }
        return m124914a(str, new RunnableC30707e(752, new Object[]{str}));
    }

    /* renamed from: a */
    public static int m124902a() {
        File[] fileArrM124721d = C30711b.m124721d();
        if (fileArrM124721d == null) {
            return 0;
        }
        int i11 = 0;
        for (File file : fileArrM124721d) {
            if (m124915a(file.getAbsolutePath(), false)) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m124913a(String str) {
        return m124914a(str, new RunnableC30707e(753, new Object[]{str}));
    }

    /* renamed from: a */
    public static boolean m124911a(int i11, Object[] objArr) {
        switch (i11) {
            case 751:
                if (f117613a || objArr != null) {
                    return m124920b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
                }
                throw new AssertionError();
            case 752:
                if (f117613a || objArr != null) {
                    return m124921b((String) objArr[0]);
                }
                throw new AssertionError();
            case 753:
                if (!f117613a && objArr == null) {
                    throw new AssertionError();
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (!f117613a && objArr == null) {
                    throw new AssertionError();
                }
                m124919b((String) objArr[0], (HashMap) objArr[1], (String) objArr[2]);
                return true;
            case 755:
                if (f117613a || objArr != null) {
                    return m124927d((String) objArr[0]);
                }
                throw new AssertionError();
            case 756:
                if (!f117613a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                if (!file2.exists()) {
                    return false;
                }
                file2.delete();
                return true;
            default:
                return false;
        }
    }

    /* renamed from: b */
    public static int m124917b(boolean z11) {
        if (z11) {
            return m124930e(C30711b.m124722e()) ? 1 : 0;
        }
        File[] fileArrM124725f = C30711b.m124725f();
        if (fileArrM124725f == null) {
            return 0;
        }
        int i11 = 0;
        for (File file : fileArrM124725f) {
            if (m124930e(file.getAbsolutePath())) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: b */
    public static int m124916b() {
        File[] fileArrM124721d = C30711b.m124721d();
        if (fileArrM124721d == null) {
            return 0;
        }
        int i11 = 0;
        for (File file : fileArrM124721d) {
            if (m124913a(file.getAbsolutePath())) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: b */
    public static void m124918b(int i11) {
        if (i11 != 700) {
            return;
        }
        m124926d(false);
    }
}
