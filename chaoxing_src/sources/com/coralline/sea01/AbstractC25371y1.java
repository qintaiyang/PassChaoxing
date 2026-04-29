package com.coralline.sea01;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.io.Closeable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25371y1 {

    /* renamed from: a */
    public static final ThreadPoolExecutor f96561a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: a */
    public static Integer m103702a(Context context) {
        Bundle bundle;
        Object obj;
        if (context == null) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(C25358u0.m103658b(context), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("ppskit_ver_code")) != null) {
                return Integer.valueOf(obj.toString());
            }
            return null;
        } catch (Throwable th2) {
            StringBuilder sbM103473a = C25291a.m103473a("getPpsKitVerCode ex: ");
            sbM103473a.append(th2.getClass().getSimpleName());
            Log.i("StmUt", sbM103473a.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m103703a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("close ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("StmUt", sbM103473a.toString());
            }
        }
    }

    /* renamed from: b */
    public static Context m103704b(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.createDeviceProtectedStorageContext() : context;
    }
}
