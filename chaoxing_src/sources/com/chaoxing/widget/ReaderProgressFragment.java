package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.EnumReaderButton;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReaderProgressFragment extends Fragment implements View.OnClickListener {
    private static final int TITLE_LIMIT_COUNT = 16;
    private InterfaceC23517j actionListener;
    private LinearLayout bgLayout;
    private TextView btnGotoPage;
    private ImageView leftIv;
    private C23512e mBookReaderInfo;
    private Context mContext;
    private SeekBar.OnSeekBarChangeListener onReadProgressChangedListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.chaoxing.widget.ReaderProgressFragment.2
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser) {
                int i11 = ReaderProgressFragment.this.mBookReaderInfo.f87426x + progress;
                ReaderProgressFragment.this.pageNo = i11;
                ReaderProgressFragment.this.changeLeftRightState();
                ReaderProgressFragment.this.btnGotoPage.setText(i11 + "/" + ReaderProgressFragment.this.mBookReaderInfo.f87422t);
                ReaderProgressFragment.this.actionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, progress);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (ReaderProgressFragment.this.actionListener != null) {
                ReaderProgressFragment.this.pageNo = seekBar.getProgress() + ReaderProgressFragment.this.mBookReaderInfo.f87426x;
                ReaderProgressFragment.this.actionListener.m94810j(EnumReaderButton.ReadProgresseSeekBar, seekBar, -1);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    };
    private int pageNo;
    private ImageView rightIv;
    private View root;
    private SeekBar sbReadProgress;
    private TextView titleTv;

    /* JADX INFO: Access modifiers changed from: private */
    public void changeLeftRightState() {
        int i11 = this.pageNo;
        if (i11 <= 1) {
            if (this.mBookReaderInfo.f87402S.m94676c() == 0) {
                this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left_white);
                this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right);
            } else {
                this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right_white);
                this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left_white_not_enabled);
            }
            this.leftIv.setClickable(false);
            return;
        }
        C23512e c23512e = this.mBookReaderInfo;
        if (i11 >= c23512e.f87422t) {
            if (c23512e.f87402S.m94676c() == 0) {
                this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right_white);
                this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left);
            } else {
                this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left_white);
                this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right_white_not_enabled);
            }
            this.rightIv.setClickable(false);
            return;
        }
        if (c23512e.f87402S.m94676c() == 0) {
            this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left);
            this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right);
        } else {
            this.leftIv.setImageResource(C25727R.drawable.epub_arrow_left_white);
            this.rightIv.setImageResource(C25727R.drawable.epub_arrow_right_white);
        }
        this.leftIv.setClickable(true);
        this.rightIv.setClickable(true);
    }

    private void setSeekBarStyle(int resId) {
        Rect bounds = this.sbReadProgress.getProgressDrawable().getBounds();
        this.sbReadProgress.setProgressDrawable(this.mContext.getResources().getDrawable(resId));
        this.sbReadProgress.getProgressDrawable().setBounds(bounds);
    }

    public void changeTheme() {
        if (this.mContext.getResources().getColor(C25727R.color.color_f5f6f8) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.white));
            setDarkTheme();
            return;
        }
        if (this.mContext.getResources().getColor(C25727R.color.epub_black_bg_color) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.epub_black_title_bar_bg_color));
            setWhiteTheme();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_faf3e3) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.yellow_f8f4ec));
            setDarkTheme();
        } else if (this.mContext.getResources().getColor(C25727R.color.color_add0b2) == this.mBookReaderInfo.f87402S.m94677d()) {
            this.bgLayout.setBackgroundColor(this.mContext.getResources().getColor(C25727R.color.green_cbe9cf));
            setDarkTheme();
        }
    }

    public void setActionListener(InterfaceC23517j actionListener) {
        this.actionListener = actionListener;
    }

    public void setBookReaderInfo(C23512e mBookReaderInfo) {
        this.mBookReaderInfo = mBookReaderInfo;
    }

    public void updateBookIndex() {
        C23512e c23512e = this.mBookReaderInfo;
        PageInfo pageInfo = c23512e.f87428z;
        if (pageInfo != null) {
            this.pageNo = pageInfo.pageNo;
            int i11 = pageInfo.pageType;
            if (i11 < 6) {
                this.pageNo = 1;
            } else if (i11 > 6) {
                this.pageNo = c23512e.f87422t - c23512e.f87426x;
            }
        }
        this.sbReadProgress.setMax(c23512e.f87422t - c23512e.f87426x);
        this.sbReadProgress.setProgress(this.pageNo);
        this.btnGotoPage.setText(this.pageNo + "/" + this.mBookReaderInfo.f87422t);
        bookCatelog bookcatelogM96910I = this.mBookReaderInfo.f87416n.m96910I(this.pageNo);
        if (bookcatelogM96910I != null) {
            setBookIndex(bookcatelogM96910I.title);
        }
    }

    private void initViews() {
        this.mContext = getActivity();
        this.sbReadProgress = (SeekBar) this.root.findViewById(C25727R.id.epub_sb_read_progress);
        this.btnGotoPage = (TextView) this.root.findViewById(C25727R.id.epub_goto_page);
        this.titleTv = (TextView) this.root.findViewById(C25727R.id.titleTv);
        this.leftIv = (ImageView) this.root.findViewById(C25727R.id.leftIv);
        this.rightIv = (ImageView) this.root.findViewById(C25727R.id.rightIv);
        this.bgLayout = (LinearLayout) this.root.findViewById(C25727R.id.read_progress_bg_layout);
        this.sbReadProgress.setOnSeekBarChangeListener(this.onReadProgressChangedListener);
        updateBookIndex();
        this.leftIv.setOnClickListener(this);
        this.rightIv.setOnClickListener(this);
        changeTheme();
        this.root.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.widget.ReaderProgressFragment.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return true;
            }
        });
    }

    private void setDarkTheme() {
        changeLeftRightState();
        this.titleTv.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_666666));
        this.btnGotoPage.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_666666));
        setSeekBarStyle(C25727R.drawable.epub_seekbar_style_ep);
    }

    private void setWhiteTheme() {
        changeLeftRightState();
        this.titleTv.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_999999));
        this.btnGotoPage.setTextColor(this.mContext.getResources().getColor(C25727R.color.color_999999));
        setSeekBarStyle(C25727R.drawable.epub_seekbar_night_style_ep);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        int i11;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.leftIv) {
            int i12 = this.pageNo;
            if (i12 > 1) {
                int i13 = i12 - 1;
                this.pageNo = i13;
                this.sbReadProgress.setProgress(i13 - this.mBookReaderInfo.f87426x);
                this.btnGotoPage.setText(this.pageNo + "/" + this.mBookReaderInfo.f87422t);
                InterfaceC23517j interfaceC23517j = this.actionListener;
                if (interfaceC23517j != null) {
                    interfaceC23517j.m94810j(EnumReaderButton.ReadProgresseSeekBar, this.sbReadProgress, -1);
                }
            }
        } else if (v11 == this.rightIv && (i11 = this.pageNo) < this.mBookReaderInfo.f87422t) {
            this.pageNo = i11 + 1;
            this.btnGotoPage.setText(this.pageNo + "/" + this.mBookReaderInfo.f87422t);
            this.sbReadProgress.setProgress(this.pageNo - this.mBookReaderInfo.f87426x);
            InterfaceC23517j interfaceC23517j2 = this.actionListener;
            if (interfaceC23517j2 != null) {
                interfaceC23517j2.m94810j(EnumReaderButton.ReadProgresseSeekBar, this.sbReadProgress, -1);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.root = inflater.inflate(C25727R.layout.epub_read_progress, container, false);
        initViews();
        View view = this.root;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    public void setBookIndex(String index) {
        if (!C26117w.m106867s(index)) {
            if (index.length() > 16) {
                this.titleTv.setText(index.substring(0, index.lastIndexOf(index.charAt(15))) + C35212b.f133044f);
                return;
            }
            this.titleTv.setText(index);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
