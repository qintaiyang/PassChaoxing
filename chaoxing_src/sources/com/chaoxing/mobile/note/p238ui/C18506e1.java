package com.chaoxing.mobile.note.p238ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bi.C2979d;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.note.NoteDetailHeader;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import ml.C37777n;
import p1099xu.AbstractC41484a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18506e1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public LayoutInflater f66715c;

    /* renamed from: d */
    public ViewNoteBody.InterfaceC18969u f66716d;

    /* renamed from: e */
    public int f66717e;

    /* renamed from: f */
    public int f66718f;

    /* renamed from: g */
    public int f66719g = 8;

    /* renamed from: h */
    public int f66720h;

    /* renamed from: i */
    public int f66721i;

    /* renamed from: j */
    public boolean f66722j;

    /* renamed from: k */
    public String f66723k;

    /* renamed from: l */
    public int f66724l;

    /* renamed from: m */
    public boolean f66725m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e1$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C18506e1.this.f66716d != null) {
                C18506e1.this.f66716d.mo71867c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e1$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18506e1.this.f66716d != null) {
                C18506e1.this.f66716d.mo71868d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e1$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18506e1.this.f66716d != null) {
                C18506e1.this.f66716d.mo71871g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f66729a;

        public d(final NoteInfo val$note) {
            this.f66729a = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f66729a.getClickPraise() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f66729a.getCid());
            bundle.putInt(C37777n.f139416o, this.f66729a.getPraise_count());
            bundle.putString("s_PraiseUserCount", this.f66729a.getS_praisecount());
            C8107h.m31046a(C18506e1.this.f150820a, NotePraiseUserFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.e1$e */
    public class e extends ClickableSpan {
        public e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (C18506e1.this.f66716d != null) {
                C18506e1.this.f66716d.mo71874j(C18506e1.this.f66724l);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_note_body_new_header2;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 600;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) throws NumberFormatException {
        m72627j(((NoteDetailHeader) parcelable).getmNote(), baseViewHolder);
    }

    /* renamed from: j */
    public void m72627j(final NoteInfo note, BaseViewHolder baseViewHolder) throws NumberFormatException {
        if (note == null) {
            return;
        }
        m72637t(baseViewHolder);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.llPraiseUser);
        linearLayout.setOnClickListener(new d(note));
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.TvTopicEditTip);
        if (C26117w.m106865q(note.getUpdateText())) {
            textView.setVisibility(8);
        } else {
            textView.setText(note.getUpdateText());
            textView.setVisibility(0);
        }
        textView.setVisibility(8);
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnReplyOrder);
        if (this.f66720h == 2) {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_topic_reply_position), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            button.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.icon_topic_reply_invert), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        linearLayout.setVisibility(this.f66718f);
        baseViewHolder.m18688t(C8207R.id.viewLoadAll).setVisibility(this.f66719g);
        baseViewHolder.m18675W(C8207R.id.tvReplyCount, "回复:" + C2979d.m4411b(this.f66721i));
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlPraiseUser);
        if (this.f66717e == C10883e.f36861j) {
            button.setVisibility(8);
            if (linearLayout.getVisibility() == 8) {
                relativeLayout.setVisibility(8);
            }
        } else {
            button.setVisibility(this.f66722j ? 0 : 8);
            if (this.f66722j) {
                relativeLayout.setVisibility(0);
            } else if (linearLayout.getVisibility() == 8) {
                relativeLayout.setVisibility(8);
            }
        }
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvRewardTag);
        if (this.f66724l == 0) {
            textView2.setVisibility(8);
        } else {
            String str = this.f66723k;
            String str2 = str + String.format(this.f150820a.getString(C8207R.string.how_user_reward), Integer.valueOf(this.f66724l));
            e eVar = new e();
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(eVar, str.length(), str2.length(), 33);
            textView2.setText(spannableString);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setVisibility(0);
        }
        button.setEnabled(this.f66725m);
        if (this.f66717e == C10883e.f36861j) {
            relativeLayout.setVisibility(8);
        } else {
            m72632o(note, baseViewHolder);
        }
        if (C39327a.f143035m) {
            return;
        }
        baseViewHolder.m18688t(C8207R.id.btnReward).setVisibility(8);
    }

    /* renamed from: k */
    public void m72628k(int from) {
        this.f66717e = from;
    }

    /* renamed from: l */
    public void m72629l(int visibility) {
        this.f66719g = visibility;
    }

    /* renamed from: m */
    public void m72630m(ViewNoteBody.InterfaceC18969u noteBodyListener) {
        this.f66716d = noteBodyListener;
    }

    /* renamed from: n */
    public void m72631n(int visibility) {
        this.f66718f = visibility;
    }

    /* renamed from: o */
    public void m72632o(NoteInfo note, BaseViewHolder baseViewHolder) throws NumberFormatException {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraiseUser);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraiseCount);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.llPraiseUser);
        Button button = (Button) baseViewHolder.m18688t(C8207R.id.btnReplyOrder);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlPraiseUser);
        List<PraiseUser> praise_users = note.getPraise_users();
        String str = "";
        if (praise_users == null || praise_users.isEmpty() || !note.isShowPraiseCount()) {
            textView.setText("");
            textView2.setText("");
            linearLayout.setVisibility(8);
            if (button.getVisibility() == 8) {
                relativeLayout.setVisibility(8);
                return;
            }
            return;
        }
        linearLayout.setVisibility(0);
        for (int i11 = 0; i11 < praise_users.size() && i11 < 3; i11++) {
            String uname = praise_users.get(i11).getUname();
            if (uname != null) {
                str = (i11 >= 2 || i11 >= praise_users.size() - 1) ? str + uname : str + uname + "、";
            }
        }
        textView.setText(str + " ");
        int iM72626i = m72626i(note.getS_praisecount());
        if (iM72626i >= 3) {
            textView2.setText(this.f150820a.getString(C8207R.string.pcenter_contents_and) + " " + note.getS_praisecount() + " " + this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis));
        } else if (iM72626i == 1) {
            textView2.setText(note.getS_praisecount() + " " + this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis1));
        } else {
            textView2.setText(note.getS_praisecount() + " " + this.f150820a.getString(C8207R.string.pcenter_contents_peoplelikethis));
        }
        if (note.getClickPraise() == 1) {
            textView2.setTextColor(this.f150820a.getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            textView2.setTextColor(this.f150820a.getResources().getColor(C25727R.color.color_666666));
        }
        relativeLayout.setVisibility(0);
    }

    /* renamed from: p */
    public void m72633p(int count) {
        this.f66721i = count;
    }

    /* renamed from: q */
    public void m72634q(int order) {
        this.f66720h = order;
    }

    /* renamed from: r */
    public void m72635r(boolean enable) {
        this.f66725m = enable;
    }

    /* renamed from: s */
    public void m72636s(String personText, int count) {
        this.f66724l = count;
        this.f66723k = personText;
    }

    /* renamed from: t */
    public void m72637t(BaseViewHolder baseViewHolder) {
        baseViewHolder.m18688t(C8207R.id.btnReplyOrder).setOnClickListener(new a());
        baseViewHolder.m18688t(C8207R.id.viewLoadAll).setOnClickListener(new b());
        baseViewHolder.m18688t(C8207R.id.btnReward).setOnClickListener(new c());
    }

    /* renamed from: u */
    public void m72638u(boolean show) {
        this.f66722j = show;
    }

    /* renamed from: i */
    public int m72626i(String s_praisecount) throws NumberFormatException {
        if (C26117w.m106867s(s_praisecount)) {
            return 0;
        }
        try {
            int i11 = Integer.parseInt(s_praisecount);
            if (i11 <= 1) {
                return i11;
            }
            if (i11 <= 1 || i11 > 3) {
                return 3;
            }
            return 2;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 3;
        }
    }
}
