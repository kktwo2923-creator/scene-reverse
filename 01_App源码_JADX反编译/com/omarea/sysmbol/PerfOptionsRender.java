package com.omarea.sysmbol;

import a.lx0;
import a.mz;
import a.ql;
import a.u71;
import a.v71;
import a.wm1;
import a.xk1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class PerfOptionsRender extends LinearLayout {
    public static final /* synthetic */ int d = 0;
    public ql c;

    public PerfOptionsRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayout(context);
    }

    public static final String a(PerfOptionsRender perfOptionsRender, wm1 wm1Var) {
        ql qlVar = perfOptionsRender.c;
        if (qlVar != null) {
            return qlVar.B(wm1Var.c, wm1Var.d);
        }
        lx0 lx0Var = lx0.f363a;
        String d2 = lx0.d(wm1Var.c);
        return (d2.length() != 0 || mz.p(wm1Var.c)) ? d2 : wm1Var.d;
    }

    public static final void b(PerfOptionsRender perfOptionsRender, String str, String str2) {
        perfOptionsRender.getClass();
        if (str.length() == 0) {
            return;
        }
        ql qlVar = perfOptionsRender.c;
        if (qlVar != null) {
            qlVar.N(str, str2);
        } else {
            mz.Y(str, str2);
        }
    }

    public static void e(TextView textView, String str) {
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    private final void setLayout(Context context) {
        LayoutInflater.from(context).inflate(R.layout.layout_perf_groups, (ViewGroup) this, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final u71 c(wm1 wm1Var) {
        v71 v71Var = new v71(wm1Var);
        String str = wm1Var.f;
        switch (str.hashCode()) {
            case -1034364087:
                if (str.equals("number")) {
                    return new u71(v71Var, this, wm1Var, 0);
                }
                break;
            case 3000946:
                if (str.equals("apps")) {
                    return new u71(v71Var, this, wm1Var, 3);
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    return new u71(this, wm1Var, v71Var);
                }
                break;
            case 1542263633:
                if (str.equals("decimal")) {
                    return new u71(v71Var, this, wm1Var, 1);
                }
                break;
        }
        return new u71(v71Var, this, wm1Var, 4);
    }

    public final View d(int i) {
        View inflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null, false);
        xk1.z(inflate, "from(this.getContext()).…te(layoutId, null, false)");
        return inflate;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        setAlpha(z ? 1.0f : 0.5f);
    }
}
