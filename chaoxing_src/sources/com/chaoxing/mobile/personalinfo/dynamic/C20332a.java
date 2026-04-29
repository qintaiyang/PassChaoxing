package com.chaoxing.mobile.personalinfo.dynamic;

import am.InterfaceC0162b;
import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicGroup;
import com.chaoxing.mobile.group.DynamicNote;
import com.chaoxing.mobile.group.DynamicPersonInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.DynamicTopic;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.GroupUnreadMessage;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.FlowerDynamicListFragment;
import com.chaoxing.mobile.note.p238ui.MoveFolderActivity;
import com.chaoxing.mobile.note.p238ui.NoteHeJiInfoActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.note.widget.ShareDynamicItemView;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import dk.C32625w;
import hk.C33668q;
import ie.C33960f;
import org.greenrobot.eventbus.EventBus;
import p548ek.C32825f;
import p578fh.C33064b;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20332a extends C17328d {

    /* renamed from: j */
    public static final int f74985j = 57569;

    /* renamed from: k */
    public static final int f74986k = 65289;

    /* renamed from: l */
    public static final int f74987l = 33;

    /* renamed from: m */
    public static final int f74988m = 34;

    /* renamed from: n */
    public static final int f74989n = 5;

    /* renamed from: o */
    public static final int f74990o = 6;

    /* renamed from: p */
    public static final int f74991p = 2;

    /* renamed from: q */
    public static final String f74992q = "NoteListItemListener";

    /* renamed from: a */
    public Fragment f74993a;

    /* renamed from: b */
    public t f74994b;

    /* renamed from: c */
    public NoteListAdapter f74995c;

    /* renamed from: d */
    public C17337i f74996d;

    /* renamed from: e */
    public C17334f f74997e;

    /* renamed from: f */
    public LoaderManager f74998f;

    /* renamed from: g */
    public C24207u f74999g;

    /* renamed from: h */
    public InterfaceC0162b f75000h;

    /* renamed from: i */
    public String f75001i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75002a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f75003b;

        public a(final int val$type, final DynamicDataInfo val$dynamicDataInfo) {
            this.f75002a = val$type;
            this.f75003b = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f75002a != 1) {
                if (C20332a.this.f74999g.m98823k0(this.f75003b.getCreateId())) {
                    C20332a.this.m80557z0(this.f75003b.getCreateId(), false);
                    return;
                } else {
                    C20332a.this.m80537f0(this.f75003b);
                    return;
                }
            }
            Group4Newest circle = this.f75003b.getCircle();
            if (circle == null || circle.getAttention() != 1) {
                C20332a.this.m80527V(this.f75003b);
            } else {
                C20332a.this.m80556y0(this.f75003b, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ ShareDynamicItemView f75005a;

        public b(final ShareDynamicItemView val$item) {
            this.f75005a = val$item;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f75005a.f69075X0.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f75007a;

        /* renamed from: b */
        public final /* synthetic */ int f75008b;

        /* renamed from: c */
        public final /* synthetic */ DynamicDataInfo f75009c;

        public c(final PopupWindow val$pw, final int val$type, final DynamicDataInfo val$dataInfo) {
            this.f75007a = val$pw;
            this.f75008b = val$type;
            this.f75009c = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f75007a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f75007a.dismiss();
            }
            if (this.f75008b == 1) {
                Topic4Newest topic = this.f75009c.getTopic();
                Group4Newest circle = this.f75009c.getCircle();
                Group group = new Group();
                group.setId(circle.getId());
                group.setLogo(circle.getLogo());
                group.setName(circle.getName());
                group.setIsCheck(circle.getIsCheck());
                topic.setGroup(group);
                C17351f.m67369e(C20332a.this.f74993a.getContext(), C13449m.m51853n(topic));
            } else {
                C17351f.m67369e(C20332a.this.f74993a.getContext(), C13449m.m51839b(C20332a.this.f74993a.getContext(), this.f75009c.getNote()));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f75011a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f75012b;

        public d(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f75011a = val$pw;
            this.f75012b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f75011a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f75011a.dismiss();
            }
            C20332a.this.m80528W(this.f75012b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f75014a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f75015b;

        public e(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f75014a = val$pw;
            this.f75015b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f75014a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f75014a.dismiss();
            }
            C20332a.this.m80543l0(this.f75015b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f75017a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f75018b;

        public f(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f75017a = val$pw;
            this.f75018b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f75017a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f75017a.dismiss();
            }
            C20332a.this.m80542k0(this.f75018b.getNote());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$g */
    public class g implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f75020a;

        /* renamed from: b */
        public final /* synthetic */ int f75021b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f75022c;

        public g(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f75020a = val$finalW;
            this.f75021b = val$finalH;
            this.f75022c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f75020a;
            int i12 = this.f75021b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f75022c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f75022c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f75022c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f75022c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$h */
    public class h implements Observer<Note> {
        public h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                Intent intent = new Intent(C20332a.this.f74993a.getContext(), (Class<?>) MoveFolderActivity.class);
                intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
                C20332a.this.f74993a.startActivityForResult(intent, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$i */
    public class i implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f75025a;

        public i(final DynamicDataInfo val$mNoteInfo) {
            this.f75025a = val$mNoteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null) {
                C20332a.this.m80530Y(this.f75025a);
            } else if (noteBook.getCategory() == 5) {
                C20332a.this.m80546o0(this.f75025a);
            } else {
                NoteListResultFragment.m70746Ya(C20332a.this.f74993a.getActivity(), noteBook);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$j */
    public class j implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f75027a;

        public j(final NoteInfo val$noteInfo) {
            this.f75027a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f75027a, NotifyFrom.TOPICBODY);
            }
            this.f75027a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f75027a.isPraiseing(), NotifyFrom.TOPICBODY, this.f75027a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$k */
    public class k implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f75029a;

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData != null && pPraiseResultTData.getResult() == 1) {
                if (this.f75029a.getIsPraise() == 0) {
                    this.f75029a.setIsPraise(1);
                    Topic4Newest topic4Newest = this.f75029a;
                    topic4Newest.setPraise_count(topic4Newest.getPraise_count() + 1);
                } else {
                    this.f75029a.setIsPraise(0);
                    Topic4Newest topic4Newest2 = this.f75029a;
                    topic4Newest2.setPraise_count(topic4Newest2.getPraise_count() - 1);
                }
                C20332a.this.f74995c.notifyDataSetChanged();
                C14183l.m54785a().m54786b();
                C14133d0.m54344a().m54347d(this.f75029a, NotifyFrom.TOPICBODY);
            } else if (pPraiseResultTData != null && !C26117w.m106867s(pPraiseResultTData.getErrorMsg())) {
                C6518a.m23606k(C20332a.this.f74993a.getActivity(), pPraiseResultTData.getErrorMsg()).m23623s();
            }
            C14133d0.m54344a().m54350g(false, NotifyFrom.TOPICBODY, this.f75029a);
        }

        public k(final Topic4Newest val$topic4Newest) {
            this.f75029a = val$topic4Newest;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$l */
    public class l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f75031a;

        public l(final DynamicDataInfo val$dynamicDataInfo) {
            this.f75031a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C20332a.this.m80534c0(this.f75031a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$m */
    public class m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f75033a;

        public m(final DynamicDataInfo val$dynamicDataInfo) {
            this.f75033a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C20332a.this.m80533b0(this.f75033a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$n */
    public class n implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f75035a;

        public n(final DynamicDataInfo val$dynamicDataInfo) {
            this.f75035a = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            EventBus.getDefault().post(new C32625w(this.f75035a.getNote()));
            C17373o.m67576n(C20332a.this.f74993a.getContext()).m67579j(this.f75035a.getNote().getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$o */
    public class o implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f75037a;

        public o(final NoteInfo val$noteInfo) {
            this.f75037a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                C20332a.this.m80518B0(this.f75037a);
            } else {
                C6518a.m23605j(C20332a.this.f74993a.getContext(), C8207R.string.forward_note_sync_message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$p */
    public class p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f75039a;

        public p(final Topic4Newest val$topic4Newest) {
            this.f75039a = val$topic4Newest;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C20332a.this.m80521E0(this.f75039a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$q */
    public class q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f75041a;

        public q(final NoteInfo val$mNote) {
            this.f75041a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C20332a.this.m80519C0(this.f75041a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$r */
    public class r implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f75043a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(C20332a.this.f74993a.getContext(), args, String.class);
            }
            return null;
        }

        public r(DynamicDataInfo dynamicDataInfo) {
            this.f75043a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            C20332a.this.f74998f.destroyLoader(6);
            C20332a.this.f74994b.mo80454b(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，关闭动态中该内容失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(C20332a.this.f74993a.getContext(), errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(C20332a.this.f74993a.getContext(), data.getMsg()).m23623s();
            int iMo80457b = C20332a.this.f74995c.m80424s().mo80457b();
            int i11 = 0;
            while (i11 < iMo80457b) {
                Parcelable parcelable = (Parcelable) C20332a.this.f74995c.m80424s().mo80456a(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && C26117w.m106852d(dynamicDataInfo.getCircle().getId(), this.f75043a.getCircle().getId())) {
                        C20332a.this.f74995c.m80420o().removeItem(i11);
                        i11--;
                    }
                }
                i11++;
            }
            C20332a.this.f74995c.notifyDataSetChanged();
            if (C20332a.this.f74995c.getItemCount() == 0) {
                C20332a.this.f74994b.mo80453a();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$s */
    public class s implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f75045a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(C20332a.this.f74993a.getContext(), args, String.class);
            }
            return null;
        }

        public s(DynamicDataInfo dynamicDataInfo) {
            this.f75045a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            C20332a.this.f74998f.destroyLoader(5);
            C20332a.this.f74994b.mo80454b(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(C20332a.this.f74993a.getContext(), errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(C20332a.this.f74993a.getContext(), data.getMsg()).m23623s();
            int itemCount = C20332a.this.f74995c.getItemCount();
            int i11 = 0;
            while (true) {
                if (i11 >= itemCount) {
                    i11 = -1;
                    break;
                } else if (C20332a.this.f74995c.m80424s().mo80456a(i11) == this.f75045a) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                C20332a.this.f74995c.m80420o().removeItem(i11);
                C20332a.this.f74995c.notifyItemRemoved(i11);
                C20332a.this.m80524H0();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$t */
    public interface t {
        /* renamed from: a */
        void mo80453a();

        /* renamed from: b */
        void mo80454b(int visibility);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$u */
    public class u implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f75047a;

        public u(ContactPersonInfo personInfo) {
            this.f75047a = personInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            C20332a.this.f74998f.destroyLoader(33);
            C20332a.this.f74994b.mo80454b(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(C20332a.this.f74993a.getContext(), errorMsg).m23623s();
                return;
            }
            if (this.f75047a.getTopsign() == 1) {
                C20332a.this.f74999g.m98845z(this.f75047a.getUid());
            } else {
                C20332a.this.f74999g.m98775D0(this.f75047a.getUid());
            }
            C20332a.this.f74995c.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 33) {
                return new MsgLoader(C20332a.this.f74993a.getContext(), args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$v */
    public class v implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f75049a;

        /* renamed from: b */
        public Boolean f75050b;

        public v(DynamicDataInfo dynamicDataInfo, Boolean add) {
            this.f75049a = dynamicDataInfo;
            this.f75050b = add;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            C20332a.this.f74998f.destroyLoader(34);
            C20332a.this.f74994b.mo80454b(8);
            if (data == null || data.getResult() != 1) {
                return;
            }
            if (!this.f75050b.booleanValue()) {
                String errorMsg = !C26117w.m106867s(data.getErrorMsg()) ? data.getErrorMsg() : "";
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(C20332a.this.f74993a.getContext(), errorMsg).m23623s();
                return;
            }
            for (int i11 = 0; i11 < C20332a.this.f74995c.m80424s().mo80457b(); i11++) {
                Object objMo80456a = C20332a.this.f74995c.m80424s().mo80456a(i11);
                if (objMo80456a instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) objMo80456a;
                    if (dynamicDataInfo.getType() == 1 && dynamicDataInfo.getCircle().getId().equals(this.f75049a.getCircle().getId())) {
                        dynamicDataInfo.getCircle().setAttention(1);
                    }
                }
            }
            C20332a.this.f74995c.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 34) {
                return new MsgLoader(C20332a.this.f74993a.getContext(), args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.a$w */
    public class w implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f75052a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new MsgLoader(C20332a.this.f74993a.getContext(), args, String.class);
            }
            return null;
        }

        public w(DynamicDataInfo dynamicDataInfo) {
            this.f75052a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            C20332a.this.f74998f.destroyLoader(2);
            C20332a.this.f74994b.mo80454b(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "关闭失败了,请重试";
                }
                C6518a.m23606k(C20332a.this.f74993a.getContext(), errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(C20332a.this.f74993a.getContext(), data.getMsg()).m23623s();
            int itemCount = C20332a.this.f74995c.getItemCount();
            int i11 = 0;
            while (i11 < itemCount) {
                Object objMo80456a = C20332a.this.f74995c.m80424s().mo80456a(i11);
                if (objMo80456a instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) objMo80456a;
                    if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), this.f75052a.getNote().getCreaterPuid())) {
                        C20332a.this.f74995c.m80420o().removeItem(i11);
                        i11--;
                    }
                }
                i11++;
            }
            C20332a.this.f74995c.notifyDataSetChanged();
            if (C20332a.this.f74995c.getItemCount() == 0) {
                C20332a.this.f74994b.mo80453a();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: d */
    public void mo67085d(DynamicDataInfo dynamicDataInfo) {
        m80526U(dynamicDataInfo, true);
    }

    /* renamed from: A0 */
    public final void m80517A0(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        if (dynamicDataInfo.getType() != 1) {
            NoteInfo note = dynamicDataInfo.getNote();
            C32825f.m133578j().m133593l(this.f74993a.getContext().getApplicationContext(), note.getCid()).observe(this.f74993a, new o(note));
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        Group4Newest circle = dynamicDataInfo.getCircle();
        Group group = new Group();
        group.setId(circle.getId());
        group.setLogo(circle.getLogo());
        group.setName(circle.getName());
        group.setIsCheck(circle.getIsCheck());
        topic.setGroup(group);
        if (circle.getIsCheck() == 1) {
            m80522F0(topic);
        } else {
            m80521E0(topic);
        }
    }

    /* renamed from: B0 */
    public final void m80518B0(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m80519C0(mNote);
        } else {
            m80520D0(mNote);
        }
    }

    /* renamed from: C0 */
    public final void m80519C0(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f74993a.getContext(), mNote));
        C13449m.m51828R(this.f74993a, sourceData);
    }

    /* renamed from: D0 */
    public final void m80520D0(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f74993a.getContext());
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24883z(C8207R.string.pcenter_notes_share_private_message);
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24883z(C8207R.string.pcenter_notes_share_limit_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new q(mNote));
        customerDialog.show();
    }

    /* renamed from: E0 */
    public final void m80521E0(Topic mTopic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(mTopic));
        C13449m.m51828R(this.f74993a, sourceData);
    }

    /* renamed from: F0 */
    public final void m80522F0(final Topic4Newest topic4Newest) {
        CustomerDialog customerDialog = new CustomerDialog(this.f74993a.getContext());
        customerDialog.m24883z(C8207R.string.forward_topic_share_message);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new p(topic4Newest));
        customerDialog.show();
    }

    /* renamed from: U */
    public void m80526U(DynamicDataInfo dynamicDataInfo, boolean add) {
        NoteInfo note;
        if (dynamicDataInfo == null) {
            return;
        }
        int type = dynamicDataInfo.getType();
        if (type != 1) {
            if (type != 2 || (note = dynamicDataInfo.getNote()) == null) {
                return;
            }
            String createrPuid = note.getCreaterPuid();
            if (C26117w.m106867s(createrPuid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f74993a.getActivity(), f74985j, createrPuid, !add);
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        if (topic == null) {
            return;
        }
        String str = topic.getCreaterId() + "";
        String create_puid = topic.getCreate_puid();
        if (!C26117w.m106867s(str)) {
            ValidateFriendActivity.m100022q5(this.f74993a.getActivity(), f74985j, str, !add);
        } else {
            if (C26117w.m106867s(create_puid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f74993a.getActivity(), f74985j, create_puid, !add);
        }
    }

    /* renamed from: V */
    public final void m80527V(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f74998f.destroyLoader(6);
            this.f74994b.mo80454b(0);
            String strM86774M = C21883s.m86774M(dynamicDataInfo.getTopic().getCircleId(), AccountManager.m97946E().m97969F().getUid(), 0);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86774M);
            this.f74998f.initLoader(6, bundle, new r(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X */
    public void m80529X(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m80523G0(dynamicDataInfo, 3);
    }

    /* renamed from: Z */
    public final void m80531Z(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f74993a.getContext(), (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        this.f74993a.startActivity(intent);
    }

    /* renamed from: a0 */
    public final void m80532a0(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m80523G0(dynamicDataInfo, 2);
    }

    /* renamed from: b0 */
    public final void m80533b0(DynamicDataInfo dynamicDataInfo) {
        int itemCount = this.f74995c.getItemCount();
        int i11 = 0;
        while (true) {
            if (i11 >= itemCount) {
                i11 = -1;
                break;
            } else if (this.f74995c.m80424s().mo80456a(i11) == dynamicDataInfo) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            this.f74995c.m80420o().removeItem(i11);
            this.f74995c.notifyItemRemoved(i11);
            m80524H0();
        }
        C32825f.m133578j().m133603v(dynamicDataInfo.getNote(), this.f74993a.getContext().getApplicationContext()).observe(this.f74993a, new n(dynamicDataInfo));
    }

    /* renamed from: c0 */
    public final void m80534c0(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f74998f.destroyLoader(5);
            this.f74994b.mo80454b(0);
            Topic4Newest topic = dynamicDataInfo.getTopic();
            String strM87227r1 = C21883s.m87227r1(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(topic.getCircleId()), topic.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()));
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87227r1);
            this.f74998f.initLoader(5, bundle, new s(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d0 */
    public final C14147i m80535d0() {
        return C14147i.m54424l(this.f74993a.getContext(), AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: e0 */
    public final void m80536e0(DynamicSubject dynamicSubject) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(dynamicSubject.getResUrl());
        webViewerParams.setTitle(dynamicSubject.getResTitle());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f74993a.getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f74993a.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: g */
    public void mo67088g(DynamicDataInfo dynamicDataInfo) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        m80529X(dynamicDataInfo);
    }

    /* renamed from: g0 */
    public final GroupUnreadMessage m80538g0(Group group) {
        GroupUnreadMessage groupUnreadMessage = new GroupUnreadMessage();
        groupUnreadMessage.setGroupId(group.getBbsid());
        groupUnreadMessage.setGroupName(group.getName());
        groupUnreadMessage.setLastUpdateTime(group.getLastUpdateTime());
        return groupUnreadMessage;
    }

    /* renamed from: h0 */
    public final void m80539h0(final DynamicDataInfo dynamicDataInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f74993a.getContext());
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                Group4Newest circle = dynamicDataInfo.getCircle();
                if (circle == null || circle.getAttention() != 1) {
                    customerDialog.m24883z(C8207R.string.Timeline_Donotshow);
                } else {
                    customerDialog.m24883z(C8207R.string.Timeline_Donotshowatta);
                }
            } else if (type == 2) {
                if (this.f74999g.m98823k0(dynamicDataInfo.getCreateId())) {
                    customerDialog.m24883z(C8207R.string.Timeline_Donotshowatta);
                } else {
                    customerDialog.m24883z(C8207R.string.Timeline_Donotshow);
                }
            }
            customerDialog.m24862G(C8207R.string.Timeline_code_Cancel, null);
            customerDialog.m24867L(C8207R.string.Timeline_code_Sure, new a(type, dynamicDataInfo));
            customerDialog.show();
        }
    }

    /* renamed from: j0 */
    public void m80541j0(DynamicDataInfo mNoteInfo) {
        Group parent;
        Bundle arguments = this.f74993a.getArguments();
        String string = arguments != null ? arguments.getString("tag", "") : "";
        if (string.equals(UserFlowerDetailDialog.f77516A) || string.equals("note") || string.equals("topic")) {
            if (mNoteInfo.getType() == 2) {
                Bundle arguments2 = this.f74993a.getArguments();
                NoteInfo note = mNoteInfo.getNote();
                if (note != null && arguments2 != null) {
                    arguments2.putString("noteBookCid", note.getNotebookCid());
                    arguments2.putString("noteBookName", note.getNotebookName());
                }
                C8107h.m31047b(this.f74993a.getContext(), FlowerDynamicListFragment.class, arguments2, true);
                return;
            }
            if (mNoteInfo.getType() == 1) {
                mNoteInfo.getTopic();
                Group4Newest circle = mNoteInfo.getCircle();
                if (circle == null || (parent = circle.getParent()) == null) {
                    return;
                }
                try {
                    if (C26117w.m106865q(parent.getId())) {
                        return;
                    }
                    if (Integer.parseInt(parent.getId()) <= 0) {
                        return;
                    }
                    C14125v.m54295j(this.f74993a.getContext(), parent);
                    if (parent.getGroupUnReadMsgCount() > 0) {
                        m80535d0().m54433p(m80538g0(parent));
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: k0 */
    public final void m80542k0(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f74993a.getContext(), 1, new Gson().m107913D(C13449m.m51839b(this.f74993a.getContext(), noteInfo)));
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: m */
    public void mo67094m(DynamicDataInfo dynamicDataInfo) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        m80532a0(dynamicDataInfo);
    }

    /* renamed from: m0 */
    public boolean m80544m0(View v11, int position) {
        DynamicDataInfo dynamicDataInfo;
        int type;
        Object objMo80456a = this.f74995c.m80424s().mo80456a(position);
        if (objMo80456a != null && (objMo80456a instanceof DynamicDataInfo) && (((type = (dynamicDataInfo = (DynamicDataInfo) objMo80456a).getType()) == 1 || type == 2) && (v11 instanceof ShareDynamicItemView))) {
            m80549r0(dynamicDataInfo, (ShareDynamicItemView) v11, type);
        }
        return true;
    }

    /* renamed from: n0 */
    public final void m80545n0(DynamicDataInfo noteInfo, int openType) {
        NoteInfo note;
        LastReply lastReply;
        int type = noteInfo.getType();
        if (openType == 1) {
            if (type == 2) {
                NoteInfo note2 = noteInfo.getNote();
                Intent intent = new Intent(this.f74993a.getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra("noteId", note2.getCid());
                if (noteInfo.getIsRecom() == 1) {
                    intent.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note2.isCooperateNote());
                intent.putExtra("createrId", note2.getCreaterId());
                intent.putExtra("createrPuId", note2.getCreaterPuid());
                intent.putExtra("notebookCid", note2.getNotebookCid());
                if (TextUtils.isEmpty(note2.getNotebookName())) {
                    note2.setNotebookName(this.f74993a.getString(C8207R.string.comment_root_folder));
                }
                intent.putExtra("canClickTitle", true);
                intent.putExtra("notebookName", note2.getNotebookName());
                this.f74993a.startActivity(intent);
                return;
            }
            if (type == 1) {
                Topic4Newest topic = noteInfo.getTopic();
                Group group = new Group();
                group.setId(topic.getCircleId() + "");
                group.setName(topic.getCircleName());
                if (noteInfo.getCircle() != null) {
                    group.setBbsid(noteInfo.getCircle().getBbsid());
                }
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                if (noteInfo.getIsRecom() == 1) {
                    topicArgsBean.setExtraFrom(C10883e.f36893z);
                } else {
                    topicArgsBean.setExtraFrom(C10883e.f36814A);
                }
                C14108f0.m54197h().m54217p(this.f74993a.getContext(), topicArgsBean);
                Bundle bundle = new Bundle();
                C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
                bundle.putLong("topicId", noteInfo.getTopic().getId());
                bundle.putString("groupId", noteInfo.getTopic().getCircleId() + "");
                bundle.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
                if (noteInfo.getCircle() != null) {
                    bundle.putString("groupBBSId", noteInfo.getCircle().getBbsid());
                }
                bundle.putInt("from", 5);
                if (noteInfo.getIsRecom() == 1) {
                    bundle.putInt(C10883e.f36843a, C10883e.f36893z);
                } else {
                    bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                }
                Intent intent2 = new Intent(this.f74993a.getContext(), (Class<?>) TopicBodyActivity.class);
                intent2.putExtra("args", bundle);
                this.f74993a.startActivityForResult(intent2, 0);
                return;
            }
            return;
        }
        if (openType == 2) {
            if (type != 1) {
                if (type == 2) {
                    NoteInfo note3 = noteInfo.getNote();
                    Intent intent3 = new Intent(this.f74993a.getContext(), (Class<?>) ShowNoteActivity.class);
                    intent3.putExtra("noteId", note3.getCid());
                    intent3.putExtra("canClickTitle", true);
                    intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, note3.isCooperateNote());
                    if (noteInfo.getIsRecom() == 1) {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36893z);
                    } else {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36814A);
                    }
                    intent3.putExtra("createrPuId", note3.getCreaterPuid());
                    intent3.putExtra("createrId", note3.getCreaterId());
                    intent3.putExtra("notebookCid", note3.getNotebookCid());
                    intent3.putExtra("notebookName", note3.getNotebookName());
                    intent3.putExtra("isScrollToReply", true);
                    this.f74993a.startActivity(intent3);
                    return;
                }
                return;
            }
            Topic4Newest topic2 = noteInfo.getTopic();
            Group group2 = new Group();
            group2.setId(topic2.getCircleId() + "");
            group2.setName(topic2.getCircleName());
            if (noteInfo.getCircle() != null) {
                group2.setBbsid(noteInfo.getCircle().getBbsid());
            }
            TopicArgsBean topicArgsBean2 = new TopicArgsBean(group2, topic2, 9);
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean2.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean2.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(this.f74993a.getContext(), topicArgsBean2);
            Bundle bundle2 = new Bundle();
            C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
            bundle2.putLong("topicId", noteInfo.getTopic().getId());
            bundle2.putString("groupId", noteInfo.getTopic().getCircleId() + "");
            bundle2.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle2.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle2.putInt("from", 9);
            if (noteInfo.getIsRecom() == 1) {
                bundle2.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle2.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent4 = new Intent(this.f74993a.getContext(), (Class<?>) TopicBodyActivity.class);
            intent4.putExtra("args", bundle2);
            this.f74993a.startActivity(intent4);
            return;
        }
        if (openType == 3) {
            if (type != 1) {
                if (type != 2 || (lastReply = (note = noteInfo.getNote()).getLastReply()) == null) {
                    return;
                }
                Intent intent5 = new Intent(this.f74993a.getContext(), (Class<?>) ShowNoteActivity.class);
                intent5.putExtra("noteId", note.getCid());
                intent5.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
                intent5.putExtra("from", C10883e.f36823G);
                intent5.putExtra(C33668q.f128739i, lastReply.getReplyId());
                intent5.putExtra("canClickTitle", true);
                if (noteInfo.getIsRecom() == 1) {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent5.putExtra("createrPuId", note.getCreaterPuid());
                intent5.putExtra("createrId", note.getCreaterId());
                intent5.putExtra("notebookCid", note.getNotebookCid());
                intent5.putExtra("notebookName", note.getNotebookName());
                this.f74993a.startActivity(intent5);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f74992q, "openDynamicInfo...");
            Topic4Newest topic3 = noteInfo.getTopic();
            Group group3 = new Group();
            group3.setId(topic3.getCircleId() + "");
            group3.setName(topic3.getCircleName());
            if (noteInfo.getCircle() != null) {
                group3.setBbsid(noteInfo.getCircle().getBbsid());
            }
            TopicArgsBean topicArgsBean3 = new TopicArgsBean(group3, topic3, 3);
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean3.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean3.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(this.f74993a.getContext(), topicArgsBean3);
            Topic4Newest topic4 = noteInfo.getTopic();
            LastReply lastReply2 = topic4.getLastReply();
            if (lastReply2 == null) {
                return;
            }
            Bundle bundle3 = new Bundle();
            C12265d.m47318b().m47322e("topic", topic3);
            bundle3.putLong("topicId", topic4.getId());
            bundle3.putString("groupId", topic4.getCircleId() + "");
            bundle3.putString(C14164z.f48667f, topic4.getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle3.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle3.putInt("from", 3);
            bundle3.putLong(C33668q.f128739i, lastReply2.getReplyId());
            if (noteInfo.getIsRecom() == 1) {
                bundle3.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle3.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent6 = new Intent(this.f74993a.getContext(), (Class<?>) TopicBodyActivity.class);
            intent6.putExtra("args", bundle3);
            this.f74993a.startActivity(intent6);
        }
    }

    /* renamed from: o0 */
    public final void m80546o0(DynamicDataInfo dynamicDataInfo) {
        Intent intent = new Intent(this.f74993a.getActivity(), (Class<?>) NoteHeJiInfoActivity.class);
        if (dynamicDataInfo.getType() == 5) {
            NoteBook notebook = dynamicDataInfo.getNotebook();
            if (C26117w.m106867s(notebook.getPcid()) && notebook.getParent() != null) {
                notebook.setPcid(notebook.getParent().getCid());
            }
            intent.putExtra("noteBook", notebook);
        } else if (dynamicDataInfo.getNote() != null && dynamicDataInfo.getNote().getParent() != null) {
            intent.putExtra("noteBook", dynamicDataInfo.getNote().getParent());
        }
        this.f74993a.startActivityForResult(intent, 65289);
    }

    /* renamed from: p0 */
    public final void m80547p0() {
        C8107h.m31050e(this.f74993a, NoteListResultFragment.class, new Bundle(), 0);
    }

    /* renamed from: r0 */
    public final void m80549r0(final DynamicDataInfo dataInfo, final ShareDynamicItemView item, int type) {
        if (dataInfo == null) {
            return;
        }
        if (type == 1) {
            Topic4Newest topic = dataInfo.getTopic();
            if (topic == null) {
                return;
            }
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid())) {
                if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "")) {
                    return;
                }
            }
        }
        item.f69075X0.setVisibility(0);
        View viewInflate = LayoutInflater.from(this.f74993a.getContext()).inflate(C8207R.layout.pw_toolbar_3, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f74993a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new b(item));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0_0);
        button.setVisibility(0);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.line0_0);
        viewFindViewById.setVisibility(0);
        button.setText(C8207R.string.forward_copy);
        button.setOnClickListener(new c(popupWindow, type, dataInfo));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn0);
        button2.setText(C8207R.string.common_move);
        button2.setOnClickListener(new d(popupWindow, dataInfo));
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line1);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button3.setText(C25727R.string.common_delete);
        button3.setOnClickListener(new e(popupWindow, dataInfo));
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button4.setText(C8207R.string.pcenter_notice_daiban);
        button4.setOnClickListener(new f(popupWindow, dataInfo));
        if (type == 2) {
            button2.setVisibility(0);
            button3.setVisibility(0);
            viewFindViewById2.setVisibility(0);
            button4.setVisibility(8);
            viewFindViewById3.setVisibility(8);
            NoteInfo note = dataInfo.getNote();
            if (note != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), note.getCreaterPuid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), note.getCreaterId())) {
                button2.setVisibility(8);
                button3.setVisibility(8);
                viewFindViewById2.setVisibility(8);
                viewFindViewById3.setVisibility(8);
                viewFindViewById.setVisibility(8);
            }
        } else if (type == 1) {
            button2.setVisibility(8);
            button3.setVisibility(0);
            viewFindViewById2.setVisibility(8);
            button4.setVisibility(8);
            viewFindViewById3.setVisibility(8);
        }
        dataInfo.getNote();
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new g(measuredWidth, measuredHeight, popupWindow));
        Rect rect = new Rect();
        if (item.getVisibility() == 0) {
            item.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(this.f74993a.getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(item, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: v0 */
    public void m80553v0(String keyword) {
        this.f75001i = keyword;
    }

    /* renamed from: w0 */
    public void m80554w0(InterfaceC0162b listener) {
        this.f75000h = listener;
    }

    /* renamed from: x0 */
    public final void m80555x0(DynamicDataInfo dynamicDataInfo, String puid, int status) {
        this.f74998f.destroyLoader(2);
        this.f74994b.mo80454b(0);
        String strM86979a8 = C21883s.m86979a8(AccountManager.m97946E().m97969F().getPuid(), puid, status);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86979a8);
        this.f74998f.initLoader(2, bundle, new w(dynamicDataInfo));
    }

    /* renamed from: y0 */
    public final void m80556y0(DynamicDataInfo dynamicDataInfo, boolean z11) {
        this.f74998f.destroyLoader(34);
        String strM86930X1 = C21883s.m86930X1(dynamicDataInfo.getCircle().getId(), AccountManager.m97946E().m97969F().getUid(), z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86930X1);
        this.f74994b.mo80454b(0);
        this.f74998f.initLoader(34, bundle, new v(dynamicDataInfo, Boolean.valueOf(z11)));
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: z */
    public void mo67107z(DynamicDataInfo dynamicDataInfo) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        m80517A0(dynamicDataInfo);
    }

    /* renamed from: z0 */
    public void m80557z0(String str, boolean z11) {
        this.f74998f.destroyLoader(33);
        String strM86922W7 = C21883s.m86922W7(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), "", str, z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86922W7);
        this.f74994b.mo80454b(0);
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(str);
        contactPersonInfo.setTopsign(z11 ? 1 : 0);
        this.f74998f.initLoader(33, bundle, new u(contactPersonInfo));
    }

    public C20332a(Fragment fragment, t fragmentCallback, NoteListAdapter adapter) {
        this.f74993a = fragment;
        this.f74994b = fragmentCallback;
        this.f74995c = adapter;
        this.f74996d = C17337i.m67293t(fragment.getContext());
        this.f74997e = C17334f.m67173u(this.f74993a.getContext());
        this.f74998f = fragment.getLoaderManager();
        this.f74999g = C24207u.m98746M(fragment.getContext());
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: A */
    public void mo67080A(DynamicDataInfo dynamicDataInfo) {
        m80550s0(dynamicDataInfo);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: B */
    public void mo67081B(NoteInfo noteInfo) {
        m80551t0(noteInfo);
    }

    /* renamed from: G0 */
    public final void m80523G0(final DynamicDataInfo dynamicDataInfo, final int openType) {
        int type = dynamicDataInfo.getType();
        if (type != 3 && type != 4) {
            m80545n0(dynamicDataInfo, openType);
        } else {
            m80536e0(dynamicDataInfo.getData());
        }
    }

    /* renamed from: T */
    public void m80525T(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m80556y0(dynamicDataInfo, true);
        } else if (type == 2) {
            m80557z0(dynamicDataInfo.getCreateId(), true);
        }
    }

    /* renamed from: W */
    public void m80528W(DynamicDataInfo dataInfo) {
        if (dataInfo.getNote() == null) {
            return;
        }
        C32825f.m133578j().m133593l(this.f74993a.getContext().getApplicationContext(), dataInfo.getNote().getCid()).observe(this.f74993a, new h());
    }

    /* renamed from: Y */
    public final void m80530Y(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            int circleId = dynamicDataInfo.getTopic().getCircleId();
            if (circleId > 0) {
                C14125v.m54296k(this.f74993a.getContext(), circleId + "", null, dynamicDataInfo.getTopic().getCircleName());
                return;
            }
            return;
        }
        if (type == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            if (note.getParent() != null && note.getParent().getCategory() == 5) {
                m80546o0(dynamicDataInfo);
                return;
            }
            m80531Z(note.getNotebookCid(), note.getNotebookName() + "(" + note.getCreaterName() + ")");
            return;
        }
        if (type == 5) {
            m80546o0(dynamicDataInfo);
        }
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: b */
    public void mo67083b(DynamicDataInfo dynamicDataInfo) {
        m80525T(dynamicDataInfo);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: e */
    public void mo67086e(DynamicDataInfo mNoteInfo) {
        m80539h0(mNoteInfo);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: f */
    public void mo67087f(DynamicDataInfo dynamicDataInfo) {
        m80530Y(dynamicDataInfo);
    }

    /* renamed from: f0 */
    public final void m80537f0(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getNote() == null) {
            return;
        }
        m80555x0(dynamicDataInfo, dynamicDataInfo.getNote().getCreaterPuid(), 1);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: h */
    public void mo67089h(String notebookCid, String notebookName) {
        m80531Z(notebookCid, notebookName);
    }

    /* renamed from: i0 */
    public void m80540i0(View v11, int position) {
        if (!C33960f.m137133i()) {
            Object objMo80456a = this.f74995c.m80424s().mo80456a(position);
            if (objMo80456a instanceof DynamicDataInfo) {
                m80523G0((DynamicDataInfo) objMo80456a, 1);
            } else if (objMo80456a instanceof DynamicRecommend) {
                m80548q0((DynamicRecommend) objMo80456a);
            } else if (objMo80456a instanceof DynamicRecommendList) {
                return;
            }
            if (!C33960f.m137127c(this.f75001i)) {
                EventBus.getDefault().post(new C33064b(this.f74993a.getContext()));
            }
            InterfaceC0162b interfaceC0162b = this.f75000h;
            if (interfaceC0162b != null) {
                interfaceC0162b.mo914w8();
            }
        }
    }

    /* renamed from: l0 */
    public final void m80543l0(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            new CustomerDialog(this.f74993a.getContext()).m24858C("话题删除后将无法恢复！\n确认删除？").m24862G(C8207R.string.Timeline_code_Cancel, null).m24867L(C8207R.string.gTimeline_Delete, new l(dynamicDataInfo)).show();
        } else if (type == 2) {
            new CustomerDialog(this.f74993a.getContext()).m24883z(C8207R.string.note_deletenoteinfo).m24862G(C8207R.string.Timeline_code_Cancel, null).m24867L(C8207R.string.gTimeline_Delete, new m(dynamicDataInfo)).show();
        }
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: n */
    public void mo67095n(DynamicDataInfo mNoteInfo) {
        m80541j0(mNoteInfo);
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: o */
    public void mo67096o(DynamicDataInfo dynamicDataInfo) {
        m80543l0(dynamicDataInfo);
    }

    /* renamed from: q0 */
    public final void m80548q0(DynamicRecommend dynamicRecommend) {
        int id2;
        int type = dynamicRecommend.getType();
        if (type == 1) {
            DynamicTopic dynamicTopic = dynamicRecommend.getDynamicTopic();
            if (dynamicTopic != null) {
                Group group = new Group();
                group.setId(dynamicTopic.getCircleId() + "");
                group.setName(dynamicTopic.getCircleName());
                Topic topic = new Topic();
                topic.setId((long) dynamicTopic.getId());
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                topicArgsBean.setExtraFrom(C10883e.f36814A);
                C14108f0.m54197h().m54217p(this.f74993a.getContext(), topicArgsBean);
                Bundle bundle = new Bundle();
                bundle.putLong("topicId", dynamicTopic.getId());
                bundle.putString("groupId", dynamicTopic.getCircleId() + "");
                bundle.putString(C14164z.f48667f, dynamicTopic.getCircleName());
                bundle.putInt("from", 5);
                bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                Intent intent = new Intent(this.f74993a.getContext(), (Class<?>) TopicBodyActivity.class);
                intent.putExtra("args", bundle);
                this.f74993a.startActivityForResult(intent, 0);
                return;
            }
            return;
        }
        if (type == 4) {
            DynamicNote dynamicNote = dynamicRecommend.getDynamicNote();
            if (dynamicNote != null) {
                Intent intent2 = new Intent(this.f74993a.getContext(), (Class<?>) ShowNoteActivity.class);
                intent2.putExtra("noteId", dynamicNote.getCid() + "");
                intent2.putExtra(C10883e.f36843a, C10883e.f36814A);
                intent2.putExtra("canClickTitle", true);
                intent2.putExtra("createrPuId", dynamicRecommend.getPuid());
                intent2.putExtra("notebookCid", dynamicNote.getNotebookCid());
                if (TextUtils.isEmpty(dynamicNote.getNotebookName())) {
                    dynamicNote.setNotebookName(this.f74993a.getString(C8207R.string.comment_root_folder));
                }
                intent2.putExtra("notebookName", dynamicNote.getNotebookName());
                this.f74993a.startActivity(intent2);
                return;
            }
            return;
        }
        if (type == 5) {
            DynamicGroup dynamicGroup = dynamicRecommend.getDynamicGroup();
            if (dynamicGroup != null && (id2 = dynamicGroup.getId()) > 0) {
                C14125v.m54296k(this.f74993a.getContext(), id2 + "", null, dynamicGroup.getName());
                return;
            }
            return;
        }
        if (type == 100000001) {
            DynamicSubject dynamicSubject = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject != null) {
                m80536e0(dynamicSubject);
                return;
            }
            return;
        }
        if (type == 100000006) {
            DynamicSubject dynamicSubject2 = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject2 != null) {
                m80536e0(dynamicSubject2);
                return;
            }
            return;
        }
        if (type == 200000001) {
            DynamicPersonInfo dynamicPersonInfo = dynamicRecommend.getDynamicPersonInfo();
            this.f74993a.startActivity(C24702w.m101054a(this.f74993a.getContext(), dynamicPersonInfo.getPuid() + ""));
        }
    }

    /* renamed from: s0 */
    public final void m80550s0(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m80552u0(dynamicDataInfo.getTopic());
        } else if (type == 2) {
            m80551t0(dynamicDataInfo.getNote());
        }
    }

    /* renamed from: t0 */
    public final void m80551t0(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(null, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(null, noteInfo.getCid());
        }
        if (noteInfo.getIsPraise() == 0) {
            noteInfo.setIsPraise(1);
            noteInfo.setPraise_count(noteInfo.getPraise_count() + 1);
            noteInfo.addS_praisecount(1);
        } else {
            noteInfo.setIsPraise(0);
            noteInfo.setPraise_count(noteInfo.getPraise_count() - 1);
            noteInfo.delS_praisecount(1);
        }
        this.f74995c.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f74993a.getContext());
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this.f74993a, strM86830Q, new j(noteInfo));
    }

    /* renamed from: u0 */
    public final void m80552u0(Topic4Newest topic4Newest) {
        String strM86858S;
        if (topic4Newest.getIsPraise() == 0) {
            strM86858S = C21883s.m86883Ta(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        } else {
            strM86858S = C21883s.m86858S(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        }
        C14168f0 c14168f0 = new C14168f0(this.f74993a.getContext());
        C14133d0.m54344a().m54350g(true, NotifyFrom.TOPICBODY, topic4Newest);
        c14168f0.m54600d(this.f74993a, strM86858S, new k(topic4Newest));
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: w */
    public void mo67104w(DynamicDataInfo mNoteInfo) {
        if (mNoteInfo.getNote() != null && mNoteInfo.getNote().getParent() != null && mNoteInfo.getNote().getParent().getCategory() == 5) {
            m80546o0(mNoteInfo);
            return;
        }
        String notebookCid = mNoteInfo.getNote().getNotebookCid();
        if (C26117w.m106867s(notebookCid)) {
            return;
        }
        C32825f.m133578j().m133594m(this.f74993a.getContext().getApplicationContext(), notebookCid).observe(this.f74993a, new i(mNoteInfo));
    }

    /* renamed from: H0 */
    public void m80524H0() {
    }

    @Override // com.chaoxing.mobile.note.C17328d
    /* renamed from: x */
    public void mo67105x(DynamicDataInfo mNoteInfo, View v11) {
    }
}
