package com.vivo.push.p482c;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.provider.C1286c;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.vivo.push.C31810x;
import com.vivo.push.util.C31802u;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31647a {

    /* renamed from: a */
    private Context f121373a;

    /* renamed from: b */
    private HashMap<String, String> f121374b = new HashMap<>();

    /* renamed from: a */
    public final int m127732a() throws Throwable {
        int iM127729a = m127729a(1);
        C31802u.m128151d("CoreConfigManager", "isSupportNewControlStrategies : ".concat(String.valueOf(iM127729a)));
        return iM127729a;
    }

    /* renamed from: b */
    public final int m127733b() throws Throwable {
        int iM127729a = m127729a(4);
        C31802u.m128151d("CoreConfigManager", "isSupportSyncProfileInfo : ".concat(String.valueOf(iM127729a)));
        return iM127729a;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m127731e() throws Throwable {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        if (this.f121373a == null) {
            return JosStatusCodes.RNT_CODE_NO_JOS_INFO;
        }
        if (this.f121374b.size() > 0) {
            return 0;
        }
        Cursor cursorQuery = null;
        try {
            try {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 24) {
                    ContentResolver contentResolver = this.f121373a.getContentResolver();
                    Uri uri = C31810x.f121695a;
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                        } catch (Exception e11) {
                            e = e11;
                            C31802u.m128135a("CoreConfigManager", "provider exception", e);
                            if (0 != 0) {
                                try {
                                    cursorQuery.close();
                                } catch (Exception e12) {
                                    C31802u.m128135a("CoreConfigManager", "close err ", e12);
                                    return 8005;
                                }
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient == null || Build.VERSION.SDK_INT < 24) {
                                return 8005;
                            }
                            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                            return 8005;
                        }
                    }
                } else {
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (cursorQuery == null) {
                    cursorQuery = this.f121373a.getContentResolver().query(C31810x.f121695a, null, null, null, null);
                }
                if (cursorQuery == null) {
                    C31802u.m128134a("CoreConfigManager", "cursor is null");
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e13) {
                            C31802u.m128135a("CoreConfigManager", "close err ", e13);
                            return 8008;
                        }
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient == null || i11 < 24) {
                        return 8008;
                    }
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    return 8008;
                }
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("name"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    if (!TextUtils.isEmpty(string)) {
                        this.f121374b.put(string, string2);
                    }
                }
                try {
                    cursorQuery.close();
                    if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    }
                } catch (Exception e14) {
                    C31802u.m128135a("CoreConfigManager", "close err ", e14);
                }
                return 0;
            } catch (Throwable th3) {
                th2 = th3;
                if (0 != 0) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e15) {
                        C31802u.m128135a("CoreConfigManager", "close err ", e15);
                        throw th2;
                    }
                }
                if (0 != 0 || Build.VERSION.SDK_INT < 24) {
                    throw th2;
                }
                C1286c.m1759a(null);
                throw th2;
            }
        } catch (Exception e16) {
            e = e16;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            if (0 != 0) {
                throw th2;
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public final boolean m127734c() throws Throwable {
        int iM127729a = m127729a(8);
        C31802u.m128151d("CoreConfigManager", "isSupportdeleteRegid : ".concat(String.valueOf(iM127729a)));
        return iM127729a == 0;
    }

    /* renamed from: d */
    public final boolean m127735d() throws Throwable {
        int iM127729a = m127729a(16);
        C31802u.m128151d("CoreConfigManager", "isSupportQueryCurrentAppState : ".concat(String.valueOf(iM127729a)));
        return iM127729a == 0;
    }

    public C31647a(Context context) {
        this.f121373a = context;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0066: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:25:0x0065 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a0 A[Catch: Exception -> 0x00a4, PHI: r4 r6
  0x00a0: PHI (r4v5 java.lang.String) = (r4v11 java.lang.String), (r4v6 java.lang.String) binds: [B:55:0x00b9, B:45:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a0: PHI (r6v4 android.content.ContentProviderClient) = (r6v3 android.content.ContentProviderClient), (r6v6 android.content.ContentProviderClient) binds: [B:55:0x00b9, B:45:0x009e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {Exception -> 0x00a4, blocks: (B:43:0x0099, B:46:0x00a0, B:52:0x00b2, B:54:0x00b7), top: B:69:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b2 A[Catch: Exception -> 0x00a4, TRY_ENTER, TryCatch #7 {Exception -> 0x00a4, blocks: (B:43:0x0099, B:46:0x00a0, B:52:0x00b2, B:54:0x00b7), top: B:69:0x0009 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m127730a(Context context, String str) throws Throwable {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Exception exc;
        Cursor cursorQuery;
        Cursor cursor;
        String string = null;
        cursor = null;
        string = null;
        string = null;
        string = null;
        Cursor cursor2 = null;
        try {
            try {
                try {
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor2 = cursor;
                }
            } catch (Exception e11) {
                C31802u.m128135a("CoreConfigManager", "queryFromCoreSdk close error", e11);
            }
        } catch (Exception e12) {
            exc = e12;
            cursorQuery = null;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th4) {
            th2 = th4;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (context == null) {
            C31802u.m128134a("CoreConfigManager", "queryFromCoreSdk context is null");
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = C31810x.f121700f;
            contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    C31802u.m128134a("CoreConfigManager", "queryFromCoreSdk client is null");
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, "queryParameter = ?  ", new String[]{str}, null);
                } catch (Exception e13) {
                    exc = e13;
                    cursorQuery = null;
                    C31802u.m128135a("CoreConfigManager", "queryFromCoreSdk error ", exc);
                    if (cursorQuery != null) {
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    }
                    return string;
                } catch (Throwable th5) {
                    th2 = th5;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception e14) {
                            C31802u.m128135a("CoreConfigManager", "queryFromCoreSdk close error", e14);
                            throw th2;
                        }
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                        throw th2;
                    }
                    throw th2;
                }
            } else {
                cursorQuery = null;
            }
        } else {
            cursorQuery = null;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (cursorQuery == null) {
            try {
                cursorQuery = context.getContentResolver().query(C31810x.f121700f, null, "queryParameter = ?  ", new String[]{str}, null);
            } catch (Exception e15) {
                exc = e15;
                C31802u.m128135a("CoreConfigManager", "queryFromCoreSdk error ", exc);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                }
                return string;
            }
        }
        if (cursorQuery == null) {
            C31802u.m128134a("CoreConfigManager", "queryFromCoreSdk cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e16) {
                    C31802u.m128135a("CoreConfigManager", "queryFromCoreSdk close error", e16);
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
            }
            return null;
        }
        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("queryAppState")) : null;
        cursorQuery.close();
        if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
        }
        return string;
    }

    /* renamed from: a */
    private int m127729a(int i11) throws Throwable {
        int iM127731e = m127731e();
        if (iM127731e != 0) {
            return iM127731e;
        }
        HashMap<String, String> map = this.f121374b;
        if (map == null || map.size() == 0) {
            return 8006;
        }
        String str = this.f121374b.get("pushSupport");
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        try {
            return (i11 & Integer.parseInt(str)) > 0 ? 0 : 1;
        } catch (Exception unused) {
            return 8007;
        }
    }
}
