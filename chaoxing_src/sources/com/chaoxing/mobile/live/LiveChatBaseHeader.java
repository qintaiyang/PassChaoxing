package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatBaseHeader extends LinearLayout {

    /* renamed from: a */
    public InterfaceC16445a f58683a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatBaseHeader$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC16445a {
        /* renamed from: a */
        void mo63577a();

        /* renamed from: b */
        void mo63563b();

        /* renamed from: c */
        void mo63564c();

        /* renamed from: d */
        void mo63565d();

        /* renamed from: e */
        void mo63566e(CharSequence msg);

        /* renamed from: f */
        void mo63567f();

        /* renamed from: g */
        void mo63568g(CharSequence cs2);

        /* renamed from: h */
        void mo63569h();
    }

    public LiveChatBaseHeader(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void mo63576a() {
        setOrientation(0);
    }

    public LiveChatBaseHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setOnLiveChatHeaderListener(InterfaceC16445a onLiveChatHeaderListener) {
        this.f58683a = onLiveChatHeaderListener;
    }

    public LiveChatBaseHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        mo63576a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveChatBaseHeader$b */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public static class C16446b implements InterfaceC16445a {
        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: e */
        public void mo63566e(CharSequence msg) {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: g */
        public void mo63568g(CharSequence cs2) {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: a */
        public void mo63577a() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: b */
        public void mo63563b() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: c */
        public void mo63564c() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: d */
        public void mo63565d() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: f */
        public void mo63567f() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: h */
        public void mo63569h() {
        }
    }
}
