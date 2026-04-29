package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.ipc.HonorApiAvailability$PackageStates;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27141b {
    /* renamed from: a */
    public static String m109271a(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static void m109273a(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (Exception e11) {
            C27144c.m109283a("DeflateUtil", "close", e11);
        }
    }

    /* renamed from: b */
    public static int m109277b(Context context) throws PackageManager.NameNotFoundException {
        HonorApiAvailability$PackageStates honorApiAvailability$PackageStates;
        if (context == null) {
            throw new NullPointerException("context must not be null.");
        }
        RemoteServiceBean remoteServiceBeanM109267a = m109267a(context);
        String packageName = remoteServiceBeanM109267a.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
        } else {
            try {
                honorApiAvailability$PackageStates = context.getPackageManager().getApplicationInfo(packageName, 0).enabled ? HonorApiAvailability$PackageStates.ENABLED : HonorApiAvailability$PackageStates.DISABLED;
            } catch (PackageManager.NameNotFoundException unused) {
                honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
            }
        }
        if (HonorApiAvailability$PackageStates.NOT_INSTALLED.equals(honorApiAvailability$PackageStates)) {
            Log.i("HonorApiAvailability", "push service is not installed");
            return 8002008;
        }
        if (HonorApiAvailability$PackageStates.DISABLED.equals(honorApiAvailability$PackageStates)) {
            Log.i("HonorApiAvailability", "push service is disabled");
            return 8002007;
        }
        if (!TextUtils.equals(packageName, "android") || TextUtils.isEmpty(remoteServiceBeanM109267a.getPackageSignature())) {
            return 8002006;
        }
        return HonorPushErrorEnum.SUCCESS.statusCode;
    }

    /* renamed from: a */
    public static byte[] m109274a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes(StandardCharsets.UTF_8);
            for (int i11 = 0; i11 < length; i11++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("0x");
                int i12 = i11 * 2;
                byte[] bArr2 = {bytes[i12]};
                Charset charset = StandardCharsets.UTF_8;
                sb2.append(new String(bArr2, charset));
                bArr[i11] = (byte) (((byte) (Byte.decode(sb2.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i12 + 1]}, charset)).byteValue());
            }
            return bArr;
        } catch (NumberFormatException e11) {
            e11.getMessage();
            return bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m109275a(byte[] bArr, int i11) {
        if (bArr == null) {
            return bArr;
        }
        for (int i12 = 0; i12 < bArr.length; i12++) {
            if (i11 < 0) {
                bArr[i12] = (byte) (bArr[i12] << (-i11));
            } else {
                bArr[i12] = (byte) (bArr[i12] >> i11);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m109276a(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null || bArr2.length != (length = bArr.length)) {
            return null;
        }
        byte[] bArr3 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr3[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
        return bArr3;
    }

    /* renamed from: a */
    public static <TResult> C27140a1<TResult> m109266a(Callable<TResult> callable) {
        ExecutorService executorService = C27176o0.f102295c.f102297b;
        C27174n0 c27174n0 = new C27174n0();
        try {
            executorService.execute(new RunnableC27198z0(c27174n0, callable));
        } catch (Exception e11) {
            c27174n0.m109302a(e11);
        }
        return c27174n0.f102293a;
    }

    /* renamed from: a */
    public static void m109272a(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    /* renamed from: a */
    public static <TResult> TResult m109269a(C27140a1<TResult> c27140a1) throws ExecutionException, InterruptedException {
        boolean z11;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (c27140a1.f102232a) {
                z11 = c27140a1.f102233b;
            }
            if (!z11) {
                C27196y0 c27196y0 = new C27196y0();
                C27176o0 c27176o0 = C27176o0.f102295c;
                c27140a1.m109259a(new C27194x0(c27176o0.f102296a, c27196y0)).m109259a(new C27190v0(c27176o0.f102296a, c27196y0)).m109259a(new C27182r0(c27176o0.f102296a, c27196y0));
                c27196y0.f102339a.await();
            }
            if (c27140a1.m109264e()) {
                return c27140a1.m109262c();
            }
            throw new ExecutionException(c27140a1.m109261b());
        }
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    /* renamed from: a */
    public static RequestHeader m109265a() throws PackageManager.NameNotFoundException, ApiException {
        String string;
        Context contextM109299a = C27169l.f102282e.m109299a();
        String strValueOf = null;
        try {
            Object obj = contextM109299a.getPackageManager().getApplicationInfo(contextM109299a.getPackageName(), 128).metaData.get("com.hihonor.push.app_id");
            if (obj != null) {
                strValueOf = String.valueOf(obj);
            }
        } catch (PackageManager.NameNotFoundException e11) {
            C27144c.m109283a("ConfigUtils", "getPushAppId", e11);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            String strM109270a = m109270a(contextM109299a, contextM109299a.getPackageName());
            if (!TextUtils.isEmpty(strM109270a)) {
                RequestHeader requestHeader = new RequestHeader();
                requestHeader.setPackageName(contextM109299a.getPackageName());
                requestHeader.setAppId(strValueOf);
                requestHeader.setCertificateFingerprint(strM109270a);
                C27148d c27148d = C27148d.f102243b;
                requestHeader.setPushToken(c27148d.m109287b(contextM109299a));
                synchronized (c27148d) {
                    c27148d.m109285a(contextM109299a);
                    SharedPreferences sharedPreferences = C27148d.f102242a.f102273a;
                    string = sharedPreferences != null ? sharedPreferences.getString("key_aaid", "") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                        C27148d.f102242a.m109295a("key_aaid", string);
                    }
                }
                requestHeader.setAAID(string);
                requestHeader.setSdkVersion(70061303);
                return requestHeader;
            }
            C27144c.m109282a("checkPushConfig Parameter is missing.");
            throw HonorPushErrorEnum.ERROR_CERT_FINGERPRINT_EMPTY.toApiException();
        }
        C27144c.m109282a("checkPushConfig Parameter is missing");
        throw HonorPushErrorEnum.ERROR_NO_APPID.toApiException();
    }

    /* renamed from: a */
    public static ApiException m109268a(Exception exc) {
        if (exc.getCause() instanceof ApiException) {
            return (ApiException) exc.getCause();
        }
        if (exc instanceof ApiException) {
            return (ApiException) exc;
        }
        return new ApiException(-1, exc.getMessage());
    }

    /* renamed from: a */
    public static RemoteServiceBean m109267a(Context context) throws PackageManager.NameNotFoundException {
        RemoteServiceBean remoteServiceBean = new RemoteServiceBean();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("android", "com.hihonor.android.pushagentproxy.HiPushService"));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                String str = next.serviceInfo.applicationInfo.packageName;
                String strM109270a = m109270a(context, str);
                remoteServiceBean.setPackageName(str);
                remoteServiceBean.setPackageServiceName(next.serviceInfo.name);
                remoteServiceBean.setPackageSignature(strM109270a);
            }
        }
        return remoteServiceBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003b -> B:19:0x003c). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m109270a(Context context, String str) throws PackageManager.NameNotFoundException {
        Signature[] apkContentsSigners;
        String string;
        SigningInfo signingInfo;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 30) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            if (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) {
                apkContentsSigners = null;
            } else {
                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            }
        } else {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 64);
            if (packageInfo2 != null) {
                apkContentsSigners = packageInfo2.signatures;
            }
        }
        if (apkContentsSigners != null && apkContentsSigners.length > 0) {
            int length = apkContentsSigners.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(apkContentsSigners[i11].toByteArray());
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b11 : bArrDigest) {
                        String upperCase = Integer.toHexString(b11 & 255).toUpperCase(Locale.ENGLISH);
                        if (upperCase.length() == 1) {
                            sb2.append("0");
                        }
                        sb2.append(upperCase);
                    }
                    string = sb2.toString();
                } catch (NoSuchAlgorithmException unused) {
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                    break;
                }
                i11++;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String) arrayList.get(0);
    }
}
