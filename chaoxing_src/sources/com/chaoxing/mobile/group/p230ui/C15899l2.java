package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.study.common.image.ImageUrlBuilder;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15899l2 extends ArrayAdapter<PraiseUser[]> {

    /* renamed from: f */
    public static String f56394f = "w=100&h=100";

    /* renamed from: g */
    public static int f56395g = C8207R.layout.item_group_user;

    /* renamed from: a */
    public LayoutInflater f56396a;

    /* renamed from: b */
    public C25836a f56397b;

    /* renamed from: c */
    public C41774a f56398c;

    /* renamed from: d */
    public Context f56399d;

    /* renamed from: e */
    public C41778e f56400e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.l2$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PraiseUser f56401a;

        public a(final PraiseUser val$pu) {
            this.f56401a = val$pu;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                C15899l2.this.m61405b(this.f56401a.getUid());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.l2$b */
    public static class b {

        /* renamed from: a */
        public RelativeLayout[] f56403a;

        /* renamed from: b */
        public CircleImageView[] f56404b;

        /* renamed from: c */
        public TextView[] f56405c;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = this.f56396a.inflate(f56395g, (ViewGroup) null);
            bVar = new b();
            RelativeLayout[] relativeLayoutArr = new RelativeLayout[4];
            bVar.f56403a = relativeLayoutArr;
            bVar.f56404b = new CircleImageView[4];
            bVar.f56405c = new TextView[4];
            relativeLayoutArr[0] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser0);
            bVar.f56404b[0] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar0);
            bVar.f56405c[0] = (TextView) convertView.findViewById(C8207R.id.tvUserName0);
            bVar.f56403a[1] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser1);
            bVar.f56404b[1] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar1);
            bVar.f56405c[1] = (TextView) convertView.findViewById(C8207R.id.tvUserName1);
            bVar.f56403a[2] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser2);
            bVar.f56404b[2] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar2);
            bVar.f56405c[2] = (TextView) convertView.findViewById(C8207R.id.tvUserName2);
            bVar.f56403a[3] = (RelativeLayout) convertView.findViewById(C8207R.id.rlUser3);
            bVar.f56404b[3] = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar3);
            bVar.f56405c[3] = (TextView) convertView.findViewById(C8207R.id.tvUserName3);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        for (int i11 = 0; i11 < 4; i11++) {
            bVar.f56403a[i11].setVisibility(4);
        }
        PraiseUser[] praiseUserArr = (PraiseUser[]) getItem(position);
        for (int i12 = 0; i12 < praiseUserArr.length; i12++) {
            CircleImageView circleImageView = bVar.f56404b[i12];
            circleImageView.setImageResource(C25727R.drawable.icon_user_head_portrait);
            PraiseUser praiseUser = praiseUserArr[i12];
            if (praiseUser == null) {
                break;
            }
            String strM98171b = ImageUrlBuilder.m98169l(praiseUser.getUphoto()).m98180k(120).m98171b();
            if (!C26117w.m106865q(strM98171b)) {
                String strM4697f = C3030c.m4697f(strM98171b + f56394f);
                if (new File(strM4697f).exists()) {
                    C26119y.m106942q(this.f56399d, Uri.fromFile(new File(strM4697f)).toString(), circleImageView, C25727R.drawable.icon_user_head_portrait);
                } else {
                    C26119y.m106942q(this.f56399d, strM98171b + f56394f, circleImageView, C25727R.drawable.icon_user_head_portrait);
                }
            }
            bVar.f56405c[i12].setText(praiseUser.getUname());
            bVar.f56403a[i12].setVisibility(0);
            bVar.f56403a[i12].setOnClickListener(new a(praiseUser));
        }
        return convertView;
    }

    public C15899l2(Context context, List<PraiseUser[]> objects) {
        super(context, f56395g, objects);
        this.f56397b = C25836a.m105597h();
        this.f56399d = context;
        this.f56396a = LayoutInflater.from(context);
        this.f56400e = new C41778e(this.f56399d.getResources().getInteger(C8207R.integer.avatar_width), this.f56399d.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f56398c = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
    }

    /* renamed from: b */
    public void m61405b(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f56399d)) {
            intentM101055b.addFlags(268435456);
        }
        getContext().startActivity(intentM101055b);
    }
}
