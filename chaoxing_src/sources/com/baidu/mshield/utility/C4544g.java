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
import androidx.core.provider.C1091c;
import com.alibaba.android.arouter.utils.C3209b;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4521d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4544g {

    /* renamed from: a */
    public static final String[] f12639a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o=", "8aRmj9NoeaLTFLe54rCmNLYIZoWE7hrVdjvM3xBfHQ4=", "WtGvBTWjt2PyMX5rQclkgiNR3aDxFtoBNe1UnNpbL1I="};

    /* renamed from: a */
    public static Bundle m12275a(Context context, String str, Bundle bundle) {
        return m12277a(context, str, bundle, "mshield");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static Bundle m12278a(Context context, String str, Bundle bundle, boolean z9, String str2, boolean z10) {
        Bundle bundle2;
        ProviderInfo[] providerInfoArr;
        String str3;
        Bundle bundle3;
        Bundle bundle4 = null;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable th) {
                C4538a.m12229a(th);
                providerInfoArr = null;
            }
            if (providerInfoArr == null || providerInfoArr.length <= 0) {
                return null;
            }
            String[] strArr = f12639a;
            int length = strArr.length;
            int i9 = 0;
            boolean z11 = false;
            while (i9 < length) {
                try {
                    str3 = new String(C4521d.m12053a(Base64.decode(strArr[i9], 10), C4518a.m12044a(16)), "UTF-8");
                } catch (Throwable th2) {
                    C4538a.m12229a(th2);
                    str3 = bundle4;
                }
                if (TextUtils.isEmpty(str3)) {
                    bundle3 = bundle4;
                } else {
                    if ("mshield".equals(str3)) {
                        if (!z9) {
                            return bundle4;
                        }
                        z11 = true;
                    }
                    StringBuilder sb = new StringBuilder("content://");
                    sb.append(context.getPackageName());
                    sb.append(C3209b.f5673h);
                    sb.append(str3);
                    sb.append(".ac.provider");
                    String string = sb.toString();
                    C4510a.m12010b("request targetUri=" + string);
                    int length2 = providerInfoArr.length;
                    int i10 = 0;
                    while (i10 < length2) {
                        String str4 = providerInfoArr[i10].authority;
                        C4510a.m12010b("request authority=" + str4);
                        if (string.contains(str4)) {
                            Bundle bundleM12276a = m12276a(context, str, bundle, Uri.parse(sb.toString()));
                            if (!z10) {
                                return bundleM12276a;
                            }
                            boolean z12 = bundleM12276a.getBoolean("handle_flag");
                            bundle2 = bundle4;
                            try {
                                String string2 = bundleM12276a.getString("server_version");
                                if (z12 && m12279a(string2, str2)) {
                                    return bundleM12276a;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                C4538a.m12229a(th);
                                return bundle2;
                            }
                        } else {
                            bundle2 = bundle4;
                        }
                        i10++;
                        bundle4 = bundle2;
                    }
                    bundle3 = bundle4;
                    if (z11) {
                        return bundle3;
                    }
                }
                i9++;
                bundle4 = bundle3;
            }
            return bundle4;
        } catch (Throwable th4) {
            th = th4;
            bundle2 = bundle4;
            C4538a.m12229a(th);
            return bundle2;
        }
    }

    /* renamed from: a */
    public static Bundle m12277a(Context context, String str, Bundle bundle, String str2) {
        try {
            context.getApplicationContext().getContentResolver();
            return m12276a(context, str, bundle, Uri.parse("content://" + context.getPackageName() + C3209b.f5673h + str2 + ".ac.provider"));
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static Bundle m12276a(Context context, String str, Bundle bundle, Uri uri) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            int i9 = Build.VERSION.SDK_INT;
            try {
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, null, bundle);
                    if (i9 < 24) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return bundleCall;
                    }
                    C1091c.m823a(contentProviderClientAcquireUnstableContentProviderClient);
                    return bundleCall;
                } catch (Throwable th) {
                    th = th;
                    try {
                        C4538a.m12229a(th);
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            if (Build.VERSION.SDK_INT < 24) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } else {
                                C1091c.m823a(contentProviderClientAcquireUnstableContentProviderClient);
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            if (Build.VERSION.SDK_INT < 24) {
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } else {
                                C1091c.m823a(contentProviderClientAcquireUnstableContentProviderClient);
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
        } catch (Throwable th4) {
            C4538a.m12229a(th4);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m12279a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i9 = 0; i9 < strArrSplit.length && i9 < strArrSplit2.length; i9++) {
            int iIntValue = Integer.valueOf(strArrSplit[i9]).intValue() - Integer.valueOf(strArrSplit2[i9]).intValue();
            if (iIntValue != 0) {
                return iIntValue > 0;
            }
        }
        return strArrSplit.length > strArrSplit2.length;
    }
}
