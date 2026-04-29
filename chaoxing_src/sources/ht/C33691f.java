package ht;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33691f {

    /* renamed from: c */
    public static C33691f f128985c;

    /* renamed from: a */
    public SQLiteDatabase f128986a;

    /* renamed from: b */
    public C33687b f128987b;

    /* renamed from: a */
    public synchronized void m136357a(String videoId) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f128986a;
            Object[] objArr = {videoId};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "delete from download_data where video_id=?", objArr);
            } else {
                sQLiteDatabase.execSQL("delete from download_data where video_id=?", objArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public synchronized void m136362g(String videoId, Map<Integer, Integer> map, int fileSize) {
        this.f128986a.beginTransaction();
        try {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                SQLiteDatabase sQLiteDatabase = this.f128986a;
                Object[] objArr = {videoId, entry.getKey(), entry.getValue(), Integer.valueOf(fileSize)};
                if (C0264s.m968a(sQLiteDatabase)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "insert into download_data(video_id, thread_id, thread_pos, thread_total) values(?,?,?,?)", objArr);
                } else {
                    sQLiteDatabase.execSQL("insert into download_data(video_id, thread_id, thread_pos, thread_total) values(?,?,?,?)", objArr);
                }
            }
            this.f128986a.setTransactionSuccessful();
            this.f128986a.endTransaction();
        } catch (Throwable th2) {
            this.f128986a.endTransaction();
            throw th2;
        }
    }

    /* renamed from: h */
    public synchronized void m136363h(String videoId, int threadId, int pos) {
        try {
            SQLiteDatabase sQLiteDatabase = this.f128986a;
            Object[] objArr = {Integer.valueOf(pos), videoId, Integer.valueOf(threadId)};
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "update download_data set thread_pos=? where video_id=? and thread_id=?", objArr);
            } else {
                sQLiteDatabase.execSQL("update download_data set thread_pos=? where video_id=? and thread_id=?", objArr);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public static C33691f m136356e(Context context) {
        if (f128985c == null) {
            f128985c = new C33691f(context.getApplicationContext());
        }
        return f128985c;
    }

    /* renamed from: b */
    public ArrayList<String> m136358b() {
        SQLiteDatabase sQLiteDatabase = this.f128986a;
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select video_id from download_data", null) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select video_id from download_data", null);
        ArrayList<String> arrayList = new ArrayList<>();
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C33688c.d.f128909b)));
        }
        cursorRawQuery.close();
        return arrayList;
    }

    /* renamed from: c */
    public Map<Integer, Integer> m136359c(String videoId) {
        SQLiteDatabase sQLiteDatabase = this.f128986a;
        String[] strArr = {videoId};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select thread_id, thread_pos from download_data where video_id=?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select thread_id, thread_pos from download_data where video_id=?", strArr);
        HashMap map = new HashMap();
        while (cursorRawQuery.moveToNext()) {
            map.put(Integer.valueOf(cursorRawQuery.getInt(0)), Integer.valueOf(cursorRawQuery.getInt(1)));
        }
        cursorRawQuery.close();
        return map;
    }

    /* renamed from: d */
    public int m136360d(String videoId) {
        SQLiteDatabase sQLiteDatabase = this.f128986a;
        String[] strArr = {videoId};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select thread_pos from download_data where video_id=?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select thread_pos from download_data where video_id=?", strArr);
        int i11 = -1;
        while (cursorRawQuery.moveToNext()) {
            i11 += cursorRawQuery.getInt(0);
        }
        cursorRawQuery.close();
        return i11;
    }

    /* renamed from: f */
    public int m136361f(String videoId) {
        SQLiteDatabase sQLiteDatabase = this.f128986a;
        String[] strArr = {videoId};
        Cursor cursorRawQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery("select thread_total from download_data where video_id=?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "select thread_total from download_data where video_id=?", strArr);
        int i11 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : -1;
        cursorRawQuery.close();
        return i11;
    }

    public C33691f(Context context) throws SQLException {
        C33687b c33687b = new C33687b(context);
        this.f128987b = c33687b;
        try {
            SQLiteDatabase sQLiteDatabaseM136340m = c33687b.m136340m();
            this.f128986a = sQLiteDatabaseM136340m;
            this.f128987b.m136332e(sQLiteDatabaseM136340m);
        } catch (java.sql.SQLException e11) {
            e11.printStackTrace();
        }
    }
}
