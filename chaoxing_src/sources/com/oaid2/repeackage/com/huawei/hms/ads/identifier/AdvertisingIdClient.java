package com.oaid2.repeackage.com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.coralline.sea01.AbstractC25371y1;
import com.coralline.sea01.C25291a;
import com.coralline.sea01.C25294a2;
import com.coralline.sea01.C25358u0;
import com.coralline.sea01.C25374z1;
import com.coralline.sea01.ServiceConnectionC25302c2;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Closeable;
import java.io.IOException;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AdvertisingIdClient {
    public static final String SETTINGS_AD_ID = "pps_oaid";
    public static final String SETTINGS_TRACK_LIMIT = "pps_track_limit";
    public static final String TAG = "AdvertisingIdClient";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public static final class Info {
        public final String advertisingId;
        public final boolean limitAdTrackingEnabled;

        @Keep
        public String getId() {
            return this.advertisingId;
        }

        @Keep
        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }

        @Keep
        public Info(String str, boolean z11) {
            this.advertisingId = str;
            this.limitAdTrackingEnabled = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.oaid2.repeackage.com.huawei.hms.ads.identifier.AdvertisingIdClient$a */
    public static class RunnableC29840a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f113057a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC29840a(Context context) {
            this.f113057a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AdvertisingIdClient.requestAdvertisingIdInfo(this.f113057a);
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("update Id err: ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("AdIdClient", sbM103473a.toString());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Keep
    public static boolean isAdvertisingIdAvailable(Context context) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(C25358u0.m103658b(context), 128);
            new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(C25358u0.m103658b(context));
            return !r1.queryIntentServices(r2, 0).isEmpty();
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    @Keep
    public static Info getAdvertisingIdInfo(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (!TextUtils.isEmpty(Settings.Global.getString(context.getContentResolver(), "pps_oaid_c"))) {
                    Info infoM103716b = C25374z1.m103716b(context);
                    return infoM103716b != null ? infoM103716b : requestAdvertisingIdInfo(context);
                }
                String string = Settings.Global.getString(context.getContentResolver(), SETTINGS_AD_ID);
                String string2 = Settings.Global.getString(context.getContentResolver(), SETTINGS_TRACK_LIMIT);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    updateAdvertisingIdInfo(context);
                    return new Info(string, Boolean.valueOf(string2).booleanValue());
                }
            } catch (Throwable th2) {
                StringBuilder sbM103473a = C25291a.m103473a("get Id err: ");
                sbM103473a.append(th2.getClass().getSimpleName());
                Log.w("AdIdClient", sbM103473a.toString());
            }
        }
        return requestAdvertisingIdInfo(context);
    }

    /* JADX WARN: Finally extract failed */
    public static Info requestAdvertisingIdInfo(Context context) {
        Info info;
        Uri uri = C25374z1.f96574b;
        if (!C25374z1.m103715a(context, uri)) {
            Log.i(TAG, "requestAdvertisingIdInfo via aidl");
            return getIdInfoViaAIDL(context);
        }
        Log.i(TAG, "requestAdvertisingIdInfo via provider");
        if (context == null || !C25374z1.m103715a(context, uri)) {
            return new Info("00000000-0000-0000-0000-000000000000", true);
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                info = new Info("00000000-0000-0000-0000-000000000000", true);
            } else {
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(C41468i.f150785a);
                int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("limit_track");
                String string = cursorQuery.getString(columnIndexOrThrow);
                info = new Info(string, "00000000-0000-0000-0000-000000000000".equalsIgnoreCase(string) ? true : Boolean.valueOf(cursorQuery.getString(columnIndexOrThrow2)).booleanValue());
            }
            AbstractC25371y1.m103703a(cursorQuery);
            return info;
        } catch (Throwable th2) {
            try {
                Log.w("InfoProviderUtil", "query oaid via provider ex: " + th2.getClass().getSimpleName());
                AbstractC25371y1.m103703a((Closeable) null);
                return new Info("00000000-0000-0000-0000-000000000000", true);
            } catch (Throwable th3) {
                AbstractC25371y1.m103703a((Closeable) null);
                throw th3;
            }
        }
    }

    public static void updateAdvertisingIdInfo(Context context) {
        AbstractC25371y1.f96561a.execute(new RunnableC29840a(context));
    }

    public static Info getIdInfoViaAIDL(Context context) throws PackageManager.NameNotFoundException, IOException {
        try {
            context.getPackageManager().getPackageInfo(C25358u0.m103658b(context), 128);
            ServiceConnectionC25302c2 serviceConnectionC25302c2 = new ServiceConnectionC25302c2();
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(C25358u0.m103658b(context));
            try {
                if (context.bindService(intent, serviceConnectionC25302c2, 1)) {
                    try {
                        try {
                            C25294a2 c25294a2 = new C25294a2(serviceConnectionC25302c2.m103492a());
                            Info info = new Info(c25294a2.m103475a(), c25294a2.m103476b());
                            try {
                                return info;
                            } catch (Throwable th2) {
                                return info;
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("bind hms service InterruptedException");
                        }
                    } catch (RemoteException unused2) {
                        throw new IOException("bind hms service RemoteException");
                    }
                }
                throw new IOException("bind failed");
            } finally {
                try {
                    context.unbindService(serviceConnectionC25302c2);
                } catch (Throwable th22) {
                    Log.w("AdIdClient", "unbind " + th22.getClass().getSimpleName());
                }
            }
        } catch (PackageManager.NameNotFoundException unused3) {
            throw new IOException("Service not found");
        } catch (Exception unused4) {
            throw new IOException("Service not found: Exception");
        }
    }

    @Keep
    public static boolean verifyAdId(Context context, String str, boolean z11) {
        Info infoRequestAdvertisingIdInfo = requestAdvertisingIdInfo(context);
        if (infoRequestAdvertisingIdInfo != null) {
            if (!TextUtils.equals(str, infoRequestAdvertisingIdInfo.getId()) || z11 != infoRequestAdvertisingIdInfo.isLimitAdTrackingEnabled()) {
                return false;
            }
            return true;
        }
        Log.w("AdIdClient", "info is null");
        return false;
    }
}
