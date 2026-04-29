package androidx.room.util;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.database.MatrixCursor;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCursorUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n146#1:178\n13467#2,3:179\n1#3:182\n*S KotlinDebug\n*F\n+ 1 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n*L\n39#1:178\n128#1:179,3\n*E\n"})
@InterfaceC38925j(name = "CursorUtil")
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CursorUtil {
    private static final int findColumnIndexBySuffix(Cursor cursor, String str) {
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        C35645f0.m144273m(columnNames);
        return findColumnIndexBySuffix(columnNames, str);
    }

    @NotNull
    public static final Cursor copyAndClose(@NotNull Cursor c11) {
        C35645f0.m144276p(c11, "c");
        Cursor cursor = c11;
        try {
            Cursor cursor2 = cursor;
            MatrixCursor matrixCursor = new MatrixCursor(cursor2.getColumnNames(), cursor2.getCount());
            while (cursor2.moveToNext()) {
                Object[] objArr = new Object[cursor2.getColumnCount()];
                int columnCount = c11.getColumnCount();
                for (int i11 = 0; i11 < columnCount; i11++) {
                    int type = cursor2.getType(i11);
                    if (type == 0) {
                        objArr[i11] = null;
                    } else if (type == 1) {
                        objArr[i11] = Long.valueOf(cursor2.getLong(i11));
                    } else if (type == 2) {
                        objArr[i11] = Double.valueOf(cursor2.getDouble(i11));
                    } else if (type == 3) {
                        objArr[i11] = cursor2.getString(i11);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i11] = cursor2.getBlob(i11);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            C35493b.m143717a(cursor, null);
            return matrixCursor;
        } finally {
        }
    }

    public static final int getColumnIndex(@NotNull Cursor c11, @NotNull String name) {
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(name, "name");
        int columnIndex = c11.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c11.getColumnIndex('`' + name + '`');
        return columnIndex2 >= 0 ? columnIndex2 : findColumnIndexBySuffix(c11, name);
    }

    public static final int getColumnIndexOrThrow(@NotNull Cursor c11, @NotNull String name) {
        String strM142263vh;
        C35645f0.m144276p(c11, "c");
        C35645f0.m144276p(name, "name");
        int columnIndex = getColumnIndex(c11, name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = c11.getColumnNames();
            C35645f0.m144275o(columnNames, "getColumnNames(...)");
            strM142263vh = C35340a0.m142263vh(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e11) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e11);
            strM142263vh = "unknown";
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + strM142263vh);
    }

    public static final <R> R useCursor(@NotNull Cursor cursor, @NotNull InterfaceC39210l<? super Cursor, ? extends R> block) {
        C35645f0.m144276p(cursor, "<this>");
        C35645f0.m144276p(block, "block");
        Cursor cursor2 = cursor;
        try {
            R rInvoke = block.invoke(cursor2);
            C35639c0.m144233d(1);
            C35493b.m143717a(cursor2, null);
            C35639c0.m144232c(1);
            return rInvoke;
        } finally {
        }
    }

    @NotNull
    public static final Cursor wrapMappedColumns(@NotNull Cursor cursor, @NotNull final String[] columnNames, @NotNull final int[] mapping) {
        C35645f0.m144276p(cursor, "cursor");
        C35645f0.m144276p(columnNames, "columnNames");
        C35645f0.m144276p(mapping, "mapping");
        if (columnNames.length == mapping.length) {
            return new CursorWrapper(cursor) { // from class: androidx.room.util.CursorUtil.wrapMappedColumns.2
                @Override // android.database.CursorWrapper, android.database.Cursor
                public int getColumnIndex(String columnName) {
                    C35645f0.m144276p(columnName, "columnName");
                    String[] strArr = columnNames;
                    int[] iArr = mapping;
                    int length = strArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length) {
                        int i13 = i12 + 1;
                        if (C36670g0.m149920c2(strArr[i11], columnName, true)) {
                            return iArr[i12];
                        }
                        i11++;
                        i12 = i13;
                    }
                    return super.getColumnIndex(columnName);
                }
            };
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length");
    }

    @VisibleForTesting
    public static final int findColumnIndexBySuffix(@NotNull String[] columnNames, @NotNull String name) {
        C35645f0.m144276p(columnNames, "columnNames");
        C35645f0.m144276p(name, "name");
        String str = '.' + name;
        String str2 = '.' + name + '`';
        int length = columnNames.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str3 = columnNames[i11];
            int i13 = i12 + 1;
            if (str3.length() >= name.length() + 2 && (C36670g0.m149919b2(str3, str, false, 2, null) || (str3.charAt(0) == '`' && C36670g0.m149919b2(str3, str2, false, 2, null)))) {
                return i12;
            }
            i11++;
            i12 = i13;
        }
        return -1;
    }
}
