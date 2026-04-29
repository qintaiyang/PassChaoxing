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
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.C9992y2;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SmallEmojiPanel extends RelativeLayout {

    /* renamed from: e */
    public static final List<SmileUtils.C10002a> f59284e = SmileUtils.listPanelSmile;

    /* renamed from: a */
    public ViewPager f59285a;

    /* renamed from: b */
    public CirclePageIndicator f59286b;

    /* renamed from: c */
    public List<View> f59287c;

    /* renamed from: d */
    public InterfaceC9915k3 f59288d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.SmallEmojiPanel$a */
    public class C16597a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9992y2 f59289a;

        public C16597a(final C9992y2 val$expressionAdapter) {
            this.f59289a = val$expressionAdapter;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            SmileUtils.C10002a c10002a = (SmileUtils.C10002a) this.f59289a.getItem(position);
            if (SmallEmojiPanel.this.f59288d != null) {
                SmallEmojiPanel.this.f59288d.mo29768N3(c10002a);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.SmallEmojiPanel$b */
    public class C16598b extends PagerAdapter {
        public C16598b() {
        }

        public /* synthetic */ C16598b(SmallEmojiPanel smallEmojiPanel, C16597a c16597a) {
            this();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) SmallEmojiPanel.this.f59287c.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return SmallEmojiPanel.this.f59287c.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) SmallEmojiPanel.this.f59287c.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    public SmallEmojiPanel(Context context) throws Resources.NotFoundException {
        super(context);
        m64557c();
    }

    /* renamed from: d */
    public final void m64558d() throws Resources.NotFoundException {
        C16597a c16597a;
        this.f59287c = new ArrayList();
        int size = ((f59284e.size() - 1) / 28) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i11 = 0;
        while (true) {
            c16597a = null;
            if (i11 >= size) {
                break;
            }
            View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_smile_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_smile);
            Context context = getContext();
            List<SmileUtils.C10002a> list = f59284e;
            int i12 = i11 * 28;
            i11++;
            C9992y2 c9992y2 = new C9992y2(context, 1, list.subList(i12, Math.min(list.size(), i11 * 28)));
            gridView.setAdapter((ListAdapter) c9992y2);
            gridView.setOnItemClickListener(new C16597a(c9992y2));
            this.f59287c.add(viewInflate);
        }
        this.f59285a.setAdapter(new C16598b(this, c16597a));
        this.f59286b.setViewPager(this.f59285a);
        if (size == 1) {
            this.f59286b.setVisibility(4);
        }
    }

    public void setItemClickListener(InterfaceC9915k3 itemClickListener) {
        this.f59288d = itemClickListener;
    }

    public SmallEmojiPanel(Context context, @Nullable AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        m64557c();
    }

    /* renamed from: c */
    public final void m64557c() throws Resources.NotFoundException {
        View.inflate(getContext(), C8207R.layout.view_smile, this);
        this.f59285a = (ViewPager) findViewById(C8207R.id.viewPager);
        this.f59286b = (CirclePageIndicator) findViewById(C8207R.id.vIndicator);
        m64558d();
    }

    public SmallEmojiPanel(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m64557c();
    }
}
