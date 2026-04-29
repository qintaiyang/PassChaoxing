package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import ne.C37916l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewNoteBook extends AttachmentView {

    /* renamed from: m */
    public Context f27358m;

    /* renamed from: n */
    public ImageView f27359n;

    /* renamed from: o */
    public ViewGroup f27360o;

    /* renamed from: p */
    public ViewGroup f27361p;

    /* renamed from: q */
    public TextView f27362q;

    /* renamed from: r */
    public ImageView f27363r;

    /* renamed from: s */
    public TextView f27364s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNoteBook$a */
    public class ViewOnClickListenerC8407a implements View.OnClickListener {
        public ViewOnClickListenerC8407a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewNoteBook attachmentViewNoteBook = AttachmentViewNoteBook.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewNoteBook.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewNoteBook.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNoteBook$b */
    public class ViewOnClickListenerC8408b implements View.OnClickListener {
        public ViewOnClickListenerC8408b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNoteBook.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewNoteBook(@NonNull Context context) {
        this(context, null);
    }

    private void setNoteBookData(AttNoteBook attNoteBook) {
        attNoteBook.setTop(0);
        setNoteBook(attNoteBook);
    }

    public AttachmentViewNoteBook(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: j */
    private void m31974j() {
        if (this.f27116e == 1) {
            this.f27363r.setVisibility(0);
            this.f27363r.setOnClickListener(new ViewOnClickListenerC8408b());
        } else {
            this.f27363r.setVisibility(8);
            this.f27363r.setOnClickListener(null);
        }
    }

    private void setResourceFolderData(AttResource attResource) {
        AttNoteBook attNoteBook = new AttNoteBook();
        attNoteBook.setOpenedState(-1);
        try {
            JSONObject jSONObject = new JSONObject(attResource.getContent());
            attNoteBook.setName(jSONObject.optString("folderName"));
            attNoteBook.setOpenedState(jSONObject.optInt("shareType"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        setResourceNoteBook(attNoteBook);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27362q;
    }

    public View getRlcontainer() {
        return this.f27361p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null) {
            return;
        }
        if (attachment.getAttachmentType() == 10 && this.f27118g.getAtt_notebook() != null) {
            setNoteBookData(this.f27118g.getAtt_notebook());
            m31974j();
        }
        if (this.f27118g.getAttachmentType() == 11 && this.f27118g.getAtt_resource() != null) {
            setResourceFolderData(this.f27118g.getAtt_resource());
            m31974j();
        }
        m31895g(this.f27363r, this.f27360o);
        setOnClickListener(new ViewOnClickListenerC8407a());
    }

    public AttachmentViewNoteBook(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_folder, (ViewGroup) this, true);
        this.f27358m = context;
        this.f27359n = (ImageView) findViewById(C8279R.id.ivIcon);
        this.f27361p = (ViewGroup) findViewById(C8279R.id.rlcontainer);
        this.f27362q = (TextView) findViewById(C8279R.id.tvName);
        TextView textView = (TextView) findViewById(C8279R.id.tvAuthor);
        this.f27364s = textView;
        textView.setVisibility(8);
        this.f27363r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27360o = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    /* renamed from: i */
    private String m31973i(String str) {
        if (!C33960f.m137127c(str)) {
            return ImageUrlBuilder.m98169l(str).m98180k(120).m98171b();
        }
        return str;
    }

    private void setNoteBook(AttNoteBook attNoteBook) {
        C37916l.m156016d().mo156037c(this.f27362q, attNoteBook.getName());
        if (attNoteBook.getCategory() == 5) {
            this.f27359n.setVisibility(0);
            C33962h.m137153b(getContext(), m31973i(attNoteBook.getLogo()), this.f27359n, C8279R.drawable.icon_note_heji_default_logo);
            if (C33960f.m137127c(attNoteBook.getAuthorName())) {
                this.f27364s.setVisibility(8);
                return;
            } else {
                this.f27364s.setText(attNoteBook.getAuthorName());
                this.f27364s.setVisibility(0);
                return;
            }
        }
        this.f27364s.setVisibility(8);
        int i11 = C8279R.drawable.lib_attachment_icon_public_folder;
        if (attNoteBook.getOpenedState() == 0) {
            i11 = C8279R.drawable.lib_attachment_icon_public_folder;
        } else if (attNoteBook.getOpenedState() == 1 || attNoteBook.getOpenedState() == 2 || attNoteBook.getOpenedState() == 3) {
            i11 = C8279R.drawable.lib_attachment_icon_public_folder2;
        } else {
            attNoteBook.getOpenedState();
        }
        if (!attNoteBook.isShowIcon()) {
            this.f27359n.setVisibility(8);
        } else {
            this.f27359n.setVisibility(0);
            this.f27359n.setImageResource(i11);
        }
    }

    private void setResourceNoteBook(AttNoteBook attNoteBook) {
        C37916l.m156016d().mo156037c(this.f27362q, attNoteBook.getName());
        int i11 = C8279R.drawable.lib_attachment_icon_public_folder;
        if (attNoteBook.getOpenedState() == 1) {
            i11 = C8279R.drawable.lib_attachment_icon_public_folder2;
        } else if (attNoteBook.getOpenedState() == 2) {
            i11 = C8279R.drawable.lib_attachment_icon_public_folder;
        } else if (attNoteBook.getOpenedState() == 3 || attNoteBook.getOpenedState() == 0) {
            i11 = C8279R.drawable.lib_attachment_icon_public_folder2;
        }
        if (!attNoteBook.isShowIcon()) {
            this.f27359n.setVisibility(8);
        } else {
            this.f27359n.setVisibility(0);
            this.f27359n.setImageResource(i11);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
