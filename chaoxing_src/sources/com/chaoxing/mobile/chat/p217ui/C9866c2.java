package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.List;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9866c2 extends ArrayAdapter<GroupMember[]> {

    /* renamed from: k */
    public static int f32980k = C8207R.layout.item_group_user;

    /* renamed from: a */
    public LayoutInflater f32981a;

    /* renamed from: b */
    public C25836a f32982b;

    /* renamed from: c */
    public C41774a f32983c;

    /* renamed from: d */
    public Context f32984d;

    /* renamed from: e */
    public C41778e f32985e;

    /* renamed from: f */
    public boolean f32986f;

    /* renamed from: g */
    public i f32987g;

    /* renamed from: h */
    public int f32988h;

    /* renamed from: i */
    public int f32989i;

    /* renamed from: j */
    public C24207u f32990j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                if (C9866c2.this.f32987g != null) {
                    C9866c2.this.f32987g.mo34769j2();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f32992a;

        /* renamed from: b */
        public final /* synthetic */ CircleImageView f32993b;

        /* renamed from: c */
        public final /* synthetic */ String f32994c;

        public b(final GroupMember val$member, final CircleImageView val$ivAvatar, final String val$imagePath) {
            this.f32992a = val$member;
            this.f32993b = val$ivAvatar;
            this.f32994c = val$imagePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null) {
                C9866c2.this.m37954e(this.f32993b, this.f32992a.getPic(), this.f32994c);
                return;
            }
            if ((this.f32992a.getPic() + "").equals(this.f32993b.getTag())) {
                this.f32993b.setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f32996a;

        public c(final GroupMember val$member) {
            this.f32996a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9866c2.this.f32986f) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            try {
                C9866c2.this.m37955f(Integer.parseInt(this.f32996a.getUid()));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$d */
    public class d implements View.OnLongClickListener {
        public d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f32999a;

        /* renamed from: b */
        public final /* synthetic */ int f33000b;

        /* renamed from: c */
        public final /* synthetic */ int f33001c;

        public e(final GroupMember val$member, final int val$position, final int val$fi) {
            this.f32999a = val$member;
            this.f33000b = val$position;
            this.f33001c = val$fi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9866c2.this.f32987g != null) {
                C9866c2.this.f32987g.mo34765N(this.f32999a.getUid(), (this.f33000b * 4) + this.f33001c, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9866c2.this.f32986f && C9866c2.this.f32987g != null) {
                C9866c2.this.f32987g.mo34771q();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f33004a;

        public g(final GroupMember val$member) {
            this.f33004a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9866c2.this.f32987g != null) {
                C9866c2.this.f32987g.mo34764L3(this.f33004a.getUid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$h */
    public class h extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f33006a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f33007b;

        /* renamed from: c */
        public final /* synthetic */ String f33008c;

        public h(final String val$url, final ImageView val$ivAvatar, final String val$savePath) {
            this.f33006a = val$url;
            this.f33007b = val$ivAvatar;
            this.f33008c = val$savePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f33006a + "").equals(this.f33007b.getTag())) {
                    this.f33007b.setImageBitmap(loadedImage);
                }
                C26119y.m106935m0(loadedImage, this.f33008c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$i */
    public interface i {
        /* renamed from: L3 */
        void mo34764L3(String uid);

        /* renamed from: N */
        void mo34765N(String delMemberId, int position, int delCount);

        /* renamed from: j2 */
        void mo34769j2();

        /* renamed from: q */
        void mo34771q();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.c2$j */
    public static class j {

        /* renamed from: a */
        public RelativeLayout[] f33010a;

        /* renamed from: b */
        public CircleImageView[] f33011b;

        /* renamed from: c */
        public TextView[] f33012c;

        /* renamed from: d */
        public ImageView[] f33013d;

        /* renamed from: e */
        public ImageView[] f33014e;

        /* renamed from: f */
        public TextView[] f33015f;
    }

    public C9866c2(Context context, List<GroupMember[]> objects) {
        super(context, f32980k, objects);
        this.f32982b = C25836a.m105597h();
        this.f32984d = context;
        this.f32981a = LayoutInflater.from(context);
        this.f32985e = new C41778e(this.f32984d.getResources().getInteger(C8207R.integer.avatar_width), this.f32984d.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f32983c = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
        this.f32990j = C24207u.m98746M(context);
    }

    /* renamed from: e */
    public final void m37954e(final ImageView ivAvatar, final String url, final String savePath) {
        this.f32982b.m105606k(url, this.f32985e, this.f32983c, new h(url, ivAvatar, savePath), null);
    }

    /* renamed from: g */
    public void m37956g(int delMember) {
        this.f32989i = delMember;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        j jVar;
        View viewInflate;
        if (convertView == null) {
            viewInflate = this.f32981a.inflate(f32980k, (ViewGroup) null);
            jVar = new j();
            RelativeLayout[] relativeLayoutArr = new RelativeLayout[4];
            jVar.f33010a = relativeLayoutArr;
            jVar.f33011b = new CircleImageView[4];
            jVar.f33012c = new TextView[4];
            jVar.f33013d = new ImageView[4];
            jVar.f33014e = new ImageView[4];
            jVar.f33015f = new TextView[4];
            relativeLayoutArr[0] = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlUser0);
            jVar.f33011b[0] = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar0);
            jVar.f33012c[0] = (TextView) viewInflate.findViewById(C8207R.id.tvUserName0);
            jVar.f33013d[0] = (ImageView) viewInflate.findViewById(C8207R.id.ivDelete0);
            jVar.f33014e[0] = (ImageView) viewInflate.findViewById(C8207R.id.ivTag0);
            jVar.f33015f[0] = (TextView) viewInflate.findViewById(C8207R.id.tv_add_friend0);
            jVar.f33010a[1] = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlUser1);
            jVar.f33011b[1] = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar1);
            jVar.f33012c[1] = (TextView) viewInflate.findViewById(C8207R.id.tvUserName1);
            jVar.f33013d[1] = (ImageView) viewInflate.findViewById(C8207R.id.ivDelete1);
            jVar.f33014e[1] = (ImageView) viewInflate.findViewById(C8207R.id.ivTag1);
            jVar.f33010a[2] = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlUser2);
            jVar.f33011b[2] = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar2);
            jVar.f33012c[2] = (TextView) viewInflate.findViewById(C8207R.id.tvUserName2);
            jVar.f33013d[2] = (ImageView) viewInflate.findViewById(C8207R.id.ivDelete2);
            jVar.f33014e[2] = (ImageView) viewInflate.findViewById(C8207R.id.ivTag2);
            jVar.f33010a[3] = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlUser3);
            jVar.f33011b[3] = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar3);
            jVar.f33012c[3] = (TextView) viewInflate.findViewById(C8207R.id.tvUserName3);
            jVar.f33013d[3] = (ImageView) viewInflate.findViewById(C8207R.id.ivDelete3);
            jVar.f33014e[3] = (ImageView) viewInflate.findViewById(C8207R.id.ivTag3);
            viewInflate.setTag(jVar);
        } else {
            jVar = (j) convertView.getTag();
            viewInflate = convertView;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            jVar.f33010a[i11].setVisibility(0);
            jVar.f33011b[i11].setVisibility(4);
            jVar.f33011b[i11].setImageResource(C25727R.drawable.icon_user_head_portrait);
            jVar.f33013d[i11].setVisibility(4);
            jVar.f33012c[i11].setVisibility(4);
            jVar.f33012c[i11].setText("");
            jVar.f33010a[i11].setOnClickListener(null);
            jVar.f33014e[i11].setVisibility(8);
        }
        GroupMember[] groupMemberArr = (GroupMember[]) getItem(position);
        for (int i12 = 0; i12 < groupMemberArr.length; i12++) {
            GroupMember groupMember = groupMemberArr[i12];
            if (groupMember != null) {
                if (groupMember.getManager() == 5) {
                    jVar.f33014e[i12].setVisibility(0);
                    jVar.f33014e[i12].setImageResource(C8207R.drawable.ic_creater);
                }
                CircleImageView circleImageView = jVar.f33011b[i12];
                if (C26117w.m106865q(groupMember.getUid())) {
                    circleImageView.setImageResource(C8207R.drawable.topic_img_add);
                    circleImageView.setVisibility(0);
                    circleImageView.setOnClickListener(new a());
                } else {
                    String name = groupMember.getName();
                    if (C26117w.m106865q(name)) {
                        name = groupMember.getNick();
                    }
                    jVar.f33012c[i12].setText(name);
                    circleImageView.setTag(groupMember.getPic());
                    if (!C26117w.m106865q(groupMember.getPic())) {
                        String strM4697f = C3030c.m4697f(groupMember.getPic());
                        if (new File(strM4697f).exists()) {
                            this.f32982b.m105606k(Uri.fromFile(new File(strM4697f)).toString(), this.f32985e, this.f32983c, new b(groupMember, circleImageView, strM4697f), null);
                        } else {
                            m37954e(circleImageView, groupMember.getPic(), strM4697f);
                        }
                    }
                    if (this.f32986f) {
                        jVar.f33013d[i12].setVisibility(0);
                        if (AccountManager.m97946E().m97969F().getUid().equals(groupMember.getUid())) {
                            jVar.f33013d[i12].setVisibility(8);
                        }
                    } else {
                        jVar.f33013d[i12].setVisibility(8);
                    }
                    jVar.f33011b[i12].setVisibility(0);
                    jVar.f33012c[i12].setVisibility(0);
                    jVar.f33011b[i12].setOnClickListener(new c(groupMember));
                    jVar.f33011b[i12].setOnLongClickListener(new d());
                    jVar.f33013d[i12].setOnClickListener(new e(groupMember, position, i12));
                    jVar.f33010a[i12].setOnClickListener(new f());
                    if (i12 == 0) {
                        jVar.f33015f[i12].setOnClickListener(new g(groupMember));
                        jVar.f33015f[i12].setVisibility(8);
                    }
                }
            }
        }
        return viewInflate;
    }

    /* renamed from: h */
    public void m37957h(boolean isDelMemberState) {
        this.f32986f = isDelMemberState;
    }

    /* renamed from: i */
    public void m37958i(i mMemberOperListener) {
        this.f32987g = mMemberOperListener;
    }

    /* renamed from: j */
    public void m37959j(int quit) {
        this.f32988h = quit;
    }

    /* renamed from: f */
    public void m37955f(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    /* renamed from: d */
    public void m37953d() {
    }
}
