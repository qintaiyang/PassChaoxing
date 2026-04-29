package za;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import bf.C2970w;
import com.chaoxing.dao.care.SpecialCareInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: za.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C41918g implements InterfaceC41912a {

    /* renamed from: a */
    public final RoomDatabase f152174a;

    /* renamed from: b */
    public final EntityInsertAdapter<SpecialCareInfo> f152175b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: za.g$a */
    public class a extends EntityInsertAdapter<SpecialCareInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `special_care_info` (`ftuid`,`tuid`,`id`,`insertTime`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SQLiteStatement statement, final SpecialCareInfo entity) {
            if (entity.getFtuid() == null) {
                statement.mo170255bindNull(1);
            } else {
                statement.mo170256bindText(1, entity.getFtuid());
            }
            if (entity.getTuid() == null) {
                statement.mo170255bindNull(2);
            } else {
                statement.mo170256bindText(2, entity.getTuid());
            }
            if (entity.getId() == null) {
                statement.mo170255bindNull(3);
            } else {
                statement.mo170256bindText(3, entity.getId());
            }
            if (entity.getInsertTime() == null) {
                statement.mo170255bindNull(4);
            } else {
                statement.mo170256bindText(4, entity.getInsertTime());
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ Integer m169496f(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM special_care_info");
        try {
            sQLiteStatementPrepare.step();
            return Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ Integer m169497g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM special_care_info Where ftuid = ?");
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

    /* renamed from: h */
    public static /* synthetic */ List m169498h(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM special_care_info");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ftuid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, C2970w.f3128i);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "insertTime");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                SpecialCareInfo specialCareInfo = new SpecialCareInfo();
                String text = null;
                specialCareInfo.setFtuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                specialCareInfo.setTuid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                specialCareInfo.setId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                specialCareInfo.setInsertTime(text);
                arrayList.add(specialCareInfo);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* renamed from: i */
    public static /* synthetic */ Object m169499i(C41918g c41918g, SpecialCareInfo specialCareInfo, SQLiteConnection sQLiteConnection) {
        c41918g.f152175b.insert(sQLiteConnection, (SQLiteConnection) specialCareInfo);
        return null;
    }

    @NonNull
    /* renamed from: j */
    public static List<Class<?>> m169500j() {
        return Collections.EMPTY_LIST;
    }

    @Override // za.InterfaceC41912a
    /* renamed from: a */
    public long[] mo169491a(final List<SpecialCareInfo> entities) {
        return (long[]) DBUtil.performBlocking(this.f152174a, false, true, new InterfaceC39210l() { // from class: za.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return this.f152172a.f152175b.insertAndReturnIdsArray((SQLiteConnection) obj, entities);
            }
        });
    }

    @Override // za.InterfaceC41912a
    /* renamed from: b */
    public int mo169492b() {
        return ((Integer) DBUtil.performBlocking(this.f152174a, false, true, new InterfaceC39210l() { // from class: za.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41918g.m169496f((SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // za.InterfaceC41912a
    /* renamed from: c */
    public void mo169493c(final SpecialCareInfo entity) {
        DBUtil.performBlocking(this.f152174a, false, true, new InterfaceC39210l() { // from class: za.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41918g.m169499i(this.f152170a, entity, (SQLiteConnection) obj);
            }
        });
    }

    @Override // za.InterfaceC41912a
    /* renamed from: d */
    public List<SpecialCareInfo> mo169494d() {
        return (List) DBUtil.performBlocking(this.f152174a, true, false, new InterfaceC39210l() { // from class: za.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41918g.m169498h((SQLiteConnection) obj);
            }
        });
    }

    @Override // za.InterfaceC41912a
    public int delete(final String ftuid) {
        return ((Integer) DBUtil.performBlocking(this.f152174a, false, true, new InterfaceC39210l() { // from class: za.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41918g.m169497g(ftuid, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public C41918g(@NonNull final RoomDatabase __db) {
        this.f152174a = __db;
    }
}
