package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.util.MigrationUtil;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p020db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class DatabaseConfiguration {

    @InterfaceC38922g
    public final boolean allowDestructiveMigrationForAllTables;

    @InterfaceC38922g
    public final boolean allowDestructiveMigrationOnDowngrade;

    @InterfaceC38922g
    public final boolean allowMainThreadQueries;

    @InterfaceC38922g
    @NotNull
    public final List<AutoMigrationSpec> autoMigrationSpecs;

    @InterfaceC38922g
    @Nullable
    public final List<RoomDatabase.Callback> callbacks;

    @InterfaceC38922g
    @NotNull
    public final Context context;

    @InterfaceC38922g
    @Nullable
    public final String copyFromAssetPath;

    @InterfaceC38922g
    @Nullable
    public final File copyFromFile;

    @InterfaceC38922g
    @Nullable
    public final Callable<InputStream> copyFromInputStream;

    @InterfaceC38922g
    @NotNull
    public final RoomDatabase.JournalMode journalMode;

    @InterfaceC38922g
    @NotNull
    public final RoomDatabase.MigrationContainer migrationContainer;

    @Nullable
    private final Set<Integer> migrationNotRequiredFrom;

    @InterfaceC38922g
    public final boolean multiInstanceInvalidation;

    @InterfaceC38922g
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Nullable
    public final Intent multiInstanceInvalidationServiceIntent;

    @InterfaceC38922g
    @Nullable
    public final String name;

    @InterfaceC38922g
    @Nullable
    public final RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback;

    @InterfaceC38922g
    @Nullable
    public final InterfaceC35450i queryCoroutineContext;

    @InterfaceC38922g
    @NotNull
    public final Executor queryExecutor;

    @InterfaceC38922g
    public final boolean requireMigration;

    @InterfaceC38922g
    @Nullable
    public final SQLiteDriver sqliteDriver;

    @InterfaceC38922g
    @Nullable
    public final SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory;

    @InterfaceC38922g
    @NotNull
    public final Executor transactionExecutor;

    @InterfaceC38922g
    @NotNull
    public final List<Object> typeConverters;
    private boolean useTempTrackingTable;

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @Nullable SupportSQLiteOpenHelper.Factory factory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, @Nullable Intent intent, boolean z12, boolean z13, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends AutoMigrationSpec> autoMigrationSpecs, boolean z14, @Nullable SQLiteDriver sQLiteDriver, @Nullable InterfaceC35450i interfaceC35450i) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
        C35645f0.m144276p(autoMigrationSpecs, "autoMigrationSpecs");
        this.context = context;
        this.name = str;
        this.sqliteOpenHelperFactory = factory;
        this.migrationContainer = migrationContainer;
        this.callbacks = list;
        this.allowMainThreadQueries = z11;
        this.journalMode = journalMode;
        this.queryExecutor = queryExecutor;
        this.transactionExecutor = transactionExecutor;
        this.multiInstanceInvalidationServiceIntent = intent;
        this.requireMigration = z12;
        this.allowDestructiveMigrationOnDowngrade = z13;
        this.migrationNotRequiredFrom = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.prepackagedDatabaseCallback = prepackagedDatabaseCallback;
        this.typeConverters = typeConverters;
        this.autoMigrationSpecs = autoMigrationSpecs;
        this.allowDestructiveMigrationForAllTables = z14;
        this.sqliteDriver = sQLiteDriver;
        this.queryCoroutineContext = interfaceC35450i;
        this.multiInstanceInvalidation = intent != null;
        this.useTempTrackingTable = true;
    }

    public static /* synthetic */ DatabaseConfiguration copy$default(DatabaseConfiguration databaseConfiguration, Context context, String str, SupportSQLiteOpenHelper.Factory factory, RoomDatabase.MigrationContainer migrationContainer, List list, boolean z11, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z12, boolean z13, Set set, String str2, File file, Callable callable, RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, List list2, List list3, boolean z14, SQLiteDriver sQLiteDriver, InterfaceC35450i interfaceC35450i, int i11, Object obj) {
        InterfaceC35450i interfaceC35450i2;
        SQLiteDriver sQLiteDriver2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i11 & 1) != 0 ? databaseConfiguration.context : context;
        String str3 = (i11 & 2) != 0 ? databaseConfiguration.name : str;
        SupportSQLiteOpenHelper.Factory factory2 = (i11 & 4) != 0 ? databaseConfiguration.sqliteOpenHelperFactory : factory;
        RoomDatabase.MigrationContainer migrationContainer2 = (i11 & 8) != 0 ? databaseConfiguration.migrationContainer : migrationContainer;
        List list4 = (i11 & 16) != 0 ? databaseConfiguration.callbacks : list;
        boolean z15 = (i11 & 32) != 0 ? databaseConfiguration.allowMainThreadQueries : z11;
        RoomDatabase.JournalMode journalMode2 = (i11 & 64) != 0 ? databaseConfiguration.journalMode : journalMode;
        Executor executor3 = (i11 & 128) != 0 ? databaseConfiguration.queryExecutor : executor;
        Executor executor4 = (i11 & 256) != 0 ? databaseConfiguration.transactionExecutor : executor2;
        Intent intent2 = (i11 & 512) != 0 ? databaseConfiguration.multiInstanceInvalidationServiceIntent : intent;
        boolean z16 = (i11 & 1024) != 0 ? databaseConfiguration.requireMigration : z12;
        boolean z17 = (i11 & 2048) != 0 ? databaseConfiguration.allowDestructiveMigrationOnDowngrade : z13;
        Set set2 = (i11 & 4096) != 0 ? databaseConfiguration.migrationNotRequiredFrom : set;
        String str4 = (i11 & 8192) != 0 ? databaseConfiguration.copyFromAssetPath : str2;
        Context context3 = context2;
        File file2 = (i11 & 16384) != 0 ? databaseConfiguration.copyFromFile : file;
        Callable callable2 = (i11 & 32768) != 0 ? databaseConfiguration.copyFromInputStream : callable;
        RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback2 = (i11 & 65536) != 0 ? databaseConfiguration.prepackagedDatabaseCallback : prepackagedDatabaseCallback;
        List list5 = (i11 & 131072) != 0 ? databaseConfiguration.typeConverters : list2;
        List list6 = (i11 & 262144) != 0 ? databaseConfiguration.autoMigrationSpecs : list3;
        boolean z18 = (i11 & 524288) != 0 ? databaseConfiguration.allowDestructiveMigrationForAllTables : z14;
        SQLiteDriver sQLiteDriver3 = (i11 & 1048576) != 0 ? databaseConfiguration.sqliteDriver : sQLiteDriver;
        if ((i11 & 2097152) != 0) {
            sQLiteDriver2 = sQLiteDriver3;
            interfaceC35450i2 = databaseConfiguration.queryCoroutineContext;
        } else {
            interfaceC35450i2 = interfaceC35450i;
            sQLiteDriver2 = sQLiteDriver3;
        }
        return databaseConfiguration.copy(context3, str3, factory2, migrationContainer2, list4, z15, journalMode2, executor3, executor4, intent2, z16, z17, set2, str4, file2, callable2, prepackagedDatabaseCallback2, list5, list6, z18, sQLiteDriver2, interfaceC35450i2);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final DatabaseConfiguration copy(@NotNull Context context, @Nullable String str, @Nullable SupportSQLiteOpenHelper.Factory factory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, @Nullable Intent intent, boolean z12, boolean z13, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends AutoMigrationSpec> autoMigrationSpecs, boolean z14, @Nullable SQLiteDriver sQLiteDriver, @Nullable InterfaceC35450i interfaceC35450i) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
        C35645f0.m144276p(autoMigrationSpecs, "autoMigrationSpecs");
        return new DatabaseConfiguration(context, str, factory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, prepackagedDatabaseCallback, typeConverters, autoMigrationSpecs, z14, sQLiteDriver, interfaceC35450i);
    }

    @Nullable
    public final Set<Integer> getMigrationNotRequiredFrom$room_runtime_release() {
        return this.migrationNotRequiredFrom;
    }

    public final boolean getUseTempTrackingTable$room_runtime_release() {
        return this.useTempTrackingTable;
    }

    @InterfaceC35700o(message = "Use [isMigrationRequired(int, int)] which takes\n      [allowDestructiveMigrationOnDowngrade] into account.", replaceWith = @InterfaceC36765z0(expression = "isMigrationRequired(version, version + 1)", imports = {}))
    public boolean isMigrationRequiredFrom(int i11) {
        return isMigrationRequired(i11, i11 + 1);
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z11) {
        this.useTempTrackingTable = z11;
    }

    public boolean isMigrationRequired(int i11, int i12) {
        return MigrationUtil.isMigrationRequired(this, i11, i12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, boolean z12, @Nullable Set<Integer> set) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, queryExecutor, null, z12, false, set, null, null, null, null, C35381h0.m142535J(), C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, null, null, null, null, C35381h0.m142535J(), C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, str2, file, null, null, C35381h0.m142535J(), C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, str2, file, callable, null, C35381h0.m142535J(), C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, str2, file, callable, prepackagedDatabaseCallback, C35381h0.m142535J(), C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, str2, file, callable, prepackagedDatabaseCallback, typeConverters, C35381h0.m142535J(), false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, boolean z12, boolean z13, boolean z14, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends AutoMigrationSpec> autoMigrationSpecs) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, z12 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z13, z14, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
        C35645f0.m144276p(autoMigrationSpecs, "autoMigrationSpecs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, @Nullable Intent intent, boolean z12, boolean z13, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends AutoMigrationSpec> autoMigrationSpecs) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, false, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
        C35645f0.m144276p(autoMigrationSpecs, "autoMigrationSpecs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "This constructor is deprecated.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public DatabaseConfiguration(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory, @NotNull RoomDatabase.MigrationContainer migrationContainer, @Nullable List<? extends RoomDatabase.Callback> list, boolean z11, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, @Nullable Intent intent, boolean z12, boolean z13, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends AutoMigrationSpec> autoMigrationSpecs, boolean z14) {
        this(context, str, sqliteOpenHelperFactory, migrationContainer, list, z11, journalMode, queryExecutor, transactionExecutor, intent, z12, z13, set, str2, file, callable, null, typeConverters, autoMigrationSpecs, z14, null, null);
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        C35645f0.m144276p(migrationContainer, "migrationContainer");
        C35645f0.m144276p(journalMode, "journalMode");
        C35645f0.m144276p(queryExecutor, "queryExecutor");
        C35645f0.m144276p(transactionExecutor, "transactionExecutor");
        C35645f0.m144276p(typeConverters, "typeConverters");
        C35645f0.m144276p(autoMigrationSpecs, "autoMigrationSpecs");
    }
}
