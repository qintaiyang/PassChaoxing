package com.chaoxing.mobile.note.p238ui;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import ml.C37777n;
import org.json.JSONException;
import org.json.JSONObject;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18558r1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public String f67069c = "";

    /* renamed from: d */
    public boolean f67070d = false;

    /* renamed from: e */
    public ArrayList<DynamicDataInfo> f67071e = new ArrayList<>();

    /* renamed from: f */
    public C17328d f67072f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.r1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f67073a;

        public a(final NoteBook val$noteBook) {
            this.f67073a = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", this.f67073a.getCid());
            bundle.putInt(C37777n.f139418q, this.f67073a.getReadCount());
            bundle.putString("s_readCount", this.f67073a.getS_readcount());
            C8107h.m31046a(C18558r1.this.f150820a, NoteBookReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.r1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67075a;

        public b(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67075a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18558r1.this.f67072f != null) {
                C18558r1.this.f67072f.mo67104w(this.f67075a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.r1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67077a;

        public c(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67077a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C18558r1.this.f67072f != null) {
                C18558r1.this.f67072f.mo67107z(this.f67077a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.r1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67079a;

        public d(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67079a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18558r1.this.f67072f != null) {
                C18558r1.this.f67072f.mo67080A(this.f67079a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.r1$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67081a;

        public e(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67081a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18558r1.this.f67072f != null) {
                C18558r1.this.f67072f.mo67094m(this.f67081a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: m */
    public final int m72850m(DynamicDataInfo mNoteInfo) {
        for (int i11 = 0; i11 < this.f67071e.size(); i11++) {
            DynamicDataInfo dynamicDataInfo = this.f67071e.get(i11);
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

    /* renamed from: o */
    public static String m72845o(String str) {
        String strReplaceAll;
        if (str != null) {
            strReplaceAll = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n");
            if (!C26117w.m106867s(strReplaceAll)) {
                strReplaceAll = Pattern.compile("(\\s)+").matcher(strReplaceAll.replaceAll("\n", "    ")).replaceAll("    ");
            }
        } else {
            strReplaceAll = "";
        }
        String strTrim = strReplaceAll.trim();
        return C26117w.m106867s(strTrim) ? "" : strTrim;
    }

    /* renamed from: A */
    public final void m72846A(final NoteBook noteBook, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvName);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvAuthor);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_creator);
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.m18688t(C8207R.id.ivAvatar);
        CircleImageView circleImageView2 = (CircleImageView) baseViewHolder.m18688t(C8207R.id.ivHeji);
        textView3.setText(noteBook.getCreaterName());
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C18558r1.m72841f(this.f67040a, noteBook, view);
            }
        });
        m72851n(noteBook.getCreaterPic(), circleImageView);
        circleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C18558r1.m72843h(this.f67063a, noteBook, view);
            }
        });
        C26119y.m106942q(this.f150820a, noteBook.getLogo(), circleImageView2, C8207R.drawable.icon_note_heji_default_logo);
        textView.setText(m72849l(noteBook.getName()));
        String authorName = noteBook.getAuthorName();
        if (C26117w.m106867s(authorName) && !C26117w.m106867s(noteBook.getTag())) {
            try {
                authorName = new JSONObject(noteBook.getTag()).optString(C17342n.f61919C);
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        }
        if (C26117w.m106867s(authorName)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(m72849l(authorName));
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_heji;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return ShareDynamicListAdapterNew.f65322Y0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        if (parcelable instanceof DynamicDataInfo) {
            m72854r(baseViewHolder, parcelable);
        }
    }

    /* renamed from: l */
    public final String m72849l(String text) {
        InterfaceC10884f interfaceC10884f;
        String[] strArrSplit;
        Object obj = this.f150820a;
        if (!(obj instanceof InterfaceC10884f) || (interfaceC10884f = (InterfaceC10884f) obj) == null) {
            return text;
        }
        String strMo31697D5 = interfaceC10884f.mo31697D5();
        if (C26117w.m106867s(strMo31697D5) || !text.contains(strMo31697D5) || (strArrSplit = m72845o(text).split(strMo31697D5)) == null || strArrSplit.length < 1) {
            return text;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (i11 == 0) {
                String str = strArrSplit[0];
                if (str.length() > 50) {
                    sb2.append(C35212b.f133044f);
                    sb2.append(str.substring(str.length() - 50));
                } else {
                    sb2.append(str);
                }
                sb2.append(strMo31697D5);
            } else {
                sb2.append(strArrSplit[i11]);
                if (i11 != strArrSplit.length - 1) {
                    sb2.append(strMo31697D5);
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: n */
    public final void m72851n(String imageUrl, CircleImageView imageView) {
        C26119y.m106942q(this.f150820a, imageUrl, imageView, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: p */
    public void m72852p(boolean choiceModel) {
        this.f67070d = choiceModel;
    }

    /* renamed from: q */
    public void m72853q(C17328d contentItemListener) {
        this.f67072f = contentItemListener;
    }

    /* renamed from: r */
    public void m72854r(BaseViewHolder baseViewHolder, Parcelable parcelable) {
        DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
        NoteBook notebook = dynamicDataInfo.getNotebook();
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_time);
        baseViewHolder.m18688t(C8207R.id.cover);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.vTag);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvTagTop);
        baseViewHolder.m18688t(C8207R.id.f152666top);
        baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setVisibility(0);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_Note_Topic);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.viewline1);
        baseViewHolder.m18688t(C8207R.id.line1).setVisibility(8);
        viewM18688t2.setVisibility(0);
        if (m72850m(dynamicDataInfo) < 0) {
            baseViewHolder.m18654B(C8207R.id.cb_selected, false);
        } else {
            baseViewHolder.m18654B(C8207R.id.cb_selected, true);
        }
        viewM18688t.setVisibility(0);
        if (notebook.getTop() == 1) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        if (notebook.getParent() != null) {
            textView3.setText(m72848k(notebook.getParent().getName()));
        } else {
            textView3.setText(C8207R.string.comment_root_folder);
        }
        m72858v(notebook, textView);
        m72846A(notebook, baseViewHolder);
        m72857u(notebook, baseViewHolder);
        m72859w(notebook, baseViewHolder);
        m72860x(notebook, baseViewHolder);
        if (this.f67070d) {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, true);
        } else {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, false);
        }
        m72856t(baseViewHolder, dynamicDataInfo);
    }

    /* renamed from: s */
    public void m72855s(ArrayList<DynamicDataInfo> listSelected) {
        this.f67071e = listSelected;
    }

    /* renamed from: t */
    public final void m72856t(BaseViewHolder baseViewHolder, final DynamicDataInfo dynamicDataInfo) {
        baseViewHolder.m18688t(C8207R.id.rlCheckContainer).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C18558r1.m72842g(this.f67017a, dynamicDataInfo, view);
            }
        });
        baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setOnClickListener(new b(dynamicDataInfo));
        baseViewHolder.m18688t(C8207R.id.rlShare).setOnClickListener(new c(dynamicDataInfo));
        baseViewHolder.m18688t(C8207R.id.rlPraise).setOnClickListener(new d(dynamicDataInfo));
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new e(dynamicDataInfo));
    }

    /* renamed from: u */
    public final void m72857u(NoteBook noteBook, BaseViewHolder baseViewHolder) {
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivPraise);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraise);
        if (noteBook.getIsPraise() == 0) {
            imageView.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            imageView.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (noteBook.isShowPraiseCount()) {
            textView.setText(C8207R.string.topic_like);
        } else {
            textView.setText(noteBook.getS_praisecount());
        }
    }

    /* renamed from: w */
    public final void m72859w(NoteBook noteBook, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReadCount);
        if (!C26117w.m106852d(noteBook.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
            return;
        }
        textView.setVisibility(0);
        if (noteBook.getReadCount() <= 0) {
            noteBook.setReadCount(1);
        }
        textView.setText(this.f150820a.getResources().getString(C8207R.string.topiclist_code_Read) + noteBook.getS_readcount());
        if (noteBook.isShowReadCount()) {
            textView.setOnClickListener(new a(noteBook));
        } else {
            textView.setVisibility(8);
            textView.setOnClickListener(null);
        }
    }

    /* renamed from: x */
    public final void m72860x(NoteBook noteBook, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        if (noteBook.isShowReplyCount()) {
            textView.setText(C8207R.string.topic_review);
        } else {
            textView.setText(noteBook.getS_replycount());
        }
    }

    /* renamed from: y */
    public void m72861y(String title_type) {
        this.f67069c = title_type;
    }

    /* renamed from: z */
    public String m72862z(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: f */
    public static /* synthetic */ void m72841f(C18558r1 c18558r1, NoteBook noteBook, View view) {
        c18558r1.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c18558r1.f150820a.startActivity(C24702w.m101054a(c18558r1.f150820a, noteBook.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g */
    public static /* synthetic */ void m72842g(C18558r1 c18558r1, DynamicDataInfo dynamicDataInfo, View view) {
        c18558r1.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C17328d c17328d = c18558r1.f67072f;
        if (c17328d != null) {
            c17328d.mo67106y(dynamicDataInfo);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h */
    public static /* synthetic */ void m72843h(C18558r1 c18558r1, NoteBook noteBook, View view) {
        c18558r1.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c18558r1.f150820a.startActivity(C24702w.m101054a(c18558r1.f150820a, noteBook.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final String m72848k(String name) {
        if (!C26117w.m106867s(name) && name.length() > 10) {
            return name.substring(0, 10).concat(C35212b.f133044f);
        }
        return name;
    }

    /* renamed from: v */
    public final void m72858v(NoteBook item, TextView tv_time) {
        if (item.getUpdateTime() == 0) {
            item.setUpdateTime(item.getCreateTime());
        }
        if (item.getUpdateTime() > 0) {
            tv_time.setText(m72862z(item.getUpdateTime()));
        } else {
            tv_time.setText("");
        }
    }
}
