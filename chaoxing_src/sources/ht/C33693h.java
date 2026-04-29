package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.sql.SQLException;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33693h {

    /* renamed from: c */
    public static final String f128991c = "h";

    /* renamed from: d */
    public static C33693h f128992d;

    /* renamed from: a */
    public SQLiteDatabase f128993a;

    /* renamed from: b */
    public C33687b f128994b;

    /* renamed from: a */
    public synchronized boolean m136389a() {
        SQLiteDatabase sQLiteDatabase;
        try {
            sQLiteDatabase = this.f128993a;
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.d.f128908a, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.d.f128908a, null, null)) > 0;
    }

    /* renamed from: b */
    public synchronized boolean m136390b(String videoId) {
        SQLiteDatabase sQLiteDatabase;
        String[] strArr;
        try {
            sQLiteDatabase = this.f128993a;
            strArr = new String[]{videoId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.d.f128908a, "video_id = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.d.f128908a, "video_id = ?", strArr)) > 0;
    }

    /* renamed from: c */
    public synchronized boolean m136391c(String seriesId) {
        SQLiteDatabase sQLiteDatabase;
        String[] strArr;
        try {
            sQLiteDatabase = this.f128993a;
            strArr = new String[]{seriesId};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.d.f128908a, "series_id = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.d.f128908a, "series_id = ?", strArr)) > 0;
    }

    /* renamed from: d */
    public synchronized boolean m136392d(String videoPath) {
        SQLiteDatabase sQLiteDatabase;
        String[] strArr;
        try {
            sQLiteDatabase = this.f128993a;
            strArr = new String[]{videoPath};
        } catch (Throwable th2) {
            throw th2;
        }
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(C33688c.d.f128908a, "video_file_name = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, C33688c.d.f128908a, "video_file_name = ?", strArr)) > 0;
    }

    /* renamed from: g */
    public SSVideoPlayListBean m136395g(String seriesId) throws SQLException {
        try {
            SQLiteDatabase sQLiteDatabase = this.f128993a;
            String[] strArr = {seriesId};
            Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.d.f128908a, null, "series_id = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.d.f128908a, null, "series_id = ?", strArr, null, null, null);
            if (cursorQuery != null) {
                sSVideoPlayListBeanM136398k = cursorQuery.moveToFirst() ? m136398k(cursorQuery) : null;
                cursorQuery.close();
            }
            return sSVideoPlayListBeanM136398k;
        } catch (Exception e11) {
            e11.printStackTrace();
            return sSVideoPlayListBeanM136398k;
        }
    }

    /* renamed from: m */
    public synchronized long m136400m(SSVideoPlayListBean playListBean) {
        SQLiteDatabase sQLiteDatabase;
        ContentValues contentValuesM136399l;
        try {
            sQLiteDatabase = this.f128993a;
            contentValuesM136399l = m136399l(playListBean);
        } catch (Throwable th2) {
            throw th2;
        }
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(C33688c.d.f128908a, C33688c.d.f128909b, contentValuesM136399l) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, C33688c.d.f128908a, C33688c.d.f128909b, contentValuesM136399l);
    }

    /* renamed from: n */
    public boolean m136401n(String seriesId, int currentPlay, int currentPlayTime, int lastProgress) {
        return m136402o(seriesId, currentPlay, currentPlayTime, lastProgress, 0, 0, null);
    }

    /* renamed from: o */
    public boolean m136402o(String seriesId, int currentPlay, int currentPlayTime, int lastProgress, int totalCount, int moduleId, String videoName) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(C33688c.d.f128921n, Integer.valueOf(currentPlay));
            contentValues.put(C33688c.d.f128915h, Integer.valueOf(currentPlayTime));
            contentValues.put(C33688c.d.f128928u, Integer.valueOf(lastProgress));
            contentValues.put(C33688c.d.f128929v, Integer.valueOf(totalCount));
            contentValues.put(C33688c.d.f128930w, Integer.valueOf(moduleId));
            if (videoName != null) {
                contentValues.put(C33688c.d.f128914g, videoName);
            }
            return m136404q(seriesId, "series_id = ?", contentValues) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: p */
    public boolean m136403p(String seriesId, int lastPlay, int moduleId) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(C33688c.d.f128927t, Integer.valueOf(lastPlay));
            contentValues.put(C33688c.d.f128930w, Integer.valueOf(moduleId));
            return m136404q(seriesId, "series_id = ?", contentValues) > 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: q */
    public final synchronized int m136404q(String seriesId, String where, ContentValues values) {
        SQLiteDatabase sQLiteDatabase;
        String[] strArr;
        while (true) {
            try {
                try {
                    if (!this.f128993a.isDbLockedByOtherThreads() && !this.f128993a.isDbLockedByCurrentThread()) {
                        break;
                    }
                    C6335d.m22919d().mo22909i(f128991c, "update === db is locked by other or current threads!");
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        sQLiteDatabase = this.f128993a;
        strArr = new String[]{seriesId};
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(C33688c.d.f128908a, values, where, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, C33688c.d.f128908a, values, where, strArr);
    }

    /* renamed from: j */
    public static C33693h m136388j(Context context) {
        if (f128992d == null) {
            f128992d = new C33693h(context);
        }
        return f128992d;
    }

    /* renamed from: e */
    public LinkedList<SSVideoPlayListBean> m136393e() {
        SQLiteDatabase sQLiteDatabase = this.f128993a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.d.f128908a, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.d.f128908a, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<SSVideoPlayListBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.addFirst(m136398k(cursorQuery));
        }
        return linkedList;
    }

    /* renamed from: f */
    public SSVideoPlayListBean m136394f(String videoFullName) {
        SQLiteDatabase sQLiteDatabase = this.f128993a;
        String[] strArr = {videoFullName};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.d.f128908a, null, "video_file_name = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.d.f128908a, null, "video_file_name = ?", strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoPlayListBeanM136398k = cursorQuery.moveToFirst() ? m136398k(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoPlayListBeanM136398k;
    }

    /* renamed from: h */
    public SSVideoPlayListBean m136396h(String videoId) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128993a;
        String[] strArr = {videoId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.d.f128908a, null, "video_id = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.d.f128908a, null, "video_id = ?", strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoPlayListBeanM136398k = cursorQuery.moveToFirst() ? m136398k(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoPlayListBeanM136398k;
    }

    /* renamed from: i */
    public SSVideoPlayListBean m136397i(String videoName) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128993a;
        String[] strArr = {videoName};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(C33688c.d.f128908a, null, "video_name = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, C33688c.d.f128908a, null, "video_name = ?", strArr, null, null, null);
        if (cursorQuery != null) {
            sSVideoPlayListBeanM136398k = cursorQuery.moveToFirst() ? m136398k(cursorQuery) : null;
            cursorQuery.close();
        }
        return sSVideoPlayListBeanM136398k;
    }

    /* renamed from: k */
    public SSVideoPlayListBean m136398k(Cursor cursor) {
        SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
        sSVideoPlayListBean.setStrVideoId(cursor.getString(cursor.getColumnIndex(C33688c.d.f128909b)));
        sSVideoPlayListBean.setStrVideoName(cursor.getString(cursor.getColumnIndex(C33688c.d.f128910c)));
        sSVideoPlayListBean.setStrSpeaker(cursor.getString(cursor.getColumnIndex(C33688c.d.f128911d)));
        sSVideoPlayListBean.setStrCateId(cursor.getString(cursor.getColumnIndex("category_id")));
        sSVideoPlayListBean.setStrCoverName(cursor.getString(cursor.getColumnIndex(C33688c.d.f128913f)));
        sSVideoPlayListBean.setStrVideoFileName(cursor.getString(cursor.getColumnIndex(C33688c.d.f128914g)));
        sSVideoPlayListBean.setStrVideoLocalPath(cursor.getString(cursor.getColumnIndex(C33688c.d.f128918k)));
        sSVideoPlayListBean.setnCurrentPlayTime(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128915h)));
        sSVideoPlayListBean.setnVideoType(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128916i)));
        sSVideoPlayListBean.setStrRemoteCoverUrl(cursor.getString(cursor.getColumnIndex(C33688c.d.f128917j)));
        sSVideoPlayListBean.setStrM3u8Url(cursor.getString(cursor.getColumnIndex(C33688c.d.f128919l)));
        sSVideoPlayListBean.setStrSeriesId(cursor.getString(cursor.getColumnIndex("series_id")));
        sSVideoPlayListBean.setnCurrentPlay(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128921n)));
        sSVideoPlayListBean.setStrPlayTimes(cursor.getString(cursor.getColumnIndex(C33688c.d.f128922o)));
        sSVideoPlayListBean.setStrScore(cursor.getString(cursor.getColumnIndex(C33688c.d.f128924q)));
        sSVideoPlayListBean.setStrScore(cursor.getString(cursor.getColumnIndex("scoreCount")));
        sSVideoPlayListBean.setStrAbstract(cursor.getString(cursor.getColumnIndex(C33688c.d.f128926s)));
        sSVideoPlayListBean.setLastPlay(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128927t)));
        sSVideoPlayListBean.setLastProgress(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128928u)));
        sSVideoPlayListBean.setTotalCount(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128929v)));
        sSVideoPlayListBean.setModuleId(cursor.getInt(cursor.getColumnIndex(C33688c.d.f128930w)));
        return sSVideoPlayListBean;
    }

    /* renamed from: l */
    public ContentValues m136399l(SSVideoPlayListBean playListBean) {
        ContentValues contentValues = new ContentValues();
        if (playListBean.getStrVideoId() != null) {
            contentValues.put(C33688c.d.f128909b, playListBean.getStrVideoId());
        }
        if (playListBean.getStrVideoName() != null) {
            contentValues.put(C33688c.d.f128910c, playListBean.getStrVideoName());
        }
        if (playListBean.getStrSpeaker() != null) {
            contentValues.put(C33688c.d.f128911d, playListBean.getStrSpeaker());
        }
        if (playListBean.getStrCateId() != null) {
            contentValues.put("category_id", playListBean.getStrCateId());
        }
        if (playListBean.getStrCoverName() != null) {
            contentValues.put(C33688c.d.f128913f, playListBean.getStrCoverName());
        }
        if (playListBean.getStrVideoFileName() != null) {
            contentValues.put(C33688c.d.f128914g, playListBean.getStrVideoFileName());
        }
        if (playListBean.getStrVideoLocalPath() != null) {
            contentValues.put(C33688c.d.f128918k, playListBean.getStrVideoLocalPath());
        }
        if (playListBean.getnCurrentPlayTime() != null) {
            contentValues.put(C33688c.d.f128915h, playListBean.getnCurrentPlayTime());
        }
        if (playListBean.getnVideoType() != null) {
            Integer num = playListBean.getnVideoType();
            num.intValue();
            contentValues.put(C33688c.d.f128916i, num);
        }
        if (playListBean.getStrRemoteCoverUrl() != null) {
            contentValues.put(C33688c.d.f128917j, playListBean.getStrRemoteCoverUrl());
        }
        if (playListBean.getStrM3u8Url() != null) {
            contentValues.put(C33688c.d.f128919l, playListBean.getStrM3u8Url());
        }
        if (playListBean.getStrSeriesId() != null) {
            contentValues.put("series_id", playListBean.getStrSeriesId());
        }
        if (playListBean.getnCurrentPlay() != null) {
            Integer num2 = playListBean.getnCurrentPlay();
            num2.intValue();
            contentValues.put(C33688c.d.f128921n, num2);
        }
        if (playListBean.getStrPlayTimes() != null) {
            contentValues.put(C33688c.d.f128922o, playListBean.getStrPlayTimes());
        }
        if (playListBean.getStrScore() != null) {
            contentValues.put(C33688c.d.f128924q, playListBean.getStrScore());
        }
        if (playListBean.getStrScoreCount() != null) {
            contentValues.put("scoreCount", playListBean.getStrScoreCount());
        }
        if (playListBean.getStrAbstract() != null) {
            contentValues.put(C33688c.d.f128926s, playListBean.getStrAbstract());
        }
        contentValues.put(C33688c.d.f128927t, Integer.valueOf(playListBean.getLastPlay()));
        contentValues.put(C33688c.d.f128928u, Integer.valueOf(playListBean.getLastProgress()));
        contentValues.put(C33688c.d.f128929v, Integer.valueOf(playListBean.getTotalCount()));
        contentValues.put(C33688c.d.f128930w, Integer.valueOf(playListBean.getModuleId()));
        return contentValues;
    }

    /* renamed from: r */
    public boolean m136405r(String videoFullName, SSVideoPlayListBean playListBean) {
        return m136404q(videoFullName, "video_file_name = ?", m136399l(playListBean)) > 0;
    }

    /* renamed from: s */
    public boolean m136406s(String videoId, SSVideoPlayListBean playListBean) {
        return m136404q(videoId, "video_id = ?", m136399l(playListBean)) > 0;
    }

    public C33693h(Context context) {
        C33687b c33687b = new C33687b(context.getApplicationContext());
        this.f128994b = c33687b;
        try {
            this.f128993a = c33687b.m136340m();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }
}
