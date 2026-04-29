package androidx.room.support;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.room.DelegatingOpenHelper;
import androidx.room.support.AutoClosingRoomOpenHelper;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import androidx.sqlite.p020db.SupportSQLiteOpenHelper;
import androidx.sqlite.p020db.SupportSQLiteProgram;
import androidx.sqlite.p020db.SupportSQLiteQuery;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p640i.C33729a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AutoClosingRoomOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {

    @NotNull
    private final AutoCloser autoCloser;

    @NotNull
    private final AutoClosingSupportSQLiteDatabase autoClosingDb;

    @NotNull
    private final SupportSQLiteOpenHelper delegate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AutoClosingSupportSQLiteDatabase implements SupportSQLiteDatabase {

        @NotNull
        private final AutoCloser autoCloser;

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void execSQL(@NotNull final String sql) throws SQLException {
            C35645f0.m144276p(sql, "sql");
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.h
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.execSQL$lambda$7(sql, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @NotNull
        public Cursor query(@NotNull String query) {
            C35645f0.m144276p(query, "query");
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(query), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean yieldIfContendedSafely() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C2020x2da6dfee.INSTANCE)).booleanValue();
        }

        public AutoClosingSupportSQLiteDatabase(@NotNull AutoCloser autoCloser) {
            C35645f0.m144276p(autoCloser, "autoCloser");
            this.autoCloser = autoCloser;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object _set_pageSize_$lambda$3(long j11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            db2.setPageSize(j11);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 _set_version_$lambda$1(int i11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            db2.setVersion(i11);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int delete$lambda$5(String str, String str2, Object[] objArr, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            return db2.delete(str, str2, objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 execSQL$lambda$7(String str, SupportSQLiteDatabase db2) throws SQLException {
            C35645f0.m144276p(db2, "db");
            db2.execSQL(str);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 execSQL$lambda$8(String str, Object[] objArr, SupportSQLiteDatabase db2) throws SQLException {
            C35645f0.m144276p(db2, "db");
            db2.execSQL(str, objArr);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long insert$lambda$4(String str, int i11, ContentValues contentValues, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            return db2.insert(str, i11, contentValues);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean needUpgrade$lambda$9(int i11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            return db2.needUpgrade(i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object pokeOpen$lambda$0(SupportSQLiteDatabase it) {
            C35645f0.m144276p(it, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 setForeignKeyConstraintsEnabled$lambda$12(boolean z11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            db2.setForeignKeyConstraintsEnabled(z11);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 setLocale$lambda$10(Locale locale, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            db2.setLocale(locale);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 setMaxSqlCacheSize$lambda$11(int i11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            db2.setMaxSqlCacheSize(i11);
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long setMaximumSize$lambda$2(long j11, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            return db2.setMaximumSize(j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int update$lambda$6(String str, int i11, ContentValues contentValues, String str2, Object[] objArr, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            return db2.update(str, i11, contentValues, str2, objArr);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void beginTransaction() {
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransaction();
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void beginTransactionNonExclusive() {
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionNonExclusive();
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void beginTransactionWithListener(@NotNull SQLiteTransactionListener transactionListener) {
            C35645f0.m144276p(transactionListener, "transactionListener");
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionWithListener(transactionListener);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener transactionListener) {
            C35645f0.m144276p(transactionListener, "transactionListener");
            try {
                this.autoCloser.incrementCountAndEnsureDbIsOpen().beginTransactionWithListenerNonExclusive(transactionListener);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.autoCloser.closeDatabaseIfOpen();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @NotNull
        public SupportSQLiteStatement compileStatement(@NotNull String sql) {
            C35645f0.m144276p(sql, "sql");
            return new AutoClosingSupportSQLiteStatement(sql, this.autoCloser);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public int delete(@NotNull final String table, @Nullable final String str, @Nullable final Object[] objArr) {
            C35645f0.m144276p(table, "table");
            return ((Number) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.d
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.delete$lambda$5(table, str, objArr, (SupportSQLiteDatabase) obj));
                }
            })).intValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void disableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean enableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void endTransaction() {
            try {
                SupportSQLiteDatabase delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
                C35645f0.m144273m(delegateDatabase$room_runtime_release);
                delegateDatabase$room_runtime_release.endTransaction();
            } finally {
                this.autoCloser.decrementCountAndScheduleClose();
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void execSQL(@NotNull final String sql, @NotNull final Object[] bindArgs) throws SQLException {
            C35645f0.m144276p(sql, "sql");
            C35645f0.m144276p(bindArgs, "bindArgs");
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.i
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.execSQL$lambda$8(sql, bindArgs, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @Nullable
        public List<Pair<String, String>> getAttachedDbs() {
            return (List) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return ((SupportSQLiteDatabase) obj).getAttachedDbs();
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public long getMaximumSize() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Long.valueOf(((SupportSQLiteDatabase) obj).getMaximumSize());
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public long getPageSize() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new MutablePropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Long.valueOf(((SupportSQLiteDatabase) obj).getPageSize());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.InterfaceC36572l
                public void set(Object obj, Object obj2) {
                    ((SupportSQLiteDatabase) obj).setPageSize(((Number) obj2).longValue());
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @Nullable
        public String getPath() {
            return (String) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return ((SupportSQLiteDatabase) obj).getPath();
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public int getVersion() {
            return ((Number) this.autoCloser.executeRefCountingFunction(new MutablePropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Integer.valueOf(((SupportSQLiteDatabase) obj).getVersion());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.InterfaceC36572l
                public void set(Object obj, Object obj2) {
                    ((SupportSQLiteDatabase) obj).setVersion(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean inTransaction() {
            if (this.autoCloser.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C2011x5693171d.INSTANCE)).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public long insert(@NotNull final String table, final int i11, @NotNull final ContentValues values) throws SQLException {
            C35645f0.m144276p(table, "table");
            C35645f0.m144276p(values, "values");
            return ((Number) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.k
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.insert$lambda$4(table, i11, values, (SupportSQLiteDatabase) obj));
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean isDatabaseIntegrityOk() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Boolean.valueOf(((SupportSQLiteDatabase) obj).isDatabaseIntegrityOk());
                }
            })).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean isDbLockedByCurrentThread() {
            if (this.autoCloser.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Boolean.valueOf(((SupportSQLiteDatabase) obj).isDbLockedByCurrentThread());
                }
            })).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean isOpen() {
            SupportSQLiteDatabase delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
            if (delegateDatabase$room_runtime_release != null) {
                return delegateDatabase$room_runtime_release.isOpen();
            }
            return false;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean isReadOnly() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isReadOnly$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Boolean.valueOf(((SupportSQLiteDatabase) obj).isReadOnly());
                }
            })).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean isWriteAheadLoggingEnabled() {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new PropertyReference1Impl() { // from class: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.InterfaceC36576p
                public Object get(Object obj) {
                    return Boolean.valueOf(((SupportSQLiteDatabase) obj).isWriteAheadLoggingEnabled());
                }
            })).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean needUpgrade(final int i11) {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.m
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.needUpgrade$lambda$9(i11, (SupportSQLiteDatabase) obj));
                }
            })).booleanValue();
        }

        public final void pokeOpen() {
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.j
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.pokeOpen$lambda$0((SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setForeignKeyConstraintsEnabled(final boolean z11) {
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.n
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.setForeignKeyConstraintsEnabled$lambda$12(z11, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setLocale(@NotNull final Locale locale) {
            C35645f0.m144276p(locale, "locale");
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.c
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.setLocale$lambda$10(locale, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setMaxSqlCacheSize(final int i11) {
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.b
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.setMaxSqlCacheSize$lambda$11(i11, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public long setMaximumSize(final long j11) {
            return ((Number) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.e
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.setMaximumSize$lambda$2(j11, (SupportSQLiteDatabase) obj));
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setPageSize(final long j11) {
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.l
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase._set_pageSize_$lambda$3(j11, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setTransactionSuccessful() {
            SupportSQLiteDatabase delegateDatabase$room_runtime_release = this.autoCloser.getDelegateDatabase$room_runtime_release();
            C35645f0.m144273m(delegateDatabase$room_runtime_release);
            delegateDatabase$room_runtime_release.setTransactionSuccessful();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public void setVersion(final int i11) {
            this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.f
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase._set_version_$lambda$1(i11, (SupportSQLiteDatabase) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public int update(@NotNull final String table, final int i11, @NotNull final ContentValues values, @Nullable final String str, @Nullable final Object[] objArr) {
            C35645f0.m144276p(table, "table");
            C35645f0.m144276p(values, "values");
            return ((Number) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.g
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.update$lambda$6(table, i11, values, str, objArr, (SupportSQLiteDatabase) obj));
                }
            })).intValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public /* synthetic */ void beginTransactionReadOnly() {
            C33729a.m136610a(this);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public /* synthetic */ void beginTransactionWithListenerReadOnly(SQLiteTransactionListener sQLiteTransactionListener) {
            C33729a.m136611b(this, sQLiteTransactionListener);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public /* synthetic */ void execPerConnectionSQL(String str, Object[] objArr) {
            C33729a.m136612c(this, str, objArr);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public /* synthetic */ boolean isExecPerConnectionSQLSupported() {
            return C33729a.m136613d(this);
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        public boolean yieldIfContendedSafely(long j11) {
            return ((Boolean) this.autoCloser.executeRefCountingFunction(C2021x2da6dfef.INSTANCE)).booleanValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @NotNull
        public Cursor query(@NotNull String query, @NotNull Object[] bindArgs) {
            C35645f0.m144276p(query, "query");
            C35645f0.m144276p(bindArgs, "bindArgs");
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(query, bindArgs), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @NotNull
        public Cursor query(@NotNull SupportSQLiteQuery query) {
            C35645f0.m144276p(query, "query");
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(query), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteDatabase
        @RequiresApi(api = 24)
        @NotNull
        public Cursor query(@NotNull SupportSQLiteQuery query, @Nullable CancellationSignal cancellationSignal) {
            C35645f0.m144276p(query, "query");
            try {
                return new KeepAliveCursor(this.autoCloser.incrementCountAndEnsureDbIsOpen().query(query, cancellationSignal), this.autoCloser);
            } catch (Throwable th2) {
                this.autoCloser.decrementCountAndScheduleClose();
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class AutoClosingSupportSQLiteStatement implements SupportSQLiteStatement {
        private static final int COLUMN_TYPE_BLOB = 4;
        private static final int COLUMN_TYPE_DOUBLE = 2;
        private static final int COLUMN_TYPE_LONG = 1;
        private static final int COLUMN_TYPE_NULL = 5;
        private static final int COLUMN_TYPE_STRING = 3;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private final AutoCloser autoCloser;

        @NotNull
        private int[] bindingTypes;

        @NotNull
        private byte[][] blobBindings;

        @NotNull
        private double[] doubleBindings;

        @NotNull
        private long[] longBindings;

        @NotNull
        private final String sql;

        @NotNull
        private String[] stringBindings;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        private final void ensureCapacity(int i11, int i12) {
            int i13 = i12 + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i13) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
                C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
                this.bindingTypes = iArrCopyOf;
            }
            if (i11 == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i13) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i13);
                    C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
                    this.longBindings = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i13) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i13);
                    C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
                    this.doubleBindings = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i13) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i13);
                    C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
                    this.stringBindings = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i13) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i13);
                C35645f0.m144275o(objArrCopyOf2, "copyOf(...)");
                this.blobBindings = (byte[][]) objArrCopyOf2;
            }
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void bindDouble(int i11, double d11) {
            ensureCapacity(2, i11);
            this.bindingTypes[i11] = 2;
            this.doubleBindings[i11] = d11;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void bindLong(int i11, long j11) {
            ensureCapacity(1, i11);
            this.bindingTypes[i11] = 1;
            this.longBindings[i11] = j11;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void bindNull(int i11) {
            ensureCapacity(5, i11);
            this.bindingTypes[i11] = 5;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void clearBindings() {
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        public AutoClosingSupportSQLiteStatement(@NotNull String sql, @NotNull AutoCloser autoCloser) {
            C35645f0.m144276p(sql, "sql");
            C35645f0.m144276p(autoCloser, "autoCloser");
            this.sql = sql;
            this.autoCloser = autoCloser;
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        private final void bindTo(SupportSQLiteProgram supportSQLiteProgram) {
            int length = this.bindingTypes.length;
            for (int i11 = 1; i11 < length; i11++) {
                int i12 = this.bindingTypes[i11];
                if (i12 == 1) {
                    supportSQLiteProgram.bindLong(i11, this.longBindings[i11]);
                } else if (i12 == 2) {
                    supportSQLiteProgram.bindDouble(i11, this.doubleBindings[i11]);
                } else if (i12 == 3) {
                    String str = this.stringBindings[i11];
                    C35645f0.m144273m(str);
                    supportSQLiteProgram.bindString(i11, str);
                } else if (i12 == 4) {
                    byte[] bArr = this.blobBindings[i11];
                    C35645f0.m144273m(bArr);
                    supportSQLiteProgram.bindBlob(i11, bArr);
                } else if (i12 == 5) {
                    supportSQLiteProgram.bindNull(i11);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C35487h2 execute$lambda$0(SupportSQLiteStatement statement) {
            C35645f0.m144276p(statement, "statement");
            statement.execute();
            return C35487h2.f133515a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long executeInsert$lambda$2(SupportSQLiteStatement obj) {
            C35645f0.m144276p(obj, "obj");
            return obj.executeInsert();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int executeUpdateDelete$lambda$1(SupportSQLiteStatement obj) {
            C35645f0.m144276p(obj, "obj");
            return obj.executeUpdateDelete();
        }

        private final <T> T executeWithRefCount(final InterfaceC39210l<? super SupportSQLiteStatement, ? extends T> interfaceC39210l) {
            return (T) this.autoCloser.executeRefCountingFunction(new InterfaceC39210l() { // from class: androidx.room.support.r
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.executeWithRefCount$lambda$5(this.f1804a, interfaceC39210l, (SupportSQLiteDatabase) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object executeWithRefCount$lambda$5(AutoClosingSupportSQLiteStatement autoClosingSupportSQLiteStatement, InterfaceC39210l interfaceC39210l, SupportSQLiteDatabase db2) {
            C35645f0.m144276p(db2, "db");
            SupportSQLiteStatement supportSQLiteStatementCompileStatement = db2.compileStatement(autoClosingSupportSQLiteStatement.sql);
            autoClosingSupportSQLiteStatement.bindTo(supportSQLiteStatementCompileStatement);
            return interfaceC39210l.invoke(supportSQLiteStatementCompileStatement);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long simpleQueryForLong$lambda$3(SupportSQLiteStatement obj) {
            C35645f0.m144276p(obj, "obj");
            return obj.simpleQueryForLong();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String simpleQueryForString$lambda$4(SupportSQLiteStatement obj) {
            C35645f0.m144276p(obj, "obj");
            return obj.simpleQueryForString();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void bindBlob(int i11, @NotNull byte[] value) {
            C35645f0.m144276p(value, "value");
            ensureCapacity(4, i11);
            this.bindingTypes[i11] = 4;
            this.blobBindings[i11] = value;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteProgram
        public void bindString(int i11, @NotNull String value) {
            C35645f0.m144276p(value, "value");
            ensureCapacity(3, i11);
            this.bindingTypes[i11] = 3;
            this.stringBindings[i11] = value;
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteStatement
        public void execute() {
            executeWithRefCount(new InterfaceC39210l() { // from class: androidx.room.support.t
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.execute$lambda$0((SupportSQLiteStatement) obj);
                }
            });
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteStatement
        public long executeInsert() {
            return ((Number) executeWithRefCount(new InterfaceC39210l() { // from class: androidx.room.support.s
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.executeInsert$lambda$2((SupportSQLiteStatement) obj));
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteStatement
        public int executeUpdateDelete() {
            return ((Number) executeWithRefCount(new InterfaceC39210l() { // from class: androidx.room.support.q
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.executeUpdateDelete$lambda$1((SupportSQLiteStatement) obj));
                }
            })).intValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteStatement
        public long simpleQueryForLong() {
            return ((Number) executeWithRefCount(new InterfaceC39210l() { // from class: androidx.room.support.o
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.simpleQueryForLong$lambda$3((SupportSQLiteStatement) obj));
                }
            })).longValue();
        }

        @Override // androidx.sqlite.p020db.SupportSQLiteStatement
        @Nullable
        public String simpleQueryForString() {
            return (String) executeWithRefCount(new InterfaceC39210l() { // from class: androidx.room.support.p
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.simpleQueryForString$lambda$4((SupportSQLiteStatement) obj);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            clearBindings();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class KeepAliveCursor implements Cursor {

        @NotNull
        private final AutoCloser autoCloser;

        @NotNull
        private final Cursor delegate;

        public KeepAliveCursor(@NotNull Cursor delegate, @NotNull AutoCloser autoCloser) {
            C35645f0.m144276p(delegate, "delegate");
            C35645f0.m144276p(autoCloser, "autoCloser");
            this.delegate = delegate;
            this.autoCloser = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
            this.autoCloser.decrementCountAndScheduleClose();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i11, CharArrayBuffer charArrayBuffer) {
            this.delegate.copyStringToBuffer(i11, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @InterfaceC35700o(message = "Deprecated in Java")
        public void deactivate() {
            this.delegate.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i11) {
            return this.delegate.getBlob(i11);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.delegate.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.delegate.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i11) {
            return this.delegate.getColumnName(i11);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.delegate.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.delegate.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i11) {
            return this.delegate.getDouble(i11);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.delegate.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i11) {
            return this.delegate.getFloat(i11);
        }

        @Override // android.database.Cursor
        public int getInt(int i11) {
            return this.delegate.getInt(i11);
        }

        @Override // android.database.Cursor
        public long getLong(int i11) {
            return this.delegate.getLong(i11);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.delegate.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.delegate.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i11) {
            return this.delegate.getShort(i11);
        }

        @Override // android.database.Cursor
        public String getString(int i11) {
            return this.delegate.getString(i11);
        }

        @Override // android.database.Cursor
        public int getType(int i11) {
            return this.delegate.getType(i11);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.delegate.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.delegate.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.delegate.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.delegate.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.delegate.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.delegate.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i11) {
            return this.delegate.isNull(i11);
        }

        @Override // android.database.Cursor
        public boolean move(int i11) {
            return this.delegate.move(i11);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.delegate.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.delegate.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.delegate.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i11) {
            return this.delegate.moveToPosition(i11);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.delegate.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.delegate.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.delegate.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @InterfaceC35700o(message = "Deprecated in Java")
        public boolean requery() {
            return this.delegate.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.delegate.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.delegate.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.delegate.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.delegate.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.delegate.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(@NotNull SupportSQLiteOpenHelper delegate, @NotNull AutoCloser autoCloser) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
        this.autoClosingDb = new AutoClosingSupportSQLiteDatabase(autoCloser);
        autoCloser.initOpenHelper(getDelegate());
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.autoClosingDb.close();
    }

    @NotNull
    public final AutoCloser getAutoCloser$room_runtime_release() {
        return this.autoCloser;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteOpenHelper
    @Nullable
    public String getDatabaseName() {
        return this.delegate.getDatabaseName();
    }

    @Override // androidx.room.DelegatingOpenHelper
    @NotNull
    public SupportSQLiteOpenHelper getDelegate() {
        return this.delegate;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteOpenHelper
    @NotNull
    public SupportSQLiteDatabase getReadableDatabase() {
        this.autoClosingDb.pokeOpen();
        return this.autoClosingDb;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteOpenHelper
    @NotNull
    public SupportSQLiteDatabase getWritableDatabase() {
        this.autoClosingDb.pokeOpen();
        return this.autoClosingDb;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z11) {
        this.delegate.setWriteAheadLoggingEnabled(z11);
    }
}
