package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.login.C16756d;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.NoteSaveResult;
import com.chaoxing.mobile.note.bean.UserInfo;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.manager.C17370l;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18504e;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.note.util.C18588f;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.widget.NoteCreateDialog;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.robot.p247ui.widget.RobotExpandCollapseView;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26941k;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32604b;
import dk.C32605c;
import dk.C32610h;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jm.C35167g;
import nr.C38004i;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.apache.http.message.BasicNameValuePair;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p514df.C32541b0;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p963tb.C40266a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateCooperateNoteEditorFragment extends BaseFragment2 implements InterfaceC32467c, C16969g.a, View.OnClickListener {

    /* renamed from: J1 */
    public static final String f62886J1 = "_note_holder_id";

    /* renamed from: K1 */
    public static final int f62887K1 = 588;

    /* renamed from: L1 */
    public static final int f62888L1 = 589;

    /* renamed from: M1 */
    public static final int f62889M1 = 590;

    /* renamed from: N1 */
    public static final int f62890N1 = 65299;

    /* renamed from: O1 */
    public static String f62891O1;

    /* renamed from: P1 */
    public static String f62892P1;

    /* renamed from: B */
    public String f62895B;

    /* renamed from: C */
    public String f62897C;

    /* renamed from: C0 */
    public int[] f62898C0;

    /* renamed from: D */
    public int f62900D;

    /* renamed from: E */
    public String f62902E;

    /* renamed from: F */
    public PageMark f62904F;

    /* renamed from: G */
    public CBook f62906G;

    /* renamed from: H */
    public String f62908H;

    /* renamed from: H1 */
    public NoteCreateDialog f62909H1;

    /* renamed from: K */
    public boolean f62913K;

    /* renamed from: M */
    public View f62915M;

    /* renamed from: N */
    public TextView f62916N;

    /* renamed from: P */
    public View f62918P;

    /* renamed from: P0 */
    public String f62919P0;

    /* renamed from: Q */
    public TextView f62920Q;

    /* renamed from: R */
    public TextView f62921R;

    /* renamed from: T */
    public int f62923T;

    /* renamed from: V0 */
    public CToolbar f62926V0;

    /* renamed from: W0 */
    public ActionView f62928W0;

    /* renamed from: X */
    public String f62929X;

    /* renamed from: X0 */
    public ActionView f62930X0;

    /* renamed from: Y */
    public int f62931Y;

    /* renamed from: Y0 */
    public ActionView f62932Y0;

    /* renamed from: Z */
    public int f62933Z;

    /* renamed from: Z0 */
    public AppCompatTextView f62934Z0;

    /* renamed from: a0 */
    public String f62935a0;

    /* renamed from: a1 */
    public ClassPPT f62936a1;

    /* renamed from: b0 */
    public boolean f62937b0;

    /* renamed from: b1 */
    public String f62938b1;

    /* renamed from: c0 */
    public String f62939c0;

    /* renamed from: c1 */
    public String f62940c1;

    /* renamed from: d1 */
    public int f62941d1;

    /* renamed from: e1 */
    public String f62942e1;

    /* renamed from: f1 */
    public String f62943f1;

    /* renamed from: i */
    public View f62946i;

    /* renamed from: i1 */
    public String f62947i1;

    /* renamed from: j */
    public NewCommonHtmlEditorFragment f62948j;

    /* renamed from: j1 */
    public String f62949j1;

    /* renamed from: k */
    public Note f62950k;

    /* renamed from: k1 */
    public String f62951k1;

    /* renamed from: l */
    public C17337i f62952l;

    /* renamed from: m */
    public C17335g f62954m;

    /* renamed from: n */
    public Context f62956n;

    /* renamed from: n1 */
    public InterfaceC17543v0 f62957n1;

    /* renamed from: o */
    public int f62958o;

    /* renamed from: p1 */
    public String f62961p1;

    /* renamed from: q1 */
    public String f62963q1;

    /* renamed from: r */
    public NoteBook f62964r;

    /* renamed from: r1 */
    public InterfaceC40497b f62965r1;

    /* renamed from: s */
    public C17334f f62966s;

    /* renamed from: s1 */
    public NoteBook f62967s1;

    /* renamed from: t */
    public Note f62968t;

    /* renamed from: t1 */
    public NoteBook f62969t1;

    /* renamed from: v */
    public boolean f62972v;

    /* renamed from: v1 */
    public double f62973v1;

    /* renamed from: w */
    public ViewOnClickListenerC18493b0 f62974w;

    /* renamed from: w1 */
    public boolean f62975w1;

    /* renamed from: x */
    public ViewOnClickListenerC18493b0 f62976x;

    /* renamed from: x1 */
    public boolean f62977x1;

    /* renamed from: y */
    public boolean f62978y;

    /* renamed from: y1 */
    public String f62979y1;

    /* renamed from: z */
    public boolean f62980z;

    /* renamed from: z1 */
    public String f62981z1;

    /* renamed from: p */
    public String f62960p = "";

    /* renamed from: q */
    public String f62962q = "";

    /* renamed from: u */
    public boolean f62970u = true;

    /* renamed from: A */
    public int f62893A = 0;

    /* renamed from: I */
    public boolean f62910I = false;

    /* renamed from: J */
    public boolean f62912J = true;

    /* renamed from: L */
    public boolean f62914L = false;

    /* renamed from: O */
    public Handler f62917O = new HandlerC33023b(this);

    /* renamed from: S */
    public long f62922S = 0;

    /* renamed from: U */
    public boolean f62924U = false;

    /* renamed from: V */
    public ArrayList<ForwardPictureInfo> f62925V = null;

    /* renamed from: W */
    public ArrayList<Attachment> f62927W = null;

    /* renamed from: g1 */
    public boolean f62944g1 = false;

    /* renamed from: h1 */
    public boolean f62945h1 = false;

    /* renamed from: l1 */
    public boolean f62953l1 = true;

    /* renamed from: m1 */
    public boolean f62955m1 = true;

    /* renamed from: o1 */
    public boolean f62959o1 = true;

    /* renamed from: u1 */
    public boolean f62971u1 = true;

    /* renamed from: A1 */
    public boolean f62894A1 = true;

    /* renamed from: B1 */
    public String f62896B1 = "";

    /* renamed from: C1 */
    public boolean f62899C1 = false;

    /* renamed from: D1 */
    public boolean f62901D1 = false;

    /* renamed from: E1 */
    public Uri f62903E1 = null;

    /* renamed from: F1 */
    public CToolbar.InterfaceC8173c f62905F1 = new C17520k();

    /* renamed from: G1 */
    public boolean f62907G1 = false;

    /* renamed from: I1 */
    public C14123t.a f62911I1 = new C17519j0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$a */
    public class C17500a implements Observer<Object> {
        public C17500a() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            C17373o.m67576n(CreateCooperateNoteEditorFragment.this.f62956n).m67579j(CreateCooperateNoteEditorFragment.this.f62950k.getCid(), null);
            CreateCooperateNoteEditorFragment.this.f62948j.m29990fb();
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$a0 */
    public class C17501a0 implements InterfaceC40498c<NoteBook> {
        public C17501a0() {
        }

        /* renamed from: a */
        public NoteBook m68436a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note note = CreateCooperateNoteEditorFragment.this.f62950k;
            if (note != null && !TextUtils.isEmpty(note.getNotebookCid())) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.f62964r = createCooperateNoteEditorFragment.f62966s.m67176C(CreateCooperateNoteEditorFragment.this.f62950k.getNotebookCid());
            }
            if (CreateCooperateNoteEditorFragment.this.f62964r != null) {
                if (CreateCooperateNoteEditorFragment.this.f62964r.getCategory() == 6) {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment2.f62969t1 = createCooperateNoteEditorFragment2.f62964r;
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment3.f62967s1 = createCooperateNoteEditorFragment3.m68404Ub(createCooperateNoteEditorFragment3.f62964r);
                    if (CreateCooperateNoteEditorFragment.this.f62967s1 != null) {
                        String pcid = CreateCooperateNoteEditorFragment.this.f62967s1.getPcid();
                        if (TextUtils.isEmpty(pcid)) {
                            CreateCooperateNoteEditorFragment.this.f62964r = null;
                        } else {
                            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment4 = CreateCooperateNoteEditorFragment.this;
                            createCooperateNoteEditorFragment4.f62964r = createCooperateNoteEditorFragment4.f62966s.m67176C(pcid);
                        }
                    }
                    if (!CreateCooperateNoteEditorFragment.this.f62972v) {
                        if (CreateCooperateNoteEditorFragment.this.f62969t1 != null) {
                            double unused = CreateCooperateNoteEditorFragment.this.f62973v1;
                        }
                    } else {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment5 = CreateCooperateNoteEditorFragment.this;
                        Note note2 = createCooperateNoteEditorFragment5.f62950k;
                        if (note2 != null) {
                            createCooperateNoteEditorFragment5.f62973v1 = note2.getSort();
                        }
                    }
                } else if (CreateCooperateNoteEditorFragment.this.f62964r.getCategory() == 5) {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment6 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment6.f62967s1 = createCooperateNoteEditorFragment6.f62964r;
                    if (TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62967s1.getPcid())) {
                        CreateCooperateNoteEditorFragment.this.f62964r = null;
                    } else {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment7 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment7.f62964r = createCooperateNoteEditorFragment7.f62966s.m67176C(CreateCooperateNoteEditorFragment.this.f62967s1.getPcid());
                    }
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment8 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment8.f62969t1 = createCooperateNoteEditorFragment8.f62966s.m67174A(CreateCooperateNoteEditorFragment.this.f62967s1.getCid());
                    if (!CreateCooperateNoteEditorFragment.this.f62972v) {
                        if (CreateCooperateNoteEditorFragment.this.f62969t1 != null) {
                            double unused2 = CreateCooperateNoteEditorFragment.this.f62973v1;
                        }
                    } else {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment9 = CreateCooperateNoteEditorFragment.this;
                        Note note3 = createCooperateNoteEditorFragment9.f62950k;
                        if (note3 != null) {
                            createCooperateNoteEditorFragment9.f62973v1 = note3.getSort();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM68436a = m68436a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM68436a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$b */
    public class C17502b implements Observer<Void> {
        public C17502b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$b0 */
    public class ViewOnClickListenerC17503b0 implements View.OnClickListener {
        public ViewOnClickListenerC17503b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateCooperateNoteEditorFragment.this.m68290Rc(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$c */
    public class C17504c implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f62986a;

        /* renamed from: b */
        public final /* synthetic */ boolean f62987b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$c$a */
        public class a implements Observer<Boolean> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean aBoolean) {
                if (aBoolean != null && aBoolean.booleanValue()) {
                    C17353h.m67404p(CreateCooperateNoteEditorFragment.this.f62956n).m67411r();
                }
                CreateCooperateNoteEditorFragment.this.f26984e.finish();
            }
        }

        public C17504c(final EditorData val$editorData, final boolean val$isRecoding) {
            this.f62986a = val$editorData;
            this.f62987b = val$isRecoding;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            createCooperateNoteEditorFragment.f62944g1 = true;
            createCooperateNoteEditorFragment.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.m68358rc(this.f62986a, false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1);
            CreateCooperateNoteEditorFragment.this.m68358rc(this.f62986a, this.f62987b);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
            CreateCooperateNoteEditorFragment.this.f62948j.m29990fb();
            try {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.m68424n9(createCooperateNoteEditorFragment.f62950k).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$c0 */
    public class C17505c0 implements InterfaceC40498c<ArrayList<NoteBook>> {
        public C17505c0() {
        }

        /* renamed from: a */
        public ArrayList<NoteBook> m68439a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayList = new ArrayList<>(CreateCooperateNoteEditorFragment.this.f62966s.m67183J());
            if (!arrayList.isEmpty()) {
                NoteBook noteBook = new NoteBook();
                noteBook.setCid("");
                noteBook.setOpenedState(-1);
                noteBook.setName(CreateCooperateNoteEditorFragment.this.getString(C8207R.string.comment_root_folder));
                arrayList.add(0, noteBook);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayListM68439a = m68439a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM68439a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$d */
    public class C17506d implements Observer<Void> {
        public C17506d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$d0 */
    public class C17507d0 implements InterfaceC40499d<ArrayList<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f62992a;

        public C17507d0(final boolean val$isEmptyLoad) {
            this.f62992a = val$isEmptyLoad;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteBook> noteBookArrayList) {
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f62956n)) {
                return;
            }
            if (noteBookArrayList != null && noteBookArrayList.size() > 0) {
                CreateCooperateNoteEditorFragment.this.m68414Zc();
                C16969g.m65746l().m65766m();
                return;
            }
            if (this.f62992a) {
                CreateCooperateNoteEditorFragment.this.m68299Uc();
            } else {
                CreateCooperateNoteEditorFragment.this.f62970u = false;
                CreateCooperateNoteEditorFragment.this.m68414Zc();
            }
            CreateCooperateNoteEditorFragment.this.f62934Z0.setClickable(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$e */
    public class C17508e implements Observer<Void> {
        public C17508e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$e0 */
    public class C17509e0 implements InterfaceC40499d {
        public C17509e0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            CreateCooperateNoteEditorFragment.this.m68329hc(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$f */
    public class C17510f implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f62996a;

        /* renamed from: b */
        public final /* synthetic */ boolean f62997b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$f$a */
        public class a implements Observer<Void> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Void unused) {
                C17353h.m67404p(CreateCooperateNoteEditorFragment.this.f62956n).m67411r();
                CreateCooperateNoteEditorFragment.this.f26984e.finish();
            }
        }

        public C17510f(final EditorData val$editorData, final boolean val$isRecoding) {
            this.f62996a = val$editorData;
            this.f62997b = val$isRecoding;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            createCooperateNoteEditorFragment.f62944g1 = true;
            createCooperateNoteEditorFragment.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.m68358rc(this.f62996a, false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1);
            CreateCooperateNoteEditorFragment.this.m68358rc(this.f62996a, this.f62997b);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
            CreateCooperateNoteEditorFragment.this.f62948j.m29990fb();
            try {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.m68383Ac(createCooperateNoteEditorFragment.f62950k, false).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$f0 */
    public class C17511f0 implements NoteCreateDialog.InterfaceC18840m {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$f0$a */
        public class a implements C18504e.d {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$f0$a$a, reason: collision with other inner class name */
            public class C42115a implements InterfaceC24110v {
                public C42115a() {
                }

                @Override // com.chaoxing.study.account.InterfaceC24110v
                /* renamed from: a */
                public void mo30046a() {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = createCooperateNoteEditorFragment.f62948j;
                    if (newCommonHtmlEditorFragment != null) {
                        newCommonHtmlEditorFragment.m30011pc(createCooperateNoteEditorFragment.f62969t1);
                    }
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment2.f62948j;
                    if (newCommonHtmlEditorFragment2 != null) {
                        newCommonHtmlEditorFragment2.m30002mc(createCooperateNoteEditorFragment2.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
                    }
                    CreateCooperateNoteEditorFragment.this.m68412Yc();
                }
            }

            public a() {
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: a */
            public void mo57058a(Group group, boolean success) {
                CreateCooperateNoteEditorFragment.this.f62909H1.dismiss();
                if (success) {
                    CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
                    CreateCooperateNoteEditorFragment.this.f26984e.finish();
                }
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: b */
            public void mo57059b(NoteBook noteBook, boolean success) {
                if (success) {
                    if (TextUtils.equals(noteBook.getCid(), "-1") || TextUtils.isEmpty(noteBook.getCid())) {
                        CreateCooperateNoteEditorFragment.this.f62964r = null;
                    } else {
                        CreateCooperateNoteEditorFragment.this.f62964r = noteBook;
                    }
                    CreateCooperateNoteEditorFragment.this.f62969t1 = null;
                    if (CreateCooperateNoteEditorFragment.this.f62964r == null) {
                        CreateCooperateNoteEditorFragment.this.f62967s1 = null;
                        CreateCooperateNoteEditorFragment.this.f62969t1 = null;
                        CreateCooperateNoteEditorFragment.this.f62950k.setTag(null);
                        CreateCooperateNoteEditorFragment.this.f62950k.setNotebookCid("");
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = createCooperateNoteEditorFragment.f62948j;
                        if (newCommonHtmlEditorFragment != null) {
                            newCommonHtmlEditorFragment.m30011pc(createCooperateNoteEditorFragment.f62964r);
                        }
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment2.f62948j;
                        if (newCommonHtmlEditorFragment2 != null) {
                            newCommonHtmlEditorFragment2.m30002mc(createCooperateNoteEditorFragment2.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
                        }
                        CreateCooperateNoteEditorFragment.this.m68412Yc();
                    } else if (CreateCooperateNoteEditorFragment.this.f62964r.getCategory() == 5) {
                        CreateCooperateNoteEditorFragment.this.f62967s1 = noteBook;
                        CreateCooperateNoteEditorFragment.this.m68420fc(null, new C42115a());
                    } else if (CreateCooperateNoteEditorFragment.this.f62964r.getCategory() == 6 && CreateCooperateNoteEditorFragment.this.f62964r.getParent() != null && CreateCooperateNoteEditorFragment.this.f62964r.getParent().getCategory() == 5) {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment3.f62967s1 = createCooperateNoteEditorFragment3.f62964r.getParent();
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment4 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment4.f62969t1 = createCooperateNoteEditorFragment4.f62964r;
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment5 = CreateCooperateNoteEditorFragment.this;
                        if (createCooperateNoteEditorFragment5.f62950k != null) {
                            if (!TextUtils.isEmpty(createCooperateNoteEditorFragment5.f62969t1.getTag())) {
                                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment6 = CreateCooperateNoteEditorFragment.this;
                                createCooperateNoteEditorFragment6.f62950k.setTag(createCooperateNoteEditorFragment6.f62969t1.getTag());
                            }
                            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment7 = CreateCooperateNoteEditorFragment.this;
                            createCooperateNoteEditorFragment7.f62950k.setNotebookCid(createCooperateNoteEditorFragment7.f62969t1.getCid());
                        }
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment8 = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = createCooperateNoteEditorFragment8.f62948j;
                        if (newCommonHtmlEditorFragment3 != null) {
                            newCommonHtmlEditorFragment3.m30011pc(createCooperateNoteEditorFragment8.f62969t1);
                        }
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment9 = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment4 = createCooperateNoteEditorFragment9.f62948j;
                        if (newCommonHtmlEditorFragment4 != null) {
                            newCommonHtmlEditorFragment4.m30002mc(createCooperateNoteEditorFragment9.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
                        }
                        CreateCooperateNoteEditorFragment.this.m68412Yc();
                    } else {
                        CreateCooperateNoteEditorFragment.this.f62967s1 = null;
                        CreateCooperateNoteEditorFragment.this.f62969t1 = null;
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment10 = CreateCooperateNoteEditorFragment.this;
                        if (createCooperateNoteEditorFragment10.f62950k != null) {
                            if (!TextUtils.isEmpty(createCooperateNoteEditorFragment10.f62964r.getTag())) {
                                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment11 = CreateCooperateNoteEditorFragment.this;
                                createCooperateNoteEditorFragment11.f62950k.setTag(createCooperateNoteEditorFragment11.f62964r.getTag());
                            }
                            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment12 = CreateCooperateNoteEditorFragment.this;
                            createCooperateNoteEditorFragment12.f62950k.setNotebookCid(createCooperateNoteEditorFragment12.f62964r.getCid());
                        }
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment13 = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment5 = createCooperateNoteEditorFragment13.f62948j;
                        if (newCommonHtmlEditorFragment5 != null) {
                            newCommonHtmlEditorFragment5.m30011pc(createCooperateNoteEditorFragment13.f62964r);
                        }
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment14 = CreateCooperateNoteEditorFragment.this;
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment6 = createCooperateNoteEditorFragment14.f62948j;
                        if (newCommonHtmlEditorFragment6 != null) {
                            newCommonHtmlEditorFragment6.m30002mc(createCooperateNoteEditorFragment14.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
                        }
                        CreateCooperateNoteEditorFragment.this.m68412Yc();
                    }
                }
                CreateCooperateNoteEditorFragment.this.f62909H1.dismiss();
            }
        }

        public C17511f0() {
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: a */
        public void mo68444a(final ForwardHistory forwardHistory) {
            C18504e.m72610d(CreateCooperateNoteEditorFragment.this.f26984e, CreateCooperateNoteEditorFragment.this, forwardHistory, new a(), true);
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: b */
        public void mo68445b() {
            CreateCooperateNoteEditorFragment.this.m68317cc();
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: c */
        public void mo68446c() {
            CreateCooperateNoteEditorFragment.this.m68270Jc();
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: d */
        public void mo68447d() {
            CreateCooperateNoteEditorFragment.this.m68399Qb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$g */
    public class C17512g implements Observer<Void> {
        public C17512g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            C17353h.m67404p(CreateCooperateNoteEditorFragment.this.f62956n).m67411r();
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$g0 */
    public class C17513g0 implements InterfaceC40498c<Boolean> {
        public C17513g0() {
        }

        /* renamed from: a */
        public Boolean m68449a() {
            Note noteM67335w;
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            if (createCooperateNoteEditorFragment.f62901D1) {
                createCooperateNoteEditorFragment.f62964r = createCooperateNoteEditorFragment.m68422jc();
            }
            if (CreateCooperateNoteEditorFragment.this.f62903E1 != null) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment2.f62902E = createCooperateNoteEditorFragment2.m68435zc(createCooperateNoteEditorFragment2.f62903E1);
            }
            Note note = CreateCooperateNoteEditorFragment.this.f62950k;
            if (note != null && note.isCooperate()) {
                if (TextUtils.equals(CreateCooperateNoteEditorFragment.this.f62979y1, AccountManager.m97946E().m97969F().getPuid()) && TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62950k.getAdditionCoopResource()) && (noteM67335w = C17337i.m67293t(CreateCooperateNoteEditorFragment.this.f62956n).m67335w(CreateCooperateNoteEditorFragment.this.f62950k.getCid())) != null && !TextUtils.isEmpty(noteM67335w.getAdditionCoopResource())) {
                    CreateCooperateNoteEditorFragment.this.f62950k = noteM67335w;
                }
            } else if (CreateCooperateNoteEditorFragment.this.f62894A1) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
                Note note2 = createCooperateNoteEditorFragment3.f62950k;
                if (note2 != null) {
                    createCooperateNoteEditorFragment3.f62947i1 = note2.getCid();
                }
                if (!TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62947i1)) {
                    Note noteM67271v = C17335g.m67238p(CreateCooperateNoteEditorFragment.this.f26984e).m67271v(CreateCooperateNoteEditorFragment.this.f62947i1);
                    if (noteM67271v == null) {
                        noteM67271v = C17337i.m67293t(CreateCooperateNoteEditorFragment.this.f62956n).m67335w(CreateCooperateNoteEditorFragment.this.f62947i1);
                    }
                    if (noteM67271v != null) {
                        CreateCooperateNoteEditorFragment.this.f62950k = noteM67271v;
                    }
                }
            } else {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment4 = CreateCooperateNoteEditorFragment.this;
                if (createCooperateNoteEditorFragment4.f62950k == null && !TextUtils.isEmpty(createCooperateNoteEditorFragment4.f62947i1)) {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment5 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment5.f62950k = C17337i.m67293t(createCooperateNoteEditorFragment5.f62956n).m67335w(CreateCooperateNoteEditorFragment.this.f62947i1);
                }
            }
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment6 = CreateCooperateNoteEditorFragment.this;
            Note note3 = createCooperateNoteEditorFragment6.f62950k;
            List<Note> listM67267r = null;
            Note noteM67271v2 = null;
            if (note3 != null) {
                note3.getEditorData();
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment7 = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment7.f62968t = (Note) C22765e0.m91329a(createCooperateNoteEditorFragment7.f62950k);
                CreateCooperateNoteEditorFragment.this.f62972v = true;
                if (CreateCooperateNoteEditorFragment.this.f62950k.getEditStatus() == 5) {
                    CreateCooperateNoteEditorFragment.this.f62907G1 = true;
                } else {
                    String cid = CreateCooperateNoteEditorFragment.this.f62950k.getCid();
                    if (CreateCooperateNoteEditorFragment.this.f62894A1) {
                        noteM67271v2 = CreateCooperateNoteEditorFragment.this.f62954m.m67271v(cid);
                    }
                    if (noteM67271v2 != null && noteM67271v2.getUpdateTime() > CreateCooperateNoteEditorFragment.this.f62950k.getUpdateTime()) {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment8 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment8.f62950k = noteM67271v2;
                        createCooperateNoteEditorFragment8.f62907G1 = true;
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment9 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment9.f62968t = (Note) C22765e0.m91329a(createCooperateNoteEditorFragment9.f62950k);
                    } else {
                        CreateCooperateNoteEditorFragment.this.f62950k.setCid(cid);
                        if (CreateCooperateNoteEditorFragment.this.f62950k.getEditorData() != null) {
                            CreateCooperateNoteEditorFragment.this.f62950k.setEditorId(cid);
                            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setId(cid);
                        }
                    }
                    CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
                }
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            if (createCooperateNoteEditorFragment6.f62913K) {
                listM67267r = CreateCooperateNoteEditorFragment.this.f62954m.m67267r(5, CreateCooperateNoteEditorFragment.this.f62908H);
            }
            if (listM67267r != null && !listM67267r.isEmpty()) {
                CreateCooperateNoteEditorFragment.this.f62950k = listM67267r.get(0);
                CreateCooperateNoteEditorFragment.this.f62907G1 = true;
            }
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment10 = CreateCooperateNoteEditorFragment.this;
            if (createCooperateNoteEditorFragment10.f62950k == null) {
                createCooperateNoteEditorFragment10.f62950k = new Note();
                if (!TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62947i1)) {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment11 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment11.f62950k.setCid(createCooperateNoteEditorFragment11.f62947i1);
                } else {
                    CreateCooperateNoteEditorFragment.this.f62950k.setCid(UUID.randomUUID().toString());
                }
                CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
            }
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment12 = CreateCooperateNoteEditorFragment.this;
            createCooperateNoteEditorFragment12.f62950k.setRelationId(createCooperateNoteEditorFragment12.f62908H);
            CreateCooperateNoteEditorFragment.this.f62972v = false;
            if (CreateCooperateNoteEditorFragment.this.f62950k.getEditorData() == null) {
                EditorData editorData = new EditorData();
                editorData.setId(CreateCooperateNoteEditorFragment.this.f62950k.getCid());
                CreateCooperateNoteEditorFragment.this.f62950k.setEditorData(editorData);
            }
            if (CreateCooperateNoteEditorFragment.this.f62907G1) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment13 = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment13.f62968t = (Note) C22765e0.m91329a(createCooperateNoteEditorFragment13.f62950k);
            }
            Boolean bool2 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM68449a = m68449a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68449a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$h */
    public class C17514h implements InterfaceC40499d<NoteSaveResult> {

        /* renamed from: a */
        public final /* synthetic */ Note f63005a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63006b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63007c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$h$a */
        public class a implements InterfaceC40499d<TData<String>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<String> data) {
                CreateCooperateNoteEditorFragment.this.m68403Tc(data);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public C17514h(final Note val$note, final boolean val$sync, final boolean val$isAutoSave) {
            this.f63005a = val$note;
            this.f63006b = val$sync;
            this.f63007c = val$isAutoSave;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteSaveResult noteSaveResult) {
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f62956n)) {
                return;
            }
            CreateCooperateNoteEditorFragment.this.m68387Fc("-----saveNote---onPostExecute-----------------------");
            if (this.f63005a.getEditStatus() == 2) {
                CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                CreateCooperateNoteEditorFragment.this.m68387Fc("-----saveNote---onPostExecute1--note.getEditStatus() == 2");
                CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                return;
            }
            if (!noteSaveResult.isSaveSuccess() && this.f63006b) {
                if (CreateCooperateNoteEditorFragment.this.f62937b0) {
                    C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f62956n, "教案提交失败，请稍后再试").m23623s();
                } else {
                    C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f62956n, "笔记入库失败，请稍后再试").m23623s();
                }
                CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                CreateCooperateNoteEditorFragment.this.m68387Fc("-----saveNote---onPostExecute2--!aVoid && sync------------");
                CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                return;
            }
            String newCid = noteSaveResult.getNewCid();
            CreateCooperateNoteEditorFragment.this.m68408Wc();
            CreateCooperateNoteEditorFragment.this.m68406Vc();
            if (!this.f63006b) {
                if (this.f63007c) {
                    return;
                }
                CreateCooperateNoteEditorFragment.this.m68387Fc("-----saveNote---onPostExecute--!sync && !isAutoSave------------");
                C17353h.m67404p(CreateCooperateNoteEditorFragment.this.getContext()).m67411r();
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                InterfaceC17543v0 interfaceC17543v0 = createCooperateNoteEditorFragment.f62957n1;
                if (interfaceC17543v0 != null) {
                    interfaceC17543v0.m68471i0();
                    return;
                } else {
                    createCooperateNoteEditorFragment.f26984e.finish();
                    return;
                }
            }
            CreateCooperateNoteEditorFragment.this.m68401Rb(this.f63005a);
            if (TextUtils.equals(C7685b.m29117f(CreateCooperateNoteEditorFragment.this.f62956n).m29132g(), this.f63005a.getCid())) {
                C7685b.m29117f(CreateCooperateNoteEditorFragment.this.f62956n).m29129c();
            }
            if (!TextUtils.isEmpty(newCid)) {
                this.f63005a.setCid(newCid);
                this.f63005a.setEditorId(newCid);
                if (this.f63005a.getEditorData() != null) {
                    this.f63005a.getEditorData().setId(newCid);
                }
            }
            if (this.f63005a.getEditStatus() != 0) {
                C17373o.m67576n(CreateCooperateNoteEditorFragment.this.f62956n).m67579j(this.f63005a.getCid(), new a());
                if (CreateCooperateNoteEditorFragment.this.f62937b0 || ((CreateCooperateNoteEditorFragment.this.f62914L && CreateCooperateNoteEditorFragment.this.f62958o != C10883e.f36814A) || CreateCooperateNoteEditorFragment.this.f62899C1)) {
                    CreateCooperateNoteEditorFragment.this.f62916N.setText(CreateCooperateNoteEditorFragment.this.getString(C8207R.string.note_isending));
                    return;
                }
            }
            if (CreateCooperateNoteEditorFragment.this.f62914L || (CreateCooperateNoteEditorFragment.this.f62958o == C10883e.f36814A && CreateCooperateNoteEditorFragment.this.f62900D != 21 && (CreateCooperateNoteEditorFragment.this.f62964r == null || CreateCooperateNoteEditorFragment.this.f62964r.getOpenedState() == 0))) {
                CreateCooperateNoteEditorFragment.this.m68396Oc();
            }
            if (CreateCooperateNoteEditorFragment.this.f62958o == C10883e.f36814A) {
                NoteInfo noteInfoM68393Nb = CreateCooperateNoteEditorFragment.this.m68393Nb(this.f63005a);
                if (!CreateCooperateNoteEditorFragment.this.f62972v) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68393Nb, true));
                } else if (CreateCooperateNoteEditorFragment.this.f62958o == C10883e.f36814A && CreateCooperateNoteEditorFragment.this.f62972v) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68393Nb, false));
                }
            }
            if (CreateCooperateNoteEditorFragment.this.f62958o == C10883e.f36861j) {
                C6518a.m23605j(CreateCooperateNoteEditorFragment.this.f62956n, C8207R.string.forward_successful).m23623s();
            }
            CreateCooperateNoteEditorFragment.this.m68386Ec(this.f63005a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$h0 */
    public class DialogInterfaceOnDismissListenerC17515h0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC17515h0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (CreateCooperateNoteEditorFragment.this.isAdded()) {
                CreateCooperateNoteEditorFragment.this.m68414Zc();
                CreateCooperateNoteEditorFragment.this.f62932Y0.setText(CreateCooperateNoteEditorFragment.this.getString(C8207R.string.create_group_complete));
                CreateCooperateNoteEditorFragment.this.f62932Y0.setTextColor(CreateCooperateNoteEditorFragment.this.f62923T);
                CreateCooperateNoteEditorFragment.this.m68247Cc();
                CreateCooperateNoteEditorFragment.this.f62909H1 = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$i */
    public class C17516i implements InterfaceC40498c<NoteSaveResult> {

        /* renamed from: a */
        public final /* synthetic */ Note f63011a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63012b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63013c;

        /* renamed from: a */
        public NoteSaveResult m68452a() {
            boolean zM67295F;
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteSaveResult noteSaveResult = new NoteSaveResult();
            boolean z11 = true;
            if (this.f63011a.getEditStatus() != 2) {
                if (this.f63012b || CreateCooperateNoteEditorFragment.this.f62977x1) {
                    if (CreateCooperateNoteEditorFragment.this.f62950k.getEditStatus() == 5) {
                        if (!CreateCooperateNoteEditorFragment.this.f62972v || CreateCooperateNoteEditorFragment.this.f62907G1) {
                            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(3);
                        } else {
                            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(1);
                        }
                    }
                    EditorData editorData = CreateCooperateNoteEditorFragment.this.f62950k.getEditorData();
                    if (editorData != null) {
                        editorData.setId(CreateCooperateNoteEditorFragment.this.f62950k.getCid());
                        CreateCooperateNoteEditorFragment.this.f62950k.setEditorData(editorData);
                        Note note = CreateCooperateNoteEditorFragment.this.f62950k;
                        note.setEditorId(note.getCid());
                    }
                    this.f63011a.setRelationId("");
                }
                if (this.f63013c) {
                    if (CreateCooperateNoteEditorFragment.this.f62977x1) {
                        this.f63011a.setIsNormalSave(0);
                    } else {
                        this.f63011a.setIsNormalSave(1);
                    }
                    C6335d.m22919d().mo22935D("-----saveNote-----IsNormalSave----1");
                } else {
                    this.f63011a.setIsNormalSave(0);
                    C6335d.m22919d().mo22935D("-----saveNote-----IsNormalSave----0");
                }
                if (this.f63011a.getEditorData() == null || !(this.f63011a.getEditorData() == null || TextUtils.isEmpty(this.f63011a.getContent()) || !TextUtils.isEmpty(this.f63011a.getEditorData().getContent()))) {
                    C6335d.m22917b().m22960c("-----saveNote-----doInBackground-----content==" + this.f63011a.getContent() + "----" + this.f63011a.getEditorData().getContent());
                    zM67295F = false;
                } else if (this.f63012b) {
                    if (!TextUtils.isEmpty(this.f63011a.getExtension())) {
                        try {
                            JSONObject jSONObject = new JSONObject(this.f63011a.getExtension());
                            if (jSONObject.has("subjectNoteBook")) {
                                jSONObject.remove("subjectNoteBook");
                            }
                            this.f63011a.setExtension(jSONObject.toString());
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (CreateCooperateNoteEditorFragment.this.f62972v && CreateCooperateNoteEditorFragment.this.f62907G1) {
                        C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----true");
                        if (CreateCooperateNoteEditorFragment.this.f62952l.m67326m(this.f63011a.getCid())) {
                            zM67295F = CreateCooperateNoteEditorFragment.this.f62952l.m67295F(this.f63011a);
                        } else {
                            Note note2 = (Note) C22765e0.m91329a(this.f63011a);
                            String string = UUID.randomUUID().toString();
                            C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----true---cid=" + string);
                            note2.setCid(string);
                            if (note2.getEditorData() != null) {
                                note2.getEditorData().setId(string);
                            }
                            note2.setEditorId(string);
                            noteSaveResult.setNewCid(string);
                            zM67295F = CreateCooperateNoteEditorFragment.this.f62952l.m67295F(note2);
                        }
                    } else {
                        C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----false");
                        zM67295F = CreateCooperateNoteEditorFragment.this.f62952l.m67295F(this.f63011a);
                    }
                    C6335d.m22919d().mo22935D("-----saveNote-----insertOrUpdate----");
                } else {
                    if (CreateCooperateNoteEditorFragment.this.f62977x1) {
                        if (!TextUtils.isEmpty(this.f63011a.getExtension())) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(this.f63011a.getExtension());
                                if (jSONObject2.has("subjectNoteBook")) {
                                    jSONObject2.remove("subjectNoteBook");
                                }
                                this.f63011a.setExtension(jSONObject2.toString());
                            } catch (JSONException e12) {
                                e12.printStackTrace();
                            }
                        }
                        zM67295F = CreateCooperateNoteEditorFragment.this.f62952l.m67295F(this.f63011a);
                    } else {
                        Note note3 = (Note) C22765e0.m91329a(this.f63011a);
                        note3.setIsSync(0);
                        if (CreateCooperateNoteEditorFragment.this.f62969t1 != null && CreateCooperateNoteEditorFragment.this.f62967s1 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            if (!TextUtils.isEmpty(note3.getExtension())) {
                                try {
                                    jSONObject3 = new JSONObject(note3.getExtension());
                                } catch (JSONException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            CreateCooperateNoteEditorFragment.this.f62969t1.setParent(CreateCooperateNoteEditorFragment.this.f62967s1);
                            try {
                                jSONObject3.put("subjectNoteBook", new JSONObject(C41243d.m166798a().m107913D(CreateCooperateNoteEditorFragment.this.f62969t1)));
                            } catch (JSONException e14) {
                                e14.printStackTrace();
                            }
                            note3.setExtension(jSONObject3.toString());
                        } else if (!TextUtils.isEmpty(this.f63011a.getExtension())) {
                            try {
                                JSONObject jSONObject4 = new JSONObject(this.f63011a.getExtension());
                                if (jSONObject4.has("subjectNoteBook")) {
                                    jSONObject4.remove("subjectNoteBook");
                                }
                                this.f63011a.setExtension(jSONObject4.toString());
                            } catch (JSONException e15) {
                                e15.printStackTrace();
                            }
                        }
                        zM67295F = CreateCooperateNoteEditorFragment.this.f62954m.m67243F(note3);
                    }
                    C6335d.m22919d().mo22935D("-----saveNote-----insertOrUpdateDraft----");
                }
                if (CreateCooperateNoteEditorFragment.this.f62937b0) {
                    C6335d.m22919d().mo22935D("-----saveNote-----doInBackground---------isFromClass");
                    noteSaveResult.setSaveSuccess(zM67295F);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return noteSaveResult;
                }
                NoteBook noteBook = CreateCooperateNoteEditorFragment.this.f62964r;
                if (noteBook == null) {
                    noteBook = new NoteBook();
                    noteBook.setCid("");
                    noteBook.setName("根目录");
                    noteBook.setOpenedState(0);
                    noteBook.setOperable(1);
                    noteBook.setDisplayable(1);
                }
                CreateCooperateNoteEditorFragment.this.m68389Ic(noteBook);
                z11 = zM67295F;
            }
            noteSaveResult.setSaveSuccess(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteSaveResult;
        }

        public C17516i(final Note val$note, final boolean val$sync, final boolean val$isAutoSave) {
            this.f63011a = val$note;
            this.f63012b = val$sync;
            this.f63013c = val$isAutoSave;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteSaveResult doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteSaveResult noteSaveResultM68452a = m68452a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteSaveResultM68452a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$i0 */
    public class C17517i0 implements Observer<NoteBook> {
        public C17517i0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(CreateCooperateNoteEditorFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = null;
            }
            intent.putExtra("isAddRecent", true);
            intent.putExtra("pNoteBook", noteBook);
            CreateCooperateNoteEditorFragment.this.startActivityForResult(intent, 590);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$j */
    public class C17518j implements Observer<Void> {
        public C17518j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            C17353h.m67404p(CreateCooperateNoteEditorFragment.this.getContext()).m67411r();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$j0 */
    public class C17519j0 implements C14123t.a {
        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C18504e.m72608b(CreateCooperateNoteEditorFragment.this.f26984e, CreateCooperateNoteEditorFragment.this, selectedGroup.get(0));
            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }

        public C17519j0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C18504e.m72608b(CreateCooperateNoteEditorFragment.this.f26984e, CreateCooperateNoteEditorFragment.this, selectedGroup.get(0));
            CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$k */
    public class C17520k implements CToolbar.InterfaceC8173c {
        public C17520k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CreateCooperateNoteEditorFragment.this.f62926V0.getLeftAction()) {
                CreateCooperateNoteEditorFragment.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$k0 */
    public class C17521k0 implements InterfaceC24110v {
        public C17521k0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = createCooperateNoteEditorFragment.f62948j;
            if (newCommonHtmlEditorFragment != null) {
                newCommonHtmlEditorFragment.m30011pc(createCooperateNoteEditorFragment.f62969t1);
            }
            CreateCooperateNoteEditorFragment.this.m68412Yc();
            CreateCooperateNoteEditorFragment.this.m68414Zc();
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment2.f62948j;
            if (newCommonHtmlEditorFragment2 != null) {
                newCommonHtmlEditorFragment2.m30002mc(createCooperateNoteEditorFragment2.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$l */
    public class C17522l implements InterfaceC40499d<Note> {
        public C17522l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note == null) {
                CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
            } else if (CreateCooperateNoteEditorFragment.this.f62972v) {
                CreateCooperateNoteEditorFragment.this.m68410Xc(note, 0);
            } else {
                CreateCooperateNoteEditorFragment.this.m68425nc(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
            CreateCooperateNoteEditorFragment.this.m68395Ob(true);
            C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$l0 */
    public class C17523l0 implements InterfaceC24110v {
        public C17523l0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = createCooperateNoteEditorFragment.f62948j;
            if (newCommonHtmlEditorFragment != null) {
                newCommonHtmlEditorFragment.m30011pc(createCooperateNoteEditorFragment.f62969t1);
            }
            CreateCooperateNoteEditorFragment.this.m68412Yc();
            CreateCooperateNoteEditorFragment.this.m68414Zc();
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment2.f62948j;
            if (newCommonHtmlEditorFragment2 != null) {
                newCommonHtmlEditorFragment2.m30002mc(createCooperateNoteEditorFragment2.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$m */
    public class C17524m implements InterfaceC40498c<Note> {
        public C17524m() {
        }

        /* renamed from: a */
        public Note m68456a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29099m = C7684a.m29093o(CreateCooperateNoteEditorFragment.this.f62956n).m29099m(CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().getContent());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setContent(strM29099m);
            Note note = CreateCooperateNoteEditorFragment.this.f62950k;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM68456a = m68456a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM68456a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$m0 */
    public class C17525m0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f63023a;

        public C17525m0(final InterfaceC24110v val$operable) {
            this.f63023a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            InterfaceC24110v interfaceC24110v = this.f63023a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$n */
    public class C17526n implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$n$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63026a;

            public a(final TData val$data) {
                this.f63026a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateCooperateNoteEditorFragment.this.f62956n).m67579j(CreateCooperateNoteEditorFragment.this.f62950k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63026a.getData());
                CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                EventBus.getDefault().post(new C32541b0(null, null));
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                InterfaceC17543v0 interfaceC17543v0 = createCooperateNoteEditorFragment.f62957n1;
                if (interfaceC17543v0 != null) {
                    interfaceC17543v0.m68471i0();
                } else {
                    createCooperateNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17526n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    TData<String> tData = apiResponse.f125855c;
                    if (tData == null || tData.getResult() != 1) {
                        FragmentActivity fragmentActivity = CreateCooperateNoteEditorFragment.this.f26984e;
                        if (tData == null) {
                            errorMsg = C40266a.f146609h;
                        } else {
                            errorMsg = tData.getErrorMsg();
                        }
                        C6518a.m23606k(fragmentActivity, errorMsg).m23623s();
                        return;
                    }
                    try {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment.m68384Bc(createCooperateNoteEditorFragment.f62950k).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, apiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$n0 */
    public class C17527n0 implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63028a;

        public C17527n0(final NoteBook val$mChildNoteBook) {
            this.f63028a = val$mChildNoteBook;
        }

        /* renamed from: a */
        public NoteBook m68459a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62967s1.getPcid())) {
                CreateCooperateNoteEditorFragment.this.f62964r = null;
            } else {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.f62964r = createCooperateNoteEditorFragment.f62966s.m67176C(CreateCooperateNoteEditorFragment.this.f62967s1.getPcid());
            }
            NoteBook noteBook = this.f63028a;
            if (noteBook != null) {
                CreateCooperateNoteEditorFragment.this.f62969t1 = noteBook;
            } else {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment2.f62969t1 = createCooperateNoteEditorFragment2.f62966s.m67174A(CreateCooperateNoteEditorFragment.this.f62967s1.getCid());
            }
            if (CreateCooperateNoteEditorFragment.this.f62969t1 != null) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
                if (createCooperateNoteEditorFragment3.f62950k != null) {
                    if (!TextUtils.isEmpty(createCooperateNoteEditorFragment3.f62969t1.getTag())) {
                        CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment4 = CreateCooperateNoteEditorFragment.this;
                        createCooperateNoteEditorFragment4.f62950k.setTag(createCooperateNoteEditorFragment4.f62969t1.getTag());
                    }
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment5 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment5.f62950k.setNotebookCid(createCooperateNoteEditorFragment5.f62969t1.getCid());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM68459a = m68459a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM68459a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$o */
    public class C17528o implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Note f63030a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$o$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63032a;

            public a(final TData val$data) {
                this.f63032a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateCooperateNoteEditorFragment.this.f62956n).m67579j(CreateCooperateNoteEditorFragment.this.f62950k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63032a.getData());
                CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                EventBus.getDefault().post(new C32541b0(null, null));
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                InterfaceC17543v0 interfaceC17543v0 = createCooperateNoteEditorFragment.f62957n1;
                if (interfaceC17543v0 != null) {
                    interfaceC17543v0.m68471i0();
                } else {
                    createCooperateNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17528o(final Note val$note) {
            this.f63030a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        try {
                            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                            createCooperateNoteEditorFragment.m68384Bc(createCooperateNoteEditorFragment.f62950k).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                            return;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            return;
                        }
                    }
                    if (tData == null || tData.getResult() != 2) {
                        FragmentActivity fragmentActivity = CreateCooperateNoteEditorFragment.this.f26984e;
                        if (tData == null) {
                            errorMsg = "更新失败";
                        } else {
                            errorMsg = tData.getErrorMsg();
                        }
                        C6518a.m23606k(fragmentActivity, errorMsg).m23623s();
                        return;
                    }
                    C8162a.m31301a(CreateCooperateNoteEditorFragment.this.f62934Z0);
                    CreateCooperateNoteEditorFragment.this.m68402Sc(this.f63030a, tData.getMsg());
                    return;
                }
                if (apiResponse.m132373d()) {
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, apiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$o0 */
    public class RunnableC17529o0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17529o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C8162a.m31301a(CreateCooperateNoteEditorFragment.this.f26984e.getCurrentFocus());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$p */
    public class DialogInterfaceOnClickListenerC17530p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f63034a;

        public DialogInterfaceOnClickListenerC17530p(final Note val$note) {
            this.f63034a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateCooperateNoteEditorFragment.this.m68410Xc(this.f63034a, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$p0 */
    public class ViewOnClickListenerC17531p0 implements View.OnClickListener {
        public ViewOnClickListenerC17531p0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateCooperateNoteEditorFragment.this.m68397Pb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$q */
    public class C17532q implements InterfaceC40499d<Note> {
        public C17532q() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateCooperateNoteEditorFragment.this.m68387Fc("-----publishForTeachPlan---==true");
            if (note != null) {
                CreateCooperateNoteEditorFragment.this.m68417bd(note);
                return;
            }
            CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
            CreateCooperateNoteEditorFragment.this.m68395Ob(true);
            C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateCooperateNoteEditorFragment.this.m68387Fc("-----publishForTeachPlan---==true");
            CreateCooperateNoteEditorFragment.this.m68395Ob(true);
            CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
            C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, throwable != null ? throwable.getMessage() : "发表失败请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$q0 */
    public class ViewOnClickListenerC17533q0 implements View.OnClickListener {
        public ViewOnClickListenerC17533q0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateCooperateNoteEditorFragment.this.m68394Nc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$r */
    public class C17534r implements InterfaceC40498c<Note> {
        public C17534r() {
        }

        /* renamed from: a */
        public Note m68462a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29099m = C7684a.m29093o(CreateCooperateNoteEditorFragment.this.f62956n).m29099m(CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().getContent());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setContent(strM29099m);
            Note note = CreateCooperateNoteEditorFragment.this.f62950k;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM68462a = m68462a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM68462a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$r0 */
    public class C17535r0 implements Observer<String> {
        public C17535r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    JSONObject jSONObject = new JSONObject(result);
                    jSONObject.optString("draftCid");
                    jSONObject.optString("noteCid");
                    String strOptString = jSONObject.optString("title");
                    String strOptString2 = jSONObject.optString("content");
                    jSONObject.optString("files_url");
                    String strOptString3 = jSONObject.optString("attachment");
                    String strOptString4 = jSONObject.optString("rtf_content");
                    jSONObject.optInt("isRichText");
                    jSONObject.optInt("isCooperate");
                    jSONObject.optInt("notebookType");
                    jSONObject.optString("notebookCid");
                    String strOptString5 = jSONObject.optString("extension");
                    int iOptInt = jSONObject.optInt(C17346r.f61989K);
                    String strOptString6 = jSONObject.optString(C17346r.f61987I);
                    jSONObject.optInt(C17346r.f61990L);
                    if (CreateCooperateNoteEditorFragment.this.f62950k.getEditorData() != null) {
                        CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setTitle(strOptString);
                        CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setContent(strOptString4);
                        CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setNoteContent(strOptString2);
                        if (!C26117w.m106867s(strOptString3)) {
                            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachmentListStr(strOptString3);
                            ArrayList<Attachment> attachmentList = CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().getAttachmentList();
                            if (attachmentList != null && !attachmentList.isEmpty()) {
                                JSONArray jSONArray = new JSONArray();
                                Iterator<Attachment> it = attachmentList.iterator();
                                while (it.hasNext()) {
                                    Attachment next = it.next();
                                    String strMo63295g = C40307a.m163716j().mo63295g(next);
                                    if (!C26117w.m106867s(strMo63295g)) {
                                        jSONArray.put(strMo63295g);
                                    }
                                    if (next.getAtt_voice() != null && (!C26117w.m106867s(next.getAtt_voice().getObjectId2()) || !C26117w.m106867s(next.getAtt_voice().getObjectId()))) {
                                        next.setName("");
                                    } else if (next.getAtt_video() != null && !C26117w.m106867s(next.getAtt_video().getObjectId2())) {
                                        next.setName("");
                                    }
                                }
                                CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachmentList(attachmentList);
                                CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachmentListStr(C41243d.m166798a().m107913D(attachmentList));
                                if (jSONArray.length() > 0) {
                                    CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachTitles(jSONArray.toString());
                                }
                            }
                        } else {
                            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachmentListStr(null);
                            CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().setAttachTitles("");
                        }
                        CreateCooperateNoteEditorFragment.this.f62950k.setIsNewNote(iOptInt);
                        CreateCooperateNoteEditorFragment.this.f62950k.setCoopResource(strOptString6);
                        CreateCooperateNoteEditorFragment.this.f62950k.setExtension(strOptString5);
                        CreateCooperateNoteEditorFragment.this.f62950k.setIsRtf(1);
                        C17370l c17370lM67545a = C17370l.m67545a(CreateCooperateNoteEditorFragment.this.f62956n);
                        Note note = CreateCooperateNoteEditorFragment.this.f62950k;
                        c17370lM67545a.m67546b(note, note.getEditorData());
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            CreateCooperateNoteEditorFragment.this.m68390Lb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s */
    public class C17536s implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63042a;

            public a(final TData val$data) {
                this.f63042a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateCooperateNoteEditorFragment.this.f62956n).m67579j(CreateCooperateNoteEditorFragment.this.f62950k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63042a.getData());
                CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                InterfaceC17543v0 interfaceC17543v0 = createCooperateNoteEditorFragment.f62957n1;
                if (interfaceC17543v0 != null) {
                    interfaceC17543v0.m68471i0();
                } else {
                    createCooperateNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17536s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String message;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                    CreateCooperateNoteEditorFragment.this.m68387Fc("-----publishForTeachPlan---==true");
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            try {
                                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                                createCooperateNoteEditorFragment.m68384Bc(createCooperateNoteEditorFragment.f62950k).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                                return;
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                return;
                            }
                        }
                        C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, tData.getErrorMsg()).m23623s();
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && !C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                CreateCooperateNoteEditorFragment.this.m68387Fc("-----publishForTeachPlan---==true");
                CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = "发表失败";
                }
                C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0 */
    public class C17537s0 implements NewCommonHtmlEditorFragment.InterfaceC7836a1 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0$a */
        public class a implements Observer<Void> {

            /* renamed from: a */
            public final /* synthetic */ EditorData f63045a;

            public a(final EditorData val$editorData) {
                this.f63045a = val$editorData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Void unused) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.f62944g1 = false;
                createCooperateNoteEditorFragment.f62950k.setEditStatus(5);
                CreateCooperateNoteEditorFragment.this.m68358rc(this.f63045a, false);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isContent;

            public b(final boolean val$isContent) {
                this.val$isContent = val$isContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateCooperateNoteEditorFragment.this.m68387Fc("-----isExistContent-----isContent==" + this.val$isContent);
                CreateCooperateNoteEditorFragment.this.m68395Ob(this.val$isContent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0$c */
        public class c implements Observer<Void> {
            public c() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Void unused) {
                C17353h.m67404p(CreateCooperateNoteEditorFragment.this.f62956n).m67411r();
                CreateCooperateNoteEditorFragment.this.f26984e.finish();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$attachment;

            public d(final UploadAttachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateCooperateNoteEditorFragment.this.f62893A != 2) {
                    C8700c4.m33018k(CreateCooperateNoteEditorFragment.this.f62956n).m33022g(this.val$attachment);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$s0$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateCooperateNoteEditorFragment.this.m68419ec();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17537s0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: O */
        public void mo30029O(int time, String cid, String attachmentStr) {
            CreateCooperateNoteEditorFragment.this.m68418cd(time, cid, attachmentStr);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: V */
        public void mo30031V() {
            CreateCooperateNoteEditorFragment.this.m68391Mb();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: X */
        public void mo30032X(boolean isContent) {
            if (CreateCooperateNoteEditorFragment.this.f62917O != null) {
                CreateCooperateNoteEditorFragment.this.f62917O.post(new b(isContent));
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: Z */
        public void mo30034Z() {
            CreateCooperateNoteEditorFragment.this.m68427qc();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: a */
        public String mo30035a() {
            return CreateCooperateNoteEditorFragment.this.m68409Xb();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: a0 */
        public void mo30036a0(boolean isContent, int action) {
            if (C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                return;
            }
            if (CreateCooperateNoteEditorFragment.this.f62950k.getEditorData() == null || (TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().getTitle()) && TextUtils.isEmpty(CreateCooperateNoteEditorFragment.this.f62950k.getEditorData().getContent()))) {
                CreateCooperateNoteEditorFragment.this.f62944g1 = false;
            }
            if (CreateCooperateNoteEditorFragment.this.f62977x1 || CreateCooperateNoteEditorFragment.this.f62907G1) {
                CreateCooperateNoteEditorFragment.this.f26984e.finish();
                return;
            }
            try {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.m68383Ac(createCooperateNoteEditorFragment.f62950k, false).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new c());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: b */
        public void mo30037b(EditorData editorData, boolean isRecording, int action, String coopResource, String mergeCoopResource, int isNewNote, int isCover, String extension, String draftCid) {
            CreateCooperateNoteEditorFragment.this.f62950k.setIsNewNote(isNewNote);
            CreateCooperateNoteEditorFragment.this.f62950k.setCoopResource(coopResource);
            CreateCooperateNoteEditorFragment.this.f62950k.setAdditionCoopResource(mergeCoopResource);
            CreateCooperateNoteEditorFragment.this.f62950k.setExtension(extension);
            CreateCooperateNoteEditorFragment.this.f62950k.setIsRtf(1);
            CreateCooperateNoteEditorFragment.this.f62950k.setIsCover(isCover);
            CreateCooperateNoteEditorFragment.this.f62950k.setNote_uuid(draftCid);
            C17370l.m67545a(CreateCooperateNoteEditorFragment.this.f62956n).m67546b(CreateCooperateNoteEditorFragment.this.f62950k, editorData);
            if (action == 2) {
                CreateCooperateNoteEditorFragment.this.f62894A1 = true;
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment.m68388Hc(createCooperateNoteEditorFragment.f62950k, false, true);
                return;
            }
            if (action == 1) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                createCooperateNoteEditorFragment2.f62944g1 = false;
                createCooperateNoteEditorFragment2.m68428sc(editorData, isRecording);
                return;
            }
            if (action == 0) {
                if (editorData != null) {
                    CreateCooperateNoteEditorFragment.this.m68416bc(editorData, isRecording);
                    return;
                }
                return;
            }
            if (action == 3) {
                CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
                CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1);
                CreateCooperateNoteEditorFragment.this.m68358rc(editorData, false);
            } else if (action == 4) {
                if ((editorData != null && (!TextUtils.isEmpty(editorData.getTitle()) || !TextUtils.isEmpty(editorData.getContent()))) || isRecording) {
                    CreateCooperateNoteEditorFragment.this.f62950k.setEditStatus(5);
                    CreateCooperateNoteEditorFragment.this.m68358rc(editorData, false);
                    return;
                }
                try {
                    CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
                    createCooperateNoteEditorFragment3.m68383Ac(createCooperateNoteEditorFragment3.f62950k, true).observe(CreateCooperateNoteEditorFragment.this.getViewLifecycleOwner(), new a(editorData));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: b0 */
        public void mo30038b0() {
            CreateCooperateNoteEditorFragment.this.f62893A = 0;
            CreateCooperateNoteEditorFragment.this.m68387Fc("-----onNoWifiCancel-----isChange==true");
            CreateCooperateNoteEditorFragment.this.m68395Ob(true);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: c0 */
        public boolean mo30039c0() {
            return CreateCooperateNoteEditorFragment.this.m68429tc();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: d0 */
        public void mo30040d0() {
            if (CreateCooperateNoteEditorFragment.this.f62924U) {
                CreateCooperateNoteEditorFragment.this.m68398Pc();
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: e0 */
        public void mo30041e0() {
            if (CreateCooperateNoteEditorFragment.this.f62917O != null) {
                CreateCooperateNoteEditorFragment.this.f62917O.postDelayed(new e(), 200L);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: f0 */
        public void mo30042f0(boolean isChange) {
            CreateCooperateNoteEditorFragment.this.m68387Fc("-----onChangeButtonStatus-----isChange==" + isChange);
            CreateCooperateNoteEditorFragment.this.m68395Ob(isChange);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: g0 */
        public void mo30043g0(UploadAttachment attachment) {
            if (CreateCooperateNoteEditorFragment.this.f62917O != null) {
                CreateCooperateNoteEditorFragment.this.f62917O.postDelayed(new d(attachment), 500L);
            }
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
            if (CreateCooperateNoteEditorFragment.this.f62893A != 1) {
                if (CreateCooperateNoteEditorFragment.this.f62893A == 2) {
                    CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1);
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = CreateCooperateNoteEditorFragment.this.f62948j;
                    if (newCommonHtmlEditorFragment != null) {
                        newCommonHtmlEditorFragment.m29992gc(3);
                    }
                    CreateCooperateNoteEditorFragment.this.f62893A = 0;
                    return;
                }
                return;
            }
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
            if (createCooperateNoteEditorFragment.f62959o1) {
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment.f62948j;
                if (newCommonHtmlEditorFragment2 != null) {
                    newCommonHtmlEditorFragment2.m29994hc(1, true);
                }
                CreateCooperateNoteEditorFragment.this.f62893A = 0;
                return;
            }
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = createCooperateNoteEditorFragment.f62948j;
            if (newCommonHtmlEditorFragment3 != null) {
                newCommonHtmlEditorFragment3.m29994hc(1, createCooperateNoteEditorFragment.f62907G1);
            }
            CreateCooperateNoteEditorFragment.this.f62893A = 0;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: q */
        public void mo30044q() {
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment_str(null);
            CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(null);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: z */
        public void mo30045z(Attachment attachment) {
            if (attachment != null) {
                CreateCooperateNoteEditorFragment.this.f62950k.setTempAttachment(attachment);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: K */
        public void mo30028K() {
            if (C23913a.m97492h0() != null) {
                C23913a.m97473M0(CreateCooperateNoteEditorFragment.this.f62955m1);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: T */
        public void mo30030T(String type) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7836a1
        /* renamed from: Y */
        public void mo30033Y(EditorData editorData, boolean isRecording, int action) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$t */
    public class C17538t implements Observer<C32518b<TData<String>>> {
        public C17538t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String message;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(CreateCooperateNoteEditorFragment.this.f26984e)) {
                    CreateCooperateNoteEditorFragment.this.m68387Fc("-----publishForCommonLog---==true");
                    CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                    CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            Intent intent = new Intent();
                            intent.putExtra("cid", CreateCooperateNoteEditorFragment.this.f62950k.getCid());
                            CreateCooperateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                            InterfaceC17543v0 interfaceC17543v0 = createCooperateNoteEditorFragment.f62957n1;
                            if (interfaceC17543v0 != null) {
                                interfaceC17543v0.m68471i0();
                                return;
                            } else {
                                createCooperateNoteEditorFragment.f26984e.finish();
                                return;
                            }
                        }
                        C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, tData.getErrorMsg()).m23623s();
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                CreateCooperateNoteEditorFragment.this.f62915M.setVisibility(8);
                CreateCooperateNoteEditorFragment.this.m68395Ob(true);
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = "发表失败";
                }
                C6518a.m23606k(CreateCooperateNoteEditorFragment.this.f26984e, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$t0 */
    public class C17539t0 implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63049a;

        public C17539t0(final MediatorLiveData val$liveData) {
            this.f63049a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f63049a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$u */
    public class DialogInterfaceOnClickListenerC17540u implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17540u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateCooperateNoteEditorFragment.this.m68434yc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$u0 */
    public class C17541u0 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f63052a;

        public C17541u0(final Note val$note) {
            this.f63052a = val$note;
        }

        /* renamed from: a */
        public Boolean m68469a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f63052a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            try {
                if (CreateCooperateNoteEditorFragment.this.f62907G1) {
                    C17335g.m67238p(CreateCooperateNoteEditorFragment.this.getContext().getApplicationContext()).m67249L(this.f63052a);
                    if (CreateCooperateNoteEditorFragment.this.f62968t != null) {
                        CreateCooperateNoteEditorFragment.this.f62968t.setIsNormalSave(0);
                        C17335g.m67238p(CreateCooperateNoteEditorFragment.this.getContext().getApplicationContext()).m67243F(CreateCooperateNoteEditorFragment.this.f62968t);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool2;
                }
                C17335g.m67238p(CreateCooperateNoteEditorFragment.this.getContext().getApplicationContext()).m67249L(this.f63052a);
                Boolean bool3 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool3;
            } catch (Exception e11) {
                e11.printStackTrace();
                Boolean bool4 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool4;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM68469a = m68469a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68469a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$v */
    public class C17542v implements InterfaceC40499d<Boolean> {
        public C17542v() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean != null && aBoolean.booleanValue()) {
                CreateCooperateNoteEditorFragment.this.m68395Ob(false);
            }
            CreateCooperateNoteEditorFragment.this.m68274Kc();
            CreateCooperateNoteEditorFragment.this.m68293Sb();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$v0 */
    public interface InterfaceC17543v0 {
        /* renamed from: i0 */
        void m68471i0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$w */
    public class C17544w implements InterfaceC40499d<Object> {
        public C17544w() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            CreateCooperateNoteEditorFragment.this.f26984e.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$x */
    public class C17545x implements InterfaceC40498c<Object> {
        public C17545x() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateCooperateNoteEditorFragment.this.f62972v) {
                CreateCooperateNoteEditorFragment.this.f62954m.m67249L(CreateCooperateNoteEditorFragment.this.f62950k);
                CreateCooperateNoteEditorFragment.this.f62954m.m67243F(CreateCooperateNoteEditorFragment.this.f62968t);
            } else {
                CreateCooperateNoteEditorFragment.this.f62954m.m67246I(CreateCooperateNoteEditorFragment.this.f62950k);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$y */
    public class C17546y implements Observer<NoteBook> {
        public C17546y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (CreateCooperateNoteEditorFragment.this.f62967s1 != null) {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment = CreateCooperateNoteEditorFragment.this;
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = createCooperateNoteEditorFragment.f62948j;
                if (newCommonHtmlEditorFragment != null) {
                    newCommonHtmlEditorFragment.m30011pc(createCooperateNoteEditorFragment.f62969t1);
                }
            } else {
                CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment2 = CreateCooperateNoteEditorFragment.this;
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = createCooperateNoteEditorFragment2.f62948j;
                if (newCommonHtmlEditorFragment2 != null) {
                    newCommonHtmlEditorFragment2.m30011pc(createCooperateNoteEditorFragment2.f62964r);
                }
            }
            CreateCooperateNoteEditorFragment.this.f62934Z0.setTextColor(-13421773);
            CreateCooperateNoteEditorFragment.this.m68412Yc();
            CreateCooperateNoteEditorFragment.this.m68414Zc();
            CreateCooperateNoteEditorFragment createCooperateNoteEditorFragment3 = CreateCooperateNoteEditorFragment.this;
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = createCooperateNoteEditorFragment3.f62948j;
            if (newCommonHtmlEditorFragment3 != null) {
                newCommonHtmlEditorFragment3.m30002mc(createCooperateNoteEditorFragment3.f62967s1 == null ? "" : CreateCooperateNoteEditorFragment.this.f62967s1.getName(), CreateCooperateNoteEditorFragment.this.f62967s1 != null ? CreateCooperateNoteEditorFragment.this.f62967s1.getLogo() : "", true);
            }
            if (CreateCooperateNoteEditorFragment.this.f62970u) {
                CreateCooperateNoteEditorFragment.this.m68329hc(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateCooperateNoteEditorFragment$z */
    public class C17547z implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63058a;

        public C17547z(final MediatorLiveData val$liveData) {
            this.f63058a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            this.f63058a.postValue(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f63058a.postValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rc */
    public void m68290Rc(View v11) {
        this.f62924U = true;
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            newCommonHtmlEditorFragment.m30014qb();
        }
        if (this.f62909H1 == null) {
            this.f62909H1 = new NoteCreateDialog(this.f26984e, C8207R.style.StudyTheme_Light_Dialog, this, null);
        }
        this.f62909H1.m74320t(new C17511f0());
        NoteCreateDialog noteCreateDialog = this.f62909H1;
        NoteBook noteBook = this.f62964r;
        noteCreateDialog.m74318r(noteBook == null ? "" : noteBook.getCid());
        this.f62909H1.setCanceledOnTouchOutside(true);
        this.f62909H1.setOnDismissListener(new DialogInterfaceOnDismissListenerC17515h0());
        if (m31661k9()) {
            return;
        }
        m68398Pc();
    }

    /* renamed from: Tb */
    private void m68296Tb(EditorData editorData, boolean sync, boolean isRecoding) {
        m68260Gc(editorData, sync, false, isRecoding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rc */
    public void m68358rc(EditorData editorData, boolean isRecoding) {
        if (!isRecoding) {
            m68296Tb(editorData, false, isRecoding);
        } else {
            this.f62893A = 2;
            EventBus.getDefault().post(new C32605c(false));
        }
    }

    /* renamed from: Pb */
    public void m68397Pb() {
        this.f62944g1 = false;
        NoteBook noteBook = this.f62964r;
        if (noteBook == null || noteBook.getOpenedState() == 0) {
            this.f62950k.setTempAttachment_str(null);
            this.f62950k.setTempAttachment(null);
            m68387Fc("-----onClick-----");
            m68395Ob(false);
            if (this.f62959o1) {
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
                if (newCommonHtmlEditorFragment != null) {
                    newCommonHtmlEditorFragment.m29994hc(1, true);
                    return;
                }
                return;
            }
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = this.f62948j;
            if (newCommonHtmlEditorFragment2 != null) {
                newCommonHtmlEditorFragment2.m29994hc(1, this.f62907G1);
                return;
            }
            return;
        }
        m68387Fc("-----onCheckPhoneResult-----");
        m68395Ob(true);
        if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
            C16756d.m64950c(getContext());
            return;
        }
        this.f62950k.setTempAttachment_str(null);
        this.f62950k.setTempAttachment(null);
        m68395Ob(false);
        if (this.f62959o1) {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = this.f62948j;
            if (newCommonHtmlEditorFragment3 != null) {
                newCommonHtmlEditorFragment3.m29994hc(1, true);
                return;
            }
            return;
        }
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment4 = this.f62948j;
        if (newCommonHtmlEditorFragment4 != null) {
            newCommonHtmlEditorFragment4.m29994hc(1, this.f62907G1);
        }
    }

    /* renamed from: Pc */
    public void m68398Pc() {
        this.f62924U = false;
        if (this.f62909H1 == null) {
            return;
        }
        m68415ad();
        int[] iArr = new int[2];
        this.f62926V0.getLocationOnScreen(iArr);
        this.f62909H1.m74322v(0, iArr[1] + this.f62926V0.getHeight());
        this.f62923T = this.f62932Y0.getCurrentTextColor();
        this.f62932Y0.setText(RobotExpandCollapseView.f80426p);
        this.f62932Y0.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: Rb */
    public final void m68401Rb(Note note) {
        f62891O1 = null;
        f62892P1 = null;
        m68383Ac((Note) C22765e0.m91329a(note), false).observe(this, new C17518j());
    }

    /* renamed from: Ub */
    public NoteBook m68404Ub(NoteBook mNoteBook) {
        NoteBook noteBook = null;
        boolean z11 = true;
        while (z11) {
            if (!TextUtils.isEmpty(mNoteBook.getPcid())) {
                NoteBook noteBookM67176C = this.f62966s.m67176C(mNoteBook.getPcid());
                if (noteBookM67176C != null && noteBookM67176C.getCategory() == 5) {
                    noteBook = noteBookM67176C;
                } else if (noteBookM67176C != null && noteBookM67176C.getCategory() == 6) {
                    mNoteBook = noteBookM67176C;
                }
            }
            z11 = false;
        }
        return noteBook;
    }

    /* renamed from: bc */
    public void m68416bc(EditorData editorData, boolean isRecoding) {
        this.f62944g1 = false;
        if (this.f62977x1) {
            C17373o.m67576n(this.f62956n).m67579j(this.f62950k.getCid(), null);
            this.f62948j.m29990fb();
            this.f26984e.finish();
            return;
        }
        if (this.f62937b0) {
            m68384Bc(this.f62950k).observe(this, new C17500a());
            return;
        }
        String title = editorData.getTitle();
        String content = editorData.getContent();
        if (this.f62972v) {
            if (this.f62968t.getEditorData() != null && TextUtils.equals(title, this.f62968t.getEditorData().getTitle()) && TextUtils.equals(content, this.f62968t.getEditorData().getContent()) && !isRecoding) {
                if (this.f62907G1) {
                    this.f26984e.finish();
                    return;
                } else {
                    m68383Ac(this.f62950k, true).observe(this, new C17502b());
                    return;
                }
            }
            if (this.f62976x == null) {
                this.f62976x = new ViewOnClickListenerC18493b0(this.f26984e);
            }
            this.f62976x.m72532h(getString(C8207R.string.note_undo));
            this.f62976x.m72531g(-50384);
            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content) && !isRecoding) {
                this.f62976x.m72525a(null);
            } else {
                this.f62976x.m72525a(getString(C8207R.string.save_note_draft));
            }
            if (isRecoding && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                this.f62976x.m72525a(null);
                this.f62976x.m72528d(getString(C8207R.string.note_voice_continue_and_exit));
            } else {
                this.f62976x.m72528d("");
            }
            this.f62976x.m72527c(new C17504c(editorData, isRecoding));
            this.f62976x.showAtLocation(getView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f62976x);
            return;
        }
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content) && !isRecoding) {
            m68383Ac(this.f62950k, true).observe(this, new C17506d());
            return;
        }
        if (!this.f62980z) {
            this.f62950k.setTempAttachment_str(null);
            this.f62950k.setTempAttachment(null);
            if (!this.f62978y) {
                this.f62948j.m29990fb();
                m68383Ac(this.f62950k, true).observe(this, new C17508e());
                return;
            } else {
                this.f62950k.setEditStatus(5);
                this.f26984e.setResult(-1);
                m68358rc(editorData, isRecoding);
                return;
            }
        }
        if (!this.f62978y) {
            this.f62948j.m29990fb();
            m68383Ac(this.f62950k, false).observe(this, new C17512g());
            return;
        }
        if (this.f62974w == null) {
            this.f62974w = new ViewOnClickListenerC18493b0(this.f26984e);
        }
        this.f62974w.m72532h(getString(C8207R.string.write_note_abadon));
        this.f62974w.m72531g(-50384);
        this.f62974w.m72525a(getString(C8207R.string.write_note_draft));
        if (isRecoding && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f62974w.m72525a(null);
            this.f62974w.m72528d(getString(C8207R.string.note_voice_continue_and_exit));
        } else {
            this.f62974w.m72528d("");
        }
        this.f62974w.m72527c(new C17510f(editorData, isRecoding));
        this.f62974w.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f62974w);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: sc */
    public void m68428sc(EditorData editorData, boolean isRecoding) {
        if (isRecoding) {
            if (!this.f62937b0) {
                this.f62893A = 1;
                EventBus.getDefault().post(new C32605c(true));
                return;
            } else {
                C6518a.m23606k(this.f26984e, "正在录音...").m23623s();
                m68387Fc("-----onClickOk-----isRecoding==true");
                m68395Ob(true);
                return;
            }
        }
        if (!this.f62937b0 || !m68351pc(editorData)) {
            m68296Tb(editorData, true, isRecoding);
            return;
        }
        C6518a.m23606k(this.f26984e, "有附件未完成上传").m23623s();
        m68387Fc("-----onClickOk-----isRecoding==false");
        m68395Ob(true);
    }

    /* renamed from: tc */
    public boolean m68429tc() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cc */
    public void m68247Cc() {
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            newCommonHtmlEditorFragment.m29984cc();
        }
    }

    /* renamed from: Gc */
    private void m68260Gc(EditorData editorData, boolean sync, boolean isAutoSave, boolean isRecoding) {
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (this.f62922S <= 0 || System.currentTimeMillis() - this.f62922S <= 35000) {
            String title = editorData.getTitle();
            if (!TextUtils.isEmpty(editorData.getContent()) || !TextUtils.isEmpty(title)) {
                C17370l.m67545a(this.f62956n).m67546b(this.f62950k, editorData);
                m68388Hc(this.f62950k, sync, isAutoSave);
                return;
            }
            if (sync) {
                Note note = this.f62968t;
                if (note != null) {
                    this.f62950k = note;
                    m68387Fc("-----saveNote-----mOldNote != null-----------");
                    m68388Hc(this.f62950k, sync, isAutoSave);
                } else {
                    InterfaceC17543v0 interfaceC17543v0 = this.f62957n1;
                    if (interfaceC17543v0 != null) {
                        interfaceC17543v0.m68471i0();
                    } else {
                        this.f26984e.finish();
                    }
                }
            }
            if (isAutoSave || sync) {
                return;
            }
            m68387Fc("-----saveNote-----!isAutoSave && !sync && isShowFloat-----------");
            this.f26984e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kc */
    public void m68274Kc() {
        this.f62932Y0.setOnClickListener(new ViewOnClickListenerC17531p0());
        this.f62930X0.setOnClickListener(new ViewOnClickListenerC17533q0());
    }

    /* renamed from: Lc */
    private void m68277Lc() {
        this.f62948j.m30005nc(new C17537s0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m68293Sb() {
        JSONObject jSONObject;
        NoteBook noteBook;
        if (this.f62907G1 && !TextUtils.isEmpty(this.f62950k.getExtension())) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.f62950k.getExtension());
                if (jSONObject2.has("subjectNoteBook") && (jSONObject = jSONObject2.getJSONObject("subjectNoteBook")) != null && (noteBook = (NoteBook) C41243d.m166798a().m107935r(jSONObject.toString(), NoteBook.class)) != null) {
                    this.f62964r = noteBook;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        m68337kc();
        f62891O1 = this.f62950k.getCid();
        if (this.f62945h1) {
            if (C23913a.m97492h0() != null && !TextUtils.isEmpty(C23913a.m97494i0()) && TextUtils.equals(C23913a.m97494i0(), f62891O1)) {
                this.f62955m1 = C23913a.m97513w0();
            }
            this.f62972v = this.f62955m1;
        } else {
            this.f62955m1 = this.f62972v;
        }
        NoteBook noteBook2 = this.f62964r;
        if (noteBook2 != null) {
            this.f62950k.setTag(noteBook2.getTag());
        } else {
            this.f62950k.setTag("");
        }
        int i11 = this.f62941d1;
        if (i11 > 0) {
            this.f62950k.setResourcesType(i11);
            this.f62950k.setResourcesId(this.f62942e1);
        }
        if (!TextUtils.isEmpty(this.f62949j1)) {
            this.f62950k.setExtension(this.f62949j1);
        }
        Attachment attachmentM68413Zb = m68413Zb(this.f62950k);
        this.f62950k.setIsRtf(1);
        Bundle bundle = new Bundle();
        if (this.f62950k.getEditorData() != null) {
            this.f62950k.getEditorData().setCoopResource(this.f62950k.getCoopResource());
            this.f62950k.getEditorData().setResultData(m68411Yb(this.f62950k));
        }
        bundle.putString(NewCommonHtmlEditorFragment.f25545Q, DataHolder.m31235r(this, Note.class).m31239k(this.f62950k).m31238j(true).m31237g());
        if (this.f62950k.getImgs() != null) {
            bundle.putParcelableArrayList("listImg", new ArrayList<>(this.f62950k.getImgs()));
        }
        bundle.putParcelableArrayList("listAttachment", this.f62927W);
        if (attachmentM68413Zb != null) {
            bundle.putParcelable("tempAttachment", attachmentM68413Zb);
        }
        bundle.putParcelableArrayList("pictureList", this.f62925V);
        bundle.putString("content", this.f62902E);
        bundle.putString(NewCommonHtmlEditorFragment.f25584f2, this.f62962q);
        bundle.putString("ocr_text", this.f62963q1);
        bundle.putString("courseId", this.f62929X);
        bundle.putInt("role", this.f62931Y);
        bundle.putInt("isMirror", this.f62933Z);
        bundle.putString("classId", this.f62935a0);
        bundle.putString("teachPlanId", this.f62938b1);
        ClassPPT classPPT = this.f62936a1;
        bundle.putLong("folderId", classPPT == null ? 0L : classPPT.getAid());
        bundle.putString("focusPosition", this.f62919P0);
        bundle.putString("action", this.f62943f1);
        bundle.putString("other", this.f62897C);
        bundle.putString("classtime", this.f62961p1);
        bundle.putBoolean("isFromFloatView", this.f62945h1);
        bundle.putBoolean("canRecord", this.f62953l1);
        bundle.putBoolean(C14138b0.f48542x, this.f62975w1);
        bundle.putString("createrPuid", this.f62979y1);
        bundle.putString(NewCommonHtmlEditorFragment.f25600q1, this.f62981z1);
        bundle.putString("templateType", this.f62951k1);
        bundle.putBoolean(NewCommonHtmlEditorFragment.f25548R1, this.f62959o1);
        bundle.putBoolean(NewCommonHtmlEditorFragment.f25582e2, this.f62977x1);
        bundle.putString("proIdStr", this.f62896B1);
        if (this.f62958o == C10883e.f36868m0) {
            bundle.putBoolean("isLiveNote", true);
        }
        int i12 = this.f62958o;
        if (i12 == C10883e.f36860i0 || i12 == C10883e.f36856g0 || i12 == C10883e.f36846b0) {
            bundle.putInt(C10883e.f36843a, i12);
        } else {
            bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        }
        int[] iArr = this.f62898C0;
        if (iArr == null || iArr.length <= 0) {
            this.f62898C0 = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24987p};
        }
        bundle.putIntArray("list_tools", this.f62898C0);
        this.f62948j = new NewCommonHtmlEditorFragment(bundle);
        getChildFragmentManager().beginTransaction().add(C8207R.id.fl_editor, this.f62948j).commitAllowingStateLoss();
        m68277Lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Uc */
    public void m68299Uc() {
        C17373o.m67576n(this.f62956n).m67593y(new C17509e0());
    }

    /* renamed from: ac */
    private long m68312ac(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc */
    public void m68317cc() {
        C18504e.m72615i(this.f26984e, this, "", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hc */
    public void m68329hc(boolean isEmptyLoad) {
        this.f62934Z0.setOnClickListener(new ViewOnClickListenerC17503b0());
        InterfaceC40497b interfaceC40497b = this.f62965r1;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f62965r1.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C17505c0());
        this.f62965r1 = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(this, new C17507d0(isEmptyLoad));
    }

    /* renamed from: kc */
    private void m68337kc() {
        if (TextUtils.isEmpty(this.f62939c0)) {
            m68340lc(this.f62960p);
            return;
        }
        if (this.f62958o == C10883e.f36860i0) {
            this.f62934Z0.setText("教案");
            return;
        }
        this.f62934Z0.setText(this.f62939c0);
        Note note = this.f62950k;
        if (note == null || note.getCategory() != 1) {
            return;
        }
        NoteBook noteBook = this.f62964r;
        if (noteBook == null || noteBook.getOpenedState() <= 0) {
            this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, 0, 0);
        } else {
            this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, 0, 0);
        }
        this.f62934Z0.setCompoundDrawablePadding(12);
    }

    /* renamed from: Dc */
    public void m68385Dc() {
        this.f62950k = new Note();
        String string = UUID.randomUUID().toString();
        this.f62950k.setCid(string);
        this.f62950k.setEditorId(string);
        this.f62950k.setEditStatus(5);
        this.f62950k.setIsRtf(1);
        this.f62907G1 = false;
        this.f62972v = false;
        this.f62945h1 = false;
        EditorData editorData = new EditorData();
        editorData.setId(string);
        this.f62950k.setEditorData(editorData);
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            newCommonHtmlEditorFragment.m29987ec(editorData);
        }
    }

    /* renamed from: Hc */
    public void m68388Hc(final Note note, boolean sync, final boolean isAutoSave) {
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (sync && (this.f62914L || this.f62937b0 || this.f62899C1)) {
            this.f62915M.setVisibility(0);
        }
        note.setSort(this.f62973v1);
        note.setType(0);
        NoteBook noteBook = this.f62969t1;
        if (noteBook != null) {
            note.setNotebookCid(noteBook.getCid());
        } else {
            NoteBook noteBook2 = this.f62964r;
            if (noteBook2 != null) {
                note.setNotebookCid(noteBook2.getCid());
            } else {
                note.setNotebookCid("");
            }
        }
        C40496a.m164886b().mo31222a(new C17516i(note, sync, isAutoSave)).mo31204a(this, new C17514h(note, sync, isAutoSave));
    }

    /* renamed from: Ic */
    public final void m68389Ic(NoteBook noteBook) {
        NoteBook noteBook2;
        int i11 = this.f62958o;
        if (i11 == C10883e.f36836T || i11 == C10883e.f36846b0) {
            return;
        }
        NoteBook noteBook3 = this.f62967s1;
        if (noteBook3 != null && (noteBook2 = this.f62969t1) != null) {
            noteBook2.setParent(noteBook3);
            new C17329a().m67111d(this.f62956n, this.f62969t1);
            new C15932u().m61540h(this.f62956n, this.f62969t1);
            C18504e.m72616j(this.f62956n, this.f62969t1);
            return;
        }
        new C17329a().m67111d(this.f62956n, noteBook);
        new C15932u().m61540h(this.f62956n, noteBook);
        NoteBook noteBook4 = this.f62964r;
        if (noteBook4 != null) {
            C18504e.m72616j(this.f62956n, noteBook4);
        } else {
            C18504e.m72616j(this.f62956n, null);
        }
    }

    /* renamed from: Lb */
    public final void m68390Lb() {
        Intent intent = new Intent(getContext(), (Class<?>) AddCooperateNoteMemberActivity.class);
        intent.putExtra("noteCid", this.f62950k.getCid());
        intent.putExtra("createrPuid", this.f62979y1);
        intent.putExtra("isFromEditPage", true);
        intent.putExtra("holder_id", DataHolder.m31235r(this, Note.class).m31239k(this.f62950k).m31238j(true).m31237g());
        startActivityForResult(intent, 65299);
    }

    /* renamed from: Mb */
    public final void m68391Mb() {
        if (!this.f62971u1) {
            if (this.f62967s1 != null) {
                Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
                intent.putExtra("noteBook", this.f62967s1);
                startActivityForResult(intent, 589);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        NoteBook noteBook = this.f62967s1;
        if (noteBook != null) {
            bundle.putParcelable("hejiNoteBook", noteBook);
        }
        bundle.putParcelable("pNoteBook", this.f62964r);
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("canNewHeJi", true);
        bundle.putBoolean("isAddHeJi", true);
        bundle.putBoolean("onlyCanSelectOne", true);
        C8107h.m31050e(this, NoteHeJiListFragment.class, bundle, 588);
    }

    /* renamed from: Mc */
    public void m68392Mc(InterfaceC17543v0 onEndEditListener) {
        this.f62957n1 = onEndEditListener;
    }

    /* renamed from: Nc */
    public final void m68394Nc() {
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            try {
                newCommonHtmlEditorFragment.m29993hb().observe(getViewLifecycleOwner(), new C17535r0());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Ob */
    public void m68395Ob(boolean isChange) {
        m68387Fc("-----changeButtonStatus----isChange===" + isChange);
        if (isChange) {
            this.f62932Y0.setTextColor(-16737793);
            this.f62932Y0.setClickable(true);
        } else {
            this.f62932Y0.setTextColor(-5000269);
            this.f62932Y0.setClickable(false);
        }
    }

    /* renamed from: Oc */
    public final void m68396Oc() {
        Intent intent = new Intent(this.f62956n, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", this.f62950k.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f62959o1);
        NoteBook noteBook = this.f62964r;
        if (noteBook == null) {
            intent.putExtra("notebookCid", "");
            intent.putExtra("notebookName", "根目录");
        } else {
            intent.putExtra("notebookCid", noteBook.getCid());
            intent.putExtra("notebookName", this.f62964r.getName());
        }
        int i11 = this.f62958o;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        intent.putExtra("canClickTitle", true);
        intent.putExtra("showNoteDetail", this.f62914L);
        startActivity(intent);
    }

    /* renamed from: Qc */
    public void m68400Qc() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("是否放弃编辑？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17540u());
        customerDialog.show();
    }

    /* renamed from: Sc */
    public final void m68402Sc(Note note, String msg) {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31017B(msg);
        dialogC8106g.m31023H(getResources().getString(C8207R.string.comment_cancle), null);
        dialogC8106g.m31028M(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC17530p(note));
        dialogC8106g.show();
    }

    /* renamed from: Vb */
    public final Attachment m68405Vb(Note note) {
        Attachment attachmentM51837a = C13449m.m51837a(this.f26984e, note, AccountManager.m97946E().m97969F());
        if (!TextUtils.isEmpty(this.f62979y1) && !TextUtils.equals(this.f62979y1, AccountManager.m97946E().m97969F().getPuid()) && attachmentM51837a.getAtt_note() != null) {
            attachmentM51837a.getAtt_note().setCreaterPuid(this.f62979y1);
            attachmentM51837a.getAtt_note().setCreatorName("");
            attachmentM51837a.getAtt_note().setCreatorAvatar("");
        }
        return attachmentM51837a;
    }

    /* renamed from: Vc */
    public final void m68406Vc() {
        ArrayList<Attachment> attachment = this.f62950k.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f62950k.getCid());
        redPaperParam.setName(this.f62950k.getNoteTitle(this.f26984e));
        redPaperParam.setStype("4");
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 19 && next.getAtt_red_packet() != null) {
                    AttRedPacket att_red_packet = next.getAtt_red_packet();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", att_red_packet.getId());
                    String strM107913D = "";
                    try {
                        strM107913D = C41243d.m166798a().m107913D(redPaperParam);
                    } catch (Exception unused) {
                    }
                    jSONObject.put("attachs", strM107913D);
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray.length() > 0) {
                String strM87284ud = C21883s.m87284ud();
                HashMap map = new HashMap();
                map.put("redpacketAttach", jSONArray.toString());
                C18593k.m73108e(this.f26984e, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Wb */
    public InterfaceC17543v0 m68407Wb() {
        return this.f62957n1;
    }

    /* renamed from: Wc */
    public final void m68408Wc() {
        if (this.f62950k.getEditStatus() == 5) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Attachment> attachment = this.f62950k.getAttachment();
        ArrayList arrayList2 = new ArrayList();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        String strM107913D = null;
        for (Attachment attachment2 : attachment) {
            if (attachment2.getAttachmentType() == 27) {
                if (strM107913D == null) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(this.f62950k);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    NoteBook noteBook = this.f62969t1;
                    if (noteBook != null) {
                        noteInfoConvertFromNote.setNotebookCid(noteBook.getCid());
                        noteInfoConvertFromNote.setNotebookName(this.f62969t1.getName());
                    } else {
                        NoteBook noteBook2 = this.f62964r;
                        if (noteBook2 != null) {
                            noteInfoConvertFromNote.setNotebookCid(noteBook2.getCid());
                            noteInfoConvertFromNote.setNotebookName(this.f62964r.getName());
                        }
                    }
                    try {
                        strM107913D = C41243d.m166798a().m107913D(C13449m.m51839b(this.f26984e, noteInfoConvertFromNote));
                    } catch (Exception unused) {
                    }
                }
                AttRemind att_remind = attachment2.getAtt_remind();
                if (att_remind != null) {
                    if (att_remind.getRemindId() != 0) {
                        C38004i.m156559j(this.f26984e, Long.valueOf(attachment2.getAtt_remind().getCreatTime()), strM107913D);
                    } else if (att_remind.getRemindBean() != null) {
                        arrayList2.add(attachment2);
                        arrayList.add(att_remind.getRemindBean());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<RemindBean> listM156558i = C38004i.m156558i(this.f26984e, arrayList, strM107913D);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AttRemind att_remind2 = ((Attachment) it.next()).getAtt_remind();
            for (RemindBean remindBean : listM156558i) {
                if (remindBean == att_remind2.getRemindBean()) {
                    att_remind2.setRemindId(remindBean.getId());
                    att_remind2.setRemindBean(null);
                }
            }
        }
    }

    /* renamed from: Xb */
    public final String m68409Xb() {
        if (this.f62950k == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", 1);
            JSONObject jSONObject2 = new JSONObject();
            this.f62950k.setIsNewNote(1);
            this.f62950k.setIsRtf(1);
            JSONObject jSONObject3 = new JSONObject(C41243d.m166798a().m107913D(this.f62950k));
            jSONObject3.put(NewCommonHtmlEditorFragment.f25582e2, false);
            jSONObject2.put("note", jSONObject3);
            jSONObject2.put("currentUser", new JSONObject(C41243d.m166798a().m107913D(new UserInfo(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getPic()))));
            jSONObject.put("msg", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: Xc */
    public final void m68410Xc(Note note, int updateOrCover) {
        C18593k.m73103J(this.f26984e, this.f62938b1, this.f62940c1, updateOrCover, note.getTitle(), note.getEditorData().getContent(), new C17528o(note));
    }

    /* renamed from: Yb */
    public final String m68411Yb(Note note) {
        if (note == null) {
            return "";
        }
        if (!TextUtils.isEmpty(note.getResultData())) {
            return note.getResultData();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", 1);
            JSONObject jSONObject2 = new JSONObject();
            note.setIsNewNote(1);
            note.setIsRtf(1);
            JSONObject jSONObject3 = new JSONObject(C41243d.m166798a().m107913D(note));
            jSONObject3.put(NewCommonHtmlEditorFragment.f25582e2, false);
            jSONObject2.put("note", jSONObject3);
            jSONObject2.put("currentUser", new JSONObject(C41243d.m166798a().m107913D(new UserInfo(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getPic()))));
            jSONObject.put("msg", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: Yc */
    public final void m68412Yc() {
        NoteBook noteBook = this.f62967s1;
        if (noteBook != null) {
            this.f62934Z0.setText(noteBook.getName());
            return;
        }
        NoteBook noteBook2 = this.f62964r;
        if (noteBook2 == null || TextUtils.isEmpty(noteBook2.getCid()) || TextUtils.equals(this.f62964r.getCid(), "-1")) {
            this.f62934Z0.setText(getString(C8207R.string.comment_root_folder));
        } else {
            this.f62934Z0.setText(this.f62964r.getName());
        }
    }

    /* renamed from: Zb */
    public final Attachment m68413Zb(Note note) {
        Attachment tempAttachment;
        if (this.f62945h1) {
            return null;
        }
        if (C26117w.m106867s(note.getTempAttachment_str())) {
            tempAttachment = null;
        } else {
            tempAttachment = note.getTempAttachment();
            if (tempAttachment.getAttachmentType() == 26) {
                String local_Path = tempAttachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        tempAttachment.getAtt_voice().setFileLength(file.length());
                        tempAttachment.getAtt_voice().setVoiceLength(m68312ac(file));
                    }
                }
            }
        }
        ArrayList<Attachment> attachment2 = note.getAttachment2();
        if (tempAttachment != null && attachment2 != null && attachment2.size() > 0) {
            for (Attachment attachment : attachment2) {
                if (attachment.getAttachmentType() == 26 && TextUtils.equals(attachment.getCid(), tempAttachment.getCid())) {
                    return null;
                }
            }
        }
        return tempAttachment;
    }

    /* renamed from: Zc */
    public final void m68414Zc() {
        if (this.f62970u) {
            this.f62934Z0.setClickable(true);
            if (this.f62967s1 != null) {
                this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                NoteBook noteBook = this.f62964r;
                if (noteBook == null || noteBook.getOpenedState() <= 0) {
                    this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                } else {
                    this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                }
            }
            this.f62934Z0.setCompoundDrawablePadding(12);
            return;
        }
        this.f62934Z0.setClickable(false);
        if (this.f62967s1 != null) {
            this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, 0, 0);
        } else {
            NoteBook noteBook2 = this.f62964r;
            if (noteBook2 == null || noteBook2.getOpenedState() <= 0) {
                this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, 0, 0);
            } else {
                this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, 0, 0);
            }
        }
        this.f62934Z0.setCompoundDrawablePadding(12);
    }

    /* renamed from: ad */
    public final void m68415ad() {
        this.f62934Z0.setClickable(true);
        if (this.f62967s1 != null) {
            this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            NoteBook noteBook = this.f62964r;
            if (noteBook == null || noteBook.getOpenedState() <= 0) {
                this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_up, 0);
            } else {
                this.f62934Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_up, 0);
            }
        }
        this.f62934Z0.setCompoundDrawablePadding(12);
    }

    /* renamed from: bd */
    public final void m68417bd(Note note) {
        HashMap map = new HashMap();
        map.put("uuid", note.getCid());
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("courseId", this.f62929X);
        map.put("title", note.getTitle());
        map.put("content", note.getEditorData().getContent());
        C18593k.m73106c(this.f26984e, C21883s.m87255t(), map, new C17536s());
    }

    /* renamed from: ec */
    public final void m68419ec() {
        if (this.f62937b0 || this.f62958o == C10883e.f36846b0) {
            this.f62948j.m30002mc("", "", false);
            return;
        }
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            NoteBook noteBook = this.f62967s1;
            String name = noteBook == null ? "" : noteBook.getName();
            NoteBook noteBook2 = this.f62967s1;
            newCommonHtmlEditorFragment.m30002mc(name, noteBook2 != null ? noteBook2.getLogo() : "", true);
        }
    }

    /* renamed from: gc */
    public final LiveData<NoteBook> m68421gc() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        try {
            C40496a.m164886b().mo31222a(new C17501a0()).mo31204a(getViewLifecycleOwner(), new C17547z(mediatorLiveData));
            return mediatorLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return mediatorLiveData;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.chaoxing.mobile.note.dao.f] */
    /* renamed from: jc */
    public final NoteBook m68422jc() {
        NoteBook noteBookM67177D;
        String strM67173u = "";
        try {
            EditRecord editRecordM73073a = C18588f.m73073a(getContext().getApplicationContext(), 1);
            C17334f c17334fM67173u = null;
            c17334fM67173u = null;
            c17334fM67173u = null;
            c17334fM67173u = null;
            c17334fM67173u = null;
            if (editRecordM73073a != null) {
                String info_json = editRecordM73073a.getInfo_json();
                if (C26117w.m106867s(info_json)) {
                    String cid = editRecordM73073a.getCid();
                    boolean zEquals = "-1".equals(cid);
                    c17334fM67173u = zEquals;
                    if (zEquals != 0) {
                        noteBookM67177D = new NoteBook();
                        noteBookM67177D.setCid("");
                    } else {
                        boolean zIsEmpty = TextUtils.isEmpty(cid);
                        if (zIsEmpty != 0) {
                            c17334fM67173u = zIsEmpty;
                            noteBookM67177D = new NoteBook();
                            noteBookM67177D.setCid("");
                        } else {
                            c17334fM67173u = C17334f.m67173u(getContext().getApplicationContext());
                            noteBookM67177D = c17334fM67173u.m67176C(cid);
                        }
                    }
                } else {
                    try {
                        noteBookM67177D = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                        if (noteBookM67177D == null) {
                            String cid2 = editRecordM73073a.getCid();
                            if ("-1".equals(cid2) || TextUtils.isEmpty(cid2)) {
                                noteBookM67177D = new NoteBook();
                                try {
                                    noteBookM67177D.setCid("");
                                } catch (Exception unused) {
                                    c17334fM67173u = noteBookM67177D;
                                    noteBookM67177D = c17334fM67173u;
                                }
                            } else {
                                strM67173u = C17334f.m67173u(getContext().getApplicationContext());
                                noteBookM67177D = strM67173u.m67176C(cid2);
                            }
                        }
                    } catch (Exception unused2) {
                        noteBookM67177D = c17334fM67173u;
                    }
                }
            } else {
                noteBookM67177D = C17334f.m67173u(getContext().getApplicationContext()).m67177D(null, NoteBook.SHARE_TO_PERSONAL);
            }
            return noteBookM67177D;
        } catch (Exception e11) {
            e11.printStackTrace();
            NoteBook noteBook = new NoteBook();
            noteBook.setCid(strM67173u);
            return noteBook;
        }
    }

    /* renamed from: mc */
    public void m68423mc(View view) {
        this.f62946i = view.findViewById(C8207R.id.ll_edit_layout);
        this.f62915M = view.findViewById(C8207R.id.loading_view);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f62916N = textView;
        textView.setText(C8207R.string.note_saving);
        this.f62918P = view.findViewById(C8207R.id.rlcover);
        this.f62920Q = (TextView) view.findViewById(C8207R.id.tvTitle3);
        this.f62921R = (TextView) view.findViewById(C8207R.id.tvTitle4);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f62926V0 = cToolbar;
        this.f62934Z0 = cToolbar.getTitleView();
        this.f62928W0 = this.f62926V0.getLeftAction();
        this.f62930X0 = this.f62926V0.getRightAction();
        this.f62932Y0 = this.f62926V0.getRightAction2();
        this.f62926V0.setOnActionClickListener(this.f62905F1);
        this.f62928W0.setVisibility(0);
        this.f62930X0.setText(C8207R.string.comment_cooperate);
        this.f62930X0.setTextSize(2, 14.0f);
        this.f62930X0.setVisibility(8);
        this.f62932Y0.setText(C8207R.string.commen_done);
        this.f62932Y0.setTextSize(2, 14.0f);
        this.f62932Y0.setVisibility(0);
        this.f62918P.setVisibility(8);
        this.f62918P.setOnClickListener(this);
        C16969g.m65746l().m65778y(this);
    }

    /* renamed from: n9 */
    public LiveData<Boolean> m68424n9(Note note) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17541u0(note)).mo31205b(new C17539t0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: nc */
    public final void m68425nc(Note note) {
        FragmentActivity fragmentActivity = this.f26984e;
        String str = this.f62929X;
        String str2 = "";
        if (this.f62936a1 != null) {
            str2 = this.f62936a1.getAid() + "";
        }
        String str3 = str2;
        String title = note.getTitle();
        String content = note.getEditorData().getContent();
        ClassPPT classPPT = this.f62936a1;
        C18593k.m73096C(fragmentActivity, str, str3, title, content, classPPT == null ? 1 : classPPT.getShareType(), new C17526n());
    }

    /* renamed from: oc */
    public boolean m68426oc() {
        return this.f62894A1;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment == null) {
            return true;
        }
        newCommonHtmlEditorFragment.m29992gc(0);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment;
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        f62891O1 = null;
        f62892P1 = null;
        this.f62918P.setVisibility(8);
        if (!this.f62944g1 || this.f62950k == null || C23913a.m97492h0() == null || (newCommonHtmlEditorFragment = this.f62948j) == null || !newCommonHtmlEditorFragment.m29959Hb()) {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = this.f62948j;
            if (newCommonHtmlEditorFragment2 != null) {
                newCommonHtmlEditorFragment2.m29990fb();
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelable("noteBook", this.f62964r);
            bundle.putInt(C10883e.f36843a, this.f62958o);
            bundle.putBoolean("useNewEditor", true);
            bundle.putBoolean("showNoteDetail", this.f62914L);
            bundle.putString("releateId", this.f62908H);
            bundle.putBoolean("canChangeFolder", this.f62970u);
            bundle.putBoolean("isSaveDraft", this.f62978y);
            bundle.putBoolean("isShowSaveDraftPmt", this.f62980z);
            bundle.putBoolean("isReadNoteDraft", this.f62913K);
            bundle.putBoolean("needReturnData", this.f62910I);
            bundle.putBoolean("isFromFloatView", true);
            bundle.putString("courseId", this.f62929X);
            bundle.putInt("role", this.f62931Y);
            bundle.putString("classId", this.f62935a0);
            bundle.putString("noteId", this.f62950k.getCid());
            bundle.putString("resourcesId", this.f62942e1);
            bundle.putInt("resourcesType", this.f62941d1);
            bundle.putIntArray("list_tools", this.f62898C0);
            bundle.putString("extension", this.f62949j1);
            bundle.putBoolean(NewCommonHtmlEditorFragment.f25548R1, true);
            bundle.putBoolean(NewCommonHtmlEditorFragment.f25582e2, this.f62977x1);
            bundle.putString("createrPuid", this.f62979y1);
            bundle.putBoolean("needupload", this.f62899C1);
            bundle.putParcelable(CommonHtmlEditorFragment.f25159z3, this.f62967s1);
            bundle.putParcelable(CommonHtmlEditorFragment.f25067A3, this.f62969t1);
            C23913a.m97492h0().m97525K0(bundle);
            C23913a.m97492h0().m97531R0(this.f62950k.getCid());
            C23913a.m97492h0().m97539X();
            C23913a.m97492h0().m97523I0(null);
            C23913a.m97492h0().m97535T0(null);
        }
        C16969g.m65746l().m65770q(this.f26984e);
        C16969g.m65746l().m65778y(null);
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f62974w;
        if (viewOnClickListenerC18493b0 != null && viewOnClickListenerC18493b0.isShowing()) {
            this.f62974w.dismiss();
        }
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b02 = this.f62976x;
        if (viewOnClickListenerC18493b02 != null && viewOnClickListenerC18493b02.isShowing()) {
            this.f62976x.dismiss();
        }
        super.onDestroy();
    }

    /* renamed from: uc */
    public void m68430uc(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f62902E = extras.getString("content", null);
        this.f62963q1 = extras.getString("ocr_text", null);
        this.f62897C = extras.getString("other", null);
        this.f62927W = extras.getParcelableArrayList("listAttachment");
        this.f62925V = extras.getParcelableArrayList("pictureList");
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
        if (newCommonHtmlEditorFragment != null) {
            newCommonHtmlEditorFragment.m29968Nb(intent);
        }
    }

    /* renamed from: vc */
    public final void m68431vc() {
        ArrayList arrayList = new ArrayList();
        C26941k c26941k = new C26941k();
        if (this.f62972v) {
            c26941k.m108259F("mark", 2);
        } else {
            c26941k.m108259F("mark", 1);
        }
        C26941k c26941k2 = new C26941k();
        c26941k2.m108260G("nId", this.f62950k.getCid());
        c26941k2.m108260G("uId", AccountManager.m97946E().m97969F().getPuid());
        c26941k2.m108260G("nTitle", this.f62950k.getTitle());
        c26941k2.m108260G("uName", AccountManager.m97946E().m97969F().getName());
        c26941k2.m108259F("createdTime", Long.valueOf(this.f62950k.getCreateTime()));
        c26941k2.m108259F(LabelVersions.MODIFY_TIME, Long.valueOf(this.f62950k.getUpdateTime()));
        c26941k.m108256B("note", c26941k2);
        arrayList.add(new BasicNameValuePair("json", c26941k.toString()));
        this.f62915M.setVisibility(0);
        C18593k.m73104a(this, this.f62895B, RequestBody.create(MediaType.parse("text/plain"), c26941k.toString()), new C17538t());
    }

    /* renamed from: wc */
    public final void m68432wc() {
        this.f62915M.setVisibility(0);
        C40496a.m164887c().mo31222a(new C17524m()).mo31204a(this, new C17522l());
    }

    /* renamed from: xc */
    public final void m68433xc() {
        this.f62915M.setVisibility(0);
        C40496a.m164887c().mo31222a(new C17534r()).mo31204a(this, new C17532q());
    }

    /* renamed from: zc */
    public final String m68435zc(Uri uri) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(uri.getPath()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("<br>");
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jc */
    public void m68270Jc() {
        C14123t.m54263b().m54276n(this.f62911I1);
        C14123t.m54268j(this.f26984e, "小组");
    }

    /* renamed from: dc */
    private void m68320dc() {
        DataHolder dataHolderM31229e;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("_note_holder_id");
            if (!TextUtils.isEmpty(string) && (dataHolderM31229e = DataHolder.m31229e(string, Note.class)) != null) {
                this.f62950k = (Note) dataHolderM31229e.m31236f();
            }
            NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
            this.f62964r = noteBook;
            if (noteBook != null && (TextUtils.equals("-1", noteBook.getCid()) || TextUtils.isEmpty(this.f62964r.getCid()))) {
                this.f62964r = null;
            }
            this.f62894A1 = arguments.getBoolean("isEditDraft", true);
            this.f62896B1 = arguments.getString("proIdStr");
            this.f62960p = arguments.getString("title");
            this.f62962q = arguments.getString(NewCommonHtmlEditorFragment.f25584f2, null);
            this.f62949j1 = arguments.getString("extension");
            this.f62958o = arguments.getInt(C10883e.f36843a);
            this.f62901D1 = arguments.getBoolean(CommonHtmlEditorFragment.f25075E3, false);
            this.f62903E1 = (Uri) arguments.getParcelable(CommonHtmlEditorFragment.f25104Y1);
            this.f62899C1 = arguments.getBoolean("needupload", false);
            this.f62936a1 = (ClassPPT) arguments.getParcelable("folder");
            this.f62978y = arguments.getBoolean("isSaveDraft", false);
            this.f62980z = arguments.getBoolean("isShowSaveDraftPmt", true);
            this.f62900D = arguments.getInt("loadType", 0);
            this.f62910I = arguments.getBoolean("needReturnData", false);
            this.f62895B = arguments.getString("noteSyncUrl");
            this.f62902E = arguments.getString("content", null);
            this.f62963q1 = arguments.getString("ocr_text", null);
            this.f62904F = (PageMark) arguments.getParcelable(CReader.ARGS_PAGE_MARK);
            this.f62906G = (CBook) arguments.getParcelable(CReader.ARGS_CBOOK);
            this.f62971u1 = arguments.getBoolean("canChangeHeji", true);
            this.f62973v1 = arguments.getDouble("hejiSort");
            this.f62981z1 = arguments.getString(NewCommonHtmlEditorFragment.f25600q1, "");
            this.f62975w1 = arguments.getBoolean("editMode", false);
            this.f62979y1 = arguments.getString("createrPuid", AccountManager.m97946E().m97969F().getPuid());
            this.f62897C = arguments.getString("other", null);
            this.f62913K = arguments.getBoolean("isReadNoteDraft", false);
            String string2 = arguments.getString("releateId", "");
            this.f62908H = string2;
            f62892P1 = string2;
            this.f62914L = arguments.getBoolean("showNoteDetail", false);
            this.f62927W = arguments.getParcelableArrayList("listAttachment");
            this.f62925V = arguments.getParcelableArrayList("pictureList");
            this.f62970u = arguments.getBoolean("canChangeFolder", true);
            this.f62929X = arguments.getString("courseId", "");
            this.f62931Y = arguments.getInt("role");
            this.f62933Z = arguments.getInt("isMirror");
            this.f62935a0 = arguments.getString("classId", "");
            this.f62938b1 = arguments.getString("teachPlanId");
            this.f62940c1 = arguments.getString("teachPlanVersion");
            int i11 = this.f62958o;
            if (i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) {
                this.f62937b0 = true;
            }
            this.f62939c0 = arguments.getString("editorName");
            this.f62961p1 = arguments.getString("classtime");
            this.f62898C0 = arguments.getIntArray("list_tools");
            this.f62919P0 = arguments.getString("focusPosition");
            this.f62941d1 = arguments.getInt("resourcesType");
            this.f62942e1 = arguments.getString("resourcesId");
            this.f62943f1 = arguments.getString("action");
            this.f62945h1 = arguments.getBoolean("isFromFloatView", false);
            this.f62951k1 = arguments.getString("templateType");
            this.f62947i1 = arguments.getString("noteId");
            this.f62953l1 = arguments.getBoolean("canRecord", true);
            this.f62959o1 = arguments.getBoolean(NewCommonHtmlEditorFragment.f25548R1, true);
            this.f62977x1 = arguments.getBoolean(NewCommonHtmlEditorFragment.f25582e2, false);
            this.f62967s1 = (NoteBook) arguments.getParcelable(CommonHtmlEditorFragment.f25159z3);
            this.f62969t1 = (NoteBook) arguments.getParcelable(CommonHtmlEditorFragment.f25067A3);
        }
    }

    /* renamed from: ic */
    private void m68332ic() {
        C40496a.m164886b().mo31222a(new C17513g0()).mo31204a(this, new C17542v());
    }

    /* renamed from: lc */
    private void m68340lc(String title) {
        NoteBook noteBook;
        String name;
        if (TextUtils.isEmpty(title)) {
            NoteBook noteBook2 = this.f62964r;
            if (noteBook2 != null && noteBook2.getCategory() == 6 && this.f62964r.getParent() != null && this.f62964r.getParent().getCategory() == 5) {
                this.f62967s1 = this.f62964r.getParent();
                this.f62969t1 = this.f62964r;
            }
            NoteBook noteBook3 = this.f62967s1;
            if (noteBook3 != null && (noteBook = this.f62969t1) != null) {
                if (noteBook3 != null) {
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
                    if (newCommonHtmlEditorFragment != null) {
                        newCommonHtmlEditorFragment.m30011pc(noteBook);
                    }
                } else {
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = this.f62948j;
                    if (newCommonHtmlEditorFragment2 != null) {
                        newCommonHtmlEditorFragment2.m30011pc(this.f62964r);
                    }
                }
                this.f62934Z0.setTextColor(-13421773);
                m68412Yc();
                m68414Zc();
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = this.f62948j;
                if (newCommonHtmlEditorFragment3 != null) {
                    NoteBook noteBook4 = this.f62967s1;
                    String logo = "";
                    if (noteBook4 == null) {
                        name = "";
                    } else {
                        name = noteBook4.getName();
                    }
                    NoteBook noteBook5 = this.f62967s1;
                    if (noteBook5 != null) {
                        logo = noteBook5.getLogo();
                    }
                    newCommonHtmlEditorFragment3.m30002mc(name, logo, true);
                }
                if (this.f62970u) {
                    m68329hc(true);
                    return;
                }
                return;
            }
            try {
                m68421gc().observe(getViewLifecycleOwner(), new C17546y());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        this.f62934Z0.setText(title);
        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment4 = this.f62948j;
        if (newCommonHtmlEditorFragment4 != null) {
            newCommonHtmlEditorFragment4.m30011pc(this.f62964r);
        }
        m68414Zc();
        if (this.f62970u) {
            m68329hc(true);
        }
    }

    /* renamed from: pc */
    private boolean m68351pc(EditorData editorData) {
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (attachmentList != null && !attachmentList.isEmpty()) {
            Iterator<Attachment> it = attachmentList.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() != null && TextUtils.isEmpty(next.getAtt_voice().getObjectId2())) {
                        return true;
                    }
                } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null && TextUtils.isEmpty(next.getAtt_video().getObjectId2())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: Ac */
    public LiveData<Void> m68383Ac(Note note, boolean isSync) {
        return C32825f.m133578j().m133602u(getContext().getApplicationContext(), note, isSync);
    }

    /* renamed from: Bc */
    public MutableLiveData<Object> m68384Bc(Note note) {
        return C32825f.m133578j().m133603v(note, getContext().getApplicationContext());
    }

    /* renamed from: Ec */
    public final void m68386Ec(Note note) {
        C35167g.m139741g();
        if (this.f62910I) {
            Intent intent = new Intent();
            intent.putExtra("noteAttachment", m68405Vb(note));
            intent.putExtra("noteId", note.getCid());
            intent.putExtra("noteCid", note.getCid());
            PageMark pageMark = this.f62904F;
            if (pageMark != null) {
                intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
            }
            CBook cBook = this.f62906G;
            if (cBook != null) {
                intent.putExtra(CReader.ARGS_CBOOK, cBook);
            }
            if (!TextUtils.isEmpty(this.f62897C)) {
                intent.putExtra("other", this.f62897C);
            }
            this.f26984e.setResult(-1, intent);
            InterfaceC17543v0 interfaceC17543v0 = this.f62957n1;
            if (interfaceC17543v0 != null) {
                interfaceC17543v0.m68471i0();
                return;
            } else {
                this.f26984e.finish();
                return;
            }
        }
        this.f26984e.setResult(-1);
        InterfaceC17543v0 interfaceC17543v02 = this.f62957n1;
        if (interfaceC17543v02 != null) {
            interfaceC17543v02.m68471i0();
        } else {
            this.f26984e.finish();
        }
    }

    /* renamed from: Fc */
    public void m68387Fc(String msg) {
        C6335d.m22919d().mo22935D(msg);
    }

    /* renamed from: Nb */
    public final NoteInfo m68393Nb(Note note) {
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
        ContentItems contentItems = new ContentItems(this.f62956n);
        contentItems.setContentText(note.getContent());
        noteInfoConvertFromNote.setImgs(contentItems.getNoteImages());
        noteInfoConvertFromNote.setContent(contentItems.getTxtContentText());
        noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (noteInfoConvertFromNote.getCreateTime() <= 0) {
            noteInfoConvertFromNote.setCreateTime(jCurrentTimeMillis);
        }
        if (noteInfoConvertFromNote.getUpdateTime() <= 0) {
            noteInfoConvertFromNote.setUpdateTime(jCurrentTimeMillis);
        }
        if (this.f62967s1 != null) {
            NoteBook noteBook = this.f62969t1;
            if (noteBook != null) {
                noteInfoConvertFromNote.setOpenedState(noteBook.getOpenedState());
                noteInfoConvertFromNote.setNotebookName(this.f62969t1.getName());
            } else {
                NoteBook noteBook2 = this.f62964r;
                if (noteBook2 == null) {
                    noteInfoConvertFromNote.setOpenedState(0);
                    noteInfoConvertFromNote.setNotebookName("根目录");
                } else {
                    noteInfoConvertFromNote.setOpenedState(noteBook2.getOpenedState());
                    noteInfoConvertFromNote.setNotebookName(this.f62964r.getName());
                }
            }
            noteInfoConvertFromNote.setParent(this.f62967s1);
        } else {
            NoteBook noteBook3 = this.f62964r;
            if (noteBook3 == null) {
                noteInfoConvertFromNote.setOpenedState(0);
                noteInfoConvertFromNote.setNotebookName("根目录");
            } else {
                noteInfoConvertFromNote.setOpenedState(noteBook3.getOpenedState());
                noteInfoConvertFromNote.setNotebookName(this.f62964r.getName());
            }
        }
        if (noteInfoConvertFromNote.getReadPersonCount() <= 0) {
            noteInfoConvertFromNote.setReadPersonCount(1);
            noteInfoConvertFromNote.setS_readcount("1");
        }
        noteInfoConvertFromNote.setSchoolname(AccountManager.m97946E().m97969F().getSchoolname());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        if (!this.f62972v) {
            UserAuth userAuth = new UserAuth();
            OperationAuth operationAuth = new OperationAuth();
            operationAuth.setDelete(0);
            userAuth.setOperationAuth(operationAuth);
            ReplyAuth replyAuth = new ReplyAuth();
            replyAuth.setDelete(1);
            replyAuth.setAdd(1);
            replyAuth.setTopSet(1);
            replyAuth.setUpdate(0);
            userAuth.setReplyAuth(replyAuth);
            noteInfoConvertFromNote.setUserAuth(userAuth);
        }
        return noteInfoConvertFromNote;
    }

    /* renamed from: Qb */
    public final void m68399Qb() {
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17517i0());
    }

    /* renamed from: Tc */
    public final void m68403Tc(Object object) {
        if (isAdded()) {
            if ((!this.f62914L || this.f62958o == C10883e.f36814A) && !this.f62937b0 && !this.f62899C1) {
                return;
            }
            this.f62915M.setVisibility(8);
            if (object == null) {
                C6518a.m23606k(this.f62956n, "提交失败，请稍后再试").m23623s();
                m68395Ob(true);
                return;
            }
            TData tData = (TData) object;
            if (tData.getResult() == 1) {
                int i11 = this.f62958o;
                if (i11 == C10883e.f36846b0) {
                    this.f62915M.setVisibility(0);
                    m68431vc();
                    return;
                }
                if (i11 == C10883e.f36856g0) {
                    this.f62915M.setVisibility(0);
                    m68433xc();
                    return;
                } else {
                    if (i11 == C10883e.f36860i0) {
                        this.f62915M.setVisibility(0);
                        m68432wc();
                        return;
                    }
                    C6518a.m23606k(this.f62956n, getString(C8207R.string.note_endingsuccess)).m23623s();
                    if (this.f62914L) {
                        m68396Oc();
                    }
                    if (this.f62958o == C10883e.f36861j) {
                        C6518a.m23605j(this.f62956n, C8207R.string.forward_successful).m23623s();
                    }
                    m68386Ec(this.f62950k);
                    return;
                }
            }
            m68387Fc("-----toDetail---==true");
            m68395Ob(true);
            if (TextUtils.isEmpty(tData.getErrorMsg())) {
                C6518a.m23606k(this.f62956n, "您当前网络状态不佳，请稍后再试").m23623s();
            } else {
                C6518a.m23606k(this.f62956n, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: fc */
    public final void m68420fc(NoteBook mChildNoteBook, InterfaceC24110v operable) {
        try {
            C40496a.m164886b().mo31222a(new C17527n0(mChildNoteBook)).mo31204a(getViewLifecycleOwner(), new C17525m0(operable));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.main.C16969g.a
    /* renamed from: m5 */
    public void mo65780m5() {
        if (C16969g.m65746l().m65755a(this.f26984e) == 0) {
            Handler handler = this.f62917O;
            if (handler != null) {
                handler.postDelayed(new RunnableC17529o0(), 350L);
            }
            this.f62918P.setVisibility(0);
            this.f62920Q.setVisibility(8);
            this.f62921R.setText(this.f62934Z0.getText());
            int i11 = this.f62958o;
            if (i11 != C10883e.f36856g0 && i11 != C10883e.f36860i0) {
                return;
            }
            NoteBook noteBook = this.f62964r;
            if (noteBook != null && noteBook.getOpenedState() > 0) {
                this.f62921R.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            } else {
                this.f62921R.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            }
        }
        this.f62918P.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m68387Fc("-----onActivityCreated-----");
        this.f62952l = C17337i.m67293t(getContext());
        this.f62954m = C17335g.m67238p(getContext());
        this.f62966s = C17334f.m67173u(getContext());
        m68320dc();
        m68332ic();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoteCreateDialog noteCreateDialog;
        boolean booleanExtra;
        String name;
        String name2;
        ArrayList parcelableArrayListExtra;
        String name3;
        String name4;
        String name5;
        super.onActivityResult(requestCode, resultCode, data);
        String logo = "";
        if (requestCode == 888) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedNotebooks")) != null && !parcelableArrayListExtra.isEmpty()) {
                NoteBook noteBook = (NoteBook) parcelableArrayListExtra.get(0);
                if (!TextUtils.equals("-1", noteBook.getCid()) && !TextUtils.isEmpty(noteBook.getCid())) {
                    this.f62964r = noteBook;
                } else {
                    this.f62964r = null;
                }
                this.f62969t1 = null;
                NoteBook noteBook2 = this.f62964r;
                if (noteBook2 != null) {
                    if (noteBook2.getCategory() == 5) {
                        this.f62967s1 = noteBook;
                        m68420fc(null, new C17521k0());
                    } else if (this.f62964r.getCategory() == 6 && this.f62964r.getParent() != null && this.f62964r.getParent().getCategory() == 5) {
                        this.f62967s1 = this.f62964r.getParent();
                        NoteBook noteBook3 = this.f62964r;
                        this.f62969t1 = noteBook3;
                        if (this.f62950k != null) {
                            if (!TextUtils.isEmpty(noteBook3.getTag())) {
                                this.f62950k.setTag(this.f62969t1.getTag());
                            }
                            this.f62950k.setNotebookCid(this.f62969t1.getCid());
                        }
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = this.f62948j;
                        if (newCommonHtmlEditorFragment != null) {
                            newCommonHtmlEditorFragment.m30011pc(this.f62969t1);
                        }
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = this.f62948j;
                        if (newCommonHtmlEditorFragment2 != null) {
                            NoteBook noteBook4 = this.f62967s1;
                            if (noteBook4 == null) {
                                name5 = "";
                            } else {
                                name5 = noteBook4.getName();
                            }
                            NoteBook noteBook5 = this.f62967s1;
                            if (noteBook5 != null) {
                                logo = noteBook5.getLogo();
                            }
                            newCommonHtmlEditorFragment2.m30002mc(name5, logo, true);
                        }
                        m68412Yc();
                        m68414Zc();
                    } else {
                        this.f62967s1 = null;
                        this.f62969t1 = null;
                        if (this.f62950k != null) {
                            if (!TextUtils.isEmpty(this.f62964r.getTag())) {
                                this.f62950k.setTag(this.f62964r.getTag());
                            }
                            this.f62950k.setNotebookCid(this.f62964r.getCid());
                        }
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment3 = this.f62948j;
                        if (newCommonHtmlEditorFragment3 != null) {
                            newCommonHtmlEditorFragment3.m30011pc(this.f62964r);
                        }
                        m68412Yc();
                        m68414Zc();
                        NewCommonHtmlEditorFragment newCommonHtmlEditorFragment4 = this.f62948j;
                        if (newCommonHtmlEditorFragment4 != null) {
                            NoteBook noteBook6 = this.f62967s1;
                            if (noteBook6 == null) {
                                name4 = "";
                            } else {
                                name4 = noteBook6.getName();
                            }
                            NoteBook noteBook7 = this.f62967s1;
                            if (noteBook7 != null) {
                                logo = noteBook7.getLogo();
                            }
                            newCommonHtmlEditorFragment4.m30002mc(name4, logo, true);
                        }
                    }
                } else {
                    this.f62967s1 = null;
                    this.f62969t1 = null;
                    Note note = this.f62950k;
                    if (note != null) {
                        note.setTag(null);
                        this.f62950k.setNotebookCid("");
                    }
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment5 = this.f62948j;
                    if (newCommonHtmlEditorFragment5 != null) {
                        newCommonHtmlEditorFragment5.m30011pc(this.f62964r);
                    }
                    m68412Yc();
                    m68414Zc();
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment6 = this.f62948j;
                    if (newCommonHtmlEditorFragment6 != null) {
                        NoteBook noteBook8 = this.f62967s1;
                        if (noteBook8 == null) {
                            name3 = "";
                        } else {
                            name3 = noteBook8.getName();
                        }
                        NoteBook noteBook9 = this.f62967s1;
                        if (noteBook9 != null) {
                            logo = noteBook9.getLogo();
                        }
                        newCommonHtmlEditorFragment6.m30002mc(name3, logo, true);
                    }
                }
            }
            m68247Cc();
            NoteCreateDialog noteCreateDialog2 = this.f62909H1;
            if (noteCreateDialog2 != null) {
                noteCreateDialog2.dismiss();
                return;
            }
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1 && data != null) {
                NoteBook noteBook10 = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                NoteBook noteBook11 = (NoteBook) data.getParcelableExtra("childNoteBook");
                this.f62967s1 = noteBook10;
                if (noteBook10 != null) {
                    C6518a.m23606k(getContext(), "操作成功").m23623s();
                    m68420fc(noteBook11, new C17523l0());
                    return;
                }
                this.f62964r = null;
                this.f62970u = true;
                this.f62969t1 = null;
                Note note2 = this.f62950k;
                if (note2 != null) {
                    note2.setTag(null);
                    this.f62950k.setNotebookCid("");
                }
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment7 = this.f62948j;
                if (newCommonHtmlEditorFragment7 != null) {
                    newCommonHtmlEditorFragment7.m30011pc(this.f62964r);
                }
                m68412Yc();
                m68414Zc();
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment8 = this.f62948j;
                if (newCommonHtmlEditorFragment8 != null) {
                    NoteBook noteBook12 = this.f62967s1;
                    if (noteBook12 == null) {
                        name2 = "";
                    } else {
                        name2 = noteBook12.getName();
                    }
                    NoteBook noteBook13 = this.f62967s1;
                    if (noteBook13 != null) {
                        logo = noteBook13.getLogo();
                    }
                    newCommonHtmlEditorFragment8.m30002mc(name2, logo, true);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 589) {
            if (resultCode == -1 && data != null) {
                NoteBook noteBook14 = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                if (noteBook14 != null) {
                    this.f62967s1 = noteBook14;
                }
                m68412Yc();
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment9 = this.f62948j;
                if (newCommonHtmlEditorFragment9 != null) {
                    NoteBook noteBook15 = this.f62967s1;
                    if (noteBook15 == null) {
                        name = "";
                    } else {
                        name = noteBook15.getName();
                    }
                    NoteBook noteBook16 = this.f62967s1;
                    if (noteBook16 != null) {
                        logo = noteBook16.getLogo();
                    }
                    newCommonHtmlEditorFragment9.m30002mc(name, logo, true);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65299) {
            if (resultCode == -1 && data != null && this.f62950k != null && this.f62977x1 != (booleanExtra = data.getBooleanExtra(NewCommonHtmlEditorFragment.f25582e2, false))) {
                this.f62977x1 = booleanExtra;
                if (booleanExtra) {
                    NewCommonHtmlEditorFragment newCommonHtmlEditorFragment10 = this.f62948j;
                    if (newCommonHtmlEditorFragment10 != null) {
                        newCommonHtmlEditorFragment10.m29983cb();
                        this.f62948j.m29999kc(this.f62977x1);
                        return;
                    }
                    return;
                }
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment11 = this.f62948j;
                if (newCommonHtmlEditorFragment11 != null) {
                    newCommonHtmlEditorFragment11.m29980Za();
                    this.f62948j.m29999kc(this.f62977x1);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 590 && resultCode == -1 && data != null && (noteCreateDialog = this.f62909H1) != null && noteCreateDialog.isShowing()) {
            this.f62909H1.m74315o();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f62956n = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        View view = this.f62918P;
        if (v11 == view) {
            view.setVisibility(8);
            C16969g.m65746l().m65770q(this.f26984e);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_create_note_editor, (ViewGroup) null);
        m68423mc(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f62922S = System.currentTimeMillis();
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f62974w;
        if (viewOnClickListenerC18493b0 != null && viewOnClickListenerC18493b0.isShowing()) {
            this.f62974w.dismiss();
        }
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b02 = this.f62976x;
        if (viewOnClickListenerC18493b02 != null && viewOnClickListenerC18493b02.isShowing()) {
            this.f62976x.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f62922S = 0L;
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void refreshNoteList(C32604b event) {
        String strM132547a = event.m132547a();
        Object objM132548b = event.m132548b();
        if (C26117w.m106852d(strM132547a, this.f62950k.getCid()) && this.f62958o != C10883e.f36846b0) {
            m68403Tc(objM132548b);
        }
    }

    /* renamed from: yc */
    public void m68434yc() {
        C40496a.m164886b().mo31222a(new C17545x()).mo31204a(this, new C17544w());
    }

    /* renamed from: qc */
    public void m68427qc() {
    }

    /* renamed from: cd */
    public void m68418cd(int time, String cid, String attachmentStr) {
    }
}
