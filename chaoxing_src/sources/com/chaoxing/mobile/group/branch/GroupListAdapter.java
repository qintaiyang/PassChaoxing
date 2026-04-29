package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupListAdapter extends BaseAdapter {

    /* renamed from: A */
    public static final int f47005A = -65410;

    /* renamed from: B */
    public static final int f47006B = -65411;

    /* renamed from: C */
    public static final String f47007C = "-0xFF84";

    /* renamed from: v */
    public static final int f47008v = 0;

    /* renamed from: w */
    public static final int f47009w = 1;

    /* renamed from: x */
    public static final int f47010x = 0;

    /* renamed from: y */
    public static final int f47011y = -65408;

    /* renamed from: z */
    public static final int f47012z = -65409;

    /* renamed from: a */
    public int f47013a;

    /* renamed from: b */
    public int f47014b;

    /* renamed from: c */
    public boolean f47015c;

    /* renamed from: d */
    public boolean f47016d;

    /* renamed from: e */
    public boolean f47017e;

    /* renamed from: f */
    public boolean f47018f;

    /* renamed from: g */
    public boolean f47019g;

    /* renamed from: h */
    public boolean f47020h;

    /* renamed from: i */
    public Context f47021i;

    /* renamed from: j */
    public List<Group> f47022j;

    /* renamed from: k */
    public List<Group> f47023k;

    /* renamed from: l */
    public List<DynamicDataInfo> f47024l;

    /* renamed from: m */
    public InterfaceC13738b0 f47025m;

    /* renamed from: n */
    public InterfaceC13766y f47026n;

    /* renamed from: o */
    public InterfaceC13765x f47027o;

    /* renamed from: p */
    public InterfaceC13767z f47028p;

    /* renamed from: q */
    public C16694s1 f47029q;

    /* renamed from: r */
    public InterfaceC13736a0 f47030r;

    /* renamed from: s */
    public InterfaceC13740c0 f47031s;

    /* renamed from: t */
    public int f47032t;

    /* renamed from: u */
    public boolean f47033u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        GROUP,
        FOLDER,
        SEPARATOR_RECOMMEND,
        RECOMMEND_GROUP,
        SEPARATOR_MY_GROUP,
        SEPARATOR_DYNAMIC,
        DYNAMIC
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$a */
    public class C13735a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47034a;

        public C13735a(final Group val$item) {
            this.f47034a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            GroupListAdapter.this.f47026n.mo52855E(this.f47034a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$a0 */
    public interface InterfaceC13736a0 {
        /* renamed from: D */
        void mo52775D(Group group);

        /* renamed from: w0 */
        boolean mo52776w0(Group group);

        /* renamed from: y1 */
        boolean mo52777y1(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$b */
    public class ViewOnClickListenerC13737b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47036a;

        public ViewOnClickListenerC13737b(final Group val$item) {
            this.f47036a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupListAdapter.this.f47025m.mo52780J0(this.f47036a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$b0 */
    public interface InterfaceC13738b0 {
        /* renamed from: C1 */
        void mo52778C1(Group parent);

        /* renamed from: D0 */
        void mo52779D0(Group folder);

        /* renamed from: J0 */
        void mo52780J0(Group group);

        /* renamed from: L6 */
        void mo52781L6(Group group);

        /* renamed from: T1 */
        void mo52782T1(Group folder);

        /* renamed from: W1 */
        void mo52783W1(Group group);

        /* renamed from: a0 */
        void mo52784a0(Group group);

        /* renamed from: p8 */
        void mo52785p8(Group group);

        /* renamed from: u1 */
        void mo52786u1(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$c */
    public class ViewOnClickListenerC13739c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47038a;

        public ViewOnClickListenerC13739c(final Group val$item) {
            this.f47038a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupListAdapter.this.f47025m.mo52786u1(this.f47038a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$c0 */
    public interface InterfaceC13740c0 {
        /* renamed from: a */
        void mo52787a();

        boolean isLoading();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$d */
    public class ViewOnClickListenerC13741d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47040a;

        public ViewOnClickListenerC13741d(final Group val$item) {
            this.f47040a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47025m.mo52785p8(this.f47040a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$d0 */
    public static class C13742d0 {

        /* renamed from: a */
        public RoundedImageView f47042a;

        /* renamed from: b */
        public TextView f47043b;

        /* renamed from: c */
        public TextView f47044c;

        /* renamed from: d */
        public TextView f47045d;

        /* renamed from: e */
        public View f47046e;

        public C13742d0(View convertView) {
            this.f47042a = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f47043b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f47044c = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f47045d = (TextView) convertView.findViewById(C8207R.id.tv_join);
            this.f47046e = convertView.findViewById(C8207R.id.divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$e */
    public class ViewOnClickListenerC13743e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47047a;

        public ViewOnClickListenerC13743e(final Group val$item) {
            this.f47047a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47025m.mo52781L6(this.f47047a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$e0 */
    public static class C13744e0 {

        /* renamed from: a */
        public View f47049a;

        /* renamed from: b */
        public TextView f47050b;

        /* renamed from: c */
        public View f47051c;

        /* renamed from: d */
        public ImageView f47052d;

        /* renamed from: e */
        public ProgressBar f47053e;

        public /* synthetic */ C13744e0(View view, ViewOnClickListenerC13752k viewOnClickListenerC13752k) {
            this(view);
        }

        public C13744e0(View convertView) {
            this.f47049a = convertView;
            this.f47050b = (TextView) convertView.findViewById(C8207R.id.tv_separator);
            this.f47051c = convertView.findViewById(C8207R.id.refresh);
            this.f47052d = (ImageView) convertView.findViewById(C8207R.id.iv_refresh);
            this.f47053e = (ProgressBar) convertView.findViewById(C8207R.id.pb_loading);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$f */
    public class ViewOnClickListenerC13745f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47054a;

        public ViewOnClickListenerC13745f(final Group val$item) {
            this.f47054a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupListAdapter.this.f47025m.mo52779D0(this.f47054a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$f0 */
    public static class C13746f0 {

        /* renamed from: a */
        public TextView f47056a;

        /* renamed from: b */
        public ImageView f47057b;

        /* renamed from: c */
        public ProgressBar f47058c;

        public C13746f0(View convertView) {
            this.f47056a = (TextView) convertView.findViewById(C8207R.id.tv_separator);
            this.f47057b = (ImageView) convertView.findViewById(C8207R.id.iv_refresh);
            this.f47058c = (ProgressBar) convertView.findViewById(C8207R.id.pbLoading);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$g */
    public class ViewOnClickListenerC13747g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47059a;

        public ViewOnClickListenerC13747g(final Group val$item) {
            this.f47059a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupListAdapter.this.f47025m.mo52782T1(this.f47059a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$g0 */
    public static class ViewOnClickListenerC13748g0 implements View.OnClickListener {

        /* renamed from: a */
        public WeakReference<GroupListAdapter> f47061a;

        /* renamed from: b */
        public Group f47062b;

        /* renamed from: c */
        public Object f47063c;

        public /* synthetic */ ViewOnClickListenerC13748g0(Object obj, GroupListAdapter groupListAdapter, Group group, ViewOnClickListenerC13752k viewOnClickListenerC13752k) {
            this(obj, groupListAdapter, group);
        }

        public ViewOnClickListenerC13748g0(Object o11, GroupListAdapter listAdapter, Group group) {
            this.f47061a = new WeakReference<>(listAdapter);
            this.f47062b = group;
            this.f47063c = o11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupListAdapter groupListAdapter = this.f47061a.get();
            Object obj = this.f47063c;
            if (obj != null && groupListAdapter != null) {
                if (obj instanceof C13746f0) {
                    if (groupListAdapter.f47031s != null) {
                        groupListAdapter.f47031s.mo52787a();
                    }
                } else if (obj instanceof C13762u) {
                    if (groupListAdapter.f47030r != null) {
                        groupListAdapter.f47030r.mo52775D(this.f47062b);
                    }
                } else if (obj instanceof C13742d0) {
                    if (groupListAdapter.f47025m != null) {
                        groupListAdapter.f47025m.mo52784a0(this.f47062b);
                    }
                } else if (obj instanceof C13763v) {
                    if (groupListAdapter.f47025m != null) {
                        groupListAdapter.f47025m.mo52778C1(this.f47062b);
                    }
                } else if ((obj instanceof C13744e0) && groupListAdapter.f47028p != null) {
                    groupListAdapter.f47028p.mo52859c();
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$h */
    public class ViewOnClickListenerC13749h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47064a;

        public ViewOnClickListenerC13749h(final Group val$item) {
            this.f47064a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47025m.mo52780J0(this.f47064a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$i */
    public class ViewOnClickListenerC13750i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47066a;

        public ViewOnClickListenerC13750i(final Group val$item) {
            this.f47066a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47025m.mo52783W1(this.f47066a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$j */
    public class ViewOnClickListenerC13751j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47068a;

        public ViewOnClickListenerC13751j(final Group val$item) {
            this.f47068a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47025m.mo52783W1(this.f47068a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$k */
    public class ViewOnClickListenerC13752k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47070a;

        public ViewOnClickListenerC13752k(final DynamicDataInfo val$item) {
            this.f47070a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52863g(this.f47070a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$l */
    public class ViewOnClickListenerC13753l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47072a;

        public ViewOnClickListenerC13753l(final DynamicDataInfo val$item) {
            this.f47072a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52864h(this.f47072a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$m */
    public class ViewOnClickListenerC13754m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47074a;

        /* renamed from: b */
        public final /* synthetic */ C13761t f47075b;

        public ViewOnClickListenerC13754m(final DynamicDataInfo val$item, final C13761t val$holder) {
            this.f47074a = val$item;
            this.f47075b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52860d(this.f47074a, this.f47075b.f47094f);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$n */
    public class ViewOnClickListenerC13755n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47077a;

        public ViewOnClickListenerC13755n(final DynamicDataInfo val$item) {
            this.f47077a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52865i(this.f47077a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$o */
    public class ViewOnClickListenerC13756o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47079a;

        public ViewOnClickListenerC13756o(final DynamicDataInfo val$item) {
            this.f47079a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52862f(this.f47079a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$p */
    public class ViewOnClickListenerC13757p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47081a;

        public ViewOnClickListenerC13757p(final DynamicDataInfo val$item) {
            this.f47081a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52858b(this.f47081a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$q */
    public class ViewOnClickListenerC13758q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47083a;

        public ViewOnClickListenerC13758q(final DynamicDataInfo val$item) {
            this.f47083a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListAdapter.this.f47028p.mo52857a(this.f47083a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$r */
    public class C13759r implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ boolean f47085a;

        public C13759r(final boolean val$showReport) {
            this.f47085a = val$showReport;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            C17351f.m67390z(view, attachment, this.f47085a);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$s */
    public class C13760s implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47087a;

        public C13760s(final Group val$item) {
            this.f47087a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            GroupListAdapter.this.f47026n.mo52855E(this.f47087a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$t */
    public static class C13761t {

        /* renamed from: a */
        public DynamicItemImageAndVideoLayout f47089a;

        /* renamed from: b */
        public View f47090b;

        /* renamed from: c */
        public RoundedImageView f47091c;

        /* renamed from: d */
        public ImageView f47092d;

        /* renamed from: e */
        public TextView f47093e;

        /* renamed from: f */
        public ImageView f47094f;

        /* renamed from: g */
        public TextView f47095g;

        /* renamed from: h */
        public TextView f47096h;

        /* renamed from: i */
        public LinearLayout f47097i;

        /* renamed from: j */
        public AttachmentViewLayout f47098j;

        /* renamed from: k */
        public TextView f47099k;

        /* renamed from: l */
        public TextView f47100l;

        /* renamed from: m */
        public TextView f47101m;

        /* renamed from: n */
        public TextView f47102n;

        /* renamed from: o */
        public TextView f47103o;

        /* renamed from: p */
        public FrameLayout f47104p;

        /* renamed from: q */
        public FrameLayout f47105q;

        /* renamed from: r */
        public FrameLayout f47106r;

        public C13761t(View convertView) {
            this.f47090b = convertView;
            this.f47091c = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f47092d = (ImageView) convertView.findViewById(C8207R.id.iv_tag);
            this.f47093e = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f47094f = (ImageView) convertView.findViewById(C8207R.id.iv_arrow);
            this.f47095g = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f47096h = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f47097i = (LinearLayout) convertView.findViewById(C8207R.id.ll_images);
            this.f47098j = (AttachmentViewLayout) convertView.findViewById(C8207R.id.view_attachment);
            this.f47099k = (TextView) convertView.findViewById(C8207R.id.tv_author);
            this.f47100l = (TextView) convertView.findViewById(C8207R.id.tv_time);
            this.f47102n = (TextView) convertView.findViewById(C8207R.id.tv_praise);
            this.f47103o = (TextView) convertView.findViewById(C8207R.id.tv_reply);
            this.f47089a = (DynamicItemImageAndVideoLayout) convertView.findViewById(C8207R.id.vg_images);
            this.f47105q = (FrameLayout) convertView.findViewById(C8207R.id.flPraise);
            this.f47104p = (FrameLayout) convertView.findViewById(C8207R.id.flShare);
            this.f47106r = (FrameLayout) convertView.findViewById(C8207R.id.flReply);
            this.f47101m = (TextView) convertView.findViewById(C8207R.id.tvShare);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$u */
    public static class C13762u {

        /* renamed from: a */
        public TextView f47107a;

        /* renamed from: b */
        public TextView f47108b;

        /* renamed from: c */
        public View f47109c;

        /* renamed from: d */
        public LinearLayout f47110d;

        /* renamed from: e */
        public CheckBox f47111e;

        /* renamed from: f */
        public RelativeLayout f47112f;

        /* renamed from: g */
        public CircleImageView f47113g;

        /* renamed from: h */
        public RelativeLayout f47114h;

        /* renamed from: i */
        public TextView f47115i;

        /* renamed from: j */
        public TextView f47116j;

        /* renamed from: k */
        public TextView f47117k;

        /* renamed from: l */
        public ImageView f47118l;

        /* renamed from: m */
        public LinearLayout f47119m;

        /* renamed from: n */
        public TextView f47120n;

        /* renamed from: o */
        public TextView f47121o;

        /* renamed from: p */
        public TextView f47122p;

        /* renamed from: q */
        public TextView f47123q;

        /* renamed from: r */
        public TextView f47124r;

        public C13762u(View convertView) {
            this.f47109c = convertView;
            this.f47110d = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f47111e = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f47112f = (RelativeLayout) convertView.findViewById(C8207R.id.rl_icon);
            this.f47113g = (CircleImageView) convertView.findViewById(C8207R.id.iv_icon);
            this.f47115i = (TextView) convertView.findViewById(C8207R.id.tv_message_tip);
            this.f47116j = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f47123q = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            this.f47114h = (RelativeLayout) convertView.findViewById(C8207R.id.rl_option);
            this.f47117k = (TextView) convertView.findViewById(C8207R.id.tv_group_count);
            this.f47118l = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f47108b = (TextView) convertView.findViewById(C8207R.id.tvMoveEnterFolder);
            this.f47119m = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f47120n = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f47121o = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f47121o = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f47122p = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            this.f47124r = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f47107a = (TextView) convertView.findViewById(C8207R.id.tv_message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$v */
    public static class C13763v {

        /* renamed from: a */
        public View f47125a;

        /* renamed from: b */
        public LinearLayout f47126b;

        /* renamed from: c */
        public CheckBox f47127c;

        /* renamed from: d */
        public RelativeLayout f47128d;

        /* renamed from: e */
        public RoundedImageView f47129e;

        /* renamed from: f */
        public TextView f47130f;

        /* renamed from: g */
        public TextView f47131g;

        /* renamed from: h */
        public TextView f47132h;

        /* renamed from: i */
        public TextView f47133i;

        /* renamed from: j */
        public TextView f47134j;

        /* renamed from: k */
        public TextView f47135k;

        /* renamed from: l */
        public TextView f47136l;

        /* renamed from: m */
        public ImageView f47137m;

        /* renamed from: n */
        public TextView f47138n;

        /* renamed from: o */
        public ImageView f47139o;

        /* renamed from: p */
        public LinearLayout f47140p;

        /* renamed from: q */
        public TextView f47141q;

        /* renamed from: r */
        public TextView f47142r;

        /* renamed from: s */
        public TextView f47143s;

        public C13763v(View convertView) {
            this.f47125a = convertView;
            this.f47126b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f47127c = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f47128d = (RelativeLayout) convertView.findViewById(C8207R.id.rl_avatar);
            this.f47129e = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f47130f = (TextView) convertView.findViewById(C8207R.id.tv_self);
            this.f47131g = (TextView) convertView.findViewById(C8207R.id.tv_message_tip);
            this.f47132h = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f47133i = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f47134j = (TextView) convertView.findViewById(C8207R.id.tv_message);
            this.f47135k = (TextView) convertView.findViewById(C8207R.id.tv_topic_count);
            this.f47136l = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f47137m = (ImageView) convertView.findViewById(C8207R.id.iv_tag2);
            this.f47138n = (TextView) convertView.findViewById(C8207R.id.tv_tag_1);
            this.f47139o = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f47140p = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f47141q = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f47142r = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f47143s = (TextView) convertView.findViewById(C8207R.id.tv_option3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$w */
    public static class C13764w {

        /* renamed from: a */
        public View f47144a;

        /* renamed from: b */
        public TextView f47145b;

        /* renamed from: c */
        public ImageView f47146c;

        public /* synthetic */ C13764w(View view, ViewOnClickListenerC13752k viewOnClickListenerC13752k) {
            this(view);
        }

        public C13764w(View convertView) {
            this.f47144a = convertView;
            this.f47145b = (TextView) convertView.findViewById(C8207R.id.tv_separator);
            this.f47146c = (ImageView) convertView.findViewById(C8207R.id.iv_operation);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$x */
    public interface InterfaceC13765x {
        /* renamed from: q0 */
        boolean mo52854q0(Group folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$y */
    public interface InterfaceC13766y {
        /* renamed from: E */
        void mo52855E(Group item, boolean checked);

        /* renamed from: z */
        boolean mo52856z(Group item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListAdapter$z */
    public interface InterfaceC13767z {
        /* renamed from: a */
        void mo52857a(DynamicDataInfo dynamic);

        /* renamed from: b */
        void mo52858b(DynamicDataInfo dynamic);

        /* renamed from: c */
        void mo52859c();

        /* renamed from: d */
        void mo52860d(DynamicDataInfo dynamic, View v11);

        /* renamed from: e */
        boolean mo52861e();

        /* renamed from: f */
        void mo52862f(DynamicDataInfo dynamic);

        /* renamed from: g */
        void mo52863g(DynamicDataInfo dynamic);

        int getGroupCount();

        /* renamed from: h */
        void mo52864h(DynamicDataInfo dynamic);

        /* renamed from: i */
        void mo52865i(DynamicDataInfo dynamic);

        /* renamed from: j */
        void mo52866j(DynamicDataInfo dynamic);
    }

    public GroupListAdapter(Context context, List<Group> groupList) {
        this(context, groupList, null, null, 0);
    }

    /* renamed from: R */
    public final String m52753R(int messageCount) {
        return messageCount == 1 ? this.f47021i.getString(C8207R.string.group_list_new_topic_count) : this.f47021i.getString(C8207R.string.group_list_new_topic_count1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: h */
    public final int m52756h(List<Attachment> list_attachment) {
        if (list_attachment != null && !list_attachment.isEmpty()) {
            for (int i11 = 0; i11 < list_attachment.size(); i11++) {
                if (list_attachment.get(i11).getAttachmentType() != 29) {
                    return i11;
                }
            }
            if (list_attachment.size() > 6) {
                return 6;
            }
        }
        return -1;
    }

    /* renamed from: r */
    public final void m52766r(C13762u holder) {
        holder.f47119m.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f47119m.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f47110d.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f47110d.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: v */
    public final void m52770v(C13763v holder) {
        holder.f47140p.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f47140p.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f47126b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f47126b.setLayoutParams(marginLayoutParams);
    }

    public GroupListAdapter(Context context, List<Group> groupList, List<Group> recommendGroupList, List<DynamicDataInfo> dynamicList, int from) {
        this.f47013a = -1;
        this.f47015c = true;
        this.f47016d = true;
        this.f47018f = true;
        this.f47033u = true;
        this.f47021i = context;
        this.f47014b = from;
        this.f47022j = groupList;
        this.f47024l = dynamicList;
        this.f47023k = recommendGroupList;
        if (groupList == null) {
            this.f47022j = new ArrayList();
        }
        if (this.f47024l == null) {
            this.f47024l = new ArrayList();
        }
        if (this.f47023k == null) {
            this.f47023k = new ArrayList();
        }
    }

    /* renamed from: A */
    public void m52736A(InterfaceC13766y onCheckedChangeListener) {
        this.f47026n = onCheckedChangeListener;
    }

    /* renamed from: B */
    public void m52737B(InterfaceC13767z onDynamicItemClick) {
        this.f47028p = onDynamicItemClick;
    }

    /* renamed from: C */
    public void m52738C(InterfaceC13738b0 onOptionsClickedListener) {
        this.f47025m = onOptionsClickedListener;
    }

    /* renamed from: E */
    public void m52740E(InterfaceC13740c0 recommendGroupCallback) {
        this.f47031s = recommendGroupCallback;
    }

    /* renamed from: F */
    public void m52741F(boolean selectable) {
        this.f47017e = selectable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    public final void m52743H(C13744e0 c13744e0) {
        Group group = null;
        Object[] objArr = 0;
        if (this.f47028p.mo52861e()) {
            c13744e0.f47052d.setVisibility(8);
            c13744e0.f47053e.setVisibility(0);
            c13744e0.f47051c.setOnClickListener(null);
        } else {
            c13744e0.f47053e.setVisibility(8);
            c13744e0.f47052d.setVisibility(0);
            c13744e0.f47051c.setOnClickListener(new ViewOnClickListenerC13748g0(c13744e0, this, group, objArr == true ? 1 : 0));
        }
    }

    /* renamed from: I */
    public void m52744I(boolean showFolderList) {
        this.f47019g = showFolderList;
    }

    /* renamed from: J */
    public void m52745J(boolean showMessageTip) {
        this.f47015c = showMessageTip;
    }

    /* renamed from: K */
    public final void m52746K(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: L */
    public void m52747L(boolean slideable) {
        this.f47016d = slideable;
    }

    /* renamed from: M */
    public void m52748M(boolean sortable) {
        this.f47020h = sortable;
    }

    /* renamed from: N */
    public final void m52749N(C13762u holder, final Group item) {
        if (this.f47016d) {
            holder.f47120n.setText(this.f47021i.getString(C8207R.string.common_rename));
            holder.f47120n.setBackgroundResource(C8207R.color.color_commen_stick);
            holder.f47120n.setOnClickListener(new ViewOnClickListenerC13745f(item));
            holder.f47121o.setText(this.f47021i.getString(C8207R.string.grouplist_Delete));
            holder.f47121o.setBackgroundResource(C8207R.color.color_commen_del);
            holder.f47121o.setOnClickListener(new ViewOnClickListenerC13747g(item));
            holder.f47124r.setText(this.f47021i.getString(C8207R.string.bookCollections_Move));
            holder.f47124r.setBackgroundResource(C8207R.color.color_commen_move);
            holder.f47124r.setOnClickListener(new ViewOnClickListenerC13749h(item));
            if (item.getIsFolder() == 1 && item.getTop() == 0) {
                holder.f47122p.setText(this.f47021i.getString(C8207R.string.grouplist_Top));
                holder.f47122p.setBackgroundResource(C8207R.color.color_commen_edit);
                holder.f47122p.setOnClickListener(new ViewOnClickListenerC13750i(item));
                holder.f47122p.setVisibility(0);
            } else {
                holder.f47122p.setText(this.f47021i.getString(C8207R.string.grouplist_Unpin));
                holder.f47122p.setBackgroundResource(C8207R.color.color_commen_edit);
                holder.f47122p.setOnClickListener(new ViewOnClickListenerC13751j(item));
                holder.f47122p.setVisibility(0);
            }
            m52746K(holder.f47109c, !C21091c.m83163b(item));
        } else {
            holder.f47120n.setVisibility(8);
            holder.f47121o.setVisibility(8);
            m52746K(holder.f47109c, false);
        }
        m52766r(holder);
    }

    /* renamed from: O */
    public final void m52750O(final C13763v holder, final Group item) {
        if (this.f47016d) {
            holder.f47141q.setText(this.f47021i.getString(C8207R.string.grouplist_Move));
            holder.f47141q.setBackgroundResource(C8207R.color.color_commen_move);
            holder.f47141q.setOnClickListener(new ViewOnClickListenerC13737b(item));
            GroupAuth groupAuth = item.getGroupAuth();
            if (groupAuth == null) {
                groupAuth = new GroupAuth();
                item.setGroupAuth(groupAuth);
            }
            if (groupAuth.getQuit() == 1) {
                holder.f47142r.setText(this.f47021i.getString(C8207R.string.grouplist_Quit));
                holder.f47142r.setBackgroundResource(C8207R.color.color_commen_del);
                holder.f47142r.setOnClickListener(new ViewOnClickListenerC13739c(item));
                holder.f47142r.setVisibility(0);
            } else {
                holder.f47142r.setVisibility(8);
            }
            if (item.getTop() == 0) {
                holder.f47143s.setText(this.f47021i.getString(C8207R.string.grouplist_Top));
                holder.f47143s.setBackgroundResource(C8207R.color.color_commen_edit);
                holder.f47143s.setOnClickListener(new ViewOnClickListenerC13741d(item));
                holder.f47143s.setVisibility(0);
            } else {
                holder.f47143s.setText(this.f47021i.getString(C8207R.string.grouplist_Unpin));
                holder.f47143s.setBackgroundResource(C8207R.color.color_commen_edit);
                holder.f47143s.setOnClickListener(new ViewOnClickListenerC13743e(item));
                holder.f47143s.setVisibility(0);
            }
            m52746K(holder.f47125a, true);
        } else {
            holder.f47141q.setVisibility(8);
            holder.f47142r.setVisibility(8);
            holder.f47143s.setVisibility(8);
            m52746K(holder.f47125a, false);
        }
        m52770v(holder);
    }

    /* renamed from: P */
    public void m52751P(boolean show) {
        this.f47033u = show;
    }

    /* renamed from: Q */
    public final void m52752Q(C13762u holder, Group item) {
        if (this.f47032t == 1) {
            holder.f47117k.setVisibility(8);
        } else {
            holder.f47117k.setVisibility(0);
        }
        int size = item.getList() != null ? item.getList().size() : 0;
        if (size == 0) {
            holder.f47117k.setText("");
            return;
        }
        holder.f47117k.setText(size + "");
    }

    /* renamed from: f */
    public void m52754f(InterfaceC13736a0 onFolderClickForMoveGroupListener) {
        this.f47030r = onFolderClickForMoveGroupListener;
    }

    /* renamed from: g */
    public int m52755g() {
        return this.f47013a;
    }

    /* renamed from: i */
    public int m52757i() {
        return this.f47032t;
    }

    /* renamed from: j */
    public int m52758j(int position) {
        if (!this.f47015c) {
            return 0;
        }
        int itemViewType = getItemViewType(position);
        if (itemViewType != ViewType.GROUP.ordinal() && itemViewType != ViewType.FOLDER.ordinal()) {
            return 0;
        }
        return GroupManager.m53092I(this.f47021i).m53160y((Group) getItem(position));
    }

    /* renamed from: k */
    public final ArrayList<Attachment> m52759k(List<Attachment> list_attachment) {
        if (list_attachment == null || list_attachment.isEmpty()) {
            return null;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < list_attachment.size(); i11++) {
            Attachment attachment = list_attachment.get(i11);
            if (attachment.getAttachmentType() == 29) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public boolean m52761m() {
        return this.f47018f;
    }

    /* renamed from: p */
    public void m52764p(int editMode) {
        this.f47013a = editMode;
    }

    /* renamed from: q */
    public void m52765q(int FROM_SOURCE) {
        this.f47032t = FROM_SOURCE;
    }

    /* renamed from: s */
    public void m52767s(boolean folderSelectable) {
        this.f47018f = folderSelectable;
    }

    /* renamed from: x */
    public void m52772x(C16694s1 liveHelper) {
        this.f47029q = liveHelper;
    }

    /* renamed from: y */
    public final void m52773y(C13764w holder, Group item) {
        String str;
        InterfaceC13767z interfaceC13767z = this.f47028p;
        int groupCount = interfaceC13767z != null ? interfaceC13767z.getGroupCount() : 0;
        if (groupCount > 0) {
            str = "我的小组(" + groupCount + ")";
        } else {
            str = "我的小组";
        }
        holder.f47145b.setText(str);
        if (this.f47022j.size() == 1) {
            holder.f47146c.setImageResource(C25727R.drawable.ic_up);
        } else {
            holder.f47146c.setImageResource(C25727R.drawable.ic_down);
        }
    }

    /* renamed from: z */
    public void m52774z(InterfaceC13765x onCheckedCallback) {
        this.f47027o = onCheckedCallback;
    }

    /* renamed from: D */
    public final void m52739D(C13742d0 holder, final Group item, int position) {
        if (item.getLogo_img() != null) {
            m52762n(holder.f47042a, item.getLogo_img().getLitimg(), C25727R.drawable.ic_group_head_item);
        }
        holder.f47043b.setText(item.getName());
        String createRealName = item.getCreateRealName();
        String str = "";
        if (createRealName == null) {
            createRealName = "";
        }
        if (item.isShowTopicCount() && !item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_topicCount2() + this.f47021i.getString(C8207R.string.grouplist_list_recommend_tag_topic);
        } else if (item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + this.f47021i.getString(C8207R.string.grouplist_list_recommend_tag_people) + item.getS_topicCount2() + this.f47021i.getString(C8207R.string.grouplist_list_recommend_tag_topic);
        } else if (!item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + this.f47021i.getString(C8207R.string.grouplist_list_recommend_tag_people);
        }
        holder.f47044c.setText(str);
        ViewOnClickListenerC13752k viewOnClickListenerC13752k = null;
        if (item.getStatus_join() == 0) {
            holder.f47045d.setBackgroundResource(C8207R.drawable.btn_join);
            holder.f47045d.setOnClickListener(new ViewOnClickListenerC13748g0(holder, this, item, viewOnClickListenerC13752k));
        } else {
            holder.f47045d.setBackgroundResource(C8207R.drawable.btn_joined);
            holder.f47045d.setOnClickListener(null);
        }
    }

    /* renamed from: G */
    public final void m52742G(C13746f0 holder, Group item) {
        holder.f47056a.setText(item.getName());
        holder.f47058c.setVisibility(8);
        holder.f47057b.setVisibility(8);
        holder.f47057b.setOnClickListener(new ViewOnClickListenerC13748g0(holder, this, item, null));
        InterfaceC13740c0 interfaceC13740c0 = this.f47031s;
        if (interfaceC13740c0 != null && interfaceC13740c0.isLoading()) {
            holder.f47058c.setVisibility(0);
            holder.f47057b.setVisibility(8);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size;
        int size2;
        if (ServiceAppConfig.getCurConfig().getNoGroupRecommendList() == 1) {
            size = this.f47022j.size();
            size2 = this.f47024l.size();
        } else {
            size = this.f47022j.size() + this.f47023k.size();
            size2 = this.f47024l.size();
        }
        return size + size2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (ServiceAppConfig.getCurConfig().getNoGroupRecommendList() == 1) {
            if (position < this.f47022j.size()) {
                return this.f47022j.get(position);
            }
            return this.f47024l.get(position - this.f47022j.size());
        }
        if (position < this.f47022j.size()) {
            return this.f47022j.get(position);
        }
        if (position - this.f47022j.size() < this.f47023k.size()) {
            return this.f47023k.get(position - this.f47022j.size());
        }
        return this.f47024l.get((position - this.f47022j.size()) - this.f47023k.size());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof DynamicDataInfo) {
            if (((DynamicDataInfo) item).getType() == -65411) {
                return ViewType.SEPARATOR_DYNAMIC.ordinal();
            }
            return ViewType.DYNAMIC.ordinal();
        }
        Group group = (Group) item;
        if (group.getIsFolder() == -65408) {
            return ViewType.SEPARATOR_RECOMMEND.ordinal();
        }
        if (group.getIsFolder() == 1) {
            return ViewType.FOLDER.ordinal();
        }
        if (group.getIsFolder() == -65409) {
            return ViewType.RECOMMEND_GROUP.ordinal();
        }
        if (group.getIsFolder() == -65410) {
            return ViewType.SEPARATOR_MY_GROUP.ordinal();
        }
        return ViewType.GROUP.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C13763v c13763v;
        C13764w c13764w;
        C13742d0 c13742d0;
        C13762u c13762u;
        C13746f0 c13746f0;
        C13761t c13761t;
        C13744e0 c13744e0;
        int itemViewType = getItemViewType(position);
        ViewOnClickListenerC13752k viewOnClickListenerC13752k = null;
        if (itemViewType != ViewType.GROUP.ordinal() && itemViewType != ViewType.FOLDER.ordinal() && itemViewType != ViewType.SEPARATOR_MY_GROUP.ordinal() && itemViewType != ViewType.SEPARATOR_RECOMMEND.ordinal() && itemViewType != ViewType.RECOMMEND_GROUP.ordinal()) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) getItem(position);
            if (dynamicDataInfo.getType() == -65411) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_separator_group_list_dynamic, (ViewGroup) null);
                    c13744e0 = new C13744e0(convertView, viewOnClickListenerC13752k);
                    convertView.setTag(c13744e0);
                } else {
                    c13744e0 = (C13744e0) convertView.getTag();
                }
                m52743H(c13744e0);
                return convertView;
            }
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_group_list_dynamic, parent, false);
                c13761t = new C13761t(convertView);
                convertView.setTag(c13761t);
            } else {
                c13761t = (C13761t) convertView.getTag();
            }
            m52763o(c13761t, dynamicDataInfo);
            return convertView;
        }
        Group group = (Group) getItem(position);
        if (itemViewType == ViewType.SEPARATOR_RECOMMEND.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_group_separator, parent, false);
                c13746f0 = new C13746f0(convertView);
                convertView.setTag(c13746f0);
            } else {
                c13746f0 = (C13746f0) convertView.getTag();
            }
            m52742G(c13746f0, group);
            return convertView;
        }
        if (itemViewType == ViewType.FOLDER.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_group_folder, parent, false);
                c13762u = new C13762u(convertView);
                convertView.setTag(c13762u);
            } else {
                c13762u = (C13762u) convertView.getTag();
            }
            m52769u(c13762u, group);
            return convertView;
        }
        if (itemViewType == ViewType.RECOMMEND_GROUP.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_recommend_group, parent, false);
                c13742d0 = new C13742d0(convertView);
                convertView.setTag(c13742d0);
            } else {
                c13742d0 = (C13742d0) convertView.getTag();
            }
            m52739D(c13742d0, group, position);
            return convertView;
        }
        if (itemViewType == ViewType.SEPARATOR_MY_GROUP.ordinal()) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_my_group_separator, parent, false);
                c13764w = new C13764w(convertView, viewOnClickListenerC13752k);
                convertView.setTag(c13764w);
            } else {
                c13764w = (C13764w) convertView.getTag();
            }
            m52773y(c13764w, group);
            return convertView;
        }
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f47021i).inflate(C8207R.layout.item_group, parent, false);
            c13763v = new C13763v(convertView);
            convertView.setTag(c13763v);
        } else {
            c13763v = (C13763v) convertView.getTag();
        }
        m52760l(c13763v);
        m52768t(c13763v, group);
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }

    /* renamed from: l */
    public final void m52760l(C13763v holder) {
        holder.f47133i.setVisibility(0);
    }

    /* renamed from: n */
    public final void m52762n(ImageView ivAvatar, String avatarUrl, int placeholder) {
        C26119y.m106942q(ivAvatar.getContext(), ImageUrlBuilder.m98169l(avatarUrl).m98180k(120).m98171b(), ivAvatar, placeholder);
    }

    /* renamed from: o */
    public final void m52763o(final C13761t holder, final DynamicDataInfo item) {
        String strM98171b;
        Group4Newest circle = item.getCircle();
        Topic4Newest topic = item.getTopic();
        String name = null;
        if (circle != null && circle.getLogo_img() != null) {
            strM98171b = ImageUrlBuilder.m98169l(circle.getLogo_img().getImgUrl()).m98180k(120).m98171b();
        } else {
            strM98171b = null;
        }
        m52762n(holder.f47091c, strM98171b, C25727R.drawable.ic_group_head_item);
        holder.f47091c.setOnClickListener(new ViewOnClickListenerC13752k(item));
        holder.f47092d.setVisibility(8);
        if (circle != null) {
            name = circle.getName();
        }
        holder.f47093e.setText(name);
        holder.f47093e.setOnClickListener(new ViewOnClickListenerC13753l(item));
        holder.f47094f.setVisibility(8);
        holder.f47094f.setOnClickListener(new ViewOnClickListenerC13754m(item, holder));
        if (C26117w.m106865q(topic.getTitle())) {
            holder.f47095g.setVisibility(8);
        } else {
            holder.f47095g.setText(topic.getTitle());
            holder.f47095g.setVisibility(0);
        }
        if (C26117w.m106865q(topic.getContent())) {
            holder.f47096h.setVisibility(8);
        } else {
            holder.f47096h.setText(topic.getContent());
            holder.f47096h.setVisibility(0);
        }
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        if (C22766f.m91330a(content_imgs) && C22766f.m91330a(attachment)) {
            holder.f47095g.setMaxLines(3);
            holder.f47096h.setMaxLines(5);
        } else {
            holder.f47095g.setMaxLines(3);
            holder.f47096h.setMaxLines(3);
        }
        m52771w(holder, content_imgs, item.getTopic());
        if (attachment != null && !attachment.isEmpty()) {
            C17351f.m67375k(holder.f47098j, !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid()));
            List<Attachment> attachment2 = topic.getAttachment();
            int iM52756h = m52756h(attachment2);
            if (iM52756h != -1) {
                holder.f47098j.setVisibility(0);
                if (C26117w.m106852d(topic.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                    C17351f.m67364B(attachment2.get(iM52756h));
                }
                holder.f47098j.m31948n(attachment2, iM52756h);
            } else {
                holder.f47098j.setVisibility(8);
            }
        } else {
            holder.f47098j.setVisibility(8);
        }
        holder.f47099k.setText(topic.getCreaterName());
        holder.f47099k.setOnClickListener(new ViewOnClickListenerC13755n(item));
        holder.f47100l.setText(C22785o0.m91434a(topic.getUpdate_time()));
        int readPersonCount = topic.getReadPersonCount();
        holder.f47101m.setText(this.f47021i.getString(C8207R.string.topic_share));
        if (readPersonCount > 0) {
            holder.f47104p.setOnClickListener(new ViewOnClickListenerC13756o(item));
        }
        if (topic.getIsPraise() == 0) {
            holder.f47102n.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        } else {
            holder.f47102n.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prised, 0, 0, 0);
        }
        if (!topic.isShowPraiseCount()) {
            holder.f47102n.setText(this.f47021i.getString(C8207R.string.topic_like));
        } else {
            holder.f47102n.setText(topic.getS_praiseCount2());
        }
        holder.f47105q.setOnClickListener(new ViewOnClickListenerC13757p(item));
        if (!topic.isShowReplyCount()) {
            holder.f47103o.setText(this.f47021i.getString(C8207R.string.topic_review));
        } else {
            holder.f47103o.setText(topic.getS_replyCount2());
        }
        holder.f47106r.setOnClickListener(new ViewOnClickListenerC13758q(item));
    }

    /* renamed from: t */
    public final void m52768t(C13763v holder, final Group item) {
        String litimg;
        int iM53118M;
        Object objValueOf;
        ViewOnClickListenerC13752k viewOnClickListenerC13752k = null;
        holder.f47127c.setOnCheckedChangeListener(null);
        if (this.f47017e) {
            holder.f47127c.setChecked(this.f47026n.mo52856z(item));
            holder.f47127c.setOnCheckedChangeListener(new C13760s(item));
            holder.f47127c.setVisibility(0);
        } else {
            holder.f47127c.setVisibility(8);
        }
        if (item.getLogo_img() != null) {
            litimg = item.getLogo_img().getLitimg();
        } else {
            litimg = null;
        }
        m52762n(holder.f47129e, litimg, C25727R.drawable.ic_group_head_item);
        holder.f47131g.setVisibility(8);
        if (item.getIsCreater() == 1) {
            holder.f47130f.setVisibility(0);
        } else {
            holder.f47130f.setVisibility(8);
        }
        if (item.getTop() == 0) {
            holder.f47136l.setVisibility(8);
        } else {
            holder.f47136l.setText(this.f47021i.getString(C8207R.string.grouplist_Top));
            holder.f47136l.setVisibility(0);
        }
        if (item.getShowActivity() != 1) {
            holder.f47137m.setVisibility(0);
        } else {
            holder.f47137m.setVisibility(8);
        }
        holder.f47132h.setText(item.getName());
        if (this.f47015c) {
            iM53118M = GroupManager.m53092I(this.f47021i).m53118M(item);
        } else {
            iM53118M = 0;
        }
        if (item.isShowMemberCount()) {
            holder.f47133i.setText(this.f47021i.getString(C8207R.string.grouplist_Sharedwith) + item.getS_memCount2() + this.f47021i.getString(C8207R.string.grouplist_people) + " ");
        } else {
            holder.f47133i.setText("");
        }
        if (iM53118M > 0) {
            TextView textView = holder.f47134j;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            if (iM53118M >= 99) {
                objValueOf = "99+";
            } else {
                objValueOf = Integer.valueOf(iM53118M);
            }
            sb2.append(objValueOf);
            sb2.append(m52753R(iM53118M));
            sb2.append("]");
            textView.setText(sb2.toString());
            holder.f47134j.setVisibility(0);
        } else {
            holder.f47134j.setVisibility(8);
        }
        if (this.f47014b == 1) {
            Group parent = item.getParent();
            if (parent != null) {
                holder.f47135k.setText(parent.getName());
                if (C26117w.m106852d("0", parent.getId())) {
                    holder.f47135k.setOnClickListener(null);
                    holder.f47135k.setTextColor(-5000269);
                } else {
                    holder.f47135k.setTextColor(this.f47021i.getResources().getColor(C8207R.color.blue_0099ff));
                    holder.f47135k.setOnClickListener(new ViewOnClickListenerC13748g0(holder, this, parent, viewOnClickListenerC13752k));
                }
            }
        } else {
            holder.f47135k.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
            holder.f47135k.setTextColor(-5000269);
            if (item.isShowTopicCount()) {
                holder.f47135k.setText(item.getS_topicCount2() + "");
            } else {
                holder.f47135k.setText("");
            }
        }
        if (this.f47020h && item.getTop() == 1) {
            holder.f47139o.setVisibility(0);
        } else {
            holder.f47139o.setVisibility(8);
        }
        m52750O(holder, item);
        int i11 = this.f47013a;
        if (i11 != 1 && i11 != 0) {
            holder.f47135k.setVisibility(0);
        } else {
            holder.f47135k.setVisibility(8);
        }
        if (item.getExtendType() == 1) {
            holder.f47138n.setText(item.getExtendTypeName() + "");
            holder.f47138n.setVisibility(0);
            return;
        }
        holder.f47138n.setVisibility(8);
    }

    /* renamed from: u */
    public final void m52769u(C13762u holder, final Group item) {
        ViewOnClickListenerC13752k viewOnClickListenerC13752k = null;
        holder.f47111e.setOnCheckedChangeListener(null);
        holder.f47108b.setVisibility(8);
        if (this.f47017e) {
            holder.f47111e.setChecked(this.f47026n.mo52856z(item));
            holder.f47111e.setEnabled(true);
            holder.f47111e.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f47111e.setOnCheckedChangeListener(new C13735a(item));
            holder.f47111e.setVisibility(0);
        } else {
            holder.f47111e.setVisibility(8);
        }
        if (C14125v.m54288c(item) == 0) {
            holder.f47114h.setVisibility(8);
            holder.f47112f.setVisibility(8);
        } else if (this.f47019g) {
            InterfaceC13736a0 interfaceC13736a0 = this.f47030r;
            if (interfaceC13736a0 != null) {
                if (interfaceC13736a0.mo52776w0(item)) {
                    holder.f47112f.setVisibility(0);
                } else {
                    holder.f47112f.setVisibility(8);
                }
            }
        } else {
            holder.f47112f.setVisibility(0);
        }
        holder.f47115i.setVisibility(8);
        if (item.getTop() == 1) {
            holder.f47123q.setText(this.f47021i.getString(C8207R.string.grouplist_Top));
            holder.f47123q.setVisibility(0);
        } else {
            holder.f47123q.setVisibility(8);
        }
        holder.f47116j.setText(item.getName());
        if (this.f47019g) {
            InterfaceC13736a0 interfaceC13736a02 = this.f47030r;
            if (interfaceC13736a02 != null && interfaceC13736a02.mo52777y1(item)) {
                holder.f47108b.setVisibility(0);
                holder.f47117k.setVisibility(8);
                holder.f47108b.setOnClickListener(new ViewOnClickListenerC13748g0(holder, this, item, viewOnClickListenerC13752k));
            }
        } else {
            m52752Q(holder, item);
        }
        InterfaceC13765x interfaceC13765x = this.f47027o;
        if (interfaceC13765x != null) {
            if (interfaceC13765x.mo52854q0(item)) {
                holder.f47116j.setTextColor(Color.parseColor("#333333"));
            } else {
                holder.f47116j.setTextColor(Color.parseColor("#999999"));
            }
        }
        if (C21091c.m83163b(item)) {
            holder.f47111e.setOnCheckedChangeListener(null);
            holder.f47111e.setVisibility(8);
            holder.f47113g.setImageResource(C8207R.drawable.ic_group_course);
            holder.f47123q.setVisibility(8);
            holder.f47117k.setText("");
        } else {
            holder.f47113g.setImageResource(C8207R.drawable.ic_group_folder_blue);
        }
        if (this.f47020h && item.getTop() == 1) {
            holder.f47118l.setVisibility(0);
        } else {
            holder.f47118l.setVisibility(8);
        }
        holder.f47107a.setVisibility(8);
        m52749N(holder, item);
        int i11 = this.f47013a;
        if (i11 == 0) {
            m52752Q(holder, item);
        } else if (i11 == 1) {
            holder.f47117k.setVisibility(8);
        }
    }

    /* renamed from: w */
    public final void m52771w(final C13761t holder, List<TopicImage> pTopicImageList, final Topic topic) {
        List<Attachment> attachment = topic.getAttachment();
        ArrayList<Attachment> arrayListM52759k = m52759k(attachment);
        holder.f47089a.setOnOperateItemCallbacks(new C13759r(!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid())));
        if (pTopicImageList != null && !pTopicImageList.isEmpty()) {
            holder.f47097i.setVisibility(0);
            holder.f47089a.setVisibility(0);
            pTopicImageList.size();
            if (arrayListM52759k != null && !arrayListM52759k.isEmpty()) {
                holder.f47089a.m74133n(pTopicImageList, arrayListM52759k);
                return;
            } else {
                holder.f47089a.m74133n(pTopicImageList, null);
                return;
            }
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (arrayListM52759k != null && !arrayListM52759k.isEmpty()) {
                holder.f47089a.m74133n(null, arrayListM52759k);
                holder.f47097i.setVisibility(0);
                holder.f47089a.setVisibility(0);
                return;
            } else {
                holder.f47097i.setVisibility(8);
                holder.f47089a.setVisibility(8);
                return;
            }
        }
        holder.f47097i.setVisibility(8);
        holder.f47089a.setVisibility(8);
    }
}
