package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.player.InterfaceC20656e;
import com.chaoxing.reminder.C23932R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import md.AbstractC37734d;
import p1063wv.C41243d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateVideoNoteFragment extends CreateNoteEditorFragment {

    /* renamed from: N1 */
    public View f63556N1;

    /* renamed from: O1 */
    public TextView f63557O1;

    /* renamed from: P1 */
    public TextView f63558P1;

    /* renamed from: Q1 */
    public View f63559Q1;

    /* renamed from: R1 */
    public TextView f63560R1;

    /* renamed from: S1 */
    public InterfaceC20656e f63561S1;

    /* renamed from: T1 */
    public ViewOnClickListenerC18493b0 f63562T1;

    /* renamed from: U1 */
    public Attachment f63563U1;

    /* renamed from: V1 */
    public List<Long> f63564V1 = new ArrayList();

    /* renamed from: W1 */
    public String f63565W1 = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteFragment$a */
    public class C17697a extends AbstractC37734d {
        public C17697a() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    long[] jArr = (long[]) C41243d.m166798a().m107935r(result, long[].class);
                    C6335d.m22919d().mo22909i("CreateVideoNoteFragment", "--------onAfterSetData--------");
                    CreateVideoNoteFragment.this.f63564V1.clear();
                    if (jArr != null && jArr.length > 0) {
                        for (long j11 : jArr) {
                            CreateVideoNoteFragment.this.f63564V1.add(Long.valueOf(j11));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteFragment$b */
    public class C17698b implements InterfaceC40499d<AlbumItem> {
        public C17698b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AlbumItem albumItem) {
            if (CreateVideoNoteFragment.this.f63137j == null || albumItem == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(albumItem);
            CreateVideoNoteFragment.this.f63137j.m29511Ob(arrayList, false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteFragment$c */
    public class C17699c implements InterfaceC40498c<AlbumItem> {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f63568a;

        public C17699c(final Bitmap val$bitmap) {
            this.f63568a = val$bitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AlbumItem m69083a() {
            AlbumItem albumItem;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f63568a != null) {
                String strM4697f = C3030c.m4697f(UUID.randomUUID().toString());
                if (C26119y.m106933l0(this.f63568a, strM4697f, Bitmap.CompressFormat.JPEG, 80)) {
                    albumItem = new AlbumItem();
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    albumItem.setMediaPath(strM4697f);
                    albumItem.setUploadOriginal(false);
                } else {
                    albumItem = null;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItem;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ AlbumItem doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlbumItem albumItemM69083a = m69083a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItemM69083a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteFragment$d */
    public class C17700d implements ViewOnClickListenerC18493b0.a {
        public C17700d() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateVideoNoteFragment.this.m68674Lc(null);
            CreateVideoNoteFragment.this.mo68477Ob();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            C17335g.m67238p(CreateVideoNoteFragment.this.f26984e).m67247J(CreateVideoNoteFragment.this.f63139k.getCid());
            CreateVideoNoteFragment.this.f26984e.finish();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Gc */
    public void mo68474Gc(Note note, boolean sync, boolean isAutoSave) {
        if (this.f63563U1 == null) {
            return;
        }
        ArrayList<Attachment> attachment = note.getAttachment();
        if (attachment == null) {
            attachment = new ArrayList<>();
        }
        this.f63563U1.setCid(this.f63565W1);
        attachment.add(this.f63563U1);
        note.setAttachment(attachment);
        super.mo68474Gc(note, sync, isAutoSave);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Zb */
    public void mo68478Zb(EditorData editorData, boolean isRecoding) {
        if (this.f63562T1 == null) {
            ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f26984e);
            this.f63562T1 = viewOnClickListenerC18493b0;
            viewOnClickListenerC18493b0.m72532h("是否保存学习笔记？");
            this.f63562T1.m72528d(this.f26984e.getString(C8207R.string.note_Save));
            this.f63562T1.m72526b(-50384);
        }
        this.f63562T1.m72527c(new C17700d());
        this.f63562T1.showAtLocation(this.f26984e.getWindow().getDecorView(), 80, 0, 0);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: dd */
    public void mo68684dd(int time, String cid, String attachmentStr) {
        InterfaceC20656e interfaceC20656e = this.f63561S1;
        if (interfaceC20656e != null) {
            interfaceC20656e.mo69069d(time, cid);
        }
    }

    /* renamed from: id */
    public void m69079id(String cid, long playingTime) {
        CommonHtmlEditorFragment commonHtmlEditorFragment;
        List<Long> list = this.f63564V1;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f63564V1.size(); i11++) {
            if (playingTime == this.f63564V1.get(i11).longValue() && (commonHtmlEditorFragment = this.f63137j) != null) {
                commonHtmlEditorFragment.m29459Ad(cid, i11);
            }
        }
    }

    /* renamed from: jd */
    public void m69080jd(Attachment attachment) {
        this.f63563U1 = attachment;
        if (attachment != null) {
            this.f63565W1 = attachment.getCid();
        }
    }

    /* renamed from: kd */
    public void m69081kd(InterfaceC20656e callback) {
        this.f63561S1 = callback;
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: nc */
    public void mo68490nc() {
        if (this.f63563U1 == null || C26117w.m106867s(this.f63565W1)) {
            return;
        }
        this.f63137j.m29477Fc(this.f63565W1, new C17697a());
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: pc */
    public void mo68492pc(EditorData editorData, boolean isRecoding) {
        InterfaceC20656e interfaceC20656e;
        if (this.f63563U1 == null && (interfaceC20656e = this.f63561S1) != null) {
            Attachment attachmentMo69070e = interfaceC20656e.mo69070e();
            this.f63563U1 = attachmentMo69070e;
            if (attachmentMo69070e == null) {
                return;
            }
        }
        super.mo68492pc(editorData, isRecoding);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: qc */
    public boolean mo68493qc() {
        if (this.f63561S1 != null) {
            return !r0.mo69068c();
        }
        return true;
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Mb */
    public void mo68475Mb(boolean isChange) {
        if (!isAdded()) {
            return;
        }
        super.mo68475Mb(isChange);
        if (isChange) {
            this.f63560R1.setTextColor(getResources().getColor(C23932R.color.chaoxingBlue));
            this.f63560R1.setBackgroundResource(C8207R.drawable.bg_btn_video_save_0099ff);
            this.f63559Q1.setClickable(true);
        } else {
            this.f63560R1.setTextColor(getResources().getColor(C8207R.color.color_550099ff));
            this.f63560R1.setBackgroundResource(C8207R.drawable.bg_btn_video_save_80bfff);
            this.f63559Q1.setClickable(false);
        }
    }

    /* renamed from: hd */
    public void m69078hd(Bitmap bitmap) {
        C40496a.m164886b().mo31222a(new C17699c(bitmap)).mo31204a(this, new C17698b());
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: jc */
    public void mo68485jc(View view) {
        super.mo68485jc(view);
        this.f63556N1 = view.findViewById(C8207R.id.ll_video_header);
        this.f63557O1 = (TextView) view.findViewById(C8207R.id.tv_tick);
        this.f63558P1 = (TextView) view.findViewById(C8207R.id.tv_capture);
        this.f63559Q1 = view.findViewById(C8207R.id.rl_save);
        this.f63560R1 = (TextView) view.findViewById(C8207R.id.tv_save);
        this.f63557O1.setOnClickListener(this);
        this.f63558P1.setOnClickListener(this);
        this.f63559Q1.setOnClickListener(this);
        this.f63115V0.setVisibility(8);
        C16969g.m65746l().m65778y(null);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC20656e interfaceC20656e;
        NBSActionInstrumentation.onClickEventEnter(v11);
        super.onClick(v11);
        if (v11 == this.f63559Q1) {
            mo68477Ob();
        } else if (v11 == this.f63558P1) {
            InterfaceC20656e interfaceC20656e2 = this.f63561S1;
            if (interfaceC20656e2 != null) {
                interfaceC20656e2.mo69071f();
            }
        } else if (v11 == this.f63557O1 && (interfaceC20656e = this.f63561S1) != null) {
            long jMo69067a = interfaceC20656e.mo69067a() / 1000;
            if (C26117w.m106867s(this.f63565W1)) {
                this.f63565W1 = UUID.randomUUID().toString();
            }
            int i11 = 0;
            if (this.f63564V1.isEmpty()) {
                this.f63564V1.add(Long.valueOf(jMo69067a));
                CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
                if (commonHtmlEditorFragment != null) {
                    commonHtmlEditorFragment.m29482Ge(this.f63565W1, jMo69067a, 0);
                }
            } else {
                int i12 = 0;
                while (i12 < this.f63564V1.size()) {
                    long jLongValue = this.f63564V1.get(i12).longValue();
                    if (jMo69067a == jLongValue) {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                    if (jMo69067a > jLongValue) {
                        i12++;
                        if (i12 < this.f63564V1.size()) {
                            if (jMo69067a < this.f63564V1.get(i12).longValue()) {
                                this.f63564V1.add(i12, Long.valueOf(jMo69067a));
                            }
                        } else {
                            this.f63564V1.add(Long.valueOf(jMo69067a));
                        }
                    } else {
                        this.f63564V1.add(i12, Long.valueOf(jMo69067a));
                    }
                    i11 = i12;
                    break;
                }
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = this.f63137j;
                if (commonHtmlEditorFragment2 != null) {
                    commonHtmlEditorFragment2.m29482Ge(this.f63565W1, jMo69067a, i11);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_create_video_note_editor, (ViewGroup) null);
        mo68485jc(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
