// sub_3404f0 at 0x3404f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3404f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 = *(void*)(x26 + 0x18)[0]; x1 = *(void*)(x26 + 0x18)[1];
    stack_30 = x0;
    x3 = *(void*)(x26 + 8)[0]; x4 = *(void*)(x26 + 8)[1];
    x2 = *(void*)(x3);
    w3 = *(void*)(x2 + 0x14);
    x4 = *(void*)(x4 + 0x30);
    w4 = *(void*)(x4 + 0x314);
    if (w4 != w3) {
        sub_35a860(x0, x1);
        sub_3598b0(stack_30, stack_28);
        sub_35a7d0(stack_30, stack_28, 1);
        sub_35a150(stack_30, stack_28);
    } else {
        sub_35a7d0(x0, x1, xzr);
    }
    x0 = stack_30;
    w1 = *(void*)(x0 + 0x350);
    if (w1 == 0) {
        x1 = x0 + 0x320;
        *(void*)(x1) = wzr;
    } else {
        x1 -= 1;
        *(void*)(x0 + 0x350) = w1;
    }
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

