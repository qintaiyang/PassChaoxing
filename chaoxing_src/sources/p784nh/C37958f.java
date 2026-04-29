package p784nh;

import android.content.Context;
import com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem;
import com.chaoxing.mobile.resource.flower.PetalStandardValueItem;
import com.chaoxing.mobile.resource.flower.RatioData;
import java.util.List;
import nl.C37968a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nh.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C37958f {

    /* renamed from: d */
    public static final int f140270d = 1;

    /* renamed from: e */
    public static final int f140271e = 2;

    /* renamed from: f */
    public static final int f140272f = 3;

    /* renamed from: g */
    public static final int f140273g = 4;

    /* renamed from: h */
    public static C37958f f140274h;

    /* renamed from: a */
    public Context f140275a;

    /* renamed from: b */
    public C37968a f140276b;

    /* renamed from: c */
    public List<PetalStandardValueItem> f140277c;

    /* renamed from: b */
    public final RatioData m156383b(List<PetalStandardValueItem> standardValueItems, int statisticalNum, int petals) {
        if (statisticalNum <= 0) {
            return new RatioData(-1, 0.0f);
        }
        for (int i11 = 0; i11 < standardValueItems.size(); i11++) {
            PetalStandardValueItem petalStandardValueItem = standardValueItems.get(i11);
            if (petalStandardValueItem.getPetals() == petals && statisticalNum >= petalStandardValueItem.getSvalue() && statisticalNum <= petalStandardValueItem.getEvalue()) {
                return new RatioData(petalStandardValueItem.getStage(), petalStandardValueItem.getPercentage() > 1 ? petalStandardValueItem.getPercentage() / 100.0f : petalStandardValueItem.getPercentage());
            }
        }
        return new RatioData(0, 0.0f);
    }

    /* renamed from: a */
    public static C37958f m156382a(Context context) {
        if (f140274h == null) {
            f140274h = new C37958f(context);
        }
        return f140274h;
    }

    /* renamed from: c */
    public RatioData[] m156384c(List<MoocStaticDataItem> FlowerDatas) {
        List<PetalStandardValueItem> list = this.f140277c;
        if (list == null || list.isEmpty()) {
            this.f140277c = this.f140276b.m156433k(3);
        }
        List<PetalStandardValueItem> list2 = this.f140277c;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        RatioData ratioData = new RatioData(0, 0.0f);
        RatioData ratioData2 = new RatioData(0, 0.0f);
        RatioData ratioData3 = new RatioData(0, 0.0f);
        for (int i11 = 0; i11 < FlowerDatas.size(); i11++) {
            MoocStaticDataItem moocStaticDataItem = FlowerDatas.get(i11);
            if (moocStaticDataItem.getType() == 1) {
                ratioData = m156383b(this.f140277c, moocStaticDataItem.getScore(), 1);
            } else if (moocStaticDataItem.getType() == 2) {
                ratioData2 = m156383b(this.f140277c, moocStaticDataItem.getScore(), 2);
            } else if (moocStaticDataItem.getType() == 3) {
                ratioData3 = m156383b(this.f140277c, moocStaticDataItem.getScore() / 60, 3);
            }
        }
        return new RatioData[]{ratioData, ratioData2, ratioData3};
    }

    /* renamed from: d */
    public void m156385d() {
        this.f140277c = this.f140276b.m156433k(3);
    }

    public C37958f(Context context) {
        this.f140275a = context;
        this.f140276b = C37968a.m156429j(context);
    }
}
