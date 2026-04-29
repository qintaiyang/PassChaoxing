package bf;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.chat.bean.LimiteSendTypeData;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2949b implements InterfaceC2948a {

    /* renamed from: a */
    public final RoomDatabase f3022a;

    /* renamed from: b */
    public final EntityInsertionAdapter<LimiteSendTypeData> f3023b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.b$a */
    public class a extends EntityInsertionAdapter<LimiteSendTypeData> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `LimiteSendTypeData` (`fid`,`json`) VALUES (?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final LimiteSendTypeData entity) {
            if (entity.getFid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getFid());
            }
            if (entity.getJson() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getJson());
            }
        }
    }

    @NonNull
    /* renamed from: c */
    public static List<Class<?>> m4228c() {
        return Collections.EMPTY_LIST;
    }

    @Override // bf.InterfaceC2948a
    /* renamed from: a */
    public void mo4226a(final LimiteSendTypeData entities) {
        this.f3022a.assertNotSuspendingTransaction();
        this.f3022a.beginTransaction();
        try {
            this.f3023b.insert((EntityInsertionAdapter<LimiteSendTypeData>) entities);
            this.f3022a.setTransactionSuccessful();
        } finally {
            this.f3022a.endTransaction();
        }
    }

    @Override // bf.InterfaceC2948a
    /* renamed from: b */
    public LimiteSendTypeData mo4227b(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM LimiteSendTypeData WHERE fid = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f3022a.assertNotSuspendingTransaction();
        LimiteSendTypeData limiteSendTypeData = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f3022a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "json");
            if (cursorQuery.moveToFirst()) {
                LimiteSendTypeData limiteSendTypeData2 = new LimiteSendTypeData();
                limiteSendTypeData2.setFid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                limiteSendTypeData2.setJson(string);
                limiteSendTypeData = limiteSendTypeData2;
            }
            return limiteSendTypeData;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C2949b(@NonNull final RoomDatabase __db) {
        this.f3022a = __db;
        this.f3023b = new a(__db);
    }
}
