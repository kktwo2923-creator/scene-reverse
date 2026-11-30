package a;

import android.R;
import android.content.res.ColorStateList;

/* loaded from: classes.dex */
public final class d21 extends zn {
    public static final int[][] i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList g;
    public boolean h;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.g == null) {
            int Q = q30.Q(this, com.omarea.vtools.R.attr.colorControlActivated);
            int Q2 = q30.Q(this, com.omarea.vtools.R.attr.colorOnSurface);
            int Q3 = q30.Q(this, com.omarea.vtools.R.attr.colorSurface);
            this.g = new ColorStateList(i, new int[]{q30.L0(1.0f, Q3, Q), q30.L0(0.54f, Q3, Q2), q30.L0(0.38f, Q3, Q2), q30.L0(0.38f, Q3, Q2)});
        }
        return this.g;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h && vx.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.h = z;
        if (z) {
            vx.c(this, getMaterialThemeColorsTintList());
        } else {
            vx.c(this, null);
        }
    }
}
