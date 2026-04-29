package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.TextMixingBean;
import com.chaoxing.mobile.chat.p217ui.ChatMessageBigTextActivity;
import com.chaoxing.mobile.chat.p217ui.ImageTextAdapter;
import com.chaoxing.mobile.util.C22764e;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImageTextMessageView extends TextMessageView {

    /* renamed from: l */
    public SwipeRecyclerView f34182l;

    /* renamed from: m */
    public ImageTextAdapter f34183m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageTextMessageView$a */
    public class C10161a extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }

        public C10161a(Context context) {
            super(context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageTextMessageView$b */
    public class C10162b implements ImageTextAdapter.InterfaceC9715b {
        public C10162b() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ImageTextAdapter.InterfaceC9715b
        /* renamed from: a */
        public void mo37362a(View v11, TextMixingBean bean) {
            ImageTextMessageView.this.m38793l();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ImageTextAdapter.InterfaceC9715b
        /* renamed from: b */
        public void mo37363b(View v11, TextMixingBean bean) {
            if (C22764e.m91327a(v11) && bean != null && Objects.equals(bean.getType(), "text")) {
                ImageTextMessageView.this.m38794m(bean.getContent());
            }
        }
    }

    public ImageTextMessageView(Context context) {
        super(context);
    }

    public ImageTextMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: m */
    public final void m38794m(String text) {
        Intent intent = new Intent(getContext(), (Class<?>) ChatMessageBigTextActivity.class);
        intent.putExtra("MessageText", text);
        getContext().startActivity(intent);
    }

    /* renamed from: n */
    public final void m38795n() {
        if (this.f34183m == null) {
            ImageTextAdapter imageTextAdapter = new ImageTextAdapter(getChatRecordCallback() != null ? getChatRecordCallback().mo32479T2() : C8104e.m30969l().m30980n(), this.f34300k - ((int) C6514d.m23592a(getContext(), 12.0f)), getEMMessage());
            this.f34183m = imageTextAdapter;
            imageTextAdapter.m37361u(new C10162b());
            this.f34182l.setAdapter(this.f34183m);
        }
    }

    /* renamed from: l */
    public final void m38793l() {
        if (getChatRecordCallback() != null) {
            getChatRecordCallback().mo32471D2(this, getEMMessage(), null);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.TextMessageView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34182l = (SwipeRecyclerView) findViewById(C8207R.id.rv_image_text);
        this.f34182l.setLayoutManager(new C10161a(getContext()));
        C6784m.m24779o(this.f34290a, false);
    }

    public void setData(List<TextMixingBean> items) {
        m38795n();
        this.f34183m.m37360t(items);
    }
}
