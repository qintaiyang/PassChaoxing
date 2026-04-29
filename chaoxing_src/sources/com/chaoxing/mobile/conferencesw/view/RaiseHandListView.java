package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.common.utils.DateUtils;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.RaiseHandsPerson;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24192k;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RaiseHandListView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f38819a;

    /* renamed from: b */
    public SimpleDateFormat f38820b;

    /* renamed from: c */
    public ViewGroup f38821c;

    /* renamed from: d */
    public ListView f38822d;

    /* renamed from: e */
    public TextView f38823e;

    /* renamed from: f */
    public TextView f38824f;

    /* renamed from: g */
    public InterfaceC11406e f38825g;

    /* renamed from: h */
    public C11407f f38826h;

    /* renamed from: i */
    public List<RaiseHandsPerson> f38827i;

    /* renamed from: j */
    public RelativeLayout f38828j;

    /* renamed from: k */
    public TextView f38829k;

    /* renamed from: l */
    public View f38830l;

    /* renamed from: m */
    public RelativeLayout f38831m;

    /* renamed from: n */
    public TextView f38832n;

    /* renamed from: o */
    public View f38833o;

    /* renamed from: p */
    public RelativeLayout f38834p;

    /* renamed from: q */
    public TextView f38835q;

    /* renamed from: r */
    public View f38836r;

    /* renamed from: s */
    public TextView f38837s;

    /* renamed from: t */
    public int f38838t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$a */
    public class C11402a implements Observer<List<RaiseHandsPerson>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> handsPersonList) {
            String str;
            if (handsPersonList == null || handsPersonList.isEmpty()) {
                if (RaiseHandListView.this.f38838t == 2) {
                    RaiseHandListView.this.f38827i.clear();
                    RaiseHandListView.this.f38826h.notifyDataSetChanged();
                    RaiseHandListView.this.f38823e.setVisibility(8);
                    RaiseHandListView.this.f38824f.setVisibility(8);
                    RaiseHandListView.this.f38837s.setVisibility(0);
                }
                RaiseHandListView.this.f38835q.setText(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_screen_share));
                return;
            }
            if (RaiseHandListView.this.f38838t == 2) {
                RaiseHandListView.this.f38827i.clear();
                RaiseHandListView.this.f38827i.addAll(handsPersonList);
                RaiseHandListView.this.f38823e.setVisibility(0);
                RaiseHandListView.this.f38824f.setVisibility(8);
                RaiseHandListView.this.f38837s.setVisibility(8);
            }
            int size = handsPersonList.isEmpty() ? 0 : handsPersonList.size();
            TextView textView = RaiseHandListView.this.f38835q;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_screen_share));
            if (size == 0) {
                str = "";
            } else {
                str = "(" + size + ")";
            }
            sb2.append(str);
            textView.setText(sb2.toString());
            RaiseHandListView.this.f38826h.notifyDataSetChanged();
        }

        public C11402a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$b */
    public class C11403b implements Observer<List<RaiseHandsPerson>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> handsPersonList) {
            String str;
            if (handsPersonList == null || handsPersonList.isEmpty()) {
                if (RaiseHandListView.this.f38838t == 1) {
                    RaiseHandListView.this.f38827i.clear();
                    RaiseHandListView.this.f38826h.notifyDataSetChanged();
                    RaiseHandListView.this.f38823e.setVisibility(8);
                    RaiseHandListView.this.f38824f.setVisibility(8);
                    RaiseHandListView.this.f38837s.setVisibility(0);
                }
                RaiseHandListView.this.f38832n.setText(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_open_video));
                return;
            }
            if (RaiseHandListView.this.f38838t == 1) {
                RaiseHandListView.this.f38827i.clear();
                RaiseHandListView.this.f38827i.addAll(handsPersonList);
                RaiseHandListView.this.f38823e.setVisibility(0);
                RaiseHandListView.this.f38824f.setVisibility(0);
                RaiseHandListView.this.f38837s.setVisibility(8);
            }
            int size = handsPersonList.isEmpty() ? 0 : handsPersonList.size();
            TextView textView = RaiseHandListView.this.f38832n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_open_video));
            if (size == 0) {
                str = "";
            } else {
                str = "(" + size + ")";
            }
            sb2.append(str);
            textView.setText(sb2.toString());
            RaiseHandListView.this.f38826h.notifyDataSetChanged();
        }

        public C11403b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$c */
    public class C11404c implements Observer<List<RaiseHandsPerson>> {
        public C11404c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<RaiseHandsPerson> raiseHandsPeople) {
            String str;
            if (raiseHandsPeople == null || raiseHandsPeople.isEmpty()) {
                if (RaiseHandListView.this.f38838t == 0) {
                    RaiseHandListView.this.f38827i.clear();
                    RaiseHandListView.this.f38826h.notifyDataSetChanged();
                    RaiseHandListView.this.f38823e.setVisibility(8);
                    RaiseHandListView.this.f38824f.setVisibility(8);
                    RaiseHandListView.this.f38837s.setVisibility(0);
                }
                RaiseHandListView.this.f38829k.setText(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_handup));
                return;
            }
            if (RaiseHandListView.this.f38838t == 0) {
                RaiseHandListView.this.f38827i.clear();
                RaiseHandListView.this.f38827i.addAll(raiseHandsPeople);
                RaiseHandListView.this.f38823e.setVisibility(0);
                RaiseHandListView.this.f38824f.setVisibility(0);
                RaiseHandListView.this.f38837s.setVisibility(8);
            }
            int size = raiseHandsPeople.isEmpty() ? 0 : raiseHandsPeople.size();
            TextView textView = RaiseHandListView.this.f38829k;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(RaiseHandListView.this.getContext().getString(C8207R.string.course_online_handup));
            if (size == 0) {
                str = "";
            } else {
                str = "(" + size + ")";
            }
            sb2.append(str);
            textView.setText(sb2.toString());
            RaiseHandListView.this.f38826h.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$d */
    public class C11405d implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ RaiseHandsPerson f38842a;

        /* renamed from: b */
        public final /* synthetic */ C11408g f38843b;

        /* renamed from: c */
        public final /* synthetic */ String f38844c;

        public C11405d(final RaiseHandsPerson val$handsPerson, final C11408g val$holder, final String val$puid) {
            this.f38842a = val$handsPerson;
            this.f38843b = val$holder;
            this.f38844c = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo personInfo) {
            if (personInfo == null) {
                if (TextUtils.equals(this.f38844c, this.f38842a.getHandPuid())) {
                    C26119y.m106942q(RaiseHandListView.this.getContext(), "", this.f38843b.f38852a, C25727R.drawable.icon_user_head_portrait);
                }
            } else if (TextUtils.equals(personInfo.getPuid(), this.f38842a.getHandPuid())) {
                C26119y.m106942q(RaiseHandListView.this.getContext(), personInfo.getPic(), this.f38843b.f38852a, C25727R.drawable.icon_user_head_portrait);
                this.f38843b.f38853b.setText(personInfo.getName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$e */
    public interface InterfaceC11406e {
        /* renamed from: P2 */
        void mo42583P2(int selectType);

        /* renamed from: Z0 */
        void mo42623Z0(RaiseHandsPerson handsPerson, int selectType);

        /* renamed from: h2 */
        void mo42655h2(int selectType);

        /* renamed from: r2 */
        void mo42688r2(RaiseHandsPerson handsPerson, int selectType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$f */
    public class C11407f extends BaseAdapter {

        /* renamed from: a */
        public List<RaiseHandsPerson> f38846a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$f$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ RaiseHandsPerson f38848a;

            public a(final RaiseHandsPerson val$handsPerson) {
                this.f38848a = val$handsPerson;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (RaiseHandListView.this.f38825g != null) {
                    RaiseHandListView.this.f38825g.mo42623Z0(this.f38848a, RaiseHandListView.this.f38838t);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$f$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ RaiseHandsPerson f38850a;

            public b(final RaiseHandsPerson val$handsPerson) {
                this.f38850a = val$handsPerson;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (RaiseHandListView.this.f38825g != null) {
                    RaiseHandListView.this.f38825g.mo42688r2(this.f38850a, RaiseHandListView.this.f38838t);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            C11408g c11408g;
            if (convertView == null) {
                convertView = LayoutInflater.from(RaiseHandListView.this.getContext()).inflate(C8207R.layout.course_raise_hand_list_layout_item, parent, false);
                c11408g = RaiseHandListView.this.new C11408g();
                c11408g.f38852a = (RoundedImageView) convertView.findViewById(C8207R.id.ivPhoto);
                c11408g.f38853b = (TextView) convertView.findViewById(C8207R.id.tvName);
                c11408g.f38854c = (TextView) convertView.findViewById(C8207R.id.tvGroup);
                c11408g.f38855d = (TextView) convertView.findViewById(C8207R.id.tvTime);
                c11408g.f38856e = (TextView) convertView.findViewById(C8207R.id.tvRefuse);
                c11408g.f38857f = (TextView) convertView.findViewById(C8207R.id.tvAgree);
                convertView.setTag(c11408g);
            } else {
                c11408g = (C11408g) convertView.getTag();
            }
            RaiseHandsPerson raiseHandsPerson = this.f38846a.get(position);
            if (raiseHandsPerson != null) {
                c11408g.f38853b.setText(raiseHandsPerson.getHandName());
                C6784m.m24779o(c11408g.f38855d, raiseHandsPerson.getRaiseHandsTime() > 0);
                if (raiseHandsPerson.getRaiseHandsTime() > 0) {
                    C6784m.m24777m(c11408g.f38855d, RaiseHandListView.this.f38820b.format(Long.valueOf(raiseHandsPerson.getRaiseHandsTime())));
                }
                c11408g.f38856e.setOnClickListener(new a(raiseHandsPerson));
                c11408g.f38857f.setOnClickListener(new b(raiseHandsPerson));
                C6784m.m24779o(c11408g.f38854c, !TextUtils.isEmpty(raiseHandsPerson.getGroupName()));
                C6784m.m24777m(c11408g.f38854c, raiseHandsPerson.getGroupName());
                RaiseHandListView.this.m43808o(raiseHandsPerson, c11408g);
            }
            return convertView;
        }

        public C11407f(List<RaiseHandsPerson> list) {
            this.f38846a = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<RaiseHandsPerson> list = this.f38846a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            List<RaiseHandsPerson> list = this.f38846a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.RaiseHandListView$g */
    public class C11408g {

        /* renamed from: a */
        public RoundedImageView f38852a;

        /* renamed from: b */
        public TextView f38853b;

        /* renamed from: c */
        public TextView f38854c;

        /* renamed from: d */
        public TextView f38855d;

        /* renamed from: e */
        public TextView f38856e;

        /* renamed from: f */
        public TextView f38857f;

        public C11408g() {
        }
    }

    public RaiseHandListView(Context context) {
        super(context);
        this.f38820b = new SimpleDateFormat(DateUtils.dateFormat_HHmm);
        this.f38827i = new ArrayList();
        this.f38838t = 0;
        m43807n();
    }

    public void setOnOperateRaiseHandListener(InterfaceC11406e onOperateRaiseHandListener) {
        this.f38825g = onOperateRaiseHandListener;
    }

    /* renamed from: m */
    public final void m43806m() {
        int size;
        String str;
        m43814u();
        List<RaiseHandsPerson> listM41935O3 = LessonOnlineManager.m41732W3(getContext()).m41935O3();
        int size2 = 0;
        if (listM41935O3 != null && !listM41935O3.isEmpty()) {
            size = listM41935O3.size();
        } else {
            size = 0;
        }
        TextView textView = this.f38832n;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_open_video));
        String str2 = "";
        if (size == 0) {
            str = "";
        } else {
            str = "(" + size + ")";
        }
        sb2.append(str);
        textView.setText(sb2.toString());
        List<RaiseHandsPerson> listM41927N3 = LessonOnlineManager.m41732W3(getContext()).m41927N3();
        if (listM41927N3 != null && !listM41927N3.isEmpty()) {
            size2 = listM41927N3.size();
        }
        TextView textView2 = this.f38835q;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(getContext().getString(C8207R.string.course_online_screen_share));
        if (size2 != 0) {
            str2 = "(" + size2 + ")";
        }
        sb3.append(str2);
        textView2.setText(sb3.toString());
    }

    /* renamed from: n */
    public final void m43807n() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.course_raise_hand_list_layout, this);
        this.f38819a = (TextView) findViewById(C8207R.id.raiseHandCount);
        this.f38828j = (RelativeLayout) findViewById(C8207R.id.rl_apply_voice);
        this.f38829k = (TextView) findViewById(C8207R.id.tv_apply_voice);
        this.f38830l = findViewById(C8207R.id.tv_apply_voice_line);
        this.f38831m = (RelativeLayout) findViewById(C8207R.id.rl_apply_video);
        this.f38832n = (TextView) findViewById(C8207R.id.tv_apply_video);
        this.f38833o = findViewById(C8207R.id.tv_apply_video_line);
        this.f38834p = (RelativeLayout) findViewById(C8207R.id.rl_apply_screen_share);
        this.f38835q = (TextView) findViewById(C8207R.id.tv_apply_screen_share);
        this.f38836r = findViewById(C8207R.id.tv_apply_screen_share_line);
        TextView textView = (TextView) findViewById(C8207R.id.tvNoDataTip);
        this.f38837s = textView;
        textView.setVisibility(8);
        this.f38821c = (ViewGroup) findViewById(C8207R.id.rl_close);
        this.f38822d = (ListView) findViewById(C8207R.id.lv_raiseHand);
        this.f38823e = (TextView) findViewById(C8207R.id.tvRefuse);
        this.f38824f = (TextView) findViewById(C8207R.id.tvAgree);
        this.f38821c.setOnClickListener(this);
        this.f38824f.setOnClickListener(this);
        this.f38823e.setOnClickListener(this);
        this.f38828j.setOnClickListener(this);
        this.f38831m.setOnClickListener(this);
        this.f38834p.setOnClickListener(this);
        C11407f c11407f = new C11407f(this.f38827i);
        this.f38826h = c11407f;
        this.f38822d.setAdapter((ListAdapter) c11407f);
        m43806m();
        m43809p();
        m43811r();
        m43810q();
    }

    /* renamed from: o */
    public final void m43808o(RaiseHandsPerson handsPerson, C11408g holder) {
        String handPuid = handsPerson.getHandPuid();
        C24192k.m98527i(getContext()).m98530k(InterfaceC24198n.f91167v, handPuid).observe((LifecycleOwner) getContext(), new C11405d(handsPerson, holder, handPuid));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f38821c) {
            setVisibility(8);
        } else if (v11 == this.f38823e) {
            InterfaceC11406e interfaceC11406e = this.f38825g;
            if (interfaceC11406e != null) {
                interfaceC11406e.mo42655h2(this.f38838t);
            }
        } else if (v11 == this.f38824f) {
            InterfaceC11406e interfaceC11406e2 = this.f38825g;
            if (interfaceC11406e2 != null) {
                interfaceC11406e2.mo42583P2(this.f38838t);
            }
        } else if (v11 == this.f38828j) {
            m43814u();
        } else if (v11 == this.f38831m) {
            m43813t();
        } else if (v11 == this.f38834p) {
            m43812s();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public final void m43809p() {
        LessonOnlineManager.m41732W3(getContext()).m42097h4().observe((LifecycleOwner) getContext(), new C11404c());
    }

    /* renamed from: q */
    public final void m43810q() {
        LessonOnlineManager.m41732W3(getContext()).m42106i4().observe((LifecycleOwner) getContext(), new C11402a());
    }

    /* renamed from: r */
    public final void m43811r() {
        LessonOnlineManager.m41732W3(getContext()).m42115j4().observe((LifecycleOwner) getContext(), new C11403b());
    }

    /* renamed from: s */
    public final void m43812s() {
        int size;
        String str;
        List<RaiseHandsPerson> listM41927N3 = LessonOnlineManager.m41732W3(getContext()).m41927N3();
        if (listM41927N3 != null && !listM41927N3.isEmpty()) {
            size = listM41927N3.size();
        } else {
            size = 0;
        }
        TextView textView = this.f38835q;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_screen_share));
        if (size == 0) {
            str = "";
        } else {
            str = "(" + size + ")";
        }
        sb2.append(str);
        textView.setText(sb2.toString());
        this.f38838t = 2;
        this.f38835q.setTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f38836r.setVisibility(0);
        this.f38829k.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38830l.setVisibility(8);
        this.f38832n.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38833o.setVisibility(8);
        if (listM41927N3 != null && !listM41927N3.isEmpty()) {
            this.f38827i.clear();
            this.f38827i.addAll(listM41927N3);
            this.f38823e.setVisibility(0);
            this.f38824f.setVisibility(0);
            this.f38837s.setVisibility(8);
            this.f38826h.notifyDataSetChanged();
            return;
        }
        this.f38823e.setVisibility(8);
        this.f38824f.setVisibility(8);
        this.f38837s.setVisibility(0);
        this.f38827i.clear();
        this.f38826h.notifyDataSetChanged();
    }

    /* renamed from: t */
    public final void m43813t() {
        int size;
        String str;
        List<RaiseHandsPerson> listM41935O3 = LessonOnlineManager.m41732W3(getContext()).m41935O3();
        if (listM41935O3 != null && !listM41935O3.isEmpty()) {
            size = listM41935O3.size();
        } else {
            size = 0;
        }
        TextView textView = this.f38832n;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_open_video));
        if (size == 0) {
            str = "";
        } else {
            str = "(" + size + ")";
        }
        sb2.append(str);
        textView.setText(sb2.toString());
        this.f38838t = 1;
        this.f38832n.setTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f38833o.setVisibility(0);
        this.f38829k.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38830l.setVisibility(8);
        this.f38835q.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38836r.setVisibility(8);
        if (listM41935O3 != null && !listM41935O3.isEmpty()) {
            this.f38827i.clear();
            this.f38827i.addAll(listM41935O3);
            this.f38823e.setVisibility(0);
            this.f38824f.setVisibility(0);
            this.f38837s.setVisibility(8);
            this.f38826h.notifyDataSetChanged();
            return;
        }
        this.f38823e.setVisibility(8);
        this.f38824f.setVisibility(8);
        this.f38837s.setVisibility(0);
        this.f38827i.clear();
        this.f38826h.notifyDataSetChanged();
    }

    /* renamed from: u */
    public final void m43814u() {
        int size;
        String str;
        List<RaiseHandsPerson> listM41919M3 = LessonOnlineManager.m41732W3(getContext()).m41919M3();
        this.f38838t = 0;
        if (listM41919M3 != null && !listM41919M3.isEmpty()) {
            size = listM41919M3.size();
        } else {
            size = 0;
        }
        TextView textView = this.f38829k;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getContext().getString(C8207R.string.course_online_handup));
        if (size == 0) {
            str = "";
        } else {
            str = "(" + size + ")";
        }
        sb2.append(str);
        textView.setText(sb2.toString());
        this.f38832n.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38833o.setVisibility(8);
        this.f38829k.setTextColor(getResources().getColor(C8207R.color.color_333333));
        this.f38830l.setVisibility(0);
        this.f38835q.setTextColor(getResources().getColor(C25727R.color.color_999999));
        this.f38836r.setVisibility(8);
        if (listM41919M3 != null && !listM41919M3.isEmpty()) {
            this.f38828j.setVisibility(0);
            this.f38827i.clear();
            this.f38827i.addAll(listM41919M3);
            this.f38823e.setVisibility(0);
            this.f38824f.setVisibility(0);
            this.f38837s.setVisibility(8);
            this.f38826h.notifyDataSetChanged();
            return;
        }
        this.f38823e.setVisibility(8);
        this.f38824f.setVisibility(8);
        this.f38837s.setVisibility(0);
        this.f38827i.clear();
        this.f38826h.notifyDataSetChanged();
    }

    public RaiseHandListView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f38820b = new SimpleDateFormat(DateUtils.dateFormat_HHmm);
        this.f38827i = new ArrayList();
        this.f38838t = 0;
        m43807n();
    }

    public RaiseHandListView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38820b = new SimpleDateFormat(DateUtils.dateFormat_HHmm);
        this.f38827i = new ArrayList();
        this.f38838t = 0;
        m43807n();
    }
}
