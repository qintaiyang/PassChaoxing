package com.baidu.mshield.p136x0.p143h;

import android.content.Context;
import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.mshield.p136x0.p138d.C4555d;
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
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4568b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.x0.h.b$a */
    public static class a extends Handler {

        /* renamed from: a */
        public final /* synthetic */ String[] f12706a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, String[] strArr) {
            super(looper);
            this.f12706a = strArr;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mInstrumentation");
                declaredField.setAccessible(true);
                this.f12706a[0] = declaredField.get(objInvoke).getClass().getCanonicalName();
                Method declaredMethod = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", null);
                declaredMethod.setAccessible(true);
                this.f12706a[1] = declaredMethod.invoke(null, null).getClass().getCanonicalName();
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
            super.handleMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static String[] m12393a(Context context) {
        String[] strArr = new String[2];
        try {
            if (C4555d.m12315a(context, "plc94", false)) {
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
            C4510a.m12010b(" spend time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "");
            return strArr;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return strArr;
        }
    }

    /* renamed from: e */
    public static int m12397e(Context context) {
        String strM12395c;
        String[] strArrM12393a;
        int callingUid;
        int length;
        try {
            strM12395c = m12395c(context);
            strArrM12393a = m12393a(context);
            try {
                callingUid = Binder.getCallingUid();
            } catch (Throwable th) {
                C4555d.m12313a(th);
                callingUid = 0;
            }
            length = String.valueOf(callingUid).length();
        } catch (Throwable th2) {
            C4555d.m12313a(th2);
        }
        if (m12392a(strArrM12393a) && m12391a(strM12395c) && length < 6) {
            return 1;
        }
        if (!(m12392a(strArrM12393a) && m12391a(strM12395c)) && length >= 6) {
            return 2;
        }
        if (m12392a(strArrM12393a)) {
            if (m12391a(strM12395c) && length >= 6) {
                return 3;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static String m12394b(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            boolean z9 = true;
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
                if (!z9) {
                    stringBuffer.append(C6273f.f19308b);
                }
                stringBuffer.append(str);
                z9 = false;
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    /* renamed from: c */
    public static String m12395c(Context context) {
        try {
            Class clsM12038c = C4515a.m12038c(context);
            if (clsM12038c != null) {
                return clsM12038c.getMethod("getService", String.class).invoke(clsM12038c.newInstance(), "phone").getClass().getCanonicalName();
            }
            return null;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return null;
        }
    }

    /* renamed from: d */
    public static List<String> m12396d(Context context) {
        try {
            List<String> listM12390a = m12390a(context, C4555d.m12332f());
            if (listM12390a != null && listM12390a.size() > 0) {
                Iterator<String> it = listM12390a.iterator();
                while (it.hasNext()) {
                    C4510a.m12010b("vpn app:" + it.next());
                }
            }
            return listM12390a;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m12392a(String[] strArr) {
        String str;
        if (strArr == null) {
            return false;
        }
        try {
            str = strArr[0];
        } catch (Throwable th) {
            C4555d.m12313a(th);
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
    public static boolean m12391a(String str) {
        try {
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !"android.os.BinderProxy".equals(str);
    }

    /* renamed from: a */
    public static List<String> m12390a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                String string = jSONArray.getString(i9);
                if (C4517c.m12042a(context, string, 0) != null) {
                    arrayList.add(string);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return null;
        }
    }
}
