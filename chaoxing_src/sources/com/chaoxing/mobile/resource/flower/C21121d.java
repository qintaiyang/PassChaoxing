package com.chaoxing.mobile.resource.flower;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import nl.C37968a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21121d {

    /* renamed from: c */
    public static final int f77581c = 1;

    /* renamed from: d */
    public static final int f77582d = 2;

    /* renamed from: e */
    public static final int f77583e = 3;

    /* renamed from: f */
    public static final int f77584f = 4;

    /* renamed from: g */
    public static final int f77585g = 5;

    /* renamed from: h */
    public static final int f77586h = 1;

    /* renamed from: i */
    public static final int f77587i = 2;

    /* renamed from: j */
    public static final int f77588j = 3;

    /* renamed from: k */
    public static final int f77589k = 4;

    /* renamed from: l */
    public static final int f77590l = 1;

    /* renamed from: m */
    public static final int f77591m = 2;

    /* renamed from: n */
    public static final int f77592n = 9;

    /* renamed from: o */
    public static final int f77593o = 18;

    /* renamed from: p */
    public static final int f77594p = 27;

    /* renamed from: q */
    public static C21121d f77595q;

    /* renamed from: a */
    public List<PetalStandardValueItem> f77596a = new ArrayList();

    /* renamed from: b */
    public List<PetalStandardValueItem> f77597b = new ArrayList();

    /* renamed from: e */
    public final RatioData m83440e(List<PetalStandardValueItem> standardValueItems, int statisticalNum, int petals) {
        if (statisticalNum <= 0) {
            return new RatioData(0, 0.0f);
        }
        RatioData ratioData = new RatioData(0, 0.0f);
        for (int i11 = 0; i11 < standardValueItems.size(); i11++) {
            PetalStandardValueItem petalStandardValueItem = standardValueItems.get(i11);
            if (petalStandardValueItem.getPetals() == petals) {
                if (statisticalNum >= petalStandardValueItem.getSvalue() && statisticalNum <= petalStandardValueItem.getEvalue()) {
                    float percentage = petalStandardValueItem.getPercentage() > 1 ? petalStandardValueItem.getPercentage() / 100.0f : petalStandardValueItem.getPercentage();
                    ratioData.setStage(petalStandardValueItem.getStage());
                    ratioData.setRatio(percentage);
                    return ratioData;
                }
                m83437a(ratioData, petalStandardValueItem);
            }
        }
        return new RatioData(0, 0.0f);
    }

    /* renamed from: f */
    public final RatioData m83441f(List<PetalStandardValueItem> standardValueItems, float statisticalNum, int petals) {
        if (statisticalNum <= 0.0f) {
            return new RatioData(0, 0.0f);
        }
        RatioData ratioData = new RatioData(0, 0.0f);
        for (int i11 = 0; i11 < standardValueItems.size(); i11++) {
            PetalStandardValueItem petalStandardValueItem = standardValueItems.get(i11);
            if (petalStandardValueItem.getPetals() == petals) {
                if (statisticalNum > petalStandardValueItem.getSvalue() && statisticalNum <= petalStandardValueItem.getEvalue()) {
                    float percentage = petalStandardValueItem.getPercentage() > 1 ? petalStandardValueItem.getPercentage() / 100.0f : petalStandardValueItem.getPercentage();
                    ratioData.setStage(petalStandardValueItem.getStage());
                    ratioData.setRatio(percentage);
                    return ratioData;
                }
                m83437a(ratioData, petalStandardValueItem);
            }
        }
        return new RatioData(0, 0.0f);
    }

    /* renamed from: d */
    public static C21121d m83436d() {
        if (f77595q == null) {
            f77595q = new C21121d();
        }
        return f77595q;
    }

    /* renamed from: b */
    public void m83438b() {
        List<PetalStandardValueItem> list = this.f77597b;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: c */
    public void m83439c() {
        List<PetalStandardValueItem> list = this.f77596a;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: g */
    public RatioData[] m83442g(Context context, SubFlowerData flowerData) {
        if (this.f77597b.isEmpty()) {
            this.f77597b.addAll(C37968a.m156429j(context).m156433k(2));
        }
        if (this.f77597b.isEmpty()) {
            return null;
        }
        return new RatioData[]{m83440e(this.f77597b, flowerData.getSubCount(), 1), m83440e(this.f77597b, flowerData.getPraiseCount(), 2), m83440e(this.f77597b, flowerData.getTopicCount(), 3), m83440e(this.f77597b, flowerData.getReadCount(), 4)};
    }

    /* renamed from: h */
    public RatioData[] m83443h(Context context, UserFlowerData userFlowerData) {
        if (this.f77596a == null) {
            this.f77596a = new ArrayList();
        }
        if (this.f77596a.isEmpty()) {
            this.f77596a.addAll(C37968a.m156429j(context).m156433k(1));
        }
        List<PetalStandardValueItem> list = this.f77596a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new RatioData[]{m83440e(this.f77596a, userFlowerData.getPv(), 1), m83440e(this.f77596a, userFlowerData.getNote_topic_count(), 2), m83440e(this.f77596a, userFlowerData.getFolowCount(), 3), m83440e(this.f77596a, userFlowerData.getSubCount(), 4), m83441f(this.f77596a, userFlowerData.getReadDuration() / 60.0f, 5)};
    }

    /* renamed from: i */
    public void m83444i(Context context) {
        this.f77596a.clear();
        this.f77596a.addAll(C37968a.m156429j(context).m156433k(1));
    }

    /* renamed from: a */
    public final void m83437a(RatioData ratioData, PetalStandardValueItem item) {
        float percentage;
        float percentage2;
        if (item.getStage() == 9) {
            if (item.getPercentage() > 1) {
                percentage2 = item.getPercentage() / 100.0f;
            } else {
                percentage2 = item.getPercentage();
            }
            ratioData.setRatio_9(percentage2);
            return;
        }
        if (item.getStage() == 18) {
            if (item.getPercentage() > 1) {
                percentage = item.getPercentage() / 100.0f;
            } else {
                percentage = item.getPercentage();
            }
            ratioData.setRatio_18(percentage);
        }
    }
}
