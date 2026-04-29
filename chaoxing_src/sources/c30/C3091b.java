package c30;

import android.content.Context;
import android.widget.SectionIndexer;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.view.sticky.StickyListView;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.util.ArrayList;
import java.util.List;
import t20.C40131b;
import t20.C40137h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3091b extends AbstractC30682b<C40131b> implements StickyListView.InterfaceC30595e, SectionIndexer {

    /* renamed from: d */
    public List<C40131b> f3631d;

    /* renamed from: e */
    public C40131b[] f3632e;

    /* renamed from: f */
    public a f3633f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.b$a */
    public interface a {
    }

    @Override // com.toofifi.mobile.component.view.sticky.StickyListView.InterfaceC30595e
    /* renamed from: a */
    public boolean mo5011a(int i11) {
        return i11 == 1;
    }

    /* renamed from: d */
    public void m5013d(List<C40131b> list) {
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (char c11 = 0; c11 < list.size(); c11 = (char) (c11 + 1)) {
            C40131b c40131b = list.get(c11);
            int i15 = c40131b.f146241a;
            if (i15 == 1) {
                c40131b.f146245e = i13;
                i11 = i12 + 1;
                c40131b.f146246f = i12;
                this.f3631d.add(c40131b);
                i14 = i13;
                i13++;
            } else if (i15 == 0) {
                c40131b.f146245e = i14;
                i11 = i12 + 1;
                c40131b.f146246f = i12;
            }
            i12 = i11;
        }
        this.f3632e = new C40131b[this.f3631d.size()];
        for (int i16 = 0; i16 < this.f3631d.size(); i16++) {
            this.f3632e[i16] = this.f3631d.get(i16);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b
    /* renamed from: a */
    public void mo5010a(C30683c c30683c, C40131b c40131b) {
        C40131b c40131b2 = c40131b;
        int i11 = c40131b2.f146241a;
        if (i11 == 1) {
            c30683c.m124418h(C30454R.id.item_audio_title_textView, c40131b2.f146242b);
            c30683c.m124414c(C30454R.id.item_audio_title_textView).setVisibility(0);
            c30683c.m124414c(C30454R.id.rl_audio_item).setVisibility(8);
        } else if (i11 == 0) {
            c30683c.m124414c(C30454R.id.item_audio_title_textView).setVisibility(8);
            c30683c.m124414c(C30454R.id.rl_audio_item).setVisibility(0);
            c30683c.m124414c(C30454R.id.item_audio_screen_projection_textView).setOnClickListener(new ViewOnClickListenerC3090a(this, c40131b2));
            C40137h.a aVar = c40131b2.f146243c;
            if (aVar != null) {
                c30683c.m124418h(C30454R.id.item_audio_name_textView, aVar.f146297b);
                c30683c.m124418h(C30454R.id.item_audio_duration_textView, c40131b2.f146244d);
            }
        }
    }

    /* renamed from: c */
    public void m5012c(a aVar) {
        this.f3633f = aVar;
    }

    @Override // android.widget.SectionIndexer
    public int getPositionForSection(int i11) {
        if (i11 >= this.f3631d.size()) {
            i11 = this.f3631d.size() - 1;
        }
        return this.f3631d.get(i11).f146246f;
    }

    @Override // android.widget.SectionIndexer
    public Object[] getSections() {
        return this.f3632e;
    }

    public C3091b(Context context, List<C40131b> list, int i11) {
        super(context.getApplicationContext(), list, i11);
        this.f3631d = new ArrayList();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return getItem(i11).f146241a;
    }

    @Override // android.widget.SectionIndexer
    public int getSectionForPosition(int i11) {
        if (i11 >= getCount()) {
            i11 = getCount() - 1;
        }
        return getItem(i11).f146245e;
    }
}
