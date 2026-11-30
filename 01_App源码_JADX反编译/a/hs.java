package a;

import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.BatteryRealtimeStatus;

/* loaded from: classes.dex */
public final class hs extends om1 implements as0 {
    public final /* synthetic */ BatteryRealtimeStatus g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs(BatteryRealtimeStatus batteryRealtimeStatus, int i, kz kzVar) {
        super(2, kzVar);
        this.g = batteryRealtimeStatus;
        this.h = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hs(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        TextView battery_cycle;
        TextView battery_cycle2;
        xk1.B1(obj);
        BatteryRealtimeStatus batteryRealtimeStatus = this.g;
        battery_cycle = batteryRealtimeStatus.getBattery_cycle();
        StringBuilder sb = new StringBuilder();
        final int i = this.h;
        sb.append(i);
        sb.append("  ");
        SpannableString spannableString = new SpannableString(sb.toString());
        spannableString.setSpan(new UnderlineSpan(), 0, String.valueOf(i).length(), 0);
        battery_cycle.setText(spannableString);
        battery_cycle2 = batteryRealtimeStatus.getBattery_cycle();
        battery_cycle2.setOnClickListener(new View.OnClickListener() { // from class: a.gs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fq fqVar = Scene.e;
                nv1.Y("Battery Cycles: " + i, 0);
            }
        });
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        hs hsVar = (hs) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        hsVar.e(ur1Var);
        return ur1Var;
    }
}
