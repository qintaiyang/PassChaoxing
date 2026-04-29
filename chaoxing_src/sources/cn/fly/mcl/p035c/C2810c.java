package cn.fly.mcl.p035c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0068s;
import cn.fly.commons.C2798x;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

@NBSInstrumented
/* renamed from: cn.fly.mcl.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2810c {

    /* renamed from: a */
    private C2808a f3306a;

    /* renamed from: a */
    public void m3540a(String str, long j2) {
        try {
            SQLiteDatabase writableDatabase = this.f3306a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("workId", str);
            contentValues.put("expireTime", Long.valueOf(j2));
            String str2 = C2808a.f3303a;
            if (C0068s.m32a(writableDatabase)) {
                NBSSQLiteInstrumentation.replace(writableDatabase, str2, (String) null, contentValues);
            } else {
                writableDatabase.replace(str2, null, contentValues);
            }
            writableDatabase.close();
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
    }

    /* renamed from: b */
    public void m3541b(String str) {
        try {
            SQLiteDatabase writableDatabase = this.f3306a.getWritableDatabase();
            SQLiteDatabase.class.getDeclaredMethod(C2798x.m3412b("007e[dh$ebVdkiied"), String.class, Object[].class).invoke(writableDatabase, "delete from " + C2808a.f3303a + " where workId = ?", new String[]{str});
            writableDatabase.close();
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
    }

    public C2810c(Context context) {
        this.f3306a = new C2808a(context.getApplicationContext());
    }

    /* renamed from: a */
    public long m3538a(String str) {
        try {
            SQLiteDatabase readableDatabase = this.f3306a.getReadableDatabase();
            Cursor cursor = (Cursor) SQLiteDatabase.class.getMethod(C2798x.m3412b("008,ci'cGefiicfPe7cidb"), String.class, String[].class).invoke(readableDatabase, "select expireTime from " + C2808a.f3303a + " where workId = ?", new String[]{str});
            if (cursor.moveToFirst()) {
                return cursor.getLong(cursor.getColumnIndex("expireTime"));
            }
            cursor.close();
            readableDatabase.close();
            return 0L;
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
            return 0L;
        }
    }

    /* renamed from: a */
    public void m3539a() {
        try {
            SQLiteDatabase writableDatabase = this.f3306a.getWritableDatabase();
            String str = "delete from " + C2808a.f3303a + " where expireTime < ?";
            SQLiteDatabase.class.getDeclaredMethod(C2798x.m3412b("007eNdh6ebYdkiied"), String.class, Object[].class).invoke(writableDatabase, str, new String[]{System.currentTimeMillis() + ""});
            writableDatabase.close();
        } catch (Throwable th) {
            C2809b.m3533a().m3536a(th);
        }
    }
}
