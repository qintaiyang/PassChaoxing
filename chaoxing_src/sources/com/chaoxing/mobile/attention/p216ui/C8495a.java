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
import com.chaoxing.mobile.attention.model.GroupAction;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import junit.framework.C35212b;
import kotlin.text.C36700v0;
import p1135yv.C41774a;
import p1135yv.C41778e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.attention.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8495a extends BaseAdapter {

    /* renamed from: h */
    public static final int f27714h = 21;

    /* renamed from: b */
    public Context f27716b;

    /* renamed from: c */
    public List<GroupAction> f27717c;

    /* renamed from: e */
    public C41778e f27719e;

    /* renamed from: f */
    public C41774a f27720f;

    /* renamed from: g */
    public f f27721g;

    /* renamed from: a */
    public int f27715a = C8207R.layout.groupaction_list_item;

    /* renamed from: d */
    public C25836a f27718d = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupAction f27722a;

        public a(final GroupAction val$groupAction) {
            this.f27722a = val$groupAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8495a.this.f27721g != null) {
                C8495a.this.f27721g.mo32146W5(this.f27722a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupAction f27724a;

        public b(final GroupAction val$groupAction) {
            this.f27724a = val$groupAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8495a.this.f27721g != null) {
                C8495a.this.f27721g.mo32145K0(this.f27724a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.a$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupAction f27726a;

        public c(final GroupAction val$groupAction) {
            this.f27726a = val$groupAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8495a.this.f27721g != null) {
                C8495a.this.f27721g.mo32145K0(this.f27726a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.a$e */
    public class e extends ClickableSpan implements View.OnClickListener {

        /* renamed from: a */
        public final View.OnClickListener f27735a;

        public e(View.OnClickListener l11) {
            this.f27735a = l11;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(Color.parseColor("#FF0099ff"));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan, android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f27735a.onClick(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.a$f */
    public interface f {
        /* renamed from: E3 */
        void mo32144E3(GroupAction groupAction);

        /* renamed from: K0 */
        void mo32145K0(int uid);

        /* renamed from: W5 */
        void mo32146W5(GroupAction groupAction);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.a$g */
    public class g {

        /* renamed from: a */
        public ImageView f27737a;

        /* renamed from: b */
        public TextView f27738b;

        /* renamed from: c */
        public TextView f27739c;

        /* renamed from: d */
        public TextView f27740d;

        /* renamed from: e */
        public TextView f27741e;

        /* renamed from: f */
        public TextView f27742f;

        /* renamed from: g */
        public TextView f27743g;

        public g() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        g gVar;
        View view;
        String uname;
        int length;
        String str;
        String str2;
        if (convertView == null) {
            gVar = new g();
            View viewInflate = LayoutInflater.from(this.f27716b).inflate(this.f27715a, (ViewGroup) null);
            gVar.f27737a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivPhoto);
            gVar.f27738b = (TextView) viewInflate.findViewById(C8207R.id.tvUserName);
            gVar.f27739c = (TextView) viewInflate.findViewById(C8207R.id.tvTime);
            gVar.f27740d = (TextView) viewInflate.findViewById(C8207R.id.tvGroup);
            gVar.f27741e = (TextView) viewInflate.findViewById(C8207R.id.tvTopic);
            gVar.f27742f = (TextView) viewInflate.findViewById(C8207R.id.tvInvitation);
            gVar.f27743g = (TextView) viewInflate.findViewById(C8207R.id.tvReply);
            viewInflate.setTag(gVar);
            view = viewInflate;
        } else {
            gVar = (g) convertView.getTag();
            view = convertView;
        }
        g gVar2 = gVar;
        GroupAction groupAction = this.f27717c.get(position);
        m32180g(gVar2.f27737a, groupAction.getPic());
        gVar2.f27738b.setText(groupAction.getUname());
        gVar2.f27739c.setText(m32177d(groupAction.getInsertTime()));
        gVar2.f27741e.setVisibility(8);
        gVar2.f27742f.setVisibility(8);
        gVar2.f27743g.setVisibility(8);
        if (1 != groupAction.getAction()) {
            String str3 = "在小组“";
            int length2 = 0;
            if (5 == groupAction.getAction()) {
                gVar2.f27741e.setVisibility(0);
                if (groupAction.getCircle() != null) {
                    str3 = "在小组“" + groupAction.getCircle().getName();
                }
                m32182i(m32179f(null, groupAction, 0, m32175b(str3), 4, r4.length() - 1), gVar2.f27740d);
                String strM32175b = m32175b("发布了话题”" + groupAction.getTopic().getTitle());
                m32182i(m32179f(null, groupAction, 1, strM32175b, 6, strM32175b.length() + (-1)), gVar2.f27741e);
            } else if (8 == groupAction.getAction()) {
                gVar2.f27741e.setVisibility(0);
                gVar2.f27743g.setVisibility(0);
                if (groupAction.getCircle() != null) {
                    str3 = "在小组“" + groupAction.getCircle().getName();
                }
                m32182i(m32179f(null, groupAction, 0, m32175b(str3), 4, r4.length() - 1), gVar2.f27740d);
                if (groupAction.getReply() != null) {
                    if (groupAction.getTopic().getCreater() != null) {
                        str2 = "回复了" + groupAction.getTopic().getCreater().getUname() + "的话题" + C36700v0.f136582z + groupAction.getTopic().getTitle();
                        length2 = groupAction.getTopic().getCreater().getUname().length();
                    } else {
                        str2 = "回复了的话题" + C36700v0.f136582z + groupAction.getTopic().getTitle();
                    }
                    String strM32175b2 = m32175b(str2);
                    groupAction = groupAction;
                    m32182i(m32179f(m32178e(null, groupAction.getTopic().getCreater(), 2, strM32175b2, 3, length2 + 3), groupAction, 1, strM32175b2, length2 + 7, strM32175b2.length() - 1), gVar2.f27741e);
                    gVar2.f27743g.setText(groupAction.getReply());
                } else {
                    groupAction = groupAction;
                }
            } else if (9 == groupAction.getAction()) {
                gVar2.f27743g.setVisibility(0);
                gVar2.f27742f.setVisibility(0);
                gVar2.f27741e.setVisibility(0);
                if (groupAction.getCircle() != null) {
                    str3 = "在小组“" + groupAction.getCircle().getName();
                }
                m32182i(m32179f(null, groupAction, 0, m32175b(str3), 4, r4.length() - 1), gVar2.f27740d);
                if (groupAction.getTopic() == null || groupAction.getTopic().getCreater() == null) {
                    uname = "";
                    length = 0;
                } else {
                    uname = groupAction.getTopic().getCreater().getUname();
                    length = groupAction.getTopic().getCreater().getUname().length();
                }
                String str4 = uname + "的话题" + C36700v0.f136558b;
                if (groupAction.getTopic() != null) {
                    str4 = str4 + groupAction.getTopic().getTitle();
                }
                String strM32176c = m32176c(str4, 20, "中");
                m32182i(m32179f(m32178e(null, groupAction.getTopic().getCreater(), 2, strM32176c, 0, length), groupAction, 1, strM32176c, length + 4, strM32176c.length() - 2), gVar2.f27741e);
                if (groupAction.getInvitation().getCreater() != null) {
                    str = "评论了" + groupAction.getInvitation().getCreater().getUname() + "的回复" + C36700v0.f136582z + groupAction.getInvitation().getContent();
                    length2 = groupAction.getInvitation().getCreater().getUname().length();
                } else {
                    str = "评论了的回复" + C36700v0.f136582z + groupAction.getInvitation().getContent();
                }
                groupAction = groupAction;
                m32182i(m32179f(m32178e(null, groupAction.getInvitation().getCreater(), 2, m32175b(str), 3, length2 + 3), groupAction, 1, strM32176c, length2 + 7, r4.length() - 1), gVar2.f27742f);
                gVar2.f27743g.setText(groupAction.getReply());
            }
        } else if (groupAction.getCircle() != null) {
            String strM32175b3 = m32175b("创建了小组“" + groupAction.getCircle().getName());
            m32182i(m32179f(null, groupAction, 0, strM32175b3, 6, strM32175b3.length() + (-1)), gVar2.f27740d);
        }
        gVar2.f27743g.setOnClickListener(new a(groupAction));
        gVar2.f27737a.setOnClickListener(new b(groupAction));
        gVar2.f27738b.setOnClickListener(new c(groupAction));
        return view;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attention.ui.a$d */
    public class d implements View.OnClickListener {

        /* renamed from: e */
        public static final int f27728e = 0;

        /* renamed from: f */
        public static final int f27729f = 1;

        /* renamed from: g */
        public static final int f27730g = 2;

        /* renamed from: a */
        public int f27731a;

        /* renamed from: b */
        public GroupAction f27732b;

        /* renamed from: c */
        public Creater f27733c;

        public d(int clickType, GroupAction groupAction) {
            this.f27731a = clickType;
            this.f27732b = groupAction;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C8495a.this.f27721g != null) {
                int i11 = this.f27731a;
                if (i11 == 0) {
                    C8495a.this.f27721g.mo32144E3(this.f27732b);
                } else if (i11 == 1) {
                    C8495a.this.f27721g.mo32146W5(this.f27732b);
                } else if (i11 == 2) {
                    C8495a.this.f27721g.mo32145K0(this.f27733c.getUid());
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        public d(int clickType, Creater creater) {
            this.f27731a = clickType;
            this.f27733c = creater;
        }
    }

    /* renamed from: d */
    public final String m32177d(long time) {
        String string = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
        int i11 = Calendar.getInstance().get(1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
        return string.startsWith(sb2.toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : string;
    }

    /* renamed from: e */
    public final SpannableString m32178e(SpannableString sp2, Creater creater, int listenerType, String content, int start, int end) {
        if (sp2 == null) {
            sp2 = new SpannableString(content);
        }
        sp2.setSpan(new e(new d(listenerType, creater)), start, end, 33);
        return sp2;
    }

    /* renamed from: f */
    public final SpannableString m32179f(SpannableString sp2, GroupAction groupAction, int listenerType, String content, int start, int end) {
        if (sp2 == null) {
            sp2 = new SpannableString(content);
        }
        sp2.setSpan(new e(new d(listenerType, groupAction)), start, end, 33);
        return sp2;
    }

    /* renamed from: g */
    public final void m32180g(final ImageView ivImage, String url) {
        C26119y.m106942q(this.f27716b, url, ivImage, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f27717c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f27717c.get(position);
    }

    /* renamed from: h */
    public void m32181h(f jumpActivityListener) {
        this.f27721g = jumpActivityListener;
    }

    public C8495a(Context context, List<GroupAction> groupActionList) {
        this.f27716b = context;
        this.f27717c = groupActionList;
        this.f27719e = new C41778e(context.getResources().getInteger(C8207R.integer.avatar_width), this.f27716b.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f27720f = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }

    /* renamed from: b */
    public final String m32175b(String content) {
        if (content.length() > 21) {
            return content.substring(0, 21) + C35212b.f133044f + C36700v0.f136582z;
        }
        return content + C36700v0.f136582z;
    }

    /* renamed from: c */
    public final String m32176c(String content, int setLen, String appendStr) {
        if (content.length() > setLen) {
            String str = content.substring(0, setLen) + C35212b.f133044f + C36700v0.f136582z;
            if (!C26117w.m106865q(appendStr)) {
                return str + appendStr;
            }
            return str;
        }
        return content + C36700v0.f136582z + appendStr;
    }

    /* renamed from: i */
    public final void m32182i(SpannableString sp2, TextView textView) {
        textView.setText(sp2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
