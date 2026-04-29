package com.umeng.message.proguard;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.k7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31150k7 {

    /* renamed from: a */
    public static Boolean f120031a;

    /* renamed from: b */
    public static int f120032b;

    /* renamed from: c */
    public static final HandlerC31149k6 f120033c = new HandlerC31149k6(Looper.getMainLooper());

    /* renamed from: a */
    public static void m126765a(int i11, Context context) {
        Boolean bool = f120031a;
        if (bool == null || bool.booleanValue()) {
            String str = Build.MANUFACTURER;
            if ("huawei".equalsIgnoreCase(str) || "honor".equalsIgnoreCase(str)) {
                HandlerC31149k6 handlerC31149k6 = f120033c;
                Message messageObtainMessage = handlerC31149k6.obtainMessage(1);
                messageObtainMessage.arg1 = i11;
                messageObtainMessage.obj = context;
                handlerC31149k6.sendMessage(messageObtainMessage);
            }
        }
    }

    /* renamed from: b */
    public static void m126766b(int i11, Context context) {
        Boolean bool = f120031a;
        if (bool == null || bool.booleanValue()) {
            String str = Build.MANUFACTURER;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if ("oppo".equalsIgnoreCase(str)) {
                AbstractC31173m8.m126781b(new RunnableC31145k2(i11, context));
                return;
            }
            if ("vivo".equalsIgnoreCase(str)) {
                AbstractC31173m8.m126781b(new RunnableC31146k3(i11, context));
            } else if ("huawei".equalsIgnoreCase(str) || "honor".equalsIgnoreCase(str)) {
                AbstractC31173m8.m126781b(new RunnableC31147k4(i11, context));
            }
        }
    }
}
