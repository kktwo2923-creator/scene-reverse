package a;

import android.widget.Toast;
import com.omarea.krscript.model.AutoRunTask;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;

/* loaded from: classes.dex */
public final class i3 implements AutoRunTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f235a;
    public final /* synthetic */ ActivityActionPage b;

    public i3(ActivityActionPage activityActionPage) {
        this.b = activityActionPage;
        this.f235a = activityActionPage.i;
    }

    @Override // com.omarea.krscript.model.AutoRunTask
    public final String getKey() {
        return this.f235a;
    }

    @Override // com.omarea.krscript.model.AutoRunTask
    public final void onCompleted(Boolean bool) {
        if (xk1.g(bool, Boolean.TRUE)) {
            return;
        }
        ActivityActionPage activityActionPage = this.b;
        Toast.makeText(activityActionPage, activityActionPage.getString(R.string.kr_auto_run_item_losted), 0).show();
    }
}
