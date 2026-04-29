package com.baidu.mshield.p148x6.p153f;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mshield.p122b.p125c.C4510a;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4603j {
    /* renamed from: a */
    public static String m12703a(String str, String str2, String str3, String str4) {
        try {
            return m12704a(str, str2, str3, str4, false);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: b */
    public static String m12707b(String str, String str2, String str3, String str4) {
        try {
            return m12704a(str, str2, str3, str4, true);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m12704a(String str, String str2, String str3, String str4, boolean z9) {
        try {
            C4510a.m12008a("doExecMethod cn :" + str + ",mn : " + str2 + ", paramTypes : " + str3 + ", paramValues : " + str4 + ", isStaticMethod " + z9);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                String[] strArrSplit = str3.split("#");
                String[] strArrSplit2 = str4.split("#", -1);
                if (strArrSplit.length > 0 && strArrSplit.length == strArrSplit2.length) {
                    Class[] clsArr = new Class[strArrSplit.length];
                    Object[] objArr = new Object[strArrSplit.length];
                    for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                        Object[] objArrM12706a = m12706a(strArrSplit[i9], strArrSplit2[i9]);
                        clsArr[i9] = (Class) objArrM12706a[0];
                        objArr[i9] = objArrM12706a[1];
                    }
                    return m12705a(str, str2, clsArr, objArr, z9);
                }
                C4510a.m12008a("doExecMethod types values length error");
                return "#doExecMethod types values length error";
            }
            return m12705a(str, str2, new Class[0], new Object[0], false);
        } catch (Throwable th) {
            try {
                C4599f.m12685b(th);
                return "#" + th.toString();
            } catch (Throwable th2) {
                C4599f.m12685b(th2);
                return "";
            }
        }
    }

    /* renamed from: a */
    public static String m12705a(String str, String str2, Class[] clsArr, Object[] objArr, boolean z9) {
        Method method;
        Object objInvoke;
        try {
            C4510a.m12008a("doExecMethod cn :" + str + ",mn : " + str2 + ", at : " + clsArr + ", ao : " + objArr + ", isStaticMethod " + z9);
            Class<?> cls = Class.forName(str);
            try {
                method = cls.getDeclaredMethod(str2, clsArr);
            } catch (NoSuchMethodException unused) {
                method = cls.getSuperclass().getMethod(str2, clsArr);
            }
            if (method == null) {
                return "";
            }
            C4510a.m12008a("doExecMethod method exist ");
            if (z9) {
                objInvoke = method.invoke(null, objArr);
            } else {
                objInvoke = method.invoke(cls.newInstance(), objArr);
            }
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (Throwable th) {
            try {
                C4599f.m12685b(th);
                return "#" + th.toString();
            } catch (Throwable th2) {
                C4599f.m12685b(th2);
                return "";
            }
        }
    }

    /* renamed from: a */
    public static Object[] m12706a(String str, String str2) {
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
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return objArr;
        }
    }
}
