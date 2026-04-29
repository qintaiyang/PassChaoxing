package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.p238ui.NoteBookReaderFragment;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import ml.C37777n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewHeJiItem extends LinearLayout {

    /* renamed from: A */
    public ImageView f68461A;

    /* renamed from: B */
    public TextView f68462B;

    /* renamed from: C */
    public RelativeLayout f68463C;

    /* renamed from: D */
    public RelativeLayout f68464D;

    /* renamed from: E */
    public RelativeLayout f68465E;

    /* renamed from: a */
    public TextView f68466a;

    /* renamed from: b */
    public TextView f68467b;

    /* renamed from: c */
    public CheckBox f68468c;

    /* renamed from: d */
    public boolean f68469d;

    /* renamed from: e */
    public Context f68470e;

    /* renamed from: f */
    public CircleImageView f68471f;

    /* renamed from: g */
    public TextView f68472g;

    /* renamed from: h */
    public C18578y0.a f68473h;

    /* renamed from: i */
    public NoteInfo f68474i;

    /* renamed from: j */
    public LayoutInflater f68475j;

    /* renamed from: k */
    public LinearLayout f68476k;

    /* renamed from: l */
    public View f68477l;

    /* renamed from: m */
    public View f68478m;

    /* renamed from: n */
    public View f68479n;

    /* renamed from: o */
    public View f68480o;

    /* renamed from: p */
    public boolean f68481p;

    /* renamed from: q */
    public View f68482q;

    /* renamed from: r */
    public View f68483r;

    /* renamed from: s */
    public boolean f68484s;

    /* renamed from: t */
    public RelativeLayout f68485t;

    /* renamed from: u */
    public CircleImageView f68486u;

    /* renamed from: v */
    public TextView f68487v;

    /* renamed from: w */
    public TextView f68488w;

    /* renamed from: x */
    public TextView f68489x;

    /* renamed from: y */
    public NoteBook f68490y;

    /* renamed from: z */
    public TextView f68491z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NewHeJiItem$a */
    public class ViewOnClickListenerC18790a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f68492a;

        public ViewOnClickListenerC18790a(final NoteBook val$noteBook) {
            this.f68492a = val$noteBook;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", this.f68492a.getCid());
            bundle.putInt(C37777n.f139418q, this.f68492a.getReadCount());
            bundle.putString("s_readCount", this.f68492a.getS_readcount());
            C8107h.m31046a(NewHeJiItem.this.f68470e, NoteBookReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NewHeJiItem(Context context) {
        super(context);
        this.f68481p = true;
        m74207h(context);
    }

    public void setNoteBook(NoteBook note) {
        m74210l(note, false);
    }

    /* renamed from: j */
    public static String m74204j(String str) {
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

    private void setReadCount(NoteBook noteBook) {
        if (!C26117w.m106852d(noteBook.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || !noteBook.isShowReadCount()) {
            this.f68489x.setVisibility(8);
            this.f68489x.setOnClickListener(null);
            return;
        }
        this.f68489x.setVisibility(0);
        this.f68489x.setText(this.f68470e.getResources().getString(C8207R.string.topiclist_code_Read) + noteBook.getS_readcount());
        this.f68489x.setOnClickListener(new ViewOnClickListenerC18790a(noteBook));
    }

    /* renamed from: f */
    public void m74205f(NoteBook noteBook) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("noteBook", noteBook);
        bundle.remove("kw");
        C8107h.m31046a(this.f68470e, NoteListResultFragment.class, bundle);
    }

    /* renamed from: g */
    public final String m74206g(String text) {
        InterfaceC10884f interfaceC10884f;
        String[] strArrSplit;
        Object obj = this.f68470e;
        if (!(obj instanceof InterfaceC10884f) || (interfaceC10884f = (InterfaceC10884f) obj) == null) {
            return text;
        }
        String strMo31697D5 = interfaceC10884f.mo31697D5();
        if (C26117w.m106867s(strMo31697D5) || !text.contains(strMo31697D5) || (strArrSplit = m74204j(text).split(strMo31697D5)) == null || strArrSplit.length < 1) {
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

    /* renamed from: h */
    public final void m74207h(Context context) {
        this.f68470e = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f68475j = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8207R.layout.item_heji, this);
        this.f68471f = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f68486u = (CircleImageView) findViewById(C8207R.id.ivHeji);
        this.f68487v = (TextView) findViewById(C8207R.id.tvName);
        this.f68488w = (TextView) findViewById(C8207R.id.tvAuthor);
        this.f68472g = (TextView) findViewById(C8207R.id.tv_creator);
        this.f68466a = (TextView) findViewById(C8207R.id.tv_time);
        TextView textView = (TextView) findViewById(C8207R.id.tvReadCount);
        this.f68489x = textView;
        textView.setVisibility(8);
        this.f68491z = (TextView) findViewById(C8207R.id.tvReply);
        this.f68461A = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f68462B = (TextView) findViewById(C8207R.id.tvPraise);
        this.f68463C = (RelativeLayout) findViewById(C8207R.id.rlPraise);
        this.f68464D = (RelativeLayout) findViewById(C8207R.id.rlReply);
        this.f68465E = (RelativeLayout) findViewById(C8207R.id.rlShare);
        this.f68476k = (LinearLayout) findViewById(C8207R.id.llcontainer);
        this.f68485t = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
        this.f68477l = findViewById(C8207R.id.cover);
        this.f68478m = findViewById(C8207R.id.vTag);
        this.f68467b = (TextView) findViewById(C8207R.id.tvTagTop);
        this.f68479n = findViewById(C8207R.id.ll_contentainer);
        this.f68468c = (CheckBox) C6783l.m24761k(this, C8207R.id.cb_selected);
        this.f68480o = findViewById(C8207R.id.f152666top);
        this.f68482q = findViewById(C8207R.id.viewline1);
        View viewFindViewById = findViewById(C8207R.id.line1);
        this.f68483r = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f68482q.setVisibility(0);
    }

    /* renamed from: k */
    public final void m74209k() {
        this.f68485t.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHeJiItem.m74199a(this.f69513a, view);
            }
        });
        this.f68463C.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHeJiItem.m74200b(this.f69518a, view);
            }
        });
        this.f68465E.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHeJiItem.m74202d(this.f69545a, view);
            }
        });
    }

    /* renamed from: l */
    public void m74210l(final NoteBook noteBook, boolean searchMode) {
        this.f68484s = searchMode;
        this.f68490y = noteBook;
        if (this.f68469d) {
            this.f68485t.setVisibility(0);
        } else {
            this.f68485t.setVisibility(8);
        }
        this.f68478m.setVisibility(0);
        if (noteBook.getTop() == 1) {
            this.f68467b.setVisibility(0);
        } else {
            this.f68467b.setVisibility(8);
        }
        setPublishTime2View(noteBook);
        m74212n(noteBook);
        setReadCount(noteBook);
        setReplyCount(noteBook);
        setPraiseView(noteBook);
        m74209k();
    }

    /* renamed from: m */
    public String m74211m(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f68469d) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f68469d = choiceModel;
    }

    public void setDeleteItemListener(C18578y0.a deleteItemListener) {
        this.f68473h = deleteItemListener;
    }

    /* renamed from: a */
    public static /* synthetic */ void m74199a(NewHeJiItem newHeJiItem, View view) {
        newHeJiItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C18578y0.a aVar = newHeJiItem.f68473h;
        if (aVar != null) {
            aVar.mo69642J(newHeJiItem.f68490y);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public static /* synthetic */ void m74200b(NewHeJiItem newHeJiItem, View view) {
        newHeJiItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C18578y0.a aVar = newHeJiItem.f68473h;
        if (aVar != null && !newHeJiItem.f68469d) {
            aVar.mo69656Z7(newHeJiItem.f68490y);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m74201c(NewHeJiItem newHeJiItem, NoteBook noteBook, View view) {
        newHeJiItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        newHeJiItem.getContext().startActivity(C24702w.m101054a(newHeJiItem.getContext(), noteBook.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m74202d(NewHeJiItem newHeJiItem, View view) {
        newHeJiItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C18578y0.a aVar = newHeJiItem.f68473h;
        if (aVar != null && !newHeJiItem.f68469d) {
            aVar.mo69651T8(newHeJiItem.f68490y);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m74203e(NewHeJiItem newHeJiItem, NoteBook noteBook, View view) {
        newHeJiItem.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        newHeJiItem.getContext().startActivity(C24702w.m101054a(newHeJiItem.getContext(), noteBook.getCreaterPuid()));
        NBSActionInstrumentation.onClickEventExit();
    }

    private void setPraiseView(NoteBook noteBook) {
        if (noteBook.getIsPraise() == 0) {
            this.f68461A.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f68461A.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (noteBook.isShowPraiseCount()) {
            this.f68462B.setText(this.f68470e.getString(C8207R.string.topic_like));
        } else {
            this.f68462B.setText(noteBook.getS_praisecount());
        }
    }

    private void setPublishTime2View(NoteBook item) {
        if (item.getUpdateTime() == 0) {
            item.setUpdateTime(item.getCreateTime());
        }
        if (item.getUpdateTime() > 0) {
            this.f68466a.setText(m74211m(item.getUpdateTime()));
        } else {
            this.f68466a.setText("");
        }
    }

    private void setReplyCount(NoteBook noteBook) {
        if (noteBook.isShowReplyCount()) {
            this.f68491z.setText(this.f68470e.getString(C8207R.string.topic_review));
        } else {
            this.f68491z.setText(noteBook.getS_replycount());
        }
    }

    /* renamed from: i */
    public final void m74208i(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f68471f, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: n */
    public final void m74212n(final NoteBook noteBook) {
        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), noteBook.getCreaterPuid())) {
            this.f68472g.setText(AccountManager.m97946E().m97969F().getName());
        } else {
            this.f68472g.setText(noteBook.getCreaterName());
        }
        this.f68472g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHeJiItem.m74201c(this.f69551a, noteBook, view);
            }
        });
        if (!AccountManager.m97946E().m98012c0()) {
            m74208i(AccountManager.m97946E().m97969F().getPic());
        } else {
            m74208i("");
        }
        this.f68471f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHeJiItem.m74203e(this.f69573a, noteBook, view);
            }
        });
        C26119y.m106942q(this.f68470e, noteBook.getLogo(), this.f68486u, C8207R.drawable.icon_note_heji_default_logo);
        this.f68487v.setText(m74206g(noteBook.getName()));
        if (C26117w.m106867s(noteBook.getAuthorName())) {
            this.f68488w.setVisibility(8);
        } else {
            this.f68488w.setVisibility(0);
            this.f68488w.setText(m74206g(noteBook.getAuthorName()));
        }
    }

    public NewHeJiItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68481p = true;
        m74207h(context);
    }
}
