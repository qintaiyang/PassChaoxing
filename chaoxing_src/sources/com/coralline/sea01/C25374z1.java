package com.coralline.sea01;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.coralline.sea01.AbstractC25368x1;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.oaid2.repeackage.com.huawei.hms.ads.identifier.AdvertisingIdClient;
import java.io.Closeable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25374z1 {

    /* renamed from: a */
    public static final Uri f96573a = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid_scp/get").build();

    /* renamed from: b */
    public static final Uri f96574b = new Uri.Builder().scheme("content").authority("com.huawei.hwid.pps.apiprovider").path("/oaid/query").build();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.z1$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ AbstractC25368x1.a f96575a;

        /* renamed from: b */
        public final /* synthetic */ Context f96576b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(AbstractC25368x1.a aVar, Context context) {
            this.f96575a = aVar;
            this.f96576b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f96575a.m103690b()) {
                Log.d("InfoProviderUtil", "within key update interval.");
            } else {
                this.f96575a.m103691c();
                this.f96575a.m103692c(C25374z1.m103714a(this.f96576b));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.z1$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ AbstractC25368x1.a f96577a;

        /* renamed from: b */
        public final /* synthetic */ Context f96578b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(AbstractC25368x1.a aVar, Context context) {
            this.f96577a = aVar;
            this.f96578b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f96577a.m103692c(C25374z1.m103714a(this.f96578b));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static String m103714a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(f96573a, null, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("op_wk"));
                AbstractC25371y1.m103703a(cursorQuery);
                return string;
            }
            AbstractC25371y1.m103703a(cursorQuery);
            return "";
        } catch (Throwable th2) {
            try {
                Log.w("InfoProviderUtil", "get remote key ex: " + th2.getClass().getSimpleName());
                return "";
            } finally {
                AbstractC25371y1.m103703a((Closeable) null);
            }
        }
    }

    /* renamed from: b */
    public static AdvertisingIdClient.Info m103716b(Context context) {
        if (context == null || !m103715a(context, f96573a)) {
            return null;
        }
        String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid_c");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        AbstractC25368x1.a aVarM103686a = AbstractC25368x1.a.m103686a(context);
        String strM103693d = aVarM103686a.m103693d();
        if (TextUtils.isEmpty(strM103693d)) {
            Log.d("InfoProviderUtil", "scp is empty");
            AbstractC25371y1.f96561a.execute(new a(aVarM103686a, context));
            if (aVarM103686a.m103698h()) {
                return new AdvertisingIdClient.Info("00000000-0000-0000-0000-000000000000", true);
            }
            aVarM103686a.m103687a();
            return null;
        }
        String strM103669a = AbstractC25368x1.m103669a(string, strM103693d);
        if (!TextUtils.isEmpty(strM103669a)) {
            return new AdvertisingIdClient.Info(strM103669a, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(strM103669a));
        }
        Log.d("InfoProviderUtil", "decrypt oaid failed.");
        AbstractC25371y1.f96561a.execute(new b(aVarM103686a, context));
        return null;
    }

    /* renamed from: a */
    public static boolean m103715a(Context context, Uri uri) {
        Integer numM103702a;
        if (context == null || uri == null || (numM103702a = AbstractC25371y1.m103702a(context)) == null || 30462100 > numM103702a.intValue()) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(uri.getAuthority(), 0);
        if (providerInfoResolveContentProvider == null) {
            Log.e("StmUt", "verify provider invalid param");
            return false;
        }
        ApplicationInfo applicationInfo = providerInfoResolveContentProvider.applicationInfo;
        if (applicationInfo != null) {
            String str = applicationInfo.packageName;
            if (!TextUtils.isEmpty(str) && (packageManager.checkSignatures(context.getPackageName(), str) == 0 || (applicationInfo.flags & 1) == 1)) {
                return true;
            }
        }
        return false;
    }
}
