package c30;

import android.content.Context;
import android.text.format.Formatter;
import android.widget.ImageView;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.view.sticky.StickyListView;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.io.File;
import java.util.List;
import t20.C40139j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c30.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3098i extends AbstractC30682b<C40139j> implements StickyListView.InterfaceC30595e {

    /* renamed from: d */
    public int f3649d;

    /* renamed from: e */
    public a f3650e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.i$a */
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
    public void mo5010a(C30683c c30683c, C40139j c40139j) {
        int i11;
        String str;
        int i12;
        String str2;
        C40139j c40139j2 = c40139j;
        int i13 = this.f3649d;
        if (i13 == 0) {
            c30683c.m124415d(C30454R.id.id_item_image, C30454R.drawable.pictures_no);
            if (new File(c40139j2.f146317c.f146302a).exists()) {
                i12 = C30454R.id.id_item_image;
                str2 = c40139j2.f146317c.f146302a;
            } else {
                i12 = C30454R.id.id_item_image;
                str2 = c40139j2.f146317c.f146303b;
            }
            c30683c.m124416e(i12, str2);
            ((ImageView) c30683c.m124414c(C30454R.id.id_item_image)).setOnClickListener(new ViewOnClickListenerC3095f(this, c30683c));
            return;
        }
        if (i13 == 1) {
            int i14 = c40139j2.f146315a;
            if (i14 == 1) {
                c30683c.m124418h(C30454R.id.tv_section_list, c40139j2.f146316b);
                c30683c.m124414c(C30454R.id.tv_section_list).setVisibility(0);
                c30683c.m124414c(C30454R.id.rl_video_list).setVisibility(8);
                c30683c.m124414c(C30454R.id.item_margin_bottom).setVisibility(8);
                return;
            }
            if (i14 == 0) {
                c30683c.m124414c(C30454R.id.tv_section_list).setVisibility(8);
                c30683c.m124414c(C30454R.id.rl_video_list).setVisibility(0);
                c30683c.m124414c(C30454R.id.item_divider_list).setVisibility((c40139j2.f146318d <= 0 || c30683c.m124412a() == getCount() - 1) ? 8 : 0);
                c30683c.m124414c(C30454R.id.item_margin_bottom).setVisibility(c30683c.m124412a() != getCount() - 1 ? 8 : 0);
                c30683c.m124414c(C30454R.id.item_video_screen_projection_textView).setOnClickListener(new ViewOnClickListenerC3096g(this, c40139j2));
                c30683c.m124415d(C30454R.id.item_video_list_imageView, C30454R.drawable.pictures_no);
                if (c40139j2.f146317c != null) {
                    if (new File(c40139j2.f146317c.f146302a).exists()) {
                        i11 = C30454R.id.item_video_list_imageView;
                        str = c40139j2.f146317c.f146302a;
                    } else {
                        i11 = C30454R.id.item_video_list_imageView;
                        str = c40139j2.f146317c.f146303b;
                    }
                    c30683c.m124416e(i11, str);
                    c30683c.m124414c(C30454R.id.item_video_list_imageView).setOnClickListener(new ViewOnClickListenerC3097h(this, c40139j2));
                    c30683c.m124418h(C30454R.id.item_name_textView, c40139j2.f146317c.f146304c);
                    c30683c.m124418h(C30454R.id.item_duration_textView, Formatter.formatFileSize(this.f117320a, c40139j2.f146317c.f146306e));
                }
            }
        }
    }

    /* renamed from: c */
    public void m5028c(int i11) {
        this.f3649d = i11;
    }

    /* renamed from: d */
    public void m5029d(a aVar) {
        this.f3650e = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public void m5030e(List<C40139j> list) {
        this.f117321b = list;
        notifyDataSetChanged();
    }

    public C3098i(Context context, List<C40139j> list, int i11) {
        super(context.getApplicationContext(), list, i11);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return getItem(i11).f146315a;
    }
}
