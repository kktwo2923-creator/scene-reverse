package a;

import android.content.Context;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class qc0 {
    public static final int f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f485a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public qc0(Context context) {
        boolean m1 = q30.m1(R.attr.elevationOverlayEnabled, context, false);
        int P = q30.P(context, R.attr.elevationOverlayColor, 0);
        int P2 = q30.P(context, R.attr.elevationOverlayAccentColor, 0);
        int P3 = q30.P(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f485a = m1;
        this.b = P;
        this.c = P2;
        this.d = P3;
        this.e = f2;
    }
}
