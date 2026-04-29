package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15844a2 extends ArrayAdapter<GroupMember[]> {

    /* renamed from: k */
    public static int f55709k = C8207R.layout.item_group_user;

    /* renamed from: a */
    public LayoutInflater f55710a;

    /* renamed from: b */
    public C25836a f55711b;

    /* renamed from: c */
    public C41774a f55712c;

    /* renamed from: d */
    public Context f55713d;

    /* renamed from: e */
    public C41778e f55714e;

    /* renamed from: f */
    public boolean f55715f;

    /* renamed from: g */
    public f f55716g;

    /* renamed from: h */
    public int f55717h;

    /* renamed from: i */
    public int f55718i;

    /* renamed from: j */
    public boolean f55719j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.a2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f55720a;

        public a(final GroupMember val$member) {
            this.f55720a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15844a2.this.f55715f) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            try {
                C15844a2.this.m61091f(Integer.parseInt(this.f55720a.getUid()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.a2$b */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (!C15844a2.this.f55719j && !C15844a2.this.f55715f && C15844a2.this.f55718i == 1) {
                if (C15844a2.this.f55716g != null) {
                    C15844a2.this.f55716g.mo57474q();
                }
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.a2$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f55723a;

        /* renamed from: b */
        public final /* synthetic */ int f55724b;

        /* renamed from: c */
        public final /* synthetic */ int f55725c;

        public c(final GroupMember val$member, final int val$position, final int val$fi) {
            this.f55723a = val$member;
            this.f55724b = val$position;
            this.f55725c = val$fi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15844a2.this.f55716g != null) {
                C15844a2.this.f55716g.mo57473N(this.f55723a.getUid(), (this.f55724b * 4) + this.f55725c, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.a2$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15844a2.this.f55715f && C15844a2.this.f55716g != null) {
                C15844a2.this.f55716g.mo57474q();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.a2$e */
    public class e extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f55728a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f55729b;

        /* renamed from: c */
        public final /* synthetic */ String f55730c;

        public e(final String val$url, final ImageView val$ivAvatar, final String val$savePath) {
            this.f55728a = val$url;
            this.f55729b = val$ivAvatar;
            this.f55730c = val$savePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f55728a + "").equals(this.f55729b.getTag())) {
                    this.f55729b.setImageBitmap(loadedImage);
                }
                C26119y.m106935m0(loadedImage, this.f55730c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.a2$f */
    public interface f {
        /* renamed from: N */
        void mo57473N(String delMemberId, int position, int delCount);

        /* renamed from: q */
        void mo57474q();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.a2$g */
    public static class g {

        /* renamed from: a */
        public RelativeLayout[] f55732a;

        /* renamed from: b */
        public CircleImageView[] f55733b;

        /* renamed from: c */
        public CircleImageView[] f55734c;

        /* renamed from: d */
        public TextView[] f55735d;

        /* renamed from: e */
        public ImageView[] f55736e;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        g gVar;
        if (convertView == null) {
            convertView = this.f55710a.inflate(f55709k, (ViewGroup) null);
            gVar = new g();
            RelativeLayout[] relativeLayoutArr = new RelativeLayout[4];
            gVar.f55732a = relativeLayoutArr;
            gVar.f55733b = new CircleImageView[4];
            gVar.f55734c = new CircleImageView[4];
            gVar.f55735d = new TextView[4];
            gVar.f55736e = new ImageView[4];
            relativeLayoutArr[0] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser0);
            gVar.f55733b[0] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar0);
            gVar.f55734c[0] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag0);
            gVar.f55735d[0] = (TextView) convertView.findViewById(C8207R.id.tvUserName0);
            gVar.f55736e[0] = (ImageView) convertView.findViewById(C8207R.id.ivDelete0);
            gVar.f55732a[1] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser1);
            gVar.f55733b[1] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar1);
            gVar.f55734c[1] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag1);
            gVar.f55735d[1] = (TextView) convertView.findViewById(C8207R.id.tvUserName1);
            gVar.f55736e[1] = (ImageView) convertView.findViewById(C8207R.id.ivDelete1);
            gVar.f55732a[2] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser2);
            gVar.f55733b[2] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar2);
            gVar.f55734c[2] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag2);
            gVar.f55735d[2] = (TextView) convertView.findViewById(C8207R.id.tvUserName2);
            gVar.f55736e[2] = (ImageView) convertView.findViewById(C8207R.id.ivDelete2);
            gVar.f55732a[3] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser3);
            gVar.f55733b[3] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar3);
            gVar.f55734c[3] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag3);
            gVar.f55735d[3] = (TextView) convertView.findViewById(C8207R.id.tvUserName3);
            gVar.f55736e[3] = (ImageView) convertView.findViewById(C8207R.id.ivDelete3);
            convertView.setTag(gVar);
        } else {
            gVar = (g) convertView.getTag();
        }
        for (int i11 = 0; i11 < 4; i11++) {
            gVar.f55732a[i11].setVisibility(0);
            gVar.f55733b[i11].setVisibility(4);
            gVar.f55733b[i11].setImageResource(C25727R.drawable.icon_user_head_portrait);
            gVar.f55734c[i11].setVisibility(8);
            gVar.f55736e[i11].setVisibility(4);
            gVar.f55735d[i11].setVisibility(4);
            gVar.f55735d[i11].setText("");
            gVar.f55732a[i11].setOnClickListener(null);
        }
        GroupMember[] groupMemberArr = (GroupMember[]) getItem(position);
        for (int i12 = 0; i12 < groupMemberArr.length; i12++) {
            GroupMember groupMember = groupMemberArr[i12];
            if (groupMember != null) {
                CircleImageView circleImageView = gVar.f55733b[i12];
                String name = groupMember.getName();
                if (C26117w.m106865q(name)) {
                    name = groupMember.getNick();
                }
                gVar.f55735d[i12].setText(name);
                C26119y.m106942q(this.f55713d, ImageUrlBuilder.m98169l(groupMember.getPic()).m98180k(120).m98171b(), circleImageView, C25727R.drawable.icon_user_head_portrait);
                gVar.f55734c[i12].setVisibility(8);
                if (this.f55715f) {
                    gVar.f55736e[i12].setVisibility(0);
                    if (AccountManager.m97946E().m97969F().getUid().equals(groupMember.getUid())) {
                        gVar.f55736e[i12].setVisibility(8);
                    }
                } else {
                    gVar.f55736e[i12].setVisibility(8);
                }
                gVar.f55733b[i12].setVisibility(0);
                gVar.f55735d[i12].setVisibility(0);
                gVar.f55733b[i12].setOnClickListener(new a(groupMember));
                gVar.f55733b[i12].setOnLongClickListener(new b());
                gVar.f55736e[i12].setOnClickListener(new c(groupMember, position, i12));
                gVar.f55732a[i12].setOnClickListener(new d());
            }
        }
        return convertView;
    }

    public C15844a2(Context context, List<GroupMember[]> objects) {
        super(context, f55709k, objects);
        this.f55711b = C25836a.m105597h();
        this.f55713d = context;
        this.f55710a = LayoutInflater.from(context);
        this.f55714e = new C41778e(this.f55713d.getResources().getInteger(C8207R.integer.avatar_width), this.f55713d.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f55712c = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }

    /* renamed from: e */
    public final void m61090e(final ImageView ivAvatar, final String url, final String savePath) {
        this.f55711b.m105606k(url, this.f55714e, this.f55712c, new e(url, ivAvatar, savePath), null);
    }

    /* renamed from: g */
    public void m61092g(int delMember) {
        this.f55718i = delMember;
    }

    /* renamed from: h */
    public void m61093h(boolean isDelMemberState) {
        this.f55715f = isDelMemberState;
    }

    /* renamed from: i */
    public void m61094i(boolean isOnlyCreater) {
        this.f55719j = isOnlyCreater;
    }

    /* renamed from: j */
    public void m61095j(int quit) {
        this.f55717h = quit;
    }

    /* renamed from: k */
    public void m61096k(f mDelMemberListener) {
        this.f55716g = mDelMemberListener;
    }

    /* renamed from: f */
    public void m61091f(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f55713d)) {
            intentM101055b.addFlags(268435456);
        }
        getContext().startActivity(intentM101055b);
    }
}
