package com.baidu.mshield.p169x0.p176h;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5094b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.h.b$a */
    public static class a extends Handler {

        /* renamed from: a */
        public final /* synthetic */ String[] f14433a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, String[] strArr) {
            super(looper);
            this.f14433a = strArr;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mInstrumentation");
                declaredField.setAccessible(true);
                this.f14433a[0] = declaredField.get(objInvoke).getClass().getCanonicalName();
                Method declaredMethod = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", null);
                declaredMethod.setAccessible(true);
                this.f14433a[1] = declaredMethod.invoke(null, null).getClass().getCanonicalName();
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
            super.handleMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static String[] m15674a(Context context) {
        String[] strArr = new String[2];
        try {
            if (C5081d.m15596a(context, "plc94", false)) {
                return strArr;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            a aVar = new a(context.getMainLooper(), strArr);
            aVar.sendEmptyMessage(1);
            while (System.currentTimeMillis() - jCurrentTimeMillis < 100) {
                Thread.sleep(10L);
                if (TextUtils.isEmpty(strArr[0]) && TextUtils.isEmpty(strArr[1])) {
                    break;
                }
            }
            aVar.removeCallbacksAndMessages(null);
            C5036a.m15291b(" spend time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            return strArr;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return strArr;
        }
    }

    /* renamed from: e */
    public static int m15678e(Context context) {
        String strM15676c;
        String[] strArrM15674a;
        int callingUid;
        int length;
        try {
            strM15676c = m15676c(context);
            strArrM15674a = m15674a(context);
            try {
                callingUid = Binder.getCallingUid();
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
                callingUid = 0;
            }
            length = String.valueOf(callingUid).length();
        } catch (Throwable th3) {
            C5081d.m15594a(th3);
        }
        if (m15673a(strArrM15674a) && m15672a(strM15676c) && length < 6) {
            return 1;
        }
        if (!(m15673a(strArrM15674a) && m15672a(strM15676c)) && length >= 6) {
            return 2;
        }
        if (m15673a(strArrM15674a)) {
            if (m15672a(strM15676c) && length >= 6) {
                return 3;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static String m15675b(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            boolean z11 = true;
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null || map.size() <= 0) {
                return "";
            }
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : map.keySet()) {
                String string = obj.toString();
                if (obj.toString().length() > 1 && !string.equals(context.getPackageName()) && !string.endsWith("android.webview") && !string.startsWith("com.baidu.")) {
                    context.getPackageManager().getApplicationInfo(obj.toString(), 0);
                    File file = new File("/data/data/" + obj.toString());
                    if (file.exists() && file.canWrite()) {
                        arrayList.add(obj.toString());
                    }
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : arrayList) {
                if (!z11) {
                    stringBuffer.append(";");
                }
                stringBuffer.append(str);
                z11 = false;
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static String m15676c(Context context) {
        try {
            Class clsM15319c = C5041a.m15319c(context);
            if (clsM15319c != null) {
                return clsM15319c.getMethod("getService", String.class).invoke(clsM15319c.newInstance(), "phone").getClass().getCanonicalName();
            }
            return null;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return null;
        }
    }

    /* renamed from: d */
    public static List<String> m15677d(Context context) {
        try {
            List<String> listM15671a = m15671a(context, C5081d.m15613f());
            if (listM15671a != null && listM15671a.size() > 0) {
                Iterator<String> it = listM15671a.iterator();
                while (it.hasNext()) {
                    C5036a.m15291b("vpn app:" + it.next());
                }
            }
            return listM15671a;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m15673a(String[] strArr) {
        String str;
        if (strArr == null) {
            return false;
        }
        try {
            str = strArr[0];
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        if (str != null && !str.equals("android.app.Instrumentation")) {
            return true;
        }
        String str2 = strArr[1];
        if (str2 != null) {
            if (!str2.equals("android.app.ActivityManagerProxy")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m15672a(String str) {
        try {
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !"android.os.BinderProxy".equals(str);
    }

    /* renamed from: a */
    public static List<String> m15671a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (C5043c.m15323a(context, string, 0) != null) {
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return null;
        }
    }
}
