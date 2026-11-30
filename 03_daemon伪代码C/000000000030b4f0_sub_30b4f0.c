// sub_30b4f0 at 0x30b4f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30b4f0(int64_t x0, int64_t x1)
{
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    stack_30 = x28;
    if (((x1 >> 63) & 1) == 0) {
        w2 = *(void*)(x0);
        if (w2 != 0) {
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_36c7b0(x0, x1);
            x0 = stack_8;
            x1 = stack_50;
            x0 += x1;
            stack_20 = x0;
            while (true) {
label_30b56c:
                x3 = *(uint64_t*)0x6a6878;
                x3 = *(void*)(x3);
                if (x3 != 0) {
                    x3 = 0x989680;
                    if (x1 > x3) {
                        x1 = 0x989680;
                    }
                }
            }
label_30b5fc:
            x2 = stack_48;
label_30b600:
            w1 = *(void*)(x2);
            __asm("cset x0, ne");
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x3 = *(uint64_t*)0x6a6878;
        x3 = *(void*)(x3);
        x3 = 0x989680;
        __asm("csel x2, x3, x1, ne");
        stack_28 = x2;
        while (true) {
            w3 = *(void*)(x0);
            if (w3 != 0) {
                break;
            } else {
                x3 = stack_30;
                x3 = *(void*)(x3 + 0x30);
                x4 = 1;
                sub_332150(x0, xzr, x2, x3, w4);
                x3 = *(uint64_t*)0x6a6878;
                x3 = *(void*)(x3);
                if (x3 != 0) {
                    stack_8[0] = x3; stack_8[1] = xzr;
                    sub_36b920();
                }
                x3 = stack_30;
                x4 = *(void*)(x3 + 0x30);
                *(void*)(x4 + 0x115) = wzr;
                x0 = stack_48;
                x2 = stack_28;
                continue;
            }
            break;
        }
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_30b560:
    x3 = x1 - x0;
    x0 = x1;
    x1 = x3;
    goto label_30b56c;
    x3 = stack_30;
    x3 = *(void*)(x3 + 0x30);
    x4 = 1;
    sub_332150(stack_48, xzr, x1, x3, w4);
    x3 = *(uint64_t*)0x6a6878;
    x3 = *(void*)(x3);
    if (x3 != 0) {
        stack_8[0] = x3; stack_8[1] = xzr;
        sub_36b920();
    }
    x1 = stack_30;
    x2 = *(void*)(x1 + 0x30);
    *(void*)(x2 + 0x115) = wzr;
    x2 = stack_48;
    w3 = *(void*)(x2);
    if (w3 == 0) {
        sub_36c7b0();
        x0 = stack_8;
        x1 = stack_20;
        if (x0 < x1) {
            goto label_30b560;
        } else {
            goto label_30b5fc;
        }
    }
    goto label_30b600;
}

