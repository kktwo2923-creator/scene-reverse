package androidx.appcompat.widget;

import a.cn;
import a.ug0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class FitWindowsLinearLayout extends LinearLayout {
    public ug0 c;

    public FitWindowsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        ug0 ug0Var = this.c;
        if (ug0Var != null) {
            rect.top = ((cn) ug0Var).d.M(null, rect);
        }
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(ug0 ug0Var) {
        this.c = ug0Var;
    }
}
