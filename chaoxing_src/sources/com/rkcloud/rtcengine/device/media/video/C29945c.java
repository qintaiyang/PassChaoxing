package com.rkcloud.rtcengine.device.media.video;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29945c {

    /* renamed from: a */
    public final String f113718a;

    /* renamed from: b */
    public final String f113719b;

    public C29945c(String front, String back) {
        C35645f0.m144276p(front, "front");
        C35645f0.m144276p(back, "back");
        this.f113718a = front;
        this.f113719b = back;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C29945c)) {
            return false;
        }
        C29945c c29945c = (C29945c) obj;
        return C35645f0.m144267g(this.f113718a, c29945c.f113718a) && C35645f0.m144267g(this.f113719b, c29945c.f113719b);
    }

    /* renamed from: a */
    public static /* synthetic */ C29945c m121328a(C29945c c29945c, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c29945c.f113718a;
        }
        if ((i11 & 2) != 0) {
            str2 = c29945c.f113719b;
        }
        return c29945c.m121329b(str, str2);
    }

    /* renamed from: b */
    public final C29945c m121329b(String front, String back) {
        C35645f0.m144276p(front, "front");
        C35645f0.m144276p(back, "back");
        return new C29945c(front, back);
    }

    /* renamed from: c */
    public final String m121330c() {
        return this.f113719b;
    }

    /* renamed from: d */
    public final String m121331d() {
        return this.f113718a;
    }

    public int hashCode() {
        return (this.f113718a.hashCode() * 31) + this.f113719b.hashCode();
    }

    public String toString() {
        return "CameraPair(front=" + this.f113718a + ", back=" + this.f113719b + ")";
    }

    public /* synthetic */ C29945c(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "-1" : str, (i11 & 2) != 0 ? "-1" : str2);
    }
}
