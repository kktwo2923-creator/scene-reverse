package a;

import android.content.Context;
import android.widget.ImageView;
import com.omarea.krscript.model.ActionNode;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.PageNode;
import com.omarea.krscript.model.PickerNode;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class az0 extends cz0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(Context context, ActionNode actionNode) {
        super(context, R.layout.kr_action_list_item, actionNode);
        xk1.A(context, "context");
        ImageView imageView = (ImageView) this.c.findViewById(R.id.kr_widget);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (actionNode.getParams() != null) {
            ArrayList<ActionParamInfo> params = actionNode.getParams();
            xk1.x(params);
            if (params.size() > 0) {
                if (imageView != null) {
                    imageView.setImageDrawable(context.getDrawable(R.drawable.kr_list));
                    return;
                }
                return;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(context.getDrawable(R.drawable.kr_run));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(Context context, PageNode pageNode) {
        super(context, R.layout.kr_action_list_item, pageNode);
        xk1.A(context, "context");
        ImageView imageView = (ImageView) this.c.findViewById(R.id.kr_widget);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setImageDrawable(context.getDrawable(R.drawable.kr_arrow));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az0(Context context, PickerNode pickerNode) {
        super(context, R.layout.kr_action_list_item, pickerNode);
        xk1.A(context, "context");
        ImageView imageView = (ImageView) this.c.findViewById(R.id.kr_widget);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setImageDrawable(context.getDrawable(R.drawable.kr_picker));
        }
    }
}
