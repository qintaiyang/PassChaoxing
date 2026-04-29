package com.huawei.hms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import com.huawei.hms.common.sqlite.HMSCursorWrapper;
import com.huawei.hms.support.log.HMSLog;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    private static final String TAG = "DataHolder";
    public static final String TYPE_BOOLEAN = "type_boolean";
    public static final String TYPE_BYTE_ARRAY = "type_byte_array";
    public static final String TYPE_DOUBLE = "type_double";
    public static final String TYPE_FLOAT = "type_float";
    public static final String TYPE_INT = "type_int";
    public static final String TYPE_LONG = "type_long";
    public static final String TYPE_STRING = "type_string";
    private String[] columns;
    private Bundle columnsBundle;
    private CursorWindow[] cursorWindows;
    private int dataCount;
    private boolean isInstance;
    private boolean mClosed;
    private Bundle metadata;
    private int[] perCursorCounts;
    private int statusCode;
    private int version;
    public static final Parcelable.Creator<DataHolder> CREATOR = new DataHolderCreator();
    private static final Builder BUILDER = new DataHolderBuilderCreator(new String[0], null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        private String[] f102784a;

        /* renamed from: b */
        private final ArrayList<HashMap<String, Object>> f102785b;

        /* renamed from: c */
        private final String f102786c;

        /* renamed from: d */
        private final HashMap<Object, Integer> f102787d;

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder build(int i11) {
            return new DataHolder(this, i11, (Bundle) null);
        }

        private Builder(String[] strArr, String str) {
            Preconditions.checkNotNull(strArr, "builderColumnsP cannot be null");
            this.f102784a = strArr;
            this.f102785b = new ArrayList<>();
            this.f102786c = str;
            this.f102787d = new HashMap<>();
        }

        public DataHolder build(int i11, Bundle bundle) {
            return new DataHolder(this, i11, bundle, -1);
        }

        public Builder setDataForContentValuesHashMap(HashMap<String, Object> map) {
            int iIntValue;
            boolean z11;
            Object obj;
            Preconditions.checkNotNull(map, "contentValuesHashMap cannot be null");
            String str = this.f102786c;
            if (str == null || (obj = map.get(str)) == null) {
                iIntValue = 0;
                z11 = false;
            } else {
                Integer num = this.f102787d.get(obj);
                if (num != null) {
                    iIntValue = num.intValue();
                    z11 = true;
                } else {
                    this.f102787d.put(obj, Integer.valueOf(this.f102785b.size()));
                    iIntValue = 0;
                    z11 = false;
                }
            }
            if (!z11) {
                this.f102785b.add(map);
                return this;
            }
            this.f102785b.remove(iIntValue);
            this.f102785b.add(iIntValue, map);
            return this;
        }

        public Builder withRow(ContentValues contentValues) {
            Preconditions.checkNotNull(contentValues, "contentValues cannot be null");
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return setDataForContentValuesHashMap(map);
        }

        public Builder(String[] strArr, String str, DataHolderBuilderCreator dataHolderBuilderCreator) {
            this(strArr, null);
        }
    }

    private static CursorWindow[] getCursorWindows(HMSCursorWrapper hMSCursorWrapper) {
        int numRows;
        ArrayList arrayList = new ArrayList();
        try {
            int count = hMSCursorWrapper.getCount();
            CursorWindow window = hMSCursorWrapper.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                numRows = 0;
            } else {
                window.acquireReference();
                hMSCursorWrapper.setWindow(null);
                arrayList.add(window);
                numRows = window.getNumRows();
            }
            arrayList.addAll(iterCursorWrapper(hMSCursorWrapper, numRows, count));
            return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
        } catch (Throwable th2) {
            try {
                HMSLog.m112534e(TAG, "fail to getCursorWindows: " + th2.getMessage());
                return new CursorWindow[0];
            } finally {
                hMSCursorWrapper.close();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!this.mClosed) {
                for (CursorWindow cursorWindow : this.cursorWindows) {
                    cursorWindow.close();
                }
                this.mClosed = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final int getWindowIndex(int i11) {
        int[] iArr;
        int i12 = 0;
        Preconditions.checkArgument(i11 >= 0 || i11 < this.dataCount, "rowIndex is out of index:" + i11);
        while (true) {
            iArr = this.perCursorCounts;
            if (i12 >= iArr.length) {
                break;
            }
            if (i11 < iArr[i12]) {
                i12--;
                break;
            }
            i12++;
        }
        return i12 == iArr.length ? i12 - 1 : i12;
    }

    public final synchronized boolean isClosed() {
        return this.mClosed;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataHolderException extends RuntimeException {
        public DataHolderException(String str) {
            super(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String[] strArr) {
        return new Builder(strArr, (String) null);
    }

    private void checkAvailable(String str, int i11) {
        String str2;
        Bundle bundle = this.columnsBundle;
        if (bundle == null || !bundle.containsKey(str)) {
            str2 = "cannot find column: " + str;
        } else if (isClosed()) {
            str2 = "buffer has been closed";
        } else if (i11 < 0 || i11 >= this.dataCount) {
            str2 = "row is out of index:" + i11;
        } else {
            str2 = "";
        }
        Preconditions.checkArgument(str2.isEmpty(), str2);
    }

    public static DataHolder empty(int i11) {
        return new DataHolder(BUILDER, i11, (Bundle) null);
    }

    private static ArrayList<CursorWindow> iterCursorWindow(Builder builder, int i11, List list) {
        CursorWindow cursorWindow;
        boolean zPutValue;
        ArrayList<CursorWindow> arrayList = new ArrayList<>();
        CursorWindow cursorWindow2 = new CursorWindow((String) null);
        cursorWindow2.setNumColumns(builder.f102784a.length);
        arrayList.add(cursorWindow2);
        for (int i12 = 0; i12 < i11; i12++) {
            try {
                if (!cursorWindow2.allocRow()) {
                    HMSLog.m112531d(TAG, "Failed to allocate a row");
                    cursorWindow = new CursorWindow((String) null);
                    try {
                        cursorWindow.setStartPosition(i12);
                        cursorWindow.setNumColumns(builder.f102784a.length);
                        if (!cursorWindow.allocRow()) {
                            HMSLog.m112534e(TAG, "Failed to retry to allocate a row");
                            break;
                        }
                        arrayList.add(cursorWindow);
                        cursorWindow2 = cursorWindow;
                    } catch (RuntimeException unused) {
                        Iterator<CursorWindow> it = arrayList.iterator();
                        while (it.hasNext()) {
                            it.next().close();
                        }
                        HMSLog.m112537w(TAG, "iter CursorWindow failed, RuntimeException occured.");
                        cursorWindow2 = cursorWindow;
                    }
                }
                HashMap map = (HashMap) list.get(i12);
                zPutValue = true;
                for (int i13 = 0; i13 < builder.f102784a.length && (zPutValue = putValue(cursorWindow2, map.get(builder.f102784a[i13]), i12, i13)); i13++) {
                }
            } catch (RuntimeException unused2) {
                cursorWindow = cursorWindow2;
            }
            if (!zPutValue) {
                HMSLog.m112531d(TAG, "fail to put data for row " + i12);
                cursorWindow2.freeLastRow();
                CursorWindow cursorWindow3 = new CursorWindow((String) null);
                cursorWindow3.setStartPosition(i12);
                cursorWindow3.setNumColumns(builder.f102784a.length);
                arrayList.add(cursorWindow3);
                break;
            }
            continue;
        }
        return arrayList;
    }

    private static ArrayList<CursorWindow> iterCursorWrapper(HMSCursorWrapper hMSCursorWrapper, int i11, int i12) {
        ArrayList<CursorWindow> arrayList = new ArrayList<>();
        while (i11 < i12 && hMSCursorWrapper.moveToPosition(i11)) {
            CursorWindow window = hMSCursorWrapper.getWindow();
            if (window == null) {
                window = new CursorWindow((String) null);
                window.setStartPosition(i11);
                hMSCursorWrapper.fillWindow(i11, window);
            } else {
                window.acquireReference();
                hMSCursorWrapper.setWindow(null);
            }
            if (window.getNumRows() == 0) {
                break;
            }
            arrayList.add(window);
            i11 = window.getNumRows() + window.getStartPosition();
        }
        return arrayList;
    }

    private static boolean putValue(CursorWindow cursorWindow, Object obj, int i11, int i12) throws IllegalArgumentException {
        if (obj == null) {
            return cursorWindow.putNull(i11, i12);
        }
        if (obj instanceof Boolean) {
            return cursorWindow.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i11, i12);
        }
        if (obj instanceof Integer) {
            return cursorWindow.putLong(((Integer) obj).intValue(), i11, i12);
        }
        if (obj instanceof Long) {
            return cursorWindow.putLong(((Long) obj).longValue(), i11, i12);
        }
        if (obj instanceof Float) {
            return cursorWindow.putDouble(((Float) obj).floatValue(), i11, i12);
        }
        if (obj instanceof Double) {
            return cursorWindow.putDouble(((Double) obj).doubleValue(), i11, i12);
        }
        if (obj instanceof String) {
            return cursorWindow.putString((String) obj, i11, i12);
        }
        if (obj instanceof byte[]) {
            return cursorWindow.putBlob((byte[]) obj, i11, i12);
        }
        throw new IllegalArgumentException("unsupported type for column: " + obj);
    }

    public final void collectColumsAndCount() {
        this.columnsBundle = new Bundle();
        String[] strArr = this.columns;
        int i11 = 0;
        if (strArr == null || strArr.length == 0) {
            this.dataCount = 0;
            return;
        }
        int i12 = 0;
        while (true) {
            String[] strArr2 = this.columns;
            if (i12 >= strArr2.length) {
                break;
            }
            this.columnsBundle.putInt(strArr2[i12], i12);
            i12++;
        }
        CursorWindow[] cursorWindowArr = this.cursorWindows;
        if (cursorWindowArr == null || cursorWindowArr.length == 0) {
            this.dataCount = 0;
            return;
        }
        this.perCursorCounts = new int[cursorWindowArr.length];
        int startPosition = 0;
        while (true) {
            CursorWindow[] cursorWindowArr2 = this.cursorWindows;
            if (i11 >= cursorWindowArr2.length) {
                this.dataCount = startPosition;
                return;
            } else {
                this.perCursorCounts[i11] = startPosition;
                startPosition = cursorWindowArr2[i11].getStartPosition() + this.cursorWindows[i11].getNumRows();
                i11++;
            }
        }
    }

    public final void finalize() throws Throwable {
        if (this.isInstance && this.cursorWindows.length > 0 && !isClosed()) {
            close();
        }
        super.finalize();
    }

    public final int getCount() {
        return this.dataCount;
    }

    public final Bundle getMetadata() {
        return this.metadata;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final boolean hasColumn(String str) {
        return this.columnsBundle.containsKey(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        if (parcel == null) {
            return;
        }
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeStringArray(parcel, 1, this.columns, false);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.cursorWindows, i11, false);
        SafeParcelWriter.writeInt(parcel, 3, getStatusCode());
        SafeParcelWriter.writeBundle(parcel, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(parcel, 1000, this.version);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        if ((i11 & 1) != 0) {
            close();
        }
    }

    public DataHolder(int i11, String[] strArr, CursorWindow[] cursorWindowArr, int i12, Bundle bundle) {
        this.mClosed = false;
        this.isInstance = true;
        this.version = i11;
        this.columns = strArr;
        this.cursorWindows = cursorWindowArr;
        this.statusCode = i12;
        this.metadata = bundle;
        collectColumsAndCount();
    }

    public final void copyToBuffer(String str, int i11, int i12, CharArrayBuffer charArrayBuffer) {
        checkAvailable(str, i11);
        this.cursorWindows[i12].copyStringToBuffer(i11, this.columnsBundle.getInt(str), charArrayBuffer);
    }

    public final Object getValue(String str, int i11, int i12, String str2) {
        boolean z11;
        str2.getClass();
        z11 = true;
        switch (str2) {
            case "type_float":
                checkAvailable(str, i11);
                return Float.valueOf(this.cursorWindows[i12].getFloat(i11, this.columnsBundle.getInt(str)));
            case "type_boolean":
                checkAvailable(str, i11);
                if (this.cursorWindows[i12].getLong(i11, this.columnsBundle.getInt(str)) != 1) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case "type_int":
                checkAvailable(str, i11);
                return Integer.valueOf(this.cursorWindows[i12].getInt(i11, this.columnsBundle.getInt(str)));
            case "type_double":
                checkAvailable(str, i11);
                return Double.valueOf(this.cursorWindows[i12].getDouble(i11, this.columnsBundle.getInt(str)));
            case "type_long":
                checkAvailable(str, i11);
                return Long.valueOf(this.cursorWindows[i12].getLong(i11, this.columnsBundle.getInt(str)));
            case "type_string":
                checkAvailable(str, i11);
                return this.cursorWindows[i12].getString(i11, this.columnsBundle.getInt(str));
            case "type_byte_array":
                checkAvailable(str, i11);
                return this.cursorWindows[i12].getBlob(i11, this.columnsBundle.getInt(str));
            default:
                return null;
        }
    }

    public final boolean hasNull(String str, int i11, int i12) {
        checkAvailable(str, i11);
        if (this.cursorWindows[i12].getType(i11, this.columnsBundle.getInt(str)) == 0) {
            return true;
        }
        return false;
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i11, Bundle bundle) {
        Preconditions.checkNotNull(strArr, "columnsP cannot be null");
        Preconditions.checkNotNull(cursorWindowArr, "cursorWindowP cannot be null");
        this.mClosed = false;
        this.isInstance = true;
        this.version = 1;
        this.columns = strArr;
        this.cursorWindows = cursorWindowArr;
        this.statusCode = i11;
        this.metadata = bundle;
        collectColumsAndCount();
    }

    private static CursorWindow[] getCursorWindows(Builder builder, int i11) {
        if (builder.f102784a.length != 0) {
            if (i11 < 0 || i11 >= builder.f102785b.size()) {
                i11 = builder.f102785b.size();
            }
            ArrayList<CursorWindow> arrayListIterCursorWindow = iterCursorWindow(builder, i11, builder.f102785b.subList(0, i11));
            return (CursorWindow[]) arrayListIterCursorWindow.toArray(new CursorWindow[arrayListIterCursorWindow.size()]);
        }
        return new CursorWindow[0];
    }

    private DataHolder(HMSCursorWrapper hMSCursorWrapper, int i11, Bundle bundle) {
        this(hMSCursorWrapper.getColumnNames(), getCursorWindows(hMSCursorWrapper), i11, bundle);
    }

    public DataHolder(Cursor cursor, int i11, Bundle bundle) {
        this(new HMSCursorWrapper(cursor), i11, bundle);
    }

    private DataHolder(Builder builder, int i11, Bundle bundle) {
        this(builder.f102784a, getCursorWindows(builder, -1), i11, (Bundle) null);
    }

    private DataHolder(Builder builder, int i11, Bundle bundle, int i12) {
        this(builder.f102784a, getCursorWindows(builder, -1), i11, bundle);
    }
}
