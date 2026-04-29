package gs;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gs.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C33401j implements InterfaceC33392a {

    /* renamed from: a */
    public final RoomDatabase f128019a;

    /* renamed from: b */
    public final EntityInsertAdapter<BlackPersonEntity> f128020b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gs.j$a */
    public class a extends EntityInsertAdapter<BlackPersonEntity> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `BlackPersonEntity` (`thePuid`,`deleted`,`desc`,`fullPinyin`,`name`,`pic`,`simplepinyin`,`type`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SQLiteStatement statement, final BlackPersonEntity entity) {
            if (entity.getThePuid() == null) {
                statement.mo170255bindNull(1);
            } else {
                statement.mo170256bindText(1, entity.getThePuid());
            }
            statement.mo170254bindLong(2, entity.getDeleted());
            if (entity.getDesc() == null) {
                statement.mo170255bindNull(3);
            } else {
                statement.mo170256bindText(3, entity.getDesc());
            }
            if (entity.getFullPinyin() == null) {
                statement.mo170255bindNull(4);
            } else {
                statement.mo170256bindText(4, entity.getFullPinyin());
            }
            if (entity.getName() == null) {
                statement.mo170255bindNull(5);
            } else {
                statement.mo170256bindText(5, entity.getName());
            }
            if (entity.getPic() == null) {
                statement.mo170255bindNull(6);
            } else {
                statement.mo170256bindText(6, entity.getPic());
            }
            if (entity.getSimplepinyin() == null) {
                statement.mo170255bindNull(7);
            } else {
                statement.mo170256bindText(7, entity.getSimplepinyin());
            }
            statement.mo170254bindLong(8, entity.getType());
            statement.mo170254bindLong(9, entity.getUpdateTime());
        }
    }

    /* renamed from: h */
    public static /* synthetic */ BlackPersonEntity m135327h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackPersonEntity WHERE thePuid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(1);
            } else {
                sQLiteStatementPrepare.mo170256bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thePuid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, LabelVersions.DELETED);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, SocialConstants.PARAM_APP_DESC);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fullPinyin");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "pic");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplepinyin");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTime");
            BlackPersonEntity blackPersonEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                BlackPersonEntity blackPersonEntity2 = new BlackPersonEntity();
                blackPersonEntity2.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackPersonEntity2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackPersonEntity2.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackPersonEntity2.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackPersonEntity2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackPersonEntity2.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackPersonEntity2.setSimplepinyin(text);
                blackPersonEntity2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackPersonEntity2.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                blackPersonEntity = blackPersonEntity2;
            }
            sQLiteStatementPrepare.close();
            return blackPersonEntity;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ List m135328i(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackPersonEntity WHERE deleted = 0 AND (fullPinyin LIKE ? OR name LIKE ? OR simplepinyin LIKE ?)");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(1);
            } else {
                sQLiteStatementPrepare.mo170256bindText(1, str);
            }
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(2);
            } else {
                sQLiteStatementPrepare.mo170256bindText(2, str);
            }
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(3);
            } else {
                sQLiteStatementPrepare.mo170256bindText(3, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thePuid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, LabelVersions.DELETED);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, SocialConstants.PARAM_APP_DESC);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fullPinyin");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "pic");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplepinyin");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTime");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                BlackPersonEntity blackPersonEntity = new BlackPersonEntity();
                String text = null;
                blackPersonEntity.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackPersonEntity.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackPersonEntity.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackPersonEntity.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackPersonEntity.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackPersonEntity.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackPersonEntity.setSimplepinyin(text);
                blackPersonEntity.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackPersonEntity.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(blackPersonEntity);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: j */
    public static /* synthetic */ BlackPersonEntity m135329j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackPersonEntity WHERE thePuid = ? AND deleted = 0");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(1);
            } else {
                sQLiteStatementPrepare.mo170256bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thePuid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, LabelVersions.DELETED);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, SocialConstants.PARAM_APP_DESC);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fullPinyin");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "pic");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplepinyin");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTime");
            BlackPersonEntity blackPersonEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                BlackPersonEntity blackPersonEntity2 = new BlackPersonEntity();
                blackPersonEntity2.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackPersonEntity2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackPersonEntity2.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackPersonEntity2.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackPersonEntity2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackPersonEntity2.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackPersonEntity2.setSimplepinyin(text);
                blackPersonEntity2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackPersonEntity2.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                blackPersonEntity = blackPersonEntity2;
            }
            sQLiteStatementPrepare.close();
            return blackPersonEntity;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: l */
    public static /* synthetic */ Integer m135331l(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM BlackPersonEntity");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* renamed from: m */
    public static /* synthetic */ List m135332m(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackPersonEntity WHERE deleted = 0");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "thePuid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, LabelVersions.DELETED);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, SocialConstants.PARAM_APP_DESC);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fullPinyin");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "pic");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "simplepinyin");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updateTime");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                BlackPersonEntity blackPersonEntity = new BlackPersonEntity();
                String text = null;
                blackPersonEntity.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackPersonEntity.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackPersonEntity.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackPersonEntity.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackPersonEntity.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackPersonEntity.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackPersonEntity.setSimplepinyin(text);
                blackPersonEntity.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackPersonEntity.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(blackPersonEntity);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* renamed from: o */
    public static /* synthetic */ Integer m135334o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM BlackPersonEntity WHERE thePuid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo170255bindNull(1);
            } else {
                sQLiteStatementPrepare.mo170256bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    @NonNull
    /* renamed from: p */
    public static List<Class<?>> m135335p() {
        return Collections.EMPTY_LIST;
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: a */
    public long[] mo135320a(final List<BlackPersonEntity> entities) {
        return (long[]) DBUtil.performBlocking(this.f128019a, false, true, new InterfaceC39210l() { // from class: gs.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return this.f128015a.f128020b.insertAndReturnIdsArray((SQLiteConnection) obj, entities);
            }
        });
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: b */
    public int mo135321b() {
        return ((Integer) DBUtil.performBlocking(this.f128019a, false, true, new InterfaceC39210l() { // from class: gs.g
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135331l((SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: c */
    public BlackPersonEntity mo135322c(final String thePuid) {
        return (BlackPersonEntity) DBUtil.performBlocking(this.f128019a, true, false, new InterfaceC39210l() { // from class: gs.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135329j(thePuid, (SQLiteConnection) obj);
            }
        });
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: d */
    public long mo135323d(final BlackPersonEntity entity) {
        return ((Long) DBUtil.performBlocking(this.f128019a, false, true, new InterfaceC39210l() { // from class: gs.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Long.valueOf(this.f128013a.f128020b.insertAndReturnId((SQLiteConnection) obj, entity));
            }
        })).longValue();
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: e */
    public int mo135324e(final String thePuid) {
        return ((Integer) DBUtil.performBlocking(this.f128019a, false, true, new InterfaceC39210l() { // from class: gs.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135334o(thePuid, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: f */
    public BlackPersonEntity mo135325f(final String thePuid) {
        return (BlackPersonEntity) DBUtil.performBlocking(this.f128019a, true, false, new InterfaceC39210l() { // from class: gs.h
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135327h(thePuid, (SQLiteConnection) obj);
            }
        });
    }

    @Override // gs.InterfaceC33392a
    /* renamed from: g */
    public List<BlackPersonEntity> mo135326g(final String kw2) {
        return (List) DBUtil.performBlocking(this.f128019a, true, false, new InterfaceC39210l() { // from class: gs.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135328i(kw2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // gs.InterfaceC33392a
    public List<BlackPersonEntity> getAll() {
        return (List) DBUtil.performBlocking(this.f128019a, true, false, new InterfaceC39210l() { // from class: gs.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33401j.m135332m((SQLiteConnection) obj);
            }
        });
    }

    public C33401j(@NonNull final RoomDatabase __db) {
        this.f128019a = __db;
    }
}
