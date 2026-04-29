package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.group.Topic;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewTopTopic extends RelativeLayout {

    /* renamed from: a */
    public Context f55519a;

    /* renamed from: b */
    public LayoutInflater f55520b;

    /* renamed from: c */
    public View f55521c;

    /* renamed from: d */
    public int f55522d;

    /* renamed from: e */
    public LinearLayout f55523e;

    /* renamed from: f */
    public InterfaceC15792d f55524f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopTopic$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC15789a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15789a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTopTopic viewTopTopic = ViewTopTopic.this;
            viewTopTopic.f55522d = viewTopTopic.getHeight();
            ViewTopTopic.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopTopic$b */
    public class ViewOnLongClickListenerC15790b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f55526a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55527b;

        public ViewOnLongClickListenerC15790b(final View val$viewCover, final Topic val$item) {
            this.f55526a = val$viewCover;
            this.f55527b = val$item;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewTopTopic.this.f55524f != null) {
                ViewTopTopic.this.f55524f.m60994f(view, this.f55526a, this.f55527b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopTopic$c */
    public class ViewOnClickListenerC15791c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f55529a;

        /* renamed from: b */
        public final /* synthetic */ Topic f55530b;

        public ViewOnClickListenerC15791c(final TextView val$tvNotReadTag, final Topic val$item) {
            this.f55529a = val$tvNotReadTag;
            this.f55530b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewTopTopic.this.f55524f != null) {
                this.f55529a.setVisibility(8);
                ViewTopTopic.this.f55524f.m60993a(this.f55530b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewTopTopic$d */
    public interface InterfaceC15792d {
        /* renamed from: a */
        void m60993a(Topic item);

        /* renamed from: f */
        void m60994f(View parentView, View viewCover, Topic item);
    }

    public ViewTopTopic(Context context) {
        super(context);
        m60991c(context);
    }

    /* renamed from: c */
    public final void m60991c(Context context) {
        this.f55519a = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f55520b = layoutInflaterFrom;
        this.f55521c = layoutInflaterFrom.inflate(C8207R.layout.view_top_topic, (ViewGroup) null);
        addView(this.f55521c, new RelativeLayout.LayoutParams(-1, 0));
        m60992d(this.f55521c);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15789a());
    }

    /* renamed from: d */
    public final void m60992d(View view) {
        this.f55523e = (LinearLayout) view.findViewById(C8207R.id.llTopicList);
    }

    public void setData(List<Topic> topicList) {
        this.f55523e.removeAllViews();
        if (topicList == null || topicList.isEmpty()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f55521c.getLayoutParams();
            layoutParams.height = 0;
            this.f55521c.setLayoutParams(layoutParams);
            return;
        }
        for (int i11 = 0; i11 < topicList.size(); i11++) {
            Topic topic = topicList.get(i11);
            List<Attachment> attachment = topic.getAttachment();
            View viewInflate = this.f55520b.inflate(C8207R.layout.item_top_topic, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(C8207R.id.viewCover);
            ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivMissionHeader);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvTag);
            TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvNotReadTag);
            textView2.setVisibility(8);
            textView.setVisibility(0);
            imageView.setVisibility(8);
            viewInflate.setOnLongClickListener(new ViewOnLongClickListenerC15790b(viewFindViewById, topic));
            TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            String title = topic.getTitle();
            if (C26117w.m106865q(title)) {
                title = topic.getContent();
            }
            if (C26117w.m106865q(title) && topic.getContent_imgs() != null && !topic.getContent_imgs().isEmpty()) {
                title = "[图片]";
            }
            if (C26117w.m106865q(title) && attachment != null && !attachment.isEmpty()) {
                title = "[附件]";
            }
            if (topic.isActiveTopic()) {
                AttMission att_mission = topic.getAttachment().get(0).getAtt_mission();
                if (att_mission != null) {
                    int atype = att_mission.getAtype();
                    if (atype == 37) {
                        AttChatGroup att_chat_group = topic.getAttachment().get(0).getAtt_chat_group();
                        if (att_chat_group != null) {
                            title = att_chat_group.getGroupName() + "群聊";
                        }
                    } else if (atype == 34 || atype == 2) {
                        title = att_mission.getTitle();
                    }
                }
                textView.setText(this.f55519a.getString(C8207R.string.note_top));
                if (topic.getAlreadlyRead() == 1) {
                    textView2.setVisibility(0);
                } else {
                    textView2.setVisibility(8);
                }
            } else {
                textView.setText(this.f55519a.getString(C8207R.string.note_top));
            }
            textView3.setText(title);
            viewInflate.setTag(textView2);
            viewInflate.setOnClickListener(new ViewOnClickListenerC15791c(textView2, topic));
            View viewFindViewById2 = viewInflate.findViewById(C8207R.id.viewLine);
            if (i11 == topicList.size() - 1) {
                viewFindViewById2.setVisibility(8);
            } else {
                viewFindViewById2.setVisibility(0);
            }
            this.f55523e.addView(viewInflate);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f55521c.getLayoutParams();
        layoutParams2.height = -2;
        this.f55521c.setLayoutParams(layoutParams2);
    }

    public void setOnItemClickListener(InterfaceC15792d onItemClickListener) {
        this.f55524f = onItemClickListener;
    }

    public ViewTopTopic(Context context, AttributeSet attrs) {
        super(context, attrs);
        m60991c(context);
    }

    public ViewTopTopic(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m60991c(context);
    }
}
