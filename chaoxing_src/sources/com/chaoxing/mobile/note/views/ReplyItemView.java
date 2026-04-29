package com.chaoxing.mobile.note.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.note.views.ReplyItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplyItemView extends LinearLayout {

    /* renamed from: a */
    public ReplyItemTextView f68242a;

    /* renamed from: b */
    public TextView f68243b;

    /* renamed from: c */
    public TopicReply f68244c;

    /* renamed from: d */
    public CooperateNoteReply f68245d;

    public ReplyItemView(Context context) {
        this(context, null);
    }

    public void setTopicReply(TopicReply topicReply) {
        this.f68244c = topicReply;
        m74021d(topicReply.isShowAll());
        this.f68242a.getIsEllipsizedLiveData().removeObservers((LifecycleOwner) getContext());
        this.f68242a.getIsEllipsizedLiveData().observe((LifecycleOwner) getContext(), new Observer() { // from class: gk.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReplyItemView.m74018a(this.f127949a, (Boolean) obj);
            }
        });
    }

    public ReplyItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        setOrientation(1);
        ReplyItemTextView replyItemTextView = new ReplyItemTextView(getContext(), attrs);
        this.f68242a = replyItemTextView;
        replyItemTextView.setId(C8207R.id.tvReplyContent);
        addView(this.f68242a, new LinearLayout.LayoutParams(-1, -2));
        TextView textView = new TextView(getContext());
        this.f68243b = textView;
        textView.setText(C8207R.string.message_tip_show_more);
        this.f68243b.setTextColor(-16737793);
        this.f68243b.setTextSize(16.0f);
        this.f68243b.setVisibility(8);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) C6514d.m23592a(getContext(), 10.0f);
        addView(this.f68243b, layoutParams);
        this.f68243b.setOnClickListener(new View.OnClickListener() { // from class: gk.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReplyItemView.m74019b(this.f127951a, view);
            }
        });
    }

    /* renamed from: d */
    public void m74021d(boolean show) {
        this.f68242a.m74017g(show);
        if (show) {
            this.f68243b.setText(C8207R.string.message_tip_show_less);
        } else {
            this.f68243b.setText(C8207R.string.message_tip_show_more);
        }
        TopicReply topicReply = this.f68244c;
        if (topicReply != null) {
            topicReply.setShowAll(show);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m74018a(ReplyItemView replyItemView, Boolean bool) {
        replyItemView.getClass();
        if (bool.booleanValue()) {
            replyItemView.f68243b.setVisibility(0);
        } else {
            replyItemView.f68243b.setVisibility(8);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m74019b(ReplyItemView replyItemView, View view) {
        replyItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        replyItemView.m74021d(!replyItemView.f68242a.m74016f());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m74020c(ReplyItemView replyItemView, Boolean bool) {
        replyItemView.getClass();
        if (bool.booleanValue()) {
            replyItemView.f68243b.setVisibility(0);
        } else {
            replyItemView.f68243b.setVisibility(8);
        }
    }

    public void setTopicReply(CooperateNoteReply cooperateNoteReply) {
        this.f68245d = cooperateNoteReply;
        m74021d(true);
        this.f68242a.getIsEllipsizedLiveData().removeObservers((LifecycleOwner) getContext());
        this.f68242a.getIsEllipsizedLiveData().observe((LifecycleOwner) getContext(), new Observer() { // from class: gk.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReplyItemView.m74020c(this.f127950a, (Boolean) obj);
            }
        });
    }
}
