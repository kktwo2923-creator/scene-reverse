package a;

import android.widget.SeekBar;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class n71 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f405a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n71(TextView textView, Object obj, int i) {
        this.f405a = i;
        this.b = textView;
        this.c = obj;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int i2 = this.f405a;
        TextView textView = this.b;
        Object obj = this.c;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                textView.setText(String.valueOf(((c71) obj).b.getMin() + i));
                break;
            default:
                textView.setText((CharSequence) ((wr0) obj).i(Integer.valueOf(i)));
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
    }
}
