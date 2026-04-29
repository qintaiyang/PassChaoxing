package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.BigEmojiPanel;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.study.account.InterfaceC24110v;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveEmojiPanel extends LinearLayout {

    /* renamed from: a */
    public SmallEmojiPanel f58758a;

    /* renamed from: b */
    public BigEmojiPanel f58759b;

    /* renamed from: c */
    public InterfaceC16469e f58760c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveEmojiPanel$a */
    public class C16465a implements InterfaceC9915k3 {
        public C16465a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: D4 */
        public C9922m mo29751D4() {
            return new C9922m(PageType.DEFAULT, null);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            if (LiveEmojiPanel.this.f58760c != null) {
                LiveEmojiPanel.this.f58760c.mo63733b(smileData);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: F1 */
        public void mo29754F1(int operation) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: i3 */
        public void mo29784i3(ExpressionInfo expressionInfo) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: K */
        public void mo29763K() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: f6 */
        public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveEmojiPanel$b */
    public class C16466b implements BigEmojiPanel.InterfaceC16385c {
        public C16466b() {
        }

        @Override // com.chaoxing.mobile.live.BigEmojiPanel.InterfaceC16385c
        /* renamed from: a */
        public void mo63351a(C16605b.b info) {
            if (LiveEmojiPanel.this.f58760c != null) {
                LiveEmojiPanel.this.f58760c.mo63732a(info);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveEmojiPanel$c */
    public class ViewOnClickListenerC16467c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RelativeLayout f58763a;

        /* renamed from: b */
        public final /* synthetic */ RelativeLayout f58764b;

        public ViewOnClickListenerC16467c(final RelativeLayout val$smallEmoji, final RelativeLayout val$bigEmoji) {
            this.f58763a = val$smallEmoji;
            this.f58764b = val$bigEmoji;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f58763a.setBackgroundColor(LiveEmojiPanel.this.getContext().getResources().getColor(C8207R.color.chat_expression));
            this.f58764b.setBackgroundColor(LiveEmojiPanel.this.getContext().getResources().getColor(C8207R.color.white));
            LiveEmojiPanel.this.f58758a.setVisibility(0);
            LiveEmojiPanel.this.f58759b.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveEmojiPanel$d */
    public class ViewOnClickListenerC16468d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RelativeLayout f58766a;

        /* renamed from: b */
        public final /* synthetic */ RelativeLayout f58767b;

        public ViewOnClickListenerC16468d(final RelativeLayout val$smallEmoji, final RelativeLayout val$bigEmoji) {
            this.f58766a = val$smallEmoji;
            this.f58767b = val$bigEmoji;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f58766a.setBackgroundColor(LiveEmojiPanel.this.getContext().getResources().getColor(C8207R.color.white));
            this.f58767b.setBackgroundColor(LiveEmojiPanel.this.getContext().getResources().getColor(C8207R.color.chat_expression));
            LiveEmojiPanel.this.f58758a.setVisibility(8);
            LiveEmojiPanel.this.f58759b.setVisibility(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveEmojiPanel$e */
    public interface InterfaceC16469e {
        /* renamed from: a */
        void mo63732a(C16605b.b info);

        /* renamed from: b */
        void mo63733b(SmileUtils.C10002a smileData);
    }

    public LiveEmojiPanel(Context context) {
        this(context, null);
    }

    public LiveEmojiPanel(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setOnEmojiListener(InterfaceC16469e onEmojiListener) {
        this.f58760c = onEmojiListener;
    }

    public LiveEmojiPanel(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m63783d();
    }

    /* renamed from: d */
    public final void m63783d() {
        View.inflate(getContext(), C8207R.layout.view_live_emoji, this);
        SmallEmojiPanel smallEmojiPanel = (SmallEmojiPanel) findViewById(C8207R.id.smile_panel);
        this.f58758a = smallEmojiPanel;
        smallEmojiPanel.setItemClickListener(new C16465a());
        BigEmojiPanel bigEmojiPanel = (BigEmojiPanel) findViewById(C8207R.id.big_smile_panel);
        this.f58759b = bigEmojiPanel;
        bigEmojiPanel.setOnItemClickListener(new C16466b());
        this.f58758a.setVisibility(8);
        this.f58759b.setVisibility(0);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlSmile);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C8207R.id.rlBigSmile);
        relativeLayout.setBackgroundColor(getContext().getResources().getColor(C8207R.color.white));
        relativeLayout2.setBackgroundColor(getContext().getResources().getColor(C8207R.color.chat_expression));
        relativeLayout.setOnClickListener(new ViewOnClickListenerC16467c(relativeLayout, relativeLayout2));
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC16468d(relativeLayout, relativeLayout2));
    }
}
