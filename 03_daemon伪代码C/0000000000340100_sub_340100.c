// sub_340100 at 0x340100, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_340100()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_40 = x0;
    stack_30 = x28;
    x0 += 0x5a0;
    sub_30b8d0(x0, x1);
    x1 = *(uint64_t*)0x6be68c;
    if (w1 > 0) {
        x3 = stack_30;
        x4 = *(void*)(x3 + 0x30);
        x2 = *(void*)(x4 + 0xd0);
        stack_38 = x2;
        x4 = x2 + 4;
        *(void*)(x2 + 0x30) = xzr;
        x5 = *(void*)(x3 + 0x30);
        *(void*)(x5 + 0xd0) = xzr;
        x5 = 3;
        *(void*)(x4) = w5;
        x0 = stack_28;
        if (x0 != 0) {
            sub_359950(stack_40, x0);
            x2 = stack_38;
            x3 = stack_30;
        }
        x0 = *(void*)(x3 + 0x30);
        w0 = *(void*)(x0 + 0x11a);
        if (((w0 >> 0) & 1) == 0) {
            w0 = *(uint64_t*)0x6e65b0;
            if (((w0 >> 0) & 1) == 0) {
                x0 = 1;
                x1 += 0x5e4;
                while (true) {
                    __asm("ldaxr w3, [x1]");
                    x3 += x0;
                    __asm("stlxr w27, w3, [x1]");
                    if (x27 == 0) break;
                }
            } else {
                x0 = 1;
                x1 += 0x5e4;
                __asm("ldaddal w0, w3, [x1]");
                x3 += x0;
            }
        }
        sub_36c7b0();
        x0 = stack_8;
        x1 = stack_38;
        *(void*)(x1 + 0x35d8) = x0;
        w0 = *(void*)(x1 + 0x14);
        x0 += 1;
        *(void*)(x1 + 0x14) = w0;
        x0 = *(uint64_t*)0x6be68c;
        x1 = x0 - 1;
        *(uint64_t*)0x6be68c = w1;
        if (w0 == 1) {
            x0 += 0x690;
            sub_30b390();
        }
    }
    x0 += 0x5a0;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

