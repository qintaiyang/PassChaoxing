package com.baidu.mshield;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.core.C5050a;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5066c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MyProvider extends ContentProvider {

    /* renamed from: a */
    public static boolean f14265a;

    /* renamed from: a */
    public static boolean m15244a() {
        return f14265a;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        f14265a = true;
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* renamed from: a */
    public final HashMap<String, String> m15245a(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        try {
            if (bundle.size() > 0) {
                for (String str : bundle.keySet()) {
                    map.put(str, bundle.getString(str));
                }
            }
            return map;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return map;
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            String callingPackage = getCallingPackage();
            if (callingPackage != null && !callingPackage.equals(getContext().getPackageName())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Bundle bundle2 = new Bundle();
            if ("init".equals(str)) {
                bundle2.putString("result", C5024MH.init(getContext(), m15245a(bundle)));
                bundle2.putBoolean("handle_flag", true);
            } else if ("gzfi".equals(str)) {
                bundle2.putString("result", C5024MH.gzfi(getContext(), bundle.getString("accountId", ""), bundle.getInt("scene", 0), bundle.getString("para", ""), m15245a(bundle.getBundle("property"))));
                bundle2.putBoolean("handle_flag", true);
            } else if ("getRemoteZid".equals(str)) {
                String strM15536b = C5066c.m15536b(getContext());
                if (!TextUtils.isEmpty(strM15536b)) {
                    bundle2.putString("_zid", strM15536b);
                    bundle2.putBoolean("handle_flag", true);
                }
            } else if ("setAgreePolicy".equals(str)) {
                C5050a.m15352a(bundle.getBoolean("_agree_policy"));
            } else if ("ud".equals(str)) {
                C5024MH.m15242ud(getContext(), m15245a(bundle));
            } else if ("setAppStatus".equals(str)) {
                C5050a.m15356b(bundle.getBoolean("_app_status"));
            } else if ("CallPreferences".equals(str)) {
                Bundle bundleM15426a = C5061a.m15413a(getContext()).m15426a(bundle);
                if (bundleM15426a == null) {
                    bundleM15426a = new Bundle();
                }
                bundle2 = bundleM15426a;
                bundle2.putBoolean("handle_flag", true);
            }
            bundle2.putString("server_version", "4.2.4");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bundle2;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }
}
