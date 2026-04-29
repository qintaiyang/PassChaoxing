package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttResource;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentNoteBook extends ViewAttachment {

    /* renamed from: h */
    public Context f69252h;

    /* renamed from: i */
    public LayoutInflater f69253i;

    /* renamed from: j */
    public ImageView f69254j;

    /* renamed from: k */
    public C25836a f69255k;

    /* renamed from: l */
    public View f69256l;

    /* renamed from: m */
    public TextView f69257m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNoteBook$a */
    public class ViewOnClickListenerC18931a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNoteBook f69258a;

        public ViewOnClickListenerC18931a(final AttNoteBook val$noteBook) {
            this.f69258a = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(ViewAttachmentNoteBook.this.getContext(), (Class<?>) ShareNoteListActivity.class);
            intent.putExtra("noteBookCid", this.f69258a.getCid());
            intent.putExtra("noteBookName", this.f69258a.getName());
            ViewAttachmentNoteBook.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNoteBook$b */
    public class ViewOnLongClickListenerC18932b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18932b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentNoteBook.this.f46800b != null) {
                ViewAttachmentNoteBook.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNoteBook$c */
    public class ViewOnClickListenerC18933c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttResource f69261a;

        public ViewOnClickListenerC18933c(final AttResource val$attResource) {
            this.f69261a = val$attResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intentM84860Ha = ResourceSelectorFragment.m84860Ha(ViewAttachmentNoteBook.this.getContext(), this.f69261a);
            if (intentM84860Ha != null) {
                ViewAttachmentNoteBook.this.getContext().startActivity(intentM84860Ha);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentNoteBook$d */
    public class ViewOnLongClickListenerC18934d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18934d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentNoteBook.this.f46800b != null) {
                ViewAttachmentNoteBook.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentNoteBook(Context context) {
        super(context);
        this.f69255k = C25836a.m105597h();
        m74544l(context);
    }

    /* renamed from: n */
    public final void m74547n(final AttNoteBook noteBook, boolean clickable) {
        noteBook.setTop(0);
        setNoteBook(noteBook);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18931a(noteBook));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18932b());
        }
    }

    /* renamed from: l */
    private void m74544l(Context context) {
        this.f69252h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69253i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_folder, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f69252h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74545m(this.f46801c);
    }

    /* renamed from: m */
    private void m74545m(View view) {
        this.f69254j = (ImageView) view.findViewById(C8207R.id.ivIcon);
        this.f69256l = view.findViewById(C8207R.id.rlcontainer);
        this.f69257m = (TextView) findViewById(C8207R.id.tvName);
    }

    private void setNoteBook(AttNoteBook noteBook) {
        C22796u.m91479f(this.f69257m, noteBook.getName());
        int i11 = C25727R.drawable.ic_folder_private;
        if (noteBook.getOpenedState() == 0) {
            i11 = C25727R.drawable.ic_folder_private;
        } else if (noteBook.getOpenedState() == 1 || noteBook.getOpenedState() == 2 || noteBook.getOpenedState() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else {
            noteBook.getOpenedState();
        }
        if (!noteBook.isShowIcon()) {
            this.f69254j.setVisibility(8);
        } else {
            this.f69254j.setVisibility(0);
            this.f69254j.setImageResource(i11);
        }
    }

    private void setResourceNoteBook(NoteBook noteBook) {
        C22796u.m91479f(this.f69257m, noteBook.getName());
        int i11 = C25727R.drawable.ic_folder_private;
        if (noteBook.getOpenedState() == 1 || noteBook.getOpenedState() == 2 || noteBook.getOpenedState() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else {
            noteBook.getOpenedState();
        }
        if (!noteBook.isShowIcon()) {
            this.f69254j.setVisibility(8);
        } else {
            this.f69254j.setVisibility(0);
            this.f69254j.setImageResource(i11);
        }
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment != null) {
            if (attachment.getAttachmentType() == 10 && attachment.getAtt_notebook() != null) {
                m74547n(attachment.getAtt_notebook(), clickable);
                return;
            } else if (attachment.getAttachmentType() == 11 && attachment.getAtt_resource() != null) {
                m74548o(attachment.getAtt_resource(), clickable);
                return;
            }
        }
        this.f46801c.setVisibility(8);
        this.f46801c.setOnClickListener(null);
        this.f46801c.setOnLongClickListener(null);
    }

    public View getRlcontainer() {
        return this.f69256l;
    }

    /* renamed from: k */
    public void m74546k() {
        this.f69256l.setBackgroundResource(C16970h.m65785g(this.f69252h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f46801c.setBackgroundResource(C16970h.m65785g(this.f69252h, C8207R.drawable.background));
        this.f69257m.setTextColor(C16970h.m65782d(this.f69252h, C8207R.color.CommentTextColor));
    }

    /* renamed from: o */
    public final void m74548o(final AttResource attResource, boolean clickable) {
        NoteBook noteBook = new NoteBook();
        noteBook.setOpenedState(-1);
        try {
            JSONObject jSONObject = new JSONObject(attResource.getContent());
            noteBook.setName(jSONObject.optString("folderName"));
            noteBook.setOpenedState(jSONObject.optInt("shareType"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        setResourceNoteBook(noteBook);
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC18933c(attResource));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18934d());
        }
    }

    public ViewAttachmentNoteBook(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69255k = C25836a.m105597h();
        m74544l(context);
    }
}
