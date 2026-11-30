package a;

import android.content.Context;
import android.view.ViewConfiguration;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.charge.ChargeCurveView;

/* loaded from: classes.dex */
public final class yu extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ChargeCurveView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu(ChargeCurveView chargeCurveView, int i) {
        super(0);
        this.d = i;
        this.e = chargeCurveView;
    }

    @Override // a.lr0
    public final Object b() {
        jv chartStyles;
        int i = this.d;
        ChargeCurveView chargeCurveView = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                chartStyles = chargeCurveView.getChartStyles();
                return Float.valueOf(chartStyles.b * 0.6f);
            case 1:
                Context context = chargeCurveView.getContext();
                xk1.z(context, "this.context");
                return new jv(context);
            default:
                return Integer.valueOf(ViewConfiguration.get(chargeCurveView.getContext()).getScaledTouchSlop());
        }
    }
}
