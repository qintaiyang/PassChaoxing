package pk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import h80.C33605b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: pk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39003b extends AbstractC33877a {

    /* renamed from: b */
    public List<String> f142022b;

    /* renamed from: c */
    public ViewPager f142023c;

    @Override // i80.AbstractC33877a
    /* renamed from: a */
    public int mo21812a() {
        return this.f142022b.size();
    }

    @Override // i80.AbstractC33877a
    /* renamed from: b */
    public InterfaceC33879c mo21813b(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setColors(Integer.valueOf(Color.parseColor(WheelView.f45509w)));
        linePagerIndicator.setMode(2);
        linePagerIndicator.setLineHeight(C33605b.m135900a(context, 3.0d));
        linePagerIndicator.setLineWidth(C6514d.m23592a(context, 30.0f));
        return linePagerIndicator;
    }

    @Override // i80.AbstractC33877a
    /* renamed from: c */
    public InterfaceC33880d mo21814c(Context context, final int index) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText(this.f142022b.get(index));
        simplePagerTitleView.setTextSize(15.0f);
        simplePagerTitleView.setBackgroundColor(0);
        simplePagerTitleView.setNormalColor(Color.parseColor("#999999"));
        simplePagerTitleView.setSelectedColor(Color.parseColor(WheelView.f45509w));
        simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: pk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                C39003b.m159037i(this.f142017a, index, view);
            }
        });
        return simplePagerTitleView;
    }

    /* renamed from: j */
    public void m159038j(List<String> tabList) {
        this.f142022b = tabList;
    }

    /* renamed from: k */
    public void m159039k(ViewPager viewPager) {
        this.f142023c = viewPager;
    }

    public C39003b(List<String> tabList) {
        this.f142022b = tabList;
    }

    /* renamed from: i */
    public static /* synthetic */ void m159037i(C39003b c39003b, int i11, View view) throws Resources.NotFoundException {
        c39003b.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c39003b.f142023c.setCurrentItem(i11);
        NBSActionInstrumentation.onClickEventExit();
    }
}
