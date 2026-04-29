package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.geofence.model.DPoint;
import com.baidu.geofence.model.DistrictItem;
import com.baidu.location.BDLocation;
import java.util.ArrayList;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS = 7;
    public static final String BUNDLE_KEY_CUSTOMID = "2";
    public static final String BUNDLE_KEY_FENCE = "5";
    public static final String BUNDLE_KEY_FENCEID = "1";
    public static final String BUNDLE_KEY_FENCESTATUS = "3";
    public static final String BUNDLE_KEY_LOCERRORCODE = "4";
    public static final Parcelable.Creator<GeoFence> CREATOR = new Parcelable.Creator<GeoFence>() { // from class: com.baidu.geofence.GeoFence.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoFence createFromParcel(Parcel parcel) {
            return new GeoFence(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoFence[] newArray(int i11) {
            return new GeoFence[i11];
        }
    };
    public static final int ERROR_CODE_EXISTS = 14;
    public static final int ERROR_CODE_FAILURE_AUTH = 11;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 9;
    public static final int ERROR_CODE_FAILURE_PARSER = 10;
    public static final int ERROR_CODE_INVALID_PARAMETER = 8;
    public static final int ERROR_CODE_UNKNOWN = 12;
    public static final int ERROR_NO_VALIDFENCE = 13;
    public static final int INIT_STATUS_IN = 24;
    public static final int INIT_STATUS_OUT = 25;
    public static final int STATUS_IN = 15;
    public static final int STATUS_LOCFAIL = 18;
    public static final int STATUS_OUT = 16;
    public static final int STATUS_STAYED = 17;
    public static final int STATUS_UNKNOWN = 19;
    public static final int TYPE_BDMAPPOI = 22;
    public static final int TYPE_DISTRICT = 23;
    public static final int TYPE_POLYGON = 21;
    public static final int TYPE_ROUND = 20;

    /* renamed from: a */
    private String f10185a;

    /* renamed from: b */
    private String f10186b;

    /* renamed from: c */
    private int f10187c;

    /* renamed from: d */
    private DistrictItem f10188d;

    /* renamed from: e */
    private PoiItem f10189e;

    /* renamed from: f */
    private int f10190f;

    /* renamed from: g */
    private boolean f10191g;

    /* renamed from: h */
    private DPoint f10192h;

    /* renamed from: i */
    private boolean f10193i;

    /* renamed from: j */
    private BDLocation f10194j;

    /* renamed from: k */
    private String f10195k;

    /* renamed from: l */
    private float f10196l;

    /* renamed from: m */
    private String f10197m;

    /* renamed from: n */
    private String f10198n;

    /* renamed from: o */
    private long f10199o;

    /* renamed from: p */
    private long f10200p;

    /* renamed from: q */
    private boolean f10201q;

    /* renamed from: r */
    private boolean f10202r;

    /* renamed from: s */
    private boolean f10203s;

    /* renamed from: t */
    private ArrayList<DPoint> f10204t;

    /* renamed from: u */
    private int f10205u;

    /* renamed from: v */
    private int f10206v;

    /* renamed from: w */
    private int f10207w;

    /* renamed from: x */
    private int f10208x;

    public GeoFence() {
        this.f10190f = 19;
        this.f10191g = false;
        this.f10193i = true;
        this.f10201q = false;
        this.f10202r = false;
        this.f10203s = false;
        this.f10204t = null;
        this.f10205u = 1;
        this.f10206v = 1;
        this.f10207w = 1;
        this.f10208x = 600;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private GeoFence(Parcel parcel) {
        this.f10190f = 19;
        this.f10191g = false;
        this.f10193i = true;
        this.f10201q = false;
        this.f10202r = false;
        this.f10203s = false;
        this.f10204t = null;
        this.f10205u = 1;
        this.f10206v = 1;
        this.f10207w = 1;
        this.f10208x = 600;
        this.f10185a = parcel.readString();
        this.f10186b = parcel.readString();
        this.f10197m = parcel.readString();
        this.f10187c = parcel.readInt();
        this.f10190f = parcel.readInt();
        this.f10195k = parcel.readString();
        this.f10196l = parcel.readFloat();
        this.f10198n = parcel.readString();
        this.f10199o = parcel.readLong();
        this.f10200p = parcel.readLong();
        ArrayList<DPoint> arrayList = new ArrayList<>();
        try {
            parcel.readList(arrayList, DPoint.class.getClassLoader());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.f10204t = null;
        } else {
            this.f10204t = arrayList;
        }
        try {
            this.f10194j = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e12) {
            this.f10194j = null;
            e12.printStackTrace();
        }
        try {
            this.f10192h = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        } catch (Exception e13) {
            this.f10192h = null;
            e13.printStackTrace();
        }
        try {
            this.f10189e = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        } catch (Exception e14) {
            this.f10189e = null;
            e14.printStackTrace();
        }
        try {
            this.f10188d = (DistrictItem) parcel.readParcelable(DistrictItem.class.getClassLoader());
        } catch (Exception e15) {
            this.f10188d = null;
            e15.printStackTrace();
        }
        this.f10205u = parcel.readInt();
        this.f10206v = parcel.readInt();
        this.f10207w = parcel.readInt();
        boolean[] zArr = new boolean[5];
        try {
            parcel.readBooleanArray(zArr);
            this.f10193i = zArr[0];
            this.f10191g = zArr[1];
            this.f10201q = zArr[2];
            this.f10202r = zArr[3];
            this.f10203s = zArr[4];
        } catch (Exception unused) {
        }
    }

    public String getActivatesAction() {
        return this.f10195k;
    }

    public DPoint getCenter() {
        return this.f10192h;
    }

    public BDLocation getCurrentLocation() {
        return this.f10194j;
    }

    public String getCustomId() {
        return this.f10186b;
    }

    public long getEndTimeMillis() {
        return this.f10200p;
    }

    public String getFenceId() {
        return this.f10185a;
    }

    public int getInTriggerCount() {
        return this.f10205u;
    }

    public String getKeyWord() {
        return this.f10197m;
    }

    public int getOutTriggerCount() {
        return this.f10206v;
    }

    public PoiItem getPoiItem() {
        if (this.f10187c == 22) {
            return this.f10189e;
        }
        return null;
    }

    public ArrayList<DPoint> getPoints() {
        return this.f10204t;
    }

    public float getRadius() {
        return this.f10196l;
    }

    public String getRegion() {
        return this.f10198n;
    }

    public long getStartTimeMillis() {
        return this.f10199o;
    }

    public int getStatus() {
        return this.f10190f;
    }

    public int getStayTime() {
        return this.f10208x;
    }

    public int getStayTriggerCount() {
        return this.f10207w;
    }

    public int getType() {
        return this.f10187c;
    }

    public boolean isAble() {
        return this.f10193i;
    }

    public boolean isIn() {
        return this.f10201q;
    }

    public boolean isOneSecond() {
        return this.f10203s;
    }

    public boolean isOut() {
        return this.f10202r;
    }

    public boolean isSend() {
        return this.f10191g;
    }

    public void setAble(boolean z11) {
        this.f10193i = z11;
    }

    public void setActivatesAction(String str) {
        this.f10195k = str;
    }

    public void setCenter(DPoint dPoint) {
        this.f10192h = dPoint;
    }

    public void setCurrentLoc(BDLocation bDLocation) {
        this.f10194j = bDLocation;
    }

    public void setCustomId(String str) {
        this.f10186b = str;
    }

    public void setEndTimeMillis(long j11) {
        this.f10200p = j11;
    }

    public void setFenceId(String str) {
        this.f10185a = str;
    }

    public void setFenceType(int i11) {
        this.f10187c = i11;
    }

    public void setIn(boolean z11) {
        this.f10201q = z11;
    }

    public void setInTriggerCount(int i11) {
        this.f10205u = i11;
    }

    public void setKeyWord(String str) {
        this.f10197m = str;
    }

    public void setOneSecond(boolean z11) {
        this.f10203s = z11;
    }

    public void setOut(boolean z11) {
        this.f10202r = z11;
    }

    public void setOutTriggerCount(int i11) {
        this.f10206v = i11;
    }

    public void setPoiItem(PoiItem poiItem) {
        this.f10189e = poiItem;
    }

    public void setPoints(ArrayList<DPoint> arrayList) {
        this.f10204t = arrayList;
    }

    public void setRadius(float f11) {
        this.f10196l = f11;
    }

    public void setRegion(String str) {
        this.f10198n = str;
    }

    public void setSend(boolean z11) {
        this.f10191g = z11;
    }

    public void setStartTimeMillis(long j11) {
        this.f10199o = j11;
    }

    public void setStatus(int i11) {
        this.f10190f = i11;
    }

    public void setStayTime(int i11) {
        this.f10208x = i11;
    }

    public void setStayTriggerCount(int i11) {
        this.f10207w = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f10185a);
        parcel.writeString(this.f10186b);
        parcel.writeString(this.f10197m);
        parcel.writeInt(this.f10187c);
        parcel.writeInt(this.f10190f);
        parcel.writeString(this.f10195k);
        parcel.writeFloat(this.f10196l);
        parcel.writeString(this.f10198n);
        parcel.writeLong(this.f10199o);
        parcel.writeLong(this.f10200p);
        parcel.writeList(this.f10204t);
        parcel.writeParcelable(this.f10194j, i11);
        parcel.writeParcelable(this.f10192h, i11);
        parcel.writeParcelable(this.f10189e, i11);
        parcel.writeParcelable(this.f10188d, i11);
        parcel.writeInt(this.f10205u);
        parcel.writeInt(this.f10206v);
        parcel.writeInt(this.f10207w);
        parcel.writeBooleanArray(new boolean[]{this.f10193i, this.f10191g, this.f10201q, this.f10202r, this.f10203s});
    }
}
