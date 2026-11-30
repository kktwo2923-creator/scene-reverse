package a;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class bo1 {
    public float c;
    public final WeakReference e;
    public vn1 f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f53a = new TextPaint(1);
    public final bw b = new bw(1, this);
    public boolean d = true;

    public bo1(ao1 ao1Var) {
        this.e = new WeakReference(null);
        this.e = new WeakReference(ao1Var);
    }

    public final float a(String str) {
        if (!this.d) {
            return this.c;
        }
        float measureText = str == null ? 0.0f : this.f53a.measureText((CharSequence) str, 0, str.length());
        this.c = measureText;
        this.d = false;
        return measureText;
    }

    public final void b(vn1 vn1Var, Context context) {
        if (this.f != vn1Var) {
            this.f = vn1Var;
            if (vn1Var != null) {
                TextPaint textPaint = this.f53a;
                bw bwVar = this.b;
                vn1Var.f(context, textPaint, bwVar);
                ao1 ao1Var = (ao1) this.e.get();
                if (ao1Var != null) {
                    textPaint.drawableState = ao1Var.getState();
                }
                vn1Var.e(context, textPaint, bwVar);
                this.d = true;
            }
            ao1 ao1Var2 = (ao1) this.e.get();
            if (ao1Var2 != null) {
                ao1Var2.a();
                ao1Var2.onStateChange(ao1Var2.getState());
            }
        }
    }
}
