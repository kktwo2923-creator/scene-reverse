package a;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class tu1 extends w {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tu1(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r3.c() > 1) goto L14;
     */
    @Override // a.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        ViewPager viewPager;
        t61 t61Var;
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                t61 t61Var2 = ((ViewPager) obj).g;
                if (t61Var2 != null) {
                    z = true;
                    break;
                }
                z = false;
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (t61Var = (viewPager = (ViewPager) obj).g) != null) {
                    accessibilityEvent.setItemCount(t61Var.c());
                    accessibilityEvent.setFromIndex(viewPager.h);
                    accessibilityEvent.setToIndex(viewPager.h);
                    break;
                }
                break;
            case 1:
            default:
                super.c(view, accessibilityEvent);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).isChecked());
                break;
        }
    }

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        int i;
        boolean z = false;
        z = false;
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        int i2 = this.d;
        Object obj = this.e;
        View.AccessibilityDelegate accessibilityDelegate = this.f668a;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                i0Var.g(ViewPager.class.getName());
                t61 t61Var = ((ViewPager) obj).g;
                if (t61Var != null && t61Var.c() > 1) {
                    z = true;
                }
                i0Var.h(z);
                ViewPager viewPager = (ViewPager) obj;
                if (viewPager.canScrollHorizontally(1)) {
                    i0Var.a(4096);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    i0Var.a(8192);
                    break;
                }
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i3 = MaterialButtonToggleGroup.m;
                materialButtonToggleGroup.getClass();
                if (view instanceof MaterialButton) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < materialButtonToggleGroup.getChildCount(); i5++) {
                        if (materialButtonToggleGroup.getChildAt(i5) == view) {
                            i = i4;
                            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
                            break;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i5) instanceof MaterialButton) && materialButtonToggleGroup.c(i5)) {
                                i4++;
                            }
                        }
                    }
                }
                i = -1;
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i, 1, false, ((MaterialButton) view).isChecked()));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo.setCheckable(checkableImageButton.g);
                accessibilityNodeInfo.setChecked(checkableImageButton.isChecked());
                break;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCheckable(((NavigationMenuItemView) obj).z);
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                i0Var.a(1048576);
                accessibilityNodeInfo.setDismissable(true);
                break;
        }
    }

    @Override // a.w
    public final boolean g(View view, int i, Bundle bundle) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!super.g(view, i, bundle)) {
                    if (i == 4096) {
                        ViewPager viewPager = (ViewPager) obj;
                        if (viewPager.canScrollHorizontally(1)) {
                            viewPager.setCurrentItem(viewPager.h + 1);
                            break;
                        }
                    } else if (i == 8192) {
                        ViewPager viewPager2 = (ViewPager) obj;
                        if (viewPager2.canScrollHorizontally(-1)) {
                            viewPager2.setCurrentItem(viewPager2.h - 1);
                            break;
                        }
                    }
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                if (i != 1048576) {
                    break;
                } else {
                    ((yk1) ((as) obj)).a(3);
                    break;
                }
        }
        return super.g(view, i, bundle);
    }
}
