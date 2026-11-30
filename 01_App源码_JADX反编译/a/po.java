package a;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class po extends xk1 {
    public final /* synthetic */ int E;
    public final /* synthetic */ int F;
    public final /* synthetic */ WeakReference G;
    public final /* synthetic */ vo H;

    public po(vo voVar, int i, int i2, WeakReference weakReference) {
        this.H = voVar;
        this.E = i;
        this.F = i2;
        this.G = weakReference;
    }

    @Override // a.xk1
    public final void O0(int i) {
    }

    @Override // a.xk1
    public final void P0(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.E) != -1) {
            typeface = uo.a(typeface, i, (this.F & 2) != 0);
        }
        vo voVar = this.H;
        if (voVar.m) {
            voVar.l = typeface;
            TextView textView = (TextView) this.G.get();
            if (textView != null) {
                WeakHashMap weakHashMap = qt1.f501a;
                if (bt1.b(textView)) {
                    textView.post(new qo(textView, typeface, voVar.j));
                } else {
                    textView.setTypeface(typeface, voVar.j);
                }
            }
        }
    }
}
