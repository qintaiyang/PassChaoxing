package c30;

import android.content.Context;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.view.sticky.StickyListView;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.io.File;
import java.util.List;
import t20.C40142m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c30.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3102m extends AbstractC30682b<C40142m> implements StickyListView.InterfaceC30595e {

    /* renamed from: d */
    public int f3657d;

    /* renamed from: e */
    public a f3658e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.m$a */
    public interface a {
    }

    @Override // com.toofifi.mobile.component.view.sticky.StickyListView.InterfaceC30595e
    /* renamed from: a */
    public boolean mo5011a(int i11) {
        return i11 == 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b
    /* renamed from: a */
    public void mo5010a(C30683c c30683c, C40142m c40142m) {
        C40142m c40142m2 = c40142m;
        int i11 = this.f3657d;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = c40142m2.f146339a;
                if (i12 == 1) {
                    c30683c.m124418h(C30454R.id.tv_section_list, c40142m2.f146340b);
                    c30683c.m124414c(C30454R.id.tv_section_list).setVisibility(0);
                    c30683c.m124414c(C30454R.id.rl_video_list).setVisibility(8);
                    c30683c.m124414c(C30454R.id.item_margin_bottom).setVisibility(8);
                    return;
                }
                if (i12 == 0) {
                    c30683c.m124414c(C30454R.id.tv_section_list).setVisibility(8);
                    c30683c.m124414c(C30454R.id.rl_video_list).setVisibility(0);
                    c30683c.m124414c(C30454R.id.item_divider_list).setVisibility(c40142m2.f146345g > 0 ? 0 : 8);
                    c30683c.m124414c(C30454R.id.item_margin_bottom).setVisibility(c30683c.m124412a() != getCount() - 1 ? 8 : 0);
                    c30683c.m124414c(C30454R.id.item_video_screen_projection_textView).setOnClickListener(new ViewOnClickListenerC3101l(this, c40142m2));
                    c30683c.m124415d(C30454R.id.item_video_list_imageView, C30454R.drawable.pictures_no);
                    if (c40142m2.f146341c != null) {
                        if (new File(c40142m2.f146341c.f146307a).exists()) {
                            c30683c.m124416e(C30454R.id.item_video_list_imageView, c40142m2.f146341c.f146307a);
                        } else {
                            c30683c.m124417g(C30454R.id.item_video_list_imageView, c40142m2.f146341c.f146308b);
                        }
                        c30683c.m124418h(C30454R.id.item_name_textView, c40142m2.f146341c.f146309c);
                        c30683c.m124418h(C30454R.id.item_duration_textView, c40142m2.f146343e);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int i13 = c40142m2.f146339a;
        if (i13 == 1) {
            c30683c.m124418h(C30454R.id.tv_section_chart, c40142m2.f146340b);
            c30683c.m124414c(C30454R.id.tv_section_chart).setVisibility(0);
            c30683c.m124414c(C30454R.id.ll_video_chart).setVisibility(8);
            c30683c.m124414c(C30454R.id.item_divider_chart1).setVisibility(8);
            c30683c.m124414c(C30454R.id.item_divider_chart2).setVisibility(8);
            return;
        }
        if (i13 == 0) {
            c30683c.m124414c(C30454R.id.tv_section_chart).setVisibility(8);
            c30683c.m124414c(C30454R.id.ll_video_chart).setVisibility(0);
            c30683c.m124414c(C30454R.id.video_left).setVisibility(c40142m2.f146341c == null ? 4 : 0);
            c30683c.m124414c(C30454R.id.video_right).setVisibility(c40142m2.f146342d != null ? 0 : 4);
            c30683c.m124414c(C30454R.id.item_divider_chart1).setVisibility(c40142m2.f146345g > 2 ? 0 : 8);
            c30683c.m124414c(C30454R.id.item_divider_chart2).setVisibility(c30683c.m124412a() != getCount() - 1 ? 8 : 0);
            c30683c.m124414c(C30454R.id.video_left).setOnClickListener(new ViewOnClickListenerC3099j(this, c40142m2));
            c30683c.m124414c(C30454R.id.video_right).setOnClickListener(new ViewOnClickListenerC3100k(this, c40142m2));
            c30683c.m124415d(C30454R.id.item_video_imageView_left, C30454R.drawable.pictures_no);
            c30683c.m124415d(C30454R.id.item_video_imageView_right, C30454R.drawable.pictures_no);
            if (c40142m2.f146341c != null) {
                if (new File(c40142m2.f146341c.f146307a).exists()) {
                    c30683c.m124416e(C30454R.id.item_video_imageView_left, c40142m2.f146341c.f146307a);
                } else {
                    c30683c.m124417g(C30454R.id.item_video_imageView_left, c40142m2.f146341c.f146308b);
                }
                c30683c.m124418h(C30454R.id.item_duration_textView_left, c40142m2.f146343e);
            }
            if (c40142m2.f146342d != null) {
                if (new File(c40142m2.f146342d.f146307a).exists()) {
                    c30683c.m124416e(C30454R.id.item_video_imageView_right, c40142m2.f146342d.f146307a);
                } else {
                    c30683c.m124417g(C30454R.id.item_video_imageView_right, c40142m2.f146342d.f146308b);
                }
                c30683c.m124418h(C30454R.id.item_duration_textView_right, c40142m2.f146344f);
            }
        }
    }

    /* renamed from: c */
    public void m5032c(int i11) {
        this.f3657d = i11;
    }

    /* renamed from: d */
    public void m5033d(a aVar) {
        this.f3658e = aVar;
    }

    public C3102m(Context context, List<C40142m> list, int i11) {
        super(context.getApplicationContext(), list, i11);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return getItem(i11).f146339a;
    }
}
