package com.tencent.p447mm.opensdk.openapi;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.tencent.p447mm.opensdk.utils.C30372c;
import com.tencent.p447mm.opensdk.utils.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class MMSharedPreferences implements SharedPreferences {
    private static final String TAG = "MicroMsg.SDK.SharedPreferences";

    /* renamed from: cr */
    private final ContentResolver f115597cr;
    private final String[] columns = {"_id", "key", "type", "value"};
    private final HashMap<String, Object> values = new HashMap<>();
    private REditor editor = null;

    public static class REditor implements SharedPreferences.Editor {

        /* renamed from: cr */
        private ContentResolver f115598cr;
        private Map<String, Object> values = new HashMap();
        private Set<String> remove = new HashSet();
        private boolean clear = false;

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.clear = true;
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x003f A[SYNTHETIC] */
        @Override // android.content.SharedPreferences.Editor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean commit() {
            String str;
            ContentValues contentValues = new ContentValues();
            if (this.clear) {
                this.f115598cr.delete(C30372c.b.CONTENT_URI, null, null);
                this.clear = false;
            }
            Iterator<String> it = this.remove.iterator();
            while (it.hasNext()) {
                this.f115598cr.delete(C30372c.b.CONTENT_URI, "key = ?", new String[]{it.next()});
            }
            Iterator<Map.Entry<String, Object>> it2 = this.values.entrySet().iterator();
            while (true) {
                int i11 = 1;
                if (!it2.hasNext()) {
                    return true;
                }
                Map.Entry<String, Object> next = it2.next();
                Object value = next.getValue();
                if (value == null) {
                    str = "unresolve failed, null value";
                } else {
                    if (!(value instanceof Integer)) {
                        if (value instanceof Long) {
                            i11 = 2;
                        } else if (value instanceof String) {
                            i11 = 3;
                        } else if (value instanceof Boolean) {
                            i11 = 4;
                        } else if (value instanceof Float) {
                            i11 = 5;
                        } else if (value instanceof Double) {
                            i11 = 6;
                        } else {
                            str = "unresolve failed, unknown type=" + value.getClass().toString();
                        }
                    }
                    if (i11 == 0) {
                        contentValues.put("type", Integer.valueOf(i11));
                        contentValues.put("value", value.toString());
                        this.f115598cr.update(C30372c.b.CONTENT_URI, contentValues, "key = ?", new String[]{next.getKey()});
                    }
                }
                Log.m122979e("MicroMsg.SDK.PluginProvider.Resolver", str);
                i11 = 0;
                if (i11 == 0) {
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z11) {
            this.values.put(str, Boolean.valueOf(z11));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f11) {
            this.values.put(str, Float.valueOf(f11));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i11) {
            this.values.put(str, Integer.valueOf(i11));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j11) {
            this.values.put(str, Long.valueOf(j11));
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            this.values.put(str, str2);
            this.remove.remove(str);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.remove.add(str);
            return this;
        }

        public REditor(ContentResolver contentResolver) {
            this.f115598cr = contentResolver;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
        }
    }

    private Object getValue(String str) {
        try {
            Cursor cursorQuery = this.f115597cr.query(C30372c.b.CONTENT_URI, this.columns, "key = ?", new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            Object objM122986a = cursorQuery.moveToFirst() ? C30372c.a.m122986a(cursorQuery.getInt(cursorQuery.getColumnIndex("type")), cursorQuery.getString(cursorQuery.getColumnIndex("value"))) : null;
            cursorQuery.close();
            return objM122986a;
        } catch (Exception e11) {
            Log.m122979e(TAG, "getValue exception:" + e11.getMessage());
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return null;
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        if (this.editor == null) {
            this.editor = new REditor(this.f115597cr);
        }
        return this.editor;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        try {
            Cursor cursorQuery = this.f115597cr.query(C30372c.b.CONTENT_URI, this.columns, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("key");
            int columnIndex2 = cursorQuery.getColumnIndex("type");
            int columnIndex3 = cursorQuery.getColumnIndex("value");
            while (cursorQuery.moveToNext()) {
                this.values.put(cursorQuery.getString(columnIndex), C30372c.a.m122986a(cursorQuery.getInt(columnIndex2), cursorQuery.getString(columnIndex3)));
            }
            cursorQuery.close();
            return this.values;
        } catch (Exception e11) {
            Log.m122979e(TAG, "getAll exception:" + e11.getMessage());
            return this.values;
        }
    }

    public MMSharedPreferences(Context context) {
        this.f115597cr = context.getContentResolver();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (getValue(str) != null) {
            return true;
        }
        return false;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z11) {
        Object value = getValue(str);
        if (value != null && (value instanceof Boolean)) {
            return ((Boolean) value).booleanValue();
        }
        return z11;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f11) {
        Object value = getValue(str);
        if (value != null && (value instanceof Float)) {
            return ((Float) value).floatValue();
        }
        return f11;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i11) {
        Object value = getValue(str);
        if (value != null && (value instanceof Integer)) {
            return ((Integer) value).intValue();
        }
        return i11;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j11) {
        Object value = getValue(str);
        if (value != null && (value instanceof Long)) {
            return ((Long) value).longValue();
        }
        return j11;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object value = getValue(str);
        if (value != null && (value instanceof String)) {
            return (String) value;
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }
}
