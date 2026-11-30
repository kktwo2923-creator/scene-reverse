package a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.vtools.R;
import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class cz0 extends kz0 {
    public s61 g;
    public s61 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cz0(Context context, int i, ClickableNode clickableNode) {
        super(context, i, clickableNode);
        BitmapDrawable bitmapDrawable;
        xk1.A(context, "context");
        View findViewById = this.c.findViewById(R.id.kr_shortcut_icon);
        ImageView imageView = (ImageView) this.c.findViewById(R.id.kr_icon);
        c(clickableNode.getTitle());
        a(clickableNode.getDesc());
        b(clickableNode.getSummary());
        this.c.setOnClickListener(new mw(13, this));
        int i2 = 0;
        if (this.b.getKey().length() > 0 && !xk1.g(clickableNode.getAllowShortcut(), Boolean.FALSE)) {
            this.c.setOnLongClickListener(new bz0(i2, this));
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
        } else if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
        if (clickableNode.getIconPath().length() <= 0) {
            return;
        }
        if (clickableNode.getIconPath().length() != 0) {
            String pageConfigDir = clickableNode.getPageConfigDir();
            xk1.z(pageConfigDir, "clickableNode.pageConfigDir");
            InputStream t = new hm1(9, context, pageConfigDir).t(clickableNode.getIconPath());
            if (t != null) {
                Bitmap decodeStream = BitmapFactory.decodeStream(t);
                xk1.z(decodeStream, "decodeStream(this)");
                bitmapDrawable = new BitmapDrawable(decodeStream);
                if (bitmapDrawable == null) {
                    imageView.setImageDrawable(bitmapDrawable);
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
        }
        bitmapDrawable = null;
        if (bitmapDrawable == null) {
        }
    }
}
