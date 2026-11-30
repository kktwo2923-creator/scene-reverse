// sub_367d50 at 0x367d50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_367d50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_20 = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            w3 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    if (x0 == 0) {
        x0 += 0xe00;
        x1 = 1;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_68 = x2;
        stack_70 = w3;
        stack_38 = x0;
        w5 = *(void*)(x0 + 0x14);
        x0 = sub_352240(x0, x1, x5, x2, x3);
        stack_30 = w0;
        x0 = stack_38;
        sub_352240(x0, stack_40, *(void*)(x0 + 0x18), stack_68, stack_70);
        x2 = stack_30;
        wzr = w2 + 1;
        if (wzr == 0) {
label_367dd4:
            x0 += 0xe00;
            x1 = 1;
            x2 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            wzr = w0 + 1;
            if (wzr == 0) {
                goto label_367dd4;
            } else {
                x3 = x2;
                x1 = stack_40;
                x4 = *(void*)(x1 + 0x40);
                if (x3 < x4) {
                    stack_34 = w0;
                    sub_352820(stack_38);
                    x2 = stack_34;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    goto label_367dd4;
                }
            }
        }
    }
}

