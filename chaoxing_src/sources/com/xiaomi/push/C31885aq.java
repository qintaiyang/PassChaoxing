package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.aq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31885aq implements InterfaceC31877ai {

    /* renamed from: a */
    private static String f121983a = "content://com.vivo.vms.IdProvider/IdentifierId/";

    /* renamed from: b */
    private static String f121984b = f121983a + "OAID";

    /* renamed from: c */
    private static String f121985c = f121983a + "VAID_";

    /* renamed from: d */
    private static String f121986d = f121983a + "AAID_";

    /* renamed from: e */
    private static String f121987e = f121983a + "OAIDSTATUS";

    /* renamed from: f */
    private static String f121988f = "persist.sys.identifierid.supported";

    /* renamed from: a */
    private Context f121989a;

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        return "1".equals(C32105q.m130594a(f121988f, "0"));
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        return m128656a(f121984b);
    }

    public C31885aq(Context context) {
        this.f121989a = context;
    }

    /* renamed from: a */
    private String m128656a(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        string = null;
        String string = null;
        try {
            cursorQuery = this.f121989a.getContentResolver().query(Uri.parse(str), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return string;
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static boolean m128657a(Context context) {
        try {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(f121983a).getAuthority(), 128);
            if (providerInfoResolveContentProvider != null) {
                return (providerInfoResolveContentProvider.applicationInfo.flags & 1) != 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
