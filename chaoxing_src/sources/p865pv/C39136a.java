package p865pv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.danikula.videocache.C25472n;
import com.danikula.videocache.C25477s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: pv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39136a extends SQLiteOpenHelper implements InterfaceC39138c {

    /* renamed from: a */
    public static final String f142298a = "SourceInfo";

    /* renamed from: b */
    public static final String f142299b = "_id";

    /* renamed from: c */
    public static final String f142300c = "url";

    /* renamed from: e */
    public static final String f142302e = "mime";

    /* renamed from: g */
    public static final String f142304g = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";

    /* renamed from: d */
    public static final String f142301d = "length";

    /* renamed from: f */
    public static final String[] f142303f = {"_id", "url", f142301d, "mime"};

    public C39136a(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        C25472n.m104208d(context);
    }

    @Override // p865pv.InterfaceC39138c
    /* renamed from: a */
    public void mo159357a(String str, C25477s c25477s) {
        C25472n.m104205a(str, c25477s);
        boolean z11 = get(str) != null;
        ContentValues contentValuesM159358b = m159358b(c25477s);
        if (!z11) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (C0264s.m968a(writableDatabase)) {
                NBSSQLiteInstrumentation.insert(writableDatabase, f142298a, null, contentValuesM159358b);
                return;
            } else {
                writableDatabase.insert(f142298a, null, contentValuesM159358b);
                return;
            }
        }
        SQLiteDatabase writableDatabase2 = getWritableDatabase();
        String[] strArr = {str};
        if (C0264s.m968a(writableDatabase2)) {
            NBSSQLiteInstrumentation.update(writableDatabase2, f142298a, contentValuesM159358b, "url=?", strArr);
        } else {
            writableDatabase2.update(f142298a, contentValuesM159358b, "url=?", strArr);
        }
    }

    /* renamed from: b */
    public final ContentValues m159358b(C25477s c25477s) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", c25477s.f97079a);
        contentValues.put(f142301d, Long.valueOf(c25477s.f97080b));
        contentValues.put("mime", c25477s.f97081c);
        return contentValues;
    }

    /* renamed from: g */
    public final C25477s m159359g(Cursor cursor) {
        return new C25477s(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(f142301d)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // p865pv.InterfaceC39138c
    public C25477s get(String str) {
        Cursor cursorQuery;
        C25477s c25477sM159359g;
        C25472n.m104208d(str);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = f142303f;
        String[] strArr2 = {str};
        if (!C0264s.m968a(readableDatabase)) {
            cursorQuery = readableDatabase.query(f142298a, strArr, "url=?", strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, f142298a, strArr, "url=?", strArr2, null, null, null);
        }
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    c25477sM159359g = m159359g(cursorQuery);
                } else {
                    c25477sM159359g = null;
                }
            } finally {
            }
        } else {
            c25477sM159359g = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return c25477sM159359g;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        C25472n.m104208d(sQLiteDatabase);
        if (!C0264s.m968a(sQLiteDatabase)) {
            sQLiteDatabase.execSQL(f142304g);
        } else {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, f142304g);
        }
    }

    @Override // p865pv.InterfaceC39138c
    public void release() {
        close();
    }
}
