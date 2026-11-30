package a;

import android.app.Application;
import android.content.Context;
import com.omarea.Scene;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ni1 implements tu0 {
    public final Context c;
    public final boolean[] d = {false, false, false, false, false, false, false};

    public ni1(Application application) {
        this.c = application;
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        return ne0Var == ne0.k || ne0Var == ne0.j || ne0Var == ne0.o;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        fq fqVar = Scene.e;
        if (nv1.t("layer_always_on", false)) {
            return;
        }
        nv1.M(new vp(ne0Var, 4, this));
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
