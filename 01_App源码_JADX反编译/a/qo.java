package a;

import android.graphics.Typeface;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class qo implements Runnable {
    public final /* synthetic */ TextView c;
    public final /* synthetic */ Typeface d;
    public final /* synthetic */ int e;

    public qo(TextView textView, Typeface typeface, int i) {
        this.c = textView;
        this.d = typeface;
        this.e = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.setTypeface(this.d, this.e);
    }
}
