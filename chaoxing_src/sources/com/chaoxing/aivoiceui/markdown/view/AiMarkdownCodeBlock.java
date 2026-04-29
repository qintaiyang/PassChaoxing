package com.chaoxing.aivoiceui.markdown.view;

import android.content.ClipData;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5658c;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34308l;
import org.commonmark.node.FencedCodeBlock;
import p599g7.C33265d;
import p617h7.AbstractC33592e;
import p617h7.C33588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMarkdownCodeBlock extends FrameLayout implements InterfaceC5983a, View.OnClickListener {

    /* renamed from: a */
    public TextView f17695a;

    /* renamed from: b */
    public ImageView f17696b;

    /* renamed from: c */
    public TextView f17697c;

    public AiMarkdownCodeBlock(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    /* renamed from: b */
    public void mo20516b(@NonNull AbstractC33592e abstractC33592e, @NonNull C34308l c34308l) {
        FencedCodeBlock fencedCodeBlock = (FencedCodeBlock) ((C33588a) abstractC33592e).m135888a();
        this.f17695a.setText(fencedCodeBlock.getInfo());
        C33265d.m135038j(this.f17697c, C33265d.m135036h(fencedCodeBlock, abstractC33592e.m135889b()));
    }

    public AiMarkdownCodeBlock(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    public String getCopyText() {
        return this.f17697c.getText().toString();
    }

    public AiMarkdownCodeBlock(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20515a();
    }

    /* renamed from: a */
    private void m20515a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_markdown_code_block, this);
        this.f17695a = (TextView) viewInflate.findViewById(C5947R.id.tv_code_title);
        this.f17696b = (ImageView) viewInflate.findViewById(C5947R.id.iv_code_copy);
        this.f17697c = (TextView) viewInflate.findViewById(C5947R.id.tv_code);
        this.f17696b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17696b) {
            C5658c.m18800c(getContext()).m18808i(ClipData.newPlainText(null, getCopyText()));
            Toast.makeText(getContext(), "复制成功", 0).show();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
