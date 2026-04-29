package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.sql.SQLException;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33692g {

    /* renamed from: c */
    public static C33692g f128988c;

    /* renamed from: a */
    public SQLiteDatabase f128989a;

    /* renamed from: b */
    public C33687b f128990b;

    /* renamed from: b */
    public synchronized boolean m136366b() {
        SQLiteDatabase sQLiteDatabase;
        String str;
        try {
            sQLiteDatabase = this.f128989a;
            str = C33688c.f.f128941a;
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(str, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str, null, null)) > 0;
    }

    /* renamed from: c */
    public synchronized boolean m136367c(String videoId) {
        String str;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128943c + " = ?";
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{videoId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(str2, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str2, str, strArr)) > 0;
    }

    /* renamed from: d */
    public synchronized boolean m136368d(String videoPath) {
        String str;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128949i + " = ?";
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{videoPath};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(str2, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str2, str, strArr)) > 0;
    }

    /* renamed from: p */
    public synchronized long m136379p(SSVideoLocalVideoBean localVideoBean) {
        SQLiteDatabase sQLiteDatabase;
        String str;
        String str2;
        ContentValues contentValuesM136378o;
        try {
            sQLiteDatabase = this.f128989a;
            str = C33688c.f.f128941a;
            str2 = C33688c.f.f128943c;
            contentValuesM136378o = m136378o(localVideoBean);
        } catch (Throwable th2) {
            throw th2;
        }
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(str, str2, contentValuesM136378o) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, str, str2, contentValuesM136378o);
    }

    /* renamed from: s */
    public synchronized boolean m136382s(SSVideoLocalVideoBean localVideoBean) {
        return m136384u(localVideoBean.getVideoId(), localVideoBean);
    }

    /* renamed from: t */
    public synchronized boolean m136383t(String remoteFilePath, SSVideoLocalVideoBean localVideoBean) {
        String str;
        ContentValues contentValuesM136378o;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128953m + " = ?";
            contentValuesM136378o = m136378o(localVideoBean);
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{remoteFilePath};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValuesM136378o, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValuesM136378o, str, strArr)) > 0;
    }

    /* renamed from: u */
    public synchronized boolean m136384u(String videoId, SSVideoLocalVideoBean localVideoBean) {
        String str;
        ContentValues contentValuesM136378o;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128943c + " = ?";
            contentValuesM136378o = m136378o(localVideoBean);
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{videoId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValuesM136378o, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValuesM136378o, str, strArr)) > 0;
    }

    /* renamed from: v */
    public synchronized boolean m136385v(String videoId, int downloadStatus) {
        String str;
        ContentValues contentValues;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128943c + " = ?";
            contentValues = new ContentValues();
            contentValues.put(C33688c.f.f128951k, Integer.valueOf(downloadStatus));
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{videoId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValues, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValues, str, strArr)) > 0;
    }

    /* renamed from: w */
    public synchronized boolean m136386w() {
        String str;
        ContentValues contentValues;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        try {
            str = C33688c.f.f128951k + " = 1";
            contentValues = new ContentValues();
            contentValues.put(C33688c.f.f128951k, (Integer) 2);
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValues, str, null) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValues, str, null)) > 0;
    }

    /* renamed from: x */
    public synchronized boolean m136387x(String videoId, int fileLength) {
        String str;
        ContentValues contentValues;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        String[] strArr;
        try {
            str = C33688c.f.f128943c + " = ?";
            contentValues = new ContentValues();
            contentValues.put(C33688c.f.f128945e, Integer.valueOf(fileLength));
            sQLiteDatabase = this.f128989a;
            str2 = C33688c.f.f128941a;
            strArr = new String[]{videoId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValues, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValues, str, strArr)) > 0;
    }

    /* renamed from: m */
    public static C33692g m136364m(Context context) {
        if (f128988c == null) {
            f128988c = new C33692g(context.getApplicationContext());
        }
        return f128988c;
    }

    /* renamed from: a */
    public final void m136365a() {
        if (this.f128989a.isOpen()) {
            try {
                this.f128989a.close();
                this.f128990b.m136331d();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public boolean m136369e(String videoId) {
        String str = C33688c.f.f128943c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {videoId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        int count = cursorQuery != null ? cursorQuery.getCount() : 0;
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: f */
    public LinkedList<SSVideoLocalVideoBean> m136370f() {
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str = C33688c.f.f128941a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<SSVideoLocalVideoBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.add(m136377n(cursorQuery));
        }
        return linkedList;
    }

    /* renamed from: g */
    public SSVideoLocalVideoBean m136371g(String videoFullName) {
        String str = C33688c.f.f128949i + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {videoFullName};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoLocalVideoBeanM136377n = cursorQuery.moveToFirst() ? m136377n(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoLocalVideoBeanM136377n;
    }

    /* renamed from: h */
    public LinkedList<SSVideoLocalVideoBean> m136372h(String subject) throws SQLException {
        String str = C33688c.f.f128947g + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {subject};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        LinkedList<SSVideoLocalVideoBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.add(m136377n(cursorQuery));
        }
        cursorQuery.close();
        return linkedList;
    }

    /* renamed from: i */
    public SSVideoLocalVideoBean m136373i(String videoName) throws SQLException {
        String str = C33688c.f.f128944d + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {videoName};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoLocalVideoBeanM136377n = cursorQuery.moveToFirst() ? m136377n(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoLocalVideoBeanM136377n;
    }

    /* renamed from: j */
    public SSVideoLocalVideoBean m136374j(String videoId) {
        String str = C33688c.f.f128943c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {videoId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoLocalVideoBeanM136377n = cursorQuery.moveToFirst() ? m136377n(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoLocalVideoBeanM136377n;
    }

    /* renamed from: k */
    public LinkedList<SSVideoLocalVideoBean> m136375k(int moduleId) {
        String str = C33688c.f.f128951k + " = 0 and " + C33688c.f.f128956p + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {String.valueOf(moduleId)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        LinkedList<SSVideoLocalVideoBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.add(m136377n(cursorQuery));
        }
        cursorQuery.close();
        return linkedList;
    }

    /* renamed from: l */
    public LinkedList<SSVideoLocalVideoBean> m136376l(int moduleId) {
        String str = C33688c.f.f128951k + " > 0 and " + C33688c.f.f128956p + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {String.valueOf(moduleId)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        LinkedList<SSVideoLocalVideoBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.add(m136377n(cursorQuery));
        }
        cursorQuery.close();
        return linkedList;
    }

    /* renamed from: n */
    public SSVideoLocalVideoBean m136377n(Cursor cursor) {
        SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean();
        sSVideoLocalVideoBean.setSeriesId(cursor.getString(cursor.getColumnIndex(C33688c.f.f128942b)));
        sSVideoLocalVideoBean.setVideoId(cursor.getString(cursor.getColumnIndex(C33688c.f.f128943c)));
        sSVideoLocalVideoBean.setVideoName(cursor.getString(cursor.getColumnIndex(C33688c.f.f128944d)));
        sSVideoLocalVideoBean.setSpeaker(cursor.getString(cursor.getColumnIndex(C33688c.f.f128946f)));
        sSVideoLocalVideoBean.setCateId(cursor.getString(cursor.getColumnIndex(C33688c.f.f128947g)));
        sSVideoLocalVideoBean.setCoverName(cursor.getString(cursor.getColumnIndex(C33688c.f.f128948h)));
        sSVideoLocalVideoBean.setFileName(cursor.getString(cursor.getColumnIndex(C33688c.f.f128949i)));
        sSVideoLocalVideoBean.setLocalPath(cursor.getString(cursor.getColumnIndex(C33688c.f.f128950j)));
        sSVideoLocalVideoBean.setFileLength(cursor.getInt(cursor.getColumnIndex(C33688c.f.f128945e)));
        sSVideoLocalVideoBean.setDownloadStatus(cursor.getInt(cursor.getColumnIndex(C33688c.f.f128951k)));
        sSVideoLocalVideoBean.setDownloadProgress(cursor.getInt(cursor.getColumnIndex(C33688c.f.f128952l)));
        sSVideoLocalVideoBean.setRemoteCoverUrl(cursor.getString(cursor.getColumnIndex(C33688c.f.f128954n)));
        sSVideoLocalVideoBean.setRemoteFileUrl(cursor.getString(cursor.getColumnIndex(C33688c.f.f128953m)));
        sSVideoLocalVideoBean.setAbstracts(cursor.getString(cursor.getColumnIndex(C33688c.f.f128955o)));
        sSVideoLocalVideoBean.setModuleId(cursor.getInt(cursor.getColumnIndex(C33688c.f.f128956p)));
        return sSVideoLocalVideoBean;
    }

    /* renamed from: o */
    public ContentValues m136378o(SSVideoLocalVideoBean localVideoBean) {
        ContentValues contentValues = new ContentValues();
        if (localVideoBean.getSeriesId() != null) {
            contentValues.put(C33688c.f.f128942b, localVideoBean.getSeriesId());
        }
        if (localVideoBean.getVideoId() != null) {
            contentValues.put(C33688c.f.f128943c, localVideoBean.getVideoId());
        }
        if (localVideoBean.getVideoName() != null) {
            contentValues.put(C33688c.f.f128944d, localVideoBean.getVideoName());
        }
        if (localVideoBean.getSpeaker() != null) {
            contentValues.put(C33688c.f.f128946f, localVideoBean.getSpeaker());
        }
        if (localVideoBean.getCateId() != null) {
            contentValues.put(C33688c.f.f128947g, localVideoBean.getCateId());
        }
        if (localVideoBean.getCoverName() != null) {
            contentValues.put(C33688c.f.f128948h, localVideoBean.getCoverName());
        }
        if (localVideoBean.getFileName() != null) {
            contentValues.put(C33688c.f.f128949i, localVideoBean.getFileName());
        }
        if (localVideoBean.getLocalPath() != null) {
            contentValues.put(C33688c.f.f128950j, localVideoBean.getLocalPath());
        }
        if (localVideoBean.getDownloadStatus() != null) {
            String str = C33688c.f.f128951k;
            Integer downloadStatus = localVideoBean.getDownloadStatus();
            downloadStatus.intValue();
            contentValues.put(str, downloadStatus);
        }
        if (localVideoBean.getDownloadProgress() != null) {
            String str2 = C33688c.f.f128952l;
            Integer downloadProgress = localVideoBean.getDownloadProgress();
            downloadProgress.intValue();
            contentValues.put(str2, downloadProgress);
        }
        if (localVideoBean.getRemoteCoverUrl() != null) {
            contentValues.put(C33688c.f.f128954n, localVideoBean.getRemoteCoverUrl());
        }
        if (localVideoBean.getFileLength() != null) {
            String str3 = C33688c.f.f128945e;
            Integer fileLength = localVideoBean.getFileLength();
            fileLength.intValue();
            contentValues.put(str3, fileLength);
        }
        if (localVideoBean.getRemoteFileUrl() != null) {
            contentValues.put(C33688c.f.f128953m, localVideoBean.getRemoteFileUrl());
        }
        if (localVideoBean.getAbstracts() != null) {
            contentValues.put(C33688c.f.f128955o, localVideoBean.getAbstracts());
        }
        contentValues.put(C33688c.f.f128956p, Integer.valueOf(localVideoBean.getModuleId()));
        return contentValues;
    }

    /* renamed from: q */
    public boolean m136380q() {
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str = C33688c.f.f128941a + " limit 1";
        String[] strArr = {C33688c.f.f128943c};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, strArr, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, strArr, null, null, null, null, null);
        if (cursorQuery != null) {
            z = cursorQuery.getCount() <= 0;
            cursorQuery.close();
        }
        return z;
    }

    /* renamed from: r */
    public boolean m136381r(String videoid) {
        String str = C33688c.f.f128943c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f128989a;
        String str2 = C33688c.f.f128941a;
        String[] strArr = {C33688c.f.f128943c, C33688c.f.f128944d, C33688c.f.f128946f};
        String[] strArr2 = {videoid};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, strArr, str, strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, strArr, str, strArr2, null, null, null);
        if (cursorQuery != null) {
            z = cursorQuery.getCount() <= 0;
            cursorQuery.close();
        }
        return z;
    }

    public C33692g(Context context) {
        C33687b c33687b = new C33687b(context);
        this.f128990b = c33687b;
        try {
            this.f128989a = c33687b.m136340m();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }
}
