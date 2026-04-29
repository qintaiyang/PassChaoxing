package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.C16605b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class BigEmojiPanel extends RelativeLayout {

    /* renamed from: a */
    public List<C16605b.b> f58502a;

    /* renamed from: b */
    public ViewPager f58503b;

    /* renamed from: c */
    public CirclePageIndicator f58504c;

    /* renamed from: d */
    public List<View> f58505d;

    /* renamed from: e */
    public InterfaceC16385c f58506e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.BigEmojiPanel$a */
    public class C16383a implements AdapterView.OnItemClickListener {
        public C16383a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            C16605b.b bVar = (C16605b.b) parent.getItemAtPosition(position);
            if (bVar != null && BigEmojiPanel.this.f58506e != null) {
                BigEmojiPanel.this.f58506e.mo63351a(bVar);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.BigEmojiPanel$b */
    public class C16384b extends PagerAdapter {
        public C16384b() {
        }

        public /* synthetic */ C16384b(BigEmojiPanel bigEmojiPanel, C16383a c16383a) {
            this();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) BigEmojiPanel.this.f58505d.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return BigEmojiPanel.this.f58505d.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) BigEmojiPanel.this.f58505d.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.BigEmojiPanel$c */
    public interface InterfaceC16385c {
        /* renamed from: a */
        void mo63351a(C16605b.b info);
    }

    public BigEmojiPanel(Context context) {
        this(context, null);
    }

    public BigEmojiPanel(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final void m63350d() throws Resources.NotFoundException {
        C16383a c16383a;
        this.f58505d = new ArrayList();
        int size = ((this.f58502a.size() - 1) / 10) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i11 = 0;
        while (true) {
            c16383a = null;
            if (i11 >= size) {
                break;
            }
            View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.fra_chaoxing_smile_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_smile);
            Context context = getContext();
            List<C16605b.b> list = this.f58502a;
            int i12 = i11 * 10;
            i11++;
            gridView.setAdapter((ListAdapter) new C16599a(context, list.subList(i12, Math.min(list.size(), i11 * 10))));
            gridView.setOnItemClickListener(new C16383a());
            this.f58505d.add(viewInflate);
        }
        this.f58503b.setAdapter(new C16384b(this, c16383a));
        this.f58504c.setViewPager(this.f58503b);
        if (size == 1) {
            this.f58504c.setVisibility(4);
        }
    }

    public void setOnItemClickListener(InterfaceC16385c onItemClickListener) {
        this.f58506e = onItemClickListener;
    }

    public BigEmojiPanel(Context context, AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m63349c();
    }

    /* renamed from: c */
    public final void m63349c() throws Resources.NotFoundException {
        View.inflate(getContext(), C8207R.layout.view_big_smile, this);
        this.f58503b = (ViewPager) findViewById(C8207R.id.viewPager);
        this.f58504c = (CirclePageIndicator) findViewById(C8207R.id.vIndicator);
        this.f58502a = C16605b.m64566c();
        m63350d();
    }
}
