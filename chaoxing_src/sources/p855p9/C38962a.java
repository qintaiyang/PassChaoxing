package p855p9;

import android.database.Cursor;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38962a {
    /* renamed from: a */
    public static int m158925a(@NonNull Cursor cursor, @NonNull String columnName) {
        int columnIndex = cursor.getColumnIndex(columnName);
        if (columnIndex != -1) {
            return columnIndex;
        }
        throw new RuntimeException("colum " + columnName + " is not found");
    }
}
