package p540e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import io.agora.rtc2.internal.CommonUtility;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SharedPreferencesC32779b implements SharedPreferences {

    /* renamed from: f */
    public static final String f126370f = "SP";

    /* renamed from: g */
    public static final byte[] f126371g = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: a */
    public final Context f126372a;

    /* renamed from: b */
    public final String f126373b;

    /* renamed from: c */
    public final int f126374c;

    /* renamed from: d */
    public boolean f126375d;

    /* renamed from: e */
    public String f126376e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e9.b$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f126377a;

        /* renamed from: b */
        public final boolean f126378b;

        /* renamed from: c */
        public final String f126379c;

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clear() {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor != null) {
                editor.apply();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a putBoolean(String key, boolean value) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putBoolean(key, value);
                return this;
            }
            try {
                this.f126377a.putBoolean(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a putFloat(String key, float value) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putFloat(key, value);
                return this;
            }
            try {
                this.f126377a.putFloat(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return false;
            }
            return editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a putInt(String key, int value) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putInt(key, value);
                return this;
            }
            try {
                this.f126377a.putInt(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a putLong(String key, long value) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putLong(key, value);
                return this;
            }
            try {
                this.f126377a.putLong(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a putString(String key, @Nullable String value) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putString(key, value);
                return this;
            }
            try {
                String str = this.f126379c;
                Charset charset = StandardCharsets.UTF_8;
                String strM133257e = SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(str, key.getBytes(charset)));
                if (value != null) {
                    value = SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, value.getBytes(charset)));
                }
                this.f126377a.putString(strM133257e, value);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a putStringSet(String key, @Nullable Set<String> values) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.putStringSet(key, values);
                return this;
            }
            try {
                String strM133257e = SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8)));
                if (values == null) {
                    this.f126377a.putStringSet(strM133257e, null);
                    return this;
                }
                HashSet hashSet = new HashSet();
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, it.next().getBytes(StandardCharsets.UTF_8))));
                }
                this.f126377a.putStringSet(strM133257e, hashSet);
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a remove(String key) {
            SharedPreferences.Editor editor = this.f126377a;
            if (editor == null) {
                return this;
            }
            if (!this.f126378b) {
                editor.remove(key);
                return this;
            }
            try {
                this.f126377a.remove(SharedPreferencesC32779b.m133257e(SharedPreferencesC32779b.m133256d(this.f126379c, key.getBytes(StandardCharsets.UTF_8))));
                return this;
            } catch (Exception e11) {
                e11.printStackTrace();
                return this;
            }
        }

        public a(SharedPreferences.Editor editor, boolean encrypt, String spKey) {
            this.f126377a = editor;
            this.f126378b = encrypt;
            this.f126379c = spKey;
        }
    }

    @NonNull
    /* renamed from: e */
    public static String m133257e(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i11 = 0; i11 < bytes.length; i11++) {
            byte b11 = bytes[i11];
            int i12 = i11 * 2;
            byte[] bArr2 = f126371g;
            bArr[i12] = bArr2[(b11 & 255) >>> 4];
            bArr[i12 + 1] = bArr2[b11 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: k */
    public static SharedPreferencesC32779b m133260k(@NonNull Context context, @NonNull String name) {
        return m133261l(context, name, 0);
    }

    /* renamed from: h */
    public SharedPreferencesC32779b m133264h() {
        this.f126375d = true;
        return this;
    }

    /* renamed from: c */
    public static byte[] m133255c(String key, byte[] ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), C37811a.f139583c));
        return cipher.doFinal(ciphertext);
    }

    /* renamed from: d */
    public static byte[] m133256d(String key, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(1, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), C37811a.f139583c));
        return cipher.doFinal(plaintext);
    }

    /* renamed from: l */
    public static SharedPreferencesC32779b m133261l(@NonNull Context context, @NonNull String name, int mode) {
        return new SharedPreferencesC32779b(context, name, mode);
    }

    @Nullable
    /* renamed from: f */
    public final SharedPreferences m133262f() {
        int columnIndex;
        if (!this.f126375d) {
            return this.f126372a.getSharedPreferences(this.f126373b, this.f126374c);
        }
        if (this.f126376e == null) {
            try {
                Cursor cursorQuery = this.f126372a.getContentResolver().query(Uri.parse(CommonUtility.PREFIX_URI + this.f126372a.getPackageName() + ".sp.provider/key/1"), new String[]{"aes_key"}, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("aes_key")) >= 0) {
                            this.f126376e = cursorQuery.getString(columnIndex);
                        }
                    } finally {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "获取 key 失败", e11);
            }
        }
        String str = this.f126376e;
        if (str == null) {
            C6335d.m22919d().m23008u().m22986L().mo22905d("SP", "获取 key 为空");
            return null;
        }
        try {
            return this.f126372a.getSharedPreferences(m133257e(m133256d(str, this.f126373b.getBytes(StandardCharsets.UTF_8))), this.f126374c);
        } catch (Exception e12) {
            e12.printStackTrace();
            C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "解码 name 失败", e12);
            return null;
        }
    }

    public SharedPreferencesC32779b(@NonNull Context context, @NonNull String name, int mode) {
        this.f126372a = context;
        this.f126373b = name;
        this.f126374c = mode;
    }

    /* renamed from: i */
    public static int m133258i(char ch2) {
        switch (ch2) {
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (ch2) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (ch2) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                return 0;
                        }
                }
        }
    }

    @NonNull
    /* renamed from: j */
    public static byte[] m133259j(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            char cCharAt = hex.charAt(i12);
            char cCharAt2 = hex.charAt(i12 + 1);
            bArr[i11] = (byte) (m133258i(cCharAt2) | (m133258i(cCharAt) << 4));
        }
        return bArr;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return false;
        }
        if (this.f126375d) {
            try {
                return sharedPreferencesM133262f.contains(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))));
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "contains(" + key + ")", e11);
                return false;
            }
        }
        return sharedPreferencesM133262f.contains(key);
    }

    @Override // android.content.SharedPreferences
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a edit() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f != null) {
            editorEdit = sharedPreferencesM133262f.edit();
        } else {
            editorEdit = null;
        }
        return new a(editorEdit, this.f126375d, this.f126376e);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return new HashMap();
        }
        if (this.f126375d) {
            try {
                HashMap map = new HashMap();
                for (Map.Entry<String, ?> entry : sharedPreferencesM133262f.getAll().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    byte[] bArrM133255c = m133255c(this.f126376e, m133259j(key));
                    Charset charset = StandardCharsets.UTF_8;
                    String str = new String(bArrM133255c, charset);
                    if (value instanceof String) {
                        value = new String(m133255c(this.f126376e, m133259j((String) value)), charset);
                    } else if (value instanceof Set) {
                        HashSet hashSet = new HashSet();
                        for (String str2 : (Set) value) {
                            if (str2 != null) {
                                str2 = new String(m133255c(this.f126376e, m133259j(str2)), StandardCharsets.UTF_8);
                            }
                            hashSet.add(str2);
                        }
                        value = map;
                    }
                    map.put(str, value);
                }
                return map;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getAll()", e11);
                return new HashMap();
            }
        }
        return sharedPreferencesM133262f.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return defValue;
        }
        if (this.f126375d) {
            try {
                return sharedPreferencesM133262f.getBoolean(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getBoolean(" + key + ", " + defValue + ")", e11);
                return defValue;
            }
        }
        return sharedPreferencesM133262f.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return defValue;
        }
        if (this.f126375d) {
            try {
                return sharedPreferencesM133262f.getFloat(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getFloat(" + key + ", " + defValue + ")", e11);
                return defValue;
            }
        }
        return sharedPreferencesM133262f.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return defValue;
        }
        if (this.f126375d) {
            try {
                return sharedPreferencesM133262f.getInt(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getInt(" + key + ", " + defValue + ")", e11);
                return defValue;
            }
        }
        return sharedPreferencesM133262f.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f == null) {
            return defValue;
        }
        if (this.f126375d) {
            try {
                return sharedPreferencesM133262f.getLong(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getLong(" + key + ", " + defValue + ")", e11);
                return defValue;
            }
        }
        return sharedPreferencesM133262f.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String key, @Nullable String defValue) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f != null) {
            if (this.f126375d) {
                try {
                    String str = this.f126376e;
                    Charset charset = StandardCharsets.UTF_8;
                    key = m133257e(m133256d(str, key.getBytes(charset)));
                    String string = sharedPreferencesM133262f.getString(key, null);
                    if (string != null) {
                        return new String(m133255c(this.f126376e, m133259j(string)), charset);
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getString(" + key + ", " + defValue + ")", e11);
                    return defValue;
                }
            } else {
                return sharedPreferencesM133262f.getString(key, defValue);
            }
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String key, @Nullable Set<String> defValues) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f != null) {
            if (this.f126375d) {
                try {
                    Set<String> stringSet = sharedPreferencesM133262f.getStringSet(m133257e(m133256d(this.f126376e, key.getBytes(StandardCharsets.UTF_8))), null);
                    HashSet hashSet = new HashSet();
                    if (stringSet != null) {
                        for (String str : stringSet) {
                            if (str != null) {
                                hashSet.add(new String(m133255c(this.f126376e, m133259j(str)), StandardCharsets.UTF_8));
                            }
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        return hashSet;
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().m22986L().mo22908e("SP", "getStringSet(" + key + ")", e11);
                    return defValues;
                }
            } else {
                return sharedPreferencesM133262f.getStringSet(key, defValues);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f != null) {
            sharedPreferencesM133262f.registerOnSharedPreferenceChangeListener(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM133262f = m133262f();
        if (sharedPreferencesM133262f != null) {
            sharedPreferencesM133262f.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }
}
