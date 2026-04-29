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
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.reader.epub.mark.BookMarks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nq.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C37992d implements InterfaceC37991c {

    /* renamed from: a */
    public final RoomDatabase f140386a;

    /* renamed from: b */
    public final EntityInsertionAdapter<BookMarks> f140387b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<BookMarks> f140388c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<BookMarks> f140389d;

    /* renamed from: e */
    public final SharedSQLiteStatement f140390e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.d$a */
    public class a extends EntityInsertionAdapter<BookMarks> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `bookMark` (`uuid`,`bookId`,`userId`,`content`,`fileId`,`contentId`,`offset`,`createTime`,`version`,`operation`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookMarks entity) {
            if (entity.getUuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUuid());
            }
            if (entity.getBookId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getBookId());
            }
            if (entity.getUserId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getUserId());
            }
            if (entity.getContent() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getContent());
            }
            statement.bindLong(5, entity.getFileId());
            statement.bindLong(6, entity.getContentId());
            statement.bindLong(7, entity.getOffset());
            statement.bindLong(8, entity.getCreateTime());
            statement.bindLong(9, entity.getVersion());
            statement.bindLong(10, entity.getOperation());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<BookMarks> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `bookMark` WHERE `uuid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookMarks entity) {
            if (entity.getUuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.d$c */
    public class c extends EntityDeletionOrUpdateAdapter<BookMarks> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `bookMark` SET `uuid` = ?,`bookId` = ?,`userId` = ?,`content` = ?,`fileId` = ?,`contentId` = ?,`offset` = ?,`createTime` = ?,`version` = ?,`operation` = ? WHERE `uuid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BookMarks entity) {
            if (entity.getUuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUuid());
            }
            if (entity.getBookId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getBookId());
            }
            if (entity.getUserId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getUserId());
            }
            if (entity.getContent() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getContent());
            }
            statement.bindLong(5, entity.getFileId());
            statement.bindLong(6, entity.getContentId());
            statement.bindLong(7, entity.getOffset());
            statement.bindLong(8, entity.getCreateTime());
            statement.bindLong(9, entity.getVersion());
            statement.bindLong(10, entity.getOperation());
            if (entity.getUuid() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getUuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.d$d */
    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from bookMark where bookId = ? and uuid = ?";
        }
    }

    @NonNull
    /* renamed from: m */
    public static List<Class<?>> m156473m() {
        return Collections.EMPTY_LIST;
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: a */
    public int mo156461a(final List<BookMarks> bookMarksList) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            int iHandleMultiple = this.f140389d.handleMultiple(bookMarksList);
            this.f140386a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: b */
    public int mo156462b(final String bookId, final String uuid) {
        this.f140386a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f140390e.acquire();
        if (bookId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, bookId);
        }
        if (uuid == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, uuid);
        }
        try {
            this.f140386a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f140386a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f140386a.endTransaction();
            }
        } finally {
            this.f140390e.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: c */
    public int mo156463c(final BookMarks bookMarks) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            int iHandle = this.f140388c.handle(bookMarks);
            this.f140386a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: d */
    public List<BookMarks> mo156464d(final String bookId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from bookMark where bookId = ? and userId = '' order by fileId asc,createTime desc", 1);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        this.f140386a.assertNotSuspendingTransaction();
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                BookMarks bookMarks = new BookMarks();
                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                bookMarks.setUuid(string);
                bookMarks.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookMarks.setUserId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                bookMarks.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                bookMarks.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                bookMarks.setContentId(cursorQuery.getInt(columnIndexOrThrow6));
                bookMarks.setOffset(cursorQuery.getInt(columnIndexOrThrow7));
                int i11 = columnIndexOrThrow;
                bookMarks.setCreateTime(cursorQuery.getLong(columnIndexOrThrow8));
                bookMarks.setVersion(cursorQuery.getLong(columnIndexOrThrow9));
                bookMarks.setOperation(cursorQuery.getInt(columnIndexOrThrow10));
                arrayList.add(bookMarks);
                columnIndexOrThrow = i11;
                string = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: e */
    public long mo156465e(final BookMarks bookMarks) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140387b.insertAndReturnId(bookMarks);
            this.f140386a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: f */
    public int mo156466f(final BookMarks bookMarks) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            int iHandle = this.f140389d.handle(bookMarks);
            this.f140386a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: g */
    public List<BookMarks> mo156467g(final String bookId, final String puid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from bookMark where bookId = ? and userId = ? order by fileId asc , createTime desc", 2);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, puid);
        }
        this.f140386a.assertNotSuspendingTransaction();
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                BookMarks bookMarks = new BookMarks();
                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                bookMarks.setUuid(string);
                bookMarks.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookMarks.setUserId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                bookMarks.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                bookMarks.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                bookMarks.setContentId(cursorQuery.getInt(columnIndexOrThrow6));
                bookMarks.setOffset(cursorQuery.getInt(columnIndexOrThrow7));
                int i11 = columnIndexOrThrow;
                bookMarks.setCreateTime(cursorQuery.getLong(columnIndexOrThrow8));
                bookMarks.setVersion(cursorQuery.getLong(columnIndexOrThrow9));
                bookMarks.setOperation(cursorQuery.getInt(columnIndexOrThrow10));
                arrayList.add(bookMarks);
                columnIndexOrThrow = i11;
                string = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: h */
    public List<BookMarks> mo156468h(final String bookId, final String puid, final int operation) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from bookMark where bookId = ? and userId = ? and operation != ? order by fileId asc , createTime desc", 3);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, puid);
        }
        roomSQLiteQueryAcquire.bindLong(3, operation);
        this.f140386a.assertNotSuspendingTransaction();
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                BookMarks bookMarks = new BookMarks();
                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                bookMarks.setUuid(string);
                bookMarks.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookMarks.setUserId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                bookMarks.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                bookMarks.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                bookMarks.setContentId(cursorQuery.getInt(columnIndexOrThrow6));
                bookMarks.setOffset(cursorQuery.getInt(columnIndexOrThrow7));
                int i11 = columnIndexOrThrow;
                bookMarks.setCreateTime(cursorQuery.getLong(columnIndexOrThrow8));
                bookMarks.setVersion(cursorQuery.getLong(columnIndexOrThrow9));
                bookMarks.setOperation(cursorQuery.getInt(columnIndexOrThrow10));
                arrayList.add(bookMarks);
                columnIndexOrThrow = i11;
                string = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: i */
    public BookMarks mo156469i(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from bookMark where uuid = ? and bookId = ?", 2);
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str2);
        }
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str);
        }
        this.f140386a.assertNotSuspendingTransaction();
        BookMarks bookMarks = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            if (cursorQuery.moveToFirst()) {
                BookMarks bookMarks2 = new BookMarks();
                bookMarks2.setUuid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                bookMarks2.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookMarks2.setUserId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                    string = cursorQuery.getString(columnIndexOrThrow4);
                }
                bookMarks2.setContent(string);
                bookMarks2.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                bookMarks2.setContentId(cursorQuery.getInt(columnIndexOrThrow6));
                bookMarks2.setOffset(cursorQuery.getInt(columnIndexOrThrow7));
                bookMarks2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow8));
                bookMarks2.setVersion(cursorQuery.getLong(columnIndexOrThrow9));
                bookMarks2.setOperation(cursorQuery.getInt(columnIndexOrThrow10));
                bookMarks = bookMarks2;
            }
            return bookMarks;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: j */
    public long mo156470j(final BookMarks bookMarks) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140387b.insertAndReturnId(bookMarks);
            this.f140386a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: k */
    public BookMarks mo156471k(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from bookMark where uuid = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f140386a.assertNotSuspendingTransaction();
        BookMarks bookMarks = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f140386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            if (cursorQuery.moveToFirst()) {
                BookMarks bookMarks2 = new BookMarks();
                bookMarks2.setUuid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                bookMarks2.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                bookMarks2.setUserId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                    string = cursorQuery.getString(columnIndexOrThrow4);
                }
                bookMarks2.setContent(string);
                bookMarks2.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                bookMarks2.setContentId(cursorQuery.getInt(columnIndexOrThrow6));
                bookMarks2.setOffset(cursorQuery.getInt(columnIndexOrThrow7));
                bookMarks2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow8));
                bookMarks2.setVersion(cursorQuery.getLong(columnIndexOrThrow9));
                bookMarks2.setOperation(cursorQuery.getInt(columnIndexOrThrow10));
                bookMarks = bookMarks2;
            }
            return bookMarks;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p789nq.InterfaceC37991c
    /* renamed from: l */
    public int mo156472l(final BookMarks... bookMarks) {
        this.f140386a.assertNotSuspendingTransaction();
        this.f140386a.beginTransaction();
        try {
            int iHandleMultiple = this.f140389d.handleMultiple(bookMarks);
            this.f140386a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140386a.endTransaction();
        }
    }

    public C37992d(@NonNull final RoomDatabase __db) {
        this.f140386a = __db;
        this.f140387b = new a(__db);
        this.f140388c = new b(__db);
        this.f140389d = new c(__db);
        this.f140390e = new d(__db);
    }
}
