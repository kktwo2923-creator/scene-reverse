package a;

import android.os.Handler;
import com.omarea.model.FasStatSample;
import com.omarea.model.FastStatData;
import com.omarea.ui.fps.FrameTimeView3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class fh0 implements tu0 {
    public final /* synthetic */ gh0 c;

    public fh0(gh0 gh0Var) {
        this.c = gh0Var;
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        return ne0Var == this.c.f186a;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        Object obj;
        if (hashMap == null || (obj = hashMap.get("json")) == null) {
            return;
        }
        jw0 jw0Var = new jw0((String) obj);
        FastStatData fastStatData = new FastStatData();
        fastStatData.setTargetFPS(jw0Var.c("targetFPS"));
        hw0 e = jw0Var.e("samples");
        int size = e.f227a.size();
        fastStatData.setSamples(new ArrayList<>(size));
        for (int i = 0; i < size; i++) {
            fastStatData.getSamples().add(FasStatSample.Companion.fromJson(e.c(i)));
        }
        gh0 gh0Var = this.c;
        FrameTimeView3 frameTimeView3 = gh0Var.c;
        frameTimeView3.getClass();
        frameTimeView3.c = fastStatData;
        frameTimeView3.e = null;
        frameTimeView3.a();
        Handler handler = gh0Var.f;
        z9 z9Var = gh0Var.g;
        handler.removeCallbacks(z9Var);
        handler.postDelayed(z9Var, 3000L);
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
