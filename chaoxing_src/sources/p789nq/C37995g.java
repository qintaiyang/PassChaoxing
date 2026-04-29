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
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.mark.PageMark;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nq.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C37995g implements InterfaceC37994f {

    /* renamed from: a */
    public final RoomDatabase f140397a;

    /* renamed from: b */
    public final EntityInsertionAdapter<PageMark> f140398b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<PageMark> f140399c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<PageMark> f140400d;

    /* renamed from: e */
    public final SharedSQLiteStatement f140401e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.g$a */
    public class a extends EntityInsertionAdapter<PageMark> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `note` (`uuid`,`bookId`,`userId`,`content`,`fileId`,`fileId2`,`contentId`,`contentId2`,`offset`,`offset2`,`type`,`createTime`,`modifyTime`,`mark`,`noteId`,`version`,`operation`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final PageMark entity) {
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
            if (entity.getPuid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getPuid());
            }
            if (entity.getContent() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getContent());
            }
            statement.bindLong(5, entity.getFileId());
            statement.bindLong(6, entity.getFileId2());
            statement.bindLong(7, entity.getContentId());
            statement.bindLong(8, entity.getContentId2());
            statement.bindLong(9, entity.getOffset());
            statement.bindLong(10, entity.getOffset2());
            statement.bindLong(11, entity.getType());
            statement.bindLong(12, entity.getCreateTime());
            statement.bindLong(13, entity.getModifyTime());
            if (entity.getMark() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getMark());
            }
            if (entity.getNoteCid() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getNoteCid());
            }
            statement.bindLong(16, entity.getVersion());
            statement.bindLong(17, entity.getOperation());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.g$b */
    public class b extends EntityDeletionOrUpdateAdapter<PageMark> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `note` WHERE `uuid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final PageMark entity) {
            if (entity.getUuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.g$c */
    public class c extends EntityDeletionOrUpdateAdapter<PageMark> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `note` SET `uuid` = ?,`bookId` = ?,`userId` = ?,`content` = ?,`fileId` = ?,`fileId2` = ?,`contentId` = ?,`contentId2` = ?,`offset` = ?,`offset2` = ?,`type` = ?,`createTime` = ?,`modifyTime` = ?,`mark` = ?,`noteId` = ?,`version` = ?,`operation` = ? WHERE `uuid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final PageMark entity) {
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
            if (entity.getPuid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getPuid());
            }
            if (entity.getContent() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getContent());
            }
            statement.bindLong(5, entity.getFileId());
            statement.bindLong(6, entity.getFileId2());
            statement.bindLong(7, entity.getContentId());
            statement.bindLong(8, entity.getContentId2());
            statement.bindLong(9, entity.getOffset());
            statement.bindLong(10, entity.getOffset2());
            statement.bindLong(11, entity.getType());
            statement.bindLong(12, entity.getCreateTime());
            statement.bindLong(13, entity.getModifyTime());
            if (entity.getMark() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getMark());
            }
            if (entity.getNoteCid() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getNoteCid());
            }
            statement.bindLong(16, entity.getVersion());
            statement.bindLong(17, entity.getOperation());
            if (entity.getUuid() == null) {
                statement.bindNull(18);
            } else {
                statement.bindString(18, entity.getUuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nq.g$d */
    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from note where bookId = ? and uuid = ?";
        }
    }

    @NonNull
    /* renamed from: m */
    public static List<Class<?>> m156509m() {
        return Collections.EMPTY_LIST;
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: a */
    public int mo156497a(final List<PageMark> pageMarkList) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            int iHandleMultiple = this.f140400d.handleMultiple(pageMarkList);
            this.f140397a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: b */
    public int mo156498b(final String bookId, final String uuid) {
        this.f140397a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f140401e.acquire();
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
            this.f140397a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f140397a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f140397a.endTransaction();
            }
        } finally {
            this.f140401e.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: c */
    public long mo156499c(final PageMark pageMark) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140398b.insertAndReturnId(pageMark);
            this.f140397a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: d */
    public int mo156500d(final PageMark pageMark) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            int iHandle = this.f140400d.handle(pageMark);
            this.f140397a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: e */
    public List<PageMark> mo156501e(final String bookId, final int fileId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        int i12;
        String string2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from note where bookId = ? and fileId = ? order by fileId asc , createTime desc", 2);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        roomSQLiteQueryAcquire.bindLong(2, fileId);
        this.f140397a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140397a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId2");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId2");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset2");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LabelVersions.MODIFY_TIME);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
                int i13 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    PageMark pageMark = new PageMark();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    pageMark.setUuid(string);
                    pageMark.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    pageMark.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    pageMark.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    pageMark.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                    pageMark.setFileId2(cursorQuery.getInt(columnIndexOrThrow6));
                    pageMark.setContentId(cursorQuery.getInt(columnIndexOrThrow7));
                    pageMark.setContentId2(cursorQuery.getInt(columnIndexOrThrow8));
                    pageMark.setOffset(cursorQuery.getInt(columnIndexOrThrow9));
                    pageMark.setOffset2(cursorQuery.getInt(columnIndexOrThrow10));
                    pageMark.setType(cursorQuery.getInt(columnIndexOrThrow11));
                    int i14 = columnIndexOrThrow2;
                    int i15 = columnIndexOrThrow3;
                    pageMark.setCreateTime(cursorQuery.getLong(columnIndexOrThrow12));
                    pageMark.setModifyTime(cursorQuery.getLong(columnIndexOrThrow13));
                    int i16 = i13;
                    pageMark.setMark(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                    int i17 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i17)) {
                        i12 = i14;
                        string2 = null;
                    } else {
                        i12 = i14;
                        string2 = cursorQuery.getString(i17);
                    }
                    pageMark.setNoteCid(string2);
                    i13 = i16;
                    int i18 = columnIndexOrThrow16;
                    int i19 = columnIndexOrThrow13;
                    pageMark.setVersion(cursorQuery.getLong(i18));
                    int i21 = columnIndexOrThrow17;
                    pageMark.setOperation(cursorQuery.getInt(i21));
                    arrayList.add(pageMark);
                    columnIndexOrThrow2 = i12;
                    columnIndexOrThrow17 = i21;
                    columnIndexOrThrow15 = i17;
                    columnIndexOrThrow13 = i19;
                    columnIndexOrThrow3 = i15;
                    columnIndexOrThrow16 = i18;
                    columnIndexOrThrow = i11;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: f */
    public long mo156502f(final PageMark pageMark) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f140398b.insertAndReturnId(pageMark);
            this.f140397a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: g */
    public List<PageMark> mo156503g(final String bookId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i11;
        String string;
        int i12;
        String string2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from note where bookId = ? and userId = '' order by fileId asc,createTime desc", 1);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        this.f140397a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140397a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId2");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId2");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset2");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LabelVersions.MODIFY_TIME);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                PageMark pageMark = new PageMark();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                pageMark.setUuid(string);
                pageMark.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                pageMark.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                pageMark.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                pageMark.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                pageMark.setFileId2(cursorQuery.getInt(columnIndexOrThrow6));
                pageMark.setContentId(cursorQuery.getInt(columnIndexOrThrow7));
                pageMark.setContentId2(cursorQuery.getInt(columnIndexOrThrow8));
                pageMark.setOffset(cursorQuery.getInt(columnIndexOrThrow9));
                pageMark.setOffset2(cursorQuery.getInt(columnIndexOrThrow10));
                pageMark.setType(cursorQuery.getInt(columnIndexOrThrow11));
                int i14 = columnIndexOrThrow2;
                int i15 = columnIndexOrThrow3;
                pageMark.setCreateTime(cursorQuery.getLong(columnIndexOrThrow12));
                pageMark.setModifyTime(cursorQuery.getLong(columnIndexOrThrow13));
                int i16 = i13;
                pageMark.setMark(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i12 = i14;
                    string2 = null;
                } else {
                    i12 = i14;
                    string2 = cursorQuery.getString(i17);
                }
                pageMark.setNoteCid(string2);
                int i18 = columnIndexOrThrow13;
                int i19 = columnIndexOrThrow16;
                pageMark.setVersion(cursorQuery.getLong(i19));
                int i21 = columnIndexOrThrow17;
                pageMark.setOperation(cursorQuery.getInt(i21));
                arrayList.add(pageMark);
                columnIndexOrThrow17 = i21;
                columnIndexOrThrow13 = i18;
                columnIndexOrThrow2 = i12;
                columnIndexOrThrow15 = i17;
                i13 = i16;
                columnIndexOrThrow3 = i15;
                columnIndexOrThrow16 = i19;
                columnIndexOrThrow = i11;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: h */
    public int mo156504h(final PageMark pageMark) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            int iHandle = this.f140399c.handle(pageMark);
            this.f140397a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: i */
    public List<PageMark> mo156505i(final String bookId, final String puid, final int operation) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        int i12;
        String string2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from note where bookId = ? and userId = ? and operation != ? order by fileId asc , contentId asc", 3);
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
        this.f140397a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140397a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId2");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId2");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset2");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LabelVersions.MODIFY_TIME);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
                int i13 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    PageMark pageMark = new PageMark();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    pageMark.setUuid(string);
                    pageMark.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    pageMark.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    pageMark.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    pageMark.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                    pageMark.setFileId2(cursorQuery.getInt(columnIndexOrThrow6));
                    pageMark.setContentId(cursorQuery.getInt(columnIndexOrThrow7));
                    pageMark.setContentId2(cursorQuery.getInt(columnIndexOrThrow8));
                    pageMark.setOffset(cursorQuery.getInt(columnIndexOrThrow9));
                    pageMark.setOffset2(cursorQuery.getInt(columnIndexOrThrow10));
                    pageMark.setType(cursorQuery.getInt(columnIndexOrThrow11));
                    int i14 = columnIndexOrThrow2;
                    int i15 = columnIndexOrThrow3;
                    pageMark.setCreateTime(cursorQuery.getLong(columnIndexOrThrow12));
                    pageMark.setModifyTime(cursorQuery.getLong(columnIndexOrThrow13));
                    int i16 = i13;
                    pageMark.setMark(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                    int i17 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i17)) {
                        i12 = i14;
                        string2 = null;
                    } else {
                        i12 = i14;
                        string2 = cursorQuery.getString(i17);
                    }
                    pageMark.setNoteCid(string2);
                    int i18 = columnIndexOrThrow16;
                    int i19 = columnIndexOrThrow13;
                    i13 = i16;
                    pageMark.setVersion(cursorQuery.getLong(i18));
                    int i21 = columnIndexOrThrow17;
                    pageMark.setOperation(cursorQuery.getInt(i21));
                    arrayList.add(pageMark);
                    columnIndexOrThrow2 = i12;
                    columnIndexOrThrow17 = i21;
                    columnIndexOrThrow15 = i17;
                    columnIndexOrThrow3 = i15;
                    columnIndexOrThrow13 = i19;
                    columnIndexOrThrow16 = i18;
                    columnIndexOrThrow = i11;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: j */
    public List<PageMark> mo156506j(final String bookId, final String puid) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i11;
        String string;
        int i12;
        String string2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from note where bookId = ? and userId = ? order by fileId asc , createTime desc", 2);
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
        this.f140397a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140397a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId2");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId2");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset2");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LabelVersions.MODIFY_TIME);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                PageMark pageMark = new PageMark();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                pageMark.setUuid(string);
                pageMark.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                pageMark.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                pageMark.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                pageMark.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                pageMark.setFileId2(cursorQuery.getInt(columnIndexOrThrow6));
                pageMark.setContentId(cursorQuery.getInt(columnIndexOrThrow7));
                pageMark.setContentId2(cursorQuery.getInt(columnIndexOrThrow8));
                pageMark.setOffset(cursorQuery.getInt(columnIndexOrThrow9));
                pageMark.setOffset2(cursorQuery.getInt(columnIndexOrThrow10));
                pageMark.setType(cursorQuery.getInt(columnIndexOrThrow11));
                int i14 = columnIndexOrThrow2;
                int i15 = columnIndexOrThrow3;
                pageMark.setCreateTime(cursorQuery.getLong(columnIndexOrThrow12));
                pageMark.setModifyTime(cursorQuery.getLong(columnIndexOrThrow13));
                int i16 = i13;
                pageMark.setMark(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i12 = i14;
                    string2 = null;
                } else {
                    i12 = i14;
                    string2 = cursorQuery.getString(i17);
                }
                pageMark.setNoteCid(string2);
                i13 = i16;
                int i18 = columnIndexOrThrow16;
                int i19 = columnIndexOrThrow13;
                pageMark.setVersion(cursorQuery.getLong(i18));
                int i21 = columnIndexOrThrow17;
                pageMark.setOperation(cursorQuery.getInt(i21));
                arrayList.add(pageMark);
                columnIndexOrThrow2 = i12;
                columnIndexOrThrow17 = i21;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow13 = i19;
                columnIndexOrThrow3 = i15;
                columnIndexOrThrow16 = i18;
                columnIndexOrThrow = i11;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: k */
    public List<PageMark> mo156507k(final String bookId, final int fileId, final int operation) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i11;
        String string;
        int i12;
        String string2;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from note where bookId = ? and fileId = ? and operation != ? order by fileId asc , createTime desc", 3);
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, bookId);
        }
        roomSQLiteQueryAcquire.bindLong(2, fileId);
        roomSQLiteQueryAcquire.bindLong(3, operation);
        this.f140397a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f140397a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uuid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fileId2");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "contentId2");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "offset2");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, LabelVersions.MODIFY_TIME);
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                PageMark pageMark = new PageMark();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                pageMark.setUuid(string);
                pageMark.setBookId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                pageMark.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                pageMark.setContent(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                pageMark.setFileId(cursorQuery.getInt(columnIndexOrThrow5));
                pageMark.setFileId2(cursorQuery.getInt(columnIndexOrThrow6));
                pageMark.setContentId(cursorQuery.getInt(columnIndexOrThrow7));
                pageMark.setContentId2(cursorQuery.getInt(columnIndexOrThrow8));
                pageMark.setOffset(cursorQuery.getInt(columnIndexOrThrow9));
                pageMark.setOffset2(cursorQuery.getInt(columnIndexOrThrow10));
                pageMark.setType(cursorQuery.getInt(columnIndexOrThrow11));
                int i14 = columnIndexOrThrow2;
                int i15 = columnIndexOrThrow3;
                pageMark.setCreateTime(cursorQuery.getLong(columnIndexOrThrow12));
                pageMark.setModifyTime(cursorQuery.getLong(columnIndexOrThrow13));
                int i16 = i13;
                pageMark.setMark(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i12 = i14;
                    string2 = null;
                } else {
                    i12 = i14;
                    string2 = cursorQuery.getString(i17);
                }
                pageMark.setNoteCid(string2);
                int i18 = columnIndexOrThrow16;
                int i19 = columnIndexOrThrow13;
                i13 = i16;
                pageMark.setVersion(cursorQuery.getLong(i18));
                int i21 = columnIndexOrThrow17;
                pageMark.setOperation(cursorQuery.getInt(i21));
                arrayList.add(pageMark);
                columnIndexOrThrow2 = i12;
                columnIndexOrThrow17 = i21;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow3 = i15;
                columnIndexOrThrow13 = i19;
                columnIndexOrThrow16 = i18;
                columnIndexOrThrow = i11;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p789nq.InterfaceC37994f
    /* renamed from: l */
    public int mo156508l(final PageMark... pageMarks) {
        this.f140397a.assertNotSuspendingTransaction();
        this.f140397a.beginTransaction();
        try {
            int iHandleMultiple = this.f140400d.handleMultiple(pageMarks);
            this.f140397a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f140397a.endTransaction();
        }
    }

    public C37995g(@NonNull final RoomDatabase __db) {
        this.f140397a = __db;
        this.f140398b = new a(__db);
        this.f140399c = new b(__db);
        this.f140400d = new c(__db);
        this.f140401e = new d(__db);
    }
}
