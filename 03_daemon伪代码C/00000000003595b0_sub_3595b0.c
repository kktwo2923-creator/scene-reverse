// sub_3595b0 at 0x3595b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3595b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x27 = *(void*)(x0);
    x3 = x0 + 8;
    stack_30 = x3;
    x4 = 1;
    *(void*)(x3) = w4;
    while (true) {
        x4 = *(void*)(x0 + 0x18);
        if (x4 != 0) {
            x3 = *(void*)(x4);
            x2 += 0xba8;
            sub_312d30(x4, 0x10000, x2, x3);
            x0 = stack_48;
            x3 = stack_30;
            continue;
        } else {
            break;
        }
        break;
    }
    x4 = x0 + 16;
    x0 = *(void*)(x4);
    if (x0 != 0) {
        x2 += 0xba8;
        sub_312d30(x0, 0x10000, x2, x3, x4);
        sub_362510(stack_28, xzr);
        x3 = stack_30;
    }
    *(void*)(x3) = wzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

