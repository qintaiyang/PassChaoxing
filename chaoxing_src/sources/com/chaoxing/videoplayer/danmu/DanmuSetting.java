package com.chaoxing.videoplayer.danmu;

import com.chaoxing.videoplayer.danmu.C24974a;
import o70.AbstractC38110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DanmuSetting {

    /* renamed from: a */
    public int f95229a = 4;

    /* renamed from: b */
    public int f95230b = -1;

    /* renamed from: c */
    public AbstractC38110a f95231c;

    /* renamed from: d */
    public C24974a.a f95232d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DanmuShowPosition {
        PORT,
        LAND,
        ALL
    }

    /* renamed from: a */
    public int m102382a() {
        return this.f95229a;
    }

    /* renamed from: b */
    public AbstractC38110a m102383b() {
        return this.f95231c;
    }

    /* renamed from: c */
    public int m102384c() {
        return this.f95230b;
    }

    /* renamed from: d */
    public C24974a.a m102385d() {
        return this.f95232d;
    }

    /* renamed from: e */
    public void m102386e(int maxLine) {
        this.f95229a = maxLine;
    }

    /* renamed from: f */
    public void m102387f(AbstractC38110a parser) {
        this.f95231c = parser;
    }

    /* renamed from: g */
    public void m102388g(int startSeekPosition) {
        this.f95230b = startSeekPosition;
    }

    /* renamed from: h */
    public void m102389h(C24974a.a stufferListener) {
        this.f95232d = stufferListener;
    }
}
