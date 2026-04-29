package com.unicom.xiaowo.account.shield.p477c;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.unicom.xiaowo.account.shield.ResultListener;
import com.unicom.xiaowo.account.shield.p477c.C31576a;
import com.unicom.xiaowo.account.shield.p479e.C31587f;
import com.unicom.xiaowo.account.shield.p479e.C31588g;
import com.unicom.xiaowo.account.shield.p479e.C31589h;
import com.unicom.xiaowo.account.shield.p479e.C31590i;
import com.unicom.xiaowo.account.shield.p479e.C31593l;
import com.unicom.xiaowo.account.shield.p479e.C31594m;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.unicom.xiaowo.account.shield.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31578c {

    /* renamed from: a */
    private static volatile C31578c f121164a;

    /* renamed from: a */
    public static C31578c m127529a() {
        if (f121164a == null) {
            synchronized (C31578c.class) {
                try {
                    if (f121164a == null) {
                        f121164a = new C31578c();
                    }
                } finally {
                }
            }
        }
        return f121164a;
    }

    /* renamed from: b */
    public static String m127531b() {
        return "5.2.0AR002B1125";
    }

    /* renamed from: b */
    private void m127532b(Context context, String str, String str2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> clsLoadClass = C31590i.m127581a().loadClass(new String(C31594m.m127617b("Y29tLnVuaWNvbS54aWFvd28ubG9naW5jb3JlLlVuaUF1dGhIZWxwZXI=")));
            clsLoadClass.getMethod("init", Context.class, String.class, String.class).invoke(clsLoadClass.getMethod("getInstance", null).invoke(clsLoadClass, null), context, str, str2);
        } catch (Exception e11) {
            e11.printStackTrace();
            C31590i.m127590d(context);
        }
    }

    private C31578c() {
    }

    /* renamed from: a */
    public void m127534a(Context context, String str, String str2) {
        try {
            if (m127530a(context)) {
                m127532b(context, str, str2);
            } else {
                C31590i.m127590d(context);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private boolean m127530a(Context context) throws IOException {
        int i11;
        InputStream inputStreamM127587b = null;
        try {
            try {
                inputStreamM127587b = C31590i.m127587b(context);
                byte[] bArrM127586a = C31590i.m127586a(inputStreamM127587b);
                String strM127584a = C31590i.m127584a(bArrM127586a);
                byte[] bArrM127609a = C31593l.m127609a();
                if (TextUtils.isEmpty(strM127584a)) {
                    i11 = 0;
                } else {
                    if (m127528a("3.0.0A0000B0508", strM127584a) != 1) {
                        C31588g.m127562b("Different SDK");
                    } else if ("3.0.0A0000B0508".compareTo(strM127584a) <= 0) {
                        i11 = 1;
                    }
                    i11 = 0;
                }
                C31588g.m127562b("read " + i11);
                if (i11 == 0) {
                    C31590i.m127588b(context, bArrM127609a);
                } else {
                    C31590i.m127585a(context, bArrM127586a);
                }
                C31590i.m127582a(context, C31590i.m127583a(context));
                C31590i.m127589c(context);
                if (i11 == 0) {
                    C31590i.m127590d(context);
                }
                if (inputStreamM127587b != null) {
                    try {
                        inputStreamM127587b.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                return true;
            } catch (Exception e12) {
                e12.printStackTrace();
                if (inputStreamM127587b != null) {
                    try {
                        inputStreamM127587b.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th2) {
            if (inputStreamM127587b != null) {
                try {
                    inputStreamM127587b.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public void m127533a(Context context, int i11, int i12, final ResultListener resultListener) {
        new C31576a().m127520a(context, i11, i12, new C31576a.a() { // from class: com.unicom.xiaowo.account.shield.c.c.1
            @Override // com.unicom.xiaowo.account.shield.p477c.C31576a.a
            /* renamed from: a */
            public void mo127524a(String str) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    int iOptInt = jSONObject.optInt(AbstractC30272b.JSON_ERRORCODE);
                    String strOptString = jSONObject.optString("resultMsg");
                    if (iOptInt >= 10000 && iOptInt <= 10099) {
                        if (iOptInt == 10000) {
                            strOptString = "" + C31589h.m127569c();
                        }
                        new C31587f().m127559a("" + iOptInt, strOptString);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                resultListener.onResult(str);
            }
        });
    }

    /* renamed from: a */
    public void m127535a(boolean z11) {
        C31588g.m127561a(z11);
    }

    /* renamed from: a */
    private int m127528a(String str, String str2) {
        try {
            byte[] bytes = str.getBytes();
            byte[] bytes2 = str2.getBytes();
            for (int i11 = 0; i11 < 5; i11++) {
                int i12 = 5 + i11;
                if (bytes[i12] != bytes2[i12]) {
                    return 0;
                }
            }
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }
}
