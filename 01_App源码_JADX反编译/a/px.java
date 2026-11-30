package a;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;

/* loaded from: classes.dex */
public final class px extends androidx.activity.result.a {
    public final /* synthetic */ ComponentActivity i;

    public px(ComponentActivity componentActivity) {
        this.i = componentActivity;
    }

    @Override // androidx.activity.result.a
    public final void b(int i, pf pfVar, Object obj) {
        Bundle bundle;
        ComponentActivity componentActivity = this.i;
        of b = pfVar.b(componentActivity, obj);
        int i2 = 0;
        if (b != null) {
            new Handler(Looper.getMainLooper()).post(new ox(this, i, b, i2));
            return;
        }
        Intent a2 = pfVar.a(componentActivity, obj);
        if (a2.getExtras() != null && a2.getExtras().getClassLoader() == null) {
            a2.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (a2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = a2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            a2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a2.getAction())) {
            String[] stringArrayExtra = a2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            m6.c(componentActivity, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a2.getAction())) {
            int i3 = m6.b;
            g6.b(componentActivity, a2, i, bundle);
            return;
        }
        sv0 sv0Var = (sv0) a2.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            IntentSender intentSender = sv0Var.c;
            Intent intent = sv0Var.d;
            int i4 = sv0Var.e;
            int i5 = sv0Var.f;
            int i6 = m6.b;
            g6.c(componentActivity, intentSender, i, intent, i4, i5, 0, bundle);
        } catch (IntentSender.SendIntentException e) {
            new Handler(Looper.getMainLooper()).post(new ox(this, i, e, 1));
        }
    }
}
