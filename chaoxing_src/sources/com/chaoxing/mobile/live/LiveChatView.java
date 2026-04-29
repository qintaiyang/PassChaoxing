package com.chaoxing.mobile.live;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveEmojiPanel;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.EnumMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatView extends LinearLayout {

    /* renamed from: a */
    public LiveChatHeader f58721a;

    /* renamed from: b */
    public LiveEmojiPanel f58722b;

    /* renamed from: c */
    public LiveChatBaseHeader.InterfaceC16445a f58723c;

    /* renamed from: d */
    public final EnumMap<HeaderStatus, InterfaceC16458c> f58724d;

    /* renamed from: e */
    public final EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e> f58725e;

    /* renamed from: f */
    public InterfaceC16459d f58726f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum HeaderStatus {
        REPLAY_PUSH_DEFAULT_HEADER_STATUS,
        REPLAY_PULL_DEFAULT_HEADER_STATUS,
        REPLAY_PUSH_EDIT_HEADER_STATUS,
        REPLAY_PULL_EDIT_HEADER_STATUS,
        REPLAY_PUSH_EMOJI_HEADER_STATUS,
        REPLAY_PULL_EMOJI_HEADER_STATUS,
        REPLAY_PUSH_KEYBOARD_HEADER_STATUS,
        REPLAY_PULL_KEYBOARD_HEADER_STATUS,
        REPLAY_PUSH_LARGE_SCREEN_DEFAULT_HEADER_STATUS,
        REPLAY_PULL_LARGE_SCREEN_DEFAULT_HEADER_STATUS,
        REPLAY_PUSH_LARGE_SCREEN_EDIT_HEADER_STATUS,
        REPLAY_PULL_LARGE_SCREEN_EDIT_HEADER_STATUS,
        REPLAY_PUSH_LARGE_SCREEN_EMOJI_HEADER_STATUS,
        REPLAY_PULL_LARGE_SCREEN_EMOJI_HEADER_STATUS,
        REPLAY_PUSH_LARGE_SCREEN_KEYBOARD_HEADER_STATUS,
        REPLAY_PULL_LARGE_SCREEN_KEYBOARD_HEADER_STATUS,
        STREAM_DEFAULT_HEADER_STATUS,
        STREAM_EDIT_HEADER_STATUS,
        STREAM_EMOJI_HEADER_STATUS,
        STREAM_KEYBOARD_HEADER_STATUS,
        STREAM_LARGE_SCREEN_DEFAULT_HEADER_STATUS,
        STREAM_LARGE_SCREEN_EDIT_HEADER_STATUS,
        STREAM_LARGE_SCREEN_EMOJI_HEADER_STATUS,
        STREAM_LARGE_SCREEN_KEYBOARD_HEADER_STATUS,
        PLAY_DEFAULT_HEADER_STATUS,
        PLAY_EDIT_HEADER_STATUS,
        PLAY_EMOJI_HEADER_STATUS,
        PLAY_KEYBOARD_HEADER_STATUS,
        PUSH_CHAT_FORBIDDEN,
        PULL_CHAT_FORBIDDEN,
        PUSH_CHAT_NOT_FORBIDDEN,
        PULL_CHAT_NOT_FORBIDDEN,
        PUSH_LARGE_SCREEN_CHAT_FORBIDDEN,
        PUSH_LARGE_SCREEN_CHAT_NOT_FORBIDDEN,
        CHAT_VERIFIABLE,
        CHAT_NOT_VERIFIABLE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PlayLargeScreenHeaderStatus {
        PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS,
        PLAY_LARGE_SCREEN_EDIT_HEADER_STATUS,
        PLAY_LARGE_SCREEN_EMOJI_HEADER_STATUS,
        PLAY_LARGE_SCREEN_KEYBOARD_HEADER_STATUS
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatView$a */
    public class C16456a implements LiveEmojiPanel.InterfaceC16469e {
        public C16456a() {
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: a */
        public void mo63732a(C16605b.b info) {
            if (LiveChatView.this.f58723c != null) {
                LiveChatView.this.f58723c.mo63566e(info.m64570b());
            }
            LiveChatView.this.m63701V();
        }

        @Override // com.chaoxing.mobile.live.LiveEmojiPanel.InterfaceC16469e
        /* renamed from: b */
        public void mo63733b(SmileUtils.C10002a smileData) {
            try {
                if ("[del]".equals(smileData.f33455a)) {
                    LiveChatView.this.f58721a.m63602b().m64755d().onKeyDown(67, new KeyEvent(0, 67));
                    return;
                }
                int selectionStart = LiveChatView.this.f58721a.m63602b().m64755d().getSelectionStart();
                Spannable smiledText = SmileUtils.getSmiledText(LiveChatView.this.getContext(), smileData);
                Editable editableText = LiveChatView.this.f58721a.m63602b().m64755d().getEditableText();
                if (selectionStart >= 0 && selectionStart < editableText.length()) {
                    editableText.insert(selectionStart, smiledText);
                    return;
                }
                editableText.append((CharSequence) smiledText);
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveChatView$b */
    public class RunnableC16457b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16457b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8162a.m31305e(LiveChatView.this.getEditText());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatView$c */
    public interface InterfaceC16458c {
        /* renamed from: a */
        void mo63734a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatView$d */
    public interface InterfaceC16459d {
        /* renamed from: a */
        void m63735a(boolean isForbiddenVisibile, boolean isRewardVisibile, boolean isNoteVisibilie, boolean isEmojiVisibile, boolean isKeyboardVisibile, boolean isPraiseVisibile, boolean isSendVisibile);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatView$e */
    public interface InterfaceC16460e {
        /* renamed from: a */
        void mo63736a(boolean isReward);
    }

    public LiveChatView(Context context) {
        this(context, null);
    }

    /* renamed from: A0 */
    public final void m63678A0() {
        m63693P0(true, false, false, true, false, false);
    }

    /* renamed from: C0 */
    public final void m63680C0() {
        m63693P0(true, false, false, false, true, false);
    }

    /* renamed from: D0 */
    public final void m63681D0() {
        m63693P0(true, false, false, true, false, false);
    }

    /* renamed from: H0 */
    public final void m63685H0() {
        m63693P0(true, false, false, true, false, false);
    }

    /* renamed from: J0 */
    public final void m63687J0() {
        m63693P0(true, false, false, false, true, false);
    }

    /* renamed from: L0 */
    public final void m63689L0() {
        m63693P0(true, false, false, true, false, false);
    }

    /* renamed from: N0 */
    public final void m63691N0() {
        m63693P0(true, false, false, false, true, false);
    }

    /* renamed from: O0 */
    public final void m63692O0() {
        m63693P0(true, false, false, true, false, false);
    }

    /* renamed from: X */
    public final void m63703X() {
        setOrientation(1);
        View.inflate(getContext(), C8207R.layout.live_chat_view, this);
        this.f58721a = (LiveChatHeader) findViewById(C8207R.id.chat_header);
        LiveEmojiPanel liveEmojiPanel = (LiveEmojiPanel) findViewById(C8207R.id.emoji_panel);
        this.f58722b = liveEmojiPanel;
        liveEmojiPanel.setOnEmojiListener(new C16456a());
    }

    /* renamed from: Y */
    public final void m63704Y() {
        m63693P0(false, false, true, false, false, true);
    }

    /* renamed from: a0 */
    public final void m63706a0() {
        m63693P0(false, false, false, false, true, false);
    }

    /* renamed from: b0 */
    public final void m63707b0() {
        m63693P0(false, false, false, true, false, false);
    }

    /* renamed from: c0 */
    public final void m63708c0(boolean isReward) {
        m63693P0(false, isReward, false, true, false, true);
    }

    /* renamed from: e0 */
    public final void m63710e0(boolean isReward) {
        m63693P0(false, isReward, false, false, true, false);
    }

    /* renamed from: f0 */
    public final void m63711f0(boolean isReward) {
        m63693P0(false, isReward, false, true, false, false);
    }

    /* renamed from: o0 */
    public final void m63720o0() {
        m63693P0(false, false, true, false, false, true);
    }

    /* renamed from: q0 */
    public final void m63722q0() {
        m63693P0(false, false, false, false, true, false);
    }

    /* renamed from: r0 */
    public final void m63723r0() {
        m63693P0(false, false, false, true, false, false);
    }

    /* renamed from: s0 */
    public final void m63724s0() {
        m63693P0(false, false, false, true, false, false);
    }

    /* renamed from: u0 */
    public final void m63726u0() {
        m63693P0(false, false, false, false, true, false);
    }

    /* renamed from: v0 */
    public final void m63727v0() {
        m63693P0(false, false, false, true, false, false);
    }

    /* renamed from: w0 */
    public final void m63728w0() {
        m63693P0(true, false, true, false, false, false);
    }

    /* renamed from: y0 */
    public final void m63730y0() {
        m63693P0(true, false, false, false, true, false);
    }

    /* renamed from: z0 */
    public final void m63731z0() {
        m63693P0(true, false, false, true, false, false);
    }

    public LiveChatView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: F0 */
    public void m63683F0() {
        this.f58722b.setVisibility(0);
    }

    /* renamed from: P0 */
    public final void m63693P0(boolean isForbiddenVisibile, boolean isRewardVisibile, boolean isNoteVisibilie, boolean isEmojiVisibile, boolean isKeyboardVisibile, boolean isPraiseVisibile) {
        this.f58721a.m63605e(isForbiddenVisibile ? 0 : 8).m63614n(isRewardVisibile ? 0 : 8).m63612l(isNoteVisibilie ? 0 : 8).m63608h(isEmojiVisibile ? 0 : 8).m63611k(isKeyboardVisibile ? 0 : 8).m63613m(isPraiseVisibile ? 0 : 8).m63616p(getEditText().length() != 0 ? 0 : 8);
        InterfaceC16459d interfaceC16459d = this.f58726f;
        if (interfaceC16459d != null) {
            interfaceC16459d.m63735a(isForbiddenVisibile, isRewardVisibile, isNoteVisibilie, isEmojiVisibile, isKeyboardVisibile, isPraiseVisibile, getEditText().length() != 0);
        }
    }

    /* renamed from: Q */
    public final void m63694Q() {
        this.f58721a.m63602b().m64765n(C8207R.string.topic_not_empty).m64760i(true);
    }

    /* renamed from: Q0 */
    public void m63695Q0(HeaderStatus policy) {
        InterfaceC16458c interfaceC16458c = this.f58724d.get(policy);
        if (interfaceC16458c != null) {
            interfaceC16458c.mo63734a();
        }
    }

    /* renamed from: R */
    public final void m63696R() {
        this.f58721a.m63602b().m64765n(C8207R.string.live_verifiable).m64760i(true);
    }

    /* renamed from: R0 */
    public void m63697R0(PlayLargeScreenHeaderStatus policy, boolean isReward) {
        InterfaceC16460e interfaceC16460e = this.f58725e.get(policy);
        if (interfaceC16460e != null) {
            interfaceC16460e.mo63736a(isReward);
        }
    }

    /* renamed from: U */
    public LiveChatHeader m63700U() {
        return this.f58721a;
    }

    /* renamed from: V */
    public void m63701V() {
        this.f58722b.setVisibility(8);
    }

    /* renamed from: g0 */
    public final void m63712g0() {
        this.f58721a.m63607g(false).m63610j(false).m63615o(false);
        this.f58721a.m63602b().m64765n(C8207R.string.silenting).m64760i(false);
    }

    public LiveChatFooterEditText getEditText() {
        return this.f58721a.m63602b().m64755d();
    }

    /* renamed from: h0 */
    public final void m63713h0() {
        this.f58721a.m63607g(true).m63610j(true).m63615o(true);
        this.f58721a.m63602b().m64765n(C8207R.string.topic_not_empty).m64760i(true);
    }

    /* renamed from: i0 */
    public final void m63714i0() {
        m63715j0(C8207R.drawable.live_chat_forbidden);
    }

    /* renamed from: j0 */
    public final void m63715j0(int bgId) {
        this.f58721a.m63607g(true).m63610j(true).m63615o(true).m63603c(bgId);
        this.f58721a.m63602b().m64765n(C8207R.string.open_silent).m64760i(true);
    }

    /* renamed from: k0 */
    public final void m63716k0() {
        m63717l0(C8207R.drawable.live_chat_not_forbidden);
    }

    /* renamed from: l0 */
    public final void m63717l0(int bgId) {
        this.f58721a.m63607g(true).m63610j(true).m63615o(true).m63603c(bgId);
        this.f58721a.m63602b().m64765n(C8207R.string.topic_not_empty).m64760i(true);
    }

    /* renamed from: m0 */
    public final void m63718m0() {
        m63715j0(C8207R.drawable.live_chat_large_forbidden);
    }

    /* renamed from: n0 */
    public final void m63719n0() {
        m63717l0(C8207R.drawable.live_chat_large_not_forbidden);
    }

    public void setOnChatHeaderVisibleChangedListener(InterfaceC16459d onChatHeaderVisibleChangedListener) {
        this.f58726f = onChatHeaderVisibleChangedListener;
    }

    public void setOnLiveChatHeaderListener(LiveChatBaseHeader.InterfaceC16445a listener) {
        this.f58723c = listener;
        this.f58721a.setOnLiveChatHeaderListener(listener);
        this.f58721a.m63602b().m64767p(listener);
    }

    public LiveChatView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        EnumMap<HeaderStatus, InterfaceC16458c> enumMap = new EnumMap<>(HeaderStatus.class);
        this.f58724d = enumMap;
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.z
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59621a.m63728w0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.b0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59307a.m63720o0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.n0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59434a.m63729x0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.z0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59622a.m63721p0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.a1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59296a.m63730y0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.b1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59308a.m63722q0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.c1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59322a.m63731z0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.d1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59329a.m63723r0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.e1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59346a.m63678A0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_LARGE_SCREEN_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.f1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59350a.m63724s0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.k0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59416a.m63679B0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_LARGE_SCREEN_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.v0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59515a.m63725t0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.g1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59368a.m63680C0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_LARGE_SCREEN_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.h1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59387a.m63726u0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PUSH_LARGE_SCREEN_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.i1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59397a.m63681D0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.REPLAY_PULL_LARGE_SCREEN_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.j1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59410a.m63727v0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.k1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59417a.m63685H0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.l1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59422a.m63686I0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.m1
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59427a.m63687J0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.a0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59295a.m63688K0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_LARGE_SCREEN_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.c0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59321a.m63689L0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_LARGE_SCREEN_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.d0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59328a.m63690M0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_LARGE_SCREEN_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.e0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59345a.m63691N0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.STREAM_LARGE_SCREEN_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.f0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59349a.m63692O0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PLAY_DEFAULT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.g0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59367a.m63704Y();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PLAY_EDIT_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.h0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59386a.m63705Z();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PLAY_EMOJI_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.i0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59396a.m63706a0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PLAY_KEYBOARD_HEADER_STATUS, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.j0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59409a.m63707b0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PUSH_CHAT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.l0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59421a.m63714i0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PULL_CHAT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.m0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59426a.m63712g0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PUSH_CHAT_NOT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.o0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59440a.m63716k0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PULL_CHAT_NOT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.p0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59446a.m63713h0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PUSH_LARGE_SCREEN_CHAT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.q0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59466a.m63718m0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.PUSH_LARGE_SCREEN_CHAT_NOT_FORBIDDEN, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.r0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59478a.m63719n0();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.CHAT_VERIFIABLE, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.s0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59486a.m63696R();
            }
        });
        enumMap.put((EnumMap<HeaderStatus, InterfaceC16458c>) HeaderStatus.CHAT_NOT_VERIFIABLE, (HeaderStatus) new InterfaceC16458c() { // from class: com.chaoxing.mobile.live.t0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16458c
            /* renamed from: a */
            public final void mo63734a() {
                this.f59497a.m63694Q();
            }
        });
        EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e> enumMap2 = new EnumMap<>(PlayLargeScreenHeaderStatus.class);
        this.f58725e = enumMap2;
        enumMap2.put((EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e>) PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_DEFAULT_HEADER_STATUS, (PlayLargeScreenHeaderStatus) new InterfaceC16460e() { // from class: com.chaoxing.mobile.live.u0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16460e
            /* renamed from: a */
            public final void mo63736a(boolean z11) {
                this.f59501a.m63708c0(z11);
            }
        });
        enumMap2.put((EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e>) PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_EDIT_HEADER_STATUS, (PlayLargeScreenHeaderStatus) new InterfaceC16460e() { // from class: com.chaoxing.mobile.live.w0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16460e
            /* renamed from: a */
            public final void mo63736a(boolean z11) {
                this.f59590a.m63709d0(z11);
            }
        });
        enumMap2.put((EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e>) PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_EMOJI_HEADER_STATUS, (PlayLargeScreenHeaderStatus) new InterfaceC16460e() { // from class: com.chaoxing.mobile.live.x0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16460e
            /* renamed from: a */
            public final void mo63736a(boolean z11) {
                this.f59598a.m63710e0(z11);
            }
        });
        enumMap2.put((EnumMap<PlayLargeScreenHeaderStatus, InterfaceC16460e>) PlayLargeScreenHeaderStatus.PLAY_LARGE_SCREEN_KEYBOARD_HEADER_STATUS, (PlayLargeScreenHeaderStatus) new InterfaceC16460e() { // from class: com.chaoxing.mobile.live.y0
            @Override // com.chaoxing.mobile.live.LiveChatView.InterfaceC16460e
            /* renamed from: a */
            public final void mo63736a(boolean z11) {
                this.f59615a.m63711f0(z11);
            }
        });
        m63703X();
    }

    /* renamed from: B0 */
    public final void m63679B0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(true, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: E0 */
    public void m63682E0() {
        m63701V();
        m63702W();
    }

    /* renamed from: G0 */
    public void m63684G0() {
        ((Activity) getContext()).getWindow().setSoftInputMode(18);
        postDelayed(new RunnableC16457b(), 200L);
    }

    /* renamed from: I0 */
    public final void m63686I0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(true, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: K0 */
    public final void m63688K0() {
        m63685H0();
    }

    /* renamed from: M0 */
    public final void m63690M0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(true, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: S */
    public void m63698S() {
        m63702W();
        m63683F0();
    }

    /* renamed from: T */
    public void m63699T() {
        m63701V();
        m63684G0();
    }

    /* renamed from: W */
    public void m63702W() {
        ((Activity) getContext()).getWindow().setSoftInputMode(50);
        C8162a.m31301a(getEditText());
    }

    /* renamed from: Z */
    public final void m63705Z() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(false, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: d0 */
    public final void m63709d0(boolean isReward) {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(false, isReward, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: p0 */
    public final void m63721p0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(false, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: t0 */
    public final void m63725t0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(false, false, false, zM31302b, !zM31302b, false);
    }

    /* renamed from: x0 */
    public final void m63729x0() {
        boolean zM31302b = C8162a.m31302b((Activity) getContext());
        m63693P0(true, false, false, zM31302b, !zM31302b, false);
    }
}
