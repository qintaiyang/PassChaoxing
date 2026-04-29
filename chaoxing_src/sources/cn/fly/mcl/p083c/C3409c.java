package cn.fly.mcl.p083c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import cn.fly.commons.C3397x;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

@NBSInstrumented
/* renamed from: cn.fly.mcl.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3409c {

    /* renamed from: a */
    private C3407a f5255a;

    /* renamed from: a */
    public void m7070a(String str, long j11) {
        try {
            SQLiteDatabase writableDatabase = this.f5255a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("workId", str);
            contentValues.put("expireTime", Long.valueOf(j11));
            String str2 = C3407a.f5252a;
            if (C0264s.m968a(writableDatabase)) {
                NBSSQLiteInstrumentation.replace(writableDatabase, str2, null, contentValues);
            } else {
                writableDatabase.replace(str2, null, contentValues);
            }
            writableDatabase.close();
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
    }

    /* renamed from: b */
    public void m7071b(String str) {
        try {
            SQLiteDatabase writableDatabase = this.f5255a.getWritableDatabase();
            SQLiteDatabase.class.getDeclaredMethod(C3397x.m6972b("007e[dh$ebVdkiied"), String.class, Object[].class).invoke(writableDatabase, "delete from " + C3407a.f5252a + " where workId = ?", new String[]{str});
            writableDatabase.close();
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
    }

    public C3409c(Context context) {
        this.f5255a = new C3407a(context.getApplicationContext());
    }

    /* renamed from: a */
    public long m7068a(String str) {
        try {
            SQLiteDatabase readableDatabase = this.f5255a.getReadableDatabase();
            Cursor cursor = (Cursor) SQLiteDatabase.class.getMethod(C3397x.m6972b("008,ci'cGefiicfPe7cidb"), String.class, String[].class).invoke(readableDatabase, "select expireTime from " + C3407a.f5252a + " where workId = ?", new String[]{str});
            if (cursor.moveToFirst()) {
                return cursor.getLong(cursor.getColumnIndex("expireTime"));
            }
            cursor.close();
            readableDatabase.close();
            return 0L;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            return 0L;
        }
    }

    /* renamed from: a */
    public void m7069a() {
        try {
            SQLiteDatabase writableDatabase = this.f5255a.getWritableDatabase();
            String str = "delete from " + C3407a.f5252a + " where expireTime < ?";
            SQLiteDatabase.class.getDeclaredMethod(C3397x.m6972b("007eNdh6ebYdkiied"), String.class, Object[].class).invoke(writableDatabase, str, new String[]{System.currentTimeMillis() + ""});
            writableDatabase.close();
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
        }
    }
}
