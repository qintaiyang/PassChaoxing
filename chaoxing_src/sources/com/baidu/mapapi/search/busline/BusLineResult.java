package com.baidu.mapapi.search.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BusLineResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BusLineResult> CREATOR = new C4894a();

    /* renamed from: a */
    private String f13409a;

    /* renamed from: b */
    private String f13410b;

    /* renamed from: c */
    private boolean f13411c;

    /* renamed from: d */
    private Date f13412d;

    /* renamed from: e */
    private Date f13413e;

    /* renamed from: f */
    private String f13414f;

    /* renamed from: g */
    private List<BusStation> f13415g;

    /* renamed from: h */
    private List<BusStep> f13416h;

    /* renamed from: i */
    private float f13417i;

    /* renamed from: j */
    private float f13418j;

    /* renamed from: k */
    private String f13419k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BusStation extends RouteNode {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BusStep extends RouteStep {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.busline.BusLineResult$a */
    public static class C4894a implements Parcelable.Creator<BusLineResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusLineResult[] newArray(int i11) {
            return new BusLineResult[i11];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusLineResult createFromParcel(Parcel parcel) {
            return new BusLineResult(parcel);
        }
    }

    public BusLineResult() {
        this.f13409a = null;
        this.f13410b = null;
        this.f13415g = null;
        this.f13416h = null;
        this.f13419k = null;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getBasePrice() {
        return this.f13417i;
    }

    public String getBusCompany() {
        return this.f13409a;
    }

    public String getBusLineName() {
        return this.f13410b;
    }

    public Date getEndTime() {
        return this.f13413e;
    }

    public String getLineDirection() {
        return this.f13419k;
    }

    public float getMaxPrice() {
        return this.f13418j;
    }

    public Date getStartTime() {
        return this.f13412d;
    }

    public List<BusStation> getStations() {
        return this.f13415g;
    }

    public List<BusStep> getSteps() {
        return this.f13416h;
    }

    public String getUid() {
        return this.f13414f;
    }

    public boolean isMonthTicket() {
        return this.f13411c;
    }

    public void setBasePrice(float f11) {
        this.f13417i = f11;
    }

    public void setBusLineName(String str) {
        this.f13410b = str;
    }

    public void setEndTime(Date date) {
        this.f13413e = date;
    }

    public void setLineDirection(String str) {
        this.f13419k = str;
    }

    public void setMaxPrice(float f11) {
        this.f13418j = f11;
    }

    public void setMonthTicket(boolean z11) {
        this.f13411c = z11;
    }

    public void setStartTime(Date date) {
        this.f13412d = date;
    }

    public void setStations(List<BusStation> list) {
        this.f13415g = list;
    }

    public void setSteps(List<BusStep> list) {
        this.f13416h = list;
    }

    public void setUid(String str) {
        this.f13414f = str;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13409a);
        parcel.writeString(this.f13410b);
        parcel.writeValue(Boolean.valueOf(this.f13411c));
        parcel.writeValue(this.f13412d);
        parcel.writeValue(this.f13413e);
        parcel.writeString(this.f13414f);
        parcel.writeList(this.f13415g);
        parcel.writeList(this.f13416h);
    }

    public BusLineResult(Parcel parcel) {
        this.f13409a = null;
        this.f13410b = null;
        this.f13415g = null;
        this.f13416h = null;
        this.f13419k = null;
        this.f13409a = parcel.readString();
        this.f13410b = parcel.readString();
        this.f13411c = ((Boolean) parcel.readValue(Boolean.class.getClassLoader())).booleanValue();
        this.f13412d = (Date) parcel.readValue(Date.class.getClassLoader());
        this.f13413e = (Date) parcel.readValue(Date.class.getClassLoader());
        this.f13414f = parcel.readString();
        this.f13415g = parcel.readArrayList(BusStation.class.getClassLoader());
        this.f13416h = parcel.readArrayList(RouteStep.class.getClassLoader());
    }
}
