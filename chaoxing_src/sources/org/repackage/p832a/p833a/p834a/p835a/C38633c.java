package org.repackage.p832a.p833a.p834a.p835a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.repackage.p832a.p833a.p834a.InterfaceC38630a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.repackage.a.a.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C38633c {

    /* renamed from: a */
    public InterfaceC38630a f141360a = null;

    /* renamed from: b */
    public String f141361b = null;

    /* renamed from: c */
    public String f141362c = null;

    /* renamed from: d */
    public final Object f141363d = new Object();

    /* renamed from: e */
    public ServiceConnection f141364e = new ServiceConnectionC38632b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.repackage.a.a.a.a.c$a */
    public static class a {

        /* renamed from: a */
        public static final C38633c f141365a = new C38633c(null);
    }

    /* renamed from: a */
    public boolean m158178a(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo != null && packageInfo.getLongVersionCode() >= 1 : packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public final String m158179b(Context context, String str) throws NoSuchAlgorithmException {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f141361b)) {
            this.f141361b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f141362c)) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f141361b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e11) {
                e11.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b11 : bArrDigest) {
                            sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
                        }
                        string = sb2.toString();
                    }
                } catch (NoSuchAlgorithmException e12) {
                    e12.printStackTrace();
                }
            }
            this.f141362c = string;
        }
        String strM158176a = ((InterfaceC38630a.a.C42277a) this.f141360a).m158176a(this.f141361b, this.f141362c, str);
        return TextUtils.isEmpty(strM158176a) ? "" : strM158176a;
    }

    public /* synthetic */ C38633c(ServiceConnectionC38632b serviceConnectionC38632b) {
    }

    /* renamed from: a */
    public synchronized String m158177a(Context context, String str) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.f141360a == null) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                if (context.bindService(intent, this.f141364e, 1)) {
                    synchronized (this.f141363d) {
                        try {
                            this.f141363d.wait(3000L);
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                if (this.f141360a == null) {
                    return "";
                }
                try {
                    return m158179b(context, str);
                } catch (RemoteException e12) {
                    e12.printStackTrace();
                    return "";
                }
            }
            try {
                return m158179b(context, str);
            } catch (RemoteException e13) {
                e13.printStackTrace();
                return "";
            }
            throw th2;
        }
        throw new IllegalStateException("Cannot run on MainThread");
    }
}
