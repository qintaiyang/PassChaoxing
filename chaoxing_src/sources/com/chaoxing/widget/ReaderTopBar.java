package com.chaoxing.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReaderTopBar extends BaseReaderLayout implements View.OnClickListener {
    public TextView book_name;
    public ImageButton btn_read_settings;
    public ImageButton epub_go_category_button;
    public ImageButton go_bookmarks_button;
    public Button ibtn_read_back;

    public ReaderTopBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ReaderTopBar(Context context) {
        super(context);
    }

    public void hiddenEpubCategory() {
        this.epub_go_category_button.setVisibility(8);
    }

    public void setBookmarkBtnImage() {
        if (this.mBookReaderInfo.m94702B()) {
            return;
        }
        C23512e c23512e = this.mBookReaderInfo;
        boolean zM94740w = c23512e.m94740w(c23512e.f87428z);
        if (this.mBookReaderInfo.f87402S.m94681h() == 0) {
            if (zM94740w) {
                this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_added);
                return;
            } else {
                this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_add);
                return;
            }
        }
        if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
            if (zM94740w) {
                this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_added_night);
            } else {
                this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_add_night);
            }
        }
    }

    public void showEpubCategory() {
        this.epub_go_category_button.setVisibility(0);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void changeReadMode() {
        try {
            super.changeReadMode();
            if (this.mBookReaderInfo.m94702B()) {
                if (this.mBookReaderInfo.f87402S.m94681h() == 0) {
                    setBackgroundResource(C25727R.drawable.epub_top_background);
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.btn_bookmark_normal);
                    this.btn_read_settings.setImageResource(C25727R.drawable.btn_read_settings);
                    this.epub_go_category_button.setImageResource(C25727R.drawable.go_category_button_new);
                } else if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
                    setBackgroundResource(C25727R.drawable.epub_top_background_night);
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.btn_bookmark_night);
                    this.btn_read_settings.setImageResource(C25727R.drawable.btn_read_settings_night);
                    this.epub_go_category_button.setImageResource(C25727R.drawable.go_category_button_new_night);
                }
                this.book_name.setVisibility(8);
                return;
            }
            if (this.mBookReaderInfo.f87402S.m94681h() == 0) {
                setBackgroundResource(C25727R.drawable.reader_toolbar_top_bg);
                this.ibtn_read_back.setCompoundDrawablesWithIntrinsicBounds(this.mContext.getResources().getDrawable(C25727R.drawable.read_back), (Drawable) null, (Drawable) null, (Drawable) null);
                C23512e c23512e = this.mBookReaderInfo;
                if (c23512e.m94740w(c23512e.f87428z)) {
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_added);
                    return;
                } else {
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_add);
                    return;
                }
            }
            if (this.mBookReaderInfo.f87402S.m94681h() == 1) {
                setBackgroundResource(C25727R.drawable.reader_toolbar_top_bg_night);
                this.ibtn_read_back.setCompoundDrawablesWithIntrinsicBounds(this.mContext.getResources().getDrawable(C25727R.drawable.read_back_night), (Drawable) null, (Drawable) null, (Drawable) null);
                C23512e c23512e2 = this.mBookReaderInfo;
                if (c23512e2.m94740w(c23512e2.f87428z)) {
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_added_night);
                } else {
                    this.go_bookmarks_button.setImageResource(C25727R.drawable.bookmark_add_night);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void hidden() {
        super.hidden();
        showView(this, false, -1);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void initData() {
        super.initData();
        String str = this.mBookReaderInfo.f87385B;
        if (str != null) {
            this.book_name.setText(str);
        }
        if (this.mBookReaderInfo.m94702B()) {
            this.ibtn_read_back.setVisibility(8);
            this.epub_go_category_button.setVisibility(0);
            this.btn_read_settings.setVisibility(0);
            changeReadMode();
            return;
        }
        this.ibtn_read_back.setVisibility(0);
        this.epub_go_category_button.setVisibility(8);
        this.btn_read_settings.setVisibility(8);
        setBookmarkBtnImage();
        changeReadMode();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.ibtn_read_back) {
            this.mActionListener.m94805e();
        } else if (v11 == this.go_bookmarks_button) {
            if (this.mBookReaderInfo.m94702B()) {
                this.mActionListener.m94810j(EnumReaderButton.EpubBookMark, v11, 0);
            } else {
                this.mActionListener.m94810j(EnumReaderButton.BookMark, v11, 0);
            }
        } else if (v11 == this.epub_go_category_button) {
            this.mActionListener.m94810j(EnumReaderButton.EpubCatalog, v11, 0);
        } else if (v11 == this.btn_read_settings) {
            this.mActionListener.m94810j(EnumReaderButton.EpubSetting, v11, 0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.widget.BaseReaderLayout, android.view.View
    public void onFinishInflate() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.onFinishInflate();
        this.ibtn_read_back.setOnClickListener(this);
        this.go_bookmarks_button.setOnClickListener(this);
        this.epub_go_category_button.setOnClickListener(this);
        this.btn_read_settings.setOnClickListener(this);
    }

    @Override // com.chaoxing.widget.BaseReaderLayout
    public void show() {
        super.show();
        showView(this, true, -1);
    }
}
