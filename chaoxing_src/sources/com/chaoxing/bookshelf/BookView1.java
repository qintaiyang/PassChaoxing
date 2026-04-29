package com.chaoxing.bookshelf;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.document.Book;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookView1 extends BookView {

    /* renamed from: V0 */
    public Context f20240V0;

    /* renamed from: W0 */
    public TextView f20241W0;

    /* renamed from: X0 */
    public ViewGroup f20242X0;

    public BookView1(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f20240V0 = context;
    }

    @Override // com.chaoxing.bookshelf.BookView
    public ViewGroup getProcessContainer() {
        return this.f20242X0;
    }

    @Override // com.chaoxing.bookshelf.BookView
    public int getProcessLayoutId() {
        return C25727R.layout.book_dl_process1;
    }

    public BookView1(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f20240V0 = context;
    }

    @Override // com.chaoxing.bookshelf.BookView
    /* renamed from: I */
    public void mo23783I(Book book, Bitmap cover, Bitmap defaultCover) {
        C6335d.m22919d().mo22909i(this.f20193A, "change out info in book view 1");
        if (cover != null) {
            this.f20218h.setImageBitmap(cover);
        } else {
            this.f20218h.setImageBitmap(defaultCover);
        }
        this.f20241W0.setText(book.author);
    }

    @Override // com.chaoxing.bookshelf.BookView
    /* renamed from: S */
    public void mo23792S(int position) {
        super.mo23792S(position);
        if ((position & 1) == 0) {
            setBackgroundResource(C25727R.drawable.list_bg1);
        } else {
            setBackgroundResource(C25727R.drawable.list_bg0);
        }
    }

    @Override // com.chaoxing.bookshelf.BookView
    /* renamed from: b0 */
    public void mo23802b0() {
        super.mo23802b0();
    }

    @Override // com.chaoxing.bookshelf.BookView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f20241W0 = (TextView) C6783l.m24761k(this, C25727R.id.author);
        this.f20242X0 = (ViewGroup) C6783l.m24761k(this, C25727R.id.info);
    }

    public BookView1(Context context) {
        super(context);
        this.f20240V0 = context;
    }
}
