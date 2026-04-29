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
import com.chaoxing.mobile.attachment.model.AttBuildSubjectFolder;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ne.C37916l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewBuildSubjectFolder extends AttachmentView {

    /* renamed from: m */
    public Context f27144m;

    /* renamed from: n */
    public ImageView f27145n;

    /* renamed from: o */
    public ViewGroup f27146o;

    /* renamed from: p */
    public View f27147p;

    /* renamed from: q */
    public TextView f27148q;

    /* renamed from: r */
    public ImageView f27149r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewBuildSubjectFolder$a */
    public class ViewOnClickListenerC8352a implements View.OnClickListener {
        public ViewOnClickListenerC8352a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewBuildSubjectFolder.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewBuildSubjectFolder$b */
    public class ViewOnClickListenerC8353b implements View.OnClickListener {
        public ViewOnClickListenerC8353b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewBuildSubjectFolder attachmentViewBuildSubjectFolder = AttachmentViewBuildSubjectFolder.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewBuildSubjectFolder.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewBuildSubjectFolder.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewBuildSubjectFolder(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewBuildSubjectFolder(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setResourceFolderData(AttBuildSubjectFolder attBuildSubjectFolder) {
        AttNoteBook attNoteBook = new AttNoteBook();
        attNoteBook.setOpenedState(-1);
        try {
            JSONObject jSONObject = new JSONObject(attBuildSubjectFolder.getContent());
            attNoteBook.setName(jSONObject.optString("folderName"));
            attNoteBook.setOpenedState(jSONObject.optInt("shareType"));
            attNoteBook.setCid(jSONObject.optString("cfid"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        setResourceNoteBook(attNoteBook);
        setOnClickListener(new ViewOnClickListenerC8353b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27148q;
    }

    public View getRlcontainer() {
        return this.f27147p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 37 || this.f27118g.getAtt_createSpecialResFile() == null) {
            return;
        }
        setResourceFolderData(this.f27118g.getAtt_createSpecialResFile());
        m31902i();
    }

    /* renamed from: i */
    public final void m31902i() {
        if (this.f27116e == 1) {
            this.f27149r.setVisibility(0);
            this.f27149r.setOnClickListener(new ViewOnClickListenerC8352a());
        } else {
            this.f27149r.setVisibility(8);
            this.f27149r.setOnClickListener(null);
        }
        m31895g(this.f27149r, this.f27146o);
    }

    public AttachmentViewBuildSubjectFolder(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_folder, (ViewGroup) this, true);
        this.f27144m = context;
        this.f27145n = (ImageView) findViewById(C8279R.id.ivIcon);
        this.f27147p = findViewById(C8279R.id.rlcontainer);
        this.f27148q = (TextView) findViewById(C8279R.id.tvName);
        this.f27149r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27146o = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    private void setResourceNoteBook(AttNoteBook attNoteBook) {
        C37916l.m156016d().mo156037c(this.f27148q, attNoteBook.getName());
        int i11 = C8279R.drawable.lib_attachment_icon_public_folder;
        if (!attNoteBook.isShowIcon()) {
            this.f27145n.setVisibility(8);
        } else {
            this.f27145n.setVisibility(0);
            this.f27145n.setImageResource(i11);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
