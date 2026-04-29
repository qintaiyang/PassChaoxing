package p999uu;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.chaoxing.xingyun.apm.storage.model.NetModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p1083xe.C41381a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uu.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C40572h implements InterfaceC40565a {

    /* renamed from: a */
    public final RoomDatabase f147976a;

    /* renamed from: b */
    public final EntityInsertAdapter<NetModel> f147977b = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uu.h$a */
    public class a extends EntityInsertAdapter<NetModel> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `monitor_net` (`recordId`,`data`,`extras`,`state`,`createTime`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SQLiteStatement statement, final NetModel entity) {
            if (entity.getRecordId() == null) {
                statement.mo170255bindNull(1);
            } else {
                statement.mo170256bindText(1, entity.getRecordId());
            }
            if (entity.getData() == null) {
                statement.mo170255bindNull(2);
            } else {
                statement.mo170256bindText(2, entity.getData());
            }
            if (entity.getExtras() == null) {
                statement.mo170255bindNull(3);
            } else {
                statement.mo170256bindText(3, entity.getExtras());
            }
            statement.mo170254bindLong(4, entity.getState());
            statement.mo170254bindLong(5, entity.getCreateTime());
        }
    }

    /* renamed from: g */
    public static /* synthetic */ Object m165047g(long j11, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from monitor_net where createTime <?");
        try {
            sQLiteStatementPrepare.mo170254bindLong(1, j11);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ Object m165048h(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update monitor_net set state=0 where state=1");
        try {
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ Object m165049i(C40572h c40572h, NetModel netModel, SQLiteConnection sQLiteConnection) {
        c40572h.f147977b.insert(sQLiteConnection, (SQLiteConnection) netModel);
        return null;
    }

    /* renamed from: j */
    public static /* synthetic */ List m165050j(int i11, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from monitor_net where state=0 order by createTime desc limit ?");
        try {
            sQLiteStatementPrepare.mo170254bindLong(1, i11);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "recordId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extras");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "state");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, C41381a.f150575i);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = null;
                NetModel netModel = new NetModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                netModel.setData(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                netModel.setExtras(text);
                netModel.setState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                netModel.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                arrayList.add(netModel);
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @NonNull
    /* renamed from: m */
    public static List<Class<?>> m165053m() {
        return Collections.EMPTY_LIST;
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: a */
    public void mo165041a(final int state, final String... ids) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("update monitor_net set state=");
        sb2.append("?");
        sb2.append(" where recordId in(");
        StringUtil.appendPlaceholders(sb2, ids == null ? 1 : ids.length);
        sb2.append(")");
        final String string = sb2.toString();
        DBUtil.performBlocking(this.f147976a, false, true, new InterfaceC39210l() { // from class: uu.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165051k(string, state, ids, (SQLiteConnection) obj);
            }
        });
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: b */
    public void mo165042b() {
        DBUtil.performBlocking(this.f147976a, false, true, new InterfaceC39210l() { // from class: uu.g
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165048h((SQLiteConnection) obj);
            }
        });
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: c */
    public void mo165043c(final NetModel netModel) {
        DBUtil.performBlocking(this.f147976a, false, true, new InterfaceC39210l() { // from class: uu.f
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165049i(this.f147974a, netModel, (SQLiteConnection) obj);
            }
        });
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: d */
    public void mo165044d(final String... ids) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("delete from monitor_net where recordId in(");
        StringUtil.appendPlaceholders(sb2, ids == null ? 1 : ids.length);
        sb2.append(")");
        final String string = sb2.toString();
        DBUtil.performBlocking(this.f147976a, false, true, new InterfaceC39210l() { // from class: uu.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165052l(string, ids, (SQLiteConnection) obj);
            }
        });
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: e */
    public void mo165045e(final long time) {
        DBUtil.performBlocking(this.f147976a, false, true, new InterfaceC39210l() { // from class: uu.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165047g(time, (SQLiteConnection) obj);
            }
        });
    }

    @Override // p999uu.InterfaceC40565a
    /* renamed from: f */
    public List<NetModel> mo165046f(final int count) {
        return (List) DBUtil.performBlocking(this.f147976a, true, false, new InterfaceC39210l() { // from class: uu.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40572h.m165050j(count, (SQLiteConnection) obj);
            }
        });
    }

    public C40572h(@NonNull final RoomDatabase __db) {
        this.f147976a = __db;
    }

    /* renamed from: k */
    public static /* synthetic */ Object m165051k(String str, int i11, String[] strArr, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.mo170254bindLong(1, i11);
            int i12 = 2;
            if (strArr == null) {
                sQLiteStatementPrepare.mo170255bindNull(2);
            } else {
                for (String str2 : strArr) {
                    if (str2 == null) {
                        sQLiteStatementPrepare.mo170255bindNull(i12);
                    } else {
                        sQLiteStatementPrepare.mo170256bindText(i12, str2);
                    }
                    i12++;
                }
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }

    /* renamed from: l */
    public static /* synthetic */ Object m165052l(String str, String[] strArr, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        int i11 = 1;
        try {
            if (strArr == null) {
                sQLiteStatementPrepare.mo170255bindNull(1);
            } else {
                for (String str2 : strArr) {
                    if (str2 == null) {
                        sQLiteStatementPrepare.mo170255bindNull(i11);
                    } else {
                        sQLiteStatementPrepare.mo170256bindText(i11, str2);
                    }
                    i11++;
                }
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th2) {
            sQLiteStatementPrepare.close();
            throw th2;
        }
    }
}
