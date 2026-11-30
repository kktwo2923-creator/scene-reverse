package a;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class ki implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ Drawable e;

    public /* synthetic */ ki(ImageView imageView, Drawable drawable, int i) {
        this.c = i;
        this.d = imageView;
        this.e = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Drawable drawable = this.e;
        ImageView imageView = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                imageView.setImageDrawable(drawable);
                break;
            case 1:
                imageView.setImageDrawable(drawable);
                break;
            default:
                imageView.setImageDrawable(drawable);
                break;
        }
    }
}
