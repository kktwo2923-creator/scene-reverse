// sub_302e70 at 0x302e70, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_302e70()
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
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    x3 = sp + 0x20;
    *(void*)(x3)[0] = xzr; *(void*)(x3)[1] = xzr;
    *(void*)(x3 + 16)[0] = xzr; *(void*)(x3 + 16)[1] = xzr;
    x1 = xzr;
    while (true) {
        if (x1 >= 4) {
            break;
        } else {
            stack_40 = x1;
            while (true) {
label_302ec8:
                x27 = x0 + 0x120;
                w4 = *(void*)(x27)[0]; w5 = *(void*)(x27)[1];
                if (w5 > w4 /* unsigned */) {
                    x5 = x4 + 1;
                    *(void*)(x0 + 0x120) = w5;
                    x4 &= 0x1f;
                    x4 = *(void*)(x0 + (x4 << 3));
                } else {
                    x4 = xzr;
                }
            }
            *(void*)(x3 + (x1 << 3)) = x4;
            x1 += 1;
            continue;
        }
        break;
    }
    x3 = stack_20[0]; x4 = stack_20[1];
    x5 = stack_30[0]; x6 = stack_30[1];
    x7 = x0 + 0x100;
    *(void*)(x0 + 0x100)[0] = x3; *(void*)(x0 + 0x100)[1] = x4;
    *(void*)(x0 + 0x110)[0] = x5; *(void*)(x0 + 0x110)[1] = x6;
    sub_302f50(x7, x0, xzr);
    x3 = stack_58;
    *(void*)(x3 + 0x128) = wzr;
    x4 = 0x2000000000;
    *(void*)(x3 + 0x120) = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_302eb8:
    sub_302dc0();
    x0 = stack_58;
    x1 = stack_40;
    x3 = sp + 0x20;
    goto label_302ec8;
    if (/* BelowEq */ flags) {
        goto label_302eb8;
    }
    goto label_302ef4;
}

