package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ne.C37915k;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewLayout extends LinearLayout {

    /* renamed from: a */
    public AttachmentView.InterfaceC8344b f27269a;

    /* renamed from: b */
    public AttachmentView.InterfaceC8345c f27270b;

    /* renamed from: c */
    public View.OnClickListener f27271c;

    /* renamed from: d */
    public View.OnLongClickListener f27272d;

    /* renamed from: e */
    public ViewAttachmentNewVoice.InterfaceC8462i f27273e;

    /* renamed from: f */
    public List<Attachment> f27274f;

    /* renamed from: g */
    public List<Attachment> f27275g;

    /* renamed from: h */
    public List<AttachmentView> f27276h;

    /* renamed from: i */
    public Set<AttachmentView> f27277i;

    /* renamed from: j */
    public InterfaceC8394i f27278j;

    /* renamed from: k */
    public InterfaceC8392g f27279k;

    /* renamed from: l */
    public InterfaceC8393h f27280l;

    /* renamed from: m */
    public InterfaceC8391f f27281m;

    /* renamed from: n */
    public boolean f27282n;

    /* renamed from: o */
    public boolean f27283o;

    /* renamed from: p */
    public String f27284p;

    /* renamed from: q */
    public int f27285q;

    /* renamed from: r */
    public boolean f27286r;

    /* renamed from: s */
    public boolean f27287s;

    /* renamed from: t */
    public boolean f27288t;

    /* renamed from: u */
    public float f27289u;

    /* renamed from: v */
    public float f27290v;

    /* renamed from: w */
    public View f27291w;

    /* renamed from: x */
    public TextView f27292x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$a */
    public class C8386a implements AttachmentView.InterfaceC8344b {
        public C8386a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8344b
        /* renamed from: a */
        public void mo31897a(Attachment attachment) {
            Iterator it = AttachmentViewLayout.this.f27276h.iterator();
            while (it.hasNext()) {
                if (((AttachmentView) it.next()).getAttachment() == attachment) {
                    if (AttachmentViewLayout.this.f27281m != null) {
                        AttachmentViewLayout.this.f27281m.m31952a(attachment);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$b */
    public class C8387b implements AttachmentView.InterfaceC8345c {
        public C8387b() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8345c
        /* renamed from: a */
        public void mo31898a(Attachment attachment) {
            Iterator it = AttachmentViewLayout.this.f27276h.iterator();
            while (it.hasNext()) {
                AttachmentView attachmentView = (AttachmentView) it.next();
                if (attachmentView.getAttachment() == attachment) {
                    it.remove();
                    AttachmentViewLayout.this.f27277i.add(attachmentView);
                    View view = (View) attachmentView.getParent();
                    AttachmentViewLayout attachmentViewLayout = AttachmentViewLayout.this;
                    if (view == attachmentViewLayout) {
                        attachmentViewLayout.removeView(attachmentView);
                    } else {
                        attachmentViewLayout.removeView(view);
                    }
                    attachmentView.mo31894f();
                    if (AttachmentViewLayout.this.f27278j != null) {
                        AttachmentViewLayout.this.f27278j.mo31955a(attachment);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$c */
    public class ViewOnClickListenerC8388c implements View.OnClickListener {
        public ViewOnClickListenerC8388c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if ((view instanceof AttachmentView) && AttachmentViewLayout.this.f27279k != null && !(view instanceof AttachmentViewUnsupportedType)) {
                AttachmentViewLayout.this.f27279k.mo31953a(true, (AttachmentView) view);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$d */
    public class ViewOnLongClickListenerC8389d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC8389d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if ((view instanceof AttachmentView) && AttachmentViewLayout.this.f27280l != null && !(view instanceof AttachmentViewUnsupportedType)) {
                boolean zMo31954a = AttachmentViewLayout.this.f27280l.mo31954a(true, (AttachmentView) view);
                NBSActionInstrumentation.onLongClickEventExit();
                return zMo31954a;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$e */
    public class C8390e implements ViewAttachmentNewVoice.InterfaceC8462i {
        public C8390e() {
        }

        @Override // com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice.InterfaceC8462i
        /* renamed from: a */
        public List<Attachment> mo31951a() {
            Attachment attachmentMo156051q;
            ArrayList arrayList = new ArrayList();
            for (Attachment attachment : AttachmentViewLayout.this.f27274f) {
                if (attachment.getAttachmentType() == 26) {
                    arrayList.add(attachment);
                } else if (attachment.getAttachmentType() == 18 && (attachmentMo156051q = C37916l.m156016d().mo156051q(attachment)) != null) {
                    arrayList.add(attachmentMo156051q);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$f */
    public interface InterfaceC8391f {
        /* renamed from: a */
        void m31952a(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$g */
    public interface InterfaceC8392g {
        /* renamed from: a */
        void mo31953a(boolean z11, AttachmentView attachmentView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$h */
    public interface InterfaceC8393h {
        /* renamed from: a */
        boolean mo31954a(boolean z11, AttachmentView attachmentView);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLayout$i */
    public interface InterfaceC8394i {
        /* renamed from: a */
        void mo31955a(Attachment attachment);
    }

    public AttachmentViewLayout(Context context) {
        this(context, null);
    }

    public AttachmentViewLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getActiveAttachmentListSize() {
        return this.f27275g.size();
    }

    public int getAttachmentListSize() {
        return this.f27274f.size();
    }

    public View getTailView() {
        if (this.f27291w == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8279R.layout.lib_attachment_view_layout_tail, (ViewGroup) null);
            this.f27291w = viewInflate;
            this.f27292x = (TextView) viewInflate.findViewById(C8279R.id.tv_attachment_count);
        }
        return this.f27291w;
    }

    /* renamed from: j */
    public AttachmentView m31944j(int i11) {
        if (i11 < 0 || i11 >= this.f27276h.size()) {
            return null;
        }
        return this.f27276h.get(i11);
    }

    /* renamed from: k */
    public Attachment m31945k(int i11) {
        if (i11 < 0 || i11 >= this.f27274f.size()) {
            return null;
        }
        return this.f27274f.get(i11);
    }

    /* renamed from: n */
    public void m31948n(List<Attachment> list, int i11) {
        this.f27274f.clear();
        this.f27275g.clear();
        if (list != null && !list.isEmpty()) {
            this.f27274f.addAll(list);
            if (i11 < 0 || i11 >= this.f27274f.size()) {
                i11 = 0;
            }
            this.f27275g.add(this.f27274f.get(i11));
        }
        m31949o();
    }

    /* renamed from: p */
    public void m31950p(float f11, int i11) {
        this.f27289u = f11;
        this.f27290v = i11;
    }

    public void setAttachmentList(List<Attachment> list) throws Resources.NotFoundException {
        this.f27274f.clear();
        this.f27275g.clear();
        if (list != null && !list.isEmpty()) {
            this.f27274f.addAll(list);
            this.f27275g.addAll(list);
        }
        m31949o();
    }

    public void setCanEdit(boolean z11) {
        this.f27287s = z11;
    }

    public void setCurrentId(String str) {
        this.f27284p = str;
    }

    public void setEditMode(boolean z11) {
        this.f27282n = z11;
        for (AttachmentView attachmentView : this.f27276h) {
            attachmentView.setStatus(this.f27282n ? 1 : attachmentView.getStatus());
            attachmentView.mo31886h();
            C37916l.m156016d().mo156042h(attachmentView);
        }
    }

    public void setFrom(int i11) {
        this.f27285q = i11;
    }

    public void setOnItemAddCommonUseListener(InterfaceC8391f interfaceC8391f) {
        this.f27281m = interfaceC8391f;
    }

    public void setOnItemClickListener(InterfaceC8392g interfaceC8392g) {
        this.f27279k = interfaceC8392g;
        for (AttachmentView attachmentView : this.f27276h) {
            if (this.f27279k == null) {
                attachmentView.setOnClickListener(null);
            } else {
                attachmentView.setOnClickListener(this.f27271c);
            }
        }
    }

    public void setOnItemLongClickListener(InterfaceC8393h interfaceC8393h) {
        this.f27280l = interfaceC8393h;
        for (AttachmentView attachmentView : this.f27276h) {
            if (this.f27280l == null) {
                attachmentView.setOnLongClickListener(null);
            } else {
                attachmentView.setOnLongClickListener(this.f27272d);
            }
        }
    }

    public void setOnItemRemovedListener(InterfaceC8394i interfaceC8394i) {
        this.f27278j = interfaceC8394i;
    }

    public void setShowProgress(boolean z11) {
        this.f27288t = z11;
    }

    public void setShowTailView(boolean z11) throws Resources.NotFoundException {
        this.f27283o = z11;
        if (z11) {
            m31942h();
        } else {
            m31947m();
        }
    }

    public void setVideoAttachmentExpend(boolean z11) {
        this.f27286r = z11;
    }

    public AttachmentViewLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27269a = new C8386a();
        this.f27270b = new C8387b();
        this.f27271c = new ViewOnClickListenerC8388c();
        this.f27272d = new ViewOnLongClickListenerC8389d();
        this.f27273e = new C8390e();
        this.f27274f = new ArrayList();
        this.f27275g = new ArrayList();
        this.f27276h = new ArrayList();
        this.f27277i = new HashSet();
        this.f27282n = false;
        this.f27283o = true;
        this.f27288t = false;
        this.f27289u = 4.0f;
        this.f27290v = 4.0f;
        setOrientation(1);
    }

    /* renamed from: h */
    public void m31942h() throws Resources.NotFoundException {
        getTailView();
        if (this.f27283o && this.f27274f.size() > 1) {
            if (this.f27291w.getParent() == null) {
                addView(this.f27291w);
            }
            this.f27292x.setText(String.format(getResources().getString(C8279R.string.lib_attachment_attachment_mtailview_notice), this.f27274f.size() + ""));
            return;
        }
        m31947m();
    }

    /* renamed from: i */
    public int m31943i(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5d);
    }

    /* renamed from: l */
    public final AttachmentView m31946l(Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        Iterator<AttachmentView> it = this.f27277i.iterator();
        while (it.hasNext()) {
            AttachmentView next = it.next();
            Attachment attachment2 = next.getAttachment();
            int attachmentType2 = attachment2.getAttachmentType();
            boolean z11 = next instanceof ViewAttachmentNewVoice;
            if (z11) {
                if (C37916l.m156016d().mo156045k(attachment) || attachmentType == 26) {
                    if (attachmentType == 3 && attachmentType != 4 && attachmentType != 5 && attachmentType != 6) {
                        if (attachmentType != 10 && attachmentType != 11) {
                            if (attachmentType == 37) {
                                if (attachmentType2 == 37) {
                                    it.remove();
                                    return next;
                                }
                            } else if (attachmentType != 29 && attachmentType != 28) {
                                if (attachmentType != 26 && !C37916l.m156016d().mo156045k(attachment)) {
                                    if (attachmentType == 15) {
                                        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                                        AttChatCourse att_chat_course2 = attachment2.getAtt_chat_course();
                                        if (att_chat_course != null && att_chat_course2 != null && att_chat_course.getType() == att_chat_course2.getType()) {
                                            it.remove();
                                            return next;
                                        }
                                    } else if (attachmentType == 30) {
                                        AttMission att_mission = attachment.getAtt_mission();
                                        AttMission att_mission2 = attachment2.getAtt_mission();
                                        if (att_mission != null && att_mission2 != null && att_mission.getAtype() == att_mission2.getAtype()) {
                                            it.remove();
                                            return next;
                                        }
                                    } else if (attachmentType == next.getAttachment().getAttachmentType()) {
                                        it.remove();
                                        return next;
                                    }
                                } else if (z11) {
                                    it.remove();
                                    return next;
                                }
                            } else if (attachmentType2 == 29 || attachmentType2 == 28) {
                                it.remove();
                                return next;
                            }
                        } else if (attachmentType2 == 10 || attachmentType2 == 11) {
                            it.remove();
                            return next;
                        }
                    } else if (attachmentType2 != 3 || attachmentType2 == 4 || attachmentType2 == 5 || attachmentType2 == 6) {
                        it.remove();
                        return next;
                    }
                }
            } else {
                if (next.getAttachment().getAttachmentType() == attachment.getAttachmentType()) {
                    if (attachmentType == 3) {
                    }
                    if (attachmentType2 != 3) {
                    }
                    it.remove();
                    return next;
                }
                continue;
            }
        }
        return null;
    }

    /* renamed from: m */
    public void m31947m() {
        if (getTailView().getParent() != null) {
            removeView(getTailView());
        }
    }

    /* renamed from: o */
    public void m31949o() throws Resources.NotFoundException {
        removeAllViews();
        this.f27277i.addAll(this.f27276h);
        this.f27276h.clear();
        for (Attachment attachment : this.f27275g) {
            AttachmentView attachmentViewM31946l = m31946l(attachment);
            int status = 1;
            if (attachmentViewM31946l == null) {
                attachmentViewM31946l = C37915k.m156012a(getContext(), attachment);
                if (attachmentViewM31946l instanceof ViewAttachmentNewVoice) {
                    ViewAttachmentNewVoice viewAttachmentNewVoice = (ViewAttachmentNewVoice) attachmentViewM31946l;
                    viewAttachmentNewVoice.setPlaylistCallback(this.f27273e);
                    viewAttachmentNewVoice.setShowProgress(this.f27288t);
                    boolean z11 = this.f27287s;
                    if (z11) {
                        viewAttachmentNewVoice.setCanEdit(z11);
                        viewAttachmentNewVoice.setShowProgress(true);
                    }
                    if (!C33960f.m137129e(this.f27284p)) {
                        viewAttachmentNewVoice.setCurrentId(this.f27284p);
                        viewAttachmentNewVoice.setFrom(this.f27285q);
                    }
                } else if (attachmentViewM31946l instanceof ViewAttachmentNewVideo) {
                    if (!C33960f.m137129e(this.f27284p)) {
                        ViewAttachmentNewVideo viewAttachmentNewVideo = (ViewAttachmentNewVideo) attachmentViewM31946l;
                        viewAttachmentNewVideo.setCurrentId(this.f27284p);
                        viewAttachmentNewVideo.setFrom(this.f27285q);
                    }
                    ((ViewAttachmentNewVideo) attachmentViewM31946l).setExpend(this.f27286r);
                } else if (attachmentViewM31946l instanceof ViewAttachmentNoteVideo) {
                    ((ViewAttachmentNoteVideo) attachmentViewM31946l).setExpend(this.f27286r);
                }
            }
            attachmentViewM31946l.m31890b(this.f27270b);
            ViewGroup viewGroup = (ViewGroup) attachmentViewM31946l.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(attachmentViewM31946l);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = m31943i(this.f27289u);
            layoutParams.bottomMargin = m31943i(this.f27290v);
            addView(attachmentViewM31946l, layoutParams);
            if (!this.f27282n) {
                status = attachmentViewM31946l.getStatus();
            }
            attachmentViewM31946l.setStatus(status);
            attachmentViewM31946l.setStyle(0);
            if (attachment.getAtt_voice() != null) {
                attachment.getAtt_voice().setSourceId(this.f27284p);
            }
            attachmentViewM31946l.setAttachment(attachment);
            attachmentViewM31946l.mo31886h();
            C37916l.m156016d().mo156042h(attachmentViewM31946l);
            if (this.f27279k != null) {
                attachmentViewM31946l.setOnClickListener(this.f27271c);
            }
            if (this.f27280l != null) {
                attachmentViewM31946l.setOnLongClickListener(this.f27272d);
            }
            attachmentViewM31946l.setOnAddCommonUseListener(this.f27269a);
            this.f27276h.add(attachmentViewM31946l);
        }
        m31942h();
        Iterator<AttachmentView> it = this.f27277i.iterator();
        while (it.hasNext()) {
            it.next().mo31894f();
        }
    }
}
