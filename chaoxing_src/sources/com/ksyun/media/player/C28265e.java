package com.ksyun.media.player;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28265e {
    /* renamed from: a */
    public static boolean m113640a(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m113641a(String str, String str2) {
        try {
            System.load(str + "lib" + str2 + ".so");
            return true;
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return false;
        }
    }
}
