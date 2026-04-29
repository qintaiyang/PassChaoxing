package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33694i {

    /* renamed from: c */
    public static final String f128995c = C33693h.class.getSimpleName();

    /* renamed from: d */
    public static C33694i f128996d;

    /* renamed from: a */
    public SQLiteDatabase f128997a;

    /* renamed from: b */
    public C33687b f128998b;

    /* renamed from: m */
    public boolean m136419m(VideoPlayRecordInfo playRecordInfo) {
        VideoPlayRecordInfo videoPlayRecordInfoM136413f;
        try {
            videoPlayRecordInfoM136413f = m136413f(playRecordInfo);
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        if (videoPlayRecordInfoM136413f == null) {
            C6335d.m22919d().mo22909i(f128995c, "insert record info:" + playRecordInfo.toString());
            return m136418l(playRecordInfo) != -1;
        }
        if (videoPlayRecordInfoM136413f.getPlayLength() > playRecordInfo.getPlayLength()) {
            if (videoPlayRecordInfoM136413f.getTotlaLength() <= playRecordInfo.getTotlaLength()) {
            }
            return false;
        }
        C6335d.m22919d().mo22909i(f128995c, "update record info:" + playRecordInfo.toString());
        return m136421o(playRecordInfo);
    }

    /* renamed from: g */
    public static C33694i m136407g(Context context) {
        if (f128996d == null) {
            f128996d = new C33694i(context);
        }
        return f128996d;
    }

    /* renamed from: a */
    public void m136408a() {
        if (this.f128997a.isOpen()) {
            try {
                this.f128997a.close();
                this.f128998b.m136331d();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public boolean m136409b() {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.e.f128933a, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.e.f128933a, null, null)) > 0;
    }

    /* renamed from: c */
    public boolean m136410c(String seriesId) {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        String[] strArr = {seriesId};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.e.f128933a, "series_id = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.e.f128933a, "series_id = ?", strArr)) > 0;
    }

    /* renamed from: d */
    public LinkedList<VideoPlayRecordInfo> m136411d() {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.e.f128933a, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.e.f128933a, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<VideoPlayRecordInfo> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.add(m136414h(cursorQuery));
        }
        return linkedList;
    }

    /* renamed from: e */
    public List<VideoPlayRecordInfo> m136412e(String seriesId) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        String[] strArr = {seriesId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.e.f128933a, null, "series_id = ? ", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.e.f128933a, null, "series_id = ? ", strArr, null, null, null);
        ArrayList arrayList = new ArrayList();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                arrayList.add(m136414h(cursorQuery));
            }
            cursorQuery.close();
        }
        return arrayList;
    }

    /* renamed from: f */
    public VideoPlayRecordInfo m136413f(VideoPlayRecordInfo recordInfo) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        String[] strArr = {recordInfo.getSeriesId(), "" + recordInfo.getVideoEpisode()};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.e.f128933a, null, "series_id = ? AND video_episode = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.e.f128933a, null, "series_id = ? AND video_episode = ?", strArr, null, null, null);
        if (cursorQuery != null) {
            videoPlayRecordInfoM136414h = cursorQuery.moveToFirst() ? m136414h(cursorQuery) : null;
            cursorQuery.close();
        }
        return videoPlayRecordInfoM136414h;
    }

    /* renamed from: h */
    public final VideoPlayRecordInfo m136414h(Cursor cursor) {
        VideoPlayRecordInfo videoPlayRecordInfo = new VideoPlayRecordInfo();
        videoPlayRecordInfo.setSeriesId(cursor.getString(cursor.getColumnIndex("series_id")));
        videoPlayRecordInfo.setVideoEpisode(cursor.getInt(cursor.getColumnIndex(C33688c.e.f128935c)));
        videoPlayRecordInfo.setPlayLength(cursor.getInt(cursor.getColumnIndex(C33688c.e.f128936d)));
        videoPlayRecordInfo.setTotlaLength(cursor.getInt(cursor.getColumnIndex(C33688c.e.f128937e)));
        return videoPlayRecordInfo;
    }

    /* renamed from: i */
    public List<VideoPlayRecordInfo> m136415i(int limit, int currentPage) {
        String str = C33688c.d.f128908a + ", " + C33688c.e.f128933a;
        String[] strArr = {"play_record.series_id", C33688c.d.f128910c, C33688c.d.f128914g, C33688c.e.f128935c, C33688c.e.f128936d, C33688c.d.f128917j};
        String str2 = C33688c.d.f128908a + C3734b.f7400h + "series_id = " + C33688c.e.f128933a + C3734b.f7400h + "series_id and " + C33688c.d.f128921n + " - 1 = " + C33688c.e.f128935c + " and " + C33688c.d.f128930w + " = 1";
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, strArr, str2, null, null, null, "last_update desc") : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, strArr, str2, null, null, null, "last_update desc");
        if (cursorQuery == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorQuery.moveToNext()) {
            arrayList.add(m136416j(cursorQuery));
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: j */
    public final VideoPlayRecordInfo m136416j(Cursor cursor) {
        VideoPlayRecordInfo videoPlayRecordInfo = new VideoPlayRecordInfo();
        videoPlayRecordInfo.setSeriesId(cursor.getString(cursor.getColumnIndex("series_id")));
        videoPlayRecordInfo.setVideoEpisode(cursor.getInt(cursor.getColumnIndex(C33688c.e.f128935c)));
        videoPlayRecordInfo.setPlayLength(cursor.getInt(cursor.getColumnIndex(C33688c.e.f128936d)));
        videoPlayRecordInfo.setName(cursor.getString(cursor.getColumnIndex(C33688c.d.f128910c)));
        videoPlayRecordInfo.setVideoName(cursor.getString(cursor.getColumnIndex(C33688c.d.f128914g)));
        videoPlayRecordInfo.setVideoCover(cursor.getString(cursor.getColumnIndex(C33688c.d.f128917j)));
        return videoPlayRecordInfo;
    }

    /* renamed from: k */
    public ContentValues m136417k(VideoPlayRecordInfo localVideoBean) {
        ContentValues contentValues = new ContentValues();
        if (localVideoBean.getSeriesId() != null) {
            contentValues.put("series_id", localVideoBean.getSeriesId());
        }
        contentValues.put(C33688c.e.f128935c, Integer.valueOf(localVideoBean.getVideoEpisode()));
        contentValues.put(C33688c.e.f128936d, Integer.valueOf(localVideoBean.getPlayLength()));
        contentValues.put(C33688c.e.f128937e, Integer.valueOf(localVideoBean.getTotlaLength()));
        contentValues.put(C33688c.e.f128938f, Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    /* renamed from: l */
    public long m136418l(VideoPlayRecordInfo localVideoBean) {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        ContentValues contentValuesM136417k = m136417k(localVideoBean);
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(C33688c.e.f128933a, "series_id", contentValuesM136417k) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, C33688c.e.f128933a, "series_id", contentValuesM136417k);
    }

    /* renamed from: n */
    public boolean m136420n(String seriesId) {
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        String[] strArr = {"series_id"};
        String[] strArr2 = {seriesId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.e.f128933a, strArr, "series_id = ?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.e.f128933a, strArr, "series_id = ?", strArr2, null, null, null);
        if (cursorQuery != null) {
            z = cursorQuery.getCount() <= 0;
            cursorQuery.close();
        }
        return z;
    }

    public C33694i(Context context) throws android.database.SQLException {
        C33687b c33687b = new C33687b(context.getApplicationContext());
        this.f128998b = c33687b;
        try {
            SQLiteDatabase sQLiteDatabaseM136340m = c33687b.m136340m();
            this.f128997a = sQLiteDatabaseM136340m;
            this.f128998b.m136336i(sQLiteDatabaseM136340m);
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o */
    public boolean m136421o(VideoPlayRecordInfo recordInfo) {
        int iUpdate;
        ContentValues contentValuesM136417k = m136417k(recordInfo);
        SQLiteDatabase sQLiteDatabase = this.f128997a;
        String[] strArr = {recordInfo.getSeriesId(), "" + recordInfo.getVideoEpisode()};
        if (!C0264s.m968a(sQLiteDatabase)) {
            iUpdate = sQLiteDatabase.update(C33688c.e.f128933a, contentValuesM136417k, "series_id = ? AND video_episode = ?", strArr);
        } else {
            iUpdate = NBSSQLiteInstrumentation.update(sQLiteDatabase, C33688c.e.f128933a, contentValuesM136417k, "series_id = ? AND video_episode = ?", strArr);
        }
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }
}
