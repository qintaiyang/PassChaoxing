package androidx.room.driver;

import android.database.Cursor;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import androidx.sqlite.p020db.SupportSQLiteProgram;
import androidx.sqlite.p020db.SupportSQLiteQuery;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p609h.C33459a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class SupportSQLiteStatement implements SQLiteStatement {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* renamed from: db */
    @NotNull
    private final SupportSQLiteDatabase f1769db;
    private boolean isClosed;

    @NotNull
    private final String sql;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final SupportSQLiteStatement create(@NotNull SupportSQLiteDatabase db2, @NotNull String sql) {
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(sql, "sql");
            String upperCase = C36680l0.m150164b6(sql).toString().toUpperCase(Locale.ROOT);
            C35645f0.m144275o(upperCase, "toUpperCase(...)");
            String statementPrefix$room_runtime_release = getStatementPrefix$room_runtime_release(upperCase);
            return statementPrefix$room_runtime_release == null ? new SupportOtherAndroidSQLiteStatement(db2, sql) : isRowStatement(statementPrefix$room_runtime_release) ? new SupportAndroidSQLiteStatement(db2, sql) : new SupportOtherAndroidSQLiteStatement(db2, sql);
        }

        @VisibleForTesting
        @Nullable
        public final String getStatementPrefix$room_runtime_release(@NotNull String sql) {
            C35645f0.m144276p(sql, "sql");
            int statementPrefixIndex = getStatementPrefixIndex(sql);
            if (statementPrefixIndex < 0 || statementPrefixIndex > sql.length()) {
                return null;
            }
            String strSubstring = sql.substring(statementPrefixIndex, Math.min(statementPrefixIndex + 3, sql.length()));
            C35645f0.m144275o(strSubstring, "substring(...)");
            return strSubstring;
        }

        private final int getStatementPrefixIndex(String str) {
            String str2;
            int i11;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i12 = 0;
            while (i12 < length) {
                char cCharAt = str.charAt(i12);
                if (C35645f0.m144280t(cCharAt, 32) <= 0) {
                    i12++;
                } else if (cCharAt == '-') {
                    if (str.charAt(i12 + 1) == '-') {
                        str2 = str;
                        int iM150104I3 = C36680l0.m150104I3(str2, '\n', i12 + 2, false, 4, null);
                        if (iM150104I3 < 0) {
                            return -1;
                        }
                        i12 = iM150104I3 + 1;
                        str = str2;
                    } else {
                        return i12;
                    }
                } else {
                    str2 = str;
                    if (cCharAt == '/') {
                        int iM150104I32 = i12 + 1;
                        if (str2.charAt(iM150104I32) == '*') {
                            do {
                                String str3 = str2;
                                iM150104I32 = C36680l0.m150104I3(str3, '*', iM150104I32 + 1, false, 4, null);
                                str2 = str3;
                                if (iM150104I32 < 0) {
                                    return -1;
                                }
                                i11 = iM150104I32 + 1;
                                if (i11 >= length) {
                                    break;
                                }
                            } while (str2.charAt(i11) != '/');
                            i12 = iM150104I32 + 2;
                            str = str2;
                        }
                    }
                    return i12;
                }
            }
            return -1;
        }

        private final boolean isRowStatement(String str) {
            int iHashCode = str.hashCode();
            if (iHashCode != 79487) {
                if (iHashCode != 81978) {
                    if (iHashCode == 85954 && str.equals("WIT")) {
                        return true;
                    }
                    return false;
                }
                if (str.equals("SEL")) {
                    return true;
                }
                return false;
            }
            if (str.equals("PRA")) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SupportAndroidSQLiteStatement extends SupportSQLiteStatement {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private int[] bindingTypes;

        @NotNull
        private byte[][] blobBindings;

        @Nullable
        private Cursor cursor;

        @NotNull
        private double[] doubleBindings;

        @NotNull
        private long[] longBindings;

        @NotNull
        private String[] stringBindings;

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

        private final void ensureCapacity(int i11, int i12) {
            int i13 = i12 + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i13) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
                C35645f0.m144275o(iArrCopyOf, "copyOf(...)");
                this.bindingTypes = iArrCopyOf;
            }
            if (i11 == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i13) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i13);
                    C35645f0.m144275o(jArrCopyOf, "copyOf(...)");
                    this.longBindings = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i13) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i13);
                    C35645f0.m144275o(dArrCopyOf, "copyOf(...)");
                    this.doubleBindings = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i13) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i13);
                    C35645f0.m144275o(objArrCopyOf, "copyOf(...)");
                    this.stringBindings = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i13) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i13);
                C35645f0.m144275o(objArrCopyOf2, "copyOf(...)");
                this.blobBindings = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SupportAndroidSQLiteStatement(@NotNull SupportSQLiteDatabase db2, @NotNull String sql) {
            super(db2, sql, null);
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(sql, "sql");
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        private final void ensureCursor() {
            if (this.cursor == null) {
                this.cursor = getDb().query(new SupportSQLiteQuery() { // from class: androidx.room.driver.SupportSQLiteStatement$SupportAndroidSQLiteStatement$ensureCursor$1
                    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
                    public void bindTo(SupportSQLiteProgram statement) {
                        C35645f0.m144276p(statement, "statement");
                        int length = this.this$0.bindingTypes.length;
                        for (int i11 = 1; i11 < length; i11++) {
                            int i12 = this.this$0.bindingTypes[i11];
                            if (i12 == 1) {
                                statement.bindLong(i11, this.this$0.longBindings[i11]);
                            } else if (i12 == 2) {
                                statement.bindDouble(i11, this.this$0.doubleBindings[i11]);
                            } else if (i12 == 3) {
                                String str = this.this$0.stringBindings[i11];
                                C35645f0.m144273m(str);
                                statement.bindString(i11, str);
                            } else if (i12 == 4) {
                                byte[] bArr = this.this$0.blobBindings[i11];
                                C35645f0.m144273m(bArr);
                                statement.bindBlob(i11, bArr);
                            } else if (i12 == 5) {
                                statement.bindNull(i11);
                            }
                        }
                    }

                    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
                    public int getArgCount() {
                        return this.this$0.bindingTypes.length;
                    }

                    @Override // androidx.sqlite.p020db.SupportSQLiteQuery
                    public String getSql() {
                        return this.this$0.getSql();
                    }
                });
            }
        }

        private final void throwIfInvalidColumn(Cursor cursor, int i11) {
            if (i11 < 0 || i11 >= cursor.getColumnCount()) {
                SQLite.throwSQLiteException(25, "column index out of range");
                throw new KotlinNothingValueException();
            }
        }

        private final Cursor throwIfNoRow() {
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor;
            }
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindBlob */
        public void mo170252bindBlob(int i11, @NotNull byte[] value) {
            C35645f0.m144276p(value, "value");
            throwIfClosed();
            ensureCapacity(4, i11);
            this.bindingTypes[i11] = 4;
            this.blobBindings[i11] = value;
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindText */
        public void mo170256bindText(int i11, @NotNull String value) {
            C35645f0.m144276p(value, "value");
            throwIfClosed();
            ensureCapacity(3, i11);
            this.bindingTypes[i11] = 3;
            this.stringBindings[i11] = value;
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindDouble */
        public void mo170253bindDouble(int i11, double d11) {
            throwIfClosed();
            ensureCapacity(2, i11);
            this.bindingTypes[i11] = 2;
            this.doubleBindings[i11] = d11;
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindLong */
        public void mo170254bindLong(int i11, long j11) {
            throwIfClosed();
            ensureCapacity(1, i11);
            this.bindingTypes[i11] = 1;
            this.longBindings[i11] = j11;
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindNull */
        public void mo170255bindNull(int i11) {
            throwIfClosed();
            ensureCapacity(5, i11);
            this.bindingTypes[i11] = 5;
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: clearBindings */
        public void mo170257clearBindings() {
            throwIfClosed();
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
        }

        @Override // androidx.sqlite.SQLiteStatement, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                mo170257clearBindings();
                reset();
            }
            setClosed(true);
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public byte[] getBlob(int i11) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i11);
            byte[] blob = cursorThrowIfNoRow.getBlob(i11);
            C35645f0.m144275o(blob, "getBlob(...)");
            return blob;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public String getColumnName(int i11) {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i11);
                String columnName = cursor.getColumnName(i11);
                C35645f0.m144275o(columnName, "getColumnName(...)");
                return columnName;
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnType(int i11) {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i11);
                return Companion.getDataType(cursor, i11);
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // androidx.sqlite.SQLiteStatement
        public double getDouble(int i11) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i11);
            return cursorThrowIfNoRow.getDouble(i11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public long getLong(int i11) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i11);
            return cursorThrowIfNoRow.getLong(i11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public String getText(int i11) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i11);
            String string = cursorThrowIfNoRow.getString(i11);
            C35645f0.m144275o(string, "getString(...)");
            return string;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public boolean isNull(int i11) {
            throwIfClosed();
            Cursor cursorThrowIfNoRow = throwIfNoRow();
            throwIfInvalidColumn(cursorThrowIfNoRow, i11);
            return cursorThrowIfNoRow.isNull(i11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void reset() {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                cursor.close();
            }
            this.cursor = null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public boolean step() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SupportOtherAndroidSQLiteStatement extends SupportSQLiteStatement {

        @NotNull
        private final androidx.sqlite.p020db.SupportSQLiteStatement delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SupportOtherAndroidSQLiteStatement(@NotNull SupportSQLiteDatabase db2, @NotNull String sql) {
            super(db2, sql, null);
            C35645f0.m144276p(db2, "db");
            C35645f0.m144276p(sql, "sql");
            this.delegate = db2.compileStatement(sql);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindBlob */
        public void mo170252bindBlob(int i11, @NotNull byte[] value) {
            C35645f0.m144276p(value, "value");
            throwIfClosed();
            this.delegate.bindBlob(i11, value);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindText */
        public void mo170256bindText(int i11, @NotNull String value) {
            C35645f0.m144276p(value, "value");
            throwIfClosed();
            this.delegate.bindString(i11, value);
        }

        @Override // androidx.sqlite.SQLiteStatement, java.lang.AutoCloseable
        public void close() throws IOException {
            this.delegate.close();
            setClosed(true);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindDouble */
        public void mo170253bindDouble(int i11, double d11) {
            throwIfClosed();
            this.delegate.bindDouble(i11, d11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindLong */
        public void mo170254bindLong(int i11, long j11) {
            throwIfClosed();
            this.delegate.bindLong(i11, j11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: bindNull */
        public void mo170255bindNull(int i11) {
            throwIfClosed();
            this.delegate.bindNull(i11);
        }

        @Override // androidx.sqlite.SQLiteStatement
        /* renamed from: clearBindings */
        public void mo170257clearBindings() {
            throwIfClosed();
            this.delegate.clearBindings();
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public byte[] getBlob(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnCount() {
            throwIfClosed();
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public String getColumnName(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public int getColumnType(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public double getDouble(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public long getLong(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        @NotNull
        public String getText(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public boolean isNull(int i11) {
            throwIfClosed();
            SQLite.throwSQLiteException(21, "no row");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.sqlite.SQLiteStatement
        public boolean step() {
            throwIfClosed();
            this.delegate.execute();
            return false;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public void reset() {
        }
    }

    public /* synthetic */ SupportSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(supportSQLiteDatabase, str);
    }

    private SupportSQLiteStatement(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        this.f1769db = supportSQLiteDatabase;
        this.sql = str;
    }

    @NotNull
    public final SupportSQLiteDatabase getDb() {
        return this.f1769db;
    }

    @NotNull
    public final String getSql() {
        return this.sql;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final void setClosed(boolean z11) {
        this.isClosed = z11;
    }

    public final void throwIfClosed() {
        if (this.isClosed) {
            SQLite.throwSQLiteException(21, "statement is closed");
            throw new KotlinNothingValueException();
        }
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
