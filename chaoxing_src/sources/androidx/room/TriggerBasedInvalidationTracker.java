package androidx.room;

import androidx.room.concurrent.CloseBarrier;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import anet.channel.request.Request;
import com.chaoxing.mobile.resource.ResourceAdapter;
import h50.C33543a;
import h50.InterfaceC33546d;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35391k1;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37105n0;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 CloseBarrier.kt\nandroidx/room/concurrent/CloseBarrierKt\n*L\n1#1,604:1\n216#2,2:605\n13402#3:607\n13403#3:609\n12597#3,2:621\n1#4:608\n37#5:610\n36#5,3:611\n99#6,7:614\n99#6,5:623\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker\n*L\n185#1:605,2\n283#1:607\n283#1:609\n369#1:621,2\n287#1:610\n287#1:611,3\n299#1:614,7\n402#1:623,5\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TriggerBasedInvalidationTracker {

    @NotNull
    private static final String CREATE_TRACKING_TABLE_SQL = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";

    @NotNull
    private static final String DROP_TRACKING_TABLE_SQL = "DROP TABLE IF EXISTS room_table_modification_log";

    @NotNull
    private static final String INVALIDATED_COLUMN_NAME = "invalidated";

    @NotNull
    private static final String RESET_UPDATED_TABLES_SQL = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";

    @NotNull
    private static final String SELECT_UPDATED_TABLES_SQL = "SELECT * FROM room_table_modification_log WHERE invalidated = 1";

    @NotNull
    private static final String TABLE_ID_COLUMN_NAME = "table_id";

    @NotNull
    private static final String UPDATE_TABLE_NAME = "room_table_modification_log";

    @NotNull
    private final RoomDatabase database;

    @NotNull
    private final ObservedTableStates observedTableStates;

    @NotNull
    private final ObservedTableVersions observedTableVersions;

    @NotNull
    private InterfaceC39199a<Boolean> onAllowRefresh;

    @NotNull
    private final InterfaceC39210l<Set<Integer>, C35487h2> onInvalidatedTablesIds;

    @NotNull
    private final AtomicBoolean pendingRefresh;

    @NotNull
    private final Map<String, String> shadowTablesMap;

    @NotNull
    private final Map<String, Integer> tableIdLookup;

    @NotNull
    private final String[] tablesNames;
    private final boolean useTempTable;

    @NotNull
    private final Map<String, Set<String>> viewTables;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String[] TRIGGERS = {"INSERT", "UPDATE", Request.Method.DELETE};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getTriggerName(String str, String str2) {
            return "room_table_modification_trigger_" + str + '_' + str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker", m135786f = "InvalidationTracker.kt", m135787i = {0, 1}, m135788l = {440, ResourceAdapter.f76802y}, m135789m = "checkInvalidatedTables", m135790n = {"connection", "invalidatedTableIds"}, m135791s = {"L$0", "L$0"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$checkInvalidatedTables$1 */
    public static final class C19521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19521(InterfaceC35446e<? super C19521> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.checkInvalidatedTables(null, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker", m135786f = "InvalidationTracker.kt", m135787i = {0, 0}, m135788l = {412}, m135789m = "notifyInvalidation", m135790n = {"this", "$this$ifNotClosed$iv"}, m135791s = {"L$0", "L$1"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$1 */
    public static final class C19551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19551(InterfaceC35446e<? super C19551> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.notifyInvalidation(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker", m135786f = "InvalidationTracker.kt", m135787i = {0, 0, 0, 1, 1, 1, 1}, m135788l = {323, 328}, m135789m = "startTrackingTable", m135790n = {"this", "connection", "tableId", "this", "connection", "tableName", "tableId"}, m135791s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$startTrackingTable$1 */
    public static final class C19571 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C19571(InterfaceC35446e<? super C19571> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.startTrackingTable(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker", m135786f = "InvalidationTracker.kt", m135787i = {0, 0}, m135788l = {342}, m135789m = "stopTrackingTable", m135790n = {"connection", "tableName"}, m135791s = {"L$0", "L$1"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$stopTrackingTable$1 */
    public static final class C19581 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19581(InterfaceC35446e<? super C19581> interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TriggerBasedInvalidationTracker.this.stopTrackingTable(null, 0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onAllowRefresh$lambda$0() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriggerBasedInvalidationTracker(@NotNull RoomDatabase database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, ? extends Set<String>> viewTables, @NotNull String[] tableNames, boolean z11, @NotNull InterfaceC39210l<? super Set<Integer>, C35487h2> onInvalidatedTablesIds) {
        String lowerCase;
        C35645f0.m144276p(database, "database");
        C35645f0.m144276p(shadowTablesMap, "shadowTablesMap");
        C35645f0.m144276p(viewTables, "viewTables");
        C35645f0.m144276p(tableNames, "tableNames");
        C35645f0.m144276p(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.useTempTable = z11;
        this.onInvalidatedTablesIds = onInvalidatedTablesIds;
        this.pendingRefresh = new AtomicBoolean(false);
        this.onAllowRefresh = new InterfaceC39199a() { // from class: androidx.room.j0
            @Override // q50.InterfaceC39199a
            public final Object invoke() {
                return Boolean.valueOf(TriggerBasedInvalidationTracker.onAllowRefresh$lambda$0());
            }
        };
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str = tableNames[i11];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            C35645f0.m144275o(lowerCase2, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i11));
            String str2 = this.shadowTablesMap.get(tableNames[i11]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i11] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            C35645f0.m144275o(lowerCase3, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                C35645f0.m144275o(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, C35391k1.m142618K(map, lowerCase3));
            }
        }
        this.observedTableStates = new ObservedTableStates(this.tablesNames.length);
        this.observedTableVersions = new ObservedTableVersions(this.tablesNames.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkInvalidatedTables(PooledConnection pooledConnection, InterfaceC35446e<? super Set<Integer>> interfaceC35446e) throws Throwable {
        C19521 c19521;
        if (interfaceC35446e instanceof C19521) {
            c19521 = (C19521) interfaceC35446e;
            int i11 = c19521.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19521.label = i11 - Integer.MIN_VALUE;
            } else {
                c19521 = new C19521(interfaceC35446e);
            }
        }
        Object objUsePrepared = c19521.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19521.label;
        if (i12 == 0) {
            C35328a1.m140697n(objUsePrepared);
            InterfaceC39210l interfaceC39210l = new InterfaceC39210l() { // from class: androidx.room.g0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return TriggerBasedInvalidationTracker.checkInvalidatedTables$lambda$14((SQLiteStatement) obj);
                }
            };
            c19521.L$0 = pooledConnection;
            c19521.label = 1;
            objUsePrepared = pooledConnection.usePrepared(SELECT_UPDATED_TABLES_SQL, interfaceC39210l, c19521);
            if (objUsePrepared != objM143544l) {
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) c19521.L$0;
            C35328a1.m140697n(objUsePrepared);
            return set;
        }
        pooledConnection = (PooledConnection) c19521.L$0;
        C35328a1.m140697n(objUsePrepared);
        Set set2 = (Set) objUsePrepared;
        if (!set2.isEmpty()) {
            c19521.L$0 = set2;
            c19521.label = 2;
            if (TransactorKt.execSQL(pooledConnection, RESET_UPDATED_TABLES_SQL, c19521) == objM143544l) {
                return objM143544l;
            }
        }
        return set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set checkInvalidatedTables$lambda$14(SQLiteStatement statement) {
        C35645f0.m144276p(statement, "statement");
        Set setM143429d = C35421u1.m143429d();
        while (statement.step()) {
            setM143429d.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return C35421u1.m143426a(setM143429d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object notifyInvalidation(InterfaceC35446e<? super Set<Integer>> interfaceC35446e) throws Throwable {
        C19551 c19551;
        CloseBarrier closeBarrier;
        Throwable th2;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
        if (interfaceC35446e instanceof C19551) {
            c19551 = (C19551) interfaceC35446e;
            int i11 = c19551.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c19551.label = i11 - Integer.MIN_VALUE;
            } else {
                c19551 = new C19551(interfaceC35446e);
            }
        }
        Object obj = c19551.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c19551.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            CloseBarrier closeBarrier$room_runtime_release = this.database.getCloseBarrier$room_runtime_release();
            if (!closeBarrier$room_runtime_release.block$room_runtime_release()) {
                return C35424v1.m143436k();
            }
            try {
                if (!this.pendingRefresh.compareAndSet(true, false)) {
                    Set setM143436k = C35424v1.m143436k();
                    closeBarrier$room_runtime_release.unblock$room_runtime_release();
                    return setM143436k;
                }
                if (!this.onAllowRefresh.invoke().booleanValue()) {
                    Set setM143436k2 = C35424v1.m143436k();
                    closeBarrier$room_runtime_release.unblock$room_runtime_release();
                    return setM143436k2;
                }
                RoomDatabase roomDatabase = this.database;
                C1956xcf25c6f6 c1956xcf25c6f6 = new C1956xcf25c6f6(this, null);
                c19551.L$0 = this;
                c19551.L$1 = closeBarrier$room_runtime_release;
                c19551.label = 1;
                Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(false, c1956xcf25c6f6, c19551);
                if (objUseConnection$room_runtime_release == objM143544l) {
                    return objM143544l;
                }
                closeBarrier = closeBarrier$room_runtime_release;
                obj = objUseConnection$room_runtime_release;
                triggerBasedInvalidationTracker = this;
            } catch (Throwable th3) {
                closeBarrier = closeBarrier$room_runtime_release;
                th2 = th3;
                closeBarrier.unblock$room_runtime_release();
                throw th2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeBarrier = (CloseBarrier) c19551.L$1;
            triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) c19551.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (Throwable th4) {
                th2 = th4;
                closeBarrier.unblock$room_runtime_release();
                throw th2;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            triggerBasedInvalidationTracker.observedTableVersions.increment(set);
            triggerBasedInvalidationTracker.onInvalidatedTablesIds.invoke(set);
        }
        closeBarrier.unblock$room_runtime_release();
        return set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object refreshInvalidation$room_runtime_release$default(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, String[] strArr, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, InterfaceC35446e interfaceC35446e, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39199a = new InterfaceC39199a() { // from class: androidx.room.e0
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 4) != 0) {
            interfaceC39199a2 = new InterfaceC39199a() { // from class: androidx.room.f0
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return C35487h2.f133515a;
                }
            };
        }
        return triggerBasedInvalidationTracker.refreshInvalidation$room_runtime_release(strArr, interfaceC39199a, interfaceC39199a2, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshInvalidationAsync$room_runtime_release$default(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC39199a interfaceC39199a, InterfaceC39199a interfaceC39199a2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC39199a = new InterfaceC39199a() { // from class: androidx.room.h0
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return C35487h2.f133515a;
                }
            };
        }
        if ((i11 & 2) != 0) {
            interfaceC39199a2 = new InterfaceC39199a() { // from class: androidx.room.i0
                @Override // q50.InterfaceC39199a
                public final Object invoke() {
                    return C35487h2.f133515a;
                }
            };
        }
        triggerBasedInvalidationTracker.refreshInvalidationAsync$room_runtime_release(interfaceC39199a, interfaceC39199a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x010a, code lost:
    
        if (androidx.room.TransactorKt.execSQL(r11, r3, r4) == r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x010a -> B:29:0x010d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startTrackingTable(PooledConnection pooledConnection, int i11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C19571 c19571;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
        String[] strArr;
        PooledConnection pooledConnection2;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker2;
        int length;
        int i12;
        String str;
        int i13;
        PooledConnection pooledConnection3 = pooledConnection;
        int i14 = i11;
        if (interfaceC35446e instanceof C19571) {
            c19571 = (C19571) interfaceC35446e;
            int i15 = c19571.label;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c19571.label = i15 - Integer.MIN_VALUE;
            } else {
                c19571 = new C19571(interfaceC35446e);
            }
        }
        Object obj = c19571.result;
        Object objM143544l = C35460b.m143544l();
        int i16 = c19571.label;
        if (i16 == 0) {
            C35328a1.m140697n(obj);
            String str2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i14 + ", 0)";
            c19571.L$0 = this;
            c19571.L$1 = pooledConnection3;
            c19571.I$0 = i14;
            c19571.label = 1;
            if (TransactorKt.execSQL(pooledConnection3, str2, c19571) != objM143544l) {
                triggerBasedInvalidationTracker = this;
            }
            return objM143544l;
        }
        if (i16 == 1) {
            int i17 = c19571.I$0;
            PooledConnection pooledConnection4 = (PooledConnection) c19571.L$1;
            triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) c19571.L$0;
            C35328a1.m140697n(obj);
            i14 = i17;
            pooledConnection3 = pooledConnection4;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = c19571.I$2;
            i13 = c19571.I$1;
            i12 = c19571.I$0;
            strArr = (String[]) c19571.L$3;
            str = (String) c19571.L$2;
            pooledConnection2 = (PooledConnection) c19571.L$1;
            triggerBasedInvalidationTracker2 = (TriggerBasedInvalidationTracker) c19571.L$0;
            C35328a1.m140697n(obj);
            i13++;
            if (i13 < length) {
                return C35487h2.f133515a;
            }
            String str3 = strArr[i13];
            String str4 = triggerBasedInvalidationTracker2.useTempTable ? "TEMP" : "";
            String str5 = "CREATE " + str4 + " TRIGGER IF NOT EXISTS `" + Companion.getTriggerName(str, str3) + "` AFTER " + str3 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i12 + " AND invalidated = 0; END";
            c19571.L$0 = triggerBasedInvalidationTracker2;
            c19571.L$1 = pooledConnection2;
            c19571.L$2 = str;
            c19571.L$3 = strArr;
            c19571.I$0 = i12;
            c19571.I$1 = i13;
            c19571.I$2 = length;
            c19571.label = 2;
        }
        String str6 = triggerBasedInvalidationTracker.tablesNames[i14];
        strArr = TRIGGERS;
        pooledConnection2 = pooledConnection3;
        triggerBasedInvalidationTracker2 = triggerBasedInvalidationTracker;
        length = strArr.length;
        i12 = i14;
        str = str6;
        i13 = 0;
        if (i13 < length) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0087 -> B:20:0x0089). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stopTrackingTable(PooledConnection pooledConnection, int i11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C19581 c19581;
        int i12;
        PooledConnection pooledConnection2;
        int length;
        String[] strArr;
        String str;
        if (interfaceC35446e instanceof C19581) {
            c19581 = (C19581) interfaceC35446e;
            int i13 = c19581.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c19581.label = i13 - Integer.MIN_VALUE;
            } else {
                c19581 = new C19581(interfaceC35446e);
            }
        }
        Object obj = c19581.result;
        Object objM143544l = C35460b.m143544l();
        int i14 = c19581.label;
        if (i14 == 0) {
            C35328a1.m140697n(obj);
            String str2 = this.tablesNames[i11];
            String[] strArr2 = TRIGGERS;
            i12 = 0;
            pooledConnection2 = pooledConnection;
            length = strArr2.length;
            strArr = strArr2;
            str = str2;
            if (i12 < length) {
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = c19581.I$1;
            int i15 = c19581.I$0;
            strArr = (String[]) c19581.L$2;
            String str3 = (String) c19581.L$1;
            PooledConnection pooledConnection3 = (PooledConnection) c19581.L$0;
            C35328a1.m140697n(obj);
            str = str3;
            i12 = i15 + 1;
            pooledConnection2 = pooledConnection3;
            if (i12 < length) {
                String str4 = "DROP TRIGGER IF EXISTS `" + Companion.getTriggerName(str, strArr[i12]) + '`';
                c19581.L$0 = pooledConnection2;
                c19581.L$1 = str;
                c19581.L$2 = strArr;
                c19581.I$0 = i12;
                c19581.I$1 = length;
                c19581.label = 1;
                if (TransactorKt.execSQL(pooledConnection2, str4, c19581) == objM143544l) {
                    return objM143544l;
                }
                pooledConnection3 = pooledConnection2;
                i15 = i12;
                i12 = i15 + 1;
                pooledConnection2 = pooledConnection3;
                if (i12 < length) {
                    return C35487h2.f133515a;
                }
            }
        }
    }

    public final void configureConnection(@NotNull SQLiteConnection connection) {
        C35645f0.m144276p(connection, "connection");
        SQLiteStatement sQLiteStatementPrepare = connection.prepare("PRAGMA query_only");
        try {
            sQLiteStatementPrepare.step();
            boolean z11 = sQLiteStatementPrepare.getBoolean(0);
            C37877a.m155862c(sQLiteStatementPrepare, null);
            if (z11) {
                return;
            }
            SQLite.execSQL(connection, "PRAGMA temp_store = MEMORY");
            SQLite.execSQL(connection, "PRAGMA recursive_triggers = 1");
            SQLite.execSQL(connection, DROP_TRACKING_TABLE_SQL);
            if (this.useTempTable) {
                SQLite.execSQL(connection, CREATE_TRACKING_TABLE_SQL);
            } else {
                SQLite.execSQL(connection, C36670g0.m149948z2(CREATE_TRACKING_TABLE_SQL, "TEMP", "", false, 4, null));
            }
            this.observedTableStates.forceNeedSync$room_runtime_release();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C37877a.m155862c(sQLiteStatementPrepare, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final InterfaceC36951e<Set<String>> createFlow$room_runtime_release(@NotNull String[] resolvedTableNames, @NotNull int[] tableIds, boolean z11) {
        C35645f0.m144276p(resolvedTableNames, "resolvedTableNames");
        C35645f0.m144276p(tableIds, "tableIds");
        return C36953g.m152099J0(new TriggerBasedInvalidationTracker$createFlow$1(this, tableIds, z11, resolvedTableNames, null));
    }

    @NotNull
    public final InterfaceC39199a<Boolean> getOnAllowRefresh$room_runtime_release() {
        return this.onAllowRefresh;
    }

    public final boolean onObserverAdded$room_runtime_release(@NotNull int[] tableIds) {
        C35645f0.m144276p(tableIds, "tableIds");
        return this.observedTableStates.onObserverAdded$room_runtime_release(tableIds);
    }

    public final boolean onObserverRemoved$room_runtime_release(@NotNull int[] tableIds) {
        C35645f0.m144276p(tableIds, "tableIds");
        return this.observedTableStates.onObserverRemoved$room_runtime_release(tableIds);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshInvalidation$room_runtime_release(@NotNull String[] strArr, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a, @NotNull InterfaceC39199a<C35487h2> interfaceC39199a2, @NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) throws Throwable {
        TriggerBasedInvalidationTracker$refreshInvalidation$1 triggerBasedInvalidationTracker$refreshInvalidation$1;
        int[] iArrComponent2;
        if (interfaceC35446e instanceof TriggerBasedInvalidationTracker$refreshInvalidation$1) {
            triggerBasedInvalidationTracker$refreshInvalidation$1 = (TriggerBasedInvalidationTracker$refreshInvalidation$1) interfaceC35446e;
            int i11 = triggerBasedInvalidationTracker$refreshInvalidation$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$refreshInvalidation$1.label = i11 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$refreshInvalidation$1 = new TriggerBasedInvalidationTracker$refreshInvalidation$1(this, interfaceC35446e);
            }
        }
        Object objNotifyInvalidation = triggerBasedInvalidationTracker$refreshInvalidation$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = triggerBasedInvalidationTracker$refreshInvalidation$1.label;
        boolean z11 = true;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(objNotifyInvalidation);
                iArrComponent2 = validateTableNames$room_runtime_release(strArr).component2();
                interfaceC39199a.invoke();
                triggerBasedInvalidationTracker$refreshInvalidation$1.L$0 = interfaceC39199a2;
                triggerBasedInvalidationTracker$refreshInvalidation$1.L$1 = iArrComponent2;
                triggerBasedInvalidationTracker$refreshInvalidation$1.label = 1;
                objNotifyInvalidation = notifyInvalidation(triggerBasedInvalidationTracker$refreshInvalidation$1);
                if (objNotifyInvalidation == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iArrComponent2 = (int[]) triggerBasedInvalidationTracker$refreshInvalidation$1.L$1;
                interfaceC39199a2 = (InterfaceC39199a) triggerBasedInvalidationTracker$refreshInvalidation$1.L$0;
                C35328a1.m140697n(objNotifyInvalidation);
            }
            Set set = (Set) objNotifyInvalidation;
            if (!(iArrComponent2.length == 0)) {
                for (int i13 : iArrComponent2) {
                    if (set.contains(C33543a.m135782f(i13))) {
                        break;
                    }
                }
                z11 = false;
            } else if (set.isEmpty()) {
                z11 = false;
            }
            return C33543a.m135777a(z11);
        } finally {
            interfaceC39199a2.invoke();
        }
    }

    public final void refreshInvalidationAsync$room_runtime_release(@NotNull InterfaceC39199a<C35487h2> onRefreshScheduled, @NotNull InterfaceC39199a<C35487h2> onRefreshCompleted) {
        C35645f0.m144276p(onRefreshScheduled, "onRefreshScheduled");
        C35645f0.m144276p(onRefreshCompleted, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            C37084j.m152652f(this.database.getCoroutineScope(), new C37105n0("Room Invalidation Tracker Refresh"), null, new TriggerBasedInvalidationTracker$refreshInvalidationAsync$3(this, onRefreshCompleted, null), 2, null);
        }
    }

    public final void resetSync$room_runtime_release() {
        this.observedTableStates.resetTriggerState$room_runtime_release();
    }

    public final void setOnAllowRefresh$room_runtime_release(@NotNull InterfaceC39199a<Boolean> interfaceC39199a) {
        C35645f0.m144276p(interfaceC39199a, "<set-?>");
        this.onAllowRefresh = interfaceC39199a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncTriggers$room_runtime_release(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        TriggerBasedInvalidationTracker$syncTriggers$1 triggerBasedInvalidationTracker$syncTriggers$1;
        CloseBarrier closeBarrier;
        Throwable th2;
        if (interfaceC35446e instanceof TriggerBasedInvalidationTracker$syncTriggers$1) {
            triggerBasedInvalidationTracker$syncTriggers$1 = (TriggerBasedInvalidationTracker$syncTriggers$1) interfaceC35446e;
            int i11 = triggerBasedInvalidationTracker$syncTriggers$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$syncTriggers$1.label = i11 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$syncTriggers$1 = new TriggerBasedInvalidationTracker$syncTriggers$1(this, interfaceC35446e);
            }
        }
        Object obj = triggerBasedInvalidationTracker$syncTriggers$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = triggerBasedInvalidationTracker$syncTriggers$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            CloseBarrier closeBarrier$room_runtime_release = this.database.getCloseBarrier$room_runtime_release();
            if (closeBarrier$room_runtime_release.block$room_runtime_release()) {
                try {
                    RoomDatabase roomDatabase = this.database;
                    TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this, null);
                    triggerBasedInvalidationTracker$syncTriggers$1.L$0 = closeBarrier$room_runtime_release;
                    triggerBasedInvalidationTracker$syncTriggers$1.label = 1;
                    if (roomDatabase.useConnection$room_runtime_release(false, triggerBasedInvalidationTracker$syncTriggers$2$1, triggerBasedInvalidationTracker$syncTriggers$1) == objM143544l) {
                        return objM143544l;
                    }
                    closeBarrier = closeBarrier$room_runtime_release;
                    closeBarrier.unblock$room_runtime_release();
                } catch (Throwable th3) {
                    closeBarrier = closeBarrier$room_runtime_release;
                    th2 = th3;
                    closeBarrier.unblock$room_runtime_release();
                    throw th2;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeBarrier = (CloseBarrier) triggerBasedInvalidationTracker$syncTriggers$1.L$0;
            try {
                C35328a1.m140697n(obj);
                closeBarrier.unblock$room_runtime_release();
            } catch (Throwable th4) {
                th2 = th4;
                closeBarrier.unblock$room_runtime_release();
                throw th2;
            }
        }
        return C35487h2.f133515a;
    }

    @NotNull
    public final Pair<String[], int[]> validateTableNames$room_runtime_release(@NotNull String[] names) {
        C35645f0.m144276p(names, "names");
        String[] strArrResolveViews = resolveViews(names);
        int length = strArrResolveViews.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str = strArrResolveViews[i11];
            Map<String, Integer> map = this.tableIdLookup;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i11] = num.intValue();
        }
        return C35632j1.m144207a(strArrResolveViews, iArr);
    }

    private final String[] resolveViews(String[] strArr) {
        Set setM143429d = C35421u1.m143429d();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            C35645f0.m144275o(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setM143429d.addAll(set);
            } else {
                setM143429d.add(str);
            }
        }
        return (String[]) C35421u1.m143426a(setM143429d).toArray(new String[0]);
    }
}
