package com.baidu.mshield.p181x6.p183c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.xclient.gdid.C5371a;
import com.xiaomi.mipush.sdk.Constants;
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
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5108a {
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static String m15866a(Context context) {
        return "";
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* renamed from: b */
    public static String m15872b(Context context) {
        return "";
    }

    /* renamed from: c */
    public static void m15877c(int i11, String str, String str2, String str3, List<String> list) {
        try {
            C5036a.m15291b("hanldeEmulatorData13===" + i11 + ";" + str + ";" + str2 + ";" + str3);
            if (i11 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (1 == m15865a(str, strArrSplit[0], strArrSplit.length == 2 ? strArrSplit[1].replace("$", "#") : null)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: d */
    public static void m15880d(int i11, String str, String str2, String str3, List<String> list) {
        try {
            C5036a.m15291b("hanldeEmulatorData14===" + i11 + ";" + str + ";" + str2 + ";" + str3);
            if (i11 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (strArrSplit.length != 2) {
                    return;
                }
                String str4 = (String) C5371a.m16960a(16, str, strArrSplit[0], new long[]{Long.valueOf(strArrSplit[1]).longValue(), m15876c(str)});
                C5036a.m15291b("GH jniCtl ===" + str4);
                if ("1".equals(str4)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: e */
    public static void m15883e(int i11, String str, String str2, String str3, List<String> list) {
        try {
            if (i11 == 1) {
                if (!m15885f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 == 2) {
                if (m15885f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 != 6 || TextUtils.isEmpty(str3)) {
                return;
            }
            if (str.contains("?")) {
                if (!m15871a(str, str3, 2) || list.contains(str2)) {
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
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: f */
    public static void m15884f(int i11, String str, String str2, String str3, List<String> list) {
        try {
            if (i11 == 1) {
                if (TextUtils.isEmpty(m15879d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 == 2) {
                if (!TextUtils.isEmpty(m15879d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 == 3) {
                String strM15879d = m15879d(str);
                if (TextUtils.isEmpty(strM15879d) || TextUtils.isEmpty(str3) || !strM15879d.contains(str3) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 != 4 || TextUtils.isEmpty(str)) {
                return;
            }
            String strM15879d2 = m15879d(str);
            if (TextUtils.isEmpty(strM15879d2) || TextUtils.isEmpty(str3) || !strM15879d2.startsWith(str3) || list.contains(str2)) {
                return;
            }
            list.add(str2);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static List<String> m15868a(String str) {
        String strValueOf;
        int i11;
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
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i12);
                try {
                    strValueOf = String.valueOf(jSONObject.getInt("eid"));
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                    strValueOf = null;
                }
                int i13 = -1;
                try {
                    i11 = jSONObject.getInt("pattern");
                } catch (Throwable th3) {
                    C5125f.m15966b(th3);
                    i11 = -1;
                }
                try {
                    string = jSONObject.getString(MapController.ITEM_LAYER_TAG);
                } catch (Throwable th4) {
                    C5125f.m15966b(th4);
                    string = null;
                }
                try {
                    i13 = jSONObject.getInt("type");
                } catch (Throwable th5) {
                    C5125f.m15966b(th5);
                }
                try {
                    string2 = jSONObject.getString("value");
                } catch (Throwable th6) {
                    C5125f.m15966b(th6);
                    string2 = null;
                }
                if (i13 == 0 && !TextUtils.isEmpty(string)) {
                    m15869a(i11, string, strValueOf, string2, arrayList);
                } else if (i13 == 1 && !TextUtils.isEmpty(string)) {
                    m15874b(i11, string, strValueOf, string2, arrayList);
                } else if (i13 == 2 && !TextUtils.isEmpty(string)) {
                    m15883e(i11, string, strValueOf, string2, arrayList);
                } else if (i13 == 3 && !TextUtils.isEmpty(string)) {
                    m15884f(i11, string, strValueOf, string2, arrayList);
                } else if (i13 == 4 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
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
                                        String strM15867a = m15867a(line, string);
                                        if (!TextUtils.isEmpty(strM15867a) && strM15867a.startsWith(string2)) {
                                            if (!arrayList.contains(strValueOf)) {
                                                arrayList.add(strValueOf);
                                            }
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    try {
                                        C5125f.m15966b(th);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    } catch (Throwable th8) {
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        throw th8;
                                    }
                                }
                            }
                            fileReader.close();
                            bufferedReader.close();
                        } catch (Throwable th9) {
                            th = th9;
                            bufferedReader = null;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        fileReader = null;
                        bufferedReader = null;
                    }
                } else if (i13 == 13 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m15877c(i11, string, strValueOf, string2, arrayList);
                } else if (i13 == 14 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m15880d(i11, string, strValueOf, string2, arrayList);
                }
            }
            return arrayList;
        } catch (Throwable th11) {
            C5125f.m15966b(th11);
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
    public static void m15874b(int i11, String str, String str2, String str3, List<String> list) {
        BufferedReader bufferedReader;
        try {
            if (i11 == 1) {
                if (!m15885f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 == 2) {
                if (m15885f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i11 != 3 || TextUtils.isEmpty(str3)) {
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
                        } catch (Throwable th2) {
                            bufferedReader = bufferedReader2;
                            th = th2;
                            fileReader = fileReader2;
                            try {
                                C5125f.m15966b(th);
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th3;
                            }
                        }
                    }
                    fileReader2.close();
                    bufferedReader2.close();
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
            }
        } catch (Throwable th6) {
            C5125f.m15966b(th6);
        }
    }

    /* renamed from: c */
    public static long m15876c(String str) {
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
            long jM15882e = !TextUtils.isEmpty(line) ? m15882e(line.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[0]) : 0L;
            randomAccessFile.close();
            return jM15882e;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: d */
    public static String m15879d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class).invoke(cls, str);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return null;
        }
    }

    /* renamed from: d */
    public static void m15881d(int i11, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C5036a.m15291b("hanldeEmulatorData9 item=" + str);
            String str4 = (String) C5371a.m16960a(10, str, str3, (Object) null);
            C5036a.m15291b("hanldeEmulatorData9 prop=" + str4);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(str2, str4);
            } else {
                jSONObject.put(str2, "");
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: c */
    public static void m15878c(int i11, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C5036a.m15291b("hanldeEmulatorData20 item=" + str);
            if (i11 == 0) {
                String str4 = (String) C5371a.m16960a(24, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C5036a.m15291b("hanldeEmulatorData20 pat=0, jniRet=" + str4);
                return;
            }
            if (i11 == 2) {
                String str5 = (String) C5371a.m16960a(25, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C5036a.m15291b("hanldeEmulatorData20 pat=2, jniRet=" + str5);
                return;
            }
            if (i11 == 3) {
                String str6 = (String) C5371a.m16960a(26, str, str3, (Object) null);
                jSONObject.put(str2, str6);
                C5036a.m15291b("hanldeEmulatorData20 pat=3, jniRet=" + str6);
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: e */
    public static long m15882e(String str) {
        try {
            return Long.valueOf(str, 16).longValue();
        } catch (NumberFormatException e11) {
            C5125f.m15966b(e11);
            return -2147483648L;
        }
    }

    /* renamed from: f */
    public static boolean m15885f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strM16962a = C5371a.m16962a(str);
            C5036a.m15291b("GH getFileInode===" + strM16962a);
            return !"-1".equals(new JSONObject(strM16962a).optString("0"));
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return false;
        }
    }

    /* renamed from: b */
    public static JSONObject m15873b(String str) {
        String strValueOf;
        int i11;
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
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i12);
                try {
                    strValueOf = String.valueOf(jSONObject2.getInt("eid"));
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                    strValueOf = null;
                }
                int i13 = -1;
                try {
                    i11 = jSONObject2.getInt("pattern");
                } catch (Throwable th3) {
                    C5125f.m15966b(th3);
                    i11 = -1;
                }
                try {
                    string = jSONObject2.getString(MapController.ITEM_LAYER_TAG);
                } catch (Throwable th4) {
                    C5125f.m15966b(th4);
                    string = null;
                }
                try {
                    i13 = jSONObject2.getInt("type");
                } catch (Throwable th5) {
                    C5125f.m15966b(th5);
                }
                try {
                    string2 = jSONObject2.getString("value");
                } catch (Throwable th6) {
                    C5125f.m15966b(th6);
                    string2 = null;
                }
                if (i13 == 9 && !TextUtils.isEmpty(string)) {
                    m15881d(i11, string, strValueOf, string2, jSONObject);
                } else if (i13 == 11 && !TextUtils.isEmpty(string)) {
                    m15870a(i11, string, strValueOf, string2, jSONObject);
                } else if (i13 == 12 && !TextUtils.isEmpty(string)) {
                    m15875b(i11, string, strValueOf, string2, jSONObject);
                } else if (i13 == 20 && !TextUtils.isEmpty(string)) {
                    m15878c(i11, string, strValueOf, string2, jSONObject);
                }
            }
            return jSONObject;
        } catch (Throwable th7) {
            C5125f.m15966b(th7);
            return null;
        }
    }

    /* renamed from: a */
    public static void m15869a(int i11, String str, String str2, String str3, List<String> list) {
        try {
            if (i11 == 1) {
                if (str.contains("/")) {
                    try {
                        Class.forName(str.replace("/", C3734b.f7400h), false, ClassLoader.getSystemClassLoader());
                        list.add(str2);
                        return;
                    } catch (ClassNotFoundException e11) {
                        C5125f.m15966b(e11);
                        return;
                    }
                }
                return;
            }
            if (i11 == 2) {
                try {
                    Class.forName(str.replace("/", C3734b.f7400h), false, ClassLoader.getSystemClassLoader());
                    return;
                } catch (ClassNotFoundException e12) {
                    C5125f.m15966b(e12);
                    list.add(str2);
                    return;
                }
            }
            return;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
        C5125f.m15966b(th2);
    }

    /* renamed from: b */
    public static void m15875b(int i11, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C5036a.m15291b("hanldeEmulatorData12 item=" + str);
            C5036a.m15291b("hanldeEmulatorData12 value=" + str3);
            if (i11 == 0) {
                String str4 = (String) C5371a.m16960a(23, str, Integer.valueOf(Integer.parseInt(str3)), (Object) null);
                jSONObject.put(str2, str4);
                C5036a.m15291b("hanldeEmulatorData12 pat=0, jniRet=" + str4);
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public static boolean m15871a(String str, String str2, int i11) {
        int i12 = i11 - 1;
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
                        if ((name == null || !name.equals(C3734b.f7400h)) && ((name == null || !name.equals("..")) && i11 > 0)) {
                            File file2 = new File(strReplaceAll, file.getName());
                            if (file2.isDirectory()) {
                                return m15871a(file2.getAbsolutePath(), str2, i12);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m15867a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(?i)" + str2 + "\t*: (.*)").matcher(str);
            if (matcher.matches()) {
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static int m15865a(String str, String str2, String str3) {
        Method declaredMethod;
        String[] strArrSplit;
        C5036a.m15291b("getAPH===" + str + ";" + str2 + ";" + str3);
        try {
            Class<?> cls = Class.forName(str);
            if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split("#")) != null && strArrSplit.length > 0) {
                Class<?>[] clsArr = new Class[strArrSplit.length];
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    clsArr[i11] = Class.forName(strArrSplit[i11]);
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
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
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
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
            C5036a.m15291b("getAPH exe===" + th3);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m15870a(int i11, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C5036a.m15291b("hanldeEmulatorData11 item=" + str);
            if (i11 == 0) {
                String str4 = (String) C5371a.m16960a(21, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C5036a.m15291b("hanldeEmulatorData11 pat=0, jniRet=" + str4);
                return;
            }
            if (i11 == 1) {
                String str5 = (String) C5371a.m16960a(22, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C5036a.m15291b("hanldeEmulatorData11 pat=1, jniRet=" + str5);
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }
}
