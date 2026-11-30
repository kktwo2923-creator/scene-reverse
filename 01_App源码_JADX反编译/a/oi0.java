package a;

import android.text.SpannableStringBuilder;
import com.omarea.ui.fw.FloatMonitorRender;

/* loaded from: classes.dex */
public final class oi0 extends lz {
    public FloatMonitorRender f;
    public j41 g;
    public h41 h;
    public SpannableStringBuilder i;
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ FloatMonitorRender l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(FloatMonitorRender floatMonitorRender, kz kzVar) {
        super(kzVar);
        this.l = floatMonitorRender;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        ex0[] ex0VarArr = FloatMonitorRender.T;
        return this.l.i(0, null, null, this);
    }
}
