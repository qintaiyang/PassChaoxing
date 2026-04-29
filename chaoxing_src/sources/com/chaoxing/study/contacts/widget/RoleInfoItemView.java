package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.p267ui.StructureRoleInfoAdapter;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RoleInfoItemView extends LinearLayout {

    /* renamed from: a */
    public Context f93328a;

    /* renamed from: b */
    public TextView f93329b;

    /* renamed from: c */
    public CheckBox f93330c;

    /* renamed from: d */
    public TextView f93331d;

    /* renamed from: e */
    public ImageView f93332e;

    /* renamed from: f */
    public int f93333f;

    /* renamed from: g */
    public boolean f93334g;

    /* renamed from: h */
    public int f93335h;

    /* renamed from: i */
    public Parcelable f93336i;

    /* renamed from: j */
    public boolean f93337j;

    public RoleInfoItemView(Context context) {
        super(context);
        this.f93334g = false;
        this.f93337j = true;
        this.f93328a = context;
    }

    /* renamed from: a */
    public void m100298a(boolean isItemSelected) {
        if (isItemSelected) {
            this.f93330c.setChecked(false);
            this.f93330c.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            this.f93330c.setChecked(true);
            this.f93330c.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
    }

    /* renamed from: b */
    public boolean m100299b() {
        return this.f93337j;
    }

    /* renamed from: c */
    public boolean m100300c() {
        return this.f93330c.isChecked();
    }

    /* renamed from: d */
    public void m100301d(boolean select) {
        this.f93330c.setChecked(select);
    }

    /* renamed from: e */
    public void m100302e() {
        if (this.f93335h == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_GROUP.ordinal() || this.f93335h == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_INFO.ordinal()) {
            this.f93330c.setVisibility(this.f93333f != 1 ? 8 : 0);
        } else if (this.f93335h == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_INFO_PERSON.ordinal()) {
            this.f93330c.setVisibility(this.f93334g ? 0 : 8);
            this.f93331d.setVisibility(8);
        }
    }

    public int getItemType() {
        return this.f93335h;
    }

    public Parcelable getObj() {
        return this.f93336i;
    }

    public void setChoosePerson(boolean choosePerson) {
        this.f93334g = choosePerson;
    }

    public void setChooseRoleGroup(int chooseRoleGroup) {
        this.f93333f = chooseRoleGroup;
    }

    public void setData(Parcelable obj) {
        this.f93336i = obj;
        if (obj instanceof RoleGroupInfo) {
            setRoleGroupData((RoleGroupInfo) obj);
        } else if (obj instanceof ContactRoleInfo) {
            setRoleInfoData((ContactRoleInfo) obj);
        } else if (obj instanceof ContactPersonInfo) {
            setRolePersonInfoData((ContactPersonInfo) obj);
        }
    }

    public void setEnableClick(boolean enableClick) {
        this.f93337j = enableClick;
    }

    public void setItemType(int itemType) {
        this.f93335h = itemType;
    }

    public void setRoleGroupData(RoleGroupInfo roleGroupInfo) {
        this.f93329b.setText(roleGroupInfo.getGroupName());
    }

    public void setRoleInfoData(ContactRoleInfo contactRoleInfo) {
        this.f93329b.setText(contactRoleInfo.getRoleName());
    }

    public void setRolePersonInfoData(ContactPersonInfo contactRolePersonInfo) {
        this.f93329b.setText(contactRolePersonInfo.getName());
        if (this.f93334g) {
            this.f93332e.setVisibility(0);
            C26119y.m106942q(this.f93328a, contactRolePersonInfo.getPic(), this.f93332e, C25727R.drawable.icon_user_head_portrait);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93329b = (TextView) findViewById(C24133R.id.tv_name);
        CheckBox checkBox = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93330c = checkBox;
        checkBox.setClickable(true);
        this.f93331d = (TextView) findViewById(C24133R.id.tvCount);
        this.f93332e = (ImageView) findViewById(C24133R.id.ivPhoto);
    }

    public RoleInfoItemView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f93334g = false;
        this.f93337j = true;
        this.f93328a = context;
    }
}
