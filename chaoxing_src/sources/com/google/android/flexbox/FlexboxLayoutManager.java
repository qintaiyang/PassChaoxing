package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C26199h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements InterfaceC26195d, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* renamed from: A */
    public static final String f100850A = "FlexboxLayoutManager";

    /* renamed from: B */
    public static final Rect f100851B = new Rect();

    /* renamed from: C */
    public static final boolean f100852C = false;

    /* renamed from: D */
    public static final /* synthetic */ boolean f100853D = false;

    /* renamed from: a */
    public int f100854a;

    /* renamed from: b */
    public int f100855b;

    /* renamed from: c */
    public int f100856c;

    /* renamed from: d */
    public int f100857d;

    /* renamed from: e */
    public int f100858e;

    /* renamed from: f */
    public boolean f100859f;

    /* renamed from: g */
    public boolean f100860g;

    /* renamed from: h */
    public List<C26197f> f100861h;

    /* renamed from: i */
    public final C26199h f100862i;

    /* renamed from: j */
    public RecyclerView.Recycler f100863j;

    /* renamed from: k */
    public RecyclerView.State f100864k;

    /* renamed from: l */
    public C26190c f100865l;

    /* renamed from: m */
    public C26189b f100866m;

    /* renamed from: n */
    public OrientationHelper f100867n;

    /* renamed from: o */
    public OrientationHelper f100868o;

    /* renamed from: p */
    public SavedState f100869p;

    /* renamed from: q */
    public int f100870q;

    /* renamed from: r */
    public int f100871r;

    /* renamed from: s */
    public int f100872s;

    /* renamed from: t */
    public int f100873t;

    /* renamed from: u */
    public boolean f100874u;

    /* renamed from: v */
    public SparseArray<View> f100875v;

    /* renamed from: w */
    public final Context f100876w;

    /* renamed from: x */
    public View f100877x;

    /* renamed from: y */
    public int f100878y;

    /* renamed from: z */
    public C26199h.b f100879z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C26186a();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$LayoutParams$a */
        public class C26186a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel source) {
                return new LayoutParams(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int size) {
                return new LayoutParams[size];
            }
        }

        public LayoutParams(Context c11, AttributeSet attrs) {
            super(c11, attrs);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setAlignSelf(int alignSelf) {
            this.mAlignSelf = alignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexBasisPercent(float flexBasisPercent) {
            this.mFlexBasisPercent = flexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexGrow(float flexGrow) {
            this.mFlexGrow = flexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexShrink(float flexShrink) {
            this.mFlexShrink = flexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setHeight(int height) {
            ((ViewGroup.MarginLayoutParams) this).height = height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxHeight(int maxHeight) {
            this.mMaxHeight = maxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxWidth(int maxWidth) {
            this.mMaxWidth = maxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int minHeight) {
            this.mMinHeight = minHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int minWidth) {
            this.mMinWidth = minWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setOrder(int order) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWidth(int width) {
            ((ViewGroup.MarginLayoutParams) this).width = width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWrapBefore(boolean wrapBefore) {
            this.mWrapBefore = wrapBefore;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int width, int height) {
            super(width, height);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(RecyclerView.LayoutParams source) {
            super(source);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(LayoutParams source) {
            super((RecyclerView.LayoutParams) source);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = source.mFlexGrow;
            this.mFlexShrink = source.mFlexShrink;
            this.mAlignSelf = source.mAlignSelf;
            this.mFlexBasisPercent = source.mFlexBasisPercent;
            this.mMinWidth = source.mMinWidth;
            this.mMinHeight = source.mMinHeight;
            this.mMaxWidth = source.mMaxWidth;
            this.mMaxHeight = source.mMaxHeight;
            this.mWrapBefore = source.mWrapBefore;
        }

        public LayoutParams(Parcel in2) {
            super(-2, -2);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mFlexGrow = in2.readFloat();
            this.mFlexShrink = in2.readFloat();
            this.mAlignSelf = in2.readInt();
            this.mFlexBasisPercent = in2.readFloat();
            this.mMinWidth = in2.readInt();
            this.mMinHeight = in2.readInt();
            this.mMaxWidth = in2.readInt();
            this.mMaxHeight = in2.readInt();
            this.mWrapBefore = in2.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C26187a();
        private int mAnchorOffset;
        private int mAnchorPosition;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$SavedState$a */
        public class C26187a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                return new SavedState(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasValidAnchor(int itemCount) {
            int i11 = this.mAnchorPosition;
            return i11 >= 0 && i11 < itemCount;
        }

        @NonNull
        public String toString() {
            return "SavedState{mAnchorPosition=" + this.mAnchorPosition + ", mAnchorOffset=" + this.mAnchorOffset + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mAnchorPosition);
            dest.writeInt(this.mAnchorOffset);
        }

        public SavedState() {
        }

        private SavedState(Parcel in2) {
            this.mAnchorPosition = in2.readInt();
            this.mAnchorOffset = in2.readInt();
        }

        private SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    public class C26189b {

        /* renamed from: i */
        public static final /* synthetic */ boolean f100880i = false;

        /* renamed from: a */
        public int f100881a;

        /* renamed from: b */
        public int f100882b;

        /* renamed from: c */
        public int f100883c;

        /* renamed from: d */
        public int f100884d;

        /* renamed from: e */
        public boolean f100885e;

        /* renamed from: f */
        public boolean f100886f;

        /* renamed from: g */
        public boolean f100887g;

        public C26189b() {
            this.f100884d = 0;
        }

        /* renamed from: t */
        public final void m107498t() {
            this.f100881a = -1;
            this.f100882b = -1;
            this.f100883c = Integer.MIN_VALUE;
            this.f100886f = false;
            this.f100887g = false;
            if (FlexboxLayoutManager.this.mo107417m()) {
                if (FlexboxLayoutManager.this.f100855b == 0) {
                    this.f100885e = FlexboxLayoutManager.this.f100854a == 1;
                    return;
                } else {
                    this.f100885e = FlexboxLayoutManager.this.f100855b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f100855b == 0) {
                this.f100885e = FlexboxLayoutManager.this.f100854a == 3;
            } else {
                this.f100885e = FlexboxLayoutManager.this.f100855b == 2;
            }
        }

        /* renamed from: l */
        public static /* synthetic */ int m107490l(C26189b c26189b, int i11) {
            int i12 = c26189b.f100884d + i11;
            c26189b.f100884d = i12;
            return i12;
        }

        /* renamed from: r */
        public final void m107496r() {
            if (FlexboxLayoutManager.this.mo107417m() || !FlexboxLayoutManager.this.f100859f) {
                this.f100883c = this.f100885e ? FlexboxLayoutManager.this.f100867n.getEndAfterPadding() : FlexboxLayoutManager.this.f100867n.getStartAfterPadding();
            } else {
                this.f100883c = this.f100885e ? FlexboxLayoutManager.this.f100867n.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f100867n.getStartAfterPadding();
            }
        }

        /* renamed from: s */
        public final void m107497s(View anchor) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.f100855b == 0 ? FlexboxLayoutManager.this.f100868o : FlexboxLayoutManager.this.f100867n;
            if (FlexboxLayoutManager.this.mo107417m() || !FlexboxLayoutManager.this.f100859f) {
                if (this.f100885e) {
                    this.f100883c = orientationHelper.getDecoratedEnd(anchor) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.f100883c = orientationHelper.getDecoratedStart(anchor);
                }
            } else if (this.f100885e) {
                this.f100883c = orientationHelper.getDecoratedStart(anchor) + orientationHelper.getTotalSpaceChange();
            } else {
                this.f100883c = orientationHelper.getDecoratedEnd(anchor);
            }
            this.f100881a = FlexboxLayoutManager.this.getPosition(anchor);
            this.f100887g = false;
            int[] iArr = FlexboxLayoutManager.this.f100862i.f100951c;
            int i11 = this.f100881a;
            if (i11 == -1) {
                i11 = 0;
            }
            int i12 = iArr[i11];
            this.f100882b = i12 != -1 ? i12 : 0;
            if (FlexboxLayoutManager.this.f100861h.size() > this.f100882b) {
                this.f100881a = ((C26197f) FlexboxLayoutManager.this.f100861h.get(this.f100882b)).f100939o;
            }
        }

        @NonNull
        public String toString() {
            return "AnchorInfo{mPosition=" + this.f100881a + ", mFlexLinePosition=" + this.f100882b + ", mCoordinate=" + this.f100883c + ", mPerpendicularCoordinate=" + this.f100884d + ", mLayoutFromEnd=" + this.f100885e + ", mValid=" + this.f100886f + ", mAssignedFromSavedState=" + this.f100887g + '}';
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    public static class C26190c {

        /* renamed from: k */
        public static final int f100889k = Integer.MIN_VALUE;

        /* renamed from: l */
        public static final int f100890l = -1;

        /* renamed from: m */
        public static final int f100891m = 1;

        /* renamed from: n */
        public static final int f100892n = 1;

        /* renamed from: a */
        public int f100893a;

        /* renamed from: b */
        public boolean f100894b;

        /* renamed from: c */
        public int f100895c;

        /* renamed from: d */
        public int f100896d;

        /* renamed from: e */
        public int f100897e;

        /* renamed from: f */
        public int f100898f;

        /* renamed from: g */
        public int f100899g;

        /* renamed from: h */
        public int f100900h;

        /* renamed from: i */
        public int f100901i;

        /* renamed from: j */
        public boolean f100902j;

        public C26190c() {
            this.f100900h = 1;
            this.f100901i = 1;
        }

        /* renamed from: c */
        public static /* synthetic */ int m107504c(C26190c c26190c, int i11) {
            int i12 = c26190c.f100897e + i11;
            c26190c.f100897e = i12;
            return i12;
        }

        /* renamed from: d */
        public static /* synthetic */ int m107505d(C26190c c26190c, int i11) {
            int i12 = c26190c.f100897e - i11;
            c26190c.f100897e = i12;
            return i12;
        }

        /* renamed from: i */
        public static /* synthetic */ int m107510i(C26190c c26190c, int i11) {
            int i12 = c26190c.f100893a - i11;
            c26190c.f100893a = i12;
            return i12;
        }

        /* renamed from: l */
        public static /* synthetic */ int m107513l(C26190c c26190c) {
            int i11 = c26190c.f100895c;
            c26190c.f100895c = i11 + 1;
            return i11;
        }

        /* renamed from: m */
        public static /* synthetic */ int m107514m(C26190c c26190c) {
            int i11 = c26190c.f100895c;
            c26190c.f100895c = i11 - 1;
            return i11;
        }

        /* renamed from: n */
        public static /* synthetic */ int m107515n(C26190c c26190c, int i11) {
            int i12 = c26190c.f100895c + i11;
            c26190c.f100895c = i12;
            return i12;
        }

        /* renamed from: q */
        public static /* synthetic */ int m107518q(C26190c c26190c, int i11) {
            int i12 = c26190c.f100898f + i11;
            c26190c.f100898f = i12;
            return i12;
        }

        /* renamed from: u */
        public static /* synthetic */ int m107522u(C26190c c26190c, int i11) {
            int i12 = c26190c.f100896d + i11;
            c26190c.f100896d = i12;
            return i12;
        }

        /* renamed from: v */
        public static /* synthetic */ int m107523v(C26190c c26190c, int i11) {
            int i12 = c26190c.f100896d - i11;
            c26190c.f100896d = i12;
            return i12;
        }

        /* renamed from: D */
        public final boolean m107528D(RecyclerView.State state, List<C26197f> flexLines) {
            int i11;
            int i12 = this.f100896d;
            return i12 >= 0 && i12 < state.getItemCount() && (i11 = this.f100895c) >= 0 && i11 < flexLines.size();
        }

        @NonNull
        public String toString() {
            return "LayoutState{mAvailable=" + this.f100893a + ", mFlexLinePosition=" + this.f100895c + ", mPosition=" + this.f100896d + ", mOffset=" + this.f100897e + ", mScrollingOffset=" + this.f100898f + ", mLastScrollDelta=" + this.f100899g + ", mItemDirection=" + this.f100900h + ", mLayoutDirection=" + this.f100901i + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public int findFirstVisibleItemPosition() {
        View viewM107443D = m107443D(0, getChildCount(), false);
        if (viewM107443D == null) {
            return -1;
        }
        return getPosition(viewM107443D);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getAlignContent() {
        return 5;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int positionStart, int itemCount, Object payload) {
        super.onItemsUpdated(recyclerView, positionStart, itemCount, payload);
        m107464Y(positionStart);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexWrap(int flexWrap) {
        if (flexWrap == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i11 = this.f100855b;
        if (i11 != flexWrap) {
            if (i11 == 0 || flexWrap == 0) {
                removeAllViews();
                m107471w();
            }
            this.f100855b = flexWrap;
            this.f100867n = null;
            this.f100868o = null;
            requestLayout();
        }
    }

    /* renamed from: z */
    public final View m107474z(int itemCount) {
        View viewM107444E = m107444E(0, getChildCount(), itemCount);
        if (viewM107444E == null) {
            return null;
        }
        int i11 = this.f100862i.f100951c[getPosition(viewM107444E)];
        if (i11 == -1) {
            return null;
        }
        return m107440A(viewM107444E, this.f100861h.get(i11));
    }

    public FlexboxLayoutManager(Context context, int flexDirection) {
        this(context, flexDirection, 1);
    }

    private void ensureLayoutState() {
        if (this.f100865l == null) {
            this.f100865l = new C26190c();
        }
    }

    /* renamed from: D */
    public final View m107443D(int fromIndex, int toIndex, boolean completelyVisible) {
        int i11 = toIndex > fromIndex ? 1 : -1;
        while (fromIndex != toIndex) {
            View childAt = getChildAt(fromIndex);
            if (m107452M(childAt, completelyVisible)) {
                return childAt;
            }
            fromIndex += i11;
        }
        return null;
    }

    /* renamed from: J */
    public int m107449J(int position) {
        return this.f100862i.f100951c[position];
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m107454O(C26197f flexLine, C26190c layoutState) {
        float f11;
        float f12;
        float f13;
        int iM107531c;
        int i11;
        float f14;
        C26197f c26197f = flexLine;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i12 = layoutState.f100897e;
        if (layoutState.f100901i == -1) {
            i12 -= c26197f.f100931g;
        }
        int i13 = i12;
        int i14 = layoutState.f100896d;
        int i15 = this.f100856c;
        int i16 = 1;
        if (i15 == 0) {
            f11 = paddingLeft;
            f12 = width - paddingRight;
        } else if (i15 == 1) {
            int i17 = c26197f.f100929e;
            float f15 = (width - i17) + paddingRight;
            f12 = i17 - paddingLeft;
            f11 = f15;
        } else {
            if (i15 != 2) {
                if (i15 == 3) {
                    f11 = paddingLeft;
                    f13 = (width - c26197f.f100929e) / (c26197f.f100932h != 1 ? r5 - 1 : 1.0f);
                    f12 = width - paddingRight;
                } else if (i15 == 4) {
                    int i18 = c26197f.f100932h;
                    f13 = i18 != 0 ? (width - c26197f.f100929e) / i18 : 0.0f;
                    float f16 = f13 / 2.0f;
                    f11 = paddingLeft + f16;
                    f12 = (width - paddingRight) - f16;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f100856c);
                    }
                    f13 = c26197f.f100932h != 0 ? (width - c26197f.f100929e) / (r5 + 1) : 0.0f;
                    f11 = paddingLeft + f13;
                    f12 = (width - paddingRight) - f13;
                }
                float measuredWidth = f11 - this.f100866m.f100884d;
                float measuredWidth2 = f12 - this.f100866m.f100884d;
                float fMax = Math.max(f13, 0.0f);
                iM107531c = c26197f.m107531c();
                int i19 = 0;
                i11 = i14;
                while (i11 < i14 + iM107531c) {
                    float f17 = measuredWidth2;
                    View viewMo107406b = mo107406b(i11);
                    if (viewMo107406b == null) {
                        measuredWidth2 = f17;
                        f14 = fMax;
                    } else {
                        if (layoutState.f100901i == i16) {
                            calculateItemDecorationsForChild(viewMo107406b, f100851B);
                            addView(viewMo107406b);
                        } else {
                            calculateItemDecorationsForChild(viewMo107406b, f100851B);
                            addView(viewMo107406b, i19);
                            i19++;
                        }
                        int i21 = i19;
                        C26199h c26199h = this.f100862i;
                        f14 = fMax;
                        long j11 = c26199h.f100952d[i11];
                        int iM107587y = c26199h.m107587y(j11);
                        int iM107586x = this.f100862i.m107586x(j11);
                        if (shouldMeasureChild(viewMo107406b, iM107587y, iM107586x, (LayoutParams) viewMo107406b.getLayoutParams())) {
                            viewMo107406b.measure(iM107587y, iM107586x);
                        }
                        float leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) r10).leftMargin + getLeftDecorationWidth(viewMo107406b);
                        float rightDecorationWidth = f17 - (((ViewGroup.MarginLayoutParams) r10).rightMargin + getRightDecorationWidth(viewMo107406b));
                        int topDecorationHeight = i13 + getTopDecorationHeight(viewMo107406b);
                        if (this.f100859f) {
                            this.f100862i.m107553Q(viewMo107406b, c26197f, Math.round(rightDecorationWidth) - viewMo107406b.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), viewMo107406b.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            this.f100862i.m107553Q(viewMo107406b, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, viewMo107406b.getMeasuredWidth() + Math.round(leftDecorationWidth), topDecorationHeight + viewMo107406b.getMeasuredHeight());
                        }
                        measuredWidth = leftDecorationWidth + viewMo107406b.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r10).rightMargin + getRightDecorationWidth(viewMo107406b) + f14;
                        i19 = i21;
                        measuredWidth2 = rightDecorationWidth - (((viewMo107406b.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r10).leftMargin) + getLeftDecorationWidth(viewMo107406b)) + f14);
                    }
                    i11++;
                    c26197f = flexLine;
                    fMax = f14;
                    i16 = 1;
                }
                C26190c.m107515n(layoutState, this.f100865l.f100901i);
                return flexLine.m107529a();
            }
            int i22 = c26197f.f100929e;
            f11 = paddingLeft + ((width - i22) / 2.0f);
            f12 = (width - paddingRight) - ((width - i22) / 2.0f);
        }
        f13 = 0.0f;
        float measuredWidth3 = f11 - this.f100866m.f100884d;
        float measuredWidth22 = f12 - this.f100866m.f100884d;
        float fMax2 = Math.max(f13, 0.0f);
        iM107531c = c26197f.m107531c();
        int i192 = 0;
        i11 = i14;
        while (i11 < i14 + iM107531c) {
        }
        C26190c.m107515n(layoutState, this.f100865l.f100901i);
        return flexLine.m107529a();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m107455P(C26197f flexLine, C26190c layoutState) {
        float f11;
        float f12;
        float f13;
        int iM107531c;
        int i11;
        float f14;
        C26197f c26197f = flexLine;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i12 = layoutState.f100897e;
        int i13 = layoutState.f100897e;
        if (layoutState.f100901i == -1) {
            int i14 = c26197f.f100931g;
            i12 -= i14;
            i13 += i14;
        }
        int i15 = i12;
        int i16 = i13;
        int i17 = layoutState.f100896d;
        int i18 = this.f100856c;
        if (i18 == 0) {
            f11 = paddingTop;
            f12 = height - paddingBottom;
        } else if (i18 == 1) {
            int i19 = c26197f.f100929e;
            float f15 = (height - i19) + paddingBottom;
            f12 = i19 - paddingTop;
            f11 = f15;
        } else {
            if (i18 != 2) {
                if (i18 == 3) {
                    f11 = paddingTop;
                    f13 = (height - c26197f.f100929e) / (c26197f.f100932h != 1 ? r5 - 1 : 1.0f);
                    f12 = height - paddingBottom;
                } else if (i18 == 4) {
                    int i21 = c26197f.f100932h;
                    f13 = i21 != 0 ? (height - c26197f.f100929e) / i21 : 0.0f;
                    float f16 = f13 / 2.0f;
                    f11 = paddingTop + f16;
                    f12 = (height - paddingBottom) - f16;
                } else {
                    if (i18 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f100856c);
                    }
                    f13 = c26197f.f100932h != 0 ? (height - c26197f.f100929e) / (r5 + 1) : 0.0f;
                    f11 = paddingTop + f13;
                    f12 = (height - paddingBottom) - f13;
                }
                float measuredHeight = f11 - this.f100866m.f100884d;
                float measuredHeight2 = f12 - this.f100866m.f100884d;
                float fMax = Math.max(f13, 0.0f);
                iM107531c = c26197f.m107531c();
                int i22 = 0;
                i11 = i17;
                while (i11 < i17 + iM107531c) {
                    float f17 = measuredHeight2;
                    View viewMo107406b = mo107406b(i11);
                    if (viewMo107406b == null) {
                        measuredHeight2 = f17;
                        f14 = fMax;
                    } else {
                        C26199h c26199h = this.f100862i;
                        f14 = fMax;
                        long j11 = c26199h.f100952d[i11];
                        int iM107587y = c26199h.m107587y(j11);
                        int iM107586x = this.f100862i.m107586x(j11);
                        if (shouldMeasureChild(viewMo107406b, iM107587y, iM107586x, (LayoutParams) viewMo107406b.getLayoutParams())) {
                            viewMo107406b.measure(iM107587y, iM107586x);
                        }
                        float topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) r12).topMargin + getTopDecorationHeight(viewMo107406b);
                        float bottomDecorationHeight = f17 - (((ViewGroup.MarginLayoutParams) r12).rightMargin + getBottomDecorationHeight(viewMo107406b));
                        if (layoutState.f100901i == 1) {
                            calculateItemDecorationsForChild(viewMo107406b, f100851B);
                            addView(viewMo107406b);
                        } else {
                            calculateItemDecorationsForChild(viewMo107406b, f100851B);
                            addView(viewMo107406b, i22);
                            i22++;
                        }
                        int i23 = i22;
                        int leftDecorationWidth = getLeftDecorationWidth(viewMo107406b) + i15;
                        int rightDecorationWidth = i16 - getRightDecorationWidth(viewMo107406b);
                        boolean z11 = this.f100859f;
                        if (z11) {
                            if (this.f100860g) {
                                this.f100862i.m107554R(viewMo107406b, c26197f, z11, rightDecorationWidth - viewMo107406b.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewMo107406b.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                            } else {
                                this.f100862i.m107554R(viewMo107406b, flexLine, z11, rightDecorationWidth - viewMo107406b.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, viewMo107406b.getMeasuredHeight() + Math.round(topDecorationHeight));
                            }
                        } else if (this.f100860g) {
                            this.f100862i.m107554R(viewMo107406b, flexLine, z11, leftDecorationWidth, Math.round(bottomDecorationHeight) - viewMo107406b.getMeasuredHeight(), leftDecorationWidth + viewMo107406b.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        } else {
                            this.f100862i.m107554R(viewMo107406b, flexLine, z11, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + viewMo107406b.getMeasuredWidth(), viewMo107406b.getMeasuredHeight() + Math.round(topDecorationHeight));
                        }
                        measuredHeight = topDecorationHeight + viewMo107406b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).topMargin + getBottomDecorationHeight(viewMo107406b) + f14;
                        i22 = i23;
                        measuredHeight2 = bottomDecorationHeight - (((viewMo107406b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r12).bottomMargin) + getTopDecorationHeight(viewMo107406b)) + f14);
                    }
                    i11++;
                    c26197f = flexLine;
                    fMax = f14;
                }
                C26190c.m107515n(layoutState, this.f100865l.f100901i);
                return flexLine.m107529a();
            }
            int i24 = c26197f.f100929e;
            f11 = paddingTop + ((height - i24) / 2.0f);
            f12 = (height - paddingBottom) - ((height - i24) / 2.0f);
        }
        f13 = 0.0f;
        float measuredHeight3 = f11 - this.f100866m.f100884d;
        float measuredHeight22 = f12 - this.f100866m.f100884d;
        float fMax2 = Math.max(f13, 0.0f);
        iM107531c = c26197f.m107531c();
        int i222 = 0;
        i11 = i17;
        while (i11 < i17 + iM107531c) {
        }
        C26190c.m107515n(layoutState, this.f100865l.f100901i);
        return flexLine.m107529a();
    }

    /* renamed from: X */
    public final void m107463X(RecyclerView.State state, C26189b anchorInfo) {
        if (m107462W(state, anchorInfo, this.f100869p) || m107461V(state, anchorInfo)) {
            return;
        }
        anchorInfo.m107496r();
        anchorInfo.f100881a = 0;
        anchorInfo.f100882b = 0;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: a */
    public void mo107405a(View view, int index, int indexInFlexLine, C26197f flexLine) {
        calculateItemDecorationsForChild(view, f100851B);
        if (mo107417m()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.f100929e += leftDecorationWidth;
            flexLine.f100930f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            flexLine.f100929e += topDecorationHeight;
            flexLine.f100930f += topDecorationHeight;
        }
    }

    /* renamed from: a0 */
    public final void m107466a0(int layoutDirection, int absDelta) throws NoSuchFieldException, SecurityException {
        this.f100865l.f100901i = layoutDirection;
        boolean zMo107417m = mo107417m();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z11 = !zMo107417m && this.f100859f;
        if (layoutDirection == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f100865l.f100897e = this.f100867n.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewM107442C = m107442C(childAt, this.f100861h.get(this.f100862i.f100951c[position]));
            this.f100865l.f100900h = 1;
            C26190c c26190c = this.f100865l;
            c26190c.f100896d = position + c26190c.f100900h;
            if (this.f100862i.f100951c.length <= this.f100865l.f100896d) {
                this.f100865l.f100895c = -1;
            } else {
                C26190c c26190c2 = this.f100865l;
                c26190c2.f100895c = this.f100862i.f100951c[c26190c2.f100896d];
            }
            if (z11) {
                this.f100865l.f100897e = this.f100867n.getDecoratedStart(viewM107442C);
                this.f100865l.f100898f = (-this.f100867n.getDecoratedStart(viewM107442C)) + this.f100867n.getStartAfterPadding();
                C26190c c26190c3 = this.f100865l;
                c26190c3.f100898f = Math.max(c26190c3.f100898f, 0);
            } else {
                this.f100865l.f100897e = this.f100867n.getDecoratedEnd(viewM107442C);
                this.f100865l.f100898f = this.f100867n.getDecoratedEnd(viewM107442C) - this.f100867n.getEndAfterPadding();
            }
            if ((this.f100865l.f100895c == -1 || this.f100865l.f100895c > this.f100861h.size() - 1) && this.f100865l.f100896d <= getFlexItemCount()) {
                int i11 = absDelta - this.f100865l.f100898f;
                this.f100879z.m107589a();
                if (i11 > 0) {
                    if (zMo107417m) {
                        this.f100862i.m107566d(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, this.f100865l.f100896d, this.f100861h);
                    } else {
                        this.f100862i.m107569g(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i11, this.f100865l.f100896d, this.f100861h);
                    }
                    this.f100862i.m107579q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f100865l.f100896d);
                    this.f100862i.m107561Y(this.f100865l.f100896d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f100865l.f100897e = this.f100867n.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewM107440A = m107440A(childAt2, this.f100861h.get(this.f100862i.f100951c[position2]));
            this.f100865l.f100900h = 1;
            int i12 = this.f100862i.f100951c[position2];
            if (i12 == -1) {
                i12 = 0;
            }
            if (i12 > 0) {
                this.f100865l.f100896d = position2 - this.f100861h.get(i12 - 1).m107531c();
            } else {
                this.f100865l.f100896d = -1;
            }
            this.f100865l.f100895c = i12 > 0 ? i12 - 1 : 0;
            if (z11) {
                this.f100865l.f100897e = this.f100867n.getDecoratedEnd(viewM107440A);
                this.f100865l.f100898f = this.f100867n.getDecoratedEnd(viewM107440A) - this.f100867n.getEndAfterPadding();
                C26190c c26190c4 = this.f100865l;
                c26190c4.f100898f = Math.max(c26190c4.f100898f, 0);
            } else {
                this.f100865l.f100897e = this.f100867n.getDecoratedStart(viewM107440A);
                this.f100865l.f100898f = (-this.f100867n.getDecoratedStart(viewM107440A)) + this.f100867n.getStartAfterPadding();
            }
        }
        C26190c c26190c5 = this.f100865l;
        c26190c5.f100893a = absDelta - c26190c5.f100898f;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: b */
    public View mo107406b(int index) {
        View view = this.f100875v.get(index);
        return view != null ? view : this.f100863j.getViewForPosition(index);
    }

    /* renamed from: b0 */
    public final void m107467b0(C26189b anchorInfo, boolean fromNextLine, boolean considerInfinite) {
        if (considerInfinite) {
            m107459T();
        } else {
            this.f100865l.f100894b = false;
        }
        if (mo107417m() || !this.f100859f) {
            this.f100865l.f100893a = this.f100867n.getEndAfterPadding() - anchorInfo.f100883c;
        } else {
            this.f100865l.f100893a = anchorInfo.f100883c - getPaddingRight();
        }
        this.f100865l.f100896d = anchorInfo.f100881a;
        this.f100865l.f100900h = 1;
        this.f100865l.f100901i = 1;
        this.f100865l.f100897e = anchorInfo.f100883c;
        this.f100865l.f100898f = Integer.MIN_VALUE;
        this.f100865l.f100895c = anchorInfo.f100882b;
        if (!fromNextLine || this.f100861h.size() <= 1 || anchorInfo.f100882b < 0 || anchorInfo.f100882b >= this.f100861h.size() - 1) {
            return;
        }
        C26197f c26197f = this.f100861h.get(anchorInfo.f100882b);
        C26190c.m107513l(this.f100865l);
        C26190c.m107522u(this.f100865l, c26197f.m107531c());
    }

    /* renamed from: c0 */
    public final void m107468c0(C26189b anchorInfo, boolean fromPreviousLine, boolean considerInfinite) {
        if (considerInfinite) {
            m107459T();
        } else {
            this.f100865l.f100894b = false;
        }
        if (mo107417m() || !this.f100859f) {
            this.f100865l.f100893a = anchorInfo.f100883c - this.f100867n.getStartAfterPadding();
        } else {
            this.f100865l.f100893a = (this.f100877x.getWidth() - anchorInfo.f100883c) - this.f100867n.getStartAfterPadding();
        }
        this.f100865l.f100896d = anchorInfo.f100881a;
        this.f100865l.f100900h = 1;
        this.f100865l.f100901i = -1;
        this.f100865l.f100897e = anchorInfo.f100883c;
        this.f100865l.f100898f = Integer.MIN_VALUE;
        this.f100865l.f100895c = anchorInfo.f100882b;
        if (!fromPreviousLine || anchorInfo.f100882b <= 0 || this.f100861h.size() <= anchorInfo.f100882b) {
            return;
        }
        C26197f c26197f = this.f100861h.get(anchorInfo.f100882b);
        C26190c.m107514m(this.f100865l);
        C26190c.m107523v(this.f100865l, c26197f.m107531c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f100855b == 0) {
            return mo107417m();
        }
        if (!mo107417m()) {
            return true;
        }
        int width = getWidth();
        View view = this.f100877x;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f100855b == 0) {
            return !mo107417m();
        }
        if (!mo107417m()) {
            int height = getHeight();
            View view = this.f100877x;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams lp2) {
        return lp2 instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context c11, AttributeSet attrs) {
        return new LayoutParams(c11, attrs);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getAlignItems() {
        return this.f100857d;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexDirection() {
        return this.f100854a;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexItemCount() {
        return this.f100864k.getItemCount();
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    @NonNull
    public List<C26197f> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f100861h.size());
        int size = this.f100861h.size();
        for (int i11 = 0; i11 < size; i11++) {
            C26197f c26197f = this.f100861h.get(i11);
            if (c26197f.m107531c() != 0) {
                arrayList.add(c26197f);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public List<C26197f> getFlexLinesInternal() {
        return this.f100861h;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexWrap() {
        return this.f100855b;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getJustifyContent() {
        return this.f100856c;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getLargestMainSize() {
        if (this.f100861h.size() == 0) {
            return 0;
        }
        int size = this.f100861h.size();
        int iMax = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            iMax = Math.max(iMax, this.f100861h.get(i11).f100929e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getMaxLine() {
        return this.f100858e;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.f100874u;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getSumOfCrossSize() {
        int size = this.f100861h.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += this.f100861h.get(i12).f100931g;
        }
        return i11;
    }

    public boolean isLayoutRtl() {
        return this.f100859f;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: k */
    public void mo107415k(int position, View view) {
        this.f100875v.put(position, view);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: m */
    public boolean mo107417m() {
        int i11 = this.f100854a;
        return i11 == 0 || i11 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) throws NoSuchFieldException, SecurityException {
        int i11;
        int i12;
        this.f100863j = recycler;
        this.f100864k = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        m107460U();
        m107472x();
        ensureLayoutState();
        this.f100862i.m107582t(itemCount);
        this.f100862i.m107583u(itemCount);
        this.f100862i.m107581s(itemCount);
        this.f100865l.f100902j = false;
        SavedState savedState = this.f100869p;
        if (savedState != null && savedState.hasValidAnchor(itemCount)) {
            this.f100870q = this.f100869p.mAnchorPosition;
        }
        if (!this.f100866m.f100886f || this.f100870q != -1 || this.f100869p != null) {
            this.f100866m.m107498t();
            m107463X(state, this.f100866m);
            this.f100866m.f100886f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f100866m.f100885e) {
            m107468c0(this.f100866m, false, true);
        } else {
            m107467b0(this.f100866m, false, true);
        }
        m107465Z(itemCount);
        m107473y(recycler, state, this.f100865l);
        if (this.f100866m.f100885e) {
            i12 = this.f100865l.f100897e;
            m107467b0(this.f100866m, true, false);
            m107473y(recycler, state, this.f100865l);
            i11 = this.f100865l.f100897e;
        } else {
            i11 = this.f100865l.f100897e;
            m107468c0(this.f100866m, true, false);
            m107473y(recycler, state, this.f100865l);
            i12 = this.f100865l.f100897e;
        }
        if (getChildCount() > 0) {
            if (this.f100866m.f100885e) {
                fixLayoutStartGap(i12 + fixLayoutEndGap(i11, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i11 + fixLayoutStartGap(i12, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof SavedState) {
            this.f100869p = (SavedState) state;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f100869p != null) {
            return new SavedState(this.f100869p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.invalidateAnchor();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.mAnchorPosition = getPosition(childClosestToStart);
        savedState.mAnchorOffset = this.f100867n.getDecoratedStart(childClosestToStart) - this.f100867n.getStartAfterPadding();
        return savedState;
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int startIndex, int endIndex) {
        while (endIndex >= startIndex) {
            removeAndRecycleViewAt(endIndex, recycler);
            endIndex--;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int position) {
        this.f100870q = position;
        this.f100871r = Integer.MIN_VALUE;
        SavedState savedState = this.f100869p;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setAlignContent(int alignContent) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setAlignItems(int alignItems) {
        int i11 = this.f100857d;
        if (i11 != alignItems) {
            if (i11 == 4 || alignItems == 4) {
                removeAllViews();
                m107471w();
            }
            this.f100857d = alignItems;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexDirection(int flexDirection) {
        if (this.f100854a != flexDirection) {
            removeAllViews();
            this.f100854a = flexDirection;
            this.f100867n = null;
            this.f100868o = null;
            m107471w();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexLines(List<C26197f> flexLines) {
        this.f100861h = flexLines;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setJustifyContent(int justifyContent) {
        if (this.f100856c != justifyContent) {
            this.f100856c = justifyContent;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setMaxLine(int maxLine) {
        if (this.f100858e != maxLine) {
            this.f100858e = maxLine;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean recycleChildrenOnDetach) {
        this.f100874u = recycleChildrenOnDetach;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(position);
        startSmoothScroll(linearSmoothScroller);
    }

    /* renamed from: w */
    public final void m107471w() {
        this.f100861h.clear();
        this.f100866m.m107498t();
        this.f100866m.f100884d = 0;
    }

    /* renamed from: x */
    public final void m107472x() {
        if (this.f100867n != null) {
            return;
        }
        if (mo107417m()) {
            if (this.f100855b == 0) {
                this.f100867n = OrientationHelper.createHorizontalHelper(this);
                this.f100868o = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f100867n = OrientationHelper.createVerticalHelper(this);
                this.f100868o = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f100855b == 0) {
            this.f100867n = OrientationHelper.createVerticalHelper(this);
            this.f100868o = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f100867n = OrientationHelper.createHorizontalHelper(this);
            this.f100868o = OrientationHelper.createVerticalHelper(this);
        }
    }

    public FlexboxLayoutManager(Context context, int flexDirection, int flexWrap) {
        this.f100858e = -1;
        this.f100861h = new ArrayList();
        this.f100862i = new C26199h(this);
        this.f100866m = new C26189b();
        this.f100870q = -1;
        this.f100871r = Integer.MIN_VALUE;
        this.f100872s = Integer.MIN_VALUE;
        this.f100873t = Integer.MIN_VALUE;
        this.f100875v = new SparseArray<>();
        this.f100878y = -1;
        this.f100879z = new C26199h.b();
        setFlexDirection(flexDirection);
        setFlexWrap(flexWrap);
        setAlignItems(4);
        this.f100876w = context;
    }

    public static boolean isMeasurementUpToDate(int childSize, int spec, int dimension) {
        int mode = View.MeasureSpec.getMode(spec);
        int size = View.MeasureSpec.getSize(spec);
        if (dimension > 0 && childSize != dimension) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != childSize) {
                return false;
            }
            return true;
        }
        if (size < childSize) {
            return false;
        }
        return true;
    }

    private boolean shouldMeasureChild(View child, int widthSpec, int heightSpec, RecyclerView.LayoutParams lp2) {
        if (!child.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(child.getWidth(), widthSpec, ((ViewGroup.MarginLayoutParams) lp2).width) && isMeasurementUpToDate(child.getHeight(), heightSpec, ((ViewGroup.MarginLayoutParams) lp2).height)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m107440A(View firstView, C26197f firstVisibleLine) {
        boolean zMo107417m = mo107417m();
        int i11 = firstVisibleLine.f100932h;
        for (int i12 = 1; i12 < i11; i12++) {
            View childAt = getChildAt(i12);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (this.f100859f && !zMo107417m) {
                    if (this.f100867n.getDecoratedEnd(firstView) < this.f100867n.getDecoratedEnd(childAt)) {
                    }
                } else if (this.f100867n.getDecoratedStart(firstView) > this.f100867n.getDecoratedStart(childAt)) {
                    firstView = childAt;
                }
            }
        }
        return firstView;
    }

    /* renamed from: B */
    public final View m107441B(int itemCount) {
        View viewM107444E = m107444E(getChildCount() - 1, -1, itemCount);
        if (viewM107444E == null) {
            return null;
        }
        return m107442C(viewM107444E, this.f100861h.get(this.f100862i.f100951c[getPosition(viewM107444E)]));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View m107442C(View lastView, C26197f lastVisibleLine) {
        boolean zMo107417m = mo107417m();
        int childCount = (getChildCount() - lastVisibleLine.f100932h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (this.f100859f && !zMo107417m) {
                    if (this.f100867n.getDecoratedStart(lastView) > this.f100867n.getDecoratedStart(childAt)) {
                    }
                } else if (this.f100867n.getDecoratedEnd(lastView) < this.f100867n.getDecoratedEnd(childAt)) {
                    lastView = childAt;
                }
            }
        }
        return lastView;
    }

    /* renamed from: E */
    public final View m107444E(int start, int end, int itemCount) {
        int i11;
        int position;
        m107472x();
        ensureLayoutState();
        int startAfterPadding = this.f100867n.getStartAfterPadding();
        int endAfterPadding = this.f100867n.getEndAfterPadding();
        if (end > start) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        View view = null;
        View view2 = null;
        while (start != end) {
            View childAt = getChildAt(start);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < itemCount) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f100867n.getDecoratedStart(childAt) >= startAfterPadding && this.f100867n.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            start += i11;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    /* renamed from: F */
    public final int m107445F(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: G */
    public final int m107446G(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    /* renamed from: H */
    public final int m107447H(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: I */
    public final int m107448I(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    /* renamed from: K */
    public final int m107450K(int delta, RecyclerView.Recycler recycler, RecyclerView.State state) throws NoSuchFieldException, SecurityException {
        boolean z11;
        if (getChildCount() == 0 || delta == 0) {
            return 0;
        }
        m107472x();
        int i11 = 1;
        this.f100865l.f100902j = true;
        if (!mo107417m() && this.f100859f) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 ? delta <= 0 : delta >= 0) {
            i11 = -1;
        }
        int iAbs = Math.abs(delta);
        m107466a0(i11, iAbs);
        int iM107473y = this.f100865l.f100898f + m107473y(recycler, state, this.f100865l);
        if (iM107473y < 0) {
            return 0;
        }
        if (z11) {
            if (iAbs > iM107473y) {
                delta = (-i11) * iM107473y;
            }
        } else if (iAbs > iM107473y) {
            delta = i11 * iM107473y;
        }
        this.f100867n.offsetChildren(-delta);
        this.f100865l.f100899g = delta;
        return delta;
    }

    /* renamed from: L */
    public final int m107451L(int delta) {
        int height;
        int height2;
        if (getChildCount() != 0 && delta != 0) {
            m107472x();
            boolean zMo107417m = mo107417m();
            View view = this.f100877x;
            if (zMo107417m) {
                height = view.getWidth();
            } else {
                height = view.getHeight();
            }
            if (zMo107417m) {
                height2 = getWidth();
            } else {
                height2 = getHeight();
            }
            if (getLayoutDirection() == 1) {
                int iAbs = Math.abs(delta);
                if (delta < 0) {
                    return -Math.min((height2 + this.f100866m.f100884d) - height, iAbs);
                }
                if (this.f100866m.f100884d + delta > 0) {
                    return -this.f100866m.f100884d;
                }
            } else {
                if (delta > 0) {
                    return Math.min((height2 - this.f100866m.f100884d) - height, delta);
                }
                if (this.f100866m.f100884d + delta < 0) {
                    return -this.f100866m.f100884d;
                }
            }
            return delta;
        }
        return 0;
    }

    /* renamed from: M */
    public final boolean m107452M(View view, boolean completelyVisible) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM107446G = m107446G(view);
        int iM107448I = m107448I(view);
        int iM107447H = m107447H(view);
        int iM107445F = m107445F(view);
        if (paddingLeft <= iM107446G && width >= iM107447H) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (iM107446G < width && iM107447H < paddingLeft) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (paddingTop <= iM107448I && height >= iM107445F) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (iM107448I < height && iM107445F < paddingTop) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (completelyVisible) {
            if (z11 && z13) {
                return true;
            }
            return false;
        }
        if (z12 && z14) {
            return true;
        }
        return false;
    }

    /* renamed from: N */
    public final int m107453N(C26197f flexLine, C26190c layoutState) {
        if (mo107417m()) {
            return m107454O(flexLine, layoutState);
        }
        return m107455P(flexLine, layoutState);
    }

    /* renamed from: Q */
    public final void m107456Q(RecyclerView.Recycler recycler, C26190c layoutState) {
        if (!layoutState.f100902j) {
            return;
        }
        if (layoutState.f100901i == -1) {
            m107457R(recycler, layoutState);
        } else {
            m107458S(recycler, layoutState);
        }
    }

    /* renamed from: R */
    public final void m107457R(RecyclerView.Recycler recycler, C26190c layoutState) {
        int childCount;
        int i11;
        View childAt;
        int i12;
        if (layoutState.f100898f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(childCount - 1)) == null || (i12 = this.f100862i.f100951c[getPosition(childAt)]) == -1) {
            return;
        }
        C26197f c26197f = this.f100861h.get(i12);
        int i13 = i11;
        while (true) {
            if (i13 < 0) {
                break;
            }
            View childAt2 = getChildAt(i13);
            if (childAt2 != null) {
                if (!m107469u(childAt2, layoutState.f100898f)) {
                    break;
                }
                if (c26197f.f100939o != getPosition(childAt2)) {
                    continue;
                } else if (i12 <= 0) {
                    childCount = i13;
                    break;
                } else {
                    i12 += layoutState.f100901i;
                    c26197f = this.f100861h.get(i12);
                    childCount = i13;
                }
            }
            i13--;
        }
        recycleChildren(recycler, childCount, i11);
    }

    /* renamed from: S */
    public final void m107458S(RecyclerView.Recycler recycler, C26190c layoutState) {
        int childCount;
        View childAt;
        if (layoutState.f100898f >= 0 && (childCount = getChildCount()) != 0 && (childAt = getChildAt(0)) != null) {
            int i11 = this.f100862i.f100951c[getPosition(childAt)];
            int i12 = -1;
            if (i11 == -1) {
                return;
            }
            C26197f c26197f = this.f100861h.get(i11);
            int i13 = 0;
            while (true) {
                if (i13 >= childCount) {
                    break;
                }
                View childAt2 = getChildAt(i13);
                if (childAt2 != null) {
                    if (!m107470v(childAt2, layoutState.f100898f)) {
                        break;
                    }
                    if (c26197f.f100940p != getPosition(childAt2)) {
                        continue;
                    } else if (i11 >= this.f100861h.size() - 1) {
                        i12 = i13;
                        break;
                    } else {
                        i11 += layoutState.f100901i;
                        c26197f = this.f100861h.get(i11);
                        i12 = i13;
                    }
                }
                i13++;
            }
            recycleChildren(recycler, 0, i12);
        }
    }

    /* renamed from: T */
    public final void m107459T() {
        int widthMode;
        boolean z11;
        if (mo107417m()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        C26190c c26190c = this.f100865l;
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z11 = false;
        } else {
            z11 = true;
        }
        c26190c.f100894b = z11;
    }

    /* renamed from: U */
    public final void m107460U() {
        boolean z11;
        boolean z12;
        boolean z13;
        int layoutDirection = getLayoutDirection();
        int i11 = this.f100854a;
        boolean z14 = false;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        this.f100859f = false;
                        this.f100860g = false;
                        return;
                    }
                    if (layoutDirection == 1) {
                        z14 = true;
                    }
                    this.f100859f = z14;
                    if (this.f100855b == 2) {
                        this.f100859f = !z14;
                    }
                    this.f100860g = true;
                    return;
                }
                if (layoutDirection == 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f100859f = z13;
                if (this.f100855b == 2) {
                    this.f100859f = !z13;
                }
                this.f100860g = false;
                return;
            }
            if (layoutDirection != 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f100859f = z12;
            if (this.f100855b == 2) {
                z14 = true;
            }
            this.f100860g = z14;
            return;
        }
        if (layoutDirection == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f100859f = z11;
        if (this.f100855b == 2) {
            z14 = true;
        }
        this.f100860g = z14;
    }

    /* renamed from: V */
    public final boolean m107461V(RecyclerView.State state, C26189b anchorInfo) {
        View viewM107474z;
        int startAfterPadding;
        if (getChildCount() == 0) {
            return false;
        }
        if (anchorInfo.f100885e) {
            viewM107474z = m107441B(state.getItemCount());
        } else {
            viewM107474z = m107474z(state.getItemCount());
        }
        if (viewM107474z != null) {
            anchorInfo.m107497s(viewM107474z);
            if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
                if (this.f100867n.getDecoratedStart(viewM107474z) >= this.f100867n.getEndAfterPadding() || this.f100867n.getDecoratedEnd(viewM107474z) < this.f100867n.getStartAfterPadding()) {
                    if (anchorInfo.f100885e) {
                        startAfterPadding = this.f100867n.getEndAfterPadding();
                    } else {
                        startAfterPadding = this.f100867n.getStartAfterPadding();
                    }
                    anchorInfo.f100883c = startAfterPadding;
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* renamed from: W */
    public final boolean m107462W(RecyclerView.State state, C26189b anchorInfo, SavedState savedState) {
        int i11;
        View childAt;
        int decoratedStart;
        boolean z11 = false;
        if (!state.isPreLayout() && (i11 = this.f100870q) != -1) {
            if (i11 >= 0 && i11 < state.getItemCount()) {
                anchorInfo.f100881a = this.f100870q;
                anchorInfo.f100882b = this.f100862i.f100951c[anchorInfo.f100881a];
                SavedState savedState2 = this.f100869p;
                if (savedState2 != null && savedState2.hasValidAnchor(state.getItemCount())) {
                    anchorInfo.f100883c = this.f100867n.getStartAfterPadding() + savedState.mAnchorOffset;
                    anchorInfo.f100887g = true;
                    anchorInfo.f100882b = -1;
                    return true;
                }
                if (this.f100871r == Integer.MIN_VALUE) {
                    View viewFindViewByPosition = findViewByPosition(this.f100870q);
                    if (viewFindViewByPosition != null) {
                        if (this.f100867n.getDecoratedMeasurement(viewFindViewByPosition) > this.f100867n.getTotalSpace()) {
                            anchorInfo.m107496r();
                            return true;
                        }
                        if (this.f100867n.getDecoratedStart(viewFindViewByPosition) - this.f100867n.getStartAfterPadding() < 0) {
                            anchorInfo.f100883c = this.f100867n.getStartAfterPadding();
                            anchorInfo.f100885e = false;
                            return true;
                        }
                        if (this.f100867n.getEndAfterPadding() - this.f100867n.getDecoratedEnd(viewFindViewByPosition) < 0) {
                            anchorInfo.f100883c = this.f100867n.getEndAfterPadding();
                            anchorInfo.f100885e = true;
                            return true;
                        }
                        if (anchorInfo.f100885e) {
                            decoratedStart = this.f100867n.getDecoratedEnd(viewFindViewByPosition) + this.f100867n.getTotalSpaceChange();
                        } else {
                            decoratedStart = this.f100867n.getDecoratedStart(viewFindViewByPosition);
                        }
                        anchorInfo.f100883c = decoratedStart;
                    } else {
                        if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                            if (this.f100870q < getPosition(childAt)) {
                                z11 = true;
                            }
                            anchorInfo.f100885e = z11;
                        }
                        anchorInfo.m107496r();
                    }
                    return true;
                }
                if (mo107417m() || !this.f100859f) {
                    anchorInfo.f100883c = this.f100867n.getStartAfterPadding() + this.f100871r;
                } else {
                    anchorInfo.f100883c = this.f100871r - this.f100867n.getEndPadding();
                }
                return true;
            }
            this.f100870q = -1;
            this.f100871r = Integer.MIN_VALUE;
        }
        return false;
    }

    /* renamed from: Y */
    public final void m107464Y(int positionStart) {
        if (positionStart < findLastVisibleItemPosition()) {
            int childCount = getChildCount();
            this.f100862i.m107582t(childCount);
            this.f100862i.m107583u(childCount);
            this.f100862i.m107581s(childCount);
            if (positionStart < this.f100862i.f100951c.length) {
                this.f100878y = positionStart;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart == null) {
                    return;
                }
                this.f100870q = getPosition(childClosestToStart);
                if (!mo107417m() && this.f100859f) {
                    this.f100871r = this.f100867n.getDecoratedEnd(childClosestToStart) + this.f100867n.getEndPadding();
                } else {
                    this.f100871r = this.f100867n.getDecoratedStart(childClosestToStart) - this.f100867n.getStartAfterPadding();
                }
            }
        }
    }

    /* renamed from: Z */
    public final void m107465Z(int childCount) throws NoSuchFieldException, SecurityException {
        int i11;
        int iMin;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z11 = false;
        if (mo107417m()) {
            int i13 = this.f100872s;
            if (i13 != Integer.MIN_VALUE && i13 != width) {
                z11 = true;
            }
            i11 = this.f100865l.f100894b ? this.f100876w.getResources().getDisplayMetrics().heightPixels : this.f100865l.f100893a;
        } else {
            int i14 = this.f100873t;
            if (i14 != Integer.MIN_VALUE && i14 != height) {
                z11 = true;
            }
            if (!this.f100865l.f100894b) {
                i11 = this.f100865l.f100893a;
            } else {
                i11 = this.f100876w.getResources().getDisplayMetrics().widthPixels;
            }
        }
        int i15 = i11;
        this.f100872s = width;
        this.f100873t = height;
        int i16 = this.f100878y;
        if (i16 == -1 && (this.f100870q != -1 || z11)) {
            if (this.f100866m.f100885e) {
                return;
            }
            this.f100861h.clear();
            this.f100879z.m107589a();
            if (mo107417m()) {
                this.f100862i.m107567e(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f100866m.f100881a, this.f100861h);
            } else {
                this.f100862i.m107570h(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.f100866m.f100881a, this.f100861h);
            }
            this.f100861h = this.f100879z.f100954a;
            this.f100862i.m107578p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f100862i.m107560X();
            C26189b c26189b = this.f100866m;
            c26189b.f100882b = this.f100862i.f100951c[c26189b.f100881a];
            this.f100865l.f100895c = this.f100866m.f100882b;
            return;
        }
        if (i16 == -1) {
            iMin = this.f100866m.f100881a;
        } else {
            iMin = Math.min(i16, this.f100866m.f100881a);
        }
        int i17 = iMin;
        this.f100879z.m107589a();
        if (mo107417m()) {
            if (this.f100861h.size() > 0) {
                this.f100862i.m107572j(this.f100861h, i17);
                this.f100862i.m107564b(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i15, i17, this.f100866m.f100881a, this.f100861h);
                i12 = i17;
            } else {
                i12 = i17;
                this.f100862i.m107581s(childCount);
                this.f100862i.m107566d(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f100861h);
            }
        } else {
            i12 = i17;
            if (this.f100861h.size() > 0) {
                this.f100862i.m107572j(this.f100861h, i12);
                i17 = i12;
                this.f100862i.m107564b(this.f100879z, iMakeMeasureSpec2, iMakeMeasureSpec, i15, i17, this.f100866m.f100881a, this.f100861h);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i12 = i17;
            } else {
                this.f100862i.m107581s(childCount);
                this.f100862i.m107569g(this.f100879z, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.f100861h);
            }
        }
        this.f100861h = this.f100879z.f100954a;
        this.f100862i.m107579q(iMakeMeasureSpec, iMakeMeasureSpec2, i12);
        this.f100862i.m107561Y(i12);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: c */
    public int mo107407c(int heightSpec, int padding, int childDimension) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), padding, childDimension, canScrollVertically());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        m107472x();
        View viewM107474z = m107474z(itemCount);
        View viewM107441B = m107441B(itemCount);
        if (state.getItemCount() == 0 || viewM107474z == null || viewM107441B == null) {
            return 0;
        }
        return Math.min(this.f100867n.getTotalSpace(), this.f100867n.getDecoratedEnd(viewM107441B) - this.f100867n.getDecoratedStart(viewM107474z));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM107474z = m107474z(itemCount);
        View viewM107441B = m107441B(itemCount);
        if (state.getItemCount() != 0 && viewM107474z != null && viewM107441B != null) {
            int position = getPosition(viewM107474z);
            int position2 = getPosition(viewM107441B);
            int iAbs = Math.abs(this.f100867n.getDecoratedEnd(viewM107441B) - this.f100867n.getDecoratedStart(viewM107474z));
            int i11 = this.f100862i.f100951c[position];
            if (i11 != 0 && i11 != -1) {
                return Math.round((i11 * (iAbs / ((r4[position2] - i11) + 1))) + (this.f100867n.getStartAfterPadding() - this.f100867n.getDecoratedStart(viewM107474z)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM107474z = m107474z(itemCount);
        View viewM107441B = m107441B(itemCount);
        if (state.getItemCount() == 0 || viewM107474z == null || viewM107441B == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f100867n.getDecoratedEnd(viewM107441B) - this.f100867n.getDecoratedStart(viewM107474z)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int targetPosition) {
        View childAt;
        int i11;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        if (targetPosition < getPosition(childAt)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        if (mo107417m()) {
            return new PointF(0.0f, i11);
        }
        return new PointF(i11, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: d */
    public int mo107408d(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo107417m()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: f */
    public View mo107410f(int index) {
        return mo107406b(index);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewM107443D = m107443D(0, getChildCount(), true);
        if (viewM107443D == null) {
            return -1;
        }
        return getPosition(viewM107443D);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewM107443D = m107443D(getChildCount() - 1, -1, true);
        if (viewM107443D == null) {
            return -1;
        }
        return getPosition(viewM107443D);
    }

    public int findLastVisibleItemPosition() {
        View viewM107443D = m107443D(getChildCount() - 1, -1, false);
        if (viewM107443D == null) {
            return -1;
        }
        return getPosition(viewM107443D);
    }

    public final int fixLayoutEndGap(int endOffset, RecyclerView.Recycler recycler, RecyclerView.State state, boolean canOffsetChildren) throws NoSuchFieldException, SecurityException {
        int iM107450K;
        int endAfterPadding;
        if (!mo107417m() && this.f100859f) {
            int startAfterPadding = endOffset - this.f100867n.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iM107450K = m107450K(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f100867n.getEndAfterPadding() - endOffset;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iM107450K = -m107450K(-endAfterPadding2, recycler, state);
        }
        int i11 = endOffset + iM107450K;
        if (canOffsetChildren && (endAfterPadding = this.f100867n.getEndAfterPadding() - i11) > 0) {
            this.f100867n.offsetChildren(endAfterPadding);
            return endAfterPadding + iM107450K;
        }
        return iM107450K;
    }

    public final int fixLayoutStartGap(int startOffset, RecyclerView.Recycler recycler, RecyclerView.State state, boolean canOffsetChildren) throws NoSuchFieldException, SecurityException {
        int iM107450K;
        int startAfterPadding;
        if (!mo107417m() && this.f100859f) {
            int endAfterPadding = this.f100867n.getEndAfterPadding() - startOffset;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iM107450K = m107450K(-endAfterPadding, recycler, state);
        } else {
            int startAfterPadding2 = startOffset - this.f100867n.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iM107450K = -m107450K(startAfterPadding2, recycler, state);
        }
        int i11 = startOffset + iM107450K;
        if (canOffsetChildren && (startAfterPadding = i11 - this.f100867n.getStartAfterPadding()) > 0) {
            this.f100867n.offsetChildren(-startAfterPadding);
            return iM107450K - startAfterPadding;
        }
        return iM107450K;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: g */
    public int mo107411g(View view, int index, int indexInFlexLine) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo107417m()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: h */
    public int mo107412h(int widthSpec, int padding, int childDimension) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), padding, childDimension, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter oldAdapter, RecyclerView.Adapter newAdapter) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f100877x = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(view, recycler);
        if (this.f100874u) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(@NonNull RecyclerView recyclerView, int positionStart, int itemCount) {
        super.onItemsAdded(recyclerView, positionStart, itemCount);
        m107464Y(positionStart);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(@NonNull RecyclerView recyclerView, int from, int to2, int itemCount) {
        super.onItemsMoved(recyclerView, from, to2, itemCount);
        m107464Y(Math.min(from, to2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(@NonNull RecyclerView recyclerView, int positionStart, int itemCount) {
        super.onItemsRemoved(recyclerView, positionStart, itemCount);
        m107464Y(positionStart);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int positionStart, int itemCount) {
        super.onItemsUpdated(recyclerView, positionStart, itemCount);
        m107464Y(positionStart);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f100869p = null;
        this.f100870q = -1;
        this.f100871r = Integer.MIN_VALUE;
        this.f100878y = -1;
        this.f100866m.m107498t();
        this.f100875v.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx2, RecyclerView.Recycler recycler, RecyclerView.State state) throws NoSuchFieldException, SecurityException {
        if (mo107417m() && this.f100855b != 0) {
            int iM107451L = m107451L(dx2);
            C26189b.m107490l(this.f100866m, iM107451L);
            this.f100868o.offsetChildren(-iM107451L);
            return iM107451L;
        }
        int iM107450K = m107450K(dx2, recycler, state);
        this.f100875v.clear();
        return iM107450K;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy2, RecyclerView.Recycler recycler, RecyclerView.State state) throws NoSuchFieldException, SecurityException {
        if (!mo107417m() && (this.f100855b != 0 || mo107417m())) {
            int iM107451L = m107451L(dy2);
            C26189b.m107490l(this.f100866m, iM107451L);
            this.f100868o.offsetChildren(-iM107451L);
            return iM107451L;
        }
        int iM107450K = m107450K(dy2, recycler, state);
        this.f100875v.clear();
        return iM107450K;
    }

    /* renamed from: u */
    public final boolean m107469u(View view, int scrollingOffset) {
        if (!mo107417m() && this.f100859f) {
            if (this.f100867n.getDecoratedEnd(view) > scrollingOffset) {
                return false;
            }
            return true;
        }
        if (this.f100867n.getDecoratedStart(view) < this.f100867n.getEnd() - scrollingOffset) {
            return false;
        }
        return true;
    }

    /* renamed from: v */
    public final boolean m107470v(View view, int scrollingOffset) {
        if (!mo107417m() && this.f100859f) {
            if (this.f100867n.getEnd() - this.f100867n.getDecoratedStart(view) > scrollingOffset) {
                return false;
            }
            return true;
        }
        if (this.f100867n.getDecoratedEnd(view) > scrollingOffset) {
            return false;
        }
        return true;
    }

    /* renamed from: y */
    public final int m107473y(RecyclerView.Recycler recycler, RecyclerView.State state, C26190c layoutState) {
        if (layoutState.f100898f != Integer.MIN_VALUE) {
            if (layoutState.f100893a < 0) {
                C26190c.m107518q(layoutState, layoutState.f100893a);
            }
            m107456Q(recycler, layoutState);
        }
        int i11 = layoutState.f100893a;
        int iM107529a = layoutState.f100893a;
        boolean zMo107417m = mo107417m();
        int iM107453N = 0;
        while (true) {
            if ((iM107529a <= 0 && !this.f100865l.f100894b) || !layoutState.m107528D(state, this.f100861h)) {
                break;
            }
            C26197f c26197f = this.f100861h.get(layoutState.f100895c);
            layoutState.f100896d = c26197f.f100939o;
            iM107453N += m107453N(c26197f, layoutState);
            if (!zMo107417m && this.f100859f) {
                C26190c.m107505d(layoutState, c26197f.m107529a() * layoutState.f100901i);
            } else {
                C26190c.m107504c(layoutState, c26197f.m107529a() * layoutState.f100901i);
            }
            iM107529a -= c26197f.m107529a();
        }
        C26190c.m107510i(layoutState, iM107453N);
        if (layoutState.f100898f != Integer.MIN_VALUE) {
            C26190c.m107518q(layoutState, iM107453N);
            if (layoutState.f100893a < 0) {
                C26190c.m107518q(layoutState, layoutState.f100893a);
            }
            m107456Q(recycler, layoutState);
        }
        return i11 - layoutState.f100893a;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        this.f100858e = -1;
        this.f100861h = new ArrayList();
        this.f100862i = new C26199h(this);
        this.f100866m = new C26189b();
        this.f100870q = -1;
        this.f100871r = Integer.MIN_VALUE;
        this.f100872s = Integer.MIN_VALUE;
        this.f100873t = Integer.MIN_VALUE;
        this.f100875v = new SparseArray<>();
        this.f100878y = -1;
        this.f100879z = new C26199h.b();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attrs, defStyleAttr, defStyleRes);
        int i11 = properties.orientation;
        if (i11 != 0) {
            if (i11 == 1) {
                if (properties.reverseLayout) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        setFlexWrap(1);
        setAlignItems(4);
        this.f100876w = context;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: j */
    public void mo107414j(C26197f flexLine) {
    }
}
