package a;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.Scene;
import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class js extends tx0 implements wr0 {
    public final /* synthetic */ zc1 d;
    public final /* synthetic */ BatteryRealtimeStatus e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js(zc1 zc1Var, BatteryRealtimeStatus batteryRealtimeStatus, boolean z) {
        super(1);
        this.d = zc1Var;
        this.e = batteryRealtimeStatus;
        this.f = z;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ImageView charge_display_light;
        ColorStateList colorStateList;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zc1 zc1Var = this.d;
        zc1Var.c = booleanValue;
        BatteryRealtimeStatus batteryRealtimeStatus = this.e;
        charge_display_light = batteryRealtimeStatus.getCharge_display_light();
        Drawable drawable = batteryRealtimeStatus.getContext().getDrawable(R.drawable.ic_light);
        xk1.x(drawable);
        Drawable mutate = drawable.mutate();
        xk1.z(mutate, "context.getDrawable(R.dr…able.ic_light)!!.mutate()");
        if (zc1Var.c) {
            colorStateList = batteryRealtimeStatus.getResources().getColorStateList(R.color.colorAccent);
            xk1.z(colorStateList, "resources.getColorStateList(R.color.colorAccent)");
            charge_display_light.setAlpha(1.0f);
            fq fqVar = Scene.e;
            String string = batteryRealtimeStatus.getContext().getString(R.string.charge_display_keep);
            xk1.z(string, "context.getString(R.string.charge_display_keep)");
            nv1.Y(string, 0);
        } else {
            colorStateList = batteryRealtimeStatus.getResources().getColorStateList(android.R.color.darker_gray);
            xk1.z(colorStateList, "resources.getColorStateL…roid.R.color.darker_gray)");
            charge_display_light.setAlpha(0.3f);
        }
        ib0.h(mutate, colorStateList);
        charge_display_light.setImageDrawable(mutate);
        if (this.f) {
            String concat = am1.t2("settings get global stay_on_while_plugged_in", " get ", " put ").concat(zc1Var.c ? " 15" : " 0");
            xk1.A(concat, "cmd");
            f30 f30Var = f30.f142a;
            f30.l(2000L, concat);
        }
        return ur1.f627a;
    }
}
