package com.chaoxing.lib_calculator;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7652e extends BaseAdapter {

    /* renamed from: a */
    public Context f24772a;

    /* renamed from: b */
    public boolean f24773b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.e$b */
    public static class b {

        /* renamed from: a */
        public TextView f24774a;

        /* renamed from: b */
        public ImageView f24775b;

        /* renamed from: c */
        public ImageView f24776c;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    /* renamed from: a */
    public void m28864a(boolean z11) {
        this.f24773b = z11;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return C7649b.f24731G.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return Integer.valueOf(C7649b.f24730F[i11]);
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View viewInflate;
        b bVar;
        if (view == null) {
            bVar = new b();
            viewInflate = LayoutInflater.from(this.f24772a).inflate(C7647R.layout.lib_cal_view_keyboard_grid, (ViewGroup) null);
            bVar.f24774a = (TextView) viewInflate.findViewById(C7647R.id.keyTv);
            bVar.f24775b = (ImageView) viewInflate.findViewById(C7647R.id.delIv);
            bVar.f24776c = (ImageView) viewInflate.findViewById(C7647R.id.imageIv);
            viewInflate.setTag(bVar);
        } else {
            viewInflate = view;
            bVar = (b) view.getTag();
        }
        bVar.f24775b.setVisibility(8);
        bVar.f24776c.setVisibility(8);
        bVar.f24774a.setVisibility(8);
        String[] strArr = C7649b.f24731G;
        if (i11 == strArr.length - 1) {
            bVar.f24775b.setVisibility(8);
            if (this.f24773b) {
                bVar.f24776c.setVisibility(0);
                bVar.f24774a.setVisibility(8);
                bVar.f24776c.setImageResource(C7647R.drawable.lib_cal_key_equal);
                bVar.f24774a.setText("=");
                return viewInflate;
            }
            bVar.f24774a.setVisibility(0);
            bVar.f24776c.setVisibility(8);
            bVar.f24774a.setText(C7649b.f24733I);
            bVar.f24774a.setBackground(this.f24772a.getResources().getDrawable(C7647R.drawable.lib_cal_sure_background));
            bVar.f24774a.setTextColor(this.f24772a.getResources().getColor(C7647R.color.lib_cal_white));
            return viewInflate;
        }
        if (strArr[i11].equalsIgnoreCase("del")) {
            bVar.f24775b.setVisibility(0);
            bVar.f24776c.setVisibility(8);
            bVar.f24774a.setVisibility(8);
            return viewInflate;
        }
        if (strArr[i11].equalsIgnoreCase(C3734b.f7400h)) {
            bVar.f24775b.setVisibility(8);
            bVar.f24776c.setVisibility(0);
            bVar.f24776c.setImageResource(C7647R.drawable.lib_cal_circle_icon);
            bVar.f24774a.setVisibility(8);
            return viewInflate;
        }
        if (strArr[i11].equalsIgnoreCase("+")) {
            bVar.f24775b.setVisibility(8);
            bVar.f24776c.setVisibility(0);
            bVar.f24776c.setImageResource(C7647R.drawable.lib_cal_add_icon);
            bVar.f24774a.setVisibility(8);
            return viewInflate;
        }
        if (strArr[i11].equalsIgnoreCase(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            bVar.f24775b.setVisibility(8);
            bVar.f24776c.setVisibility(0);
            bVar.f24776c.setImageResource(C7647R.drawable.lib_cal_sub_icon);
            bVar.f24774a.setVisibility(8);
            return viewInflate;
        }
        bVar.f24775b.setVisibility(8);
        bVar.f24776c.setVisibility(8);
        bVar.f24774a.setVisibility(0);
        bVar.f24774a.setText(strArr[i11]);
        return viewInflate;
    }

    public C7652e(Context context) {
        this.f24772a = context;
    }
}
