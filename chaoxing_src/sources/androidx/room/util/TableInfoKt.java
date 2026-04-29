package androidx.room.util;

import androidx.room.util.TableInfo;
import c50.C3132g;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36707z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTableInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableInfo.kt\nandroidx/room/util/TableInfoKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,397:1\n1053#2:398\n1053#2:399\n1188#3,3:400\n*S KotlinDebug\n*F\n+ 1 TableInfo.kt\nandroidx/room/util/TableInfoKt\n*L\n192#1:398\n194#1:399\n261#1:400,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TableInfoKt {
    public static final boolean equalsCommon(@NotNull TableInfo tableInfo, @Nullable Object obj) {
        Set<TableInfo.Index> set;
        C35645f0.m144276p(tableInfo, "<this>");
        if (tableInfo == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo)) {
            return false;
        }
        TableInfo tableInfo2 = (TableInfo) obj;
        if (!C35645f0.m144267g(tableInfo.name, tableInfo2.name) || !C35645f0.m144267g(tableInfo.columns, tableInfo2.columns) || !C35645f0.m144267g(tableInfo.foreignKeys, tableInfo2.foreignKeys)) {
            return false;
        }
        Set<TableInfo.Index> set2 = tableInfo.indices;
        if (set2 == null || (set = tableInfo2.indices) == null) {
            return true;
        }
        return C35645f0.m144267g(set2, set);
    }

    public static final int hashCodeCommon(@NotNull TableInfo tableInfo) {
        C35645f0.m144276p(tableInfo, "<this>");
        return (((tableInfo.name.hashCode() * 31) + tableInfo.columns.hashCode()) * 31) + tableInfo.foreignKeys.hashCode();
    }

    private static final void joinToStringEndWithIndent(Collection<?> collection) {
        C36707z.m150553o(C35411r0.m143370r3(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        C36707z.m150553o(" }", null, 1, null);
    }

    private static final void joinToStringMiddleWithIndent(Collection<?> collection) {
        C36707z.m150553o(C35411r0.m143370r3(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        C36707z.m150553o("},", null, 1, null);
    }

    @NotNull
    public static final String toStringCommon(@NotNull TableInfo tableInfo) {
        List listM142535J;
        C35645f0.m144276p(tableInfo, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |TableInfo {\n            |    name = '");
        sb2.append(tableInfo.name);
        sb2.append("',\n            |    columns = {");
        sb2.append(formatString(C35411r0.m143409z5(tableInfo.columns.values(), new Comparator() { // from class: androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return C3132g.m5184l(((TableInfo.Column) t11).name, ((TableInfo.Column) t12).name);
            }
        })));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(formatString(tableInfo.foreignKeys));
        sb2.append("\n            |    indices = {");
        Set<TableInfo.Index> set = tableInfo.indices;
        if (set == null || (listM142535J = C35411r0.m143409z5(set, new Comparator() { // from class: androidx.room.util.TableInfoKt$toStringCommon$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return C3132g.m5184l(((TableInfo.Index) t11).name, ((TableInfo.Index) t12).name);
            }
        })) == null) {
            listM142535J = C35381h0.m142535J();
        }
        sb2.append(formatString(listM142535J));
        sb2.append("\n            |}\n        ");
        return C36707z.m150562x(sb2.toString(), null, 1, null);
    }

    public static final boolean defaultValueEqualsCommon(@NotNull String current, @Nullable String str) {
        C35645f0.m144276p(current, "current");
        if (C35645f0.m144267g(current, str)) {
            return true;
        }
        if (!containsSurroundingParenthesis(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        C35645f0.m144275o(strSubstring, "substring(...)");
        return C35645f0.m144267g(C36680l0.m150164b6(strSubstring).toString(), str);
    }

    @NotNull
    public static final String formatString(@NotNull Collection<?> collection) {
        C35645f0.m144276p(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return C36707z.m150553o(C35411r0.m143370r3(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    private static final boolean containsSurroundingParenthesis(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            int i14 = i13 + 1;
            if (i13 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt != '(') {
                if (cCharAt == ')' && i12 - 1 == 0 && i13 != str.length() - 1) {
                    return false;
                }
            } else {
                i12++;
            }
            i11++;
            i13 = i14;
        }
        if (i12 != 0) {
            return false;
        }
        return true;
    }

    public static final int hashCodeCommon(@NotNull TableInfo.Column column) {
        C35645f0.m144276p(column, "<this>");
        return (((((column.name.hashCode() * 31) + column.affinity) * 31) + (column.notNull ? 1231 : 1237)) * 31) + column.primaryKeyPosition;
    }

    public static final boolean equalsCommon(@NotNull TableInfo.Column column, @Nullable Object obj) {
        C35645f0.m144276p(column, "<this>");
        if (column == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.Column)) {
            return false;
        }
        TableInfo.Column column2 = (TableInfo.Column) obj;
        if (column.isPrimaryKey() != column2.isPrimaryKey() || !C35645f0.m144267g(column.name, column2.name) || column.notNull != column2.notNull) {
            return false;
        }
        String str = column.defaultValue;
        String str2 = column2.defaultValue;
        if (column.createdFrom == 1 && column2.createdFrom == 2 && str != null && !defaultValueEqualsCommon(str, str2)) {
            return false;
        }
        if (column.createdFrom == 2 && column2.createdFrom == 1 && str2 != null && !defaultValueEqualsCommon(str2, str)) {
            return false;
        }
        int i11 = column.createdFrom;
        return (i11 == 0 || i11 != column2.createdFrom || (str == null ? str2 == null : defaultValueEqualsCommon(str, str2))) && column.affinity == column2.affinity;
    }

    public static final int hashCodeCommon(@NotNull TableInfo.ForeignKey foreignKey) {
        C35645f0.m144276p(foreignKey, "<this>");
        return (((((((foreignKey.referenceTable.hashCode() * 31) + foreignKey.onDelete.hashCode()) * 31) + foreignKey.onUpdate.hashCode()) * 31) + foreignKey.columnNames.hashCode()) * 31) + foreignKey.referenceColumnNames.hashCode();
    }

    public static final int hashCodeCommon(@NotNull TableInfo.Index index) {
        C35645f0.m144276p(index, "<this>");
        return ((((((C36670g0.m149884J2(index.name, TableInfo.Index.DEFAULT_PREFIX, false, 2, null) ? -1184239155 : index.name.hashCode()) * 31) + (index.unique ? 1 : 0)) * 31) + index.columns.hashCode()) * 31) + index.orders.hashCode();
    }

    public static final boolean equalsCommon(@NotNull TableInfo.ForeignKey foreignKey, @Nullable Object obj) {
        C35645f0.m144276p(foreignKey, "<this>");
        if (foreignKey == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.ForeignKey)) {
            return false;
        }
        TableInfo.ForeignKey foreignKey2 = (TableInfo.ForeignKey) obj;
        if (C35645f0.m144267g(foreignKey.referenceTable, foreignKey2.referenceTable) && C35645f0.m144267g(foreignKey.onDelete, foreignKey2.onDelete) && C35645f0.m144267g(foreignKey.onUpdate, foreignKey2.onUpdate) && C35645f0.m144267g(foreignKey.columnNames, foreignKey2.columnNames)) {
            return C35645f0.m144267g(foreignKey.referenceColumnNames, foreignKey2.referenceColumnNames);
        }
        return false;
    }

    @NotNull
    public static final String toStringCommon(@NotNull TableInfo.Column column) {
        C35645f0.m144276p(column, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Column {\n            |   name = '");
        sb2.append(column.name);
        sb2.append("',\n            |   type = '");
        sb2.append(column.type);
        sb2.append("',\n            |   affinity = '");
        sb2.append(column.affinity);
        sb2.append("',\n            |   notNull = '");
        sb2.append(column.notNull);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(column.primaryKeyPosition);
        sb2.append("',\n            |   defaultValue = '");
        String str = column.defaultValue;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return C36707z.m150553o(C36707z.m150562x(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final boolean equalsCommon(@NotNull TableInfo.Index index, @Nullable Object obj) {
        C35645f0.m144276p(index, "<this>");
        if (index == obj) {
            return true;
        }
        if (!(obj instanceof TableInfo.Index)) {
            return false;
        }
        TableInfo.Index index2 = (TableInfo.Index) obj;
        if (index.unique != index2.unique || !C35645f0.m144267g(index.columns, index2.columns) || !C35645f0.m144267g(index.orders, index2.orders)) {
            return false;
        }
        if (C36670g0.m149884J2(index.name, TableInfo.Index.DEFAULT_PREFIX, false, 2, null)) {
            return C36670g0.m149884J2(index2.name, TableInfo.Index.DEFAULT_PREFIX, false, 2, null);
        }
        return C35645f0.m144267g(index.name, index2.name);
    }

    @NotNull
    public static final String toStringCommon(@NotNull TableInfo.ForeignKey foreignKey) {
        C35645f0.m144276p(foreignKey, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb2.append(foreignKey.referenceTable);
        sb2.append("',\n            |   onDelete = '");
        sb2.append(foreignKey.onDelete);
        sb2.append("',\n            |   onUpdate = '");
        sb2.append(foreignKey.onUpdate);
        sb2.append("',\n            |   columnNames = {");
        joinToStringMiddleWithIndent(C35411r0.m143391v5(foreignKey.columnNames));
        C35487h2 c35487h2 = C35487h2.f133515a;
        sb2.append(c35487h2);
        sb2.append("\n            |   referenceColumnNames = {");
        joinToStringEndWithIndent(C35411r0.m143391v5(foreignKey.referenceColumnNames));
        sb2.append(c35487h2);
        sb2.append("\n            |}\n        ");
        return C36707z.m150553o(C36707z.m150562x(sb2.toString(), null, 1, null), null, 1, null);
    }

    @NotNull
    public static final String toStringCommon(@NotNull TableInfo.Index index) {
        C35645f0.m144276p(index, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Index {\n            |   name = '");
        sb2.append(index.name);
        sb2.append("',\n            |   unique = '");
        sb2.append(index.unique);
        sb2.append("',\n            |   columns = {");
        joinToStringMiddleWithIndent(index.columns);
        C35487h2 c35487h2 = C35487h2.f133515a;
        sb2.append(c35487h2);
        sb2.append("\n            |   orders = {");
        joinToStringEndWithIndent(index.orders);
        sb2.append(c35487h2);
        sb2.append("\n            |}\n        ");
        return C36707z.m150553o(C36707z.m150562x(sb2.toString(), null, 1, null), null, 1, null);
    }
}
