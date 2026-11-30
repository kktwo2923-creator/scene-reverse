package a;

import android.view.View;
import android.widget.TextView;
import com.omarea.vtools.activities.ActivityAppDetails;

/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityAppDetails f400a;
    public final /* synthetic */ View b;

    public n4(ActivityAppDetails activityAppDetails, View view) {
        this.f400a = activityAppDetails;
        this.b = view;
    }

    public final void a(String str, int i) {
        this.f400a.w().screenOrientation = i;
        View view = this.b;
        xk1.y(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(str);
    }
}
