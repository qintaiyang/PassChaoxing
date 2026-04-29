package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9992y2 extends ArrayAdapter<SmileUtils.C10002a> {
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = View.inflate(getContext(), C8207R.layout.row_expression, null);
        }
        ((ImageView) convertView.findViewById(C8207R.id.iv_expression)).setImageResource(((SmileUtils.C10002a) getItem(position)).f33456b);
        return convertView;
    }

    public C9992y2(Context context, int textViewResourceId, List<SmileUtils.C10002a> objects) {
        super(context, textViewResourceId, objects);
    }
}
