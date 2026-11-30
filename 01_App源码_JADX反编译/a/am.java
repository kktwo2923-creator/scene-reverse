package a;

import android.os.Looper;
import java.util.List;

/* loaded from: classes.dex */
public final class am implements z01 {
    @Override // a.z01
    public int a() {
        return 1073741823;
    }

    @Override // a.z01
    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // a.z01
    public y01 c(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new zt0(au0.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
