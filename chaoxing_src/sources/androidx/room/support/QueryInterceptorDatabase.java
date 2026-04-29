package androidx.room.support;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.room.RoomDatabase;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import androidx.sqlite.p020db.SupportSQLiteQuery;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import h50.InterfaceC33546d;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class QueryInterceptorDatabase implements SupportSQLiteDatabase {

    @NotNull
    private final SupportSQLiteDatabase delegate;

    @NotNull
    private final RoomDatabase.QueryCallback queryCallback;

    @NotNull
    private final InterfaceC37110o0 queryCallbackScope;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$beginTransaction$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$beginTransaction$1 */
    public static final class C20231 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20231(InterfaceC35446e<? super C20231> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20231(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20231) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionNonExclusive$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$beginTransactionNonExclusive$1 */
    public static final class C20241 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20241(InterfaceC35446e<? super C20241> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20241(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20241) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("BEGIN IMMEDIATE TRANSACTION", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListener$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListener$1 */
    public static final class C20251 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20251(InterfaceC35446e<? super C20251> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20251(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20251) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListenerNonExclusive$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListenerNonExclusive$1 */
    public static final class C20261 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20261(InterfaceC35446e<? super C20261> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20261(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20261) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("BEGIN IMMEDIATE TRANSACTION", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$endTransaction$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$endTransaction$1 */
    public static final class C20271 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20271(InterfaceC35446e<? super C20271> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20271(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20271) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("END TRANSACTION", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$execSQL$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$execSQL$1 */
    public static final class C20281 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ String $sql;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20281(String str, InterfaceC35446e<? super C20281> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$sql = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20281(this.$sql, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20281) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$sql, C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$execSQL$2", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$execSQL$2 */
    public static final class C20292 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        final /* synthetic */ String $sql;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20292(String str, List<? extends Object> list, InterfaceC35446e<? super C20292> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$sql = str;
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20292(this.$sql, this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20292) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$sql, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$query$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$query$1 */
    public static final class C20301 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20301(String str, InterfaceC35446e<? super C20301> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20301(this.$query, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20301) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$query, C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$query$2", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$query$2 */
    public static final class C20312 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ List<Object> $argsCopy;
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20312(String str, List<? extends Object> list, InterfaceC35446e<? super C20312> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$query = str;
            this.$argsCopy = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20312(this.$query, this.$argsCopy, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20312) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$query, this.$argsCopy);
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$query$3", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$query$3 */
    public static final class C20323 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ SupportSQLiteQuery $query;
        final /* synthetic */ QueryInterceptorProgram $queryInterceptorProgram;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20323(SupportSQLiteQuery supportSQLiteQuery, QueryInterceptorProgram queryInterceptorProgram, InterfaceC35446e<? super C20323> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$query = supportSQLiteQuery;
            this.$queryInterceptorProgram = queryInterceptorProgram;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20323(this.$query, this.$queryInterceptorProgram, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20323) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$query.getSql(), this.$queryInterceptorProgram.getBindArgsCache$room_runtime_release());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$query$4", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$query$4 */
    public static final class C20334 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ SupportSQLiteQuery $query;
        final /* synthetic */ QueryInterceptorProgram $queryInterceptorProgram;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20334(SupportSQLiteQuery supportSQLiteQuery, QueryInterceptorProgram queryInterceptorProgram, InterfaceC35446e<? super C20334> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$query = supportSQLiteQuery;
            this.$queryInterceptorProgram = queryInterceptorProgram;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20334(this.$query, this.$queryInterceptorProgram, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20334) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery(this.$query.getSql(), this.$queryInterceptorProgram.getBindArgsCache$room_runtime_release());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.support.QueryInterceptorDatabase$setTransactionSuccessful$1", m135786f = "QueryInterceptorDatabase.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.support.QueryInterceptorDatabase$setTransactionSuccessful$1 */
    public static final class C20341 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        int label;

        public C20341(InterfaceC35446e<? super C20341> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return QueryInterceptorDatabase.this.new C20341(interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C20341) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                QueryInterceptorDatabase.this.queryCallback.onQuery("TRANSACTION SUCCESSFUL", C35381h0.m142535J());
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void execSQL(@NotNull String sql) throws SQLException {
        C35645f0.m144276p(sql, "sql");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20281(sql, null), 3, null);
        this.delegate.execSQL(sql);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @NotNull
    public Cursor query(@NotNull String query) {
        C35645f0.m144276p(query, "query");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20301(query, null), 3, null);
        return this.delegate.query(query);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean yieldIfContendedSafely() {
        return this.delegate.yieldIfContendedSafely();
    }

    public QueryInterceptorDatabase(@NotNull SupportSQLiteDatabase delegate, @NotNull InterfaceC37110o0 queryCallbackScope, @NotNull RoomDatabase.QueryCallback queryCallback) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(queryCallbackScope, "queryCallbackScope");
        C35645f0.m144276p(queryCallback, "queryCallback");
        this.delegate = delegate;
        this.queryCallbackScope = queryCallbackScope;
        this.queryCallback = queryCallback;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransaction() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20231(null), 3, null);
        this.delegate.beginTransaction();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransactionNonExclusive() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20241(null), 3, null);
        this.delegate.beginTransactionNonExclusive();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransactionReadOnly() {
        this.delegate.beginTransactionReadOnly();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransactionWithListener(@NotNull SQLiteTransactionListener transactionListener) {
        C35645f0.m144276p(transactionListener, "transactionListener");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20251(null), 3, null);
        this.delegate.beginTransactionWithListener(transactionListener);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener transactionListener) {
        C35645f0.m144276p(transactionListener, "transactionListener");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20261(null), 3, null);
        this.delegate.beginTransactionWithListenerNonExclusive(transactionListener);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void beginTransactionWithListenerReadOnly(@NotNull SQLiteTransactionListener transactionListener) {
        C35645f0.m144276p(transactionListener, "transactionListener");
        this.delegate.beginTransactionWithListenerReadOnly(transactionListener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @NotNull
    public SupportSQLiteStatement compileStatement(@NotNull String sql) {
        C35645f0.m144276p(sql, "sql");
        return new QueryInterceptorStatement(this.delegate.compileStatement(sql), sql, this.queryCallbackScope, this.queryCallback);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public int delete(@NotNull String table, @Nullable String str, @Nullable Object[] objArr) {
        C35645f0.m144276p(table, "table");
        return this.delegate.delete(table, str, objArr);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void disableWriteAheadLogging() {
        this.delegate.disableWriteAheadLogging();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean enableWriteAheadLogging() {
        return this.delegate.enableWriteAheadLogging();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void endTransaction() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20271(null), 3, null);
        this.delegate.endTransaction();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void execPerConnectionSQL(@NotNull String sql, @SuppressLint({"ArrayReturn"}) @Nullable Object[] objArr) {
        C35645f0.m144276p(sql, "sql");
        this.delegate.execPerConnectionSQL(sql, objArr);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @Nullable
    public List<Pair<String, String>> getAttachedDbs() {
        return this.delegate.getAttachedDbs();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public long getMaximumSize() {
        return this.delegate.getMaximumSize();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public long getPageSize() {
        return this.delegate.getPageSize();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @Nullable
    public String getPath() {
        return this.delegate.getPath();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public int getVersion() {
        return this.delegate.getVersion();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public long insert(@NotNull String table, int i11, @NotNull ContentValues values) {
        C35645f0.m144276p(table, "table");
        C35645f0.m144276p(values, "values");
        return this.delegate.insert(table, i11, values);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isDatabaseIntegrityOk() {
        return this.delegate.isDatabaseIntegrityOk();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isDbLockedByCurrentThread() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isExecPerConnectionSQLSupported() {
        return this.delegate.isExecPerConnectionSQLSupported();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isReadOnly() {
        return this.delegate.isReadOnly();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean isWriteAheadLoggingEnabled() {
        return this.delegate.isWriteAheadLoggingEnabled();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean needUpgrade(int i11) {
        return this.delegate.needUpgrade(i11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setForeignKeyConstraintsEnabled(boolean z11) {
        this.delegate.setForeignKeyConstraintsEnabled(z11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setLocale(@NotNull Locale locale) {
        C35645f0.m144276p(locale, "locale");
        this.delegate.setLocale(locale);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setMaxSqlCacheSize(int i11) {
        this.delegate.setMaxSqlCacheSize(i11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public long setMaximumSize(long j11) {
        return this.delegate.setMaximumSize(j11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setPageSize(long j11) {
        this.delegate.setPageSize(j11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setTransactionSuccessful() {
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20341(null), 3, null);
        this.delegate.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void setVersion(int i11) {
        this.delegate.setVersion(i11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public int update(@NotNull String table, int i11, @NotNull ContentValues values, @Nullable String str, @Nullable Object[] objArr) {
        C35645f0.m144276p(table, "table");
        C35645f0.m144276p(values, "values");
        return this.delegate.update(table, i11, values, str, objArr);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public boolean yieldIfContendedSafely(long j11) {
        return this.delegate.yieldIfContendedSafely(j11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    public void execSQL(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException {
        C35645f0.m144276p(sql, "sql");
        C35645f0.m144276p(bindArgs, "bindArgs");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20292(sql, C35340a0.m141414Uy(bindArgs), null), 3, null);
        this.delegate.execSQL(sql, bindArgs);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @NotNull
    public Cursor query(@NotNull String query, @NotNull Object[] bindArgs) {
        C35645f0.m144276p(query, "query");
        C35645f0.m144276p(bindArgs, "bindArgs");
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20312(query, C35340a0.m141414Uy(bindArgs), null), 3, null);
        return this.delegate.query(query, bindArgs);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery query) {
        C35645f0.m144276p(query, "query");
        QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        query.bindTo(queryInterceptorProgram);
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20323(query, queryInterceptorProgram, null), 3, null);
        return this.delegate.query(query);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery query, @Nullable CancellationSignal cancellationSignal) {
        C35645f0.m144276p(query, "query");
        QueryInterceptorProgram queryInterceptorProgram = new QueryInterceptorProgram();
        query.bindTo(queryInterceptorProgram);
        C37084j.m152652f(this.queryCallbackScope, null, null, new C20334(query, queryInterceptorProgram, null), 3, null);
        return this.delegate.query(query);
    }
}
