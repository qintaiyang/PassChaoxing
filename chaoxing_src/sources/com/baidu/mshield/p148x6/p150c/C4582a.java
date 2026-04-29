package com.baidu.mshield.p148x6.p150c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3209b;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.xclient.gdid.C4845a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4582a {
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static String m12585a(Context context) {
        return "";
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* renamed from: b */
    public static String m12591b(Context context) {
        return "";
    }

    /* renamed from: c */
    public static void m12596c(int i9, String str, String str2, String str3, List<String> list) {
        try {
            C4510a.m12010b("hanldeEmulatorData13===" + i9 + C6273f.f19308b + str + C6273f.f19308b + str2 + C6273f.f19308b + str3);
            if (i9 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (1 == m12584a(str, strArrSplit[0], strArrSplit.length == 2 ? strArrSplit[1].replace("$", "#") : null)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: d */
    public static void m12599d(int i9, String str, String str2, String str3, List<String> list) {
        try {
            C4510a.m12010b("hanldeEmulatorData14===" + i9 + C6273f.f19308b + str + C6273f.f19308b + str2 + C6273f.f19308b + str3);
            if (i9 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (strArrSplit.length != 2) {
                    return;
                }
                String str4 = (String) C4845a.m13679a(16, str, strArrSplit[0], new long[]{Long.valueOf(strArrSplit[1]).longValue(), m12595c(str)});
                C4510a.m12010b("GH jniCtl ===" + str4);
                if ("1".equals(str4)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: e */
    public static void m12602e(int i9, String str, String str2, String str3, List<String> list) {
        try {
            if (i9 == 1) {
                if (!m12604f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 == 2) {
                if (m12604f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 != 6 || TextUtils.isEmpty(str3)) {
                return;
            }
            if (str.contains("?")) {
                if (!m12590a(str, str3, 2) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (name != null && name.contains(str3)) {
                    if (list.contains(str2)) {
                        return;
                    }
                    list.add(str2);
                    return;
                }
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: f */
    public static void m12603f(int i9, String str, String str2, String str3, List<String> list) {
        try {
            if (i9 == 1) {
                if (TextUtils.isEmpty(m12598d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 == 2) {
                if (!TextUtils.isEmpty(m12598d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 == 3) {
                String strM12598d = m12598d(str);
                if (TextUtils.isEmpty(strM12598d) || TextUtils.isEmpty(str3) || !strM12598d.contains(str3) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 != 4 || TextUtils.isEmpty(str)) {
                return;
            }
            String strM12598d2 = m12598d(str);
            if (TextUtils.isEmpty(strM12598d2) || TextUtils.isEmpty(str3) || !strM12598d2.startsWith(str3) || list.contains(str2)) {
                return;
            }
            list.add(str2);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static List<String> m12587a(String str) {
        String strValueOf;
        int i9;
        String string;
        String string2;
        FileReader fileReader;
        BufferedReader bufferedReader;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                try {
                    strValueOf = String.valueOf(jSONObject.getInt("eid"));
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                    strValueOf = null;
                }
                int i11 = -1;
                try {
                    i9 = jSONObject.getInt("pattern");
                } catch (Throwable th2) {
                    C4599f.m12685b(th2);
                    i9 = -1;
                }
                try {
                    string = jSONObject.getString(MapController.ITEM_LAYER_TAG);
                } catch (Throwable th3) {
                    C4599f.m12685b(th3);
                    string = null;
                }
                try {
                    i11 = jSONObject.getInt("type");
                } catch (Throwable th4) {
                    C4599f.m12685b(th4);
                }
                try {
                    string2 = jSONObject.getString("value");
                } catch (Throwable th5) {
                    C4599f.m12685b(th5);
                    string2 = null;
                }
                if (i11 == 0 && !TextUtils.isEmpty(string)) {
                    m12588a(i9, string, strValueOf, string2, arrayList);
                } else if (i11 == 1 && !TextUtils.isEmpty(string)) {
                    m12593b(i9, string, strValueOf, string2, arrayList);
                } else if (i11 == 2 && !TextUtils.isEmpty(string)) {
                    m12602e(i9, string, strValueOf, string2, arrayList);
                } else if (i11 == 3 && !TextUtils.isEmpty(string)) {
                    m12603f(i9, string, strValueOf, string2, arrayList);
                } else if (i11 == 4 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    try {
                        fileReader = new FileReader(new File("/proc/cpuinfo"));
                        try {
                            bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.contains(string)) {
                                        String strM12586a = m12586a(line, string);
                                        if (!TextUtils.isEmpty(strM12586a) && strM12586a.startsWith(string2)) {
                                            if (!arrayList.contains(strValueOf)) {
                                                arrayList.add(strValueOf);
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    try {
                                        C4599f.m12685b(th);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    } catch (Throwable th7) {
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        throw th7;
                                    }
                                }
                            }
                            fileReader.close();
                            bufferedReader.close();
                        } catch (Throwable th8) {
                            th = th8;
                            bufferedReader = null;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        fileReader = null;
                        bufferedReader = null;
                    }
                } else if (i11 == 13 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m12596c(i9, string, strValueOf, string2, arrayList);
                } else if (i11 == 14 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m12599d(i9, string, strValueOf, string2, arrayList);
                }
            }
            return arrayList;
        } catch (Throwable th10) {
            C4599f.m12685b(th10);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
    
        if (r6.contains(r4) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        r6.add(r4);
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m12593b(int i9, String str, String str2, String str3, List<String> list) {
        BufferedReader bufferedReader;
        try {
            if (i9 == 1) {
                if (!m12604f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 == 2) {
                if (m12604f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i9 != 3 || TextUtils.isEmpty(str3)) {
                return;
            }
            FileReader fileReader = null;
            try {
                FileReader fileReader2 = new FileReader(new File(str));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            } else if (line.contains(str3)) {
                                break;
                            }
                        } catch (Throwable th) {
                            bufferedReader = bufferedReader2;
                            th = th;
                            fileReader = fileReader2;
                            try {
                                C4599f.m12685b(th);
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th2;
                            }
                        }
                    }
                    fileReader2.close();
                    bufferedReader2.close();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            C4599f.m12685b(th5);
        }
    }

    /* renamed from: c */
    public static long m12595c(String str) {
        String line;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("proc/self/maps", "r");
            do {
                line = randomAccessFile.readLine();
                if (line == null) {
                    break;
                }
                line = line.trim();
            } while (!line.endsWith(str));
            long jM12601e = !TextUtils.isEmpty(line) ? m12601e(line.split("-")[0]) : 0L;
            randomAccessFile.close();
            return jM12601e;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: d */
    public static String m12598d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return null;
        }
    }

    /* renamed from: d */
    public static void m12600d(int i9, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4510a.m12010b("hanldeEmulatorData9 item=" + str);
            String str4 = (String) C4845a.m13679a(10, str, str3, (Object) null);
            C4510a.m12010b("hanldeEmulatorData9 prop=" + str4);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(str2, str4);
            } else {
                jSONObject.put(str2, "");
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: c */
    public static void m12597c(int i9, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4510a.m12010b("hanldeEmulatorData20 item=" + str);
            if (i9 == 0) {
                String str4 = (String) C4845a.m13679a(24, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C4510a.m12010b("hanldeEmulatorData20 pat=0, jniRet=" + str4);
                return;
            }
            if (i9 == 2) {
                String str5 = (String) C4845a.m13679a(25, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C4510a.m12010b("hanldeEmulatorData20 pat=2, jniRet=" + str5);
                return;
            }
            if (i9 == 3) {
                String str6 = (String) C4845a.m13679a(26, str, str3, (Object) null);
                jSONObject.put(str2, str6);
                C4510a.m12010b("hanldeEmulatorData20 pat=3, jniRet=" + str6);
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: e */
    public static long m12601e(String str) {
        try {
            return Long.valueOf(str, 16).longValue();
        } catch (NumberFormatException e10) {
            C4599f.m12685b(e10);
            return -2147483648L;
        }
    }

    /* renamed from: f */
    public static boolean m12604f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strM13681a = C4845a.m13681a(str);
            C4510a.m12010b("GH getFileInode===" + strM13681a);
            return !"-1".equals(new JSONObject(strM13681a).optString("0"));
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return false;
        }
    }

    /* renamed from: b */
    public static JSONObject m12592b(String str) {
        String strValueOf;
        int i9;
        String string;
        String string2;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                try {
                    strValueOf = String.valueOf(jSONObject2.getInt("eid"));
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                    strValueOf = null;
                }
                int i11 = -1;
                try {
                    i9 = jSONObject2.getInt("pattern");
                } catch (Throwable th2) {
                    C4599f.m12685b(th2);
                    i9 = -1;
                }
                try {
                    string = jSONObject2.getString(MapController.ITEM_LAYER_TAG);
                } catch (Throwable th3) {
                    C4599f.m12685b(th3);
                    string = null;
                }
                try {
                    i11 = jSONObject2.getInt("type");
                } catch (Throwable th4) {
                    C4599f.m12685b(th4);
                }
                try {
                    string2 = jSONObject2.getString("value");
                } catch (Throwable th5) {
                    C4599f.m12685b(th5);
                    string2 = null;
                }
                if (i11 == 9 && !TextUtils.isEmpty(string)) {
                    m12600d(i9, string, strValueOf, string2, jSONObject);
                } else if (i11 == 11 && !TextUtils.isEmpty(string)) {
                    m12589a(i9, string, strValueOf, string2, jSONObject);
                } else if (i11 == 12 && !TextUtils.isEmpty(string)) {
                    m12594b(i9, string, strValueOf, string2, jSONObject);
                } else if (i11 == 20 && !TextUtils.isEmpty(string)) {
                    m12597c(i9, string, strValueOf, string2, jSONObject);
                }
            }
            return jSONObject;
        } catch (Throwable th6) {
            C4599f.m12685b(th6);
            return null;
        }
    }

    /* renamed from: a */
    public static void m12588a(int i9, String str, String str2, String str3, List<String> list) {
        try {
            if (i9 == 1) {
                if (str.contains("/")) {
                    try {
                        Class.forName(str.replace("/", C3209b.f5673h), false, ClassLoader.getSystemClassLoader());
                        list.add(str2);
                        return;
                    } catch (ClassNotFoundException e10) {
                        C4599f.m12685b(e10);
                        return;
                    }
                }
                return;
            }
            if (i9 == 2) {
                try {
                    Class.forName(str.replace("/", C3209b.f5673h), false, ClassLoader.getSystemClassLoader());
                    return;
                } catch (ClassNotFoundException e11) {
                    C4599f.m12685b(e11);
                    list.add(str2);
                    return;
                }
            }
            return;
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
        C4599f.m12685b(th);
    }

    /* renamed from: b */
    public static void m12594b(int i9, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4510a.m12010b("hanldeEmulatorData12 item=" + str);
            C4510a.m12010b("hanldeEmulatorData12 value=" + str3);
            if (i9 == 0) {
                String str4 = (String) C4845a.m13679a(23, str, Integer.valueOf(Integer.parseInt(str3)), (Object) null);
                jSONObject.put(str2, str4);
                C4510a.m12010b("hanldeEmulatorData12 pat=0, jniRet=" + str4);
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public static boolean m12590a(String str, String str2, int i9) {
        int i10 = i9 - 1;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strReplaceAll = str.replaceAll("\\?", "");
                File[] fileArrListFiles = new File(strReplaceAll).listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        if (name != null && name.contains(str2)) {
                            return true;
                        }
                        if ((name == null || !name.equals(C3209b.f5673h)) && ((name == null || !name.equals("..")) && i9 > 0)) {
                            File file2 = new File(strReplaceAll, file.getName());
                            if (file2.isDirectory()) {
                                return m12590a(file2.getAbsolutePath(), str2, i10);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m12586a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(?i)" + str2 + "\t*: (.*)").matcher(str);
            if (matcher.matches()) {
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return null;
        }
    }

    /* renamed from: a */
    public static int m12584a(String str, String str2, String str3) {
        Method declaredMethod;
        String[] strArrSplit;
        C4510a.m12010b("getAPH===" + str + C6273f.f19308b + str2 + C6273f.f19308b + str3);
        try {
            Class<?> cls = Class.forName(str);
            if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split("#")) != null && strArrSplit.length > 0) {
                Class<?>[] clsArr = new Class[strArrSplit.length];
                for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                    clsArr[i9] = Class.forName(strArrSplit[i9]);
                }
                declaredMethod = cls.getDeclaredMethod(str2, clsArr);
            } else {
                declaredMethod = cls.getDeclaredMethod(str2, null);
            }
            if (declaredMethod != null) {
                if (Modifier.isNative(declaredMethod.getModifiers())) {
                    return 1;
                }
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
        try {
            Field declaredField = Class.forName("de.robv.android.xposed.XposedHelpers", true, ClassLoader.getSystemClassLoader()).getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            HashMap map = (HashMap) declaredField.get(null);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("#");
            stringBuffer.append(str2);
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (((String) it.next()).contains(stringBuffer.toString())) {
                    return 1;
                }
            }
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
            C4510a.m12010b("getAPH exe===" + th2);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m12589a(int i9, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4510a.m12010b("hanldeEmulatorData11 item=" + str);
            if (i9 == 0) {
                String str4 = (String) C4845a.m13679a(21, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C4510a.m12010b("hanldeEmulatorData11 pat=0, jniRet=" + str4);
                return;
            }
            if (i9 == 1) {
                String str5 = (String) C4845a.m13679a(22, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C4510a.m12010b("hanldeEmulatorData11 pat=1, jniRet=" + str5);
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }
}
