package com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import p1096xr.C41468i;

/* renamed from: com.meizu.flyme.openidsdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28930b {

    /* renamed from: e */
    private static volatile C28930b f108861e;

    /* renamed from: f */
    private static boolean f108862f;

    /* renamed from: h */
    private BroadcastReceiver f108868h;

    /* renamed from: a */
    public OpenId f108863a = new OpenId("udid");

    /* renamed from: b */
    public OpenId f108864b = new OpenId(C41468i.f150785a);

    /* renamed from: d */
    public OpenId f108866d = new OpenId("vaid");

    /* renamed from: c */
    public OpenId f108865c = new OpenId("aaid");

    /* renamed from: g */
    private SupportInfo f108867g = new SupportInfo();

    /* renamed from: a */
    private static native ValueData m115660a(Cursor cursor);

    /* renamed from: a */
    public static final native C28930b m115661a();

    /* renamed from: a */
    private static native String m115662a(PackageManager packageManager, String str);

    /* renamed from: a */
    public static native void m115663a(String str);

    /* renamed from: a */
    public static native void m115664a(boolean z11);

    /* renamed from: a */
    private static native boolean m115665a(Context context);

    /* renamed from: b */
    private native String m115666b(Context context, OpenId openId);

    /* renamed from: b */
    private static native String m115667b(PackageManager packageManager, String str);

    /* renamed from: b */
    private native synchronized void m115668b(Context context);

    /* renamed from: a */
    public final native String m115669a(Context context, OpenId openId);

    /* renamed from: a */
    public final native boolean m115670a(Context context, boolean z11);

    private C28930b() {
    }
}
