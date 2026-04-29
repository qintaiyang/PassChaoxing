package com.alibaba.android.arouter.core;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.alibaba.android.arouter.launcher.C3206a;
import com.alibaba.android.arouter.utils.C3213f;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.alibaba.android.arouter.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class InstrumentationC3203b extends Instrumentation {
    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, NoSuchFieldException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        String[] stringArrayExtra;
        Class<?> clsLoadClass = classLoader.loadClass(str);
        Object objNewInstance = clsLoadClass.newInstance();
        if (C3206a.m6385f() && (stringArrayExtra = intent.getStringArrayExtra(C3206a.f5640b)) != null && stringArrayExtra.length > 0) {
            for (String str2 : stringArrayExtra) {
                Object obj = intent.getExtras().get(C3213f.m6448b(str2));
                if (obj != null) {
                    try {
                        Field declaredField = clsLoadClass.getDeclaredField(C3213f.m6448b(str2));
                        declaredField.setAccessible(true);
                        declaredField.set(objNewInstance, obj);
                    } catch (Exception e10) {
                        C3206a.f5643e.error("ARouter::", "Inject values for activity error! [" + e10.getMessage() + "]");
                    }
                }
            }
        }
        return (Activity) objNewInstance;
    }
}
