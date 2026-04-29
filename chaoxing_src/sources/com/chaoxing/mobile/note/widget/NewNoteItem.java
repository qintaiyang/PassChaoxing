package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import dk.C32603a0;
import dk.C32622t;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import ml.C37777n;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewNoteItem extends LinearLayout {

    /* renamed from: A */
    public LayoutInflater f68503A;

    /* renamed from: B */
    public LinearLayout f68504B;

    /* renamed from: C */
    public View f68505C;

    /* renamed from: D */
    public LinearLayout f68506D;

    /* renamed from: E */
    public View f68507E;

    /* renamed from: F */
    public TextView f68508F;

    /* renamed from: G */
    public boolean f68509G;

    /* renamed from: H */
    public C17337i f68510H;

    /* renamed from: I */
    public View f68511I;

    /* renamed from: J */
    public View f68512J;

    /* renamed from: K */
    public boolean f68513K;

    /* renamed from: L */
    public View f68514L;

    /* renamed from: M */
    public View f68515M;

    /* renamed from: N */
    public boolean f68516N;

    /* renamed from: O */
    public TextView f68517O;

    /* renamed from: P */
    public RelativeLayout f68518P;

    /* renamed from: Q */
    public Handler f68519Q;

    /* renamed from: a */
    public TextView f68520a;

    /* renamed from: b */
    public TextView f68521b;

    /* renamed from: c */
    public TextView f68522c;

    /* renamed from: d */
    public TextView f68523d;

    /* renamed from: e */
    public TextView f68524e;

    /* renamed from: f */
    public ImageView f68525f;

    /* renamed from: g */
    public TextView f68526g;

    /* renamed from: h */
    public ViewGroup f68527h;

    /* renamed from: i */
    public TextView f68528i;

    /* renamed from: j */
    public TextView f68529j;

    /* renamed from: k */
    public ViewGroup f68530k;

    /* renamed from: l */
    public ViewGroup f68531l;

    /* renamed from: m */
    public AttachmentViewLayout f68532m;

    /* renamed from: n */
    public ViewGroup f68533n;

    /* renamed from: o */
    public CheckBox f68534o;

    /* renamed from: p */
    public TextView f68535p;

    /* renamed from: q */
    public boolean f68536q;

    /* renamed from: r */
    public C17334f f68537r;

    /* renamed from: s */
    public Context f68538s;

    /* renamed from: t */
    public CircleImageView f68539t;

    /* renamed from: u */
    public TextView f68540u;

    /* renamed from: v */
    public StatisUserDataView f68541v;

    /* renamed from: w */
    public DynamicItemImageAndVideoLayout f68542w;

    /* renamed from: x */
    public UserFlower f68543x;

    /* renamed from: y */
    public InterfaceC18800h f68544y;

    /* renamed from: z */
    public NoteInfo f68545z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$a */
    public class C18793a implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ Note f68546a;

        public C18793a(final Note val$note) {
            this.f68546a = val$note;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            NewNoteItem newNoteItem = NewNoteItem.this;
            InterfaceC18800h interfaceC18800h = newNoteItem.f68544y;
            if (interfaceC18800h == null || newNoteItem.f68536q) {
                return true;
            }
            interfaceC18800h.mo69638F4(this.f68546a, newNoteItem);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$b */
    public class C18794b implements InterfaceC40499d<Integer> {
        public C18794b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            if (NewNoteItem.this.f68545z != null && C26117w.m106852d(C8725h3.m33459d().m33462c(), NewNoteItem.this.f68545z.getCid())) {
                NewNoteItem.this.f68508F.setText("同步中");
                NewNoteItem.this.f68508F.setVisibility(0);
                NewNoteItem.this.f68523d.setVisibility(8);
                NewNoteItem.this.f68506D.setVisibility(8);
                return;
            }
            if (integer == null || !(integer.intValue() == 1 || integer.intValue() == 3 || integer.intValue() == 4)) {
                NewNoteItem.this.f68523d.setVisibility(8);
                NewNoteItem.this.f68508F.setVisibility(8);
            } else {
                NewNoteItem.this.f68508F.setText("未同步");
                NewNoteItem.this.f68508F.setVisibility(0);
                NewNoteItem.this.f68523d.setVisibility(8);
                NewNoteItem.this.f68506D.setVisibility(8);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$c */
    public class C18795c implements InterfaceC40498c<Integer> {
        public C18795c() {
        }

        /* renamed from: a */
        public Integer m74255a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C17337i.m67293t(NewNoteItem.this.f68538s).m67338z(NewNoteItem.this.f68545z.getCid()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM74255a = m74255a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM74255a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$d */
    public class C18796d implements Observer<NoteBook> {
        public C18796d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null && C26117w.m106865q(NewNoteItem.this.f68545z.getNotebookCid())) {
                NewNoteItem newNoteItem = NewNoteItem.this;
                newNoteItem.f68535p.setText(newNoteItem.f68538s.getString(C8207R.string.comment_root_folder));
            } else {
                if (noteBook == null || NewNoteItem.this.f68545z == null || !C33960f.m137125a(noteBook.getCid(), NewNoteItem.this.f68545z.getNotebookCid())) {
                    return;
                }
                NewNoteItem.this.f68535p.setText(noteBook.getName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$e */
    public class C18797e implements Observer<NoteBook> {
        public C18797e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(final NoteBook noteBook) {
            if (noteBook == null && C26117w.m106865q(NewNoteItem.this.f68545z.getNotebookCid())) {
                NewNoteItem newNoteItem = NewNoteItem.this;
                newNoteItem.f68535p.setText(newNoteItem.f68538s.getString(C8207R.string.comment_root_folder));
            } else {
                if (noteBook == null || NewNoteItem.this.f68545z == null || !C33960f.m137125a(noteBook.getCid(), NewNoteItem.this.f68545z.getNotebookCid())) {
                    return;
                }
                NewNoteItem.this.f68535p.setText(noteBook.getName());
                NewNoteItem.this.f68535p.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        NewNoteItem.C18797e.m74257a(this.f69602a, noteBook, view);
                    }
                });
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m74257a(C18797e c18797e, NoteBook noteBook, View view) {
            c18797e.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            NewNoteItem.this.m74244o(noteBook);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$f */
    public class C18798f implements InterfaceC40499d<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ Note f68552a;

        public C18798f(final Note val$note) {
            this.f68552a = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Attachment attachment) {
            if (C26119y.m106919e0(NewNoteItem.this.getContext())) {
                return;
            }
            if (attachment != null && this.f68552a.getCid().equals(NewNoteItem.this.f68532m.getTag())) {
                NewNoteItem newNoteItem = NewNoteItem.this;
                if (!newNoteItem.f68536q) {
                    C17351f.m67374j(newNoteItem.f68532m);
                }
            }
            ArrayList arrayListM74252y = NewNoteItem.this.m74252y(this.f68552a);
            NewNoteItem.this.m74251x(arrayListM74252y, this.f68552a);
            if (arrayListM74252y == null || arrayListM74252y.isEmpty()) {
                NewNoteItem.this.f68532m.setVisibility(8);
                return;
            }
            int iM74246q = NewNoteItem.this.m74246q(arrayListM74252y);
            if (iM74246q < 0) {
                NewNoteItem.this.f68532m.setVisibility(8);
                return;
            }
            NewNoteItem.this.f68532m.setVisibility(0);
            C17351f.m67364B((Attachment) arrayListM74252y.get(iM74246q));
            NewNoteItem.this.f68532m.m31948n(arrayListM74252y, iM74246q);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$g */
    public class C18799g implements InterfaceC40498c<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ Note f68554a;

        public C18799g(final Note val$note) {
            this.f68554a = val$note;
        }

        /* renamed from: a */
        public Attachment m74260a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f68554a.setAttachment(C37914j.m156011c(this.f68554a.getAttachments()));
            Attachment attachment0 = this.f68554a.getAttachment0();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachment0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Attachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachmentM74260a = m74260a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachmentM74260a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NewNoteItem$h */
    public interface InterfaceC18800h {
        /* renamed from: B1 */
        void mo69634B1(NoteInfo noteInfo);

        /* renamed from: F4 */
        void mo69638F4(Note note, View v11);

        /* renamed from: V1 */
        void mo69653V1(NoteInfo note);

        /* renamed from: g0 */
        void mo69662g0(NoteInfo noteInfo);

        /* renamed from: j0 */
        void mo69667j0(NoteInfo noteInfo);
    }

    public NewNoteItem(Context context) {
        super(context);
        this.f68513K = true;
        this.f68519Q = new Handler();
        m74249t(context);
    }

    private void setStatus(int status) {
        if (status == 0 || status == 3) {
            this.f68508F.setText("同步中");
            this.f68508F.setVisibility(0);
            this.f68523d.setVisibility(8);
            this.f68506D.setVisibility(8);
            return;
        }
        if (status != 2) {
            this.f68523d.setVisibility(8);
            this.f68508F.setVisibility(8);
        } else {
            this.f68508F.setText("未同步");
            this.f68508F.setVisibility(0);
            this.f68523d.setVisibility(8);
            this.f68506D.setVisibility(8);
        }
    }

    public void setNote(Note note) {
        m74241A(note, false);
    }

    private void setNoteInfo(final NoteInfo noteInfo) {
        Resources resources;
        int i11;
        this.f68533n.setVisibility(0);
        this.f68529j.setVisibility(0);
        this.f68540u.setText(noteInfo.getCreaterName());
        this.f68540u.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74233i(this.f69589a, noteInfo, view);
            }
        });
        if (AccountManager.m97946E().m98012c0()) {
            m74250u("");
        } else {
            m74250u(AccountManager.m97946E().m97969F().getPic());
        }
        this.f68539t.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74231g(this.f69591a, noteInfo, view);
            }
        });
        this.f68530k.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74227c(this.f69593a, noteInfo, view);
            }
        });
        if (noteInfo.getIsPraise() == 0) {
            this.f68525f.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f68525f.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (noteInfo.isShowPraiseCount2()) {
            this.f68526g.setText(noteInfo.getShowSpraisecount());
        } else {
            this.f68526g.setText(this.f68538s.getString(C8207R.string.topic_like));
        }
        if (noteInfo.isShowReplyCount()) {
            this.f68528i.setText(noteInfo.getS_replycount());
        } else {
            this.f68528i.setText(this.f68538s.getString(C8207R.string.topic_review));
        }
        if (C26117w.m106852d(noteInfo.getCreaterId(), AccountManager.m97946E().m97969F().getUid()) || C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            if (noteInfo.getReadPersonCount() <= 0) {
                noteInfo.setReadPersonCount(1);
            }
            if (C26117w.m106867s(noteInfo.getS_readcount()) || C26117w.m106852d(noteInfo.getS_readcount(), "0")) {
                noteInfo.setS_readcount("1");
            }
        }
        if (!noteInfo.isShowReadCount() || this.f68536q) {
            this.f68529j.setText("");
            this.f68529j.setOnClickListener(null);
        } else {
            this.f68529j.setText(getResources().getString(C8207R.string.topiclist_code_Read) + noteInfo.getS_readcount());
            TextView textView = this.f68529j;
            if (noteInfo.getCanClickReadCount() == 1) {
                resources = this.f68538s.getResources();
                i11 = C8207R.color.chaoxing_blue;
            } else {
                resources = this.f68538s.getResources();
                i11 = C25727R.color.color_999999;
            }
            textView.setTextColor(resources.getColor(i11));
            this.f68529j.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewNoteItem.m74228d(this.f69595a, noteInfo, view);
                }
            });
        }
        this.f68541v.setVisibility(8);
        if (C26117w.m106867s(noteInfo.getNotebookName())) {
            return;
        }
        this.f68535p.setText(noteInfo.getNotebookName());
    }

    /* renamed from: w */
    public static String m74240w(String str) {
        String strSubstring;
        if (str != null) {
            strSubstring = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n");
            if (!C26117w.m106867s(strSubstring)) {
                strSubstring = Pattern.compile("(\\s)+").matcher(strSubstring.replaceAll("\n", "    ")).replaceAll("    ");
            }
        } else {
            strSubstring = "";
        }
        if (C26117w.m106867s(strSubstring.trim())) {
            return "";
        }
        if (!C26117w.m106867s(strSubstring) && strSubstring.charAt(0) == '\n') {
            strSubstring = strSubstring.substring(1);
        }
        return (C26117w.m106867s(strSubstring) || strSubstring.charAt(strSubstring.length() - 1) != '\n') ? strSubstring : strSubstring.substring(0, strSubstring.length() - 1);
    }

    /* renamed from: A */
    public void m74241A(final Note note, boolean searchMode) {
        this.f68516N = searchMode;
        if (this.f68536q) {
            this.f68518P.setVisibility(0);
        } else {
            this.f68518P.setVisibility(8);
        }
        this.f68535p.setVisibility(8);
        if (searchMode) {
            this.f68535p.setVisibility(0);
            setNoteBookName(note);
        }
        this.f68507E.setVisibility(0);
        this.f68542w.setOnOperateItemCallbacks(new C18793a(note));
        setNoteAttachment(note);
        String title = note.getTitle();
        String textContent = note.getTextContent();
        if (textContent == null) {
            textContent = "";
        }
        setNoteContent(textContent);
        if (note.getTop() == 1) {
            this.f68524e.setVisibility(0);
        } else {
            this.f68524e.setVisibility(8);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f68511I.getLayoutParams();
        if (C26117w.m106865q(title)) {
            this.f68521b.setVisibility(8);
            layoutParams.topMargin = 0;
        } else {
            this.f68521b.setVisibility(0);
            layoutParams.topMargin = (int) C6514d.m23592a(this.f68538s, 10.0f);
            C22796u.m91479f(this.f68521b, m74245p(title));
        }
        if (TextUtils.isEmpty(textContent)) {
            this.f68522c.setVisibility(8);
        } else {
            String strM74245p = m74245p(m74239v(textContent));
            if (C26117w.m106867s(strM74245p)) {
                this.f68522c.setVisibility(8);
            } else {
                C22796u.m91479f(this.f68522c, strM74245p);
                this.f68522c.setVisibility(0);
            }
        }
        setPublishTime2View(note);
        if (note instanceof NoteInfo) {
            NoteInfo noteInfo = (NoteInfo) note;
            this.f68545z = noteInfo;
            setNoteInfo(noteInfo);
        } else {
            NoteInfo noteInfoConvertFromNote2 = NoteInfo.convertFromNote2(note);
            noteInfoConvertFromNote2.setCreaterId(AccountManager.m97946E().m97969F().getUid());
            noteInfoConvertFromNote2.setCreaterName(AccountManager.m97946E().m97969F().getName());
            noteInfoConvertFromNote2.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68545z = noteInfoConvertFromNote2;
            setNoteInfo(noteInfoConvertFromNote2);
        }
        setFromText(this.f68545z);
        if (note.getEditStatus() == 5 || searchMode || !this.f68513K) {
            this.f68529j.setVisibility(8);
            if (note.getEditStatus() == 5) {
                this.f68506D.setVisibility(8);
                this.f68507E.setVisibility(8);
            }
            this.f68533n.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.f68512J.getLayoutParams()).bottomMargin = (int) C6514d.m23592a(this.f68538s, 12.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) this.f68512J.getLayoutParams()).bottomMargin = 0;
        }
        int iM33463e = C8725h3.m33459d().m33463e(this.f68545z.getCid());
        if (iM33463e == -1) {
            m74242B();
        } else {
            setStatus(iM33463e);
        }
        this.f68532m.setCurrentId(this.f68545z.getCid());
        this.f68532m.setFrom(C10883e.f36851e);
        m74253z();
    }

    /* renamed from: B */
    public final void m74242B() {
        if (C26117w.m106852d(this.f68545z.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || C26117w.m106852d(this.f68545z.getCreaterId(), AccountManager.m97946E().m97969F().getUid())) {
            C40496a.m164886b().mo31222a(new C18795c()).mo31204a((LifecycleOwner) getContext(), new C18794b());
        } else {
            this.f68508F.setVisibility(8);
        }
    }

    /* renamed from: C */
    public String m74243C(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: o */
    public void m74244o(NoteBook noteBook) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", noteBook);
        bundle.remove("kw");
        C8107h.m31046a(this.f68538s, NoteListResultFragment.class, bundle);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f68536q) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    /* renamed from: p */
    public final String m74245p(String text) {
        InterfaceC10884f interfaceC10884f;
        String[] strArrSplit;
        Object obj = this.f68538s;
        if (!(obj instanceof InterfaceC10884f) || (interfaceC10884f = (InterfaceC10884f) obj) == null) {
            return text;
        }
        String strMo31697D5 = interfaceC10884f.mo31697D5();
        if (C26117w.m106867s(strMo31697D5) || !text.contains(strMo31697D5) || (strArrSplit = m74240w(text).split(strMo31697D5)) == null || strArrSplit.length < 1) {
            return text;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (i11 == 0) {
                String str = strArrSplit[0];
                if (str.length() > 50) {
                    sb2.append(C35212b.f133044f);
                    sb2.append(str.substring(str.length() - 50));
                } else {
                    sb2.append(str);
                }
                sb2.append(strMo31697D5);
            } else {
                sb2.append(strArrSplit[i11]);
                if (i11 != strArrSplit.length - 1) {
                    sb2.append(strMo31697D5);
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public final int m74246q(List<Attachment> attachments) {
        Object obj = this.f68538s;
        String strMo31697D5 = null;
        InterfaceC10884f interfaceC10884f = obj instanceof InterfaceC10884f ? (InterfaceC10884f) obj : null;
        if (interfaceC10884f != null) {
            strMo31697D5 = interfaceC10884f.mo31697D5();
            if (strMo31697D5.contains(",")) {
                strMo31697D5 = strMo31697D5.split(",")[0];
            }
        }
        int i11 = -1;
        if (attachments != null && !attachments.isEmpty()) {
            for (int i12 = 0; i12 < attachments.size(); i12++) {
                Attachment attachment = attachments.get(i12);
                if (attachment != null && attachment.getAttachmentType() > 0) {
                    if (!C26117w.m106867s(strMo31697D5)) {
                        String strM31747b = C8280a.m31747b(attachment);
                        if (C26117w.m106867s(strM31747b) || !strM31747b.contains(strMo31697D5)) {
                            i11 = 0;
                        }
                    }
                    return i12;
                }
            }
        }
        return i11;
    }

    /* renamed from: s */
    public final long m74248s(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int duration;
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(file.getPath());
            mediaPlayer.prepare();
            duration = mediaPlayer.getDuration() / 1000;
        } catch (IOException e11) {
            e11.printStackTrace();
            duration = 0;
        }
        return duration;
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68536q = choiceModel;
    }

    public void setContentItemListener(InterfaceC18800h contentItemListener) {
        this.f68544y = contentItemListener;
    }

    public void setFriendFlowerData(UserFlower friendFlowerData) {
        this.f68543x = friendFlowerData;
    }

    public void setShowBottomBar(boolean showBottomBar) {
        this.f68513K = showBottomBar;
    }

    public void setTvNoteBookVisible(Note note) {
        this.f68535p.setVisibility(0);
        this.f68535p.setOnClickListener(null);
        this.f68535p.setTextColor(-6710887);
        if (C26117w.m106867s(note.getNotebookCid())) {
            TextView textView = this.f68535p;
            Context context = this.f68538s;
            textView.setText(context != null ? context.getString(C8207R.string.comment_root_folder) : "根目录");
        } else {
            try {
                C32825f.m133578j().m133594m(this.f68538s.getApplicationContext(), note.getNotebookCid()).observe((LifecycleOwner) this.f68538s, new C18796d());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void showUploadingSign(C32603a0 uploadNoteEvent) {
        NoteInfo noteInfo;
        if (this.f68509G && (noteInfo = this.f68545z) != null && C26117w.m106852d(noteInfo.getCid(), uploadNoteEvent.m132543a())) {
            setNote(this.f68545z);
        }
    }

    /* renamed from: t */
    public final void m74249t(Context context) {
        this.f68538s = context;
        this.f68503A = LayoutInflater.from(context);
        this.f68537r = C17334f.m67173u(getContext());
        this.f68510H = C17337i.m67293t(getContext());
        this.f68503A.inflate(C8207R.layout.item_new_note, this);
        this.f68539t = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f68540u = (TextView) findViewById(C8207R.id.tv_creator);
        this.f68541v = (StatisUserDataView) findViewById(C8207R.id.userFlower);
        this.f68520a = (TextView) findViewById(C8207R.id.tv_time);
        TextView textView = (TextView) findViewById(C8207R.id.tv_from);
        this.f68517O = textView;
        textView.setVisibility(8);
        this.f68504B = (LinearLayout) findViewById(C8207R.id.llcontainer);
        this.f68518P = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
        this.f68505C = findViewById(C8207R.id.cover);
        this.f68521b = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f68522c = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f68507E = findViewById(C8207R.id.vTag);
        this.f68523d = (TextView) findViewById(C8207R.id.tvTag);
        this.f68508F = (TextView) findViewById(C8207R.id.tvUploading);
        this.f68524e = (TextView) findViewById(C8207R.id.tvTagTop);
        this.f68525f = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f68526g = (TextView) findViewById(C8207R.id.tvPraise);
        this.f68528i = (TextView) findViewById(C8207R.id.tvReply);
        this.f68527h = (ViewGroup) findViewById(C8207R.id.rlPraise);
        this.f68530k = (ViewGroup) findViewById(C8207R.id.rlReply);
        this.f68531l = (ViewGroup) findViewById(C8207R.id.rlShare);
        this.f68529j = (TextView) findViewById(C8207R.id.tvReadCount);
        this.f68533n = (ViewGroup) findViewById(C8207R.id.ll_buttom_rlayout);
        this.f68542w = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
        this.f68511I = findViewById(C8207R.id.ll_contentainer);
        this.f68532m = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f68534o = (CheckBox) C6783l.m24761k(this, C8207R.id.cb_selected);
        this.f68535p = (TextView) C6783l.m24761k(this, C8207R.id.tvNoteBook);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.iv_icon_private);
        this.f68506D = linearLayout;
        linearLayout.setVisibility(8);
        this.f68512J = findViewById(C8207R.id.f152666top);
        this.f68514L = findViewById(C8207R.id.viewline1);
        View viewFindViewById = findViewById(C8207R.id.line1);
        this.f68515M = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f68514L.setVisibility(0);
    }

    /* renamed from: z */
    public final void m74253z() {
        this.f68518P.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74230f(this.f69597a, view);
            }
        });
        this.f68527h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74232h(this.f69598a, view);
            }
        });
        this.f68530k.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74226b(this.f69599a, view);
            }
        });
        this.f68531l.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewNoteItem.m74225a(this.f69600a, view);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m74225a(NewNoteItem newNoteItem, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC18800h interfaceC18800h = newNoteItem.f68544y;
        if (interfaceC18800h != null && !newNoteItem.f68536q) {
            interfaceC18800h.mo69662g0(newNoteItem.f68545z);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public static /* synthetic */ void m74226b(NewNoteItem newNoteItem, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC18800h interfaceC18800h = newNoteItem.f68544y;
        if (interfaceC18800h != null && !newNoteItem.f68536q) {
            interfaceC18800h.mo69667j0(newNoteItem.f68545z);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m74227c(NewNoteItem newNoteItem, NoteInfo noteInfo, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        Intent intent = new Intent(newNoteItem.getContext(), (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", noteInfo.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
        intent.putExtra("edit", true);
        intent.putExtra("canClickTitle", true);
        newNoteItem.getContext().startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m74228d(NewNoteItem newNoteItem, NoteInfo noteInfo, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (noteInfo.getCanClickReadCount() != 1) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("noteId", noteInfo.getCid());
        bundle.putInt(C37777n.f139418q, noteInfo.getReadPersonCount());
        bundle.putString("s_readcount", noteInfo.getS_readcount());
        C8107h.m31046a(newNoteItem.f68538s, NoteReaderFragment.class, bundle);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m74229e(NewNoteItem newNoteItem, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        EventBus.getDefault().post(new C32622t(newNoteItem.getContext(), null));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public static /* synthetic */ void m74230f(NewNoteItem newNoteItem, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC18800h interfaceC18800h = newNoteItem.f68544y;
        if (interfaceC18800h != null) {
            interfaceC18800h.mo69653V1(newNoteItem.f68545z);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g */
    public static /* synthetic */ void m74231g(NewNoteItem newNoteItem, NoteInfo noteInfo, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        newNoteItem.getContext().startActivity(C24702w.m101054a(newNoteItem.getContext(), noteInfo.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h */
    public static /* synthetic */ void m74232h(NewNoteItem newNoteItem, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC18800h interfaceC18800h = newNoteItem.f68544y;
        if (interfaceC18800h != null && !newNoteItem.f68536q) {
            interfaceC18800h.mo69634B1(newNoteItem.f68545z);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: i */
    public static /* synthetic */ void m74233i(NewNoteItem newNoteItem, NoteInfo noteInfo, View view) {
        newNoteItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        newNoteItem.getContext().startActivity(C24702w.m101054a(newNoteItem.getContext(), noteInfo.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setFromText(NoteInfo noteInfo) {
        SourceConfig sourceConfig;
        if (C26117w.m106867s(noteInfo.getTransInfo())) {
            this.f68517O.setVisibility(8);
            return;
        }
        Attachment attachmentM156009a = C37914j.m156009a(noteInfo.getTransInfo());
        if (attachmentM156009a != null) {
            if (attachmentM156009a.getAtt_note() != null) {
                this.f68517O.setText("来自" + attachmentM156009a.getAtt_note().getCreatorName() + "的笔记");
                this.f68517O.setVisibility(0);
                return;
            }
            if (attachmentM156009a.getAtt_topic() != null) {
                this.f68517O.setText("来自" + attachmentM156009a.getAtt_topic().getCreatorName() + "的话题");
                this.f68517O.setVisibility(0);
                return;
            }
            if (attachmentM156009a.getAtt_subject() != null) {
                StringBuffer stringBuffer = new StringBuffer();
                AttSubject att_subject = attachmentM156009a.getAtt_subject();
                SubjectSettings settings = att_subject.getSettings();
                if (settings != null && (sourceConfig = settings.getSourceConfig()) != null) {
                    stringBuffer.append("来自");
                    if (!C26117w.m106867s(sourceConfig.getTeacherfactor())) {
                        stringBuffer.append(sourceConfig.getTeacherfactor());
                        stringBuffer.append("的");
                    }
                    if (!C26117w.m106867s(sourceConfig.getMagname())) {
                        stringBuffer.append(sourceConfig.getMagname());
                    }
                }
                if (!C26117w.m106867s(att_subject.getChapterTitle())) {
                    stringBuffer.append(Constants.COLON_SEPARATOR);
                    stringBuffer.append(att_subject.getChapterTitle());
                }
                if (C26117w.m106867s(stringBuffer.toString())) {
                    this.f68517O.setVisibility(8);
                    return;
                } else {
                    this.f68517O.setText(stringBuffer.toString());
                    this.f68517O.setVisibility(0);
                    return;
                }
            }
            this.f68517O.setVisibility(8);
            return;
        }
        this.f68517O.setVisibility(8);
    }

    private void setNoteBookName(Note note) {
        String string;
        if (C26117w.m106867s(note.getNotebookCid())) {
            TextView textView = this.f68535p;
            Context context = this.f68538s;
            if (context != null) {
                string = context.getString(C8207R.string.comment_root_folder);
            } else {
                string = "根目录";
            }
            textView.setText(string);
            this.f68535p.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewNoteItem.m74229e(this.f69601a, view);
                }
            });
            return;
        }
        C32825f.m133578j().m133594m(this.f68538s.getApplicationContext(), note.getNotebookCid()).observe((LifecycleOwner) this.f68538s, new C18797e());
    }

    private void setPublishTime2View(Note item) {
        if (item.getUpdateTime() > 0) {
            this.f68520a.setText(m74243C(item.getUpdateTime()));
        } else {
            this.f68520a.setText("");
        }
    }

    /* renamed from: v */
    public static String m74239v(String str) {
        if (C26117w.m106867s(str)) {
            return "";
        }
        String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
        if (C26117w.m106867s(strTrim)) {
            return "";
        }
        return strTrim;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f68509G = true;
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f68509G = false;
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: r */
    public final Attachment m74247r(Note note) {
        if (!C26117w.m106867s(note.getTempAttachment_str())) {
            Attachment tempAttachment = note.getTempAttachment();
            if (tempAttachment.getAttachmentType() == 26) {
                String local_Path = tempAttachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        tempAttachment.getAtt_voice().setFileLength(file.length());
                        tempAttachment.getAtt_voice().setVoiceLength(m74248s(file));
                    }
                }
            }
            return tempAttachment;
        }
        return null;
    }

    public void setNoteAttachment(final Note note) {
        if (note.getAttachment0() == null) {
            if (!C26117w.m106867s(note.getAttachments())) {
                this.f68532m.setTag(note.getCid());
                C40496a.m164886b().mo31222a(new C18799g(note)).mo31204a((LifecycleOwner) getContext(), new C18798f(note));
                return;
            }
            ArrayList<Attachment> arrayListM74252y = m74252y(note);
            m74251x(arrayListM74252y, note);
            if (arrayListM74252y != null && !arrayListM74252y.isEmpty()) {
                int iM74246q = m74246q(arrayListM74252y);
                if (iM74246q < 0) {
                    this.f68532m.setVisibility(8);
                    return;
                }
                this.f68532m.setVisibility(0);
                C17351f.m67364B(arrayListM74252y.get(iM74246q));
                this.f68532m.m31948n(arrayListM74252y, iM74246q);
                return;
            }
            this.f68532m.setVisibility(8);
            return;
        }
        if (!this.f68536q) {
            C17351f.m67374j(this.f68532m);
        }
        ArrayList<Attachment> arrayListM74252y2 = m74252y(note);
        m74251x(arrayListM74252y2, note);
        if (arrayListM74252y2 != null && !arrayListM74252y2.isEmpty()) {
            int iM74246q2 = m74246q(arrayListM74252y2);
            if (iM74246q2 < 0) {
                this.f68532m.setVisibility(8);
                return;
            }
            this.f68532m.setVisibility(0);
            C17351f.m67364B(arrayListM74252y2.get(iM74246q2));
            this.f68532m.m31948n(arrayListM74252y2, iM74246q2);
            return;
        }
        this.f68532m.setVisibility(8);
    }

    public void setNoteContent(String content) {
        if (getContext() instanceof InterfaceC10884f) {
            this.f68522c.setText(C22796u.m91476c(content.trim(), ((InterfaceC10884f) getContext()).mo31697D5()));
            return;
        }
        this.f68522c.setText(content.trim());
    }

    /* renamed from: u */
    public final void m74250u(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f68539t, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: x */
    public final Attachment m74251x(ArrayList<Attachment> list_attachment, Note note) {
        Attachment attachmentM74247r = m74247r(note);
        if (note.getIsRtf() != 1 && note.getEditorData() == null) {
            if (attachmentM74247r != null) {
                if (list_attachment == null) {
                    list_attachment = new ArrayList<>();
                }
                list_attachment.add(attachmentM74247r);
                note.setTempAttachment_str(null);
                note.setTempAttachment(null);
                note.setAttachment(list_attachment);
                if (note.getEditStatus() == 5) {
                    C32825f.m133578j().m133601t(note, getContext().getApplicationContext());
                    return attachmentM74247r;
                }
                C32825f.m133578j().m133600s(note, getContext().getApplicationContext());
                return attachmentM74247r;
            }
        } else if (attachmentM74247r != null) {
            if (list_attachment == null) {
                list_attachment = new ArrayList<>();
            }
            list_attachment.add(attachmentM74247r);
        }
        return attachmentM74247r;
    }

    /* renamed from: y */
    public final ArrayList<Attachment> m74252y(Note note) {
        ArrayList<NoteImage> imgs = note.getImgs();
        ArrayList<Attachment> attachment = note.getAttachment();
        if (attachment != null) {
            attachment = new ArrayList<>(attachment);
        }
        this.f68542w.m74133n(imgs, attachment);
        if (((imgs != null && !imgs.isEmpty()) || (attachment != null && !attachment.isEmpty())) && !this.f68516N) {
            this.f68521b.setMaxLines(2);
            this.f68522c.setMaxLines(3);
            return attachment;
        }
        this.f68521b.setMaxLines(3);
        this.f68522c.setMaxLines(5);
        return attachment;
    }

    public NewNoteItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68513K = true;
        this.f68519Q = new Handler();
        m74249t(context);
    }
}
