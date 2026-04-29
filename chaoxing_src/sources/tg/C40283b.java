package tg;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Looper;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.AbstractC6770j;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.dao.C17346r;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import hk.C33666o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40283b {

    /* renamed from: e */
    public static int f146754e;

    /* renamed from: f */
    public static C40283b f146755f;

    /* renamed from: g */
    public static int f146756g;

    /* renamed from: a */
    public a f146757a;

    /* renamed from: b */
    public Context f146758b;

    /* renamed from: c */
    public String f146759c;

    /* renamed from: d */
    public Class[] f146760d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tg.b$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:73:0x008a). Please report as a decompilation issue!!! */
        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            C40283b.f146754e = oldVersion;
            for (Class cls : C40283b.this.f146760d) {
                try {
                    AbstractC6770j abstractC6770j = (AbstractC6770j) cls.newInstance();
                    if (!C6761a.m24584m(db2, abstractC6770j.mo4381c())) {
                        C6761a.m24577f(db2, abstractC6770j, abstractC6770j.mo4381c());
                    } else if (!abstractC6770j.mo4383e(db2, oldVersion, newVersion)) {
                        C6761a.m24574c(db2, abstractC6770j, abstractC6770j.mo4381c());
                    }
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                } catch (InstantiationException e12) {
                    e12.printStackTrace();
                }
            }
            if (C6761a.m24585n(db2, C14164z.f48665d)) {
                C40283b.this.m163635b(db2, new C14164z());
            }
            if (C6761a.m24584m(db2, C17342n.f61923d) && oldVersion < 151) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C17342n.f61945z, (Integer) 1);
                    contentValues.put(C17342n.f61917A, (Integer) 1);
                    if (C0264s.m968a(db2)) {
                        NBSSQLiteInstrumentation.update(db2, C17342n.f61923d, contentValues, null, null);
                    } else {
                        db2.update(C17342n.f61923d, contentValues, null, null);
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            try {
                C40283b.this.m163637d(db2);
            } catch (Exception e14) {
                e14.printStackTrace();
            }
            try {
                C40283b.this.m163638e(db2);
            } catch (Exception e15) {
                e15.printStackTrace();
            }
            if (C6761a.m24584m(db2, C33666o.f128696d)) {
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "update list_noticeinfo set sendTag = send_sign where sendTag is null");
                } else {
                    db2.execSQL("update list_noticeinfo set sendTag = send_sign where sendTag is null");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_2 on list_noticeinfo(puid,sendTag,isread,readStatus)");
                } else {
                    db2.execSQL("create index if not exists idx_select_notice_2 on list_noticeinfo(puid,sendTag,isread,readStatus)");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_3 on list_noticeinfo(puid,folderId,sendTag,isread,readStatus)");
                } else {
                    db2.execSQL("create index if not exists idx_select_notice_3 on list_noticeinfo(puid,folderId,sendTag,isread,readStatus)");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "delete from list_noticeinfo where rowid not in(select max(rowid) from list_noticeinfo group by puid, id, sendTag)");
                } else {
                    db2.execSQL("delete from list_noticeinfo where rowid not in(select max(rowid) from list_noticeinfo group by puid, id, sendTag)");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                } else {
                    db2.execSQL("create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_5 on list_noticeinfo(puid,foldId)");
                } else {
                    db2.execSQL("create index if not exists idx_select_notice_5 on list_noticeinfo(puid,foldId)");
                }
                if (C0264s.m968a(db2)) {
                    NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_6 on list_noticeinfo(puid,foldId,folderId,recycle)");
                } else {
                    db2.execSQL("create index if not exists idx_select_notice_6 on list_noticeinfo(puid,foldId,folderId,recycle)");
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C40283b.f146754e = -1;
            for (Class cls : C40283b.this.f146760d) {
                try {
                    AbstractC6770j abstractC6770j = (AbstractC6770j) cls.newInstance();
                    C6761a.m24577f(db2, abstractC6770j, abstractC6770j.mo4381c());
                    if (C26117w.m106852d(abstractC6770j.mo4381c(), C40303v.f146801d) && C6761a.m24584m(db2, C40303v.f146801d)) {
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_image on note_imgs(id)");
                        } else {
                            db2.execSQL("create unique index if not exists idx_select_image on note_imgs(id)");
                        }
                    }
                    if (C26117w.m106852d(abstractC6770j.mo4381c(), C17346r.f61993d) && C6761a.m24584m(db2, C17346r.f61993d)) {
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_note on note2(local_id)");
                        } else {
                            db2.execSQL("create unique index if not exists idx_select_note on note2(local_id)");
                        }
                    }
                    if (C26117w.m106852d(abstractC6770j.mo4381c(), C17342n.f61923d) && C6761a.m24584m(db2, C17342n.f61923d)) {
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_notebook on note_book2(local_id)");
                        } else {
                            db2.execSQL("create unique index if not exists idx_select_notebook on note_book2(local_id)");
                        }
                    }
                    if (C26117w.m106852d(abstractC6770j.mo4381c(), C33666o.f128696d) && C6761a.m24584m(db2, C33666o.f128696d)) {
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "update list_noticeinfo set sendTag = send_sign where sendTag is null");
                        } else {
                            db2.execSQL("update list_noticeinfo set sendTag = send_sign where sendTag is null");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_2 on list_noticeinfo(puid,sendTag,isread,readStatus)");
                        } else {
                            db2.execSQL("create index if not exists idx_select_notice_2 on list_noticeinfo(puid,sendTag,isread,readStatus)");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_3 on list_noticeinfo(puid,folderId,sendTag,isread,readStatus)");
                        } else {
                            db2.execSQL("create index if not exists idx_select_notice_3 on list_noticeinfo(puid,folderId,sendTag,isread,readStatus)");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "delete from list_noticeinfo where rowid not in(select max(rowid) from list_noticeinfo group by puid, id, sendTag)");
                        } else {
                            db2.execSQL("delete from list_noticeinfo where rowid not in(select max(rowid) from list_noticeinfo group by puid, id, sendTag)");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                        } else {
                            db2.execSQL("create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_5 on list_noticeinfo(puid,foldId)");
                        } else {
                            db2.execSQL("create index if not exists idx_select_notice_5 on list_noticeinfo(puid,foldId)");
                        }
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, "create index if not exists idx_select_notice_6 on list_noticeinfo(puid,foldId,folderId,recycle)");
                        } else {
                            db2.execSQL("create index if not exists idx_select_notice_6 on list_noticeinfo(puid,foldId,folderId,recycle)");
                        }
                    }
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                } catch (InstantiationException e12) {
                    e12.printStackTrace();
                }
            }
        }

        public a(final C40283b this$0, Context context, String name) {
            this(this$0, context, name, C40283b.f146756g);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            super.onConfigure(db2);
            setWriteAheadLoggingEnabled(true);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C40283b this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    public C40283b(Context context) {
        this.f146757a = null;
        this.f146758b = null;
        this.f146758b = context.getApplicationContext();
    }

    /* renamed from: g */
    public static synchronized C40283b m163634g(Context context) {
        try {
            if (f146755f == null) {
                f146755f = new C40283b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f146755f;
    }

    /* renamed from: b */
    public final void m163635b(SQLiteDatabase db2, AbstractC6770j table) {
        String str = "select name from sqlite_master where type='table' and name like '" + table.mo4381c() + "%';";
        Cursor cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                C6761a.m24574c(db2, table, String.format("\"%s\"", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"))));
            }
            cursorRawQuery.close();
        }
    }

    /* renamed from: d */
    public void m163637d(SQLiteDatabase db2) throws SQLException {
        if (C6761a.m24584m(db2, C17346r.f61993d)) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "delete from note2 where rowid not in(select max(rowid) from note2 group by local_id)");
            } else {
                db2.execSQL("delete from note2 where rowid not in(select max(rowid) from note2 group by local_id)");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_note on note2(local_id)");
            } else {
                db2.execSQL("create unique index if not exists idx_select_note on note2(local_id)");
            }
        }
    }

    /* renamed from: e */
    public void m163638e(SQLiteDatabase db2) throws SQLException {
        if (C6761a.m24584m(db2, C17342n.f61923d)) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "delete from note_book2 where rowid not in(select max(rowid) from note_book2 group by local_id)");
            } else {
                db2.execSQL("delete from note_book2 where rowid not in(select max(rowid) from note_book2 group by local_id)");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "create unique index if not exists idx_select_notebook on note_book2(local_id)");
            } else {
                db2.execSQL("create unique index if not exists idx_select_notebook on note_book2(local_id)");
            }
        }
    }

    /* renamed from: f */
    public Context m163639f() {
        return this.f146758b;
    }

    /* renamed from: h */
    public SQLiteDatabase m163640h() {
        if (this.f146757a == null) {
            this.f146757a = new a(this, this.f146758b, this.f146759c);
        }
        try {
            return this.f146757a.getReadableDatabase();
        } catch (SQLiteDatabaseLockedException e11) {
            e11.printStackTrace();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            try {
                Thread.sleep(300L);
                return m163640h();
            } catch (InterruptedException e12) {
                e12.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: i */
    public SQLiteDatabase m163641i() throws InterruptedException {
        if (this.f146757a == null) {
            this.f146757a = new a(this, this.f146758b, this.f146759c);
        }
        try {
            return this.f146757a.getWritableDatabase();
        } catch (Exception e11) {
            e11.printStackTrace();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            try {
                Thread.sleep(300L);
                return m163641i();
            } catch (InterruptedException e12) {
                e12.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: j */
    public SQLiteDatabase m163642j() throws java.sql.SQLException {
        if (this.f146757a == null) {
            this.f146757a = new a(this, this.f146758b, this.f146759c);
        }
        return this.f146757a.getWritableDatabase();
    }

    /* renamed from: k */
    public void m163643k(String dbName, Class[] dbTables) throws InterruptedException {
        this.f146759c = dbName;
        this.f146760d = dbTables;
        m163641i();
    }

    public C40283b() {
        this.f146757a = null;
        this.f146758b = null;
    }

    /* renamed from: c */
    public void m163636c() {
    }
}
