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
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gs.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C33408q implements InterfaceC33402k {

    /* renamed from: a */
    public final RoomDatabase f128026a;

    /* renamed from: b */
    public final EntityInsertAdapter<BlackedPersonEntity> f128027b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gs.q$a */
    public class a extends EntityInsertAdapter<BlackedPersonEntity> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `BlackedPersonEntity` (`thePuid`,`deleted`,`desc`,`fullPinyin`,`name`,`pic`,`simplepinyin`,`type`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SQLiteStatement statement, final BlackedPersonEntity entity) {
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

    /* renamed from: f */
    public static /* synthetic */ List m135342f(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackedPersonEntity WHERE deleted = 0");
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
                BlackedPersonEntity blackedPersonEntity = new BlackedPersonEntity();
                String text = null;
                blackedPersonEntity.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackedPersonEntity.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackedPersonEntity.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackedPersonEntity.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackedPersonEntity.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackedPersonEntity.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackedPersonEntity.setSimplepinyin(text);
                blackedPersonEntity.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackedPersonEntity.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(blackedPersonEntity);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ BlackedPersonEntity m135343g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackedPersonEntity WHERE thePuid = ? AND deleted = 0");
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
            BlackedPersonEntity blackedPersonEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                BlackedPersonEntity blackedPersonEntity2 = new BlackedPersonEntity();
                blackedPersonEntity2.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackedPersonEntity2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackedPersonEntity2.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackedPersonEntity2.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackedPersonEntity2.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackedPersonEntity2.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackedPersonEntity2.setSimplepinyin(text);
                blackedPersonEntity2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackedPersonEntity2.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                blackedPersonEntity = blackedPersonEntity2;
            }
            sQLiteStatementPrepare.close();
            return blackedPersonEntity;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ List m135344h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM BlackedPersonEntity WHERE deleted = 0 AND thePuid in (?)");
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
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                BlackedPersonEntity blackedPersonEntity = new BlackedPersonEntity();
                String text = null;
                blackedPersonEntity.setThePuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                blackedPersonEntity.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                blackedPersonEntity.setDesc(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                blackedPersonEntity.setFullPinyin(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                blackedPersonEntity.setName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                blackedPersonEntity.setPic(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                blackedPersonEntity.setSimplepinyin(text);
                blackedPersonEntity.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                blackedPersonEntity.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(blackedPersonEntity);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ Integer m135345i(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM BlackedPersonEntity");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @NonNull
    /* renamed from: j */
    public static List<Class<?>> m135346j() {
        return Collections.EMPTY_LIST;
    }

    @Override // gs.InterfaceC33402k
    /* renamed from: a */
    public long[] mo135337a(final List<BlackedPersonEntity> entities) {
        return (long[]) DBUtil.performBlocking(this.f128026a, false, true, new InterfaceC39210l() { // from class: gs.p
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return this.f128024a.f128027b.insertAndReturnIdsArray((SQLiteConnection) obj, entities);
            }
        });
    }

    @Override // gs.InterfaceC33402k
    /* renamed from: b */
    public int mo135338b() {
        return ((Integer) DBUtil.performBlocking(this.f128026a, false, true, new InterfaceC39210l() { // from class: gs.m
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33408q.m135345i((SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // gs.InterfaceC33402k
    /* renamed from: c */
    public BlackedPersonEntity mo135339c(final String thePuid) {
        return (BlackedPersonEntity) DBUtil.performBlocking(this.f128026a, true, false, new InterfaceC39210l() { // from class: gs.o
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33408q.m135343g(thePuid, (SQLiteConnection) obj);
            }
        });
    }

    @Override // gs.InterfaceC33402k
    /* renamed from: d */
    public List<BlackedPersonEntity> mo135340d(final String thePuids) {
        return (List) DBUtil.performBlocking(this.f128026a, true, false, new InterfaceC39210l() { // from class: gs.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33408q.m135344h(thePuids, (SQLiteConnection) obj);
            }
        });
    }

    @Override // gs.InterfaceC33402k
    public List<BlackedPersonEntity> getAll() {
        return (List) DBUtil.performBlocking(this.f128026a, true, false, new InterfaceC39210l() { // from class: gs.n
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C33408q.m135342f((SQLiteConnection) obj);
            }
        });
    }

    public C33408q(@NonNull final RoomDatabase __db) {
        this.f128026a = __db;
    }
}
