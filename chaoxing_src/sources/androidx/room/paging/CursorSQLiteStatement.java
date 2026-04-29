package androidx.room.paging;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.sqlite.SQLiteStatement;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p609h.C33459a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CursorSQLiteStatement implements SQLiteStatement {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final Cursor cursor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getDataType(Cursor cursor, int i11) {
            int type = cursor.getType(i11);
            int type2 = cursor.getType(i11);
            if (type2 != 0) {
                int i12 = 1;
                if (type2 != 1) {
                    i12 = 2;
                    if (type2 != 2) {
                        i12 = 3;
                        if (type2 != 3) {
                            if (type2 == 4) {
                                return 4;
                            }
                            throw new IllegalStateException(("Unknown field type: " + type).toString());
                        }
                    }
                }
                return i12;
            }
            return 5;
        }
    }

    public CursorSQLiteStatement(@NotNull Cursor cursor) {
        C35645f0.m144276p(cursor, "cursor");
        this.cursor = cursor;
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: bindBlob, reason: merged with bridge method [inline-methods] */
    public Void mo170252bindBlob(int i11, @NotNull byte[] value) {
        C35645f0.m144276p(value, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: bindDouble, reason: merged with bridge method [inline-methods] */
    public Void mo170253bindDouble(int i11, double d11) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: bindLong, reason: merged with bridge method [inline-methods] */
    public Void mo170254bindLong(int i11, long j11) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: bindNull, reason: merged with bridge method [inline-methods] */
    public Void mo170255bindNull(int i11) {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: bindText, reason: merged with bridge method [inline-methods] */
    public Void mo170256bindText(int i11, @NotNull String value) {
        C35645f0.m144276p(value, "value");
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    /* renamed from: clearBindings, reason: merged with bridge method [inline-methods] */
    public Void mo170257clearBindings() {
        throw new IllegalStateException("Only get*() calls are allowed on a Cursor backed SQLiteStatement");
    }

    @Override // androidx.sqlite.SQLiteStatement, java.lang.AutoCloseable
    public void close() {
        this.cursor.close();
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public byte[] getBlob(int i11) {
        byte[] blob = this.cursor.getBlob(i11);
        C35645f0.m144275o(blob, "getBlob(...)");
        return blob;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public int getColumnCount() {
        return this.cursor.getColumnCount();
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public String getColumnName(int i11) {
        String columnName = this.cursor.getColumnName(i11);
        C35645f0.m144275o(columnName, "getColumnName(...)");
        return columnName;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public int getColumnType(int i11) {
        return Companion.getDataType(this.cursor, i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public double getDouble(int i11) {
        return this.cursor.getDouble(i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public long getLong(int i11) {
        return this.cursor.getLong(i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    @NotNull
    public String getText(int i11) {
        String string = this.cursor.getString(i11);
        C35645f0.m144275o(string, "getString(...)");
        return string;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public boolean isNull(int i11) {
        return this.cursor.isNull(i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public void reset() {
        this.cursor.moveToPosition(-1);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public boolean step() {
        return this.cursor.moveToNext();
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ void bindBoolean(int i11, boolean z11) {
        C33459a.m135558a(this, i11, z11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ void bindFloat(int i11, float f11) {
        C33459a.m135559b(this, i11, f11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ void bindInt(int i11, int i12) {
        C33459a.m135560c(this, i11, i12);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ boolean getBoolean(int i11) {
        return C33459a.m135561d(this, i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ List getColumnNames() {
        return C33459a.m135562e(this);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ float getFloat(int i11) {
        return C33459a.m135563f(this, i11);
    }

    @Override // androidx.sqlite.SQLiteStatement
    public /* synthetic */ int getInt(int i11) {
        return C33459a.m135564g(this, i11);
    }
}
