package androidx.room.support;

import androidx.room.RoomDatabase;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import h50.InterfaceC33546d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nQueryInterceptorStatement.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QueryInterceptorStatement.android.kt\nandroidx/room/support/QueryInterceptorStatement\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class QueryInterceptorStatement implements SupportSQLiteStatement {

    @NotNull
    private final List<Object> bindArgsCache;

    @NotNull
    private final SupportSQLiteStatement delegate;

    @NotNull
    private final RoomDatabase.QueryCallback queryCallback;

    @NotNull
    private final InterfaceC37110o0 queryCallbackScope;

    @NotNull
    private final String sqlStatement;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorStatement$execute$1", m135786f = "QueryInterceptorStatement.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorStatement$execute$1 */
    public static final class C20351 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20351(List<? extends Object> list, InterfaceC35446e<? super C20351> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorStatement.this.new C20351(this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20351) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorStatement.this.queryCallback.onQuery(QueryInterceptorStatement.this.sqlStatement, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorStatement$executeInsert$1", m135786f = "QueryInterceptorStatement.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorStatement$executeInsert$1 */
    public static final class C20361 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20361(List<? extends Object> list, InterfaceC35446e<? super C20361> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorStatement.this.new C20361(this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20361) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorStatement.this.queryCallback.onQuery(QueryInterceptorStatement.this.sqlStatement, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorStatement$executeUpdateDelete$1", m135786f = "QueryInterceptorStatement.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorStatement$executeUpdateDelete$1 */
    public static final class C20371 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20371(List<? extends Object> list, InterfaceC35446e<? super C20371> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorStatement.this.new C20371(this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20371) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorStatement.this.queryCallback.onQuery(QueryInterceptorStatement.this.sqlStatement, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorStatement$simpleQueryForLong$1", m135786f = "QueryInterceptorStatement.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorStatement$simpleQueryForLong$1 */
    public static final class C20381 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20381(List<? extends Object> list, InterfaceC35446e<? super C20381> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorStatement.this.new C20381(this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20381) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorStatement.this.queryCallback.onQuery(QueryInterceptorStatement.this.sqlStatement, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorStatement$simpleQueryForString$1", m135786f = "QueryInterceptorStatement.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorStatement$simpleQueryForString$1 */
    public static final class C20391 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20391(List<? extends Object> list, InterfaceC35446e<? super C20391> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorStatement.this.new C20391(this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20391) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorStatement.this.queryCallback.onQuery(QueryInterceptorStatement.this.sqlStatement, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindNull(int i11) {
        saveArgsToCache(i11, null);
        this.delegate.bindNull(i11);
    }

    public QueryInterceptorStatement(@NotNull SupportSQLiteStatement delegate, @NotNull String sqlStatement, @NotNull InterfaceC37110o0 queryCallbackScope, @NotNull RoomDatabase.QueryCallback queryCallback) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(sqlStatement, "sqlStatement");
        C35645f0.m144276p(queryCallbackScope, "queryCallbackScope");
        C35645f0.m144276p(queryCallback, "queryCallback");
        this.delegate = delegate;
        this.sqlStatement = sqlStatement;
        this.queryCallbackScope = queryCallbackScope;
        this.queryCallback = queryCallback;
        this.bindArgsCache = new ArrayList();
    }

    private final void saveArgsToCache(int i11, Object obj) {
        int i12 = i11 - 1;
        if (i12 >= this.bindArgsCache.size()) {
            int size = (i12 - this.bindArgsCache.size()) + 1;
            for (int i13 = 0; i13 < size; i13++) {
                this.bindArgsCache.add(null);
            }
        }
        this.bindArgsCache.set(i12, obj);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindBlob(int i11, @NotNull byte[] value) {
        C35645f0.m144276p(value, "value");
        saveArgsToCache(i11, value);
        this.delegate.bindBlob(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindString(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        saveArgsToCache(i11, value);
        this.delegate.bindString(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void clearBindings() {
        this.bindArgsCache.clear();
        this.delegate.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteStatement
    public void execute() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20351(C35411r0.m143288a6(this.bindArgsCache), null), 3, null);
        this.delegate.execute();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteStatement
    public long executeInsert() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20361(C35411r0.m143288a6(this.bindArgsCache), null), 3, null);
        return this.delegate.executeInsert();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteStatement
    public int executeUpdateDelete() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20371(C35411r0.m143288a6(this.bindArgsCache), null), 3, null);
        return this.delegate.executeUpdateDelete();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteStatement
    public long simpleQueryForLong() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20381(C35411r0.m143288a6(this.bindArgsCache), null), 3, null);
        return this.delegate.simpleQueryForLong();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteStatement
    @Nullable
    public String simpleQueryForString() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20391(C35411r0.m143288a6(this.bindArgsCache), null), 3, null);
        return this.delegate.simpleQueryForString();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindDouble(int i11, double d11) {
        saveArgsToCache(i11, Double.valueOf(d11));
        this.delegate.bindDouble(i11, d11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindLong(int i11, long j11) {
        saveArgsToCache(i11, Long.valueOf(j11));
        this.delegate.bindLong(i11, j11);
    }
}
