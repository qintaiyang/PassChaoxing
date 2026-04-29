package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttBook;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewBook extends AttachmentView {

    /* renamed from: m */
    public RelativeLayout f27128m;

    /* renamed from: n */
    public RoundedImageView f27129n;

    /* renamed from: o */
    public TextView f27130o;

    /* renamed from: p */
    public TextView f27131p;

    /* renamed from: q */
    public ImageView f27132q;

    /* renamed from: r */
    public ViewGroup f27133r;

    /* renamed from: s */
    public RelativeLayout f27134s;

    /* renamed from: t */
    public RelativeLayout f27135t;

    /* renamed from: u */
    public RoundedImageView f27136u;

    /* renamed from: v */
    public TextView f27137v;

    /* renamed from: w */
    public TextView f27138w;

    /* renamed from: x */
    public TextView f27139x;

    /* renamed from: y */
    public TextView f27140y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewBook$a */
    public class ViewOnClickListenerC8349a implements View.OnClickListener {
        public ViewOnClickListenerC8349a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewBook.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewBook$b */
    public class ViewOnClickListenerC8350b implements View.OnClickListener {
        public ViewOnClickListenerC8350b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewBook attachmentViewBook = AttachmentViewBook.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewBook.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewBook.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewBook$c */
    public class ViewOnClickListenerC8351c implements View.OnClickListener {
        public ViewOnClickListenerC8351c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewBook attachmentViewBook = AttachmentViewBook.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewBook.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewBook.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewBook(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewBook(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27130o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 39) {
            mo31894f();
            return;
        }
        AttBook att_book = this.f27118g.getAtt_book();
        if (C33960f.m137129e(att_book.getBookExtract())) {
            this.f27128m.setVisibility(0);
            this.f27134s.setVisibility(8);
            m31901k(att_book.getBookCoverUrl(), this.f27129n);
            this.f27130o.setText(att_book.getBookTitle());
            String bookContent = att_book.getBookContent();
            if (C33960f.m137127c(bookContent)) {
                this.f27131p.setVisibility(8);
            } else {
                this.f27131p.setText(bookContent);
                this.f27131p.setVisibility(0);
            }
            if (this.f27116e == 1) {
                this.f27132q.setOnClickListener(new ViewOnClickListenerC8349a());
                this.f27132q.setVisibility(0);
            } else {
                this.f27132q.setVisibility(8);
            }
            m31895g(this.f27132q, this.f27133r);
            setOnClickListener(new ViewOnClickListenerC8350b());
            return;
        }
        this.f27128m.setVisibility(8);
        this.f27134s.setVisibility(0);
        if (C33960f.m137129e(att_book.getBookUrl())) {
            this.f27135t.setVisibility(8);
        } else {
            this.f27135t.setVisibility(0);
            m31901k(att_book.getBookCoverUrl(), this.f27136u);
            this.f27137v.setText(att_book.getBookTitle());
            this.f27138w.setText(att_book.getBookAuthor());
        }
        TextView textView = this.f27139x;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getResources().getString(C8279R.string.lib_attachment__epub_extracted_from));
        sb2.append(" 《");
        sb2.append(att_book.getBookTitle());
        sb2.append("》 ");
        sb2.append('#');
        sb2.append(att_book.getBookChapter());
        sb2.append('#');
        textView.setText(sb2);
        this.f27140y.setText(att_book.getBookContent());
        setOnClickListener(new ViewOnClickListenerC8351c());
    }

    /* renamed from: j */
    public final void m31900j() {
        this.f27128m = (RelativeLayout) findViewById(C8279R.id.oldStyleParent);
        this.f27129n = (RoundedImageView) findViewById(C8279R.id.iv_icon);
        this.f27130o = (TextView) findViewById(C8279R.id.tv_title);
        this.f27131p = (TextView) findViewById(C8279R.id.tv_content);
        this.f27132q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27133r = (ViewGroup) findViewById(C8279R.id.rlContainer);
        this.f27134s = (RelativeLayout) findViewById(C8279R.id.newStyleParent);
        this.f27135t = (RelativeLayout) findViewById(C8279R.id.attachmentLayout);
        this.f27138w = (TextView) findViewById(C8279R.id.bookAuthorTv);
        this.f27137v = (TextView) findViewById(C8279R.id.bookNameTv);
        this.f27136u = (RoundedImageView) findViewById(C8279R.id.iconCover);
        this.f27139x = (TextView) findViewById(C8279R.id.extractFromTv);
        this.f27140y = (TextView) findViewById(C8279R.id.contentTv);
        this.f27128m.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        RelativeLayout relativeLayout = this.f27128m;
        if (relativeLayout != null) {
            relativeLayout.setBackground(drawable);
        }
    }

    public AttachmentViewBook(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C8279R.layout.lib_attachment_view_book, this);
        m31900j();
    }

    /* renamed from: i */
    public final String m31899i(String str) {
        if (!C33960f.m137127c(str)) {
            return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
        }
        return str;
    }

    /* renamed from: k */
    public final void m31901k(String str, RoundedImageView roundedImageView) {
        C33962h.m137153b(getContext(), m31899i(str), roundedImageView, C8279R.drawable.lib_attachment_bg_img_default_att_header);
    }
}
