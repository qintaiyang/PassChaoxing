package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.image.AiImagePreviewActivity;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatInnerRecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import m30.c;
import p279m7.InterfaceC6246f;
import p312p5.C6616d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerImageGalleryView extends RelativeLayout implements InterfaceC5510p {

    /* renamed from: a */
    public ItemCommonAdapter f16176a;

    public AiAnswerImageGalleryView(Context context) {
        this(context, null);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        List<AiAgentImage> listM17687b = m17687b((ImageGalleryMessage) abstractC7384m);
        this.f16176a.m17796o(abstractC7384m);
        this.f16176a.m17795n(new ArrayList(listM17687b));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerImageGalleryView$a */
    public static class C5488a extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f16177a;

        public C5488a(Context context, int i9) {
            this.f16177a = (int) C5133d.m15540a(context, i9);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i9;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                i9 = 0;
            } else {
                i9 = this.f16177a;
            }
            rect.left = i9;
        }
    }

    public AiAnswerImageGalleryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17688d() {
        SwipeRecyclerView aiChatInnerRecyclerView = new AiChatInnerRecyclerView(getContext());
        addView((View) aiChatInnerRecyclerView, new RelativeLayout.LayoutParams(-2, -2));
        aiChatInnerRecyclerView.setOnItemClickListener(new c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.e
            /* renamed from: a */
            public final void m17778a(View view, int i9) throws NoSuchAlgorithmException {
                this.f16264a.m17689e(view, i9);
            }
        });
        aiChatInnerRecyclerView.addItemDecoration(new C5488a(getContext(), 6));
        aiChatInnerRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16176a = itemCommonAdapter;
        aiChatInnerRecyclerView.setAdapter(itemCommonAdapter);
    }

    /* renamed from: e */
    public final void m17689e(View view, int i9) throws NoSuchAlgorithmException {
        AiAgentImage aiAgentImage = (AiAgentImage) this.f16176a.getItem(i9);
        if (TextUtils.isEmpty(aiAgentImage.getUrl())) {
            return;
        }
        File fileM21764d = C6616d.m21764d(aiAgentImage.getUrl());
        AiImagePreviewActivity.m17004C5(getContext(), fileM21764d.exists() ? Uri.fromFile(fileM21764d) : Uri.parse(aiAgentImage.getUrl()), getResources().getString(C5421R.string.cxai_aigc_tip));
    }

    public AiAnswerImageGalleryView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17688d();
    }

    /* renamed from: b */
    public static List<AiAgentImage> m17687b(ImageGalleryMessage imageGalleryMessage) {
        if (imageGalleryMessage.m16186x0() == null) {
            return new ArrayList();
        }
        List<AiAgentImage> listM16186x0 = imageGalleryMessage.m16186x0();
        for (AiAgentImage aiAgentImage : listM16186x0) {
            if (imageGalleryMessage.m16185w0() == ImageGalleryMessage.CreateState.loading) {
                aiAgentImage.setState(-1);
            } else if (imageGalleryMessage.m16185w0() == ImageGalleryMessage.CreateState.failed) {
                aiAgentImage.setState(-2);
            }
        }
        return listM16186x0;
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
