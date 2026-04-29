package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.libspeechrecognizer.InterfaceC8181e;
import com.chaoxing.libspeechrecognizer.widget.DialogC8195a;
import com.chaoxing.libspeechrecognizer.widget.RecordPanelView;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.group.topic.NewReplyEditorFragment2;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.C23912c;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.iflytek.cloud.SpeechError;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p20.C38876c;
import p509d9.InterfaceC32467c;
import p571fa.HandlerC33023b;
import p624he.C33627c;
import p716kf.C35305a;
import p774n2.C37853i;
import p899qv.C39327a;
import r40.InterfaceC39432g;
import tf.C40279a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class BaseReplyEditorFragment extends BaseFragment2 implements InterfaceC32467c {

    /* renamed from: C0 */
    public static final int f50492C0 = 65441;

    /* renamed from: P0 */
    public static final int f50493P0 = 65515;

    /* renamed from: U */
    public static final int f50494U = 65315;

    /* renamed from: V */
    public static Executor f50495V = C10881c.m41487g();

    /* renamed from: V0 */
    public static final int f50496V0 = 65516;

    /* renamed from: W */
    public static final int f50497W = 65508;

    /* renamed from: W0 */
    public static final int f50498W0 = 65518;

    /* renamed from: X */
    public static final int f50499X = 65509;

    /* renamed from: X0 */
    public static final int f50500X0 = 65519;

    /* renamed from: Y */
    public static final int f50501Y = 65510;

    /* renamed from: Y0 */
    public static final int f50502Y0 = 65521;

    /* renamed from: Z */
    public static final int f50503Z = 65511;

    /* renamed from: Z0 */
    public static final int f50504Z0 = 65522;

    /* renamed from: a0 */
    public static final int f50505a0 = 65512;

    /* renamed from: a1 */
    public static final int f50506a1 = 65321;

    /* renamed from: b0 */
    public static final int f50507b0 = 65513;

    /* renamed from: b1 */
    public static final int f50508b1 = 65442;

    /* renamed from: c0 */
    public static final int f50509c0 = 65440;

    /* renamed from: A */
    public NewReplyEditorFragment2 f50510A;

    /* renamed from: B */
    public C17300b f50511B;

    /* renamed from: C */
    public String f50512C;

    /* renamed from: D */
    public View f50513D;

    /* renamed from: E */
    public int f50514E;

    /* renamed from: F */
    public Context f50515F;

    /* renamed from: G */
    public InterfaceC14603t f50516G;

    /* renamed from: I */
    public C38876c f50518I;

    /* renamed from: J */
    public DialogC8195a f50519J;

    /* renamed from: K */
    public boolean f50520K;

    /* renamed from: L */
    public int f50521L;

    /* renamed from: M */
    public boolean f50522M;

    /* renamed from: N */
    public CustomerDialog f50523N;

    /* renamed from: O */
    public CustomerDialog f50524O;

    /* renamed from: Q */
    public boolean f50526Q;

    /* renamed from: i */
    public TopicReply f50530i;

    /* renamed from: j */
    public TopicReply f50531j;

    /* renamed from: k */
    public CooperateNoteReply f50532k;

    /* renamed from: l */
    public CooperateNoteReply f50533l;

    /* renamed from: m */
    public int f50534m;

    /* renamed from: n */
    public int f50535n;

    /* renamed from: o */
    public String f50536o;

    /* renamed from: q */
    public LoaderManager f50538q;

    /* renamed from: r */
    public C14146h f50539r;

    /* renamed from: s */
    public UUID f50540s;

    /* renamed from: t */
    public String f50541t;

    /* renamed from: u */
    public int f50542u;

    /* renamed from: w */
    public String f50544w;

    /* renamed from: x */
    public String f50545x;

    /* renamed from: y */
    public List<AtToInfo> f50546y;

    /* renamed from: p */
    public Handler f50537p = new HandlerC33023b(this);

    /* renamed from: v */
    public ArrayList<Attachment> f50543v = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<AlbumItem> f50547z = new ArrayList<>();

    /* renamed from: H */
    public int f50517H = 9;

    /* renamed from: P */
    public NewReplyEditorFragment2.InterfaceC14320r f50525P = new C14594k();

    /* renamed from: R */
    public C21592x.a f50527R = new C14588e();

    /* renamed from: S */
    public C14123t.a f50528S = new C14591h();

    /* renamed from: T */
    public InterfaceC8101b f50529T = new C14593j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$a */
    public class DialogInterfaceOnClickListenerC14584a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14584a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseReplyEditorFragment.this.m56340Na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$b */
    public class C14585b implements InterfaceC39432g<Boolean> {
        public C14585b() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                BaseReplyEditorFragment.this.m56301Xa();
            } else {
                BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
                C6518a.m23606k(baseReplyEditorFragment.f50515F, baseReplyEditorFragment.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$c */
    public class C14586c implements InterfaceC8181e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$errMsg;

            public a(final String val$errMsg) {
                this.val$errMsg = val$errMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(BaseReplyEditorFragment.this.f50515F, this.val$errMsg).m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14586c() {
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: a */
        public void mo31375a() {
            BaseReplyEditorFragment.this.f50519J.dismiss();
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: b */
        public void mo31376b(Throwable throwable) {
            String message;
            if (throwable == null) {
                message = null;
            } else if (throwable instanceof SpeechError) {
                SpeechError speechError = (SpeechError) throwable;
                message = speechError.getErrorCode() == 11201 ? "使用次数已达上限，暂时无法识别" : speechError.getErrorDescription();
            } else {
                message = throwable.getMessage();
            }
            if (C26117w.m106867s(message)) {
                message = "录音输入出错";
            }
            BaseReplyEditorFragment.this.f50537p.post(new a(message));
        }

        @Override // com.chaoxing.libspeechrecognizer.InterfaceC8181e
        /* renamed from: c */
        public void mo31377c(File recordFile, String result, long soundLength) {
            if (soundLength > 59400) {
                soundLength = 60000;
            } else if (soundLength < 1000) {
                soundLength = 1000;
            }
            if (C26117w.m106867s(result)) {
                result = "";
            }
            if (!BaseReplyEditorFragment.this.f50520K) {
                BaseReplyEditorFragment.this.f50520K = true;
                BaseReplyEditorFragment.this.m56356cb(recordFile, result, soundLength);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$d */
    public class C14587d implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ File f50551a;

        /* renamed from: b */
        public final /* synthetic */ long f50552b;

        /* renamed from: c */
        public final /* synthetic */ String f50553c;

        /* renamed from: d */
        public final /* synthetic */ String f50554d;

        public C14587d(final File val$recordFile, final long val$recordTimeLength, final String val$suffix, final String val$recordText) {
            this.f50551a = val$recordFile;
            this.f50552b = val$recordTimeLength;
            this.f50553c = val$suffix;
            this.f50554d = val$recordText;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                    AttVoice attVoice = new AttVoice();
                    attVoice.setFileLength(this.f50551a.length());
                    long j11 = this.f50552b / 1000;
                    if (j11 <= 0) {
                        j11 = 1;
                    }
                    attVoice.setVoiceLength(j11);
                    attVoice.setUrl("");
                    attVoice.setObjectId("");
                    attVoice.setObjectId2(cloudDiskFile1.getObjectId());
                    attVoice.setFileTitle(this.f50551a.getName());
                    attVoice.setType(this.f50553c);
                    Attachment attachment = new Attachment();
                    attachment.setAttachmentType(26);
                    attachment.setAtt_voice(attVoice);
                    attachment.setCid(UUID.randomUUID().toString());
                    BaseReplyEditorFragment.this.m56294S9(attachment);
                    BaseReplyEditorFragment.this.m56350Ya(BaseReplyEditorFragment.this.f50544w + this.f50554d, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
                    return;
                }
                BaseReplyEditorFragment.this.m56337Ja("上传失败!", 0);
                return;
            }
            BaseReplyEditorFragment.this.m56337Ja("上传失败!", 0);
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$e */
    public class C14588e implements C21592x.a {
        public C14588e() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (listSelected == null || listSelected.isEmpty()) {
                return;
            }
            BaseReplyEditorFragment.this.m56342P9(BaseReplyEditorFragment.this.m56315ra(listSelected));
            BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
            baseReplyEditorFragment.m56350Ya(baseReplyEditorFragment.f50544w, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$f */
    public class C14589f implements C40279a.h {
        public C14589f() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, BaseReplyEditorFragment.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                BaseReplyEditorFragment.this.m56288Ma();
            } else if (C26117w.m106852d(item, BaseReplyEditorFragment.this.getResources().getString(C8207R.string.pc_file))) {
                BaseReplyEditorFragment.this.m56321ua();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$g */
    public class C14590g implements Observer<List<Object>> {
        public C14590g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        Attachment attachmentM51851l = C13449m.m51851l((CloudDiskFile1) obj);
                        attachmentM51851l.setCid(UUID.randomUUID().toString());
                        arrayList.add(attachmentM51851l);
                    } else if (obj instanceof Resource) {
                        arrayList.add(C13449m.m51860u((Resource) obj, AccountManager.m97946E().m97969F()));
                    }
                }
                BaseReplyEditorFragment.this.m56342P9(arrayList);
                BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
                baseReplyEditorFragment.m56350Ya(baseReplyEditorFragment.f50544w, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$h */
    public class C14591h implements C14123t.a {
        public C14591h() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            BaseReplyEditorFragment.this.m56342P9(BaseReplyEditorFragment.this.m56306ka(arrayList));
            BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
            baseReplyEditorFragment.m56350Ya(baseReplyEditorFragment.f50544w, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            C7677a c7677aM29013g;
            C7678b c7678bM29038g = C7678b.m29038g();
            if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
                for (int i11 = 0; i11 < c7678bM29038g.m29048m(); i11++) {
                    Parcelable parcelable = (Parcelable) c7678bM29038g.m29042f(i11);
                    if (parcelable instanceof Group) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Group) parcelable);
                        selectedGroup.clear();
                        BaseReplyEditorFragment.this.m56342P9(BaseReplyEditorFragment.this.m56306ka(arrayList));
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        selectedFolder.clear();
                        BaseReplyEditorFragment.this.m56342P9(BaseReplyEditorFragment.this.m56319ta(arrayList3, arrayList2));
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        selectedTopic.clear();
                        BaseReplyEditorFragment.this.m56342P9(BaseReplyEditorFragment.this.m56317sa(arrayList4));
                    }
                }
            }
            if (BaseReplyEditorFragment.this.f50543v != null && !BaseReplyEditorFragment.this.f50543v.isEmpty()) {
                BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
                baseReplyEditorFragment.m56350Ya(baseReplyEditorFragment.f50544w, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$i */
    public class C14592i implements C17300b.b<Attachment> {
        public C14592i() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$j */
    public class C14593j implements InterfaceC8101b {
        public C14593j() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            ArrayList<CloudDiskFile1> arrayListM39480g;
            if (i11 != 14720 || bundle == null || (arrayListM39480g = C10355f0.m39480g(bundle.getString("value"), AccountManager.m97946E().m97969F())) == null) {
                return;
            }
            BaseReplyEditorFragment.this.m56342P9(C10355f0.m39484i(arrayListM39480g));
            BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
            baseReplyEditorFragment.m56350Ya(baseReplyEditorFragment.f50544w, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$k */
    public class C14594k implements NewReplyEditorFragment2.InterfaceC14320r {
        public C14594k() {
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment2.InterfaceC14320r
        /* renamed from: a */
        public void mo55352a(int opt, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
            BaseReplyEditorFragment.this.m56349Y9(opt, replyText, atContent, atList, selectedImages, attachments);
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment2.InterfaceC14320r
        /* renamed from: b */
        public void mo55353b(String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
            BaseReplyEditorFragment.this.m56278Da(replyText, atContent, atList, selectedImages, attachments);
            BaseReplyEditorFragment.this.m56350Ya(replyText, atContent, atList, selectedImages, attachments);
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment2.InterfaceC14320r
        /* renamed from: c */
        public void mo55354c(int recordMode, File recordFile, String result, long soundLength, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
            BaseReplyEditorFragment.this.m56278Da(replyText, atContent, atList, selectedImages, attachments);
            if (recordMode != 2) {
                BaseReplyEditorFragment.this.m56356cb(recordFile, result, soundLength);
                return;
            }
            BaseReplyEditorFragment.this.m56350Ya(BaseReplyEditorFragment.this.f50544w + result, BaseReplyEditorFragment.this.f50545x, BaseReplyEditorFragment.this.f50546y, BaseReplyEditorFragment.this.f50547z, BaseReplyEditorFragment.this.f50543v);
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment2.InterfaceC14320r
        /* renamed from: d */
        public void mo55355d(String replyText, List<AlbumItem> images) {
            BaseReplyEditorFragment.this.m56334Ga(replyText, images);
        }

        @Override // com.chaoxing.mobile.group.topic.NewReplyEditorFragment2.InterfaceC14320r
        /* renamed from: g */
        public void mo55356g(boolean state) {
            BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
            baseReplyEditorFragment.f50526Q = state;
            InterfaceC14603t interfaceC14603t = baseReplyEditorFragment.f50516G;
            if (interfaceC14603t != null) {
                interfaceC14603t.mo56372g(state);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$l */
    public class C14595l extends C2815a<ArrayList<AlbumItem>> {
        public C14595l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$m */
    public class C14596m extends C2815a<List<String>> {
        public C14596m() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$n */
    public class RunnableC14597n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$atContent;
        final /* synthetic */ List val$atList;
        final /* synthetic */ List val$attachments;
        final /* synthetic */ String val$replyText;
        final /* synthetic */ List val$selectedImages;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                InterfaceC14603t interfaceC14603t = BaseReplyEditorFragment.this.f50516G;
                if (interfaceC14603t != null) {
                    interfaceC14603t.mo56373l7(8);
                }
                BaseReplyEditorFragment.this.m56337Ja("有未完成上传的图片/视频，请稍后再试", 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$n$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BaseReplyEditorFragment.this.m56337Ja("抱歉，回复发表失败~~(>_<)~~，请稍后再试", 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$n$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$attachmentList;
            final /* synthetic */ HashMap val$fieldsMap;
            final /* synthetic */ HashMap val$filesMap;

            public c(final HashMap val$fieldsMap, final HashMap val$filesMap, final List val$attachmentList) {
                this.val$fieldsMap = val$fieldsMap;
                this.val$filesMap = val$filesMap;
                this.val$attachmentList = val$attachmentList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bundle bundle = new Bundle();
                bundle.putString("url", BaseReplyEditorFragment.this.mo56361ia());
                RunnableC14597n runnableC14597n = RunnableC14597n.this;
                BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
                baseReplyEditorFragment.f50538q.initLoader(65315, bundle, baseReplyEditorFragment.new C14604u(this.val$fieldsMap, this.val$filesMap, runnableC14597n.val$replyText, runnableC14597n.val$atList, this.val$attachmentList));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC14597n(final List val$selectedImages, final List val$attachments, final String val$replyText, final String val$atContent, final List val$atList) {
            this.val$selectedImages = val$selectedImages;
            this.val$attachments = val$attachments;
            this.val$replyText = val$replyText;
            this.val$atContent = val$atContent;
            this.val$atList = val$atList;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x010e  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws NumberFormatException {
            long j11;
            String strOptString;
            String strOptString2;
            String strOptString3;
            long jOptLong;
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                if (BaseReplyEditorFragment.this.m56367za(this.val$selectedImages)) {
                    BaseReplyEditorFragment.this.f50537p.post(new a());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                List list = this.val$attachments;
                if (list != null && !list.isEmpty()) {
                    for (Attachment attachment : this.val$attachments) {
                        if (C40307a.m163711e().mo63267p(attachment.getAtt_clouddisk()) || C40307a.m163711e().mo63259h(attachment.getAtt_clouddisk())) {
                            if (C26117w.m106867s(BaseReplyEditorFragment.this.f50512C)) {
                                JSONObject jSONObject = new JSONObject(C33627c.m135959g(C21883s.m86945Y2()));
                                if (jSONObject.optBoolean("result")) {
                                    BaseReplyEditorFragment.this.f50512C = jSONObject.optString("_token");
                                }
                            }
                            String strM135959g = C33627c.m135959g(C21883s.m86917W2(attachment.getAtt_clouddisk().getResid(), BaseReplyEditorFragment.this.f50512C));
                            if (!C26117w.m106867s(strM135959g)) {
                                JSONObject jSONObject2 = new JSONObject(strM135959g);
                                if (jSONObject2.optBoolean("result")) {
                                    String strOptString4 = jSONObject2.optString("data");
                                    if (!C26117w.m106867s(strOptString4)) {
                                        JSONArray jSONArray = new JSONArray(strOptString4);
                                        if (jSONArray.length() > 0) {
                                            JSONObject jSONObject3 = new JSONObject(jSONArray.getString(0));
                                            jOptLong = jSONObject3.optLong("duration");
                                            strOptString = jSONObject3.optString("screenshot");
                                            strOptString3 = jSONObject3.optString("http");
                                            j11 = 0;
                                            strOptString2 = jSONObject3.optString("size");
                                        } else {
                                            j11 = 0;
                                            strOptString = null;
                                            strOptString2 = null;
                                            strOptString3 = null;
                                            jOptLong = 0;
                                        }
                                        if (C40307a.m163711e().mo63267p(attachment.getAtt_clouddisk())) {
                                            if (jOptLong <= j11 || C26117w.m106867s(strOptString)) {
                                                arrayList2.add(attachment);
                                            } else {
                                                arrayList2.add(BaseReplyEditorFragment.this.m56360ha(attachment, jOptLong, strOptString));
                                            }
                                        } else if (C40307a.m163711e().mo63259h(attachment.getAtt_clouddisk())) {
                                            if (C26117w.m106867s(strOptString3) || C26117w.m106867s(strOptString2)) {
                                                arrayList2.add(attachment);
                                            } else {
                                                if (C26117w.m106867s(strOptString2) || !strOptString2.contains("x")) {
                                                    i11 = 0;
                                                    i12 = 0;
                                                } else {
                                                    String[] strArrSplit = strOptString2.split("x");
                                                    i12 = Integer.parseInt(strArrSplit[0]);
                                                    i11 = Integer.parseInt(strArrSplit[1]);
                                                }
                                                String str = String.format("?rw=%d&rh=%d&_fileSize=%s&_orientation=1", Integer.valueOf(i12), Integer.valueOf(i11), attachment.getAtt_clouddisk().getSize());
                                                AlbumItem albumItem = new AlbumItem();
                                                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                                                albumItem.setFromServer(true);
                                                albumItem.setMediaUrl(strOptString3 + str);
                                                arrayList.add(albumItem);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            arrayList2.add(attachment);
                        }
                    }
                }
                List list2 = this.val$selectedImages;
                if (list2 != null && !list2.isEmpty()) {
                    for (AlbumItem albumItem2 : this.val$selectedImages) {
                        if (albumItem2.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                            arrayList2.add(BaseReplyEditorFragment.this.m56359ga(albumItem2));
                        } else {
                            arrayList.add(albumItem2);
                        }
                    }
                }
                BaseReplyEditorFragment.this.m56291Q9(map, map2, arrayList);
                BaseReplyEditorFragment.this.m56293R9(map, this.val$replyText, this.val$atContent);
                BaseReplyEditorFragment.this.m56290O9(map, arrayList2);
                BaseReplyEditorFragment.this.f50537p.post(new c(map, map2, arrayList2));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                e11.printStackTrace();
                BaseReplyEditorFragment.this.f50537p.post(new b());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$o */
    public class DialogInterfaceOnClickListenerC14598o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14598o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$p */
    public class DialogInterfaceOnClickListenerC14599p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14599p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Intent intent = new Intent(BaseReplyEditorFragment.this.f50515F, (Class<?>) MyInfoEditActivity.class);
            if (!Activity.class.isInstance(BaseReplyEditorFragment.this.f50515F)) {
                intent.addFlags(268435456);
            }
            BaseReplyEditorFragment.this.f50515F.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$q */
    public class C14600q extends C2815a<ArrayList<AlbumItem>> {
        public C14600q() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$r */
    public class C14601r extends C2815a<List<String>> {
        public C14601r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$s */
    public class DialogInterfaceOnClickListenerC14602s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14602s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$t */
    public interface InterfaceC14603t {
        /* renamed from: Z8 */
        void mo56371Z8(Bundle bundle);

        /* renamed from: g */
        void mo56372g(boolean state);

        /* renamed from: l7 */
        void mo56373l7(int visible);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BaseReplyEditorFragment$u */
    public final class C14604u implements LoaderManager.LoaderCallbacks<TData<ReplyResult>> {

        /* renamed from: a */
        public HashMap<String, String> f50570a;

        /* renamed from: b */
        public HashMap<String, File> f50571b;

        /* renamed from: c */
        public String f50572c;

        /* renamed from: d */
        public List<AtToInfo> f50573d;

        /* renamed from: e */
        public List<Attachment> f50574e;

        public C14604u(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
            this.f50570a = fieldsMap;
            this.f50571b = filesMap;
            this.f50572c = replyText;
            this.f50573d = remindList;
            this.f50574e = attachments;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyResult>> loader, TData<ReplyResult> data) {
            BaseReplyEditorFragment.this.m56336Ia();
            BaseReplyEditorFragment.this.f50538q.destroyLoader(65315);
            if (data == null || data.getResult() != 1) {
                String errorMsg = data == null ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复发表失败~~(>_<)~~，请稍后再试";
                }
                BaseReplyEditorFragment.this.m56337Ja(errorMsg, data != null ? data.getErrorCode() : 0);
                return;
            }
            BaseReplyEditorFragment baseReplyEditorFragment = BaseReplyEditorFragment.this;
            int i11 = baseReplyEditorFragment.f50521L;
            if (i11 == 1) {
                baseReplyEditorFragment.mo56365xa(data, this.f50572c, this.f50573d, this.f50574e);
                return;
            }
            baseReplyEditorFragment.f50540s = null;
            if (i11 != 2 && (data.getData() == null || data.getData().getReplyId() == 0)) {
                BaseReplyEditorFragment.this.m56337Ja("服务器未返回数据", data.getErrorCode());
                return;
            }
            BaseReplyEditorFragment.this.mo56339La(data.getMsg());
            List<Attachment> list = this.f50574e;
            if (list != null && list.size() == 1) {
                Attachment attachment = this.f50574e.get(0);
                if (attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                    BaseReplyEditorFragment.this.mo56353ab(attachment.getAtt_red_packet(), data.getData(), this.f50574e);
                }
            }
            BaseReplyEditorFragment.this.mo56354bb(this.f50574e);
            if (BaseReplyEditorFragment.this.m56332Ea()) {
                BaseReplyEditorFragment.this.m56325wa(data, this.f50572c, this.f50574e);
            } else {
                BaseReplyEditorFragment.this.mo56365xa(data, this.f50572c, this.f50573d, this.f50574e);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65315) {
                args.putSerializable("fieldsMap", this.f50570a);
                args.putSerializable("filesMap", this.f50571b);
                return new DepDataLoader(BaseReplyEditorFragment.this.f50515F, args, ReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyResult>> loader) {
        }
    }

    /* renamed from: Wa */
    private void m56299Wa() {
        C8107h.m31050e(this, RecordVoiceFragment.class, null, 65441);
    }

    /* renamed from: Ja */
    public void m56337Ja(String errorMsg, int errorCode) {
        this.f50520K = false;
        this.f50510A.m55344sa();
        if (errorCode == 804032) {
            m56347Ta(errorMsg);
        } else if (!C26117w.m106865q(errorMsg)) {
            C6518a.m23606k(this.f50515F, errorMsg).m23623s();
        }
        InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56373l7(8);
        }
    }

    /* renamed from: La */
    public void mo56339La(String msg) {
        this.f50520K = false;
        this.f50510A.m55345ta();
        if (!C26117w.m106865q(msg)) {
            C6518a.m23606k(this.f50515F, msg).m23623s();
        }
        if (!m56332Ea() && !C26117w.m106867s(this.f50541t)) {
            this.f50539r.delete(this.f50541t);
        }
        DialogC8195a dialogC8195a = this.f50519J;
        if (dialogC8195a != null) {
            dialogC8195a.dismiss();
        }
    }

    /* renamed from: Y9 */
    public void m56349Y9(int operation, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        m56278Da(replyText, atContent, atList, selectedImages, attachments);
        if (operation == C8207R.string.attach_note) {
            C18599q.m73208L(null, this, 65321, 65510, this.f50511B.m66994h());
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m56303ba();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m56302Z9();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            mo56335Ha();
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            mo56355ca();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            mo56352aa();
            return;
        }
        if (operation == C8207R.string.attach_grouplist) {
            m56298W9();
            return;
        }
        if (operation == C8207R.string.attach_wechat) {
            m56300X9();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m56295U9();
            return;
        }
        if (operation == C8207R.string.attach_remind) {
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m56357da();
            return;
        }
        if (operation == C8207R.string.attach_examination) {
            mo56348V9();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m56323va();
            return;
        }
        if (operation == C8207R.string.attach_linker) {
            m56297Va();
        } else if (operation == C8207R.string.attach_location) {
            m56292Qa();
        } else if (operation == C8207R.string.attach_voice_input) {
            m56304ea();
        }
    }

    /* renamed from: ab */
    public abstract void mo56353ab(AttRedPacket attRedPacket, ReplyResult replyResult, List<Attachment> attachments);

    /* renamed from: bb */
    public abstract void mo56354bb(List<Attachment> attachments);

    /* renamed from: fa */
    public boolean m56358fa(List<AlbumItem> src, List<AlbumItem> dst) {
        if (src == null && dst == null) {
            return true;
        }
        if (src == null || dst == null || src.size() != dst.size()) {
            return false;
        }
        for (int i11 = 0; i11 < src.size(); i11++) {
            AlbumItem albumItem = src.get(i11);
            AlbumItem albumItem2 = dst.get(i11);
            if (!C26117w.m106852d(albumItem.getMediaUrl(), albumItem2.getMediaUrl()) || !C26117w.m106852d(albumItem.getMediaPath(), albumItem2.getMediaPath())) {
                return false;
            }
        }
        return true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: ia */
    public abstract String mo56361ia();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m56278Da(String text, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        this.f50544w = text;
        this.f50545x = atContent;
        this.f50547z.clear();
        if (selectedImages != null && !selectedImages.isEmpty()) {
            this.f50547z.addAll(selectedImages);
        }
        this.f50543v.clear();
        if (attachments != null && !attachments.isEmpty()) {
            this.f50543v.addAll(attachments);
        }
        atList.clear();
        if (atList.isEmpty()) {
            return;
        }
        this.f50546y = atList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m56288Ma() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65518);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m56290O9(HashMap<String, String> fieldsMap, List<Attachment> attachments) throws UnsupportedEncodingException {
        if (attachments == null || attachments.size() == 0) {
            return;
        }
        fieldsMap.put("attachment", C41243d.m166798a().m107913D(attachments));
    }

    /* renamed from: Qa */
    private void m56292Qa() {
        startActivityForResult(new Intent(this.f50515F, (Class<?>) MyLocationMapActivity.class), 65521);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m56293R9(HashMap<String, String> fieldsMap, String text, String atContent) throws Exception {
        if (text == null) {
            text = "";
        }
        fieldsMap.put("content", text);
        if (!C26117w.m106865q(atContent)) {
            fieldsMap.put("atTo", atContent);
        }
        if (C26117w.m106865q(this.f50536o)) {
            return;
        }
        fieldsMap.put("flagInfo", this.f50536o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m56294S9(Attachment attachmentVoice) {
        this.f50511B.m66988b(attachmentVoice, new C14592i());
        if (attachmentVoice == null) {
            return;
        }
        m56342P9(this.f50511B.m66991e());
        this.f50511B.m66990d();
    }

    /* renamed from: U9 */
    private void m56295U9() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f50515F, m56307la());
        c40279a.m163576z(this.f50513D);
        c40279a.m163574x(new C14589f());
    }

    /* renamed from: Ua */
    private void m56296Ua() {
        CustomerDialog customerDialog = this.f50523N;
        if (customerDialog == null || !customerDialog.isShowing()) {
            CustomerDialog customerDialog2 = this.f50524O;
            if (customerDialog2 == null || !customerDialog2.isShowing()) {
                CustomerDialog customerDialog3 = new CustomerDialog(this.f50515F);
                this.f50523N = customerDialog3;
                customerDialog3.m24858C("亲，您真的要放弃此次编辑吗？");
                this.f50523N.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC14602s());
                this.f50523N.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC14584a());
                this.f50523N.show();
            }
        }
    }

    /* renamed from: Va */
    private void m56297Va() {
        startActivityForResult(new Intent(this.f50515F, (Class<?>) NoteLinkerActivity.class), 65522);
    }

    /* renamed from: X9 */
    private void m56300X9() {
        Intent intent = new Intent(this.f50515F, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65515);
    }

    /* renamed from: Z9 */
    private void m56302Z9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this.f50515F, 6));
        webViewerParams.setPostFields(m56362oa());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: ba */
    private void m56303ba() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this.f50515F);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65511);
        }
        C21592x.m85366d().m85374i(this.f50527R);
    }

    /* renamed from: ea */
    private void m56304ea() {
        this.f50518I.m158743q("android.permission.RECORD_AUDIO").subscribe(new C14585b());
    }

    private void initView(View view) {
        this.f50513D = view.findViewById(C8207R.id.container);
    }

    /* renamed from: ja */
    private List<Attachment> m56305ja(ArrayList<ConversationInfo> selectedItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = selectedItems.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51850k(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ka */
    public List<Attachment> m56306ka(ArrayList<Group> selectedGroups) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = selectedGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51852m(it.next()));
        }
        return arrayList;
    }

    /* renamed from: la */
    private List<String> m56307la() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: ma */
    private List<Attachment> m56308ma(List<Note> listNote) {
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listNote.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51837a(this.f50515F, it.next(), AccountManager.m97946E().m97969F()));
        }
        return arrayList;
    }

    /* renamed from: na */
    private List<Attachment> m56310na(List<NoteBook> listNoteBook) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listNoteBook.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51855p(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public List<Attachment> m56315ra(List<Resource> listSelected) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public List<Attachment> m56317sa(ArrayList<Topic> selectedTopic) {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = selectedTopic.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51853n(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public List<Attachment> m56319ta(ArrayList<TopicFolder> selectedFolder, List<Group> otherGroup) {
        ArrayList arrayList = new ArrayList();
        Iterator<TopicFolder> it = selectedFolder.iterator();
        Group group = null;
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (otherGroup != null && otherGroup.size() > 0) {
                for (int i11 = 0; i11 < otherGroup.size(); i11++) {
                    if (otherGroup.get(i11).getId().equals(String.valueOf(next.getCircleId()))) {
                        group = otherGroup.get(i11);
                    }
                }
            }
            if (group != null) {
                arrayList.add(C13449m.m51854o(next, group));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m56321ua() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: va */
    private void m56323va() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        cloudSelectRules.setResourceFolderSelectable(true);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C14590g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m56325wa(TData<ReplyResult> data, String replyText, List<Attachment> attachments) {
        if (!C26117w.m106867s(this.f50541t) && !this.f50522M) {
            this.f50539r.delete(this.f50541t);
        }
        TopicReply topicReply = this.f50531j;
        if (topicReply != null) {
            topicReply.setContent(replyText);
            this.f50531j.setContentTag(replyText);
            this.f50531j.setImg_data(data.getData().getImg_data());
            this.f50531j.setUpdateText(data.getData().getUpdateText());
            this.f50531j.setAtTo(data.getData().getAtTo());
            this.f50531j.setAttachment(attachments);
            this.f50531j.setUuid(data.getData().getReplyUuid());
        } else {
            CooperateNoteReply cooperateNoteReply = this.f50532k;
            if (cooperateNoteReply != null) {
                cooperateNoteReply.setContent(replyText);
                this.f50532k.setImg_data(data.getData().getImg_data());
                this.f50532k.setAttachment(attachments);
                this.f50532k.setUuid(data.getData().getReplyUuid());
            }
        }
        if (attachments != null && attachments.size() == 1) {
            Attachment attachment = attachments.get(0);
            if (attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                mo56353ab(attachment.getAtt_red_packet(), data.getData(), attachments);
            }
        }
        Bundle bundle = new Bundle();
        if (this.f50521L == 2) {
            String json = data.getJson();
            if (!TextUtils.isEmpty(json)) {
                try {
                    bundle.putString("reply", new JSONObject(json).optString("data"));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        } else {
            TopicReply topicReply2 = this.f50531j;
            if (topicReply2 != null) {
                bundle.putParcelable("reply", topicReply2);
                m56341Oa();
            } else if (this.f50532k != null) {
                bundle.putBoolean("isPartComment", this.f50522M);
                bundle.putParcelable("cooperateReply", this.f50532k);
            }
            if (getActivity() != null && getActivity().getWindow() != null) {
                getActivity().getWindow().setSoftInputMode(18);
            }
        }
        InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56371Z8(bundle);
        }
    }

    /* renamed from: Aa */
    public void m56329Aa() {
        NewReplyEditorFragment2 newReplyEditorFragment2 = this.f50510A;
        if (newReplyEditorFragment2 == null || !newReplyEditorFragment2.isAdded()) {
            return;
        }
        this.f50510A.m55339ka();
    }

    /* renamed from: Ba */
    public void mo56330Ba() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f50535n);
        bundle.putInt(C10883e.f36843a, this.f50542u);
        if (m56332Ea()) {
            if (!this.f50522M && this.f50531j != null) {
                bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f50531j.getCreater_name()));
                bundle.putString("historyText", this.f50531j.getContent());
                TopicReply topicReply = this.f50531j;
                if (topicReply != null && topicReply.getAttachment() != null) {
                    bundle.putParcelableArrayList("attachments", (ArrayList) this.f50531j.getAttachment());
                }
                if (this.f50530i == null) {
                    bundle.putInt("imageMaxCount", this.f50517H);
                    bundle.putBoolean("isFromMain", true);
                } else {
                    bundle.putInt("imageMaxCount", this.f50517H);
                }
                List<TopicImage> img_data = this.f50531j.getImg_data();
                if (img_data != null && !img_data.isEmpty()) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    for (TopicImage topicImage : img_data) {
                        AlbumItem albumItem = new AlbumItem();
                        albumItem.setFromServer(true);
                        albumItem.setMediaUrl(topicImage.getImgUrl());
                        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                        arrayList.add(albumItem);
                    }
                    bundle.putParcelableArrayList("historyImages", arrayList);
                }
            } else if (this.f50532k != null) {
                bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f50532k.getCreater_name()));
                bundle.putString("historyText", this.f50532k.getContent());
                CooperateNoteReply cooperateNoteReply = this.f50532k;
                if (cooperateNoteReply != null && cooperateNoteReply.getAttachment() != null) {
                    bundle.putParcelableArrayList("attachments", (ArrayList) this.f50532k.getAttachment());
                }
                if (this.f50533l == null) {
                    bundle.putInt("imageMaxCount", this.f50517H);
                    bundle.putBoolean("isFromMain", true);
                } else {
                    bundle.putInt("imageMaxCount", this.f50517H);
                }
                List<TopicImage> img_data2 = this.f50532k.getImg_data();
                if (img_data2 != null && !img_data2.isEmpty()) {
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (TopicImage topicImage2 : img_data2) {
                        AlbumItem albumItem2 = new AlbumItem();
                        albumItem2.setFromServer(true);
                        albumItem2.setMediaUrl(topicImage2.getImgUrl());
                        albumItem2.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                        arrayList2.add(albumItem2);
                    }
                    bundle.putParcelableArrayList("historyImages", arrayList2);
                }
            }
        } else if (this.f50522M) {
            if (this.f50533l != null) {
                bundle.putString("hintText", getString(C8207R.string.topiclist_code_Reply) + this.f50533l.getCreater_name());
                bundle.putInt("imageMaxCount", this.f50517H);
            } else {
                bundle.putString("hintText", mo56363pa());
                bundle.putInt("imageMaxCount", this.f50517H);
                bundle.putBoolean("isFromMain", true);
            }
            mo56333Fa(bundle);
        } else {
            if (this.f50530i == null) {
                bundle.putString("hintText", mo56363pa());
                bundle.putInt("imageMaxCount", this.f50517H);
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putString("hintText", getString(C8207R.string.topiclist_code_Reply) + this.f50530i.getCreater_name());
                bundle.putInt("imageMaxCount", this.f50517H);
            }
            mo56333Fa(bundle);
        }
        bundle.putInt("canChooseOriginalImg", this.f50514E);
        m56345Sa(bundle);
    }

    /* renamed from: Ca */
    public boolean mo56331Ca(Bundle params) {
        if (params == null) {
            return true;
        }
        this.f50535n = params.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f50530i = (TopicReply) params.getParcelable("parentReply");
        this.f50531j = (TopicReply) params.getParcelable("editReply");
        this.f50532k = (CooperateNoteReply) params.getParcelable("editCooperateReply");
        this.f50533l = (CooperateNoteReply) params.getParcelable("parentCooperateReply");
        this.f50522M = params.getBoolean("isPartComment");
        this.f50534m = params.getInt("resultImageWidth");
        this.f50536o = params.getString("flagInfo");
        this.f50514E = params.getInt("canChooseOriginalImg");
        return true;
    }

    /* renamed from: Ea */
    public boolean m56332Ea() {
        return (this.f50531j == null && this.f50532k == null) ? false : true;
    }

    /* renamed from: Fa */
    public void mo56333Fa(Bundle args) {
        Map<String, String> mapM54417h;
        if (C26117w.m106867s(this.f50541t) || (mapM54417h = this.f50539r.m54417h(this.f50541t)) == null) {
            return;
        }
        args.putString("historyText", mapM54417h.get("replyContent"));
        String str = mapM54417h.get("images");
        if (C26117w.m106865q(str)) {
            return;
        }
        try {
            ArrayList<? extends Parcelable> arrayList = (ArrayList) C41243d.m166798a().m107936s(str, new C14595l().m2969g());
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            args.putParcelableArrayList("historyImages", arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                List<String> list = (List) C41243d.m166798a().m107936s(str, new C14596m().m2969g());
                if (list == null || list.isEmpty()) {
                    return;
                }
                for (String str2 : list) {
                    if (!C26117w.m106865q(str2)) {
                        AlbumItem albumItem = new AlbumItem();
                        if (C26117w.m106871w(str2)) {
                            albumItem.setFromServer(true);
                            albumItem.setMediaUrl(str2);
                        } else {
                            albumItem.setMediaPath(str2);
                        }
                        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                        arrayList2.add(albumItem);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                args.putParcelableArrayList("historyImages", arrayList2);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: Ia */
    public void m56336Ia() {
        InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56373l7(8);
        }
    }

    /* renamed from: Ka */
    public void m56338Ka() {
        InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56373l7(0);
        }
    }

    /* renamed from: Oa */
    public void m56341Oa() {
        String strM55334fa;
        ArrayList<AlbumItem> arrayListM55336ha;
        String strM55335ga;
        C8162a.m31301a(this.f50513D);
        ArrayList<AlbumItem> arrayList = new ArrayList<>();
        NewReplyEditorFragment2 newReplyEditorFragment2 = this.f50510A;
        if (newReplyEditorFragment2 == null || !newReplyEditorFragment2.isAdded()) {
            strM55334fa = "";
            arrayListM55336ha = arrayList;
            strM55335ga = "";
        } else {
            strM55335ga = this.f50510A.m55335ga();
            strM55334fa = this.f50510A.m55334fa();
            arrayListM55336ha = this.f50510A.m55336ha();
        }
        mo56343Pa(strM55335ga, strM55334fa, arrayListM55336ha);
    }

    /* renamed from: Ra */
    public void mo56344Ra(InterfaceC14603t onReplyCompletedListener) {
        this.f50516G = onReplyCompletedListener;
    }

    /* renamed from: T9 */
    public List<AlbumItem> m56346T9(String jsonImages) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(jsonImages)) {
            try {
                ArrayList arrayList2 = (ArrayList) C41243d.m166798a().m107936s(jsonImages, new C14600q().m2969g());
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                try {
                    List<String> list = (List) C41243d.m166798a().m107936s(jsonImages, new C14601r().m2969g());
                    if (list != null && !list.isEmpty()) {
                        for (String str : list) {
                            if (!C26117w.m106865q(str)) {
                                AlbumItem albumItem = new AlbumItem();
                                if (C26117w.m106871w(str)) {
                                    albumItem.setFromServer(true);
                                    albumItem.setMediaUrl(str);
                                } else {
                                    albumItem.setMediaPath(str);
                                }
                                arrayList.add(albumItem);
                            }
                        }
                    }
                } catch (Exception unused) {
                    e11.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* renamed from: Ta */
    public final void m56347Ta(String errorMsg) {
        if (C26119y.m106919e0(this.f50515F)) {
            return;
        }
        CustomerDialog customerDialog = this.f50524O;
        if (customerDialog == null || !customerDialog.isShowing()) {
            if (C26117w.m106867s(errorMsg)) {
                errorMsg = "暂无权限，请先绑定单位后重试";
            }
            CustomerDialog customerDialog2 = new CustomerDialog(this.f50515F);
            this.f50524O = customerDialog2;
            customerDialog2.m24858C(errorMsg);
            this.f50524O.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC14598o());
            this.f50524O.m24869N(getString(C8207R.string.common_band_unit), new DialogInterfaceOnClickListenerC14599p());
            this.f50524O.show();
        }
    }

    /* renamed from: Za */
    public List<AlbumItem> m56351Za(List<TopicImage> topicImages) {
        ArrayList arrayList = new ArrayList();
        if (topicImages != null) {
            for (TopicImage topicImage : topicImages) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setFromServer(true);
                albumItem.setMediaUrl(topicImage.getImgUrl());
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    /* renamed from: aa */
    public void mo56352aa() {
        Bundle bundle = new Bundle();
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        C8107h.m31050e(this, CreateRedPacketFragment.class, bundle, 65513);
    }

    /* renamed from: ca */
    public void mo56355ca() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86671F0(this.f50515F, 5));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m56362oa());
        Intent intent = new Intent(this.f50515F, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: ga */
    public final Attachment m56359ga(AlbumItem albumItem) {
        if (albumItem == null || C26117w.m106867s(albumItem.getId()) || !C26117w.m106867s(albumItem.getMediaPath())) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        attVideo.setFileLength(albumItem.getSize());
        attVideo.setType(albumItem.getSuffix());
        attVideo.setCoverUrl(albumItem.getThumbPath());
        attVideo.setCreateTime(System.currentTimeMillis());
        attVideo.setVideoHeight(albumItem.getHeight());
        attVideo.setVideoWidth(albumItem.getWidth());
        attVideo.setResid(albumItem.getOtherTag());
        attVideo.setFileTitle(albumItem.getFileTitle());
        attVideo.setVideoLength(albumItem.getDuration());
        attVideo.setObjectId2(albumItem.getId());
        attachment.setAtt_video(attVideo);
        return attachment;
    }

    /* renamed from: ha */
    public final Attachment m56360ha(Attachment attachment, long duration, String cover) {
        Attachment attachment2 = new Attachment();
        attachment2.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        attVideo.setResid(att_clouddisk.getResid());
        attVideo.setObjectId2(att_clouddisk.getFileId());
        attVideo.setFileTitle(att_clouddisk.getName());
        attVideo.setType(att_clouddisk.getSuffix());
        if (!C26117w.m106867s(att_clouddisk.getSize())) {
            attVideo.setFileLength(Long.parseLong(att_clouddisk.getSize()));
        }
        attVideo.setCoverUrl(cover);
        attVideo.setVideoLength(duration);
        attachment2.setAtt_video(attVideo);
        return attachment2;
    }

    /* renamed from: oa */
    public HashMap<String, String> m56362oa() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CameraActivity.f86722A, 0);
            linkedHashMap.put("data", jSONObject.toString());
            return linkedHashMap;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        NewReplyEditorFragment2 newReplyEditorFragment2 = this.f50510A;
        if (newReplyEditorFragment2 == null || !newReplyEditorFragment2.isAdded()) {
            return true;
        }
        return this.f50510A.onBackPressed();
    }

    /* renamed from: pa */
    public String mo56363pa() {
        return getString(C8207R.string.reply_note_hint);
    }

    /* renamed from: qa */
    public String mo56364qa() {
        return getString(C8207R.string.something_xuexitong_notice);
    }

    /* renamed from: xa */
    public void mo56365xa(TData<ReplyResult> data, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
        if (!C26117w.m106867s(this.f50541t) && !this.f50522M) {
            this.f50539r.delete(this.f50541t);
        }
        Bundle bundle = new Bundle();
        bundle.putInt(C37853i.f139777a, 1);
        bundle.putString("resultJson", data.getJson());
        ReplyResult data2 = data.getData();
        if (this.f50522M) {
            CooperateNoteReply cooperateNoteReply = new CooperateNoteReply();
            cooperateNoteReply.setId(data2.getReplyId());
            cooperateNoteReply.setContent(replyText);
            cooperateNoteReply.setCreate_time(System.currentTimeMillis());
            cooperateNoteReply.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
            cooperateNoteReply.setCreater_name(AccountManager.m97946E().m97969F().getName());
            cooperateNoteReply.setImg_data(data2.getImg_data());
            cooperateNoteReply.setAttachment(attachments);
            cooperateNoteReply.setUuid(data2.getReplyUuid());
            if (this.f50533l == null) {
                cooperateNoteReply.setPhoto(AccountManager.m97946E().m97969F().getPic());
                cooperateNoteReply.setFloor(data2.getFloor());
                cooperateNoteReply.setAtTo(data2.getAtTo());
            } else {
                cooperateNoteReply.setAtTo(data2.getAtTo());
                cooperateNoteReply.setParent_id(this.f50533l.getId());
            }
            bundle.putBoolean("isPartComment", this.f50522M);
            bundle.putParcelable("cooperateReply", cooperateNoteReply);
        } else {
            TopicReply topicReply = new TopicReply();
            topicReply.setId(data2.getReplyId());
            topicReply.setContent(replyText);
            topicReply.setCreate_time(System.currentTimeMillis());
            topicReply.setCreater_id(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            topicReply.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
            topicReply.setCreater_name(AccountManager.m97946E().m97969F().getName());
            topicReply.setImg_data(data2.getImg_data());
            topicReply.setAttachment(attachments);
            topicReply.setUuid(data2.getReplyUuid());
            if (this.f50530i == null) {
                topicReply.setPhoto(AccountManager.m97946E().m97969F().getPic());
                topicReply.setFloor(data2.getFloor());
                topicReply.setCreaterFacility(AccountManager.m97946E().m97969F().getSchoolname());
                topicReply.setAtTo(data2.getAtTo());
            } else {
                topicReply.setAtTo(data2.getAtTo());
                topicReply.setParent_id(this.f50530i.getId());
            }
            bundle.putParcelable("reply", topicReply);
        }
        m56341Oa();
        if (getActivity() != null && getActivity().getWindow() != null) {
            getActivity().getWindow().setSoftInputMode(18);
        }
        InterfaceC14603t interfaceC14603t = this.f50516G;
        if (interfaceC14603t != null) {
            interfaceC14603t.mo56371Z8(bundle);
        }
    }

    /* renamed from: ya */
    public boolean m56366ya() {
        NewReplyEditorFragment2 newReplyEditorFragment2 = this.f50510A;
        if (newReplyEditorFragment2 == null || !newReplyEditorFragment2.isAdded()) {
            return false;
        }
        return this.f50510A.m55338ja();
    }

    /* renamed from: za */
    public boolean m56367za(List<AlbumItem> albumItems) {
        if (albumItems == null || albumItems.isEmpty()) {
            return false;
        }
        for (AlbumItem albumItem : albumItems) {
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                if (!C26117w.m106867s(albumItem.getMediaPath())) {
                    return true;
                }
            } else if (C26117w.m106867s(albumItem.getMediaUrl())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m56291Q9(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap, List<AlbumItem> selectedImages) throws Exception {
        String mediaPath;
        String str = "";
        for (AlbumItem albumItem : selectedImages) {
            if (albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                if (!albumItem.isFromServer() && C26117w.m106867s(albumItem.getMediaUrl())) {
                    File file = new File(albumItem.getMediaPath());
                    if (!albumItem.isUploadOriginal() && file.length() > 204800) {
                        mediaPath = C41244e.m166807i(this.f50515F, albumItem.getMediaPath());
                    } else {
                        mediaPath = albumItem.getMediaPath();
                    }
                    if (!C26117w.m106865q(mediaPath) && new File(mediaPath).exists()) {
                        filesMap.put("files", new File(mediaPath));
                    }
                } else {
                    str = str + albumItem.getMediaUrl() + ";";
                }
            }
        }
        if (m56332Ea()) {
            fieldsMap.put("files_url", str);
        } else if (!C26117w.m106867s(str)) {
            fieldsMap.put("files_url", str);
        }
    }

    /* renamed from: W9 */
    private void m56298W9() {
        C14123t.m54263b().m54276n(this.f50528S);
        C14123t.m54264f(this.f50515F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m56301Xa() {
        if (C23913a.m97492h0() != null) {
            C6518a.m23606k(this.f50515F, "有其他录音正在进行......").m23623s();
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C3030c.m4704m(System.currentTimeMillis() + ""));
        sb2.append(C23912c.f89897h);
        File file = new File(sb2.toString());
        DialogC8195a dialogC8195a = new DialogC8195a(this.f50515F);
        this.f50519J = dialogC8195a;
        RecordPanelView recordPanelViewM31442d = dialogC8195a.m31442d();
        recordPanelViewM31442d.setAudioRecordFile(file);
        recordPanelViewM31442d.setMaxRecrodTime(59600L);
        this.f50519J.m31443e(new C14586c());
        this.f50519J.show();
        NewReplyEditorFragment2 newReplyEditorFragment2 = this.f50510A;
        if (newReplyEditorFragment2 != null) {
            newReplyEditorFragment2.m55332da();
        }
    }

    /* renamed from: Ga */
    public void m56334Ga(String replyText, List<AlbumItem> images) {
        CooperateNoteReply cooperateNoteReply;
        CooperateNoteReply cooperateNoteReply2;
        if (!m56332Ea()) {
            m56340Na();
            return;
        }
        TopicReply topicReply = this.f50531j;
        if ((topicReply != null && !C26117w.m106852d(replyText, topicReply.getContent())) || ((cooperateNoteReply = this.f50532k) != null && !C26117w.m106852d(replyText, cooperateNoteReply.getContent()))) {
            m56296Ua();
            return;
        }
        TopicReply topicReply2 = this.f50531j;
        if ((topicReply2 != null && !m56358fa(images, m56351Za(topicReply2.getImg_data()))) || ((cooperateNoteReply2 = this.f50532k) != null && !m56358fa(images, m56351Za(cooperateNoteReply2.getImg_data())))) {
            m56296Ua();
        } else {
            m56340Na();
        }
    }

    /* renamed from: Na */
    public void m56340Na() {
        if (!C26119y.m106919e0(getActivity())) {
            if (getActivity().getWindow() != null) {
                getActivity().getWindow().setSoftInputMode(18);
            }
            m56341Oa();
            InterfaceC14603t interfaceC14603t = this.f50516G;
            if (interfaceC14603t != null) {
                interfaceC14603t.mo56371Z8(null);
            }
        }
    }

    /* renamed from: P9 */
    public void m56342P9(List<Attachment> attachment) {
        Iterator<Attachment> it = attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            Iterator<Attachment> it2 = this.f50543v.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().compareTo(next)) {
                    it.remove();
                    break;
                }
            }
        }
        this.f50543v.addAll(attachment);
    }

    /* renamed from: Pa */
    public void mo56343Pa(String replyText, String atContent, List<AlbumItem> selectedImages) {
        String strM107913D;
        if (!m56332Ea() && !C26117w.m106867s(this.f50541t)) {
            if (C26117w.m106865q(replyText) && selectedImages.isEmpty()) {
                this.f50539r.delete(this.f50541t);
                return;
            }
            if (selectedImages != null && !selectedImages.isEmpty()) {
                try {
                    strM107913D = C41243d.m166798a().m107913D(selectedImages);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                strM107913D = "";
            }
            this.f50539r.m54421m(this.f50541t, replyText, atContent, strM107913D);
        }
    }

    /* renamed from: Sa */
    public void m56345Sa(Bundle args) {
        NewReplyEditorFragment2 newReplyEditorFragment2M55304qa = NewReplyEditorFragment2.m55304qa(args);
        this.f50510A = newReplyEditorFragment2M55304qa;
        newReplyEditorFragment2M55304qa.m55348wa(this.f50525P);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.flReplyEditor, this.f50510A).commit();
    }

    /* renamed from: Ya */
    public void m56350Ya(final String replyText, final String atContent, final List<AtToInfo> atList, final List<AlbumItem> selectedImages, final List<Attachment> attachments) {
        m56338Ka();
        this.f50538q.destroyLoader(65315);
        new Thread(new RunnableC14597n(selectedImages, attachments, replyText, atContent, atList)).start();
    }

    /* renamed from: cb */
    public final void m56356cb(File recordFile, String recordText, long recordTimeLength) {
        String path = recordFile.getPath();
        C40307a.m163711e().mo63262k(recordFile, new HashMap(), new C14587d(recordFile, recordTimeLength, path.substring(path.lastIndexOf(C3734b.f7400h) + 1), recordText));
    }

    /* renamed from: da */
    public void m56357da() {
        m56299Wa();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        super.mo29604l9();
        C6335d.m22919d().mo22909i("NewReplyEditor", "----------onKeyboardHiden1----------");
        if (!C26119y.m106919e0(this.f26984e) && m56366ya()) {
            onBackPressed();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        C6335d.m22919d().mo22909i("NewReplyEditor", "----------onKeyboardShow1----------");
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        int i11;
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f50529T);
        }
        this.f50511B = new C17300b(this.f50515F);
        this.f50518I = new C38876c(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt(RemoteMessageConst.INPUT_TYPE);
            this.f50521L = arguments.getInt("commentType");
        } else {
            i11 = 0;
        }
        if (i11 != 1 && i11 != 3) {
            getActivity().getWindow().setSoftInputMode(20);
        } else {
            getActivity().getWindow().setSoftInputMode(18);
        }
        this.f50538q = getActivity().getSupportLoaderManager();
        if (!mo56331Ca(arguments)) {
            return;
        }
        this.f50539r = C14146h.m54415i(this.f50515F, AccountManager.m97946E().m97969F().getUid());
        mo56330Ba();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        List<Attachment> parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        ArrayList parcelableArrayListExtra3;
        Parcelable[] parcelableArrayExtra;
        ArrayList<ConversationInfo> parcelableArrayListExtra4;
        Attachment attachment;
        List<Attachment> parcelableArrayListExtra5;
        Attachment attachment2;
        int i11;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 65508 && requestCode != 65509) {
            int i12 = 0;
            if (requestCode == 65510) {
                if (resultCode == -1) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if (data != null) {
                    i12 = 1;
                }
                if ((i11 & i12) != 0) {
                    String stringExtra = data.getStringExtra("_note_data_holder_id");
                    ArrayList arrayList = new ArrayList();
                    if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                        arrayList.addAll(selectNoteData);
                    }
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Parcelable parcelable = (Parcelable) it.next();
                            if (parcelable instanceof NoteBook) {
                                Attachment attachmentM54309e = C14130c.m54309e((NoteBook) parcelable);
                                if (attachmentM54309e != null) {
                                    arrayList2.add(attachmentM54309e);
                                }
                            } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                                arrayList2.add(C13449m.m51837a(this.f50515F, (Note) parcelable, AccountManager.m97946E().m97969F()));
                            }
                        }
                        m56342P9(arrayList2);
                        m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65321 && data != null) {
                if (resultCode == -1 && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(attachment2);
                    m56342P9(arrayList3);
                    m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                    return;
                }
                return;
            }
            if (requestCode == 65512) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra5 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m56342P9(parcelableArrayListExtra5);
                    m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                    return;
                }
                return;
            }
            if (requestCode == 65513) {
                if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("attachment")) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(attachment);
                    m56342P9(arrayList4);
                    m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                    return;
                }
                return;
            }
            if (requestCode == 65515) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedItems")) != null) {
                    m56342P9(m56305ja(parcelableArrayListExtra4));
                    m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                    return;
                }
                return;
            }
            if (requestCode != 65440) {
                if (requestCode == 65441) {
                    if (resultCode == -1 && data != null) {
                        Attachment attachment3 = (Attachment) data.getParcelableExtra("attachment");
                        attachment3.setCid(UUID.randomUUID().toString());
                        m56294S9(attachment3);
                        m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                        return;
                    }
                    return;
                }
                if (requestCode == 65518) {
                    if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                        CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                        ArrayList arrayList5 = new ArrayList();
                        int length = cxFileArr.length;
                        while (i12 < length) {
                            arrayList5.add(cxFileArr[i12].uri());
                            i12++;
                        }
                        UploadParams uploadParams = new UploadParams();
                        uploadParams.setDestination("/Upload-Files");
                        uploadParams.setMode(2);
                        startActivityForResult(C10363n.m39540a(getContext(), arrayList5, uploadParams), 65519);
                        return;
                    }
                    return;
                }
                if (requestCode == 65519) {
                    if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra3.isEmpty()) {
                        List<Attachment> listM39484i = C10355f0.m39484i(parcelableArrayListExtra3);
                        Iterator<Attachment> it2 = listM39484i.iterator();
                        while (it2.hasNext()) {
                            it2.next().setCid(UUID.randomUUID().toString());
                        }
                        m56342P9(listM39484i);
                        m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                        return;
                    }
                    return;
                }
                if (requestCode == 65521) {
                    if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                        m56342P9(parcelableArrayListExtra2);
                        m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                        return;
                    }
                    return;
                }
                if (requestCode == 65522) {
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
                        Attachment attachment4 = new Attachment();
                        attachment4.setAttachmentType(31);
                        attachment4.setAtt_linker(attLinker);
                        List<Attachment> arrayList6 = new ArrayList<>();
                        arrayList6.add(attachment4);
                        m56342P9(arrayList6);
                        m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                        return;
                    }
                    return;
                }
                if (requestCode == 65442 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m56342P9(parcelableArrayListExtra);
                    m56350Ya(this.f50544w, this.f50545x, this.f50546y, this.f50547z, this.f50543v);
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f50515F = context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_reply_editor_base, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f50529T != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f50529T);
        }
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: Ha */
    public void mo56335Ha() {
    }

    /* renamed from: V9 */
    public void mo56348V9() {
    }
}
