package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1135yv.C41778e;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24471f0 extends BaseAdapter {

    /* renamed from: a */
    public Context f92881a;

    /* renamed from: b */
    public SelPersonInfo f92882b;

    /* renamed from: c */
    public C25836a f92883c = C25836a.m105597h();

    /* renamed from: d */
    public c f92884d;

    /* renamed from: e */
    public C41778e f92885e;

    /* renamed from: f */
    public List<ContactPersonInfo> f92886f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.f0$a */
    public class a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ CircleImageView f92887a;

        /* renamed from: b */
        public final /* synthetic */ Bitmap f92888b;

        /* renamed from: c */
        public final /* synthetic */ String f92889c;

        public a(final CircleImageView val$iv, final Bitmap val$bmp, final String val$imagePath) {
            this.f92887a = val$iv;
            this.f92888b = val$bmp;
            this.f92889c = val$imagePath;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            CircleImageView circleImageView;
            if (loadedImage == null || (circleImageView = this.f92887a) == null) {
                return;
            }
            circleImageView.setImageBitmap(loadedImage);
            C26119y.m106935m0(this.f92888b, this.f92889c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.f0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f92891a;

        public b(final Object val$info) {
            this.f92891a = val$info;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24471f0.this.f92884d != null) {
                C24471f0.this.f92884d.mo99925P(this.f92891a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.f0$c */
    public interface c {
        /* renamed from: P */
        void mo99925P(Object item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.f0$d */
    public class d {

        /* renamed from: a */
        public CircleImageView f92893a;

        /* renamed from: b */
        public TextView f92894b;

        /* renamed from: c */
        public ImageView f92895c;

        /* renamed from: d */
        public TextView f92896d;

        public d() {
        }

        public /* synthetic */ d(C24471f0 c24471f0, a aVar) {
            this();
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public final void m100079b() {
        this.f92886f = this.f92882b.getPersonList(3, 2);
    }

    /* renamed from: c */
    public void m100080c(c itemListener) {
        this.f92884d = itemListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f92886f.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f92886f.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f92881a).inflate(C24133R.layout.item_member, (ViewGroup) null);
            dVar = new d(this, null);
            dVar.f92893a = (CircleImageView) convertView.findViewById(C24133R.id.iv_member);
            dVar.f92894b = (TextView) convertView.findViewById(C24133R.id.tv_member);
            dVar.f92895c = (ImageView) convertView.findViewById(C24133R.id.iv_phone_email);
            dVar.f92896d = (TextView) convertView.findViewById(C24133R.id.tvDelete);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        Object item = getItem(position);
        CircleImageView circleImageView = dVar.f92893a;
        if (item instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) item;
            if (contactPersonInfo.getType() == 2) {
                circleImageView.setVisibility(8);
                dVar.f92894b.setText(contactPersonInfo.getName() + "  " + contactPersonInfo.getPhone());
                dVar.f92895c.setImageResource(C25727R.drawable.btn_tel);
                dVar.f92895c.setVisibility(0);
            } else if (contactPersonInfo.getType() == 3) {
                circleImageView.setVisibility(8);
                dVar.f92894b.setText(contactPersonInfo.getName() + "  " + contactPersonInfo.getEmail());
                dVar.f92895c.setImageResource(C24133R.drawable.btn_email);
                dVar.f92895c.setVisibility(0);
            } else {
                dVar.f92895c.setVisibility(8);
                dVar.f92894b.setText(contactPersonInfo.getName());
                circleImageView.setVisibility(0);
                String pic = contactPersonInfo.getPic();
                if (C26117w.m106865q(pic)) {
                    circleImageView.setImageResource(C25727R.drawable.icon_user_head_portrait);
                } else {
                    String strM98171b = ImageUrlBuilder.m98169l(pic).m98180k(120).m98171b();
                    String strM4697f = C3030c.m4697f(strM98171b);
                    Bitmap bitmapM105614s = this.f92883c.m105614s(strM4697f, this.f92885e);
                    if (bitmapM105614s != null) {
                        circleImageView.setImageBitmap(bitmapM105614s);
                    } else {
                        this.f92883c.m105606k(strM98171b, this.f92885e, null, new a(circleImageView, bitmapM105614s, strM4697f), null);
                    }
                }
            }
        } else if (item instanceof ContactsDepartmentInfo) {
            circleImageView.setVisibility(8);
            dVar.f92895c.setVisibility(8);
            dVar.f92894b.setText(((ContactsDepartmentInfo) item).getName() + "（部门）");
        } else if (item instanceof Group) {
            circleImageView.setVisibility(8);
            dVar.f92895c.setVisibility(8);
            dVar.f92894b.setText(((Group) item).getName() + "（小组）");
        }
        TextView textView = dVar.f92896d;
        if (textView != null) {
            textView.setOnClickListener(new b(item));
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.f92882b.updateData(true);
        m100079b();
        super.notifyDataSetChanged();
    }

    public C24471f0(Context context, SelPersonInfo selPersonInfo) {
        this.f92881a = context;
        this.f92882b = selPersonInfo;
        this.f92885e = new C41778e(context.getResources().getInteger(C25727R.integer.avatar_width), this.f92881a.getResources().getInteger(C25727R.integer.avatar_height));
        selPersonInfo.updateData(true);
        m100079b();
    }
}
