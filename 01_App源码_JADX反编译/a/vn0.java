package a;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class vn0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ do0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn0(do0 do0Var, kz kzVar) {
        super(2, kzVar);
        this.h = do0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new vn0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object L1;
        String str;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            z30 z30Var = za0.b;
            un0 un0Var = new un0(2, null);
            this.g = 1;
            L1 = q30.L1(z30Var, un0Var, this);
            if (L1 == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
            L1 = obj;
        }
        final ot0 ot0Var = (ot0) L1;
        final do0 do0Var = this.h;
        Context M = do0Var.M();
        int i2 = Build.VERSION.SDK_INT;
        PackageManager packageManager = M.getPackageManager();
        if (i2 >= 29) {
            try {
                for (FeatureInfo featureInfo : packageManager.getSystemAvailableFeatures()) {
                    if ("android.hardware.vulkan.version".equals(featureInfo.name)) {
                        int i3 = featureInfo.version;
                        str = "Vulkan " + (i3 >>> 22) + "." + ((i3 >> 12) & 1023) + "." + (i3 & 4095);
                        break;
                    }
                }
            } catch (Exception unused) {
            }
        }
        str = packageManager.hasSystemFeature("android.hardware.vulkan.level") ? "Vulkan 1.0" : "";
        final String str2 = str;
        final ed1 ed1Var = new ed1();
        ex0[] ex0VarArr = do0.X0;
        FrameLayout frameLayout = (FrameLayout) do0Var.q0.a(ex0VarArr[20]);
        mt0 mt0Var = new mt0() { // from class: a.tn0
            @Override // a.mt0
            public final void c(kt0 kt0Var) {
                String str3;
                ed1 ed1Var2 = ed1.this;
                do0 do0Var2 = do0Var;
                ot0 ot0Var2 = ot0Var;
                try {
                    ed1Var2.c = kt0Var;
                    if (ot0Var2.m) {
                        str3 = "Vulkan " + ot0Var2.f + "  Driver Version: " + ot0Var2.i;
                    } else {
                        str3 = str2;
                    }
                    String str4 = kt0Var.b + " " + kt0Var.c + "\n" + kt0Var.f329a + "\n" + str3;
                    do0Var2.L0 = str4;
                    fq fqVar = Scene.e;
                    nv1.P("gpu_info", am1.E2(str4).toString());
                    ex0[] ex0VarArr2 = do0.X0;
                    ((LinearLayout) do0Var2.n0.a(ex0VarArr2[17])).removeView((FrameLayout) do0Var2.q0.a(ex0VarArr2[20]));
                } catch (Exception unused2) {
                }
            }
        };
        nt0 nt0Var = new nt0(frameLayout.getContext());
        nt0Var.setEGLContextClientVersion(2);
        nt0Var.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        nt0Var.setRenderer(new lt0(new hm1(nt0Var, frameLayout, nt0Var, mt0Var)));
        frameLayout.addView(nt0Var);
        frameLayout.removeAllViews();
        frameLayout.addView(nt0Var);
        ((LinearLayout) do0Var.n0.a(ex0VarArr[17])).setOnClickListener(new d71(this.h, ed1Var, ot0Var, str2, 9));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((vn0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
