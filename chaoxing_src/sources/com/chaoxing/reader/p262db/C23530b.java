package com.chaoxing.reader.p262db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.db.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23530b implements InterfaceC23529a {

    /* renamed from: a */
    public final RoomDatabase f87541a;

    /* renamed from: b */
    public final EntityInsertionAdapter<Preference> f87542b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<Preference> f87543c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<Preference> f87544d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.b$a */
    public class a extends EntityInsertionAdapter<Preference> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`userId`,`style`,`textLevel`,`brightness`,`fontId_ZH`,`fontId_EN`,`pageStyle`) VALUES (?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final Preference entity) {
            if (entity.getUserId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUserId());
            }
            statement.bindLong(2, entity.getStyle());
            statement.bindLong(3, entity.getTextLevel());
            statement.bindLong(4, entity.getBrightness());
            if (entity.getFontId_ZH() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getFontId_ZH());
            }
            if (entity.getFontId_EN() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getFontId_EN());
            }
            statement.bindLong(7, entity.getPageStyle());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.b$b */
    public class b extends EntityDeletionOrUpdateAdapter<Preference> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `Preference` WHERE `userId` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final Preference entity) {
            if (entity.getUserId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUserId());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.b$c */
    public class c extends EntityDeletionOrUpdateAdapter<Preference> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `Preference` SET `userId` = ?,`style` = ?,`textLevel` = ?,`brightness` = ?,`fontId_ZH` = ?,`fontId_EN` = ?,`pageStyle` = ? WHERE `userId` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final Preference entity) {
            if (entity.getUserId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUserId());
            }
            statement.bindLong(2, entity.getStyle());
            statement.bindLong(3, entity.getTextLevel());
            statement.bindLong(4, entity.getBrightness());
            if (entity.getFontId_ZH() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getFontId_ZH());
            }
            if (entity.getFontId_EN() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getFontId_EN());
            }
            statement.bindLong(7, entity.getPageStyle());
            if (entity.getUserId() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getUserId());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.db.b$d */
    public class d implements Callable<Preference> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ Preference call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Preference preferenceCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return preferenceCall;
        }

        public d(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public Preference call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Preference preference = null;
            String string = null;
            Cursor cursorQuery = DBUtil.query(C23530b.this.f87541a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "style");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "textLevel");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "brightness");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontId_ZH");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontId_EN");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageStyle");
                if (cursorQuery.moveToFirst()) {
                    Preference preference2 = new Preference();
                    preference2.setUserId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    preference2.setStyle(cursorQuery.getInt(columnIndexOrThrow2));
                    preference2.setTextLevel(cursorQuery.getInt(columnIndexOrThrow3));
                    preference2.setBrightness(cursorQuery.getInt(columnIndexOrThrow4));
                    preference2.setFontId_ZH(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                        string = cursorQuery.getString(columnIndexOrThrow6);
                    }
                    preference2.setFontId_EN(string);
                    preference2.setPageStyle(cursorQuery.getInt(columnIndexOrThrow7));
                    preference = preference2;
                }
                return preference;
            } finally {
                cursorQuery.close();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public void finalize() {
            this.val$_statement.release();
        }
    }

    @NonNull
    /* renamed from: g */
    public static List<Class<?>> m94864g() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23529a
    /* renamed from: a */
    public int mo94858a(final Preference preference) {
        this.f87541a.assertNotSuspendingTransaction();
        this.f87541a.beginTransaction();
        try {
            int iHandle = this.f87543c.handle(preference);
            this.f87541a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f87541a.endTransaction();
        }
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23529a
    /* renamed from: b */
    public long mo94859b(final Preference preference) {
        this.f87541a.assertNotSuspendingTransaction();
        this.f87541a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f87542b.insertAndReturnId(preference);
            this.f87541a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f87541a.endTransaction();
        }
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23529a
    /* renamed from: c */
    public int mo94860c(final Preference preference) {
        this.f87541a.assertNotSuspendingTransaction();
        this.f87541a.beginTransaction();
        try {
            int iHandle = this.f87544d.handle(preference);
            this.f87541a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f87541a.endTransaction();
        }
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23529a
    /* renamed from: d */
    public LiveData<Preference> mo94861d(final String userId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Preference WHERE userId = ? LIMIT 1", 1);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        return this.f87541a.getInvalidationTracker().createLiveData(new String[]{"Preference"}, false, (Callable) new d(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23529a
    /* renamed from: e */
    public Preference mo94862e(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Preference WHERE userId = ? LIMIT 1", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f87541a.assertNotSuspendingTransaction();
        Preference preference = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f87541a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "style");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "textLevel");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "brightness");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontId_ZH");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontId_EN");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageStyle");
            if (cursorQuery.moveToFirst()) {
                Preference preference2 = new Preference();
                preference2.setUserId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                preference2.setStyle(cursorQuery.getInt(columnIndexOrThrow2));
                preference2.setTextLevel(cursorQuery.getInt(columnIndexOrThrow3));
                preference2.setBrightness(cursorQuery.getInt(columnIndexOrThrow4));
                preference2.setFontId_ZH(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                preference2.setFontId_EN(string);
                preference2.setPageStyle(cursorQuery.getInt(columnIndexOrThrow7));
                preference = preference2;
            }
            return preference;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C23530b(@NonNull final RoomDatabase __db) {
        this.f87541a = __db;
        this.f87542b = new a(__db);
        this.f87543c = new b(__db);
        this.f87544d = new c(__db);
    }
}
