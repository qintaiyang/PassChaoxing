package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewTopicListHeader extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public Context f55670a;

    /* renamed from: b */
    public View f55671b;

    /* renamed from: c */
    public int f55672c;

    /* renamed from: d */
    public GroupHead f55673d;

    /* renamed from: e */
    public TextView f55674e;

    /* renamed from: f */
    public TextView f55675f;

    /* renamed from: g */
    public TextView f55676g;

    /* renamed from: h */
    public Button f55677h;

    /* renamed from: i */
    public SpannableString f55678i;

    /* renamed from: j */
    public InterfaceC15837c f55679j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListHeader$a */
    public class ViewOnClickListenerC15835a implements View.OnClickListener {
        public ViewOnClickListenerC15835a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListHeader$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC15836b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15836b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopicListHeader viewTopicListHeader = ViewTopicListHeader.this;
            viewTopicListHeader.f55672c = viewTopicListHeader.getHeight();
            ViewTopicListHeader.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopicListHeader$c */
    public interface InterfaceC15837c {
        /* renamed from: a */
        void m61073a();
    }

    public ViewTopicListHeader(Context context) {
        super(context);
        m61071b(context);
    }

    /* renamed from: b */
    public final void m61071b(Context context) {
        this.f55670a = context;
        this.f55671b = LayoutInflater.from(context).inflate(C8207R.layout.topic_list_header, (ViewGroup) null);
        addView(this.f55671b, new RelativeLayout.LayoutParams(-1, -2));
        this.f55671b.setOnClickListener(new ViewOnClickListenerC15835a());
        m61072c(this.f55671b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15836b());
    }

    /* renamed from: c */
    public final void m61072c(View view) {
        this.f55673d = (GroupHead) view.findViewById(C8207R.id.ivGroup);
        this.f55674e = (TextView) view.findViewById(C8207R.id.tvGroup);
        this.f55675f = (TextView) view.findViewById(C8207R.id.tvGroupMembers);
        this.f55676g = (TextView) view.findViewById(C8207R.id.tvTopicNumber);
        Button button = (Button) view.findViewById(C8207R.id.btnJoin);
        this.f55677h = button;
        button.setOnClickListener(this);
    }

    public void setData(Group groupInfo) {
        if (groupInfo == null) {
            return;
        }
        this.f55674e.setText(groupInfo.getName());
        this.f55675f.setText(groupInfo.getMem_count() + "");
        this.f55676g.setText(groupInfo.getTopic_Count() + "");
        if (groupInfo.getLogo_img() == null) {
            this.f55673d.setPhotoList(groupInfo.getPhotoList());
        } else {
            this.f55673d.setUrl(groupInfo.getLogo_img().getLitimg());
        }
        if (groupInfo.getStatus_join() == 0) {
            this.f55677h.setVisibility(8);
        } else {
            this.f55677h.setVisibility(0);
        }
    }

    public void setTopicListHeaderListener(InterfaceC15837c topicListHeaderListener) {
        this.f55679j = topicListHeaderListener;
    }

    public ViewTopicListHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61071b(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC15837c interfaceC15837c;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnJoin && (interfaceC15837c = this.f55679j) != null) {
            interfaceC15837c.m61073a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ViewTopicListHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61071b(context);
    }
}
