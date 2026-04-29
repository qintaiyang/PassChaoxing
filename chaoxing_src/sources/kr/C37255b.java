package kr;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nr.C37998c;
import p855p9.C38962a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: kr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37255b {

    /* renamed from: a */
    public Context f137583a;

    /* renamed from: b */
    public C37998c f137584b;

    /* renamed from: a */
    public void m153206a(int i11) {
        SQLiteDatabase readableDatabase = this.f137584b.getReadableDatabase();
        String[] strArr = {i11 + ""};
        if (C0264s.m968a(readableDatabase)) {
            NBSSQLiteInstrumentation.delete(readableDatabase, "imageAttTable", "imageId = ?", strArr);
        } else {
            readableDatabase.delete("imageAttTable", "imageId = ?", strArr);
        }
        readableDatabase.close();
    }

    /* renamed from: b */
    public void m153207b(int i11) {
        SQLiteDatabase readableDatabase = this.f137584b.getReadableDatabase();
        String[] strArr = {i11 + ""};
        if (C0264s.m968a(readableDatabase)) {
            NBSSQLiteInstrumentation.delete(readableDatabase, "imageAttTable", "reminderId = ?", strArr);
        } else {
            readableDatabase.delete("imageAttTable", "reminderId = ?", strArr);
        }
        readableDatabase.close();
    }

    /* renamed from: c */
    public int m153208c(AttImage attImage) {
        SQLiteDatabase readableDatabase = this.f137584b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("reminderId", Integer.valueOf(attImage.getReminderId()));
        contentValues.put("position", Integer.valueOf(attImage.getPosition()));
        contentValues.put("localUrl", attImage.getLocalUrl());
        contentValues.put("romoteUrl", attImage.getRomoteUrl());
        long jInsert = !C0264s.m968a(readableDatabase) ? readableDatabase.insert("imageAttTable", null, contentValues) : NBSSQLiteInstrumentation.insert(readableDatabase, "imageAttTable", null, contentValues);
        readableDatabase.close();
        return new Long(jInsert).intValue();
    }

    /* renamed from: d */
    public void m153209d(List<AttImage> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<AttImage> it = list.iterator();
        while (it.hasNext()) {
            m153208c(it.next());
        }
    }

    /* renamed from: e */
    public List<AttImage> m153210e(int i11) {
        SQLiteDatabase readableDatabase = this.f137584b.getReadableDatabase();
        String[] strArr = {"imageId", "reminderId", "position", "localUrl", "romoteUrl"};
        String[] strArr2 = {"" + i11};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("imageAttTable", strArr, "reminderId = ?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "imageAttTable", strArr, "reminderId = ?", strArr2, null, null, null);
        ArrayList arrayList = cursorQuery.getCount() > 0 ? new ArrayList() : null;
        while (cursorQuery.moveToNext()) {
            arrayList.add(new AttImage(cursorQuery.getInt(C38962a.m158925a(cursorQuery, "imageId")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "reminderId")), cursorQuery.getInt(C38962a.m158925a(cursorQuery, "position")), cursorQuery.getString(C38962a.m158925a(cursorQuery, "localUrl")), cursorQuery.getString(C38962a.m158925a(cursorQuery, "romoteUrl"))));
        }
        cursorQuery.close();
        readableDatabase.close();
        return arrayList;
    }

    /* renamed from: f */
    public int m153211f(AttImage attImage) {
        SQLiteDatabase readableDatabase = this.f137584b.getReadableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("reminderId", Integer.valueOf(attImage.getReminderId()));
        contentValues.put("position", Integer.valueOf(attImage.getPosition()));
        contentValues.put("localUrl", attImage.getLocalUrl());
        contentValues.put("romoteUrl", attImage.getRomoteUrl());
        long jInsert = !C0264s.m968a(readableDatabase) ? readableDatabase.insert("imageAttTable", null, contentValues) : NBSSQLiteInstrumentation.insert(readableDatabase, "imageAttTable", null, contentValues);
        readableDatabase.close();
        return new Long(jInsert).intValue();
    }

    public C37255b(Context context) {
        this.f137584b = new C37998c(context);
        this.f137583a = context;
    }
}
