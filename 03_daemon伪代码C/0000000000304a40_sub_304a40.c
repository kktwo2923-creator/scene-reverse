// sub_304a40 at 0x304a40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_304a40()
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
    stack_20 = x30;
    stack_8 = x29;
    w0 = *(void*)(x0);
    if (((w0 >> 0) & 1) != 0) {
        x0 = *(void*)(x28 + 0x30);
        x1 = *(void*)(x0 + 0x108);
        x1 += 1;
        *(void*)(x0 + 0x108) = w1;
        x0 = *(void*)(x28 + 0x30);
        stack_10 = x0;
        x1 = *(void*)(x0);
        x2 = *(void*)(x1 + 0x38);
        x2 += 16;
        x2 = *(void*)(x2);
        *(void*)(x1 + 0x38) = x2;
        x1 = *(void*)(x0 + 0x148);
        if (w1 > 0) {
            *(void*)(x0 + 0x118) = wzr;
            x1 = *(void*)(x0 + 0x148);
            x1 -= 1;
            *(void*)(x0 + 0x148) = w1;
        }
        sub_341b10();
        x0 = stack_10;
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
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

