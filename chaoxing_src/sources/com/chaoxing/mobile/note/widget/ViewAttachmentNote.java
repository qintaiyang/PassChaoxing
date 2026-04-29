package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import p006a5.C0096f;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentNote extends ViewAttachment {

    /* renamed from: h */
    public Context f69239h;

    /* renamed from: i */
    public LayoutInflater f69240i;

    /* renamed from: j */
    public ImageView f69241j;

    /* renamed from: k */
    public TextView f69242k;

    /* renamed from: l */
    public TextView f69243l;

    /* renamed from: m */
    public TextView f69244m;

    /* renamed from: n */
    public TextView f69245n;

    /* renamed from: o */
    public C25836a f69246o;

    /* renamed from: p */
    public View f69247p;

    /* renamed from: q */
    public boolean f69248q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNote$a */
    public class RunnableC18928a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$imageUrl;

        public RunnableC18928a(final String val$imageUrl) {
            this.val$imageUrl = val$imageUrl;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106865q(this.val$imageUrl)) {
                ViewAttachmentNote.this.f69241j.setVisibility(8);
            } else {
                if (ViewAttachmentNote.this.f69243l.getLineCount() == 2) {
                    ViewGroup.LayoutParams layoutParams = ViewAttachmentNote.this.f69241j.getLayoutParams();
                    layoutParams.width = (int) C6514d.m23592a(ViewAttachmentNote.this.f69239h, 60.0f);
                    layoutParams.height = (int) C6514d.m23592a(ViewAttachmentNote.this.f69239h, 60.0f);
                    ViewAttachmentNote.this.f69241j.setLayoutParams(layoutParams);
                }
                C26119y.m106942q(ViewAttachmentNote.this.f69239h, this.val$imageUrl, ViewAttachmentNote.this.f69241j, C8207R.drawable.bg_img_default_att_header);
                ViewAttachmentNote.this.f69241j.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNote$b */
    public class ViewOnClickListenerC18929b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNote f69249a;

        public ViewOnClickListenerC18929b(final AttNote val$attNote) {
            this.f69249a = val$attNote;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(ViewAttachmentNote.this.getContext(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36891y);
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f69249a.isCooperateNote());
            intent.putExtra("notebookCid", this.f69249a.getNoteBookCid());
            intent.putExtra("notebookName", this.f69249a.getNoteBookName());
            intent.putExtra("noteId", this.f69249a.getCid());
            ViewAttachmentNote.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNote$c */
    public class ViewOnLongClickListenerC18930c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18930c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentNote.this.f46800b != null) {
                ViewAttachmentNote.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentNote(Context context) {
        super(context);
        this.f69246o = C25836a.m105597h();
        this.f69248q = true;
        m74536n(context);
    }

    /* renamed from: n */
    private void m74536n(Context context) {
        this.f69239h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69240i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_note, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f69239h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74537o(this.f46801c);
    }

    /* renamed from: o */
    private void m74537o(View view) {
        this.f69241j = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f69242k = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f69243l = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f69244m = (TextView) view.findViewById(C8207R.id.tvGroup);
        this.f69245n = (TextView) view.findViewById(C8207R.id.tv_tag);
        this.f69247p = view.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) throws NumberFormatException {
        if (attachment == null || attachment.getAttachmentType() != 2 || attachment.getAtt_note() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            this.f69244m.setOnClickListener(null);
            this.f69244m.setOnLongClickListener(null);
            return;
        }
        AttNote att_note = attachment.getAtt_note();
        if (C26117w.m106865q(att_note.getTitle())) {
            this.f69242k.setVisibility(8);
        } else {
            this.f69242k.setText(att_note.getTitle());
            this.f69242k.setVisibility(0);
        }
        if (C26117w.m106865q(att_note.getContentTxt())) {
            this.f69243l.setVisibility(8);
        } else {
            this.f69243l.setText(att_note.getContentTxt());
            this.f69243l.setVisibility(0);
        }
        if (att_note.getImages() != null && !att_note.getImages().isEmpty() && C26117w.m106865q(att_note.getTitle()) && C26117w.m106865q(att_note.getContentTxt())) {
            this.f69242k.setText(C0096f.f297g);
            this.f69242k.setVisibility(0);
        }
        this.f69244m.setText(att_note.getCreatorName());
        this.f69244m.setVisibility(0);
        if (this.f69241j.getVisibility() == 8 && this.f69242k.getVisibility() == 8 && this.f69243l.getVisibility() == 8) {
            this.f69242k.setText(this.f69239h.getString(C8207R.string.tab_note));
            this.f69242k.setVisibility(0);
        } else {
            this.f69245n.setVisibility(8);
        }
        if (this.f69248q) {
            this.f69244m.setTextColor(Color.parseColor("#FF0099ff"));
        } else {
            this.f69244m.setTextColor(Color.parseColor("#FF999999"));
        }
        String strM74539m = m74539m(att_note);
        if (this.f69242k.getVisibility() == 0 && this.f69243l.getVisibility() == 0) {
            this.f69242k.setMaxLines(1);
            this.f69243l.post(new RunnableC18928a(strM74539m));
        } else {
            if (C26117w.m106865q(strM74539m)) {
                this.f69241j.setVisibility(8);
            } else {
                C26119y.m106942q(this.f69239h, strM74539m, this.f69241j, C8207R.drawable.bg_img_default_att_header);
                this.f69241j.setVisibility(0);
            }
            if (this.f69242k.getVisibility() == 8 && this.f69243l.getVisibility() == 0) {
                this.f69243l.setTextSize(14.0f);
                this.f69243l.setTextColor(Color.parseColor("#333333"));
            } else {
                this.f69243l.setTextSize(12.0f);
                this.f69243l.setTextColor(Color.parseColor("#999999"));
            }
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18929b(att_note));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18930c());
        }
    }

    public View getRlcontainer() {
        return this.f69247p;
    }

    /* renamed from: l */
    public void m74538l() {
        this.f69247p.setBackgroundResource(C16970h.m65785g(this.f69239h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f69242k.setTextColor(C16970h.m65782d(this.f69239h, C8207R.color.textcolor_black));
        this.f69243l.setTextColor(C16970h.m65782d(this.f69239h, C8207R.color.CommentTextColor2));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m74539m(final AttNote attNote) throws NumberFormatException {
        int i11;
        int iM23592a = (int) C6514d.m23592a(this.f69239h, 68.0f);
        if (attNote.getImages() == null || attNote.getImages().isEmpty()) {
            return null;
        }
        int i12 = 0;
        String str = attNote.getImages().get(0);
        if (C26117w.m106865q(str)) {
            return str;
        }
        try {
            String strM167905e = C41488a.m167905e(str, "rw", "");
            i11 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
        } catch (Exception e11) {
            e = e11;
            i11 = 0;
        }
        try {
            String strM167905e2 = C41488a.m167905e(str, "rh", "");
            if (!C26117w.m106865q(strM167905e2)) {
                i12 = Integer.parseInt(strM167905e2);
            }
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            return ImageUrlBuilder.m98169l(str).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        }
        return ImageUrlBuilder.m98169l(str).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    public void setUserNameUsed(boolean used) {
        this.f69248q = used;
    }

    public ViewAttachmentNote(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69246o = C25836a.m105597h();
        this.f69248q = true;
        m74536n(context);
    }
}
