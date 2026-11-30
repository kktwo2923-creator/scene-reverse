package a;

import android.util.ArraySet;
import com.omarea.vtools.activities.ActivityAppDetails;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l4 implements e90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ uu0 f338a;
    public final /* synthetic */ ActivityAppDetails b;
    public final /* synthetic */ boolean c;

    public l4(vg1 vg1Var, ActivityAppDetails activityAppDetails, boolean z) {
        this.f338a = vg1Var;
        this.b = activityAppDetails;
        this.c = z;
    }

    @Override // a.e90
    public final void a(ArrayList arrayList, boolean[] zArr) {
        xk1.A(arrayList, "selected");
        ArraySet arraySet = new ArraySet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arraySet.add(((mj1) it.next()).c);
        }
        ActivityAppDetails activityAppDetails = this.b;
        String str = activityAppDetails.w().packageName;
        xk1.z(str, "sceneConfigInfo.packageName");
        ((vg1) this.f338a).c(str, arraySet);
        activityAppDetails.C(this.c);
    }
}
