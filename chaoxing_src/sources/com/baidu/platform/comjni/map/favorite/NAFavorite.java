package com.baidu.platform.comjni.map.favorite;

import android.os.Bundle;
import com.baidu.platform.comjni.JNIBaseApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NAFavorite extends JNIBaseApi {

    /* renamed from: a */
    private long f15321a = 0;

    private native boolean nativeAdd(long j11, String str, String str2);

    private native boolean nativeClear(long j11);

    private native boolean nativeCloseCache(long j11);

    private native long nativeCreate();

    private native boolean nativeDelete(long j11);

    private native int nativeGetAll(long j11, Bundle bundle);

    private native int nativeGetLength(long j11);

    private native int nativeGetRelations(long j11, String str, Bundle bundle, int i11);

    private native String nativeGetValue(long j11, String str);

    private native boolean nativeIsExist(long j11, String str);

    private native boolean nativeLoad(long j11, String str, String str2, String str3, int i11, int i12, int i13);

    private native int nativeRelease(long j11);

    private native boolean nativeRemove(long j11, String str);

    private native boolean nativeResumeCache(long j11);

    private native boolean nativeSaveCache(long j11);

    private native boolean nativeSetType(long j11, int i11);

    private native boolean nativeUpdate(long j11, String str, String str2);

    private native boolean nativeUpdateInOrder(long j11, String str, String str2);

    /* renamed from: a */
    public boolean m16619a(String str, String str2, String str3, int i11, int i12, int i13) {
        return nativeLoad(this.f15321a, str, str2, str3, i11, i12, i13);
    }

    /* renamed from: b */
    public long m16620b() {
        long jNativeCreate = nativeCreate();
        this.f15321a = jNativeCreate;
        return jNativeCreate;
    }

    /* renamed from: c */
    public int m16623c() {
        return nativeRelease(this.f15321a);
    }

    /* renamed from: a */
    public boolean m16617a(int i11) {
        return nativeSetType(this.f15321a, i11);
    }

    /* renamed from: b */
    public boolean m16622b(String str, String str2) {
        return nativeUpdate(this.f15321a, str, str2);
    }

    /* renamed from: c */
    public boolean m16624c(String str) {
        return nativeRemove(this.f15321a, str);
    }

    /* renamed from: d */
    public boolean m16625d() {
        return nativeSaveCache(this.f15321a);
    }

    /* renamed from: a */
    public boolean m16618a(String str, String str2) {
        return nativeAdd(this.f15321a, str, str2);
    }

    /* renamed from: b */
    public boolean m16621b(String str) {
        try {
            return nativeIsExist(this.f15321a, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m16616a() {
        return nativeClear(this.f15321a);
    }

    /* renamed from: a */
    public String m16615a(String str) {
        try {
            return nativeGetValue(this.f15321a, str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public int m16614a(Bundle bundle) {
        try {
            return nativeGetAll(this.f15321a, bundle);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
