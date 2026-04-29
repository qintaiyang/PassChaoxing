package org.repackage.p301a.p302a.p303a.p304a;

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
import com.alipay.sdk.app.PayTask;
import com.xiaomi.push.a0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.repackage.p301a.p302a.p303a.InterfaceC6378a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.repackage.a.a.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6381c {

    /* renamed from: a */
    public InterfaceC6378a f19573a = null;

    /* renamed from: b */
    public String f19574b = null;

    /* renamed from: c */
    public String f19575c = null;

    /* renamed from: d */
    public final Object f19576d = new Object();

    /* renamed from: e */
    public ServiceConnection f19577e = new ServiceConnectionC6380b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: org.repackage.a.a.a.a.c$a */
    public static class a {

        /* renamed from: a */
        public static final C6381c f19578a = new C6381c(null);
    }

    /* renamed from: a */
    public boolean m21190a(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            return Build.VERSION.SDK_INT >= 28 ? packageInfo != null && a0.a(packageInfo) >= 1 : packageInfo != null && packageInfo.versionCode >= 1;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public final String m21191b(Context context, String str) throws NoSuchAlgorithmException {
        Signature[] signatureArr;
        if (TextUtils.isEmpty(this.f19574b)) {
            this.f19574b = context.getPackageName();
        }
        if (TextUtils.isEmpty(this.f19575c)) {
            String string = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(this.f19574b, 64).signatures;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
                signatureArr = null;
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : bArrDigest) {
                            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                        }
                        string = sb.toString();
                    }
                } catch (NoSuchAlgorithmException e11) {
                    e11.printStackTrace();
                }
            }
            this.f19575c = string;
        }
        String strM21188a = ((InterfaceC6378a.a.C7989a) this.f19573a).m21188a(this.f19574b, this.f19575c, str);
        return TextUtils.isEmpty(strM21188a) ? "" : strM21188a;
    }

    public /* synthetic */ C6381c(ServiceConnectionC6380b serviceConnectionC6380b) {
    }

    /* renamed from: a */
    public synchronized String m21189a(Context context, String str) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.f19573a == null) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                if (context.bindService(intent, this.f19577e, 1)) {
                    synchronized (this.f19576d) {
                        try {
                            this.f19576d.wait(PayTask.f7964j);
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
                if (this.f19573a == null) {
                    return "";
                }
                try {
                    return m21191b(context, str);
                } catch (RemoteException e11) {
                    e11.printStackTrace();
                    return "";
                }
            }
            try {
                return m21191b(context, str);
            } catch (RemoteException e12) {
                e12.printStackTrace();
                return "";
            }
            throw th;
        }
        throw new IllegalStateException("Cannot run on MainThread");
    }
}
