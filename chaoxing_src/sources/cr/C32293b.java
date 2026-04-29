package cr;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.reader.CReader;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p929rq.C39596d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: cr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32293b {
    /* renamed from: b */
    public boolean m131630b(String ssid, String title) {
        try {
            SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
            String[] strArr = {ssid, title};
            return (!C0264s.m968a(cReaderUserDB) ? cReaderUserDB.delete("bookMark", "ssid= ? AND title= ?", strArr) : NBSSQLiteInstrumentation.delete(cReaderUserDB, "bookMark", "ssid= ? AND title= ?", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public boolean m131632d(String ssid) {
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
                String[] strArr = {ssid};
                cursorQuery = !C0264s.m968a(cReaderUserDB) ? cReaderUserDB.query(true, "bookMark", null, "ssid= ? AND title IS NULL", strArr, null, null, null, null) : NBSSQLiteInstrumentation.query(cReaderUserDB, true, "bookMark", null, "ssid= ? AND title IS NULL", strArr, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            try {
                cursorQuery.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return z11;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C39596d m131634f(String ssid) throws Throwable {
        Exception exc;
        Cursor cursor;
        Throwable th2;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
                String[] strArr = {ssid};
                cursorQuery = !C0264s.m968a(cReaderUserDB) ? cReaderUserDB.query(true, "bookMark", null, "ssid= ? AND title IS NULL", strArr, null, null, null, null) : NBSSQLiteInstrumentation.query(cReaderUserDB, true, "bookMark", null, "ssid= ? AND title IS NULL", strArr, null, null, null, null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } catch (Exception e12) {
            exc = e12;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
        } catch (Exception e13) {
            cursor = cursorQuery;
            exc = e13;
            try {
                exc.printStackTrace();
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            } catch (Throwable th4) {
                th2 = th4;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th2;
                }
                try {
                    cursor2.close();
                    throw th2;
                } catch (Exception e14) {
                    e14.printStackTrace();
                    throw th2;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursorQuery;
            th2 = th;
            if (cursor2 != null) {
            }
        }
        if (cursorQuery.getCount() <= 0) {
            cursorQuery.close();
            return null;
        }
        cursorQuery.moveToFirst();
        C39596d c39596d = new C39596d();
        c39596d.f143701a = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("ssid"));
        c39596d.f143702b = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
        c39596d.f143703c = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("pageType"));
        c39596d.f143704d = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("pageNo"));
        c39596d.f143705e = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("readRecord"));
        c39596d.f143706f = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("remark"));
        c39596d.f143707g = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("insertTime"));
        c39596d.f143708h = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("updateTime"));
        try {
            cursorQuery.close();
            return c39596d;
        } catch (Exception e15) {
            e15.printStackTrace();
            return c39596d;
        }
    }

    /* renamed from: a */
    public boolean m131629a(String ssid, int pageType, int pageNo) {
        try {
            SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
            String[] strArr = {ssid, pageType + "", pageNo + ""};
            return (!C0264s.m968a(cReaderUserDB) ? cReaderUserDB.delete("bookMark", "ssid= ? AND pageType= ? AND pageNo= ?  AND title IS NOT NULL", strArr) : NBSSQLiteInstrumentation.delete(cReaderUserDB, "bookMark", "ssid= ? AND pageType= ? AND pageNo= ?  AND title IS NOT NULL", strArr)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public boolean m131631c(String ssid, int pageType, int pageNo) {
        boolean z11 = false;
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {ssid, pageType + "", pageNo + ""};
                SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
                cursorQuery = !C0264s.m968a(cReaderUserDB) ? cReaderUserDB.query(true, "bookMark", null, "ssid= ? AND pageType= ? AND pageNo= ? AND title is not null", strArr, null, null, null, null) : NBSSQLiteInstrumentation.query(cReaderUserDB, true, "bookMark", null, "ssid= ? AND pageType= ? AND pageNo= ? AND title is not null", strArr, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    z11 = true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            try {
                cursorQuery.close();
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return z11;
        } finally {
        }
    }

    /* renamed from: e */
    public List<C39596d> m131633e(String ssid) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            try {
                SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
                String[] strArr = {ssid};
                cursorQuery = !C0264s.m968a(cReaderUserDB) ? cReaderUserDB.query(true, "bookMark", null, "ssid= ? AND title IS NOT NULL ", strArr, null, null, "insertTime ASC", null) : NBSSQLiteInstrumentation.query(cReaderUserDB, true, "bookMark", null, "ssid= ? AND title IS NOT NULL ", strArr, null, null, "insertTime ASC", null);
                while (cursorQuery.moveToNext()) {
                    C39596d c39596d = new C39596d();
                    c39596d.f143701a = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("ssid"));
                    c39596d.f143702b = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("title"));
                    c39596d.f143703c = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("pageType"));
                    c39596d.f143704d = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("pageNo"));
                    c39596d.f143705e = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("readRecord"));
                    c39596d.f143706f = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("remark"));
                    c39596d.f143707g = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("insertTime"));
                    c39596d.f143708h = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("updateTime"));
                    arrayList.add(c39596d);
                }
                cursorQuery.close();
                return arrayList;
            } finally {
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        }
    }

    /* renamed from: g */
    public long m131635g(String ssid, String title, int pageType, int pageNo) {
        try {
            SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
            ContentValues contentValues = new ContentValues();
            contentValues.put("ssid", ssid);
            if (title != null) {
                contentValues.put("title", title);
                contentValues.put("bmType", (Integer) 1);
            }
            contentValues.put("pageType", Integer.valueOf(pageType));
            contentValues.put("pageNo", Integer.valueOf(pageNo));
            contentValues.put("remark", "");
            contentValues.put("insertTime", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("fontNo", (Integer) 0);
            contentValues.put("fontType", "");
            contentValues.put("readRecord", "");
            return !C0264s.m968a(cReaderUserDB) ? cReaderUserDB.insert("bookMark", null, contentValues) : NBSSQLiteInstrumentation.insert(cReaderUserDB, "bookMark", null, contentValues);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: i */
    public boolean m131637i(String ssid, String title, int pageType, int pageNo) {
        try {
            SQLiteDatabase cReaderUserDB = CReader.get().getCallback().getCReaderUserDB();
            ContentValues contentValues = new ContentValues();
            contentValues.put("ssid", ssid);
            contentValues.put("pageType", Integer.valueOf(pageType));
            contentValues.put("pageNo", Integer.valueOf(pageNo));
            contentValues.put("remark", "");
            contentValues.put("updateTime", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("fontNo", (Integer) 0);
            contentValues.put("fontType", "");
            contentValues.put("readRecord", "");
            if (title != null) {
                String[] strArr = {ssid, title};
                return (!C0264s.m968a(cReaderUserDB) ? cReaderUserDB.update("bookMark", contentValues, "ssid= ? AND title= ?", strArr) : NBSSQLiteInstrumentation.update(cReaderUserDB, "bookMark", contentValues, "ssid= ? AND title= ?", strArr)) > 0;
            }
            String[] strArr2 = {ssid};
            return (!C0264s.m968a(cReaderUserDB) ? cReaderUserDB.update("bookMark", contentValues, "ssid= ? AND title IS NULL", strArr2) : NBSSQLiteInstrumentation.update(cReaderUserDB, "bookMark", contentValues, "ssid= ? AND title IS NULL", strArr2)) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public void m131636h(String ssid, int pageType, int pageNo) {
        if (m131632d(ssid)) {
            m131637i(ssid, null, pageType, pageNo);
        } else {
            m131635g(ssid, null, pageType, pageNo);
        }
    }
}
