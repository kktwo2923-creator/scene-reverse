package a;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class r11 extends w {
    public final /* synthetic */ int d;
    public final /* synthetic */ v11 e;

    public /* synthetic */ r11(v11 v11Var, int i) {
        this.d = i;
        this.e = v11Var;
    }

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        int i = this.d;
        View.AccessibilityDelegate accessibilityDelegate = this.f668a;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                i0Var.h(false);
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                v11 v11Var = this.e;
                accessibilityNodeInfo.setHintText(v11Var.h0.getVisibility() == 0 ? v11Var.m(R.string.mtrl_picker_toggle_to_year_selection) : v11Var.m(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }
}
