package a;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.omarea.common.ui.AdapterLinearLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class rz0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f531a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rz0(int i, Object obj) {
        this.f531a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i = this.f531a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                uz0 uz0Var = (uz0) obj;
                if (uz0Var.B.isShowing()) {
                    uz0Var.f();
                    break;
                }
                break;
            case 1:
                i10 i10Var = (i10) obj;
                i10Var.c = true;
                i10Var.notifyDataSetChanged();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((ViewPager) obj).e();
                break;
            case 3:
                ((TabLayout) obj).g();
                break;
            default:
                int i2 = AdapterLinearLayout.e;
                ((AdapterLinearLayout) obj).a();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i = this.f531a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((uz0) obj).dismiss();
                break;
            case 1:
                i10 i10Var = (i10) obj;
                i10Var.c = false;
                i10Var.notifyDataSetInvalidated();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((ViewPager) obj).e();
                break;
            case 3:
                ((TabLayout) obj).g();
                break;
            default:
                int i2 = AdapterLinearLayout.e;
                ((AdapterLinearLayout) obj).a();
                break;
        }
    }
}
