package com.chaoxing.mobile.forward;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.chat.p217ui.SelectChatFragment;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.forward.C13451o;
import com.chaoxing.mobile.forward.ViewOnClickListenerC13453q;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.AlbumActivity;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p578fh.C33065c;
import p716kf.C35305a;
import p899qv.C39327a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ForwardEditorActivity extends SwipeBackActivity2 implements View.OnClickListener {

    /* renamed from: C0 */
    public static final int f45926C0 = 2;

    /* renamed from: J */
    public static final int f45927J = 9;

    /* renamed from: K */
    public static final String f45928K = "voice";

    /* renamed from: L */
    public static final int f45929L = 61472;

    /* renamed from: M */
    public static final int f45930M = 61473;

    /* renamed from: N */
    public static final int f45931N = 61474;

    /* renamed from: O */
    public static final int f45932O = 61475;

    /* renamed from: P */
    public static final int f45933P = 61476;

    /* renamed from: Q */
    public static final int f45934Q = 61477;

    /* renamed from: R */
    public static final int f45935R = 61478;

    /* renamed from: S */
    public static final int f45936S = 61479;

    /* renamed from: T */
    public static final int f45937T = 61480;

    /* renamed from: U */
    public static final int f45938U = 61488;

    /* renamed from: V */
    public static final int f45939V = 61489;

    /* renamed from: W */
    public static final int f45940W = 61490;

    /* renamed from: X */
    public static final int f45941X = 61491;

    /* renamed from: Y */
    public static final int f45942Y = 61492;

    /* renamed from: Z */
    public static final int f45943Z = 61493;

    /* renamed from: a0 */
    public static final int f45944a0 = 61494;

    /* renamed from: b0 */
    public static final int f45945b0 = 0;

    /* renamed from: c0 */
    public static final int f45946c0 = 1;

    /* renamed from: A */
    public View f45947A;

    /* renamed from: B */
    public AttachmentViewLayout f45948B;

    /* renamed from: C */
    public ImageView f45949C;

    /* renamed from: D */
    public ImageView f45950D;

    /* renamed from: E */
    public View f45951E;

    /* renamed from: F */
    public String f45952F;

    /* renamed from: g */
    public View f45959g;

    /* renamed from: h */
    public Button f45960h;

    /* renamed from: i */
    public TextView f45961i;

    /* renamed from: j */
    public Button f45962j;

    /* renamed from: k */
    public EditText f45963k;

    /* renamed from: l */
    public EditText f45964l;

    /* renamed from: m */
    public View f45965m;

    /* renamed from: n */
    public TopicGridView f45966n;

    /* renamed from: o */
    public View f45967o;

    /* renamed from: p */
    public ImageButton f45968p;

    /* renamed from: t */
    public File f45972t;

    /* renamed from: u */
    public InterfaceC13380s f45973u;

    /* renamed from: v */
    public ImageView f45974v;

    /* renamed from: w */
    public C17300b f45975w;

    /* renamed from: y */
    public FrameLayout f45977y;

    /* renamed from: z */
    public View f45978z;

    /* renamed from: d */
    public boolean f45956d = false;

    /* renamed from: e */
    public boolean f45957e = false;

    /* renamed from: f */
    public boolean f45958f = false;

    /* renamed from: q */
    public ViewOnClickListenerC13453q f45969q = new ViewOnClickListenerC13453q();

    /* renamed from: r */
    public List<Attachment> f45970r = new ArrayList();

    /* renamed from: s */
    public ArrayList<AlbumItem> f45971s = new ArrayList<>();

    /* renamed from: x */
    public Handler f45976x = new Handler();

    /* renamed from: G */
    public RecordVoiceFragment.InterfaceC23926j f45953G = new C13379r();

    /* renamed from: H */
    public C21592x.a f45954H = new C13364c();

    /* renamed from: I */
    public C14123t.a f45955I = new C13365d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AttachmentLiveLoaderCallBack implements LoaderManager.LoaderCallbacks<Result> {
        public AttachmentLiveLoaderCallBack() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) throws Resources.NotFoundException {
            ForwardEditorActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            ForwardEditorActivity.this.m51513G6(loader.getId(), result);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(ForwardEditorActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$a */
    public class C13362a implements C22784o.j {
        public C13362a() {
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: x */
        public void mo46807x(Attachment attachment) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            ForwardEditorActivity.this.m51521S6(ForwardEditorActivity.this.m51516L6(arrayList));
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: a */
        public void mo46806a(String errorMsg) {
            if (!TextUtils.isEmpty(errorMsg)) {
                C6518a.m23606k(ForwardEditorActivity.this, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$b */
    public class C13363b implements C17300b.b<Attachment> {
        public C13363b() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$c */
    public class C13364c implements C21592x.a {
        public C13364c() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            Iterator<Resource> it = listSelected.iterator();
            while (it.hasNext()) {
                Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
                if (attachmentM51860u != null) {
                    arrayList.add(attachmentM51860u);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            ForwardEditorActivity.this.m51521S6(ForwardEditorActivity.this.m51516L6(arrayList));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$d */
    public class C13365d implements C14123t.a {
        public C13365d() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ForwardEditorActivity.this.m51521S6(ForwardEditorActivity.this.m51516L6(ForwardEditorActivity.this.m51555t6(arrayList)));
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) throws Resources.NotFoundException {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ForwardEditorActivity.this.m51521S6(ForwardEditorActivity.this.m51516L6(ForwardEditorActivity.this.m51555t6(arrayList)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$e */
    public class C13366e implements C16753a.c {
        public C13366e() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ForwardEditorActivity.this.m51536g6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$f */
    public class C13367f implements C40279a.h {
        public C13367f() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                ForwardEditorActivity.this.m51476N6();
            } else if (C26117w.m106852d(item, ForwardEditorActivity.this.getResources().getString(C8207R.string.pc_file))) {
                ForwardEditorActivity.this.m51510D6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$g */
    public class C13368g implements Observer<List<Object>> {
        public C13368g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) throws Resources.NotFoundException {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(C10355f0.m39482h((CloudDiskFile1) obj));
                    } else if (obj instanceof Resource) {
                        arrayList.add(C13449m.m51860u((Resource) obj, AccountManager.m97946E().m97969F()));
                    }
                }
                ForwardEditorActivity.this.m51521S6(ForwardEditorActivity.this.m51516L6(arrayList));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$h */
    public class C13369h extends C2815a<ArrayList<Attachment>> {
        public C13369h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$i */
    public class ViewOnClickListenerC13370i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f45988a;

        /* renamed from: b */
        public final /* synthetic */ int f45989b;

        public ViewOnClickListenerC13370i(final PopupWindow val$pw, final int val$position) {
            this.f45988a = val$pw;
            this.f45989b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f45988a.dismiss();
            ForwardEditorActivity.this.f45971s.remove(this.f45989b);
            ForwardEditorActivity.this.m51522T6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$j */
    public class C13371j implements C13451o.c {
        public C13371j() {
        }

        @Override // com.chaoxing.mobile.forward.C13451o.c
        /* renamed from: a */
        public void mo51569a(int position) {
            ForwardEditorActivity.this.f45971s.remove(position);
            ForwardEditorActivity.this.m51522T6();
        }

        @Override // com.chaoxing.mobile.forward.C13451o.c
        /* renamed from: b */
        public void mo51570b(int position) {
            ForwardEditorActivity forwardEditorActivity = ForwardEditorActivity.this;
            C26119y.m106911a0(forwardEditorActivity, forwardEditorActivity.f45964l);
            ForwardEditorActivity forwardEditorActivity2 = ForwardEditorActivity.this;
            forwardEditorActivity2.m51519Q6(forwardEditorActivity2.f45971s, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$k */
    public class C13372k implements ViewOnClickListenerC13453q.e {
        public C13372k() {
        }

        @Override // com.chaoxing.mobile.forward.ViewOnClickListenerC13453q.e
        /* renamed from: a */
        public void mo51571a() {
            ForwardEditorActivity.this.f45968p.setImageResource(C8207R.drawable.note_panel_open);
            ForwardEditorActivity.this.m51528Z6(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$l */
    public class DialogInterfaceOnClickListenerC13373l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f45993a;

        public DialogInterfaceOnClickListenerC13373l(final boolean val$isSubmit) {
            this.f45993a = val$isSubmit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23913a.m97464F0();
            if (this.f45993a) {
                if (ForwardEditorActivity.this.f45973u != null) {
                    ForwardEditorActivity.this.f45973u.mo51572U2();
                    return;
                }
                return;
            }
            ForwardEditorActivity.this.m51517M6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$m */
    public class DialogInterfaceOnClickListenerC13374m implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13374m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws Resources.NotFoundException {
            C23913a.m97464F0();
            ForwardEditorActivity.this.m51552r6();
            ForwardEditorActivity.this.m51549o7(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$n */
    public class C13375n implements AttachmentViewLayout.InterfaceC8394i {
        public C13375n() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8394i
        /* renamed from: a */
        public void mo31955a(Attachment attachment) {
            Iterator it = ForwardEditorActivity.this.f45970r.iterator();
            while (it.hasNext()) {
                if (((Attachment) it.next()).compareTo(attachment)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$o */
    public class C13376o implements ViewOnClickListenerC13453q.d {
        public C13376o() {
        }

        @Override // com.chaoxing.mobile.forward.ViewOnClickListenerC13453q.d
        /* renamed from: a */
        public void mo27064a(String item) throws Resources.NotFoundException {
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_picture))) {
                ForwardEditorActivity.this.m51523U6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_take_pic))) {
                ForwardEditorActivity.this.m51561x7();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_note))) {
                ForwardEditorActivity.this.m51524V6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_my))) {
                ForwardEditorActivity.this.m51525W6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_yun_pan))) {
                ForwardEditorActivity.this.m51511E6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_qa))) {
                ForwardEditorActivity.this.m51539i6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_red_packet))) {
                ForwardEditorActivity.this.mo51541j6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_live))) {
                ForwardEditorActivity.this.m51547n6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_sign_in))) {
                ForwardEditorActivity.this.mo51543k6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_examination))) {
                ForwardEditorActivity.this.mo51529b6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_chat_group))) {
                ForwardEditorActivity.this.m51532d6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_grouplist))) {
                ForwardEditorActivity.this.m51530c6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_remind))) {
                ForwardEditorActivity.this.m51550p6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_voice))) {
                ForwardEditorActivity.this.m51549o7(2);
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_video))) {
                ForwardEditorActivity.this.m51496q6();
                return;
            }
            if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_local_file))) {
                ForwardEditorActivity.this.m51548o6();
            } else if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_location))) {
                ForwardEditorActivity.this.m51526X6();
            } else if (C26117w.m106852d(item, ForwardEditorActivity.this.getString(C8207R.string.attach_linker))) {
                ForwardEditorActivity.this.m51558v7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$p */
    public class RunnableC13377p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13377p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ForwardEditorActivity.this.f45969q.m51871c();
            ForwardEditorActivity.this.f45977y.setVisibility(8);
            ForwardEditorActivity.this.f45968p.setImageResource(C8207R.drawable.note_panel_open);
            ForwardEditorActivity.this.m51528Z6(0);
            ForwardEditorActivity.this.m51546m7(8);
            if (ForwardEditorActivity.this.f45957e) {
                ForwardEditorActivity.this.f45951E.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$q */
    public class RunnableC13378q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13378q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ForwardEditorActivity.this.f45969q.m51872d() && ForwardEditorActivity.this.f45977y.getVisibility() != 0) {
                ForwardEditorActivity.this.f45968p.setImageResource(C8207R.drawable.note_panel_open);
            } else {
                ForwardEditorActivity.this.f45968p.setImageResource(C8207R.drawable.note_panel_close);
                ForwardEditorActivity.this.m51528Z6(8);
            }
            ForwardEditorActivity.this.f45951E.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$r */
    public class C13379r implements RecordVoiceFragment.InterfaceC23926j {
        public C13379r() {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: B */
        public void mo29747B() {
            ForwardEditorActivity.this.f45956d = true;
            ForwardEditorActivity.this.f45957e = false;
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: C */
        public void mo29749C() {
            ForwardEditorActivity.this.f45978z.setVisibility(0);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: G0 */
        public void mo29756G0() {
            ForwardEditorActivity.this.m51546m7(0);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: Y */
        public void mo29777Y() throws Resources.NotFoundException {
            Fragment fragmentFindFragmentByTag = ForwardEditorActivity.this.getSupportFragmentManager().findFragmentByTag("voice");
            if (fragmentFindFragmentByTag != null) {
                ForwardEditorActivity.this.getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            ForwardEditorActivity.this.f45956d = false;
            ForwardEditorActivity.this.f45957e = false;
            ForwardEditorActivity.this.f45978z.setVisibility(8);
            ForwardEditorActivity.this.m51549o7(1);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: j1 */
        public void mo29785j1() throws Resources.NotFoundException {
            Fragment fragmentFindFragmentByTag = ForwardEditorActivity.this.getSupportFragmentManager().findFragmentByTag("voice");
            if (fragmentFindFragmentByTag != null) {
                ForwardEditorActivity.this.getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
            }
            ForwardEditorActivity.this.f45956d = false;
            ForwardEditorActivity.this.m51549o7(1);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: v */
        public void mo29800v() {
            ForwardEditorActivity.this.f45956d = false;
            ForwardEditorActivity.this.f45978z.setVisibility(8);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: w2 */
        public void mo29803w2() {
            ForwardEditorActivity.this.f45957e = true;
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: x */
        public void mo29805x(Attachment attachment) throws Resources.NotFoundException {
            Fragment fragmentFindFragmentByTag = ForwardEditorActivity.this.getSupportFragmentManager().findFragmentByTag("voice");
            if (fragmentFindFragmentByTag != null) {
                ForwardEditorActivity.this.getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
            }
            ForwardEditorActivity.this.f45956d = false;
            ForwardEditorActivity.this.f45957e = false;
            ForwardEditorActivity.this.f45978z.setVisibility(8);
            ForwardEditorActivity.this.m51545m6(attachment);
            ForwardEditorActivity.this.m51549o7(1);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: Q1 */
        public void mo29772Q1(boolean remove) {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: A */
        public void mo29745A() {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: S0 */
        public void mo29775S0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardEditorActivity$s */
    public interface InterfaceC13380s {
        /* renamed from: U2 */
        void mo51572U2();
    }

    /* renamed from: b6 */
    public abstract void mo51529b6();

    /* renamed from: c7 */
    public abstract void mo51531c7(Button btnRight);

    /* renamed from: f7 */
    public abstract void mo51535f7(EditText etContent);

    /* renamed from: g7 */
    public abstract void mo51537g7(TextView tvTitle);

    /* renamed from: h7 */
    public abstract void mo51538h7(EditText etTitle);

    /* renamed from: j6 */
    public abstract void mo51541j6();

    /* renamed from: k6 */
    public abstract void mo51543k6();

    /* renamed from: v6 */
    public abstract LinkedHashMap<String, Integer> mo51557v6();

    /* renamed from: y6 */
    public abstract List<Attachment> mo51562y6();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N6 */
    public void m51476N6() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, f45941X);
    }

    /* renamed from: u6 */
    private List<String> m51500u6() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: y7 */
    private void m51505y7(Uri uri) throws IllegalArgumentException {
        C22784o.m91425z(this, uri, new C13362a(), this.f45961i);
    }

    /* renamed from: A6 */
    public HashMap<String, String> m51507A6() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CameraActivity.f86722A, 0);
            linkedHashMap.put("data", jSONObject.toString());
            return linkedHashMap;
        } catch (Exception e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    /* renamed from: B6 */
    public String m51508B6() {
        return this.f45964l.getText().toString().trim();
    }

    /* renamed from: C6 */
    public String m51509C6() {
        return this.f45963k.getText().toString().trim();
    }

    /* renamed from: D6 */
    public final void m51510D6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: E6 */
    public final void m51511E6() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        cloudSelectRules.setResourceFolderSelectable(true);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C13368g());
    }

    /* renamed from: F6 */
    public final void m51512F6(Result result) throws Resources.NotFoundException {
        if (result != null) {
            String rawData = result.getRawData();
            if (C26117w.m106865q(rawData)) {
                C6518a.m23606k(this, result.getMessage()).m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                m51521S6(m51516L6((ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new C13369h().m2969g())));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: H6 */
    public void m51514H6() {
        this.f45965m.setVisibility(8);
    }

    /* renamed from: K6 */
    public void m51515K6() {
        this.f45947A.setVisibility(8);
    }

    /* renamed from: L6 */
    public final List<Attachment> m51516L6(List<Attachment> attachments) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f45970r);
        for (Attachment attachment : attachments) {
            Iterator it = arrayList.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (attachment.compareTo((Attachment) it.next())) {
                    z11 = true;
                }
            }
            if (!z11) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* renamed from: P6 */
    public final void m51518P6(View parentView, final int position) {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(getString(C25727R.string.common_delete));
        button.setOnClickListener(new ViewOnClickListenerC13370i(popupWindow, position));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        popupWindow.showAsDropDown(parentView, parentView.getWidth() > measuredWidth ? (parentView.getWidth() - measuredWidth) / 2 : 0, (-viewInflate.getMeasuredHeight()) - parentView.getHeight());
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: Q6 */
    public final void m51519Q6(List<AlbumItem> images, int position) {
        Intent intent = new Intent();
        intent.setClass(this, AlbumGalleryActivity.class);
        intent.putExtra(C41240a.f149751n, (Serializable) images);
        intent.putExtra("position", position);
        startActivityForResult(intent, f45929L);
    }

    /* renamed from: R6 */
    public final void m51520R6() throws Resources.NotFoundException {
        if (this.f45970r.isEmpty()) {
            this.f45948B.setVisibility(8);
            return;
        }
        this.f45948B.setShowTailView(false);
        this.f45948B.setEditMode(true);
        this.f45948B.setAttachmentList(this.f45970r);
        this.f45948B.setVisibility(0);
        this.f45948B.setOnItemRemovedListener(new C13375n());
    }

    /* renamed from: S6 */
    public final void m51521S6(List<Attachment> attachmentList) throws Resources.NotFoundException {
        this.f45970r.clear();
        this.f45970r.addAll(attachmentList);
        m51520R6();
    }

    /* renamed from: T6 */
    public final void m51522T6() {
        this.f45966n.m61871d();
        if (this.f45971s.isEmpty()) {
            this.f45966n.setVisibility(8);
        } else {
            this.f45966n.setVisibility(0);
        }
    }

    /* renamed from: U6 */
    public final void m51523U6() {
        Intent intent = new Intent();
        intent.setClass(this, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, this.f45971s);
        intent.putExtra(C41240a.f149738a, 1);
        intent.putExtra("imgMaxSize", 9);
        startActivityForResult(intent, f45929L);
    }

    /* renamed from: V6 */
    public final void m51524V6() {
        Intent intent = new Intent(this, (Class<?>) NoteListResultFragment.class);
        intent.putExtra("choiceModel", true);
        startFragmentForResult(intent, 61474);
    }

    /* renamed from: W6 */
    public final void m51525W6() {
        Intent intentM84913ra = ResourceSelectorFragment.m84913ra(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal());
        if (intentM84913ra != null) {
            startActivityForResult(intentM84913ra, 61475);
        }
        C21592x.m85366d().m85374i(this.f45954H);
    }

    /* renamed from: X6 */
    public final void m51526X6() {
        startActivityForResult(new Intent(this, (Class<?>) MyLocationMapActivity.class), f45942Y);
    }

    /* renamed from: Y6 */
    public void m51527Y6(InterfaceC13380s onSubmitListener) {
        this.f45973u = onSubmitListener;
    }

    /* renamed from: Z6 */
    public final void m51528Z6(int status) {
        this.f45949C.setVisibility(status);
        this.f45950D.setVisibility(status);
    }

    /* renamed from: d6 */
    public final void m51532d6() {
        Intent intent = new Intent(this, (Class<?>) SelectChatFragment.class);
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f45970r);
        bundle.putParcelableArrayList("attachmentList", arrayList);
        intent.putExtras(bundle);
        startFragmentForResult(intent, f45937T);
    }

    /* renamed from: e6 */
    public void m51533e6(List<AlbumItem> selectedImages) {
        this.f45971s.clear();
        this.f45971s.addAll(selectedImages);
        selectedImages.clear();
        m51522T6();
    }

    /* renamed from: e7 */
    public void m51534e7(boolean enable) {
        this.f45962j.setEnabled(enable);
    }

    /* renamed from: i6 */
    public final void m51539i6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this, 6));
        webViewerParams.setPostFields(m51507A6());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f45933P);
    }

    /* renamed from: i7 */
    public void m51540i7() {
        this.f45965m.setVisibility(0);
    }

    public void initView() {
        this.f45959g = findViewById(C8207R.id.container);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f45960h = button;
        button.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f45961i = textView;
        mo51537g7(textView);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f45962j = button2;
        button2.setOnClickListener(this);
        mo51531c7(this.f45962j);
        EditText editText = (EditText) findViewById(C8207R.id.et_title);
        this.f45963k = editText;
        mo51538h7(editText);
        EditText editText2 = (EditText) findViewById(C8207R.id.et_content);
        this.f45964l = editText2;
        mo51535f7(editText2);
        this.f45965m = findViewById(C8207R.id.loading);
        this.f45966n = (TopicGridView) findViewById(C8207R.id.gv_images);
        C13451o c13451o = new C13451o(this, this.f45971s);
        this.f45966n.setAdpter(c13451o);
        c13451o.m51867b(new C13371j());
        this.f45967o = findViewById(C8207R.id.bottom_bar);
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.btn_add);
        this.f45968p = imageButton;
        imageButton.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btn_hide_key_board);
        this.f45974v = imageView;
        imageView.setOnClickListener(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(C8207R.id.fl_container);
        this.f45977y = frameLayout;
        frameLayout.setVisibility(8);
        this.f45978z = findViewById(C8207R.id.tvUploading);
        this.f45947A = findViewById(C8207R.id.loading2);
        this.f45948B = (AttachmentViewLayout) findViewById(C8207R.id.attachmentLayout);
        this.f45949C = (ImageView) findViewById(C8207R.id.iv_camera);
        this.f45950D = (ImageView) findViewById(C8207R.id.iv_voice);
        View viewFindViewById = findViewById(C8207R.id.tvImageCount);
        this.f45951E = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f45950D.setOnClickListener(this);
        this.f45949C.setOnClickListener(this);
        this.f45969q.m51874f(new C13372k());
    }

    /* renamed from: j7 */
    public void m51542j7() {
        this.f45947A.setVisibility(0);
    }

    /* renamed from: m6 */
    public final void m51545m6(Attachment attachmentVoice) throws Resources.NotFoundException {
        this.f45975w.m66988b(attachmentVoice, new C13363b());
        if (attachmentVoice == null) {
            return;
        }
        m51521S6(m51516L6(this.f45975w.m66991e()));
        this.f45975w.m66990d();
    }

    /* renamed from: m7 */
    public void m51546m7(int vis) {
        this.f45977y.setVisibility(vis);
        if (!this.f45956d || this.f45957e) {
            return;
        }
        boolean z11 = vis == 0;
        if (z11) {
            this.f45969q.m51871c();
            hideKeyboard();
            EventBus.getDefault().post(new C33065c(z11));
            this.f45958f = false;
            return;
        }
        if (this.f45958f) {
            return;
        }
        EventBus.getDefault().post(new C33065c(z11));
        this.f45958f = true;
    }

    /* renamed from: n6 */
    public final void m51547n6() {
        C16753a.m64942c(this, new C13366e());
    }

    /* renamed from: o6 */
    public final void m51548o6() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m51500u6());
        c40279a.m163576z(this.f45961i);
        c40279a.m163574x(new C13367f());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f45956d || this.f45957e) {
            m51553r7(false);
        } else {
            m51517M6();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) throws Resources.NotFoundException {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return false;
        }
        m51521S6(m51516L6(C10355f0.m39484i(arrayListM39480g)));
        return true;
    }

    /* renamed from: p7 */
    public void m51551p7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f45957e) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC13374m());
        customerDialog.show();
    }

    /* renamed from: r7 */
    public void m51553r7(final boolean isSubmit) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f45957e) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC13373l(isSubmit));
        customerDialog.show();
    }

    /* renamed from: s6 */
    public final List<Attachment> m51554s6(ArrayList<ConversationInfo> selectedItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = selectedItems.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51850k(it.next()));
        }
        return arrayList;
    }

    /* renamed from: t6 */
    public final List<Attachment> m51555t6(ArrayList<Group> selectedGroups) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = selectedGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51852m(it.next()));
        }
        return arrayList;
    }

    /* renamed from: u7 */
    public void m51556u7() {
        this.f45969q.m51871c();
        this.f45977y.setVisibility(0);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
        Bundle bundle = new Bundle();
        bundle.putString("record_uuid", this.f45952F);
        recordVoiceFragment.setArguments(bundle);
        recordVoiceFragment.m97603p9(this.f45953G);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_container, recordVoiceFragment, "voice").commitAllowingStateLoss();
    }

    /* renamed from: v7 */
    public final void m51558v7() {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), f45943Z);
    }

    /* renamed from: w6 */
    public List<Attachment> m51559w6() {
        return this.f45970r;
    }

    /* renamed from: x6 */
    public List<AlbumItem> m51560x6() {
        return this.f45971s;
    }

    /* renamed from: x7 */
    public final void m51561x7() {
        if (this.f45971s.size() >= 9) {
            C6518a.m23606k(this, "亲，您添加的图片数量已经达到限制了哦~").m23623s();
            return;
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 61473);
    }

    /* renamed from: z6 */
    public SourceInfo m51563z6(ForwardParams params, int type) {
        SourceInfo sourceInfo = new SourceInfo();
        sourceInfo.setType(type);
        int sourceType = params.getSourceType();
        sourceInfo.setSource_type(sourceType);
        sourceInfo.setAttachment(m51559w6());
        if (sourceType == 1) {
            sourceInfo.setSource_circles(params.getSourceData().getTopic().getGroup().getId());
            sourceInfo.setSource_createrId(params.getSourceData().getTopic().getCreaterId() + "");
            sourceInfo.setSource_topicId(params.getSourceData().getTopic().getId() + "");
            return sourceInfo;
        }
        if (sourceType == 7) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(params.getSourceData().getGroup().getCreaterId());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 2) {
            sourceInfo.setSource_circles(params.getSourceData().getNoteInfo().getNotebookCid());
            sourceInfo.setSource_createrId(params.getSourceData().getNoteInfo().getCreaterId());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 3 || sourceType == 4 || sourceType == 6 || sourceType == 5) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 17) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 16) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 8) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(params.getSourceData().getNoticeInfo().getCreaterPuid() + "");
            sourceInfo.setSource_topicId(params.getSourceData().getNoticeInfo().getId() + "");
            return sourceInfo;
        }
        if (sourceType == 9) {
            sourceInfo.setSource_circles(null);
            Account user = params.getSourceData().getUser();
            if (user == null) {
                user = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user.getUid());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 11) {
            sourceInfo.setSource_circles(null);
            Account user2 = params.getSourceData().getUser();
            if (user2 == null) {
                user2 = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user2.getUid());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 18) {
            sourceInfo.setSource_circles(null);
            Account user3 = params.getSourceData().getUser();
            if (user3 == null) {
                user3 = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user3.getUid());
            sourceInfo.setSource_topicId(null);
        }
        return sourceInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m51496q6() {
        C22784o.m91417q(this);
    }

    /* renamed from: G6 */
    public final void m51513G6(int id2, Result result) throws Resources.NotFoundException {
        if (id2 != 61478) {
            return;
        }
        m51512F6(result);
    }

    /* renamed from: M6 */
    public void m51517M6() {
        finish();
    }

    /* renamed from: c6 */
    public final void m51530c6() {
        C14123t.m54263b().m54276n(this.f45955I);
        C14123t.m54264f(this);
    }

    /* renamed from: g6 */
    public final void m51536g6() {
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 1));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f45933P);
    }

    public void hideKeyboard() {
        if (getCurrentFocus() != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    /* renamed from: k7 */
    public void m51544k7() throws Resources.NotFoundException {
        LinkedHashMap<String, Integer> linkedHashMapMo51557v6 = mo51557v6();
        if (linkedHashMapMo51557v6 != null && !linkedHashMapMo51557v6.isEmpty()) {
            this.f45969q.m51873e(new C13376o());
            this.f45969q.m51875g(this, this.f45959g, linkedHashMapMo51557v6);
            this.f45977y.setVisibility(8);
        }
    }

    /* renamed from: o7 */
    public void m51549o7(int panelType) throws Resources.NotFoundException {
        hideKeyboard();
        if (panelType == 1) {
            m51544k7();
            this.f45968p.setImageResource(C8207R.drawable.note_panel_open);
            m51528Z6(0);
        } else if (panelType == 2) {
            if (VoiceCallManager.m32820i0()) {
                C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
                return;
            }
            m51556u7();
            m51528Z6(8);
            this.f45968p.setImageResource(C8207R.drawable.note_panel_close);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Resources.NotFoundException, IllegalArgumentException {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        Parcelable[] parcelableArrayExtra;
        List<Attachment> parcelableArrayListExtra3;
        ArrayList<ConversationInfo> parcelableArrayListExtra4;
        Bundle bundleExtra;
        ArrayList parcelableArrayList;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61472) {
            if (resultCode == -1 && data != null) {
                List<AlbumItem> arrayList = (ArrayList) data.getSerializableExtra(C41240a.f149751n);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.f45969q.m51871c();
                m51533e6(arrayList);
                return;
            }
            return;
        }
        if (requestCode == 61473) {
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris != null && !imageUris.isEmpty()) {
                        List<AlbumItem> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(this.f45971s);
                        Iterator<Uri> it = imageUris.iterator();
                        while (it.hasNext()) {
                            String schemeSpecificPart = it.next().getSchemeSpecificPart();
                            AlbumItem albumItem = new AlbumItem();
                            albumItem.setMediaPath(schemeSpecificPart);
                            arrayList2.add(albumItem);
                        }
                        m51533e6(arrayList2);
                        this.f45972t = null;
                        this.f45969q.m51871c();
                        return;
                    }
                    return;
                }
                if (optMode == 2) {
                    m51505y7(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61474) {
            if (resultCode == -1 && data != null) {
                this.f45969q.m51871c();
                List<Attachment> arrayList3 = new ArrayList<>();
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList4 = new ArrayList();
                if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList4.addAll(selectNoteData);
                }
                if (!arrayList4.isEmpty()) {
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        Parcelable parcelable = (Parcelable) it2.next();
                        if (parcelable instanceof NoteBook) {
                            Collection<? extends Attachment> collectionM54310f = C14130c.m54310f(this, (NoteBook) parcelable);
                            if (!arrayList3.isEmpty()) {
                                arrayList3.addAll(collectionM54310f);
                            }
                        } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                            Attachment attachmentM51837a = C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F());
                            if (attachmentM51837a != null) {
                                arrayList3.add(attachmentM51837a);
                            }
                        }
                    }
                }
                if (!arrayList3.isEmpty()) {
                    m51521S6(m51516L6(arrayList3));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61476) {
            if (resultCode == -1 && data != null) {
                this.f45969q.m51871c();
                ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("attachmentList");
                List<Attachment> arrayList5 = new ArrayList<>();
                if (parcelableArrayListExtra5 != null) {
                    arrayList5.addAll(parcelableArrayListExtra5);
                    parcelableArrayListExtra5.clear();
                }
                if (!arrayList5.isEmpty()) {
                    m51521S6(m51516L6(arrayList5));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61477) {
            if (resultCode == -1 && data != null) {
                this.f45969q.m51871c();
                Attachment attachment = (Attachment) data.getParcelableExtra("attachment");
                if (attachment != null) {
                    List<Attachment> arrayList6 = new ArrayList<>();
                    arrayList6.add(attachment);
                    m51521S6(m51516L6(arrayList6));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61479) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (parcelableArrayList = bundleExtra.getParcelableArrayList("selectedCloudList")) != null) {
                m51521S6(m51516L6(C10355f0.m39484i(parcelableArrayList)));
                return;
            }
            return;
        }
        if (requestCode == 61480) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedItems")) != null) {
                m51521S6(m51516L6(m51554s6(parcelableArrayListExtra4)));
                return;
            }
            return;
        }
        if (requestCode != 61488) {
            if (requestCode == 61489) {
                if (resultCode == -1 && data != null) {
                    m51545m6((Attachment) data.getParcelableExtra("attachment"));
                    return;
                }
                return;
            }
            if (requestCode == 65332) {
                if (resultCode == -1 && data != null) {
                    m51505y7(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                    return;
                }
                return;
            }
            if (requestCode == 61490) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m51521S6(m51516L6(parcelableArrayListExtra3));
                    return;
                }
                return;
            }
            if (requestCode == 61491) {
                if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList arrayList7 = new ArrayList();
                    for (CxFile cxFile : cxFileArr) {
                        arrayList7.add(cxFile.uri());
                    }
                    UploadParams uploadParams = new UploadParams();
                    uploadParams.setDestination("/Upload-Files");
                    uploadParams.setMode(2);
                    startActivityForResult(C10363n.m39540a(this, arrayList7, uploadParams), f45944a0);
                    return;
                }
                return;
            }
            if (requestCode == 61494) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra2.isEmpty()) {
                    m51521S6(m51516L6(C10355f0.m39484i(parcelableArrayListExtra2)));
                    return;
                }
                return;
            }
            if (requestCode == 61493) {
                if (resultCode == -1 && data != null) {
                    String stringExtra2 = data.getStringExtra("title");
                    String stringExtra3 = data.getStringExtra("text");
                    String stringExtra4 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
                    String stringExtra5 = data.getStringExtra("linker_url");
                    AttLinker attLinker = new AttLinker();
                    attLinker.setTitle(stringExtra2 + "");
                    attLinker.setTextContent(stringExtra3 + "");
                    attLinker.setImgUrl(stringExtra4 + "");
                    attLinker.setUrl(stringExtra5 + "");
                    Attachment attachment2 = new Attachment();
                    attachment2.setAttachmentType(31);
                    attachment2.setAtt_linker(attLinker);
                    List<Attachment> arrayList8 = new ArrayList<>();
                    arrayList8.add(attachment2);
                    m51521S6(m51516L6(arrayList8));
                    return;
                }
                return;
            }
            if (requestCode == 61492 && resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                m51521S6(m51516L6(parcelableArrayListExtra));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            if (!this.f45956d && !this.f45957e) {
                InterfaceC13380s interfaceC13380s = this.f45973u;
                if (interfaceC13380s != null) {
                    interfaceC13380s.mo51572U2();
                }
            } else {
                m51553r7(true);
            }
        } else if (id2 == C8207R.id.btn_add) {
            C26119y.m106911a0(this, this.f45964l);
            if (!this.f45956d && !this.f45957e) {
                m51549o7(1);
            } else if (this.f45977y.getVisibility() == 0) {
                m51551p7();
            } else {
                this.f45968p.setImageResource(C8207R.drawable.note_panel_close);
                m51528Z6(8);
                m51546m7(0);
            }
        } else if (id2 == C8207R.id.btn_hide_key_board) {
            C26119y.m106911a0(this, this.f45964l);
        } else if (id2 == C8207R.id.iv_voice) {
            C26119y.m106911a0(this, this.f45964l);
            if (!this.f45956d && !this.f45957e) {
                m51549o7(2);
            } else {
                this.f45968p.setImageResource(C8207R.drawable.note_panel_close);
                m51528Z6(8);
                m51546m7(0);
            }
        } else if (id2 == C8207R.id.iv_camera) {
            m51561x7();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_forward_editor);
        this.f45952F = UUID.randomUUID().toString();
        List<Attachment> listMo51562y6 = mo51562y6();
        if (listMo51562y6 != null) {
            this.f45970r.addAll(listMo51562y6);
        }
        initView();
        this.f45975w = new C17300b(this);
        m51520R6();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardHiden() {
        super.onKeyboardHiden();
        this.f45976x.postDelayed(new RunnableC13378q(), 150L);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardShow() {
        super.onKeyboardShow();
        this.f45976x.postDelayed(new RunnableC13377p(), 150L);
    }

    /* renamed from: r6 */
    public final void m51552r6() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f45956d = false;
        this.f45957e = false;
        this.f45978z.setVisibility(8);
    }

    /* renamed from: p6 */
    public void m51550p6() {
    }
}
