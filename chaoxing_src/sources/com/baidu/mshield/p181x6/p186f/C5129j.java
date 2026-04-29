package com.baidu.mshield.p181x6.p186f;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mshield.p155b.p158c.C5036a;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5129j {
    /* renamed from: a */
    public static String m15984a(String str, String str2, String str3, String str4) {
        try {
            return m15985a(str, str2, str3, str4, false);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: b */
    public static String m15988b(String str, String str2, String str3, String str4) {
        try {
            return m15985a(str, str2, str3, str4, true);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m15985a(String str, String str2, String str3, String str4, boolean z11) {
        try {
            C5036a.m15289a("doExecMethod cn :" + str + ",mn : " + str2 + ", paramTypes : " + str3 + ", paramValues : " + str4 + ", isStaticMethod " + z11);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                String[] strArrSplit = str3.split("#");
                String[] strArrSplit2 = str4.split("#", -1);
                if (strArrSplit.length > 0 && strArrSplit.length == strArrSplit2.length) {
                    Class[] clsArr = new Class[strArrSplit.length];
                    Object[] objArr = new Object[strArrSplit.length];
                    for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                        Object[] objArrM15987a = m15987a(strArrSplit[i11], strArrSplit2[i11]);
                        clsArr[i11] = (Class) objArrM15987a[0];
                        objArr[i11] = objArrM15987a[1];
                    }
                    return m15986a(str, str2, clsArr, objArr, z11);
                }
                C5036a.m15289a("doExecMethod types values length error");
                return "#doExecMethod types values length error";
            }
            return m15986a(str, str2, new Class[0], new Object[0], false);
        } catch (Throwable th2) {
            try {
                C5125f.m15966b(th2);
                return "#" + th2.toString();
            } catch (Throwable th3) {
                C5125f.m15966b(th3);
                return "";
            }
        }
    }

    /* renamed from: a */
    public static String m15986a(String str, String str2, Class[] clsArr, Object[] objArr, boolean z11) {
        Method method;
        Object objInvoke;
        try {
            C5036a.m15289a("doExecMethod cn :" + str + ",mn : " + str2 + ", at : " + clsArr + ", ao : " + objArr + ", isStaticMethod " + z11);
            Class<?> cls = Class.forName(str);
            try {
                method = cls.getDeclaredMethod(str2, clsArr);
            } catch (NoSuchMethodException unused) {
                method = cls.getSuperclass().getMethod(str2, clsArr);
            }
            if (method == null) {
                return "";
            }
            C5036a.m15289a("doExecMethod method exist ");
            if (z11) {
                objInvoke = method.invoke(null, objArr);
            } else {
                objInvoke = method.invoke(cls.newInstance(), objArr);
            }
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (Throwable th2) {
            try {
                C5125f.m15966b(th2);
                return "#" + th2.toString();
            } catch (Throwable th3) {
                C5125f.m15966b(th3);
                return "";
            }
        }
    }

    /* renamed from: a */
    public static Object[] m15987a(String str, String str2) {
        Object[] objArr = new Object[2];
        try {
            if ("byte".equals(str)) {
                objArr[0] = Byte.TYPE;
                objArr[1] = Byte.valueOf(Byte.parseByte(str2));
                return objArr;
            }
            if ("short".equals(str)) {
                objArr[0] = Short.TYPE;
                objArr[1] = Short.valueOf(Short.parseShort(str2));
                return objArr;
            }
            if ("int".equalsIgnoreCase(str)) {
                objArr[0] = Integer.TYPE;
                objArr[1] = Integer.valueOf(Integer.parseInt(str2));
                return objArr;
            }
            if ("long".equalsIgnoreCase(str)) {
                objArr[0] = Long.TYPE;
                objArr[1] = Long.valueOf(Long.parseLong(str2));
                return objArr;
            }
            if (TypedValues.Custom.S_FLOAT.equalsIgnoreCase(str)) {
                objArr[0] = Float.TYPE;
                objArr[1] = Float.valueOf(Float.parseFloat(str2));
                return objArr;
            }
            if ("double".equalsIgnoreCase(str)) {
                objArr[0] = Double.TYPE;
                objArr[1] = Double.valueOf(Double.parseDouble(str2));
                return objArr;
            }
            if ("char".equalsIgnoreCase(str)) {
                objArr[0] = Character.TYPE;
                objArr[1] = Character.valueOf(str2.charAt(0));
                return objArr;
            }
            if (TypedValues.Custom.S_BOOLEAN.equalsIgnoreCase(str)) {
                objArr[0] = Boolean.TYPE;
                objArr[1] = Boolean.valueOf(Boolean.parseBoolean(str2));
                return objArr;
            }
            if ("java.lang.String".equalsIgnoreCase(str)) {
                objArr[0] = String.class;
                objArr[1] = str2;
                return objArr;
            }
            Class.forName(str).newInstance();
            return objArr;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return objArr;
        }
    }
}
