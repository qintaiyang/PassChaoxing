package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.UUID;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNote4VideoFragment extends CreateNoteEditorFragment {

    /* renamed from: O1 */
    public static final String f63060O1 = "CreateNote4VideoFragment";

    /* renamed from: N1 */
    public InterfaceC17551d f63061N1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNote4VideoFragment$a */
    public class ViewOnClickListenerC17548a implements View.OnClickListener {
        public ViewOnClickListenerC17548a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CreateNote4VideoFragment.this.getActivity() instanceof CoursePlayerWithNoteActivity) {
                ((CoursePlayerWithNoteActivity) CreateNote4VideoFragment.this.getActivity()).m81164F5();
            } else if (CreateNote4VideoFragment.this.getActivity() instanceof LesssonOnlineActivitySw) {
                CreateNote4VideoFragment.this.m68481fd();
            } else {
                CreateNote4VideoFragment.this.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNote4VideoFragment$b */
    public class C17549b implements InterfaceC40499d<AlbumItem> {
        public C17549b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AlbumItem albumItem) {
            if (CreateNote4VideoFragment.this.f63137j == null || albumItem == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(albumItem);
            CreateNote4VideoFragment.this.f63137j.m29511Ob(arrayList, false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNote4VideoFragment$c */
    public class C17550c implements InterfaceC40498c<AlbumItem> {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f63064a;

        public C17550c(final Bitmap val$bitmap) {
            this.f63064a = val$bitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AlbumItem m68495a() {
            AlbumItem albumItem;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f63064a != null) {
                String strM4697f = C3030c.m4697f(UUID.randomUUID().toString());
                if (C26119y.m106933l0(this.f63064a, strM4697f, Bitmap.CompressFormat.JPEG, 80)) {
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
            AlbumItem albumItemM68495a = m68495a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItemM68495a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNote4VideoFragment$d */
    public interface InterfaceC17551d {
        /* renamed from: F0 */
        void mo68496F0();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: qc */
    public boolean mo68493qc() {
        return true;
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7761p2
    /* renamed from: F0 */
    public void mo29712F0() {
        InterfaceC17551d interfaceC17551d = this.f63061N1;
        if (interfaceC17551d != null) {
            interfaceC17551d.mo68496F0();
        }
    }

    /* renamed from: ed */
    public void m68479ed(Uri uri) {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29507Nb(uri, false);
        }
    }

    /* renamed from: fd */
    public void m68481fd() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        if (this.f63150p1) {
            CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
            if (commonHtmlEditorFragment != null) {
                commonHtmlEditorFragment.m29552Xd(0);
                return;
            }
            return;
        }
        this.f63133g1 = true;
        CommonHtmlEditorFragment commonHtmlEditorFragment2 = this.f63137j;
        if (commonHtmlEditorFragment2 != null) {
            commonHtmlEditorFragment2.m29552Xd(4);
        }
    }

    /* renamed from: hd */
    public void m68483hd() {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29535Td();
        }
    }

    /* renamed from: id */
    public void m68484id(CommonHtmlEditorFragment.InterfaceC7753n2 listener) {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29619od(listener);
        }
    }

    /* renamed from: jd */
    public void m68486jd(Attachment attachment, long curTime) {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29651vd(attachment, curTime / 1000);
        }
    }

    /* renamed from: ld */
    public void m68488ld() {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29552Xd(0);
        }
    }

    /* renamed from: md */
    public void m68489md(InterfaceC17551d onVideoPlayerMarkListener) {
        this.f63061N1 = onVideoPlayerMarkListener;
    }

    /* renamed from: nd */
    public void m68491nd() {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29652ve();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment == null) {
            return true;
        }
        commonHtmlEditorFragment.m29552Xd(0);
        return true;
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Gc */
    public void mo68474Gc(Note note, boolean sync, boolean isAutoSave) {
        super.mo68474Gc(note, sync, isAutoSave);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Mb */
    public void mo68475Mb(boolean isChange) {
        if (!isAdded()) {
            return;
        }
        super.mo68475Mb(isChange);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Nc */
    public void mo68476Nc() {
        super.mo68476Nc();
        this.f63121Y0.setText(getString(C8207R.string.create_group_complete));
        this.f63121Y0.setTextColor(this.f63112T);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Ob */
    public void mo68477Ob() {
        C6335d.m22919d().m23008u().mo22909i(f63060O1, "clickSaveButton...");
        super.mo68477Ob();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: Zb */
    public void mo68478Zb(EditorData editorData, boolean isRecoding) {
        super.mo68478Zb(editorData, isRecoding);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: fc */
    public void mo68480fc() {
        super.mo68480fc();
        if (this.f63159u) {
            this.f63151q = null;
        }
    }

    /* renamed from: gd */
    public void m68482gd(Bitmap bitmap) {
        C40496a.m164886b().mo31222a(new C17550c(bitmap)).mo31204a(this, new C17549b());
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: jc */
    public void mo68485jc(View view) {
        FrameLayout.LayoutParams layoutParams;
        super.mo68485jc(view);
        this.f63115V0.getLeftActionLayoutParent().setVisibility(8);
        LinearLayout titleLayout = this.f63115V0.getTitleLayout();
        if (titleLayout != null && (layoutParams = (FrameLayout.LayoutParams) titleLayout.getLayoutParams()) != null) {
            layoutParams.gravity = 16;
            layoutParams.width = -2;
            this.f63115V0.getTitleLayout().setLayoutParams(layoutParams);
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f63123Z0.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.leftMargin = (int) C6514d.m23592a(getContext(), 5.0f);
            layoutParams2.gravity = 19;
            layoutParams2.width = -2;
            this.f63123Z0.setLayoutParams(layoutParams2);
        }
        this.f63119X0.setText(C8207R.string.common_exit);
        this.f63119X0.setTextSize(2, 14.0f);
        this.f63119X0.setVisibility(0);
        this.f63119X0.setOnClickListener(new ViewOnClickListenerC17548a());
        C16969g.m65746l().m65778y(null);
    }

    /* renamed from: kd */
    public void m68487kd() {
        mo68477Ob();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof CoursePlayerWithNoteActivity) {
            this.f63119X0.setText(C8207R.string.common_exit);
        } else if (getActivity() instanceof LesssonOnlineActivitySw) {
            this.f63119X0.setText(C8207R.string.convert_to_text_hide);
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        super.onClick(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_create_note_editor, (ViewGroup) null);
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

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: pc */
    public void mo68492pc(EditorData editorData, boolean isRecoding) {
        super.mo68492pc(editorData, isRecoding);
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment
    /* renamed from: nc */
    public void mo68490nc() {
    }
}
