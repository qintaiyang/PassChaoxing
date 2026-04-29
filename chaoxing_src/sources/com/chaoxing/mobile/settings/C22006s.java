package com.chaoxing.mobile.settings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22006s extends ArrayAdapter<InvitePersonInfo> {

    /* renamed from: d */
    public static int f81264d = C8207R.layout.item_app_share_friend;

    /* renamed from: a */
    public Context f81265a;

    /* renamed from: b */
    public LayoutInflater f81266b;

    /* renamed from: c */
    public a f81267c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.s$a */
    public interface a {
        /* renamed from: a */
        UserFlowerData m87805a(InvitePersonInfo personInfo);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.s$b */
    public static class b {

        /* renamed from: a */
        public CircleImageView f81268a;

        /* renamed from: b */
        public TextView f81269b;

        /* renamed from: c */
        public StatisUserDataView f81270c;

        /* renamed from: d */
        public TextView f81271d;

        /* renamed from: e */
        public TextView f81272e;

        public b(View convertView) {
            this.f81268a = (CircleImageView) convertView.findViewById(C8207R.id.ivLogo);
            this.f81269b = (TextView) convertView.findViewById(C8207R.id.tvName);
            this.f81270c = (StatisUserDataView) convertView.findViewById(C8207R.id.userFlower);
            this.f81271d = (TextView) convertView.findViewById(C8207R.id.tvUnit);
            this.f81272e = (TextView) convertView.findViewById(C8207R.id.tvTime);
        }
    }

    public C22006s(Context context, List<InvitePersonInfo> invitePersons) {
        super(context, f81264d, invitePersons);
        this.f81265a = context;
        this.f81266b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public final String m87803a(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: b */
    public void m87804b(a mCallBack) {
        this.f81267c = mCallBack;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        b bVar;
        UserFlowerData userFlowerDataM87805a;
        if (convertView == null) {
            convertView = this.f81266b.inflate(f81264d, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        InvitePersonInfo invitePersonInfo = (InvitePersonInfo) getItem(position);
        C26119y.m106942q(this.f81265a, invitePersonInfo.getPic(), bVar.f81268a, C25727R.drawable.icon_user_head_portrait);
        if (C26117w.m106865q(invitePersonInfo.getName())) {
            bVar.f81269b.setText(invitePersonInfo.getNick());
        } else {
            bVar.f81269b.setText(invitePersonInfo.getName());
        }
        bVar.f81271d.setText(invitePersonInfo.getSchoolname());
        bVar.f81272e.setText(m87803a(invitePersonInfo.getVerifytime()));
        a aVar = this.f81267c;
        if (aVar != null && (userFlowerDataM87805a = aVar.m87805a(invitePersonInfo)) != null) {
            bVar.f81270c.setFlowerViewData(userFlowerDataM87805a);
        }
        bVar.f81270c.setVisibility(8);
        return convertView;
    }
}
