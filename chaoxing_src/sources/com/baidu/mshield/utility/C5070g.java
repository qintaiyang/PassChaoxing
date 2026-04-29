package com.baidu.mshield.utility;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.provider.C1286c;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5047d;
import io.agora.rtc2.internal.CommonUtility;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5070g {

    /* renamed from: a */
    public static final String[] f14366a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o=", "8aRmj9NoeaLTFLe54rCmNLYIZoWE7hrVdjvM3xBfHQ4=", "WtGvBTWjt2PyMX5rQclkgiNR3aDxFtoBNe1UnNpbL1I="};

    /* renamed from: a */
    public static Bundle m15556a(Context context, String str, Bundle bundle) {
        return m15558a(context, str, bundle, "mshield");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static Bundle m15559a(Context context, String str, Bundle bundle, boolean z11, String str2, boolean z12) {
        Bundle bundle2;
        ProviderInfo[] providerInfoArr;
        String str3;
        Bundle bundle3;
        Bundle bundle4 = null;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
                providerInfoArr = null;
            }
            if (providerInfoArr == null || providerInfoArr.length <= 0) {
                return null;
            }
            String[] strArr = f14366a;
            int length = strArr.length;
            int i11 = 0;
            boolean z13 = false;
            while (i11 < length) {
                try {
                    str3 = new String(C5047d.m15334a(Base64.decode(strArr[i11], 10), C5044a.m15325a(16)), "UTF-8");
                } catch (Throwable th3) {
                    C5064a.m15510a(th3);
                    str3 = bundle4;
                }
                if (TextUtils.isEmpty(str3)) {
                    bundle3 = bundle4;
                } else {
                    if ("mshield".equals(str3)) {
                        if (!z11) {
                            return bundle4;
                        }
                        z13 = true;
                    }
                    StringBuilder sb2 = new StringBuilder(CommonUtility.PREFIX_URI);
                    sb2.append(context.getPackageName());
                    sb2.append(C3734b.f7400h);
                    sb2.append(str3);
                    sb2.append(".ac.provider");
                    String string = sb2.toString();
                    C5036a.m15291b("request targetUri=" + string);
                    int length2 = providerInfoArr.length;
                    int i12 = 0;
                    while (i12 < length2) {
                        String str4 = providerInfoArr[i12].authority;
                        C5036a.m15291b("request authority=" + str4);
                        if (string.contains(str4)) {
                            Bundle bundleM15557a = m15557a(context, str, bundle, Uri.parse(sb2.toString()));
                            if (!z12) {
                                return bundleM15557a;
                            }
                            boolean z14 = bundleM15557a.getBoolean("handle_flag");
                            bundle2 = bundle4;
                            try {
                                String string2 = bundleM15557a.getString("server_version");
                                if (z14 && m15560a(string2, str2)) {
                                    return bundleM15557a;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                C5064a.m15510a(th);
                                return bundle2;
                            }
                        } else {
                            bundle2 = bundle4;
                        }
                        i12++;
                        bundle4 = bundle2;
                    }
                    bundle3 = bundle4;
                    if (z13) {
                        return bundle3;
                    }
                }
                i11++;
                bundle4 = bundle3;
            }
            return bundle4;
        } catch (Throwable th5) {
            th = th5;
            bundle2 = bundle4;
            C5064a.m15510a(th);
            return bundle2;
        }
    }

    /* renamed from: a */
    public static Bundle m15558a(Context context, String str, Bundle bundle, String str2) {
        try {
            context.getApplicationContext().getContentResolver();
            return m15557a(context, str, bundle, Uri.parse(CommonUtility.PREFIX_URI + context.getPackageName() + C3734b.f7400h + str2 + ".ac.provider"));
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static Bundle m15557a(Context context, String str, Bundle bundle, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            int i11 = Build.VERSION.SDK_INT;
            try {
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, null, bundle);
                    if (i11 < 24) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return bundleCall;
                    }
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    return bundleCall;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C5064a.m15510a(th);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            if (Build.VERSION.SDK_INT < 24) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } else {
                                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                            }
                        }
                        return null;
                    } catch (Throwable th3) {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            if (Build.VERSION.SDK_INT < 24) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } else {
                                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        } catch (Throwable th5) {
            C5064a.m15510a(th5);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m15560a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i11 = 0; i11 < strArrSplit.length && i11 < strArrSplit2.length; i11++) {
            int iIntValue = Integer.valueOf(strArrSplit[i11]).intValue() - Integer.valueOf(strArrSplit2[i11]).intValue();
            if (iIntValue != 0) {
                return iIntValue > 0;
            }
        }
        return strArrSplit.length > strArrSplit2.length;
    }
}
