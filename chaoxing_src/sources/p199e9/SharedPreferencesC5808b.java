package p199e9;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import p179d1.InterfaceC5687r;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SharedPreferencesC5808b implements SharedPreferences {

    /* renamed from: f */
    public static final String f18229f = "SP";

    /* renamed from: g */
    public static final byte[] f18230g = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: a */
    public final Context f18231a;

    /* renamed from: b */
    public final String f18232b;

    /* renamed from: c */
    public final int f18233c;

    /* renamed from: d */
    public boolean f18234d;

    /* renamed from: e */
    public String f18235e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e9.b$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f18236a;

        /* renamed from: b */
        public final boolean f18237b;

        /* renamed from: c */
        public final String f18238c;

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clear() {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor != null) {
                editor.apply();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a putBoolean(String key, boolean value) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putBoolean(key, value);
                return this;
            }
            try {
                this.f18236a.putBoolean(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a putFloat(String key, float value) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putFloat(key, value);
                return this;
            }
            try {
                this.f18236a.putFloat(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return false;
            }
            return editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a putInt(String key, int value) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putInt(key, value);
                return this;
            }
            try {
                this.f18236a.putInt(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a putLong(String key, long value) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putLong(key, value);
                return this;
            }
            try {
                this.f18236a.putLong(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8))), value);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a putString(String key, @Nullable String value) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putString(key, value);
                return this;
            }
            try {
                String str = this.f18238c;
                Charset charset = StandardCharsets.UTF_8;
                String strM19570e = SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(str, key.getBytes(charset)));
                if (value != null) {
                    value = SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, value.getBytes(charset)));
                }
                this.f18236a.putString(strM19570e, value);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a putStringSet(String key, @Nullable Set<String> values) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.putStringSet(key, values);
                return this;
            }
            try {
                String strM19570e = SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8)));
                if (values == null) {
                    this.f18236a.putStringSet(strM19570e, null);
                    return this;
                }
                HashSet hashSet = new HashSet();
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, it.next().getBytes(StandardCharsets.UTF_8))));
                }
                this.f18236a.putStringSet(strM19570e, hashSet);
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a remove(String key) {
            SharedPreferences.Editor editor = this.f18236a;
            if (editor == null) {
                return this;
            }
            if (!this.f18237b) {
                editor.remove(key);
                return this;
            }
            try {
                this.f18236a.remove(SharedPreferencesC5808b.m19570e(SharedPreferencesC5808b.m19569d(this.f18238c, key.getBytes(StandardCharsets.UTF_8))));
                return this;
            } catch (Exception e10) {
                e10.printStackTrace();
                return this;
            }
        }

        public a(SharedPreferences.Editor editor, boolean encrypt, String spKey) {
            this.f18236a = editor;
            this.f18237b = encrypt;
            this.f18238c = spKey;
        }
    }

    @NonNull
    /* renamed from: e */
    public static String m19570e(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i9 = 0; i9 < bytes.length; i9++) {
            byte b2 = bytes[i9];
            int i10 = i9 * 2;
            byte[] bArr2 = f18230g;
            bArr[i10] = bArr2[(b2 & 255) >>> 4];
            bArr[i10 + 1] = bArr2[b2 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: k */
    public static SharedPreferencesC5808b m19573k(@NonNull Context context, @NonNull String name) {
        return m19574l(context, name, 0);
    }

    /* renamed from: h */
    public SharedPreferencesC5808b m19577h() {
        this.f18234d = true;
        return this;
    }

    /* renamed from: c */
    public static byte[] m19568c(String key, byte[] ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(ciphertext);
    }

    /* renamed from: d */
    public static byte[] m19569d(String key, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(plaintext);
    }

    /* renamed from: l */
    public static SharedPreferencesC5808b m19574l(@NonNull Context context, @NonNull String name, int mode) {
        return new SharedPreferencesC5808b(context, name, mode);
    }

    @Nullable
    /* renamed from: f */
    public final SharedPreferences m19575f() {
        int columnIndex;
        if (!this.f18234d) {
            return this.f18231a.getSharedPreferences(this.f18232b, this.f18233c);
        }
        if (this.f18235e == null) {
            try {
                Cursor cursorQuery = this.f18231a.getContentResolver().query(Uri.parse("content://" + this.f18231a.getPackageName() + ".sp.provider/key/1"), new String[]{SpProvider.f17193f}, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex(SpProvider.f17193f)) >= 0) {
                            this.f18235e = cursorQuery.getString(columnIndex);
                        }
                    } finally {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e10) {
                d.d().u().L().e("SP", "获取 key 失败", e10);
            }
        }
        String str = this.f18235e;
        if (str == null) {
            d.d().u().L().d("SP", "获取 key 为空");
            return null;
        }
        try {
            return this.f18231a.getSharedPreferences(m19570e(m19569d(str, this.f18232b.getBytes(StandardCharsets.UTF_8))), this.f18233c);
        } catch (Exception e11) {
            e11.printStackTrace();
            d.d().u().L().e("SP", "解码 name 失败", e11);
            return null;
        }
    }

    public SharedPreferencesC5808b(@NonNull Context context, @NonNull String name, int mode) {
        this.f18231a = context;
        this.f18232b = name;
        this.f18233c = mode;
    }

    /* renamed from: i */
    public static int m19571i(char ch) {
        switch (ch) {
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
                switch (ch) {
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
                        switch (ch) {
                            case InterfaceC5687r.f17515U /* 97 */:
                                return 10;
                            case 'b':
                                return 11;
                            case C6278k.f19325d /* 99 */:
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
    public static byte[] m19572j(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            char cCharAt = hex.charAt(i10);
            char cCharAt2 = hex.charAt(i10 + 1);
            bArr[i9] = (byte) (m19571i(cCharAt2) | (m19571i(cCharAt) << 4));
        }
        return bArr;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return false;
        }
        if (this.f18234d) {
            try {
                return sharedPreferencesM19575f.contains(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))));
            } catch (Exception e10) {
                d.d().u().L().e("SP", "contains(" + key + ")", e10);
                return false;
            }
        }
        return sharedPreferencesM19575f.contains(key);
    }

    @Override // android.content.SharedPreferences
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a edit() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f != null) {
            editorEdit = sharedPreferencesM19575f.edit();
        } else {
            editorEdit = null;
        }
        return new a(editorEdit, this.f18234d, this.f18235e);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return new HashMap();
        }
        if (this.f18234d) {
            try {
                HashMap map = new HashMap();
                for (Map.Entry<String, ?> entry : sharedPreferencesM19575f.getAll().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    byte[] bArrM19568c = m19568c(this.f18235e, m19572j(key));
                    Charset charset = StandardCharsets.UTF_8;
                    String str = new String(bArrM19568c, charset);
                    if (value instanceof String) {
                        value = new String(m19568c(this.f18235e, m19572j((String) value)), charset);
                    } else if (value instanceof Set) {
                        HashSet hashSet = new HashSet();
                        for (String str2 : (Set) value) {
                            if (str2 != null) {
                                str2 = new String(m19568c(this.f18235e, m19572j(str2)), StandardCharsets.UTF_8);
                            }
                            hashSet.add(str2);
                        }
                        value = map;
                    }
                    map.put(str, value);
                }
                return map;
            } catch (Exception e10) {
                d.d().u().L().e("SP", "getAll()", e10);
                return new HashMap();
            }
        }
        return sharedPreferencesM19575f.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return defValue;
        }
        if (this.f18234d) {
            try {
                return sharedPreferencesM19575f.getBoolean(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e10) {
                d.d().u().L().e("SP", "getBoolean(" + key + ", " + defValue + ")", e10);
                return defValue;
            }
        }
        return sharedPreferencesM19575f.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return defValue;
        }
        if (this.f18234d) {
            try {
                return sharedPreferencesM19575f.getFloat(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e10) {
                d.d().u().L().e("SP", "getFloat(" + key + ", " + defValue + ")", e10);
                return defValue;
            }
        }
        return sharedPreferencesM19575f.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return defValue;
        }
        if (this.f18234d) {
            try {
                return sharedPreferencesM19575f.getInt(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e10) {
                d.d().u().L().e("SP", "getInt(" + key + ", " + defValue + ")", e10);
                return defValue;
            }
        }
        return sharedPreferencesM19575f.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f == null) {
            return defValue;
        }
        if (this.f18234d) {
            try {
                return sharedPreferencesM19575f.getLong(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))), defValue);
            } catch (Exception e10) {
                d.d().u().L().e("SP", "getLong(" + key + ", " + defValue + ")", e10);
                return defValue;
            }
        }
        return sharedPreferencesM19575f.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String key, @Nullable String defValue) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f != null) {
            if (this.f18234d) {
                try {
                    String str = this.f18235e;
                    Charset charset = StandardCharsets.UTF_8;
                    key = m19570e(m19569d(str, key.getBytes(charset)));
                    String string = sharedPreferencesM19575f.getString(key, null);
                    if (string != null) {
                        return new String(m19568c(this.f18235e, m19572j(string)), charset);
                    }
                } catch (Exception e10) {
                    d.d().u().L().e("SP", "getString(" + key + ", " + defValue + ")", e10);
                    return defValue;
                }
            } else {
                return sharedPreferencesM19575f.getString(key, defValue);
            }
        }
        return defValue;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String key, @Nullable Set<String> defValues) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f != null) {
            if (this.f18234d) {
                try {
                    Set<String> stringSet = sharedPreferencesM19575f.getStringSet(m19570e(m19569d(this.f18235e, key.getBytes(StandardCharsets.UTF_8))), null);
                    HashSet hashSet = new HashSet();
                    if (stringSet != null) {
                        for (String str : stringSet) {
                            if (str != null) {
                                hashSet.add(new String(m19568c(this.f18235e, m19572j(str)), StandardCharsets.UTF_8));
                            }
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        return hashSet;
                    }
                } catch (Exception e10) {
                    d.d().u().L().e("SP", "getStringSet(" + key + ")", e10);
                    return defValues;
                }
            } else {
                return sharedPreferencesM19575f.getStringSet(key, defValues);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f != null) {
            sharedPreferencesM19575f.registerOnSharedPreferenceChangeListener(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM19575f = m19575f();
        if (sharedPreferencesM19575f != null) {
            sharedPreferencesM19575f.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }
}
