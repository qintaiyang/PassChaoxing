package com.chaoxing.mobile.note.p238ui;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.bean.SubjectSettings;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.manager.C8725h3;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerDetailDialog;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.mobile.webapp.preload.task.C23293a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import ml.C37777n;
import ne.C37914j;
import o40.C38092b;
import org.json.JSONException;
import org.json.JSONObject;
import p1099xu.AbstractC41484a;
import p862pp.C39124d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18561s1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public C17328d f67158c;

    /* renamed from: f */
    public C24207u f67161f;

    /* renamed from: d */
    public String f67159d = "";

    /* renamed from: e */
    public String f67160e = "";

    /* renamed from: g */
    public boolean f67162g = false;

    /* renamed from: h */
    public boolean f67163h = false;

    /* renamed from: i */
    public boolean f67164i = false;

    /* renamed from: j */
    public boolean f67165j = false;

    /* renamed from: k */
    public ArrayList<DynamicDataInfo> f67166k = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67167a;

        public a(final DynamicDataInfo val$mNoteInfo) {
            this.f67167a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67085d(this.f67167a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67169a;

        public b(final DynamicDataInfo val$mNoteInfo) {
            this.f67169a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26117w.m106852d(this.f67169a.getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                if (C18561s1.this.f67158c != null) {
                    C18561s1.this.f67158c.mo67104w(this.f67169a);
                }
            } else if (C26117w.m106867s(this.f67169a.getNote().getNotebookCid()) && C26117w.m106867s(this.f67169a.getNote().getJumpType())) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67087f(this.f67169a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67171a;

        public c(final DynamicDataInfo val$mNoteInfo) {
            this.f67171a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67080A(this.f67171a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67173a;

        public d(final DynamicDataInfo val$mNoteInfo) {
            this.f67173a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67094m(this.f67173a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67175a;

        public e(final DynamicDataInfo val$mNoteInfo) {
            this.f67175a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67107z(this.f67175a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67177a;

        public f(final DynamicDataInfo val$mNoteInfo) {
            this.f67177a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67088g(this.f67177a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67179a;

        public g(final DynamicDataInfo val$mNoteInfo) {
            this.f67179a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67105x(this.f67179a, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f67181a;

        public h(final LastReply val$lastReply) {
            this.f67181a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String str;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f67181a.getPuid() > 0) {
                str = this.f67181a.getPuid() + "";
            } else {
                str = null;
            }
            v11.getContext().startActivity(C24702w.m101055b(v11.getContext(), str, this.f67181a.getUid() + ""));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f67183a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f67184b;

        public i(final NoteInfo val$noteInfo, final DynamicDataInfo val$dynamicDataInfo) {
            this.f67183a = val$noteInfo;
            this.f67184b = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26117w.m106867s(this.f67183a.getNotebookCid()) && C26117w.m106867s(this.f67183a.getJumpType())) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67087f(this.f67184b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s1$j */
    public class j implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67186a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f67187b;

        public j(final DynamicDataInfo val$dynamicDataInfo, final BaseViewHolder val$baseViewHolder) {
            this.f67186a = val$dynamicDataInfo;
            this.f67187b = val$baseViewHolder;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            if (C18561s1.this.f67158c == null) {
                return true;
            }
            C18561s1.this.f67158c.mo67099r(this.f67186a, this.f67187b.m18688t(C8207R.id.container));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f67189a;

        public k(final NoteInfo val$noteInfo) {
            this.f67189a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), this.f67189a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f67191a;

        public l(final NoteInfo val$noteInfo) {
            this.f67191a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getContext().startActivity(C24702w.m101054a(v11.getContext(), this.f67191a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f67193a;

        public m(final NoteInfo val$noteInfo) {
            this.f67193a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f67193a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f67193a.getCid());
            bundle.putInt(C37777n.f139418q, this.f67193a.getReadPersonCount());
            bundle.putString("s_readcount", this.f67193a.getS_readcount());
            C8107h.m31046a(C18561s1.this.f150820a, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67195a;

        /* renamed from: b */
        public final /* synthetic */ boolean f67196b;

        public n(final DynamicDataInfo val$dataInfo, final boolean val$isFocus) {
            this.f67195a = val$dataInfo;
            this.f67196b = val$isFocus;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67084c(this.f67195a, !this.f67196b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s1$o */
    public class o implements InterfaceC39432g<Result<Integer>> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67198a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f67199b;

        /* renamed from: c */
        public final /* synthetic */ int f67200c;

        /* renamed from: d */
        public final /* synthetic */ boolean f67201d;

        public o(final DynamicDataInfo val$dynamicDataInfo, final BaseViewHolder val$baseViewHolder, final int val$openState, final boolean val$showNotebookName) {
            this.f67198a = val$dynamicDataInfo;
            this.f67199b = val$baseViewHolder;
            this.f67200c = val$openState;
            this.f67201d = val$showNotebookName;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Result<Integer> result) throws Exception {
            int i11;
            Integer data = result.getData();
            if (C26117w.m106852d(C8725h3.m33459d().m33462c(), this.f67198a.getNote().getCid())) {
                i11 = 0;
            } else if (data != null && (data.intValue() == 1 || data.intValue() == 3)) {
                i11 = 2;
            } else {
                i11 = -1;
            }
            C18561s1.this.m72917A(this.f67199b, i11, this.f67200c, this.f67201d, this.f67198a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.s1$p */
    public class p implements InterfaceC34336c0<Result<Integer>> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67203a;

        public p(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67203a = val$dynamicDataInfo;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Result<Integer>> emitter) throws Exception {
            Integer numValueOf = Integer.valueOf(C17337i.m67293t(C18561s1.this.f150820a).m67338z(this.f67203a.getNote().getCid()));
            Result<Integer> result = new Result<>();
            result.setData(numValueOf);
            emitter.onNext(result);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.s1$q */
    public class q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67205a;

        public q(final DynamicDataInfo val$mNoteInfo) {
            this.f67205a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18561s1.this.f67158c != null) {
                C18561s1.this.f67158c.mo67106y(this.f67205a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: j */
    private int m72914j(DynamicDataInfo mNoteInfo) {
        for (int i11 = 0; i11 < this.f67166k.size(); i11++) {
            DynamicDataInfo dynamicDataInfo = this.f67166k.get(i11);
            if (dynamicDataInfo.getType() == mNoteInfo.getType()) {
                if (dynamicDataInfo.getType() == 1) {
                    Topic4Newest topic = dynamicDataInfo.getTopic();
                    Topic4Newest topic2 = mNoteInfo.getTopic();
                    if (topic != null && topic2 != null && topic.getId() == topic2.getId()) {
                        return i11;
                    }
                } else if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    NoteInfo note2 = mNoteInfo.getNote();
                    if (note != null && note2 != null && C26117w.m106852d(note.getCid(), note2.getCid())) {
                        return i11;
                    }
                } else if (dynamicDataInfo.getType() == 5) {
                    NoteBook notebook = dynamicDataInfo.getNotebook();
                    NoteBook notebook2 = mNoteInfo.getNotebook();
                    if (notebook != null && notebook2 != null && C26117w.m106852d(notebook.getCid(), notebook2.getCid())) {
                        return i11;
                    }
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    /* renamed from: v */
    private void m72916v(BaseViewHolder baseViewHolder, DynamicDataInfo mNoteInfo) {
        baseViewHolder.m18688t(C8207R.id.rlCheckContainer).setOnClickListener(new q(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.tvAddFriend).setOnClickListener(new a(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setOnClickListener(new b(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlPraise).setOnClickListener(new c(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new d(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlShare).setOnClickListener(new e(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.llComment).setOnClickListener(new f(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.ivDown).setOnClickListener(new g(mNoteInfo));
    }

    /* renamed from: B */
    public void m72918B(String tag) {
        this.f67159d = tag;
    }

    /* renamed from: C */
    public void m72919C(String title_type) {
        this.f67160e = title_type;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_share_dynamic_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return ShareDynamicListAdapterNew.f65318P0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        if (parcelable instanceof DynamicDataInfo) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
            this.f67161f = C24207u.m98746M(this.f150820a);
            if (dynamicDataInfo.getNote() != null) {
                m72932w(dynamicDataInfo, baseViewHolder);
            }
        }
    }

    /* renamed from: k */
    public final int m72922k(List<Attachment> attachments) {
        Object obj = this.f150820a;
        String strMo31697D5 = null;
        InterfaceC10884f interfaceC10884f = obj instanceof InterfaceC10884f ? (InterfaceC10884f) obj : null;
        if (interfaceC10884f != null) {
            strMo31697D5 = interfaceC10884f.mo31697D5();
            if (strMo31697D5.contains(",")) {
                strMo31697D5 = strMo31697D5.split(",")[0];
            }
        }
        int i11 = -1;
        if (attachments != null && !attachments.isEmpty()) {
            for (int i12 = 0; i12 < attachments.size(); i12++) {
                Attachment attachment = attachments.get(i12);
                if (attachment != null && attachment.getAttachmentType() > 0) {
                    if (!C26117w.m106867s(strMo31697D5)) {
                        String strM31747b = C8280a.m31747b(attachment);
                        if (C26117w.m106867s(strM31747b) || !strM31747b.contains(strMo31697D5)) {
                            i11 = 0;
                        }
                    }
                    return i12;
                }
            }
        }
        return i11;
    }

    /* renamed from: l */
    public final void m72923l(BaseViewHolder baseViewHolder) {
        baseViewHolder.m18655C(C8207R.id.ivAttention, false);
        baseViewHolder.m18679a0(C8207R.id.ivDown, true);
        baseViewHolder.m18655C(C8207R.id.tvPrivateNote, false);
        baseViewHolder.m18679a0(C8207R.id.rlReply, true);
        baseViewHolder.m18679a0(C8207R.id.rlPraise, true);
        baseViewHolder.m18655C(C8207R.id.iv_icon, false);
        baseViewHolder.m18655C(C8207R.id.tv_notebook, false);
        baseViewHolder.m18655C(C8207R.id.tv_unit, false);
        baseViewHolder.m18655C(C8207R.id.tvAddFriend, false);
        baseViewHolder.m18655C(C8207R.id.tvRecommend, false);
        baseViewHolder.m18679a0(C8207R.id.ll_buttom_rlayout, true);
        baseViewHolder.m18679a0(C8207R.id.ll_unit, true);
        baseViewHolder.m18679a0(C8207R.id.rl_icon, true);
        baseViewHolder.m18679a0(C8207R.id.view_forward_info, true);
        baseViewHolder.m18679a0(C8207R.id.tv_time, true);
        baseViewHolder.m18679a0(C8207R.id.rlContent, true);
        baseViewHolder.m18655C(C8207R.id.tvReadCount, false);
        if (this.f67162g) {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, true);
        } else {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, false);
        }
    }

    /* renamed from: m */
    public final void m72924m(String imageUrl, ImageView ivAvatar) {
        C26119y.m106942q(this.f150820a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: n */
    public final ArrayList<Attachment> m72925n(ArrayList<Attachment> listAttachment) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        if (listAttachment != null && !listAttachment.isEmpty()) {
            Iterator<Attachment> it = listAttachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next != null && next.getAttachmentType() > 0) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public void m72926p(boolean choiceModel) {
        this.f67162g = choiceModel;
    }

    /* renamed from: q */
    public void m72927q(C17328d contentItemListener) {
        this.f67158c = contentItemListener;
    }

    /* renamed from: r */
    public final void m72928r(boolean isFocus, BaseViewHolder baseViewHolder, DynamicDataInfo dataInfo) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_focus);
        if (isFocus) {
            textView.setText(this.f150820a.getString(C8207R.string.user_Focused));
            textView.setTextColor(Color.parseColor("#CCCCCC"));
            textView.setBackgroundResource(C8207R.drawable.bg_home_focus_yes);
        } else {
            textView.setText("+" + this.f150820a.getString(C8207R.string.user_unFocus));
            textView.setTextColor(Color.parseColor(WheelView.f45509w));
            textView.setBackgroundResource(C8207R.drawable.bg_home_focus_no);
        }
        textView.setVisibility(0);
        baseViewHolder.m18688t(C8207R.id.tv_focus).setOnClickListener(new n(dataInfo, isFocus));
    }

    /* renamed from: t */
    public final void m72930t(LastReply lastReply, BaseViewHolder baseViewHolder) {
        if (lastReply == null) {
            baseViewHolder.m18655C(C8207R.id.llComment, false);
            baseViewHolder.m18655C(C8207R.id.bottomLine, false);
            return;
        }
        baseViewHolder.m18679a0(C8207R.id.llComment, true);
        baseViewHolder.m18679a0(C8207R.id.bottomLine, true);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvCommentName);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvCommentTime);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tvComment);
        textView.setText(lastReply.getName() + ": ");
        textView.setOnClickListener(new h(lastReply));
        if (C26117w.m106867s(lastReply.getContent())) {
            textView3.setText("[图片]");
        } else {
            textView3.setText(SmileUtils.getSmiledText(this.f150820a, (CharSequence) lastReply.getContent(), true));
        }
        textView2.setText(C22785o0.m91436c(lastReply.getTime(), this.f150820a));
    }

    /* renamed from: u */
    public void m72931u(ArrayList<DynamicDataInfo> listSelected) {
        this.f67166k = listSelected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* renamed from: w */
    public final void m72932w(DynamicDataInfo dynamicDataInfo, BaseViewHolder baseViewHolder) {
        View view;
        TextView textView;
        boolean z11;
        View view2;
        View view3;
        TextView textView2;
        NoteInfo noteInfo;
        View view4;
        boolean z12;
        int i11;
        int i12;
        View view5;
        View view6;
        TextView textView3;
        ?? r72;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        int i14;
        int i15;
        int i16;
        View view7;
        Resources resources;
        int i17;
        int iM72922k;
        NoteInfo note = dynamicDataInfo.getNote();
        int recommend = dynamicDataInfo.getRecommend();
        m72923l(baseViewHolder);
        baseViewHolder.m18679a0(C8207R.id.ivAvatar, true);
        baseViewHolder.m18655C(C8207R.id.ga_avatar, false);
        baseViewHolder.m18655C(C8207R.id.tv_creator2, false);
        if (m72914j(dynamicDataInfo) < 0) {
            baseViewHolder.m18654B(C8207R.id.cb_selected, false);
        } else {
            baseViewHolder.m18654B(C8207R.id.cb_selected, true);
        }
        TextView textView4 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_creator);
        TextView textView5 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_Note_Topic);
        TextView textView6 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_title);
        TextView textView7 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_content);
        TextView textView8 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_time);
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.m18688t(C8207R.id.ivAvatar);
        StatisUserDataView statisUserDataView = (StatisUserDataView) baseViewHolder.m18688t(C8207R.id.userFlower);
        DynamicItemImageAndVideoLayout dynamicItemImageAndVideoLayout = (DynamicItemImageAndVideoLayout) baseViewHolder.m18688t(C8207R.id.vg_images);
        TextView textView9 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReadCount);
        TextView textView10 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_Folder);
        TextView textView11 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_notebook);
        TextView textView12 = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraise);
        TextView textView13 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivPraise);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.view);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.llRight);
        View viewM18688t3 = baseViewHolder.m18688t(C8207R.id.ll_Note_Topic);
        View viewM18688t4 = baseViewHolder.m18688t(C8207R.id.iv_icon_private);
        ImageView imageView2 = (ImageView) baseViewHolder.m18688t(C8207R.id.iv_private);
        View viewM18688t5 = baseViewHolder.m18688t(C8207R.id.tvAddFriend);
        View viewM18688t6 = baseViewHolder.m18688t(C8207R.id.ivDown);
        View viewM18688t7 = baseViewHolder.m18688t(C8207R.id.iv_icon);
        TextView textView14 = (TextView) baseViewHolder.m18688t(C8207R.id.tvRecommend);
        textView14.setVisibility(8);
        textView14.setText(C8207R.string.btn_Recommend_text);
        TextView textView15 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_unit);
        View viewM18688t8 = baseViewHolder.m18688t(C8207R.id.rlContent);
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.view_forward_info);
        textView11.setVisibility(8);
        textView4.setVisibility(0);
        textView4.setMaxEms(6);
        baseViewHolder.m18655C(C8207R.id.ivAttention, false);
        baseViewHolder.m18655C(C8207R.id.tv_focus, false);
        viewM18688t6.setVisibility(8);
        if (!C26117w.m106867s(this.f67159d) && (this.f67159d.equals(UserFlowerDetailDialog.f77516A) || this.f67159d.equals("note") || this.f67159d.equals("topic"))) {
            baseViewHolder.m18679a0(C8207R.id.llRight, true);
            baseViewHolder.m18655C(C8207R.id.view, false);
            baseViewHolder.m18655C(C8207R.id.iv_icon, false);
            textView5.setText(m72913i(note.getNotebookName()));
            baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setOnClickListener(new i(note, dynamicDataInfo));
        }
        String content = note.getContent();
        String strM72915o = m72915o(note.getTitle());
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM18688t8.getLayoutParams();
        if (C26117w.m106865q(strM72915o)) {
            view = viewM18688t6;
            textView6.setVisibility(8);
            z11 = false;
            layoutParams.topMargin = 0;
            textView = textView5;
        } else {
            view = viewM18688t6;
            textView6.setVisibility(0);
            textView = textView5;
            layoutParams.topMargin = (int) C6514d.m23592a(this.f150820a, 10.0f);
            C22796u.m91480g(textView6, strM72915o);
            z11 = true;
        }
        if (TextUtils.isEmpty(content)) {
            textView7.setVisibility(8);
            viewM18688t8.setVisibility(8);
        } else {
            textView7.setVisibility(0);
            textView10.setVisibility(8);
            String strM72915o2 = m72915o(content);
            if (C26117w.m106867s(strM72915o2)) {
                textView7.setVisibility(8);
                viewM18688t8.setVisibility(8);
            } else {
                C22796u.m91480g(textView7, strM72915o2);
                z11 = true;
            }
        }
        ArrayList<NoteImage> imgs = note.getImgs();
        ArrayList<Attachment> attachment = note.getAttachment();
        if (attachment != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>(attachment);
            z11 = z11 || !arrayList.isEmpty();
            attachment = arrayList;
        }
        if (C26117w.m106867s(note.getTag())) {
            dynamicItemImageAndVideoLayout.setTagType(0);
        } else {
            try {
                dynamicItemImageAndVideoLayout.setTagType(new JSONObject(note.getTag()).optInt("type"));
            } catch (JSONException unused) {
            }
        }
        dynamicItemImageAndVideoLayout.m74132m(imgs, note.getImgs_size(), attachment, z11);
        if (this.f67163h || ((imgs == null || imgs.isEmpty()) && (attachment == null || attachment.isEmpty()))) {
            textView6.setMaxLines(3);
            textView7.setMaxLines(5);
        } else {
            textView6.setMaxLines(2);
            textView7.setMaxLines(3);
        }
        dynamicItemImageAndVideoLayout.setOnOperateItemCallbacks(new j(dynamicDataInfo, baseViewHolder));
        if (attachment == null || attachment.isEmpty() || (iM72922k = m72922k(attachment)) < 0) {
            attachmentViewLayout.setVisibility(8);
        } else {
            boolean z16 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), note.getCreaterPuid());
            attachmentViewLayout.setCurrentId(note.getCid());
            attachmentViewLayout.setFrom(C10883e.f36851e);
            attachmentViewLayout.setVisibility(0);
            if (C26117w.m106852d(note.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(iM72922k));
            }
            attachmentViewLayout.m31948n(attachment, iM72922k);
            C17351f.m67375k(attachmentViewLayout, z16);
        }
        textView4.setText(note.getCreaterName());
        textView4.setOnClickListener(new k(note));
        textView8.setText(C22785o0.m91435b(note.getUpdateTime()));
        circleImageView.setOnClickListener(new l(note));
        statisUserDataView.setVisibility(8);
        if (C26117w.m106852d(note.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) && note.isShowReadCount()) {
            textView9.setVisibility(0);
            textView9.setText(this.f150820a.getResources().getString(C8207R.string.topiclist_code_Read) + note.getS_readcount());
            if (note.getCanClickReadCount() == 1) {
                resources = this.f150820a.getResources();
                i17 = C8207R.color.chaoxing_blue;
            } else {
                resources = this.f150820a.getResources();
                i17 = C25727R.color.color_999999;
            }
            textView9.setTextColor(resources.getColor(i17));
            textView9.setOnClickListener(new m(note));
        } else {
            textView9.setVisibility(8);
            textView9.setOnClickListener(null);
        }
        m72924m(note.getCreaterPic(), circleImageView);
        m72930t(note.getLastReply(), baseViewHolder);
        if (note.getIsPraise() == 0) {
            imageView.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            imageView.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (note.isShowPraiseCount2()) {
            textView12.setText(note.getShowSpraisecount());
        } else {
            textView12.setText(C8207R.string.topic_like);
        }
        m72929s(note, baseViewHolder);
        if (note.isShowReplyCount()) {
            textView13.setText(note.getS_replycount());
        } else {
            textView13.setText(C8207R.string.topic_review);
        }
        if (C26117w.m106852d(note.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            if (note.isCooperateNote() && note.getEditStatus() != 3 && note.getEditStatus() != 5) {
                C39124d.m159282d().m159283b(new C23293a(note.getCid(), note.getVersion(), note.isCooperateNote()));
            }
            if (C26117w.m106852d(this.f67160e, "10")) {
                view3 = viewM18688t2;
                i16 = 8;
                view3.setVisibility(8);
                view2 = viewM18688t;
                i15 = 0;
                view2.setVisibility(0);
            } else {
                view2 = viewM18688t;
                view3 = viewM18688t2;
                i15 = 0;
                i16 = 8;
                view3.setVisibility(0);
                view2.setVisibility(8);
            }
            View view8 = viewM18688t3;
            view8.setVisibility(i15);
            viewM18688t7.setVisibility(i16);
            if (note.getParent() == null || note.getParent().getCategory() != 5) {
                View view9 = viewM18688t4;
                textView2 = textView;
                imageView2.setImageResource(C8207R.drawable.ic_private_dynamic);
                if (note.getOpenedState() == 0) {
                    view9.setVisibility(0);
                } else if (note.getOpenedState() == 2) {
                    view9.setVisibility(8);
                } else {
                    view9.setVisibility(8);
                }
                textView2.setText(m72913i(C26117w.m106867s(note.getNotebookCid()) ? "根目录" : note.getNotebookName()));
                view7 = view9;
            } else {
                View view10 = viewM18688t4;
                view10.setVisibility(i15);
                imageView2.setImageResource(C8207R.drawable.ic_dynamic_subject_right);
                textView2 = textView;
                textView2.setText(m72913i(C26117w.m106867s(note.getParent().getCid()) ? "根目录" : note.getParent().getName()));
                view7 = view10;
            }
            noteInfo = note;
            view6 = view8;
            view5 = view7;
        } else {
            view2 = viewM18688t;
            view3 = viewM18688t2;
            View view11 = viewM18688t3;
            View view12 = viewM18688t4;
            textView2 = textView;
            noteInfo = note;
            C39124d.m159282d().m159283b(new C23293a(note.getCid(), noteInfo.getVersion(), noteInfo.isCooperateNote()));
            boolean zM98822j0 = this.f67161f.m98822j0(noteInfo.getCreaterPuid());
            if (zM98822j0 || !(C26117w.m106852d(this.f67160e, "13") || this.f67165j)) {
                view4 = viewM18688t5;
                z12 = 0;
                i11 = 8;
                view4.setVisibility(8);
            } else {
                view4 = viewM18688t5;
                z12 = 0;
                view4.setVisibility(0);
                i11 = 8;
            }
            if (this.f67164i) {
                view4.setVisibility(i11);
                m72928r(zM98822j0, baseViewHolder, dynamicDataInfo);
            } else {
                baseViewHolder.m18655C(C8207R.id.tv_focus, z12);
                baseViewHolder.m18688t(C8207R.id.tv_focus).setOnClickListener(null);
            }
            if (C26117w.m106852d(this.f67160e, "10")) {
                view3.setVisibility(8);
                view2.setVisibility(z12 ? 1 : 0);
                if (!C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    view.setVisibility(z12 ? 1 : 0);
                }
                String schoolname = noteInfo.getSchoolname();
                if (!C26117w.m106867s(schoolname) && !C26117w.m106852d(schoolname, "超星集团")) {
                    textView15.setVisibility(8);
                    textView15.setText(schoolname);
                }
                i12 = 0;
            } else {
                view3.setVisibility(z12 ? 1 : 0);
                view2.setVisibility(8);
                i12 = z12;
            }
            if (noteInfo.getParent() != null && noteInfo.getParent().getCategory() == 5 && C26117w.m106867s(noteInfo.getJumpType())) {
                view11.setVisibility(i12);
                view12.setVisibility(i12);
                imageView2.setImageResource(C8207R.drawable.ic_dynamic_subject_right);
                textView2.setText(m72913i(C26117w.m106867s(noteInfo.getParent().getCid()) ? "根目录" : noteInfo.getParent().getName()));
                view6 = view11;
                view5 = view12;
            } else {
                view12.setVisibility(8);
                imageView2.setImageResource(C8207R.drawable.ic_private_dynamic);
                view11.setVisibility(0);
                textView2.setText(m72913i(C26117w.m106867s(noteInfo.getNotebookName()) ? "" : noteInfo.getNotebookName()));
                view6 = view11;
                view5 = view12;
            }
        }
        if (recommend != 1 || C26117w.m106852d(this.f67160e, "10")) {
            textView3 = textView14;
            r72 = 0;
        } else {
            if (this.f67161f.m98822j0(noteInfo.getCreaterPuid())) {
                textView3 = textView14;
                i14 = 8;
                textView3.setVisibility(8);
                z15 = false;
            } else {
                textView3 = textView14;
                z15 = false;
                i14 = 8;
                textView3.setVisibility(0);
            }
            view3.setVisibility(i14);
            view2.setVisibility(z15 ? 1 : 0);
            r72 = z15;
        }
        if (C26117w.m106852d(this.f67160e, "12")) {
            baseViewHolder.m18655C(C8207R.id.ll_unit, r72);
            if (C26117w.m106867s(textView2.getText().toString())) {
                i13 = 8;
                view6.setVisibility(8);
                z13 = false;
            } else {
                view6.setVisibility(r72);
                z13 = true;
                i13 = 8;
            }
            textView3.setVisibility(i13);
        } else {
            i13 = 8;
            z13 = true;
        }
        if (noteInfo.getHideNotebook() == 1 && C26117w.m106867s(noteInfo.getJumpType())) {
            view6.setVisibility(i13);
            view5.setVisibility(i13);
            z14 = false;
        } else {
            z14 = z13;
        }
        if (this.f67164i) {
            view3.setVisibility(i13);
        }
        int iM33463e = C8725h3.m33459d().m33463e(dynamicDataInfo.getNote().getCid());
        if (iM33463e == -1) {
            m72920D(baseViewHolder, dynamicDataInfo, z14);
        } else {
            m72917A(baseViewHolder, iM33463e, dynamicDataInfo.getNote().getOpenedState(), z14, dynamicDataInfo);
        }
        m72916v(baseViewHolder, dynamicDataInfo);
    }

    /* renamed from: x */
    public void m72933x(boolean searchMode) {
        this.f67163h = searchMode;
    }

    /* renamed from: y */
    public void m72934y(boolean showAddFocus) {
        this.f67165j = showAddFocus;
    }

    /* renamed from: z */
    public void m72935z(boolean showFocus) {
        this.f67164i = showFocus;
    }

    /* renamed from: i */
    private String m72913i(String name) {
        if (!C26117w.m106867s(name) && name.length() > 10) {
            return name.substring(0, 10).concat(C35212b.f133044f);
        }
        return name;
    }

    /* renamed from: o */
    public static String m72915o(String str) {
        if (C26117w.m106867s(str)) {
            return "";
        }
        String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
        if (C26117w.m106867s(strTrim)) {
            return "";
        }
        return strTrim;
    }

    /* renamed from: A */
    public final void m72917A(BaseViewHolder baseViewHolder, int status, int openState, boolean showNotebookName, DynamicDataInfo dynamicDataInfo) {
        String jumpType;
        int hideNotebook;
        if (dynamicDataInfo.getNote() == null) {
            jumpType = "";
            hideNotebook = 0;
        } else {
            hideNotebook = dynamicDataInfo.getNote().getHideNotebook();
            jumpType = dynamicDataInfo.getNote().getJumpType();
        }
        if (status != 0 && status != 3) {
            if (status == 2) {
                if (showNotebookName) {
                    baseViewHolder.m18655C(C8207R.id.ll_Note_Topic, false);
                }
                baseViewHolder.m18679a0(C8207R.id.tvUploading, true);
                baseViewHolder.m18655C(C8207R.id.iv_icon_private, false);
                baseViewHolder.m18675W(C8207R.id.tvUploading, "未同步");
                return;
            }
            baseViewHolder.m18675W(C8207R.id.tvUploading, "");
            baseViewHolder.m18655C(C8207R.id.tvUploading, false);
            if (showNotebookName && (hideNotebook != 1 || !C26117w.m106867s(jumpType))) {
                baseViewHolder.m18679a0(C8207R.id.ll_Note_Topic, true);
            }
            if ((openState == 0 || (dynamicDataInfo.getNote() != null && dynamicDataInfo.getNote().getParent() != null && dynamicDataInfo.getNote().getParent().getCategory() == 5)) && hideNotebook != 1 && C26117w.m106867s(jumpType)) {
                baseViewHolder.m18679a0(C8207R.id.iv_icon_private, true);
                return;
            }
            return;
        }
        if (showNotebookName) {
            baseViewHolder.m18655C(C8207R.id.ll_Note_Topic, false);
        }
        baseViewHolder.m18679a0(C8207R.id.tvUploading, true);
        baseViewHolder.m18655C(C8207R.id.iv_icon_private, false);
        baseViewHolder.m18675W(C8207R.id.tvUploading, "同步中");
    }

    /* renamed from: D */
    public final void m72920D(BaseViewHolder baseViewHolder, DynamicDataInfo dynamicDataInfo, boolean showNotebookName) {
        int openedState = dynamicDataInfo.getNote().getOpenedState();
        if (C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            try {
                AbstractC34882z.create(new p(dynamicDataInfo)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new o(dynamicDataInfo, baseViewHolder, openedState, showNotebookName));
            } catch (Exception unused) {
            }
        } else {
            m72917A(baseViewHolder, -1, openedState, showNotebookName, dynamicDataInfo);
        }
    }

    /* renamed from: s */
    public final void m72929s(NoteInfo noteInfo, BaseViewHolder baseViewHolder) {
        SourceConfig sourceConfig;
        if (C26117w.m106867s(noteInfo.getTransInfo())) {
            baseViewHolder.m18655C(C8207R.id.tv_from, false);
            return;
        }
        Attachment attachmentM156009a = C37914j.m156009a(noteInfo.getTransInfo());
        if (attachmentM156009a != null) {
            if (attachmentM156009a.getAtt_note() != null) {
                String str = "来自" + attachmentM156009a.getAtt_note().getCreatorName() + "的笔记";
                baseViewHolder.m18679a0(C8207R.id.tv_from, true);
                baseViewHolder.m18675W(C8207R.id.tv_from, str);
                return;
            }
            if (attachmentM156009a.getAtt_topic() != null) {
                String str2 = "来自" + attachmentM156009a.getAtt_topic().getCreatorName() + "的话题";
                baseViewHolder.m18679a0(C8207R.id.tv_from, true);
                baseViewHolder.m18675W(C8207R.id.tv_from, str2);
                return;
            }
            if (attachmentM156009a.getAtt_subject() != null) {
                StringBuffer stringBuffer = new StringBuffer();
                AttSubject att_subject = attachmentM156009a.getAtt_subject();
                SubjectSettings settings = att_subject.getSettings();
                if (settings != null && (sourceConfig = settings.getSourceConfig()) != null) {
                    stringBuffer.append("来自");
                    if (!C26117w.m106867s(sourceConfig.getTeacherfactor())) {
                        stringBuffer.append(sourceConfig.getTeacherfactor());
                        stringBuffer.append("的");
                    }
                    if (!C26117w.m106867s(sourceConfig.getMagname())) {
                        stringBuffer.append(sourceConfig.getMagname());
                    }
                }
                if (!C26117w.m106867s(att_subject.getChapterTitle())) {
                    stringBuffer.append(Constants.COLON_SEPARATOR);
                    stringBuffer.append(att_subject.getChapterTitle());
                }
                if (!C26117w.m106867s(stringBuffer.toString())) {
                    baseViewHolder.m18679a0(C8207R.id.tv_from, true);
                    baseViewHolder.m18675W(C8207R.id.tv_from, stringBuffer.toString());
                    return;
                } else {
                    baseViewHolder.m18655C(C8207R.id.tv_from, false);
                    return;
                }
            }
            baseViewHolder.m18655C(C8207R.id.tv_from, false);
            return;
        }
        baseViewHolder.m18655C(C8207R.id.tv_from, false);
    }
}
