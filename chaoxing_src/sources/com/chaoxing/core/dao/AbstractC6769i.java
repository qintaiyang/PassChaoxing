package com.chaoxing.core.dao;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.core.dao.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6769i extends C6768h {

    /* renamed from: a */
    public final ReentrantReadWriteLock f20935a;

    /* renamed from: b */
    public final Lock f20936b;

    /* renamed from: c */
    public final Lock f20937c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$a */
    public class a<T> implements k<T> {

        /* renamed from: a */
        public final /* synthetic */ String f20938a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20939b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6765e f20940c;

        public a(final String val$queryString, final String[] val$values, final InterfaceC6765e val$extractor) {
            this.f20938a = val$queryString;
            this.f20939b = val$values;
            this.f20940c = val$extractor;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: a */
        public T mo24641a(SQLiteDatabase sQLiteDatabase) throws SQLiteException {
            String str = this.f20938a;
            String[] strArr = this.f20939b;
            return (T) AbstractC6769i.this.query(!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr), this.f20940c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$b */
    public class b implements k<Long> {

        /* renamed from: a */
        public final /* synthetic */ String f20942a;

        /* renamed from: b */
        public final /* synthetic */ String f20943b;

        /* renamed from: c */
        public final /* synthetic */ ContentValues f20944c;

        public b(final String val$table, final String val$nullColumnHack, final ContentValues val$values) {
            this.f20942a = val$table;
            this.f20943b = val$nullColumnHack;
            this.f20944c = val$values;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long mo24641a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20942a;
            String str2 = this.f20943b;
            ContentValues contentValues = this.f20944c;
            return Long.valueOf(!C0264s.m968a(db2) ? db2.insert(str, str2, contentValues) : NBSSQLiteInstrumentation.insert(db2, str, str2, contentValues));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$c */
    public class c implements k<Integer> {

        /* renamed from: a */
        public final /* synthetic */ String f20946a;

        /* renamed from: b */
        public final /* synthetic */ String f20947b;

        /* renamed from: c */
        public final /* synthetic */ String[] f20948c;

        public c(final String val$table, final String val$whereClause, final String[] val$whereArgs) {
            this.f20946a = val$table;
            this.f20947b = val$whereClause;
            this.f20948c = val$whereArgs;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo24641a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20946a;
            String str2 = this.f20947b;
            String[] strArr = this.f20948c;
            return Integer.valueOf(!C0264s.m968a(db2) ? db2.delete(str, str2, strArr) : NBSSQLiteInstrumentation.delete(db2, str, str2, strArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$d */
    public class d implements k<Integer> {

        /* renamed from: a */
        public final /* synthetic */ String f20950a;

        /* renamed from: b */
        public final /* synthetic */ ContentValues f20951b;

        /* renamed from: c */
        public final /* synthetic */ String f20952c;

        /* renamed from: d */
        public final /* synthetic */ String[] f20953d;

        public d(final String val$table, final ContentValues val$values, final String val$whereClause, final String[] val$whereArgs) {
            this.f20950a = val$table;
            this.f20951b = val$values;
            this.f20952c = val$whereClause;
            this.f20953d = val$whereArgs;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo24641a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20950a;
            ContentValues contentValues = this.f20951b;
            String str2 = this.f20952c;
            String[] strArr = this.f20953d;
            return Integer.valueOf(!C0264s.m968a(db2) ? db2.update(str, contentValues, str2, strArr) : NBSSQLiteInstrumentation.update(db2, str, contentValues, str2, strArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$e */
    public class e implements l {

        /* renamed from: a */
        public final /* synthetic */ String f20955a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20956b;

        public e(final String val$sql, final String[] val$bindArgs) {
            this.f20955a = val$sql;
            this.f20956b = val$bindArgs;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.l
        /* renamed from: a */
        public void mo24645a(SQLiteDatabase db2) throws SQLException {
            String str = this.f20955a;
            String[] strArr = this.f20956b;
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str, strArr);
            } else {
                db2.execSQL(str, strArr);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$f */
    public class f implements l {

        /* renamed from: a */
        public final /* synthetic */ String f20958a;

        public f(final String val$sql) {
            this.f20958a = val$sql;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.l
        /* renamed from: a */
        public void mo24645a(SQLiteDatabase db2) throws SQLException {
            String str = this.f20958a;
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str);
            } else {
                db2.execSQL(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$g */
    public class g implements k<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f20960a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20961b;

        public g(final String val$queryString, final String[] val$values) {
            this.f20960a = val$queryString;
            this.f20961b = val$values;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean mo24641a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20960a;
            String[] strArr = this.f20961b;
            return Boolean.valueOf(AbstractC6769i.this.exist(!C0264s.m968a(db2) ? db2.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(db2, str, strArr)));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$h */
    public class h<T> implements k<T> {

        /* renamed from: a */
        public final /* synthetic */ String f20963a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20964b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6764d f20965c;

        public h(final String val$queryString, final String[] val$values, final InterfaceC6764d val$mapper) {
            this.f20963a = val$queryString;
            this.f20964b = val$values;
            this.f20965c = val$mapper;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.k
        /* renamed from: a */
        public T mo24641a(SQLiteDatabase sQLiteDatabase) throws SQLiteException {
            String str = this.f20963a;
            String[] strArr = this.f20964b;
            return (T) AbstractC6769i.this.get(!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, str, strArr), this.f20965c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$i */
    public class i implements l {

        /* renamed from: a */
        public final /* synthetic */ String f20967a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20968b;

        /* renamed from: c */
        public final /* synthetic */ List f20969c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6764d f20970d;

        public i(final String val$queryString, final String[] val$values, final List val$l, final InterfaceC6764d val$mapper) {
            this.f20967a = val$queryString;
            this.f20968b = val$values;
            this.f20969c = val$l;
            this.f20970d = val$mapper;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.l
        /* renamed from: a */
        public void mo24645a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20967a;
            String[] strArr = this.f20968b;
            AbstractC6769i.this.query(this.f20969c, !C0264s.m968a(db2) ? db2.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(db2, str, strArr), this.f20970d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.dao.i$j */
    public class j implements l {

        /* renamed from: a */
        public final /* synthetic */ String f20972a;

        /* renamed from: b */
        public final /* synthetic */ String[] f20973b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6763c f20974c;

        public j(final String val$queryString, final String[] val$values, final InterfaceC6763c val$callbackHandler) {
            this.f20972a = val$queryString;
            this.f20973b = val$values;
            this.f20974c = val$callbackHandler;
        }

        @Override // com.chaoxing.core.dao.AbstractC6769i.l
        /* renamed from: a */
        public void mo24645a(SQLiteDatabase db2) throws SQLiteException {
            String str = this.f20972a;
            String[] strArr = this.f20973b;
            AbstractC6769i.this.query(!C0264s.m968a(db2) ? db2.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(db2, str, strArr), this.f20974c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.dao.i$k */
    public interface k<T> {
        /* renamed from: a */
        T mo24641a(SQLiteDatabase db2) throws SQLiteException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.dao.i$l */
    public interface l {
        /* renamed from: a */
        void mo24645a(SQLiteDatabase db2) throws SQLiteException;
    }

    /* renamed from: C */
    public float m24603C(String queryString) throws SQLiteException {
        return m24605E(queryString, null);
    }

    /* renamed from: E */
    public float m24605E(String queryString, String[] values) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(true);
        return queryForFloat(!C0264s.m968a(sQLiteDatabaseM24621g) ? sQLiteDatabaseM24621g.rawQuery(queryString, values) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24621g, queryString, values));
    }

    /* renamed from: F */
    public int m24606F(String queryString) throws SQLiteException {
        return m24608H(queryString, null);
    }

    /* renamed from: H */
    public int m24608H(String queryString, String[] values) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(true);
        return queryForInt(!C0264s.m968a(sQLiteDatabaseM24621g) ? sQLiteDatabaseM24621g.rawQuery(queryString, values) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24621g, queryString, values));
    }

    /* renamed from: I */
    public long m24609I(String queryString) throws SQLiteException {
        return m24611K(queryString, null);
    }

    /* renamed from: K */
    public long m24611K(String queryString, String[] values) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(true);
        return queryForLong(!C0264s.m968a(sQLiteDatabaseM24621g) ? sQLiteDatabaseM24621g.rawQuery(queryString, values) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24621g, queryString, values));
    }

    /* renamed from: L */
    public short m24612L(String queryString) throws SQLiteException {
        return m24614N(queryString, null);
    }

    /* renamed from: N */
    public short m24614N(String queryString, String[] values) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(true);
        return queryForShort(!C0264s.m968a(sQLiteDatabaseM24621g) ? sQLiteDatabaseM24621g.rawQuery(queryString, values) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24621g, queryString, values));
    }

    /* renamed from: O */
    public String m24615O(String queryString) throws SQLiteException {
        return m24617Q(queryString, null);
    }

    /* renamed from: Q */
    public String m24617Q(String queryString, String[] values) throws SQLiteException {
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(true);
        return queryForString(!C0264s.m968a(sQLiteDatabaseM24621g) ? sQLiteDatabaseM24621g.rawQuery(queryString, values) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM24621g, queryString, values));
    }

    /* renamed from: R */
    public int m24618R(String table, final ContentValues values, String whereClause) {
        return m24620T(table, values, whereClause, null);
    }

    public boolean exist(String queryString) throws SQLiteException {
        return m24629o(queryString, null);
    }

    /* renamed from: g */
    public abstract SQLiteDatabase m24621g(boolean readOnly);

    /* renamed from: h */
    public int m24622h(String table, String whereClause) {
        return m24623i(table, whereClause, null);
    }

    /* renamed from: p */
    public <T> T m24630p(String str, InterfaceC6764d<T> interfaceC6764d) throws SQLiteException {
        return (T) m24632r(str, null, interfaceC6764d);
    }

    /* renamed from: t */
    public <T> T m24634t(String str, InterfaceC6765e<T> interfaceC6765e) throws SQLiteException {
        return (T) m24636v(str, null, interfaceC6765e);
    }

    /* renamed from: w */
    public <T> List<T> m24637w(String queryString, InterfaceC6764d<T> mapper) throws SQLiteException {
        return m24639y(queryString, null, mapper);
    }

    /* renamed from: z */
    public void m24640z(String queryString, InterfaceC6763c handler) throws SQLiteException {
        m24602B(queryString, null, handler);
    }

    /* renamed from: B */
    public void m24602B(final String queryString, final String[] values, final InterfaceC6763c callbackHandler) throws SQLiteException {
        m24626l(true, new j(queryString, values, callbackHandler));
    }

    /* renamed from: T */
    public int m24620T(final String table, final ContentValues values, final String whereClause, final String[] whereArgs) {
        return ((Integer) m24627m(true, new d(table, values, whereClause, whereArgs))).intValue();
    }

    /* renamed from: i */
    public int m24623i(final String table, final String whereClause, final String[] whereArgs) {
        return ((Integer) m24627m(true, new c(table, whereClause, whereArgs))).intValue();
    }

    /* renamed from: j */
    public void m24624j(final String sql) {
        m24626l(false, new f(sql));
    }

    /* renamed from: k */
    public void m24625k(final String sql, final String[] bindArgs) {
        m24626l(false, new e(sql, bindArgs));
    }

    /* renamed from: l */
    public final void m24626l(boolean readOnly, l processor) {
        Lock lock = readOnly ? this.f20937c : this.f20936b;
        lock.lock();
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(readOnly);
        try {
            processor.mo24645a(sQLiteDatabaseM24621g);
        } finally {
            sQLiteDatabaseM24621g.close();
            lock.unlock();
        }
    }

    /* renamed from: m */
    public final <T> T m24627m(boolean readOnly, k<T> processor) {
        Lock lock = readOnly ? this.f20937c : this.f20936b;
        lock.lock();
        SQLiteDatabase sQLiteDatabaseM24621g = m24621g(readOnly);
        try {
            return processor.mo24641a(sQLiteDatabaseM24621g);
        } finally {
            sQLiteDatabaseM24621g.close();
            lock.unlock();
        }
    }

    /* renamed from: o */
    public boolean m24629o(final String queryString, final String[] values) throws SQLiteException {
        return ((Boolean) m24627m(true, new g(queryString, values))).booleanValue();
    }

    /* renamed from: r */
    public <T> T m24632r(String str, String[] strArr, InterfaceC6764d<T> interfaceC6764d) throws SQLiteException {
        return (T) m24627m(true, new h(str, strArr, interfaceC6764d));
    }

    /* renamed from: s */
    public long m24633s(final String table, final String nullColumnHack, final ContentValues values) {
        return ((Long) m24627m(true, new b(table, nullColumnHack, values))).longValue();
    }

    /* renamed from: v */
    public <T> T m24636v(String str, String[] strArr, InterfaceC6765e<T> interfaceC6765e) throws SQLiteException {
        return (T) m24627m(true, new a(str, strArr, interfaceC6765e));
    }

    /* renamed from: y */
    public <T> List<T> m24639y(final String queryString, final String[] values, final InterfaceC6764d<T> mapper) throws SQLiteException {
        ArrayList arrayList = new ArrayList();
        m24626l(true, new i(queryString, values, arrayList, mapper));
        return arrayList;
    }

    public AbstractC6769i() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f20935a = reentrantReadWriteLock;
        this.f20936b = reentrantReadWriteLock.writeLock();
        this.f20937c = reentrantReadWriteLock.readLock();
    }

    /* renamed from: A */
    public void m24601A(String queryString, String value, InterfaceC6763c handler) throws SQLiteException {
        m24602B(queryString, new String[]{value}, handler);
    }

    /* renamed from: D */
    public float m24604D(String queryString, String value) throws SQLiteException {
        return m24605E(queryString, new String[]{value});
    }

    /* renamed from: G */
    public int m24607G(String queryString, String value) throws SQLiteException {
        return m24608H(queryString, new String[]{value});
    }

    /* renamed from: J */
    public long m24610J(String queryString, String value) throws SQLiteException {
        return m24611K(queryString, new String[]{value});
    }

    /* renamed from: M */
    public short m24613M(String queryString, String value) throws SQLiteException {
        return m24614N(queryString, new String[]{value});
    }

    /* renamed from: P */
    public String m24616P(String queryString, String value) throws SQLiteException {
        return m24617Q(queryString, new String[]{value});
    }

    /* renamed from: S */
    public int m24619S(final String table, final ContentValues values, final String whereClause, String whereArg) {
        return m24620T(table, values, whereClause, new String[]{whereArg});
    }

    /* renamed from: n */
    public boolean m24628n(String queryString, String value) throws SQLiteException {
        return m24629o(queryString, new String[]{value});
    }

    /* renamed from: q */
    public <T> T m24631q(String str, String str2, InterfaceC6764d<T> interfaceC6764d) throws SQLiteException {
        return (T) m24632r(str, new String[]{str2}, interfaceC6764d);
    }

    /* renamed from: u */
    public <T> T m24635u(String str, String str2, InterfaceC6765e<T> interfaceC6765e) throws SQLiteException {
        return (T) m24636v(str, new String[]{str2}, interfaceC6765e);
    }

    /* renamed from: x */
    public <T> List<T> m24638x(String queryString, String value, InterfaceC6764d<T> mapper) throws SQLiteException {
        return m24639y(queryString, new String[]{value}, mapper);
    }
}
