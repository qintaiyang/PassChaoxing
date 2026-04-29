package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p740le.C37446k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverHeader extends LinearLayout {

    /* renamed from: k */
    public static final String f72225k = "SelReceiverHeader";

    /* renamed from: a */
    public View f72226a;

    /* renamed from: b */
    public LinearLayout f72227b;

    /* renamed from: c */
    public LinearLayout f72228c;

    /* renamed from: d */
    public InterfaceC19681d f72229d;

    /* renamed from: e */
    public Context f72230e;

    /* renamed from: f */
    public String f72231f;

    /* renamed from: g */
    public int f72232g;

    /* renamed from: h */
    public String f72233h;

    /* renamed from: i */
    public int f72234i;

    /* renamed from: j */
    public String f72235j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.SelReceiverHeader$a */
    public class ViewOnClickListenerC19678a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f72236a;

        public ViewOnClickListenerC19678a(final String val$str) {
            this.f72236a = val$str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelReceiverHeader.this.f72229d != null) {
                SelReceiverHeader.this.f72229d.mo76916a(this.f72236a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.SelReceiverHeader$b */
    public class ViewOnClickListenerC19679b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f72238a;

        public ViewOnClickListenerC19679b(final String val$str) {
            this.f72238a = val$str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelReceiverHeader.this.f72229d != null) {
                SelReceiverHeader.this.f72229d.mo76916a(this.f72238a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.SelReceiverHeader$c */
    public class ViewOnClickListenerC19680c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f72240a;

        public ViewOnClickListenerC19680c(final String val$str) {
            this.f72240a = val$str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelReceiverHeader.this.f72229d != null) {
                SelReceiverHeader.this.f72229d.mo76916a(this.f72240a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.SelReceiverHeader$d */
    public interface InterfaceC19681d {
        /* renamed from: a */
        void mo76916a(String s11);
    }

    public SelReceiverHeader(Context context) {
        super(context);
        m77574d(context);
    }

    public void setData(String[] strs) {
        if (strs != null) {
            this.f72227b.removeAllViews();
            for (String str : strs) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.sel_receiver_item, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvName);
                viewInflate.findViewById(C8207R.id.iv_icon).setVisibility(8);
                m77579i(str, viewInflate);
                textView.setText(str);
                viewInflate.setOnClickListener(new ViewOnClickListenerC19678a(str));
                this.f72227b.addView(viewInflate);
            }
        }
    }

    public void setData2(String[] strs) {
        if (strs != null) {
            this.f72227b.removeAllViews();
            for (String str : strs) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.sel_receiver_item, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvName);
                viewInflate.findViewById(C8207R.id.iv_icon).setVisibility(8);
                textView.setText(str);
                viewInflate.setOnClickListener(new ViewOnClickListenerC19679b(str));
                this.f72227b.addView(viewInflate);
            }
        }
    }

    /* renamed from: c */
    public final String m77573c(int id2) {
        return this.f72230e.getString(id2);
    }

    /* renamed from: d */
    public final void m77574d(Context context) {
        this.f72230e = context;
        this.f72226a = LayoutInflater.from(context).inflate(C8207R.layout.header_sel_receiver, (ViewGroup) null);
        addView(this.f72226a, new RelativeLayout.LayoutParams(-1, -2));
        this.f72227b = (LinearLayout) this.f72226a.findViewById(C8207R.id.llheader1);
        this.f72228c = (LinearLayout) this.f72226a.findViewById(C8207R.id.llheader2);
    }

    /* renamed from: e */
    public void m77575e() {
        TextView textView;
        if (this.f72227b != null) {
            for (int i11 = 0; i11 < this.f72227b.getChildCount(); i11++) {
                ViewGroup viewGroup = (ViewGroup) this.f72227b.getChildAt(i11);
                if (viewGroup != null && (textView = (TextView) viewGroup.findViewById(C8207R.id.tvName)) != null) {
                    String string = textView.getText().toString();
                    if (!C26117w.m106867s(string)) {
                        textView.setText(string);
                    }
                }
            }
        }
    }

    /* renamed from: f */
    public void m77576f(String groupTitle, int groupManageRange, String chatTitle, int chatManageRange, String courseTitle) {
        this.f72231f = groupTitle;
        this.f72232g = groupManageRange;
        this.f72233h = chatTitle;
        this.f72234i = chatManageRange;
        this.f72235j = courseTitle;
    }

    /* renamed from: g */
    public void m77577g(String str, TextView textView) {
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_MyContacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_MyContacts));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_MyFriends), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_MyFriends));
            return;
        }
        if (C26117w.m106852d(m77573c(C25727R.string.pcenter_notes_group_addmember_MyGrouChat), str)) {
            textView.setText(m77573c(C25727R.string.pcenter_notes_group_addmember_MyGrouChat));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_my_Persongroup), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_my_Persongroup));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_my_attention), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_my_attention));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_attention_my), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_attention_my));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass_gl), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass_gl));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_root_contacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_root_contacts));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myCourse), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myCourse));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_root_jointeam), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_root_jointeam));
        } else if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myGroup), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myGroup));
        } else if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myChat), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myChat));
        }
    }

    public LinearLayout getLlheader2() {
        return this.f72228c;
    }

    public InterfaceC19681d getOnHeaderClickListener() {
        return this.f72229d;
    }

    /* renamed from: h */
    public void m77578h(String str, TextView textView) {
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myGroup), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myGroup));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_MyContacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_MyContacts));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_myclass));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_MyFriends), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_MyFriends));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myChat), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myChat));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_my_Persongroup), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_my_Persongroup));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_my_attention), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_my_attention));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_attention_my), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_attention_my));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myCourse), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myCourse));
            return;
        }
        if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_root_contacts), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_root_contacts));
        } else if (C26117w.m106852d(m77573c(C8207R.string.pcenter_contents_myCourse), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_contents_myCourse));
        } else if (C26117w.m106852d(m77573c(C8207R.string.pcenter_message_root_jointeam), str)) {
            textView.setText(m77573c(C8207R.string.pcenter_message_root_jointeam));
        }
    }

    /* renamed from: i */
    public final void m77579i(String str, View view) {
        int i11;
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_icon1);
        imageView.setVisibility(0);
        if (C26117w.m106852d(C37446k.m153821h(this.f72230e, C8207R.string.notice_recipient_organization), str)) {
            imageView.setImageResource(C8207R.drawable.icon_select_receiver_structure);
            return;
        }
        if (C26117w.m106852d(this.f72230e.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), str) || C26117w.m106852d(this.f72230e.getString(C8207R.string.dynamic_my_topic), str) || C26117w.m106852d(this.f72230e.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), str) || (C26117w.m106852d(str, this.f72231f) && ((i11 = this.f72232g) == 1 || i11 == 2))) {
            imageView.setImageResource(C8207R.drawable.icon_select_receiver_group);
            return;
        }
        if (C26117w.m106852d(this.f72230e.getString(C8207R.string.pcenter_contents_myChat), str) || C26117w.m106852d(this.f72230e.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat), str) || (C26117w.m106852d(str, this.f72233h) && this.f72234i == 1)) {
            imageView.setImageResource(C8207R.drawable.icon_select_receiver_chatgroup);
        } else if (C26117w.m106852d(this.f72230e.getString(C8207R.string.pcenter_message_SendWeChat_myclass), str) || C26117w.m106852d(this.f72230e.getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl), str)) {
            imageView.setImageResource(C8207R.drawable.icon_select_receiver_course);
        }
    }

    public void setOnHeaderClickListener(InterfaceC19681d onHeaderClickListener) {
        this.f72229d = onHeaderClickListener;
    }

    public SelReceiverHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77574d(context);
    }

    /* renamed from: a */
    public static /* synthetic */ void m77571a(SelReceiverHeader selReceiverHeader, String str, View view) {
        selReceiverHeader.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC19681d interfaceC19681d = selReceiverHeader.f72229d;
        if (interfaceC19681d != null) {
            interfaceC19681d.mo76916a(str);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public SelReceiverHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77574d(context);
    }

    public void setData2(List<String> data2) {
        if (data2 == null || data2.isEmpty()) {
            return;
        }
        this.f72227b.removeAllViews();
        for (String str : data2) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.sel_receiver_item, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            viewInflate.findViewById(C8207R.id.iv_icon).setVisibility(8);
            textView.setText(str);
            viewInflate.setOnClickListener(new ViewOnClickListenerC19680c(str));
            this.f72227b.addView(viewInflate);
        }
    }

    public void setData(List<String> strs) {
        if (strs == null || strs.isEmpty()) {
            return;
        }
        this.f72227b.removeAllViews();
        for (final String str : strs) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.sel_receiver_item, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvName);
            viewInflate.findViewById(C8207R.id.iv_icon).setVisibility(8);
            textView.setText(str);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.widget.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelReceiverHeader.m77571a(this.f72550a, str, view);
                }
            });
            this.f72227b.addView(viewInflate);
        }
    }
}
