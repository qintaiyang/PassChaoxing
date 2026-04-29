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
import p179d1.InterfaceC5687r;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesC5136g implements SharedPreferences {

    /* renamed from: e */
    public static final String f15098e = "SP";

    /* renamed from: f */
    public static final byte[] f15099f = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: a */
    public final Context f15100a;

    /* renamed from: b */
    public final String f15101b;

    /* renamed from: c */
    public final int f15102c;

    /* renamed from: d */
    public String f15103d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicommon.utils.g$a */
    public static class a implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferences.Editor f15104a;

        /* renamed from: b */
        public final String f15105b;

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a clear() {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor != null) {
                editor.apply();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a putBoolean(String key, boolean value) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putBoolean(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a putFloat(String key, float value) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putFloat(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return false;
            }
            return editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a putInt(String key, int value) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putInt(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a putLong(String key, long value) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putLong(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a putString(String key, @Nullable String value) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putString(key, value);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a putStringSet(String key, @Nullable Set<String> values) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.putStringSet(key, values);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a remove(String key) {
            SharedPreferences.Editor editor = this.f15104a;
            if (editor == null) {
                return this;
            }
            editor.remove(key);
            return this;
        }

        public a(SharedPreferences.Editor editor, String spKey) {
            this.f15104a = editor;
            this.f15105b = spKey;
        }
    }

    @NonNull
    /* renamed from: c */
    public static String m15552c(@NonNull byte[] bytes) {
        byte[] bArr = new byte[bytes.length * 2];
        for (int i9 = 0; i9 < bytes.length; i9++) {
            byte b2 = bytes[i9];
            int i10 = i9 * 2;
            byte[] bArr2 = f15099f;
            bArr[i10] = bArr2[(b2 & 255) >>> 4];
            bArr[i10 + 1] = bArr2[b2 & 15];
        }
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* renamed from: h */
    public static SharedPreferencesC5136g m15555h(@NonNull Context context, @NonNull String name) {
        return m15556i(context, name, 0);
    }

    /* renamed from: a */
    public static byte[] m15550a(String key, byte[] ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(ciphertext);
    }

    /* renamed from: b */
    public static byte[] m15551b(String key, byte[] plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES"));
        return cipher.doFinal(plaintext);
    }

    /* renamed from: i */
    public static SharedPreferencesC5136g m15556i(@NonNull Context context, @NonNull String name, int mode) {
        return new SharedPreferencesC5136g(context, name, mode);
    }

    @Nullable
    /* renamed from: d */
    public final SharedPreferences m15557d() {
        return this.f15100a.getSharedPreferences(this.f15101b, this.f15102c);
    }

    public SharedPreferencesC5136g(@NonNull Context context, @NonNull String name, int mode) {
        this.f15100a = context;
        this.f15101b = name;
        this.f15102c = mode;
    }

    /* renamed from: f */
    public static int m15553f(char ch) {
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
    /* renamed from: g */
    public static byte[] m15554g(@NonNull String hex) {
        int length = hex.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            char cCharAt = hex.charAt(i10);
            char cCharAt2 = hex.charAt(i10 + 1);
            bArr[i9] = (byte) (m15553f(cCharAt2) | (m15553f(cCharAt) << 4));
        }
        return bArr;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return false;
        }
        return sharedPreferencesM15557d.contains(key);
    }

    @Override // android.content.SharedPreferences
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a edit() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d != null) {
            editorEdit = sharedPreferencesM15557d.edit();
        } else {
            editorEdit = null;
        }
        return new a(editorEdit, this.f15103d);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return new HashMap();
        }
        return sharedPreferencesM15557d.getAll();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValue;
        }
        return sharedPreferencesM15557d.getBoolean(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValue;
        }
        return sharedPreferencesM15557d.getFloat(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValue;
        }
        return sharedPreferencesM15557d.getInt(key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValue;
        }
        return sharedPreferencesM15557d.getLong(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String key, @Nullable String defValue) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValue;
        }
        return sharedPreferencesM15557d.getString(key, defValue);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String key, @Nullable Set<String> defValues) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d == null) {
            return defValues;
        }
        return sharedPreferencesM15557d.getStringSet(key, defValues);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d != null) {
            sharedPreferencesM15557d.registerOnSharedPreferenceChangeListener(listener);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        SharedPreferences sharedPreferencesM15557d = m15557d();
        if (sharedPreferencesM15557d != null) {
            sharedPreferencesM15557d.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }
}
