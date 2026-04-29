package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.view.VideoCollectionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CXVideoRightTab extends RelativeLayout {

    /* renamed from: a */
    public TextView f95394a;

    /* renamed from: b */
    public TextView f95395b;

    /* renamed from: c */
    public RecyclerView f95396c;

    /* renamed from: d */
    public TextView f95397d;

    /* renamed from: e */
    public VideoCollectionAdapter f95398e;

    /* renamed from: f */
    public List<VideoItem> f95399f;

    /* renamed from: g */
    public VideoCollectionAdapter.InterfaceC25041c f95400g;

    /* renamed from: h */
    public InterfaceC25020c f95401h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXVideoRightTab$a */
    public class C25018a implements VideoCollectionAdapter.InterfaceC25041c {
        public C25018a() {
        }

        @Override // com.chaoxing.videoplayer.view.VideoCollectionAdapter.InterfaceC25041c
        /* renamed from: a */
        public void mo102619a(VideoItem videoItem) {
            CXVideoRightTab.this.setIntroductionText(videoItem);
            if (CXVideoRightTab.this.f95401h != null) {
                CXVideoRightTab.this.f95401h.mo102494a(videoItem, CXVideoRightTab.this.f95398e.m102666q());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.CXVideoRightTab$b */
    public class ViewOnClickListenerC25019b implements View.OnClickListener {
        public ViewOnClickListenerC25019b() {
        }

        public /* synthetic */ ViewOnClickListenerC25019b(CXVideoRightTab cXVideoRightTab, C25018a c25018a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CXVideoRightTab.this.f95394a) {
                CXVideoRightTab.this.f95394a.setTextColor(-1);
                CXVideoRightTab.this.f95394a.setTypeface(Typeface.defaultFromStyle(1));
                CXVideoRightTab.this.f95395b.setTextColor(Color.parseColor("#999999"));
                CXVideoRightTab.this.f95395b.setTypeface(Typeface.defaultFromStyle(0));
                CXVideoRightTab.this.f95396c.setVisibility(0);
                CXVideoRightTab.this.f95397d.setVisibility(8);
            } else if (v11 == CXVideoRightTab.this.f95395b) {
                CXVideoRightTab.this.f95394a.setTextColor(Color.parseColor("#999999"));
                CXVideoRightTab.this.f95394a.setTypeface(Typeface.defaultFromStyle(0));
                CXVideoRightTab.this.f95395b.setTextColor(-1);
                CXVideoRightTab.this.f95395b.setTypeface(Typeface.defaultFromStyle(1));
                CXVideoRightTab.this.f95396c.setVisibility(8);
                CXVideoRightTab.this.f95397d.setVisibility(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXVideoRightTab$c */
    public interface InterfaceC25020c {
        /* renamed from: a */
        void mo102494a(VideoItem videoItem, int position);
    }

    public CXVideoRightTab(Context context) {
        super(context);
        this.f95399f = new ArrayList();
        this.f95400g = new C25018a();
        m102618g(context);
    }

    /* renamed from: g */
    public final void m102618g(Context context) {
        View.inflate(context, C24946R.layout.view_video_right_tab, this);
        this.f95394a = (TextView) findViewById(C24946R.id.menu_collection);
        this.f95395b = (TextView) findViewById(C24946R.id.menu_introduction);
        RecyclerView recyclerView = (RecyclerView) findViewById(C24946R.id.rv_collection);
        this.f95396c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        TextView textView = (TextView) findViewById(C24946R.id.tv_introduction);
        this.f95397d = textView;
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        VideoCollectionAdapter videoCollectionAdapter = new VideoCollectionAdapter(context);
        this.f95398e = videoCollectionAdapter;
        videoCollectionAdapter.m102667r(this.f95400g);
        this.f95396c.setAdapter(this.f95398e);
        C25018a c25018a = null;
        this.f95394a.setOnClickListener(new ViewOnClickListenerC25019b(this, c25018a));
        this.f95395b.setOnClickListener(new ViewOnClickListenerC25019b(this, c25018a));
    }

    public void setChangedListener(InterfaceC25020c changedListener) {
        this.f95401h = changedListener;
    }

    public void setDataList(List<VideoItem> items) {
        if (items != null) {
            this.f95399f.clear();
            this.f95399f.addAll(items);
            this.f95398e.m102669t(this.f95399f);
            setIntroductionText(this.f95399f.get(this.f95398e.m102666q()));
        }
    }

    public void setIntroductionText(VideoItem videoItem) {
        if (videoItem != null) {
            this.f95397d.setText(videoItem.getIntroduction());
        }
    }

    public void setSelectedPosition(int position) {
        if (position < 0 || position > this.f95399f.size()) {
            return;
        }
        VideoCollectionAdapter videoCollectionAdapter = this.f95398e;
        if (videoCollectionAdapter != null) {
            videoCollectionAdapter.m102668s(position);
        }
        List<VideoItem> list = this.f95399f;
        if (list == null || list.isEmpty()) {
            return;
        }
        setIntroductionText(this.f95399f.get(position));
    }

    public CXVideoRightTab(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f95399f = new ArrayList();
        this.f95400g = new C25018a();
        m102618g(context);
    }

    public CXVideoRightTab(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95399f = new ArrayList();
        this.f95400g = new C25018a();
        m102618g(context);
    }
}
