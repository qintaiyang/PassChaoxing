package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.LastTopic;
import com.chaoxing.mobile.group.widget.BadgeView;
import com.chaoxing.mobile.group.widget.GroupHead;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.C21232n;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.RecommendResource;
import com.chaoxing.mobile.resource.RecommendSubscripData;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.flower.C21125h;
import com.chaoxing.mobile.resource.flower.ViewSubPetal;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import ml.C37771h;
import ml.C37773j;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21584x extends BaseAdapter {

    /* renamed from: A */
    public List<RecommendResource> f79443A;

    /* renamed from: B */
    public d0 f79444B;

    /* renamed from: C */
    public x f79445C;

    /* renamed from: D */
    public c0 f79446D;

    /* renamed from: E */
    public C21125h f79447E;

    /* renamed from: F */
    public boolean f79448F;

    /* renamed from: G */
    public g0 f79449G;

    /* renamed from: H */
    public C12049g f79450H;

    /* renamed from: I */
    public w f79451I;

    /* renamed from: J */
    public boolean f79452J;

    /* renamed from: K */
    public C24207u f79453K;

    /* renamed from: L */
    public e0 f79454L;

    /* renamed from: M */
    public i0 f79455M;

    /* renamed from: a */
    public final int f79456a;

    /* renamed from: b */
    public final int f79457b;

    /* renamed from: c */
    public final int f79458c;

    /* renamed from: d */
    public final int f79459d;

    /* renamed from: e */
    public final int f79460e;

    /* renamed from: f */
    public final int f79461f;

    /* renamed from: g */
    public final int f79462g;

    /* renamed from: h */
    public final int f79463h;

    /* renamed from: i */
    public final int f79464i;

    /* renamed from: j */
    public final int f79465j;

    /* renamed from: k */
    public final int f79466k;

    /* renamed from: l */
    public final int f79467l;

    /* renamed from: m */
    public final int f79468m;

    /* renamed from: n */
    public b0 f79469n;

    /* renamed from: o */
    public int f79470o;

    /* renamed from: p */
    public boolean f79471p;

    /* renamed from: q */
    public boolean f79472q;

    /* renamed from: r */
    public boolean f79473r;

    /* renamed from: s */
    public boolean f79474s;

    /* renamed from: t */
    public boolean f79475t;

    /* renamed from: u */
    public Context f79476u;

    /* renamed from: v */
    public LayoutInflater f79477v;

    /* renamed from: w */
    public List<Resource> f79478w;

    /* renamed from: x */
    public List<SharedData> f79479x;

    /* renamed from: y */
    public List<TalentData> f79480y;

    /* renamed from: z */
    public List<Group> f79481z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79482a;

        /* renamed from: b */
        public final /* synthetic */ Object f79483b;

        public a(final Resource val$resource, final Object val$resourceObj) {
            this.f79482a = val$resource;
            this.f79483b = val$resourceObj;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21584x.this.f79449G.mo84456a(this.f79482a.getKey(), this.f79483b, this.f79482a.getCataid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$a0 */
    public class a0 extends u {

        /* renamed from: j */
        public GroupHead f79485j;

        /* renamed from: k */
        public BadgeView f79486k;

        /* renamed from: l */
        public FrameLayout f79487l;

        /* renamed from: m */
        public TextView f79488m;

        /* renamed from: n */
        public TextView f79489n;

        /* renamed from: o */
        public TextView f79490o;

        public a0(View convertView) {
            super(convertView);
            this.f79485j = (GroupHead) convertView.findViewById(C8207R.id.groupHead);
            BadgeView badgeView = new BadgeView(convertView.getContext());
            this.f79486k = badgeView;
            badgeView.setTargetView(this.f79485j);
            this.f79487l = (FrameLayout) convertView.findViewById(C8207R.id.flGroupView);
            this.f79570f = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f79488m = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f79489n = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f79490o = (TextView) convertView.findViewById(C8207R.id.tvFolder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$b */
    public class b implements C21125h.c {

        /* renamed from: a */
        public final /* synthetic */ int f79492a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79493b;

        public b(final int val$position, final Resource val$resource) {
            this.f79492a = val$position;
            this.f79493b = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.flower.C21125h.c
        /* renamed from: a */
        public void mo83486a() {
            C21584x.this.m85210v(this.f79492a, this.f79493b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$b0 */
    public interface b0 {
        /* renamed from: a */
        void mo84458a();

        /* renamed from: b */
        void mo84459b(int position, Resource item);

        /* renamed from: c */
        void mo84460c();

        /* renamed from: d */
        void mo84461d();

        /* renamed from: e */
        void mo84462e(int position, Resource item);

        /* renamed from: f */
        void mo84463f(Resource item);

        /* renamed from: g */
        void mo84464g(int position, Resource item);

        /* renamed from: h */
        void mo84465h(int position, Resource item);

        /* renamed from: i */
        void mo84466i(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79495a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79496b;

        public c(final int val$position, final Resource val$resource) {
            this.f79495a = val$position;
            this.f79496b = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84462e(this.f79495a, this.f79496b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$c0 */
    public interface c0 {
        /* renamed from: a */
        int mo84457a(long cfId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79498a;

        public d(final Resource val$resource) {
            this.f79498a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84463f(this.f79498a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$d0 */
    public interface d0 {
        /* renamed from: a */
        void mo84704a(SharedData user);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79500a;

        public e(final Resource val$resource) {
            this.f79500a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84466i(this.f79500a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$e0 */
    public interface e0 {
        /* renamed from: a */
        RecommendSubscripData mo84708a(Resource resource);

        /* renamed from: b */
        void mo84709b(Resource resource);

        /* renamed from: c */
        void mo84710c(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79502a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79503b;

        public f(final int val$position, final Resource val$resource) {
            this.f79502a = val$position;
            this.f79503b = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21584x.this.f79469n.mo84465h(this.f79502a, this.f79503b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79511a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79512b;

        public g(final int val$position, final Resource val$resource) {
            this.f79511a = val$position;
            this.f79512b = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84464g(this.f79511a, this.f79512b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$g0 */
    public interface g0 {
        /* renamed from: a */
        void mo84456a(String keyId, Object resourceObj, String cataId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79514a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79515b;

        public h(final int val$position, final Resource val$resource) {
            this.f79514a = val$position;
            this.f79515b = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84462e(this.f79514a, this.f79515b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$h0 */
    public class h0 {

        /* renamed from: a */
        public TextView f79517a;

        /* renamed from: b */
        public ImageView f79518b;

        /* renamed from: c */
        public TextView f79519c;

        /* renamed from: d */
        public TextView f79520d;

        /* renamed from: e */
        public TextView f79521e;

        public h0(View convertView) {
            this.f79517a = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f79518b = (ImageView) convertView.findViewById(C8207R.id.ivUser);
            this.f79519c = (TextView) convertView.findViewById(C8207R.id.tvSubscribeCount);
            this.f79521e = (TextView) convertView.findViewById(C8207R.id.tvPraised);
            this.f79520d = (TextView) convertView.findViewById(C8207R.id.btnPraise);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f79523a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79524b;

        public i(final int val$position, final Resource val$resource) {
            this.f79523a = val$position;
            this.f79524b = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84459b(this.f79523a, this.f79524b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$i0 */
    public interface i0 {
        /* renamed from: a */
        boolean mo84455a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79526a;

        public j(final Resource val$resource) {
            this.f79526a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79454L != null) {
                C21584x.this.f79454L.mo84710c(this.f79526a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$j0 */
    public class j0 extends u {

        /* renamed from: j */
        public final TextView f79529j;

        /* renamed from: k */
        public CircleImageView f79530k;

        /* renamed from: l */
        public ImageView f79531l;

        /* renamed from: m */
        public TextView f79532m;

        /* renamed from: n */
        public ImageView f79533n;

        /* renamed from: o */
        public TextView f79534o;

        /* renamed from: p */
        public TextView f79535p;

        /* renamed from: q */
        public ViewSubPetal f79536q;

        /* renamed from: r */
        public TextView f79537r;

        /* renamed from: s */
        public TextView f79538s;

        /* renamed from: t */
        public TextView f79539t;

        /* renamed from: u */
        public RelativeLayout f79540u;

        /* renamed from: v */
        public RelativeLayout f79541v;

        /* renamed from: w */
        public TextView f79542w;

        /* renamed from: x */
        public View f79543x;

        /* renamed from: y */
        public TextView f79544y;

        /* renamed from: z */
        public TextView f79545z;

        public j0(View convertView) {
            super(convertView);
            this.f79530k = (CircleImageView) convertView.findViewById(C8207R.id.ivLogo);
            this.f79532m = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f79538s = (TextView) convertView.findViewById(C8207R.id.tvCreateTag);
            this.f79533n = (ImageView) convertView.findViewById(C8207R.id.ibtnAdd);
            this.f79534o = (TextView) convertView.findViewById(C8207R.id.tvSubCnt);
            this.f79535p = (TextView) convertView.findViewById(C8207R.id.tvPraiseCnt);
            this.f79536q = (ViewSubPetal) convertView.findViewById(C8207R.id.flowerView);
            this.f79537r = (TextView) convertView.findViewById(C8207R.id.tvFolder);
            this.f79539t = (TextView) convertView.findViewById(C8207R.id.tvMsgCount);
            this.f79540u = (RelativeLayout) convertView.findViewById(C8207R.id.rlSearchTag);
            this.f79541v = (RelativeLayout) convertView.findViewById(C8207R.id.rlTag);
            this.f79542w = (TextView) convertView.findViewById(C8207R.id.tvRelate);
            this.f79543x = convertView.findViewById(C8207R.id.rlCataTag);
            this.f79544y = (TextView) convertView.findViewById(C8207R.id.tv_top);
            this.f79545z = (TextView) convertView.findViewById(C8207R.id.ivDownloaded);
            this.f79529j = (TextView) convertView.findViewById(C8207R.id.tvRecentTime);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TalentData f79546a;

        public k(final TalentData val$talent) {
            this.f79546a = val$talent;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            view.getContext().startActivity(C24702w.m101055b(view.getContext(), this.f79546a.getPuid(), this.f79546a.getTid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79548a;

        public l(final Resource val$resource) {
            this.f79548a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79454L != null) {
                C21584x.this.f79454L.mo84709b(this.f79548a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SharedData f79550a;

        public m(final SharedData val$sharedItem) {
            this.f79550a = val$sharedItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79444B != null) {
                C21584x.this.f79444B.mo84704a(this.f79550a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ v f79552a;

        public n(final v val$vHolder) {
            this.f79552a = val$vHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79451I != null) {
                C21584x.this.f79451I.mo84705a(0);
            }
            C21584x.this.m85174B(this.f79552a, 0);
            this.f79552a.f79580g.setVisibility(0);
            this.f79552a.f79581h.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$o */
    public class o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ v f79554a;

        public o(final v val$vHolder) {
            this.f79554a = val$vHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79451I != null) {
                C21584x.this.f79451I.mo84705a(1);
            }
            C21584x.this.m85174B(this.f79554a, 1);
            this.f79554a.f79580g.setVisibility(0);
            this.f79554a.f79581h.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$p */
    public class p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ v f79556a;

        public p(final v val$vHolder) {
            this.f79556a = val$vHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79451I != null) {
                C21584x.this.f79451I.mo84705a(2);
            }
            C21584x.this.m85174B(this.f79556a, 2);
            this.f79556a.f79580g.setVisibility(8);
            this.f79556a.f79581h.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$q */
    public class q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ v f79558a;

        public q(final v val$vHolder) {
            this.f79558a = val$vHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84460c();
                this.f79558a.f79580g.setVisibility(8);
                this.f79558a.f79581h.setVisibility(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$r */
    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C21584x.this.f79469n != null) {
                C21584x.this.f79469n.mo84461d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$s */
    public class s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79561a;

        public s(final Resource val$folderResource) {
            this.f79561a = val$folderResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21584x.this.f79445C.mo85013b(this.f79561a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.x$t */
    public class t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79563a;

        public t(final Resource val$folderResource) {
            this.f79563a = val$folderResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21584x.this.f79445C.mo85013b(this.f79563a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$u */
    public class u {

        /* renamed from: a */
        public View f79565a;

        /* renamed from: b */
        public TextView f79566b;

        /* renamed from: c */
        public TextView f79567c;

        /* renamed from: d */
        public TextView f79568d;

        /* renamed from: e */
        public TextView f79569e;

        /* renamed from: f */
        public TextView f79570f;

        /* renamed from: g */
        public TextView f79571g;

        /* renamed from: h */
        public TextView f79572h;

        public u(View convertView) {
            this.f79565a = convertView.findViewById(C8207R.id.itemContainer);
            this.f79566b = (TextView) convertView.findViewById(C8207R.id.tvStick);
            this.f79567c = (TextView) convertView.findViewById(C8207R.id.tvPublish);
            this.f79568d = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f79569e = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f79570f = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            this.f79571g = (TextView) convertView.findViewById(C8207R.id.tvMsgCount);
            this.f79572h = (TextView) convertView.findViewById(C8207R.id.tvEdit);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$v */
    public class v {

        /* renamed from: a */
        public TextView f79574a;

        /* renamed from: b */
        public View f79575b;

        /* renamed from: c */
        public TextView f79576c;

        /* renamed from: d */
        public View f79577d;

        /* renamed from: e */
        public TextView f79578e;

        /* renamed from: f */
        public View f79579f;

        /* renamed from: g */
        public Button f79580g;

        /* renamed from: h */
        public CircleProgressBar f79581h;

        /* renamed from: i */
        public Button f79582i;

        public v(View convertView) {
            this.f79574a = (TextView) convertView.findViewById(C8207R.id.tvCata);
            this.f79575b = convertView.findViewById(C8207R.id.cataLine);
            this.f79576c = (TextView) convertView.findViewById(C8207R.id.tvFriendSubscri);
            this.f79577d = convertView.findViewById(C8207R.id.subscriLine);
            this.f79578e = (TextView) convertView.findViewById(C8207R.id.tvTalent);
            this.f79579f = convertView.findViewById(C8207R.id.talentLine);
            this.f79580g = (Button) convertView.findViewById(C8207R.id.btnRefresh);
            this.f79581h = (CircleProgressBar) convertView.findViewById(C8207R.id.refreshLoading);
            this.f79582i = (Button) convertView.findViewById(C8207R.id.btn_more);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$w */
    public interface w {
        /* renamed from: a */
        void mo84705a(int type);

        /* renamed from: b */
        int mo84706b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$x */
    public interface x {
        /* renamed from: a */
        Resource mo85012a(Resource src);

        /* renamed from: b */
        void mo85013b(Resource folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$y */
    public class y extends u {

        /* renamed from: j */
        public ImageView f79584j;

        /* renamed from: k */
        public BadgeView f79585k;

        /* renamed from: l */
        public TextView f79586l;

        /* renamed from: m */
        public TextView f79587m;

        /* renamed from: n */
        public TextView f79588n;

        public y(View convertView) {
            super(convertView);
            this.f79584j = (ImageView) convertView.findViewById(C8207R.id.ivFolderLogo);
            BadgeView badgeView = new BadgeView(convertView.getContext());
            this.f79585k = badgeView;
            badgeView.setTargetView(this.f79584j);
            this.f79586l = (TextView) convertView.findViewById(C8207R.id.tvResourceCount);
            this.f79587m = (TextView) convertView.findViewById(C8207R.id.tvShareType);
            this.f79588n = (TextView) convertView.findViewById(C8207R.id.tv_top);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$z */
    public class z {

        /* renamed from: a */
        public ImageView f79590a;

        /* renamed from: b */
        public TextView f79591b;

        /* renamed from: c */
        public TextView f79592c;

        /* renamed from: d */
        public TextView f79593d;

        /* renamed from: e */
        public TextView f79594e;

        public z(View convertView) {
            this.f79590a = (ImageView) convertView.findViewById(C8207R.id.ivLogo);
            this.f79591b = (TextView) convertView.findViewById(C8207R.id.tvUser);
            this.f79592c = (TextView) convertView.findViewById(C8207R.id.tvOpera);
            this.f79593d = (TextView) convertView.findViewById(C8207R.id.tvTime);
            this.f79594e = (TextView) convertView.findViewById(C8207R.id.tvResName);
        }
    }

    public C21584x(Context context, List<Resource> resourceList) {
        this(context, resourceList, new ArrayList(), new ArrayList(), new ArrayList());
    }

    /* renamed from: B */
    public final void m85174B(v vHolder, int type) {
        if (type == 0) {
            vHolder.f79574a.setTextColor(this.f79476u.getResources().getColor(C8207R.color.blue1));
            vHolder.f79575b.setVisibility(0);
            vHolder.f79576c.setTextColor(Color.parseColor("#666666"));
            vHolder.f79577d.setVisibility(8);
            vHolder.f79578e.setTextColor(Color.parseColor("#666666"));
            vHolder.f79579f.setVisibility(8);
            return;
        }
        if (type == 1) {
            vHolder.f79574a.setTextColor(Color.parseColor("#666666"));
            vHolder.f79575b.setVisibility(8);
            vHolder.f79576c.setTextColor(this.f79476u.getResources().getColor(C8207R.color.blue1));
            vHolder.f79577d.setVisibility(0);
            vHolder.f79578e.setTextColor(Color.parseColor("#666666"));
            vHolder.f79579f.setVisibility(8);
            return;
        }
        if (type == 2) {
            vHolder.f79574a.setTextColor(Color.parseColor("#666666"));
            vHolder.f79575b.setVisibility(8);
            vHolder.f79576c.setTextColor(Color.parseColor("#666666"));
            vHolder.f79577d.setVisibility(8);
            vHolder.f79578e.setTextColor(this.f79476u.getResources().getColor(C8207R.color.blue1));
            vHolder.f79579f.setVisibility(0);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 7;
    }

    /* renamed from: t */
    public final boolean m85208t(Resource resource) {
        return resource != null && resource.getCfid() == -65281;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.x$f0 */
    public static class f0 {

        /* renamed from: a */
        public final View f79505a;

        /* renamed from: b */
        public CircleImageView f79506b;

        /* renamed from: c */
        public TextView f79507c;

        /* renamed from: d */
        public TextView f79508d;

        /* renamed from: e */
        public TextView f79509e;

        /* renamed from: f */
        public TextView f79510f;

        public f0(View contentView) {
            this.f79505a = contentView;
            this.f79506b = (CircleImageView) contentView.findViewById(C8207R.id.ivLogo);
            this.f79507c = (TextView) contentView.findViewById(C8207R.id.tvTitle);
            this.f79508d = (TextView) contentView.findViewById(C8207R.id.tvContent);
            this.f79509e = (TextView) contentView.findViewById(C8207R.id.tvSubCnt);
            this.f79510f = (TextView) contentView.findViewById(C8207R.id.tv_subscribe);
        }
    }

    public C21584x(Context context, List<Resource> resourceList, List<SharedData> friendsSubData, List<TalentData> talentStudyRoomList, List<RecommendResource> recommendResources) {
        this.f79461f = 7;
        this.f79462g = 0;
        this.f79463h = 1;
        this.f79464i = 2;
        this.f79465j = 3;
        this.f79466k = 4;
        this.f79467l = 5;
        this.f79468m = 6;
        this.f79471p = false;
        this.f79472q = false;
        this.f79473r = false;
        this.f79474s = false;
        this.f79475t = true;
        this.f79452J = true;
        this.f79476u = context;
        this.f79478w = resourceList;
        this.f79479x = friendsSubData;
        this.f79480y = talentStudyRoomList;
        this.f79443A = recommendResources;
        this.f79477v = LayoutInflater.from(context);
        this.f79456a = (int) C6514d.m23592a(context, 14.0f);
        this.f79457b = (int) C6514d.m23592a(context, 12.0f);
        this.f79458c = (int) C6514d.m23595d(context, 16.0f);
        this.f79459d = 100;
        this.f79460e = 100;
        this.f79450H = C12049g.m46431n(context);
        this.f79453K = C24207u.m98746M(context);
    }

    /* renamed from: c */
    public static /* synthetic */ int m85166c(C21584x c21584x, int i11) {
        int i12 = c21584x.f79470o + i11;
        c21584x.f79470o = i12;
        return i12;
    }

    /* renamed from: A */
    public void m85173A(w clickType) {
        this.f79451I = clickType;
    }

    /* renamed from: C */
    public void m85175C(x folderCallback) {
        this.f79445C = folderCallback;
    }

    /* renamed from: D */
    public final void m85176D(y vHolder, int position) {
        int i11;
        String string;
        vHolder.f79587m.setVisibility(8);
        m85204p(position, vHolder);
        Resource resource = (Resource) getItem(position);
        FolderInfo folderInfo = (FolderInfo) resource.getContents();
        vHolder.f79570f.setText(folderInfo.getFolderName());
        int i12 = C25727R.drawable.ic_folder_private;
        if (folderInfo.getShareType() == 0) {
            string = this.f79476u.getString(C8207R.string.note_SharewithPublic);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else if (folderInfo.getShareType() == 2) {
            string = this.f79476u.getString(C8207R.string.bookCollections_Private);
            i11 = C25727R.drawable.ic_folder_private;
        } else if (folderInfo.getShareType() == 3) {
            string = this.f79476u.getString(C8207R.string.note_SharewithFriends);
            i11 = C25727R.drawable.ic_cloud_share_folder;
        } else {
            i11 = i12;
            string = "";
        }
        if (!C26117w.m106865q(string)) {
            vHolder.f79587m.setText(string);
            vHolder.f79587m.setVisibility(0);
        }
        if (!this.f79472q) {
            if (resource.getTopsign() == 1) {
                vHolder.f79588n.setVisibility(0);
            } else {
                vHolder.f79588n.setVisibility(8);
            }
        }
        vHolder.f79584j.setImageResource(i11);
        vHolder.f79585k.setVisibility(8);
        c0 c0Var = this.f79446D;
        if (c0Var != null && !this.f79448F && this.f79475t) {
            vHolder.f79571g.setVisibility(8);
            int iMo84457a = this.f79446D.mo84457a(folderInfo.getCfid());
            vHolder.f79586l.setText(iMo84457a + "");
            vHolder.f79586l.setVisibility(0);
            return;
        }
        if (c0Var == null || !this.f79448F) {
            vHolder.f79571g.setVisibility(8);
            vHolder.f79586l.setVisibility(8);
            return;
        }
        vHolder.f79571g.setVisibility(8);
        int iMo84457a2 = this.f79446D.mo84457a(folderInfo.getCfid());
        vHolder.f79586l.setText(iMo84457a2 + "");
        vHolder.f79586l.setVisibility(0);
    }

    /* renamed from: E */
    public final void m85177E(z vHolder, final Object item) {
        if (item instanceof SharedData) {
            SharedData sharedData = (SharedData) item;
            vHolder.f79591b.setText(this.f79453K.m98815b0(sharedData.getUid() + "", sharedData.getUname()));
            vHolder.f79592c.setText(sharedData.getActionStr());
            vHolder.f79593d.setText(C22785o0.m91434a(sharedData.getInsertTime()));
            vHolder.f79594e.setText(sharedData.getTitle());
            vHolder.f79591b.setOnClickListener(new m(sharedData));
            m85213y(vHolder.f79590a, sharedData.getCover(), C25727R.drawable.ic_resource_default);
        }
    }

    /* renamed from: H */
    public void m85180H(boolean hisSubscription) {
        this.f79448F = hisSubscription;
    }

    /* renamed from: I */
    public void m85181I(boolean isHisSubscripe) {
        this.f79472q = isHisSubscripe;
    }

    /* renamed from: J */
    public void m85182J(boolean isInFolder) {
        this.f79471p = isInFolder;
    }

    /* renamed from: K */
    public void m85183K(boolean isInSort) {
        this.f79474s = isInSort;
    }

    /* renamed from: L */
    public void m85184L(boolean isResRecommendFolder) {
        this.f79473r = isResRecommendFolder;
    }

    /* renamed from: M */
    public void m85185M(c0 messageCountLoader) {
        this.f79446D = messageCountLoader;
    }

    /* renamed from: N */
    public void m85186N(d0 onUserClickListener) {
        this.f79444B = onUserClickListener;
    }

    /* renamed from: O */
    public void m85187O(boolean operable) {
        this.f79475t = operable;
    }

    /* renamed from: P */
    public void m85188P(b0 optionButtonListener) {
        this.f79469n = optionButtonListener;
    }

    /* renamed from: Q */
    public void m85189Q(e0 recommendItemListener) {
        this.f79454L = recommendItemListener;
    }

    /* renamed from: S */
    public void m85191S(g0 callBack) {
        this.f79449G = callBack;
    }

    /* renamed from: T */
    public final void m85192T(j0 vHolder, int position) {
        ResourceLog resourceLogM155390t;
        Resource resourceMo85012a;
        FolderInfo folderInfo;
        int i11;
        int i12 = C25727R.drawable.ic_resource_default;
        Resource resource = this.f79478w.get(position);
        vHolder.f79537r.setVisibility(8);
        if (resource != null) {
            vHolder.f79539t.setVisibility(8);
            m85205q(vHolder, resource);
            if (this.f79472q) {
                vHolder.f79533n.setVisibility(8);
            } else {
                m85206r(position, vHolder);
                m85204p(position, vHolder);
            }
            Object contents = resource.getContents();
            vHolder.f79532m.setVisibility(8);
            vHolder.f79570f.setMaxLines(2);
            vHolder.f79570f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            vHolder.f79538s.setVisibility(8);
            vHolder.f79530k.setVisibility(0);
            vHolder.f79534o.setVisibility(8);
            vHolder.f79536q.setVisibility(8);
            vHolder.f79542w.setVisibility(8);
            vHolder.f79543x.setVisibility(8);
            vHolder.f79544y.setVisibility(8);
            vHolder.f79545z.setVisibility(8);
            if (contents instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) contents;
                vHolder.f79570f.setText(appInfo.getName());
                if (C26117w.m106852d(appInfo.getCataId(), "0") || C26117w.m106852d(appInfo.getCataId(), "100000009") || C26117w.m106852d(appInfo.getCataId(), "100000003")) {
                    if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
                        i11 = C8207R.drawable.home_icon_bookshelf;
                    } else if (C26117w.m106852d(appInfo.getAppId(), this.f79476u.getString(C8207R.string.site_id_res_book_mark))) {
                        i11 = C8207R.drawable.ic_resource_bookmark;
                    } else if (C26117w.m106852d(appInfo.getAppId(), this.f79476u.getString(C8207R.string.site_id_res_course))) {
                        i11 = C8207R.drawable.ic_resource_course;
                    } else if (C26117w.m106852d(appInfo.getAppId(), this.f79476u.getString(C8207R.string.site_id_res_cloud))) {
                        i11 = C8207R.drawable.ic_resource_cloud;
                    } else if (C26117w.m106852d(appInfo.getAppId(), this.f79476u.getString(C8207R.string.site_id_res_down))) {
                        i11 = C8207R.drawable.img_downloadcenter;
                    } else {
                        i11 = C8207R.drawable.home_icon_default;
                        logoUrl = appInfo.getLogoUrl();
                    }
                    m85213y(vHolder.f79530k, logoUrl, i11);
                } else {
                    if (C26117w.m106852d(appInfo.getCataId(), "100000001")) {
                        if (this.f79472q) {
                            m85206r(position, vHolder);
                        }
                        String author = appInfo.getAuthor();
                        if (!C26117w.m106867s(author)) {
                            vHolder.f79532m.setText(Html.fromHtml(author));
                            vHolder.f79532m.setVisibility(0);
                        }
                        if (this.f79472q || this.f79473r) {
                            m85203o(vHolder, appInfo.getName(), position, resource);
                        }
                        if (!this.f79472q && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                            vHolder.f79538s.setVisibility(0);
                        }
                    } else if (C26117w.m106852d(appInfo.getCataId(), "100000006")) {
                        String unit = appInfo.getUnit();
                        if (!C26117w.m106867s(unit)) {
                            vHolder.f79532m.setText(unit);
                            vHolder.f79532m.setVisibility(0);
                        }
                        if (this.f79472q) {
                            m85206r(position, vHolder);
                        }
                    }
                    m85213y(vHolder.f79530k, appInfo.getLogoUrl(), i12);
                }
            } else if (contents instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) contents;
                vHolder.f79570f.setText(rssChannelInfo.getChannel());
                String logoUrl = rssChannelInfo.getLogoUrl();
                if (C26117w.m106867s(logoUrl)) {
                    logoUrl = rssChannelInfo.getImgUrl();
                }
                if (C26117w.m106852d(resource.getCataid(), "100000005")) {
                    m85206r(position, vHolder);
                } else if (C26117w.m106852d(resource.getCataid(), "100000011")) {
                    vHolder.f79570f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79476u.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
                    vHolder.f79532m.setText(rssChannelInfo.getVideoOwner());
                    vHolder.f79532m.setVisibility(0);
                } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
                    i12 = C8207R.drawable.iv_audio_nomal;
                    vHolder.f79570f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79476u.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
                    vHolder.f79532m.setText("共" + rssChannelInfo.getEpisode() + "集");
                    vHolder.f79532m.setVisibility(0);
                }
                m85213y(vHolder.f79530k, logoUrl, i12);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                vHolder.f79570f.setText(clazz.course.name);
                String str = clazz.course.teacherfactor;
                if (!C26117w.m106867s(str)) {
                    vHolder.f79532m.setText(str);
                    vHolder.f79532m.setVisibility(0);
                }
                int i13 = C8207R.drawable.resource_course_logo;
                CircleImageView circleImageView = vHolder.f79530k;
                Course course = clazz.course;
                m85213y(circleImageView, course != null ? course.imageurl : null, i13);
            } else if (contents instanceof Course) {
                Course course2 = (Course) contents;
                vHolder.f79570f.setText(course2.name);
                String str2 = course2.teacherfactor;
                if (!C26117w.m106867s(str2)) {
                    vHolder.f79532m.setText(str2);
                    vHolder.f79532m.setVisibility(0);
                }
                if (C26117w.m106852d(course2.createrid, AccountManager.m97946E().m97969F().getPuid())) {
                    vHolder.f79538s.setVisibility(0);
                }
                m85213y(vHolder.f79530k, course2.imageurl, C8207R.drawable.resource_course_logo);
            } else if (contents instanceof FolderInfo) {
                FolderInfo folderInfo2 = (FolderInfo) contents;
                vHolder.f79570f.setText(folderInfo2.getFolderName());
                if (C26117w.m106852d(resource.getCataid(), "100000014")) {
                    m85213y(vHolder.f79530k, folderInfo2.getLogopath(), C25727R.drawable.ic_resource_default);
                }
            } else if (contents instanceof ResVideo) {
                ResVideo resVideo = (ResVideo) contents;
                vHolder.f79570f.setText(resVideo.getTitle());
                vHolder.f79570f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79476u.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
                vHolder.f79532m.setText(resVideo.getCreator());
                vHolder.f79532m.setVisibility(0);
                m85213y(vHolder.f79530k, resVideo.getImgUrl(), C25727R.drawable.ic_resource_default);
            } else {
                String str3 = "";
                if (contents instanceof ResWeb) {
                    ResWeb resWeb = (ResWeb) contents;
                    vHolder.f79570f.setText(resWeb.getResTitle());
                    SourceConfig sourceConfig = resWeb.getSourceConfig();
                    if (sourceConfig != null) {
                        if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                            if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                                str3 = "" + sourceConfig.getAuthor();
                            }
                            if (!C26117w.m106865q(sourceConfig.getMagname())) {
                                if (!C26117w.m106865q(str3)) {
                                    str3 = str3 + C3734b.f7400h;
                                }
                                str3 = str3 + sourceConfig.getMagname();
                            }
                        } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                            if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                                str3 = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                            }
                            if (!C26117w.m106865q(sourceConfig.getMagname())) {
                                str3 = str3 + sourceConfig.getMagname() + ",";
                            }
                            if (!C26117w.m106865q(sourceConfig.getYear())) {
                                str3 = str3 + sourceConfig.getYear();
                            }
                            if (!C26117w.m106865q(sourceConfig.getIssue())) {
                                str3 = str3 + "(" + sourceConfig.getIssue() + ")";
                            }
                            if (!C26117w.m106865q(sourceConfig.getPage())) {
                                if (!C26117w.m106865q(str3)) {
                                    str3 = str3 + Constants.COLON_SEPARATOR;
                                }
                                str3 = str3 + sourceConfig.getPage() + C3734b.f7400h;
                            }
                        }
                    }
                    if (!C26117w.m106865q(str3)) {
                        vHolder.f79532m.setText(str3);
                        vHolder.f79532m.setVisibility(0);
                    }
                    m85213y(vHolder.f79530k, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
                } else if (contents instanceof Region) {
                    Region region = (Region) contents;
                    m85213y(vHolder.f79530k, region.getAppLogo(), C25727R.drawable.ic_resource_default);
                    vHolder.f79570f.setText(region.getName());
                    if (!this.f79472q && C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
                        vHolder.f79538s.setVisibility(0);
                    }
                } else if (contents instanceof YunPan) {
                    YunPan yunPan = (YunPan) contents;
                    m85213y(vHolder.f79530k, "", C10355f0.m39444F(this.f79476u, yunPan));
                    vHolder.f79570f.setText(yunPan.getName());
                } else if (contents instanceof ResTopic) {
                    ResTopic resTopic = (ResTopic) contents;
                    if (resTopic.getImgs() == null || resTopic.getImgs().isEmpty()) {
                        m85213y(vHolder.f79530k, null, C25727R.drawable.ic_resource_topic);
                    } else {
                        m85213y(vHolder.f79530k, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
                    }
                    vHolder.f79570f.setText(resTopic.getTitle());
                } else if (contents instanceof ResNote) {
                    ResNote resNote = (ResNote) contents;
                    if (resNote.getImgs() == null || resNote.getImgs().isEmpty()) {
                        m85213y(vHolder.f79530k, null, C25727R.drawable.ic_resource_note);
                    } else {
                        m85213y(vHolder.f79530k, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
                    }
                    vHolder.f79570f.setText(resNote.getTitle());
                }
            }
            x xVar = this.f79445C;
            if (xVar != null && (resourceMo85012a = xVar.mo85012a(resource)) != null && (folderInfo = (FolderInfo) resourceMo85012a.getContents()) != null && !C26117w.m106867s(folderInfo.getFolderName())) {
                vHolder.f79537r.setText(folderInfo.getFolderName());
                vHolder.f79537r.setOnClickListener(new t(resourceMo85012a));
                if (folderInfo.getCfid() == -1) {
                    vHolder.f79537r.setTextColor(-16737793);
                    vHolder.f79537r.setClickable(true);
                } else {
                    vHolder.f79537r.setTextColor(-16737793);
                    vHolder.f79537r.setClickable(true);
                }
                vHolder.f79537r.setVisibility(0);
            }
            if (this.f79449G != null && m85211w(resource.getCataid()) && !this.f79448F) {
                vHolder.f79542w.setVisibility(0);
                vHolder.f79542w.setOnClickListener(new a(resource, contents));
            }
        }
        vHolder.f79529j.setVisibility(8);
        if (m85208t(resource) && (resourceLogM155390t = C37771h.m155367z(this.f79476u).m155390t(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) != null) {
            vHolder.f79529j.setText(m85200l(resourceLogM155390t.getUpdateTime()));
            vHolder.f79529j.setVisibility(0);
        }
        if (resource.getTopsign() == 1) {
            vHolder.f79544y.setVisibility(0);
        }
        int iM23592a = (int) C6514d.m23592a(this.f79476u, 6.0f);
        int iM23592a2 = (int) C6514d.m23592a(this.f79476u, 4.0f);
        if (vHolder.f79536q.getVisibility() == 0) {
            iM23592a = (int) (iM23592a + C6514d.m23592a(this.f79476u, 32.0f));
            iM23592a2 = (int) (iM23592a2 + C6514d.m23592a(this.f79476u, 32.0f));
        }
        if (vHolder.f79544y.getVisibility() == 0) {
            iM23592a = (int) (iM23592a + C6514d.m23592a(this.f79476u, 34.0f));
            iM23592a2 = (int) (iM23592a2 + C6514d.m23592a(this.f79476u, 34.0f));
        }
        if (vHolder.f79545z.getVisibility() == 0) {
            iM23592a = (int) (iM23592a + C6514d.m23592a(this.f79476u, 34.0f));
            iM23592a2 = (int) (iM23592a2 + C6514d.m23592a(this.f79476u, 34.0f));
        }
        if (iM23592a <= C6514d.m23592a(this.f79476u, 2.0f)) {
            iM23592a = 0;
            iM23592a2 = 0;
        }
        vHolder.f79570f.setPadding(0, 0, iM23592a, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f79541v.getLayoutParams();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        marginLayoutParams.leftMargin = -iM23592a2;
        vHolder.f79541v.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: U */
    public void m85193U(C21125h subFlowerLoader) {
        this.f79447E = subFlowerLoader;
    }

    /* renamed from: V */
    public final void m85194V(final h0 vHolder, final Object item) {
        if (item instanceof TalentData) {
            TalentData talentData = (TalentData) item;
            vHolder.f79517a.setText(this.f79453K.m98813Z(talentData.getPuid(), talentData.getName()));
            if (talentData.getSubCnt() == 0) {
                vHolder.f79519c.setVisibility(8);
            } else {
                vHolder.f79519c.setVisibility(0);
                vHolder.f79519c.setText(talentData.getSubCnt() + "");
            }
            C26119y.m106942q(this.f79476u, talentData.getPic(), vHolder.f79518b, C25727R.drawable.icon_user_head_portrait);
            vHolder.f79518b.setOnClickListener(new k(talentData));
        }
    }

    /* renamed from: W */
    public void m85195W(boolean topEnable) {
        this.f79452J = topEnable;
    }

    /* renamed from: X */
    public void m85196X(i0 callBack) {
        this.f79455M = callBack;
    }

    /* renamed from: Y */
    public void m85197Y(List<Group> mSubGroupsInfo) {
        this.f79481z = mSubGroupsInfo;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f79478w.size() ? this.f79478w.get(position) : (m85198j() == null || m85198j().mo84706b() != 1) ? (m85198j() == null || m85198j().mo84706b() != 2) ? this.f79443A.get(position - this.f79478w.size()) : this.f79480y.get(position - this.f79478w.size()) : this.f79479x.get(position - this.f79478w.size());
    }

    /* renamed from: j */
    public w m85198j() {
        return this.f79451I;
    }

    /* renamed from: k */
    public final String m85199k(String key) {
        if (key == null) {
            return null;
        }
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: l */
    public final String m85200l(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: m */
    public String m85201m(int id2) {
        return this.f79476u.getString(id2);
    }

    /* renamed from: o */
    public final void m85203o(final j0 vHolder, final String title, final int position, final Resource resource) {
        C21125h c21125h = this.f79447E;
        if (c21125h == null) {
            return;
        }
        c21125h.m83481d(vHolder.f79536q, resource.getKey(), title, new b(position, resource));
    }

    /* renamed from: p */
    public final void m85204p(final int position, u vHolder) {
        int length;
        int i11;
        int i12;
        int length2;
        TextView textView = vHolder.f79567c;
        if (textView != null) {
            textView.setVisibility(8);
        }
        vHolder.f79566b.setVisibility(8);
        vHolder.f79568d.setVisibility(8);
        vHolder.f79569e.setVisibility(8);
        TextView textView2 = vHolder.f79572h;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        Resource resource = this.f79478w.get(position);
        int i13 = 0;
        if ((getItemViewType(position) != 4 || this.f79471p) && ((getItemViewType(position) != 2 || !this.f79474s) && getItemViewType(position) != 3 && this.f79475t && !C26117w.m106852d(resource.getCataid(), "0"))) {
            if (m85212x(resource)) {
                vHolder.f79568d.setText(m85201m(C8207R.string.bookCollections_Move));
                TextView textView3 = vHolder.f79568d;
                int i14 = this.f79456a;
                textView3.setPadding(i14, 0, i14, 0);
                length = (this.f79456a * 2) + (this.f79458c * vHolder.f79568d.getText().toString().trim().length());
                vHolder.f79568d.setVisibility(0);
            } else if (m85208t(resource)) {
                vHolder.f79569e.setText(this.f79476u.getString(C8207R.string.bookCollections_Delete));
                TextView textView4 = vHolder.f79569e;
                int i15 = this.f79456a;
                textView4.setPadding(i15, 0, i15, 0);
                length = (this.f79456a * 2) + (this.f79458c * vHolder.f79569e.getText().toString().trim().length());
                vHolder.f79569e.setVisibility(0);
            } else {
                if (C21232n.m83835d(resource) || !this.f79452J) {
                    length = 0;
                } else {
                    if (resource.getTopsign() == 1) {
                        vHolder.f79566b.setText(this.f79476u.getString(C8207R.string.grouplist_Unpin));
                        TextView textView5 = vHolder.f79566b;
                        int i16 = this.f79457b;
                        textView5.setPadding(i16, 0, i16, 0);
                        length = (this.f79457b * 2) + (this.f79458c * 4);
                    } else {
                        vHolder.f79566b.setText(this.f79476u.getString(C8207R.string.grouplist_Top));
                        TextView textView6 = vHolder.f79566b;
                        int i17 = this.f79456a;
                        textView6.setPadding(i17, 0, i17, 0);
                        length = (this.f79456a * 2) + (this.f79458c * 2);
                    }
                    vHolder.f79566b.setVisibility(0);
                }
                if (m85207s(position)) {
                    vHolder.f79568d.setText(m85201m(C8207R.string.bookCollections_Move));
                    TextView textView7 = vHolder.f79568d;
                    int i18 = this.f79456a;
                    textView7.setPadding(i18, 0, i18, 0);
                    length += (this.f79456a * 2) + (this.f79458c * 2);
                    vHolder.f79568d.setVisibility(0);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                    vHolder.f79572h.setText(m85201m(C8207R.string.bookCollections_Edit));
                    TextView textView8 = vHolder.f79572h;
                    int i19 = this.f79456a;
                    textView8.setPadding(i19, 0, i19, 0);
                    length += (this.f79456a * 2) + (this.f79458c * 2);
                    vHolder.f79572h.setVisibility(0);
                }
                if (C21232n.m83834c(resource)) {
                    if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                        vHolder.f79569e.setText(m85201m(C8207R.string.bookCollections_Delete));
                        TextView textView9 = vHolder.f79569e;
                        int i21 = this.f79456a;
                        textView9.setPadding(i21, 0, i21, 0);
                        i11 = this.f79456a * 2;
                        i12 = this.f79458c;
                        length2 = vHolder.f79569e.getText().toString().trim().length();
                    } else if (C26117w.m106852d(resource.getCataid(), "100000002")) {
                        if (resource.getKey().contains("tea")) {
                            vHolder.f79569e.setText(m85201m(C8207R.string.bookCollections_Delete));
                            TextView textView10 = vHolder.f79569e;
                            int i22 = this.f79456a;
                            textView10.setPadding(i22, 0, i22, 0);
                            i11 = this.f79456a * 2;
                            i12 = this.f79458c;
                            length2 = vHolder.f79569e.getText().toString().trim().length();
                        } else {
                            vHolder.f79569e.setText(m85201m(C8207R.string.bookCollections_Delete));
                            TextView textView11 = vHolder.f79569e;
                            int i23 = this.f79457b;
                            textView11.setPadding(i23, 0, i23, 0);
                            i11 = this.f79456a * 2;
                            i12 = this.f79458c;
                            length2 = vHolder.f79569e.getText().toString().trim().length();
                        }
                    } else if (!C26117w.m106852d(resource.getCataid(), "100000001")) {
                        vHolder.f79569e.setText(this.f79476u.getString(C8207R.string.bookCollections_Delete));
                        TextView textView12 = vHolder.f79569e;
                        int i24 = this.f79457b;
                        textView12.setPadding(i24, 0, i24, 0);
                        i11 = this.f79457b * 2;
                        i12 = this.f79458c;
                        length2 = vHolder.f79569e.getText().toString().trim().length();
                    } else if (ResourceClassBridge.m82686e(resource.getContent()) == null || !ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                        vHolder.f79569e.setText(this.f79476u.getString(C8207R.string.bookCollections_Delete));
                        TextView textView13 = vHolder.f79569e;
                        int i25 = this.f79457b;
                        textView13.setPadding(i25, 0, i25, 0);
                        i11 = this.f79457b * 2;
                        i12 = this.f79458c;
                        length2 = vHolder.f79569e.getText().toString().trim().length();
                    } else {
                        vHolder.f79569e.setText(m85201m(C8207R.string.bookCollections_Delete));
                        TextView textView14 = vHolder.f79569e;
                        int i26 = this.f79456a;
                        textView14.setPadding(i26, 0, i26, 0);
                        i11 = this.f79456a * 2;
                        i12 = this.f79458c;
                        length2 = vHolder.f79569e.getText().toString().trim().length();
                    }
                    length += i11 + (i12 * length2);
                    vHolder.f79569e.setVisibility(0);
                }
            }
            i13 = length;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vHolder.f79565a.getLayoutParams();
        marginLayoutParams.rightMargin = -i13;
        vHolder.f79565a.setLayoutParams(marginLayoutParams);
        vHolder.f79566b.setOnClickListener(new e(resource));
        TextView textView15 = vHolder.f79572h;
        if (textView15 != null) {
            textView15.setOnClickListener(new f(position, resource));
        }
        vHolder.f79568d.setOnClickListener(new g(position, resource));
        vHolder.f79569e.setOnClickListener(new h(position, resource));
        TextView textView16 = vHolder.f79567c;
        if (textView16 != null) {
            textView16.setOnClickListener(new i(position, resource));
        }
    }

    /* renamed from: q */
    public final void m85205q(u vHolder, Resource resource) {
        this.f79470o = 90;
    }

    /* renamed from: r */
    public final void m85206r(final int position, j0 vHolder) {
        Resource resource = this.f79478w.get(position);
        if (!m85210v(position, resource)) {
            vHolder.f79533n.setVisibility(8);
            return;
        }
        vHolder.f79533n.setVisibility(0);
        if (C37773j.m155402w(this.f79476u).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
            vHolder.f79533n.setImageResource(C8207R.drawable.channel_btn_unadd);
            vHolder.f79533n.setOnClickListener(new c(position, resource));
        } else {
            vHolder.f79533n.setImageResource(C8207R.drawable.channel_btn_add);
            vHolder.f79533n.setOnClickListener(new d(resource));
        }
    }

    /* renamed from: v */
    public final boolean m85210v(int position, Resource resource) {
        if (this.f79473r) {
            return true;
        }
        i0 i0Var = this.f79455M;
        return (m85209u(resource, AccountManager.m97946E().m97969F()) || !this.f79472q || (i0Var != null ? i0Var.mo84455a() : true)) ? false : true;
    }

    /* renamed from: w */
    public final boolean m85211w(String cataType) {
        return cataType.equals("100000001") || cataType.equals("100000006") || cataType.equals("100000005");
    }

    /* renamed from: z */
    public final void m85214z(v cataViewHolder, int position) {
        if (this.f79472q) {
            return;
        }
        m85202n((Resource) getItem(position), cataViewHolder);
    }

    /* renamed from: F */
    public final void m85178F(TextView tvContent, Group group) {
        String str;
        LastTopic lastTopic = group.getLastTopic();
        String topicContent = "";
        if (lastTopic == null || C26117w.m106867s(lastTopic.getCreaterName())) {
            str = "";
        } else {
            str = "" + lastTopic.getCreaterName() + "：";
        }
        if (lastTopic != null) {
            if (!C26117w.m106867s(lastTopic.getTopicTitle())) {
                topicContent = lastTopic.getTopicTitle();
            } else if (!C26117w.m106867s(lastTopic.getTopicContent())) {
                topicContent = lastTopic.getTopicContent();
            } else {
                topicContent = "[图片]";
            }
        }
        if (!C26117w.m106867s(topicContent)) {
            tvContent.setText(str + topicContent);
            tvContent.setVisibility(0);
        }
    }

    /* renamed from: G */
    public final void m85179G(a0 vHolder, int position) {
        Resource resourceMo85012a;
        FolderInfo folderInfo;
        Resource resource = (Resource) getItem(position);
        m85205q(vHolder, resource);
        m85204p(position, vHolder);
        vHolder.f79489n.setVisibility(8);
        vHolder.f79488m.setVisibility(8);
        vHolder.f79490o.setVisibility(8);
        if (resource != null) {
            Group groupM82705x = ResourceClassBridge.m82705x(resource);
            vHolder.f79570f.setText(groupM82705x.getName());
            vHolder.f79487l.setVisibility(0);
            vHolder.f79486k.setVisibility(8);
            vHolder.f79570f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            List<Group> list = this.f79481z;
            if (list != null && !list.isEmpty()) {
                Iterator<Group> it = this.f79481z.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Group next = it.next();
                    if (C26117w.m106852d(groupM82705x.getBbsid(), next.getBbsid())) {
                        if (next.getLastUpdateTime() > 0) {
                            vHolder.f79489n.setVisibility(0);
                            vHolder.f79489n.setText(C22785o0.m91436c(next.getLastUpdateTime(), this.f79476u));
                        }
                        m85178F(vHolder.f79488m, next);
                        if (next.getGroupUnReadMsgCount() > 0) {
                            vHolder.f79486k.setText("");
                            vHolder.f79486k.setVisibility(0);
                        }
                    }
                }
            }
            vHolder.f79485j.setUrl(groupM82705x.getLogo());
            x xVar = this.f79445C;
            if (xVar != null && (resourceMo85012a = xVar.mo85012a(resource)) != null && (folderInfo = (FolderInfo) resourceMo85012a.getContents()) != null && !C26117w.m106867s(folderInfo.getFolderName())) {
                vHolder.f79490o.setText(folderInfo.getFolderName());
                vHolder.f79490o.setOnClickListener(new s(resourceMo85012a));
                if (folderInfo.getCfid() == -1) {
                    vHolder.f79490o.setTextColor(-16737793);
                    vHolder.f79490o.setClickable(true);
                } else {
                    vHolder.f79490o.setTextColor(-16737793);
                    vHolder.f79490o.setClickable(true);
                }
                vHolder.f79490o.setVisibility(0);
            }
        }
    }

    /* renamed from: R */
    public final void m85190R(f0 holder, final Resource resource) {
        RecommendSubscripData recommendSubscripDataMo84708a;
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            m85213y(holder.f79506b, appInfo.getLogoUrl(), C25727R.drawable.ic_resource_default);
            holder.f79507c.setText(appInfo.getName());
            if (C26117w.m106867s(appInfo.getAuthor())) {
                holder.f79508d.setVisibility(8);
            } else {
                holder.f79508d.setText(appInfo.getAuthor());
                holder.f79508d.setVisibility(0);
            }
            holder.f79509e.setVisibility(8);
            e0 e0Var = this.f79454L;
            if (e0Var != null) {
                recommendSubscripDataMo84708a = e0Var.mo84708a(resource);
            } else {
                recommendSubscripDataMo84708a = null;
            }
            if (recommendSubscripDataMo84708a != null) {
                holder.f79509e.setText(this.f79476u.getString(C8207R.string.persioninfo_userflower_Subscribersed) + recommendSubscripDataMo84708a.getSubCount());
                holder.f79509e.setVisibility(0);
            } else {
                holder.f79509e.setVisibility(8);
            }
            if (m85209u(resource, AccountManager.m97946E().m97969F())) {
                holder.f79510f.setVisibility(8);
                return;
            }
            holder.f79510f.setVisibility(0);
            if (C37773j.m155402w(this.f79476u).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                holder.f79510f.setText("已收藏");
                holder.f79510f.setTextColor(-3355444);
                holder.f79510f.setBackgroundResource(C8207R.drawable.border_radius_gray);
                holder.f79510f.setOnClickListener(new j(resource));
                return;
            }
            holder.f79510f.setText("收藏");
            holder.f79510f.setTextColor(-16737793);
            holder.f79510f.setBackgroundResource(C8207R.drawable.border_radius_blue);
            holder.f79510f.setOnClickListener(new l(resource));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size;
        int size2;
        if (m85198j() != null && m85198j().mo84706b() == 1) {
            size = this.f79478w.size();
            size2 = this.f79479x.size();
        } else if (m85198j() != null && m85198j().mo84706b() == 2) {
            size = this.f79478w.size();
            size2 = this.f79480y.size();
        } else {
            size = this.f79478w.size();
            size2 = this.f79443A.size();
        }
        return size + size2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof Resource) {
            Resource resource = (Resource) item;
            if (C26117w.m106852d("100000013", resource.getCataid())) {
                return 1;
            }
            if (C26117w.m106852d("100000017", resource.getCataid())) {
                return 2;
            }
            if (!C26117w.m106852d(C21232n.f78070I, resource.getCataid())) {
                return 0;
            }
            return 3;
        }
        if (item instanceof SharedData) {
            return 4;
        }
        if (item instanceof TalentData) {
            return 5;
        }
        if (!(item instanceof RecommendResource)) {
            return 0;
        }
        return 6;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x008e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0007. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int position, View convertView, ViewGroup parent) {
        j0 j0Var;
        a0 a0Var;
        y yVar;
        v vVar;
        z zVar;
        h0 h0Var;
        f0 f0Var;
        y yVar2;
        v vVar2;
        z zVar2;
        h0 h0Var2;
        f0 f0Var2;
        int itemViewType = getItemViewType(position);
        j0 j0Var2 = null;
        if (convertView == null) {
            switch (itemViewType) {
                case 0:
                    convertView = this.f79477v.inflate(C8207R.layout.subscription_data_item, (ViewGroup) null);
                    j0Var = new j0(convertView);
                    convertView.setTag(j0Var);
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    j0Var2 = j0Var;
                    a0Var = f0Var2;
                    break;
                case 1:
                    convertView = this.f79477v.inflate(C8207R.layout.subscription_data_item_group, (ViewGroup) null);
                    a0Var = new a0(convertView);
                    convertView.setTag(a0Var);
                    yVar2 = null;
                    vVar2 = yVar2;
                    zVar2 = vVar2;
                    h0Var2 = zVar2;
                    f0Var2 = h0Var2;
                    break;
                case 2:
                    convertView = this.f79477v.inflate(C8207R.layout.subscription_data_item_folder, (ViewGroup) null);
                    yVar = new y(convertView);
                    convertView.setTag(yVar);
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    yVar2 = yVar;
                    a0Var = f0Var2;
                    break;
                case 3:
                    convertView = this.f79477v.inflate(C8207R.layout.subscription_data_item_cata, (ViewGroup) null);
                    vVar = new v(convertView);
                    convertView.setTag(vVar);
                    yVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    vVar2 = vVar;
                    a0Var = f0Var2;
                    break;
                case 4:
                    convertView = this.f79477v.inflate(C8207R.layout.friends_subdata_list_item, (ViewGroup) null);
                    zVar = new z(convertView);
                    convertView.setTag(zVar);
                    yVar2 = null;
                    vVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    zVar2 = zVar;
                    a0Var = f0Var2;
                    break;
                case 5:
                    convertView = this.f79477v.inflate(C8207R.layout.talent_study_room, (ViewGroup) null);
                    h0Var = new h0(convertView);
                    convertView.setTag(h0Var);
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    f0Var2 = null;
                    h0Var2 = h0Var;
                    a0Var = f0Var2;
                    break;
                case 6:
                    convertView = LayoutInflater.from(this.f79476u).inflate(C8207R.layout.item_recommend_resource, (ViewGroup) null);
                    f0Var = new f0(convertView);
                    convertView.setTag(f0Var);
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = f0Var;
                    a0Var = null;
                    break;
                default:
                    a0Var = null;
                    yVar2 = null;
                    vVar2 = yVar2;
                    zVar2 = vVar2;
                    h0Var2 = zVar2;
                    f0Var2 = h0Var2;
                    break;
            }
        } else {
            switch (itemViewType) {
                case 0:
                    j0Var = (j0) convertView.getTag();
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    j0Var2 = j0Var;
                    a0Var = f0Var2;
                    break;
                case 1:
                    a0Var = (a0) convertView.getTag();
                    yVar2 = null;
                    vVar2 = yVar2;
                    zVar2 = vVar2;
                    h0Var2 = zVar2;
                    f0Var2 = h0Var2;
                    break;
                case 2:
                    yVar = (y) convertView.getTag();
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    yVar2 = yVar;
                    a0Var = f0Var2;
                    break;
                case 3:
                    vVar = (v) convertView.getTag();
                    yVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    vVar2 = vVar;
                    a0Var = f0Var2;
                    break;
                case 4:
                    zVar = (z) convertView.getTag();
                    yVar2 = null;
                    vVar2 = null;
                    h0Var2 = null;
                    f0Var2 = null;
                    zVar2 = zVar;
                    a0Var = f0Var2;
                    break;
                case 5:
                    h0Var = (h0) convertView.getTag();
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    f0Var2 = null;
                    h0Var2 = h0Var;
                    a0Var = f0Var2;
                    break;
                case 6:
                    f0Var = (f0) convertView.getTag();
                    yVar2 = null;
                    vVar2 = null;
                    zVar2 = null;
                    h0Var2 = null;
                    f0Var2 = f0Var;
                    a0Var = null;
                    break;
            }
        }
        switch (itemViewType) {
            case 0:
                m85192T(j0Var2, position);
                break;
            case 1:
                m85179G(a0Var, position);
                break;
            case 2:
                m85176D(yVar2, position);
                break;
            case 3:
                m85214z(vVar2, position);
                break;
            case 4:
                m85177E(zVar2, getItem(position));
                break;
            case 5:
                m85194V(h0Var2, getItem(position));
                break;
            case 6:
                m85190R(f0Var2, ((RecommendResource) getItem(position)).getResource());
                break;
        }
        return convertView;
    }

    /* renamed from: n */
    public final void m85202n(Resource resource, final v vHolder) {
        if (C26117w.m106852d(resource.getCataid(), C21232n.f78070I)) {
            vHolder.f79574a.setText(resource.getCataName());
            vHolder.f79576c.setText(C8207R.string.bookCollections_FirendCollections);
            vHolder.f79578e.setText(C8207R.string.bookCollections_TopCollections);
            if (m85198j() != null) {
                m85174B(vHolder, m85198j().mo84706b());
            }
            vHolder.f79574a.setOnClickListener(new n(vHolder));
            vHolder.f79576c.setOnClickListener(new o(vHolder));
            vHolder.f79578e.setOnClickListener(new p(vHolder));
            vHolder.f79580g.setVisibility(8);
            vHolder.f79580g.setTextColor(this.f79476u.getResources().getColor(C8207R.color.normal_blue));
            vHolder.f79581h.setVisibility(8);
            vHolder.f79580g.setOnClickListener(new q(vHolder));
            vHolder.f79582i.setVisibility(0);
            vHolder.f79582i.setOnClickListener(new r());
        }
    }

    /* renamed from: s */
    public final boolean m85207s(int position) {
        int itemViewType = getItemViewType(position);
        if (itemViewType == 4 || itemViewType == 3) {
            return false;
        }
        if (position < this.f79478w.size() && this.f79478w.get(position).getTopsign() == 2) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public final boolean m85209u(Resource resource, Account user) {
        JSONObject jSONObjectOptJSONObject;
        if (!resource.getCataid().equals("100000001")) {
            return false;
        }
        try {
            jSONObjectOptJSONObject = new JSONObject(resource.getContent()).optJSONObject("otherConfig");
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (jSONObjectOptJSONObject == null) {
            return false;
        }
        if (!user.getPuid().equals(jSONObjectOptJSONObject.optString("authorPuid"))) {
            return false;
        }
        return true;
    }

    /* renamed from: x */
    public final boolean m85212x(Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) contents;
            if (C26117w.m106852d(appInfo.getAppId(), this.f79476u.getResources().getString(C8207R.string.site_id_res_book_mark)) || C26117w.m106852d(appInfo.getAppId(), this.f79476u.getResources().getString(C8207R.string.site_id_res_course)) || C26117w.m106852d(appInfo.getAppId(), this.f79476u.getResources().getString(C8207R.string.site_id_res_cloud)) || C26117w.m106852d(appInfo.getAppId(), this.f79476u.getResources().getString(C8207R.string.site_id_res_down))) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: y */
    public final void m85213y(ImageView ivLogo, String url, int defaultIcon) {
        ivLogo.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f79476u, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivLogo, defaultIcon);
    }
}
