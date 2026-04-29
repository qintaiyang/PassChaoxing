package p516dh;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32590a {

    /* renamed from: a */
    public C32592c f125953a;

    /* renamed from: a */
    public void m132513a() {
        C32592c c32592c = this.f125953a;
        if (c32592c != null) {
            c32592c.close();
        }
    }

    /* renamed from: b */
    public int m132514b(String path) {
        SQLiteDatabase readableDatabase = this.f125953a.getReadableDatabase();
        String[] strArr = {path};
        return !C0264s.m968a(readableDatabase) ? readableDatabase.delete("zipdata", "filepath=?", strArr) : NBSSQLiteInstrumentation.delete(readableDatabase, "zipdata", "filepath=?", strArr);
    }

    /* renamed from: c */
    public String m132515c(String path) {
        SQLiteDatabase readableDatabase = this.f125953a.getReadableDatabase();
        String[] strArr = {path};
        Cursor cursorRawQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.rawQuery("select filepath from zipdata where filepath=?", strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, "select filepath from zipdata where filepath=?", strArr);
        String string = null;
        while (cursorRawQuery.moveToNext()) {
            string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(C12045c.f41444g));
        }
        cursorRawQuery.close();
        return string;
    }

    /* renamed from: d */
    public void m132516d(String path) throws SQLException {
        SQLiteDatabase readableDatabase = this.f125953a.getReadableDatabase();
        Object[] objArr = {path};
        if (C0264s.m968a(readableDatabase)) {
            NBSSQLiteInstrumentation.execSQL(readableDatabase, "insert into zipdata(filepath) values(?)", objArr);
        } else {
            readableDatabase.execSQL("insert into zipdata(filepath) values(?)", objArr);
        }
    }

    public C32590a(Context c11) {
        this.f125953a = C32592c.m132525a(c11);
    }
}
