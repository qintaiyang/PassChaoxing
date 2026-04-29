package androidx.test.espresso.matcher;

import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.hamcrest.SelfDescribing;
import org.hamcrest.StringDescription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CursorMatchers {
    private static final int COLUMN_NOT_FOUND = -1;
    private static final int MULTIPLE_COLUMNS_FOUND = -2;
    private static final int USE_COLUMN_PICKER = -3;
    private static final CursorDataRetriever<byte[]> BLOB_MATCHER_APPLIER = new CursorDataRetriever<byte[]>() { // from class: androidx.test.espresso.matcher.CursorMatchers.1
        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Blob");
        }

        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public byte[] getData(Cursor cursor, int i11) {
            return cursor.getBlob(i11);
        }
    };
    private static final CursorDataRetriever<Long> LONG_MATCHER_APPLIER = new CursorDataRetriever<Long>() { // from class: androidx.test.espresso.matcher.CursorMatchers.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public Long getData(Cursor cursor, int i11) {
            return Long.valueOf(cursor.getLong(i11));
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Long");
        }
    };
    private static final CursorDataRetriever<Short> SHORT_MATCHER_APPLIER = new CursorDataRetriever<Short>() { // from class: androidx.test.espresso.matcher.CursorMatchers.3
        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Short");
        }

        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public Short getData(Cursor cursor, int i11) {
            return Short.valueOf(cursor.getShort(i11));
        }
    };
    private static final CursorDataRetriever<Integer> INT_MATCHER_APPLIER = new CursorDataRetriever<Integer>() { // from class: androidx.test.espresso.matcher.CursorMatchers.4
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public Integer getData(Cursor cursor, int i11) {
            return Integer.valueOf(cursor.getInt(i11));
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Int");
        }
    };
    private static final CursorDataRetriever<Float> FLOAT_MATCHER_APPLIER = new CursorDataRetriever<Float>() { // from class: androidx.test.espresso.matcher.CursorMatchers.5
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public Float getData(Cursor cursor, int i11) {
            return Float.valueOf(cursor.getFloat(i11));
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Float");
        }
    };
    private static final CursorDataRetriever<Double> DOUBLE_MATCHER_APPLIER = new CursorDataRetriever<Double>() { // from class: androidx.test.espresso.matcher.CursorMatchers.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public Double getData(Cursor cursor, int i11) {
            return Double.valueOf(cursor.getDouble(i11));
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with Double");
        }
    };
    private static final CursorDataRetriever<String> STRING_MATCHER_APPLIER = new CursorDataRetriever<String>() { // from class: androidx.test.espresso.matcher.CursorMatchers.7
        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with String");
        }

        @Override // androidx.test.espresso.matcher.CursorMatchers.CursorDataRetriever
        public String getData(Cursor cursor, int i11) {
            return cursor.getString(i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CursorDataRetriever<T> extends SelfDescribing {
        T getData(Cursor cursor, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CursorMatcher extends BoundedMatcher<Object, Cursor> {
        private boolean checkColumns;
        private final int columnIndex;
        private final Matcher<String> columnNameMatcher;
        private final CursorDataRetriever<?> cursorDataRetriever;
        private final Matcher<?> valueMatcher;

        @Override // androidx.test.espresso.matcher.BoundedMatcher
        public boolean matchesSafely(Cursor cursor) {
            int iFindColumnIndex = this.columnIndex;
            StringDescription stringDescription = new StringDescription();
            if (iFindColumnIndex < 0 && (iFindColumnIndex = CursorMatchers.findColumnIndex(this.columnNameMatcher, cursor)) < 0) {
                if (iFindColumnIndex == -2) {
                    stringDescription.appendText("Multiple columns in ").appendValue(cursor.getColumnNames()).appendText(" match ").appendDescriptionOf(this.columnNameMatcher);
                } else {
                    stringDescription.appendText("Couldn't find column in ").appendValue(cursor.getColumnNames()).appendText(" matching ").appendDescriptionOf(this.columnNameMatcher);
                }
                if (this.checkColumns) {
                    throw new IllegalArgumentException(stringDescription.toString());
                }
                return false;
            }
            try {
                Object data = this.cursorDataRetriever.getData(cursor, iFindColumnIndex);
                boolean zMatches = this.valueMatcher.matches(data);
                if (zMatches) {
                    return zMatches;
                }
                stringDescription.appendText("value at column ").appendValue(Integer.valueOf(iFindColumnIndex)).appendText(" ");
                this.valueMatcher.describeMismatch(data, stringDescription);
                return zMatches;
            } catch (CursorIndexOutOfBoundsException e11) {
                stringDescription.appendText("Column index ").appendValue(Integer.valueOf(iFindColumnIndex)).appendText(" is invalid");
                if (this.checkColumns) {
                    throw new IllegalArgumentException(stringDescription.toString(), e11);
                }
                return false;
            }
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("an instance of android.database.Cursor and Rows with column: ");
            int i11 = this.columnIndex;
            if (i11 < 0) {
                this.columnNameMatcher.describeTo(description);
            } else {
                description.appendText("index = " + i11);
            }
            description.appendText(" ").appendDescriptionOf(this.cursorDataRetriever).appendText(" matching ").appendDescriptionOf(this.valueMatcher);
        }

        public CursorMatcher withStrictColumnChecks(boolean z11) {
            this.checkColumns = z11;
            return this;
        }

        private CursorMatcher(int i11, Matcher<?> matcher, CursorDataRetriever<?> cursorDataRetriever) {
            super(Cursor.class);
            this.checkColumns = false;
            Preconditions.checkArgument(i11 >= 0);
            this.columnIndex = i11;
            this.valueMatcher = (Matcher) Preconditions.checkNotNull(matcher);
            this.cursorDataRetriever = (CursorDataRetriever) Preconditions.checkNotNull(cursorDataRetriever);
            this.columnNameMatcher = null;
        }

        private CursorMatcher(Matcher<String> matcher, Matcher<?> matcher2, CursorDataRetriever<?> cursorDataRetriever) {
            super(Cursor.class);
            this.checkColumns = false;
            this.columnNameMatcher = (Matcher) Preconditions.checkNotNull(matcher);
            this.valueMatcher = (Matcher) Preconditions.checkNotNull(matcher2);
            this.cursorDataRetriever = (CursorDataRetriever) Preconditions.checkNotNull(cursorDataRetriever);
            this.columnIndex = -3;
        }
    }

    public static CursorMatcher withRowBlob(int i11, Matcher<byte[]> matcher) {
        return new CursorMatcher(i11, matcher, BLOB_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowDouble(int i11, double d11) {
        return withRowDouble(i11, (Matcher<Double>) Matchers.m158112is(Double.valueOf(d11)));
    }

    public static CursorMatcher withRowFloat(int i11, float f11) {
        return withRowFloat(i11, (Matcher<Float>) Matchers.m158112is(Float.valueOf(f11)));
    }

    public static CursorMatcher withRowInt(int i11, int i12) {
        return withRowInt(i11, (Matcher<Integer>) Matchers.m158112is(Integer.valueOf(i12)));
    }

    public static CursorMatcher withRowLong(int i11, long j11) {
        return withRowLong(i11, (Matcher<Long>) Matchers.m158112is(Long.valueOf(j11)));
    }

    public static CursorMatcher withRowShort(int i11, Matcher<Short> matcher) {
        return new CursorMatcher(i11, matcher, SHORT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowString(int i11, String str) {
        return withRowString(i11, (Matcher<String>) Matchers.m158112is(str));
    }

    public static CursorMatcher withRowBlob(int i11, byte[] bArr) {
        return withRowBlob(i11, (Matcher<byte[]>) Matchers.m158112is(bArr));
    }

    public static CursorMatcher withRowDouble(int i11, Matcher<Double> matcher) {
        return new CursorMatcher(i11, matcher, DOUBLE_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowFloat(int i11, Matcher<Float> matcher) {
        return new CursorMatcher(i11, matcher, FLOAT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowInt(int i11, Matcher<Integer> matcher) {
        return new CursorMatcher(i11, matcher, INT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowLong(int i11, Matcher<Long> matcher) {
        return new CursorMatcher(i11, matcher, LONG_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowShort(int i11, short s11) {
        return withRowShort(i11, (Matcher<Short>) Matchers.m158112is(Short.valueOf(s11)));
    }

    public static CursorMatcher withRowString(int i11, Matcher<String> matcher) {
        return new CursorMatcher(i11, matcher, STRING_MATCHER_APPLIER);
    }

    private CursorMatchers() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findColumnIndex(Matcher<String> matcher, Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        int i11 = -1;
        for (int i12 = 0; i12 < columnNames.length; i12++) {
            if (matcher.matches(columnNames[i12])) {
                if (i11 == -1) {
                    i11 = i12;
                } else {
                    return -2;
                }
            }
        }
        return i11;
    }

    public static CursorMatcher withRowBlob(String str, Matcher<byte[]> matcher) {
        return withRowBlob((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowDouble(String str, double d11) {
        return withRowDouble(str, (Matcher<Double>) Matchers.m158112is(Double.valueOf(d11)));
    }

    public static CursorMatcher withRowFloat(String str, float f11) {
        return withRowFloat(str, (Matcher<Float>) Matchers.m158112is(Float.valueOf(f11)));
    }

    public static CursorMatcher withRowInt(String str, int i11) {
        return withRowInt(str, (Matcher<Integer>) Matchers.m158112is(Integer.valueOf(i11)));
    }

    public static CursorMatcher withRowLong(String str, long j11) {
        return withRowLong(str, (Matcher<Long>) Matchers.m158112is(Long.valueOf(j11)));
    }

    public static CursorMatcher withRowShort(String str, Matcher<Short> matcher) {
        return withRowShort((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowString(String str, String str2) {
        return withRowString((Matcher<String>) Matchers.m158112is(str), (Matcher<String>) Matchers.m158112is(str2));
    }

    public static CursorMatcher withRowBlob(String str, byte[] bArr) {
        return withRowBlob((Matcher<String>) Matchers.m158112is(str), (Matcher<byte[]>) Matchers.m158112is(bArr));
    }

    public static CursorMatcher withRowDouble(String str, Matcher<Double> matcher) {
        return withRowDouble((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowFloat(String str, Matcher<Float> matcher) {
        return withRowFloat((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowInt(String str, Matcher<Integer> matcher) {
        return withRowInt((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowLong(String str, Matcher<Long> matcher) {
        return withRowLong((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowShort(String str, short s11) {
        return withRowShort(str, (Matcher<Short>) Matchers.m158112is(Short.valueOf(s11)));
    }

    public static CursorMatcher withRowString(String str, Matcher<String> matcher) {
        return withRowString((Matcher<String>) Matchers.m158112is(str), matcher);
    }

    public static CursorMatcher withRowBlob(Matcher<String> matcher, Matcher<byte[]> matcher2) {
        return new CursorMatcher(matcher, matcher2, BLOB_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowDouble(Matcher<String> matcher, Matcher<Double> matcher2) {
        return new CursorMatcher(matcher, matcher2, DOUBLE_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowFloat(Matcher<String> matcher, Matcher<Float> matcher2) {
        return new CursorMatcher(matcher, matcher2, FLOAT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowInt(Matcher<String> matcher, Matcher<Integer> matcher2) {
        return new CursorMatcher(matcher, matcher2, INT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowLong(Matcher<String> matcher, Matcher<Long> matcher2) {
        return new CursorMatcher(matcher, matcher2, LONG_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowShort(Matcher<String> matcher, Matcher<Short> matcher2) {
        return new CursorMatcher(matcher, matcher2, SHORT_MATCHER_APPLIER);
    }

    public static CursorMatcher withRowString(Matcher<String> matcher, Matcher<String> matcher2) {
        return new CursorMatcher(matcher, matcher2, STRING_MATCHER_APPLIER);
    }
}
