package com.xiaomi.push.providers;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.push.C32029fz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TrafficProvider extends ContentProvider {

    /* renamed from: a */
    private static final UriMatcher f123812a;

    /* renamed from: a */
    public static final Uri f123813a = Uri.parse("content://com.xiaomi.push.providers.TrafficProvider/traffic");

    /* renamed from: a */
    private SQLiteOpenHelper f123814a;

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f123812a = uriMatcher;
        uriMatcher.addURI("com.xiaomi.push.providers.TrafficProvider", C30836f.f118313F, 1);
        uriMatcher.addURI("com.xiaomi.push.providers.TrafficProvider", "update_imsi", 2);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        if (f123812a.match(uri) == 1) {
            return "vnd.android.cursor.dir/vnd.xiaomi.push.traffic";
        }
        throw new IllegalArgumentException("Unknown URI " + uri);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f123814a = new C32104a(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery;
        synchronized (C32104a.f123816a) {
            try {
                if (f123812a.match(uri) != 1) {
                    throw new IllegalArgumentException("Unknown URI " + uri);
                }
                SQLiteDatabase readableDatabase = this.f123814a.getReadableDatabase();
                cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query(C30836f.f118313F, strArr, str, strArr2, null, null, str2) : NBSSQLiteInstrumentation.query(readableDatabase, C30836f.f118313F, strArr, str, strArr2, null, null, str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (f123812a.match(uri) != 2 || contentValues == null || !contentValues.containsKey(Constants.KEY_IMSI)) {
            return 0;
        }
        C32029fz.m129801a(contentValues.getAsString(Constants.KEY_IMSI));
        return 0;
    }
}
