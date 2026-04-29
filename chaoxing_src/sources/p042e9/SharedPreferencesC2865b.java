package p042e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.location.LocationRequestCompat;
import com.chaoxing.android.content.SpProvider;
import com.chaoxing.android.log.d;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SharedPreferencesC2865b implements SharedPreferences {

    /* renamed from: f */
    public static final String f3821f = "SP";

    /* renamed from: g */
    public static final byte[] f3822g = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: a */
    public final Context f3823a;

    /* renamed from: b */
    public final String f3824b;

    /* renamed from: c */
    public final int f3825c;

    /* renamed from: d */
    public boolean f3826d;

    /* renamed from: e */
    public String f3827e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e9.b$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f3828a;

        /* renamed from: b */
        public final boolean f3829b;

        /* renamed from: c */
        public final String f3830c;

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clear() {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor != null) {
                editor.apply();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a putBoolean(String key, boolean value) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putBoolean(key, value);
                return this;
            }
            try {
                this.f3828a.putBoolean(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a putFloat(String key, float value) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putFloat(key, value);
                return this;
            }
            try {
                this.f3828a.putFloat(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return false;
            }
            return editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a putInt(String key, int value) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putInt(key, value);
                return this;
            }
            try {
                this.f3828a.putInt(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a putLong(String key, long value) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putLong(key, value);
                return this;
            }
            try {
                this.f3828a.putLong(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a putString(String key, @Nullable String value) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putString(key, value);
                return this;
            }
            try {
                String str = this.f3830c;
                Charset charset = StandardCharsets.UTF_8;
                String strM4122e = SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(str, key.getBytes(charset)));
                if (value != null) {
                    value = SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, value.getBytes(charset)));
                }
                this.f3828a.putString(strM4122e, value);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a putStringSet(String key, @Nullable Set<String> values) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.putStringSet(key, values);
                return this;
            }
            try {
                String strM4122e = SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8)));
                if (values == null) {
                    this.f3828a.putStringSet(strM4122e, null);
                    return this;
                }
                HashSet hashSet = new HashSet();
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, it.next().getBytes(StandardCharsets.UTF_8))));
                }
                this.f3828a.putStringSet(strM4122e, hashSet);
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a remove(String key) {
            SharedPreferences.Editor editor = this.f3828a;
            if (editor == null) {
                return this;
            }
            if (!this.f3829b) {
                editor.remove(key);
                return this;
            }
            try {
                this.f3828a.remove(SharedPreferencesC2865b.m4122e(SharedPreferencesC2865b.m4121d(this.f3830c, key.getBytes(StandardCharsets.UTF_8))));
                return this;
            } catch (Exception e2) {
                e2.printStackTrace();
                return this;
            }
        }

        public a(SharedPreferences.Editor editor, boolean encrypt, String spKey) {
            this.f3828a = editor;
            this.f3829b = encrypt;
            this.f3830c = spKey;
        }
    }

    @NonNull
    /* renamed from: e */
    public static String m4122e(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i2 = 0; i2 < bytes.length; i2++) {
            byte b2 = bytes[i2];
            int i3 = i2 * 2;
            byte[] bArr2 = f3822g;
            bArr[i3] = bArr2[(b2 & 255) >>> 4];
            bArr[i3 + 1] = bArr2[b2 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: k */
    public static SharedPreferencesC2865b m4125k(@NonNull Context context, @NonNull String name) {
        return m4126l(context, name, 0);
    }

    /* renamed from: h */
    public SharedPreferencesC2865b m4129h() {
        this.f3826d = true;
        return this;
    }

    /* renamed from: c */
    public static byte[] m4120c(String key, byte[] ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(ciphertext);
    }

    /* renamed from: d */
    public static byte[] m4121d(String key, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(plaintext);
    }

    /* renamed from: l */
    public static SharedPreferencesC2865b m4126l(@NonNull Context context, @NonNull String name, int mode) {
        return new SharedPreferencesC2865b(context, name, mode);
    }

    @Nullable
    /* renamed from: f */
    public final SharedPreferences m4127f() {
        int columnIndex;
        if (!this.f3826d) {
            return this.f3823a.getSharedPreferences(this.f3824b, this.f3825c);
        }
        if (this.f3827e == null) {
            try {
                Cursor cursorQuery = this.f3823a.getContentResolver().query(Uri.parse("content://" + this.f3823a.getPackageName() + ".sp.provider/key/1"), new String[]{SpProvider.f3704f}, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex(SpProvider.f3704f)) >= 0) {
                            this.f3827e = cursorQuery.getString(columnIndex);
                        }
                    } finally {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "获取 key 失败", e2);
            }
        }
        String str = this.f3827e;
        if (str == null) {
            d.d().u().L().d(f3821f, "获取 key 为空");
            return null;
        }
        try {
            return this.f3823a.getSharedPreferences(m4122e(m4121d(str, this.f3824b.getBytes(StandardCharsets.UTF_8))), this.f3825c);
        } catch (Exception e3) {
            e3.printStackTrace();
            d.d().u().L().e(f3821f, "解码 name 失败", e3);
            return null;
        }
    }

    public SharedPreferencesC2865b(@NonNull Context context, @NonNull String name, int mode) {
        this.f3823a = context;
        this.f3824b = name;
        this.f3825c = mode;
    }

    /* renamed from: i */
    public static int m4123i(char ch) {
        switch (ch) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                return 1;
            case '2':
                return 2;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                return 3;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                return 4;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                return 5;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                return 6;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (ch) {
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                        return 10;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        return 11;
                    case ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL /* 67 */:
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (ch) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case TypedValues.TYPE_TARGET /* 101 */:
                                return 14;
                            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
                                return 15;
                            default:
                                return 0;
                        }
                }
        }
    }

    @NonNull
    /* renamed from: j */
    public static byte[] m4124j(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            char cCharAt = hex.charAt(i3);
            char cCharAt2 = hex.charAt(i3 + 1);
            bArr[i2] = (byte) (m4123i(cCharAt2) | (m4123i(cCharAt) << 4));
        }
        return bArr;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return false;
        }
        if (this.f3826d) {
            try {
                return sharedPreferencesM4127f.contains(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))));
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "contains(" + key + ")", e2);
                return false;
            }
        }
        return sharedPreferencesM4127f.contains(key);
    }

    @Override // android.content.SharedPreferences
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a edit() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f != null) {
            editorEdit = sharedPreferencesM4127f.edit();
        } else {
            editorEdit = null;
        }
        return new a(editorEdit, this.f3826d, this.f3827e);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return new HashMap();
        }
        if (this.f3826d) {
            try {
                HashMap map = new HashMap();
                for (Map.Entry<String, ?> entry : sharedPreferencesM4127f.getAll().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    byte[] bArrM4120c = m4120c(this.f3827e, m4124j(key));
                    Charset charset = StandardCharsets.UTF_8;
                    String str = new String(bArrM4120c, charset);
                    if (value instanceof String) {
                        value = new String(m4120c(this.f3827e, m4124j((String) value)), charset);
                    } else if (value instanceof Set) {
                        HashSet hashSet = new HashSet();
                        for (String str2 : (Set) value) {
                            if (str2 != null) {
                                str2 = new String(m4120c(this.f3827e, m4124j(str2)), StandardCharsets.UTF_8);
                            }
                            hashSet.add(str2);
                        }
                        value = map;
                    }
                    map.put(str, value);
                }
                return map;
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "getAll()", e2);
                return new HashMap();
            }
        }
        return sharedPreferencesM4127f.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return defValue;
        }
        if (this.f3826d) {
            try {
                return sharedPreferencesM4127f.getBoolean(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "getBoolean(" + key + ", " + defValue + ")", e2);
                return defValue;
            }
        }
        return sharedPreferencesM4127f.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return defValue;
        }
        if (this.f3826d) {
            try {
                return sharedPreferencesM4127f.getFloat(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "getFloat(" + key + ", " + defValue + ")", e2);
                return defValue;
            }
        }
        return sharedPreferencesM4127f.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return defValue;
        }
        if (this.f3826d) {
            try {
                return sharedPreferencesM4127f.getInt(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "getInt(" + key + ", " + defValue + ")", e2);
                return defValue;
            }
        }
        return sharedPreferencesM4127f.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f == null) {
            return defValue;
        }
        if (this.f3826d) {
            try {
                return sharedPreferencesM4127f.getLong(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e2) {
                d.d().u().L().e(f3821f, "getLong(" + key + ", " + defValue + ")", e2);
                return defValue;
            }
        }
        return sharedPreferencesM4127f.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String key, @Nullable String defValue) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f != null) {
            if (this.f3826d) {
                try {
                    String str = this.f3827e;
                    Charset charset = StandardCharsets.UTF_8;
                    key = m4122e(m4121d(str, key.getBytes(charset)));
                    String string = sharedPreferencesM4127f.getString(key, null);
                    if (string != null) {
                        return new String(m4120c(this.f3827e, m4124j(string)), charset);
                    }
                } catch (Exception e2) {
                    d.d().u().L().e(f3821f, "getString(" + key + ", " + defValue + ")", e2);
                    return defValue;
                }
            } else {
                return sharedPreferencesM4127f.getString(key, defValue);
            }
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String key, @Nullable Set<String> defValues) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f != null) {
            if (this.f3826d) {
                try {
                    Set<String> stringSet = sharedPreferencesM4127f.getStringSet(m4122e(m4121d(this.f3827e, key.getBytes(StandardCharsets.UTF_8))), null);
                    HashSet hashSet = new HashSet();
                    if (stringSet != null) {
                        for (String str : stringSet) {
                            if (str != null) {
                                hashSet.add(new String(m4120c(this.f3827e, m4124j(str)), StandardCharsets.UTF_8));
                            }
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        return hashSet;
                    }
                } catch (Exception e2) {
                    d.d().u().L().e(f3821f, "getStringSet(" + key + ")", e2);
                    return defValues;
                }
            } else {
                return sharedPreferencesM4127f.getStringSet(key, defValues);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f != null) {
            sharedPreferencesM4127f.registerOnSharedPreferenceChangeListener(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM4127f = m4127f();
        if (sharedPreferencesM4127f != null) {
            sharedPreferencesM4127f.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }
}
