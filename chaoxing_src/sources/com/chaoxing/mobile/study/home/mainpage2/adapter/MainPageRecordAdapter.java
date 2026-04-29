package com.chaoxing.mobile.study.home.mainpage2.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter;
import com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder.MainRecordCategoryHolder;
import com.chaoxing.mobile.study.home.mainpage2.recommend.C22476f;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import com.chaoxing.mobile.study.home.mainpage2.recommend.viewholder.MainRecordRecommendNoteHolder;
import com.chaoxing.mobile.study.home.mainpage2.recommend.viewholder.MainRecordRecommendTopicHolder;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p1092xn.C41443n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRecordAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final int f82683g = 0;

    /* renamed from: h */
    public static final int f82684h = 101;

    /* renamed from: i */
    public static final int f82685i = 102;

    /* renamed from: j */
    public static final int f82686j = 201;

    /* renamed from: k */
    public static final int f82687k = 202;

    /* renamed from: a */
    public final List<ResourceLog> f82688a = new ArrayList();

    /* renamed from: b */
    public final List<ResourceLog> f82689b = new ArrayList();

    /* renamed from: c */
    public final List<Resource> f82690c = new ArrayList();

    /* renamed from: d */
    public final List<Resource> f82691d = new ArrayList();

    /* renamed from: e */
    public InterfaceC22421c f82692e;

    /* renamed from: f */
    public InterfaceC22422d f82693f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter$a */
    public class C22419a implements MainRecordCategoryHolder.InterfaceC22424b {

        /* renamed from: a */
        public final /* synthetic */ ResourceLog f82694a;

        public C22419a(final ResourceLog val$resourceLog) {
            this.f82694a = val$resourceLog;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder.MainRecordCategoryHolder.InterfaceC22424b
        /* renamed from: a */
        public void mo89486a() {
            if (MainPageRecordAdapter.this.f82692e != null) {
                MainPageRecordAdapter.this.f82692e.mo89254f();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder.MainRecordCategoryHolder.InterfaceC22424b
        /* renamed from: b */
        public void mo89487b(View view) {
            if (MainPageRecordAdapter.this.f82692e != null) {
                if (C41443n.m167762p(this.f82694a.getCataid())) {
                    MainPageRecordAdapter.this.f82692e.mo89250b();
                } else if (C41443n.m167761o(this.f82694a.getCataid())) {
                    MainPageRecordAdapter.this.f82692e.mo89255g();
                } else {
                    MainPageRecordAdapter.this.f82692e.mo89252d();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter$c */
    public interface InterfaceC22421c {
        /* renamed from: b */
        void mo89250b();

        /* renamed from: c */
        void mo89251c(ResourceLog resourceLog);

        /* renamed from: d */
        void mo89252d();

        /* renamed from: e */
        void mo89253e(ResourceLog resourceLog);

        /* renamed from: f */
        void mo89254f();

        /* renamed from: g */
        void mo89255g();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter$d */
    public interface InterfaceC22422d {
        /* renamed from: a */
        void mo89239a(ResourceLog resourceLog);

        /* renamed from: b */
        void mo89240b(ResourceLog resourceLog);

        /* renamed from: c */
        void mo89241c(ResourceLog resourceLog);

        /* renamed from: d */
        void mo89242d(ResourceLog resourceLog);

        /* renamed from: e */
        void mo89243e(ResourceLog resourceLog);

        /* renamed from: f */
        void mo89244f(View view, ResourceLog resourceLog);

        /* renamed from: g */
        void mo89245g(ResourceLog resourceLog);

        /* renamed from: h */
        void mo89246h(ResourceLog resourceLog);

        /* renamed from: i */
        void mo89247i(ResourceLog resourceLog);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter$b */
    public static class C22420b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f82696a;

        /* renamed from: b */
        public LinearLayout f82697b;

        /* renamed from: c */
        public TextView f82698c;

        /* renamed from: d */
        public ImageView f82699d;

        public C22420b(View itemView) {
            super(itemView);
            this.f82696a = (ImageView) itemView.findViewById(C8207R.id.iv_btn);
            this.f82697b = (LinearLayout) itemView.findViewById(C8207R.id.ll_btn_container);
            this.f82698c = (TextView) itemView.findViewById(C8207R.id.tv_btn);
            this.f82699d = (ImageView) itemView.findViewById(C8207R.id.iv_btn2);
        }
    }

    /* renamed from: p */
    public static /* synthetic */ boolean m89459p(MainPageRecordAdapter mainPageRecordAdapter, MainRecordRecommendNoteHolder mainRecordRecommendNoteHolder, ResourceLog resourceLog, View view) {
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d == null) {
            return true;
        }
        interfaceC22422d.mo89244f(mainRecordRecommendNoteHolder.f82871a, resourceLog);
        return true;
    }

    /* renamed from: r */
    public static /* synthetic */ boolean m89461r(MainPageRecordAdapter mainPageRecordAdapter, MainRecordRecommendTopicHolder mainRecordRecommendTopicHolder, ResourceLog resourceLog, View view) {
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d == null) {
            return true;
        }
        interfaceC22422d.mo89244f(mainRecordRecommendTopicHolder.f82896a, resourceLog);
        return true;
    }

    /* renamed from: H */
    public void m89475H(ResourceLog resourceLog) {
        if (this.f82689b.remove(resourceLog)) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: I */
    public ResourceLog m89476I(int position) {
        int size;
        if (position < this.f82688a.size() || (size = position - this.f82688a.size()) >= this.f82689b.size()) {
            return null;
        }
        return this.f82689b.get(size);
    }

    /* renamed from: J */
    public ResourceLog m89477J(int position) {
        if (position < 0 || position >= this.f82688a.size()) {
            return null;
        }
        return this.f82688a.get(position);
    }

    /* renamed from: L */
    public void m89479L(ResourceLog resourceLog) {
        int iIndexOf = this.f82689b.indexOf(resourceLog);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf + this.f82688a.size());
        }
    }

    /* renamed from: M */
    public void m89480M(ResourceLog resourceLog) {
        int iIndexOf = this.f82688a.indexOf(resourceLog);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
    }

    /* renamed from: N */
    public void m89481N(InterfaceC22422d onRecommendCallback) {
        this.f82693f = onRecommendCallback;
    }

    /* renamed from: O */
    public void m89482O(InterfaceC22421c onMainRecordCallback) {
        this.f82692e = onMainRecordCallback;
    }

    /* renamed from: P */
    public void m89483P(List<ResourceLog> data) {
        this.f82689b.clear();
        if (data != null) {
            this.f82689b.addAll(data);
        }
        notifyDataSetChanged();
    }

    /* renamed from: Q */
    public void m89484Q(List<ResourceLog> data) {
        this.f82688a.clear();
        if (data != null) {
            this.f82688a.addAll(data);
        }
        notifyDataSetChanged();
    }

    /* renamed from: R */
    public final void m89485R(RecordViewHolder holder, ResourceLog resourceLog) {
        Resource resource;
        if ((!TextUtils.equals("100000009", resourceLog.getCataid()) && !TextUtils.equals("100000015", resourceLog.getCataid())) || (resource = resourceLog.getResource()) == null || C33960f.m137129e(resource.getContent())) {
            return;
        }
        String strOptString = "";
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(resource.getContent()).optJSONObject("wfwUnitConfig");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("wfwUnitName");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (C33960f.m137137m(strOptString)) {
            holder.f83772i.setText(strOptString);
            holder.f83772i.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f82688a.size() + this.f82689b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position >= this.f82688a.size()) {
            return TextUtils.equals(m89476I(position).getResource().getCataid(), "100000021") ? 201 : 202;
        }
        ResourceLog resourceLogM89477J = m89477J(position);
        if (C41443n.m167760n(resourceLogM89477J)) {
            return 101;
        }
        return C41443n.m167757k(resourceLogM89477J) ? 102 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 101 ? new MainRecordCategoryHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_page_record_divider_category_new, parent, false)) : viewType == 102 ? new C22420b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_page_record_divider_button, parent, false)) : viewType == 201 ? new MainRecordRecommendNoteHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_record_recommend_note, parent, false)) : viewType == 202 ? new MainRecordRecommendTopicHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_record_recommend_topic, parent, false)) : new RecordViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record, parent, false));
    }

    /* renamed from: A */
    public static /* synthetic */ void m89455A(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89242d(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: n */
    public static /* synthetic */ void m89457n(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89243e(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m89458o(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22421c interfaceC22421c = mainPageRecordAdapter.f82692e;
        if (interfaceC22421c != null) {
            interfaceC22421c.mo89251c(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    public static /* synthetic */ void m89460q(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22421c interfaceC22421c = mainPageRecordAdapter.f82692e;
        if (interfaceC22421c != null) {
            interfaceC22421c.mo89253e(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s */
    public static /* synthetic */ void m89462s(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89241c(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t */
    public static /* synthetic */ void m89463t(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89243e(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u */
    public static /* synthetic */ void m89464u(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89239a(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v */
    public static /* synthetic */ void m89465v(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89246h(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: w */
    public static /* synthetic */ void m89466w(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89247i(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: x */
    public static /* synthetic */ void m89467x(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89241c(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: y */
    public static /* synthetic */ void m89468y(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89246h(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: z */
    public static /* synthetic */ void m89469z(MainPageRecordAdapter mainPageRecordAdapter, ResourceLog resourceLog, View view) {
        mainPageRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22422d interfaceC22422d = mainPageRecordAdapter.f82693f;
        if (interfaceC22422d != null) {
            interfaceC22422d.mo89245g(resourceLog);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: C */
    public final void m89470C(C22420b holder, int position) {
        final ResourceLog resourceLogM89477J = m89477J(position);
        holder.f82696a.setVisibility(8);
        holder.f82697b.setVisibility(8);
        if (resourceLogM89477J != null && C41443n.m167758l(resourceLogM89477J.getCataid())) {
            holder.f82698c.setText("查看更多");
            holder.f82697b.setVisibility(0);
        }
        holder.f82697b.setOnClickListener(new View.OnClickListener() { // from class: cn.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89458o(this.f6895a, resourceLogM89477J, view);
            }
        });
    }

    /* renamed from: D */
    public final void m89471D(MainRecordCategoryHolder holder, int position) {
        ResourceLog resourceLogM89477J = m89477J(position);
        holder.m89498o(resourceLogM89477J);
        holder.m89499p(new C22419a(resourceLogM89477J));
    }

    /* renamed from: E */
    public final void m89472E(final MainRecordRecommendNoteHolder holder, int position) throws Resources.NotFoundException {
        final ResourceLog resourceLogM89476I = m89476I(position);
        holder.m89688j(resourceLogM89476I, position - this.f82688a.size());
        holder.f82885o.setAttAddCommonUseVisible(false);
        if (resourceLogM89476I != null && resourceLogM89476I.getResource() != null && (resourceLogM89476I.getResource().getContents() instanceof RecommendNote)) {
            ((RecommendNote) resourceLogM89476I.getResource().getContents()).getAtSourceType();
        }
        holder.f82871a.setOnClickListener(new View.OnClickListener() { // from class: cn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89468y(this.f3939a, resourceLogM89476I, view);
            }
        });
        holder.f82881k.setOnClickListener(new View.OnClickListener() { // from class: cn.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89467x(this.f4605a, resourceLogM89476I, view);
            }
        });
        holder.f82881k.setOnLongClickListener(new View.OnLongClickListener() { // from class: cn.g
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MainPageRecordAdapter.m89459p(this.f6884a, holder, resourceLogM89476I, view);
            }
        });
        holder.f82887q.setOnClickListener(new View.OnClickListener() { // from class: cn.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89462s(this.f6887a, resourceLogM89476I, view);
            }
        });
        holder.f82888r.setOnClickListener(new View.OnClickListener() { // from class: cn.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89455A(this.f6889a, resourceLogM89476I, view);
            }
        });
        holder.f82892v.setOnClickListener(new View.OnClickListener() { // from class: cn.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89464u(this.f6891a, resourceLogM89476I, view);
            }
        });
    }

    /* renamed from: F */
    public final void m89473F(final MainRecordRecommendTopicHolder holder, int position) throws Resources.NotFoundException {
        final ResourceLog resourceLogM89476I = m89476I(position);
        Resource resource = resourceLogM89476I.getResource();
        if (resource != null && (resource.getContents() instanceof RecommendTopic)) {
            ((RecommendTopic) resource.getContents()).addDataTrackToAttachemt();
        }
        holder.m89702j(resourceLogM89476I, position - this.f82688a.size());
        holder.f82908m.setAttAddCommonUseVisible(false);
        holder.f82896a.setOnClickListener(new View.OnClickListener() { // from class: cn.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89465v(this.f6897a, resourceLogM89476I, view);
            }
        });
        holder.f82904i.setOnClickListener(new View.OnClickListener() { // from class: cn.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89457n(this.f6899a, resourceLogM89476I, view);
            }
        });
        holder.f82904i.setOnLongClickListener(new View.OnLongClickListener() { // from class: cn.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MainPageRecordAdapter.m89461r(this.f3941a, holder, resourceLogM89476I, view);
            }
        });
        holder.f82909n.setOnClickListener(new View.OnClickListener() { // from class: cn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89463t(this.f4014a, resourceLogM89476I, view);
            }
        });
        holder.f82910o.setOnClickListener(new View.OnClickListener() { // from class: cn.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89466w(this.f4601a, resourceLogM89476I, view);
            }
        });
        holder.f82914s.setOnClickListener(new View.OnClickListener() { // from class: cn.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainPageRecordAdapter.m89469z(this.f4603a, resourceLogM89476I, view);
            }
        });
    }

    /* renamed from: G */
    public final void m89474G(RecordViewHolder holder, int position) {
        int i11;
        int iM23592a;
        final ResourceLog resourceLogM89477J = m89477J(position);
        holder.m90840q();
        if (resourceLogM89477J != null) {
            holder.m90838j(resourceLogM89477J, position);
            m89485R(holder, resourceLogM89477J);
            holder.f83773j.setClickable(true);
            holder.f83773j.setVisibility(0);
            if (resourceLogM89477J.getTopSign() > 0) {
                holder.f83773j.setImageResource(C8207R.drawable.ic_main_record_arrow);
            } else {
                holder.f83773j.setImageResource(C8207R.drawable.ic_main_page_add_common);
                holder.f83773j.setOnClickListener(new View.OnClickListener() { // from class: cn.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MainPageRecordAdapter.m89460q(this.f6893a, resourceLogM89477J, view);
                    }
                });
            }
            holder.f83771h.setImageResource(C8207R.drawable.ic_main_common_record_top);
            ImageView imageView = holder.f83771h;
            if (resourceLogM89477J.getTopSign() == 2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageView.setVisibility(i11);
            Context context = holder.itemView.getContext();
            View view = holder.itemView;
            int paddingLeft = view.getPaddingLeft();
            if (position == 0) {
                iM23592a = (int) C6514d.m23592a(context, 5.0f);
            } else {
                iM23592a = 0;
            }
            view.setPadding(paddingLeft, iM23592a, holder.itemView.getPaddingRight(), 0);
        }
    }

    /* renamed from: K */
    public boolean m89478K(int position) {
        if (getItemViewType(position) == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordViewHolder) {
            m89474G((RecordViewHolder) holder, position);
            return;
        }
        if (holder instanceof MainRecordCategoryHolder) {
            m89471D((MainRecordCategoryHolder) holder, position);
            return;
        }
        if (holder instanceof C22420b) {
            m89470C((C22420b) holder, position);
        } else if (holder instanceof MainRecordRecommendNoteHolder) {
            m89472E((MainRecordRecommendNoteHolder) holder, position);
        } else if (holder instanceof MainRecordRecommendTopicHolder) {
            m89473F((MainRecordRecommendTopicHolder) holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder holder) {
        ResourceLog resourceLogM89476I;
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0) {
            if (holder instanceof MainRecordRecommendTopicHolder) {
                ResourceLog resourceLogM89476I2 = m89476I(adapterPosition);
                if (resourceLogM89476I2 != null) {
                    Resource resource = resourceLogM89476I2.getResource();
                    if (resource != null && (resource.getContents() instanceof RecommendTopic)) {
                        ((RecommendTopic) resource.getContents()).setTimeTag(System.currentTimeMillis());
                        this.f82690c.add(resource);
                    }
                    InterfaceC22422d interfaceC22422d = this.f82693f;
                    if (interfaceC22422d != null) {
                        interfaceC22422d.mo89240b(resourceLogM89476I2);
                        return;
                    }
                    return;
                }
                return;
            }
            if ((holder instanceof MainRecordRecommendNoteHolder) && (resourceLogM89476I = m89476I(adapterPosition)) != null) {
                Resource resource2 = resourceLogM89476I.getResource();
                if (resource2 != null && (resource2.getContents() instanceof RecommendNote)) {
                    ((RecommendNote) resource2.getContents()).setTimeTag(System.currentTimeMillis());
                    this.f82690c.add(resource2);
                }
                InterfaceC22422d interfaceC22422d2 = this.f82693f;
                if (interfaceC22422d2 != null) {
                    interfaceC22422d2.mo89240b(resourceLogM89476I);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder holder) {
        ResourceLog resourceLogM89476I;
        Resource resource;
        Resource resource2;
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0) {
            if (holder instanceof MainRecordRecommendTopicHolder) {
                ResourceLog resourceLogM89476I2 = m89476I(adapterPosition);
                if (resourceLogM89476I2 != null && (resource2 = resourceLogM89476I2.getResource()) != null && (resource2.getContents() instanceof RecommendTopic)) {
                    RecommendTopic recommendTopic = (RecommendTopic) resource2.getContents();
                    if (C22476f.m89678c(recommendTopic.getTimeTag())) {
                        this.f82691d.add(resource2);
                    }
                    recommendTopic.setTimeTag(0L);
                    C22476f.m89679d(this.f82690c, resource2);
                    return;
                }
                return;
            }
            if ((holder instanceof MainRecordRecommendNoteHolder) && (resourceLogM89476I = m89476I(adapterPosition)) != null && (resource = resourceLogM89476I.getResource()) != null && (resource.getContents() instanceof RecommendNote)) {
                RecommendNote recommendNote = (RecommendNote) resource.getContents();
                if (C22476f.m89678c(recommendNote.getTimeTag())) {
                    this.f82691d.add(resource);
                }
                recommendNote.setTimeTag(0L);
                C22476f.m89679d(this.f82690c, resource);
            }
        }
    }
}
