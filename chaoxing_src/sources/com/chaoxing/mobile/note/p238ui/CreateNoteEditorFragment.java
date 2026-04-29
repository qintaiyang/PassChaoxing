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
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.NoteSaveResult;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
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
import dk.C32611i;
import dk.C32626x;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoteEditorFragment extends BaseFragment2 implements InterfaceC32467c, C16969g.a, View.OnClickListener, CommonHtmlEditorFragment.InterfaceC7761p2 {

    /* renamed from: H1 */
    public static final String f63078H1 = "_note_holder_id";

    /* renamed from: I1 */
    public static final int f63079I1 = 588;

    /* renamed from: J1 */
    public static final int f63080J1 = 589;

    /* renamed from: K1 */
    public static final int f63081K1 = 590;

    /* renamed from: L1 */
    public static String f63082L1;

    /* renamed from: M1 */
    public static String f63083M1;

    /* renamed from: A */
    public String f63084A;

    /* renamed from: B */
    public String f63086B;

    /* renamed from: C */
    public int f63088C;

    /* renamed from: C0 */
    public int[] f63089C0;

    /* renamed from: D */
    public String f63091D;

    /* renamed from: E */
    public PageMark f63093E;

    /* renamed from: F */
    public CBook f63095F;

    /* renamed from: F1 */
    public NoteCreateDialog f63096F1;

    /* renamed from: G */
    public String f63097G;

    /* renamed from: J */
    public boolean f63101J;

    /* renamed from: L */
    public View f63103L;

    /* renamed from: M */
    public TextView f63104M;

    /* renamed from: O */
    public View f63106O;

    /* renamed from: P */
    public TextView f63107P;

    /* renamed from: P0 */
    public String f63108P0;

    /* renamed from: Q */
    public TextView f63109Q;

    /* renamed from: S */
    public Timer f63111S;

    /* renamed from: T */
    public int f63112T;

    /* renamed from: V0 */
    public CToolbar f63115V0;

    /* renamed from: W0 */
    public ActionView f63117W0;

    /* renamed from: X */
    public String f63118X;

    /* renamed from: X0 */
    public ActionView f63119X0;

    /* renamed from: Y */
    public int f63120Y;

    /* renamed from: Y0 */
    public ActionView f63121Y0;

    /* renamed from: Z */
    public int f63122Z;

    /* renamed from: Z0 */
    public AppCompatTextView f63123Z0;

    /* renamed from: a0 */
    public String f63124a0;

    /* renamed from: a1 */
    public ClassPPT f63125a1;

    /* renamed from: b0 */
    public boolean f63126b0;

    /* renamed from: b1 */
    public String f63127b1;

    /* renamed from: c0 */
    public String f63128c0;

    /* renamed from: c1 */
    public String f63129c1;

    /* renamed from: d1 */
    public int f63130d1;

    /* renamed from: e1 */
    public String f63131e1;

    /* renamed from: f1 */
    public String f63132f1;

    /* renamed from: i */
    public View f63135i;

    /* renamed from: i1 */
    public String f63136i1;

    /* renamed from: j */
    public CommonHtmlEditorFragment f63137j;

    /* renamed from: j1 */
    public String f63138j1;

    /* renamed from: k */
    public Note f63139k;

    /* renamed from: k1 */
    public String f63140k1;

    /* renamed from: l */
    public C17337i f63141l;

    /* renamed from: m */
    public C17335g f63143m;

    /* renamed from: n */
    public Context f63145n;

    /* renamed from: o */
    public int f63147o;

    /* renamed from: o1 */
    public InterfaceC17561c1 f63148o1;

    /* renamed from: p1 */
    public boolean f63150p1;

    /* renamed from: q */
    public NoteBook f63151q;

    /* renamed from: q1 */
    public String f63152q1;

    /* renamed from: r */
    public C17334f f63153r;

    /* renamed from: r1 */
    public String f63154r1;

    /* renamed from: s */
    public Note f63155s;

    /* renamed from: s1 */
    public InterfaceC40497b f63156s1;

    /* renamed from: t1 */
    public NoteBook f63158t1;

    /* renamed from: u */
    public boolean f63159u;

    /* renamed from: u1 */
    public NoteBook f63160u1;

    /* renamed from: v */
    public ViewOnClickListenerC18493b0 f63161v;

    /* renamed from: w */
    public ViewOnClickListenerC18493b0 f63163w;

    /* renamed from: w1 */
    public double f63164w1;

    /* renamed from: x */
    public boolean f63165x;

    /* renamed from: x1 */
    public boolean f63166x1;

    /* renamed from: y */
    public boolean f63167y;

    /* renamed from: p */
    public String f63149p = "";

    /* renamed from: t */
    public boolean f63157t = true;

    /* renamed from: z */
    public int f63169z = 0;

    /* renamed from: H */
    public boolean f63099H = false;

    /* renamed from: I */
    public boolean f63100I = true;

    /* renamed from: K */
    public boolean f63102K = false;

    /* renamed from: N */
    public Handler f63105N = new HandlerC33023b(this);

    /* renamed from: R */
    public long f63110R = 0;

    /* renamed from: U */
    public boolean f63113U = false;

    /* renamed from: V */
    public ArrayList<ForwardPictureInfo> f63114V = null;

    /* renamed from: W */
    public ArrayList<Attachment> f63116W = null;

    /* renamed from: g1 */
    public boolean f63133g1 = false;

    /* renamed from: h1 */
    public boolean f63134h1 = false;

    /* renamed from: l1 */
    public boolean f63142l1 = true;

    /* renamed from: m1 */
    public boolean f63144m1 = true;

    /* renamed from: n1 */
    public boolean f63146n1 = true;

    /* renamed from: v1 */
    public boolean f63162v1 = true;

    /* renamed from: y1 */
    public boolean f63168y1 = true;

    /* renamed from: z1 */
    public String f63170z1 = "";

    /* renamed from: A1 */
    public boolean f63085A1 = false;

    /* renamed from: B1 */
    public boolean f63087B1 = false;

    /* renamed from: C1 */
    public Uri f63090C1 = null;

    /* renamed from: D1 */
    public CToolbar.InterfaceC8173c f63092D1 = new C17576k();

    /* renamed from: E1 */
    public boolean f63094E1 = false;

    /* renamed from: G1 */
    public C14123t.a f63098G1 = new C17589q0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a */
    public class C17553a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f63171a;

        public C17553a(final Note val$note) {
            this.f63171a = val$note;
        }

        /* renamed from: a */
        public Boolean m68691a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f63171a == null) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            try {
                if (CreateNoteEditorFragment.this.f63094E1) {
                    C17335g.m67238p(CreateNoteEditorFragment.this.getContext().getApplicationContext()).m67249L(CreateNoteEditorFragment.this.f63139k);
                    if (CreateNoteEditorFragment.this.f63155s != null) {
                        CreateNoteEditorFragment.this.f63155s.setIsNormalSave(0);
                        C17335g.m67238p(CreateNoteEditorFragment.this.getContext().getApplicationContext()).m67243F(CreateNoteEditorFragment.this.f63155s);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool2;
                }
                C17335g.m67238p(CreateNoteEditorFragment.this.getContext().getApplicationContext()).m67249L(CreateNoteEditorFragment.this.f63139k);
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
            Boolean boolM68691a = m68691a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68691a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a0 */
    public class C17554a0 implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a0$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63174a;

            public a(final TData val$data) {
                this.f63174a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateNoteEditorFragment.this.f63145n).m67579j(CreateNoteEditorFragment.this.f63139k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63174a.getData());
                CreateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                InterfaceC17561c1 interfaceC17561c1 = createNoteEditorFragment.f63148o1;
                if (interfaceC17561c1 != null) {
                    interfaceC17561c1.mo68697i0();
                } else {
                    createNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17554a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String message;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                    CreateNoteEditorFragment.this.m68671Ec("-----publishForTeachPlan---==true");
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            try {
                                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                                createNoteEditorFragment.m68690yc(createNoteEditorFragment.f63139k).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                                return;
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                return;
                            }
                        }
                        C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, tData.getErrorMsg()).m23623s();
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && !C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                CreateNoteEditorFragment.this.m68671Ec("-----publishForTeachPlan---==true");
                CreateNoteEditorFragment.this.mo68475Mb(true);
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = "发表失败";
                }
                C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a1 */
    public class C17555a1 implements CommonHtmlEditorFragment.InterfaceC7749m2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a1$a */
        public class a implements Observer<Void> {

            /* renamed from: a */
            public final /* synthetic */ EditorData f63177a;

            public a(final EditorData val$editorData) {
                this.f63177a = val$editorData;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Void unused) {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.f63133g1 = false;
                createNoteEditorFragment.f63139k.setEditStatus(5);
                CreateNoteEditorFragment.this.m68629oc(this.f63177a, false);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a1$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isContent;

            public b(final boolean val$isContent) {
                this.val$isContent = val$isContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNoteEditorFragment.this.m68671Ec("-----isExistContent-----isContent==" + this.val$isContent);
                CreateNoteEditorFragment.this.mo68475Mb(this.val$isContent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$a1$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$attachment;

            public c(final UploadAttachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateNoteEditorFragment.this.f63169z != 2) {
                    C8700c4.m33018k(CreateNoteEditorFragment.this.f63145n).m33022g(this.val$attachment);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17555a1() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: O */
        public void mo29692O(int time, String cid, String attachmentStr) {
            CreateNoteEditorFragment.this.mo68684dd(time, cid, attachmentStr);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: V */
        public void mo29694V() {
            CreateNoteEditorFragment.this.m68531Ib();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: X */
        public void mo29695X(boolean isContent) {
            if (CreateNoteEditorFragment.this.f63105N != null) {
                CreateNoteEditorFragment.this.f63105N.post(new b(isContent));
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Y */
        public void mo29696Y(EditorData editorData, boolean isRecording, int action) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateNoteEditorFragment.this.m68671Ec("-----setLisenters-----------------onSaveContent-----action==" + action);
            if (action == 0) {
                if (editorData != null) {
                    CreateNoteEditorFragment.this.mo68478Zb(editorData, isRecording);
                    return;
                }
                return;
            }
            if (action == 1) {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.f63133g1 = false;
                createNoteEditorFragment.mo68492pc(editorData, isRecording);
                return;
            }
            if (action == 2) {
                CreateNoteEditorFragment.this.f63168y1 = true;
                CreateNoteEditorFragment.this.m68521Fc(editorData, false, true, isRecording);
                return;
            }
            if (action == 3) {
                CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
                CreateNoteEditorFragment.this.f26984e.setResult(-1);
                CreateNoteEditorFragment.this.m68629oc(editorData, false);
            } else if (action == 4) {
                if ((editorData != null && (!TextUtils.isEmpty(editorData.getTitle()) || !TextUtils.isEmpty(editorData.getContent()))) || isRecording) {
                    CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
                    CreateNoteEditorFragment.this.m68629oc(editorData, isRecording);
                    return;
                }
                try {
                    CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment2.m68689xc(createNoteEditorFragment2.f63139k, true).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a(editorData));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Z */
        public void mo29697Z() {
            CreateNoteEditorFragment.this.mo68490nc();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: a0 */
        public void mo29698a0(boolean isContent, int action) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateNoteEditorFragment.this.m68678Tb(action);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: b0 */
        public void mo29699b0() {
            CreateNoteEditorFragment.this.f63169z = 0;
            CreateNoteEditorFragment.this.m68671Ec("-----onNoWifiCancel-----isChange==true");
            CreateNoteEditorFragment.this.mo68475Mb(true);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: c0 */
        public boolean mo29700c0() {
            return CreateNoteEditorFragment.this.mo68493qc();
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: d0 */
        public void mo29701d0() {
            if (CreateNoteEditorFragment.this.f63113U) {
                CreateNoteEditorFragment.this.mo68476Nc();
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: f0 */
        public void mo29703f0(boolean isChange) {
            CreateNoteEditorFragment.this.m68671Ec("-----onChangeButtonStatus-----isChange==" + isChange);
            CreateNoteEditorFragment.this.mo68475Mb(isChange);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: g0 */
        public void mo29704g0(UploadAttachment attachment) {
            if (CreateNoteEditorFragment.this.f63105N != null) {
                CreateNoteEditorFragment.this.f63105N.postDelayed(new c(attachment), 500L);
            }
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
            if (CreateNoteEditorFragment.this.f63169z != 1) {
                if (CreateNoteEditorFragment.this.f63169z == 2) {
                    CreateNoteEditorFragment.this.f26984e.setResult(-1);
                    CommonHtmlEditorFragment commonHtmlEditorFragment = CreateNoteEditorFragment.this.f63137j;
                    if (commonHtmlEditorFragment != null) {
                        commonHtmlEditorFragment.m29552Xd(3);
                    }
                    CreateNoteEditorFragment.this.f63169z = 0;
                    return;
                }
                return;
            }
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            if (createNoteEditorFragment.f63150p1) {
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = createNoteEditorFragment.f63137j;
                if (commonHtmlEditorFragment2 != null) {
                    commonHtmlEditorFragment2.m29556Yd(1, true);
                }
                CreateNoteEditorFragment.this.f63169z = 0;
                return;
            }
            CommonHtmlEditorFragment commonHtmlEditorFragment3 = createNoteEditorFragment.f63137j;
            if (commonHtmlEditorFragment3 != null) {
                commonHtmlEditorFragment3.m29556Yd(1, createNoteEditorFragment.f63094E1);
            }
            CreateNoteEditorFragment.this.f63169z = 0;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: q */
        public void mo29705q() {
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: z */
        public void mo29706z(Attachment attachment) {
            if (attachment != null) {
                CreateNoteEditorFragment.this.f63139k.setTempAttachment(attachment);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: K */
        public void mo29691K() {
            if (C23913a.m97492h0() != null) {
                C23913a.m97473M0(CreateNoteEditorFragment.this.f63146n1);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: T */
        public void mo29693T(String type) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: e0 */
        public void mo29702e0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$b */
    public class C17556b implements Observer<Object> {
        public C17556b() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            C17373o.m67576n(CreateNoteEditorFragment.this.f63145n).m67579j(CreateNoteEditorFragment.this.f63139k.getCid(), null);
            CreateNoteEditorFragment.this.f63137j.m29458Ac();
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$b0 */
    public class C17557b0 implements Observer<C32518b<TData<String>>> {
        public C17557b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String message;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                    CreateNoteEditorFragment.this.m68671Ec("-----publishForCommonLog---==true");
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            Intent intent = new Intent();
                            intent.putExtra("cid", CreateNoteEditorFragment.this.f63139k.getCid());
                            CreateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                            InterfaceC17561c1 interfaceC17561c1 = createNoteEditorFragment.f63148o1;
                            if (interfaceC17561c1 != null) {
                                interfaceC17561c1.mo68697i0();
                                return;
                            } else {
                                createNoteEditorFragment.f26984e.finish();
                                return;
                            }
                        }
                        C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, tData.getErrorMsg()).m23623s();
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                CreateNoteEditorFragment.this.mo68475Mb(true);
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = "发表失败";
                }
                C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$b1 */
    public class C17558b1 implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63181a;

        public C17558b1(final MediatorLiveData val$liveData) {
            this.f63181a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MediatorLiveData mediatorLiveData = this.f63181a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$c */
    public class C17559c implements Observer<Void> {
        public C17559c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$c0 */
    public class DialogInterfaceOnClickListenerC17560c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17560c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoteEditorFragment.this.m68688vc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$c1 */
    public interface InterfaceC17561c1 {
        /* renamed from: i0 */
        void mo68697i0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$d */
    public class C17562d implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f63185a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63186b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$d$a */
        public class a implements Observer<Boolean> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean aBoolean) {
                if (aBoolean != null && aBoolean.booleanValue()) {
                    C17353h.m67404p(CreateNoteEditorFragment.this.f63145n).m67411r();
                }
                CreateNoteEditorFragment.this.f26984e.finish();
            }
        }

        public C17562d(final EditorData val$editorData, final boolean val$isRecoding) {
            this.f63185a = val$editorData;
            this.f63186b = val$isRecoding;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            createNoteEditorFragment.f63133g1 = true;
            createNoteEditorFragment.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.m68629oc(this.f63185a, false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
            CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.f26984e.setResult(-1);
            CreateNoteEditorFragment.this.m68629oc(this.f63185a, this.f63186b);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
            CreateNoteEditorFragment.this.f63137j.m29458Ac();
            try {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.m68686n9(createNoteEditorFragment.f63139k).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a());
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$d0 */
    public class C17563d0 implements InterfaceC40499d<Object> {
        public C17563d0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            CreateNoteEditorFragment.this.f26984e.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$e */
    public class C17564e implements Observer<Void> {
        public C17564e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$e0 */
    public class C17565e0 implements InterfaceC40498c<Object> {
        public C17565e0() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            if (createNoteEditorFragment.f63159u) {
                createNoteEditorFragment.f63143m.m67249L(CreateNoteEditorFragment.this.f63139k);
                CreateNoteEditorFragment.this.f63143m.m67243F(CreateNoteEditorFragment.this.f63155s);
            } else {
                createNoteEditorFragment.f63143m.m67246I(CreateNoteEditorFragment.this.f63139k);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$f */
    public class C17566f implements Observer<Void> {
        public C17566f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$f0 */
    public class C17567f0 implements Observer<NoteBook> {
        public C17567f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            CommonHtmlEditorFragment commonHtmlEditorFragment = createNoteEditorFragment.f63137j;
            if (commonHtmlEditorFragment != null) {
                commonHtmlEditorFragment.m29587ge(createNoteEditorFragment.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
            }
            CreateNoteEditorFragment.this.f63123Z0.setTextColor(-13421773);
            CreateNoteEditorFragment.this.m68576Wc();
            CreateNoteEditorFragment.this.m68580Xc();
            if (CreateNoteEditorFragment.this.f63157t) {
                CreateNoteEditorFragment.this.m68602ec(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$g */
    public class C17568g implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f63194a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63195b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$g$a */
        public class a implements Observer<Void> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Void unused) {
                C17353h.m67404p(CreateNoteEditorFragment.this.f63145n).m67411r();
                CreateNoteEditorFragment.this.f26984e.finish();
            }
        }

        public C17568g(final EditorData val$editorData, final boolean val$isRecoding) {
            this.f63194a = val$editorData;
            this.f63195b = val$isRecoding;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            createNoteEditorFragment.f63133g1 = true;
            createNoteEditorFragment.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.m68629oc(this.f63194a, false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
            CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.f26984e.setResult(-1);
            CreateNoteEditorFragment.this.m68629oc(this.f63194a, this.f63195b);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
            CreateNoteEditorFragment.this.f63139k.setTempAttachment_str(null);
            CreateNoteEditorFragment.this.f63139k.setTempAttachment(null);
            CreateNoteEditorFragment.this.f63137j.m29458Ac();
            try {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.m68689xc(createNoteEditorFragment.f63139k, false).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a());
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$g0 */
    public class C17569g0 implements InterfaceC40498c<Boolean> {
        public C17569g0() {
        }

        /* renamed from: a */
        public Boolean m68703a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            if (createNoteEditorFragment.f63087B1) {
                createNoteEditorFragment.f63151q = createNoteEditorFragment.m68607gc();
            }
            if (CreateNoteEditorFragment.this.f63090C1 != null) {
                CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                createNoteEditorFragment2.f63091D = createNoteEditorFragment2.m68657wc(createNoteEditorFragment2.f63090C1);
            }
            if (CreateNoteEditorFragment.this.f63168y1) {
                CreateNoteEditorFragment createNoteEditorFragment3 = CreateNoteEditorFragment.this;
                Note note = createNoteEditorFragment3.f63139k;
                if (note != null) {
                    createNoteEditorFragment3.f63136i1 = note.getCid();
                }
                if (!TextUtils.isEmpty(CreateNoteEditorFragment.this.f63136i1)) {
                    Note noteM67271v = C17335g.m67238p(CreateNoteEditorFragment.this.f26984e).m67271v(CreateNoteEditorFragment.this.f63136i1);
                    if (noteM67271v == null) {
                        noteM67271v = C17337i.m67293t(CreateNoteEditorFragment.this.f63145n).m67335w(CreateNoteEditorFragment.this.f63136i1);
                    }
                    if (noteM67271v != null) {
                        CreateNoteEditorFragment.this.f63139k = noteM67271v;
                    }
                }
            } else {
                CreateNoteEditorFragment createNoteEditorFragment4 = CreateNoteEditorFragment.this;
                if (createNoteEditorFragment4.f63139k == null && !TextUtils.isEmpty(createNoteEditorFragment4.f63136i1)) {
                    CreateNoteEditorFragment createNoteEditorFragment5 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment5.f63139k = C17337i.m67293t(createNoteEditorFragment5.f63145n).m67335w(CreateNoteEditorFragment.this.f63136i1);
                }
            }
            CreateNoteEditorFragment createNoteEditorFragment6 = CreateNoteEditorFragment.this;
            Note note2 = createNoteEditorFragment6.f63139k;
            List<Note> listM67267r = null;
            Note noteM67271v2 = null;
            if (note2 != null) {
                note2.getEditorData();
                CreateNoteEditorFragment createNoteEditorFragment7 = CreateNoteEditorFragment.this;
                createNoteEditorFragment7.f63155s = (Note) C22765e0.m91329a(createNoteEditorFragment7.f63139k);
                CreateNoteEditorFragment createNoteEditorFragment8 = CreateNoteEditorFragment.this;
                createNoteEditorFragment8.f63159u = true;
                if (createNoteEditorFragment8.f63139k.getEditStatus() == 5) {
                    CreateNoteEditorFragment.this.f63094E1 = true;
                } else {
                    String cid = CreateNoteEditorFragment.this.f63139k.getCid();
                    if (CreateNoteEditorFragment.this.f63168y1) {
                        noteM67271v2 = CreateNoteEditorFragment.this.f63143m.m67271v(cid);
                    }
                    if (noteM67271v2 != null && noteM67271v2.getUpdateTime() > CreateNoteEditorFragment.this.f63139k.getUpdateTime()) {
                        CreateNoteEditorFragment createNoteEditorFragment9 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment9.f63139k = noteM67271v2;
                        createNoteEditorFragment9.f63094E1 = true;
                        CreateNoteEditorFragment createNoteEditorFragment10 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment10.f63155s = (Note) C22765e0.m91329a(createNoteEditorFragment10.f63139k);
                    } else {
                        CreateNoteEditorFragment.this.f63139k.setCid(cid);
                        if (CreateNoteEditorFragment.this.f63139k.getEditorData() != null) {
                            CreateNoteEditorFragment.this.f63139k.setEditorId(cid);
                            CreateNoteEditorFragment.this.f63139k.getEditorData().setId(cid);
                        }
                    }
                    CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
                }
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            if (createNoteEditorFragment6.f63101J) {
                listM67267r = CreateNoteEditorFragment.this.f63143m.m67267r(5, CreateNoteEditorFragment.this.f63097G);
            }
            if (listM67267r != null && !listM67267r.isEmpty()) {
                CreateNoteEditorFragment.this.f63139k = listM67267r.get(0);
                CreateNoteEditorFragment.this.f63094E1 = true;
            }
            CreateNoteEditorFragment createNoteEditorFragment11 = CreateNoteEditorFragment.this;
            if (createNoteEditorFragment11.f63139k == null) {
                createNoteEditorFragment11.f63139k = new Note();
                if (!TextUtils.isEmpty(CreateNoteEditorFragment.this.f63136i1)) {
                    CreateNoteEditorFragment createNoteEditorFragment12 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment12.f63139k.setCid(createNoteEditorFragment12.f63136i1);
                } else {
                    CreateNoteEditorFragment.this.f63139k.setCid(UUID.randomUUID().toString());
                }
                CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
            }
            CreateNoteEditorFragment createNoteEditorFragment13 = CreateNoteEditorFragment.this;
            createNoteEditorFragment13.f63139k.setRelationId(createNoteEditorFragment13.f63097G);
            C6335d.m22919d().m23008u().mo22909i("CreateNote", "setRelationId==" + CreateNoteEditorFragment.this.f63097G);
            CreateNoteEditorFragment createNoteEditorFragment14 = CreateNoteEditorFragment.this;
            createNoteEditorFragment14.f63159u = false;
            if (createNoteEditorFragment14.f63139k.getEditorData() == null) {
                EditorData editorData = new EditorData();
                editorData.setId(CreateNoteEditorFragment.this.f63139k.getCid());
                CreateNoteEditorFragment.this.f63139k.setEditorData(editorData);
            }
            if (CreateNoteEditorFragment.this.f63094E1) {
                CreateNoteEditorFragment createNoteEditorFragment15 = CreateNoteEditorFragment.this;
                createNoteEditorFragment15.f63155s = (Note) C22765e0.m91329a(createNoteEditorFragment15.f63139k);
            }
            Boolean bool2 = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM68703a = m68703a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68703a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$h */
    public class C17570h implements Observer<Void> {
        public C17570h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            C17353h.m67404p(CreateNoteEditorFragment.this.f63145n).m67411r();
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$h0 */
    public class C17571h0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f63200a;

        public C17571h0(final MediatorLiveData val$liveData) {
            this.f63200a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            this.f63200a.postValue(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            this.f63200a.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$i */
    public class C17572i implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f63202a;

        public C17572i(final InterfaceC40499d val$jobCallback) {
            this.f63202a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            InterfaceC40499d interfaceC40499d = this.f63202a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(aBoolean);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f63202a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$i0 */
    public class C17573i0 implements InterfaceC40498c<NoteBook> {
        public C17573i0() {
        }

        /* renamed from: a */
        public NoteBook m68707a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note note = CreateNoteEditorFragment.this.f63139k;
            if (note != null && !TextUtils.isEmpty(note.getNotebookCid())) {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.f63151q = createNoteEditorFragment.f63153r.m67176C(CreateNoteEditorFragment.this.f63139k.getNotebookCid());
            }
            NoteBook noteBook = CreateNoteEditorFragment.this.f63151q;
            if (noteBook != null) {
                if (noteBook.getCategory() == 6) {
                    CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment2.f63160u1 = createNoteEditorFragment2.f63151q;
                    CreateNoteEditorFragment createNoteEditorFragment3 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment3.f63158t1 = createNoteEditorFragment3.m68679Ub(createNoteEditorFragment3.f63151q);
                    if (CreateNoteEditorFragment.this.f63158t1 != null) {
                        String pcid = CreateNoteEditorFragment.this.f63158t1.getPcid();
                        if (TextUtils.isEmpty(pcid)) {
                            CreateNoteEditorFragment.this.f63151q = null;
                        } else {
                            CreateNoteEditorFragment createNoteEditorFragment4 = CreateNoteEditorFragment.this;
                            createNoteEditorFragment4.f63151q = createNoteEditorFragment4.f63153r.m67176C(pcid);
                        }
                    }
                    CreateNoteEditorFragment createNoteEditorFragment5 = CreateNoteEditorFragment.this;
                    if (!createNoteEditorFragment5.f63159u) {
                        if (createNoteEditorFragment5.f63160u1 != null) {
                            double unused = CreateNoteEditorFragment.this.f63164w1;
                        }
                    } else {
                        Note note2 = createNoteEditorFragment5.f63139k;
                        if (note2 != null) {
                            createNoteEditorFragment5.f63164w1 = note2.getSort();
                        }
                    }
                } else if (CreateNoteEditorFragment.this.f63151q.getCategory() == 5) {
                    CreateNoteEditorFragment createNoteEditorFragment6 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment6.f63158t1 = createNoteEditorFragment6.f63151q;
                    if (TextUtils.isEmpty(CreateNoteEditorFragment.this.f63158t1.getPcid())) {
                        CreateNoteEditorFragment.this.f63151q = null;
                    } else {
                        CreateNoteEditorFragment createNoteEditorFragment7 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment7.f63151q = createNoteEditorFragment7.f63153r.m67176C(CreateNoteEditorFragment.this.f63158t1.getPcid());
                    }
                    CreateNoteEditorFragment createNoteEditorFragment8 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment8.f63160u1 = createNoteEditorFragment8.f63153r.m67174A(CreateNoteEditorFragment.this.f63158t1.getCid());
                    CreateNoteEditorFragment createNoteEditorFragment9 = CreateNoteEditorFragment.this;
                    if (!createNoteEditorFragment9.f63159u) {
                        if (createNoteEditorFragment9.f63160u1 != null) {
                            double unused2 = CreateNoteEditorFragment.this.f63164w1;
                        }
                    } else {
                        Note note3 = createNoteEditorFragment9.f63139k;
                        if (note3 != null) {
                            createNoteEditorFragment9.f63164w1 = note3.getSort();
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
            NoteBook noteBookM68707a = m68707a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM68707a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$j */
    public class C17574j implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f63205a;

        public C17574j(final EditorData val$editorData) {
            this.f63205a = val$editorData;
        }

        /* renamed from: a */
        public Boolean m68708a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentItems contentItems = new ContentItems(CreateNoteEditorFragment.this.f26984e);
            contentItems.setContentText(this.f63205a.getNoteContent());
            ArrayList<NoteImage> allNoteImages = contentItems.getAllNoteImages();
            if (allNoteImages != null && !allNoteImages.isEmpty()) {
                for (NoteImage noteImage : allNoteImages) {
                    if (TextUtils.isEmpty(noteImage.getImgUrl()) && !TextUtils.isEmpty(noteImage.getLocalPath())) {
                        z11 = false;
                        break;
                    }
                }
                z11 = true;
            } else {
                z11 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM68708a = m68708a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM68708a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$j0 */
    public class ViewOnClickListenerC17575j0 implements View.OnClickListener {
        public ViewOnClickListenerC17575j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateNoteEditorFragment.this.m68552Pc(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$k */
    public class C17576k implements CToolbar.InterfaceC8173c {
        public C17576k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CreateNoteEditorFragment.this.f63115V0.getLeftAction()) {
                CreateNoteEditorFragment.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$k0 */
    public class C17577k0 implements InterfaceC40498c<ArrayList<NoteBook>> {
        public C17577k0() {
        }

        /* renamed from: a */
        public ArrayList<NoteBook> m68709a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayList = new ArrayList<>(CreateNoteEditorFragment.this.f63153r.m67183J());
            if (!arrayList.isEmpty()) {
                NoteBook noteBook = new NoteBook();
                noteBook.setCid("");
                noteBook.setOpenedState(-1);
                noteBook.setName(CreateNoteEditorFragment.this.getString(C8207R.string.comment_root_folder));
                arrayList.add(0, noteBook);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayListM68709a = m68709a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM68709a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$l */
    public class C17578l implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f63210a;

        /* renamed from: b */
        public final /* synthetic */ EditorData f63211b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63212c;

        public C17578l(final boolean val$isBack, final EditorData val$editorData, final boolean val$isRecoding) {
            this.f63210a = val$isBack;
            this.f63211b = val$editorData;
            this.f63212c = val$isRecoding;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e) || aBoolean == null) {
                return;
            }
            if (!aBoolean.booleanValue()) {
                CreateNoteEditorFragment.this.mo68475Mb(true);
                C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, "正在上传图片，请稍后再试").m23623s();
            } else if (this.f63210a) {
                CreateNoteEditorFragment.this.f26984e.finish();
            } else {
                CreateNoteEditorFragment.this.m68562Sb(this.f63211b, true, this.f63212c);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$l0 */
    public class C17579l0 implements InterfaceC40499d<ArrayList<NoteBook>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f63214a;

        public C17579l0(final boolean val$isEmptyLoad) {
            this.f63214a = val$isEmptyLoad;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteBook> noteBookArrayList) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f63145n)) {
                return;
            }
            if (noteBookArrayList != null && noteBookArrayList.size() > 0) {
                CreateNoteEditorFragment.this.m68580Xc();
                C16969g.m65746l().m65766m();
                return;
            }
            if (this.f63214a) {
                CreateNoteEditorFragment.this.m68563Sc();
            } else {
                CreateNoteEditorFragment.this.f63157t = false;
                CreateNoteEditorFragment.this.m68580Xc();
            }
            CreateNoteEditorFragment.this.f63123Z0.setClickable(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$m */
    public class C17580m implements InterfaceC40499d<NoteSaveResult> {

        /* renamed from: a */
        public final /* synthetic */ Note f63216a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63217b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63218c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$m$a */
        public class a implements InterfaceC40499d<TData<String>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<String> data) {
                CreateNoteEditorFragment.this.m68559Rc(data);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public C17580m(final Note val$note, final boolean val$sync, final boolean val$isAutoSave) {
            this.f63216a = val$note;
            this.f63217b = val$sync;
            this.f63218c = val$isAutoSave;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteSaveResult noteSaveResult) {
            NoteBook noteBook;
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f63145n)) {
                return;
            }
            CreateNoteEditorFragment.this.m68671Ec("-----saveNote---onPostExecute-----------------------");
            if (this.f63216a.getEditStatus() == 2) {
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                CreateNoteEditorFragment.this.m68671Ec("-----saveNote---onPostExecute1--note.getEditStatus() == 2");
                CreateNoteEditorFragment.this.mo68475Mb(true);
                return;
            }
            if (!noteSaveResult.isSaveSuccess() && this.f63217b) {
                if (CreateNoteEditorFragment.this.f63126b0) {
                    C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, "教案提交失败，请稍后再试").m23623s();
                } else {
                    C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, "笔记入库失败，请稍后再试").m23623s();
                }
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                CreateNoteEditorFragment.this.m68671Ec("-----saveNote---onPostExecute2--!aVoid && sync------------");
                CreateNoteEditorFragment.this.mo68475Mb(true);
                return;
            }
            String newCid = noteSaveResult.getNewCid();
            CreateNoteEditorFragment.this.m68569Uc();
            CreateNoteEditorFragment.this.m68566Tc();
            if (!this.f63217b) {
                if (this.f63218c) {
                    return;
                }
                CreateNoteEditorFragment.this.m68671Ec("-----saveNote---onPostExecute--!sync && !isAutoSave------------");
                C17353h.m67404p(CreateNoteEditorFragment.this.getContext()).m67411r();
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                InterfaceC17561c1 interfaceC17561c1 = createNoteEditorFragment.f63148o1;
                if (interfaceC17561c1 != null) {
                    interfaceC17561c1.mo68697i0();
                    return;
                } else {
                    createNoteEditorFragment.f26984e.finish();
                    return;
                }
            }
            CreateNoteEditorFragment.this.m68555Qb(this.f63216a);
            if (TextUtils.equals(C7685b.m29117f(CreateNoteEditorFragment.this.f63145n).m29132g(), this.f63216a.getCid())) {
                C7685b.m29117f(CreateNoteEditorFragment.this.f63145n).m29129c();
            }
            if (!TextUtils.isEmpty(newCid)) {
                this.f63216a.setCid(newCid);
                this.f63216a.setEditorId(newCid);
                if (this.f63216a.getEditorData() != null) {
                    this.f63216a.getEditorData().setId(newCid);
                }
            }
            if (this.f63216a.getEditStatus() != 0) {
                C17373o.m67576n(CreateNoteEditorFragment.this.f63145n).m67579j(this.f63216a.getCid(), new a());
                if (CreateNoteEditorFragment.this.f63126b0 || ((CreateNoteEditorFragment.this.f63102K && CreateNoteEditorFragment.this.f63147o != C10883e.f36814A) || CreateNoteEditorFragment.this.f63085A1)) {
                    CreateNoteEditorFragment.this.f63104M.setText(CreateNoteEditorFragment.this.getString(C8207R.string.note_isending));
                    return;
                }
            }
            if (CreateNoteEditorFragment.this.f63102K || (CreateNoteEditorFragment.this.f63147o == C10883e.f36814A && CreateNoteEditorFragment.this.f63088C != 21 && ((noteBook = CreateNoteEditorFragment.this.f63151q) == null || noteBook.getOpenedState() == 0))) {
                CreateNoteEditorFragment.this.m68544Mc();
            }
            if (CreateNoteEditorFragment.this.f63147o == C10883e.f36814A) {
                NoteInfo noteInfoM68541Lb = CreateNoteEditorFragment.this.m68541Lb(this.f63216a);
                CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                if (!createNoteEditorFragment2.f63159u) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68541Lb, true));
                } else if (createNoteEditorFragment2.f63147o == C10883e.f36814A && CreateNoteEditorFragment.this.f63159u) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68541Lb, false));
                }
            }
            if (CreateNoteEditorFragment.this.f63147o == C10883e.f36861j) {
                C6518a.m23605j(CreateNoteEditorFragment.this.f63145n, C8207R.string.forward_successful).m23623s();
            }
            CreateNoteEditorFragment.this.m68511Cc(this.f63216a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$m0 */
    public class C17581m0 implements InterfaceC40499d {
        public C17581m0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            CreateNoteEditorFragment.this.m68602ec(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$n */
    public class C17582n implements InterfaceC40498c<NoteSaveResult> {

        /* renamed from: a */
        public final /* synthetic */ Note f63222a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63223b;

        /* renamed from: c */
        public final /* synthetic */ boolean f63224c;

        public C17582n(final Note val$note, final boolean val$sync, final boolean val$isAutoSave) {
            this.f63222a = val$note;
            this.f63223b = val$sync;
            this.f63224c = val$isAutoSave;
        }

        /* renamed from: a */
        public NoteSaveResult m68714a() {
            boolean zM67295F;
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteSaveResult noteSaveResult = new NoteSaveResult();
            boolean z11 = true;
            if (this.f63222a.getEditStatus() != 2) {
                if (this.f63223b) {
                    if (CreateNoteEditorFragment.this.f63139k.getEditStatus() == 5) {
                        CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                        if (createNoteEditorFragment.f63159u && !createNoteEditorFragment.f63094E1) {
                            CreateNoteEditorFragment.this.f63139k.setEditStatus(1);
                        } else {
                            CreateNoteEditorFragment.this.f63139k.setEditStatus(3);
                        }
                    }
                    EditorData editorData = CreateNoteEditorFragment.this.f63139k.getEditorData();
                    if (editorData != null) {
                        editorData.setId(CreateNoteEditorFragment.this.f63139k.getCid());
                        CreateNoteEditorFragment.this.f63139k.setEditorData(editorData);
                        Note note = CreateNoteEditorFragment.this.f63139k;
                        note.setEditorId(note.getCid());
                    }
                    this.f63222a.setRelationId("");
                }
                if (this.f63224c) {
                    this.f63222a.setIsNormalSave(1);
                } else {
                    this.f63222a.setIsNormalSave(0);
                }
                if (this.f63222a.getEditorData() != null && (this.f63222a.getEditorData() == null || TextUtils.isEmpty(this.f63222a.getContent()) || !TextUtils.isEmpty(this.f63222a.getEditorData().getContent()))) {
                    if (!CreateNoteEditorFragment.this.f63150p1) {
                        if (!this.f63223b) {
                            Note note2 = (Note) C22765e0.m91329a(this.f63222a);
                            note2.setIsSync(0);
                            if (CreateNoteEditorFragment.this.f63160u1 != null && CreateNoteEditorFragment.this.f63158t1 != null) {
                                JSONObject jSONObject = new JSONObject();
                                if (!TextUtils.isEmpty(note2.getExtension())) {
                                    try {
                                        jSONObject = new JSONObject(note2.getExtension());
                                    } catch (JSONException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                CreateNoteEditorFragment.this.f63160u1.setParent(CreateNoteEditorFragment.this.f63158t1);
                                try {
                                    jSONObject.put("subjectNoteBook", new JSONObject(C41243d.m166798a().m107913D(CreateNoteEditorFragment.this.f63160u1)));
                                } catch (JSONException e12) {
                                    e12.printStackTrace();
                                }
                                note2.setExtension(jSONObject.toString());
                            } else if (!TextUtils.isEmpty(this.f63222a.getExtension())) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject(this.f63222a.getExtension());
                                    if (jSONObject2.has("subjectNoteBook")) {
                                        jSONObject2.remove("subjectNoteBook");
                                    }
                                    this.f63222a.setExtension(jSONObject2.toString());
                                } catch (JSONException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            zM67295F = CreateNoteEditorFragment.this.f63143m.m67243F(note2);
                        } else {
                            if (!TextUtils.isEmpty(this.f63222a.getExtension())) {
                                try {
                                    JSONObject jSONObject3 = new JSONObject(this.f63222a.getExtension());
                                    if (jSONObject3.has("subjectNoteBook")) {
                                        jSONObject3.remove("subjectNoteBook");
                                    }
                                    this.f63222a.setExtension(jSONObject3.toString());
                                } catch (JSONException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                            if (createNoteEditorFragment2.f63159u && createNoteEditorFragment2.f63094E1) {
                                C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----true");
                                if (CreateNoteEditorFragment.this.f63141l.m67326m(this.f63222a.getCid())) {
                                    zM67295F = CreateNoteEditorFragment.this.f63141l.m67295F(this.f63222a);
                                } else {
                                    Note note3 = (Note) C22765e0.m91329a(this.f63222a);
                                    String string = UUID.randomUUID().toString();
                                    C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----true---cid=" + string);
                                    note3.setCid(string);
                                    if (note3.getEditorData() != null) {
                                        note3.getEditorData().setId(string);
                                    }
                                    note3.setEditorId(string);
                                    noteSaveResult.setNewCid(string);
                                    zM67295F = CreateNoteEditorFragment.this.f63141l.m67295F(note3);
                                }
                            } else {
                                C6335d.m22919d().mo22935D("-----saveNote1-----edit && isFromDraft----false");
                                zM67295F = CreateNoteEditorFragment.this.f63141l.m67295F(this.f63222a);
                            }
                        }
                    } else {
                        zM67295F = true;
                    }
                } else {
                    C6335d.m22917b().m22960c("-----saveNote-----doInBackground-----content==" + this.f63222a.getContent() + "----" + this.f63222a.getEditorData().getContent());
                    zM67295F = false;
                }
                if (CreateNoteEditorFragment.this.f63126b0) {
                    C6335d.m22919d().mo22935D("-----saveNote-----doInBackground---------isFromClass");
                    noteSaveResult.setSaveSuccess(zM67295F);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return noteSaveResult;
                }
                NoteBook noteBook = CreateNoteEditorFragment.this.f63151q;
                if (noteBook == null) {
                    noteBook = new NoteBook();
                    noteBook.setCid("");
                    noteBook.setName("根目录");
                    noteBook.setOpenedState(0);
                    noteBook.setOperable(1);
                    noteBook.setDisplayable(1);
                }
                CreateNoteEditorFragment.this.m68528Hc(noteBook);
                z11 = zM67295F;
            }
            noteSaveResult.setSaveSuccess(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteSaveResult;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteSaveResult doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteSaveResult noteSaveResultM68714a = m68714a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteSaveResultM68714a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$n0 */
    public class C17583n0 implements NoteCreateDialog.InterfaceC18840m {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$n0$a */
        public class a implements C18504e.d {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$n0$a$a, reason: collision with other inner class name */
            public class C42116a implements InterfaceC24110v {
                public C42116a() {
                }

                @Override // com.chaoxing.study.account.InterfaceC24110v
                /* renamed from: a */
                public void mo30046a() {
                    CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                    CommonHtmlEditorFragment commonHtmlEditorFragment = createNoteEditorFragment.f63137j;
                    if (commonHtmlEditorFragment != null) {
                        commonHtmlEditorFragment.m29587ge(createNoteEditorFragment.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
                    }
                    CreateNoteEditorFragment.this.m68576Wc();
                }
            }

            public a() {
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: a */
            public void mo57058a(Group group, boolean success) {
                CreateNoteEditorFragment.this.f63096F1.dismiss();
                if (success) {
                    CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
                    CreateNoteEditorFragment.this.f26984e.finish();
                }
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: b */
            public void mo57059b(NoteBook noteBook, boolean success) {
                if (success) {
                    if ("-1".equals(noteBook.getCid())) {
                        CreateNoteEditorFragment.this.f63151q = null;
                    } else {
                        CreateNoteEditorFragment.this.f63151q = noteBook;
                    }
                    CreateNoteEditorFragment.this.f63160u1 = null;
                    CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                    NoteBook noteBook2 = createNoteEditorFragment.f63151q;
                    if (noteBook2 == null) {
                        createNoteEditorFragment.f63158t1 = null;
                        CreateNoteEditorFragment.this.f63160u1 = null;
                        CreateNoteEditorFragment.this.f63139k.setTag(null);
                        CreateNoteEditorFragment.this.f63139k.setNotebookCid("");
                        CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                        CommonHtmlEditorFragment commonHtmlEditorFragment = createNoteEditorFragment2.f63137j;
                        if (commonHtmlEditorFragment != null) {
                            commonHtmlEditorFragment.m29587ge(createNoteEditorFragment2.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
                        }
                        CreateNoteEditorFragment.this.m68576Wc();
                    } else if (noteBook2.getCategory() == 5) {
                        CreateNoteEditorFragment.this.f63158t1 = noteBook;
                        CreateNoteEditorFragment.this.m68595cc(null, new C42116a());
                    } else if (CreateNoteEditorFragment.this.f63151q.getCategory() == 6 && CreateNoteEditorFragment.this.f63151q.getParent() != null && CreateNoteEditorFragment.this.f63151q.getParent().getCategory() == 5) {
                        CreateNoteEditorFragment createNoteEditorFragment3 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment3.f63158t1 = createNoteEditorFragment3.f63151q.getParent();
                        CreateNoteEditorFragment createNoteEditorFragment4 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment4.f63160u1 = createNoteEditorFragment4.f63151q;
                        CreateNoteEditorFragment createNoteEditorFragment5 = CreateNoteEditorFragment.this;
                        if (createNoteEditorFragment5.f63139k != null) {
                            if (!TextUtils.isEmpty(createNoteEditorFragment5.f63160u1.getTag())) {
                                CreateNoteEditorFragment createNoteEditorFragment6 = CreateNoteEditorFragment.this;
                                createNoteEditorFragment6.f63139k.setTag(createNoteEditorFragment6.f63160u1.getTag());
                            }
                            CreateNoteEditorFragment createNoteEditorFragment7 = CreateNoteEditorFragment.this;
                            createNoteEditorFragment7.f63139k.setNotebookCid(createNoteEditorFragment7.f63160u1.getCid());
                        }
                        CreateNoteEditorFragment createNoteEditorFragment8 = CreateNoteEditorFragment.this;
                        CommonHtmlEditorFragment commonHtmlEditorFragment2 = createNoteEditorFragment8.f63137j;
                        if (commonHtmlEditorFragment2 != null) {
                            commonHtmlEditorFragment2.m29587ge(createNoteEditorFragment8.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
                        }
                        CreateNoteEditorFragment.this.m68576Wc();
                    } else {
                        CreateNoteEditorFragment.this.f63158t1 = null;
                        CreateNoteEditorFragment.this.f63160u1 = null;
                        CreateNoteEditorFragment createNoteEditorFragment9 = CreateNoteEditorFragment.this;
                        if (createNoteEditorFragment9.f63139k != null) {
                            if (!TextUtils.isEmpty(createNoteEditorFragment9.f63151q.getTag())) {
                                CreateNoteEditorFragment createNoteEditorFragment10 = CreateNoteEditorFragment.this;
                                createNoteEditorFragment10.f63139k.setTag(createNoteEditorFragment10.f63151q.getTag());
                            }
                            CreateNoteEditorFragment createNoteEditorFragment11 = CreateNoteEditorFragment.this;
                            createNoteEditorFragment11.f63139k.setNotebookCid(createNoteEditorFragment11.f63151q.getCid());
                        }
                        CreateNoteEditorFragment createNoteEditorFragment12 = CreateNoteEditorFragment.this;
                        CommonHtmlEditorFragment commonHtmlEditorFragment3 = createNoteEditorFragment12.f63137j;
                        if (commonHtmlEditorFragment3 != null) {
                            commonHtmlEditorFragment3.m29587ge(createNoteEditorFragment12.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
                        }
                        CreateNoteEditorFragment.this.m68576Wc();
                    }
                }
                CreateNoteEditorFragment.this.f63096F1.dismiss();
            }
        }

        public C17583n0() {
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: a */
        public void mo68444a(final ForwardHistory forwardHistory) {
            C18504e.m72610d(CreateNoteEditorFragment.this.f26984e, CreateNoteEditorFragment.this, forwardHistory, new a(), true);
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: b */
        public void mo68445b() {
            CreateNoteEditorFragment.this.m68589ac();
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: c */
        public void mo68446c() {
            CreateNoteEditorFragment.this.m68532Ic();
        }

        @Override // com.chaoxing.mobile.note.widget.NoteCreateDialog.InterfaceC18840m
        /* renamed from: d */
        public void mo68447d() {
            CreateNoteEditorFragment.this.m68551Pb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$o */
    public class C17584o implements Observer<Void> {
        public C17584o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            C17353h.m67404p(CreateNoteEditorFragment.this.getContext()).m67411r();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$o0 */
    public class DialogInterfaceOnDismissListenerC17585o0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC17585o0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (CreateNoteEditorFragment.this.isAdded()) {
                CreateNoteEditorFragment.this.m68580Xc();
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.f63121Y0.setText(createNoteEditorFragment.getString(C8207R.string.create_group_complete));
                CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                createNoteEditorFragment2.f63121Y0.setTextColor(createNoteEditorFragment2.f63112T);
                CreateNoteEditorFragment.this.m68667zc();
                CreateNoteEditorFragment.this.f63096F1 = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$p */
    public class C17586p implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Note f63231a;

        public C17586p(final Note val$tempNote) {
            this.f63231a = val$tempNote;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            if (CreateNoteEditorFragment.this.isAdded()) {
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                if (data == null) {
                    C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, "提交失败，请稍后再试").m23623s();
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    return;
                }
                if (data.getResult() != 1) {
                    CreateNoteEditorFragment.this.m68671Ec("-----toDetail---==true");
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    if (TextUtils.isEmpty(data.getErrorMsg())) {
                        C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, "您当前网络状态不佳，请稍后再试").m23623s();
                        return;
                    } else {
                        C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, data.getErrorMsg()).m23623s();
                        return;
                    }
                }
                C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, CreateNoteEditorFragment.this.getString(C8207R.string.note_endingsuccess)).m23623s();
                if (CreateNoteEditorFragment.this.f63102K) {
                    CreateNoteEditorFragment.this.m68544Mc();
                }
                if (CreateNoteEditorFragment.this.f63158t1 == null) {
                    EventBus.getDefault().post(new C32626x(CreateNoteEditorFragment.this.m68541Lb(this.f63231a), true));
                } else {
                    CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                    EventBus.getDefault().post(new C32611i(createNoteEditorFragment.m68673Kb(createNoteEditorFragment.f63158t1)));
                }
                if (CreateNoteEditorFragment.this.f63147o == C10883e.f36861j) {
                    C6518a.m23605j(CreateNoteEditorFragment.this.f63145n, C8207R.string.forward_successful).m23623s();
                }
                CreateNoteEditorFragment.this.m68511Cc(this.f63231a);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CreateNoteEditorFragment.this.f63103L.setVisibility(8);
            C6518a.m23606k(CreateNoteEditorFragment.this.f63145n, throwable.getMessage()).m23623s();
            CreateNoteEditorFragment.this.mo68475Mb(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$p0 */
    public class C17587p0 implements Observer<NoteBook> {
        public C17587p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(CreateNoteEditorFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = null;
            }
            intent.putExtra("isAddRecent", true);
            intent.putExtra("pNoteBook", noteBook);
            CreateNoteEditorFragment.this.startActivityForResult(intent, 590);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$q */
    public class C17588q implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f63234a;

        public C17588q(final Note val$note) {
            this.f63234a = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean != null && aBoolean.booleanValue()) {
                CreateNoteEditorFragment.this.m68683bd((Note) C22765e0.m91329a(this.f63234a));
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$q0 */
    public class C17589q0 implements C14123t.a {
        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C18504e.m72608b(CreateNoteEditorFragment.this.f26984e, CreateNoteEditorFragment.this, selectedGroup.get(0));
            CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.f26984e.finish();
        }

        public C17589q0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C18504e.m72608b(CreateNoteEditorFragment.this.f26984e, CreateNoteEditorFragment.this, selectedGroup.get(0));
            CreateNoteEditorFragment.this.f63139k.setEditStatus(5);
            CreateNoteEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$r */
    public class C17590r implements InterfaceC40499d<Note> {
        public C17590r() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note == null) {
                return;
            }
            C17353h.m67404p(CreateNoteEditorFragment.this.f26984e).m67414u(note);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$r0 */
    public class ViewOnClickListenerC17591r0 implements View.OnClickListener {
        public ViewOnClickListenerC17591r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateNoteEditorFragment.this.mo68477Ob();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$s */
    public class C17592s implements InterfaceC40499d<Note> {
        public C17592s() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note == null) {
                CreateNoteEditorFragment.this.mo68475Mb(true);
                CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
            } else {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                if (createNoteEditorFragment.f63159u) {
                    createNoteEditorFragment.m68573Vc(note, 0);
                } else {
                    createNoteEditorFragment.m68618kc(note);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CreateNoteEditorFragment.this.f63103L.setVisibility(8);
            CreateNoteEditorFragment.this.mo68475Mb(true);
            C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$s0 */
    public class C17593s0 extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$s0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment commonHtmlEditorFragment = CreateNoteEditorFragment.this.f63137j;
                if (commonHtmlEditorFragment != null) {
                    commonHtmlEditorFragment.m29552Xd(2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17593s0() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CreateNoteEditorFragment.this.f63105N != null) {
                CreateNoteEditorFragment.this.f63105N.post(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$t */
    public class C17594t implements InterfaceC40498c<Note> {
        public C17594t() {
        }

        /* renamed from: a */
        public Note m68721a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29099m = C7684a.m29093o(CreateNoteEditorFragment.this.f63145n).m29099m(CreateNoteEditorFragment.this.f63139k.getEditorData().getContent());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            CreateNoteEditorFragment.this.f63139k.getEditorData().setContent(strM29099m);
            Note note = CreateNoteEditorFragment.this.f63139k;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM68721a = m68721a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM68721a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$t0 */
    public class C17595t0 implements InterfaceC24110v {
        public C17595t0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            CreateNoteEditorFragment.this.m68576Wc();
            CreateNoteEditorFragment.this.m68580Xc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$u */
    public class C17596u implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$u$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63243a;

            public a(final TData val$data) {
                this.f63243a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateNoteEditorFragment.this.f63145n).m67579j(CreateNoteEditorFragment.this.f63139k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63243a.getData());
                CreateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                EventBus.getDefault().post(new C32541b0(null, null));
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                InterfaceC17561c1 interfaceC17561c1 = createNoteEditorFragment.f63148o1;
                if (interfaceC17561c1 != null) {
                    interfaceC17561c1.mo68697i0();
                } else {
                    createNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17596u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    TData<String> tData = apiResponse.f125855c;
                    if (tData == null || tData.getResult() != 1) {
                        FragmentActivity fragmentActivity = CreateNoteEditorFragment.this.f26984e;
                        if (tData == null) {
                            errorMsg = C40266a.f146609h;
                        } else {
                            errorMsg = tData.getErrorMsg();
                        }
                        C6518a.m23606k(fragmentActivity, errorMsg).m23623s();
                        return;
                    }
                    try {
                        CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                        createNoteEditorFragment.m68690yc(createNoteEditorFragment.f63139k).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, apiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$u0 */
    public class C17597u0 implements InterfaceC24110v {
        public C17597u0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            CreateNoteEditorFragment.this.m68576Wc();
            CreateNoteEditorFragment.this.m68580Xc();
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            CommonHtmlEditorFragment commonHtmlEditorFragment = createNoteEditorFragment.f63137j;
            if (commonHtmlEditorFragment != null) {
                commonHtmlEditorFragment.m29587ge(createNoteEditorFragment.f63158t1 == null ? "" : CreateNoteEditorFragment.this.f63158t1.getName(), CreateNoteEditorFragment.this.f63158t1 != null ? CreateNoteEditorFragment.this.f63158t1.getLogo() : "", true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$v */
    public class C17598v implements InterfaceC40499d<Boolean> {
        public C17598v() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean != null && aBoolean.booleanValue()) {
                CreateNoteEditorFragment.this.mo68475Mb(false);
            }
            CreateNoteEditorFragment.this.m68535Jc();
            CreateNoteEditorFragment.this.m68677Rb();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$v0 */
    public class C17599v0 implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f63247a;

        public C17599v0(final InterfaceC24110v val$operable) {
            this.f63247a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            InterfaceC24110v interfaceC24110v = this.f63247a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$w */
    public class C17600w implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Note f63249a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$w$a */
        public class a implements Observer<Object> {

            /* renamed from: a */
            public final /* synthetic */ TData f63251a;

            public a(final TData val$data) {
                this.f63251a = val$data;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17373o.m67576n(CreateNoteEditorFragment.this.f63145n).m67579j(CreateNoteEditorFragment.this.f63139k.getCid(), null);
                Intent intent = new Intent();
                intent.putExtra("data", (String) this.f63251a.getData());
                CreateNoteEditorFragment.this.f26984e.setResult(-1, intent);
                EventBus.getDefault().post(new C32541b0(null, null));
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                InterfaceC17561c1 interfaceC17561c1 = createNoteEditorFragment.f63148o1;
                if (interfaceC17561c1 != null) {
                    interfaceC17561c1.mo68697i0();
                } else {
                    createNoteEditorFragment.f26984e.finish();
                }
            }
        }

        public C17600w(final Note val$note) {
            this.f63249a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        try {
                            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                            createNoteEditorFragment.m68690yc(createNoteEditorFragment.f63139k).observe(CreateNoteEditorFragment.this.getViewLifecycleOwner(), new a(tData));
                            return;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            return;
                        }
                    }
                    if (tData == null || tData.getResult() != 2) {
                        FragmentActivity fragmentActivity = CreateNoteEditorFragment.this.f26984e;
                        if (tData == null) {
                            errorMsg = "更新失败";
                        } else {
                            errorMsg = tData.getErrorMsg();
                        }
                        C6518a.m23606k(fragmentActivity, errorMsg).m23623s();
                        return;
                    }
                    C8162a.m31301a(CreateNoteEditorFragment.this.f63123Z0);
                    CreateNoteEditorFragment.this.m68556Qc(this.f63249a, tData.getMsg());
                    return;
                }
                if (apiResponse.m132373d()) {
                    CreateNoteEditorFragment.this.mo68475Mb(true);
                    CreateNoteEditorFragment.this.f63103L.setVisibility(8);
                    C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, apiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$w0 */
    public class C17601w0 implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f63253a;

        public C17601w0(final NoteBook val$mChildNoteBook) {
            this.f63253a = val$mChildNoteBook;
        }

        /* renamed from: a */
        public NoteBook m68726a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(CreateNoteEditorFragment.this.f63158t1.getPcid())) {
                CreateNoteEditorFragment.this.f63151q = null;
            } else {
                CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
                createNoteEditorFragment.f63151q = createNoteEditorFragment.f63153r.m67176C(CreateNoteEditorFragment.this.f63158t1.getPcid());
            }
            NoteBook noteBook = this.f63253a;
            if (noteBook != null) {
                CreateNoteEditorFragment.this.f63160u1 = noteBook;
            } else {
                CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                createNoteEditorFragment2.f63160u1 = createNoteEditorFragment2.f63153r.m67174A(CreateNoteEditorFragment.this.f63158t1.getCid());
            }
            if (CreateNoteEditorFragment.this.f63160u1 != null) {
                CreateNoteEditorFragment createNoteEditorFragment3 = CreateNoteEditorFragment.this;
                if (createNoteEditorFragment3.f63139k != null) {
                    if (!TextUtils.isEmpty(createNoteEditorFragment3.f63160u1.getTag())) {
                        CreateNoteEditorFragment createNoteEditorFragment4 = CreateNoteEditorFragment.this;
                        createNoteEditorFragment4.f63139k.setTag(createNoteEditorFragment4.f63160u1.getTag());
                    }
                    CreateNoteEditorFragment createNoteEditorFragment5 = CreateNoteEditorFragment.this;
                    createNoteEditorFragment5.f63139k.setNotebookCid(createNoteEditorFragment5.f63160u1.getCid());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM68726a = m68726a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM68726a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$x */
    public class DialogInterfaceOnClickListenerC17602x implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f63255a;

        public DialogInterfaceOnClickListenerC17602x(final Note val$note) {
            this.f63255a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoteEditorFragment.this.m68573Vc(this.f63255a, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$x0 */
    public class RunnableC17603x0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17603x0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C8162a.m31301a(CreateNoteEditorFragment.this.f26984e.getCurrentFocus());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$y */
    public class C17604y implements InterfaceC40499d<Note> {
        public C17604y() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateNoteEditorFragment.this.m68671Ec("-----publishForTeachPlan---==true");
            if (note != null) {
                CreateNoteEditorFragment.this.m68596cd(note);
                return;
            }
            CreateNoteEditorFragment.this.f63103L.setVisibility(8);
            CreateNoteEditorFragment.this.mo68475Mb(true);
            C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, "发表失败请稍后再试").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(CreateNoteEditorFragment.this.f26984e)) {
                return;
            }
            CreateNoteEditorFragment.this.m68671Ec("-----publishForTeachPlan---==true");
            CreateNoteEditorFragment.this.mo68475Mb(true);
            CreateNoteEditorFragment.this.f63103L.setVisibility(8);
            C6518a.m23606k(CreateNoteEditorFragment.this.f26984e, throwable != null ? throwable.getMessage() : "发表失败请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$y0 */
    public class C17605y0 implements InterfaceC40499d<Object> {
        public C17605y0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object object) {
            if (object != null) {
                EventBus.getDefault().post(object);
            }
            CreateNoteEditorFragment.this.f26984e.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$z */
    public class C17606z implements InterfaceC40498c<Note> {
        public C17606z() {
        }

        /* renamed from: a */
        public Note m68728a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29099m = C7684a.m29093o(CreateNoteEditorFragment.this.f63145n).m29099m(CreateNoteEditorFragment.this.f63139k.getEditorData().getContent());
            if (C26117w.m106867s(strM29099m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            CreateNoteEditorFragment.this.f63139k.getEditorData().setContent(strM29099m);
            Note note = CreateNoteEditorFragment.this.f63139k;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return note;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM68728a = m68728a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM68728a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$z0 */
    public class C17607z0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f63260a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteEditorFragment$z0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(CreateNoteEditorFragment.this.f26984e).m67579j(CreateNoteEditorFragment.this.f63155s.getCid(), null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17607z0(final int val$action) {
            this.f63260a = val$action;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            String cid;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateNoteEditorFragment.this.f63139k.getEditorData() == null || (TextUtils.isEmpty(CreateNoteEditorFragment.this.f63139k.getEditorData().getTitle()) && TextUtils.isEmpty(CreateNoteEditorFragment.this.f63139k.getEditorData().getContent()))) {
                CreateNoteEditorFragment.this.f63133g1 = false;
            }
            CreateNoteEditorFragment createNoteEditorFragment = CreateNoteEditorFragment.this;
            if (createNoteEditorFragment.f63150p1) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (createNoteEditorFragment.f63126b0) {
                CreateNoteEditorFragment.this.f63143m.m67249L(CreateNoteEditorFragment.this.f63139k);
                CreateNoteEditorFragment.this.f63141l.m67307R(CreateNoteEditorFragment.this.f63139k);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String notebookCid = "";
            if (CreateNoteEditorFragment.this.f63094E1) {
                CreateNoteEditorFragment.this.f63143m.m67249L(CreateNoteEditorFragment.this.f63139k);
                if (CreateNoteEditorFragment.this.f63155s != null) {
                    CreateNoteEditorFragment.this.f63155s.setIsNormalSave(0);
                    if (CreateNoteEditorFragment.this.f63160u1 != null) {
                        CreateNoteEditorFragment.this.f63155s.setNotebookCid(CreateNoteEditorFragment.this.f63160u1.getCid());
                    } else {
                        CreateNoteEditorFragment createNoteEditorFragment2 = CreateNoteEditorFragment.this;
                        if (createNoteEditorFragment2.f63151q != null) {
                            createNoteEditorFragment2.f63155s.setNotebookCid(CreateNoteEditorFragment.this.f63151q.getCid());
                        } else {
                            createNoteEditorFragment2.f63155s.setNotebookCid("");
                        }
                    }
                    CreateNoteEditorFragment.this.f63143m.m67243F(CreateNoteEditorFragment.this.f63155s);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (CreateNoteEditorFragment.this.f63160u1 != null) {
                cid = CreateNoteEditorFragment.this.f63160u1.getCid();
            } else {
                NoteBook noteBook = CreateNoteEditorFragment.this.f63151q;
                if (noteBook == null || noteBook.getCid() == null) {
                    cid = "";
                } else {
                    cid = CreateNoteEditorFragment.this.f63151q.getCid();
                }
            }
            if (CreateNoteEditorFragment.this.f63155s != null && CreateNoteEditorFragment.this.f63155s.getNotebookCid() != null) {
                notebookCid = CreateNoteEditorFragment.this.f63155s.getNotebookCid();
            }
            if (this.f63260a == 1 && ((!TextUtils.isEmpty(CreateNoteEditorFragment.this.f63139k.getTitle()) || !TextUtils.isEmpty(CreateNoteEditorFragment.this.f63139k.getEditorData().getContent())) && CreateNoteEditorFragment.this.f63155s != null && !TextUtils.equals(notebookCid, cid))) {
                CreateNoteEditorFragment.this.f63155s.setEditStatus(4);
                CreateNoteEditorFragment.this.f63155s.setNotebookCid(cid);
                CreateNoteEditorFragment.this.f63141l.m67295F(CreateNoteEditorFragment.this.f63155s);
                CreateNoteEditorFragment.this.f63105N.post(new a());
                if (!CreateNoteEditorFragment.this.f63102K) {
                    if (CreateNoteEditorFragment.this.f63158t1 == null) {
                        CreateNoteEditorFragment createNoteEditorFragment3 = CreateNoteEditorFragment.this;
                        NoteInfo noteInfoM68541Lb = createNoteEditorFragment3.m68541Lb(createNoteEditorFragment3.f63155s);
                        CreateNoteEditorFragment createNoteEditorFragment4 = CreateNoteEditorFragment.this;
                        if (!createNoteEditorFragment4.f63159u) {
                            C32610h c32610h = new C32610h(noteInfoM68541Lb, true);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return c32610h;
                        }
                        if (createNoteEditorFragment4.f63147o == C10883e.f36814A && CreateNoteEditorFragment.this.f63159u) {
                            C32610h c32610h2 = new C32610h(noteInfoM68541Lb, false);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return c32610h2;
                        }
                    } else {
                        CreateNoteEditorFragment createNoteEditorFragment5 = CreateNoteEditorFragment.this;
                        C32611i c32611i = new C32611i(createNoteEditorFragment5.m68673Kb(createNoteEditorFragment5.f63158t1));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return c32611i;
                    }
                }
            }
            CreateNoteEditorFragment.this.f63143m.m67249L(CreateNoteEditorFragment.this.f63139k);
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pc */
    public void m68552Pc(View v11) {
        this.f63113U = true;
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29534Tc();
        }
        if (this.f63096F1 == null) {
            this.f63096F1 = new NoteCreateDialog(this.f26984e, C8207R.style.StudyTheme_Light_Dialog, this, null);
        }
        this.f63096F1.m74320t(new C17583n0());
        NoteCreateDialog noteCreateDialog = this.f63096F1;
        NoteBook noteBook = this.f63151q;
        noteCreateDialog.m74318r(noteBook == null ? "" : noteBook.getCid());
        this.f63096F1.setCanceledOnTouchOutside(true);
        this.f63096F1.setOnDismissListener(new DialogInterfaceOnDismissListenerC17585o0());
        if (m31661k9()) {
            return;
        }
        mo68476Nc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qb */
    public void m68555Qb(Note note) {
        f63082L1 = null;
        f63083M1 = null;
        m68689xc((Note) C22765e0.m91329a(note), false).observe(this, new C17584o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oc */
    public void m68629oc(EditorData editorData, boolean isRecoding) {
        if (!isRecoding) {
            m68562Sb(editorData, false, isRecoding);
        } else {
            this.f63169z = 2;
            EventBus.getDefault().post(new C32605c(false));
        }
    }

    /* renamed from: Nc */
    public void mo68476Nc() {
        this.f63113U = false;
        if (this.f63096F1 == null) {
            return;
        }
        m68584Yc();
        int[] iArr = new int[2];
        this.f63115V0.getLocationOnScreen(iArr);
        this.f63096F1.m74322v(0, iArr[1] + this.f63115V0.getHeight());
        this.f63112T = this.f63121Y0.getCurrentTextColor();
        this.f63121Y0.setText(RobotExpandCollapseView.f80426p);
        this.f63121Y0.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: Ob */
    public void mo68477Ob() {
        this.f63133g1 = false;
        NoteBook noteBook = this.f63151q;
        if (noteBook == null || noteBook.getOpenedState() == 0) {
            this.f63139k.setTempAttachment_str(null);
            this.f63139k.setTempAttachment(null);
            m68671Ec("-----onClick-----");
            mo68475Mb(false);
            if (this.f63150p1) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
                if (commonHtmlEditorFragment != null) {
                    commonHtmlEditorFragment.m29556Yd(1, true);
                    return;
                }
                return;
            }
            CommonHtmlEditorFragment commonHtmlEditorFragment2 = this.f63137j;
            if (commonHtmlEditorFragment2 != null) {
                commonHtmlEditorFragment2.m29556Yd(1, this.f63094E1);
                return;
            }
            return;
        }
        m68671Ec("-----onCheckPhoneResult-----");
        mo68475Mb(true);
        if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
            C16756d.m64950c(getContext());
            return;
        }
        this.f63139k.setTempAttachment_str(null);
        this.f63139k.setTempAttachment(null);
        mo68475Mb(false);
        if (this.f63150p1) {
            CommonHtmlEditorFragment commonHtmlEditorFragment3 = this.f63137j;
            if (commonHtmlEditorFragment3 != null) {
                commonHtmlEditorFragment3.m29556Yd(1, true);
                return;
            }
            return;
        }
        CommonHtmlEditorFragment commonHtmlEditorFragment4 = this.f63137j;
        if (commonHtmlEditorFragment4 != null) {
            commonHtmlEditorFragment4.m29556Yd(1, this.f63094E1);
        }
    }

    /* renamed from: Ub */
    public NoteBook m68679Ub(NoteBook mNoteBook) {
        NoteBook noteBook = null;
        boolean z11 = true;
        while (z11) {
            if (!TextUtils.isEmpty(mNoteBook.getPcid())) {
                NoteBook noteBookM67176C = this.f63153r.m67176C(mNoteBook.getPcid());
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

    /* renamed from: Zc */
    public final void m68681Zc(EditorData editorData, boolean isRecoding, boolean isBack) {
        if (isRecoding) {
            mo68475Mb(true);
            C6518a.m23606k(this.f26984e, "正在录音，请上传后再试").m23623s();
        } else if (!m68623mc(editorData)) {
            m68675Nb(editorData, new C17578l(isBack, editorData, isRecoding));
        } else {
            mo68475Mb(true);
            C6518a.m23606k(this.f26984e, "正在上传视频/录音，请稍后再试").m23623s();
        }
    }

    /* renamed from: ad */
    public final void m68682ad(Note note) {
        f63082L1 = null;
        f63083M1 = null;
        this.f63104M.setText(getString(C8207R.string.note_isending));
        Note note2 = (Note) C22765e0.m91329a(note);
        C17373o.m67576n(this.f63145n).m67578i(note2, new C17586p(note2));
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: qc */
    public boolean mo68493qc() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fc */
    public void m68521Fc(EditorData editorData, boolean sync, boolean isAutoSave, boolean isRecoding) {
        Note note;
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (this.f63110R <= 0 || System.currentTimeMillis() - this.f63110R <= 35000) {
            String title = editorData.getTitle();
            String content = editorData.getContent();
            if (!TextUtils.isEmpty(content) || !TextUtils.isEmpty(title)) {
                if (this.f63159u && (note = this.f63155s) != null && isAutoSave) {
                    if (TextUtils.equals(content, note.getEditorData() != null ? this.f63155s.getEditorData().getContent() : null) && TextUtils.equals(title, this.f63155s.getTitle()) && !isRecoding) {
                        m68671Ec("-----saveNote-----edit && mOldNote != null && isAutoSave");
                        mo68475Mb(true);
                        return;
                    }
                }
                C17370l.m67545a(this.f63145n).m67546b(this.f63139k, editorData);
                mo68474Gc(this.f63139k, sync, isAutoSave);
                return;
            }
            if (sync) {
                Note note2 = this.f63155s;
                if (note2 != null) {
                    this.f63139k = note2;
                    m68671Ec("-----saveNote-----mOldNote != null-----------");
                    mo68474Gc(this.f63139k, sync, isAutoSave);
                } else {
                    InterfaceC17561c1 interfaceC17561c1 = this.f63148o1;
                    if (interfaceC17561c1 != null) {
                        interfaceC17561c1.mo68697i0();
                    } else {
                        this.f26984e.finish();
                    }
                }
            }
            if (isAutoSave || sync) {
                return;
            }
            m68671Ec("-----saveNote-----!isAutoSave && !sync && isShowFloat-----------");
            this.f26984e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hc */
    public void m68528Hc(NoteBook noteBook) {
        NoteBook noteBook2;
        int i11 = this.f63147o;
        if (i11 == C10883e.f36836T || i11 == C10883e.f36846b0) {
            return;
        }
        NoteBook noteBook3 = this.f63158t1;
        if (noteBook3 != null && (noteBook2 = this.f63160u1) != null) {
            noteBook2.setParent(noteBook3);
            new C17329a().m67111d(this.f63145n, this.f63160u1);
            new C15932u().m61540h(this.f63145n, this.f63160u1);
            C18504e.m72616j(this.f63145n, this.f63160u1);
            return;
        }
        new C17329a().m67111d(this.f63145n, noteBook);
        new C15932u().m61540h(this.f63145n, noteBook);
        NoteBook noteBook4 = this.f63151q;
        if (noteBook4 != null) {
            C18504e.m72616j(this.f63145n, noteBook4);
        } else {
            C18504e.m72616j(this.f63145n, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ib */
    public void m68531Ib() {
        if (!this.f63162v1) {
            if (this.f63158t1 != null) {
                Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
                intent.putExtra("noteBook", this.f63158t1);
                startActivityForResult(intent, 589);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        NoteBook noteBook = this.f63158t1;
        if (noteBook != null) {
            bundle.putParcelable("hejiNoteBook", noteBook);
        }
        bundle.putParcelable("pNoteBook", this.f63151q);
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("canNewHeJi", true);
        bundle.putBoolean("isAddHeJi", true);
        bundle.putBoolean("onlyCanSelectOne", true);
        C8107h.m31050e(this, NoteHeJiListFragment.class, bundle, 588);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jc */
    public void m68535Jc() {
        this.f63121Y0.setOnClickListener(new ViewOnClickListenerC17591r0());
    }

    /* renamed from: Kc */
    private void m68538Kc() {
        this.f63137j.m29592ie(new C17555a1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Mc */
    public void m68544Mc() {
        Intent intent = new Intent(this.f63145n, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", this.f63139k.getCid());
        NoteBook noteBook = this.f63151q;
        if (noteBook == null) {
            intent.putExtra("notebookCid", "");
            intent.putExtra("notebookName", "根目录");
        } else {
            intent.putExtra("notebookCid", noteBook.getCid());
            intent.putExtra("notebookName", this.f63151q.getName());
        }
        int i11 = this.f63147o;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        intent.putExtra("canClickTitle", true);
        intent.putExtra("showNoteDetail", this.f63102K);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qc */
    public void m68556Qc(Note note, String msg) {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31017B(msg);
        dialogC8106g.m31023H(getResources().getString(C8207R.string.comment_cancle), null);
        dialogC8106g.m31028M(getResources().getString(C8207R.string.positive), new DialogInterfaceOnClickListenerC17602x(note));
        dialogC8106g.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m68562Sb(EditorData editorData, boolean sync, boolean isRecoding) {
        Timer timer = this.f63111S;
        if (timer != null) {
            timer.cancel();
        }
        m68521Fc(editorData, sync, false, isRecoding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sc */
    public void m68563Sc() {
        C17373o.m67576n(this.f63145n).m67593y(new C17581m0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tc */
    public void m68566Tc() {
        ArrayList<Attachment> attachment = this.f63139k.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f63139k.getCid());
        redPaperParam.setName(this.f63139k.getNoteTitle(this.f26984e));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Uc */
    public void m68569Uc() {
        if (this.f63139k.getEditStatus() == 5) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Attachment> attachment = this.f63139k.getAttachment();
        ArrayList arrayList2 = new ArrayList();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        String strM107913D = null;
        for (Attachment attachment2 : attachment) {
            if (attachment2.getAttachmentType() == 27) {
                if (strM107913D == null) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(this.f63139k);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    NoteBook noteBook = this.f63160u1;
                    if (noteBook != null) {
                        noteInfoConvertFromNote.setNotebookCid(noteBook.getCid());
                        noteInfoConvertFromNote.setNotebookName(this.f63160u1.getName());
                    } else {
                        NoteBook noteBook2 = this.f63151q;
                        if (noteBook2 != null) {
                            noteInfoConvertFromNote.setNotebookCid(noteBook2.getCid());
                            noteInfoConvertFromNote.setNotebookName(this.f63151q.getName());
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

    /* renamed from: Vb */
    private Attachment m68572Vb(Note note) {
        return C13449m.m51837a(this.f26984e, note, AccountManager.m97946E().m97969F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vc */
    public void m68573Vc(Note note, int updateOrCover) {
        C18593k.m73103J(this.f26984e, this.f63127b1, this.f63129c1, updateOrCover, note.getTitle(), note.getEditorData().getContent(), new C17600w(note));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wc */
    public void m68576Wc() {
        NoteBook noteBook = this.f63158t1;
        if (noteBook != null) {
            this.f63123Z0.setText(noteBook.getName());
            return;
        }
        NoteBook noteBook2 = this.f63151q;
        if (noteBook2 == null || TextUtils.isEmpty(noteBook2.getCid()) || TextUtils.equals(this.f63151q.getCid(), "-1")) {
            this.f63123Z0.setText(getString(C8207R.string.comment_root_folder));
        } else {
            this.f63123Z0.setText(this.f63151q.getName());
        }
    }

    /* renamed from: Xb */
    private Attachment m68579Xb(Note note) {
        Attachment tempAttachment;
        if (this.f63134h1) {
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
                        tempAttachment.getAtt_voice().setVoiceLength(m68583Yb(file));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xc */
    public void m68580Xc() {
        if (this.f63157t) {
            this.f63123Z0.setClickable(true);
            if (this.f63158t1 != null) {
                this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                NoteBook noteBook = this.f63151q;
                if (noteBook == null || noteBook.getOpenedState() <= 0) {
                    this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                } else {
                    this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                }
            }
            this.f63123Z0.setCompoundDrawablePadding(12);
            return;
        }
        this.f63123Z0.setClickable(false);
        if (this.f63158t1 != null) {
            this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, 0, 0);
        } else {
            NoteBook noteBook2 = this.f63151q;
            if (noteBook2 == null || noteBook2.getOpenedState() <= 0) {
                this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, 0, 0);
            } else {
                this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, 0, 0);
            }
        }
        this.f63123Z0.setCompoundDrawablePadding(12);
    }

    /* renamed from: Yb */
    private long m68583Yb(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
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

    /* renamed from: Yc */
    private void m68584Yc() {
        this.f63123Z0.setClickable(true);
        if (this.f63158t1 != null) {
            this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_subject_title_icon, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            NoteBook noteBook = this.f63151q;
            if (noteBook == null || noteBook.getOpenedState() <= 0) {
                this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_up, 0);
            } else {
                this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_up, 0);
            }
        }
        this.f63123Z0.setCompoundDrawablePadding(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void m68589ac() {
        C18504e.m72615i(this.f26984e, this, "", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cd */
    public void m68596cd(Note note) {
        HashMap map = new HashMap();
        map.put("uuid", note.getCid());
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("courseId", this.f63118X);
        map.put("title", note.getTitle());
        map.put("content", note.getEditorData().getContent());
        C18593k.m73106c(this.f26984e, C21883s.m87255t(), map, new C17554a0());
    }

    /* renamed from: dc */
    private LiveData<NoteBook> m68599dc() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        try {
            C40496a.m164886b().mo31222a(new C17573i0()).mo31204a(getViewLifecycleOwner(), new C17571h0(mediatorLiveData));
            return mediatorLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return mediatorLiveData;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ec */
    public void m68602ec(boolean isEmptyLoad) {
        this.f63123Z0.setOnClickListener(new ViewOnClickListenerC17575j0());
        InterfaceC40497b interfaceC40497b = this.f63156s1;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f63156s1.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C17577k0());
        this.f63156s1 = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(this, new C17579l0(isEmptyLoad));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.chaoxing.mobile.note.dao.f] */
    /* renamed from: gc */
    public NoteBook m68607gc() {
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
            C6335d.m22917b().m22960c(e11.toString());
            NoteBook noteBook = new NoteBook();
            noteBook.setCid(strM67173u);
            return noteBook;
        }
    }

    /* renamed from: hc */
    private void m68610hc() {
        if (TextUtils.isEmpty(this.f63128c0)) {
            m68613ic(this.f63149p);
            return;
        }
        if (this.f63147o == C10883e.f36860i0) {
            this.f63123Z0.setText("教案");
            return;
        }
        this.f63123Z0.setText(this.f63128c0);
        Note note = this.f63139k;
        if (note == null || note.getCategory() != 1) {
            return;
        }
        NoteBook noteBook = this.f63151q;
        if (noteBook == null || noteBook.getOpenedState() <= 0) {
            this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, 0, 0);
        } else {
            this.f63123Z0.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, 0, 0);
        }
        this.f63123Z0.setCompoundDrawablePadding(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kc */
    public void m68618kc(Note note) {
        FragmentActivity fragmentActivity = this.f26984e;
        String str = this.f63118X;
        String str2 = "";
        if (this.f63125a1 != null) {
            str2 = this.f63125a1.getAid() + "";
        }
        String str3 = str2;
        String title = note.getTitle();
        String content = note.getEditorData().getContent();
        ClassPPT classPPT = this.f63125a1;
        C18593k.m73096C(fragmentActivity, str, str3, title, content, classPPT == null ? 1 : classPPT.getShareType(), new C17596u());
    }

    /* renamed from: sc */
    private void m68642sc() {
        ArrayList arrayList = new ArrayList();
        C26941k c26941k = new C26941k();
        if (this.f63159u) {
            c26941k.m108259F("mark", 2);
        } else {
            c26941k.m108259F("mark", 1);
        }
        C26941k c26941k2 = new C26941k();
        c26941k2.m108260G("nId", this.f63139k.getCid());
        c26941k2.m108260G("uId", AccountManager.m97946E().m97969F().getPuid());
        c26941k2.m108260G("nTitle", this.f63139k.getTitle());
        c26941k2.m108260G("uName", AccountManager.m97946E().m97969F().getName());
        c26941k2.m108259F("createdTime", Long.valueOf(this.f63139k.getCreateTime()));
        c26941k2.m108259F(LabelVersions.MODIFY_TIME, Long.valueOf(this.f63139k.getUpdateTime()));
        c26941k.m108256B("note", c26941k2);
        arrayList.add(new BasicNameValuePair("json", c26941k.toString()));
        this.f63103L.setVisibility(0);
        C18593k.m73104a(this, this.f63084A, RequestBody.create(MediaType.parse("text/plain"), c26941k.toString()), new C17557b0());
    }

    /* renamed from: tc */
    private void m68646tc() {
        this.f63103L.setVisibility(0);
        C40496a.m164887c().mo31222a(new C17594t()).mo31204a(this, new C17592s());
    }

    /* renamed from: uc */
    private void m68650uc() {
        this.f63103L.setVisibility(0);
        C40496a.m164887c().mo31222a(new C17606z()).mo31204a(this, new C17604y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wc */
    public String m68657wc(Uri uri) throws IOException {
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
    /* renamed from: zc */
    public void m68667zc() {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29541Ud();
        }
    }

    /* renamed from: Ac */
    public void m68668Ac() {
        this.f63139k = new Note();
        String string = UUID.randomUUID().toString();
        this.f63139k.setCid(string);
        this.f63139k.setEditorId(string);
        this.f63139k.setEditStatus(5);
        this.f63139k.setIsRtf(1);
        this.f63094E1 = false;
        this.f63159u = false;
        this.f63134h1 = false;
        EditorData editorData = new EditorData();
        editorData.setId(string);
        this.f63139k.setEditorData(editorData);
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29545Vd(editorData);
        }
        if (this.f63126b0) {
            return;
        }
        m68672Jb();
    }

    /* renamed from: Bc */
    public void m68669Bc() {
        this.f63139k = new Note();
        String string = UUID.randomUUID().toString();
        this.f63139k.setCid(string);
        this.f63139k.setEditorId(string);
        this.f63139k.setEditStatus(5);
        this.f63139k.setIsRtf(1);
        this.f63094E1 = false;
        this.f63159u = false;
        this.f63134h1 = false;
        EditorData editorData = new EditorData();
        editorData.setId(string);
        this.f63139k.setEditorData(editorData);
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29545Vd(editorData);
        }
    }

    /* renamed from: Gc */
    public void mo68474Gc(final Note note, boolean sync, final boolean isAutoSave) {
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (sync) {
            if (this.f63102K || this.f63126b0 || this.f63085A1) {
                this.f63103L.setVisibility(0);
            }
            Timer timer = this.f63111S;
            if (timer != null) {
                timer.cancel();
            }
        }
        note.setSort(this.f63164w1);
        if (this.f63150p1) {
            if (isAutoSave) {
                m68670Dc(note);
                return;
            } else {
                if (sync) {
                    m68682ad(note);
                    return;
                }
                return;
            }
        }
        note.setType(0);
        NoteBook noteBook = this.f63160u1;
        if (noteBook != null) {
            note.setNotebookCid(noteBook.getCid());
        } else {
            NoteBook noteBook2 = this.f63151q;
            if (noteBook2 != null) {
                note.setNotebookCid(noteBook2.getCid());
            } else {
                note.setNotebookCid("");
            }
        }
        C40496a.m164886b().mo31222a(new C17582n(note, sync, isAutoSave)).mo31204a(this, new C17580m(note, sync, isAutoSave));
    }

    /* renamed from: Jb */
    public void m68672Jb() {
        int i11 = this.f63150p1 ? 5000 : 3000;
        Timer timer = new Timer();
        this.f63111S = timer;
        timer.schedule(new C17593s0(), 1000L, i11);
    }

    /* renamed from: Kb */
    public final NoteBook m68673Kb(NoteBook noteBook) {
        NoteBook noteBook2 = new NoteBook();
        noteBook2.setCid(noteBook.getCid());
        noteBook2.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        noteBook2.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteBook2.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        noteBook2.setAuthorName(noteBook.getAuthorName());
        noteBook2.setCategory(noteBook.getCategory());
        noteBook2.setCircleGroupIds(noteBook.getCircleGroupIds());
        noteBook2.setDeptIds(noteBook.getDeptIds());
        noteBook2.setFriendsGroupIds(noteBook.getFriendsGroupIds());
        noteBook2.setDeleted(noteBook.getDeleted());
        noteBook2.setCanSync(noteBook.getCanSync());
        noteBook2.setDisplayable(noteBook.getDisplayable());
        noteBook2.setCreateTime(noteBook.getCreateTime());
        noteBook2.setUpdateTime(noteBook.getUpdateTime());
        noteBook2.setEditStatus(noteBook.getEditStatus());
        noteBook2.setGroupInfos(noteBook.getGroupInfos());
        noteBook2.setIntroduce(noteBook.getIntroduce());
        noteBook2.setLogo(noteBook.getLogo());
        noteBook2.setPcid(noteBook.getPcid());
        noteBook2.setName(noteBook.getName());
        noteBook2.setOpenedState(noteBook.getOpenedState());
        noteBook2.setTag(noteBook.getTag());
        noteBook2.setSort(noteBook.getSort());
        noteBook2.setVersion(noteBook.getVersion());
        noteBook2.setTop(noteBook.getTop());
        noteBook2.setParent(this.f63151q);
        return noteBook2;
    }

    /* renamed from: Lc */
    public void m68674Lc(InterfaceC17561c1 onEndEditListener) {
        this.f63148o1 = onEndEditListener;
    }

    /* renamed from: Mb */
    public void mo68475Mb(boolean isChange) {
        m68671Ec("-----changeButtonStatus----isChange===" + isChange);
        if (isChange) {
            this.f63121Y0.setTextColor(-16737793);
            this.f63121Y0.setClickable(true);
        } else {
            this.f63121Y0.setTextColor(-5000269);
            this.f63121Y0.setClickable(false);
        }
    }

    /* renamed from: Nb */
    public final void m68675Nb(EditorData editorData, InterfaceC40499d<Boolean> jobCallback) {
        if (editorData != null && !TextUtils.isEmpty(editorData.getNoteContent())) {
            C40496a.m164886b().mo31222a(new C17574j(editorData)).mo31204a(this, new C17572i(jobCallback));
        } else if (jobCallback != null) {
            jobCallback.onComplete(Boolean.TRUE);
        }
    }

    /* renamed from: Oc */
    public void m68676Oc() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("是否放弃编辑？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17560c0());
        customerDialog.show();
    }

    /* renamed from: Rb */
    public void m68677Rb() {
        JSONObject jSONObject;
        NoteBook noteBook;
        m68535Jc();
        if (this.f63094E1 && !TextUtils.isEmpty(this.f63139k.getExtension())) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.f63139k.getExtension());
                if (jSONObject2.has("subjectNoteBook") && (jSONObject = jSONObject2.getJSONObject("subjectNoteBook")) != null && (noteBook = (NoteBook) C41243d.m166798a().m107935r(jSONObject.toString(), NoteBook.class)) != null) {
                    this.f63151q = noteBook;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        m68610hc();
        f63082L1 = this.f63139k.getCid();
        if (this.f63134h1) {
            if (C23913a.m97492h0() != null && !TextUtils.isEmpty(C23913a.m97494i0()) && TextUtils.equals(C23913a.m97494i0(), f63082L1)) {
                this.f63146n1 = C23913a.m97513w0();
            }
            this.f63159u = this.f63146n1;
        } else {
            this.f63146n1 = this.f63159u;
        }
        NoteBook noteBook2 = this.f63151q;
        if (noteBook2 != null) {
            this.f63139k.setTag(noteBook2.getTag());
        } else {
            this.f63139k.setTag("");
        }
        int i11 = this.f63130d1;
        if (i11 > 0) {
            this.f63139k.setResourcesType(i11);
            this.f63139k.setResourcesId(this.f63131e1);
        }
        if (!TextUtils.isEmpty(this.f63138j1)) {
            this.f63139k.setExtension(this.f63138j1);
        }
        Attachment attachmentM68579Xb = m68579Xb(this.f63139k);
        this.f63139k.setIsRtf(1);
        Bundle bundle = new Bundle();
        bundle.putString(CommonHtmlEditorFragment.f25096U1, DataHolder.m31235r(this, EditorData.class).m31239k(this.f63139k.getEditorData()).m31238j(true).m31237g());
        if (this.f63139k.getImgs() != null) {
            bundle.putParcelableArrayList("listImg", new ArrayList<>(this.f63139k.getImgs()));
        }
        bundle.putParcelableArrayList("listAttachment", this.f63116W);
        if (attachmentM68579Xb != null) {
            bundle.putParcelable("tempAttachment", attachmentM68579Xb);
        }
        bundle.putParcelableArrayList("pictureList", this.f63114V);
        bundle.putString("content", this.f63091D);
        bundle.putString("ocr_text", this.f63154r1);
        bundle.putString("courseId", this.f63118X);
        bundle.putInt("role", this.f63120Y);
        bundle.putInt("isMirror", this.f63122Z);
        bundle.putString("classId", this.f63124a0);
        bundle.putString("teachPlanId", this.f63127b1);
        ClassPPT classPPT = this.f63125a1;
        bundle.putLong("folderId", classPPT == null ? 0L : classPPT.getAid());
        bundle.putString("focusPosition", this.f63108P0);
        bundle.putString("action", this.f63132f1);
        bundle.putString("other", this.f63086B);
        bundle.putString("classtime", this.f63152q1);
        bundle.putBoolean("isFromFloatView", this.f63134h1);
        bundle.putBoolean("canRecord", this.f63142l1);
        bundle.putBoolean(CommonHtmlEditorFragment.f25131l3, this.f63144m1);
        bundle.putString("templateType", this.f63140k1);
        bundle.putBoolean(CommonHtmlEditorFragment.f25133m3, this.f63150p1);
        bundle.putString("proIdStr", this.f63170z1);
        bundle.putBoolean(C14138b0.f48542x, this.f63159u);
        if (this.f63147o == C10883e.f36868m0) {
            bundle.putBoolean("isLiveNote", true);
        }
        int i12 = this.f63147o;
        if (i12 == C10883e.f36860i0 || i12 == C10883e.f36856g0 || i12 == C10883e.f36846b0) {
            bundle.putInt(C10883e.f36843a, i12);
        } else {
            bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        }
        int[] iArr = this.f63089C0;
        if (iArr == null || iArr.length <= 0) {
            this.f63089C0 = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24987p};
        }
        bundle.putIntArray("list_tools", this.f63089C0);
        CommonHtmlEditorFragment commonHtmlEditorFragment = new CommonHtmlEditorFragment(bundle);
        this.f63137j = commonHtmlEditorFragment;
        commonHtmlEditorFragment.m29606le(this);
        getChildFragmentManager().beginTransaction().add(C8207R.id.fl_editor, this.f63137j).commitAllowingStateLoss();
        m68538Kc();
        if (this.f63126b0) {
            return;
        }
        m68672Jb();
    }

    /* renamed from: Wb */
    public InterfaceC17561c1 m68680Wb() {
        return this.f63148o1;
    }

    /* renamed from: Zb */
    public void mo68478Zb(EditorData editorData, boolean isRecoding) {
        if (this.f63150p1) {
            m68681Zc(editorData, isRecoding, true);
            return;
        }
        this.f63133g1 = false;
        if (this.f63126b0) {
            m68690yc(this.f63139k).observe(this, new C17556b());
            return;
        }
        String title = editorData.getTitle();
        String content = editorData.getContent();
        if (this.f63159u) {
            if (this.f63155s.getEditorData() != null && TextUtils.equals(title, this.f63155s.getEditorData().getTitle()) && TextUtils.equals(content, this.f63155s.getEditorData().getContent()) && !isRecoding) {
                if (this.f63094E1) {
                    this.f26984e.finish();
                    return;
                } else {
                    m68689xc(this.f63139k, true).observe(this, new C17559c());
                    return;
                }
            }
            if (this.f63163w == null) {
                this.f63163w = new ViewOnClickListenerC18493b0(this.f26984e);
            }
            this.f63163w.m72532h(getString(C8207R.string.note_undo));
            this.f63163w.m72531g(-50384);
            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content) && !isRecoding) {
                this.f63163w.m72525a(null);
            } else {
                this.f63163w.m72525a(getString(C8207R.string.save_note_draft));
            }
            if (isRecoding && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                this.f63163w.m72525a(null);
                this.f63163w.m72528d(getString(C8207R.string.note_voice_continue_and_exit));
            } else {
                this.f63163w.m72528d("");
            }
            this.f63163w.m72527c(new C17562d(editorData, isRecoding));
            this.f63163w.showAtLocation(getView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f63163w);
            return;
        }
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content) && !isRecoding) {
            m68689xc(this.f63139k, true).observe(this, new C17564e());
            return;
        }
        if (!this.f63167y) {
            this.f63139k.setTempAttachment_str(null);
            this.f63139k.setTempAttachment(null);
            if (!this.f63165x) {
                this.f63137j.m29458Ac();
                m68689xc(this.f63139k, true).observe(this, new C17566f());
                return;
            } else {
                this.f63139k.setEditStatus(5);
                this.f26984e.setResult(-1);
                m68629oc(editorData, isRecoding);
                return;
            }
        }
        if (!this.f63165x) {
            this.f63137j.m29458Ac();
            m68689xc(this.f63139k, false).observe(this, new C17570h());
            return;
        }
        if (this.f63161v == null) {
            this.f63161v = new ViewOnClickListenerC18493b0(this.f26984e);
        }
        this.f63161v.m72532h(getString(C8207R.string.write_note_abadon));
        this.f63161v.m72531g(-50384);
        this.f63161v.m72525a(getString(C8207R.string.write_note_draft));
        if (isRecoding && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f63161v.m72525a(null);
            this.f63161v.m72528d(getString(C8207R.string.note_voice_continue_and_exit));
        } else {
            this.f63161v.m72528d("");
        }
        this.f63161v.m72527c(new C17568g(editorData, isRecoding));
        this.f63161v.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f63161v);
    }

    /* renamed from: bd */
    public final void m68683bd(Note note) {
        C17353h.m67404p(this.f26984e).m67407l(note, new C17590r());
    }

    /* renamed from: jc */
    public void mo68485jc(View view) {
        this.f63135i = view.findViewById(C8207R.id.ll_edit_layout);
        this.f63103L = view.findViewById(C8207R.id.loading_view);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f63104M = textView;
        textView.setText(C8207R.string.note_saving);
        this.f63106O = view.findViewById(C8207R.id.rlcover);
        this.f63107P = (TextView) view.findViewById(C8207R.id.tvTitle3);
        this.f63109Q = (TextView) view.findViewById(C8207R.id.tvTitle4);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f63115V0 = cToolbar;
        this.f63123Z0 = cToolbar.getTitleView();
        this.f63117W0 = this.f63115V0.getLeftAction();
        ActionView rightAction = this.f63115V0.getRightAction();
        this.f63119X0 = rightAction;
        rightAction.setVisibility(8);
        ActionView rightAction2 = this.f63115V0.getRightAction2();
        this.f63121Y0 = rightAction2;
        rightAction2.setVisibility(0);
        this.f63115V0.setOnActionClickListener(this.f63092D1);
        this.f63117W0.setVisibility(0);
        this.f63121Y0.setText(C8207R.string.commen_done);
        this.f63121Y0.setTextSize(2, 14.0f);
        this.f63121Y0.setVisibility(0);
        this.f63106O.setVisibility(8);
        this.f63106O.setOnClickListener(this);
        C16969g.m65746l().m65778y(this);
    }

    /* renamed from: lc */
    public boolean m68685lc() {
        return this.f63168y1;
    }

    /* renamed from: n9 */
    public LiveData<Boolean> m68686n9(Note note) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C17553a(note)).mo31205b(new C17558b1(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: nc */
    public void mo68490nc() {
        if (this.f63126b0 || this.f63147o == C10883e.f36846b0) {
            this.f63137j.m29587ge("", "", false);
            return;
        }
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            NoteBook noteBook = this.f63158t1;
            String name = noteBook == null ? "" : noteBook.getName();
            NoteBook noteBook2 = this.f63158t1;
            commonHtmlEditorFragment.m29587ge(name, noteBook2 != null ? noteBook2.getLogo() : "", true);
        }
    }

    public boolean onBackPressed() {
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment == null) {
            return true;
        }
        commonHtmlEditorFragment.m29552Xd(0);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        CommonHtmlEditorFragment commonHtmlEditorFragment;
        C8162a.m31301a(this.f26984e.getCurrentFocus());
        Timer timer = this.f63111S;
        if (timer != null) {
            timer.cancel();
        }
        f63082L1 = null;
        f63083M1 = null;
        this.f63106O.setVisibility(8);
        if (!this.f63133g1 || this.f63139k == null || C23913a.m97492h0() == null || (commonHtmlEditorFragment = this.f63137j) == null || !commonHtmlEditorFragment.m29624pd()) {
            CommonHtmlEditorFragment commonHtmlEditorFragment2 = this.f63137j;
            if (commonHtmlEditorFragment2 != null) {
                commonHtmlEditorFragment2.m29458Ac();
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putParcelable("noteBook", this.f63151q);
            bundle.putInt(C10883e.f36843a, this.f63147o);
            bundle.putBoolean("useNewEditor", true);
            bundle.putBoolean("showNoteDetail", this.f63102K);
            bundle.putString("releateId", this.f63097G);
            bundle.putBoolean("canChangeFolder", this.f63157t);
            bundle.putBoolean("isSaveDraft", this.f63165x);
            bundle.putBoolean("isShowSaveDraftPmt", this.f63167y);
            bundle.putBoolean("isReadNoteDraft", this.f63101J);
            bundle.putBoolean("needReturnData", this.f63099H);
            bundle.putBoolean("isFromFloatView", true);
            bundle.putString("courseId", this.f63118X);
            bundle.putInt("role", this.f63120Y);
            bundle.putString("classId", this.f63124a0);
            bundle.putString("noteId", this.f63139k.getCid());
            bundle.putString("resourcesId", this.f63131e1);
            bundle.putInt("resourcesType", this.f63130d1);
            bundle.putIntArray("list_tools", this.f63089C0);
            bundle.putString("extension", this.f63138j1);
            bundle.putBoolean("needupload", this.f63085A1);
            bundle.putParcelable(CommonHtmlEditorFragment.f25159z3, this.f63158t1);
            bundle.putParcelable(CommonHtmlEditorFragment.f25067A3, this.f63160u1);
            C23913a.m97492h0().m97525K0(bundle);
            C23913a.m97492h0().m97531R0(this.f63139k.getCid());
            C23913a.m97492h0().m97539X();
            C23913a.m97492h0().m97523I0(null);
            C23913a.m97492h0().m97535T0(null);
        }
        C16969g.m65746l().m65770q(this.f26984e);
        C16969g.m65746l().m65778y(null);
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f63161v;
        if (viewOnClickListenerC18493b0 != null && viewOnClickListenerC18493b0.isShowing()) {
            this.f63161v.dismiss();
        }
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b02 = this.f63163w;
        if (viewOnClickListenerC18493b02 != null && viewOnClickListenerC18493b02.isShowing()) {
            this.f63163w.dismiss();
        }
        super.onDestroy();
    }

    /* renamed from: pc */
    public void mo68492pc(EditorData editorData, boolean isRecoding) {
        if (this.f63150p1) {
            m68681Zc(editorData, isRecoding, false);
            return;
        }
        if (isRecoding) {
            if (!this.f63126b0) {
                this.f63169z = 1;
                EventBus.getDefault().post(new C32605c(true));
                return;
            } else {
                C6518a.m23606k(this.f26984e, "正在录音...").m23623s();
                m68671Ec("-----onClickOk-----isRecoding==true");
                mo68475Mb(true);
                return;
            }
        }
        if (!this.f63126b0 || !m68623mc(editorData)) {
            m68562Sb(editorData, true, isRecoding);
            return;
        }
        C6518a.m23606k(this.f26984e, "有附件未完成上传").m23623s();
        m68671Ec("-----onClickOk-----isRecoding==false");
        mo68475Mb(true);
    }

    /* renamed from: rc */
    public void m68687rc(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f63091D = extras.getString("content", null);
        this.f63154r1 = extras.getString("ocr_text", null);
        this.f63086B = extras.getString("other", null);
        this.f63116W = extras.getParcelableArrayList("listAttachment");
        this.f63114V = extras.getParcelableArrayList("pictureList");
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
        if (commonHtmlEditorFragment != null) {
            commonHtmlEditorFragment.m29463Bd(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cc */
    public void m68511Cc(Note note) {
        C35167g.m139741g();
        if (this.f63099H) {
            Intent intent = new Intent();
            intent.putExtra("noteAttachment", m68572Vb(note));
            intent.putExtra("noteId", note.getCid());
            PageMark pageMark = this.f63093E;
            if (pageMark != null) {
                intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
            }
            CBook cBook = this.f63095F;
            if (cBook != null) {
                intent.putExtra(CReader.ARGS_CBOOK, cBook);
            }
            if (!TextUtils.isEmpty(this.f63086B)) {
                intent.putExtra("other", this.f63086B);
            }
            this.f26984e.setResult(-1, intent);
            InterfaceC17561c1 interfaceC17561c1 = this.f63148o1;
            if (interfaceC17561c1 != null) {
                interfaceC17561c1.mo68697i0();
                return;
            } else {
                this.f26984e.finish();
                return;
            }
        }
        this.f26984e.setResult(-1);
        InterfaceC17561c1 interfaceC17561c12 = this.f63148o1;
        if (interfaceC17561c12 != null) {
            interfaceC17561c12.mo68697i0();
        } else {
            this.f26984e.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ic */
    public void m68532Ic() {
        C14123t.m54263b().m54276n(this.f63098G1);
        C14123t.m54268j(this.f26984e, "小组");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lb */
    public NoteInfo m68541Lb(Note note) {
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
        ContentItems contentItems = new ContentItems(this.f63145n);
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
        if (this.f63158t1 != null) {
            NoteBook noteBook = this.f63160u1;
            if (noteBook != null) {
                noteInfoConvertFromNote.setOpenedState(noteBook.getOpenedState());
                noteInfoConvertFromNote.setNotebookName(this.f63160u1.getName());
            } else {
                NoteBook noteBook2 = this.f63151q;
                if (noteBook2 == null) {
                    noteInfoConvertFromNote.setOpenedState(0);
                    noteInfoConvertFromNote.setNotebookName("根目录");
                } else {
                    noteInfoConvertFromNote.setOpenedState(noteBook2.getOpenedState());
                    noteInfoConvertFromNote.setNotebookName(this.f63151q.getName());
                }
            }
            noteInfoConvertFromNote.setParent(this.f63158t1);
        } else {
            NoteBook noteBook3 = this.f63151q;
            if (noteBook3 == null) {
                noteInfoConvertFromNote.setOpenedState(0);
                noteInfoConvertFromNote.setNotebookName("根目录");
            } else {
                noteInfoConvertFromNote.setOpenedState(noteBook3.getOpenedState());
                noteInfoConvertFromNote.setNotebookName(this.f63151q.getName());
            }
        }
        if (noteInfoConvertFromNote.getReadPersonCount() <= 0) {
            noteInfoConvertFromNote.setReadPersonCount(1);
            noteInfoConvertFromNote.setS_readcount("1");
        }
        noteInfoConvertFromNote.setSchoolname(AccountManager.m97946E().m97969F().getSchoolname());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        if (!this.f63159u) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pb */
    public void m68551Pb() {
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17587p0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rc */
    public void m68559Rc(Object object) {
        if (isAdded()) {
            if ((!this.f63102K || this.f63147o == C10883e.f36814A) && !this.f63126b0 && !this.f63085A1) {
                return;
            }
            this.f63103L.setVisibility(8);
            if (object == null) {
                C6518a.m23606k(this.f63145n, "提交失败，请稍后再试").m23623s();
                mo68475Mb(true);
                return;
            }
            TData tData = (TData) object;
            if (tData.getResult() == 1) {
                int i11 = this.f63147o;
                if (i11 == C10883e.f36846b0) {
                    this.f63103L.setVisibility(0);
                    m68642sc();
                    return;
                }
                if (i11 == C10883e.f36856g0) {
                    this.f63103L.setVisibility(0);
                    m68650uc();
                    return;
                } else {
                    if (i11 == C10883e.f36860i0) {
                        this.f63103L.setVisibility(0);
                        m68646tc();
                        return;
                    }
                    C6518a.m23606k(this.f63145n, getString(C8207R.string.note_endingsuccess)).m23623s();
                    if (this.f63102K) {
                        m68544Mc();
                    }
                    if (this.f63147o == C10883e.f36861j) {
                        C6518a.m23605j(this.f63145n, C8207R.string.forward_successful).m23623s();
                    }
                    m68511Cc(this.f63139k);
                    return;
                }
            }
            m68671Ec("-----toDetail---==true");
            mo68475Mb(true);
            if (TextUtils.isEmpty(tData.getErrorMsg())) {
                C6518a.m23606k(this.f63145n, "您当前网络状态不佳，请稍后再试").m23623s();
            } else {
                C6518a.m23606k(this.f63145n, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: bc */
    private void m68592bc() {
        DataHolder dataHolderM31229e;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("_note_holder_id");
            if (!TextUtils.isEmpty(string) && (dataHolderM31229e = DataHolder.m31229e(string, Note.class)) != null) {
                this.f63139k = (Note) dataHolderM31229e.m31236f();
            }
            NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
            this.f63151q = noteBook;
            if (noteBook != null && (TextUtils.equals("-1", noteBook.getCid()) || TextUtils.isEmpty(this.f63151q.getCid()))) {
                this.f63151q = null;
            }
            this.f63168y1 = arguments.getBoolean("isEditDraft", true);
            this.f63170z1 = arguments.getString("proIdStr");
            this.f63149p = arguments.getString("title");
            this.f63138j1 = arguments.getString("extension");
            this.f63147o = arguments.getInt(C10883e.f36843a);
            this.f63087B1 = arguments.getBoolean(CommonHtmlEditorFragment.f25075E3, false);
            this.f63090C1 = (Uri) arguments.getParcelable(CommonHtmlEditorFragment.f25104Y1);
            this.f63085A1 = arguments.getBoolean("needupload", false);
            this.f63125a1 = (ClassPPT) arguments.getParcelable("folder");
            this.f63165x = arguments.getBoolean("isSaveDraft", false);
            this.f63167y = arguments.getBoolean("isShowSaveDraftPmt", true);
            this.f63088C = arguments.getInt("loadType", 0);
            this.f63099H = arguments.getBoolean("needReturnData", false);
            this.f63084A = arguments.getString("noteSyncUrl");
            this.f63091D = arguments.getString("content", null);
            this.f63154r1 = arguments.getString("ocr_text", null);
            this.f63093E = (PageMark) arguments.getParcelable(CReader.ARGS_PAGE_MARK);
            this.f63095F = (CBook) arguments.getParcelable(CReader.ARGS_CBOOK);
            this.f63162v1 = arguments.getBoolean("canChangeHeji", true);
            this.f63164w1 = arguments.getDouble("hejiSort");
            this.f63086B = arguments.getString("other", null);
            this.f63101J = arguments.getBoolean("isReadNoteDraft", false);
            this.f63097G = arguments.getString("releateId", "");
            C6335d.m22919d().m23008u().mo22909i("CreateNote", "releateId==" + this.f63097G);
            f63083M1 = this.f63097G;
            this.f63102K = arguments.getBoolean("showNoteDetail", false);
            this.f63116W = arguments.getParcelableArrayList("listAttachment");
            this.f63114V = arguments.getParcelableArrayList("pictureList");
            this.f63157t = arguments.getBoolean("canChangeFolder", true);
            this.f63118X = arguments.getString("courseId", "");
            this.f63120Y = arguments.getInt("role");
            this.f63122Z = arguments.getInt("isMirror");
            this.f63124a0 = arguments.getString("classId", "");
            this.f63127b1 = arguments.getString("teachPlanId");
            this.f63129c1 = arguments.getString("teachPlanVersion");
            int i11 = this.f63147o;
            if (i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) {
                this.f63126b0 = true;
            }
            this.f63128c0 = arguments.getString("editorName");
            this.f63152q1 = arguments.getString("classtime");
            this.f63089C0 = arguments.getIntArray("list_tools");
            this.f63108P0 = arguments.getString("focusPosition");
            this.f63130d1 = arguments.getInt("resourcesType");
            this.f63131e1 = arguments.getString("resourcesId");
            this.f63132f1 = arguments.getString("action");
            this.f63134h1 = arguments.getBoolean("isFromFloatView", false);
            this.f63140k1 = arguments.getString("templateType");
            this.f63136i1 = arguments.getString("noteId");
            this.f63142l1 = arguments.getBoolean("canRecord", true);
            this.f63144m1 = arguments.getBoolean(CommonHtmlEditorFragment.f25131l3, true);
            this.f63150p1 = arguments.getBoolean(CommonHtmlEditorFragment.f25133m3, false);
            this.f63158t1 = (NoteBook) arguments.getParcelable(CommonHtmlEditorFragment.f25159z3);
            this.f63160u1 = (NoteBook) arguments.getParcelable(CommonHtmlEditorFragment.f25067A3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc */
    public void m68595cc(NoteBook mChildNoteBook, InterfaceC24110v operable) {
        try {
            C40496a.m164886b().mo31222a(new C17601w0(mChildNoteBook)).mo31204a(getViewLifecycleOwner(), new C17599v0(operable));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ic */
    private void m68613ic(String title) {
        String name;
        if (TextUtils.isEmpty(title)) {
            NoteBook noteBook = this.f63151q;
            if (noteBook != null && noteBook.getCategory() == 6 && this.f63151q.getParent() != null && this.f63151q.getParent().getCategory() == 5) {
                this.f63158t1 = this.f63151q.getParent();
                this.f63160u1 = this.f63151q;
            }
            NoteBook noteBook2 = this.f63158t1;
            if (noteBook2 != null && this.f63160u1 != null) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
                if (commonHtmlEditorFragment != null) {
                    String logo = "";
                    if (noteBook2 == null) {
                        name = "";
                    } else {
                        name = noteBook2.getName();
                    }
                    NoteBook noteBook3 = this.f63158t1;
                    if (noteBook3 != null) {
                        logo = noteBook3.getLogo();
                    }
                    commonHtmlEditorFragment.m29587ge(name, logo, true);
                }
                this.f63123Z0.setTextColor(-13421773);
                m68576Wc();
                m68580Xc();
                if (this.f63157t) {
                    m68602ec(true);
                    return;
                }
                return;
            }
            try {
                m68599dc().observe(getViewLifecycleOwner(), new C17567f0());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        this.f63123Z0.setText(title);
        m68580Xc();
        if (this.f63157t) {
            m68602ec(true);
        }
    }

    /* renamed from: mc */
    private boolean m68623mc(EditorData editorData) {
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

    /* renamed from: Dc */
    public final void m68670Dc(Note note) {
        if (m68623mc(note.getEditorData())) {
            return;
        }
        m68675Nb(note.getEditorData(), new C17588q(note));
    }

    /* renamed from: Ec */
    public void m68671Ec(String msg) {
        C6335d.m22919d().m23008u().mo22935D(msg);
    }

    /* renamed from: Tb */
    public void m68678Tb(int action) {
        C40496a.m164886b().mo31222a(new C17607z0(action)).mo31204a(this, new C17605y0());
    }

    /* renamed from: fc */
    public void mo68480fc() {
        C40496a.m164886b().mo31222a(new C17569g0()).mo31204a(this, new C17598v());
    }

    @Override // com.chaoxing.mobile.main.C16969g.a
    /* renamed from: m5 */
    public void mo65780m5() {
        if (C16969g.m65746l().m65755a(this.f26984e) == 0) {
            Handler handler = this.f63105N;
            if (handler != null) {
                handler.postDelayed(new RunnableC17603x0(), 350L);
            }
            this.f63106O.setVisibility(0);
            this.f63107P.setVisibility(8);
            this.f63109Q.setText(this.f63123Z0.getText());
            int i11 = this.f63147o;
            if (i11 != C10883e.f36856g0 && i11 != C10883e.f36860i0) {
                return;
            }
            NoteBook noteBook = this.f63151q;
            if (noteBook != null && noteBook.getOpenedState() > 0) {
                this.f63109Q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            } else {
                this.f63109Q.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            }
        }
        this.f63106O.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m68671Ec("-----onActivityCreated-----");
        this.f63141l = C17337i.m67293t(getContext());
        this.f63143m = C17335g.m67238p(getContext());
        this.f63153r = C17334f.m67173u(getContext());
        m68592bc();
        mo68480fc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoteCreateDialog noteCreateDialog;
        String name;
        String name2;
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        String logo = "";
        if (requestCode == 888) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedNotebooks")) != null && !parcelableArrayListExtra.isEmpty()) {
                NoteBook noteBook = (NoteBook) parcelableArrayListExtra.get(0);
                if (!TextUtils.equals("-1", noteBook.getCid()) && !TextUtils.isEmpty(noteBook.getCid())) {
                    this.f63151q = noteBook;
                } else {
                    this.f63151q = null;
                }
                this.f63160u1 = null;
                NoteBook noteBook2 = this.f63151q;
                if (noteBook2 != null) {
                    if (noteBook2.getCategory() == 5) {
                        this.f63158t1 = noteBook;
                        m68595cc(null, new C17595t0());
                    } else if (this.f63151q.getCategory() == 6 && this.f63151q.getParent() != null && this.f63151q.getParent().getCategory() == 5) {
                        this.f63158t1 = this.f63151q.getParent();
                        NoteBook noteBook3 = this.f63151q;
                        this.f63160u1 = noteBook3;
                        if (this.f63139k != null) {
                            if (!TextUtils.isEmpty(noteBook3.getTag())) {
                                this.f63139k.setTag(this.f63160u1.getTag());
                            }
                            this.f63139k.setNotebookCid(this.f63160u1.getCid());
                        }
                        m68576Wc();
                        m68580Xc();
                    } else {
                        this.f63158t1 = null;
                        this.f63160u1 = null;
                        if (this.f63139k != null) {
                            if (!TextUtils.isEmpty(this.f63151q.getTag())) {
                                this.f63139k.setTag(this.f63151q.getTag());
                            }
                            this.f63139k.setNotebookCid(this.f63151q.getCid());
                        }
                        m68576Wc();
                        m68580Xc();
                    }
                } else {
                    this.f63158t1 = null;
                    this.f63160u1 = null;
                    Note note = this.f63139k;
                    if (note != null) {
                        note.setTag(null);
                        this.f63139k.setNotebookCid("");
                    }
                    m68576Wc();
                    m68580Xc();
                }
            }
            m68667zc();
            NoteCreateDialog noteCreateDialog2 = this.f63096F1;
            if (noteCreateDialog2 != null) {
                noteCreateDialog2.dismiss();
                return;
            }
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1 && data != null) {
                NoteBook noteBook4 = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                NoteBook noteBook5 = (NoteBook) data.getParcelableExtra("childNoteBook");
                this.f63158t1 = noteBook4;
                if (noteBook4 != null) {
                    C6518a.m23606k(getContext(), "操作成功").m23623s();
                    m68595cc(noteBook5, new C17597u0());
                    return;
                }
                this.f63151q = null;
                this.f63160u1 = null;
                Note note2 = this.f63139k;
                if (note2 != null) {
                    note2.setTag(null);
                    this.f63139k.setNotebookCid("");
                }
                m68576Wc();
                m68580Xc();
                CommonHtmlEditorFragment commonHtmlEditorFragment = this.f63137j;
                if (commonHtmlEditorFragment != null) {
                    NoteBook noteBook6 = this.f63158t1;
                    if (noteBook6 == null) {
                        name2 = "";
                    } else {
                        name2 = noteBook6.getName();
                    }
                    NoteBook noteBook7 = this.f63158t1;
                    if (noteBook7 != null) {
                        logo = noteBook7.getLogo();
                    }
                    commonHtmlEditorFragment.m29587ge(name2, logo, true);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 589) {
            if (resultCode == -1 && data != null) {
                NoteBook noteBook8 = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                if (noteBook8 != null) {
                    this.f63158t1 = noteBook8;
                }
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = this.f63137j;
                if (commonHtmlEditorFragment2 != null) {
                    NoteBook noteBook9 = this.f63158t1;
                    if (noteBook9 == null) {
                        name = "";
                    } else {
                        name = noteBook9.getName();
                    }
                    NoteBook noteBook10 = this.f63158t1;
                    if (noteBook10 != null) {
                        logo = noteBook10.getLogo();
                    }
                    commonHtmlEditorFragment2.m29587ge(name, logo, true);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 590 && resultCode == -1 && data != null && (noteCreateDialog = this.f63096F1) != null && noteCreateDialog.isShowing()) {
            this.f63096F1.m74315o();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f63145n = context;
    }

    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        View view = this.f63106O;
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
        mo68485jc(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f63110R = System.currentTimeMillis();
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f63161v;
        if (viewOnClickListenerC18493b0 != null && viewOnClickListenerC18493b0.isShowing()) {
            this.f63161v.dismiss();
        }
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b02 = this.f63163w;
        if (viewOnClickListenerC18493b02 != null && viewOnClickListenerC18493b02.isShowing()) {
            this.f63163w.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f63110R = 0L;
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
        if (C26117w.m106852d(strM132547a, this.f63139k.getCid()) && this.f63147o != C10883e.f36846b0) {
            m68559Rc(objM132548b);
        }
    }

    /* renamed from: vc */
    public void m68688vc() {
        C40496a.m164886b().mo31222a(new C17565e0()).mo31204a(this, new C17563d0());
    }

    /* renamed from: xc */
    public LiveData<Void> m68689xc(Note note, boolean isSync) {
        return C32825f.m133578j().m133602u(getContext().getApplicationContext(), note, isSync);
    }

    /* renamed from: yc */
    public MutableLiveData<Object> m68690yc(Note note) {
        return C32825f.m133578j().m133603v(note, getContext().getApplicationContext());
    }

    /* renamed from: F0 */
    public void mo29712F0() {
    }

    /* renamed from: dd */
    public void mo68684dd(int time, String cid, String attachmentStr) {
    }
}
