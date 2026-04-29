package com.franmontiel.persistentcookiejar.persistence;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SerializableCookie implements Serializable {
    private static long NON_VALID_EXPIRES_AT = -1;
    private static final String TAG = "SerializableCookie";
    private static final long serialVersionUID = -8594045714036645534L;
    private transient Cookie cookie;

    private static String byteArrayToHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b11 : bArr) {
            int i11 = b11 & 255;
            if (i11 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Cookie.Builder builder = new Cookie.Builder();
        builder.name((String) objectInputStream.readObject());
        builder.value((String) objectInputStream.readObject());
        long j11 = objectInputStream.readLong();
        if (j11 != NON_VALID_EXPIRES_AT) {
            builder.expiresAt(j11);
        }
        String str = (String) objectInputStream.readObject();
        builder.domain(str);
        builder.path((String) objectInputStream.readObject());
        if (objectInputStream.readBoolean()) {
            builder.secure();
        }
        if (objectInputStream.readBoolean()) {
            builder.httpOnly();
        }
        if (objectInputStream.readBoolean()) {
            builder.hostOnlyDomain(str);
        }
        this.cookie = builder.build();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookie.name());
        objectOutputStream.writeObject(this.cookie.value());
        objectOutputStream.writeLong(this.cookie.persistent() ? this.cookie.expiresAt() : NON_VALID_EXPIRES_AT);
        objectOutputStream.writeObject(this.cookie.domain());
        objectOutputStream.writeObject(this.cookie.path());
        objectOutputStream.writeBoolean(this.cookie.secure());
        objectOutputStream.writeBoolean(this.cookie.httpOnly());
        objectOutputStream.writeBoolean(this.cookie.hostOnly());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cookie decode(String str) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th2;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(hexStringToByteArray(str));
        Cookie cookie = null;
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    cookie = ((SerializableCookie) objectInputStream.readObject()).cookie;
                } catch (IOException e11) {
                    e = e11;
                    Log.d(TAG, "IOException in decodeCookie", e);
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    return cookie;
                } catch (ClassNotFoundException e12) {
                    e = e12;
                    Log.d(TAG, "ClassNotFoundException in decodeCookie", e);
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    return cookie;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException e13) {
                        Log.d(TAG, "Stream not closed in decodeCookie", e13);
                    }
                }
                throw th2;
            }
        } catch (IOException e14) {
            e = e14;
            objectInputStream = null;
        } catch (ClassNotFoundException e15) {
            e = e15;
            objectInputStream = null;
        } catch (Throwable th4) {
            objectInputStream = null;
            th2 = th4;
            if (objectInputStream != null) {
            }
            throw th2;
        }
        try {
            objectInputStream.close();
        } catch (IOException e16) {
            Log.d(TAG, "Stream not closed in decodeCookie", e16);
        }
        return cookie;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String encode(Cookie cookie) throws Throwable {
        ObjectOutputStream objectOutputStream;
        this.cookie = cookie;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                try {
                    objectOutputStream.writeObject(this);
                    try {
                        objectOutputStream.close();
                    } catch (IOException e11) {
                        Log.d(TAG, "Stream not closed in encodeCookie", e11);
                    }
                    return byteArrayToHexString(byteArrayOutputStream.toByteArray());
                } catch (IOException e12) {
                    e = e12;
                    Log.d(TAG, "IOException in encodeCookie", e);
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e13) {
                            Log.d(TAG, "Stream not closed in encodeCookie", e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e14) {
                        Log.d(TAG, "Stream not closed in encodeCookie", e14);
                    }
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            objectOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream2 != null) {
            }
            throw th;
        }
    }

    private static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i11 = 0; i11 < length; i11 += 2) {
            bArr[i11 / 2] = (byte) ((Character.digit(str.charAt(i11), 16) << 4) + Character.digit(str.charAt(i11 + 1), 16));
        }
        return bArr;
    }
}
