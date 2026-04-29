package com.chaoxing.videoplayer.playermanager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.playermanager.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25002d {

    /* renamed from: a */
    public static Class<? extends InterfaceC25000b> f95351a;

    /* renamed from: a */
    public static InterfaceC25000b m102578a() {
        if (f95351a == null) {
            f95351a = C25001c.class;
        }
        try {
            return f95351a.newInstance();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static void m102579b(Class<? extends InterfaceC25000b> playManager) {
        f95351a = playManager;
    }
}
