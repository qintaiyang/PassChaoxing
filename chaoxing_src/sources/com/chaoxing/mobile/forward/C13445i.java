package com.chaoxing.mobile.forward;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13445i extends ArrayAdapter<ForwardOption> {

    /* renamed from: a */
    public List<ForwardOption> f46206a;

    /* renamed from: b */
    public LayoutInflater f46207b;

    /* renamed from: c */
    public Context f46208c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.i$a */
    public class a {

        /* renamed from: a */
        public RelativeLayout f46209a;

        /* renamed from: b */
        public ImageView f46210b;

        /* renamed from: c */
        public TextView f46211c;

        /* renamed from: d */
        public TextView f46212d;

        public a() {
        }
    }

    public C13445i(Context context, List<ForwardOption> optionList) {
        super(context, C8207R.layout.forward_list_item, optionList);
        this.f46208c = context;
        this.f46206a = optionList;
        this.f46207b = LayoutInflater.from(context);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return this.f46206a.get(position).isAvailable();
    }

    /* renamed from: a */
    public static final int m51787a(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        ForwardOption forwardOption = (ForwardOption) getItem(position);
        if (convertView == null) {
            convertView = this.f46207b.inflate(C8207R.layout.forward_list_item, (ViewGroup) null);
            aVar = new a();
            aVar.f46209a = (RelativeLayout) convertView.findViewById(C8207R.id.container);
            aVar.f46211c = (TextView) convertView.findViewById(C8207R.id.tvLabel);
            aVar.f46210b = (ImageView) convertView.findViewById(C8207R.id.btnIcon);
            aVar.f46212d = (TextView) convertView.findViewById(C8207R.id.btnRight);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.f46212d.setVisibility(8);
        aVar.f46211c.setText(forwardOption.getOption());
        if (isEnabled(position)) {
            aVar.f46211c.setTextColor(Color.parseColor("#333333"));
        } else {
            aVar.f46211c.setTextColor(Color.parseColor("#999999"));
        }
        if (forwardOption.isAvailable()) {
            aVar.f46210b.setImageResource(m51787a(this.f46208c, forwardOption.getIcon()));
            return convertView;
        }
        aVar.f46210b.setImageResource(m51787a(this.f46208c, forwardOption.getDisabledIcon()));
        return convertView;
    }
}
