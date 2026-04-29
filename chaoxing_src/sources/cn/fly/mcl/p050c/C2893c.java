package cn.fly.mcl.p050c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0069s;
import cn.fly.commons.C2881x;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

@NBSInstrumented
/* renamed from: cn.fly.mcl.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2893c {

    /* renamed from: a */
    private C2891a f3548a;

    /* renamed from: a */
    public void m3779a(String str, long j9) {
        try {
            SQLiteDatabase writableDatabase = this.f3548a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("workId", str);
            contentValues.put("expireTime", Long.valueOf(j9));
            String str2 = C2891a.f3545a;
            if (C0069s.m32a(writableDatabase)) {
                NBSSQLiteInstrumentation.replace(writableDatabase, str2, (String) null, contentValues);
            } else {
                writableDatabase.replace(str2, null, contentValues);
            }
            writableDatabase.close();
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
    }

    /* renamed from: b */
    public void m3780b(String str) {
        try {
            SQLiteDatabase writableDatabase = this.f3548a.getWritableDatabase();
            SQLiteDatabase.class.getDeclaredMethod(C2881x.m3681b("007e[dh$ebVdkiied"), String.class, Object[].class).invoke(writableDatabase, "delete from " + C2891a.f3545a + " where workId = ?", new String[]{str});
            writableDatabase.close();
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
    }

    public C2893c(Context context) {
        this.f3548a = new C2891a(context.getApplicationContext());
    }

    /* renamed from: a */
    public long m3777a(String str) {
        try {
            SQLiteDatabase readableDatabase = this.f3548a.getReadableDatabase();
            Cursor cursor = (Cursor) SQLiteDatabase.class.getMethod(C2881x.m3681b("008,ci'cGefiicfPe7cidb"), String.class, String[].class).invoke(readableDatabase, "select expireTime from " + C2891a.f3545a + " where workId = ?", new String[]{str});
            if (cursor.moveToFirst()) {
                return cursor.getLong(cursor.getColumnIndex("expireTime"));
            }
            cursor.close();
            readableDatabase.close();
            return 0L;
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
            return 0L;
        }
    }

    /* renamed from: a */
    public void m3778a() {
        try {
            SQLiteDatabase writableDatabase = this.f3548a.getWritableDatabase();
            String str = "delete from " + C2891a.f3545a + " where expireTime < ?";
            SQLiteDatabase.class.getDeclaredMethod(C2881x.m3681b("007eNdh6ebYdkiied"), String.class, Object[].class).invoke(writableDatabase, str, new String[]{System.currentTimeMillis() + ""});
            writableDatabase.close();
        } catch (Throwable th) {
            C2892b.m3772a().m3775a(th);
        }
    }
}
