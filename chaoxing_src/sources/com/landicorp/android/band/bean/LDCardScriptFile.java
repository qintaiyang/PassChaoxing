package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCardScriptFile implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDCardScriptFile> CREATOR = new Parcelable.Creator<LDCardScriptFile>() { // from class: com.landicorp.android.band.bean.LDCardScriptFile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCardScriptFile createFromParcel(Parcel parcel) {
            return new LDCardScriptFile(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCardScriptFile[] newArray(int i11) {
            return new LDCardScriptFile[i11];
        }
    };
    private final String TAG = getClass().getSimpleName();
    private List<LDCardScriptFileEntry> mFileEntrys;
    private String mMainName;
    private byte[] mMainStartContent;

    public LDCardScriptFile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return null;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        try {
            this.mMainStartContent = bArr;
            this.mFileEntrys = new ArrayList();
            String str = new String(bArr, "GBK");
            Matcher matcher = Pattern.compile("(?<=(MAIN_START\\()).*?(?=\\))", 32).matcher(str);
            if (matcher.find()) {
                this.mMainName = matcher.group();
            }
            Matcher matcher2 = Pattern.compile("(AID_START).*?(?=(AID_END))", 32).matcher(str);
            while (matcher2.find()) {
                String strGroup = matcher2.group();
                Matcher matcher3 = Pattern.compile("AID_START\\(.*?\\)", 32).matcher(strGroup);
                String strGroup2 = matcher3.find() ? matcher3.group() : null;
                String strSubstring = strGroup.substring(strGroup2.length(), strGroup.length() - 1);
                Matcher matcher4 = Pattern.compile("(?<=(AID_START\\()).*?(?=\\))", 32).matcher(strGroup2);
                String strGroup3 = matcher4.find() ? matcher4.group() : null;
                LDCardScriptFileEntry lDCardScriptFileEntry = new LDCardScriptFileEntry();
                lDCardScriptFileEntry.setAidStartContent(strGroup3.getBytes("GBK"));
                lDCardScriptFileEntry.setAidScriptContent(strSubstring.getBytes("GBK"));
                this.mFileEntrys.add(lDCardScriptFileEntry);
            }
        } catch (IOException unused) {
            this.mMainName = null;
            this.mMainStartContent = null;
            this.mFileEntrys = null;
        }
    }

    public List<LDCardScriptFileEntry> getFileEntrys() {
        return this.mFileEntrys;
    }

    public String getMainName() {
        return this.mMainName;
    }

    public byte[] getMainStartContent() {
        return this.mMainStartContent;
    }

    public void setFileEntrys(List<LDCardScriptFileEntry> list) {
        this.mFileEntrys = list;
    }

    public void setMainStartContent(byte[] bArr) {
        this.mMainStartContent = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mMainName);
        parcel.writeByteArray(this.mMainStartContent);
        parcel.writeTypedList(this.mFileEntrys);
    }

    public LDCardScriptFile(Parcel parcel) {
        this.mMainName = parcel.readString();
        this.mMainStartContent = parcel.createByteArray();
        this.mFileEntrys = parcel.createTypedArrayList(LDCardScriptFileEntry.CREATOR);
    }
}
