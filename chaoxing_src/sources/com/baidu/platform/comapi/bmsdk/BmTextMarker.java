package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.Text;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTextMarker extends BmBaseMarker {

    /* renamed from: w */
    private String f14657w;

    /* renamed from: x */
    private BmTextStyle f14658x;

    /* renamed from: y */
    private Text f14659y;

    private static native long nativeCreate();

    private static native boolean nativeSetStyle(long j11, long j12);

    private static native boolean nativeSetText(long j11, String str);

    /* renamed from: a */
    public void m16183a(Text text) {
        this.f14659y = text;
    }

    /* renamed from: a */
    public boolean m16184a(BmTextStyle bmTextStyle) {
        this.f14658x = bmTextStyle;
        return bmTextStyle != null ? nativeSetStyle(this.nativeInstance, bmTextStyle.nativeInstance) : nativeSetStyle(this.nativeInstance, 0L);
    }

    /* renamed from: b */
    public boolean m16185b(String str) {
        this.f14657w = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* renamed from: c */
    public Text m16186c() {
        return this.f14659y;
    }

    public BmTextMarker() {
        super(5, nativeCreate());
    }
}
