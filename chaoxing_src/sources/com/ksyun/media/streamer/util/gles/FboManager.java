package com.ksyun.media.streamer.util.gles;

import android.opengl.GLES20;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FboManager {

    /* renamed from: a */
    private static final String f108133a = "FboManager";

    /* renamed from: b */
    private static boolean f108134b = true;

    /* renamed from: c */
    private static boolean f108135c;

    /* renamed from: d */
    private HashMap<String, List<Integer>> f108136d = new HashMap<>();

    /* renamed from: e */
    private HashMap<Integer, C28432a> f108137e = new HashMap<>();

    /* renamed from: f */
    private int f108138f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.util.gles.FboManager$a */
    public class C28432a {

        /* renamed from: a */
        public final int f108139a;

        /* renamed from: b */
        public final int f108140b;

        /* renamed from: c */
        public final int f108141c;

        /* renamed from: d */
        public final int f108142d;

        /* renamed from: f */
        private int f108144f = 0;

        /* renamed from: a */
        public synchronized boolean m114568a() {
            return this.f108144f != 0;
        }

        /* renamed from: b */
        public synchronized void m114569b() {
            this.f108144f++;
        }

        /* renamed from: c */
        public synchronized boolean m114570c() {
            int i11 = this.f108144f;
            if (i11 == 0) {
                return false;
            }
            this.f108144f = i11 - 1;
            if (FboManager.f108135c && this.f108144f == 0) {
                Log.d(FboManager.f108133a, "fbo " + this.f108142d + " released");
            }
            return true;
        }

        public C28432a(int i11, int i12, int i13, int i14) {
            this.f108139a = i11;
            this.f108140b = i12;
            this.f108141c = i13;
            this.f108142d = i14;
        }

        /* renamed from: a */
        public synchronized void m114567a(int i11) {
            this.f108144f += i11;
        }
    }

    /* renamed from: b */
    private C28432a m114566b(int i11, int i12) {
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glGenTextures(1, iArr2, 0);
        GLES20.glBindTexture(3553, iArr2[0]);
        GLES20.glTexImage2D(3553, 0, 6408, i11, i12, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[0], 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return new C28432a(i11, i12, iArr[0], iArr2[0]);
    }

    public synchronized int getFramebuffer(int i11) {
        C28432a c28432a = this.f108137e.get(Integer.valueOf(i11));
        if (c28432a == null) {
            return -1;
        }
        return c28432a.f108141c;
    }

    public synchronized int getTextureAndLock(int i11, int i12) {
        try {
            String strM114563a = m114563a(i11, i12);
            List<Integer> linkedList = this.f108136d.get(strM114563a);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.f108136d.put(strM114563a, linkedList);
            }
            for (Integer num : linkedList) {
                int iIntValue = num.intValue();
                C28432a c28432a = this.f108137e.get(num);
                if (!c28432a.m114568a()) {
                    c28432a.m114569b();
                    if (f108135c) {
                        Log.d(f108133a, "reuse and lock " + iIntValue);
                    }
                    return iIntValue;
                }
            }
            C28432a c28432aM114566b = m114566b(i11, i12);
            this.f108138f++;
            if (f108134b) {
                Log.d(f108133a, "Create and lock a new fbo: " + c28432aM114566b.f108142d + " " + i11 + "x" + i12 + " total:" + this.f108138f);
            }
            c28432aM114566b.m114569b();
            this.f108137e.put(Integer.valueOf(c28432aM114566b.f108142d), c28432aM114566b);
            linkedList.add(Integer.valueOf(c28432aM114566b.f108142d));
            return c28432aM114566b.f108142d;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized int getTextureCount() {
        return this.f108138f;
    }

    public synchronized void init() {
        try {
            if (f108134b) {
                Log.d(f108133a, "init");
            }
            this.f108137e.clear();
            this.f108136d.clear();
            this.f108138f = 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean lock(int i11) {
        return lock(i11, 1);
    }

    public synchronized void remove(int i11) {
        C28432a c28432a = this.f108137e.get(Integer.valueOf(i11));
        if (c28432a == null) {
            return;
        }
        this.f108138f--;
        this.f108137e.remove(Integer.valueOf(i11));
        this.f108136d.get(m114563a(c28432a.f108139a, c28432a.f108140b)).remove(i11);
        m114564a(c28432a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean unlock(int i11) {
        boolean z11;
        try {
            C28432a c28432a = this.f108137e.get(Integer.valueOf(i11));
            if (f108135c && c28432a != null) {
                Log.d(f108133a, "unlock: " + i11);
            }
            if (c28432a != null) {
                z11 = c28432a.m114570c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z11;
    }

    /* renamed from: a */
    private String m114563a(int i11, int i12) {
        return Integer.toString(i11) + "x" + Integer.toString(i12);
    }

    public synchronized boolean lock(int i11, int i12) {
        C28432a c28432a = this.f108137e.get(Integer.valueOf(i11));
        if (f108135c && c28432a != null) {
            Log.d(f108133a, "lock: " + i11 + " " + i12 + " times");
        }
        if (c28432a == null) {
            return false;
        }
        c28432a.m114567a(i12);
        return true;
    }

    /* renamed from: a */
    private void m114564a(C28432a c28432a) {
        int[] iArr = {c28432a.f108142d};
        int[] iArr2 = {c28432a.f108141c};
        GLES20.glDeleteTextures(1, iArr, 0);
        GLES20.glDeleteFramebuffers(1, iArr2, 0);
    }

    public synchronized void remove() {
        try {
            if (f108134b) {
                Log.d(f108133a, "remove all");
            }
            this.f108137e.clear();
            this.f108136d.clear();
            this.f108138f = 0;
            int size = this.f108137e.size();
            int[] iArr = new int[size];
            int size2 = this.f108137e.size();
            int[] iArr2 = new int[size2];
            for (C28432a c28432a : this.f108137e.values()) {
                iArr[0] = c28432a.f108142d;
                iArr2[0] = c28432a.f108141c;
            }
            GLES20.glDeleteTextures(size, iArr, 0);
            GLES20.glDeleteFramebuffers(size2, iArr2, 0);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
