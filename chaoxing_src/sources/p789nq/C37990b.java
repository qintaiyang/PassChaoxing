package p789nq;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.reader.epub.BookFont;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C37990b implements InterfaceC37989a {

    /* renamed from: a */
    public final RoomDatabase f140377a;

    /* renamed from: b */
    public final EntityInsertionAdapter<BookFont> f140378b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<BookFont> f140379c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<BookFont> f140380d;

    /* renamed from: e */
    public final SharedSQLiteStatement f140381e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.b$a */
    public class a extends EntityInsertionAdapter<BookFont> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `bookFont` (`id`,`name`,`downloadLink`,`fileSize`,`objectId`,`suffix`,`image_2x`,`image_3x`,`breakPoint`,`fontPath`,`downLoadState`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookFont entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getName() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getName());
            }
            if (entity.getDownloadLink() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getDownloadLink());
            }
            statement.bindLong(4, entity.getFileSize());
            if (entity.getObjectId() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getObjectId());
            }
            if (entity.getSuffix() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getSuffix());
            }
            if (entity.getImage_2x() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getImage_2x());
            }
            if (entity.getImage_3x() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getImage_3x());
            }
            statement.bindLong(9, entity.getBreakPoint());
            if (entity.getFontPath() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getFontPath());
            }
            statement.bindLong(11, entity.getDownLoadState());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.b$b */
    public class b extends EntityDeletionOrUpdateAdapter<BookFont> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `bookFont` WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookFont entity) {
            statement.bindLong(1, entity.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.b$c */
    public class c extends EntityDeletionOrUpdateAdapter<BookFont> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `bookFont` SET `id` = ?,`name` = ?,`downloadLink` = ?,`fileSize` = ?,`objectId` = ?,`suffix` = ?,`image_2x` = ?,`image_3x` = ?,`breakPoint` = ?,`fontPath` = ?,`downLoadState` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookFont entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getName() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getName());
            }
            if (entity.getDownloadLink() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getDownloadLink());
            }
            statement.bindLong(4, entity.getFileSize());
            if (entity.getObjectId() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getObjectId());
            }
            if (entity.getSuffix() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getSuffix());
            }
            if (entity.getImage_2x() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getImage_2x());
            }
            if (entity.getImage_3x() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getImage_3x());
            }
            statement.bindLong(9, entity.getBreakPoint());
            if (entity.getFontPath() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getFontPath());
            }
            statement.bindLong(11, entity.getDownLoadState());
            statement.bindLong(12, entity.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.b$d */
    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from BookFont where id = ?";
        }
    }

    @NonNull
    /* renamed from: j */
    public static List<Class<?>> m156457j() {
        return Collections.EMPTY_LIST;
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: a */
    public int mo156448a(final List<BookFont> bookFontList) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            int iHandleMultiple = this.f140380d.handleMultiple(bookFontList);
            this.f140377a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: b */
    public int mo156449b(final int id2) {
        this.f140377a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f140381e.acquire();
        supportSQLiteStatementAcquire.bindLong(1, id2);
        try {
            this.f140377a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f140377a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f140377a.endTransaction();
            }
        } finally {
            this.f140381e.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: c */
    public List<BookFont> mo156450c() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from BookFont", 0);
        this.f140377a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140377a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downloadLink");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileSize");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "suffix");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_2x");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_3x");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "breakPoint");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontPath");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downLoadState");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                BookFont bookFont = new BookFont();
                bookFont.setId(cursorQuery.getInt(columnIndexOrThrow));
                bookFont.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookFont.setDownloadLink(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                bookFont.setFileSize(cursorQuery.getInt(columnIndexOrThrow4));
                bookFont.setObjectId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                bookFont.setSuffix(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                bookFont.setImage_2x(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                bookFont.setImage_3x(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                bookFont.setBreakPoint(cursorQuery.getInt(columnIndexOrThrow9));
                bookFont.setFontPath(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                bookFont.setDownLoadState(cursorQuery.getInt(columnIndexOrThrow11));
                arrayList.add(bookFont);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: d */
    public int mo156451d(final BookFont bookFont) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            int iHandle = this.f140379c.handle(bookFont);
            this.f140377a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: e */
    public int mo156452e(final BookFont... bookFonts) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            int iHandleMultiple = this.f140380d.handleMultiple(bookFonts);
            this.f140377a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: f */
    public long mo156453f(final BookFont bookFont) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140378b.insertAndReturnId(bookFont);
            this.f140377a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: g */
    public BookFont mo156454g(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from BookFont where objectId = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f140377a.assertNotSuspendingTransaction();
        BookFont bookFont = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140377a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downloadLink");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileSize");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "suffix");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_2x");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_3x");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "breakPoint");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fontPath");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downLoadState");
            if (cursorQuery.moveToFirst()) {
                BookFont bookFont2 = new BookFont();
                bookFont2.setId(cursorQuery.getInt(columnIndexOrThrow));
                bookFont2.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookFont2.setDownloadLink(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                bookFont2.setFileSize(cursorQuery.getInt(columnIndexOrThrow4));
                bookFont2.setObjectId(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                bookFont2.setSuffix(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                bookFont2.setImage_2x(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                bookFont2.setImage_3x(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                bookFont2.setBreakPoint(cursorQuery.getInt(columnIndexOrThrow9));
                if (!cursorQuery.isNull(columnIndexOrThrow10)) {
                    string = cursorQuery.getString(columnIndexOrThrow10);
                }
                bookFont2.setFontPath(string);
                bookFont2.setDownLoadState(cursorQuery.getInt(columnIndexOrThrow11));
                bookFont = bookFont2;
            }
            return bookFont;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: h */
    public int mo156455h(final BookFont bookFont) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            int iHandle = this.f140380d.handle(bookFont);
            this.f140377a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37989a
    /* renamed from: i */
    public long mo156456i(final BookFont bookFont) {
        this.f140377a.assertNotSuspendingTransaction();
        this.f140377a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140378b.insertAndReturnId(bookFont);
            this.f140377a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140377a.endTransaction();
        }
    }

    public C37990b(@NonNull final RoomDatabase __db) {
        this.f140377a = __db;
        this.f140378b = new a(__db);
        this.f140379c = new b(__db);
        this.f140380d = new c(__db);
        this.f140381e = new d(__db);
    }
}
