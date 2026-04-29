package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33695j {

    /* renamed from: c */
    public static C33695j f128999c;

    /* renamed from: a */
    public SQLiteDatabase f129000a;

    /* renamed from: b */
    public C33687b f129001b;

    /* renamed from: f */
    public static C33695j m136422f(Context context) {
        if (f128999c == null) {
            f128999c = new C33695j(context.getApplicationContext());
        }
        return f128999c;
    }

    /* renamed from: a */
    public boolean m136423a() {
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str = C33688c.h.f128964a;
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(str, null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str, null, null)) > 0;
    }

    /* renamed from: b */
    public boolean m136424b(String seriesId) {
        String str = C33688c.h.f128966c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str2 = C33688c.h.f128964a;
        String[] strArr = {seriesId};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete(str2, str, strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, str2, str, strArr)) > 0;
    }

    /* renamed from: c */
    public boolean m136425c(String seriesId) {
        String str = C33688c.h.f128966c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str2 = C33688c.h.f128964a;
        String[] strArr = {seriesId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        int count = cursorQuery != null ? cursorQuery.getCount() : 0;
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: d */
    public VideoSeriesInfo m136426d(String seriesId) {
        String str = C33688c.h.f128966c + " = ?";
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str2 = C33688c.h.f128964a;
        String[] strArr = {seriesId};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str2, null, str, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str2, null, str, strArr, null, null, null);
        if (cursorQuery != null) {
            videoSeriesInfoM136428g = cursorQuery.moveToFirst() ? m136428g(cursorQuery) : null;
            cursorQuery.close();
        }
        return videoSeriesInfoM136428g;
    }

    /* renamed from: e */
    public LinkedList<VideoSeriesInfo> m136427e() {
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str = C33688c.h.f128964a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(str, null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, str, null, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<VideoSeriesInfo> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            linkedList.addFirst(m136428g(cursorQuery));
        }
        return linkedList;
    }

    /* renamed from: g */
    public VideoSeriesInfo m136428g(Cursor cursor) {
        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
        videoSeriesInfo.setSerid(cursor.getString(cursor.getColumnIndex(C33688c.h.f128966c)));
        videoSeriesInfo.setTitle(cursor.getString(cursor.getColumnIndex(C33688c.h.f128967d)));
        videoSeriesInfo.setKeySpeaker(cursor.getString(cursor.getColumnIndex(C33688c.h.f128971h)));
        videoSeriesInfo.setSpeakerPosition(cursor.getString(cursor.getColumnIndex(C33688c.h.f128972i)));
        videoSeriesInfo.setSpeakerPhoto(cursor.getString(cursor.getColumnIndex(C33688c.h.f128973j)));
        videoSeriesInfo.setSpeakerIntroduction(cursor.getString(cursor.getColumnIndex(C33688c.h.f128974k)));
        videoSeriesInfo.setCateId(cursor.getString(cursor.getColumnIndex(C33688c.h.f128965b)));
        videoSeriesInfo.setKeywords(cursor.getString(cursor.getColumnIndex(C33688c.h.f128968e)));
        videoSeriesInfo.setSearchtag(cursor.getString(cursor.getColumnIndex(C33688c.h.f128969f)));
        videoSeriesInfo.setSource(cursor.getString(cursor.getColumnIndex(C33688c.h.f128975l)));
        videoSeriesInfo.setCover(cursor.getString(cursor.getColumnIndex(C33688c.h.f128977n)));
        videoSeriesInfo.setCoverLarge(cursor.getString(cursor.getColumnIndex(C33688c.h.f128978o)));
        videoSeriesInfo.setAbstracts(cursor.getString(cursor.getColumnIndex(C33688c.h.f128976m)));
        videoSeriesInfo.setInstitution(cursor.getString(cursor.getColumnIndex(C33688c.h.f128970g)));
        return videoSeriesInfo;
    }

    /* renamed from: h */
    public ContentValues m136429h(VideoSeriesInfo videoSeries) {
        ContentValues contentValues = new ContentValues();
        if (videoSeries.getCateId() != null) {
            contentValues.put(C33688c.h.f128965b, videoSeries.getCateId());
        }
        if (videoSeries.getSerid() != null) {
            contentValues.put(C33688c.h.f128966c, videoSeries.getSerid());
        }
        if (videoSeries.getTitle() != null) {
            contentValues.put(C33688c.h.f128967d, videoSeries.getTitle());
        }
        if (videoSeries.getKeySpeaker() != null) {
            contentValues.put(C33688c.h.f128971h, videoSeries.getKeySpeaker());
        }
        if (videoSeries.getSpeakerPosition() != null) {
            contentValues.put(C33688c.h.f128972i, videoSeries.getSpeakerPosition());
        }
        if (videoSeries.getSpeakerPhoto() != null) {
            contentValues.put(C33688c.h.f128973j, videoSeries.getSpeakerPhoto());
        }
        if (videoSeries.getSpeakerIntroduction() != null) {
            contentValues.put(C33688c.h.f128974k, videoSeries.getSpeakerIntroduction());
        }
        if (videoSeries.getSource() != null) {
            contentValues.put(C33688c.h.f128975l, videoSeries.getSource());
        }
        if (videoSeries.getSearchtag() != null) {
            contentValues.put(C33688c.h.f128969f, videoSeries.getSearchtag());
        }
        if (videoSeries.getKeywords() != null) {
            contentValues.put(C33688c.h.f128968e, videoSeries.getKeywords());
        }
        if (videoSeries.getCover() != null) {
            contentValues.put(C33688c.h.f128977n, videoSeries.getCover());
        }
        if (videoSeries.getAbstracts() != null) {
            contentValues.put(C33688c.h.f128976m, videoSeries.getAbstracts());
        }
        if (videoSeries.getInstitution() != null) {
            contentValues.put(C33688c.h.f128970g, videoSeries.getInstitution());
        }
        return contentValues;
    }

    /* renamed from: i */
    public long m136430i(VideoSeriesInfo videoSeries) {
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str = C33688c.h.f128964a;
        String str2 = C33688c.h.f128966c;
        ContentValues contentValuesM136429h = m136429h(videoSeries);
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(str, str2, contentValuesM136429h) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, str, str2, contentValuesM136429h);
    }

    /* renamed from: j */
    public boolean m136431j(VideoSeriesInfo videoSeries) {
        String str = C33688c.h.f128966c + " = ?";
        ContentValues contentValuesM136429h = m136429h(videoSeries);
        SQLiteDatabase sQLiteDatabase = this.f129000a;
        String str2 = C33688c.h.f128964a;
        String[] strArr = {videoSeries.getSerid()};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update(str2, contentValuesM136429h, str, strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, str2, contentValuesM136429h, str, strArr)) > 0;
    }

    public C33695j(Context context) throws SQLException {
        C33687b c33687b = new C33687b(context);
        this.f129001b = c33687b;
        try {
            SQLiteDatabase sQLiteDatabaseM136340m = c33687b.m136340m();
            this.f129000a = sQLiteDatabaseM136340m;
            this.f129001b.m136337j(sQLiteDatabaseM136340m);
        } catch (java.sql.SQLException e11) {
            e11.printStackTrace();
        }
    }
}
