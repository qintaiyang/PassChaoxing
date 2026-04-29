package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelSortType;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p992um.C40547a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendFilterView extends RelativeLayout {

    /* renamed from: n */
    public static final int f82230n = 1002;

    /* renamed from: o */
    public static final int f82231o = 0;

    /* renamed from: a */
    public MagicIndicator f82232a;

    /* renamed from: b */
    public MagicIndicator f82233b;

    /* renamed from: c */
    public MagicIndicator f82234c;

    /* renamed from: d */
    public MagicIndicator f82235d;

    /* renamed from: e */
    public List<ChannelItem> f82236e;

    /* renamed from: f */
    public List<ChannelSortType> f82237f;

    /* renamed from: g */
    public C40547a f82238g;

    /* renamed from: h */
    public C40547a f82239h;

    /* renamed from: i */
    public ChannelSortType f82240i;

    /* renamed from: j */
    public ChannelItem f82241j;

    /* renamed from: k */
    public InterfaceC22316e f82242k;

    /* renamed from: l */
    public AbstractC33877a f82243l;

    /* renamed from: m */
    public AbstractC33877a f82244m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$a */
    public class C22312a implements C40547a.b {
        public C22312a() {
        }

        @Override // p992um.C40547a.b
        /* renamed from: a */
        public void mo88862a(int index, ChannelItem item) {
            RecommendFilterView.this.f82241j = item;
            RecommendFilterView.this.f82233b.m156238c(index);
            RecommendFilterView recommendFilterView = RecommendFilterView.this;
            recommendFilterView.m88858u(item, recommendFilterView.f82234c, RecommendFilterView.this.f82239h);
            if (RecommendFilterView.this.f82242k != null) {
                RecommendFilterView.this.f82242k.mo88744b(index, RecommendFilterView.this.f82241j, RecommendFilterView.this.f82240i, 2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$b */
    public class C22313b implements C40547a.b {
        public C22313b() {
        }

        @Override // p992um.C40547a.b
        /* renamed from: a */
        public void mo88862a(int index, ChannelItem item) {
            RecommendFilterView.this.f82234c.m156238c(index);
            RecommendFilterView.this.f82235d.m156238c(0);
            RecommendFilterView.this.f82241j = item;
            if (RecommendFilterView.this.f82242k != null) {
                RecommendFilterView.this.f82242k.mo88744b(index, RecommendFilterView.this.f82241j, RecommendFilterView.this.f82240i, 3);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$c */
    public class C22314c extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$c$a */
        public class a implements CommonPagerTitleView.InterfaceC37943b {

            /* renamed from: a */
            public final /* synthetic */ TextView f82248a;

            public a(final TextView val$tvTitle) {
                this.f82248a = val$tvTitle;
            }

            @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.InterfaceC37943b
            /* renamed from: b */
            public void mo88864b(int index, int totalCount) {
                this.f82248a.setTextColor(Color.parseColor("#333333"));
                this.f82248a.setBackgroundResource(C8207R.drawable.bg_home_channel_f5f6f7);
            }

            @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.InterfaceC37943b
            /* renamed from: c */
            public void mo88865c(int index, int totalCount) {
                this.f82248a.setTextColor(-1);
                this.f82248a.setBackgroundResource(C8207R.drawable.bg_home_channel_0099ff);
            }

            @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.InterfaceC37943b
            /* renamed from: a */
            public void mo88863a(int index, int totalCount, float enterPercent, boolean leftToRight) {
            }

            @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.InterfaceC37943b
            /* renamed from: d */
            public void mo88866d(int index, int totalCount, float leavePercent, boolean leftToRight) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$c$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ChannelItem f82250a;

            /* renamed from: b */
            public final /* synthetic */ int f82251b;

            public b(final ChannelItem val$item, final int val$index) {
                this.f82250a = val$item;
                this.f82251b = val$index;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                RecommendFilterView.this.f82241j = this.f82250a;
                RecommendFilterView.this.f82232a.m156238c(this.f82251b);
                RecommendFilterView.this.m88859v(this.f82250a);
                if (RecommendFilterView.this.f82242k != null) {
                    RecommendFilterView.this.f82242k.mo88744b(this.f82251b, RecommendFilterView.this.f82241j, RecommendFilterView.this.f82240i, 1);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            return null;
        }

        public C22314c() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return RecommendFilterView.this.f82236e.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            commonPagerTitleView.setContentView(RecommendFilterView.this.m88851n(context));
            TextView textView = (TextView) commonPagerTitleView.findViewById(1002);
            ChannelItem channelItem = (ChannelItem) RecommendFilterView.this.f82236e.get(index);
            textView.setText(channelItem.getChannel());
            commonPagerTitleView.setOnPagerTitleChangeListener(new a(textView));
            commonPagerTitleView.setOnClickListener(new b(channelItem, index));
            return commonPagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$d */
    public class C22315d extends AbstractC33877a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$d$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f82254a;

            /* renamed from: b */
            public final /* synthetic */ ChannelSortType f82255b;

            public a(final int val$index, final ChannelSortType val$sortType) {
                this.f82254a = val$index;
                this.f82255b = val$sortType;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                RecommendFilterView.this.f82235d.m156238c(this.f82254a);
                RecommendFilterView.this.f82240i = this.f82255b;
                if (RecommendFilterView.this.f82242k != null) {
                    RecommendFilterView.this.f82242k.mo88743a(this.f82254a, RecommendFilterView.this.f82241j, RecommendFilterView.this.f82240i);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            return null;
        }

        public C22315d() {
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            return RecommendFilterView.this.f82237f.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, int index) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setTextSize(13.0f);
            simplePagerTitleView.setNormalColor(Color.parseColor("#333333"));
            simplePagerTitleView.setSelectedColor(Color.parseColor("#0099ff"));
            ChannelSortType channelSortType = (ChannelSortType) RecommendFilterView.this.f82237f.get(index);
            simplePagerTitleView.setText(channelSortType.getName());
            int iM23592a = (int) C6514d.m23592a(context, 12.0f);
            int iM23592a2 = (int) C6514d.m23592a(context, 14.0f);
            int iM23592a3 = (int) C6514d.m23592a(context, 4.0f);
            simplePagerTitleView.setPadding(iM23592a, iM23592a3, iM23592a2, iM23592a3);
            simplePagerTitleView.setOnClickListener(new a(index, channelSortType));
            return simplePagerTitleView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView$e */
    public interface InterfaceC22316e {
        /* renamed from: a */
        void mo88743a(int positon, ChannelItem channel, ChannelSortType sortType);

        /* renamed from: b */
        void mo88744b(int position, ChannelItem channel, ChannelSortType sortType, int level);
    }

    public RecommendFilterView(Context context) {
        this(context, null);
    }

    /* renamed from: w */
    public void m88860w(int level, int selectedPosition, ChannelItem selectedChannel) {
        if (level == 1) {
            this.f82232a.m156238c(selectedPosition);
            m88859v(selectedChannel);
        } else if (level == 2) {
            this.f82233b.m156238c(selectedPosition);
            m88858u(selectedChannel, this.f82234c, this.f82239h);
        } else if (level == 3) {
            this.f82234c.m156238c(selectedPosition);
        }
        this.f82241j = selectedChannel;
    }

    public RecommendFilterView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public List<ChannelItem> getChannelList() {
        return this.f82236e;
    }

    public ChannelItem getSelectedChannel() {
        return this.f82241j;
    }

    public ChannelSortType getSortType() {
        return this.f82240i;
    }

    public List<ChannelSortType> getSortTypeList() {
        return this.f82237f;
    }

    /* renamed from: n */
    public final View m88851n(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        TextView textView = new TextView(context);
        textView.setId(1002);
        textView.setTextSize(15.0f);
        textView.setTextColor(Color.parseColor("#333333"));
        textView.setGravity(17);
        int iM23592a = (int) C6514d.m23592a(context, 4.0f);
        int iM23592a2 = (int) C6514d.m23592a(context, 13.0f);
        textView.setPadding(iM23592a2, iM23592a, iM23592a2, iM23592a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = (int) C6514d.m23592a(context, 10.0f);
        relativeLayout.addView(textView, layoutParams);
        return relativeLayout;
    }

    /* renamed from: o */
    public final ChannelItem m88852o(ChannelItem parentChannel) {
        ChannelItem channelItem = new ChannelItem(-100, "全部");
        channelItem.setParentId(parentChannel.getId());
        return channelItem;
    }

    /* renamed from: p */
    public final void m88853p() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(false);
        commonNavigator.setAdapter(this.f82243l);
        this.f82232a.setNavigator(commonNavigator);
    }

    /* renamed from: q */
    public final void m88854q() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(true);
        C40547a c40547a = new C40547a();
        this.f82238g = c40547a;
        c40547a.m164956l(new C22312a());
        commonNavigator.setAdapter(this.f82238g);
        this.f82233b.setNavigator(commonNavigator);
    }

    /* renamed from: r */
    public final void m88855r() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(true);
        C40547a c40547a = new C40547a();
        this.f82239h = c40547a;
        c40547a.m164956l(new C22313b());
        commonNavigator.setAdapter(this.f82239h);
        this.f82234c.setNavigator(commonNavigator);
    }

    /* renamed from: s */
    public final void m88856s() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(true);
        commonNavigator.setAdapter(this.f82244m);
        this.f82235d.setNavigator(commonNavigator);
    }

    public void setChannelList(List<ChannelItem> channels) {
        if (channels == null) {
            return;
        }
        this.f82236e.clear();
        this.f82236e.addAll(channels);
        this.f82243l.m136930e();
    }

    public void setListener(InterfaceC22316e listener) {
        this.f82242k = listener;
    }

    public void setSortTypeList(List<ChannelSortType> sortTypes) {
        if (sortTypes == null) {
            return;
        }
        this.f82237f.clear();
        this.f82237f.addAll(sortTypes);
        this.f82244m.m136930e();
        this.f82240i = sortTypes.isEmpty() ? null : sortTypes.get(0);
    }

    /* renamed from: t */
    public final void m88857t() {
        this.f82232a = (MagicIndicator) findViewById(C8207R.id.mi_list);
        this.f82233b = (MagicIndicator) findViewById(C8207R.id.mi_list2);
        this.f82234c = (MagicIndicator) findViewById(C8207R.id.mi_list3);
        this.f82235d = (MagicIndicator) findViewById(C8207R.id.mi_type_list);
        m88853p();
        m88856s();
        m88854q();
        m88855r();
    }

    /* renamed from: u */
    public void m88858u(ChannelItem channel, MagicIndicator view, C40547a adapter) {
        view.setVisibility(8);
        if (channel == null) {
            return;
        }
        this.f82235d.m156238c(0);
        this.f82240i = this.f82237f.get(0);
        List<ChannelItem> children = channel.getChildren();
        if (children == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, m88852o(channel));
        arrayList.addAll(children);
        adapter.m164957m(arrayList);
        view.m156238c(0);
        view.setVisibility(0);
    }

    /* renamed from: v */
    public void m88859v(ChannelItem channel) {
        m88858u(channel, this.f82233b, this.f82238g);
        List<ChannelItem> listM164954j = this.f82238g.m164954j();
        m88858u((listM164954j == null || listM164954j.isEmpty()) ? null : listM164954j.get(0), this.f82234c, this.f82239h);
    }

    /* renamed from: x */
    public void m88861x(int selectedSortType, ChannelSortType sortType) {
        this.f82235d.m156238c(selectedSortType);
        this.f82240i = sortType;
    }

    public RecommendFilterView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82236e = new ArrayList();
        this.f82237f = new ArrayList();
        this.f82243l = new C22314c();
        this.f82244m = new C22315d();
        View.inflate(context, C8207R.layout.view_recommend_filter, this);
        m88857t();
    }
}
