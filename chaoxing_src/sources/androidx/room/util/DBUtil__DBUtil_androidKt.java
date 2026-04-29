package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.TransactionElement;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.driver.SupportSQLiteConnection;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import androidx.sqlite.p020db.SupportSQLiteQuery;
import h50.InterfaceC33546d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.C32365n;
import p559ez.C32920e;
import p732l3.C37313d;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n108#1,2:247\n111#1:251\n48#2:249\n67#2:250\n1#3:252\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n52#1:247,2\n52#1:251\n53#1:249\n53#1:250\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class DBUtil__DBUtil_androidKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,246:1\n48#2:247\n67#2:248\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1\n*L\n74#1:247\n74#1:248\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {C32365n.f125065l}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1 */
    public static final class C20701<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39210l<SQLiteConnection, R> $block;
        final /* synthetic */ RoomDatabase $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C20701(RoomDatabase roomDatabase, boolean z11, boolean z12, InterfaceC39210l<? super SQLiteConnection, ? extends R> interfaceC39210l, InterfaceC35446e<? super C20701> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$db = roomDatabase;
            this.$inTransaction = z11;
            this.$isReadOnly = z12;
            this.$block = interfaceC39210l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C20701(this.$db, this.$inTransaction, this.$isReadOnly, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C20701) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z11;
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            if ((!this.$db.inCompatibilityMode$room_runtime_release() || !this.$db.inTransaction()) && this.$inTransaction) {
                z11 = true;
            } else {
                z11 = false;
            }
            RoomDatabase roomDatabase = this.$db;
            boolean z12 = this.$isReadOnly;
            C2065x852501c0 c2065x852501c0 = new C2065x852501c0(z11, z12, roomDatabase, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(z12, c2065x852501c0, this);
            if (objUseConnection$room_runtime_release == objM143544l) {
                return objM143544l;
            }
            return objUseConnection$room_runtime_release;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,246:1\n48#2:247\n67#2:248\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n91#1:247\n91#1:248\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {C32365n.f125065l}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2 */
    public static final class C20712<R> extends SuspendLambda implements InterfaceC39210l<InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $db;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C20712(RoomDatabase roomDatabase, InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super C20712> interfaceC35446e) {
            super(1, interfaceC35446e);
            this.$db = roomDatabase;
            this.$block = interfaceC39210l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(InterfaceC35446e<?> interfaceC35446e) {
            return new C20712(this.$db, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39210l
        public final Object invoke(InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C20712) create(interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            RoomDatabase roomDatabase = this.$db;
            C2066xfea5cf01 c2066xfea5cf01 = new C2066xfea5cf01(true, false, roomDatabase, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(false, c2066xfea5cf01, this);
            if (objUseConnection$room_runtime_release == objM143544l) {
                return objM143544l;
            }
            return objUseConnection$room_runtime_release;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$3\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,246:1\n48#2:247\n67#2:248\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$3\n*L\n95#1:247\n95#1:248\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$3", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {C32365n.f125065l}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$3 */
    public static final class C20723<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
        final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $db;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C20723(RoomDatabase roomDatabase, InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super C20723> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$db = roomDatabase;
            this.$block = interfaceC39210l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C20723(this.$db, this.$block, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
            return ((C20723) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            RoomDatabase roomDatabase = this.$db;
            C2067x60b0420 c2067x60b0420 = new C2067x60b0420(true, false, roomDatabase, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(false, c2067x60b0420, this);
            if (objUseConnection$room_runtime_release == objM143544l) {
                return objM143544l;
            }
            return objUseConnection$room_runtime_release;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt", m135786f = "DBUtil.android.kt", m135787i = {1, 1, 1, 1}, m135788l = {C37313d.f137844j, C32365n.f125067n, C32365n.f125067n}, m135789m = "performSuspending", m135790n = {"db", C32920e.f126849e, "isReadOnly", "inTransaction"}, m135791s = {"L$0", "L$1", "Z$0", "Z$1"})
    /* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1 */
    public static final class C20731<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DBUtil.performSuspending(null, false, false, null, this);
        }

        public C20731(InterfaceC35446e<? super C20731> interfaceC35446e) {
            super(interfaceC35446e);
        }
    }

    @InterfaceC35700o(message = "This is only used in the generated code and shouldn't be called directly.")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final Cursor query(@NotNull RoomDatabase db2, @NotNull SupportSQLiteQuery sqLiteQuery, boolean z11) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(sqLiteQuery, "sqLiteQuery");
        return DBUtil.query(db2, sqLiteQuery, z11, null);
    }

    @InterfaceC35700o(message = "Use constructor", replaceWith = @InterfaceC36765z0(expression = "CancellationSignal()", imports = {"android.os.CancellationSignal"}))
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final CancellationSignal createCancellationSignal() {
        return new CancellationSignal();
    }

    @InterfaceC35700o(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final void dropFtsSyncTriggers(@NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        DBUtil.dropFtsSyncTriggers(new SupportSQLiteConnection(db2));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final void foreignKeyCheck(@NotNull SupportSQLiteDatabase db2, @NotNull String tableName) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(tableName, "tableName");
        DBUtil.foreignKeyCheck(new SupportSQLiteConnection(db2), tableName);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <R> R performBlocking(@NotNull RoomDatabase db2, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends R> block) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(block, "block");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        return (R) RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new C20701(db2, z12, z11, block, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object performSuspending(@NotNull RoomDatabase roomDatabase, boolean z11, boolean z12, @NotNull InterfaceC39210l<? super SQLiteConnection, ? extends R> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        C20731 c20731;
        RoomDatabase roomDatabase2;
        boolean z13;
        InterfaceC39210l<? super SQLiteConnection, ? extends R> interfaceC39210l2;
        if (interfaceC35446e instanceof C20731) {
            c20731 = (C20731) interfaceC35446e;
            int i11 = c20731.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c20731.label = i11 - Integer.MIN_VALUE;
            } else {
                c20731 = new C20731(interfaceC35446e);
            }
        }
        C20731 c207312 = c20731;
        Object obj = c207312.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c207312.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            if (roomDatabase.inCompatibilityMode$room_runtime_release() && roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
                C2069x2db6401c c2069x2db6401c = new C2069x2db6401c(z12, z11, roomDatabase, null, interfaceC39210l);
                c207312.label = 1;
                Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(z11, c2069x2db6401c, c207312);
                if (objUseConnection$room_runtime_release != objM143544l) {
                    return objUseConnection$room_runtime_release;
                }
            } else {
                c207312.L$0 = roomDatabase;
                c207312.L$1 = interfaceC39210l;
                c207312.Z$0 = z11;
                c207312.Z$1 = z12;
                c207312.label = 2;
                Object coroutineContext = DBUtil.getCoroutineContext(roomDatabase, z12, c207312);
                if (coroutineContext != objM143544l) {
                    roomDatabase2 = roomDatabase;
                    obj = coroutineContext;
                    z13 = z12;
                    interfaceC39210l2 = interfaceC39210l;
                }
            }
        }
        if (i12 == 1) {
            C35328a1.m140697n(obj);
            return obj;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return obj;
        }
        boolean z14 = c207312.Z$1;
        z11 = c207312.Z$0;
        InterfaceC39210l<? super SQLiteConnection, ? extends R> interfaceC39210l3 = (InterfaceC39210l) c207312.L$1;
        RoomDatabase roomDatabase3 = (RoomDatabase) c207312.L$0;
        C35328a1.m140697n(obj);
        z13 = z14;
        interfaceC39210l2 = interfaceC39210l3;
        roomDatabase2 = roomDatabase3;
        C2068xcdc6cef6 c2068xcdc6cef6 = new C2068xcdc6cef6(null, roomDatabase2, z11, z13, interfaceC39210l2);
        c207312.L$0 = null;
        c207312.L$1 = null;
        c207312.label = 3;
        Object objM152350h = C37017h.m152350h((InterfaceC35450i) obj, c2068xcdc6cef6, c207312);
        return objM152350h == objM143544l ? objM143544l : objM152350h;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final Cursor query(@NotNull RoomDatabase db2, @NotNull SupportSQLiteQuery sqLiteQuery, boolean z11, @Nullable CancellationSignal cancellationSignal) {
        C35645f0.m144276p(db2, "db");
        C35645f0.m144276p(sqLiteQuery, "sqLiteQuery");
        Cursor cursorQuery = db2.query(sqLiteQuery, cancellationSignal);
        if (!z11 || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (Build.VERSION.SDK_INT < 23 || (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) ? CursorUtil.copyAndClose(cursorQuery) : cursorQuery;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final int readVersion(@NotNull File databaseFile) throws IOException {
        C35645f0.m144276p(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i11 = byteBufferAllocate.getInt();
            C35493b.m143717a(channel, null);
            return i11;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(channel, th2);
                throw th3;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    public static final SQLiteConnection toSQLiteConnection(@NotNull SupportSQLiteDatabase db2) {
        C35645f0.m144276p(db2, "db");
        return new SupportSQLiteConnection(db2);
    }

    private static final <R> Object compatCoroutineExecute$DBUtil__DBUtil_androidKt(RoomDatabase roomDatabase, boolean z11, InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super R> interfaceC35446e) throws Throwable {
        if (roomDatabase.inCompatibilityMode$room_runtime_release() && roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
            return interfaceC39210l.invoke(interfaceC35446e);
        }
        C35639c0.m144234e(0);
        Object coroutineContext = DBUtil.getCoroutineContext(roomDatabase, z11, interfaceC35446e);
        C35639c0.m144234e(1);
        DBUtil__DBUtil_androidKt$compatCoroutineExecute$2 dBUtil__DBUtil_androidKt$compatCoroutineExecute$2 = new DBUtil__DBUtil_androidKt$compatCoroutineExecute$2(interfaceC39210l, null);
        C35639c0.m144234e(0);
        Object objM152350h = C37017h.m152350h((InterfaceC35450i) coroutineContext, dBUtil__DBUtil_androidKt$compatCoroutineExecute$2, interfaceC35446e);
        C35639c0.m144234e(1);
        return objM152350h;
    }

    @Nullable
    public static final Object getCoroutineContext(@NotNull RoomDatabase roomDatabase, boolean z11, @NotNull InterfaceC35446e<? super InterfaceC35450i> interfaceC35446e) {
        InterfaceC35447f transactionDispatcher$room_runtime_release;
        InterfaceC35450i interfaceC35450iPlus;
        if (roomDatabase.inCompatibilityMode$room_runtime_release()) {
            TransactionElement transactionElement = (TransactionElement) interfaceC35446e.getContext().get(TransactionElement.Key);
            if (transactionElement != null && (transactionDispatcher$room_runtime_release = transactionElement.getTransactionDispatcher$room_runtime_release()) != null && (interfaceC35450iPlus = roomDatabase.getQueryContext().plus(transactionDispatcher$room_runtime_release)) != null) {
                return interfaceC35450iPlus;
            }
            if (z11) {
                return roomDatabase.getTransactionContext$room_runtime_release();
            }
            return roomDatabase.getQueryContext();
        }
        return roomDatabase.getCoroutineScope().getCoroutineContext();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Nullable
    public static final <R> Object performInTransactionSuspending(@NotNull RoomDatabase roomDatabase, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        if (roomDatabase.inCompatibilityMode$room_runtime_release()) {
            return RoomDatabaseKt.withTransactionContext(roomDatabase, new C20712(roomDatabase, interfaceC39210l, null), interfaceC35446e);
        }
        return C37017h.m152350h(roomDatabase.getCoroutineScope().getCoroutineContext(), new C20723(roomDatabase, interfaceC39210l, null), interfaceC35446e);
    }
}
