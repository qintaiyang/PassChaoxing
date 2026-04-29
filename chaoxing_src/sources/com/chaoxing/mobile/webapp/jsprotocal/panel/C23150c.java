package com.chaoxing.mobile.webapp.jsprotocal.panel;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7686c;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12276j;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.AudioRecordActivity;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.VideoSelectActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel;
import com.chaoxing.mobile.webapp.PannelTopBntInfo;
import com.chaoxing.mobile.webapp.PannelTopConfig;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.RightConfig;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.jsprotocal.C23017d;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.share.QzonePublish;
import com.tencent.open.SocialConstants;
import de.C32518b;
import fj.InterfaceC33092e;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import md.AbstractC37734d;
import ne.InterfaceC37920p;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41243d;
import p1086xh.C41406a;
import p584ft.C33154n;
import p602gc.C33333c;
import p602gc.InterfaceC33332b;
import p716kf.C35305a;
import p810od.C38134a;
import p858pd.C38979a;
import p881qd.C39277c;
import p881qd.C39278d;
import p899qv.C39327a;
import p983ub.C40492a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;
import tf.C40279a;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_EDITOR_COMMON_PANNEL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23150c extends AbstractC22898a implements WebAppViewerFragment.OnKeyboardShowListener {

    /* renamed from: G */
    public static final int f85377G = 65057;

    /* renamed from: H */
    public static final int f85378H = 65058;

    /* renamed from: I */
    public static final int f85379I = 65061;

    /* renamed from: J */
    public static final int f85380J = 65062;

    /* renamed from: K */
    public static final int f85381K = 65064;

    /* renamed from: L */
    public static final int f85382L = 65065;

    /* renamed from: M */
    public static int f85383M = 65072;

    /* renamed from: N */
    public static int f85384N = 65073;

    /* renamed from: O */
    public static int f85385O = 65074;

    /* renamed from: P */
    public static final int f85386P = 65076;

    /* renamed from: Q */
    public static final int f85387Q = 65077;

    /* renamed from: R */
    public static final int f85388R = 65078;

    /* renamed from: S */
    public static final int f85389S = 65079;

    /* renamed from: T */
    public static final int f85390T = 65080;

    /* renamed from: U */
    public static final int f85391U = 65081;

    /* renamed from: V */
    public static int f85392V = 3;

    /* renamed from: W */
    public static int f85393W = 7;

    /* renamed from: A */
    public int f85394A;

    /* renamed from: B */
    public Map<String, Integer> f85395B;

    /* renamed from: C */
    public C21592x.a f85396C;

    /* renamed from: D */
    public C14123t.a f85397D;

    /* renamed from: E */
    public InterfaceC37924t f85398E;

    /* renamed from: F */
    public InterfaceC37920p f85399F;

    /* renamed from: k */
    public int f85400k;

    /* renamed from: l */
    public int f85401l;

    /* renamed from: m */
    public ArrayList<AlbumItem> f85402m;

    /* renamed from: n */
    public String f85403n;

    /* renamed from: o */
    public File f85404o;

    /* renamed from: p */
    public CommonEditorBottomOptionsPanel f85405p;

    /* renamed from: q */
    public C23017d f85406q;

    /* renamed from: r */
    public Handler f85407r;

    /* renamed from: s */
    public int f85408s;

    /* renamed from: t */
    public List<BottomTool> f85409t;

    /* renamed from: u */
    public int f85410u;

    /* renamed from: v */
    public String f85411v;

    /* renamed from: w */
    public String f85412w;

    /* renamed from: x */
    public String f85413x;

    /* renamed from: y */
    public int f85414y;

    /* renamed from: z */
    public int f85415z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$a */
    public class a implements InterfaceC33332b {
        @Override // p602gc.InterfaceC33332b
        /* renamed from: a */
        public boolean mo55420a(Activity activity, AlbumOptions albumOptions, C33333c selectedInfo) {
            return false;
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$b */
    public class b implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ BottomTool f85417a;

        public b(final BottomTool val$bottomTool) {
            this.f85417a = val$bottomTool;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, C23150c.this.f84530a.getResources().getString(C8207R.string.pupop_window_local_file))) {
                C23150c.this.m92738P1();
            } else if (C26117w.m106852d(item, C23150c.this.f84530a.getResources().getString(C8207R.string.pc_file))) {
                C23150c.this.m92794F1(this.f85417a);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$c */
    public class c implements Observer<List<Object>> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23150c.this.m92802S1(selectedCloudList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$d */
    public class d implements Observer<List<Object>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                C23150c.this.m92802S1(selectedCloudList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public e(final Attachment val$attachment) {
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8700c4 c8700c4M33018k = C8700c4.m33018k(C23150c.this.f84530a);
            Attachment attachment = this.val$attachment;
            c8700c4M33018k.m33029q(attachment, attachment.getCid(), C10883e.f36826J);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$f */
    public class f implements Observer<List<AlbumItem>> {
        public f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            C23150c.this.m92811e1(albumItems);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$g */
    public class g implements InterfaceC40499d<List<Parcelable>> {
        public g() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            for (Parcelable parcelable : list) {
                if (parcelable instanceof NoteImage) {
                    C23150c.this.m92810d1((NoteImage) parcelable);
                } else if (parcelable instanceof UploadAttachment) {
                    C23150c.this.m92808c1((UploadAttachment) parcelable);
                }
                SystemClock.sleep(50L);
            }
            C23150c.this.m92823u1(list.size() * 200);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$h */
    public class h implements InterfaceC40498c<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ List f85423a;

        public h(final List val$imgList) {
            this.f85423a = val$imgList;
        }

        /* renamed from: a */
        public List<Parcelable> m92832a() {
            UploadAttachment uploadAttachmentM92750U1;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : this.f85423a) {
                if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                    NoteImage noteImageM92747T1 = C23150c.this.m92747T1(albumItem);
                    if (noteImageM92747T1 != null) {
                        noteImageM92747T1.setUploadOriginal(true);
                        arrayList.add(noteImageM92747T1);
                    }
                } else if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() && (uploadAttachmentM92750U1 = C23150c.this.m92750U1(albumItem)) != null) {
                    arrayList.add(uploadAttachmentM92750U1);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM92832a = m92832a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM92832a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteImage val$noteImage;

        public i(final NoteImage val$noteImage) {
            this.val$noteImage = val$noteImage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23150c.this.f85395B.put(this.val$noteImage.getCode(), 0);
            C41406a.m167668o().m167683y(this.val$noteImage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM23592a = (int) C6514d.m23592a(C23150c.this.f84530a, 213.0f);
            int iM23592a2 = (int) C6514d.m23592a(C23150c.this.f84530a, 310.0f);
            int iM31660j9 = C23150c.this.f84531b.m31660j9();
            if (iM31660j9 >= iM23592a) {
                if (iM31660j9 > iM23592a2) {
                    iM23592a = iM23592a2;
                } else {
                    iM23592a = iM31660j9;
                }
            }
            C23150c.this.m92805Z1(iM23592a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$k */
    public class k extends C2815a<ArrayList<PannelTopBntInfo>> {
        public k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23150c.this.m92821s1(null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$m */
    public class m implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f85426a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$action;

            public a(final String val$action) {
                this.val$action = val$action;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23150c.this.m91916q(this.val$action);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public m(final List val$listAction) {
            this.f85426a = val$listAction;
        }

        /* renamed from: a */
        public Void m92833a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.f85426a.iterator();
            while (it.hasNext()) {
                C23150c.this.f84530a.runOnUiThread(new a((String) it.next()));
                SystemClock.sleep(50L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM92833a = m92833a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM92833a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$n */
    public class n implements InterfaceC37924t {
        public n() {
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment attachment) {
            if (attachment.getFrom() == C10883e.f36826J && attachment.getAttachment() != null && !C26117w.m106867s(attachment.getAttachment().getCid())) {
                C23150c.this.f85395B.remove(attachment.getAttachment().getCid());
                String strM92792D1 = C23150c.this.m92792D1(attachment, 0, 100, true);
                C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----onUploadError-------------json==" + strM92792D1);
                if (!C26117w.m106867s(strM92792D1)) {
                    C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92792D1);
                }
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: l0 */
        public void mo29602l0(UploadAttachment attachment, int upload, int total) {
            if (attachment.getFrom() == C10883e.f36826J && total != 0) {
                int i11 = (upload * 100) / total;
                if (attachment.getAttachment() != null && !C26117w.m106867s(attachment.getAttachment().getCid())) {
                    Integer num = (Integer) C23150c.this.f85395B.get(attachment.getAttachment().getCid());
                    if (num == null || num.intValue() != i11) {
                        C23150c.this.f85395B.put(attachment.getAttachment().getCid(), Integer.valueOf(i11));
                        String strM92792D1 = C23150c.this.m92792D1(attachment, i11, 100, false);
                        C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----onUploadProcess-------------json==" + strM92792D1);
                        if (!C26117w.m106867s(strM92792D1)) {
                            C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92792D1);
                        }
                    }
                }
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment attachment) {
            if (attachment.getFrom() == C10883e.f36826J && attachment.getAttachment() != null && !C26117w.m106867s(attachment.getAttachment().getCid())) {
                C23150c.this.f85395B.remove(attachment.getAttachment().getCid());
                UploadAttachment uploadAttachment = (UploadAttachment) C22765e0.m91329a(attachment);
                if (uploadAttachment.getAttachment().getAtt_voice() != null) {
                    uploadAttachment.getAttachment().getAtt_voice().setLocal_Path("");
                } else if (uploadAttachment.getAttachment().getAtt_video() != null) {
                    uploadAttachment.getAttachment().getAtt_video().setFile_path("");
                }
                String strM92711B1 = C23150c.this.m92711B1(uploadAttachment.getAttachment(), 1);
                C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----onUploadSuccess-------------json==" + strM92711B1);
                if (!C26117w.m106867s(strM92711B1)) {
                    C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92711B1);
                }
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: v1 */
        public void mo29650v1(UploadAttachment attachment) {
            if (attachment.getFrom() == C10883e.f36826J) {
                if (attachment.getAttachment() != null && !C26117w.m106867s(attachment.getAttachment().getCid())) {
                    C23150c.this.f85395B.put(attachment.getAttachment().getCid(), 0);
                }
                String strM92792D1 = C23150c.this.m92792D1(attachment, 0, 100, false);
                C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----onStartUpload-------------json==" + strM92792D1);
                if (!C26117w.m106867s(strM92792D1)) {
                    C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92792D1);
                }
            }
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment attachment) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$o */
    public class o implements InterfaceC37920p {
        public o() {
        }

        @Override // ne.InterfaceC37920p
        /* renamed from: D6 */
        public void mo29468D6(NoteImage noteImage, String url) {
            if (noteImage == null) {
                return;
            }
            noteImage.setImgUrl(url);
            C23150c.this.f85395B.remove(noteImage.getCode());
            String strM92791C1 = C23150c.this.m92791C1(noteImage, 1);
            C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----uploadfinish-------------json==" + strM92791C1);
            if (C26117w.m106867s(strM92791C1)) {
                return;
            }
            C40302u.m163653k(C23150c.this.f84530a).m163676y(noteImage);
            C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92791C1);
        }

        @Override // ne.InterfaceC37920p
        /* renamed from: G6 */
        public void mo29479G6(NoteImage noteImage) {
            if (noteImage == null) {
                return;
            }
            String strM92793E1 = C23150c.this.m92793E1(noteImage, 0L, 100L, true);
            C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----uploadError-------------json==" + strM92793E1);
            if (C26117w.m106867s(strM92793E1)) {
                return;
            }
            C23150c.this.f85395B.remove(noteImage.getCode());
            C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92793E1);
        }

        @Override // ne.InterfaceC37920p
        /* renamed from: P2 */
        public void mo29514P2(NoteImage noteImage, long bytes, long total) {
            if (total == 0 || noteImage == null) {
                return;
            }
            int i11 = (int) ((bytes * 100) / total);
            Integer num = (Integer) C23150c.this.f85395B.get(noteImage.getCode());
            if (num == null || i11 != num.intValue()) {
                C23150c.this.f85395B.put(noteImage.getCode(), Integer.valueOf(i11));
                String strM92793E1 = C23150c.this.m92793E1(noteImage, i11, 100L, false);
                C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----onUploadProcess-------------json==" + strM92793E1);
                if (C26117w.m106867s(strM92793E1)) {
                    return;
                }
                C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92793E1);
            }
        }

        @Override // ne.InterfaceC37920p
        /* renamed from: T6 */
        public void mo29532T6(NoteImage noteImage) {
            if (noteImage == null) {
                return;
            }
            String strM92793E1 = C23150c.this.m92793E1(noteImage, 0L, 100L, false);
            C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----uploadStart-------------json==" + strM92793E1);
            if (C26117w.m106867s(strM92793E1)) {
                return;
            }
            C23150c.this.f85395B.put(noteImage.getCode(), 0);
            C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92793E1);
        }

        @Override // ne.InterfaceC37920p
        /* renamed from: Z1 */
        public void mo29557Z1(NoteImage noteImage) {
            if (noteImage == null) {
                return;
            }
            String strM92793E1 = C23150c.this.m92793E1(noteImage, 0L, 100L, true);
            C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----imgNotExist-------------json==" + strM92793E1);
            if (C26117w.m106867s(strM92793E1)) {
                return;
            }
            C23150c.this.f85395B.remove(noteImage.getCode());
            C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_PROGRESS", strM92793E1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$p */
    public class p implements InterfaceC40499d<UploadAttachment> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8780s3 c8780s3M34062s = C8780s3.m34062s(C23150c.this.f84530a);
                Attachment attachment = this.val$attachment;
                c8780s3M34062s.m34067A(attachment, attachment.getCid(), C10883e.f36826J);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public p() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(UploadAttachment uploadAttachment) {
            if (uploadAttachment == null || uploadAttachment.getAttachment() == null) {
                return;
            }
            Attachment attachment = uploadAttachment.getAttachment();
            attachment.setCid(uploadAttachment.getId());
            String strM92711B1 = C23150c.this.m92711B1(attachment, 0);
            if (!C26117w.m106867s(strM92711B1)) {
                C23150c.this.m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92711B1);
            }
            C23150c.this.m92822t1();
            C23150c.this.f85407r.postDelayed(new a(attachment), 1000L);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$q */
    public class q implements InterfaceC40498c<UploadAttachment> {

        /* renamed from: a */
        public final /* synthetic */ Uri f85431a;

        public q(final Uri val$videoUri) {
            this.f85431a = val$videoUri;
        }

        /* renamed from: a */
        public UploadAttachment m92835a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UploadAttachment uploadAttachmentM91472b = C22795t0.m91472b(C23150c.this.f84530a, this.f85431a, UUID.randomUUID().toString(), C10883e.f36826J);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uploadAttachmentM91472b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ UploadAttachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UploadAttachment uploadAttachmentM92835a = m92835a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uploadAttachmentM92835a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$r */
    public class r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public r(final Attachment val$attachment) {
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8780s3 c8780s3M34062s = C8780s3.m34062s(C23150c.this.f84530a);
            Attachment attachment = this.val$attachment;
            c8780s3M34062s.m34067A(attachment, attachment.getCid(), C10883e.f36826J);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$s */
    public class s extends C2815a<List<BottomTool>> {
        public s() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$t */
    public class t implements CommonEditorBottomOptionsPanel.InterfaceC22847g {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$t$a */
        public class a extends AbstractC37734d {

            /* renamed from: b */
            public final /* synthetic */ int f85435b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$t$a$a, reason: collision with other inner class name */
            public class RunnableC42164a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ String val$result;

                public RunnableC42164a(final String val$result) {
                    this.val$result = val$result;
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "---------getSelectText---------result====" + this.val$result);
                    a aVar = a.this;
                    C23150c.this.m92781r1(aVar.f85435b, C26117w.m106867s(this.val$result) ^ true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(final int val$operation) {
                this.f85435b = val$operation;
            }

            @Override // md.AbstractC37734d
            /* renamed from: c */
            public void mo29676c(String result) {
                C23150c.this.f85407r.post(new RunnableC42164a(result));
            }
        }

        public t() {
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: D */
        public void mo91761D() {
            C23150c.this.m92799L1();
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: H */
        public void mo91762H(boolean select) {
            JSONObject jSONObjectM92820q1 = C23150c.this.m92820q1("setUnorderedList", 1);
            if (jSONObjectM92820q1 != null) {
                C23150c.this.m91916q(jSONObjectM92820q1.toString());
            }
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: L */
        public void mo91763L(boolean select) {
            JSONObject jSONObjectM92820q1 = C23150c.this.m92820q1("setOrderedList", 1);
            if (jSONObjectM92820q1 != null) {
                C23150c.this.m91916q(jSONObjectM92820q1.toString());
            }
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: M */
        public void mo91764M() {
            if (C23150c.this.f84531b.m31661k9()) {
                if (C23150c.this.f84530a.getCurrentFocus() != null && C23150c.this.f85405p != null) {
                    C23150c.this.f85405p.setKeyboardImage(false);
                }
                C8162a.m31301a(C23150c.this.f84530a.getCurrentFocus());
                return;
            }
            if (!C23150c.this.f85405p.m91747n()) {
                C8162a.m31305e(C23150c.this.f84530a.getCurrentFocus());
            } else {
                C23150c.this.f85405p.m91748o();
                mo91761D();
            }
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: b */
        public void mo91766b(RightConfig config) {
            C23150c.this.f84533d.m106535e(config.getOption());
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: c */
        public void mo91767c() {
            C8162a.m31305e(C23150c.this.m91909j().getCurrentFocus());
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: d */
        public void mo91768d() {
            C8162a.m31301a(C23150c.this.m91909j().getCurrentFocus());
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: u */
        public void mo91770u(int operation) {
            if (C23150c.this.f84531b == null || C23150c.this.f84531b.m93535W9() == null) {
                return;
            }
            C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", "---------onClickEditorOperation---------action====" + operation);
            C23150c.this.f84531b.m93535W9().m30351y0(new a(operation));
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: a */
        public void mo91765a(BottomTool item) {
            int canSelectFile;
            if (C26117w.m106852d(item.getName(), ToolType.cx_image.name())) {
                C23150c.this.f85408s = item.getInfo().getCamera();
                C23150c.this.m92753V1();
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_camera.name())) {
                C23150c.this.f85406q.m92393j(C23150c.this.m91910k(), 9, 0, 260, 65057);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_note.name())) {
                C23150c c23150c = C23150c.this;
                if (item.getInfo() == null) {
                    canSelectFile = 0;
                } else {
                    canSelectFile = item.getInfo().getCanSelectFile();
                }
                c23150c.f85414y = canSelectFile;
                C23150c c23150c2 = C23150c.this;
                c23150c2.m92803W1(c23150c2.f85414y);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_subscribe.name())) {
                C23150c.this.m92758X1();
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_cloud.name())) {
                C23150c.this.m92795G1(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_video.name())) {
                C23150c c23150c3 = C23150c.this;
                c23150c3.m92809c2(c23150c3.m91910k(), C23150c.f85384N);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_file.name())) {
                C23150c.this.m92814j1(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_record.name())) {
                C23150c.this.m92807b2(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_group.name())) {
                C23150c.this.m92816l1(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_organization_chat.name())) {
                C23150c.this.m92817m1(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_copy_link.name())) {
                C23150c.this.m92815k1();
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_chapter.name())) {
                C23150c.this.m92813h1(item);
                return;
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_web.name())) {
                if (C26117w.m106852d(item.getInfo().getTitle(), C23150c.this.f84530a.getString(C8207R.string.attach_resource))) {
                    C23150c.this.m92735O1();
                    return;
                } else {
                    C23150c.this.m92800Q1(item);
                    return;
                }
            }
            if (C26117w.m106852d(item.getName(), ToolType.cx_course_resource.name())) {
                C23150c.this.m92818n1(item);
            }
        }

        @Override // com.chaoxing.mobile.webapp.CommonEditorBottomOptionsPanel.InterfaceC22847g
        /* renamed from: e */
        public void mo91769e(String msg) {
            if (!C26117w.m106867s(msg)) {
                C23150c.this.m91917r("EDITOR_SEND_MSGTYPE", msg);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$u */
    public class u implements C6930c.a {

        /* renamed from: a */
        public final /* synthetic */ BottomTool f85437a;

        public u(final BottomTool val$item) {
            this.f85437a = val$item;
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            if (chooseList == null || chooseList.isEmpty()) {
                return;
            }
            C23150c.this.m92798K1(chooseList, this.f85437a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$v */
    public class v implements Observer<C32518b<CreatePptActiveResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f85439a;

        public v(final List val$attachmentList) {
            this.f85439a = val$attachmentList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CreatePptActiveResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreatePptActiveResponse createPptActiveResponse = apiResponse.f125855c;
                    if (createPptActiveResponse != null) {
                        C23150c.this.m92796H1(createPptActiveResponse, this.f85439a);
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    C23150c.this.m92797I1(this.f85439a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$w */
    public class w implements InterfaceC33092e {
        public w() {
        }

        @Override // fj.InterfaceC33092e
        /* renamed from: a */
        public void mo29672a(Course course, ArrayList<Knowledge> chapterList) {
            C23150c.this.m92801R1(course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$x */
    public class x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26119y.m106919e0(C23150c.this.f84530a) && C23150c.this.f84533d != null) {
                C23150c.this.f84533d.m106541k().requestFocus();
                C8162a.m31305e(C23150c.this.f84530a.getCurrentFocus());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$y */
    public class y implements C21592x.a {
        public y() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            C23150c.this.f85406q.m92372F(selectedResource, C23150c.this);
            C23150c.this.m92822t1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.panel.c$z */
    public class z implements C14123t.a {
        public z() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C23150c.this.f85406q.m92398o(selectedGroup, C23150c.this);
            C23150c.this.m92822t1();
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C23150c.this.f85406q.m92398o(selectedGroup, C23150c.this);
            C23150c.this.m92822t1();
        }
    }

    /* renamed from: d1 */
    public final void m92810d1(NoteImage noteImage) {
        String strM92791C1 = m92791C1(noteImage, 0);
        if (!C26117w.m106867s(strM92791C1)) {
            m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92791C1);
        }
        C6335d.m22919d().mo22909i("UPLOAD_MEDIA", "-----addImage-------------json==" + strM92791C1);
        this.f85407r.postDelayed(new i(noteImage), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B1 */
    public String m92711B1(Attachment attachment, int status) {
        if (attachment == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", attachment.getCid());
            jSONObject.put("type", attachment.getAttachmentType() == 26 ? 2 : attachment.getAttachmentType() == 29 ? 3 : 0);
            jSONObject.put("status", status);
            jSONObject.put("data", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: G */
    public static /* synthetic */ List m92716G(boolean z11, List list) {
        AlbumItem albumItem;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (C39278d.m159851a(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else if (C39278d.m159852b(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else {
                albumItem = null;
            }
            if (albumItem != null) {
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    /* renamed from: N1 */
    private void m92732N1() {
        if (ContextCompat.checkSelfPermission(this.f84530a, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f84530a, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f84530a, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        String strM61442h = C15916q.m61442h();
        this.f85403n = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d;
        File file = new File(strM61442h, this.f85403n);
        this.f85404o = file;
        if (!file.getParentFile().exists()) {
            this.f85404o.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this.f84530a, C0112b.m560a() + ".appFileProvider", this.f85404o);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        m91910k().startActivityForResult(intent, 65057);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O1 */
    public void m92735O1() {
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", C21883s.m86603A7());
        intent.putExtra("useClientTool", 1);
        this.f84531b.startActivityForResult(intent, 65065);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P1 */
    public void m92738P1() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(m91910k().requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        m91904D(intent, 65076);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V1 */
    public void m92753V1() {
        AlbumSelector.m27593c().m27601d(0).m27604g(this.f85408s == f85392V ? this.f85401l : this.f85400k).m27600c(new a()).m27605h(true).m27608k(VideoConfig.create(true).setMaxLimitSize(1073741824L)).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this.f84531b, 65058);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X1 */
    public void m92758X1() {
        Intent intentM84927ya = ResourceSelectorFragment.m84927ya(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, 20);
        if (intentM84927ya != null) {
            this.f84531b.startActivityForResult(intentM84927ya, 65062);
        }
        C21592x.m85366d().m85374i(this.f85396C);
    }

    /* renamed from: b1 */
    private void m92764b1(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new q(videoUri)).mo31204a((LifecycleOwner) this.f84530a, new p());
    }

    /* renamed from: o1 */
    private LiveData<List<AlbumItem>> m92777o1(List<Uri> uriList, final boolean isUploadOriginal) {
        if (uriList != null && !uriList.isEmpty()) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(m91909j(), uriList), new InterfaceC39210l() { // from class: com.chaoxing.mobile.webapp.jsprotocal.panel.b
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return C23150c.m92716G(isUploadOriginal, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public void m92781r1(int operation, boolean isSelText) {
        String strM29160o;
        C7686c c7686cM29146c = C7686c.m29146c(this.f84530a);
        EditingItemStatus editingItemStatusM29150e = c7686cM29146c.m29150e();
        try {
            JSONObject jSONObject = new JSONObject();
            if (operation == C7662R.string.note_richtext_bold) {
                strM29160o = c7686cM29146c.m29152g(!editingItemStatusM29150e.isBold());
            } else if (operation == C7662R.string.note_richtext_underline) {
                strM29160o = c7686cM29146c.m29161p(!editingItemStatusM29150e.isUnderline());
            } else if (operation == C7662R.string.note_richtext_italic) {
                strM29160o = c7686cM29146c.m29156k(!editingItemStatusM29150e.isItalic());
            } else if (operation == C7662R.string.note_richtext_line_middleline) {
                strM29160o = c7686cM29146c.m29159n(!editingItemStatusM29150e.isStrikeThrough());
            } else if (operation == C7662R.string.note_richtext_highlight) {
                strM29160o = c7686cM29146c.m29155j(!editingItemStatusM29150e.isHighlight());
            } else {
                if (operation == C7662R.string.note_richtext_checkbox) {
                    jSONObject.put("todo", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_toleft) {
                    c7686cM29146c.m29157l(0);
                    jSONObject.put("setJustifyLeft", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_middle) {
                    c7686cM29146c.m29157l(1);
                    jSONObject.put("setJustifyCenter", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_toright) {
                    c7686cM29146c.m29157l(2);
                    jSONObject.put("setJustifyRight", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_line_toright) {
                    jSONObject.put("setIndent", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_line_toleft) {
                    jSONObject.put("setOutdent", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_font_a1) {
                    strM29160o = c7686cM29146c.m29154i(0);
                } else if (operation == C7662R.string.note_richtext_font_a2) {
                    strM29160o = c7686cM29146c.m29154i(1);
                } else if (operation == C7662R.string.note_richtext_font_a3) {
                    strM29160o = c7686cM29146c.m29154i(2);
                } else if (operation == C7662R.string.note_richtext_font_a4) {
                    strM29160o = c7686cM29146c.m29154i(3);
                } else if (operation == C7662R.string.note_richtext_red) {
                    strM29160o = c7686cM29146c.m29160o(1);
                } else if (operation == C7662R.string.note_richtext_yellow) {
                    strM29160o = c7686cM29146c.m29160o(2);
                } else if (operation == C7662R.string.note_richtext_green) {
                    strM29160o = c7686cM29146c.m29160o(3);
                } else if (operation == C7662R.string.note_richtext_purple) {
                    strM29160o = c7686cM29146c.m29160o(4);
                } else if (operation == C7662R.string.note_richtext_gray) {
                    strM29160o = c7686cM29146c.m29160o(5);
                } else if (operation == C7662R.string.note_richtext_black) {
                    strM29160o = c7686cM29146c.m29160o(0);
                } else if (operation == C7662R.string.note_richtext_redo) {
                    jSONObject.put("redo", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_undo) {
                    jSONObject.put("undo", 1);
                    m91916q(jSONObject.toString());
                } else if (operation == C7662R.string.note_richtext_no_order) {
                    jSONObject.put("setUnorderedList", 1);
                    m91916q(jSONObject.toString());
                }
                strM29160o = null;
            }
            C6335d.m22919d().mo22909i("EDITOR_A_PANNEL", strM29160o);
            if (!C26117w.m106867s(strM29160o) && isSelText) {
                m91916q(strM29160o);
            }
            CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel = this.f85405p;
            if (commonEditorBottomOptionsPanel != null) {
                commonEditorBottomOptionsPanel.m91758y(c7686cM29146c.m29150e());
                this.f85405p.m91759z();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y1 */
    private List<String> m92788y1() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(this.f84530a.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(this.f84530a.getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: A1 */
    public List<BottomTool> m92790A1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m92825w1(ToolType.cx_cloud.name(), this.f84530a.getString(C8207R.string.attach_yun_pan), "item_att_cloud_file"));
        arrayList.add(m92825w1(ToolType.cx_file.name(), this.f84530a.getString(C8207R.string.attach_file), "item_att_file"));
        arrayList.add(m92825w1(ToolType.cx_image.name(), this.f84530a.getString(C8207R.string.attach_picture), "image_icon"));
        arrayList.add(m92825w1(ToolType.cx_camera.name(), this.f84530a.getString(C8207R.string.attach_take_pic), "photograph_icon"));
        arrayList.add(m92825w1(ToolType.cx_video.name(), this.f84530a.getString(C8207R.string.attach_video), "item_chat_video"));
        if (C39327a.f143003I) {
            arrayList.add(m92825w1(ToolType.cx_note.name(), this.f84530a.getString(C8207R.string.attach_note), "item_chat_note"));
        }
        arrayList.add(m92825w1(ToolType.cx_web.name(), this.f84530a.getString(C8207R.string.attach_resource), "item_att_reslib"));
        return arrayList;
    }

    /* renamed from: C1 */
    public final String m92791C1(NoteImage noteImage, int status) {
        if (noteImage == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", noteImage.getCode());
            jSONObject.put("type", 1);
            jSONObject.put("status", status);
            JSONObject jSONObject2 = new JSONObject();
            if (C26117w.m106867s(noteImage.getImgUrl())) {
                jSONObject2.put("url", noteImage.getLocalPath());
            } else {
                jSONObject2.put("url", noteImage.getImgUrl());
            }
            jSONObject2.put("height", noteImage.getHeight());
            jSONObject2.put("width", noteImage.getWidth());
            jSONObject.put("data", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: D1 */
    public final String m92792D1(UploadAttachment attachment, int upload, int total, boolean isError) {
        long fileLength;
        int i11;
        if (attachment == null || attachment.getAttachment() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (attachment.getAttachment().getAtt_voice() != null) {
            fileLength = attachment.getAttachment().getAtt_voice().getFileLength();
            i11 = 2;
        } else if (attachment.getAttachment().getAtt_video() != null) {
            fileLength = attachment.getAttachment().getAtt_video().getFileLength();
            i11 = 3;
        } else {
            fileLength = 0;
            i11 = 0;
        }
        try {
            jSONObject.put("cid", attachment.getAttachment().getCid());
            jSONObject.put("type", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (isError) {
            jSONObject.put("status", 0);
            jSONObject.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, fileLength);
            return jSONObject.toString();
        }
        jSONObject.put("currentSize", upload);
        jSONObject.put("totalSize", total);
        jSONObject.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, fileLength);
        jSONObject.put("status", 1);
        return jSONObject.toString();
    }

    /* renamed from: E1 */
    public final String m92793E1(NoteImage noteImage, long upload, long total, boolean isError) {
        if (noteImage == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", noteImage.getCode());
            jSONObject.put("type", 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (isError) {
            jSONObject.put("status", 0);
            return jSONObject.toString();
        }
        jSONObject.put("currentSize", upload);
        jSONObject.put("totalSize", total);
        jSONObject.put("status", 1);
        return jSONObject.toString();
    }

    /* renamed from: F1 */
    public final void m92794F1(BottomTool item) {
        WebViewerParams webViewerParams = new WebViewerParams();
        StringBuilder sb2 = new StringBuilder();
        if (item.getInfo() != null) {
            item.getInfo().getMaxSelectLimitCount();
            if (C33960f.m137141q(item.getInfo().getSupports())) {
                for (int i11 = 0; i11 < item.getInfo().getSupports().size(); i11++) {
                    String str = item.getInfo().getSupports().get(i11);
                    if (i11 == item.getInfo().getSupports().size() - 1) {
                        sb2.append(str);
                    } else {
                        sb2.append(str + ",");
                    }
                }
            }
        }
        webViewerParams.setUrl(C35305a.m140486q(null, null, 10, sb2.toString()));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f84530a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f84531b.startActivityForResult(intent, 65064);
    }

    /* renamed from: H1 */
    public final void m92796H1(CreatePptActiveResponse data, List<Attachment> attachmentList) {
        if (data == null || data.getResult() != 1) {
            if (data == null || C26117w.m106867s(data.getErrorMsg())) {
                return;
            }
            C6518a.m23606k(this.f84530a, data.getErrorMsg()).m23623s();
            return;
        }
        if (data.getData() != null) {
            List<Attachment> message = data.getData().getMessage();
            if (message != null) {
                attachmentList.addAll(message);
            }
            m92797I1(attachmentList);
        }
    }

    /* renamed from: I1 */
    public final void m92797I1(List<Attachment> attachmentList) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("attachments", C41243d.m166798a().m107913D(attachmentList));
            m91917r("CLIENT_ATTACHMENT_SELECTED", jSONObject.toString());
            m92822t1();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K1 */
    public final void m92798K1(final List<Resource> listSelected, BottomTool item) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentMo63308t = C40307a.m163716j().mo63308t(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentMo63308t != null) {
                arrayList.add(attachmentMo63308t);
            }
        }
        m92812f1(arrayList, item);
    }

    /* renamed from: L1 */
    public final void m92799L1() {
        WebAppViewerFragment webAppViewerFragment = this.f84531b;
        if (webAppViewerFragment == null || this.f85405p == null) {
            return;
        }
        if (webAppViewerFragment.m31661k9() || this.f85405p.m91747n()) {
            this.f85405p.setKeyboardImage(true);
        } else {
            this.f85405p.setKeyboardImage(false);
        }
    }

    /* renamed from: R1 */
    public final void m92801R1(Course course, ArrayList<Knowledge> chapterList) {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject = new JSONObject();
            jSONObject2.put("id", course.f23564id);
            jSONObject2.put("imageurl", course.imageurl);
            jSONObject2.put("teacherfactor", course.teacherfactor);
            jSONObject2.put("name", course.name);
            JSONArray jSONArray = new JSONArray();
            if (chapterList != null && !chapterList.isEmpty()) {
                Iterator<Knowledge> it = chapterList.iterator();
                while (it.hasNext()) {
                    Knowledge next = it.next();
                    JSONObject jSONObject3 = new JSONObject();
                    String strM164724W0 = C40492a.m164724W0("", course.f23564id, next.f23564id, 0, 1, "false", "");
                    jSONObject3.put("id", next.f23564id);
                    jSONObject3.put("name", next.name);
                    jSONObject3.put("label", next.label);
                    jSONObject3.put("url", strM164724W0);
                    jSONObject3.put("layer", next.layer);
                    jSONArray.put(jSONObject3);
                }
            }
            jSONObject2.put("chapterList", jSONArray);
            jSONObject.put("selectInfo", jSONObject2.toString());
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            m91917r("CLIENT_LESSON_CHOOSECHPATER", jSONObject.toString());
        } catch (JSONException e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    /* renamed from: S1 */
    public final void m92802S1(List<Object> selectedCloudList) {
        Attachment attachmentMo63308t;
        if (selectedCloudList == null || selectedCloudList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectedCloudList) {
            if (obj instanceof CloudDiskFile1) {
                attachmentMo63308t = C40307a.m163716j().mo63299k((CloudDiskFile1) obj);
            } else if (obj instanceof Resource) {
                attachmentMo63308t = C40307a.m163716j().mo63308t((Resource) obj, AccountManager.m97946E().m97969F());
            } else {
                attachmentMo63308t = null;
            }
            if (attachmentMo63308t != null) {
                arrayList.add(attachmentMo63308t);
            }
        }
        m92797I1(arrayList);
    }

    /* renamed from: W1 */
    public final void m92803W1(int canselectFile) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("limitCount", 10);
        if (canselectFile == 0) {
            bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        }
        C8107h.m31050e(this.f84531b, NoteListResultFragment.class, bundle, 65061);
    }

    /* renamed from: Y1 */
    public void m92804Y1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000017");
        Intent intentM84850Ba = ResourceSelectorFragment.m84850Ba(this.f84530a, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, arrayList, null, 0, false);
        C21592x.m85366d().m85374i(this.f85396C);
        this.f84530a.startActivity(intentM84850Ba);
    }

    /* renamed from: Z1 */
    public void m92805Z1(int height) throws Resources.NotFoundException {
        CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel = this.f85405p;
        if (commonEditorBottomOptionsPanel != null) {
            commonEditorBottomOptionsPanel.setPanelHeight(height);
        }
    }

    /* renamed from: a2 */
    public void m92806a2(int showToolBar, RightConfig config, PannelTopConfig topConfig) throws Resources.NotFoundException {
        CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel;
        ViewGroup viewGroup;
        new ArrayList();
        List<BottomTool> listM92790A1 = this.f85409t.isEmpty() ? m92790A1() : m92827z1();
        if (listM92790A1 == null || listM92790A1.isEmpty() || (commonEditorBottomOptionsPanel = this.f85405p) == null) {
            return;
        }
        commonEditorBottomOptionsPanel.m91749p(showToolBar == 1, config, topConfig, false);
        this.f85405p.setOptions(listM92790A1);
        this.f85405p.m91751r(0);
        this.f85405p.setOnItemOperateListener(new t());
        WebAppViewerFragment webAppViewerFragment = this.f84531b;
        if (webAppViewerFragment == null || webAppViewerFragment.getView() == null || (viewGroup = (ViewGroup) this.f84531b.getView().findViewById(C8207R.id.web_view_fragment_options_panel)) == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    /* renamed from: b2 */
    public final void m92807b2(BottomTool tool) {
        Intent intent = new Intent(this.f84530a, (Class<?>) AudioRecordActivity.class);
        Bundle bundle = new Bundle();
        if (tool.getInfo() != null) {
            bundle.putInt("from", tool.getInfo().getFrom());
        }
        if (tool.getInfo() != null) {
            int audioType = tool.getInfo().getAudioType();
            this.f85394A = audioType;
            bundle.putInt("audioType", audioType);
        }
        bundle.putString("record_uuid", this.f85411v);
        intent.putExtras(bundle);
        this.f84531b.startActivityForResult(intent, 65077);
        this.f84530a.overridePendingTransition(0, 0);
    }

    /* renamed from: c1 */
    public final void m92808c1(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null) {
            return;
        }
        Attachment attachment = uploadAttachment.getAttachment();
        attachment.setCid(uploadAttachment.getId());
        String strM92711B1 = m92711B1(attachment, 0);
        if (!C26117w.m106867s(strM92711B1)) {
            m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92711B1);
        }
        this.f85407r.postDelayed(new r(attachment), 1000L);
    }

    /* renamed from: c2 */
    public void m92809c2(Fragment fragment, int common_requestCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) VideoSelectActivity.class);
        intent.putExtra("compress", false);
        m91904D(intent, common_requestCode);
    }

    /* renamed from: f1 */
    public final void m92812f1(List<Attachment> attachmentList, BottomTool item) {
        ArrayList arrayList = new ArrayList();
        Iterator<Attachment> it = attachmentList.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 18 && C40307a.m163711e().mo63258g(next)) {
                arrayList.add(next);
                it.remove();
            }
        }
        m92824v1(arrayList, attachmentList, item);
    }

    /* renamed from: h1 */
    public final void m92813h1(BottomTool item) {
        Bundle bundle = new Bundle();
        bundle.putInt("isMirror", item.getInfo() == null ? 0 : item.getInfo().getIsMirror());
        C40307a.m163709c().mo63218e(m91909j(), this.f84531b, item.getInfo() == null ? "" : item.getInfo().getCourseId(), item.getInfo() != null ? item.getInfo().getClazzId() : "", bundle, new w());
    }

    /* renamed from: j1 */
    public final void m92814j1(BottomTool bottomTool) {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f84530a, m92788y1());
        c40279a.m163576z(this.f84536g);
        c40279a.m163574x(new b(bottomTool));
    }

    /* renamed from: k1 */
    public final void m92815k1() {
        m91904D(new Intent(this.f84530a, (Class<?>) NoteLinkerActivity.class), 65079);
    }

    @Override // com.chaoxing.mobile.webapp.ui.WebAppViewerFragment.OnKeyboardShowListener
    public void keyboardShow(boolean visible) {
        CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel = this.f85405p;
        if (commonEditorBottomOptionsPanel != null && visible) {
            commonEditorBottomOptionsPanel.m91748o();
            this.f85407r.postDelayed(new j(), 20L);
        }
        if (visible) {
            this.f85407r.postDelayed(new l(), 200L);
        }
    }

    /* renamed from: m1 */
    public final void m92817m1(BottomTool item) {
        Intent intent = new Intent(this.f84530a, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        if (item.getInfo() != null) {
            intent.putExtra("maxcount", item.getInfo().getMaxSelectLimitCount());
        }
        m91904D(intent, 65078);
    }

    /* renamed from: n1 */
    public final void m92818n1(BottomTool item) {
        if (item == null || item.getInfo() == null) {
            return;
        }
        C6930c.m25608c(this.f84530a, "0", item.getInfo().getCourseId(), item.getInfo().getCourseName(), true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, item.getInfo().getIsMirror(), new u(item));
    }

    /* renamed from: p1 */
    public final void m92819p1(Intent data) {
        String stringExtra = data.getStringExtra("title");
        String stringExtra2 = data.getStringExtra("text");
        String stringExtra3 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = data.getStringExtra("linker_url");
        ResWeb resWeb = new ResWeb();
        resWeb.setResTitle(stringExtra + "");
        resWeb.setResContent(stringExtra2 + "");
        resWeb.setResLogo(stringExtra3 + "");
        resWeb.setResUrl(stringExtra4 + "");
        resWeb.setToolbarType(2);
        Resource resource = new Resource();
        resource.setCataid("100000015");
        resource.setKey(stringExtra4.lastIndexOf("/") == stringExtra4.length() + (-1) ? C33154n.m134641f(stringExtra4.substring(0, stringExtra4.length() - 1)) : C33154n.m134641f(stringExtra4));
        resource.setContent(C41243d.m166798a().m107914E(resWeb, ResWeb.class));
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        this.f85406q.m92372F(arrayList, this);
    }

    /* renamed from: q1 */
    public final JSONObject m92820q1(String key, Object value) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(key, value);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: s1 */
    public final void m92821s1(InterfaceC40499d asyncJobCallback) {
        List<String> listM29149d = C7686c.m29146c(this.f84530a).m29149d();
        if (listM29149d == null || listM29149d.isEmpty()) {
            return;
        }
        C40496a.m164886b().mo31222a(new m(listM29149d)).mo31205b(asyncJobCallback);
        C7686c.m29146c(this.f84530a).m29158m(null);
    }

    /* renamed from: t1 */
    public final void m92822t1() {
        m92823u1(200);
    }

    /* renamed from: u1 */
    public final void m92823u1(int timeMills) {
        this.f85407r.postDelayed(new x(), timeMills);
    }

    /* renamed from: w1 */
    public final BottomTool m92825w1(String type, String name, String logo) {
        BottomTool bottomTool = new BottomTool();
        bottomTool.setName(type);
        ToolInfo toolInfo = new ToolInfo();
        toolInfo.setLogo(logo);
        toolInfo.setTitle(name);
        bottomTool.setInfo(toolInfo);
        if (!C26117w.m106852d(type, ToolType.cx_image.name()) && !C26117w.m106852d(type, ToolType.cx_camera.name())) {
            return bottomTool;
        }
        toolInfo.setCamera(this.f85408s);
        return bottomTool;
    }

    /* renamed from: x1 */
    public final BottomTool m92826x1(BottomTool bottomTool, String type, String name, String logo) {
        if (bottomTool == null) {
            return new BottomTool();
        }
        bottomTool.setName(type);
        ToolInfo info = bottomTool.getInfo();
        if (info == null) {
            info = new ToolInfo();
        }
        info.setLogo(logo);
        info.setTitle(name);
        bottomTool.setInfo(info);
        return bottomTool;
    }

    /* renamed from: z1 */
    public final List<BottomTool> m92827z1() {
        ArrayList arrayList = new ArrayList();
        for (BottomTool bottomTool : this.f85409t) {
            if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_camera.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_take_pic), "photograph_icon"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_image.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_picture), "image_icon"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_cloud.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_yun_pan), "item_att_cloud_file"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_file.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_file), "item_att_file"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_record.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_voice), "item_voice"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_video.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_video), "item_chat_video"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_subscribe.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_my), "item_chat_my"));
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                if (C39327a.f143003I) {
                    arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_note), "item_chat_note"));
                }
            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_group.name())) {
                arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_grouplist), "item_wechat"));
            } else if (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_organization_chat.name())) {
                if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_copy_link.name())) {
                    arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_linker), "item_chat_linkers"));
                } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_chapter.name())) {
                    arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_select_chapter), "item_chat_knowledge"));
                } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_web.name())) {
                    arrayList.add(bottomTool);
                } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_course_resource.name())) {
                    arrayList.add(m92826x1(bottomTool, bottomTool.getName(), this.f84530a.getString(C8207R.string.attach_datum), "item_chat_datum"));
                }
            }
        }
        return arrayList;
    }

    public C23150c(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85400k = 1;
        this.f85401l = 9;
        this.f85402m = new ArrayList<>();
        this.f85407r = new Handler(Looper.getMainLooper());
        this.f85409t = new ArrayList();
        this.f85410u = 0;
        this.f85395B = new HashMap();
        this.f85396C = new y();
        this.f85397D = new z();
        this.f85398E = new n();
        this.f85399F = new o();
        this.f85411v = UUID.randomUUID().toString();
        this.f85406q = new C23017d();
        this.f85411v = UUID.randomUUID().toString();
        C8780s3.m34062s(this.f84530a).m34071n(this.f85398E);
        C8700c4.m33018k(this.f84530a).m33025j(this.f85398E);
        C41406a.m167668o().m167670k(this.f85399F);
        EventBus.getDefault().register(this);
    }

    /* renamed from: M1 */
    private void m92729M1(AlbumResult albumResult) {
        m92777o1(albumResult.getSelectedList(), albumResult.isChooseOriginal()).observe(this.f84531b, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T1 */
    public NoteImage m92747T1(AlbumItem imageItem) {
        Uri uriFromFile;
        String strM91531f;
        String mediaPath = imageItem.getMediaPath();
        if (!C26117w.m106867s(mediaPath)) {
            File file = new File(mediaPath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = Uri.parse(mediaPath);
            }
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(m91909j(), uriFromFile);
            if (uriFileMo22838a == null) {
                return null;
            }
            if (imageItem.isUploadOriginal() || uriFileMo22838a.length() < 204800) {
                strM91531f = C22800w.m91531f(m91909j(), uriFileMo22838a);
            } else {
                strM91531f = C22800w.m91527b(m91909j(), uriFileMo22838a);
            }
            if (C33960f.m137139o(strM91531f)) {
                NoteImage noteImageM163669p = C40302u.m163653k(m91909j()).m163669p(strM91531f);
                File file2 = new File(Uri.parse(strM91531f).toString());
                if (noteImageM163669p == null) {
                    noteImageM163669p = new NoteImage();
                    noteImageM163669p.setCode(UUID.randomUUID().toString());
                    noteImageM163669p.setLocalPath(strM91531f);
                    C40302u.m163653k(m91909j()).m163676y(noteImageM163669p);
                }
                if ((noteImageM163669p.getWidth() == 0 || noteImageM163669p.getHeight() == 0) && file2.isFile()) {
                    int[] iArrM91549n = C22802x.m91549n(strM91531f);
                    noteImageM163669p.setWidth(iArrM91549n[0]);
                    noteImageM163669p.setHeight(iArrM91549n[1]);
                    C40302u.m163653k(m91909j()).m163676y(noteImageM163669p);
                }
                return noteImageM163669p;
            }
        } else if (C33960f.m137139o(imageItem.getMediaUrl())) {
            NoteImage noteImageM163671r = C40302u.m163653k(m91909j()).m163671r(imageItem.getMediaUrl());
            if (noteImageM163671r == null) {
                NoteImage noteImage = new NoteImage();
                noteImage.setCode(UUID.randomUUID().toString());
                noteImage.setImgUrl(imageItem.getMediaUrl());
                noteImage.setWidth(imageItem.getWidth());
                noteImage.setHeight(imageItem.getHeight());
                C40302u.m163653k(m91909j()).m163676y(noteImage);
                return noteImage;
            }
            return noteImageM163671r;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U1 */
    public UploadAttachment m92750U1(AlbumItem videoItem) {
        Uri uriFromFile;
        String mediaPath = videoItem.getMediaPath();
        if (C26117w.m106867s(mediaPath)) {
            return null;
        }
        File file = new File(mediaPath);
        if (file.exists()) {
            uriFromFile = Uri.fromFile(file);
        } else {
            uriFromFile = Uri.parse(mediaPath);
        }
        UriFile uriFileMo22838a = UriFile.factory().mo22838a(m91909j(), uriFromFile);
        if (uriFileMo22838a == null) {
            return null;
        }
        return C39277c.m159848c(m91909j(), uriFileMo22838a, UUID.randomUUID().toString(), C10883e.f36841Y);
    }

    /* renamed from: G1 */
    public final void m92795G1(BottomTool item) {
        List<String> supports;
        int i11;
        if (item.getInfo().getMaxSize() == 0) {
            item.getInfo().setMaxSize(10);
        }
        if (item.getInfo() == null) {
            supports = C12276j.m47397g();
        } else {
            supports = item.getInfo().getSupports();
        }
        int i12 = 0;
        if (item.getInfo() == null) {
            CloudSelectRules cloudSelectRules = new CloudSelectRules();
            cloudSelectRules.setMaxCount(10);
            cloudSelectRules.setFolderEnable(1);
            cloudSelectRules.setTitleClickAble(0);
            cloudSelectRules.setChooseResource(0);
            cloudSelectRules.setSupportExp(supports);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules).observe(m91910k(), new c());
            return;
        }
        CloudSelectRules cloudSelectRules2 = new CloudSelectRules();
        cloudSelectRules2.setMaxCount(item.getInfo().getMaxSize());
        cloudSelectRules2.setSupportExp(supports);
        cloudSelectRules2.setFolderEnable(item.getInfo().getFolderEnable());
        cloudSelectRules2.setTitleClickAble(item.getInfo().getTitleClick());
        if (item.getInfo().getIsSelectSuke() == -1 || item.getInfo().getIsSelectSuke() == 1) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        cloudSelectRules2.setChooseSuKe(i11);
        if (item.getInfo().getIsSelectRes() == -1 || item.getInfo().getIsSelectRes() == 1) {
            i12 = 1;
        }
        cloudSelectRules2.setChooseResource(i12);
        cloudSelectRules2.setSubscribeSupportExp(item.getInfo().getCataInfoList());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(m91910k(), cloudSelectRules2).observe(m91910k(), new d());
    }

    /* renamed from: Q1 */
    public final void m92800Q1(BottomTool item) {
        if (item.getInfo() != null) {
            if (!C26117w.m106867s(item.getInfo().getOption())) {
                this.f84533d.m106535e(item.getInfo().getOption());
                return;
            }
            if (!C26117w.m106865q(item.getInfo().getUrl())) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getInfo().getUrl());
                webViewerParams.setUseClientTool(1);
                webViewerParams.setTitle(item.getInfo().getTitle());
                webViewerParams.setToolbarType(item.getInfo().getToolbarType());
                Intent intent = new Intent(m91909j(), (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                this.f84531b.startActivityForResult(intent, 65065);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Parcelable[] parcelableArrayExtra;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65057) {
            if (resultCode == -1 && data != null) {
                this.f85402m.clear();
                JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                if (jCameraResult != null) {
                    if (jCameraResult.getOptMode() == 1) {
                        List<Uri> imageUris = jCameraResult.getImageUris();
                        if (imageUris != null && !imageUris.isEmpty()) {
                            Iterator<Uri> it = imageUris.iterator();
                            while (it.hasNext()) {
                                String schemeSpecificPart = it.next().getSchemeSpecificPart();
                                AlbumItem albumItem = new AlbumItem();
                                albumItem.setMediaPath(schemeSpecificPart);
                                this.f85402m.add(albumItem);
                            }
                            m92811e1(this.f85402m);
                            return;
                        }
                        return;
                    }
                    m92764b1(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65058) {
            if (resultCode == -1 && data != null) {
                m92729M1(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 65061) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(selectNoteData);
                }
                this.f85406q.m92370D(this.f84530a, arrayList, this, this.f85414y);
                m92822t1();
                return;
            }
            return;
        }
        int size = 0;
        if (requestCode == 65076) {
            if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                ArrayList arrayList2 = new ArrayList();
                int length = cxFileArr.length;
                while (size < length) {
                    arrayList2.add(cxFileArr[size].uri());
                    size++;
                }
                UploadParams uploadParams = new UploadParams();
                uploadParams.setDestination("/Upload-Files");
                uploadParams.setMode(2);
                m91904D(C10363n.m39540a(m91910k().getContext(), arrayList2, uploadParams), f85391U);
                return;
            }
            return;
        }
        if (requestCode == 65081) {
            if (resultCode == -1 && data != null) {
                ArrayList<CloudDiskFile1> parcelableArrayListExtra = data.getParcelableArrayListExtra("data");
                if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                    this.f85406q.m92383Q(parcelableArrayListExtra, this);
                    m92822t1();
                    return;
                } else {
                    C6518a.m23606k(m91909j(), "选择文件失败!").m23623s();
                    return;
                }
            }
            return;
        }
        if (requestCode == 65064) {
            if (resultCode == -1 && data != null) {
                m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
                m92822t1();
                return;
            }
            return;
        }
        if (requestCode == 65065) {
            if (resultCode == -1 && data != null) {
                m91917r("CLIENT_WEB_EXTRAINFO", data.getStringExtra("value"));
                m92822t1();
                return;
            }
            return;
        }
        if (requestCode == f85383M) {
            if (resultCode == -1 && data != null) {
                m92764b1(data.getData());
                return;
            }
            return;
        }
        if (requestCode == f85384N) {
            if (resultCode == -1 && data != null) {
                m92764b1(Uri.parse(data.getStringExtra("video_uri")));
                return;
            }
            return;
        }
        if (requestCode == f85385O) {
            if (resultCode == -1 && data != null) {
                this.f85406q.m92404u(data.getStringExtra("images"), this.f85408s, this);
                this.f85402m.clear();
                m92822t1();
                return;
            }
            return;
        }
        if (requestCode == 65077) {
            if (resultCode == -1 && data != null) {
                if (this.f85410u == 1) {
                    ThirdCloudData thirdCloudData = (ThirdCloudData) data.getExtras().getParcelable("resultData");
                    if (thirdCloudData != null) {
                        this.f85406q.m92373G(thirdCloudData, this);
                        return;
                    }
                    return;
                }
                Attachment attachment = (Attachment) data.getParcelableExtra("attachment");
                if (attachment != null) {
                    attachment.setCid(UUID.randomUUID().toString());
                    if (this.f85394A == 4) {
                        String strM92711B1 = m92711B1(attachment, 0);
                        if (!C26117w.m106867s(strM92711B1)) {
                            m91917r("CLIENT_UPLOAD_MEDIA_DATA", strM92711B1);
                        }
                        new Handler().postDelayed(new e(attachment), 1000L);
                        return;
                    }
                    this.f85406q.m92397n(C41243d.m166798a().m107913D(attachment), this);
                    m92822t1();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65078) {
            if (resultCode == -1 && data != null) {
                ArrayList<ConversationInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra2 != null) {
                    size = parcelableArrayListExtra2.size();
                }
                if (size > 10) {
                    C6518a.m23606k(this.f84530a, "选择群聊数最多为10").m23623s();
                    return;
                } else {
                    this.f85406q.m92371E(parcelableArrayListExtra2, this);
                    m92822t1();
                    return;
                }
            }
            return;
        }
        if (requestCode == 65079 && resultCode == -1 && data != null) {
            m92819p1(data);
            m92822t1();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        EventBus.getDefault().unregister(this);
        C8780s3.m34062s(this.f84530a).m34074z(this.f85398E);
        C8700c4.m33018k(this.f84530a).m33028p(this.f85398E);
        C41406a.m167668o().m167681w(this.f85399F);
        C7686c.m29146c(this.f84530a).m29147a();
        super.destory();
    }

    /* renamed from: e1 */
    public final void m92811e1(List<AlbumItem> imgList) {
        C40496a.m164886b().mo31222a(new h(imgList)).mo31204a((LifecycleOwner) this.f84530a, new g());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        ArrayList arrayList;
        if (!C26117w.m106865q(value)) {
            this.f85402m.clear();
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("show");
                int iOptInt2 = jSONObject.optInt("hideToolBar", 0);
                int iOptInt3 = jSONObject.optInt("showAudio");
                int iOptInt4 = jSONObject.optInt("showCamera");
                int iOptInt5 = jSONObject.optInt("showOl");
                int iOptInt6 = jSONObject.optInt("showA");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("topArray");
                if (iOptInt2 == 1) {
                    CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel = this.f85405p;
                    if (commonEditorBottomOptionsPanel != null) {
                        commonEditorBottomOptionsPanel.m91757x(false);
                    }
                } else {
                    CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel2 = this.f85405p;
                    if (commonEditorBottomOptionsPanel2 != null) {
                        commonEditorBottomOptionsPanel2.m91757x(true);
                    }
                }
                RightConfig rightConfig = null;
                if (jSONArrayOptJSONArray != null) {
                    try {
                        arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new k().m2969g());
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    arrayList = null;
                }
                this.f85415z = jSONObject.optInt("isCreate");
                this.f85412w = jSONObject.optString("uploadParams");
                this.f85413x = jSONObject.optString("uploadConfig");
                this.f85408s = jSONObject.optInt("camera", 0);
                PannelTopConfig pannelTopConfig = new PannelTopConfig(iOptInt3, iOptInt4, iOptInt5, iOptInt6, arrayList);
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("menuButton");
                    if (jSONObjectOptJSONObject != null) {
                        rightConfig = (RightConfig) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), RightConfig.class);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("tools");
                if (jSONArrayOptJSONArray2 != null) {
                    List list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray2.toString(), new s().m2969g());
                    this.f85409t.clear();
                    this.f85409t.addAll(list);
                }
                if (iOptInt == 1) {
                    m92806a2(iOptInt, rightConfig, pannelTopConfig);
                    return;
                }
                CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel3 = this.f85405p;
                if (commonEditorBottomOptionsPanel3 != null) {
                    commonEditorBottomOptionsPanel3.m91748o();
                }
                C8162a.m31305e(m91909j().getCurrentFocus());
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    /* renamed from: l1 */
    public final void m92816l1(BottomTool item) {
        C14123t.m54263b().m54276n(this.f85397D);
        C14123t.m54265g(this.f84530a, null, item.getInfo().getMaxSelectLimitCount());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEditingItemStatusChanged(C38134a event) {
        CommonEditorBottomOptionsPanel commonEditorBottomOptionsPanel;
        if (event.m157004a() == this.f84530a && (commonEditorBottomOptionsPanel = this.f85405p) != null) {
            commonEditorBottomOptionsPanel.m91758y(event.m157005b());
            this.f85405p.m91759z();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: s */
    public void mo91918s(WebAppViewerFragment fragment) {
        super.mo91918s(fragment);
        if (fragment != null) {
            this.f85405p = new CommonEditorBottomOptionsPanel(this.f84530a);
            fragment.m93538Xa(this);
            ViewGroup viewGroup = (ViewGroup) fragment.getView();
            if (viewGroup != null) {
                ViewGroup linearLayout = (ViewGroup) viewGroup.findViewById(C8207R.id.web_view_fragment_options_panel);
                if (linearLayout == null) {
                    linearLayout = new LinearLayout(viewGroup.getContext());
                    linearLayout.setId(C8207R.id.web_view_fragment_options_panel);
                    ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C8207R.id.web_view_fragment);
                    viewGroup2.addView(linearLayout, -1, -2);
                    if (viewGroup2 instanceof ConstraintLayout) {
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) linearLayout.getLayoutParams();
                        layoutParams.bottomToBottom = C8207R.id.web_view_fragment;
                        linearLayout.setLayoutParams(layoutParams);
                        ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(C25727R.id.web_view_fragment_web_view_layout);
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) viewGroup3.getLayoutParams();
                        layoutParams2.bottomToTop = C8207R.id.web_view_fragment_options_panel;
                        viewGroup3.setLayoutParams(layoutParams2);
                    }
                }
                linearLayout.removeAllViews();
                linearLayout.addView(this.f85405p);
            }
        }
    }

    /* renamed from: v1 */
    public final void m92824v1(List<Attachment> pptList, List<Attachment> attachmentList, BottomTool item) {
        String courseId;
        String clazzId;
        if (!pptList.isEmpty() && item.getInfo() != null) {
            String strM107913D = C41243d.m166798a().m107913D(C40307a.m163711e().mo63253b(pptList));
            HashMap map = new HashMap();
            if (C26117w.m106867s(item.getInfo().getCourseId())) {
                courseId = "";
            } else {
                courseId = item.getInfo().getCourseId();
            }
            map.put("courseId", courseId);
            if (C26117w.m106867s(item.getInfo().getClazzId())) {
                clazzId = "";
            } else {
                clazzId = item.getInfo().getClazzId();
            }
            map.put("classId", clazzId);
            map.put("pptData", strM107913D);
            map.put("fid", AccountManager.m97946E().m97969F().getFid());
            map.put("parentFolderId", item.getInfo().getPptFolderId() + "");
            map.put("isTeachingCalendar", "1");
            map.put("hiddenTeachPlan", "1");
            C38979a.m158959d().m158962c(map).observe(this.f84531b, new v(attachmentList));
            return;
        }
        m92797I1(attachmentList);
    }
}
