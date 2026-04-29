package c30;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.p456ui.activity.PhotosListActivity;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30681a;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.util.List;
import t20.C40137h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c30.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3094e extends AbstractC30681a<C40137h> {

    /* renamed from: d */
    public ListView f3638d;

    /* renamed from: e */
    public int f3639e;

    /* renamed from: f */
    public c f3640f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.e$a */
    public class a extends AbstractC30682b<C40137h> {
        public a(Context context, List list, int i11) {
            super(context, list, i11);
        }

        @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b
        /* renamed from: a */
        public void mo5010a(C30683c c30683c, C40137h c40137h) {
            View viewM124414c;
            int i11;
            C40137h c40137h2 = c40137h;
            c30683c.m124418h(C30454R.id.item_popup_textView, c40137h2.f146291b + "(" + c40137h2.f146295f + ")");
            if (C3094e.this.f3639e == c30683c.m124412a()) {
                viewM124414c = c30683c.m124414c(C30454R.id.item_popup_imageView);
                i11 = 0;
            } else {
                viewM124414c = c30683c.m124414c(C30454R.id.item_popup_imageView);
                i11 = 8;
            }
            viewM124414c.setVisibility(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: c30.e$b */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            if (C3094e.this.f3640f != null) {
                C3094e.this.f3639e = i11;
                ((PhotosListActivity) C3094e.this.f3640f).m124279H5((C40137h) C3094e.this.f117318c.get(i11));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.e$c */
    public interface c {
    }

    public C3094e(int i11, int i12, List<C40137h> list, View view) {
        super(view, i11, i12, true, list);
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30681a
    /* renamed from: b */
    public void mo5023b() {
        this.f3638d.setOnItemClickListener(new b());
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30681a
    /* renamed from: d */
    public void mo5025d() {
        ListView listView = (ListView) m124410a(C30454R.id.list_photo_dir);
        this.f3638d = listView;
        listView.setAdapter((ListAdapter) new a(this.f117317b, this.f117318c, C30454R.layout.item_photo_popup));
    }

    /* renamed from: i */
    public void m5026i(c cVar) {
        this.f3640f = cVar;
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30681a
    /* renamed from: c */
    public void mo5024c(Object... objArr) {
    }
}
