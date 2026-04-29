package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.ChatPopupWindowAdapter;
import com.chaoxing.mobile.chat.widget.textview.C10245a;
import com.chaoxing.mobile.chat.widget.textview.SelectTextEvent;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10217h extends PopupWindow {

    /* renamed from: n */
    public static final String f34602n = "ChatPopupWindow";

    /* renamed from: o */
    public static final int f34603o = 5;

    /* renamed from: p */
    public static final String f34604p = "TextSelected";

    /* renamed from: q */
    public static final String f34605q = "TextMessage";

    /* renamed from: a */
    public View f34606a;

    /* renamed from: b */
    public ViewGroup f34607b;

    /* renamed from: c */
    public ImageView f34608c;

    /* renamed from: d */
    public ImageView f34609d;

    /* renamed from: e */
    public RecyclerView f34610e;

    /* renamed from: f */
    public ChatPopupWindowAdapter f34611f;

    /* renamed from: g */
    public Context f34612g;

    /* renamed from: h */
    public EMMessage f34613h;

    /* renamed from: i */
    public View f34614i;

    /* renamed from: j */
    public List<Integer> f34615j;

    /* renamed from: k */
    public List<Integer> f34616k;

    /* renamed from: l */
    public List<View.OnClickListener> f34617l;

    /* renamed from: m */
    public List<View.OnClickListener> f34618m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.h$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            boolean z11;
            boolean z12;
            C6335d.m22919d().mo22935D("-----onTouch-----");
            int[] iArr = new int[2];
            if (C10217h.this.f34614i != null) {
                C10217h.this.f34614i.getLocationInWindow(iArr);
                if (event.getRawX() >= iArr[0] && event.getRawX() <= iArr[0] + C10217h.this.f34614i.getMeasuredWidth()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (event.getRawY() >= iArr[1] && event.getRawY() <= iArr[1] + C10217h.this.f34614i.getMeasuredHeight()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z11 && z12) {
                    return false;
                }
            }
            int measuredHeight = v11.getMeasuredHeight();
            if (event.getY() > 0.0f && measuredHeight - event.getY() > 0.0f) {
                return false;
            }
            C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
            C10217h.this.dismiss();
            return true;
        }
    }

    public C10217h(Context context) {
        super((View) null, -2, -2, true);
        this.f34615j = new LinkedList();
        this.f34616k = new LinkedList();
        this.f34617l = new LinkedList();
        this.f34618m = new LinkedList();
        this.f34612g = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_for_chat, (ViewGroup) null);
        this.f34606a = viewInflate;
        setContentView(viewInflate);
        this.f34607b = (ViewGroup) this.f34606a.findViewById(C8207R.id.rlContent);
        this.f34608c = (ImageView) this.f34606a.findViewById(C8207R.id.vArrow);
        this.f34609d = (ImageView) this.f34606a.findViewById(C8207R.id.vArrowUp);
        this.f34610e = (RecyclerView) this.f34606a.findViewById(C8207R.id.llItems);
        ChatPopupWindowAdapter chatPopupWindowAdapter = new ChatPopupWindowAdapter(context);
        this.f34611f = chatPopupWindowAdapter;
        this.f34610e.setAdapter(chatPopupWindowAdapter);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((int) C6514d.m23592a(context, 8.0f));
        gradientDrawable.setColor(context.getResources().getColor(C8207R.color.color_4c4c4c));
        this.f34610e.setBackground(gradientDrawable);
        this.f34611f.m38403u(new ChatPopupWindowAdapter.InterfaceC10054b() { // from class: com.chaoxing.mobile.chat.widget.g
            @Override // com.chaoxing.mobile.chat.widget.ChatPopupWindowAdapter.InterfaceC10054b
            /* renamed from: a */
            public final void mo38406a(int i11) {
                C10217h.m39034a(this.f34547a, i11);
            }
        });
        setTouchInterceptor(new a());
    }

    /* renamed from: c */
    public void m39036c(int resText, View.OnClickListener onClickListener) {
        this.f34615j.add(Integer.valueOf(resText));
        this.f34617l.add(onClickListener);
        if (resText == C8207R.string.topiclist_code_Copy || resText == C8207R.string.message_to_do || resText == C8207R.string.grouplist_forward) {
            this.f34616k.add(Integer.valueOf(resText));
            this.f34618m.add(onClickListener);
        }
    }

    /* renamed from: d */
    public String m39037d() {
        EMMessage eMMessage = this.f34613h;
        return eMMessage == null ? "" : eMMessage.getMsgId();
    }

    /* renamed from: h */
    public final boolean m39041h() {
        Context context = this.f34612g;
        if (context instanceof LesssonOnlineActivitySw) {
            return ((LesssonOnlineActivitySw) context).getRequestedOrientation() == 0 || this.f34612g.getResources().getConfiguration().orientation == 2;
        }
        return false;
    }

    /* renamed from: i */
    public void m39042i(EMMessage emMessage) {
        this.f34613h = emMessage;
    }

    /* renamed from: k */
    public void m39044k(View anchor, boolean isLeft) {
        this.f34614i = anchor;
        this.f34606a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f34606a.getMeasuredWidth();
        int measuredHeight = this.f34606a.getMeasuredHeight();
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int width = C6515e.m23597b(C6515e.m23600e(anchor.getContext())).getWidth();
        int i11 = iArr[0];
        int iM23592a = (int) C6514d.m23592a(anchor.getContext(), 5.0f);
        int width2 = isLeft ? ((anchor.getWidth() + iM23592a) - measuredWidth) / 2 : ((anchor.getWidth() - iM23592a) - measuredWidth) / 2;
        int i12 = measuredWidth / 2;
        int width3 = (((anchor.getWidth() - iM23592a) / 2) - i12) + i11;
        if (isLeft) {
            width3 += iM23592a;
        }
        this.f34608c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth2 = i12 - (this.f34608c.getMeasuredWidth() / 2);
        if (width3 >= 0) {
            int i13 = width3 + measuredWidth;
            if (i13 > width) {
                width3 = i13 - width;
                measuredWidth2 += width3;
            }
        } else {
            measuredWidth2 += width3;
        }
        ((ViewGroup.MarginLayoutParams) this.f34608c.getLayoutParams()).leftMargin = measuredWidth2;
        int iM23599d = C6515e.m23599d(anchor.getContext());
        anchor.getLocationOnScreen(new int[2]);
        showAsDropDown(anchor, width2, (int) ((((-measuredHeight) - anchor.getHeight()) - C6514d.m23592a(anchor.getContext(), 6.0f)) - (((int) (((r1[1] - iM23599d) - measuredHeight) - C6514d.m23592a(anchor.getContext(), 6.0f))) <= 0 ? r12 : 0)));
    }

    /* renamed from: l */
    public final boolean m39045l() {
        EMMessage eMMessage = this.f34613h;
        if (eMMessage == null || eMMessage.getType() != EMMessage.Type.TXT) {
            return false;
        }
        if (TextUtils.isEmpty(this.f34613h.getStringAttribute(f34604p, ""))) {
            return false;
        }
        EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) this.f34613h.getBody();
        String stringAttribute = this.f34613h.getStringAttribute(f34605q, "");
        if (TextUtils.isEmpty(stringAttribute)) {
            stringAttribute = eMTextMessageBody.getMessage();
        }
        return !TextUtils.equals(r0, stringAttribute);
    }

    /* renamed from: a */
    public static /* synthetic */ void m39034a(C10217h c10217h, int i11) {
        c10217h.getClass();
        C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
        c10217h.dismiss();
        if (c10217h.m39038e().size() > i11) {
            c10217h.m39038e().get(i11).onClick(null);
        }
    }

    /* renamed from: e */
    public final List<View.OnClickListener> m39038e() {
        if (m39045l()) {
            return this.f34618m;
        }
        return this.f34617l;
    }

    /* renamed from: f */
    public final List<Integer> m39039f() {
        if (m39045l()) {
            return this.f34616k;
        }
        return this.f34615j;
    }

    /* renamed from: g */
    public final int m39040g() {
        if (m39041h()) {
            LesssonOnlineActivitySw lesssonOnlineActivitySw = (LesssonOnlineActivitySw) this.f34612g;
            return Math.max(C6515e.m23596a(lesssonOnlineActivitySw).getWidth(), C6515e.m23596a(lesssonOnlineActivitySw).getHeight()) / 2;
        }
        return 0;
    }

    /* renamed from: j */
    public void m39043j(View anchor, boolean isLeft) {
        int i11;
        int measuredWidth;
        C6335d.m22919d().m23008u().mo22909i(f34602n, "showPopupWindow..." + isLeft);
        this.f34614i = anchor;
        int i12 = 0;
        this.f34606a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f34606a.getMeasuredWidth();
        int measuredHeight = this.f34606a.getMeasuredHeight();
        this.f34608c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth2 = this.f34608c.getMeasuredWidth();
        Drawable background = this.f34608c.getBackground();
        background.setTint(anchor.getContext().getResources().getColor(C8207R.color.color_4c4c4c));
        this.f34608c.setBackground(background);
        int[] iArr = new int[2];
        anchor.getLocationInWindow(iArr);
        int width = C6515e.m23597b(C6515e.m23600e(anchor.getContext())).getWidth();
        m39039f().size();
        int iM39040g = m39040g();
        int iM23592a = (int) C6514d.m23592a(anchor.getContext(), 32.0f);
        if (isLeft) {
            int i13 = iArr[0];
            i11 = (-i13) + iM23592a + iM39040g;
            measuredWidth = (((i13 + (anchor.getMeasuredWidth() / 2)) - iM23592a) - (this.f34608c.getMeasuredWidth() / 2)) - iM39040g;
            if (measuredWidth > (this.f34606a.getMeasuredWidth() - measuredWidth2) - C6514d.m23592a(anchor.getContext(), 10.0f)) {
                measuredWidth = (int) ((this.f34606a.getMeasuredWidth() - measuredWidth2) - C6514d.m23592a(anchor.getContext(), 10.0f));
            }
        } else {
            int measuredWidth3 = ((-iArr[0]) + (width - this.f34606a.getMeasuredWidth())) - iM23592a;
            int measuredWidth4 = ((iArr[0] + (anchor.getMeasuredWidth() / 2)) - (width - (this.f34606a.getMeasuredWidth() + iM23592a))) - (this.f34608c.getMeasuredWidth() / 2);
            if (measuredWidth4 < C6514d.m23592a(anchor.getContext(), 10.0f)) {
                measuredWidth4 = (int) C6514d.m23592a(anchor.getContext(), 10.0f);
            }
            i11 = measuredWidth3;
            measuredWidth = measuredWidth4;
        }
        ((ViewGroup.MarginLayoutParams) this.f34608c.getLayoutParams()).leftMargin = measuredWidth;
        int iM23599d = C6515e.m23599d(anchor.getContext());
        anchor.getLocationOnScreen(new int[2]);
        int iM23592a2 = (int) (((r3[1] - iM23599d) - measuredHeight) - C6514d.m23592a(anchor.getContext(), 6.0f));
        if (iM23592a2 <= 0) {
            i12 = iM23592a2;
        }
        showAsDropDown(anchor, i11, (int) ((((-measuredHeight) - anchor.getHeight()) - C6514d.m23592a(anchor.getContext(), 6.0f)) - i12));
        C6335d.m22919d().mo22935D("xoff = " + i11 + " ; arrowOffset = " + measuredWidth);
    }

    /* renamed from: m */
    public void m39046m() {
        if (m39039f().size() > 5) {
            this.f34610e.setLayoutManager(new GridLayoutManager(this.f34606a.getContext(), 5, 1, false));
        } else if (m39039f().size() > 0) {
            this.f34610e.setLayoutManager(new GridLayoutManager(this.f34606a.getContext(), m39039f().size(), 1, false));
        } else {
            this.f34610e.setLayoutManager(new LinearLayoutManager(this.f34606a.getContext()));
        }
        this.f34611f.m38401s(m39039f());
        this.f34611f.notifyDataSetChanged();
    }
}
