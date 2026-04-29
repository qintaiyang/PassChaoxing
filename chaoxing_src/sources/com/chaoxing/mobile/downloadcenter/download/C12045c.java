package com.chaoxing.mobile.downloadcenter.download;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.downloadcenter.download.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12045c extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f41438a = "DownloadDBHelper";

    /* renamed from: b */
    public static final String f41439b = "download";

    /* renamed from: c */
    public static final String f41440c = "_id";

    /* renamed from: d */
    public static final String f41441d = "id";

    /* renamed from: e */
    public static final String f41442e = "downloadUrl";

    /* renamed from: f */
    public static final String f41443f = "downloadState";

    /* renamed from: g */
    public static final String f41444g = "filepath";

    /* renamed from: h */
    public static final String f41445h = "filename";

    /* renamed from: i */
    public static final String f41446i = "title";

    /* renamed from: j */
    public static final String f41447j = "thumbnail";

    /* renamed from: k */
    public static final String f41448k = "finishedSize";

    /* renamed from: l */
    public static final String f41449l = "totalSize";

    /* renamed from: m */
    public static final String f41450m = "enclosure";

    /* renamed from: n */
    public static final String f41451n = "enclosure_1";

    /* renamed from: o */
    public static final String f41452o = "cateId";

    /* renamed from: p */
    public static final String f41453p = "json";

    /* renamed from: q */
    public static final int f41454q = 3;

    public C12045c(Context context, String name) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, 3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
        if (oldVersion < 3) {
            m46421n0(db2);
        }
    }

    /* renamed from: D */
    public List<DownloadTask> m46411D() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        String[] strArr2 = {"-2"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "cateId!=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "cateId!=?", strArr2, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: c0 */
    public List<DownloadTask> m46412c0(String Enclosure) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        String[] strArr2 = {Enclosure};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "enclosure=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "enclosure=?", strArr2, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: g */
    public final String m46414g() {
        StringBuffer stringBuffer = new StringBuffer("create table ");
        stringBuffer.append("download");
        stringBuffer.append("(");
        stringBuffer.append("_id");
        stringBuffer.append(" integer primary key autoincrement, ");
        stringBuffer.append("downloadUrl");
        stringBuffer.append(" text unique, ");
        stringBuffer.append(f41443f);
        stringBuffer.append(" text,");
        stringBuffer.append(f41444g);
        stringBuffer.append(" text, ");
        stringBuffer.append("filename");
        stringBuffer.append(" text, ");
        stringBuffer.append("title");
        stringBuffer.append(" text, ");
        stringBuffer.append(f41447j);
        stringBuffer.append(" text, ");
        stringBuffer.append(f41450m);
        stringBuffer.append(" text, ");
        stringBuffer.append(f41451n);
        stringBuffer.append(" text, ");
        stringBuffer.append("id");
        stringBuffer.append(" text, ");
        stringBuffer.append("json");
        stringBuffer.append(" text, ");
        stringBuffer.append("finishedSize");
        stringBuffer.append(" integer, ");
        stringBuffer.append("totalSize");
        stringBuffer.append(" integer,");
        stringBuffer.append("cateId");
        stringBuffer.append(" integer)");
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public final ContentValues m46416i(DownloadTask downloadTask) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("downloadUrl", downloadTask.getUrl());
        contentValues.put(f41443f, downloadTask.getDownloadState().toString());
        contentValues.put(f41444g, downloadTask.getFilePath());
        contentValues.put("filename", downloadTask.getFileName());
        contentValues.put("title", downloadTask.getTitle());
        contentValues.put(f41447j, downloadTask.getThumbnail());
        contentValues.put("finishedSize", Long.valueOf(downloadTask.getFinishedSize()));
        contentValues.put("totalSize", Long.valueOf(downloadTask.getTotalSize()));
        contentValues.put(f41450m, downloadTask.getEnclosure());
        contentValues.put("id", downloadTask.getId());
        contentValues.put("cateId", Integer.valueOf(downloadTask.getCateId()));
        contentValues.put(f41451n, downloadTask.getEnclosure1());
        if (!TextUtils.isEmpty(downloadTask.getContent())) {
            contentValues.put("json", downloadTask.getContent());
        }
        return contentValues;
    }

    /* renamed from: i0 */
    public List<DownloadTask> m46417i0() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "downloadState='FINISHED'", null, null, null, "_id desc") : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "downloadState='FINISHED'", null, null, null, "_id desc");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public List<DownloadTask> m46419l0() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "cateId= 0 or 1", null, null, null, "_id desc") : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "cateId= 0 or 1", null, null, null, "_id desc");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: m0 */
    public List<DownloadTask> m46420m0() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "downloadState<> 'FINISHED'", null, null, null, "_id desc") : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "downloadState<> 'FINISHED'", null, null, null, "_id desc");
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: n0 */
    public final void m46421n0(SQLiteDatabase db2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("_id");
        sb2.append(",");
        sb2.append("downloadUrl");
        sb2.append(",");
        sb2.append(f41443f);
        sb2.append(",");
        sb2.append(f41444g);
        sb2.append(",");
        sb2.append("filename");
        sb2.append(",");
        sb2.append("title");
        sb2.append(",");
        sb2.append(f41447j);
        sb2.append(",");
        sb2.append(f41450m);
        sb2.append(",");
        sb2.append(f41451n);
        sb2.append(",");
        sb2.append("id");
        sb2.append(",");
        sb2.append("finishedSize");
        sb2.append(",");
        sb2.append("totalSize");
        sb2.append(",");
        sb2.append("cateId");
        String str = "INSERT INTO download(" + sb2.toString() + ") SELECT " + sb2.toString() + " FROM download_temp";
        db2.beginTransaction();
        try {
            NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE download RENAME TO download_temp");
            NBSSQLiteInstrumentation.execSQL(db2, m46414g());
            NBSSQLiteInstrumentation.execSQL(db2, str);
            NBSSQLiteInstrumentation.execSQL(db2, "DROP TABLE download_temp");
            db2.setTransactionSuccessful();
        } catch (SQLException e11) {
            e11.printStackTrace();
        } finally {
            db2.endTransaction();
        }
    }

    /* renamed from: q */
    public List<DownloadTask> m46424q() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, null, null, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, null, null, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: v */
    public List<DownloadTask> m46425v() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        String[] strArr2 = {DownloadState.INITIALIZE.toString()};
        Cursor cursorQuery = !C0264s.m968a(readableDatabase) ? readableDatabase.query("download", strArr, "downloadState=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "downloadState=?", strArr2, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                DownloadTask downloadTask = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask.setFinishedSize(cursorQuery.getInt(6));
                downloadTask.setTotalSize(cursorQuery.getInt(7));
                downloadTask.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                arrayList.add(downloadTask);
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: f0 */
    public DownloadTask m46413f0(String id2) {
        Cursor cursorQuery;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        DownloadTask downloadTask = null;
        try {
            String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
            String[] strArr2 = {id2};
            if (!C0264s.m968a(readableDatabase)) {
                cursorQuery = readableDatabase.query("download", strArr, "id=?", strArr2, null, null, null);
            } else {
                cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "id=?", strArr2, null, null, null);
            }
            if (cursorQuery != null) {
                if (cursorQuery.moveToNext()) {
                    DownloadTask downloadTask2 = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                    try {
                        downloadTask2.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                        downloadTask2.setFinishedSize(cursorQuery.getInt(6));
                        downloadTask2.setTotalSize(cursorQuery.getInt(7));
                        downloadTask2.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                        downloadTask = downloadTask2;
                    } catch (Exception e11) {
                        e = e11;
                        downloadTask = downloadTask2;
                        e.printStackTrace();
                        return downloadTask;
                    }
                }
                cursorQuery.close();
            }
            return downloadTask;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: h */
    public void m46415h(DownloadTask downloadTask) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String[] strArr = {downloadTask.getId()};
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.delete("download", "id=?", strArr);
        } else {
            NBSSQLiteInstrumentation.delete(writableDatabase, "download", "id=?", strArr);
        }
    }

    /* renamed from: j */
    public void m46418j(DownloadTask downloadTask) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValuesM46416i = m46416i(downloadTask);
            if (!C0264s.m968a(writableDatabase)) {
                writableDatabase.insert("download", null, contentValuesM46416i);
            } else {
                NBSSQLiteInstrumentation.insert(writableDatabase, "download", null, contentValuesM46416i);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o0 */
    public void m46422o0(DownloadTask downloadTask) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValuesM46416i = m46416i(downloadTask);
        String[] strArr = {downloadTask.getId()};
        if (!C0264s.m968a(writableDatabase)) {
            writableDatabase.update("download", contentValuesM46416i, "id=?", strArr);
        } else {
            NBSSQLiteInstrumentation.update(writableDatabase, "download", contentValuesM46416i, "id=?", strArr);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        C6335d.m22919d().mo22909i(f41438a, "create download table.");
        String strM46414g = m46414g();
        C6335d.m22919d().mo22909i(f41438a, strM46414g);
        if (!C0264s.m968a(db2)) {
            db2.execSQL(strM46414g);
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, strM46414g);
        }
    }

    /* renamed from: p */
    public DownloadTask m46423p(String url) {
        Cursor cursorQuery;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String[] strArr = {"downloadUrl", f41443f, f41444g, "filename", "title", f41447j, "finishedSize", "totalSize", f41450m, "id", "cateId", f41451n, "json"};
        String[] strArr2 = {url};
        if (!C0264s.m968a(readableDatabase)) {
            cursorQuery = readableDatabase.query("download", strArr, "downloadUrl=?", strArr2, null, null, null);
        } else {
            cursorQuery = NBSSQLiteInstrumentation.query(readableDatabase, "download", strArr, "downloadUrl=?", strArr2, null, null, null);
        }
        DownloadTask downloadTask = null;
        if (cursorQuery != null) {
            if (cursorQuery.moveToNext()) {
                DownloadTask downloadTask2 = new DownloadTask(cursorQuery.getString(9), cursorQuery.getString(0), cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getString(5), cursorQuery.getString(8), cursorQuery.getString(11), cursorQuery.getInt(10));
                downloadTask2.setDownloadState(DownloadState.valueOf(cursorQuery.getString(1)));
                downloadTask2.setFinishedSize(cursorQuery.getInt(6));
                downloadTask2.setTotalSize(cursorQuery.getInt(7));
                downloadTask2.setContent(cursorQuery.getString(cursorQuery.getColumnIndex("json")));
                downloadTask = downloadTask2;
            }
            cursorQuery.close();
        }
        return downloadTask;
    }
}
