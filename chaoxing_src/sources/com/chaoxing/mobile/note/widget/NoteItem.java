package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32622t;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Executor;
import ml.C37777n;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import p005a4.InterfaceC0070f;
import p006a5.C0096f;
import p1144z3.AbstractC41861n;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteItem extends LinearLayout {

    /* renamed from: A */
    public static Executor f68798A = C10881c.m41482b(8, 10, 12);

    /* renamed from: a */
    public View f68799a;

    /* renamed from: b */
    public View f68800b;

    /* renamed from: c */
    public TextView f68801c;

    /* renamed from: d */
    public TextView f68802d;

    /* renamed from: e */
    public TextView f68803e;

    /* renamed from: f */
    public TextView f68804f;

    /* renamed from: g */
    public TextView f68805g;

    /* renamed from: h */
    public TextView f68806h;

    /* renamed from: i */
    public TextView f68807i;

    /* renamed from: j */
    public TextView f68808j;

    /* renamed from: k */
    public TextView f68809k;

    /* renamed from: l */
    public ImageView f68810l;

    /* renamed from: m */
    public TextView f68811m;

    /* renamed from: n */
    public ViewGroup f68812n;

    /* renamed from: o */
    public TextView f68813o;

    /* renamed from: p */
    public TextView f68814p;

    /* renamed from: q */
    public ViewGroup f68815q;

    /* renamed from: r */
    public AttachmentViewLayout f68816r;

    /* renamed from: s */
    public ViewGroup f68817s;

    /* renamed from: t */
    public ImageView f68818t;

    /* renamed from: u */
    public CheckBox f68819u;

    /* renamed from: v */
    public TextView f68820v;

    /* renamed from: w */
    public boolean f68821w;

    /* renamed from: x */
    public C17334f f68822x;

    /* renamed from: y */
    public Context f68823y;

    /* renamed from: z */
    public ViewGroup f68824z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$a */
    public class ViewOnClickListenerC18861a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68825a;

        public ViewOnClickListenerC18861a(final NoteInfo val$noteInfo) {
            this.f68825a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(NoteItem.this.getContext(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", this.f68825a.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f68825a.isCooperateNote());
            intent.putExtra("edit", true);
            intent.putExtra("canClickTitle", true);
            NoteItem.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$b */
    public class ViewOnClickListenerC18862b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68827a;

        public ViewOnClickListenerC18862b(final NoteInfo val$noteInfo) {
            this.f68827a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f68827a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f68827a.getCid());
            bundle.putInt(C37777n.f139418q, this.f68827a.getReadPersonCount());
            bundle.putString("s_readcount", this.f68827a.getS_readcount());
            C8107h.m31046a(NoteItem.this.f68823y, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$c */
    public class ViewOnClickListenerC18863c implements View.OnClickListener {
        public ViewOnClickListenerC18863c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EventBus.getDefault().post(new C32622t(NoteItem.this.getContext(), null));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$d */
    public class C18864d implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Note f68830a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$d$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoteBook f68832a;

            public a(final NoteBook val$noteBook) {
                this.f68832a = val$noteBook;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NoteItem.this.m74403e(this.f68832a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C18864d(final Note val$note) {
            this.f68830a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null && C26117w.m106867s(this.f68830a.getNotebookCid())) {
                NoteItem.this.f68820v.setText("");
            } else {
                if (noteBook == null || !C33960f.m137125a(noteBook.getCid(), this.f68830a.getNotebookCid())) {
                    return;
                }
                NoteItem.this.f68820v.setText(noteBook.getName());
                NoteItem.this.f68820v.setOnClickListener(new a(noteBook));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$e */
    public class C18865e implements InterfaceC40499d<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ Note f68834a;

        public C18865e(final Note val$note) {
            this.f68834a = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Attachment attachment) {
            if (C26119y.m106919e0(NoteItem.this.getContext())) {
                return;
            }
            if (attachment != null && this.f68834a.getCid().equals(NoteItem.this.f68816r.getTag()) && !NoteItem.this.f68821w) {
                C17351f.m67374j(NoteItem.this.f68816r);
            }
            if (this.f68834a.getAttachment() != null) {
                C17351f.m67364B(this.f68834a.getAttachment().get(0));
            }
            NoteItem.this.f68816r.m31948n(this.f68834a.getAttachment(), 0);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$f */
    public class C18866f implements InterfaceC40498c<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ Note f68836a;

        public C18866f(final Note val$note) {
            this.f68836a = val$note;
        }

        /* renamed from: a */
        public Attachment m74411a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f68836a.setAttachment(C37914j.m156011c(this.f68836a.getAttachments()));
            Attachment attachment0 = this.f68836a.getAttachment0();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachment0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Attachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachmentM74411a = m74411a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachmentM74411a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteItem$g */
    public class C18867g extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ NoteImage f68838d;

        public C18867g(final NoteImage val$noteImg) {
            this.f68838d = val$noteImg;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (resource == null) {
                C26119y.m106942q(NoteItem.this.getContext(), this.f68838d.getImgUrl(), NoteItem.this.f68818t, C8207R.drawable.ic_default_image_bg);
            } else {
                NoteItem.this.f68818t.setImageBitmap(resource);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            C26119y.m106942q(NoteItem.this.getContext(), this.f68838d.getImgUrl(), NoteItem.this.f68818t, C8207R.drawable.ic_default_image_bg);
        }
    }

    public NoteItem(Context context) {
        super(context);
        m74404f(context);
    }

    public void setNote(Note note) {
        m74405g(note, false);
    }

    private void setImage(final NoteImage noteImg) {
        if (noteImg == null) {
            this.f68818t.setVisibility(8);
            return;
        }
        this.f68818t.setBackgroundResource(C8207R.drawable.ic_default_image_bg);
        if (C26117w.m106867s(noteImg.getLocalPath())) {
            C26119y.m106942q(getContext(), noteImg.getImgUrl(), this.f68818t, C8207R.drawable.ic_default_image_bg);
        } else {
            ComponentCallbacks2C5403c.m17354E(this.f68823y).mo17592t().load(noteImg.getLocalPath()).m17544j1(new C18867g(noteImg));
        }
    }

    private void setNoteInfo(final NoteInfo noteInfo) {
        Resources resources;
        int i11;
        this.f68817s.setVisibility(0);
        if ((noteInfo.isShowPraiseCount2() || noteInfo.isShowReadCount() || noteInfo.isShowReplyCount()) && C33960f.m137136l(this.f68823y)) {
            this.f68812n.setVisibility(0);
            this.f68815q.setVisibility(0);
            this.f68824z.setVisibility(0);
            if (noteInfo.getIsPraise() == 0) {
                this.f68810l.setImageResource(C8207R.drawable.ic_do_praise);
            } else {
                this.f68810l.setImageResource(C8207R.drawable.ic_do_praised);
            }
            if (noteInfo.isShowPraiseCount2()) {
                this.f68811m.setText(noteInfo.getShowSpraisecount());
            } else {
                this.f68811m.setText("");
            }
            if (noteInfo.isShowReplyCount()) {
                this.f68813o.setText(noteInfo.getS_replycount());
            } else {
                this.f68813o.setText("");
            }
            this.f68815q.setOnClickListener(new ViewOnClickListenerC18861a(noteInfo));
            if (noteInfo.isShowReadCount()) {
                this.f68814p.setText(noteInfo.getS_readcount());
                TextView textView = this.f68814p;
                if (noteInfo.getCanClickReadCount() == 1) {
                    resources = this.f68823y.getResources();
                    i11 = C8207R.color.chaoxing_blue;
                } else {
                    resources = this.f68823y.getResources();
                    i11 = C25727R.color.color_999999;
                }
                textView.setTextColor(resources.getColor(i11));
                this.f68824z.setOnClickListener(new ViewOnClickListenerC18862b(noteInfo));
            } else {
                this.f68814p.setText("");
                this.f68824z.setOnClickListener(null);
            }
        } else {
            this.f68812n.setVisibility(8);
            this.f68815q.setVisibility(8);
            this.f68824z.setVisibility(8);
        }
        this.f68820v.setText(noteInfo.getNotebookName());
        if (noteInfo.getEditStatus() == 5) {
            this.f68824z.setVisibility(8);
            this.f68812n.setVisibility(8);
            this.f68815q.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m74403e(NoteBook noteBook) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", noteBook);
        bundle.remove("kw");
        C8107h.m31046a(this.f68823y, NoteListResultFragment.class, bundle);
    }

    /* renamed from: f */
    public final void m74404f(Context context) {
        this.f68823y = context;
        this.f68822x = C17334f.m67173u(getContext());
    }

    /* renamed from: g */
    public void m74405g(Note note, boolean searchMode) {
        boolean z11;
        Context context;
        int i11;
        if (this.f68821w) {
            this.f68819u.setVisibility(0);
        } else {
            this.f68819u.setVisibility(8);
        }
        this.f68820v.setVisibility(8);
        if (searchMode) {
            this.f68820v.setVisibility(0);
            setNoteBookName(note);
            z11 = false;
        } else {
            z11 = true;
        }
        this.f68804f.setVisibility((note.getEditStatus() == 0 || note.getEditStatus() == 4 || note.getEditStatus() == 2) ? 8 : 0);
        if (note.getEditStatus() == 5) {
            m74407i(false, true, false);
            this.f68804f.setVisibility(8);
        } else {
            m74407i(true, true, z11);
        }
        this.f68800b.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        TextView textView = this.f68807i;
        if (note.getTop() == 1) {
            context = this.f68823y;
            i11 = C8207R.string.grouplist_Unpin;
        } else {
            context = this.f68823y;
            i11 = C8207R.string.grouplist_Top;
        }
        textView.setText(context.getString(i11));
        String title = note.getTitle();
        ContentItems contentItems = new ContentItems(getContext());
        contentItems.setContentText(note.getContent());
        String txtContentText = contentItems.getTxtContentText();
        m74406h(note, txtContentText);
        this.f68803e.setMaxLines(2);
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        if (noteImages.isEmpty()) {
            this.f68818t.setVisibility(8);
        } else {
            this.f68818t.setVisibility(0);
            setImage(noteImages.get(0));
            if (C26117w.m106865q(title) && C26117w.m106865q(txtContentText)) {
                title = C0096f.f297g;
            }
            this.f68803e.setMaxLines(3);
        }
        setNoteAttachment(note);
        if (title == null) {
            title = "";
        }
        String str = "       " + title;
        if (note.getEditStatus() != 0) {
            str = "          " + str;
        }
        if (note.getTop() == 1) {
            this.f68805g.setVisibility(0);
            str = "         " + str;
        } else {
            this.f68805g.setVisibility(8);
        }
        if (txtContentText.equals("")) {
            this.f68803e.setVisibility(8);
        } else {
            this.f68803e.setVisibility(0);
        }
        C22796u.m91478e(this.f68802d, str);
        setPublishTime2View(note);
        if (note instanceof NoteInfo) {
            setNoteInfo((NoteInfo) note);
            return;
        }
        this.f68817s.setVisibility(0);
        this.f68824z.setVisibility(8);
        this.f68812n.setVisibility(8);
        this.f68815q.setVisibility(8);
    }

    /* renamed from: i */
    public void m74407i(boolean showEdit, boolean showDel, boolean showStick) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68799a.getLayoutParams();
        if (showStick) {
            this.f68807i.setVisibility(0);
            i11 = 70;
        } else {
            this.f68807i.setVisibility(8);
            i11 = 0;
        }
        if (showEdit) {
            i11 += 50;
            this.f68808j.setVisibility(0);
        } else {
            this.f68808j.setVisibility(8);
        }
        if (showDel) {
            i11 += 50;
            this.f68809k.setVisibility(0);
        } else {
            this.f68809k.setVisibility(8);
        }
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), i11)) - 1.0f);
        this.f68799a.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: j */
    public String m74408j(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68821w = choiceModel;
    }

    public NoteItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74404f(context);
    }

    private void setNoteBookName(Note note) {
        String string;
        if (C26117w.m106867s(note.getNotebookCid())) {
            TextView textView = this.f68820v;
            Context context = this.f68823y;
            if (context != null) {
                string = context.getString(C8207R.string.comment_root_folder);
            } else {
                string = "根目录";
            }
            textView.setText(string);
            this.f68820v.setOnClickListener(new ViewOnClickListenerC18863c());
            return;
        }
        C32825f.m133578j().m133594m(this.f68823y.getApplicationContext(), note.getNotebookCid()).observe((LifecycleOwner) this.f68823y, new C18864d(note));
    }

    private void setPublishTime2View(Note item) {
        if (item.getUpdateTime() > 0) {
            this.f68801c.setText(m74408j(item.getUpdateTime()));
        } else {
            this.f68801c.setText("");
        }
    }

    /* renamed from: h */
    public void m74406h(Note note, String content) {
        if (getContext() instanceof InterfaceC10884f) {
            this.f68803e.setText(C22796u.m91476c(content.trim(), ((InterfaceC10884f) getContext()).mo31697D5()));
            return;
        }
        this.f68803e.setText(content.trim());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f68800b = findViewById(C8207R.id.viewFront);
        this.f68799a = findViewById(C8207R.id.itemContainer);
        this.f68801c = (TextView) findViewById(C8207R.id.tvUpdateTime);
        this.f68802d = (TextView) findViewById(C8207R.id.tvTitle);
        this.f68803e = (TextView) findViewById(C8207R.id.tvContent);
        this.f68804f = (TextView) findViewById(C8207R.id.tvTag);
        this.f68805g = (TextView) findViewById(C8207R.id.tvTagTop);
        this.f68806h = (TextView) findViewById(C8207R.id.tvShare);
        this.f68807i = (TextView) findViewById(C8207R.id.tvStick);
        this.f68808j = (TextView) findViewById(C8207R.id.tvEdit);
        this.f68809k = (TextView) findViewById(C8207R.id.tvDelete);
        this.f68810l = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f68811m = (TextView) findViewById(C8207R.id.tvPraise);
        this.f68813o = (TextView) findViewById(C8207R.id.tvReply);
        this.f68812n = (ViewGroup) findViewById(C8207R.id.rlPraise);
        this.f68815q = (ViewGroup) findViewById(C8207R.id.rlReply);
        this.f68824z = (ViewGroup) findViewById(C8207R.id.rlReadcount);
        this.f68814p = (TextView) findViewById(C8207R.id.tv_read_count);
        this.f68817s = (ViewGroup) findViewById(C8207R.id.vg_bottom);
        this.f68816r = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f68818t = (ImageView) C6783l.m24761k(this, C8207R.id.iv_note_img);
        this.f68819u = (CheckBox) C6783l.m24761k(this, C8207R.id.cb_selected);
        this.f68820v = (TextView) C6783l.m24761k(this, C8207R.id.tvNoteBook);
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
    }

    public void setNoteAttachment(final Note note) {
        if (note.getAttachment0() == null) {
            if (!C26117w.m106867s(note.getAttachments())) {
                this.f68816r.setTag(note.getCid());
                C40496a.m164887c().mo31222a(new C18866f(note)).mo31204a((LifecycleOwner) getContext(), new C18865e(note));
                return;
            } else {
                this.f68816r.m31948n(null, 0);
                return;
            }
        }
        if (!this.f68821w) {
            C17351f.m67374j(this.f68816r);
        }
        if (note.getAttachment() != null) {
            C17351f.m67364B(note.getAttachment().get(0));
        }
        this.f68816r.m31948n(note.getAttachment(), 0);
    }
}
