package com.chaoxing.mobile.study.home.mainpage.view.horizontal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeHorizontalView extends LinearLayout {

    /* renamed from: a */
    public HRecyclerView f82378a;

    /* renamed from: b */
    public HDecoration f82379b;

    /* renamed from: c */
    public C22343b f82380c;

    /* renamed from: d */
    public C22345d f82381d;

    /* renamed from: e */
    public HRecyclerView.Mode f82382e;

    /* renamed from: f */
    public List<?> f82383f;

    /* renamed from: g */
    public HRecyclerView.InterfaceC22341b f82384g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView$a */
    public class C22342a implements HRecyclerView.InterfaceC22341b {
        public C22342a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView.InterfaceC22341b
        /* renamed from: a */
        public void mo89001a(RecyclerView.ViewHolder holder, int position) {
            if (HomeHorizontalView.this.f82378a.getAdapter() instanceof HRecyclerView.HInfiniteAdapter) {
                position = ((HRecyclerView.HInfiniteAdapter) HomeHorizontalView.this.f82378a.getAdapter()).m88996q(position);
            }
            if (HomeHorizontalView.this.f82383f == null || HomeHorizontalView.this.f82383f.size() <= position) {
                return;
            }
            HomeHorizontalView.this.f82381d.mo88368i((HViewHolder) holder, HomeHorizontalView.this.f82383f.get(position), position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView$b */
    public static class C22343b extends RecyclerView.Adapter<HViewHolder> {

        /* renamed from: a */
        public List<?> f82387a;

        /* renamed from: b */
        public C22345d f82388b;

        /* renamed from: c */
        public HRecyclerView.Mode f82389c;

        public /* synthetic */ C22343b(C22345d c22345d, HRecyclerView.Mode mode, C22342a c22342a) {
            this(c22345d, mode);
        }

        public C22343b(C22345d proxy, HRecyclerView.Mode mode) {
            this.f82388b = proxy;
            this.f82389c = mode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: q */
        public void m89007q(List<?> data) {
            this.f82387a = data;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.f82387a == null || this.f82388b.f82390a == null) {
                return 0;
            }
            return this.f82387a.size();
        }

        /* renamed from: o */
        public void m89008o(@NonNull HViewHolder holder, int position) {
            holder.f82385a = this.f82387a.size();
            holder.mo88372j(this.f82387a.get(position), this.f82389c, position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public HViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            if (HRecyclerView.Mode.PAGE_SCALE != this.f82389c || this.f82388b.mo88366e() <= 0.0f) {
                return this.f82388b.mo88367g(parent);
            }
            HViewHolder hViewHolderMo88367g = this.f82388b.mo88367g(parent);
            ViewGroup.LayoutParams layoutParams = hViewHolderMo88367g.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-2, -2);
            }
            int width = C6515e.m23597b(C6515e.m23600e(hViewHolderMo88367g.itemView.getContext())).getWidth() / 3;
            layoutParams.width = width;
            layoutParams.height = (int) (width * this.f82388b.mo88366e());
            hViewHolderMo88367g.itemView.setLayoutParams(layoutParams);
            return hViewHolderMo88367g;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m89008o((HViewHolder) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView$c */
    public interface InterfaceC22344c {
        /* renamed from: e */
        float mo88366e();

        /* renamed from: g */
        HViewHolder mo88367g(ViewGroup parent);

        /* renamed from: i */
        void mo88368i(HViewHolder holder, Object data, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView$d */
    public static class C22345d implements InterfaceC22344c {

        /* renamed from: a */
        public InterfaceC22344c f82390a;

        public /* synthetic */ C22345d(C22342a c22342a) {
            this();
        }

        public C22345d() {
        }

        /* renamed from: c */
        public final void m89012c(InterfaceC22344c creator) {
            this.f82390a = creator;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
        /* renamed from: e */
        public float mo88366e() {
            InterfaceC22344c interfaceC22344c = this.f82390a;
            if (interfaceC22344c == null) {
                return 0.0f;
            }
            return interfaceC22344c.mo88366e();
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
        /* renamed from: g */
        public HViewHolder mo88367g(ViewGroup parent) {
            InterfaceC22344c interfaceC22344c = this.f82390a;
            if (interfaceC22344c == null) {
                return null;
            }
            return interfaceC22344c.mo88367g(parent);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HomeHorizontalView.InterfaceC22344c
        /* renamed from: i */
        public void mo88368i(HViewHolder holder, Object data, int position) {
            InterfaceC22344c interfaceC22344c = this.f82390a;
            if (interfaceC22344c != null) {
                interfaceC22344c.mo88368i(holder, data, position);
            }
        }
    }

    public HomeHorizontalView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class HViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public int f82385a;

        /* renamed from: j */
        public abstract void mo88372j(Object data, HRecyclerView.Mode mode, int position);

        public HViewHolder(View itemView) {
            super(itemView);
        }
    }

    public HomeHorizontalView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final void m89005d() {
        HRecyclerView hRecyclerView = new HRecyclerView(getContext());
        this.f82378a = hRecyclerView;
        hRecyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(this.f82378a);
        this.f82381d = new C22345d(null);
        setMode(HRecyclerView.Mode.LINEAR);
    }

    public void setData(List<?> data) {
        this.f82383f = data;
        this.f82380c.m89007q(data);
    }

    public void setHDecoration(HDecoration decoration) {
        this.f82378a.removeItemDecoration(this.f82379b);
        this.f82378a.addItemDecoration(decoration);
        this.f82379b = decoration;
    }

    public void setMode(HRecyclerView.Mode mode) {
        if (this.f82382e != mode) {
            this.f82382e = mode;
            this.f82378a.setMode(mode);
            C22343b c22343b = new C22343b(this.f82381d, mode, null);
            this.f82380c = c22343b;
            if (this.f82382e != HRecyclerView.Mode.PAGE_SCALE) {
                this.f82378a.setAdapter(c22343b);
                return;
            }
            this.f82378a.setAdapter(HRecyclerView.HInfiniteAdapter.m88993v(c22343b));
            this.f82378a.setOnItemChangeListener(this.f82384g);
            this.f82378a.removeItemDecoration(this.f82379b);
            this.f82378a.scrollToPosition(1);
        }
    }

    public void setVHCreator(InterfaceC22344c creator) {
        this.f82381d.m89012c(creator);
    }

    public HomeHorizontalView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82384g = new C22342a();
        m89005d();
    }
}
