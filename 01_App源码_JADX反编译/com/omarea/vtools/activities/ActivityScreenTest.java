package com.omarea.vtools.activities;

import a.ex0;
import a.fd1;
import a.gu1;
import a.h51;
import a.ho0;
import a.mw;
import a.p5;
import a.qt1;
import a.rx1;
import a.va1;
import a.xk1;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.omarea.ui.ScreenTest;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityScreenTest extends p5 {
    public static final /* synthetic */ ex0[] g;
    public final gu1 d = xk1.o(this, R.id.display_go);
    public final gu1 e = xk1.o(this, R.id.display_info);
    public final gu1 f = xk1.o(this, R.id.display_test);

    static {
        va1 va1Var = new va1(ActivityScreenTest.class, "display_go", "getDisplay_go()Landroid/widget/Button;");
        fd1.f150a.getClass();
        g = new ex0[]{va1Var, new va1(ActivityScreenTest.class, "display_info", "getDisplay_info()Landroid/widget/TextView;"), new va1(ActivityScreenTest.class, "display_test", "getDisplay_test()Lcom/omarea/ui/ScreenTest;")};
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x009e, code lost:
    
        r2 = r0.getCutout();
     */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        DisplayCutout cutout;
        int safeInsetTop;
        int safeInsetRight;
        int safeInsetBottom;
        int safeInsetLeft;
        super.onCreate(bundle);
        setContentView(R.layout.activity_screen_test);
        StringBuilder sb = new StringBuilder("# Display Size\n");
        Object systemService = getContext().getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        sb.append("  " + point.x + " × " + point.y);
        sb.append("\n\n# Display Mode\n");
        Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
        xk1.z(supportedModes, "display.getSupportedModes()");
        for (Display.Mode mode : supportedModes) {
            mode.getModeId();
            sb.append(mode.getPhysicalWidth() + " × " + mode.getPhysicalHeight() + " " + mode.getRefreshRate() + "Hz\n");
        }
        sb.append("\n");
        if (Build.VERSION.SDK_INT >= 29 && cutout != null) {
            sb.append("# Display Cutout\n");
            safeInsetTop = cutout.getSafeInsetTop();
            sb.append("  Top " + safeInsetTop + "\n");
            safeInsetRight = cutout.getSafeInsetRight();
            sb.append("  Right " + safeInsetRight + "\n");
            safeInsetBottom = cutout.getSafeInsetBottom();
            sb.append("  Bottom " + safeInsetBottom + "\n");
            safeInsetLeft = cutout.getSafeInsetLeft();
            sb.append("  Left " + safeInsetLeft + "\n");
            sb.append("\n");
        }
        Display.HdrCapabilities hdrCapabilities = defaultDisplay.getHdrCapabilities();
        sb.append("# Desired Luminance\n");
        sb.append("  MaxAverage " + hdrCapabilities.getDesiredMaxAverageLuminance() + "cd/m2\n");
        sb.append("  Min " + hdrCapabilities.getDesiredMinLuminance() + "cd/m2\n");
        sb.append("  Max " + hdrCapabilities.getDesiredMaxLuminance() + "cd/m2\n");
        sb.append("\n# Supported HDR Types \n");
        int[] supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
        if (supportedHdrTypes == null) {
            supportedHdrTypes = new int[0];
        }
        for (int i : supportedHdrTypes) {
            if (i == 1) {
                sb.append("  Dolby Vision\n");
            } else if (i == 2) {
                sb.append("  HDR10\n");
            } else if (i == 3) {
                sb.append("  HLG\n");
            } else if (i == 4) {
                sb.append("  HDR10+\n");
            }
        }
        sb.append("\n");
        ex0[] ex0VarArr = g;
        ((TextView) this.e.a(ex0VarArr[1])).setText(sb.toString());
        ((Button) this.d.a(ex0VarArr[0])).setOnClickListener(new mw(27, this));
        getOnBackPressedDispatcher().a(this, new ho0(this, 11));
    }

    @Override // a.pm, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (p().getVisibility() == 0) {
            p().setVisibility(8);
            return true;
        }
        getOnBackPressedDispatcher().b();
        return true;
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_screen_test));
        rx1 h = qt1.h(getWindow().getDecorView());
        if (h != null) {
            h.f528a.x();
        }
        if (h != null) {
            h.f528a.n(7);
        }
        h51.b.a(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            rx1 h = qt1.h(getWindow().getDecorView());
            if (h != null) {
                h.f528a.x();
            }
            if (h != null) {
                h.f528a.n(7);
            }
        }
    }

    public final ScreenTest p() {
        return (ScreenTest) this.f.a(g[2]);
    }
}
