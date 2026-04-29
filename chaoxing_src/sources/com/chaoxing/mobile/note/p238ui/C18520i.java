package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.util.C18599q;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18520i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.i$a */
    public class a implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Context f66880a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f66881b;

        public a(final Context val$context, final Attachment val$attachment) {
            this.f66880a = val$context;
            this.f66881b = val$attachment;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            if (C26119y.m106919e0(this.f66880a)) {
                return;
            }
            Intent intent = new Intent(this.f66880a, (Class<?>) CreateVideoNoteActivity.class);
            intent.putExtra("videoAttachment", this.f66881b);
            if (noteBook != null) {
                intent.putExtra("noteBook", noteBook);
            }
            if (!Activity.class.isInstance(this.f66880a)) {
                intent.addFlags(268435456);
            }
            this.f66880a.startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m72730a(Context context, Attachment attachment) {
        C18599q.m73206J(11, context, new a(context, attachment));
    }
}
