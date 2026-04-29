package com.chaoxing.mobile.forward;

import af.C0138e;
import am.C0164d;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttNoteBook;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.SelectChatFragment;
import com.chaoxing.mobile.chat.p217ui.SelectChatSearchActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.C10412t;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.CloudShareResponse;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13440d;
import com.chaoxing.mobile.forward.C13454r;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.forward.bean.DunData;
import com.chaoxing.mobile.forward.bean.ShareData;
import com.chaoxing.mobile.group.C14175h;
import com.chaoxing.mobile.group.C14198p;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14103d;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14139c;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.p238ui.MoveFolderActivity;
import com.chaoxing.mobile.note.p238ui.NoteBookSelectorActivity;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.rklive.C21760v1;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.p267ui.ContactsFragment;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import de.C32518b;
import de.C32535s;
import dk.C32607e;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33964j;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import jm.C35164d;
import jm.C35167g;
import junit.framework.C35212b;
import l30.C37316a;
import ml.C37773j;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p006a5.C0096f;
import p047bk.C2986a;
import p047bk.C2987b;
import p1017vh.C40738a;
import p1050wh.C41204a;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1144z3.AbstractC41861n;
import p517di.C32593a;
import p540e9.C32778a;
import p548ek.C32825f;
import p678j9.C35095f;
import p678j9.C35109t;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p740le.C37442g;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import sh.ViewOnClickListenerC40054a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, ForwardHeader.InterfaceC13410w {

    /* renamed from: A1 */
    public static final String f45700A1 = "sourceData";

    /* renamed from: B1 */
    public static final String f45701B1 = "attachments";

    /* renamed from: C0 */
    public static String f45702C0 = "复制链接";

    /* renamed from: C1 */
    public static final String f45703C1 = "pictureLists";

    /* renamed from: D1 */
    public static final int f45704D1 = 1;

    /* renamed from: E1 */
    public static final int f45705E1 = 2;

    /* renamed from: F1 */
    public static final int f45706F1 = 3;

    /* renamed from: G1 */
    public static final int f45707G1 = 30;

    /* renamed from: H1 */
    public static final String f45708H1 = "forward_params";

    /* renamed from: I1 */
    public static final String f45709I1 = "sorted_options";

    /* renamed from: J1 */
    public static final int f45710J1 = 10;

    /* renamed from: P0 */
    public static String f45711P0 = "邮箱";

    /* renamed from: S */
    public static String f45712S = "ForwardActivity";

    /* renamed from: T */
    public static String f45713T = "笔记";

    /* renamed from: U */
    public static String f45714U = "动态";

    /* renamed from: V */
    public static String f45715V = "小组";

    /* renamed from: V0 */
    public static String f45716V0 = "QQ";

    /* renamed from: W */
    public static String f45717W = "消息";

    /* renamed from: W0 */
    public static String f45718W0 = "投稿";

    /* renamed from: X */
    public static String f45719X = "收藏";

    /* renamed from: X0 */
    public static String f45720X0 = "生成二维码";

    /* renamed from: Y */
    public static String f45721Y = "通知";

    /* renamed from: Y0 */
    public static String f45722Y0 = "站内信函";

    /* renamed from: Z */
    public static String f45723Z = "微信";

    /* renamed from: Z0 */
    public static String f45724Z0 = "超星阅读本";

    /* renamed from: a0 */
    public static String f45725a0 = "朋友圈";

    /* renamed from: a1 */
    public static String f45726a1 = "云盘";

    /* renamed from: b0 */
    public static String f45727b0 = "通讯录";

    /* renamed from: b1 */
    public static String f45728b1 = "导出Word";

    /* renamed from: c0 */
    public static String f45729c0 = "课程";

    /* renamed from: c1 */
    public static String f45730c1 = "导出PDF";

    /* renamed from: d1 */
    public static String f45731d1 = "待办事项";

    /* renamed from: e1 */
    public static final int f45732e1 = 61569;

    /* renamed from: f1 */
    public static final int f45733f1 = 65301;

    /* renamed from: g1 */
    public static final int f45734g1 = 65302;

    /* renamed from: h1 */
    public static final int f45735h1 = 65303;

    /* renamed from: i1 */
    public static final int f45736i1 = 65304;

    /* renamed from: j1 */
    public static final int f45737j1 = 65305;

    /* renamed from: k1 */
    public static final int f45738k1 = 65312;

    /* renamed from: l1 */
    public static final int f45739l1 = 65313;

    /* renamed from: m1 */
    public static final int f45740m1 = 65314;

    /* renamed from: n1 */
    public static final int f45741n1 = 65315;

    /* renamed from: o1 */
    public static final int f45742o1 = 65316;

    /* renamed from: p1 */
    public static final int f45743p1 = 65317;

    /* renamed from: q1 */
    public static final int f45744q1 = 65318;

    /* renamed from: r1 */
    public static final int f45745r1 = 65319;

    /* renamed from: s1 */
    public static final int f45746s1 = 65320;

    /* renamed from: t1 */
    public static final int f45747t1 = 65321;

    /* renamed from: u1 */
    public static final int f45748u1 = 65322;

    /* renamed from: v1 */
    public static final int f45749v1 = 65323;

    /* renamed from: w1 */
    public static final int f45750w1 = 65324;

    /* renamed from: x1 */
    public static final int f45751x1 = 65325;

    /* renamed from: y1 */
    public static final int f45752y1 = 65327;

    /* renamed from: z1 */
    public static final String f45753z1 = "forwardMode";

    /* renamed from: A */
    public TextView f45754A;

    /* renamed from: B */
    public View f45755B;

    /* renamed from: C */
    public View f45756C;

    /* renamed from: D */
    public View f45757D;

    /* renamed from: E */
    public TextView f45758E;

    /* renamed from: G */
    public int f45760G;

    /* renamed from: H */
    public boolean f45761H;

    /* renamed from: K */
    public int f45764K;

    /* renamed from: R */
    public C13440d f45771R;

    /* renamed from: a */
    public View f45772a;

    /* renamed from: b */
    public TextView f45773b;

    /* renamed from: c */
    public TextView f45774c;

    /* renamed from: d */
    public Button f45775d;

    /* renamed from: e */
    public Button f45776e;

    /* renamed from: f */
    public TextView f45777f;

    /* renamed from: g */
    public SwipeListView f45778g;

    /* renamed from: h */
    public ListFooter f45779h;

    /* renamed from: i */
    public View f45780i;

    /* renamed from: l */
    public ForwardHeader f45783l;

    /* renamed from: m */
    public ArrayList<ForwardHistory> f45784m;

    /* renamed from: n */
    public C14175h f45785n;

    /* renamed from: o */
    public C15932u f45786o;

    /* renamed from: p */
    public C13454r f45787p;

    /* renamed from: q */
    public ForwardParams f45788q;

    /* renamed from: r */
    public SourceData f45789r;

    /* renamed from: s */
    public ForwardOption f45790s;

    /* renamed from: u */
    public ForwardEmail f45792u;

    /* renamed from: v */
    public ConversationInfo f45793v;

    /* renamed from: w */
    public View f45794w;

    /* renamed from: x */
    public View f45795x;

    /* renamed from: y */
    public ProgressBar f45796y;

    /* renamed from: z */
    public TextView f45797z;

    /* renamed from: j */
    public List<ForwardOption> f45781j = new ArrayList();

    /* renamed from: k */
    public List<ForwardOption> f45782k = new ArrayList();

    /* renamed from: t */
    public boolean f45791t = false;

    /* renamed from: F */
    public Intent f45759F = new Intent();

    /* renamed from: I */
    public int f45762I = -1;

    /* renamed from: J */
    public C13454r.a f45763J = new C13343v();

    /* renamed from: L */
    public AbsListView.OnScrollListener f45765L = new C13298a1();

    /* renamed from: M */
    public C14175h.f f45766M = new C13301b1();

    /* renamed from: N */
    public boolean f45767N = false;

    /* renamed from: O */
    public Map<String, ConversationInfo> f45768O = new HashMap();

    /* renamed from: P */
    public C14123t.b f45769P = new C13340t0();

    /* renamed from: Q */
    public C14123t.a f45770Q = new C13342u0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$a */
    public class C13296a implements C14103d.f {

        /* renamed from: a */
        public final /* synthetic */ List f45798a;

        /* renamed from: b */
        public final /* synthetic */ Resource f45799b;

        public C13296a(final List val$lists, final Resource val$resource) {
            this.f45798a = val$lists;
            this.f45799b = val$resource;
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        /* renamed from: a */
        public void mo51393a() {
            ForwardActivity.this.m51272C6(this.f45798a, this.f45799b);
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        /* renamed from: b */
        public void mo51394b() {
            ForwardActivity.this.m51311Q6(this.f45798a);
        }

        @Override // com.chaoxing.mobile.group.branch.C14103d.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$a0 */
    public class DialogInterfaceOnClickListenerC13297a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13297a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$a1 */
    public class C13298a1 implements AbsListView.OnScrollListener {
        public C13298a1() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (totalItemCount <= visibleItemCount) {
                ForwardActivity.this.f45779h.setLoadEnable(false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$b */
    public class C13299b implements InterfaceC24110v {
        public C13299b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (ForwardActivity.this.f45789r != null && ForwardActivity.this.f45789r.getSourceType() == 9 && ForwardActivity.this.f45762I == 300) {
                C35164d.m139659i(15);
            }
            C41204a.m166582a().m166584c(ForwardActivity.this.f45788q, 11);
            ForwardActivity forwardActivity = ForwardActivity.this;
            forwardActivity.m51269B6(forwardActivity.f45788q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$b0 */
    public class DialogInterfaceOnClickListenerC13300b0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13300b0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ForwardActivity.this.m51356i8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$b1 */
    public class C13301b1 implements C14175h.f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$b1$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ForwardHistory f45806a;

            public a(final ForwardHistory val$history) {
                this.f45806a = val$history;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                ForwardActivity.this.m51275D6(this.f45806a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$b1$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ForwardActivity.this.f45778g.m107220N();
                dialog.dismiss();
            }
        }

        public C13301b1() {
        }

        @Override // com.chaoxing.mobile.group.C14175h.f
        /* renamed from: a */
        public boolean mo51395a(ForwardHistory history, int position, boolean selected) {
            if (history == null || history.getTargetType() != 3) {
                return true;
            }
            if (!selected) {
                ForwardActivity.this.m51367p8(position);
            } else if (!ForwardActivity.this.m51375t6(position, history.getConversationInfo())) {
                return false;
            }
            history.selected = selected;
            ForwardActivity.this.m51390y8();
            return true;
        }

        @Override // com.chaoxing.mobile.group.C14175h.f
        /* renamed from: c */
        public void mo51397c(final ForwardHistory history) {
            CustomerDialog customerDialog = new CustomerDialog(ForwardActivity.this);
            customerDialog.m24858C("确定删除？");
            customerDialog.m24869N(ForwardActivity.this.getString(C8207R.string.something_xuexitong_delete), new a(history));
            customerDialog.m24864I(ForwardActivity.this.getString(C8207R.string.validate_listview_Cancel), new b());
            customerDialog.setCancelable(false);
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.C14175h.f
        /* renamed from: b */
        public void mo51396b(final ForwardHistory history) {
            if (history.getTopSign() == 0) {
                ForwardActivity.this.m51313Q8(history);
            } else {
                ForwardActivity.this.m51313Q8(history);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$c */
    public class C13302c implements Observer<C32518b<TDataListNew<ShareData>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f45809a;

        public C13302c(final InterfaceC24110v val$operable) {
            this.f45809a = val$operable;
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
        
            r3.getAtt_topic().setShareUrl(r5.getShareUrl());
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x011e, code lost:
        
            r3.getAtt_group().setShareUrl(r5.getShareUrl());
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x015f, code lost:
        
            r3.getAtt_notice().setShareUrl(r5.getShareUrl());
         */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TDataListNew<ShareData>> tDataListNewApiResponse) {
            TDataListNew<ShareData> tDataListNew;
            if (!tDataListNewApiResponse.m132375f()) {
                ForwardActivity.this.f45780i.setVisibility(8);
                if (tDataListNewApiResponse.m132376g() && (tDataListNew = tDataListNewApiResponse.f125855c) != null && tDataListNew.getResult() == 1 && tDataListNew.getData() != null && !tDataListNew.getData().isEmpty()) {
                    List<ShareData> data = tDataListNew.getData();
                    List<Attachment> attachmentList = ForwardActivity.this.f45788q.getAttachmentList();
                    if (attachmentList != null && !attachmentList.isEmpty()) {
                        Iterator<Attachment> it = attachmentList.iterator();
                        while (it.hasNext()) {
                            Attachment next = it.next();
                            Iterator<ShareData> it2 = data.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    ShareData next2 = it2.next();
                                    if (next2.getType() == ShareData.TYPE_NOTE && next.getAttachmentType() == 2 && next.getAtt_note() != null && C26117w.m106852d(next2.dataId, next.getAtt_note().getCid())) {
                                        next.getAtt_note().setShareUrl(next2.getShareUrl());
                                        next.getAtt_note().setNoteUrl(next2.getNoteUrl());
                                        break;
                                    }
                                    if (next2.getType() != ShareData.TYPE_TOPIC || next.getAttachmentType() != 1 || next.getAtt_topic() == null || (!C26117w.m106852d(next2.dataId, next.getAtt_topic().getUuid()) && !C26117w.m106852d(next2.url, next.getAtt_topic().getShareUrl()))) {
                                        if (next2.getType() != ShareData.TYPE_GROUP || next.getAttachmentType() != 7 || next.getAtt_group() == null || (!C26117w.m106852d(next2.dataId, next.getAtt_group().getBbsId()) && !C26117w.m106852d(next2.url, next.getAtt_group().getShareUrl()))) {
                                            if (next2.getType() == ShareData.TYPE_NOTICE && next.getAttachmentType() == 8 && next.getAtt_notice() != null && (C26117w.m106852d(next2.dataId, next.getAtt_notice().getIdCode()) || C26117w.m106852d(next2.url, next.getAtt_notice().getShareUrl()))) {
                                                break;
                                            }
                                            if (next2.getType() == ShareData.TYPE_SUBJECT && next.getAttachmentType() == 3 && next.getAtt_subject() != null) {
                                                AttSubject att_subject = next.getAtt_subject();
                                                if (att_subject.getCategory() == 0) {
                                                    if (att_subject.getSettings() != null && C26117w.m106852d(att_subject.getSettings().getAid(), next2.dataId)) {
                                                        next.getAtt_subject().setSubjectLink(next2.getShareUrl());
                                                    }
                                                } else if (att_subject.getSettings() != null && att_subject.getSettings().getSourceConfig() != null && C26117w.m106852d(att_subject.getSettings().getSourceConfig().getId(), next2.dataId) && C26117w.m106852d(att_subject.getSettings().getSourceConfig().getChapterId(), next2.dataId2)) {
                                                    next.getAtt_subject().setChapterLink(next2.getShareUrl());
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                InterfaceC24110v interfaceC24110v = this.f45809a;
                if (interfaceC24110v != null) {
                    interfaceC24110v.mo30046a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$c0 */
    public class DialogInterfaceOnClickListenerC13303c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13303c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ForwardActivity.this.m51298L6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$c1 */
    public class C13304c1 extends C2815a<List<ForwardOption>> {
        public C13304c1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$d */
    public class C13305d implements Observer<C35109t<CloudShareResponse>> {

        /* renamed from: a */
        public final /* synthetic */ AttCloudDiskFile f45813a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f45814b;

        public C13305d(final AttCloudDiskFile val$attCloudDiskFile, final InterfaceC24110v val$operable) {
            this.f45813a = val$attCloudDiskFile;
            this.f45814b = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<CloudShareResponse> response) {
            if (response != null && response.isSuccessful() && response.m139286g() != null) {
                this.f45813a.setShareUrl(response.m139286g().getData());
            }
            this.f45814b.mo30046a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$d0 */
    public class C13306d0 implements Observer<C32518b<String>> {
        public C13306d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                ForwardActivity.this.f45794w.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                String str = response.f125855c;
                if (!C26117w.m106867s(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("msg");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.optBoolean("status")) {
                                if (C26117w.m106867s(strOptString)) {
                                    strOptString = ForwardActivity.this.getString(C8207R.string.forward_successful);
                                }
                                ForwardActivity.this.setResult(-1);
                                ForwardActivity.this.finish();
                            }
                            if (!C26117w.m106867s(strOptString)) {
                                C6518a.m23606k(ForwardActivity.this, strOptString).m23623s();
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                ForwardActivity.this.f45794w.setVisibility(8);
                return;
            }
            if (response.m132373d()) {
                Throwable th2 = response.f125856d;
                if (th2 != null) {
                    String message = th2.getMessage();
                    if (!C26117w.m106867s(message)) {
                        try {
                            String strOptString2 = new JSONObject(message).optString("msg");
                            if (!C26117w.m106867s(strOptString2)) {
                                C6518a.m23606k(ForwardActivity.this, strOptString2).m23623s();
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                ForwardActivity.this.f45794w.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$d1 */
    public class RunnableC13307d1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$d1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$histories;

            public a(final List val$histories) {
                this.val$histories = val$histories;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ForwardActivity.this.isFinishing()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C6784m.m24779o(ForwardActivity.this.f45776e, !this.val$histories.isEmpty());
                if (this.val$histories.isEmpty()) {
                    ForwardActivity.this.f45783l.setHistoryTagVisibility(8);
                    ForwardActivity.this.f45779h.setLoadEnable(false);
                } else {
                    ForwardActivity.this.f45783l.setHistoryTagVisibility(0);
                    ForwardActivity.this.f45779h.setLoadEnable(true);
                    ForwardActivity.this.f45779h.m107019e();
                }
                ForwardActivity.this.f45784m.clear();
                ForwardActivity.this.f45784m.addAll(this.val$histories);
                ForwardActivity.this.f45785n.notifyDataSetChanged();
                this.val$histories.clear();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13307d1(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ForwardHistory> listM61545m = ForwardActivity.this.f45786o.m61545m(this.val$appContext);
            ForwardActivity.this.m51332V8(this.val$appContext, listM61545m);
            ForwardActivity.this.runOnUiThread(new a(listM61545m));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$e */
    public class C13308e implements Observer<Note> {
        public C13308e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null) {
                C17373o.m67576n(ForwardActivity.this).m67591w();
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.dynamic_move_note_failed_tip)).m23623s();
            } else {
                Intent intent = new Intent(ForwardActivity.this, (Class<?>) MoveFolderActivity.class);
                intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
                intent.putExtra("canSelectHeji", true);
                intent.putExtra(C10883e.f36843a, C10883e.f36861j);
                ForwardActivity.this.startActivityForResult(intent, ForwardActivity.f45752y1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$e0 */
    public class C13309e0 implements InterfaceC24110v {
        public C13309e0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(ForwardForQRCodeActivity.f45999n, ForwardActivity.this.f45788q);
            ForwardForQRCodeActivity.m51586y5(ForwardActivity.this, bundle, 65320);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$e1 */
    public class C13310e1 implements GroupManager.InterfaceC13813l {

        /* renamed from: a */
        public final /* synthetic */ List f45819a;

        /* renamed from: b */
        public final /* synthetic */ Resource f45820b;

        public C13310e1(final List val$lists, final Resource val$resource) {
            this.f45819a = val$lists;
            this.f45820b = val$resource;
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        /* renamed from: a */
        public void mo51402a(boolean isResourceGroup) {
            if (isResourceGroup) {
                ForwardActivity.this.m51293J8(this.f45819a, this.f45820b);
            } else {
                ForwardActivity.this.m51311Q6(this.f45819a);
            }
            ForwardActivity.this.f45794w.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        public void onError(String msg) {
            ForwardActivity.this.m51311Q6(this.f45819a);
            ForwardActivity.this.f45794w.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13813l
        public void onStart() {
            ForwardActivity.this.f45794w.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$f */
    public class C13311f extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f45822a;

        public C13311f(final List val$list_selected) {
            this.f45822a = val$list_selected;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ForwardActivity.this.f45794w.setVisibility(8);
            ForwardActivity.this.m51354h8(obj, this.f45822a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$f0 */
    public class C13312f0 implements InterfaceC40499d<NoteBook> {
        public C13312f0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            Intent intent = new Intent(ForwardActivity.this, (Class<?>) CreateNoteActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(C10883e.f36843a, C10883e.f36861j);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.addAll(C10355f0.m39508u(ForwardActivity.this.f45788q.getAttachmentList()));
            bundle.putParcelableArrayList("listAttachment", arrayList);
            if (ForwardActivity.this.f45789r.getPictureInfoList() != null) {
                bundle.putParcelableArrayList("pictureList", new ArrayList<>(ForwardActivity.this.f45789r.getPictureInfoList()));
            }
            if (C18586d.m73064c(ForwardActivity.this)) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            bundle.putParcelable("noteBook", noteBook);
            bundle.putBoolean("isSaveDraft", true);
            bundle.putBoolean("useNewEditor", true);
            intent.putExtras(bundle);
            ForwardActivity.this.startActivityForResult(intent, 65319);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$g */
    public class C13313g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f45825a;

        public C13313g(final List val$list_selected) {
            this.f45825a = val$list_selected;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ForwardActivity.this.f45794w.setVisibility(8);
            ForwardActivity.this.m51354h8(obj, this.f45825a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$g0 */
    public class ViewOnClickListenerC13314g0 implements View.OnClickListener {
        public ViewOnClickListenerC13314g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C41204a.m166582a().m166584c(ForwardActivity.this.f45788q, 3);
            Intent intent = new Intent(ForwardActivity.this, (Class<?>) SelectChatSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(C10883e.f36843a, C10883e.f36861j);
            bundle.putInt(C10883e.f36845b, C10883e.f36861j);
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.addAll(C10355f0.m39508u(ForwardActivity.this.f45788q.getAttachmentList()));
            bundle.putParcelableArrayList("attachmentList", arrayList);
            bundle.putParcelableArrayList("histories", ForwardActivity.this.f45784m);
            bundle.putBoolean("choiceModel", false);
            bundle.putBoolean("selectModel", true);
            bundle.putInt("selCount", 0);
            bundle.putInt("selCount", 0);
            bundle.putInt(C0164d.f697c, 70);
            List<ForwardPictureInfo> pictureInfoList = ForwardActivity.this.f45789r.getPictureInfoList();
            if (pictureInfoList != null && !pictureInfoList.isEmpty()) {
                bundle.putParcelableArrayList("pictureList", new ArrayList<>(pictureInfoList));
            }
            List<SourceData.ContentInfo> textContent = ForwardActivity.this.f45789r.getTextContent();
            if (textContent != null && !textContent.isEmpty()) {
                bundle.putParcelableArrayList("textContent", new ArrayList<>(textContent));
            }
            intent.putExtras(bundle);
            ForwardActivity.this.startActivityForResult(intent, 65303);
            C24169d.m98307S(ForwardActivity.this).m98365h0(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$h */
    public class C13315h extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f45828a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                new C15932u().m61537e(ForwardActivity.this, this.f45828a);
                C6518a.m23605j(ForwardActivity.this, C8207R.string.forward_successful).m23623s();
            } else if (obj.equals(2)) {
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                if (this.f45828a.getType() == 2) {
                    C6518a.m23606k(ForwardActivity.this, "该群聊已禁言").m23623s();
                } else {
                    C6518a.m23606k(ForwardActivity.this, "该班级已禁言").m23623s();
                }
            } else if (obj.equals(7)) {
                C6518a.m23606k(ForwardActivity.this, "不能跟自己聊天").m23623s();
            } else if (obj.equals(8)) {
                C6518a.m23606k(ForwardActivity.this, "你已退出该群聊或该群聊已解散").m23623s();
                ForwardActivity.this.f45786o.m61552t(ForwardActivity.this, this.f45828a);
            }
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }

        public C13315h(final ConversationInfo val$conversationInfo) {
            this.f45828a = val$conversationInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$h0 */
    public class C13316h0 implements InterfaceC40498c<NoteBook> {
        public C13316h0() {
        }

        /* renamed from: a */
        public NoteBook m51404a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C17334f c17334fM67173u = C17334f.m67173u(ForwardActivity.this.getApplicationContext());
            NoteBook noteBookM67177D = c17334fM67173u.m67177D(null, NoteBook.SHARE_TO_PUBLIC);
            if (noteBookM67177D == null) {
                noteBookM67177D = c17334fM67173u.m67177D(null, NoteBook.SHARE_TO_FRIEND);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67177D;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM51404a = m51404a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM51404a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$i */
    public class C13317i implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$i$a */
        public class a extends AbstractC41861n<Bitmap> {

            /* renamed from: d */
            public final /* synthetic */ WXShareBean f45832d;

            public a(final WXShareBean val$wx) {
                this.f45832d = val$wx;
            }

            @Override // p1144z3.InterfaceC41863p
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
                ForwardActivity.this.m51268A8(this.f45832d, resource);
            }

            @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
            /* renamed from: o */
            public void mo5114o(@Nullable Drawable errorDrawable) {
                super.mo5114o(errorDrawable);
                ForwardActivity.this.m51268A8(this.f45832d, null);
            }
        }

        public C13317i() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            WXShareBean wXShareBeanM51648U = ForwardActivity.this.f45783l.m51648U(ForwardActivity.this.f45788q, false, false);
            if (wXShareBeanM51648U != null) {
                String withMedia = wXShareBeanM51648U.getWithMedia();
                if (ForwardActivity.this.m51345d8(withMedia)) {
                    ComponentCallbacks2C5403c.m17357H(ForwardActivity.this).mo17592t().load(withMedia).m17544j1(new a(wXShareBeanM51648U));
                } else {
                    ForwardActivity.this.m51268A8(wXShareBeanM51648U, null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$i0 */
    public class C13318i0 implements C21586v.f0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f45834a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$i0$a */
        public class a implements C21248r.a {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21248r.a
            /* renamed from: a */
            public void mo51407a(Resource folder) {
                C13318i0 c13318i0 = C13318i0.this;
                ForwardActivity.this.m51349f7(c13318i0.f45834a, folder);
            }
        }

        public C13318i0(final Resource val$resource) {
            this.f45834a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.f0
        /* renamed from: a */
        public void mo51406a(String cataId, String key, boolean status) {
            if (ForwardActivity.this.isFinishing()) {
                return;
            }
            if (!status) {
                C21248r.m83930a(ForwardActivity.this, new a());
            } else {
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.bookCollections_collectionalreadyexit)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$j */
    public class C13319j implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$j$a */
        public class a extends AbstractC41861n<Bitmap> {

            /* renamed from: d */
            public final /* synthetic */ WXShareBean f45838d;

            public a(final WXShareBean val$wx) {
                this.f45838d = val$wx;
            }

            @Override // p1144z3.InterfaceC41863p
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
                ForwardActivity.this.m51270B8(this.f45838d, resource);
            }

            @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
            /* renamed from: o */
            public void mo5114o(@Nullable Drawable errorDrawable) {
                ForwardActivity.this.m51270B8(this.f45838d, null);
            }
        }

        public C13319j() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            WXShareBean wXShareBeanM51648U = ForwardActivity.this.f45783l.m51648U(ForwardActivity.this.f45788q, false, false);
            if (wXShareBeanM51648U != null) {
                String withMedia = wXShareBeanM51648U.getWithMedia();
                if (ForwardActivity.this.m51345d8(withMedia)) {
                    ComponentCallbacks2C5403c.m17357H(ForwardActivity.this).mo17592t().load(withMedia).m17544j1(new a(wXShareBeanM51648U));
                } else {
                    ForwardActivity.this.m51270B8(wXShareBeanM51648U, null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$j0 */
    public class C13320j0 implements C10808c.k {
        public C13320j0() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        /* renamed from: a */
        public void mo33984a(long bytesWritten, long contentLength, boolean done) {
            ForwardActivity.this.f45796y.setMax((int) contentLength);
            ForwardActivity.this.f45796y.setProgress((int) bytesWritten);
            TextView textView = ForwardActivity.this.f45754A;
            textView.setText(((int) (((bytesWritten * 1.0d) / contentLength) * 100.0d)) + C34306j.f129810a);
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        public void onStart() {
            ForwardActivity.this.f45795x.setVisibility(0);
            ForwardActivity.this.f45755B.setVisibility(0);
            ForwardActivity.this.f45757D.setVisibility(8);
            ForwardActivity.this.f45756C.setVisibility(8);
            ForwardActivity.this.f45796y.setProgress(0);
            ForwardActivity.this.f45754A.setText("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$k */
    public class C13321k implements Observer<C32518b<TData<String>>> {
        public C13321k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataListNewApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$k0 */
    public class C13322k0 implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f45842a;

        /* renamed from: b */
        public final /* synthetic */ ForwardPictureInfo f45843b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$k0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ForwardActivity.this.f45795x.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13322k0(final int val$type, final ForwardPictureInfo val$forwardPictureInfo) {
            this.f45842a = val$type;
            this.f45843b = val$forwardPictureInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object instanceof Result) {
                Result result = (Result) object;
                if (result.getStatus() != 1) {
                    ForwardActivity.this.f45795x.postDelayed(new a(), 1000L);
                    ForwardActivity.this.f45756C.setVisibility(8);
                    ForwardActivity.this.f45757D.setVisibility(0);
                    return;
                }
                ForwardActivity.this.f45755B.setVisibility(8);
                ForwardActivity.this.f45757D.setVisibility(8);
                ForwardActivity.this.f45756C.setVisibility(0);
                ForwardActivity.this.f45795x.setVisibility(8);
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null) {
                    int i11 = this.f45842a;
                    if (i11 == 0) {
                        ForwardActivity.this.m51300L8(cloudDiskFile1);
                        return;
                    }
                    if (i11 == 1) {
                        String thumbnail = cloudDiskFile1.getThumbnail();
                        if (C33960f.m137127c(thumbnail)) {
                            thumbnail = cloudDiskFile1.getPreviewUrl();
                        }
                        if (C26117w.m106867s(thumbnail)) {
                            ForwardActivity.this.m51381v7(cloudDiskFile1.getObjectId(), this.f45843b);
                        } else {
                            this.f45843b.setImgUrl(thumbnail);
                            ForwardActivity.this.m51346e7();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$l */
    public class C13323l implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$l$a */
        public class a extends AbstractC41861n<Bitmap> {

            /* renamed from: d */
            public final /* synthetic */ WXShareBean f45846d;

            public a(final WXShareBean val$wx) {
                this.f45846d = val$wx;
            }

            @Override // p1144z3.InterfaceC41863p
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo5112b(@NonNull Bitmap resource, @Nullable InterfaceC0070f<? super Bitmap> transition) {
                ForwardActivity.this.m51392z8(this.f45846d, resource);
            }

            @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
            /* renamed from: o */
            public void mo5114o(@Nullable Drawable errorDrawable) {
                ForwardActivity.this.m51392z8(this.f45846d, null);
            }
        }

        public C13323l() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            WXShareBean wXShareBeanM51648U = ForwardActivity.this.f45783l.m51648U(ForwardActivity.this.f45788q, false, true);
            if (wXShareBeanM51648U != null) {
                String withMedia = wXShareBeanM51648U.getWithMedia();
                if (ForwardActivity.this.m51345d8(withMedia)) {
                    ComponentCallbacks2C5403c.m17357H(ForwardActivity.this).mo17592t().load(withMedia).m17544j1(new a(wXShareBeanM51648U));
                } else {
                    ForwardActivity.this.m51392z8(wXShareBeanM51648U, null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$l0 */
    public class C13324l0 implements Observer<C32518b<CloudDiskFile1>> {

        /* renamed from: a */
        public final /* synthetic */ ForwardPictureInfo f45848a;

        public C13324l0(final ForwardPictureInfo val$forwardPictureInfo) {
            this.f45848a = val$forwardPictureInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDiskFile1> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudDiskFile1 cloudDiskFile1 = apiResponse.f125855c;
                    if (cloudDiskFile1 != null && cloudDiskFile1.getThumbnail() != null) {
                        this.f45848a.setImgUrl(apiResponse.f125855c.getThumbnail());
                        ForwardActivity.this.m51346e7();
                        return;
                    } else {
                        C6518a.m23606k(ForwardActivity.this, "生成二维码失败！").m23623s();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(ForwardActivity.this, "生成二维码失败！").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$m */
    public class C13325m implements C10365p.a {
        public C13325m() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            ForwardActivity.this.m51303N6(chooseFolder, rootFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$m0 */
    public class C13326m0 extends AbstractC33340c<CloudDiskFile1> {
        public C13326m0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 mo879a(ResponseBody responseBody) throws IOException {
            CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(responseBody.string()).optJSONArray("data");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return cloudDiskFile1;
                }
                CloudObject cloudObject = (CloudObject) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CloudObject.class);
                cloudDiskFile1.setThumbnail(cloudObject.getHttp());
                cloudDiskFile1.setPreview(cloudObject.getPreview());
                return cloudDiskFile1;
            } catch (Exception e11) {
                e11.printStackTrace();
                return cloudDiskFile1;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$n */
    public class C13327n implements C10400s.h0 {
        public C13327n() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(ForwardActivity.this, message).m23623s();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$n0 */
    public class C13328n0 implements C21593y.m {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$n0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13328n0() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (ForwardActivity.this.isFinishing()) {
                return;
            }
            if (result.getStatus() == 1) {
                new Thread(new a()).start();
                ForwardActivity.this.m51380v6(ForwardActivity.f45726a1);
                ForwardActivity.this.setResult(-1);
                ForwardActivity.this.finish();
            }
            C6518a.m23606k(ForwardActivity.this, result.getMessage()).m23623s();
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$o */
    public class C13329o implements C10400s.h0 {
        public C13329o() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(ForwardActivity.this, message).m23623s();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$o0 */
    public class C13330o0 implements InterfaceC24110v {
        public C13330o0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (ForwardActivity.this.f45789r != null && ForwardActivity.this.f45789r.getSourceType() == 9 && ForwardActivity.this.f45762I == 300) {
                C35164d.m139659i(12);
            }
            C41204a.m166582a().m166584c(ForwardActivity.this.f45788q, 12);
            ForwardActivity.this.m51322T6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$p */
    public class C13331p implements C10400s.h0 {
        public C13331p() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(ForwardActivity.this, message).m23623s();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$p0 */
    public class C13332p0 implements C21586v.f0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f45857a;

        /* renamed from: b */
        public final /* synthetic */ Resource f45858b;

        public C13332p0(final Resource val$resource, final Resource val$folder) {
            this.f45857a = val$resource;
            this.f45858b = val$folder;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.f0
        /* renamed from: a */
        public void mo51406a(String cataId, String key, boolean status) throws Resources.NotFoundException {
            if (ForwardActivity.this.isFinishing()) {
                return;
            }
            if (!status) {
                ForwardActivity.this.m51305N8(this.f45857a, this.f45858b);
            } else {
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.bookCollections_collectionalreadyexit)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$q */
    public class C13333q implements C10412t.e {
        public C13333q() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            C6518a.m23606k(ForwardActivity.this, message).m23623s();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$q0 */
    public class C13334q0 implements C21586v.c0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f45861a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$q0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;

            public a(final Context val$appContext) {
                this.val$appContext = val$appContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                new C15932u().m61539g(this.val$appContext, C13334q0.this.f45861a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13334q0(final Resource val$resourceFolder) {
            this.f45861a = val$resourceFolder;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(final Context appContext, List<Resource> resourceList, boolean status, String message) {
            if (status) {
                new Thread(new a(appContext)).start();
                if (ForwardActivity.this.isFinishing()) {
                    return;
                } else {
                    C6518a.m23606k(ForwardActivity.this, message).m23623s();
                }
            }
            Bundle bundle = new Bundle();
            if (resourceList != null && !resourceList.isEmpty()) {
                bundle.putString("aid", resourceList.get(0).getKey());
                bundle.putString("target", "shufang");
            }
            ForwardActivity.this.f45759F.putExtras(bundle);
            ForwardActivity forwardActivity = ForwardActivity.this;
            forwardActivity.setResult(-1, forwardActivity.f45759F);
            ForwardActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: a */
        public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$r */
    public class C13335r implements C10400s.h0 {

        /* renamed from: a */
        public final /* synthetic */ int f45863a;

        /* renamed from: b */
        public final /* synthetic */ List f45864b;

        /* renamed from: c */
        public final /* synthetic */ CloudDiskFile1 f45865c;

        /* renamed from: d */
        public final /* synthetic */ CloudDiskFile1 f45866d;

        public C13335r(final int val$index, final List val$pictureInfoList, final CloudDiskFile1 val$chooseFolder, final CloudDiskFile1 val$rootFolder) {
            this.f45863a = val$index;
            this.f45864b = val$pictureInfoList;
            this.f45865c = val$chooseFolder;
            this.f45866d = val$rootFolder;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            if (code == 0) {
                ForwardActivity.m51203A5(ForwardActivity.this);
            }
            if (this.f45863a < this.f45864b.size() - 1) {
                ForwardActivity.this.m51373s8(this.f45865c, this.f45866d, this.f45863a + 1);
                return;
            }
            ForwardActivity.this.f45794w.setVisibility(8);
            if (ForwardActivity.this.f45760G > 0) {
                ForwardActivity forwardActivity = ForwardActivity.this;
                forwardActivity.m51277D8(forwardActivity.f45760G);
            } else {
                C6518a.m23606k(ForwardActivity.this, message).m23623s();
                ForwardActivity.this.setResult(-1);
                ForwardActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$r0 */
    public class ViewOnClickListenerC13336r0 implements View.OnClickListener {
        public ViewOnClickListenerC13336r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardActivity.this.f45761H = true;
            ForwardActivity.this.f45772a.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$s */
    public class DialogInterfaceOnClickListenerC13337s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13337s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$s0 */
    public class C13338s0 implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f45870a;

        /* renamed from: b */
        public final /* synthetic */ List f45871b;

        /* renamed from: c */
        public final /* synthetic */ List f45872c;

        public C13338s0(final ConversationInfo val$info, final List val$content, final List val$listPic) {
            this.f45870a = val$info;
            this.f45871b = val$content;
            this.f45872c = val$listPic;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            ForwardActivity.this.m51330V6(this.f45870a, this.f45871b, this.f45872c);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ForwardActivity.this.m51330V6(this.f45870a, this.f45871b, this.f45872c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$t */
    public class C13339t implements ViewOnClickListenerC40054a.a {
        public C13339t() {
        }

        @Override // sh.ViewOnClickListenerC40054a.a
        /* renamed from: a */
        public void mo51415a() {
            ForwardActivity.this.m51352g8("word");
        }

        @Override // sh.ViewOnClickListenerC40054a.a
        /* renamed from: b */
        public void mo51416b() {
            ForwardActivity.this.m51352g8("pdf");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$t0 */
    public class C13340t0 implements C14123t.b {
        public C13340t0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.b
        /* renamed from: a */
        public void mo51417a(Group group, TopicFolder topicFolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$u */
    public class C13341u implements Observer<C32518b<TData<CloudDiskFile1>>> {

        /* renamed from: a */
        public final /* synthetic */ String f45876a;

        public C13341u(final String val$type) {
            this.f45876a = val$type;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CloudDiskFile1>> response) {
            if (C26119y.m106919e0(ForwardActivity.this)) {
                return;
            }
            if (response.m132375f()) {
                if (C26117w.m106852d("pdf", this.f45876a)) {
                    ForwardActivity.this.f45773b.setText(ForwardActivity.this.getString(C8207R.string.forward_exporting_pdf));
                } else if (C26117w.m106852d("word", this.f45876a)) {
                    ForwardActivity.this.f45773b.setText(ForwardActivity.this.getString(C8207R.string.forward_exporting_word));
                }
                ForwardActivity.this.f45772a.setVisibility(0);
                return;
            }
            if (response.m132373d()) {
                if (ForwardActivity.this.f45761H) {
                    ForwardActivity.this.f45761H = false;
                    return;
                }
                ForwardActivity.this.f45772a.setVisibility(8);
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.forward_export_failed)).m23623s();
                return;
            }
            if (response.m132376g()) {
                if (ForwardActivity.this.f45761H) {
                    ForwardActivity.this.f45761H = false;
                    return;
                }
                ForwardActivity.this.f45772a.setVisibility(8);
                TData<CloudDiskFile1> tData = response.f125855c;
                if (tData == null) {
                    ForwardActivity forwardActivity2 = ForwardActivity.this;
                    C6518a.m23606k(forwardActivity2, forwardActivity2.getString(C8207R.string.forward_export_failed)).m23623s();
                    return;
                }
                if (tData.getResult() != 1) {
                    if (tData.getResult() == 2) {
                        ForwardActivity.this.m51282E8(tData.getMsg());
                        return;
                    }
                    C6518a.m23606k(ForwardActivity.this, "" + tData.getErrorMsg()).m23623s();
                    return;
                }
                CloudDiskFile1 data = tData.getData();
                if (data == null) {
                    ForwardActivity forwardActivity3 = ForwardActivity.this;
                    C6518a.m23606k(forwardActivity3, forwardActivity3.getString(C8207R.string.forward_export_failed)).m23623s();
                    return;
                }
                if (C26117w.m106852d(data.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    data.setPuid("");
                }
                CloudParams cloudParams = new CloudParams();
                cloudParams.setCloudDiskFile(data);
                ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(ForwardActivity.this, cloudParams);
                ForwardActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$u0 */
    public class C13342u0 implements C14123t.a {
        public C13342u0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ForwardActivity.this.f45791t = false;
            ForwardActivity.this.m51311Q6(arrayList);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ForwardActivity.this.f45791t = false;
            ForwardActivity.this.m51311Q6(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$v */
    public class C13343v implements C13454r.a {
        @Override // com.chaoxing.mobile.forward.C13454r.a
        /* renamed from: a */
        public void mo51419a(SHARE_MEDIA platform, int result) {
            if (result == -1) {
                m51420b(platform);
                ForwardActivity.this.setResult(-1);
                ForwardActivity.this.finish();
            }
        }

        public C13343v() {
        }

        /* renamed from: b */
        public final String m51420b(SHARE_MEDIA platform) {
            if (platform == SHARE_MEDIA.WEIXIN) {
                return ForwardActivity.f45723Z;
            }
            if (platform == SHARE_MEDIA.WEIXIN_CIRCLE) {
                return ForwardActivity.f45725a0;
            }
            if (platform == SHARE_MEDIA.QQ) {
                return ForwardActivity.f45716V0;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$v0 */
    public class DialogInterfaceOnClickListenerC13344v0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f45880a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f45881b;

        public DialogInterfaceOnClickListenerC13344v0(final String val$noteCid, final NoteBook val$mNoteBook) {
            this.f45880a = val$noteCid;
            this.f45881b = val$mNoteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ForwardActivity.this.m51343c8(this.f45880a, this.f45881b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$w */
    public class DialogInterfaceOnClickListenerC13345w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13345w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$w0 */
    public class DialogInterfaceOnClickListenerC13346w0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13346w0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$x */
    public class C13347x implements Observer<C32518b<String>> {
        public C13347x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                ForwardActivity.this.f45780i.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ForwardActivity.this.f45780i.setVisibility(8);
                String str = response.f125855c;
                if (!C26117w.m106867s(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("msg");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.optBoolean("status")) {
                                ForwardActivity.this.m51280E6();
                            } else {
                                ForwardActivity.this.m51318R8();
                            }
                        } else if (!C26117w.m106867s(strOptString)) {
                            C6518a.m23606k(ForwardActivity.this, strOptString).m23623s();
                        }
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (response.m132373d()) {
                Throwable th2 = response.f125856d;
                if (th2 != null) {
                    String message = th2.getMessage();
                    if (!C26117w.m106867s(message)) {
                        try {
                            String strOptString2 = new JSONObject(message).optString("msg");
                            if (!C26117w.m106867s(strOptString2)) {
                                C6518a.m23606k(ForwardActivity.this, strOptString2).m23623s();
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                ForwardActivity.this.f45780i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$x0 */
    public class C13348x0 implements InterfaceC40499d<ArrayList<NoteInfo>> {
        public C13348x0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteInfo> notes) {
            if (notes == null) {
                C17373o.m67576n(ForwardActivity.this.getApplication()).m67592x();
                C17373o.m67576n(ForwardActivity.this).m67591w();
                ForwardActivity forwardActivity = ForwardActivity.this;
                C6518a.m23606k(forwardActivity, forwardActivity.getString(C8207R.string.dynamic_move_note_failed_tip)).m23623s();
                return;
            }
            C17373o.m67576n(ForwardActivity.this).m67591w();
            EventBus.getDefault().post(new C32607e(notes, null));
            C6518a.m23605j(ForwardActivity.this, C8207R.string.forward_successful).m23623s();
            ForwardActivity.this.setResult(-1);
            ForwardActivity.this.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$y */
    public class C13349y extends AbstractC33340c<String> {
        public C13349y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo879a(ResponseBody responseBody) throws IOException {
            return responseBody.string();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$y0 */
    public class C13350y0 implements InterfaceC40498c<ArrayList<NoteInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f45888a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f45889b;

        public C13350y0(final String val$noteCid, final NoteBook val$mNoteBook) {
            this.f45888a = val$noteCid;
            this.f45889b = val$mNoteBook;
        }

        /* renamed from: a */
        public ArrayList<NoteInfo> m51424a() throws SQLiteException, InterruptedException {
            String cid;
            String name;
            int openedState;
            NoteBook noteBookM67176C;
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = C17337i.m67293t(ForwardActivity.this.getApplication()).m67335w(this.f45888a);
            ArrayList<NoteInfo> arrayList = null;
            if (noteM67335w != null) {
                ArrayList<NoteInfo> arrayList2 = new ArrayList<>();
                NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(noteM67335w);
                arrayList2.add(noteInfoConvertFromNote);
                if (!arrayList2.isEmpty()) {
                    String notebookCid = noteM67335w.getNotebookCid();
                    if (!C26117w.m106867s(notebookCid) && (noteBookM67176C = C17334f.m67173u(ForwardActivity.this.getApplication()).m67176C(notebookCid)) != null) {
                        noteBookM67176C.setCanSync(1);
                        C17334f.m67173u(ForwardActivity.this.getApplication()).m67208i0(noteBookM67176C);
                    }
                    NoteBook noteBook = this.f45889b;
                    if (noteBook != null && noteBook.getCategory() == 5) {
                        NoteBook noteBookM67174A = C17334f.m67173u(ForwardActivity.this.getApplication()).m67174A(this.f45889b.getCid());
                        if (noteBookM67174A != null) {
                            C17337i.m67293t(ForwardActivity.this.getApplication()).m67304O(arrayList2, noteBookM67174A.getCid());
                            noteInfoConvertFromNote.setNotebookCid(noteBookM67174A.getCid());
                            noteInfoConvertFromNote.setNotebookName(noteBookM67174A.getName());
                            noteInfoConvertFromNote.setOpenedState(noteBookM67174A.getOpenedState());
                            noteInfoConvertFromNote.setParent(this.f45889b);
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return null;
                        }
                    } else {
                        NoteBook noteBook2 = this.f45889b;
                        if (noteBook2 != null && !C26117w.m106867s(noteBook2.getCid()) && !C26117w.m106852d(this.f45889b.getCid(), "-1")) {
                            cid = this.f45889b.getCid();
                        } else {
                            cid = "";
                        }
                        C17337i.m67293t(ForwardActivity.this.getApplication()).m67304O(arrayList2, cid);
                        noteInfoConvertFromNote.setNotebookCid(cid);
                        NoteBook noteBook3 = this.f45889b;
                        if (noteBook3 == null) {
                            name = ForwardActivity.this.getApplication().getString(C8207R.string.note_root);
                        } else {
                            name = noteBook3.getName();
                        }
                        noteInfoConvertFromNote.setNotebookName(name);
                        NoteBook noteBook4 = this.f45889b;
                        if (noteBook4 != null && noteBook4.getParent() != null && this.f45889b.getParent().getCategory() == 5) {
                            noteInfoConvertFromNote.setParent(this.f45889b.getParent());
                        } else {
                            noteInfoConvertFromNote.setParent(null);
                        }
                        NoteBook noteBook5 = this.f45889b;
                        if (noteBook5 == null) {
                            openedState = 0;
                        } else {
                            openedState = noteBook5.getOpenedState();
                        }
                        noteInfoConvertFromNote.setOpenedState(openedState);
                    }
                }
                arrayList = arrayList2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteInfo> doInBackground() throws SQLiteException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteInfo> arrayListM51424a = m51424a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM51424a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$z */
    public class C13351z implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ SourceConfig f45891a;

        public C13351z(final SourceConfig val$sourceConfig) {
            this.f45891a = val$sourceConfig;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132375f()) {
                ForwardActivity.this.f45794w.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                String str = response.f125855c;
                if (!C26117w.m106867s(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("msg");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.optBoolean("status")) {
                                if (C26117w.m106867s(strOptString)) {
                                    strOptString = ForwardActivity.this.getString(C8207R.string.forward_successful);
                                }
                                ForwardActivity.this.m51291I8(this.f45891a);
                            }
                            if (!C26117w.m106867s(strOptString)) {
                                C6518a.m23606k(ForwardActivity.this, strOptString).m23623s();
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                ForwardActivity.this.f45794w.setVisibility(8);
                return;
            }
            if (response.m132373d()) {
                Throwable th2 = response.f125856d;
                if (th2 != null) {
                    String message = th2.getMessage();
                    if (!C26117w.m106867s(message)) {
                        try {
                            String strOptString2 = new JSONObject(message).optString("msg");
                            if (!C26117w.m106867s(strOptString2)) {
                                C6518a.m23606k(ForwardActivity.this, strOptString2).m23623s();
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                ForwardActivity.this.f45794w.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardActivity$z0 */
    public class C13352z0 implements C13440d.c {
        public C13352z0() {
        }

        @Override // com.chaoxing.mobile.forward.C13440d.c
        /* renamed from: a */
        public void mo51426a(Result result) {
            String message;
            if (ForwardActivity.this.isFinishing()) {
                return;
            }
            ForwardActivity.this.f45780i.setVisibility(8);
            if (result.getStatus() == 1) {
                ForwardActivity.this.finish();
                message = "投稿成功了";
            } else {
                message = result.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "投稿失败了";
                }
            }
            C6518a.m23606k(ForwardActivity.this, message).m23623s();
        }
    }

    /* renamed from: r8 */
    private File m51258r8(File file) {
        File directory = C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            return null;
        }
        File file2 = new File(directory, C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* renamed from: F6 */
    public final File m51283F6(AlbumItem albumItem) throws ExecutionException, InterruptedException {
        String mediaUrl;
        String strM4700i;
        if (albumItem == null) {
            return null;
        }
        try {
            mediaUrl = albumItem.getMediaUrl();
            strM4700i = C3030c.m4700i(mediaUrl);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f45712S, "downloadImage e", e11);
        }
        if (C26117w.m106852d(strM4700i, albumItem.getMediaPath())) {
            C6335d.m22919d().m23008u().mo22905d(f45712S, "downloadImage...equals");
            return null;
        }
        File file = new File(strM4700i);
        if (file.isFile()) {
            albumItem.setMediaPath(file.getPath());
            C6335d.m22919d().m23008u().mo22905d(f45712S, "downloadImage...OriginalImage");
            return file;
        }
        C6335d.m22919d().m23008u().mo22909i(f45712S, "downloadImage...");
        File file2 = ComponentCallbacks2C5403c.m17354E(getApplicationContext()).load(mediaUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
        if (file2 != null && file2.exists() && file2.isFile()) {
            if (file2.renameTo(file)) {
                albumItem.setMediaPath(file.getPath());
                return file;
            }
            albumItem.setMediaPath(file2.getPath());
            return file2;
        }
        return null;
    }

    /* renamed from: Q6 */
    public final void m51311Q6(List<Group> selectedGroups) {
        m51316R6(selectedGroups, null);
    }

    /* renamed from: o8 */
    public final void m51364o8(ForwardHistory history) {
        for (int i11 = 0; i11 < this.f45784m.size(); i11++) {
            if (this.f45784m.get(i11).getId().equals(history.getId())) {
                this.f45786o.m61550r(this, this.f45784m.get(i11));
                this.f45784m.remove(i11);
                this.f45785n.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: A5 */
    public static /* synthetic */ int m51203A5(ForwardActivity forwardActivity) {
        int i11 = forwardActivity.f45760G;
        forwardActivity.f45760G = i11 + 1;
        return i11;
    }

    /* renamed from: f8 */
    private void m51238f8() {
        m51361l8(new ArrayList<>(this.f45768O.values()));
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f45775d = button;
        button.setOnClickListener(this);
        this.f45775d.setContentDescription("返回按钮");
        this.f45776e = (Button) findViewById(C8207R.id.btnRight);
        m51390y8();
        this.f45776e.setOnClickListener(this);
        this.f45777f = (TextView) findViewById(C8207R.id.tvTitle);
        if (this.f45788q.getSourceType() == 40) {
            this.f45777f.setText("克隆课程");
        } else {
            this.f45777f.setText(getString(C8207R.string.forward_forward));
        }
        this.f45780i = findViewById(C8207R.id.viewLoading);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvHistory);
        this.f45778g = swipeListView;
        swipeListView.m107073x(false);
        this.f45778g.m107217F(SwipeListView.f100641V0);
        View viewInflate = getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f45778g.addHeaderView((SearchBar) viewInflate);
        ListFooter listFooter = new ListFooter(this);
        this.f45779h = listFooter;
        this.f45778g.addFooterView(listFooter);
        this.f45779h.setLoadEnable(false);
        m51328U7();
        this.f45783l = new ForwardHeader(this);
        viewInflate.setOnClickListener(new ViewOnClickListenerC13314g0());
        m51324T8();
        this.f45783l.setOnForwardListener(this);
        this.f45778g.addHeaderView(this.f45783l);
        this.f45784m = new ArrayList<>();
        C14175h c14175h = new C14175h(this, this.f45784m);
        this.f45785n = c14175h;
        c14175h.m54641g(this.f45766M);
        this.f45778g.setAdapter((BaseAdapter) this.f45785n);
        this.f45778g.setOnItemClickListener(this);
        this.f45778g.setOnScrollListener(this.f45765L);
        m51225X7();
        View viewFindViewById = findViewById(C8207R.id.loading);
        this.f45794w = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.upload_view);
        this.f45795x = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f45796y = (ProgressBar) this.f45795x.findViewById(C8207R.id.progress_bar);
        this.f45797z = (TextView) this.f45795x.findViewById(C8207R.id.btn_close);
        this.f45754A = (TextView) this.f45795x.findViewById(C8207R.id.tv_progress);
        this.f45755B = this.f45795x.findViewById(C8207R.id.rl_upload);
        this.f45756C = this.f45795x.findViewById(C8207R.id.rl_upload_success);
        this.f45757D = this.f45795x.findViewById(C8207R.id.rl_upload_fail);
        TextView textView = (TextView) this.f45795x.findViewById(C8207R.id.tv_fail_reload);
        this.f45758E = textView;
        textView.setText("上传失败");
        View viewFindViewById3 = findViewById(C8207R.id.export_view);
        this.f45772a = viewFindViewById3;
        this.f45773b = (TextView) viewFindViewById3.findViewById(C8207R.id.tv_export_tip);
        TextView textView2 = (TextView) this.f45772a.findViewById(C8207R.id.tv_export_cancel);
        this.f45774c = textView2;
        textView2.setOnClickListener(new ViewOnClickListenerC13336r0());
    }

    /* renamed from: k7 */
    public static String m51247k7(List<SourceData.ContentInfo> textContent) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < textContent.size(); i11++) {
            SourceData.ContentInfo contentInfo = textContent.get(i11);
            if (contentInfo != null && !C26117w.m106867s(contentInfo.getTextContent())) {
                sb2.append(contentInfo.getTextContent().replaceAll("\n", "<br>"));
                if (i11 < textContent.size() - 1) {
                    sb2.append("<br>");
                }
            }
        }
        return sb2.toString();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: C2 */
    public void mo51271C2() {
        SourceData sourceData = this.f45789r;
        if (sourceData != null && sourceData.getSourceType() == 9 && this.f45762I == 300) {
            C35164d.m139659i(6);
        }
        C41204a.m166582a().m166584c(this.f45788q, 8);
        if (this.f45788q.getForwardMode() != 2) {
            m51292J7(new C13317i());
            return;
        }
        UMImage uMImageM51307O7 = m51307O7();
        uMImageM51307O7.setThumb(uMImageM51307O7);
        this.f45787p.m51879c(this, uMImageM51307O7, this.f45763J);
    }

    /* renamed from: C8 */
    public final void m51273C8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.forward_read_book_band_message);
        customerDialog.m24867L(C8207R.string.forward_read_book_band_message_postive_button, new DialogInterfaceOnClickListenerC13300b0()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: D3 */
    public void mo51274D3() {
        SourceData sourceData = this.f45789r;
        if (sourceData != null && sourceData.getSourceType() == 9 && this.f45762I == 300) {
            C35164d.m139659i(14);
        }
        C41204a.m166582a().m166584c(this.f45788q, 10);
        m51383w6();
    }

    /* renamed from: D6 */
    public final void m51275D6(ForwardHistory history) {
        this.f45778g.m107220N();
        this.f45786o.m61543k(this, AccountManager.m97946E().m97969F(), history);
        m51225X7();
    }

    /* renamed from: D7 */
    public ForwardEmail m51276D7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttNote att_note = attachment.getAtt_note();
        if (att_note == null) {
            return null;
        }
        if (C26117w.m106865q(att_note.getTitle())) {
            forwardEmail.setSubject("学习通分享");
        } else {
            forwardEmail.setSubject(att_note.getTitle());
        }
        if (!C26117w.m106865q(att_note.getShareUrl())) {
            String contentTxt = att_note.getContentTxt();
            if (C26117w.m106865q(contentTxt)) {
                contentTxt = "";
            } else if (contentTxt.length() > 70) {
                contentTxt = contentTxt.substring(0, 70) + C35212b.f133044f;
            }
            forwardEmail.setContent(contentTxt + "\r\n\r\n" + att_note.getShareUrl());
        }
        return forwardEmail;
    }

    /* renamed from: D8 */
    public final void m51277D8(int count) {
        CustomerDialog customerDialogM24867L = new CustomerDialog(this).m24858C(count + "个文件保存失败").m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC13337s());
        customerDialogM24867L.setCancelable(false);
        customerDialogM24867L.show();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: E0 */
    public void mo51278E0() {
        m51292J7(new C13330o0());
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: E2 */
    public void mo51279E2() {
        SourceData sourceData = this.f45789r;
        if (sourceData != null && sourceData.getSourceType() == 9 && this.f45762I == 300) {
            C35164d.m139659i(5);
        }
        C41204a.m166582a().m166584c(this.f45788q, 13);
        if (this.f45788q.getForwardMode() != 2) {
            m51292J7(new C13323l());
            return;
        }
        UMImage uMImageM51307O7 = m51307O7();
        uMImageM51307O7.setThumb(uMImageM51307O7);
        this.f45787p.m51877a(this, uMImageM51307O7, this.f45763J);
    }

    /* renamed from: E6 */
    public final void m51280E6() {
        Attachment attachment;
        AttSubject att_subject;
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams == null || forwardParams.getAttachmentList() == null || this.f45788q.getAttachmentList().isEmpty() || (attachment = this.f45788q.getAttachmentList().get(0)) == null || attachment.getAtt_subject() == null) {
            return;
        }
        if (attachment.getAttachmentType() == 3) {
            m51298L6();
            return;
        }
        if (attachment.getAttachmentType() != 6 || (att_subject = attachment.getAtt_subject()) == null || att_subject.getSettings() == null || att_subject.getSettings().getSourceConfig() == null) {
            return;
        }
        SourceConfig sourceConfig = att_subject.getSettings().getSourceConfig();
        if (sourceConfig.getPageType() == 0) {
            m51288H6(att_subject.getSettings());
        } else if (sourceConfig.getPageType() == 1) {
            m51286G6(att_subject);
        } else if (sourceConfig.getPageType() == 2) {
            m51286G6(att_subject);
        }
    }

    /* renamed from: E7 */
    public ForwardEmail m51281E7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttNotice att_notice = attachment.getAtt_notice();
        if (att_notice != null) {
            if (C26117w.m106865q(att_notice.getTitle())) {
                forwardEmail.setSubject("学习通分享");
            } else {
                forwardEmail.setSubject(att_notice.getTitle());
            }
            if (!C26117w.m106865q(att_notice.getShareUrl())) {
                String content = att_notice.getContent();
                if (C26117w.m106865q(content)) {
                    content = "";
                } else if (content.length() > 200) {
                    content = content.substring(0, 200) + C35212b.f133044f;
                }
                forwardEmail.setContent(content + "\r\n\r\n" + att_notice.getShareUrl());
            }
        }
        return forwardEmail;
    }

    /* renamed from: E8 */
    public final void m51282E8(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.m24869N(getString(C8207R.string.forward_export_confirm), new DialogInterfaceOnClickListenerC13345w());
        customerDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x001b A[SYNTHETIC] */
    /* renamed from: F7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m51284F7() {
        ShareData shareData;
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList != null && attachmentList.size() == 1) {
            ArrayList arrayList = new ArrayList();
            for (Attachment attachment : attachmentList) {
                int attachmentType = attachment.getAttachmentType();
                if (attachmentType == 2) {
                    AttNote att_note = attachment.getAtt_note();
                    if (att_note != null) {
                        shareData = new ShareData();
                        shareData.setDataId(att_note.getCid());
                        shareData.setType(ShareData.TYPE_NOTE);
                        shareData.setSourcePuid(att_note.getCreaterPuid());
                        shareData.setSourceUid(att_note.getCreatorId());
                        shareData.setUrl(m51290I7(attachment));
                        if (shareData != null) {
                            arrayList.add(shareData);
                        }
                    }
                } else if (attachmentType == 8) {
                    AttNotice att_notice = attachment.getAtt_notice();
                    if (att_notice != null) {
                        shareData = new ShareData();
                        shareData.setDataId(att_notice.getIdCode());
                        shareData.setType(ShareData.TYPE_NOTICE);
                        shareData.setSourcePuid(att_notice.getCreaterPuid() + "");
                        shareData.setSourceUid(att_notice.getCreaterId() + "");
                        shareData.setUrl(m51290I7(attachment));
                        if (shareData != null) {
                        }
                    }
                } else if (attachmentType == 7) {
                    AttGroupInfo att_group = attachment.getAtt_group();
                    if (att_group != null) {
                        shareData = new ShareData();
                        shareData.setDataId(att_group.getBbsId());
                        shareData.setType(ShareData.TYPE_GROUP);
                        shareData.setSourceUid(att_group.getCreatorId());
                        shareData.setUrl(m51290I7(attachment));
                        if (shareData != null) {
                        }
                    }
                } else if (attachmentType == 1) {
                    AttTopic att_topic = attachment.getAtt_topic();
                    if (att_topic != null) {
                        shareData = new ShareData();
                        shareData.setDataId(att_topic.getUuid());
                        shareData.setType(ShareData.TYPE_TOPIC);
                        shareData.setSourceUid(att_topic.getCreatorId());
                        shareData.setSourcePuid(att_topic.getCreatorPId());
                        shareData.setUrl(m51290I7(attachment));
                        if (shareData != null) {
                        }
                    }
                } else {
                    if (attachmentType == 3) {
                        AttSubject att_subject = attachment.getAtt_subject();
                        if (att_subject != null) {
                            shareData = new ShareData();
                            if (att_subject.getCategory() == 0) {
                                if (att_subject.getSettings() != null) {
                                    shareData.setDataId(att_subject.getSettings().getAid());
                                }
                            } else if (att_subject.getSettings() != null && att_subject.getSettings().getSourceConfig() != null) {
                                shareData.setDataId(att_subject.getSettings().getSourceConfig().getId());
                                shareData.setDataId2(att_subject.getSettings().getSourceConfig().getChapterId());
                            }
                            shareData.setType(ShareData.TYPE_SUBJECT);
                            shareData.setSourcePuid(att_subject.getSourcePuid());
                            shareData.setUrl(m51290I7(attachment));
                        }
                    } else {
                        shareData = null;
                    }
                    if (shareData != null) {
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return C41243d.m166798a().m107913D(arrayList);
            }
        }
        return null;
    }

    /* renamed from: F8 */
    public final void m51285F8() {
        ViewOnClickListenerC40054a viewOnClickListenerC40054a = new ViewOnClickListenerC40054a(this);
        viewOnClickListenerC40054a.m162796b(new C13339t());
        viewOnClickListenerC40054a.showAtLocation(this.f45777f, 80, 0, 0);
    }

    /* renamed from: G7 */
    public ForwardEmail m51287G7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        Region att_region = attachment.getAtt_region();
        if (att_region == null) {
            return null;
        }
        forwardEmail.setSubject(att_region.getName());
        forwardEmail.setContent(att_region.getAppLogo());
        return forwardEmail;
    }

    /* renamed from: H8 */
    public final void m51289H8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.forward_read_book_forward_message);
        customerDialog.m24878u(C8207R.string.forward_read_book_band_success);
        customerDialog.m24867L(C8207R.string.commen_done, new DialogInterfaceOnClickListenerC13303c0());
        customerDialog.show();
    }

    /* renamed from: I8 */
    public final void m51291I8(SourceConfig sourceConfig) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getString(C8207R.string.forward_successful));
        customerDialog.m24858C("《" + sourceConfig.getMagname() + " " + sourceConfig.getIssue() + "》已进行转发,阅读本联网后您将收到转发的期刊");
        customerDialog.setCancelable(false);
        customerDialog.m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC13297a0());
        customerDialog.show();
    }

    /* renamed from: J7 */
    public void m51292J7(InterfaceC24110v operable) {
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams != null && forwardParams.getSourceType() == 18) {
            m51295K7(operable);
            return;
        }
        String strM51284F7 = m51284F7();
        if (!C26117w.m106867s(strM51284F7)) {
            this.f45780i.setVisibility(0);
            ((InterfaceC13435a) C32535s.m132434f("https://sharewh.chaoxing.com/").m160426g(InterfaceC13435a.class)).m51760e(AccountManager.m97946E().m97969F().getPuid(), strM51284F7, 0).observe(this, new C13302c(operable));
        } else if (operable != null) {
            operable.mo30046a();
        }
    }

    /* renamed from: J8 */
    public final void m51293J8(final List<Group> lists, final Resource resource) {
        C14103d c14103d = new C14103d(this.f45777f, this);
        c14103d.m54186b(new C13296a(lists, resource));
        c14103d.m54187c();
    }

    /* renamed from: K6 */
    public final void m51294K6(final Resource historyFolder) {
        ForwardPictureInfo forwardPictureInfo;
        File fileM51258r8;
        List<ForwardPictureInfo> pictureInfoList = this.f45788q.getSourceData().getPictureInfoList();
        if (pictureInfoList == null || pictureInfoList.isEmpty() || (forwardPictureInfo = pictureInfoList.get(0)) == null) {
            return;
        }
        String localPath = forwardPictureInfo.getLocalPath();
        if (C26117w.m106867s(localPath)) {
            return;
        }
        File file = new File(localPath);
        if (!file.exists() || (fileM51258r8 = m51258r8(file)) == null) {
            return;
        }
        m51341b9(forwardPictureInfo, fileM51258r8, 0);
    }

    /* renamed from: K7 */
    public final void m51295K7(InterfaceC24110v operable) {
        Attachment attachment;
        AttCloudDiskFile att_clouddisk;
        TreeMap treeMap = new TreeMap();
        if (this.f45788q.getAttachmentList() == null || (attachment = this.f45788q.getAttachmentList().get(0)) == null || attachment.getAttachmentType() != 18 || (att_clouddisk = attachment.getAtt_clouddisk()) == null) {
            return;
        }
        treeMap.put("resid", att_clouddisk.getResid());
        treeMap.put("objectId", att_clouddisk.getObjectId());
        ((InterfaceC35306b) C35095f.m139223e(C2987b.m4496q(att_clouddisk.getFid(), att_clouddisk.getIsMirror())).m140461n(C32593a.m132526b()).m140462o(InterfaceC35306b.class)).m140521N(treeMap).observe(this, new C13305d(att_clouddisk, operable));
    }

    /* renamed from: K8 */
    public final void m51296K8(String noteCid, NoteBook mNoteBook) {
        if (mNoteBook == null) {
            return;
        }
        if (mNoteBook.getCategory() != 5) {
            m51343c8(noteCid, mNoteBook);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("确定转发至专题？");
        customerDialog.m24869N(getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC13344v0(noteCid, mNoteBook));
        customerDialog.m24864I(getString(C8207R.string.validate_listview_Cancel), new DialogInterfaceOnClickListenerC13346w0());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: L1 */
    public void mo51297L1() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(9);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139719B();
            } else if (i11 == 3) {
                C35167g.m139749o();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 4);
        m51319S6();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* renamed from: L6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m51298L6() {
        Attachment attachment;
        String chapterDescription;
        RequestBody requestBodyCreate;
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams == null || forwardParams.getAttachmentList() == null || this.f45788q.getAttachmentList().isEmpty() || (attachment = this.f45788q.getAttachmentList().get(0)) == null || attachment.getAttachmentType() != 3 || attachment.getAtt_subject() == null) {
            return;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        AttSubject att_subject = attachment.getAtt_subject();
        SubjectSettings settings = att_subject.getSettings();
        if (settings != null) {
            String otherConfig = settings.getOtherConfig();
            if (C26117w.m106867s(otherConfig)) {
                chapterDescription = "";
            } else {
                try {
                    chapterDescription = new JSONObject(otherConfig).optString("author");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        if (C26117w.m106867s(chapterDescription)) {
            chapterDescription = att_subject.getChapterDescription();
        }
        String aid = att_subject.getAid();
        String subjectTitle = att_subject.getSubjectTitle();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!C26117w.m106867s(aid)) {
                aid = aid.replace("mooc_", "");
            }
            jSONObject.put(C21760v1.f80264f, aid);
            jSONObject.put("author", chapterDescription);
            jSONObject.put("title", subjectTitle);
            jSONObject.put("uid", uid);
            jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
            requestBodyCreate = RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), jSONObject.toString());
        } catch (JSONException e12) {
            e12.printStackTrace();
            requestBodyCreate = null;
        }
        if (requestBodyCreate == null) {
            return;
        }
        ((InterfaceC13435a) C32535s.m132429a().m135166a(new C13448l()).m135168c(InterfaceC13435a.f46159a).m160426g(InterfaceC13435a.class)).m51759d(requestBodyCreate).observe(this, new C13306d0());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x001a A[SYNTHETIC] */
    /* renamed from: L7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m51299L7() {
        DunData dunData;
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList != null && attachmentList.size() == 1) {
            ArrayList arrayList = new ArrayList();
            for (Attachment attachment : attachmentList) {
                int attachmentType = attachment.getAttachmentType();
                if (attachmentType == 2) {
                    AttNote att_note = attachment.getAtt_note();
                    if (att_note != null) {
                        dunData = new DunData();
                        dunData.setCid(att_note.getCid());
                        dunData.setType(DunData.TYPE_NOTE);
                        if (dunData == null) {
                            arrayList.add(dunData);
                        }
                    }
                } else {
                    if (attachmentType == 10) {
                        AttNoteBook att_notebook = attachment.getAtt_notebook();
                        if (att_notebook != null) {
                            dunData = new DunData();
                            dunData.setCid(att_notebook.getCid());
                            dunData.setType(DunData.TYPE_NOTEBOOK);
                        }
                    } else {
                        dunData = null;
                    }
                    if (dunData == null) {
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return C41243d.m166798a().m107913D(arrayList);
            }
        }
        return null;
    }

    /* renamed from: M6 */
    public final void m51301M6() {
        C10365p.m39541a(this, new C13325m());
    }

    /* renamed from: M7 */
    public final String m51302M7(long timeMillis) {
        return C26104j.m106658d(timeMillis + "t&jrCPNpJgrFkmjE");
    }

    /* renamed from: N6 */
    public final void m51303N6(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        this.f45786o.m61533a(this, chooseFolder, rootFolder);
        if (this.f45788q.getSourceType() == 9 && this.f45788q.getSourceData() != null && this.f45788q.getSourceData().getPictureInfoList() != null && this.f45788q.getSourceData().getPictureInfoList().size() > 0) {
            m51373s8(chooseFolder, rootFolder, 0);
            this.f45794w.setVisibility(0);
            return;
        }
        if (this.f45788q.getForwardMode() == 2) {
            C10400s.m39658n(this).m39687z(this, Uri.fromFile(m51258r8(new File(this.f45788q.getSourceData().getPictureInfoList().get(0).getLocalPath()))), chooseFolder, rootFolder, new C13327n());
            return;
        }
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList.size() > 1) {
            C10400s.m39658n(this).m39667e(this, attachmentList, this.f45789r, chooseFolder, rootFolder, new C13329o());
            return;
        }
        Resource resourceM51644N = this.f45783l.m51644N(this.f45788q);
        if (resourceM51644N != null) {
            C10412t.m39772a(this).m39774c(this, resourceM51644N, chooseFolder, new C13333q(), 2);
        } else {
            C10400s.m39658n(this).m39680s(this, this.f45788q.getAttachmentList().get(0), chooseFolder, rootFolder, new C13331p());
        }
    }

    /* renamed from: N7 */
    public ForwardEmail m51304N7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttTopic att_topic = attachment.getAtt_topic();
        if (att_topic == null) {
            return null;
        }
        if (C26117w.m106865q(att_topic.getTitle())) {
            forwardEmail.setSubject("学习通分享");
        } else {
            forwardEmail.setSubject(att_topic.getTitle());
        }
        if (!C26117w.m106865q(att_topic.getShareUrl())) {
            String content = att_topic.getContent();
            if (C26117w.m106865q(content)) {
                content = "";
            } else if (content.length() > 70) {
                content = content.substring(0, 70) + C35212b.f133044f;
            }
            forwardEmail.setContent(content + "\r\n\r\n" + att_topic.getShareUrl());
        }
        return forwardEmail;
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: O0 */
    public void mo51306O0() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(3);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139757w();
            } else if (i11 == 3) {
                C35167g.m139744j();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 3);
        Intent intent = new Intent(this, (Class<?>) SelectChatFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(C10355f0.m39508u(this.f45788q.getAttachmentList()));
        bundle.putParcelableArrayList("attachmentList", arrayList);
        List<ForwardPictureInfo> pictureInfoList = this.f45789r.getPictureInfoList();
        if (pictureInfoList != null && !pictureInfoList.isEmpty()) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(pictureInfoList));
        }
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putParcelableArrayList("textContent", new ArrayList<>(textContent));
        }
        bundle.putBoolean("choiceModel", false);
        bundle.putInt("maxcount", 10);
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 65303);
    }

    /* renamed from: O7 */
    public final UMImage m51307O7() {
        List<ForwardPictureInfo> pictureInfoList;
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams != null && forwardParams.getForwardMode() == 2 && (pictureInfoList = this.f45789r.getPictureInfoList()) != null && !pictureInfoList.isEmpty()) {
            String localPath = pictureInfoList.get(0).getLocalPath();
            File file = new File(localPath);
            if (!C26117w.m106865q(localPath) && file.exists()) {
                return new UMImage(this, file);
            }
        }
        return null;
    }

    /* renamed from: P6 */
    public final void m51308P6() {
        Intent intent = new Intent(this, (Class<?>) ForwardCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(f45700A1, this.f45789r);
        bundle.putParcelable("forwardParams", this.f45788q);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65305);
    }

    /* renamed from: P7 */
    public final UMWeb m51309P7(WXShareBean shareBean) {
        if (shareBean == null || C26117w.m106865q(shareBean.getWithTargetUrl())) {
            return null;
        }
        UMWeb uMWeb = new UMWeb(ForwardHeader.m51624P(shareBean.getWithTargetUrl(), shareBean.getAttachmentType()));
        if (!C26117w.m106867s(shareBean.getTitleText())) {
            uMWeb.setTitle(shareBean.getTitleText());
        }
        if (C26117w.m106867s(shareBean.getWithText())) {
            uMWeb.setDescription(" ");
        } else {
            uMWeb.setDescription(shareBean.getWithText());
        }
        if (shareBean.getWithMedia() == null) {
            int i11 = C8207R.drawable.ic_share_logo;
            if (i11 != 0) {
                uMWeb.setThumb(new UMImage(this, i11));
            }
        } else {
            if (shareBean.getWithMedia().toLowerCase().startsWith("http")) {
                uMWeb.setThumb(new UMImage(this, shareBean.getWithMedia()));
                return uMWeb;
            }
            int iM51253o7 = m51253o7(this, shareBean.getWithMedia());
            if (iM51253o7 == 0) {
                iM51253o7 = C8207R.drawable.ic_share_logo;
            }
            if (iM51253o7 != 0) {
                uMWeb.setThumb(new UMImage(this, iM51253o7));
                return uMWeb;
            }
        }
        return uMWeb;
    }

    /* renamed from: Q7 */
    public final UMWeb m51312Q7(WXShareBean shareBean, Bitmap bitmap) {
        if (shareBean == null || C26117w.m106865q(shareBean.getWithTargetUrl())) {
            return null;
        }
        UMWeb uMWeb = new UMWeb(ForwardHeader.m51624P(shareBean.getWithTargetUrl(), shareBean.getAttachmentType()));
        if (!C26117w.m106867s(shareBean.getTitleText())) {
            uMWeb.setTitle(shareBean.getTitleText());
        }
        if (C26117w.m106867s(shareBean.getWithText())) {
            uMWeb.setDescription(" ");
        } else {
            uMWeb.setDescription(shareBean.getWithText());
        }
        if (shareBean.getWithMedia() == null) {
            int i11 = C8207R.drawable.ic_share_logo;
            if (i11 != 0) {
                uMWeb.setThumb(new UMImage(this, i11));
            }
        } else {
            if (shareBean.getWithMedia().toLowerCase().startsWith("http")) {
                if (bitmap != null) {
                    uMWeb.setThumb(new UMImage(this, bitmap));
                    return uMWeb;
                }
                uMWeb.setThumb(new UMImage(this, shareBean.getWithMedia()));
                return uMWeb;
            }
            int iM51253o7 = m51253o7(this, shareBean.getWithMedia());
            if (iM51253o7 == 0) {
                iM51253o7 = C8207R.drawable.ic_share_logo;
            }
            if (iM51253o7 != 0) {
                uMWeb.setThumb(new UMImage(this, iM51253o7));
                return uMWeb;
            }
        }
        return uMWeb;
    }

    /* renamed from: Q8 */
    public final void m51313Q8(ForwardHistory history) {
        this.f45778g.m107220N();
        if (history.getTopSign() == 0) {
            history.setTopSign(1);
        } else {
            history.setTopSign(0);
        }
        history.setUpdateTime(System.currentTimeMillis());
        this.f45786o.m61553u(this, history);
        m51225X7();
    }

    /* renamed from: R6 */
    public final void m51316R6(List<Group> selectedGroups, CourseGroupClassItem courseTag) {
        if (selectedGroups == null || selectedGroups.isEmpty()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(selectedGroups);
        Intent intent = new Intent(this, (Class<?>) CreateTopicActivityNew.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("forwardParams", this.f45788q);
        bundle.putParcelableArrayList("selectedGroups", arrayList);
        if (this.f45789r.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45789r.getPictureInfoList()));
        }
        bundle.putInt("from", C10883e.f36861j);
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putString(CreateTopicActivityNew.f51321l1, m51247k7(textContent));
        }
        if (courseTag != null) {
            bundle.putParcelable("courseGroupClassInfo", courseTag);
        }
        intent.putExtra("args", bundle);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65301);
    }

    /* renamed from: R7 */
    public final ForwardEmail m51317R7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttWebPage att_web = attachment.getAtt_web();
        if (att_web == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        forwardEmail.setContent(att_web.getTitle() + "\r\n\r\n" + att_web.getUrl());
        return forwardEmail;
    }

    /* renamed from: R8 */
    public final void m51318R8() {
        Attachment attachment;
        AttSubject att_subject;
        String str;
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams == null || forwardParams.getAttachmentList() == null || this.f45788q.getAttachmentList().isEmpty() || (attachment = this.f45788q.getAttachmentList().get(0)) == null || attachment.getAtt_subject() == null) {
            return;
        }
        if (attachment.getAttachmentType() == 3) {
            m51273C8();
            return;
        }
        if (attachment.getAttachmentType() != 6 || (att_subject = attachment.getAtt_subject()) == null || att_subject.getSettings() == null || att_subject.getSettings().getSourceConfig() == null) {
            return;
        }
        SubjectSettings settings = att_subject.getSettings();
        SourceConfig sourceConfig = settings.getSourceConfig();
        if (sourceConfig.getPageType() == 0) {
            str = String.format("https://lib.chaoxingbook.com/chaoxingstudy/index?magazine_share=true&magazine_id=%s#/scan-device-bind", sourceConfig.getAidEncKey());
        } else if (sourceConfig.getPageType() == 1 || sourceConfig.getPageType() == 2) {
            try {
                str = String.format("https://lib.chaoxingbook.com/chaoxingstudy/index?magazine_share=true&magazine_id=%s&issue_name=%s&year=%s#/scan-device-bind", sourceConfig.getAidEncKey(), URLEncoder.encode(settings.getSourceConfig().getIssue(), "utf-8"), sourceConfig.getYear());
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        } else {
            str = "";
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f45749v1);
    }

    /* renamed from: S6 */
    public final void m51319S6() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(C10355f0.m39508u(this.f45788q.getAttachmentList()));
        bundle.putParcelableArrayList("attachmentList", arrayList);
        if (this.f45789r.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45789r.getPictureInfoList()));
        }
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putString(CreateTopicActivityNew.f51321l1, m51247k7(textContent));
        }
        intent.putExtras(bundle);
        intent.putExtra("sourceType", 1000);
        startActivityForResult(intent, 65321);
    }

    /* renamed from: S7 */
    public ForwardEmail m51320S7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject == null) {
            return null;
        }
        if (att_subject.getCategory() == 0) {
            forwardEmail.setSubject(att_subject.getSubjectTitle());
            forwardEmail.setContent(att_subject.getSubjectDescription() + "\r\n\r\n" + att_subject.getSubjectLink());
            return forwardEmail;
        }
        if (att_subject.getCategory() == 1) {
            forwardEmail.setSubject(att_subject.getChapterTitle());
            forwardEmail.setContent(att_subject.getChapterDescription() + "\r\n\r\n" + att_subject.getChapterLink());
        }
        return forwardEmail;
    }

    /* renamed from: S8 */
    public final void m51321S8(List<Attachment> attachmentList) {
        if (attachmentList == null || attachmentList.isEmpty()) {
            return;
        }
        for (Attachment attachment : attachmentList) {
            if (attachment != null) {
                attachment.setCid(UUID.randomUUID().toString());
            }
        }
    }

    /* renamed from: T6 */
    public final void m51322T6() {
        Attachment attachment;
        ForwardEmail forwardEmailM51366p7;
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList == null || attachmentList.size() != 1 || (attachment = attachmentList.get(0)) == null || (forwardEmailM51366p7 = m51366p7(attachment)) == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("text/html");
        intent.putExtra("android.intent.extra.EMAIL", forwardEmailM51366p7.getAddressRecievers());
        intent.putExtra("android.intent.extra.SUBJECT", forwardEmailM51366p7.getSubject());
        intent.putExtra("android.intent.extra.TEXT", forwardEmailM51366p7.getContent());
        try {
            Intent intentCreateChooser = Intent.createChooser(intent, "请选择邮件分享");
            intentCreateChooser.addFlags(268435456);
            startActivityForResult(intentCreateChooser, 65315);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T7 */
    public final void m51323T7() {
        C13440d c13440d = new C13440d();
        this.f45771R = c13440d;
        c13440d.m51783e(new C13352z0());
    }

    /* renamed from: T8 */
    public final void m51324T8() {
        this.f45783l.m51655b0(this.f45782k, this.f45788q);
        this.f45783l.m51658d0(this.f45782k, this.f45788q);
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: U0 */
    public void mo51325U0() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(1);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139720C();
            } else if (i11 == 3) {
                C35167g.m139750p();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 1);
        m51386x8();
    }

    /* renamed from: U6 */
    public final void m51327U6(final ConversationInfo conversationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C10355f0.m39508u(this.f45788q.getAttachmentList()));
        List<ChatMessageBody> listM51391z6 = m51391z6(this.f45789r.getPictureInfoList());
        if (arrayList.isEmpty() && (listM51391z6 == null || listM51391z6.isEmpty())) {
            return;
        }
        C8739k2 c8739k2 = new C8739k2(this);
        c8739k2.m33510p(conversationInfo);
        C13315h c13315h = new C13315h(conversationInfo);
        if (arrayList.isEmpty()) {
            c8739k2.m33507m(listM51391z6, c13315h);
        } else {
            c8739k2.m33503i(arrayList, c13315h);
        }
        if (conversationInfo != null) {
            this.f45786o.m61537e(this, conversationInfo);
        }
    }

    /* renamed from: U7 */
    public final void m51328U7() {
        ArrayList<ForwardOption> arrayList = new ArrayList();
        ForwardOption forwardOption = new ForwardOption("ic_forward_note", "ic_forward_note_unavailable", f45713T);
        arrayList.add(forwardOption);
        ForwardOption forwardOption2 = new ForwardOption("ic_forward_group", "ic_forward_group", f45715V);
        arrayList.add(forwardOption2);
        ForwardOption forwardOption3 = new ForwardOption("ic_forward_message", "ic_forward_message", f45717W);
        arrayList.add(forwardOption3);
        if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() != 1) {
            arrayList.add(new ForwardOption("icon_forward_mail", "icon_forward_mail", f45722Y0));
        }
        arrayList.add(new ForwardOption("ic_forward_course", "ic_forward_course", f45729c0));
        arrayList.add(new ForwardOption("ic_forward_shufang", "ic_forward_shufang", f45719X));
        arrayList.add(new ForwardOption("ic_forward_notice", "ic_forward_notice", f45721Y));
        arrayList.add(new ForwardOption("ic_forward_weixin", "ic_forward_weixin_unavailable", f45723Z));
        arrayList.add(new ForwardOption("ic_forward_wx_friends", "ic_forward_wx_friends_unavailable", f45725a0));
        arrayList.add(new ForwardOption("ic_forward_qrcode", "ic_forward_qrcode", f45720X0));
        arrayList.add(new ForwardOption("ic_forward_copy_link", "ic_forward_copy_link", f45702C0));
        arrayList.add(new ForwardOption("ic_forward_email", "ic_forward_email", f45711P0));
        arrayList.add(new ForwardOption("ic_forward_qq", "ic_forward_qq_unavailable", f45716V0));
        arrayList.add(new ForwardOption("ic_forward_contribute", "ic_forward_contribute", f45718W0));
        arrayList.add(new ForwardOption("ic_forward_contacts", "ic_forward_contacts", f45727b0));
        arrayList.add(new ForwardOption("icon_forward_read_book", "icon_forward_read_book", f45724Z0));
        ForwardOption forwardOption4 = new ForwardOption("icon_forward_cloud_disk", "icon_forward_cloud_disk_unavailable", f45726a1);
        arrayList.add(forwardOption4);
        arrayList.add(new ForwardOption("icon_forward_export_pdf", "icon_forward_export_pdf", f45730c1));
        arrayList.add(new ForwardOption("icon_forward_export_word", "icon_forward_export_word", f45728b1));
        arrayList.add(new ForwardOption("icon_forward_schedule", "icon_forward_schedule", f45731d1));
        List<ForwardOption> listM51340Z7 = m51340Z7();
        if (listM51340Z7 == null || listM51340Z7.isEmpty() || arrayList.size() != listM51340Z7.size()) {
            this.f45782k.clear();
            this.f45782k.addAll(arrayList);
            break loop0;
        }
        loop0: for (ForwardOption forwardOption5 : arrayList) {
            for (ForwardOption forwardOption6 : listM51340Z7) {
                if (!C26117w.m106852d(forwardOption5.getIcon(), forwardOption6.getIcon()) || !C26117w.m106852d(forwardOption5.getDisabledIcon(), forwardOption6.getDisabledIcon()) || !C26117w.m106852d(forwardOption5.getOption(), forwardOption6.getOption())) {
                }
            }
            this.f45782k.clear();
            this.f45782k.addAll(arrayList);
        }
        this.f45782k.clear();
        this.f45782k.addAll(listM51340Z7);
        this.f45781j.clear();
        this.f45781j.add(forwardOption);
        this.f45781j.add(forwardOption2);
        this.f45781j.add(forwardOption3);
        this.f45781j.add(forwardOption4);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(this.f45781j);
        for (ForwardOption forwardOption7 : this.f45782k) {
            Iterator<ForwardOption> it = this.f45781j.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (C26117w.m106852d(forwardOption7.getOption(), it.next().getOption())) {
                        break;
                    }
                } else {
                    arrayList2.add(forwardOption7);
                    break;
                }
            }
        }
        this.f45782k.clear();
        this.f45782k.addAll(arrayList2);
        arrayList2.clear();
    }

    /* renamed from: V6 */
    public final void m51330V6(final ConversationInfo conversationInfo, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        if (conversationInfo != null) {
            arrayList.add(conversationInfo);
        }
        m51334W6(arrayList, content, listPic);
    }

    /* renamed from: V7 */
    public final void m51331V7() {
        f45713T = getString(C8207R.string.forward_note);
        f45715V = getString(C8207R.string.forward_groups);
        f45717W = getString(C8207R.string.forward_messages);
        f45719X = getString(C8207R.string.forward_collections);
        f45721Y = getString(C8207R.string.forward_notice);
        f45723Z = getString(C8207R.string.forward_wechat);
        f45725a0 = getString(C8207R.string.forward_wechatmemounts);
        f45727b0 = getString(C8207R.string.forward_contacts);
        f45729c0 = getString(C8207R.string.forward_course);
        f45702C0 = getString(C8207R.string.forward_copyurl);
        f45711P0 = getString(C8207R.string.forward_email);
        f45716V0 = getString(C8207R.string.forward_qq);
        f45718W0 = getString(C8207R.string.forward_contribute);
        f45714U = getString(C8207R.string.forward_dynamic);
        f45722Y0 = getString(C8207R.string.forward_mail);
        f45720X0 = getString(C8207R.string.forward_qrcode);
        f45724Z0 = getString(C8207R.string.forward_read_book);
        f45726a1 = getString(C8207R.string.cloud_disk);
        f45728b1 = getString(C8207R.string.forward_export_word);
        f45730c1 = getString(C8207R.string.forward_export_pdf);
        f45731d1 = getString(C8207R.string.forward_todo);
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: W1 */
    public void mo51333W1() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(11);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139760z();
            } else if (i11 == 3) {
                C35167g.m139747m();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 15);
        Intent intent = new Intent(this, (Class<?>) ContactsFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        bundle.putInt(C10883e.f36845b, C10883e.f36861j);
        bundle.putInt("AddGroupNewMember2Activity", 11);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(C10355f0.m39508u(this.f45788q.getAttachmentList()));
        bundle.putParcelableArrayList("attachmentList", arrayList);
        if (this.f45789r.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45789r.getPictureInfoList()));
        }
        if (this.f45789r.getVideoInfoList() != null) {
            bundle.putParcelableArrayList("videoList", new ArrayList<>(this.f45789r.getVideoInfoList()));
        }
        if (this.f45789r.getTextContent() != null) {
            bundle.putParcelableArrayList("textContent", new ArrayList<>(this.f45789r.getTextContent()));
        }
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 65312);
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: Z3 */
    public void mo51338Z3() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(8);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139759y();
            } else if (i11 == 3) {
                C35167g.m139746l();
            }
        }
        Intent intent = new Intent(this, (Class<?>) ForwardOptionSortActivity.class);
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f45782k);
        bundle.putParcelableArrayList("forwardOptionList", arrayList);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65313);
    }

    /* renamed from: Z6 */
    public final void m51339Z6(List<NoteBook> selectedNotebooks) {
        if (selectedNotebooks == null || selectedNotebooks.isEmpty()) {
            return;
        }
        new ArrayList().addAll(selectedNotebooks);
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList != null && attachmentList.size() == 1 && selectedNotebooks.size() == 1) {
            NoteBook noteBook = selectedNotebooks.get(0);
            Attachment attachment = attachmentList.get(0);
            if (attachment != null && attachment.getAttachmentType() == 2 && attachment.getAtt_note() != null && C26117w.m106852d(attachment.getAtt_note().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                m51296K8(attachment.getAtt_note().getCid(), noteBook);
                return;
            }
        }
        Intent intent = new Intent(this, (Class<?>) CreateNoteActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        ArrayList<Attachment> arrayListM39508u = C10355f0.m39508u(this.f45788q.getAttachmentList());
        if (this.f45788q.getAttachmentList() != null) {
            bundle.putParcelableArrayList("listAttachment", new ArrayList<>(arrayListM39508u));
        }
        if (this.f45789r.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45789r.getPictureInfoList()));
        }
        NoteBook noteBook2 = selectedNotebooks.get(0);
        if (C26117w.m106852d(noteBook2.getCid(), "-1") || C26117w.m106867s(noteBook2.getCid())) {
            noteBook2 = null;
        }
        if (C18586d.m73064c(this)) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        if (noteBook2 == null || noteBook2.getParent() == null || noteBook2.getParent().getCategory() != 5) {
            bundle.putParcelable("noteBook", noteBook2);
        } else {
            intent.putExtra(CommonHtmlEditorFragment.f25067A3, noteBook2);
            intent.putExtra(CommonHtmlEditorFragment.f25159z3, noteBook2.getParent());
        }
        bundle.putBoolean("isSaveDraft", true);
        bundle.putBoolean("useNewEditor", true);
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putString("content", m51247k7(textContent));
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 65302);
    }

    /* renamed from: Z7 */
    public final List<ForwardOption> m51340Z7() {
        String string = getSharedPreferences(AccountManager.m97946E().m97969F().getUid() + "_" + f45708H1, 0).getString(f45709I1, null);
        if (!C26117w.m106865q(string)) {
            try {
                return (List) C41243d.m166798a().m107936s(string, new C13304c1().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: c7 */
    public final void m51342c7() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(C10355f0.m39508u(this.f45788q.getAttachmentList()));
        bundle.putParcelableArrayList("attachmentList", arrayList);
        if (this.f45789r.getPictureInfoList() != null) {
            bundle.putParcelableArrayList("pictureList", new ArrayList<>(this.f45789r.getPictureInfoList()));
        }
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            bundle.putString(CreateTopicActivityNew.f51321l1, m51247k7(textContent));
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 65304);
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: d4 */
    public void mo51344d4() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(4);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139722E();
            } else if (i11 == 3) {
                C35167g.m139752r();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 17);
        m51301M6();
    }

    /* renamed from: e7 */
    public final void m51346e7() {
        m51292J7(new C13309e0());
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: g1 */
    public void mo51350g1() {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        m51336Y6();
    }

    /* renamed from: g7 */
    public final String m51351g7(Map<String, String> body, String appKey) throws NoSuchAlgorithmException {
        StringBuilder sb2 = new StringBuilder();
        for (String str : body.keySet()) {
            sb2.append(str);
            sb2.append("#");
            sb2.append(body.get(str));
            sb2.append("#");
        }
        sb2.append(appKey);
        String strM137169c = C33964j.m137169c(sb2.toString());
        return strM137169c != null ? strM137169c.toUpperCase() : strM137169c;
    }

    /* renamed from: g8 */
    public final void m51352g8(String type) {
        C18593k.m73112i(this, this.f45788q.getSourceData().getChatAttachment().getAtt_note().getCid(), type, "1", new C13341u(type));
    }

    /* renamed from: h7 */
    public final ForwardEmail m51353h7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AppDownLoadObj att_appdownload = attachment.getAtt_appdownload();
        if (att_appdownload == null) {
            return null;
        }
        forwardEmail.setSubject(att_appdownload.getAppTitle());
        forwardEmail.setContent(att_appdownload.getDescription() + "\r\n\r\n" + att_appdownload.getDownloadUrl());
        return forwardEmail;
    }

    /* renamed from: h8 */
    public final void m51354h8(Object obj, List<ConversationInfo> list_selected) {
        if (obj == null || list_selected == null) {
            return;
        }
        if (obj.equals(1)) {
            C15932u c15932u = new C15932u();
            for (ConversationInfo conversationInfo : list_selected) {
                if (conversationInfo != null) {
                    if (conversationInfo.getType() == 11) {
                        conversationInfo.setTitle(conversationInfo.getTitle() + "(" + (TextUtils.isEmpty(conversationInfo.getContent()) ? "默认班级" : conversationInfo.getContent().toString()) + ")");
                    }
                    c15932u.m61537e(this, conversationInfo);
                }
            }
            C6518a.m23606k(this, getString(C8207R.string.forward_successful)).m23623s();
        } else if (obj.equals(2)) {
            C6518a.m23606k(this, getString(C8207R.string.forward_failed)).m23623s();
        } else if (obj.equals(6)) {
            C6518a.m23606k(this, "该群聊已禁言").m23623s();
        } else if (obj.equals(7)) {
            C6518a.m23606k(this, "不能跟自己聊天").m23623s();
        } else if (obj.equals(8) && !this.f45767N) {
            ConversationInfo conversationInfo2 = list_selected.get(0);
            if (conversationInfo2 != null) {
                this.f45786o.m61552t(this, conversationInfo2);
            }
            C6518a.m23606k(this, "你已退出该群聊或该群聊已解散").m23623s();
        }
        setResult(-1);
        finish();
    }

    /* renamed from: i7 */
    public final ForwardEmail m51355i7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttClassQRCodeInfo att_class_qrcode_info = attachment.getAtt_class_qrcode_info();
        if (att_class_qrcode_info == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        forwardEmail.setContent(att_class_qrcode_info.getCourseName() + "\r\n\r\n" + att_class_qrcode_info.getUrl());
        return forwardEmail;
    }

    /* renamed from: i8 */
    public final void m51356i8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("https://lib.chaoxingbook.com/wechat-signup/cxstudy-landpage.html?callback_for_spec_share=1");
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65322);
    }

    /* renamed from: j7 */
    public final ForwardEmail m51358j7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        if (att_clouddisk == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        forwardEmail.setContent(att_clouddisk.getName() + "\r\n\r\n" + ("http://cloud.ananas.chaoxing.com/view/fileview?objectid=" + att_clouddisk.getFileId()));
        return forwardEmail;
    }

    /* renamed from: k8 */
    public final void m51360k8(ConversationInfo conversationInfo) {
        this.f45793v = conversationInfo;
        ArrayList<ConversationInfo> arrayList = new ArrayList<>();
        arrayList.add(conversationInfo);
        m51361l8(arrayList);
    }

    /* renamed from: m7 */
    public ForwardEmail m51362m7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttCourse att_course = attachment.getAtt_course();
        if (att_course == null) {
            return null;
        }
        forwardEmail.setSubject(att_course.getCourseName());
        forwardEmail.setContent(att_course.getKnowledgeLabel() + "\r\n\r\n" + att_course.getKnowledgeUrl());
        return forwardEmail;
    }

    /* renamed from: m8 */
    public final void m51363m8(final ConversationInfo conversationInfo) {
        this.f45793v = conversationInfo;
        Intent intent = new Intent(this, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", getString(C8207R.string.comment_send_to) + conversationInfo.getTitle());
        ArrayList<Attachment> arrayListM39508u = C10355f0.m39508u(this.f45788q.getAttachmentList());
        if (arrayListM39508u != null && !arrayListM39508u.isEmpty()) {
            intent.putParcelableArrayListExtra("attachment", new ArrayList<>(arrayListM39508u));
        }
        intent.putExtra("conversationInfo", conversationInfo);
        List<ForwardPictureInfo> pictureInfoList = this.f45789r.getPictureInfoList();
        if (pictureInfoList != null && !pictureInfoList.isEmpty()) {
            intent.putParcelableArrayListExtra("pictureList", new ArrayList<>(pictureInfoList));
        }
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        if (textContent != null && !textContent.isEmpty()) {
            intent.putParcelableArrayListExtra("textContent", new ArrayList<>(textContent));
        }
        startActivityForResult(intent, f45750w1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f45795x.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            this.f45795x.setVisibility(8);
            C10808c.m41099q().m41110n();
        }
    }

    /* renamed from: p8 */
    public void m51367p8(int position) {
        this.f45768O.remove(String.valueOf(position));
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: q3 */
    public void mo51368q3() {
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList != null) {
            attachmentList.isEmpty();
        }
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: r0 */
    public void mo51369r0() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(13);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139718A();
            } else if (i11 == 3) {
                C35167g.m139748n();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 5);
        m51308P6();
    }

    /* renamed from: r7 */
    public final ForwardParams m51370r7(Bundle args) {
        int i11 = args.getInt(f45753z1);
        SourceData sourceData = (SourceData) args.getParcelable(f45700A1);
        ArrayList parcelableArrayList = args.getParcelableArrayList("attachments");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList();
        }
        Attachment attachmentM51862w = null;
        if (sourceData == null) {
            return null;
        }
        if (sourceData.getPictureInfoList() == null) {
            sourceData.setPictureInfoList(new ArrayList());
        }
        ForwardParams forwardParams = new ForwardParams();
        forwardParams.setSourceType(sourceData.getSourceType());
        forwardParams.setForwardMode(i11);
        forwardParams.setSourceData(sourceData);
        forwardParams.setAttachmentList(parcelableArrayList);
        int sourceType = forwardParams.getSourceType();
        this.f45764K = forwardParams.getForwardMode();
        SourceData sourceData2 = forwardParams.getSourceData();
        ArrayList arrayList = new ArrayList();
        int i12 = this.f45764K;
        if (i12 == 1 || i12 == 3) {
            arrayList.addAll(parcelableArrayList);
            forwardParams.setAttachmentList(arrayList);
            return forwardParams;
        }
        if (i12 == 2 || i12 == 4) {
            forwardParams.setSourceData(sourceData);
            forwardParams.setAttachmentList(arrayList);
            return forwardParams;
        }
        if (i12 == 5) {
            forwardParams.setSourceData(sourceData);
            return forwardParams;
        }
        if (C33960f.m137141q(parcelableArrayList)) {
            arrayList.addAll(parcelableArrayList);
            forwardParams.setAttachmentList(arrayList);
            return forwardParams;
        }
        if (sourceType == 1) {
            attachmentM51862w = C13449m.m51853n(sourceData2.getTopic());
        } else if (sourceType == 7) {
            attachmentM51862w = C13449m.m51852m(sourceData2.getGroup());
        } else if (sourceType == 2) {
            if (sourceData2.getNoteInfo() == null && sourceData2.getChatAttachment() != null) {
                attachmentM51862w = sourceData2.getChatAttachment();
            } else if (sourceData2.getNoteInfo() != null) {
                if (sourceData2.getUser() == null) {
                    AccountManager.m97946E().m97969F();
                }
                attachmentM51862w = C13449m.m51839b(this, sourceData2.getNoteInfo());
            }
        } else if (sourceType == 10) {
            attachmentM51862w = C13449m.m51855p(sourceData2.getNoteBook());
        } else if (sourceType == 3 || sourceType == 4 || sourceType == 6 || sourceType == 5) {
            attachmentM51862w = C13449m.m51862w(sourceData2.getSubjectJson(), sourceType);
        } else if (sourceType == 17) {
            attachmentM51862w = C13449m.m51862w(sourceData2.getCourseJson(), sourceType);
        } else if (sourceType == 16) {
            attachmentM51862w = C13449m.m51862w(sourceData2.getSubjectJson(), sourceType);
        } else if (sourceType == 8) {
            attachmentM51862w = C13449m.m51856q(sourceData2.getNoticeInfo());
        } else if (sourceType == 9) {
            attachmentM51862w = sourceData2.getChatAttachment();
        } else if (sourceType == 11) {
            Account user = sourceData2.getUser();
            if (user == null) {
                user = AccountManager.m97946E().m97969F();
            }
            attachmentM51862w = C13449m.m51860u(sourceData2.getResource(), user);
        } else if (sourceType == 18) {
            attachmentM51862w = C13449m.m51851l(sourceData2.getCloudDiskFile());
            if (attachmentM51862w.getAtt_clouddisk() != null) {
                attachmentM51862w.getAtt_clouddisk().setForbidDownload(0);
            }
        } else if (sourceType == 20) {
            attachmentM51862w = C13449m.m51849j(sourceData2.getUserForwordInfo());
        } else if (sourceType == 21) {
            attachmentM51862w = C13449m.m51858s(sourceData2.getCourseInfoBean());
        } else if (sourceType == 23) {
            attachmentM51862w = C13449m.m51844e(sourceData2.getAttChatGroup());
        } else if (sourceType == 22) {
            attachmentM51862w = C13449m.m51847h(sourceData2.getAttStudyRoom());
        } else if (sourceType == 24) {
            attachmentM51862w = C13449m.m51843d(sourceData2.getAppDownLoadObj());
        } else if (sourceType == 25) {
            attachmentM51862w = C13449m.m51848i(sourceData2.getAttWebPage());
        } else if (sourceType == 27) {
            attachmentM51862w = C13449m.m51841c(sourceData2.getReminder());
        } else if (sourceType == 37) {
            Account user2 = sourceData2.getUser();
            if (user2 == null) {
                user2 = AccountManager.m97946E().m97969F();
            }
            attachmentM51862w = C13449m.m51861v(user2, sourceData2.getResource());
        } else if (sourceType == 38) {
            attachmentM51862w = C13449m.m51813C(sourceData2.getCloudDiskFile());
        } else if (sourceType == 40) {
            attachmentM51862w = C13449m.m51846g(sourceData2.getAttCourseCloneInfo());
        } else if (sourceType == 41) {
            attachmentM51862w = C13449m.m51815E(sourceData2.getSubjectJson());
        } else if (sourceType == 43) {
            attachmentM51862w = sourceData2.getChatAttachment();
        } else if (sourceType == 44) {
            attachmentM51862w = C13449m.m51845f(sourceData2.getAttClassQRCodeInfo());
        } else if (sourceType == 45) {
            attachmentM51862w = sourceData2.getChatAttachment();
        } else if (sourceType == 47) {
            attachmentM51862w = C13449m.m51854o(sourceData2.getTopicFolder(), sourceData2.getGroup());
        } else if (sourceType == 52) {
            attachmentM51862w = C13449m.m51857r(sourceData2.getFolders());
        } else {
            if (sourceType != 48) {
                return null;
            }
            attachmentM51862w = C13449m.m51859t(sourceData2.getResource(), sourceData2.getGroup());
        }
        if (attachmentM51862w != null) {
            arrayList.add(attachmentM51862w);
        }
        forwardParams.setAttachmentList(arrayList);
        return forwardParams;
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: s0 */
    public void mo51371s0() {
        m51292J7(new C13299b());
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: s4 */
    public void mo51372s4() {
        SourceData sourceData = this.f45789r;
        if (sourceData != null && sourceData.getSourceType() == 9 && this.f45762I == 300) {
            C35164d.m139659i(10);
        }
        C41204a.m166582a().m166584c(this.f45788q, 9);
        if (this.f45788q.getForwardMode() != 2) {
            m51292J7(new C13319j());
            return;
        }
        UMImage uMImageM51307O7 = m51307O7();
        uMImageM51307O7.setThumb(uMImageM51307O7);
        this.f45787p.m51880d(this, uMImageM51307O7, this.f45763J);
    }

    /* renamed from: s8 */
    public final void m51373s8(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder, int index) {
        List<ForwardPictureInfo> pictureInfoList = this.f45788q.getSourceData().getPictureInfoList();
        String localPath = pictureInfoList.get(index).getLocalPath();
        if (C33960f.m137139o(localPath)) {
            C10400s.m39658n(this).m39687z(this, Uri.fromFile(m51258r8(new File(localPath))), chooseFolder, rootFolder, new C13335r(index, pictureInfoList, chooseFolder, rootFolder));
        }
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: t2 */
    public void mo51374t2() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(2);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139758x();
            } else if (i11 == 3) {
                C35167g.m139745k();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 2);
        m51376t8();
    }

    /* renamed from: t6 */
    public boolean m51375t6(int position, ConversationInfo history) {
        if (this.f45768O.size() >= 10) {
            C6518a.m23606k(this, "最多只能选择10个会话").m23623s();
            return false;
        }
        this.f45768O.put(String.valueOf(position), history);
        return true;
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: u0 */
    public void mo51377u0() {
        SourceData sourceData = this.f45789r;
        if (sourceData == null || sourceData.getSourceType() != 2) {
            SourceData sourceData2 = this.f45789r;
            if (sourceData2 != null && sourceData2.getSourceType() == 9 && this.f45762I == 300) {
                C35164d.m139659i(7);
            }
        } else {
            int i11 = this.f45762I;
            if (i11 == 21) {
                C35167g.m139721D();
            } else if (i11 == 3) {
                C35167g.m139751q();
            }
        }
        C41204a.m166582a().m166584c(this.f45788q, 7);
        m51342c7();
    }

    /* renamed from: u6 */
    public final void m51378u6() {
        this.f45768O.clear();
        this.f45767N = false;
        this.f45785n.m54640f(false);
        this.f45785n.notifyDataSetChanged();
        m51390y8();
    }

    /* renamed from: u7 */
    public final ForwardEmail m51379u7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttGroupInfo att_group = attachment.getAtt_group();
        if (att_group == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        forwardEmail.setContent(att_group.getGroupName() + "\r\n\r\n" + att_group.getShareUrl());
        return forwardEmail;
    }

    /* renamed from: v6 */
    public final void m51380v6(String option) {
        if (this.f45782k == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f45782k);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (i11 >= 5 && C26117w.m106852d(option, ((ForwardOption) arrayList.get(i11)).getOption())) {
                arrayList.add(4, (ForwardOption) arrayList.remove(i11));
                m51329U8(arrayList);
            }
        }
    }

    /* renamed from: w6 */
    public final void m51383w6() {
        List<ForwardPictureInfo> pictureInfoList;
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams == null) {
            return;
        }
        if (forwardParams.getForwardMode() != 2) {
            m51346e7();
            return;
        }
        if (this.f45788q.getSourceData() == null || (pictureInfoList = this.f45788q.getSourceData().getPictureInfoList()) == null || pictureInfoList.isEmpty() || pictureInfoList.get(0) == null) {
            return;
        }
        ForwardPictureInfo forwardPictureInfo = pictureInfoList.get(0);
        if (C26117w.m106867s(forwardPictureInfo.getImgUrl())) {
            m51337Y8(forwardPictureInfo);
        } else {
            m51346e7();
        }
    }

    /* renamed from: x7 */
    public final ForwardEmail m51385x7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        LiveParams liveParams = (att_chat_course == null || attachment.getAtt_chat_course().getType() != 4) ? null : (LiveParams) att_chat_course.getLiveParams(LiveParams.class);
        if (liveParams == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        String liveTitle = !C26117w.m106867s(liveParams.getLiveTitle()) ? liveParams.getLiveTitle() : !C26117w.m106867s(liveParams.getLiveIntroduce()) ? liveParams.getLiveIntroduce() : "直播";
        forwardEmail.setContent(liveTitle + "\r\n\r\n" + C13449m.m51840b0(attachment));
        return forwardEmail;
    }

    /* renamed from: x8 */
    public final void m51386x8() {
        Attachment attachment;
        List<Attachment> attachmentList = this.f45788q.getAttachmentList();
        if (attachmentList == null || attachmentList.size() != 1 || (attachment = attachmentList.get(0)) == null || attachment.getAttachmentType() != 2 || attachment.getAtt_note() == null || !C26117w.m106852d(attachment.getAtt_note().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            startActivityForResult(new Intent(this, (Class<?>) NoteBookSelectorActivity.class), f45732e1);
        } else {
            C32825f.m133578j().m133593l(getApplication(), attachment.getAtt_note().getCid()).observe(this, new C13308e());
        }
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: y3 */
    public void mo51387y3() {
        C17267s.m66909c(this, 1, C41243d.m166798a().m107913D(this.f45788q.getAttachmentList().get(0)), f45751x1);
    }

    /* renamed from: y6 */
    public final ChatMessageBody m51388y6(ForwardPictureInfo forwardPictureInfo) {
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        if (TextUtils.isEmpty(forwardPictureInfo.getLocalPath())) {
            C6518a.m23606k(this, "获取图片失败").m23623s();
            return null;
        }
        File file = new File(forwardPictureInfo.getLocalPath());
        if (!file.exists()) {
            return null;
        }
        chatMessageBody.setMessageBody(new EMImageMessageBody(file));
        chatMessageBody.setType(EMMessage.Type.IMAGE);
        return chatMessageBody;
    }

    /* renamed from: y7 */
    public final ForwardEmail m51389y7(Attachment attachment) {
        ForwardEmail forwardEmail = new ForwardEmail();
        MicroCourse att_micro_course = attachment.getAtt_micro_course();
        if (att_micro_course == null) {
            return null;
        }
        forwardEmail.setSubject("学习通分享");
        forwardEmail.setContent(att_micro_course.getTitle() + "\r\n\r\n" + att_micro_course.getUrl());
        return forwardEmail;
    }

    /* renamed from: z6 */
    public final List<ChatMessageBody> m51391z6(List<ForwardPictureInfo> forwardPictureList) {
        if (forwardPictureList == null || forwardPictureList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ForwardPictureInfo> it = forwardPictureList.iterator();
        while (it.hasNext()) {
            ChatMessageBody chatMessageBodyM51388y6 = m51388y6(it.next());
            if (chatMessageBodyM51388y6 != null) {
                arrayList.add(chatMessageBodyM51388y6);
            }
        }
        return arrayList;
    }

    /* renamed from: A6 */
    private void m51204A6(String content) {
        if (C26117w.m106867s(content)) {
            C6518a.m23606k(this, "没有内容可以复制").m23623s();
        } else {
            C32778a.m133243c(this).m133251i(ClipData.newPlainText(null, content));
            C6518a.m23606k(this, "复制成功").m23623s();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ Object m51217T4(ForwardActivity forwardActivity, List list) throws ExecutionException, InterruptedException {
        forwardActivity.getClass();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                forwardActivity.m51283F6((AlbumItem) it.next());
            }
            return null;
        }
        return null;
    }

    /* renamed from: X7 */
    private void m51225X7() {
        new Thread(new RunnableC13307d1(getApplicationContext())).start();
    }

    /* renamed from: o7 */
    public static final int m51253o7(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    /* renamed from: A8 */
    public final void m51268A8(WXShareBean wx2, Bitmap bitmap) {
        UMWeb uMWebM51312Q7 = m51312Q7(wx2, bitmap);
        if (uMWebM51312Q7 == null) {
            C6518a.m23606k(this, getString(C8207R.string.share_fail)).m23623s();
            setResult(0);
            finish();
            return;
        }
        this.f45787p.m51883g(this, uMWebM51312Q7, this.f45763J);
    }

    /* renamed from: B6 */
    public final void m51269B6(ForwardParams params) {
        List<Attachment> attachmentList = params.getAttachmentList();
        if (attachmentList != null && attachmentList.size() == 1) {
            Attachment attachment = attachmentList.get(0);
            String strM51836Z = C13449m.m51836Z(attachment);
            if (!C26117w.m106865q(strM51836Z)) {
                strM51836Z = ForwardHeader.m51624P(strM51836Z, attachment.getAttachmentType());
            }
            m51204A6(strM51836Z);
            setResult(-1);
            finish();
            return;
        }
        m51204A6(null);
        finish();
    }

    /* renamed from: B8 */
    public final void m51270B8(WXShareBean wx2, Bitmap bitmap) {
        UMWeb uMWebM51312Q7 = m51312Q7(wx2, bitmap);
        if (uMWebM51312Q7 == null) {
            C6518a.m23606k(this, getString(C8207R.string.share_fail)).m23623s();
            setResult(0);
            finish();
            return;
        }
        this.f45787p.m51884h(this, uMWebM51312Q7, this.f45763J);
    }

    /* renamed from: C6 */
    public final void m51272C6(List<Group> lists, Resource resource) {
        if (lists.size() == 1) {
            Group group = lists.get(0);
            if (resource == null) {
                C6518a.m23606k(this, "数据源出错!").m23623s();
            } else {
                C14198p.m54843g(this, group, resource, 65318);
            }
        }
    }

    /* renamed from: G6 */
    public final void m51286G6(AttSubject att_subject) {
        RequestBody requestBodyCreate;
        String uid = AccountManager.m97946E().m97969F().getUid();
        SubjectSettings settings = att_subject.getSettings();
        if (settings != null && settings.getSourceConfig() != null) {
            SourceConfig sourceConfig = settings.getSourceConfig();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("magid", sourceConfig.getAidEncKey());
                jSONObject.put("sectyear", sourceConfig.getYear());
                jSONObject.put("issue", sourceConfig.getIssue());
                jSONObject.put("uid", uid);
                jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
                requestBodyCreate = RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
                requestBodyCreate = null;
            }
            if (requestBodyCreate != null) {
                ((InterfaceC13435a) C32535s.m132429a().m135166a(new C13448l()).m135168c(InterfaceC13435a.f46159a).m160426g(InterfaceC13435a.class)).m51758c(requestBodyCreate).observe(this, new C13351z(sourceConfig));
            }
        }
    }

    /* renamed from: H6 */
    public final void m51288H6(SubjectSettings att_setting) {
        SourceConfig sourceConfig = att_setting.getSourceConfig();
        if (sourceConfig == null) {
            return;
        }
        String str = String.format("https://lib.chaoxingbook.com/chaoxingstudy/index?magazine_share=true&magazine_id=%s", sourceConfig.getAidEncKey());
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f45749v1);
    }

    /* renamed from: I7 */
    public final String m51290I7(Attachment attachment) {
        String strM51836Z = C13449m.m51836Z(attachment);
        if (!C26117w.m106865q(strM51836Z)) {
            return ForwardHeader.m51624P(strM51836Z, attachment.getAttachmentType());
        }
        return strM51836Z;
    }

    /* renamed from: L8 */
    public final void m51300L8(CloudDiskFile1 cloudDiskFile1) {
        if (C26117w.m106865q(cloudDiskFile1.getName())) {
            cloudDiskFile1.setName(C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        }
        C21593y.m85389o(this, C10355f0.m39500q(cloudDiskFile1, AccountManager.m97946E().m97969F()), new C13328n0());
    }

    /* renamed from: N8 */
    public final void m51305N8(final Resource resource, final Resource resourceFolder) throws Resources.NotFoundException {
        C21586v.m85230F().m85279h0(this, resource, ResourceClassBridge.m82692k(resourceFolder).getCfid(), new C13334q0(resourceFolder));
    }

    /* renamed from: P8 */
    public final void m51310P8() {
        String strM51299L7 = m51299L7();
        if (C26117w.m106867s(strM51299L7)) {
            return;
        }
        ((InterfaceC13435a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC13435a.class)).m51761f(AccountManager.m97946E().m97969F().getPuid(), strM51299L7).observe(this, new C13321k());
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: R0 */
    public void mo51314R0() {
        C41204a.m166582a().m166584c(this.f45788q, 16);
        m51326U4();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: R3 */
    public void mo51315R3(String type) {
        m51352g8(type);
    }

    /* renamed from: U4 */
    public final void m51326U4() {
        ((InterfaceC13435a) C32535s.m132429a().m135166a(new C13448l()).m135176k(new C13349y()).m135168c(InterfaceC13435a.f46159a).m160426g(InterfaceC13435a.class)).m51757b(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid()).observe(this, new C13347x());
    }

    /* renamed from: U8 */
    public final void m51329U8(List<ForwardOption> options) {
        getSharedPreferences(AccountManager.m97946E().m97969F().getUid() + "_" + f45708H1, 0).edit().putString(f45709I1, C41243d.m166798a().m107913D(options)).commit();
    }

    /* renamed from: V8 */
    public final void m51332V8(Context context, List<ForwardHistory> histories) throws Throwable {
        NoteBook noteBookM67176C;
        Resource resourceM155420t;
        C17334f c17334fM67173u = C17334f.m67173u(this);
        C14139c c14139c = new C14139c(context);
        Iterator<ForwardHistory> it = histories.iterator();
        while (it.hasNext()) {
            ForwardHistory next = it.next();
            int targetType = next.getTargetType();
            boolean z11 = true;
            if (targetType != 1) {
                if (targetType == 2) {
                    if (!"-1".equals(next.getId()) && !C26117w.m106867s(next.getId()) && ((noteBookM67176C = c17334fM67173u.m67176C(next.getId())) == null || noteBookM67176C.getEditStatus() == 2)) {
                        it.remove();
                        this.f45786o.m61550r(this, next);
                        return;
                    }
                } else if (targetType == 3) {
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(next.getId());
                    if (conversation != null) {
                        next.setConversationInfo(C8768q1.m33732N0().m33851U(false, new C0138e(conversation), new ArrayList(), new ArrayList(), true));
                    }
                } else if (targetType == 4) {
                    Resource resource = (Resource) C41243d.m166798a().m107935r(next.getJson(), Resource.class);
                    if (resource != null) {
                        boolean z12 = false;
                        if (!C26117w.m106865q(resource.getKey()) && !C26117w.m106865q(resource.getCataid())) {
                            resourceM155420t = C37773j.m155402w(context).m155420t(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey());
                            if (resourceM155420t != null) {
                                z12 = true;
                            }
                        } else {
                            resourceM155420t = null;
                        }
                        if (z12 || !C26117w.m106852d("0", resource.getKey())) {
                            resource = resourceM155420t;
                            z11 = z12;
                        }
                        if (z11) {
                            if (this.f45788q.getForwardMode() == 2) {
                                next.setJson(C41243d.m166798a().m107913D(resource));
                                next.setFolder(null);
                            } else if (ForwardHeader.m51623O(this.f45789r, this.f45788q) == null) {
                                it.remove();
                            } else {
                                next.setJson(C41243d.m166798a().m107913D(resource));
                                next.setFolder(null);
                            }
                        } else {
                            it.remove();
                            c14139c.m54356b(AccountManager.m97946E().m97969F().getUid(), next.getId(), 4);
                        }
                    } else {
                        it.remove();
                    }
                }
            }
        }
    }

    /* renamed from: W6 */
    public final void m51334W6(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        if (C8717g0.m33312u0(this).m33351V0()) {
            C6518a.m23606k(this, "当前账号已在其它设备登录，消息功能暂不可用").m23623s();
            return;
        }
        if (list_selected != null && !list_selected.isEmpty()) {
            ArrayList arrayList = new ArrayList(C10355f0.m39508u(this.f45788q.getAttachmentList()));
            this.f45794w.setVisibility(0);
            ArrayList arrayList2 = new ArrayList();
            if (content != null && !content.isEmpty()) {
                for (SourceData.ContentInfo contentInfo : content) {
                    ChatMessageBody chatMessageBodyM51819I = C13449m.m51819I(contentInfo);
                    chatMessageBodyM51819I.setTextMixings(contentInfo.getTextMixings());
                    arrayList2.add(chatMessageBodyM51819I);
                }
            }
            if (listPic != null && !listPic.isEmpty()) {
                Iterator<AlbumItem> it = listPic.iterator();
                while (it.hasNext()) {
                    ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it.next());
                    if (chatMessageBodyM51817G != null) {
                        arrayList2.add(chatMessageBodyM51817G);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                C8739k2 c8739k2 = new C8739k2(this);
                c8739k2.m33499e(list_selected);
                c8739k2.m33504j(arrayList, arrayList2, new C13311f(list_selected));
            } else if (!arrayList2.isEmpty()) {
                C8739k2 c8739k22 = new C8739k2(this);
                c8739k22.m33499e(list_selected);
                c8739k22.m33507m(arrayList2, new C13313g(list_selected));
            }
        }
    }

    /* renamed from: X6 */
    public final void m51335X6(final ConversationInfo info, List<SourceData.ContentInfo> content, final List<AlbumItem> listPic) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.forward.e
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ForwardActivity.m51217T4(this.f46189a, listPic);
            }
        }).mo31205b(new C13338s0(info, content, listPic));
    }

    /* renamed from: Y6 */
    public final void m51336Y6() {
        C40496a.m164886b().mo31222a(new C13316h0()).mo31204a(this, new C13312f0());
    }

    /* renamed from: Y8 */
    public final void m51337Y8(ForwardPictureInfo forwardPictureInfo) {
        File fileM51258r8;
        String localPath = forwardPictureInfo.getLocalPath();
        if (!C26117w.m106867s(localPath)) {
            File file = new File(localPath);
            if (file.exists() && (fileM51258r8 = m51258r8(file)) != null) {
                m51341b9(forwardPictureInfo, fileM51258r8, 1);
            }
        }
    }

    /* renamed from: b9 */
    public final void m51341b9(ForwardPictureInfo forwardPictureInfo, File renameFile, int type) {
        C10808c.m41099q().m41103D(this, new C13320j0(), Uri.fromFile(renameFile), new C13322k0(type, forwardPictureInfo));
    }

    /* renamed from: c8 */
    public final void m51343c8(String noteCid, NoteBook mNoteBook) {
        C40496a.m164886b().mo31222a(new C13350y0(noteCid, mNoteBook)).mo31204a(this, new C13348x0());
    }

    @Subscribe
    public void completeForward(C40738a event) {
        finish();
    }

    /* renamed from: d8 */
    public final boolean m51345d8(String url) {
        if (C33960f.m137137m(url)) {
            if (url.contains("https") || url.contains("http")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e8 */
    public final void m51347e8() {
        C6335d.m22919d().m23008u().mo22909i(f45712S, "onClickRightBtn = " + this.f45767N);
        if (this.f45767N) {
            if (this.f45768O.isEmpty()) {
                this.f45767N = false;
                this.f45785n.m54640f(false);
                this.f45785n.notifyDataSetChanged();
            } else {
                m51238f8();
            }
        } else {
            this.f45767N = true;
            this.f45785n.m54640f(true);
            this.f45785n.notifyDataSetChanged();
        }
        m51390y8();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: f4 */
    public void mo51348f4() {
        C41204a.m166582a().m166584c(this.f45788q, 14);
        RequestBody requestBodyM51765b = C13436b.m51763g().m51765b(AccountManager.m97946E().m97969F(), this.f45789r, this.f45788q);
        if (requestBodyM51765b != null) {
            this.f45780i.setVisibility(0);
            this.f45771R.m51781c(this, requestBodyM51765b);
        }
    }

    /* renamed from: f7 */
    public final void m51349f7(final Resource resource, final Resource folder) {
        C21586v.m85230F().m85290t(this, resource.getCataid(), resource.getKey(), new C13332p0(resource, folder));
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: k2 */
    public void mo51359k2(String option) {
        m51380v6(option);
    }

    /* renamed from: l8 */
    public final void m51361l8(ArrayList<ConversationInfo> listSelected) {
        if (listSelected.isEmpty()) {
            return;
        }
        ArrayList<Attachment> arrayListM39508u = C10355f0.m39508u(this.f45788q.getAttachmentList());
        List<ForwardPictureInfo> pictureInfoList = this.f45789r.getPictureInfoList();
        List<SourceData.ContentInfo> textContent = this.f45789r.getTextContent();
        Intent intent = new Intent(this, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", getString(C8207R.string.comment_send_to));
        intent.putParcelableArrayListExtra("listSelected", listSelected);
        if (!C33960f.m137131g(arrayListM39508u)) {
            intent.putParcelableArrayListExtra("attachment", new ArrayList<>(arrayListM39508u));
        }
        if (!C33960f.m137131g(pictureInfoList)) {
            intent.putParcelableArrayListExtra("pictureList", new ArrayList<>(pictureInfoList));
        }
        if (!C33960f.m137131g(textContent)) {
            intent.putParcelableArrayListExtra("textContent", new ArrayList<>(textContent));
        }
        startActivityForResult(intent, f45750w1);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        Bundle extras2;
        List<NoteBook> parcelableArrayList;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61569) {
            if (resultCode == -1 && data != null && (extras2 = data.getExtras()) != null && (parcelableArrayList = extras2.getParcelableArrayList("selectedNotebooks")) != null && !parcelableArrayList.isEmpty()) {
                this.f45791t = false;
                m51339Z6(parcelableArrayList);
            }
        } else if (requestCode != 65302 && requestCode != 65303 && requestCode != 65304 && requestCode != 65305 && requestCode != 65312 && requestCode != 65314 && requestCode != 65320 && requestCode != 65321) {
            if (requestCode == 65301) {
                if (resultCode == -1 && data != null) {
                    String stringExtra = data.getStringExtra("success");
                    String stringExtra2 = data.getStringExtra("error");
                    if (C26117w.m106865q(stringExtra)) {
                        stringExtra = stringExtra2;
                    }
                    C6518a.m23606k(this, stringExtra).m23623s();
                    setResult(-1);
                    finish();
                }
            } else if (requestCode == 65313) {
                if (resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
                    ArrayList parcelableArrayList2 = extras.getParcelableArrayList("forwardOptionList");
                    if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
                        this.f45782k.clear();
                        this.f45782k.addAll(parcelableArrayList2);
                        parcelableArrayList2.clear();
                        m51329U8(this.f45782k);
                        m51324T8();
                    }
                    ForwardOption forwardOption = (ForwardOption) extras.getParcelable("option");
                    if (forwardOption != null) {
                        this.f45783l.m51653Z(forwardOption);
                    }
                }
            } else if (requestCode == 65316) {
                if (resultCode == -1) {
                    finish();
                }
            } else if (requestCode == 65317) {
                if (resultCode == -1) {
                    finish();
                }
            } else if (requestCode == 65318) {
                if (resultCode == -1) {
                    finish();
                }
            } else if (requestCode == 65319) {
                if (resultCode == -1) {
                    finish();
                }
            } else if (requestCode == 65315) {
                if (resultCode == -1) {
                    finish();
                }
            } else if (requestCode == 65322) {
                if (data != null && resultCode == -1) {
                    String stringExtra3 = data.getStringExtra("value");
                    if (!C26117w.m106867s(stringExtra3)) {
                        try {
                            if (new JSONObject(stringExtra3).optBoolean("reader_bind_success")) {
                                m51289H8();
                            }
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    } else {
                        return;
                    }
                }
            } else if (requestCode == 65323) {
                if (data != null && resultCode == -1) {
                    String stringExtra4 = data.getStringExtra("value");
                    if (C26117w.m106867s(stringExtra4)) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(stringExtra4);
                        boolean zOptBoolean = jSONObject.optBoolean("reader_bind_success__magazine");
                        if (jSONObject.optBoolean("magazine_share_success") && jSONObject.getInt("exit_level") > 0) {
                            setResult(-1);
                            finish();
                        }
                        if (zOptBoolean) {
                            m51280E6();
                        }
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
            } else if (requestCode == 65324) {
                if (resultCode == -1 && data != null) {
                    List<SourceData.ContentInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("content");
                    ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra(C41240a.f149751n);
                    if (this.f45767N) {
                        m51334W6(new ArrayList<>(this.f45768O.values()), parcelableArrayListExtra, parcelableArrayListExtra2);
                        return;
                    } else if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                        m51335X6(this.f45793v, parcelableArrayListExtra, parcelableArrayListExtra2);
                    } else {
                        m51330V6(this.f45793v, parcelableArrayListExtra, parcelableArrayListExtra2);
                    }
                }
            } else if (requestCode == 65325) {
                if (resultCode == -1 && data != null && data.getBooleanExtra("FORWARD_SCHEDULE_STATE", false)) {
                    finish();
                }
            } else if (requestCode == 65327 && resultCode == -1) {
                C6518a.m23605j(this, C8207R.string.forward_successful).m23623s();
                setResult(-1, data);
                finish();
            }
        } else if (resultCode == -1) {
            setResult(-1);
            finish();
        }
        UMShareAPI.get(getApplication()).onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.btnLeft) {
            if (this.f45767N) {
                m51378u6();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m51347e8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        setContentView(C8207R.layout.activity_topic_forward);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f45762I = extras.getInt("dynamic_loadType", -1);
        this.f45788q = m51370r7(extras);
        this.f45789r = (SourceData) extras.getParcelable(f45700A1);
        ForwardParams forwardParams = this.f45788q;
        if (forwardParams == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m51321S8(forwardParams.getAttachmentList());
        m51331V7();
        m51310P8();
        this.f45786o = new C15932u();
        this.f45787p = new C13454r(this);
        initView();
        m51323T7();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        this.f45791t = true;
        if (CommonUtils.isFastClick(300L)) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        ForwardHistory forwardHistory = (ForwardHistory) adapterView.getItemAtPosition(position);
        if (forwardHistory == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        int targetType = forwardHistory.getTargetType();
        if (this.f45767N) {
            if (targetType == 3) {
                int headerViewsCount = position - this.f45778g.getHeaderViewsCount();
                if (headerViewsCount < 0) {
                    headerViewsCount = 0;
                }
                m51382v8(headerViewsCount, forwardHistory);
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (targetType != 1 && targetType != 5) {
            if (targetType == 2) {
                NoteBook noteBook = forwardHistory.getNoteBook();
                if (noteBook != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(noteBook);
                    m51339Z6(arrayList);
                    C41204a.m166582a().m166584c(this.f45788q, 1);
                } else {
                    m51364o8(forwardHistory);
                }
            } else if (targetType == 3) {
                ConversationInfo conversationInfo = forwardHistory.getConversationInfo();
                if (conversationInfo != null) {
                    m51360k8(conversationInfo);
                    C41204a.m166582a().m166584c(this.f45788q, 3);
                } else {
                    m51364o8(forwardHistory);
                }
            } else if (targetType == 4) {
                C41204a.m166582a().m166584c(this.f45788q, 6);
                if (this.f45788q.getForwardMode() == 2) {
                    m51294K6(forwardHistory.getFolder());
                } else {
                    Resource resourceM51644N = this.f45783l.m51644N(this.f45788q);
                    if (resourceM51644N == null) {
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                    m51349f7(resourceM51644N, forwardHistory.getFolder());
                }
            } else if (targetType == 6) {
                if (this.f45783l.m51656c(this.f45788q)) {
                    m51303N6(forwardHistory.getChooseFolder(), forwardHistory.getRootFolder());
                } else {
                    C6518a.m23606k(this, "不支持转发至云盘").m23623s();
                }
            }
        } else {
            Group group = forwardHistory.getGroup();
            if (group != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(group);
                Resource resourceM51766c = C13436b.m51763g().m51766c(this.f45789r, this.f45788q);
                if (resourceM51766c != null && C13436b.m51763g().m51768f(resourceM51766c) && group.getGroupAuth().getAddDataFolder() == 1) {
                    m51384x6(arrayList2, resourceM51766c);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                } else {
                    m51316R6(arrayList2, group.getCourseTag());
                    C41204a.m166582a().m166584c(this.f45788q, 2);
                }
            } else {
                m51364o8(forwardHistory);
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: p1 */
    public void mo51365p1() {
        C41204a.m166582a().m166584c(this.f45788q, 6);
        if (this.f45788q.getForwardMode() == 2) {
            m51294K6(null);
            return;
        }
        Resource resourceM51623O = ForwardHeader.m51623O(this.f45789r, this.f45788q);
        if (resourceM51623O == null) {
            return;
        }
        C21586v.m85230F().m85290t(this, resourceM51623O.getCataid(), resourceM51623O.getKey(), new C13318i0(resourceM51623O));
    }

    /* renamed from: p7 */
    public ForwardEmail m51366p7(Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            return m51304N7(attachment);
        }
        if (attachmentType == 2) {
            return m51276D7(attachment);
        }
        if (attachmentType != 3 && attachmentType != 4 && attachmentType != 5 && attachmentType != 6) {
            if (attachmentType == 17) {
                return m51362m7(attachment);
            }
            if (attachmentType == 8) {
                return m51281E7(attachment);
            }
            if (attachmentType == 16) {
                return m51287G7(attachment);
            }
            if (attachmentType == 24) {
                return m51353h7(attachment);
            }
            if (attachmentType == 7) {
                return m51379u7(attachment);
            }
            if (attachmentType == 25) {
                return m51317R7(attachment);
            }
            if (attachmentType == 18) {
                return m51358j7(attachment);
            }
            if (attachmentType == 15) {
                if (attachment.getAtt_chat_course() != null && attachment.getAtt_chat_course().getType() == 4) {
                    return m51385x7(attachment);
                }
                return null;
            }
            if (attachmentType == 44) {
                return m51355i7(attachment);
            }
            if (attachmentType == 41) {
                return m51389y7(attachment);
            }
            return null;
        }
        return m51320S7(attachment);
    }

    /* renamed from: t8 */
    public final void m51376t8() {
        C14123t.m54263b().m54276n(this.f45770Q);
        C14123t.m54269k(this, 65317, 2, C13436b.m51763g().m51766c(this.f45789r, this.f45788q));
    }

    /* renamed from: v7 */
    public final void m51381v7(String objectId, ForwardPictureInfo forwardPictureInfo) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new C13326m0()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140571i("", AccountManager.m97946E().m97969F().getPuid(), objectId).observe(this, new C13324l0(forwardPictureInfo));
    }

    /* renamed from: v8 */
    public final void m51382v8(int position, ForwardHistory history) {
        ConversationInfo conversationInfo = history.getConversationInfo();
        if (conversationInfo == null) {
            return;
        }
        ConversationInfo conversationInfo2 = this.f45768O.get(String.valueOf(position));
        if (conversationInfo2 != null && C26117w.m106852d(conversationInfo2.getId(), conversationInfo.getId())) {
            history.selected = false;
            m51367p8(position);
        } else {
            history.selected = m51375t6(position, conversationInfo);
        }
        m51390y8();
        this.f45785n.notifyDataSetChanged();
    }

    /* renamed from: x6 */
    public final void m51384x6(final List<Group> lists, final Resource resource) {
        GroupManager.m53092I(this).m53146o(lists.get(0), new C13310e1(lists, resource));
    }

    /* renamed from: y8 */
    public final void m51390y8() {
        C6335d.m22919d().mo22905d(f45712S, "setRightBtn = " + this.f45767N + " = " + this.f45768O.size());
        this.f45776e.setVisibility(0);
        if (this.f45767N) {
            if (this.f45768O.isEmpty()) {
                C6784m.m24777m(this.f45776e, "取消多选");
                this.f45776e.setTextColor(getResources().getColor(C8207R.color.color_b2e0ff));
                return;
            }
            C6784m.m24777m(this.f45776e, "确定(" + this.f45768O.size() + ")");
            this.f45776e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            return;
        }
        C6784m.m24777m(this.f45776e, getString(C8207R.string.multi_select));
        this.f45776e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: z8 */
    public final void m51392z8(WXShareBean wx2, Bitmap bitmap) {
        UMWeb uMWebM51312Q7 = m51312Q7(wx2, bitmap);
        if (uMWebM51312Q7 == null) {
            C6518a.m23606k(this, getString(C8207R.string.share_fail)).m23623s();
            setResult(0);
            finish();
            return;
        }
        this.f45787p.m51881e(this, uMWebM51312Q7, this.f45763J);
    }

    @Override // com.chaoxing.mobile.forward.ForwardHeader.InterfaceC13410w
    /* renamed from: j3 */
    public void mo51357j3() {
    }
}
