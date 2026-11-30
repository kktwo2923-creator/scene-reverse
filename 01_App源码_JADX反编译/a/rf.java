package a;

import android.content.Intent;
import androidx.activity.ComponentActivity;

/* loaded from: classes.dex */
public final class rf extends pf {
    @Override // a.pf
    public final Intent a(ComponentActivity componentActivity, Object obj) {
        Intent intent = (Intent) obj;
        xk1.A(componentActivity, "context");
        xk1.A(intent, "input");
        return intent;
    }

    @Override // a.pf
    public final Object c(Intent intent, int i) {
        return new mf(intent, i);
    }
}
