package androidx.room.util;

import android.database.SQLException;
import androidx.annotation.RestrictTo;
import androidx.room.InvalidationTracker;
import androidx.room.PooledConnection;
import androidx.room.RoomDatabase;
import androidx.room.Transactor;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import h50.InterfaceC33546d;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35378g0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import n50.C37877a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1863#2,2:169\n*S KotlinDebug\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n106#1:169,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class DBUtil__DBUtilKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2", m135786f = "DBUtil.kt", m135787i = {0, 0, 1, 1, 2, 3}, m135788l = {56, 57, 59, 60, 65}, m135789m = "invokeSuspend", m135790n = {"transactor", "type", "transactor", "type", "transactor", "result"}, m135791s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    /* renamed from: androidx.room.util.DBUtil__DBUtilKt$internalPerform$2 */
    public static final class C20642<R> extends SuspendLambda implements InterfaceC39214p<Transactor, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39214p<PooledConnection, InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        final /* synthetic */ RoomDatabase $this_internalPerform;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Override // q50.InterfaceC39214p
        public final Object invoke(Transactor transactor, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C20642) create(transactor, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C20642(boolean z11, boolean z12, RoomDatabase roomDatabase, InterfaceC39214p<? super PooledConnection, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C20642> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$inTransaction = z11;
            this.$isReadOnly = z12;
            this.$this_internalPerform = roomDatabase;
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            C20642 c20642 = new C20642(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, this.$block, interfaceC35446e);
            c20642.L$0 = obj;
            return c20642;
        }

        public final Object invokeSuspend$$forInline(Object obj) throws Throwable {
            Transactor transactor = (Transactor) this.L$0;
            if (!this.$inTransaction) {
                return this.$block.invoke(transactor, this);
            }
            boolean z11 = this.$isReadOnly;
            Transactor.SQLiteTransactionType sQLiteTransactionType = z11 ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
            if (!z11) {
                C35639c0.m144234e(0);
                Object objInTransaction = transactor.inTransaction(this);
                C35639c0.m144234e(1);
                if (!((Boolean) objInTransaction).booleanValue()) {
                    InvalidationTracker invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
                    C35639c0.m144234e(0);
                    invalidationTracker.sync$room_runtime_release(this);
                    C35639c0.m144234e(1);
                }
            }
            DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$1 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, null);
            C35639c0.m144234e(0);
            Object objWithTransaction = transactor.withTransaction(sQLiteTransactionType, dBUtil__DBUtilKt$internalPerform$2$result$1, this);
            C35639c0.m144234e(1);
            if (!this.$isReadOnly) {
                C35639c0.m144234e(0);
                Object objInTransaction2 = transactor.inTransaction(this);
                C35639c0.m144234e(1);
                if (!((Boolean) objInTransaction2).booleanValue()) {
                    this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                }
            }
            return objWithTransaction;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
        
            if (r9.sync$room_runtime_release(r8) == r0) goto L51;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a9 A[PHI: r1 r9
  0x00a9: PHI (r1v11 androidx.room.Transactor) = (r1v8 androidx.room.Transactor), (r1v18 androidx.room.Transactor) binds: [B:36:0x00a6, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r9v13 java.lang.Object) = (r9v12 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a6, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00cc A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Transactor.SQLiteTransactionType sQLiteTransactionType;
            Transactor transactor;
            Transactor transactor2;
            Transactor.SQLiteTransactionType sQLiteTransactionType2;
            Object obj2;
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    C35328a1.m140697n(obj);
                                    return obj;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj2 = this.L$0;
                            C35328a1.m140697n(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                            }
                            return obj2;
                        }
                        transactor = (Transactor) this.L$0;
                        C35328a1.m140697n(obj);
                        if (this.$isReadOnly) {
                            this.L$0 = obj;
                            this.label = 4;
                            Object objInTransaction = transactor.inTransaction(this);
                            if (objInTransaction != objM143544l) {
                                obj2 = obj;
                                obj = objInTransaction;
                                if (!((Boolean) obj).booleanValue()) {
                                }
                                return obj2;
                            }
                            return objM143544l;
                        }
                        return obj;
                    }
                    sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
                    transactor2 = (Transactor) this.L$0;
                    C35328a1.m140697n(obj);
                    Transactor transactor3 = transactor2;
                    sQLiteTransactionType = sQLiteTransactionType2;
                    transactor = transactor3;
                    DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$1 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, null);
                    this.L$0 = transactor;
                    this.L$1 = null;
                    this.label = 3;
                    obj = transactor.withTransaction(sQLiteTransactionType, dBUtil__DBUtilKt$internalPerform$2$result$1, this);
                    if (obj != objM143544l) {
                        if (this.$isReadOnly) {
                        }
                    }
                    return objM143544l;
                }
                sQLiteTransactionType2 = (Transactor.SQLiteTransactionType) this.L$1;
                transactor2 = (Transactor) this.L$0;
                C35328a1.m140697n(obj);
            } else {
                C35328a1.m140697n(obj);
                Transactor transactor4 = (Transactor) this.L$0;
                if (this.$inTransaction) {
                    boolean z11 = this.$isReadOnly;
                    if (z11) {
                        sQLiteTransactionType = Transactor.SQLiteTransactionType.DEFERRED;
                    } else {
                        sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
                    }
                    if (!z11) {
                        this.L$0 = transactor4;
                        this.L$1 = sQLiteTransactionType;
                        this.label = 1;
                        Object objInTransaction2 = transactor4.inTransaction(this);
                        if (objInTransaction2 != objM143544l) {
                            Transactor.SQLiteTransactionType sQLiteTransactionType3 = sQLiteTransactionType;
                            transactor2 = transactor4;
                            obj = objInTransaction2;
                            sQLiteTransactionType2 = sQLiteTransactionType3;
                        }
                    } else {
                        transactor = transactor4;
                        DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$12 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, null);
                        this.L$0 = transactor;
                        this.L$1 = null;
                        this.label = 3;
                        obj = transactor.withTransaction(sQLiteTransactionType, dBUtil__DBUtilKt$internalPerform$2$result$12, this);
                        if (obj != objM143544l) {
                        }
                    }
                } else {
                    InterfaceC39214p<PooledConnection, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
                    this.label = 5;
                    Object objInvoke = interfaceC39214p.invoke(transactor4, this);
                    if (objInvoke != objM143544l) {
                        return objInvoke;
                    }
                }
                return objM143544l;
            }
            if (!((Boolean) obj).booleanValue()) {
                InvalidationTracker invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
                this.L$0 = transactor2;
                this.L$1 = sQLiteTransactionType2;
                this.label = 2;
            }
            Transactor transactor32 = transactor2;
            sQLiteTransactionType = sQLiteTransactionType2;
            transactor = transactor32;
            DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$122 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, null);
            this.L$0 = transactor;
            this.L$1 = null;
            this.label = 3;
            obj = transactor.withTransaction(sQLiteTransactionType, dBUtil__DBUtilKt$internalPerform$2$result$122, this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final void dropFtsSyncTriggers(@NotNull SQLiteConnection connection) {
        C35645f0.m144276p(connection, "connection");
        List listM142515j = C35378g0.m142515j();
        SQLiteStatement sQLiteStatementPrepare = connection.prepare("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (sQLiteStatementPrepare.step()) {
            try {
                listM142515j.add(sQLiteStatementPrepare.getText(0));
            } finally {
            }
        }
        C35487h2 c35487h2 = C35487h2.f133515a;
        C37877a.m155862c(sQLiteStatementPrepare, null);
        for (String str : C35378g0.m142507b(listM142515j)) {
            if (C36670g0.m149884J2(str, "room_fts_content_sync_", false, 2, null)) {
                SQLite.execSQL(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final void foreignKeyCheck(@NotNull SQLiteConnection db2, @NotNull String tableName) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(tableName, "tableName");
        SQLiteStatement sQLiteStatementPrepare = db2.prepare("PRAGMA foreign_key_check(`" + tableName + "`)");
        try {
            if (sQLiteStatementPrepare.step()) {
                throw new SQLException(processForeignKeyCheckFailure$DBUtil__DBUtilKt(sQLiteStatementPrepare));
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C37877a.m155862c(sQLiteStatementPrepare, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C37877a.m155862c(sQLiteStatementPrepare, th2);
                throw th3;
            }
        }
    }

    @Nullable
    public static final <R> Object internalPerform(@NotNull RoomDatabase roomDatabase, boolean z11, boolean z12, @NotNull InterfaceC39214p<? super PooledConnection, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return roomDatabase.useConnection$room_runtime_release(z11, new C20642(z12, z11, roomDatabase, interfaceC39214p, null), interfaceC35446e);
    }

    private static final <R> Object internalPerform$$forInline(RoomDatabase roomDatabase, boolean z11, boolean z12, InterfaceC39214p<? super PooledConnection, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super R> interfaceC35446e) {
        C20642 c20642 = new C20642(z12, z11, roomDatabase, interfaceC39214p, null);
        C35639c0.m144234e(0);
        Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(z11, c20642, interfaceC35446e);
        C35639c0.m144234e(1);
        return objUseConnection$room_runtime_release;
    }

    private static final String processForeignKeyCheckFailure$DBUtil__DBUtilKt(SQLiteStatement sQLiteStatement) {
        StringBuilder sb2 = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = 0;
        do {
            if (i11 == 0) {
                sb2.append("Foreign key violation(s) detected in '");
                sb2.append(sQLiteStatement.getText(0));
                sb2.append("'.\n");
            }
            String text = sQLiteStatement.getText(3);
            if (!linkedHashMap.containsKey(text)) {
                linkedHashMap.put(text, sQLiteStatement.getText(2));
            }
            i11++;
        } while (sQLiteStatement.step());
        sb2.append("Number of different violations discovered: ");
        sb2.append(linkedHashMap.keySet().size());
        sb2.append("\n");
        sb2.append("Number of rows in violation: ");
        sb2.append(i11);
        sb2.append("\n");
        sb2.append("Violation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb2.append("\tParent Table = ");
            sb2.append(str2);
            sb2.append(", Foreign Key Constraint Index = ");
            sb2.append(str);
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
