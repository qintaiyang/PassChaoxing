package com.toofifi.mobile.common;

import android.util.Log;
import com.toofifi.mobile.utils.C30685a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AppStatusManager {

    /* renamed from: b */
    public static String f116088b = "0.0.0.0";

    /* renamed from: a */
    public static EnumAppStatus f116087a = EnumAppStatus.free;

    /* renamed from: c */
    public static Lock f116089c = new ReentrantLock();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EnumAppStatus {
        free,
        playing_mirror,
        played_mirror,
        stoping_mirror,
        playing_video,
        played_video,
        stoping_video,
        playing_music,
        played_music,
        stoping_music,
        playing_photo,
        played_photo,
        stoping_photo
    }

    /* renamed from: c */
    public static void m123659c(EnumAppStatus enumAppStatus) {
        String strM124451u = C30685a.m124451u(2);
        Log.i("app_status", "who=" + strM124451u + " called setAppStatus(),mEnumAppStatus=" + enumAppStatus + ", who=" + strM124451u);
        f116089c.lock();
        f116087a = enumAppStatus;
        f116089c.unlock();
    }

    /* renamed from: d */
    public static void m123660d(EnumAppStatus enumAppStatus, String str) {
        String strM124451u = C30685a.m124451u(2);
        Log.i("app_status", "who=" + strM124451u + " called setAppStatusIP(),mEnumAppStatus=" + enumAppStatus + ",m_addr=" + str + ", who=" + strM124451u);
        f116089c.lock();
        f116088b = str;
        f116087a = enumAppStatus;
        f116089c.unlock();
    }

    /* renamed from: a */
    public static EnumAppStatus m123657a() {
        f116089c.lock();
        EnumAppStatus enumAppStatus = f116087a;
        f116089c.unlock();
        return enumAppStatus;
    }

    /* renamed from: b */
    public static String m123658b() {
        f116089c.lock();
        String str = f116088b;
        f116089c.unlock();
        return str;
    }

    /* renamed from: e */
    public static boolean m123661e() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_video || f116087a == EnumAppStatus.played_music;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: f */
    public static boolean m123662f() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_video || f116087a == EnumAppStatus.playing_music;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: g */
    public static boolean m123663g() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.free;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: h */
    public static boolean m123664h() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_mirror;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: i */
    public static boolean m123665i() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_mirror;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: j */
    public static boolean m123666j() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.stoping_mirror;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: k */
    public static boolean m123667k() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_video || f116087a == EnumAppStatus.played_music || f116087a == EnumAppStatus.played_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: l */
    public static boolean m123668l() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_video || f116087a == EnumAppStatus.playing_music || f116087a == EnumAppStatus.playing_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: m */
    public static boolean m123669m() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_music;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: n */
    public static boolean m123670n() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_music;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: o */
    public static boolean m123671o() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: p */
    public static boolean m123672p() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: q */
    public static boolean m123673q() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_mirror || f116087a == EnumAppStatus.played_video || f116087a == EnumAppStatus.played_music || f116087a == EnumAppStatus.played_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: r */
    public static boolean m123674r() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_mirror || f116087a == EnumAppStatus.playing_video || f116087a == EnumAppStatus.playing_music || f116087a == EnumAppStatus.playing_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: s */
    public static boolean m123675s() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.stoping_mirror || f116087a == EnumAppStatus.stoping_video || f116087a == EnumAppStatus.stoping_music || f116087a == EnumAppStatus.stoping_photo;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: t */
    public static boolean m123676t() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.played_video;
        f116089c.unlock();
        return z11;
    }

    /* renamed from: u */
    public static boolean m123677u() {
        f116089c.lock();
        boolean z11 = f116087a == EnumAppStatus.playing_video;
        f116089c.unlock();
        return z11;
    }
}
