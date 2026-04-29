package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMemberView extends RelativeLayout {

    /* renamed from: a */
    public Context f51962a;

    /* renamed from: b */
    public View f51963b;

    /* renamed from: c */
    public RelativeLayout[] f51964c;

    /* renamed from: d */
    public CircleImageView[] f51965d;

    /* renamed from: e */
    public CircleImageView[] f51966e;

    /* renamed from: f */
    public TextView[] f51967f;

    /* renamed from: g */
    public C25836a f51968g;

    /* renamed from: h */
    public C41774a f51969h;

    /* renamed from: i */
    public C41778e f51970i;

    /* renamed from: j */
    public InterfaceC14905d f51971j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberView$a */
    public class C14902a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f51972a;

        /* renamed from: b */
        public final /* synthetic */ CircleImageView f51973b;

        /* renamed from: c */
        public final /* synthetic */ String f51974c;

        public C14902a(final String val$userPic, final CircleImageView val$ivAvatar, final String val$imagePath) {
            this.f51972a = val$userPic;
            this.f51973b = val$ivAvatar;
            this.f51974c = val$imagePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage == null) {
                GroupMemberView.this.m57734f(this.f51973b, this.f51972a, this.f51974c);
                return;
            }
            if ((this.f51972a + "").equals(this.f51973b.getTag())) {
                this.f51973b.setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberView$b */
    public class ViewOnClickListenerC14903b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f51976a;

        public ViewOnClickListenerC14903b(final GroupMember val$member) {
            this.f51976a = val$member;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                GroupMember groupMember = this.f51976a;
                if (groupMember == null) {
                    if (GroupMemberView.this.f51971j != null) {
                        GroupMemberView.this.f51971j.m57737a();
                    }
                } else {
                    GroupMemberView.this.m57735g(groupMember.getUid());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberView$c */
    public class C14904c extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f51978a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f51979b;

        /* renamed from: c */
        public final /* synthetic */ String f51980c;

        public C14904c(final String val$url, final ImageView val$ivAvatar, final String val$savePath) {
            this.f51978a = val$url;
            this.f51979b = val$ivAvatar;
            this.f51980c = val$savePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                if ((this.f51978a + "").equals(this.f51979b.getTag())) {
                    this.f51979b.setImageBitmap(loadedImage);
                }
                C26119y.m106935m0(loadedImage, this.f51980c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMemberView$d */
    public interface InterfaceC14905d {
        /* renamed from: a */
        void m57737a();
    }

    public GroupMemberView(Context context) {
        super(context);
        this.f51965d = null;
        this.f51966e = null;
        this.f51967f = null;
        this.f51968g = C25836a.m105597h();
        m57731c(context);
    }

    /* renamed from: e */
    public final void m57733e(View convertView) {
        this.f51965d = new CircleImageView[4];
        this.f51966e = new CircleImageView[4];
        this.f51967f = new TextView[4];
        RelativeLayout[] relativeLayoutArr = new RelativeLayout[4];
        this.f51964c = relativeLayoutArr;
        relativeLayoutArr[0] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser0);
        this.f51965d[0] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar0);
        this.f51966e[0] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag0);
        this.f51967f[0] = (TextView) convertView.findViewById(C8207R.id.tvUserName0);
        this.f51964c[1] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser1);
        this.f51965d[1] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar1);
        this.f51966e[1] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag1);
        this.f51967f[1] = (TextView) convertView.findViewById(C8207R.id.tvUserName1);
        this.f51964c[2] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser2);
        this.f51965d[2] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar2);
        this.f51966e[2] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag2);
        this.f51967f[2] = (TextView) convertView.findViewById(C8207R.id.tvUserName2);
        this.f51964c[3] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser3);
        this.f51965d[3] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar3);
        this.f51966e[3] = (CircleImageView) convertView.findViewById(C8207R.id.ivTag3);
        this.f51967f[3] = (TextView) convertView.findViewById(C8207R.id.tvUserName3);
    }

    /* renamed from: h */
    public final void m57736h() {
        int i11 = 0;
        while (true) {
            RelativeLayout[] relativeLayoutArr = this.f51964c;
            if (i11 >= relativeLayoutArr.length) {
                return;
            }
            relativeLayoutArr[i11].setVisibility(4);
            i11++;
        }
    }

    /* renamed from: c */
    public final void m57731c(Context context) {
        this.f51962a = context;
        this.f51963b = LayoutInflater.from(context).inflate(C8207R.layout.item_group_user, (ViewGroup) null);
        addView(this.f51963b, new RelativeLayout.LayoutParams(-1, -2));
        m57733e(this.f51963b);
        this.f51970i = new C41778e(this.f51962a.getResources().getInteger(C8207R.integer.avatar_width), this.f51962a.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f51969h = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }

    /* renamed from: d */
    public void m57732d(GroupMember[] members) {
        if (members == null) {
            return;
        }
        m57736h();
        for (int i11 = 0; i11 < members.length; i11++) {
            GroupMember groupMember = members[i11];
            this.f51964c[i11].setVisibility(0);
            if (groupMember == null) {
                this.f51967f[i11].setVisibility(8);
                this.f51966e[i11].setVisibility(8);
                this.f51965d[i11].setImageResource(C8207R.drawable.topic_img_add);
            } else {
                CircleImageView circleImageView = this.f51965d[i11];
                String name = groupMember.getName();
                if (C26117w.m106865q(name)) {
                    name = groupMember.getNick();
                }
                this.f51967f[i11].setText(name);
                String strM98171b = ImageUrlBuilder.m98169l(groupMember.getPic()).m98180k(120).m98171b();
                circleImageView.setTag(strM98171b);
                if (!C26117w.m106865q(strM98171b)) {
                    String strM4697f = C3030c.m4697f(strM98171b);
                    if (new File(strM4697f).exists()) {
                        this.f51968g.m105606k(Uri.fromFile(new File(strM4697f)).toString(), this.f51970i, this.f51969h, new C14902a(strM98171b, circleImageView, strM4697f), null);
                    } else {
                        m57734f(circleImageView, strM98171b, strM4697f);
                    }
                }
                if (groupMember.getManager() == 5) {
                    this.f51966e[i11].setImageResource(C8207R.drawable.ic_creater);
                    this.f51966e[i11].setVisibility(0);
                } else if (groupMember.getManager() == 1) {
                    this.f51966e[i11].setImageResource(C8207R.drawable.ic_manager);
                    this.f51966e[i11].setVisibility(0);
                } else {
                    this.f51966e[i11].setVisibility(8);
                }
                this.f51965d[i11].setVisibility(0);
                this.f51967f[i11].setVisibility(0);
            }
            this.f51965d[i11].setOnClickListener(new ViewOnClickListenerC14903b(groupMember));
        }
    }

    /* renamed from: f */
    public final void m57734f(final ImageView ivAvatar, final String url, final String savePath) {
        this.f51968g.m105606k(url, this.f51970i, this.f51969h, new C14904c(url, ivAvatar, savePath), null);
    }

    public void setOnViewdClickListener(InterfaceC14905d onViewdClickListener) {
        this.f51971j = onViewdClickListener;
    }

    /* renamed from: g */
    public void m57735g(String uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId));
    }

    public GroupMemberView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f51965d = null;
        this.f51966e = null;
        this.f51967f = null;
        this.f51968g = C25836a.m105597h();
        m57731c(context);
    }

    public GroupMemberView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f51965d = null;
        this.f51966e = null;
        this.f51967f = null;
        this.f51968g = C25836a.m105597h();
        m57731c(context);
    }
}
