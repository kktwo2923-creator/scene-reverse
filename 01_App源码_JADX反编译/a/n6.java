package a;

import android.widget.CheckBox;
import android.widget.GridLayout;
import com.omarea.common.ui.OverScrollView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurView;
import com.omarea.vtools.activities.ActivityCpuControl;

/* loaded from: classes.dex */
public final /* synthetic */ class n6 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActivityCpuControl d;

    public /* synthetic */ n6(ActivityCpuControl activityCpuControl, int i) {
        this.c = i;
        this.d = activityCpuControl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActivityCpuControl activityCpuControl = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ex0[] ex0VarArr = ActivityCpuControl.J;
                xk1.A(activityCpuControl, "this$0");
                try {
                    ((BlurView) activityCpuControl.r.a(ex0VarArr[14])).setVisibility(activityCpuControl.y ? 0 : 8);
                    int i2 = activityCpuControl.w - 1;
                    if (i2 >= 0) {
                        int i3 = 0;
                        while (true) {
                            CheckBox checkBox = new CheckBox(activityCpuControl.getContext());
                            checkBox.setText("CPU" + i3);
                            activityCpuControl.x.add(checkBox);
                            GridLayout gridLayout = (GridLayout) activityCpuControl.g.a(ex0VarArr[3]);
                            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
                            layoutParams.height = -2;
                            layoutParams.width = 0;
                            layoutParams.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                            gridLayout.addView(checkBox, layoutParams);
                            if (i3 != i2) {
                                i3++;
                            }
                        }
                    }
                    activityCpuControl.u();
                    activityCpuControl.B = true;
                } catch (Exception unused) {
                }
                activityCpuControl.G();
                ((OverScrollView) activityCpuControl.t.a(ActivityCpuControl.J[16])).setVisibility(0);
                break;
            default:
                activityCpuControl.finish();
                break;
        }
    }
}
