package a;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class re0 extends of {
    public final /* synthetic */ se0 d;

    public re0(se0 se0Var) {
        this.d = se0Var;
    }

    @Override // a.of
    public final i0 f(int i) {
        return new i0(AccessibilityNodeInfo.obtain(this.d.n(i).f230a));
    }

    @Override // a.of
    public final i0 g(int i) {
        se0 se0Var = this.d;
        int i2 = i == 2 ? se0Var.k : se0Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return f(i2);
    }

    @Override // a.of
    public final boolean j(int i, int i2, Bundle bundle) {
        int i3;
        se0 se0Var = this.d;
        View view = se0Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = qt1.f501a;
            return ys1.j(view, i2, bundle);
        }
        boolean z = true;
        if (i2 == 1) {
            return se0Var.p(i);
        }
        if (i2 == 2) {
            return se0Var.j(i);
        }
        boolean z2 = false;
        if (i2 == 64) {
            AccessibilityManager accessibilityManager = se0Var.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i3 = se0Var.k) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    se0Var.k = Integer.MIN_VALUE;
                    se0Var.i.invalidate();
                    se0Var.q(i3, 65536);
                }
                se0Var.k = i;
                view.invalidate();
                se0Var.q(i, 32768);
            }
            z = false;
        } else {
            if (i2 != 128) {
                dw dwVar = (dw) se0Var;
                if (i2 != 16) {
                    return false;
                }
                Chip chip = dwVar.q;
                if (i == 0) {
                    return chip.performClick();
                }
                if (i != 1) {
                    return false;
                }
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.j;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z2 = true;
                }
                if (!chip.u) {
                    return z2;
                }
                chip.t.q(1, 1);
                return z2;
            }
            if (se0Var.k == i) {
                se0Var.k = Integer.MIN_VALUE;
                view.invalidate();
                se0Var.q(i, 65536);
            }
            z = false;
        }
        return z;
    }
}
