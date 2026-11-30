package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMonitorDesigner;

/* loaded from: classes.dex */
public final class ad extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityMonitorDesigner e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ad(ActivityMonitorDesigner activityMonitorDesigner, int i) {
        super(1);
        this.d = i;
        this.e = activityMonitorDesigner;
    }

    public final String a(int i) {
        int i2 = this.d;
        ActivityMonitorDesigner activityMonitorDesigner = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String string = activityMonitorDesigner.getString(R.string.md_scale, Integer.valueOf(i + 100));
                xk1.z(string, "getString(R.string.md_scale, it + 100)");
                return string;
            case 1:
                String string2 = activityMonitorDesigner.getString(R.string.md_line_height, Integer.valueOf(i + 100));
                xk1.z(string2, "getString(R.string.md_line_height, it + 100)");
                return string2;
            default:
                String string3 = activityMonitorDesigner.getString(R.string.md_refresh_interval, Integer.valueOf(i * 100));
                xk1.z(string3, "getString(R.string.md_refresh_interval, it * 100)");
                return string3;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        switch (this.d) {
        }
        return a(((Number) obj).intValue());
    }
}
