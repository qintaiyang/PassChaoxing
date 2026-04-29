package ht;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import p694jt.C35202d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33686a {

    /* renamed from: A */
    public static final String f128862A = "主讲人简介";

    /* renamed from: B */
    public static final String f128863B = "小图片";

    /* renamed from: C */
    public static final String f128864C = "主讲人头像";

    /* renamed from: D */
    public static final String f128865D = "date";

    /* renamed from: E */
    public static final String f128866E = "vID";

    /* renamed from: F */
    public static final String f128867F = "主讲人ID";

    /* renamed from: f */
    public static final String f128868f = "CategoryLocalDbAdapter";

    /* renamed from: g */
    public static final int f128869g = 1;

    /* renamed from: h */
    public static final String f128870h = "video_info_category_local.db";

    /* renamed from: i */
    public static final String f128871i = "视频主讲人信息表";

    /* renamed from: j */
    public static final String f128872j = "视频信息表";

    /* renamed from: k */
    public static final String f128873k = "视频分类表";

    /* renamed from: l */
    public static final String f128874l = "视频系列专题表";

    /* renamed from: m */
    public static final String f128875m = "分类号";

    /* renamed from: n */
    public static final String f128876n = "分类名称";

    /* renamed from: o */
    public static final String f128877o = "级别";

    /* renamed from: p */
    public static final String f128878p = "父分类号";

    /* renamed from: q */
    public static final String f128879q = "isnode";

    /* renamed from: r */
    public static final String f128880r = "indexorderid";

    /* renamed from: s */
    public static final String f128881s = "系列ID";

    /* renamed from: t */
    public static final String f128882t = "系列名称";

    /* renamed from: u */
    public static final String f128883u = "分类号";

    /* renamed from: v */
    public static final String f128884v = "分类名称";

    /* renamed from: w */
    public static final String f128885w = "主讲人";

    /* renamed from: x */
    public static final String f128886x = "scorexj";

    /* renamed from: y */
    public static final String f128887y = "scoreCount";

    /* renamed from: z */
    public static final String f128888z = "clickcount";

    /* renamed from: c */
    public Context f128891c;

    /* renamed from: a */
    public SQLiteDatabase f128889a = null;

    /* renamed from: b */
    public a f128890b = null;

    /* renamed from: d */
    public ArrayList<C35202d> f128892d = null;

    /* renamed from: e */
    public ArrayList<VideoSeriesInfo> f128893e = null;

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|29|3|4|(1:6)(2:8|(1:10)(9:11|12|31|13|(1:15)(1:19)|16|(1:23)|24|25))|7|12|31|13|(0)(0)|16|(0)|24|25|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0096, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().mo22908e("get-SeriesCount", "get all SeriesCount: key =[" + r14 + "], error=", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0090 A[Catch: Exception -> 0x0096, TryCatch #1 {Exception -> 0x0096, blocks: (B:13:0x007f, B:15:0x0090, B:19:0x0099), top: B:31:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099 A[Catch: Exception -> 0x0096, TRY_LEAVE, TryCatch #1 {Exception -> 0x0096, blocks: (B:13:0x007f, B:15:0x0090, B:19:0x0099), top: B:31:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c2  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m136322j(String key, int type) {
        String str;
        String str2;
        try {
            m136325m();
            Cursor cursorQuery = null;
            if (type == 1) {
                str2 = "系列名称 like '%" + key + "%' OR " + f128885w + " like '%" + key + "%' OR " + f128862A + " like '%" + key + "%' OR 分类名称 like '%" + key + "%'";
            } else {
                if (key.equals("")) {
                    str = null;
                    String[] strArr = {f128881s};
                    SQLiteDatabase sQLiteDatabase = this.f128889a;
                    cursorQuery = C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(true, f128874l, strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, true, f128874l, strArr, str, null, null, null, null, null);
                    int count = cursorQuery != null ? cursorQuery.getCount() : 0;
                    cursorQuery.close();
                    m136313a();
                    return count;
                }
                str2 = "分类号 like '%," + key + "%,'";
            }
            str = str2;
            String[] strArr2 = {f128881s};
            SQLiteDatabase sQLiteDatabase2 = this.f128889a;
            cursorQuery = C0264s.m968a(sQLiteDatabase2) ? sQLiteDatabase2.query(true, f128874l, strArr2, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase2, true, f128874l, strArr2, str, null, null, null, null, null);
            if (cursorQuery != null) {
            }
            cursorQuery.close();
            m136313a();
            return count;
        } catch (SQLException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        public a(final C33686a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        public a(final C33686a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) {
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
        }
    }

    /* renamed from: a */
    public final void m136313a() {
        this.f128890b.close();
    }

    /* renamed from: b */
    public LinkedList<SSVideoPlayListBean> m136314b() {
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        String[] strArr = {C33688c.d.f128909b, C33688c.d.f128910c, C33688c.d.f128911d, "category_id", C33688c.d.f128913f, C33688c.d.f128914g, C33688c.d.f128918k, C33688c.d.f128915h, C33688c.d.f128916i, C33688c.d.f128917j, C33688c.d.f128919l, "series_id", C33688c.d.f128921n, C33688c.d.f128922o, C33688c.d.f128924q, "scoreCount", C33688c.d.f128926s};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("", strArr, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "", strArr, null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList<SSVideoPlayListBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean();
            sSVideoPlayListBean.setStrVideoId(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128909b)));
            sSVideoPlayListBean.setStrVideoName(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128910c)));
            sSVideoPlayListBean.setStrSpeaker(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128911d)));
            linkedList.addFirst(sSVideoPlayListBean);
        }
        return linkedList;
    }

    /* renamed from: c */
    public Cursor m136315c(String videoId) throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        String[] strArr = {C33688c.d.f128909b, C33688c.d.f128910c, C33688c.d.f128911d, "category_id", C33688c.d.f128913f, C33688c.d.f128914g, C33688c.d.f128918k, C33688c.d.f128915h, C33688c.d.f128916i, C33688c.d.f128917j, C33688c.d.f128919l, "series_id", C33688c.d.f128921n, C33688c.d.f128922o, C33688c.d.f128924q, "scoreCount", C33688c.d.f128926s};
        String[] strArr2 = {videoId};
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("", strArr, "video_id=?", strArr2, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "", strArr, "video_id=?", strArr2, null, null, null);
    }

    /* renamed from: d */
    public LinkedList<SSVideoLocalVideoBean> m136316d() throws SQLException {
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        String[] strArr = {C33688c.d.f128909b, C33688c.d.f128910c, C33688c.d.f128911d, "category_id", C33688c.d.f128913f, C33688c.d.f128918k, "video_file_length", C33688c.d.f128914g, "video_download_status", "video_download_progress", "video_download_remote_cover_url", "video_download_remote_file_url", C33688c.d.f128926s};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(f128871i, strArr, "video_download_status>0", null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, f128871i, strArr, "video_download_status>0", null, null, null, null);
        LinkedList<SSVideoLocalVideoBean> linkedList = new LinkedList<>();
        while (cursorQuery.moveToNext()) {
            SSVideoLocalVideoBean sSVideoLocalVideoBean = new SSVideoLocalVideoBean();
            sSVideoLocalVideoBean.setVideoId(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128909b)));
            sSVideoLocalVideoBean.setVideoName(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128910c)));
            sSVideoLocalVideoBean.setSpeaker(cursorQuery.getString(cursorQuery.getColumnIndex(C33688c.d.f128911d)));
            linkedList.addFirst(sSVideoLocalVideoBean);
        }
        cursorQuery.close();
        return linkedList;
    }

    /* renamed from: e */
    public final Cursor m136317e(String sparent, int ilevel) {
        String str;
        try {
            m136325m();
        } catch (SQLException e11) {
            C6335d.m22919d().mo22908e("get-CategoryNameData", "open:", e11);
        }
        String[] strArr = {"分类号", "分类名称", f128877o, f128878p, f128879q, f128880r};
        if (sparent.equals("")) {
            str = "级别=" + ilevel + " ORDER BY " + f128880r + " ASC";
        } else {
            str = "级别=" + ilevel + " AND " + f128878p + "='" + sparent + "' ORDER BY 分类号 ASC";
        }
        C6335d.m22919d().mo22905d("获取分类名", "sparent =" + sparent + ", level=" + ilevel + ", where=" + str);
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase sQLiteDatabase = this.f128889a;
            String str2 = str;
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(true, f128873k, strArr, str2, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, true, f128873k, strArr, str2, null, null, null, null, null);
            C6335d.m22919d().mo22905d(f128868f, "get all CategoryNameDate level =" + ilevel);
        } catch (Exception e12) {
            C6335d.m22919d().mo22908e("get-CategoryNameData", "2:get all CategoryNameDate level =" + ilevel + ", error=", e12);
        }
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        m136313a();
        return cursorQuery;
    }

    /* renamed from: g */
    public final Cursor m136319g(String serid, int idx) {
        String str;
        try {
            m136325m();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        String[] strArr = {f128881s, f128882t, f128863B, f128888z, f128886x, "scoreCount", "date", f128862A, f128885w, f128864C, "分类名称", "分类号"};
        if (serid.equals("")) {
            str = "vID>=" + idx + " and " + f128866E + "<" + (idx + 20) + " ORDER BY " + f128881s + " ASC";
        } else {
            str = "分类号 like '%," + serid + "%,'";
        }
        String str2 = str;
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(true, f128874l, strArr, str2, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, true, f128874l, strArr, str2, null, null, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        m136313a();
        C6335d.m22919d().mo22905d(f128868f, "get all CategoryNameDate level =" + idx);
        return cursorQuery;
    }

    /* renamed from: i */
    public final Cursor m136321i(String key) {
        String str;
        try {
            m136325m();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
        String[] strArr = {f128881s, f128882t, f128863B, f128888z, f128886x, "scoreCount", "date", f128862A, f128885w, f128864C, "分类名称", "分类号"};
        Cursor cursorQuery = null;
        if (key.equals("")) {
            str = null;
        } else {
            str = "系列名称 like '%" + key + "%' OR " + f128885w + " like '%" + key + "%' OR " + f128862A + " like '%" + key + "%' OR 分类名称 like '%" + key + "%'";
        }
        try {
            SQLiteDatabase sQLiteDatabase = this.f128889a;
            cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query(true, f128874l, strArr, str, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, true, f128874l, strArr, str, null, null, null, null, null);
        } catch (Exception e12) {
            C6335d.m22919d().mo22908e("get-SeriesSearch", "get all Series Search Data: key =[" + key + "], error=", e12);
        }
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        m136313a();
        C6335d.m22919d().mo22905d(f128868f, "get all Search CategoryDate");
        return cursorQuery;
    }

    /* renamed from: l */
    public long m136324l(SSVideoLocalVideoBean localVideoBean) {
        ContentValues contentValues = new ContentValues();
        if (localVideoBean.getVideoId() != null) {
            contentValues.put(C33688c.d.f128909b, localVideoBean.getVideoId());
        }
        if (localVideoBean.getVideoName() != null) {
            contentValues.put(C33688c.d.f128910c, localVideoBean.getVideoName());
        }
        if (localVideoBean.getSpeaker() != null) {
            contentValues.put(C33688c.d.f128911d, localVideoBean.getSpeaker());
        }
        if (localVideoBean.getCateId() != null) {
            contentValues.put("category_id", localVideoBean.getCateId());
        }
        if (localVideoBean.getCoverName() != null) {
            contentValues.put(C33688c.d.f128913f, localVideoBean.getCoverName());
        }
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        return !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert(f128872j, C33688c.d.f128909b, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, f128872j, C33688c.d.f128909b, contentValues);
    }

    /* renamed from: m */
    public final void m136325m() throws SQLException {
        if (this.f128890b == null) {
            this.f128890b = new a(this, this.f128891c, f128870h);
        }
        this.f128889a = this.f128890b.getWritableDatabase();
    }

    /* renamed from: n */
    public boolean m136326n(String seriesId, int currentPlay) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C33688c.d.f128921n, Integer.valueOf(currentPlay));
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        String[] strArr = {seriesId};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("", contentValues, "series_id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "", contentValues, "series_id=?", strArr)) > 0;
    }

    /* renamed from: o */
    public boolean m136327o(String videoId, SSVideoPlayListBean playListBean) {
        ContentValues contentValues = new ContentValues();
        if (playListBean.getStrAbstract() != null) {
            contentValues.put(C33688c.d.f128926s, playListBean.getStrAbstract());
        }
        SQLiteDatabase sQLiteDatabase = this.f128889a;
        String[] strArr = {videoId};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("", contentValues, "video_id=?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "", contentValues, "video_id=?", strArr)) > 0;
    }

    public C33686a(Context context) {
        this.f128891c = context;
    }

    /* renamed from: f */
    public ArrayList<C35202d> m136318f(String sparent, int ilevel) {
        Cursor cursorM136317e = m136317e(sparent, ilevel);
        if (cursorM136317e == null) {
            return null;
        }
        cursorM136317e.moveToFirst();
        if (cursorM136317e.getCount() <= 0) {
            return null;
        }
        this.f128892d = new ArrayList<>();
        do {
            C35202d c35202d = new C35202d();
            c35202d.m140016i(cursorM136317e.getString(0));
            c35202d.m140023p(cursorM136317e.getString(1));
            c35202d.m140022o(cursorM136317e.getString(2));
            c35202d.m140020m(cursorM136317e.getString(3));
            String string = cursorM136317e.getString(4);
            if (string.equals("")) {
                string = "0";
            }
            c35202d.m140019l(string);
            this.f128892d.add(c35202d);
        } while (cursorM136317e.moveToNext());
        cursorM136317e.close();
        return this.f128892d;
    }

    /* renamed from: h */
    public ArrayList<VideoSeriesInfo> m136320h(String key) {
        Cursor cursorM136321i = m136321i(key);
        if (cursorM136321i == null) {
            return null;
        }
        cursorM136321i.moveToFirst();
        if (cursorM136321i.getCount() <= 0) {
            return null;
        }
        this.f128893e = new ArrayList<>();
        do {
            VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
            videoSeriesInfo.setSerid(cursorM136321i.getString(0));
            videoSeriesInfo.setTitle(cursorM136321i.getString(1));
            videoSeriesInfo.setCover(cursorM136321i.getString(2));
            String string = cursorM136321i.getString(3);
            String str = "0";
            String str2 = "";
            if (string == null || string.equals("")) {
                string = "0";
            }
            videoSeriesInfo.setPlaytimes(string);
            String string2 = cursorM136321i.getString(4);
            if (string2 == null || string2.equals("")) {
                string2 = "0";
            }
            videoSeriesInfo.setScore(string2);
            String string3 = cursorM136321i.getString(5);
            if (string3 != null && !string3.equals("")) {
                str = string3;
            }
            videoSeriesInfo.setScoreCount(str);
            videoSeriesInfo.setDate(cursorM136321i.getString(6));
            String string4 = cursorM136321i.getString(7);
            if (string4 != null && !string4.equals("")) {
                str2 = string4;
            }
            videoSeriesInfo.setAbstracts(str2);
            videoSeriesInfo.setKeySpeaker(cursorM136321i.getString(8));
            videoSeriesInfo.setSpeakerPhoto(cursorM136321i.getString(9));
            videoSeriesInfo.setSubject(cursorM136321i.getString(10));
            this.f128893e.add(videoSeriesInfo);
        } while (cursorM136321i.moveToNext());
        cursorM136321i.close();
        return this.f128893e;
    }

    /* renamed from: k */
    public ArrayList<VideoSeriesInfo> m136323k(String serid, int idx) {
        Cursor cursorM136319g = m136319g(serid, idx);
        if (cursorM136319g == null) {
            return null;
        }
        cursorM136319g.moveToFirst();
        if (cursorM136319g.getCount() <= 0) {
            return null;
        }
        this.f128893e = new ArrayList<>();
        do {
            VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
            videoSeriesInfo.setSerid(cursorM136319g.getString(0));
            videoSeriesInfo.setTitle(cursorM136319g.getString(1));
            videoSeriesInfo.setCover(cursorM136319g.getString(2));
            String string = cursorM136319g.getString(3);
            String str = "0";
            String str2 = "";
            if (string == null || string.equals("")) {
                string = "0";
            }
            videoSeriesInfo.setPlaytimes(string);
            String string2 = cursorM136319g.getString(4);
            if (string2 == null || string2.equals("")) {
                string2 = "0";
            }
            videoSeriesInfo.setScore(string2);
            String string3 = cursorM136319g.getString(5);
            if (string3 != null && !string3.equals("")) {
                str = string3;
            }
            videoSeriesInfo.setScoreCount(str);
            videoSeriesInfo.setDate(cursorM136319g.getString(6));
            String string4 = cursorM136319g.getString(7);
            if (string4 != null && !string4.equals("")) {
                str2 = string4;
            }
            videoSeriesInfo.setAbstracts(str2);
            videoSeriesInfo.setKeySpeaker(cursorM136319g.getString(8));
            videoSeriesInfo.setSpeakerPhoto(cursorM136319g.getString(9));
            videoSeriesInfo.setSubject(cursorM136319g.getString(10));
            this.f128893e.add(videoSeriesInfo);
        } while (cursorM136319g.moveToNext());
        cursorM136319g.close();
        return this.f128893e;
    }
}
