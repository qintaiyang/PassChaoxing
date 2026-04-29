package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.p020db.SupportSQLiteProgram;
import androidx.sqlite.p020db.SupportSQLiteQuery;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.C35487h2;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import z40.InterfaceC41872c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"WrongConstant"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {
    private static final int BLOB = 5;
    public static final int DESIRED_POOL_SIZE = 10;
    private static final int DOUBLE = 3;
    private static final int LONG = 2;
    private static final int NULL = 1;
    public static final int POOL_LIMIT = 15;
    private static final int STRING = 4;
    private int argCount;

    @NotNull
    private final int[] bindingTypes;

    @InterfaceC38922g
    @NotNull
    public final byte[][] blobBindings;

    @VisibleForTesting
    private final int capacity;

    @InterfaceC38922g
    @NotNull
    public final double[] doubleBindings;

    @InterfaceC38922g
    @NotNull
    public final long[] longBindings;

    @Nullable
    private volatile String query;

    @InterfaceC38922g
    @NotNull
    public final String[] stringBindings;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final TreeMap<Integer, RoomSQLiteQuery> queryPool = new TreeMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41872c(AnnotationRetention.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface Binding {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @InterfaceC38930o
        @NotNull
        public final RoomSQLiteQuery acquire(@NotNull String query, int i11) {
            C35645f0.m144276p(query, "query");
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.queryPool;
            synchronized (treeMap) {
                Map.Entry<Integer, RoomSQLiteQuery> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i11));
                if (entryCeilingEntry == null) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    RoomSQLiteQuery roomSQLiteQuery = new RoomSQLiteQuery(i11, null);
                    roomSQLiteQuery.init(query, i11);
                    return roomSQLiteQuery;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                RoomSQLiteQuery value = entryCeilingEntry.getValue();
                value.init(query, i11);
                C35645f0.m144273m(value);
                return value;
            }
        }

        @InterfaceC38930o
        @NotNull
        public final RoomSQLiteQuery copyFrom(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
            C35645f0.m144276p(supportSQLiteQuery, "supportSQLiteQuery");
            final RoomSQLiteQuery roomSQLiteQueryAcquire = acquire(supportSQLiteQuery.getSql(), supportSQLiteQuery.getArgCount());
            supportSQLiteQuery.bindTo(new SupportSQLiteProgram() { // from class: androidx.room.RoomSQLiteQuery$Companion$copyFrom$1
                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void bindBlob(int i11, byte[] value) {
                    C35645f0.m144276p(value, "value");
                    roomSQLiteQueryAcquire.bindBlob(i11, value);
                }

                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void bindDouble(int i11, double d11) {
                    roomSQLiteQueryAcquire.bindDouble(i11, d11);
                }

                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void bindLong(int i11, long j11) {
                    roomSQLiteQueryAcquire.bindLong(i11, j11);
                }

                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void bindNull(int i11) {
                    roomSQLiteQueryAcquire.bindNull(i11);
                }

                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void bindString(int i11, String value) {
                    C35645f0.m144276p(value, "value");
                    roomSQLiteQueryAcquire.bindString(i11, value);
                }

                @Override // androidx.sqlite.p020db.SupportSQLiteProgram
                public void clearBindings() {
                    roomSQLiteQueryAcquire.clearBindings();
                }

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    roomSQLiteQueryAcquire.close();
                }
            });
            return roomSQLiteQueryAcquire;
        }

        public final void prunePoolLocked$room_runtime_release() {
            TreeMap<Integer, RoomSQLiteQuery> treeMap = RoomSQLiteQuery.queryPool;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            C35645f0.m144275o(it, "iterator(...)");
            while (true) {
                int i11 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i11;
            }
        }

        @VisibleForTesting
        public static /* synthetic */ void getDESIRED_POOL_SIZE$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getPOOL_LIMIT$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getQueryPool$annotations() {
        }
    }

    public /* synthetic */ RoomSQLiteQuery(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
    public void bindTo(@NotNull SupportSQLiteProgram statement) {
        C35645f0.m144276p(statement, "statement");
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.bindingTypes[i11];
            if (i12 == 1) {
                statement.bindNull(i11);
            } else if (i12 == 2) {
                statement.bindLong(i11, this.longBindings[i11]);
            } else if (i12 == 3) {
                statement.bindDouble(i11, this.doubleBindings[i11]);
            } else if (i12 == 4) {
                String str = this.stringBindings[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.bindString(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.blobBindings[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.bindBlob(i11, bArr);
            }
            if (i11 == argCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private RoomSQLiteQuery(int i11) {
        this.capacity = i11;
        int i12 = i11 + 1;
        this.bindingTypes = new int[i12];
        this.longBindings = new long[i12];
        this.doubleBindings = new double[i12];
        this.stringBindings = new String[i12];
        this.blobBindings = new byte[i12][];
    }

    @InterfaceC38930o
    @NotNull
    public static final RoomSQLiteQuery acquire(@NotNull String str, int i11) {
        return Companion.acquire(str, i11);
    }

    @InterfaceC38930o
    @NotNull
    public static final RoomSQLiteQuery copyFrom(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
        return Companion.copyFrom(supportSQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C35487h2 toRoomRawQuery$lambda$1(RoomSQLiteQuery roomSQLiteQuery, SQLiteStatement it) {
        C35645f0.m144276p(it, "it");
        roomSQLiteQuery.bindTo(it);
        return C35487h2.f133515a;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindBlob(int i11, @NotNull byte[] value) {
        C35645f0.m144276p(value, "value");
        this.bindingTypes[i11] = 5;
        this.blobBindings[i11] = value;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindDouble(int i11, double d11) {
        this.bindingTypes[i11] = 3;
        this.doubleBindings[i11] = d11;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindLong(int i11, long j11) {
        this.bindingTypes[i11] = 2;
        this.longBindings[i11] = j11;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindNull(int i11) {
        this.bindingTypes[i11] = 1;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void bindString(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        this.bindingTypes[i11] = 4;
        this.stringBindings[i11] = value;
    }

    public final void bindText(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        bindString(i11, value);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteProgram
    public void clearBindings() {
        C35407q.m142943T1(this.bindingTypes, 1, 0, 0, 6, null);
        C35407q.m142954V1(this.stringBindings, null, 0, 0, 6, null);
        C35407q.m142954V1(this.blobBindings, null, 0, 0, 6, null);
        this.query = null;
    }

    public final void copyArgumentsFrom(@NotNull RoomSQLiteQuery other) {
        C35645f0.m144276p(other, "other");
        int argCount = other.getArgCount() + 1;
        System.arraycopy(other.bindingTypes, 0, this.bindingTypes, 0, argCount);
        System.arraycopy(other.longBindings, 0, this.longBindings, 0, argCount);
        System.arraycopy(other.stringBindings, 0, this.stringBindings, 0, argCount);
        System.arraycopy(other.blobBindings, 0, this.blobBindings, 0, argCount);
        System.arraycopy(other.doubleBindings, 0, this.doubleBindings, 0, argCount);
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
    public int getArgCount() {
        return this.argCount;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
    @NotNull
    public String getSql() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void init(@NotNull String query, int i11) {
        C35645f0.m144276p(query, "query");
        this.query = query;
        this.argCount = i11;
    }

    public final void release() {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = queryPool;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.capacity), this);
            Companion.prunePoolLocked$room_runtime_release();
            C35487h2 c35487h2 = C35487h2.f133515a;
        }
    }

    @NotNull
    public final RoomRawQuery toRoomRawQuery() {
        return new RoomRawQuery(getSql(), new InterfaceC39210l() { // from class: androidx.room.s
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return RoomSQLiteQuery.toRoomRawQuery$lambda$1(this.f1782a, (SQLiteStatement) obj);
            }
        });
    }

    public final void bindTo(@NotNull SQLiteStatement statement) {
        C35645f0.m144276p(statement, "statement");
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.bindingTypes[i11];
            if (i12 == 1) {
                statement.mo170255bindNull(i11);
            } else if (i12 == 2) {
                statement.mo170254bindLong(i11, this.longBindings[i11]);
            } else if (i12 == 3) {
                statement.mo170253bindDouble(i11, this.doubleBindings[i11]);
            } else if (i12 == 4) {
                String str = this.stringBindings[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo170256bindText(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.blobBindings[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo170252bindBlob(i11, bArr);
            }
            if (i11 == argCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private static /* synthetic */ void getBindingTypes$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getBlobBindings$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getDoubleBindings$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLongBindings$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getStringBindings$annotations() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
