package org.repackage.com.vivo.identifier;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DataBaseOperation {

    /* renamed from: a */
    private static final String f141404a = "VMS_SDK_DB";

    /* renamed from: b */
    private static final String f141405b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: c */
    private static final String f141406c = "content://com.vivo.abe.exidentifier/guid";

    /* renamed from: d */
    private static final String f141407d = "value";

    /* renamed from: e */
    private static final String f141408e = "OAID";

    /* renamed from: f */
    private static final String f141409f = "AAID";

    /* renamed from: g */
    private static final String f141410g = "VAID";

    /* renamed from: h */
    private static final String f141411h = "OAIDBLACK";

    /* renamed from: i */
    private static final String f141412i = "OAIDSTATUS";

    /* renamed from: j */
    private static final String f141413j = "STATISTICS";

    /* renamed from: k */
    private static final int f141414k = 0;

    /* renamed from: l */
    private static final int f141415l = 1;

    /* renamed from: m */
    private static final int f141416m = 2;

    /* renamed from: n */
    private static final int f141417n = 3;

    /* renamed from: o */
    private static final int f141418o = 4;

    /* renamed from: p */
    private static final int f141419p = 5;

    /* renamed from: q */
    private static final int f141420q = 6;

    /* renamed from: r */
    private static final int f141421r = 7;

    /* renamed from: s */
    private static final String f141422s = "UDID";

    /* renamed from: t */
    private Context f141423t;

    /* renamed from: a */
    public boolean m158221a(int i11, String str, ContentValues[] contentValuesArr) {
        Uri uri;
        int iBulkInsert;
        if (i11 == 6) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDBLACK_" + str);
        } else if (i11 != 7) {
            uri = null;
        } else {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/STATISTICS_" + str);
        }
        if (uri == null) {
            return false;
        }
        try {
            iBulkInsert = this.f141423t.getContentResolver().bulkInsert(uri, contentValuesArr);
            Log.d(f141404a, "insert:" + iBulkInsert);
        } catch (Exception unused) {
            Log.e(f141404a, "return insert is error");
        }
        return iBulkInsert != 0;
    }

    public DataBaseOperation(Context context) {
        this.f141423t = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.database.Cursor] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m158219a(int i11, String str) throws Throwable {
        Uri uri;
        Uri uri2;
        ?? Query;
        Throwable th2;
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        try {
            if (i11 == 0) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
            } else if (i11 == 1) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            } else if (i11 == 2) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            } else if (i11 == 3) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/UDID");
            } else if (i11 == 4) {
                uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS_" + str);
            } else if (i11 != 5) {
                uri2 = null;
                Query = i11;
                if (uri2 != null) {
                    return null;
                }
                try {
                    Query = this.f141423t.getContentResolver().query(uri2, null, null, null, null);
                    try {
                        if (Query == 0) {
                            Log.d(f141404a, "return cursor is null,return");
                        } else if (Query.moveToNext()) {
                            string = Query.getString(Query.getColumnIndex("value"));
                        }
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    } catch (Exception unused) {
                        Log.e(f141404a, "return cursor is error");
                        if (Query != 0) {
                            Query.close();
                        }
                        return string;
                    }
                } catch (Exception unused2) {
                    Query = 0;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (cursor != null) {
                        cursor.close();
                        throw th2;
                    }
                    throw th2;
                }
            } else {
                uri = Uri.parse(f141406c);
            }
            if (uri2 != null) {
            }
        } catch (Throwable th4) {
            th2 = th4;
            cursor = Query;
        }
        uri2 = uri;
        Query = uri;
    }

    /* renamed from: a */
    public boolean m158220a(int i11, String str, String str2, String str3) {
        Uri uri;
        int iDelete;
        if (i11 != 6) {
            uri = null;
        } else {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDBLACK_" + str);
        }
        if (uri == null) {
            return false;
        }
        try {
            iDelete = this.f141423t.getContentResolver().delete(uri, "packageName=? and uid=?", new String[]{str2, str3});
            Log.d(f141404a, "delete:" + iDelete);
        } catch (Exception unused) {
            Log.e(f141404a, "return delete is error");
        }
        return iDelete != 0;
    }
}
