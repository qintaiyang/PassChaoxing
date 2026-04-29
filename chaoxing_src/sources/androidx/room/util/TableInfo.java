package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.driver.SupportSQLiteConnection;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.InterfaceC35700o;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;
import z40.InterfaceC41872c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TableInfo {
    public static final int CREATED_FROM_DATABASE = 2;
    public static final int CREATED_FROM_ENTITY = 1;
    public static final int CREATED_FROM_UNKNOWN = 0;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public final Map<String, Column> columns;

    @InterfaceC38922g
    @NotNull
    public final Set<ForeignKey> foreignKeys;

    @InterfaceC38922g
    @Nullable
    public final Set<Index> indices;

    @InterfaceC38922g
    @NotNull
    public final String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class Column {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @InterfaceC38922g
        public final int affinity;

        @InterfaceC38922g
        public final int createdFrom;

        @InterfaceC38922g
        @Nullable
        public final String defaultValue;

        @InterfaceC38922g
        @NotNull
        public final String name;

        @InterfaceC38922g
        public final boolean notNull;

        @InterfaceC38922g
        public final int primaryKeyPosition;

        @InterfaceC38922g
        @NotNull
        public final String type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @InterfaceC38930o
            public final boolean defaultValueEquals(@NotNull String current, @Nullable String str) {
                C35645f0.m144276p(current, "current");
                return TableInfoKt.defaultValueEqualsCommon(current, str);
            }
        }

        public Column(@NotNull String name, @NotNull String type, boolean z11, int i11, @Nullable String str, int i12) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(type, "type");
            this.name = name;
            this.type = type;
            this.notNull = z11;
            this.primaryKeyPosition = i11;
            this.defaultValue = str;
            this.createdFrom = i12;
            this.affinity = SchemaInfoUtilKt.findAffinity(type);
        }

        @InterfaceC38930o
        public static final boolean defaultValueEquals(@NotNull String str, @Nullable String str2) {
            return Companion.defaultValueEquals(str, str2);
        }

        public final boolean isPrimaryKey() {
            return this.primaryKeyPosition > 0;
        }

        public boolean equals(@Nullable Object obj) {
            return TableInfoKt.equalsCommon(this, obj);
        }

        public int hashCode() {
            return TableInfoKt.hashCodeCommon(this);
        }

        @NotNull
        public String toString() {
            return TableInfoKt.toStringCommon(this);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @InterfaceC35700o(message = "No longer used by generated code.")
        public Column(@NotNull String name, @NotNull String type, boolean z11, int i11) {
            this(name, type, z11, i11, null, 0);
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(type, "type");
        }

        @ColumnInfo.SQLiteTypeAffinity
        public static /* synthetic */ void getAffinity$annotations() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC35700o(message = "No longer used by generated code.")
        @InterfaceC38930o
        @NotNull
        public final TableInfo read(@NotNull SupportSQLiteDatabase database, @NotNull String tableName) {
            C35645f0.m144276p(database, "database");
            C35645f0.m144276p(tableName, "tableName");
            return read(new SupportSQLiteConnection(database), tableName);
        }

        private Companion() {
        }

        @InterfaceC38930o
        @NotNull
        public final TableInfo read(@NotNull SQLiteConnection connection, @NotNull String tableName) {
            C35645f0.m144276p(connection, "connection");
            C35645f0.m144276p(tableName, "tableName");
            return SchemaInfoUtilKt.readTableInfo(connection, tableName);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC41872c(AnnotationRetention.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    public @interface CreatedFrom {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class ForeignKey {

        @InterfaceC38922g
        @NotNull
        public final List<String> columnNames;

        @InterfaceC38922g
        @NotNull
        public final String onDelete;

        @InterfaceC38922g
        @NotNull
        public final String onUpdate;

        @InterfaceC38922g
        @NotNull
        public final List<String> referenceColumnNames;

        @InterfaceC38922g
        @NotNull
        public final String referenceTable;

        public ForeignKey(@NotNull String referenceTable, @NotNull String onDelete, @NotNull String onUpdate, @NotNull List<String> columnNames, @NotNull List<String> referenceColumnNames) {
            C35645f0.m144276p(referenceTable, "referenceTable");
            C35645f0.m144276p(onDelete, "onDelete");
            C35645f0.m144276p(onUpdate, "onUpdate");
            C35645f0.m144276p(columnNames, "columnNames");
            C35645f0.m144276p(referenceColumnNames, "referenceColumnNames");
            this.referenceTable = referenceTable;
            this.onDelete = onDelete;
            this.onUpdate = onUpdate;
            this.columnNames = columnNames;
            this.referenceColumnNames = referenceColumnNames;
        }

        public boolean equals(@Nullable Object obj) {
            return TableInfoKt.equalsCommon(this, obj);
        }

        public int hashCode() {
            return TableInfoKt.hashCodeCommon(this);
        }

        @NotNull
        public String toString() {
            return TableInfoKt.toStringCommon(this);
        }
    }

    public TableInfo(@NotNull String name, @NotNull Map<String, Column> columns, @NotNull Set<ForeignKey> foreignKeys, @Nullable Set<Index> set) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(columns, "columns");
        C35645f0.m144276p(foreignKeys, "foreignKeys");
        this.name = name;
        this.columns = columns;
        this.foreignKeys = foreignKeys;
        this.indices = set;
    }

    @InterfaceC38930o
    @NotNull
    public static final TableInfo read(@NotNull SQLiteConnection sQLiteConnection, @NotNull String str) {
        return Companion.read(sQLiteConnection, str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nTableInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableInfo.android.kt\nandroidx/room/util/TableInfo$Index\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final class Index {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        public static final String DEFAULT_PREFIX = "index_";

        @InterfaceC38922g
        @NotNull
        public final List<String> columns;

        @InterfaceC38922g
        @NotNull
        public final String name;

        @InterfaceC38922g
        @NotNull
        public List<String> orders;

        @InterfaceC38922g
        public final boolean unique;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public Index(@NotNull String name, boolean z11, @NotNull List<String> columns, @NotNull List<String> orders) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(columns, "columns");
            C35645f0.m144276p(orders, "orders");
            this.name = name;
            this.unique = z11;
            this.columns = columns;
            this.orders = orders;
            List<String> arrayList = orders;
            if (arrayList.isEmpty()) {
                int size = columns.size();
                arrayList = new ArrayList(size);
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add("ASC");
                }
            }
            this.orders = (List) arrayList;
        }

        public boolean equals(@Nullable Object obj) {
            return TableInfoKt.equalsCommon(this, obj);
        }

        public int hashCode() {
            return TableInfoKt.hashCodeCommon(this);
        }

        @NotNull
        public String toString() {
            return TableInfoKt.toStringCommon(this);
        }

        @InterfaceC35700o(message = "No longer used by generated code.")
        public Index(@NotNull String name, boolean z11, @NotNull List<String> columns) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(columns, "columns");
            int size = columns.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add("ASC");
            }
            this(name, z11, columns, arrayList);
        }
    }

    @InterfaceC35700o(message = "No longer used by generated code.")
    @InterfaceC38930o
    @NotNull
    public static final TableInfo read(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
        return Companion.read(supportSQLiteDatabase, str);
    }

    public boolean equals(@Nullable Object obj) {
        return TableInfoKt.equalsCommon(this, obj);
    }

    public int hashCode() {
        return TableInfoKt.hashCodeCommon(this);
    }

    @NotNull
    public String toString() {
        return TableInfoKt.toStringCommon(this);
    }

    public /* synthetic */ TableInfo(String str, Map map, Set set, Set set2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, set, (i11 & 8) != 0 ? null : set2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC35700o(message = "No longer used by generated code.")
    public TableInfo(@NotNull String name, @NotNull Map<String, Column> columns, @NotNull Set<ForeignKey> foreignKeys) {
        this(name, columns, foreignKeys, C35424v1.m143436k());
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(columns, "columns");
        C35645f0.m144276p(foreignKeys, "foreignKeys");
    }
}
