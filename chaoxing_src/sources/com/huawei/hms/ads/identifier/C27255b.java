package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.ads.identifier.AbstractC27257d;
import com.huawei.hms.ads.identifier.AdvertisingIdClient;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Closeable;
import p1096xr.C41468i;

/* renamed from: com.huawei.hms.ads.identifier.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27255b {

    /* renamed from: a */
    private static final Uri f102635a = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid_scp/get").build();

    /* renamed from: b */
    private static final Uri f102636b = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid/query").build();

    /* renamed from: a */
    public static AdvertisingIdClient.Info m109514a(final Context context) {
        if (context == null || !m109515a(context, f102635a)) {
            return null;
        }
        String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid_c");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        final AbstractC27257d.a aVarM109555a = AbstractC27257d.a.m109555a(context);
        String strM109556a = aVarM109555a.m109556a();
        if (TextUtils.isEmpty(strM109556a)) {
            Log.d("InfoProviderUtil", "scp is empty");
            AbstractC27258e.f102656a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (aVarM109555a.m109561c()) {
                        Log.d("InfoProviderUtil", "within key update interval.");
                    } else {
                        aVarM109555a.m109558b();
                        aVarM109555a.m109557a(C27255b.m109519e(context));
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            if (aVarM109555a.m109564e()) {
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            }
            aVarM109555a.m109562d();
            return null;
        }
        String strM109524a = AbstractC27257d.m109524a(string, strM109556a);
        if (!TextUtils.isEmpty(strM109524a)) {
            return new AdvertisingIdClient.Info(strM109524a, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(strM109524a));
        }
        Log.d("InfoProviderUtil", "decrypt oaid failed.");
        AbstractC27258e.f102656a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.b.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                aVarM109555a.m109557a(C27255b.m109519e(context));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return null;
    }

    /* renamed from: b */
    public static AdvertisingIdClient.Info m109516b(Context context) {
        if (context == null || !m109517c(context)) {
            return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(f102636b, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(C41468i.f150785a);
                int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("limit_track");
                String string = cursorQuery.getString(columnIndexOrThrow);
                AdvertisingIdClient.Info info = new AdvertisingIdClient.Info(string, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(string) ? true : Boolean.valueOf(cursorQuery.getString(columnIndexOrThrow2)).booleanValue());
                AbstractC27258e.m109569a(cursorQuery);
                return info;
            }
            AdvertisingIdClient.Info info2 = new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            AbstractC27258e.m109569a(cursorQuery);
            return info2;
        } catch (Throwable th2) {
            try {
                Log.w("InfoProviderUtil", "query oaid via provider ex: " + th2.getClass().getSimpleName());
                AbstractC27258e.m109569a((Closeable) null);
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            } catch (Throwable th3) {
                AbstractC27258e.m109569a((Closeable) null);
                throw th3;
            }
        }
    }

    /* renamed from: a */
    private static boolean m109515a(Context context, Uri uri) {
        Integer numM109572b;
        if (context == null || uri == null || (numM109572b = AbstractC27258e.m109572b(context)) == null || 30462100 > numM109572b.intValue()) {
            return false;
        }
        return AbstractC27258e.m109571a(context, uri);
    }

    /* renamed from: c */
    public static boolean m109517c(Context context) {
        return m109515a(context, f102636b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static String m109519e(Context context) {
        if (context == null) {
            return "";
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(f102635a, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("op_wk"));
            }
            return "";
        } catch (Throwable th2) {
            try {
                Log.w("InfoProviderUtil", "get remote key ex: " + th2.getClass().getSimpleName());
                return "";
            } finally {
                AbstractC27258e.m109569a(cursorQuery);
            }
        }
    }
}
