package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.AiImagePreviewActivity;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatInnerRecyclerView;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import p762m7.InterfaceC37685f;
import p851p5.C38915d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerImageGalleryView extends RelativeLayout implements InterfaceC6036p {

    /* renamed from: a */
    public ItemCommonAdapter f17903a;

    public AiAnswerImageGalleryView(Context context) {
        this(context, null);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        List<AiAgentImage> listM20946b = m20946b((ImageGalleryMessage) abstractC40454m);
        this.f17903a.m21047o(abstractC40454m);
        this.f17903a.m21046n(new ArrayList(listM20946b));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.AiAnswerImageGalleryView$a */
    public static class C6014a extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f17904a;

        public C6014a(Context context, int i11) {
            this.f17904a = (int) C5659d.m18810a(context, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i11;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                i11 = 0;
            } else {
                i11 = this.f17904a;
            }
            rect.left = i11;
        }
    }

    public AiAnswerImageGalleryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m20947d() {
        AiChatInnerRecyclerView aiChatInnerRecyclerView = new AiChatInnerRecyclerView(getContext());
        addView(aiChatInnerRecyclerView, new RelativeLayout.LayoutParams(-2, -2));
        aiChatInnerRecyclerView.setOnItemClickListener(new InterfaceC37621c() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.e
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) throws NoSuchAlgorithmException {
                this.f17991a.m20948e(view, i11);
            }
        });
        aiChatInnerRecyclerView.addItemDecoration(new C6014a(getContext(), 6));
        aiChatInnerRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17903a = itemCommonAdapter;
        aiChatInnerRecyclerView.setAdapter(itemCommonAdapter);
    }

    /* renamed from: e */
    public final void m20948e(View view, int i11) throws NoSuchAlgorithmException {
        AiAgentImage aiAgentImage = (AiAgentImage) this.f17903a.getItem(i11);
        if (TextUtils.isEmpty(aiAgentImage.getUrl())) {
            return;
        }
        File fileM158871d = C38915d.m158871d(aiAgentImage.getUrl());
        AiImagePreviewActivity.m20263C5(getContext(), fileM158871d.exists() ? Uri.fromFile(fileM158871d) : Uri.parse(aiAgentImage.getUrl()), getResources().getString(C5947R.string.cxai_aigc_tip));
    }

    public AiAnswerImageGalleryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20947d();
    }

    /* renamed from: b */
    public static List<AiAgentImage> m20946b(ImageGalleryMessage imageGalleryMessage) {
        if (imageGalleryMessage.m19446x0() == null) {
            return new ArrayList();
        }
        List<AiAgentImage> listM19446x0 = imageGalleryMessage.m19446x0();
        for (AiAgentImage aiAgentImage : listM19446x0) {
            if (imageGalleryMessage.m19445w0() == ImageGalleryMessage.CreateState.loading) {
                aiAgentImage.setState(-1);
            } else if (imageGalleryMessage.m19445w0() == ImageGalleryMessage.CreateState.failed) {
                aiAgentImage.setState(-2);
            }
        }
        return listM19446x0;
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
