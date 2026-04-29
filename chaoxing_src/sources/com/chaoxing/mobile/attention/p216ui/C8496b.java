package com.chaoxing.mobile.attention.p216ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attention.model.Creater;
import com.chaoxing.mobile.attention.model.Invitation;
import com.chaoxing.mobile.attention.model.Note;
import com.chaoxing.mobile.attention.model.ReplyTo;
import com.chaoxing.mobile.attention.model.SelfAction;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import junit.framework.C35212b;
import kotlin.text.C36700v0;
import p1135yv.C41774a;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.attention.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8496b extends BaseAdapter {

    /* renamed from: i */
    public static final int f27745i = 21;

    /* renamed from: a */
    public C24207u f27746a;

    /* renamed from: c */
    public Context f27748c;

    /* renamed from: d */
    public List<SelfAction> f27749d;

    /* renamed from: f */
    public C41778e f27751f;

    /* renamed from: g */
    public C41774a f27752g;

    /* renamed from: h */
    public i f27753h;

    /* renamed from: b */
    public int f27747b = C8207R.layout.groupaction_list_item;

    /* renamed from: e */
    public C25836a f27750e = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27754a;

        public a(final SelfAction val$selfAction) {
            this.f27754a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32152H2(this.f27754a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27756a;

        public b(final SelfAction val$selfAction) {
            this.f27756a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32153K0(this.f27756a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27758a;

        public c(final SelfAction val$selfAction) {
            this.f27758a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32153K0(this.f27758a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27760a;

        public d(final SelfAction val$selfAction) {
            this.f27760a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32155X2(this.f27760a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27762a;

        public e(final SelfAction val$selfAction) {
            this.f27762a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32153K0(this.f27762a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SelfAction f27764a;

        public f(final SelfAction val$selfAction) {
            this.f27764a = val$selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                C8496b.this.f27753h.mo32153K0(this.f27764a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$h */
    public class h extends ClickableSpan implements View.OnClickListener {

        /* renamed from: a */
        public final View.OnClickListener f27774a;

        public h(View.OnClickListener l11) {
            this.f27774a = l11;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099ff"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan, android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f27774a.onClick(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.b$i */
    public interface i {
        /* renamed from: H2 */
        void mo32152H2(SelfAction selfAction);

        /* renamed from: K0 */
        void mo32153K0(int uid);

        /* renamed from: K7 */
        void mo32154K7(SelfAction selfAction);

        /* renamed from: X2 */
        void mo32155X2(SelfAction selfAction);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.b$j */
    public class j {

        /* renamed from: a */
        public ImageView f27776a;

        /* renamed from: b */
        public TextView f27777b;

        /* renamed from: c */
        public TextView f27778c;

        /* renamed from: d */
        public TextView f27779d;

        /* renamed from: e */
        public TextView f27780e;

        /* renamed from: f */
        public TextView f27781f;

        /* renamed from: g */
        public TextView f27782g;

        public j() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: h */
    public final void m32190h(final SelfAction selfAction, j viewHolder) {
        String uname;
        int length;
        String str;
        String str2;
        int length2 = 0;
        viewHolder.f27779d.setVisibility(0);
        if (1 != selfAction.getAction()) {
            String str3 = "在小组“";
            if (5 == selfAction.getAction()) {
                viewHolder.f27780e.setVisibility(0);
                if (selfAction.getCircle() != null) {
                    str3 = "在小组“" + selfAction.getCircle().getName();
                }
                m32193k(m32188f(null, selfAction, 0, m32184b(str3), 4, r4.length() - 1), viewHolder.f27779d);
                String strM32184b = m32184b("发布了话题“" + selfAction.getTopic().getTitle());
                m32193k(m32188f(null, selfAction, 1, strM32184b, 6, strM32184b.length() + (-1)), viewHolder.f27780e);
            } else if (8 == selfAction.getAction()) {
                viewHolder.f27780e.setVisibility(0);
                viewHolder.f27782g.setVisibility(0);
                if (selfAction.getCircle() != null) {
                    str3 = "在小组“" + selfAction.getCircle().getName();
                }
                m32193k(m32188f(null, selfAction, 0, m32184b(str3), 4, r4.length() - 1), viewHolder.f27779d);
                if (selfAction.getReply() != null) {
                    if (selfAction.getTopic().getCreater() != null) {
                        String uname2 = selfAction.getTopic().getCreater().getUname();
                        if (uname2.length() > 10) {
                            uname2 = uname2.substring(0, 10) + "…";
                        }
                        str2 = "回复了" + uname2 + "的话题" + C36700v0.f136582z + selfAction.getTopic().getTitle();
                        length2 = uname2.length();
                    } else {
                        str2 = "回复了的话题" + C36700v0.f136582z + selfAction.getTopic().getTitle();
                    }
                    String strM32184b2 = m32184b(str2);
                    m32193k(m32188f(m32187e(null, selfAction.getTopic().getCreater(), 2, strM32184b2, 3, length2 + 3), selfAction, 1, strM32184b2, length2 + 7, strM32184b2.length() - 1), viewHolder.f27780e);
                    viewHolder.f27782g.setText(selfAction.getReply());
                }
            } else if (9 == selfAction.getAction()) {
                viewHolder.f27782g.setVisibility(0);
                viewHolder.f27781f.setVisibility(0);
                viewHolder.f27780e.setVisibility(0);
                if (selfAction.getCircle() != null) {
                    str3 = "在小组“" + selfAction.getCircle().getName();
                }
                m32193k(m32188f(null, selfAction, 0, m32184b(str3), 4, r4.length() - 1), viewHolder.f27779d);
                if (selfAction.getTopic() == null || selfAction.getTopic().getCreater() == null) {
                    uname = "";
                    length = 0;
                } else {
                    uname = selfAction.getTopic().getCreater().getUname();
                    length = selfAction.getTopic().getCreater().getUname().length();
                }
                String str4 = uname + "的话题" + C36700v0.f136582z;
                if (selfAction.getTopic() != null) {
                    str4 = str4 + selfAction.getTopic().getTitle();
                }
                String strM32185c = m32185c(str4, 20, "中");
                m32193k(m32188f(m32187e(null, selfAction.getTopic().getCreater(), 2, strM32185c, 0, length), selfAction, 1, strM32185c, length + 4, strM32185c.length() - 2), viewHolder.f27780e);
                if (selfAction.getInvitation().getCreater() != null) {
                    String uname3 = selfAction.getInvitation().getCreater().getUname();
                    if (uname3.length() > 10) {
                        uname3 = uname3.substring(0, 10) + "…";
                    }
                    str = "评论了" + uname3 + "的回复" + C36700v0.f136582z + selfAction.getInvitation().getContent();
                    length2 = uname3.length();
                } else {
                    str = "评论了的回复" + C36700v0.f136582z + selfAction.getInvitation().getContent();
                }
                m32193k(m32188f(m32187e(null, selfAction.getInvitation().getCreater(), 2, m32184b(str), 3, length2 + 3), selfAction, 1, strM32185c, length2 + 7, r4.length() - 1), viewHolder.f27781f);
                viewHolder.f27782g.setText(selfAction.getReply());
            }
        } else if (selfAction.getCircle() != null) {
            String strM32184b3 = m32184b("创建了小组“" + selfAction.getCircle().getName());
            m32193k(m32188f(null, selfAction, 0, strM32184b3, 6, strM32184b3.length() + (-1)), viewHolder.f27779d);
        }
        viewHolder.f27782g.setOnClickListener(new a(selfAction));
        viewHolder.f27776a.setOnClickListener(new b(selfAction));
        viewHolder.f27777b.setOnClickListener(new c(selfAction));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.b$g */
    public class g implements View.OnClickListener {

        /* renamed from: e */
        public static final int f27766e = 0;

        /* renamed from: f */
        public static final int f27767f = 1;

        /* renamed from: g */
        public static final int f27768g = 2;

        /* renamed from: h */
        public static final int f27769h = 3;

        /* renamed from: a */
        public int f27770a;

        /* renamed from: b */
        public SelfAction f27771b;

        /* renamed from: c */
        public Creater f27772c;

        public g(int clickType, SelfAction selfAction) {
            this.f27770a = clickType;
            this.f27771b = selfAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8496b.this.f27753h != null) {
                int i11 = this.f27770a;
                if (i11 == 0) {
                    C8496b.this.f27753h.mo32154K7(this.f27771b);
                } else if (i11 == 1) {
                    C8496b.this.f27753h.mo32152H2(this.f27771b);
                } else if (i11 == 2) {
                    C8496b.this.f27753h.mo32153K0(this.f27772c.getUid());
                } else if (i11 == 3) {
                    C8496b.this.f27753h.mo32155X2(this.f27771b);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        public g(int clickType, Creater creater) {
            this.f27770a = clickType;
            this.f27772c = creater;
        }
    }

    /* renamed from: d */
    public final String m32186d(long time) {
        String string = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
        int i11 = Calendar.getInstance().get(1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
        return string.startsWith(sb2.toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : string;
    }

    /* renamed from: e */
    public final SpannableString m32187e(SpannableString sp2, Creater creater, int listenerType, String content, int start, int end) {
        if (content == null) {
            content = "";
        }
        if (sp2 == null) {
            sp2 = new SpannableString(content);
        }
        if (C33960f.m137127c(content)) {
            return sp2;
        }
        if (start > sp2.length()) {
            start = sp2.length();
        }
        if (end > sp2.length()) {
            end = sp2.length();
        }
        if (start > end) {
            start = end;
        }
        sp2.setSpan(new h(new g(listenerType, creater)), start, end, 33);
        return sp2;
    }

    /* renamed from: f */
    public final SpannableString m32188f(SpannableString sp2, SelfAction selfAction, int listenerType, String content, int start, int end) {
        if (content == null) {
            content = "";
        }
        if (sp2 == null) {
            sp2 = new SpannableString(content);
        }
        if (C33960f.m137127c(content)) {
            return sp2;
        }
        if (start > sp2.length()) {
            start = sp2.length();
        }
        if (end > sp2.length()) {
            end = sp2.length();
        }
        if (start > end) {
            start = end;
        }
        sp2.setSpan(new h(new g(listenerType, selfAction)), start, end, 33);
        return sp2;
    }

    /* renamed from: g */
    public final void m32189g(final ImageView ivImage, String url) {
        C26119y.m106942q(this.f27748c, url, ivImage, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f27749d.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f27749d.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        j jVar;
        if (convertView == null) {
            jVar = new j();
            viewInflate = LayoutInflater.from(this.f27748c).inflate(this.f27747b, (ViewGroup) null);
            jVar.f27776a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivPhoto);
            jVar.f27777b = (TextView) viewInflate.findViewById(C8207R.id.tvUserName);
            jVar.f27778c = (TextView) viewInflate.findViewById(C8207R.id.tvTime);
            jVar.f27779d = (TextView) viewInflate.findViewById(C8207R.id.tvGroup);
            jVar.f27780e = (TextView) viewInflate.findViewById(C8207R.id.tvTopic);
            jVar.f27781f = (TextView) viewInflate.findViewById(C8207R.id.tvInvitation);
            jVar.f27782g = (TextView) viewInflate.findViewById(C8207R.id.tvReply);
            viewInflate.setTag(jVar);
        } else {
            viewInflate = convertView;
            jVar = (j) convertView.getTag();
        }
        SelfAction selfAction = this.f27749d.get(position);
        m32189g(jVar.f27776a, selfAction.getPic());
        jVar.f27777b.setText(this.f27746a.m98815b0(selfAction.getUid() + "", selfAction.getUname()));
        jVar.f27778c.setText(m32186d(selfAction.getInsertTime()));
        jVar.f27779d.setVisibility(8);
        jVar.f27780e.setVisibility(8);
        jVar.f27781f.setVisibility(8);
        jVar.f27782g.setVisibility(8);
        if (5 == selfAction.getType()) {
            m32190h(selfAction, jVar);
            return viewInflate;
        }
        if (4 == selfAction.getType()) {
            m32192j(selfAction, jVar);
        }
        return viewInflate;
    }

    /* renamed from: i */
    public void m32191i(i jumpActivityListener) {
        this.f27753h = jumpActivityListener;
    }

    /* renamed from: j */
    public final void m32192j(final SelfAction selfAction, j viewHolder) {
        SelfAction selfAction2;
        SelfAction selfAction3;
        String str;
        int length;
        viewHolder.f27780e.setVisibility(0);
        if (selfAction.getAction() != 10) {
            selfAction2 = selfAction;
            if (selfAction2.getAction() == 11) {
                viewHolder.f27782g.setVisibility(0);
                Note note = selfAction2.getNote();
                if (note == null) {
                    selfAction3 = selfAction2;
                    Invitation invitation = selfAction3.getInvitation();
                    if (invitation != null) {
                        ReplyTo replyTo = invitation.getReplyTo();
                        String content = !C26117w.m106865q(invitation.getContent()) ? invitation.getContent() : "";
                        if (replyTo == null) {
                            viewHolder.f27780e.setText("回复了 的笔记");
                            viewHolder.f27782g.setText(content);
                        } else {
                            viewHolder.f27781f.setVisibility(0);
                            viewHolder.f27780e.setText("在笔记“”中");
                            String uname = replyTo.getUname();
                            if (uname == null) {
                                uname = " ";
                            }
                            int length2 = uname.length();
                            String strM32184b = m32184b("评论了" + uname + "的回复“" + invitation.getContent());
                            Creater creater = new Creater();
                            creater.setUid(invitation.getReplyTo().getUid());
                            creater.setUname(invitation.getReplyTo().getUname());
                            m32193k(m32188f(m32187e(null, creater, 2, strM32184b, 3, length2 + 3), selfAction3, 3, strM32184b, length2 + 7, strM32184b.length() + (-1)), viewHolder.f27781f);
                            viewHolder.f27782g.setText(C26117w.m106865q(replyTo.getContent()) ? "" : replyTo.getContent());
                        }
                    }
                } else if (note.getRootId() == -1) {
                    if (note.getCreater() != null) {
                        str = "回复了" + note.getCreater().getUname() + "\"的笔记" + C36700v0.f136541A + note.getTitle();
                        length = note.getCreater().getUname().length();
                    } else {
                        str = "回复了的笔记" + C36700v0.f136541A + note.getTitle();
                        length = 0;
                    }
                    String strM32184b2 = m32184b(str);
                    selfAction3 = selfAction2;
                    m32193k(m32188f(m32187e(null, note.getCreater(), 2, strM32184b2, 3, length + 3), selfAction3, 3, strM32184b2, length + 7, strM32184b2.length() - 1), viewHolder.f27780e);
                    viewHolder.f27782g.setText(selfAction3.getInvitation().getContent());
                } else {
                    viewHolder.f27781f.setVisibility(0);
                    String strM32185c = m32185c("在笔记“" + note.getTitle(), 20, "中");
                    m32193k(m32188f(null, selfAction2, 3, strM32185c, 4, strM32185c.length() + (-2)), viewHolder.f27780e);
                    Invitation invitation2 = selfAction2.getInvitation();
                    if (invitation2 != null) {
                        String str2 = "评论了" + invitation2.getReplyTo().getUname() + "的回复“" + invitation2.getContent();
                        int length3 = invitation2.getReplyTo().getUname().length();
                        String strM32184b3 = m32184b(str2);
                        Creater creater2 = new Creater();
                        creater2.setUid(invitation2.getReplyTo().getUid());
                        creater2.setUname(invitation2.getReplyTo().getUname());
                        selfAction3 = selfAction2;
                        m32193k(m32188f(m32187e(null, creater2, 2, strM32184b3, 3, length3 + 3), selfAction3, 3, strM32184b3, length3 + 7, strM32184b3.length() - 1), viewHolder.f27781f);
                        viewHolder.f27782g.setText(invitation2.getReplyTo().getContent());
                    }
                }
            }
            viewHolder.f27782g.setOnClickListener(new d(selfAction3));
            viewHolder.f27776a.setOnClickListener(new e(selfAction3));
            viewHolder.f27777b.setOnClickListener(new f(selfAction3));
        }
        Note note2 = selfAction.getNote();
        String strM32184b4 = m32184b("发表了共享笔记“" + (note2 != null ? note2.getTitle() : ""));
        selfAction2 = selfAction;
        m32193k(m32188f(null, selfAction, 3, strM32184b4, 8, strM32184b4.length() + (-1)), viewHolder.f27780e);
        selfAction3 = selfAction2;
        viewHolder.f27782g.setOnClickListener(new d(selfAction3));
        viewHolder.f27776a.setOnClickListener(new e(selfAction3));
        viewHolder.f27777b.setOnClickListener(new f(selfAction3));
    }

    public C8496b(Context context, List<SelfAction> selfActionList) {
        this.f27748c = context;
        this.f27749d = selfActionList;
        this.f27751f = new C41778e(context.getResources().getInteger(C8207R.integer.avatar_width), this.f27748c.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f27752g = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
        this.f27746a = C24207u.m98746M(context);
    }

    /* renamed from: b */
    public final String m32184b(String content) {
        if (content.length() > 21) {
            return content.substring(0, 21) + C35212b.f133044f + C36700v0.f136541A;
        }
        return content + C36700v0.f136541A;
    }

    /* renamed from: c */
    public final String m32185c(String content, int setLen, String appendStr) {
        if (content.length() > setLen) {
            String str = content.substring(0, setLen) + C35212b.f133044f + C36700v0.f136541A;
            if (!C26117w.m106865q(appendStr)) {
                return str + appendStr;
            }
            return str;
        }
        return content + C36700v0.f136541A + appendStr;
    }

    /* renamed from: k */
    public final void m32193k(SpannableString sp2, TextView textView) {
        textView.setText(sp2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
