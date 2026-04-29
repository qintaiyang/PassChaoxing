package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteOfMyFriendItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68873a;

    public NoteOfMyFriendItem(Context context) {
        super(context);
        m74439a();
    }

    public NoteOfMyFriendItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74439a();
    }

    /* renamed from: a */
    public void m74439a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_share_header, this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_num_count);
        this.f68873a = textView;
        textView.setVisibility(8);
    }
}
