package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewNoteBookItem extends NoteBookItem {
    public NewNoteBookItem(Context context) {
        super(context);
    }

    public NewNoteBookItem(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookItem
    /* renamed from: e */
    public void mo74213e() {
        super.mo74213e();
        this.f68636a.setText("新建笔记本");
        this.f68636a.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_create_folder, 0, 0, 0);
        findViewById(C8207R.id.line1).setVisibility(8);
        findViewById(C8207R.id.line2).setVisibility(0);
    }
}
