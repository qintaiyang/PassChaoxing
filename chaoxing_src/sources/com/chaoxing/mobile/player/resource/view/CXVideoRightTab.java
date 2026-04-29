package com.chaoxing.mobile.player.resource.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.player.resource.model.VideoData;
import com.chaoxing.mobile.player.resource.view.VideoCollectionAdapter;
import com.chaoxing.mobile.player.web.model.VideoSeriesInfo;
import com.chaoxing.mobile.player.web.model.VideoSeriesItem;
import com.chaoxing.videoplayer.C24946R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CXVideoRightTab extends RelativeLayout {

    /* renamed from: a */
    public TextView f75979a;

    /* renamed from: b */
    public TextView f75980b;

    /* renamed from: c */
    public RecyclerView f75981c;

    /* renamed from: d */
    public TextView f75982d;

    /* renamed from: e */
    public VideoCollectionAdapter f75983e;

    /* renamed from: f */
    public List<VideoSeriesItem> f75984f;

    /* renamed from: g */
    public VideoCollectionAdapter.InterfaceC20683c f75985g;

    /* renamed from: h */
    public InterfaceC20680c f75986h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.view.CXVideoRightTab$a */
    public class C20678a implements VideoCollectionAdapter.InterfaceC20683c {
        public C20678a() {
        }

        @Override // com.chaoxing.mobile.player.resource.view.VideoCollectionAdapter.InterfaceC20683c
        /* renamed from: a */
        public void mo81800a(VideoSeriesItem videoItem) {
            if (CXVideoRightTab.this.f75986h != null) {
                CXVideoRightTab.this.f75986h.mo81749a(videoItem, CXVideoRightTab.this.f75983e.m81804q());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.resource.view.CXVideoRightTab$b */
    public class ViewOnClickListenerC20679b implements View.OnClickListener {
        public ViewOnClickListenerC20679b() {
        }

        public /* synthetic */ ViewOnClickListenerC20679b(CXVideoRightTab cXVideoRightTab, C20678a c20678a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CXVideoRightTab.this.f75979a) {
                CXVideoRightTab.this.f75979a.setTextColor(-1);
                CXVideoRightTab.this.f75979a.setTypeface(Typeface.defaultFromStyle(1));
                CXVideoRightTab.this.f75980b.setTextColor(Color.parseColor("#999999"));
                CXVideoRightTab.this.f75980b.setTypeface(Typeface.defaultFromStyle(0));
                CXVideoRightTab.this.f75981c.setVisibility(0);
                CXVideoRightTab.this.f75982d.setVisibility(8);
            } else if (v11 == CXVideoRightTab.this.f75980b) {
                CXVideoRightTab.this.f75979a.setTextColor(Color.parseColor("#999999"));
                CXVideoRightTab.this.f75979a.setTypeface(Typeface.defaultFromStyle(0));
                CXVideoRightTab.this.f75980b.setTextColor(-1);
                CXVideoRightTab.this.f75980b.setTypeface(Typeface.defaultFromStyle(1));
                CXVideoRightTab.this.f75981c.setVisibility(8);
                CXVideoRightTab.this.f75982d.setVisibility(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.resource.view.CXVideoRightTab$c */
    public interface InterfaceC20680c {
        /* renamed from: a */
        void mo81749a(VideoSeriesItem videoItem, int position);
    }

    public CXVideoRightTab(Context context) {
        super(context);
        this.f75984f = new ArrayList();
        this.f75985g = new C20678a();
        m81799h(context);
    }

    /* renamed from: g */
    public VideoSeriesItem m81798g(int position) {
        List<VideoSeriesItem> list = this.f75984f;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    public int getSelectedPosition() {
        VideoCollectionAdapter videoCollectionAdapter = this.f75983e;
        if (videoCollectionAdapter == null) {
            return 0;
        }
        return videoCollectionAdapter.m81804q();
    }

    public int getVideoCount() {
        List<VideoSeriesItem> list = this.f75984f;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f75984f.size();
    }

    /* renamed from: h */
    public final void m81799h(Context context) {
        View.inflate(context, C24946R.layout.view_video_right_tab, this);
        this.f75979a = (TextView) findViewById(C24946R.id.menu_collection);
        this.f75980b = (TextView) findViewById(C24946R.id.menu_introduction);
        RecyclerView recyclerView = (RecyclerView) findViewById(C24946R.id.rv_collection);
        this.f75981c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        TextView textView = (TextView) findViewById(C24946R.id.tv_introduction);
        this.f75982d = textView;
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        VideoCollectionAdapter videoCollectionAdapter = new VideoCollectionAdapter(context);
        this.f75983e = videoCollectionAdapter;
        videoCollectionAdapter.m81805r(this.f75985g);
        this.f75981c.setAdapter(this.f75983e);
        C20678a c20678a = null;
        this.f75979a.setOnClickListener(new ViewOnClickListenerC20679b(this, c20678a));
        this.f75980b.setOnClickListener(new ViewOnClickListenerC20679b(this, c20678a));
    }

    public void setChangedListener(InterfaceC20680c changedListener) {
        this.f75986h = changedListener;
    }

    public void setDataList(VideoData videoData) {
        if (videoData == null) {
            return;
        }
        List<VideoSeriesItem> itemList = videoData.getItemList();
        if (itemList != null) {
            this.f75984f.clear();
            this.f75984f.addAll(itemList);
            this.f75983e.m81807t(this.f75984f);
        }
        setIntroductionText(videoData.getVideo());
    }

    public void setIntroductionText(VideoSeriesInfo seriesInfo) {
        String str;
        if (seriesInfo != null) {
            if (TextUtils.isEmpty(seriesInfo.getSpeaker())) {
                str = "";
            } else {
                str = "讲师：" + seriesInfo.getSpeaker() + "\n";
            }
            if (!TextUtils.isEmpty(seriesInfo.getSpeakerPosition())) {
                str = str + "职位：" + seriesInfo.getSpeakerPosition() + "\n";
            }
            if (!TextUtils.isEmpty(seriesInfo.getSpeakerInstructors())) {
                str = str + "视频简介：" + seriesInfo.getSpeakerInstructors() + "\n";
            }
            if (!TextUtils.isEmpty(seriesInfo.getSummary())) {
                str = str + "  " + seriesInfo.getSummary();
            }
        } else {
            str = "";
        }
        if (str.trim().equals("")) {
            str = "暂无简介";
        }
        this.f75982d.setText(str);
    }

    public void setSelectedPosition(int position) {
        VideoCollectionAdapter videoCollectionAdapter;
        if (position < 0 || position > this.f75984f.size() || (videoCollectionAdapter = this.f75983e) == null) {
            return;
        }
        videoCollectionAdapter.m81806s(position);
    }

    public CXVideoRightTab(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f75984f = new ArrayList();
        this.f75985g = new C20678a();
        m81799h(context);
    }

    public CXVideoRightTab(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f75984f = new ArrayList();
        this.f75985g = new C20678a();
        m81799h(context);
    }
}
