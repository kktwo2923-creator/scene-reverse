// sub_5c6c28 at 0x5c6c28, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_5c6c28(int64_t x0, int64_t x1)
{
    stack_10 = x25;
    stack_20[0] = x24; stack_20[1] = x23;
    stack_30[0] = x22; stack_30[1] = x21;
    stack_40[0] = x20; stack_40[1] = x19;
    x20 = x1;
    x21 = x0;
    w0 = sub_5cb300("/system/lib64/libc.so", 1);
    if (x0 == 0) {
        sub_5cb340("dlopen failed");
        w20 = -1;
    } else {
        x19 = x0;
        w0 = sub_5cb310(x0, "__system_property_update");
        x22 = x0;
        w0 = sub_5cb310(x19, "__system_property_add");
        x23 = x0;
        if (x22 == 0) {
            sub_5cb340("dlsym __system_property_update failed");
            if (x23 == 0) {
label_5c6d0c:
                sub_5cb340("dlsym __system_property_add failed");
            }
        } else {
            if (x23 == 0) {
                goto label_5c6d0c;
            }
        }
        w0 = sub_5cb320(x21);
        x25 = x0;
        w0 = sub_5cb320(x20);
        x24 = x0;
        sub_5cb330(x21);
        if (x22 == 0) {
label_5c6cdc:
            if (x23 == 0) {
                sub_5cb340("No valid symbol to call");
                w20 = -1;
            } else {
                w0 = (*x23)(x21, w25, x20, w24);
                w20 = w0;
            }
        } else {
            if (x0 == 0) {
                goto label_5c6cdc;
            } else {
                w0 = (*x22)(x0, x20, w24);
                w20 = w0;
            }
        }
        sub_5cb350(x19);
    }
    w0 = w20;
    x20 = stack_40[0]; x19 = stack_40[1];
    x22 = stack_30[0]; x21 = stack_30[1];
    x24 = stack_20[0]; x23 = stack_20[1];
    x25 = stack_10;
    return w0;
}

