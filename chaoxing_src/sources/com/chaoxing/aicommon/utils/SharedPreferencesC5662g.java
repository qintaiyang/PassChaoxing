package com.chaoxing.aicommon.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesC5662g implements SharedPreferences {

    /* renamed from: e */
    public static final String f16825e = "SP";

    /* renamed from: f */
    public static final byte[] f16826f = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: a */
    public final Context f16827a;

    /* renamed from: b */
    public final String f16828b;

    /* renamed from: c */
    public final int f16829c;

    /* renamed from: d */
    public String f16830d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.g$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f16831a;

        /* renamed from: b */
        public final String f16832b;

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clear() {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor != null) {
                editor.apply();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a putBoolean(String key, boolean value) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putBoolean(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a putFloat(String key, float value) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putFloat(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return false;
            }
            return editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a putInt(String key, int value) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putInt(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a putLong(String key, long value) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putLong(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a putString(String key, @Nullable String value) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putString(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a putStringSet(String key, @Nullable Set<String> values) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.putStringSet(key, values);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a remove(String key) {
            SharedPreferences.Editor editor = this.f16831a;
            if (editor == null) {
                return this;
            }
            editor.remove(key);
            return this;
        }

        public a(SharedPreferences.Editor editor, String spKey) {
            this.f16831a = editor;
            this.f16832b = spKey;
        }
    }

    @NonNull
    /* renamed from: c */
    public static String m18822c(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i11 = 0; i11 < bytes.length; i11++) {
            byte b11 = bytes[i11];
            int i12 = i11 * 2;
            byte[] bArr2 = f16826f;
            bArr[i12] = bArr2[(b11 & 255) >>> 4];
            bArr[i12 + 1] = bArr2[b11 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: h */
    public static SharedPreferencesC5662g m18825h(@NonNull Context context, @NonNull String name) {
        return m18826i(context, name, 0);
    }

    /* renamed from: a */
    public static byte[] m18820a(String key, byte[] ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), C37811a.f139583c));
        return cipher.doFinal(ciphertext);
    }

    /* renamed from: b */
    public static byte[] m18821b(String key, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(1, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), C37811a.f139583c));
        return cipher.doFinal(plaintext);
    }

    /* renamed from: i */
    public static SharedPreferencesC5662g m18826i(@NonNull Context context, @NonNull String name, int mode) {
        return new SharedPreferencesC5662g(context, name, mode);
    }

    @Nullable
    /* renamed from: d */
    public final SharedPreferences m18827d() {
        return this.f16827a.getSharedPreferences(this.f16828b, this.f16829c);
    }

    public SharedPreferencesC5662g(@NonNull Context context, @NonNull String name, int mode) {
        this.f16827a = context;
        this.f16828b = name;
        this.f16829c = mode;
    }

    /* renamed from: f */
    public static int m18823f(char ch2) {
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
    /* renamed from: g */
    public static byte[] m18824g(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            char cCharAt = hex.charAt(i12);
            char cCharAt2 = hex.charAt(i12 + 1);
            bArr[i11] = (byte) (m18823f(cCharAt2) | (m18823f(cCharAt) << 4));
        }
        return bArr;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return false;
        }
        return sharedPreferencesM18827d.contains(key);
    }

    @Override // android.content.SharedPreferences
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a edit() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d != null) {
            editorEdit = sharedPreferencesM18827d.edit();
        } else {
            editorEdit = null;
        }
        return new a(editorEdit, this.f16830d);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return new HashMap();
        }
        return sharedPreferencesM18827d.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValue;
        }
        return sharedPreferencesM18827d.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValue;
        }
        return sharedPreferencesM18827d.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValue;
        }
        return sharedPreferencesM18827d.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValue;
        }
        return sharedPreferencesM18827d.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String key, @Nullable String defValue) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValue;
        }
        return sharedPreferencesM18827d.getString(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String key, @Nullable Set<String> defValues) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d == null) {
            return defValues;
        }
        return sharedPreferencesM18827d.getStringSet(key, defValues);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d != null) {
            sharedPreferencesM18827d.registerOnSharedPreferenceChangeListener(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM18827d = m18827d();
        if (sharedPreferencesM18827d != null) {
            sharedPreferencesM18827d.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }
}
