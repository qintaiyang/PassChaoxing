package com.ksyun.media.streamer.util;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StringWrapper {
    public static int COUNT_ACCESS_KEY = 2;
    public static int COUNT_SECRET_KEY = 3;
    public static int LOG_ACCESS_KEY = 0;
    public static int LOG_SECRET_KEY = 1;

    /* renamed from: b */
    private static int f108067b;

    /* renamed from: c */
    private static StringWrapper f108068c;

    /* renamed from: a */
    List<String> f108069a = getStringList();

    private native List<String> getStringList();

    public static StringWrapper getInstance() {
        StringWrapper stringWrapper;
        synchronized (CredtpWrapper.class) {
            try {
                f108067b++;
                if (f108068c == null) {
                    synchronized (CredtpWrapper.class) {
                        try {
                            if (f108068c == null) {
                                f108068c = new StringWrapper();
                            }
                        } finally {
                        }
                    }
                }
                stringWrapper = f108068c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return stringWrapper;
    }

    public static void unInitInstance() {
        synchronized (CredtpWrapper.class) {
            try {
                int i11 = f108067b - 1;
                f108067b = i11;
                if (f108068c != null && i11 == 0) {
                    f108068c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String getStringInfo(int i11) {
        List<String> list = this.f108069a;
        if (list != null) {
            return list.get(i11);
        }
        return null;
    }

    static {
        LibraryLoader.load();
    }
}
